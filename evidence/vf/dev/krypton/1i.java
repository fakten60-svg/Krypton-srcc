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
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1799;

public class 1i implements 4r {
   private static final int 0;
   private static final float 3X = 68.0F;
   private static final float 3a = 16.0F;
   private static final float 5 = 0.9F;
   private static final float 3d = 0.72F;
   private static final float 3W = 0.35F;
   private static final class_1799 3y;
   private static final class_1799 3z;
   private static final class_1799 3c;
   private static final class_1799 3;
   private static final class_1799 3k;
   private static final class_1799 39;
   private final 4j 3O;
   private final 4X 4;
   private final 4e 9;
   private final 4j 7;
   private final List 3Y;
   private final Queue 33;
   private final float[] 3H;
   private final 2l 6;
   private final 2l 8;
   private final 2l 2;
   private final 2l 1;
   private int 3g;
   private static final long a = dev.krypton.d.a(3787540095852585386L, -1201695038639338398L, MethodHandles.lookup().lookupClass()).a(266461662998653L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[191];
   private static final String[] f = new String[191];

   _i/* $VF was: 1i*/(4j var1, 4X var2, 4e var3, int var4, char var5, int var6, 4j var7) {
      long var8 = ((long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      long var10 = (var8 ^ (long)Constants.cl<"c",3394>()) & (long)Constants.cl<"c",3395>();
      super();
      this.3Y = new CopyOnWriteArrayList();
      this.33 = new ConcurrentLinkedQueue();
      this.3H = new float[a<"a">((int)Constants.ci<"c",407>(), (long)Constants.cl<"c",3396>() ^ var8)];
      this.6 = new 2l(0, 0, 0, 0, var10);
      this.8 = new 2l(0, 0, 0, 0, var10);
      this.2 = new 2l(0, 0, 0, 0, var10);
      this.1 = new 2l(0, 0, 0, 0, var10);
      this.3O = var1;
      this.4 = var2;
      this.9 = var3;
      this.7 = var7;
   }

   @Override
   public void _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_332
      // 011: astore 6
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 5
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast dev/krypton/6n
      // 024: astore 7
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 2
      // 030: pop
      // 031: lload 3
      // 032: dup2
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3397 ]
      // 036: lxor
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3398 ]
      // 03a: land
      // 03b: lstore 8
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3399 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3400 ]
      // 045: land
      // 046: lstore 10
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3401 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3402 ]
      // 050: land
      // 051: lstore 12
      // 053: dup2
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3403 ]
      // 057: lxor
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3404 ]
      // 05b: land
      // 05c: lstore 14
      // 05e: dup2
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3405 ]
      // 062: lxor
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3406 ]
      // 066: land
      // 067: lstore 16
      // 069: dup2
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3407 ]
      // 06d: lxor
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3408 ]
      // 071: land
      // 072: lstore 18
      // 074: pop2
      // 075: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 078: astore 20
      // 07a: aload 0
      // 07b: lload 10
      // 07d: bipush 1
      // 07e: anewarray 4
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3409 ]
      // 08d: lload 3
      // 08e: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aload 0
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3410 ]
      // 097: lload 3
      // 098: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3411 ]
      // 0a0: lload 3
      // 0a1: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: bipush 5
      // 0a7: if_icmpge 11e
      // 0aa: aload 0
      // 0ab: aload 20
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3412 ]
      // 0b0: lload 3
      // 0b1: lcmp
      // 0b2: iflt 0ba
      // 0b5: ifnonnull 135
      // 0b8: aload 20
      // 0ba: ifnonnull 135
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c3: athrow
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3413 ]
      // 0c7: lload 3
      // 0c8: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3414 ]
      // 0d0: lload 3
      // 0d1: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ifne 11e
      // 0d9: goto 0e0
      // 0dc: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3415 ]
      // 0e4: lload 3
      // 0e5: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 0
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3416 ]
      // 0ee: lload 3
      // 0ef: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3417 ]
      // 0f7: lload 3
      // 0f8: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: checkcast dev/krypton/5Q
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3418 ]
      // 103: lload 3
      // 104: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: pop
      // 10a: aload 20
      // 10c: ifnull 093
      // 10f: lload 3
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3419 ]
      // 113: lcmp
      // 114: ifge 14f
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: aload 0
      // 11f: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 408 ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3420 ]
      // 124: lload 3
      // 125: lxor
      // 126: invokedynamic a (IJ)I bsm=dev/krypton/1i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3421 ]
      // 12e: lload 3
      // 12f: invokedynamic J (Ljava/lang/Object;IJJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: aload 0
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3422 ]
      // 138: lload 3
      // 139: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3423 ]
      // 141: lload 3
      // 142: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ifeq 14f
      // 14a: return
      // 14b: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14e: athrow
      // 14f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 10 ]
      // 152: fstore 21
      // 154: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 11 ]
      // 157: fstore 22
      // 159: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 12 ]
      // 15c: fstore 23
      // 15e: aload 0
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3424 ]
      // 162: lload 3
      // 163: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 14
      // 16a: bipush 1
      // 16b: anewarray 4
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 174: bipush 0
      // 175: swap
      // 176: aastore
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3425 ]
      // 17a: lload 3
      // 17b: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: checkcast dev/krypton/30
      // 183: astore 24
      // 185: aload 24
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3426 ]
      // 18a: lload 3
      // 18b: lcmp
      // 18c: ifle 1b0
      // 18f: aload 20
      // 191: ifnonnull 1b0
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3427 ]
      // 197: lload 3
      // 198: invokedynamic µ (JJ)Ldev/krypton/30; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: if_acmpeq 1bc
      // 1a0: goto 1a7
      // 1a3: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a6: athrow
      // 1a7: aload 24
      // 1a9: goto 1b0
      // 1ac: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1af: athrow
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3428 ]
      // 1b3: lload 3
      // 1b4: invokedynamic µ (JJ)Ldev/krypton/30; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: if_acmpne 1c4
      // 1bc: bipush 1
      // 1bd: goto 1c5
      // 1c0: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c3: athrow
      // 1c4: bipush 0
      // 1c5: istore 25
      // 1c7: aload 24
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3429 ]
      // 1cc: lload 3
      // 1cd: lcmp
      // 1ce: ifle 1f2
      // 1d1: aload 20
      // 1d3: ifnonnull 1f2
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3430 ]
      // 1d9: lload 3
      // 1da: invokedynamic µ (JJ)Ldev/krypton/30; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: if_acmpeq 1fe
      // 1e2: goto 1e9
      // 1e5: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e8: athrow
      // 1e9: aload 24
      // 1eb: goto 1f2
      // 1ee: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f1: athrow
      // 1f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3431 ]
      // 1f5: lload 3
      // 1f6: invokedynamic µ (JJ)Ldev/krypton/30; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: if_acmpne 206
      // 1fe: bipush 1
      // 1ff: goto 207
      // 202: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 205: athrow
      // 206: bipush 0
      // 207: istore 26
      // 209: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 13 ]
      // 20c: fstore 27
      // 20e: iload 25
      // 210: aload 20
      // 212: ifnonnull 220
      // 215: ifeq 22a
      // 218: goto 21f
      // 21b: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21e: athrow
      // 21f: iload 2
      // 220: i2f
      // 221: fload 21
      // 223: fsub
      // 224: fload 27
      // 226: fsub
      // 227: goto 22c
      // 22a: fload 27
      // 22c: fstore 28
      // 22e: iload 26
      // 230: aload 20
      // 232: ifnonnull 241
      // 235: ifeq 24b
      // 238: goto 23f
      // 23b: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23e: athrow
      // 23f: iload 5
      // 241: i2f
      // 242: fload 22
      // 244: fsub
      // 245: fload 27
      // 247: fsub
      // 248: goto 24d
      // 24b: fload 27
      // 24d: fstore 29
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3432 ]
      // 252: lload 3
      // 253: invokedynamic a (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3433 ]
      // 25b: lload 3
      // 25c: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3434 ]
      // 264: lload 3
      // 265: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: i2d
      // 26b: dstore 30
      // 26d: bipush 0
      // 26e: istore 32
      // 270: bipush 0
      // 271: istore 33
      // 273: iload 33
      // 275: aload 0
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3435 ]
      // 279: lload 3
      // 27a: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3436 ]
      // 282: lload 3
      // 283: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: if_icmpge 534
      // 28b: aload 0
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3437 ]
      // 28f: lload 3
      // 290: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: iload 33
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3438 ]
      // 29a: lload 3
      // 29b: invokedynamic é (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: checkcast dev/krypton/5Q
      // 2a3: astore 34
      // 2a5: aload 20
      // 2a7: aload 34
      // 2a9: aload 0
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3439 ]
      // 2ad: lload 3
      // 2ae: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: lload 18
      // 2b5: bipush 2
      // 2b6: anewarray 4
      // 2b9: dup_x2
      // 2ba: dup_x2
      // 2bb: pop
      // 2bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bf: bipush 1
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x1
      // 2c3: swap
      // 2c4: bipush 0
      // 2c5: swap
      // 2c6: aastore
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3440 ]
      // 2ca: lload 3
      // 2cb: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ifnonnull 548
      // 2d3: aload 34
      // 2d5: aload 0
      // 2d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3441 ]
      // 2d9: lload 3
      // 2da: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: lload 16
      // 2e1: dup2_x1
      // 2e2: pop2
      // 2e3: bipush 2
      // 2e4: anewarray 4
      // 2e7: dup_x1
      // 2e8: swap
      // 2e9: bipush 1
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x2
      // 2ed: dup_x2
      // 2ee: pop
      // 2ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f2: bipush 0
      // 2f3: swap
      // 2f4: aastore
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3442 ]
      // 2f8: lload 3
      // 2f9: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: fstore 35
      // 300: fload 35
      // 302: aload 20
      // 304: ifnonnull 339
      // 307: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 14 ]
      // 30a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3443 ]
      // 30d: lload 3
      // 30e: lcmp
      // 30f: iflt 338
      // 312: fcmpg
      // 313: ifgt 324
      // 316: goto 31d
      // 319: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31c: athrow
      // 31d: goto 52c
      // 320: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 323: athrow
      // 324: fload 21
      // 326: fload 27
      // 328: fadd
      // 329: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 15 ]
      // 32c: aload 34
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3444 ]
      // 331: lload 3
      // 332: invokedynamic m (Ljava/lang/Object;JJ)F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: fsub
      // 338: fmul
      // 339: fstore 36
      // 33b: aload 34
      // 33d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3445 ]
      // 340: lload 3
      // 341: lcmp
      // 342: iflt 366
      // 345: aload 20
      // 347: ifnonnull 366
      // 34a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3446 ]
      // 34d: lload 3
      // 34e: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: ifeq 37a
      // 356: goto 35d
      // 359: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35c: athrow
      // 35d: aload 34
      // 35f: goto 366
      // 362: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 365: athrow
      // 366: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3447 ]
      // 369: lload 3
      // 36a: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/9f; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: ifnonnull 37a
      // 372: bipush 1
      // 373: goto 37b
      // 376: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 379: athrow
      // 37a: bipush 0
      // 37b: istore 37
      // 37d: iload 37
      // 37f: aload 20
      // 381: ifnonnull 38f
      // 384: ifeq 39a
      // 387: goto 38e
      // 38a: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38d: athrow
      // 38e: iload 2
      // 38f: i2f
      // 390: fload 21
      // 392: fsub
      // 393: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 16 ]
      // 396: fdiv
      // 397: goto 39c
      // 39a: fload 28
      // 39c: fstore 38
      // 39e: iload 37
      // 3a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3448 ]
      // 3a3: lload 3
      // 3a4: lcmp
      // 3a5: iflt 3c2
      // 3a8: aload 20
      // 3aa: ifnonnull 3c2
      // 3ad: ifeq 3c0
      // 3b0: goto 3b7
      // 3b3: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b6: athrow
      // 3b7: fload 38
      // 3b9: goto 3d6
      // 3bc: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3bf: athrow
      // 3c0: iload 25
      // 3c2: ifeq 3d1
      // 3c5: fload 28
      // 3c7: fload 36
      // 3c9: fadd
      // 3ca: goto 3d6
      // 3cd: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d0: athrow
      // 3d1: fload 28
      // 3d3: fload 36
      // 3d5: fsub
      // 3d6: fstore 39
      // 3d8: fload 38
      // 3da: fload 29
      // 3dc: lload 8
      // 3de: fload 21
      // 3e0: fload 22
      // 3e2: fload 23
      // 3e4: iload 26
      // 3e6: dload 30
      // 3e8: bipush 8
      // 3ea: anewarray 4
      // 3ed: dup_x2
      // 3ee: dup_x2
      // 3ef: pop
      // 3f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f3: bipush 7
      // 3f5: swap
      // 3f6: aastore
      // 3f7: dup_x1
      // 3f8: swap
      // 3f9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3fc: bipush 6
      // 3fe: swap
      // 3ff: aastore
      // 400: dup_x1
      // 401: swap
      // 402: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 405: bipush 5
      // 406: swap
      // 407: aastore
      // 408: dup_x1
      // 409: swap
      // 40a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 40d: bipush 4
      // 40e: swap
      // 40f: aastore
      // 410: dup_x1
      // 411: swap
      // 412: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 415: bipush 3
      // 416: swap
      // 417: aastore
      // 418: dup_x2
      // 419: dup_x2
      // 41a: pop
      // 41b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41e: bipush 2
      // 41f: swap
      // 420: aastore
      // 421: dup_x1
      // 422: swap
      // 423: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 426: bipush 1
      // 427: swap
      // 428: aastore
      // 429: dup_x1
      // 42a: swap
      // 42b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 42e: bipush 0
      // 42f: swap
      // 430: aastore
      // 431: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3449 ]
      // 434: lload 3
      // 435: invokedynamic a (Ljava/lang/Object;JJ)F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: fstore 40
      // 43c: iload 26
      // 43e: ifeq 450
      // 441: fload 40
      // 443: fload 22
      // 445: fload 23
      // 447: fadd
      // 448: fsub
      // 449: goto 458
      // 44c: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44f: athrow
      // 450: fload 40
      // 452: fload 22
      // 454: fadd
      // 455: fload 23
      // 457: fadd
      // 458: fstore 29
      // 45a: lload 3
      // 45b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3450 ]
      // 45e: lcmp
      // 45f: ifgt 4cb
      // 462: aload 20
      // 464: ifnonnull 516
      // 467: aload 0
      // 468: aload 7
      // 46a: aload 6
      // 46c: aload 34
      // 46e: fload 39
      // 470: fload 40
      // 472: fload 21
      // 474: fload 22
      // 476: lload 12
      // 478: fload 35
      // 47a: bipush 9
      // 47c: anewarray 4
      // 47f: dup_x1
      // 480: swap
      // 481: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 484: bipush 8
      // 486: swap
      // 487: aastore
      // 488: dup_x2
      // 489: dup_x2
      // 48a: pop
      // 48b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48e: bipush 7
      // 490: swap
      // 491: aastore
      // 492: dup_x1
      // 493: swap
      // 494: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 497: bipush 6
      // 499: swap
      // 49a: aastore
      // 49b: dup_x1
      // 49c: swap
      // 49d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4a0: bipush 5
      // 4a1: swap
      // 4a2: aastore
      // 4a3: dup_x1
      // 4a4: swap
      // 4a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4a8: bipush 4
      // 4a9: swap
      // 4aa: aastore
      // 4ab: dup_x1
      // 4ac: swap
      // 4ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b0: bipush 3
      // 4b1: swap
      // 4b2: aastore
      // 4b3: dup_x1
      // 4b4: swap
      // 4b5: bipush 2
      // 4b6: swap
      // 4b7: aastore
      // 4b8: dup_x1
      // 4b9: swap
      // 4ba: bipush 1
      // 4bb: swap
      // 4bc: aastore
      // 4bd: dup_x1
      // 4be: swap
      // 4bf: bipush 0
      // 4c0: swap
      // 4c1: aastore
      // 4c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3451 ]
      // 4c5: lload 3
      // 4c6: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: iload 32
      // 4cd: bipush 5
      // 4ce: if_icmpge 529
      // 4d1: goto 4d8
      // 4d4: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d7: athrow
      // 4d8: aload 0
      // 4d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3452 ]
      // 4dc: lload 3
      // 4dd: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: iload 32
      // 4e4: bipush 4
      // 4e5: imul
      // 4e6: fload 39
      // 4e8: fastore
      // 4e9: aload 0
      // 4ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3453 ]
      // 4ed: lload 3
      // 4ee: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: iload 32
      // 4f5: bipush 4
      // 4f6: imul
      // 4f7: bipush 1
      // 4f8: iadd
      // 4f9: fload 40
      // 4fb: fastore
      // 4fc: aload 0
      // 4fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3454 ]
      // 500: lload 3
      // 501: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: iload 32
      // 508: bipush 4
      // 509: imul
      // 50a: bipush 2
      // 50b: iadd
      // 50c: fload 21
      // 50e: fastore
      // 50f: goto 516
      // 512: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 515: athrow
      // 516: aload 0
      // 517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3455 ]
      // 51a: lload 3
      // 51b: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: iload 32
      // 522: bipush 4
      // 523: imul
      // 524: bipush 3
      // 525: iadd
      // 526: fload 22
      // 528: fastore
      // 529: iinc 32 1
      // 52c: iinc 33 1
      // 52f: aload 20
      // 531: ifnull 273
      // 534: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3456 ]
      // 537: lload 3
      // 538: lcmp
      // 539: ifle 548
      // 53c: aload 0
      // 53d: iload 32
      // 53f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3457 ]
      // 542: lload 3
      // 543: invokedynamic J (Ljava/lang/Object;IJJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: return
   }

   private static float _/* $VF was: 2*/(Object[] var0) {
      float var2 = (Float)var0[0];
      byte var10 = (Boolean)var0[6];
      float var5 = (Float)var0[5];
      float var4 = (Float)var0[4];
      float var1 = (Float)var0[1];
      double var6 = (Double)var0[7];
      long var8 = (Long)var0[2];
      float var3 = (Float)var0[3];
      var8 = a ^ var8;
      long var10001 = (var8 ^ (long)Constants.cl<"c",3458>()) & (long)Constants.cl<"c",3459>();
      int var11 = (int)(var10001 >>> 48);
      long var12 = var10001 << 16 >>> 16;
      long var14 = (var8 ^ (long)Constants.cl<"c",3460>()) & (long)Constants.cl<"c",3461>();
      long var16 = (var8 ^ (long)Constants.cl<"c",3462>()) & (long)Constants.cl<"c",3463>();
      int var10000 = (char)var11;
      Object[] var10003 = new Object[]{null, var12};
      var10003[0] = var10000;
      Map var19 = b<"a">(var10003, (long)Constants.cl<"c",3464>(), var8);
      0Z[] var40 = 7G.1();
      Map var20 = b<"a">(new Object[]{var16}, (long)Constants.cl<"c",3465>(), var8);
      0Z[] var18 = var40;
      int var21 = 0;

      while (var21 < a<"a">((int)Constants.ci<"c",409>(), (long)Constants.cl<"c",3466>() ^ var8)) {
         boolean var22 = false;
         Iterator var23 = b<"é">(b<"a">(new Object[]{var14}, (long)Constants.cl<"c",3467>(), var8), (long)Constants.cl<"c",3468>(), var8);

         label171:
         while (true) {
            var10000 = b<"é">(var23, (long)Constants.cl<"c",3469>(), var8);

            label168: {
               while (true) {
                  if (var10000 != 0) {
                     String var24 = (String)b<"é">(var23, (long)Constants.cl<"c",3470>(), var8);
                     var42 = var18;
                     if (var8 >= (long)Constants.cl<"c",3471>() || var8 >= (long)Constants.cl<"c",3472>()) {
                        break label168;
                     }

                     int[] var25 = (int[])b<"é">(var19, var24, (long)Constants.cl<"c",3473>(), var8);
                     if (var18 != null) {
                        break;
                     }

                     int[] var26 = (int[])b<"é">(var20, var24, (long)Constants.cl<"c",3474>(), var8);

                     label162: {
                        try {
                           var43 = var25;
                           if ((long)Constants.cl<"c",3475>() <= var8 || var18 != null) {
                              break label162;
                           }

                           if (var25 == null) {
                              continue label171;
                           }
                        } catch (2Q var38) {
                           throw a(var38);
                        }

                        var43 = var26;
                     }

                     label154: {
                        label153: {
                           try {
                              if (var18 != null) {
                                 break label154;
                              }

                              if (var43 != null) {
                                 break label153;
                              }
                           } catch (2Q var37) {
                              throw a(var37);
                           }

                           if ((long)Constants.cl<"c",3476>() > var8) {
                              continue label171;
                           }
                        }

                        var43 = var25;
                     }

                     float var27 = (float)(var43[0] * var6);
                     float var28 = (float)(var25[1] * var6);
                     float var29 = (float)((var25[0] + var26[0]) * var6);
                     float var30 = (float)((var25[1] + var26[1]) * var6);

                     label182: {
                        label183: {
                           label142: {
                              try {
                                 var44 = var2;
                                 var47 = var29;
                                 if (var18 != null) {
                                    break label142;
                                 }

                                 float var49;
                                 var10000 = (var49 = var2 - var29) == 0.0F ? 0 : (var49 < 0.0F ? -1 : 1);
                                 if ((long)Constants.cl<"c",3477>() <= var8) {
                                    continue;
                                 }

                                 if (var10000 >= 0) {
                                    continue label171;
                                 }
                              } catch (2Q var36) {
                                 throw a(var36);
                              }

                              try {
                                 var44 = var2;
                                 if (var8 < (long)Constants.cl<"c",3478>()) {
                                    var48 = var3;
                                    if (var18 != null) {
                                       break label183;
                                    }

                                    var44 = var2 + var3;
                                 }

                                 var47 = var27;
                              } catch (2Q var35) {
                                 throw a(var35);
                              }
                           }

                           float var50;
                           var10000 = (var50 = var44 - var47) == 0.0F ? 0 : (var50 < 0.0F ? -1 : 1);
                           if (var8 >= (long)Constants.cl<"c",3479>()) {
                              continue;
                           }

                           if (var10000 <= 0) {
                              continue label171;
                           }

                           try {
                              var44 = var1;
                              if ((long)Constants.cl<"c",3480>() <= var8 || var18 != null) {
                                 break label182;
                              }

                              var48 = var30;
                           } catch (2Q var34) {
                              throw a(var34);
                           }
                        }

                        float var51;
                        var10000 = (var51 = var44 - var48) == 0.0F ? 0 : (var51 < 0.0F ? -1 : 1);
                        if ((long)Constants.cl<"c",3481>() <= var8) {
                           continue;
                        }

                        if (var10000 >= 0) {
                           continue label171;
                        }

                        var44 = var1 + var4;
                     }

                     label123: {
                        label122: {
                           try {
                              float var52;
                              var10000 = (var52 = var44 - var28) == 0.0F ? 0 : (var52 < 0.0F ? -1 : 1);
                              if ((long)Constants.cl<"c",3482>() < var8 || var18 != null) {
                                 break label123;
                              }

                              if (var10000 > 0) {
                                 break label122;
                              }
                           } catch (2Q var33) {
                              throw a(var33);
                           }

                           if ((long)Constants.cl<"c",3483>() >= var8) {
                              continue label171;
                           }
                        }

                        var10000 = var10;
                     }

                     label112: {
                        try {
                           if (var10000 != 0) {
                              var46 = var28 - var5 - var4;
                              break label112;
                           }
                        } catch (2Q var32) {
                           throw a(var32);
                        }

                        var46 = var30 + var5;
                     }

                     var1 = var46;
                     if (var8 <= (long)Constants.cl<"c",3484>()) {
                        var22 = true;
                        if (var18 == null) {
                           continue label171;
                        }
                     }
                  }

                  try {
                     if (!var22) {
                        return var1;
                     }
                  } catch (2Q var31) {
                     throw a(var31);
                  }

                  var21++;
                  break;
               }

               var42 = var18;
            }

            if (var42 != null) {
               return var1;
            }
            break;
         }
      }

      return var1;
   }

   void _/* $VF was: 6*/(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast net/minecraft/class_1799
      // 12: astore 8
      // 14: dup
      // 15: bipush 1
      // 16: aaload
      // 17: checkcast java/lang/String
      // 1a: astore 2
      // 1b: dup
      // 1c: bipush 0
      // 1d: aaload
      // 1e: checkcast java/lang/String
      // 21: astore 3
      // 22: dup
      // 23: bipush 5
      // 24: aaload
      // 25: checkcast java/lang/Long
      // 28: invokevirtual java/lang/Long.longValue ()J
      // 2b: lstore 6
      // 2d: pop
      // 2e: getstatic dev/krypton/1i.a J
      // 31: lload 4
      // 33: lxor
      // 34: lstore 4
      // 36: lload 4
      // 38: dup2
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3485 ]
      // 3c: lxor
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3486 ]
      // 40: land
      // 41: lstore 9
      // 43: dup2
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3487 ]
      // 47: lxor
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3488 ]
      // 4b: land
      // 4c: lstore 11
      // 4e: dup2
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3489 ]
      // 52: lxor
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3490 ]
      // 56: land
      // 57: lstore 13
      // 59: pop2
      // 5a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 5d: astore 15
      // 5f: aload 0
      // 60: aload 15
      // 62: ifnonnull 8d
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3491 ]
      // 68: lload 4
      // 6a: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: lload 9
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3492 ]
      // 74: lload 4
      // 76: invokedynamic é (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ifeq e2
      // 7e: goto 85
      // 81: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 84: athrow
      // 85: aload 0
      // 86: goto 8d
      // 89: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c: athrow
      // 8d: lload 11
      // 8f: aload 3
      // 90: aload 2
      // 91: aload 8
      // 93: lload 6
      // 95: bipush 5
      // 96: anewarray 4
      // 99: dup_x2
      // 9a: dup_x2
      // 9b: pop
      // 9c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f: bipush 4
      // a0: swap
      // a1: aastore
      // a2: dup_x1
      // a3: swap
      // a4: bipush 3
      // a5: swap
      // a6: aastore
      // a7: dup_x1
      // a8: swap
      // a9: bipush 2
      // aa: swap
      // ab: aastore
      // ac: dup_x1
      // ad: swap
      // ae: bipush 1
      // af: swap
      // b0: aastore
      // b1: dup_x2
      // b2: dup_x2
      // b3: pop
      // b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b7: bipush 0
      // b8: swap
      // b9: aastore
      // ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3493 ]
      // bd: lload 4
      // bf: invokedynamic a (Ljava/lang/Object;JJ)Ldev/krypton/5Q; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: lload 13
      // c6: bipush 2
      // c7: anewarray 4
      // ca: dup_x2
      // cb: dup_x2
      // cc: pop
      // cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d0: bipush 1
      // d1: swap
      // d2: aastore
      // d3: dup_x1
      // d4: swap
      // d5: bipush 0
      // d6: swap
      // d7: aastore
      // d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3494 ]
      // db: lload 4
      // dd: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: return
   }

   void _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 7
      // 004: aaload
      // 005: checkcast java/lang/Integer
      // 008: invokevirtual java/lang/Integer.intValue ()I
      // 00b: istore 10
      // 00d: dup
      // 00e: bipush 0
      // 00f: aaload
      // 010: checkcast dev/krypton/9f
      // 013: astore 5
      // 015: dup
      // 016: bipush 6
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 7
      // 021: dup
      // 022: bipush 4
      // 023: aaload
      // 024: checkcast java/lang/String
      // 027: astore 3
      // 028: dup
      // 029: bipush 1
      // 02a: aaload
      // 02b: checkcast java/lang/String
      // 02e: astore 2
      // 02f: dup
      // 030: bipush 3
      // 031: aaload
      // 032: checkcast java/lang/Integer
      // 035: invokevirtual java/lang/Integer.intValue ()I
      // 038: istore 4
      // 03a: dup
      // 03b: bipush 2
      // 03c: aaload
      // 03d: checkcast java/lang/Integer
      // 040: invokevirtual java/lang/Integer.intValue ()I
      // 043: istore 9
      // 045: dup
      // 046: bipush 5
      // 047: aaload
      // 048: checkcast net/minecraft/class_1799
      // 04b: astore 6
      // 04d: pop
      // 04e: iload 9
      // 050: i2l
      // 051: bipush 32
      // 053: lshl
      // 054: iload 4
      // 056: i2l
      // 057: bipush 40
      // 059: lshl
      // 05a: bipush 32
      // 05c: lushr
      // 05d: lor
      // 05e: iload 10
      // 060: i2l
      // 061: bipush 56
      // 063: lshl
      // 064: bipush 56
      // 066: lushr
      // 067: lor
      // 068: getstatic dev/krypton/1i.a J
      // 06b: lxor
      // 06c: lstore 11
      // 06e: lload 11
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3495 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3496 ]
      // 078: land
      // 079: lstore 13
      // 07b: dup2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3497 ]
      // 07f: lxor
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3498 ]
      // 083: land
      // 084: lstore 15
      // 086: dup2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3499 ]
      // 08a: lxor
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3500 ]
      // 08e: land
      // 08f: lstore 17
      // 091: pop2
      // 092: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 095: astore 19
      // 097: aload 0
      // 098: aload 19
      // 09a: ifnonnull 0c5
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3501 ]
      // 0a0: lload 11
      // 0a2: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: lload 15
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3502 ]
      // 0ac: lload 11
      // 0ae: invokedynamic é (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifeq 122
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bc: athrow
      // 0bd: aload 0
      // 0be: goto 0c5
      // 0c1: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c4: athrow
      // 0c5: lload 13
      // 0c7: aload 5
      // 0c9: aload 2
      // 0ca: aload 3
      // 0cb: aload 6
      // 0cd: lload 7
      // 0cf: bipush 6
      // 0d1: anewarray 4
      // 0d4: dup_x2
      // 0d5: dup_x2
      // 0d6: pop
      // 0d7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0da: bipush 5
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: bipush 4
      // 0e0: swap
      // 0e1: aastore
      // 0e2: dup_x1
      // 0e3: swap
      // 0e4: bipush 3
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: bipush 2
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3503 ]
      // 0fd: lload 11
      // 0ff: invokedynamic a (Ljava/lang/Object;JJ)Ldev/krypton/5Q; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: lload 17
      // 106: bipush 2
      // 107: anewarray 4
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 1
      // 111: swap
      // 112: aastore
      // 113: dup_x1
      // 114: swap
      // 115: bipush 0
      // 116: swap
      // 117: aastore
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3504 ]
      // 11b: lload 11
      // 11d: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: return
   }

   void _/* $VF was: 8*/(Object[] var1) {
      9f var6 = (9f)var1[1];
      String var3 = (String)var1[3];
      String var2 = (String)var1[2];
      class_1799 var7 = (class_1799)var1[4];
      long var4 = (Long)var1[5];
      long var8 = (Long)var1[0];
      var8 = a ^ var8;
      long var10 = (var8 ^ (long)Constants.cl<"c",3505>()) & (long)Constants.cl<"c",3506>();
      long var12 = (var8 ^ (long)Constants.cl<"c",3507>()) & (long)Constants.cl<"c",3508>();
      Object[] var10008 = new Object[]{null, var6, var2, var3, var7, var4};
      var10008[0] = var10;
      b<"é">(this, new Object[]{b<"a">(var10008, (long)Constants.cl<"c",3509>(), var8), var12}, (long)Constants.cl<"c",3510>(), var8);
   }

   void _/* $VF was: 0*/(Object[] param1) {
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
      // 04: checkcast dev/krypton/1L
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic dev/krypton/1i.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3511 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3512 ]
      // 23: land
      // 24: lstore 5
      // 26: dup2
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3513 ]
      // 2a: lxor
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3514 ]
      // 2e: land
      // 2f: lstore 7
      // 31: dup2
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3515 ]
      // 35: lxor
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3516 ]
      // 39: land
      // 3a: lstore 9
      // 3c: pop2
      // 3d: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 40: astore 11
      // 42: aload 0
      // 43: aload 11
      // 45: ifnonnull 6e
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3517 ]
      // 4b: lload 2
      // 4c: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: lload 7
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3518 ]
      // 56: lload 2
      // 57: invokedynamic é (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ifeq d6
      // 5f: goto 66
      // 62: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65: athrow
      // 66: aload 0
      // 67: goto 6e
      // 6a: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d: athrow
      // 6e: aload 4
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3519 ]
      // 73: lload 2
      // 74: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: aload 4
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3520 ]
      // 7e: lload 2
      // 7f: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 4
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3521 ]
      // 89: lload 2
      // 8a: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/9h; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: lload 5
      // 91: bipush 4
      // 92: anewarray 4
      // 95: dup_x2
      // 96: dup_x2
      // 97: pop
      // 98: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9b: bipush 3
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 2
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a8: bipush 1
      // a9: swap
      // aa: aastore
      // ab: dup_x1
      // ac: swap
      // ad: bipush 0
      // ae: swap
      // af: aastore
      // b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3522 ]
      // b3: lload 2
      // b4: invokedynamic a (Ljava/lang/Object;JJ)Ldev/krypton/5Q; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: lload 9
      // bb: bipush 2
      // bc: anewarray 4
      // bf: dup_x2
      // c0: dup_x2
      // c1: pop
      // c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c5: bipush 1
      // c6: swap
      // c7: aastore
      // c8: dup_x1
      // c9: swap
      // ca: bipush 0
      // cb: swap
      // cc: aastore
      // cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3523 ]
      // d0: lload 2
      // d1: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: return
   }

   void _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/25
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/1i.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3524 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3525 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3526 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3527 ]
      // 02e: land
      // 02f: lstore 7
      // 031: pop2
      // 032: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 035: astore 9
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3528 ]
      // 03a: lload 2
      // 03b: invokedynamic a (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 10
      // 042: aload 0
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3529 ]
      // 046: lload 2
      // 047: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: lload 5
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3530 ]
      // 051: lload 2
      // 052: invokedynamic é (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: aload 9
      // 059: ifnonnull 085
      // 05c: ifeq 10f
      // 05f: goto 066
      // 062: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 065: athrow
      // 066: lload 7
      // 068: bipush 1
      // 069: anewarray 4
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 072: bipush 0
      // 073: swap
      // 074: aastore
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3531 ]
      // 078: lload 2
      // 079: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: goto 085
      // 081: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 084: athrow
      // 085: aload 9
      // 087: ifnonnull 0ba
      // 08a: ifeq 10f
      // 08d: goto 094
      // 090: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: aload 4
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3532 ]
      // 099: lload 2
      // 09a: lcmp
      // 09b: ifle 0c7
      // 09e: aload 9
      // 0a0: ifnonnull 0c7
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a9: athrow
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3533 ]
      // 0ad: lload 2
      // 0ae: invokedynamic m (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b9: athrow
      // 0ba: bipush 1
      // 0bb: if_icmpne 10f
      // 0be: aload 4
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c6: athrow
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3534 ]
      // 0ca: lload 2
      // 0cb: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3535 ]
      // 0d3: lload 2
      // 0d4: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ifne 10f
      // 0dc: aload 10
      // 0de: aload 9
      // 0e0: ifnonnull 116
      // 0e3: goto 0ea
      // 0e6: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e9: athrow
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3536 ]
      // 0ed: lload 2
      // 0ee: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3537 ]
      // 0f6: lload 2
      // 0f7: invokedynamic µ (JJ)Ldev/krypton/2E; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3538 ]
      // 0ff: lload 2
      // 100: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: if_acmpne 114
      // 108: goto 10f
      // 10b: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10e: athrow
      // 10f: return
      // 110: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 113: athrow
      // 114: aload 10
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3539 ]
      // 119: lload 2
      // 11a: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3540 ]
      // 122: lload 2
      // 123: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: i2d
      // 129: dstore 11
      // 12b: aload 4
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3541 ]
      // 130: lload 2
      // 131: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3542 ]
      // 139: lload 2
      // 13a: invokedynamic é (Ljava/lang/Object;JJ)D bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: dload 11
      // 141: dmul
      // 142: d2f
      // 143: fstore 13
      // 145: aload 4
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3543 ]
      // 14a: lload 2
      // 14b: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3544 ]
      // 153: lload 2
      // 154: invokedynamic é (Ljava/lang/Object;JJ)D bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: dload 11
      // 15b: dmul
      // 15c: d2f
      // 15d: fstore 14
      // 15f: aload 0
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3545 ]
      // 163: lload 2
      // 164: invokedynamic m (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 0
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3546 ]
      // 16d: lload 2
      // 16e: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3547 ]
      // 176: lload 2
      // 177: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3548 ]
      // 17f: lload 2
      // 180: invokedynamic a (IIJJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: istore 15
      // 187: bipush 0
      // 188: istore 16
      // 18a: iload 16
      // 18c: iload 15
      // 18e: if_icmpge 298
      // 191: aload 0
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3549 ]
      // 195: lload 2
      // 196: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: iload 16
      // 19d: bipush 4
      // 19e: imul
      // 19f: faload
      // 1a0: fstore 17
      // 1a2: aload 9
      // 1a4: aload 0
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3550 ]
      // 1a8: lload 2
      // 1a9: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: iload 16
      // 1b0: bipush 4
      // 1b1: imul
      // 1b2: bipush 1
      // 1b3: iadd
      // 1b4: faload
      // 1b5: fstore 18
      // 1b7: aload 0
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3551 ]
      // 1bb: lload 2
      // 1bc: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: iload 16
      // 1c3: bipush 4
      // 1c4: imul
      // 1c5: bipush 2
      // 1c6: iadd
      // 1c7: faload
      // 1c8: fstore 19
      // 1ca: aload 0
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3552 ]
      // 1ce: lload 2
      // 1cf: invokedynamic m (Ljava/lang/Object;JJ)[F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: iload 16
      // 1d6: bipush 4
      // 1d7: imul
      // 1d8: bipush 3
      // 1d9: iadd
      // 1da: faload
      // 1db: fstore 20
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3553 ]
      // 1e0: lload 2
      // 1e1: lcmp
      // 1e2: ifle 295
      // 1e5: ifnonnull 293
      // 1e8: fload 13
      // 1ea: fload 17
      // 1ec: fcmpl
      // 1ed: iflt 290
      // 1f0: goto 1f7
      // 1f3: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f6: athrow
      // 1f7: fload 13
      // 1f9: fload 17
      // 1fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3554 ]
      // 1fe: lload 2
      // 1ff: lcmp
      // 200: iflt 23c
      // 203: aload 9
      // 205: ifnonnull 23c
      // 208: goto 20f
      // 20b: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 20e: athrow
      // 20f: fload 19
      // 211: fadd
      // 212: fcmpg
      // 213: ifgt 290
      // 216: goto 21d
      // 219: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21c: athrow
      // 21d: fload 14
      // 21f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3555 ]
      // 222: lload 2
      // 223: lcmp
      // 224: ifle 249
      // 227: aload 9
      // 229: ifnonnull 249
      // 22c: goto 233
      // 22f: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 232: athrow
      // 233: fload 18
      // 235: goto 23c
      // 238: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23b: athrow
      // 23c: fcmpl
      // 23d: iflt 290
      // 240: fload 14
      // 242: goto 249
      // 245: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 248: athrow
      // 249: fload 18
      // 24b: fload 20
      // 24d: fadd
      // 24e: fcmpg
      // 24f: ifgt 290
      // 252: aload 0
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3556 ]
      // 256: lload 2
      // 257: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: iload 16
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3557 ]
      // 261: lload 2
      // 262: invokedynamic é (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: checkcast dev/krypton/5Q
      // 26a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 410 ]
      // 26d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3558 ]
      // 270: lload 2
      // 271: lxor
      // 272: invokedynamic a (IJ)I bsm=dev/krypton/1i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3559 ]
      // 27a: lload 2
      // 27b: invokedynamic J (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: aload 4
      // 282: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3560 ]
      // 285: lload 2
      // 286: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: return
      // 28c: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28f: athrow
      // 290: iinc 16 1
      // 293: aload 9
      // 295: ifnull 18a
      // 298: return
   }

   private void _/* $VF was: 9*/(Object[] param1) {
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
      // 04: checkcast dev/krypton/5Q
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic dev/krypton/1i.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3561 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3562 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2a: astore 7
      // 2c: aload 0
      // 2d: aload 7
      // 2f: ifnonnull 81
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3563 ]
      // 35: lload 2
      // 36: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3564 ]
      // 3e: lload 2
      // 3f: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: bipush 5
      // 45: if_icmpge 79
      // 48: goto 4f
      // 4b: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e: athrow
      // 4f: aload 0
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3565 ]
      // 53: lload 2
      // 54: lcmp
      // 55: iflt 97
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3566 ]
      // 5b: lload 2
      // 5c: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 4
      // 63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3567 ]
      // 66: lload 2
      // 67: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: pop
      // 6d: aload 7
      // 6f: ifnull 96
      // 72: goto 79
      // 75: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78: athrow
      // 79: aload 0
      // 7a: goto 81
      // 7d: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 80: athrow
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3568 ]
      // 84: lload 2
      // 85: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: aload 4
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3569 ]
      // 8f: lload 2
      // 90: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: pop
      // 96: aload 0
      // 97: lload 5
      // 99: aload 4
      // 9b: bipush 2
      // 9c: anewarray 4
      // 9f: dup_x1
      // a0: swap
      // a1: bipush 1
      // a2: swap
      // a3: aastore
      // a4: dup_x2
      // a5: dup_x2
      // a6: pop
      // a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3570 ]
      // b0: lload 2
      // b1: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: return
   }

   private void _/* $VF was: 5*/(Object[] param1) {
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
      // 04: checkcast dev/krypton/5Q
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic dev/krypton/1i.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3571 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3572 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2a: astore 7
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3573 ]
      // 2f: lload 2
      // 30: invokedynamic a (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: astore 8
      // 37: aload 0
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3574 ]
      // 3b: lload 2
      // 3c: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: lload 5
      // 43: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3575 ]
      // 46: lload 2
      // 47: invokedynamic é (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq 64
      // 4f: aload 8
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3576 ]
      // 54: lload 2
      // 55: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1144; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifnonnull 69
      // 5d: goto 64
      // 60: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 63: athrow
      // 64: return
      // 65: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 4
      // 6b: aload 7
      // 6d: ifnonnull b0
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3577 ]
      // 73: lload 2
      // 74: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/9f; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifnull 9e
      // 7c: goto 83
      // 7f: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 82: athrow
      // 83: aload 4
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3578 ]
      // 88: lload 2
      // 89: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/9f; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3579 ]
      // 91: lload 2
      // 92: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_3414; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: goto b3
      // 9a: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9d: athrow
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3580 ]
      // a1: lload 2
      // a2: invokedynamic µ (JJ)Lnet/minecraft/class_6880$class_6883; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3581 ]
      // aa: lload 2
      // ab: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: checkcast net/minecraft/class_3414
      // b3: astore 9
      // b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3582 ]
      // b8: lload 2
      // b9: lcmp
      // ba: iflt e8
      // bd: aload 9
      // bf: ifnull ef
      // c2: aload 8
      // c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3583 ]
      // c7: lload 2
      // c8: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1144; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: aload 9
      // cf: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 17 ]
      // d2: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 18 ]
      // d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3584 ]
      // d8: lload 2
      // d9: invokedynamic a (Ljava/lang/Object;FFJJ)Lnet/minecraft/class_1109; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3585 ]
      // e1: lload 2
      // e2: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1140$class_11518; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: pop
      // e8: goto ef
      // eb: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ee: athrow
      // ef: return
   }

   private void _F/* $VF was: 3F*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/1i.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3586 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3587 ]
      // 1b: land
      // 1c: dup2
      // 1d: bipush 48
      // 1f: lushr
      // 20: l2i
      // 21: istore 4
      // 23: dup2
      // 24: bipush 16
      // 26: lshl
      // 27: bipush 32
      // 29: lushr
      // 2a: l2i
      // 2b: istore 5
      // 2d: dup2
      // 2e: bipush 48
      // 30: lshl
      // 31: bipush 48
      // 33: lushr
      // 34: l2i
      // 35: istore 6
      // 37: pop2
      // 38: pop2
      // 39: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 3c: astore 7
      // 3e: aload 0
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3588 ]
      // 42: lload 2
      // 43: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3589 ]
      // 4b: lload 2
      // 4c: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: bipush 1
      // 52: isub
      // 53: istore 8
      // 55: iload 8
      // 57: iflt e3
      // 5a: aload 0
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3590 ]
      // 5e: lload 2
      // 5f: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: iload 8
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3591 ]
      // 69: lload 2
      // 6a: invokedynamic é (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 7
      // 71: ifnonnull da
      // 74: checkcast dev/krypton/5Q
      // 77: aload 0
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3592 ]
      // 7b: lload 2
      // 7c: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: iload 4
      // 83: i2s
      // 84: swap
      // 85: iload 5
      // 87: swap
      // 88: iload 6
      // 8a: bipush 4
      // 8b: anewarray 4
      // 8e: dup_x1
      // 8f: swap
      // 90: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 93: bipush 3
      // 94: swap
      // 95: aastore
      // 96: dup_x1
      // 97: swap
      // 98: bipush 2
      // 99: swap
      // 9a: aastore
      // 9b: dup_x1
      // 9c: swap
      // 9d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a0: bipush 1
      // a1: swap
      // a2: aastore
      // a3: dup_x1
      // a4: swap
      // a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a8: bipush 0
      // a9: swap
      // aa: aastore
      // ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3593 ]
      // ae: lload 2
      // af: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ifeq db
      // b7: goto be
      // ba: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bd: athrow
      // be: aload 0
      // bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3594 ]
      // c2: lload 2
      // c3: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: iload 8
      // ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3595 ]
      // cd: lload 2
      // ce: invokedynamic é (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: goto da
      // d6: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d9: athrow
      // da: pop
      // db: iinc 8 -1
      // de: aload 7
      // e0: ifnull 55
      // e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3596 ]
      // e6: lload 2
      // e7: lcmp
      // e8: iflt de
      // eb: return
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
      // 004: checkcast dev/krypton/6n
      // 007: astore 4
      // 009: dup
      // 00a: bipush 7
      // 00c: aaload
      // 00d: checkcast java/lang/Long
      // 010: invokevirtual java/lang/Long.longValue ()J
      // 013: lstore 2
      // 014: dup
      // 015: bipush 6
      // 017: aaload
      // 018: checkcast java/lang/Float
      // 01b: invokevirtual java/lang/Float.floatValue ()F
      // 01e: fstore 11
      // 020: dup
      // 021: bipush 5
      // 022: aaload
      // 023: checkcast java/lang/Float
      // 026: invokevirtual java/lang/Float.floatValue ()F
      // 029: fstore 9
      // 02b: dup
      // 02c: bipush 8
      // 02e: aaload
      // 02f: checkcast java/lang/Float
      // 032: invokevirtual java/lang/Float.floatValue ()F
      // 035: fstore 5
      // 037: dup
      // 038: bipush 2
      // 039: aaload
      // 03a: checkcast dev/krypton/5Q
      // 03d: astore 6
      // 03f: dup
      // 040: bipush 3
      // 041: aaload
      // 042: checkcast java/lang/Float
      // 045: invokevirtual java/lang/Float.floatValue ()F
      // 048: fstore 7
      // 04a: dup
      // 04b: bipush 4
      // 04c: aaload
      // 04d: checkcast java/lang/Float
      // 050: invokevirtual java/lang/Float.floatValue ()F
      // 053: fstore 8
      // 055: pop
      // 056: getstatic dev/krypton/1i.a J
      // 059: lload 2
      // 05a: lxor
      // 05b: lstore 2
      // 05c: lload 2
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3597 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3598 ]
      // 065: land
      // 066: lstore 12
      // 068: dup2
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3599 ]
      // 06c: lxor
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3600 ]
      // 070: land
      // 071: lstore 14
      // 073: dup2
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3601 ]
      // 077: lxor
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3602 ]
      // 07b: land
      // 07c: dup2
      // 07d: bipush 16
      // 07f: lushr
      // 080: lstore 16
      // 082: dup2
      // 083: bipush 48
      // 085: lshl
      // 086: bipush 48
      // 088: lushr
      // 089: l2i
      // 08a: istore 18
      // 08c: pop2
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3603 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3604 ]
      // 095: land
      // 096: lstore 19
      // 098: dup2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3605 ]
      // 09c: lxor
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3606 ]
      // 0a0: land
      // 0a1: lstore 21
      // 0a3: dup2
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3607 ]
      // 0a7: lxor
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3608 ]
      // 0ab: land
      // 0ac: lstore 23
      // 0ae: dup2
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3609 ]
      // 0b2: lxor
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3610 ]
      // 0b6: land
      // 0b7: lstore 25
      // 0b9: dup2
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3611 ]
      // 0bd: lxor
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3612 ]
      // 0c1: land
      // 0c2: lstore 27
      // 0c4: dup2
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3613 ]
      // 0c8: lxor
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3614 ]
      // 0cc: land
      // 0cd: lstore 29
      // 0cf: dup2
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3615 ]
      // 0d3: lxor
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3616 ]
      // 0d7: land
      // 0d8: lstore 31
      // 0da: dup2
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3617 ]
      // 0de: lxor
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3618 ]
      // 0e2: land
      // 0e3: lstore 33
      // 0e5: dup2
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3619 ]
      // 0e9: lxor
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3620 ]
      // 0ed: land
      // 0ee: lstore 35
      // 0f0: dup2
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3621 ]
      // 0f4: lxor
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3622 ]
      // 0f8: land
      // 0f9: lstore 37
      // 0fb: dup2
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3623 ]
      // 0ff: lxor
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3624 ]
      // 103: land
      // 104: lstore 39
      // 106: dup2
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3625 ]
      // 10a: lxor
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3626 ]
      // 10e: land
      // 10f: lstore 41
      // 111: dup2
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3627 ]
      // 115: lxor
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3628 ]
      // 119: land
      // 11a: lstore 43
      // 11c: pop2
      // 11d: fload 7
      // 11f: f2d
      // 120: lload 33
      // 122: dup2_x2
      // 123: pop2
      // 124: fload 8
      // 126: f2d
      // 127: fload 7
      // 129: fload 9
      // 12b: fadd
      // 12c: f2d
      // 12d: fload 8
      // 12f: fload 11
      // 131: fadd
      // 132: f2d
      // 133: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 190 ]
      // 136: aload 0
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3629 ]
      // 13a: lload 2
      // 13b: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: lload 29
      // 142: bipush 1
      // 143: anewarray 4
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3630 ]
      // 152: lload 2
      // 153: invokedynamic a (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: lload 19
      // 15a: bipush 2
      // 15b: anewarray 4
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 164: bipush 1
      // 165: swap
      // 166: aastore
      // 167: dup_x1
      // 168: swap
      // 169: bipush 0
      // 16a: swap
      // 16b: aastore
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3631 ]
      // 16f: lload 2
      // 170: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: fload 5
      // 177: f2d
      // 178: bipush 8
      // 17a: anewarray 4
      // 17d: dup_x2
      // 17e: dup_x2
      // 17f: pop
      // 180: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 183: bipush 7
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: bipush 6
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 193: bipush 5
      // 194: swap
      // 195: aastore
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 19c: bipush 4
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x2
      // 1a0: dup_x2
      // 1a1: pop
      // 1a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a5: bipush 3
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x2
      // 1a9: dup_x2
      // 1aa: pop
      // 1ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ae: bipush 2
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x2
      // 1b2: dup_x2
      // 1b3: pop
      // 1b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b7: bipush 1
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3632 ]
      // 1c6: lload 2
      // 1c7: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 1cf: fload 7
      // 1d1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 19 ]
      // 1d4: fadd
      // 1d5: fstore 46
      // 1d7: fload 8
      // 1d9: fload 11
      // 1db: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 20 ]
      // 1de: fdiv
      // 1df: fadd
      // 1e0: fstore 47
      // 1e2: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 21 ]
      // 1e5: fstore 48
      // 1e7: fload 46
      // 1e9: fload 48
      // 1eb: fsub
      // 1ec: f2d
      // 1ed: fload 47
      // 1ef: fload 48
      // 1f1: fsub
      // 1f2: f2d
      // 1f3: fload 46
      // 1f5: fload 48
      // 1f7: fadd
      // 1f8: f2d
      // 1f9: fload 47
      // 1fb: fload 48
      // 1fd: fadd
      // 1fe: f2d
      // 1ff: fload 48
      // 201: f2d
      // 202: fload 48
      // 204: f2d
      // 205: fload 48
      // 207: f2d
      // 208: lload 43
      // 20a: dup2_x2
      // 20b: pop2
      // 20c: fload 48
      // 20e: f2d
      // 20f: aload 6
      // 211: fload 5
      // 213: lload 25
      // 215: bipush 2
      // 216: anewarray 4
      // 219: dup_x2
      // 21a: dup_x2
      // 21b: pop
      // 21c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21f: bipush 1
      // 220: swap
      // 221: aastore
      // 222: dup_x1
      // 223: swap
      // 224: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 227: bipush 0
      // 228: swap
      // 229: aastore
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3633 ]
      // 22d: lload 2
      // 22e: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3634 ]
      // 236: lload 2
      // 237: invokedynamic µ (JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3635 ]
      // 23f: lload 2
      // 240: invokedynamic µ (JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 191 ]
      // 248: bipush 0
      // 249: bipush 14
      // 24b: anewarray 4
      // 24e: dup_x1
      // 24f: swap
      // 250: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 253: bipush 13
      // 255: swap
      // 256: aastore
      // 257: dup_x2
      // 258: dup_x2
      // 259: pop
      // 25a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 25d: bipush 12
      // 25f: swap
      // 260: aastore
      // 261: dup_x1
      // 262: swap
      // 263: bipush 11
      // 265: swap
      // 266: aastore
      // 267: dup_x1
      // 268: swap
      // 269: bipush 10
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x1
      // 26e: swap
      // 26f: bipush 9
      // 271: swap
      // 272: aastore
      // 273: dup_x2
      // 274: dup_x2
      // 275: pop
      // 276: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 279: bipush 8
      // 27b: swap
      // 27c: aastore
      // 27d: dup_x2
      // 27e: dup_x2
      // 27f: pop
      // 280: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 283: bipush 7
      // 285: swap
      // 286: aastore
      // 287: dup_x2
      // 288: dup_x2
      // 289: pop
      // 28a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28d: bipush 6
      // 28f: swap
      // 290: aastore
      // 291: dup_x2
      // 292: dup_x2
      // 293: pop
      // 294: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 297: bipush 5
      // 298: swap
      // 299: aastore
      // 29a: dup_x2
      // 29b: dup_x2
      // 29c: pop
      // 29d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a0: bipush 4
      // 2a1: swap
      // 2a2: aastore
      // 2a3: dup_x2
      // 2a4: dup_x2
      // 2a5: pop
      // 2a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a9: bipush 3
      // 2aa: swap
      // 2ab: aastore
      // 2ac: dup_x2
      // 2ad: dup_x2
      // 2ae: pop
      // 2af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b2: bipush 2
      // 2b3: swap
      // 2b4: aastore
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2bb: bipush 1
      // 2bc: swap
      // 2bd: aastore
      // 2be: dup_x2
      // 2bf: dup_x2
      // 2c0: pop
      // 2c1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c4: bipush 0
      // 2c5: swap
      // 2c6: aastore
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3636 ]
      // 2ca: lload 2
      // 2cb: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3637 ]
      // 2d3: lload 2
      // 2d4: invokedynamic a (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: astore 49
      // 2db: astore 45
      // 2dd: aload 49
      // 2df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3638 ]
      // 2e2: lload 2
      // 2e3: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3639 ]
      // 2eb: lload 2
      // 2ec: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: i2d
      // 2f2: dstore 50
      // 2f4: fload 46
      // 2f6: f2d
      // 2f7: dload 50
      // 2f9: ddiv
      // 2fa: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 192 ]
      // 2fd: dsub
      // 2fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3640 ]
      // 301: lload 2
      // 302: invokedynamic a (DJJ)J bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: l2i
      // 308: istore 52
      // 30a: fload 47
      // 30c: f2d
      // 30d: dload 50
      // 30f: ddiv
      // 310: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 193 ]
      // 313: dsub
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3641 ]
      // 317: lload 2
      // 318: invokedynamic a (DJJ)J bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: l2i
      // 31e: istore 53
      // 320: lload 35
      // 322: bipush 1
      // 323: anewarray 4
      // 326: dup_x2
      // 327: dup_x2
      // 328: pop
      // 329: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32c: bipush 0
      // 32d: swap
      // 32e: aastore
      // 32f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3642 ]
      // 332: lload 2
      // 333: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: aload 1
      // 339: bipush 1
      // 33a: aaload
      // 33b: checkcast net/minecraft/class_332
      // 33e: aload 6
      // 340: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3643 ]
      // 343: lload 2
      // 344: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: iload 52
      // 34b: iload 53
      // 34d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3644 ]
      // 350: lload 2
      // 351: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: lload 37
      // 358: bipush 1
      // 359: anewarray 4
      // 35c: dup_x2
      // 35d: dup_x2
      // 35e: pop
      // 35f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 362: bipush 0
      // 363: swap
      // 364: aastore
      // 365: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3645 ]
      // 368: lload 2
      // 369: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: fload 9
      // 370: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 22 ]
      // 373: fsub
      // 374: fstore 54
      // 376: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 23 ]
      // 379: fstore 55
      // 37b: fload 7
      // 37d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 24 ]
      // 380: fadd
      // 381: fstore 56
      // 383: fload 8
      // 385: fload 11
      // 387: fadd
      // 388: fload 55
      // 38a: fsub
      // 38b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 25 ]
      // 38e: fsub
      // 38f: fstore 57
      // 391: aload 0
      // 392: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3646 ]
      // 395: lload 2
      // 396: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: lload 12
      // 39d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 411 ]
      // 3a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3647 ]
      // 3a3: lload 2
      // 3a4: lxor
      // 3a5: invokedynamic a (IJ)I bsm=dev/krypton/1i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 412 ]
      // 3ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3648 ]
      // 3b0: lload 2
      // 3b1: lxor
      // 3b2: invokedynamic a (IJ)I bsm=dev/krypton/1i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 413 ]
      // 3ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3649 ]
      // 3bd: lload 2
      // 3be: lxor
      // 3bf: invokedynamic a (IJ)I bsm=dev/krypton/1i.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 26 ]
      // 3c7: fload 5
      // 3c9: fmul
      // 3ca: f2i
      // 3cb: bipush 5
      // 3cc: anewarray 4
      // 3cf: dup_x1
      // 3d0: swap
      // 3d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3d4: bipush 4
      // 3d5: swap
      // 3d6: aastore
      // 3d7: dup_x1
      // 3d8: swap
      // 3d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3dc: bipush 3
      // 3dd: swap
      // 3de: aastore
      // 3df: dup_x1
      // 3e0: swap
      // 3e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e4: bipush 2
      // 3e5: swap
      // 3e6: aastore
      // 3e7: dup_x1
      // 3e8: swap
      // 3e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3ec: bipush 1
      // 3ed: swap
      // 3ee: aastore
      // 3ef: dup_x2
      // 3f0: dup_x2
      // 3f1: pop
      // 3f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f5: bipush 0
      // 3f6: swap
      // 3f7: aastore
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3650 ]
      // 3fb: lload 2
      // 3fc: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: fload 56
      // 403: f2d
      // 404: fload 57
      // 406: f2d
      // 407: lload 16
      // 409: dup2_x2
      // 40a: pop2
      // 40b: fload 56
      // 40d: fload 54
      // 40f: fadd
      // 410: f2d
      // 411: fload 57
      // 413: fload 55
      // 415: fadd
      // 416: f2d
      // 417: iload 18
      // 419: i2s
      // 41a: dup_x2
      // 41b: pop
      // 41c: fload 55
      // 41e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 27 ]
      // 421: fdiv
      // 422: f2d
      // 423: bipush 8
      // 425: anewarray 4
      // 428: dup_x2
      // 429: dup_x2
      // 42a: pop
      // 42b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 42e: bipush 7
      // 430: swap
      // 431: aastore
      // 432: dup_x2
      // 433: dup_x2
      // 434: pop
      // 435: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 438: bipush 6
      // 43a: swap
      // 43b: aastore
      // 43c: dup_x1
      // 43d: swap
      // 43e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 441: bipush 5
      // 442: swap
      // 443: aastore
      // 444: dup_x2
      // 445: dup_x2
      // 446: pop
      // 447: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 44a: bipush 4
      // 44b: swap
      // 44c: aastore
      // 44d: dup_x2
      // 44e: dup_x2
      // 44f: pop
      // 450: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 453: bipush 3
      // 454: swap
      // 455: aastore
      // 456: dup_x2
      // 457: dup_x2
      // 458: pop
      // 459: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45c: bipush 2
      // 45d: swap
      // 45e: aastore
      // 45f: dup_x2
      // 460: dup_x2
      // 461: pop
      // 462: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 465: bipush 1
      // 466: swap
      // 467: aastore
      // 468: dup_x1
      // 469: swap
      // 46a: bipush 0
      // 46b: swap
      // 46c: aastore
      // 46d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3651 ]
      // 470: lload 2
      // 471: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 476: fload 54
      // 478: aload 6
      // 47a: aload 0
      // 47b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3652 ]
      // 47e: lload 2
      // 47f: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: lload 31
      // 486: bipush 2
      // 487: anewarray 4
      // 48a: dup_x2
      // 48b: dup_x2
      // 48c: pop
      // 48d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 490: bipush 1
      // 491: swap
      // 492: aastore
      // 493: dup_x1
      // 494: swap
      // 495: bipush 0
      // 496: swap
      // 497: aastore
      // 498: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3653 ]
      // 49b: lload 2
      // 49c: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: fmul
      // 4a2: fstore 58
      // 4a4: fload 58
      // 4a6: aload 45
      // 4a8: ifnonnull 56b
      // 4ab: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 28 ]
      // 4ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3654 ]
      // 4b1: lload 2
      // 4b2: lcmp
      // 4b3: iflt 56a
      // 4b6: fcmpl
      // 4b7: ifle 561
      // 4ba: goto 4c1
      // 4bd: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c0: athrow
      // 4c1: aload 6
      // 4c3: lload 23
      // 4c5: fload 5
      // 4c7: bipush 2
      // 4c8: anewarray 4
      // 4cb: dup_x1
      // 4cc: swap
      // 4cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4d0: bipush 1
      // 4d1: swap
      // 4d2: aastore
      // 4d3: dup_x2
      // 4d4: dup_x2
      // 4d5: pop
      // 4d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d9: bipush 0
      // 4da: swap
      // 4db: aastore
      // 4dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3655 ]
      // 4df: lload 2
      // 4e0: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: fload 56
      // 4e7: f2d
      // 4e8: fload 57
      // 4ea: f2d
      // 4eb: lload 16
      // 4ed: dup2_x2
      // 4ee: pop2
      // 4ef: fload 56
      // 4f1: fload 58
      // 4f3: fadd
      // 4f4: f2d
      // 4f5: fload 57
      // 4f7: fload 55
      // 4f9: fadd
      // 4fa: f2d
      // 4fb: iload 18
      // 4fd: i2s
      // 4fe: dup_x2
      // 4ff: pop
      // 500: fload 55
      // 502: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 29 ]
      // 505: fdiv
      // 506: f2d
      // 507: bipush 8
      // 509: anewarray 4
      // 50c: dup_x2
      // 50d: dup_x2
      // 50e: pop
      // 50f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 512: bipush 7
      // 514: swap
      // 515: aastore
      // 516: dup_x2
      // 517: dup_x2
      // 518: pop
      // 519: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 51c: bipush 6
      // 51e: swap
      // 51f: aastore
      // 520: dup_x1
      // 521: swap
      // 522: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 525: bipush 5
      // 526: swap
      // 527: aastore
      // 528: dup_x2
      // 529: dup_x2
      // 52a: pop
      // 52b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 52e: bipush 4
      // 52f: swap
      // 530: aastore
      // 531: dup_x2
      // 532: dup_x2
      // 533: pop
      // 534: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 537: bipush 3
      // 538: swap
      // 539: aastore
      // 53a: dup_x2
      // 53b: dup_x2
      // 53c: pop
      // 53d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 540: bipush 2
      // 541: swap
      // 542: aastore
      // 543: dup_x2
      // 544: dup_x2
      // 545: pop
      // 546: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 549: bipush 1
      // 54a: swap
      // 54b: aastore
      // 54c: dup_x1
      // 54d: swap
      // 54e: bipush 0
      // 54f: swap
      // 550: aastore
      // 551: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3656 ]
      // 554: lload 2
      // 555: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: goto 561
      // 55d: invokestatic dev/krypton/1i.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 560: athrow
      // 561: fload 9
      // 563: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 30 ]
      // 566: fsub
      // 567: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 31 ]
      // 56a: fsub
      // 56b: fstore 59
      // 56d: aload 6
      // 56f: lload 41
      // 571: bipush 1
      // 572: anewarray 4
      // 575: dup_x2
      // 576: dup_x2
      // 577: pop
      // 578: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 57b: bipush 0
      // 57c: swap
      // 57d: aastore
      // 57e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3657 ]
      // 581: lload 2
      // 582: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 587: aload 6
      // 589: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3658 ]
      // 58c: lload 2
      // 58d: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: aload 6
      // 594: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3659 ]
      // 597: lload 2
      // 598: invokedynamic m (Ljava/lang/Object;JJ)D bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: fload 7
      // 59f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 32 ]
      // 5a2: fadd
      // 5a3: lload 39
      // 5a5: dup2_x1
      // 5a6: pop2
      // 5a7: fload 8
      // 5a9: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 33 ]
      // 5ac: fadd
      // 5ad: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 34 ]
      // 5b0: fload 59
      // 5b2: aload 0
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3660 ]
      // 5b6: lload 2
      // 5b7: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: aload 4
      // 5be: lload 27
      // 5c0: bipush 1
      // 5c1: anewarray 4
      // 5c4: dup_x2
      // 5c5: dup_x2
      // 5c6: pop
      // 5c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ca: bipush 0
      // 5cb: swap
      // 5cc: aastore
      // 5cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3661 ]
      // 5d0: lload 2
      // 5d1: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: lload 19
      // 5d8: bipush 2
      // 5d9: anewarray 4
      // 5dc: dup_x2
      // 5dd: dup_x2
      // 5de: pop
      // 5df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e2: bipush 1
      // 5e3: swap
      // 5e4: aastore
      // 5e5: dup_x1
      // 5e6: swap
      // 5e7: bipush 0
      // 5e8: swap
      // 5e9: aastore
      // 5ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3662 ]
      // 5ed: lload 2
      // 5ee: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 35 ]
      // 5f6: fload 5
      // 5f8: fmul
      // 5f9: f2i
      // 5fa: lload 21
      // 5fc: dup2_x1
      // 5fd: pop2
      // 5fe: bipush 2
      // 5ff: anewarray 4
      // 602: dup_x1
      // 603: swap
      // 604: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 607: bipush 1
      // 608: swap
      // 609: aastore
      // 60a: dup_x2
      // 60b: dup_x2
      // 60c: pop
      // 60d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 610: bipush 0
      // 611: swap
      // 612: aastore
      // 613: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3663 ]
      // 616: lload 2
      // 617: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61c: bipush 8
      // 61e: anewarray 4
      // 621: dup_x1
      // 622: swap
      // 623: bipush 7
      // 625: swap
      // 626: aastore
      // 627: dup_x1
      // 628: swap
      // 629: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 62c: bipush 6
      // 62e: swap
      // 62f: aastore
      // 630: dup_x1
      // 631: swap
      // 632: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 635: bipush 5
      // 636: swap
      // 637: aastore
      // 638: dup_x1
      // 639: swap
      // 63a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 63d: bipush 4
      // 63e: swap
      // 63f: aastore
      // 640: dup_x1
      // 641: swap
      // 642: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 645: bipush 3
      // 646: swap
      // 647: aastore
      // 648: dup_x2
      // 649: dup_x2
      // 64a: pop
      // 64b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64e: bipush 2
      // 64f: swap
      // 650: aastore
      // 651: dup_x2
      // 652: dup_x2
      // 653: pop
      // 654: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 657: bipush 1
      // 658: swap
      // 659: aastore
      // 65a: dup_x1
      // 65b: swap
      // 65c: bipush 0
      // 65d: swap
      // 65e: aastore
      // 65f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3664 ]
      // 662: lload 2
      // 663: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 668: aload 6
      // 66a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3665 ]
      // 66d: lload 2
      // 66e: invokedynamic m (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 673: aload 6
      // 675: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3666 ]
      // 678: lload 2
      // 679: invokedynamic m (Ljava/lang/Object;JJ)D bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: fload 7
      // 680: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 36 ]
      // 683: fadd
      // 684: lload 39
      // 686: dup2_x1
      // 687: pop2
      // 688: fload 8
      // 68a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 37 ]
      // 68d: fadd
      // 68e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 38 ]
      // 691: fload 59
      // 693: aload 0
      // 694: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3667 ]
      // 697: lload 2
      // 698: invokedynamic m (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69d: aload 4
      // 69f: lload 14
      // 6a1: bipush 1
      // 6a2: anewarray 4
      // 6a5: dup_x2
      // 6a6: dup_x2
      // 6a7: pop
      // 6a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ab: bipush 0
      // 6ac: swap
      // 6ad: aastore
      // 6ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3668 ]
      // 6b1: lload 2
      // 6b2: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b7: lload 19
      // 6b9: bipush 2
      // 6ba: anewarray 4
      // 6bd: dup_x2
      // 6be: dup_x2
      // 6bf: pop
      // 6c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c3: bipush 1
      // 6c4: swap
      // 6c5: aastore
      // 6c6: dup_x1
      // 6c7: swap
      // 6c8: bipush 0
      // 6c9: swap
      // 6ca: aastore
      // 6cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3669 ]
      // 6ce: lload 2
      // 6cf: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 39 ]
      // 6d7: fload 5
      // 6d9: fmul
      // 6da: f2i
      // 6db: lload 21
      // 6dd: dup2_x1
      // 6de: pop2
      // 6df: bipush 2
      // 6e0: anewarray 4
      // 6e3: dup_x1
      // 6e4: swap
      // 6e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6e8: bipush 1
      // 6e9: swap
      // 6ea: aastore
      // 6eb: dup_x2
      // 6ec: dup_x2
      // 6ed: pop
      // 6ee: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6f1: bipush 0
      // 6f2: swap
      // 6f3: aastore
      // 6f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3670 ]
      // 6f7: lload 2
      // 6f8: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fd: bipush 8
      // 6ff: anewarray 4
      // 702: dup_x1
      // 703: swap
      // 704: bipush 7
      // 706: swap
      // 707: aastore
      // 708: dup_x1
      // 709: swap
      // 70a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 70d: bipush 6
      // 70f: swap
      // 710: aastore
      // 711: dup_x1
      // 712: swap
      // 713: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 716: bipush 5
      // 717: swap
      // 718: aastore
      // 719: dup_x1
      // 71a: swap
      // 71b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 71e: bipush 4
      // 71f: swap
      // 720: aastore
      // 721: dup_x1
      // 722: swap
      // 723: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 726: bipush 3
      // 727: swap
      // 728: aastore
      // 729: dup_x2
      // 72a: dup_x2
      // 72b: pop
      // 72c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 72f: bipush 2
      // 730: swap
      // 731: aastore
      // 732: dup_x2
      // 733: dup_x2
      // 734: pop
      // 735: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 738: bipush 1
      // 739: swap
      // 73a: aastore
      // 73b: dup_x1
      // 73c: swap
      // 73d: bipush 0
      // 73e: swap
      // 73f: aastore
      // 740: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 3671 ]
      // 743: lload 2
      // 744: invokedynamic a (Ljava/lang/Object;JJ)V bsm=dev/krypton/1i.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 749: return
   }

   private static void _/* $VF was: 3*/(Object[] var0) {
      float var5 = (Float)var0[4];
      float var9 = (Float)var0[5];
      2l var6 = (2l)var0[7];
      float var10 = (Float)var0[3];
      String var8 = (String)var0[0];
      double var1 = (Double)var0[1];
      float var7 = (Float)var0[6];
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      long var11 = (var3 ^ (long)Constants.cl<"c",3672>()) & (long)Constants.cl<"c",3673>();
      long var13 = (var3 ^ (long)Constants.cl<"c",3674>()) & (long)Constants.cl<"c",3675>();
      0Z[] var15 = 7G.1();
      0M var16 = b<"a">(new Object[]{var11}, (long)Constants.cl<"c",3676>(), var3);
      0Z[] var10000 = var15;
      float var17 = var9;

      label25: {
         try {
            if (var10000 != null || var3 > (long)Constants.cl<"c",3677>()) {
               return;
            }

            if (!(var1 > var7)) {
               break label25;
            }
         } catch (2Q var18) {
            throw a(var18);
         }

         var17 = b<"a">((float)Constants.cf<"c",40>(), (float)(var9 * var7 / var1), (long)Constants.cl<"c",3678>(), var3);
      }

      double var10002 = var10;
      double var10003 = var5;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, (double)var17};
      var10009[5] = var13;
      var10009[4] = false;
      var10009[3] = var6;
      var10009[2] = var10003;
      var10009[1] = var10002;
      var10009[0] = var8;
      b<"é">(var16, var10009, (long)Constants.cl<"c",3679>(), var3);
   }

   static {
      long var11 = a ^ 78219278561481L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "ßM\u0000%&\n2¸Á\u009aÝ±®\u0017\u008f\rÑý÷-¦dTÂs\u0080\u0011\u0095\u0091±¸ä\u001e\u001d\u001c^\u000bàÚ¡Sñf}}µ\u000eÀ";
      int var5 = "ßM\u0000%&\n2¸Á\u009aÝ±®\u0017\u008f\rÑý÷-¦dTÂs\u0080\u0011\u0095\u0091±¸ä\u001e\u001d\u001c^\u000bàÚ¡Sñf}}µ\u000eÀ".length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[8];
                     0 = a<"a">(3350, var11 ^ 4409497682845873445L);
                     3y = new class_1799(b<"µ">(3997814448100564812L, var11));
                     3z = new class_1799(b<"µ">(3995291805139414234L, var11));
                     3c = new class_1799(b<"µ">(3985517781197126892L, var11));
                     3 = new class_1799(b<"µ">(3998545336667787872L, var11));
                     3k = new class_1799(b<"µ">(3985010456602808064L, var11));
                     39 = new class_1799(b<"µ">(3984444650316353317L, var11));
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "RJÅ¨^æ\u0088ÝO\u000f_Ø\u008d\u000f2\n";
                  var5 = "RJÅ¨^æ\u0088ÝO\u000f_Ø\u008d\u000f2\n".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",3680>()) ^ (int)Constants.ci<"c",414>();
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",2798>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",2799>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",2800>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",415>()) << 24
            | (var10[5] & (int)Constants.ci<"c",416>()) << 16
            | (var10[6] & (int)Constants.ci<"c",417>()) << 8
            | var10[7] & (int)Constants.ci<"c",418>();
         c[var3] = var15;
      }

      return c[var3];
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
            (String)Constants.cs<"c",2801>() + (String)Constants.cs<"c",2802>() + var1 + (String)Constants.cs<"c",2803>() + var2.toString(), var5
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
               case 0 -> 13;
               case 1 -> 25;
               case 2 -> 12;
               case 3 -> 60;
               case 4 -> 18;
               case 5 -> 28;
               case 6 -> 0;
               case 7 -> 4;
               case 8 -> 7;
               case 9 -> 44;
               case 10 -> 54;
               case 11 -> 26;
               case 12 -> 11;
               case 13 -> 55;
               case 14 -> 1;
               case 15 -> 49;
               case 16 -> 24;
               case 17 -> 45;
               case 18 -> 62;
               case 19 -> 17;
               case 20 -> 47;
               case 21 -> 23;
               case 22 -> 53;
               case 23 -> 31;
               case 24 -> 20;
               case 25 -> 15;
               case 26 -> 37;
               case 27 -> 29;
               case 28 -> 33;
               case 29 -> 52;
               case 30 -> 30;
               case 31 -> 57;
               case 32 -> 10;
               case 33 -> 21;
               case 34 -> 56;
               case 35 -> 43;
               case 36 -> 35;
               case 37 -> 39;
               case 38 -> 32;
               case 39 -> 36;
               case 40 -> 27;
               case 41 -> 3;
               case 42 -> 9;
               case 43 -> 38;
               case 44 -> 61;
               case 45 -> 51;
               case 46 -> 46;
               case 47 -> 6;
               case 48 -> 50;
               case 49 -> 58;
               case 50 -> 16;
               case 51 -> 40;
               case 52 -> 34;
               case 53 -> 2;
               case 54 -> 42;
               case 55 -> 41;
               case 56 -> 14;
               case 57 -> 59;
               case 58 -> 8;
               case 59 -> 63;
               case 60 -> 19;
               case 61 -> 48;
               case 62 -> 22;
               default -> 5;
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
      e[0] = (String)Constants.cs<"c",2804>();
      var10000[1] = (String)Constants.cs<"c",2805>();
      var10000[2] = void.class;
      f[2] = (String)Constants.cs<"c",2806>();
      var10000[3] = (String)Constants.cs<"c",2807>();
      var10000[4] = (String)Constants.cs<"c",2808>();
      var10000[5] = (String)Constants.cs<"c",2809>();
      var10000[6] = (String)Constants.cs<"c",2810>();
      var10000[7] = (String)Constants.cs<"c",2811>();
      var10000[8] = (String)Constants.cs<"c",2812>();
      var10000[9] = (String)Constants.cs<"c",2813>();
      var10000[10] = (String)Constants.cs<"c",2814>();
      var10000[11] = (String)Constants.cs<"c",2815>();
      var10000[12] = (String)Constants.cs<"c",2816>();
      var10000[13] = (String)Constants.cs<"c",2817>();
      var10000[14] = (String)Constants.cs<"c",2818>();
      var10000[15] = (String)Constants.cs<"c",2819>();
      var10000[16] = (String)Constants.cs<"c",2820>();
      var10000[17] = int.class;
      f[17] = (String)Constants.cs<"c",2821>();
      var10000[18] = (String)Constants.cs<"c",2822>();
      var10000[19] = (String)Constants.cs<"c",2823>();
      var10000[20] = (String)Constants.cs<"c",2824>();
      var10000[21] = (String)Constants.cs<"c",2825>();
      var10000[22] = (String)Constants.cs<"c",2826>();
      var10000[23] = double.class;
      f[23] = (String)Constants.cs<"c",2827>();
      var10000[24] = (String)Constants.cs<"c",2828>();
      var10000[25] = (String)Constants.cs<"c",2829>();
      var10000[26] = (String)Constants.cs<"c",2830>();
      var10000[27] = (String)Constants.cs<"c",2831>();
      var10000[28] = float.class;
      f[28] = (String)Constants.cs<"c",2832>();
      var10000[29] = (String)Constants.cs<"c",2833>();
      var10000[30] = (String)Constants.cs<"c",2834>();
      var10000[31] = (String)Constants.cs<"c",2835>();
      var10000[32] = (String)Constants.cs<"c",2836>();
      var10000[33] = (String)Constants.cs<"c",2837>();
      var10000[34] = long.class;
      f[34] = (String)Constants.cs<"c",2838>();
      var10000[35] = (String)Constants.cs<"c",2839>();
      var10000[36] = (String)Constants.cs<"c",2840>();
      var10000[37] = (String)Constants.cs<"c",2841>();
      var10000[38] = boolean.class;
      f[38] = (String)Constants.cs<"c",2842>();
      var10000[39] = (String)Constants.cs<"c",2843>();
      var10000[40] = (String)Constants.cs<"c",2844>();
      var10000[41] = (String)Constants.cs<"c",2845>();
      var10000[42] = (String)Constants.cs<"c",2846>();
      var10000[43] = (String)Constants.cs<"c",2847>();
      var10000[44] = (String)Constants.cs<"c",2848>();
      var10000[45] = (String)Constants.cs<"c",2849>();
      var10000[46] = (String)Constants.cs<"c",2850>();
      var10000[47] = (String)Constants.cs<"c",2851>();
      var10000[48] = (String)Constants.cs<"c",2852>();
      var10000[49] = (String)Constants.cs<"c",2853>();
      var10000[50] = (String)Constants.cs<"c",2854>();
      var10000[51] = (String)Constants.cs<"c",2855>();
      var10000[52] = (String)Constants.cs<"c",2856>();
      var10000[53] = (String)Constants.cs<"c",2857>();
      var10000[54] = (String)Constants.cs<"c",2858>();
      var10000[55] = (String)Constants.cs<"c",2859>();
      var10000[56] = (String)Constants.cs<"c",2860>();
      var10000[57] = (String)Constants.cs<"c",2861>();
      var10000[58] = (String)Constants.cs<"c",2862>();
      var10000[59] = (String)Constants.cs<"c",2863>();
      var10000[60] = (String)Constants.cs<"c",2864>();
      var10000[61] = (String)Constants.cs<"c",2865>();
      var10000[62] = (String)Constants.cs<"c",2866>();
      var10000[63] = (String)Constants.cs<"c",2867>();
      var10000[64] = (String)Constants.cs<"c",2868>();
      var10000[65] = (String)Constants.cs<"c",2869>();
      var10000[66] = (String)Constants.cs<"c",2870>();
      var10000[67] = (String)Constants.cs<"c",2871>();
      var10000[68] = (String)Constants.cs<"c",2872>();
      var10000[69] = (String)Constants.cs<"c",2873>();
      var10000[70] = (String)Constants.cs<"c",2874>();
      var10000[71] = (String)Constants.cs<"c",2875>();
      var10000[72] = (String)Constants.cs<"c",2876>();
      var10000[73] = (String)Constants.cs<"c",2877>();
      var10000[74] = (String)Constants.cs<"c",2878>();
      var10000[75] = (String)Constants.cs<"c",2879>();
      var10000[76] = (String)Constants.cs<"c",2880>();
      var10000[77] = (String)Constants.cs<"c",2881>();
      var10000[78] = (String)Constants.cs<"c",2882>();
      var10000[79] = (String)Constants.cs<"c",2883>();
      var10000[80] = (String)Constants.cs<"c",2884>();
      var10000[81] = (String)Constants.cs<"c",2885>();
      var10000[82] = (String)Constants.cs<"c",2886>();
      var10000[83] = (String)Constants.cs<"c",2887>();
      var10000[84] = (String)Constants.cs<"c",2888>();
      var10000[85] = (String)Constants.cs<"c",2889>();
      var10000[86] = (String)Constants.cs<"c",2890>();
      var10000[87] = (String)Constants.cs<"c",2891>();
      var10000[88] = (String)Constants.cs<"c",2892>();
      var10000[89] = (String)Constants.cs<"c",2893>();
      var10000[90] = (String)Constants.cs<"c",2894>();
      var10000[91] = (String)Constants.cs<"c",2895>();
      var10000[92] = (String)Constants.cs<"c",2896>();
      var10000[93] = (String)Constants.cs<"c",2897>();
      var10000[94] = (String)Constants.cs<"c",2898>();
      var10000[95] = (String)Constants.cs<"c",2899>();
      var10000[96] = (String)Constants.cs<"c",2900>();
      var10000[97] = (String)Constants.cs<"c",2901>();
      var10000[98] = (String)Constants.cs<"c",2902>();
      var10000[99] = (String)Constants.cs<"c",2903>();
      var10000[100] = (String)Constants.cs<"c",2904>();
      var10000[101] = (String)Constants.cs<"c",2905>();
      var10000[102] = (String)Constants.cs<"c",2906>();
      var10000[103] = (String)Constants.cs<"c",2907>();
      var10000[104] = (String)Constants.cs<"c",2908>();
      var10000[105] = (String)Constants.cs<"c",2909>();
      var10000[106] = (String)Constants.cs<"c",2910>();
      var10000[107] = (String)Constants.cs<"c",2911>();
      var10000[108] = (String)Constants.cs<"c",2912>();
      var10000[109] = (String)Constants.cs<"c",2913>();
      var10000[110] = (String)Constants.cs<"c",2914>();
      var10000[111] = (String)Constants.cs<"c",2915>();
      var10000[112] = (String)Constants.cs<"c",2916>();
      var10000[113] = (String)Constants.cs<"c",2917>();
      var10000[114] = (String)Constants.cs<"c",2918>();
      var10000[115] = (String)Constants.cs<"c",2919>();
      var10000[116] = (String)Constants.cs<"c",2920>();
      var10000[117] = (String)Constants.cs<"c",2921>();
      var10000[118] = (String)Constants.cs<"c",2922>();
      var10000[119] = (String)Constants.cs<"c",2923>();
      var10000[120] = (String)Constants.cs<"c",2924>();
      var10000[121] = (String)Constants.cs<"c",2925>();
      var10000[122] = (String)Constants.cs<"c",2926>();
      var10000[123] = (String)Constants.cs<"c",2927>();
      var10000[124] = (String)Constants.cs<"c",2928>();
      var10000[125] = (String)Constants.cs<"c",2929>();
      var10000[126] = (String)Constants.cs<"c",2930>();
      var10000[127] = (String)Constants.cs<"c",2931>();
      var10000[128] = (String)Constants.cs<"c",2932>();
      var10000[129] = (String)Constants.cs<"c",2933>();
      var10000[130] = (String)Constants.cs<"c",2934>();
      var10000[131] = (String)Constants.cs<"c",2935>();
      var10000[132] = (String)Constants.cs<"c",2936>();
      var10000[133] = (String)Constants.cs<"c",2937>();
      var10000[134] = (String)Constants.cs<"c",2938>();
      var10000[135] = (String)Constants.cs<"c",2939>();
      var10000[136] = (String)Constants.cs<"c",2940>();
      var10000[137] = (String)Constants.cs<"c",2941>();
      var10000[138] = (String)Constants.cs<"c",2942>();
      var10000[139] = (String)Constants.cs<"c",2943>();
      var10000[140] = (String)Constants.cs<"c",2944>();
      var10000[141] = (String)Constants.cs<"c",2945>();
      var10000[142] = (String)Constants.cs<"c",2946>();
      var10000[143] = (String)Constants.cs<"c",2947>();
      var10000[144] = (String)Constants.cs<"c",2948>();
      var10000[145] = (String)Constants.cs<"c",2949>();
      var10000[146] = (String)Constants.cs<"c",2950>();
      var10000[147] = (String)Constants.cs<"c",2951>();
      var10000[148] = (String)Constants.cs<"c",2952>();
      var10000[149] = (String)Constants.cs<"c",2953>();
      var10000[150] = (String)Constants.cs<"c",2954>();
      var10000[151] = (String)Constants.cs<"c",2955>();
      var10000[152] = (String)Constants.cs<"c",2956>();
      var10000[153] = (String)Constants.cs<"c",2957>();
      var10000[154] = (String)Constants.cs<"c",2958>();
      var10000[155] = (String)Constants.cs<"c",2959>();
      var10000[156] = (String)Constants.cs<"c",2960>();
      var10000[157] = (String)Constants.cs<"c",2961>();
      var10000[158] = (String)Constants.cs<"c",2962>();
      var10000[159] = (String)Constants.cs<"c",2963>();
      var10000[160] = (String)Constants.cs<"c",2964>();
      var10000[161] = (String)Constants.cs<"c",2965>();
      var10000[162] = (String)Constants.cs<"c",2966>();
      var10000[163] = (String)Constants.cs<"c",2967>();
      var10000[164] = (String)Constants.cs<"c",2968>();
      var10000[165] = (String)Constants.cs<"c",2969>();
      var10000[166] = (String)Constants.cs<"c",2970>();
      var10000[167] = (String)Constants.cs<"c",2971>();
      var10000[168] = (String)Constants.cs<"c",2972>();
      var10000[169] = (String)Constants.cs<"c",2973>();
      var10000[170] = (String)Constants.cs<"c",2974>();
      var10000[171] = (String)Constants.cs<"c",2975>();
      var10000[172] = (String)Constants.cs<"c",2976>();
      var10000[173] = (String)Constants.cs<"c",2977>();
      var10000[174] = (String)Constants.cs<"c",2978>();
      var10000[175] = (String)Constants.cs<"c",2979>();
      var10000[176] = (String)Constants.cs<"c",2980>();
      var10000[177] = (String)Constants.cs<"c",2981>();
      var10000[178] = (String)Constants.cs<"c",2982>();
      var10000[179] = (String)Constants.cs<"c",2983>();
      var10000[180] = (String)Constants.cs<"c",2984>();
      var10000[181] = (String)Constants.cs<"c",2985>();
      var10000[182] = (String)Constants.cs<"c",2986>();
      var10000[183] = (String)Constants.cs<"c",2987>();
      var10000[184] = (String)Constants.cs<"c",2988>();
      var10000[185] = (String)Constants.cs<"c",2989>();
      var10000[186] = (String)Constants.cs<"c",2990>();
      var10000[187] = (String)Constants.cs<"c",2991>();
      var10000[188] = (String)Constants.cs<"c",2992>();
      var10000[189] = (String)Constants.cs<"c",2993>();
      var10000[190] = (String)Constants.cs<"c",2994>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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

            if (var12.getName().equals((String)Constants.cs<"c",2995>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",2996>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",3681>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2997>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3682>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",2998>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",2999>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",3000>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",3683>(), 0L);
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
         if (var8 != 'm' && var8 != 'J' && var8 != 181 && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",3001>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",3002>()))
            .append((String)Constants.cs<"c",3003>())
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
            (String)Constants.cs<"c",3004>() + (String)Constants.cs<"c",3005>() + var1 + (String)Constants.cs<"c",3006>() + var2.toString(), var5
         );
      }
   }
}
