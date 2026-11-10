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

public class 6m extends 5u {
   private static final 2l 3;
   private static final 2l 4N;
   private static final 2l 6;
   private static final 2l 4J;
   private 4T 8;
   private static final int 9;
   private static final int 0;
   private static final float 4F = 12.0F;
   private static final float 4W = 34.0F;
   private static final float 1 = 16.0F;
   private static final float 4u = 2.0F;
   private static final float 2 = 3.0F;
   private 4X 5;
   private 4j 4i;
   private 4d 4;
   private long 4M;
   private float 4P;
   private static final long b = dev.krypton.d.a(-5820063851132462709L, 3223309993659804374L, MethodHandles.lookup().lookupClass()).a(281404979521748L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long o;
   private static final Object[] p = new Object[146];
   private static final String[] q = new String[146];

   public _m/* $VF was: 6m*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",40428>()) & (long)Constants.cl<"c",40429>();
      super(var3);
      e<"h">(this, o, (long)Constants.cl<"c",40430>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 5*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6m.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40431 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40432 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40433 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40434 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40435 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40436 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40437 ]
      // 027: land
      // 028: dup2
      // 029: bipush 16
      // 02b: lushr
      // 02c: lstore 8
      // 02e: dup2
      // 02f: bipush 48
      // 031: lshl
      // 032: bipush 48
      // 034: lushr
      // 035: l2i
      // 036: istore 10
      // 038: pop2
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40438 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40439 ]
      // 041: land
      // 042: lstore 11
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40440 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40441 ]
      // 04c: land
      // 04d: lstore 13
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40442 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40443 ]
      // 057: land
      // 058: lstore 15
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40444 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40445 ]
      // 062: land
      // 063: lstore 17
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40446 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40447 ]
      // 06d: land
      // 06e: lstore 19
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40448 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40449 ]
      // 078: land
      // 079: lstore 21
      // 07b: dup2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40450 ]
      // 07f: lxor
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40451 ]
      // 083: land
      // 084: lstore 23
      // 086: dup2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40452 ]
      // 08a: lxor
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40453 ]
      // 08e: land
      // 08f: lstore 25
      // 091: dup2
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40454 ]
      // 095: lxor
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40455 ]
      // 099: land
      // 09a: lstore 27
      // 09c: dup2
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40456 ]
      // 0a0: lxor
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40457 ]
      // 0a4: land
      // 0a5: lstore 29
      // 0a7: dup2
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40458 ]
      // 0ab: lxor
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40459 ]
      // 0af: land
      // 0b0: lstore 31
      // 0b2: dup2
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40460 ]
      // 0b6: lxor
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40461 ]
      // 0ba: land
      // 0bb: lstore 33
      // 0bd: dup2
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40462 ]
      // 0c1: lxor
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40463 ]
      // 0c5: land
      // 0c6: lstore 35
      // 0c8: dup2
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40464 ]
      // 0cc: lxor
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40465 ]
      // 0d0: land
      // 0d1: lstore 37
      // 0d3: dup2
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40466 ]
      // 0d7: lxor
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40467 ]
      // 0db: land
      // 0dc: lstore 39
      // 0de: dup2
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40468 ]
      // 0e2: lxor
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40469 ]
      // 0e6: land
      // 0e7: lstore 41
      // 0e9: dup2
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40470 ]
      // 0ed: lxor
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40471 ]
      // 0f1: land
      // 0f2: lstore 43
      // 0f4: dup2
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40472 ]
      // 0f8: lxor
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40473 ]
      // 0fc: land
      // 0fd: lstore 45
      // 0ff: dup2
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40474 ]
      // 103: lxor
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40475 ]
      // 107: land
      // 108: lstore 47
      // 10a: dup2
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40476 ]
      // 10e: lxor
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40477 ]
      // 112: land
      // 113: lstore 49
      // 115: dup2
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40478 ]
      // 119: lxor
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40479 ]
      // 11d: land
      // 11e: lstore 51
      // 120: dup2
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40480 ]
      // 124: lxor
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40481 ]
      // 128: land
      // 129: lstore 53
      // 12b: pop2
      // 12c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 12f: astore 55
      // 131: aload 0
      // 132: aload 55
      // 134: ifnonnull 15b
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40482 ]
      // 13a: lload 2
      // 13b: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40483 ]
      // 143: lload 2
      // 144: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ifnull 17c
      // 14c: goto 153
      // 14f: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 152: athrow
      // 153: aload 0
      // 154: goto 15b
      // 157: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15a: athrow
      // 15b: aload 55
      // 15d: ifnonnull 182
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40484 ]
      // 163: lload 2
      // 164: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40485 ]
      // 16c: lload 2
      // 16d: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ifnonnull 181
      // 175: goto 17c
      // 178: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17b: athrow
      // 17c: return
      // 17d: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 180: athrow
      // 181: aload 0
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40486 ]
      // 185: lload 2
      // 186: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40487 ]
      // 18e: lload 2
      // 18f: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40488 ]
      // 197: lload 2
      // 198: invokedynamic ø (JJ)Ldev/krypton/2E; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40489 ]
      // 1a0: lload 2
      // 1a1: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: if_acmpne 1ae
      // 1a9: return
      // 1aa: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ad: athrow
      // 1ae: aload 1
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40490 ]
      // 1b2: lload 2
      // 1b3: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: astore 56
      // 1ba: aload 0
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40491 ]
      // 1be: lload 2
      // 1bf: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40492 ]
      // 1c7: lload 2
      // 1c8: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40493 ]
      // 1d0: lload 2
      // 1d1: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: i2d
      // 1d7: dstore 57
      // 1d9: bipush 3
      // 1da: aload 0
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40494 ]
      // 1de: lload 2
      // 1df: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: lload 4
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40495 ]
      // 1e9: lload 2
      // 1ea: invokedynamic é (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: aload 55
      // 1f1: ifnonnull 1ff
      // 1f4: ifeq 202
      // 1f7: goto 1fe
      // 1fa: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fd: athrow
      // 1fe: bipush 1
      // 1ff: goto 203
      // 202: bipush 0
      // 203: iadd
      // 204: istore 59
      // 206: aload 55
      // 208: aload 0
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40496 ]
      // 20c: lload 2
      // 20d: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40497 ]
      // 215: lload 2
      // 216: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40498 ]
      // 21e: lload 2
      // 21f: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: i2f
      // 225: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 694 ]
      // 228: fsub
      // 229: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 695 ]
      // 22c: fsub
      // 22d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 696 ]
      // 230: fdiv
      // 231: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 697 ]
      // 234: fsub
      // 235: fstore 60
      // 237: aload 0
      // 238: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40499 ]
      // 23b: lload 2
      // 23c: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40500 ]
      // 244: lload 2
      // 245: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40501 ]
      // 24d: lload 2
      // 24e: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: i2f
      // 254: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 698 ]
      // 257: fsub
      // 258: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 699 ]
      // 25b: fsub
      // 25c: iload 59
      // 25e: bipush 1
      // 25f: isub
      // 260: i2f
      // 261: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 700 ]
      // 264: fmul
      // 265: fsub
      // 266: iload 59
      // 268: i2f
      // 269: fdiv
      // 26a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 701 ]
      // 26d: fsub
      // 26e: fstore 61
      // 270: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 702 ]
      // 273: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 703 ]
      // 276: aload 0
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40502 ]
      // 27a: lload 2
      // 27b: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: lload 25
      // 282: bipush 1
      // 283: anewarray 313
      // 286: dup_x2
      // 287: dup_x2
      // 288: pop
      // 289: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28c: bipush 0
      // 28d: swap
      // 28e: aastore
      // 28f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40503 ]
      // 292: lload 2
      // 293: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: fmul
      // 299: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40504 ]
      // 29c: lload 2
      // 29d: invokedynamic w (FJJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: i2f
      // 2a3: fload 60
      // 2a5: fload 61
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40505 ]
      // 2aa: lload 2
      // 2ab: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40506 ]
      // 2b3: lload 2
      // 2b4: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40507 ]
      // 2bc: lload 2
      // 2bd: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: fstore 62
      // 2c4: fload 62
      // 2c6: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 704 ]
      // 2c9: fadd
      // 2ca: fstore 63
      // 2cc: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 705 ]
      // 2cf: fload 63
      // 2d1: fmul
      // 2d2: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 706 ]
      // 2d5: fadd
      // 2d6: fstore 64
      // 2d8: iload 59
      // 2da: i2f
      // 2db: fload 63
      // 2dd: fmul
      // 2de: iload 59
      // 2e0: bipush 1
      // 2e1: isub
      // 2e2: i2f
      // 2e3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 707 ]
      // 2e6: fmul
      // 2e7: fadd
      // 2e8: fstore 65
      // 2ea: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4862 ]
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40508 ]
      // 2f0: lload 2
      // 2f1: lxor
      // 2f2: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/6m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: astore 66
      // 2f9: lload 23
      // 2fb: bipush 1
      // 2fc: anewarray 313
      // 2ff: dup_x2
      // 300: dup_x2
      // 301: pop
      // 302: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 305: bipush 0
      // 306: swap
      // 307: aastore
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40509 ]
      // 30b: lload 2
      // 30c: invokedynamic w (Ljava/lang/Object;JJ)J bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: lstore 67
      // 313: ifnonnull 340
      // 316: lload 67
      // 318: aload 0
      // 319: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40510 ]
      // 31c: lload 2
      // 31d: invokedynamic I (Ljava/lang/Object;JJ)J bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: lcmp
      // 323: ifeq 382
      // 326: goto 32d
      // 329: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32c: athrow
      // 32d: aload 0
      // 32e: lload 67
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40511 ]
      // 333: lload 2
      // 334: invokedynamic h (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: goto 340
      // 33c: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33f: athrow
      // 340: aload 0
      // 341: lload 47
      // 343: bipush 1
      // 344: anewarray 313
      // 347: dup_x2
      // 348: dup_x2
      // 349: pop
      // 34a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34d: bipush 0
      // 34e: swap
      // 34f: aastore
      // 350: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40512 ]
      // 353: lload 2
      // 354: invokedynamic w (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: lload 15
      // 35b: aload 66
      // 35d: bipush 2
      // 35e: anewarray 313
      // 361: dup_x1
      // 362: swap
      // 363: bipush 1
      // 364: swap
      // 365: aastore
      // 366: dup_x2
      // 367: dup_x2
      // 368: pop
      // 369: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36c: bipush 0
      // 36d: swap
      // 36e: aastore
      // 36f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40513 ]
      // 372: lload 2
      // 373: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: d2f
      // 379: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40514 ]
      // 37c: lload 2
      // 37d: invokedynamic h (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 708 ]
      // 385: aload 0
      // 386: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40515 ]
      // 389: lload 2
      // 38a: invokedynamic I (Ljava/lang/Object;JJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: fadd
      // 390: fstore 69
      // 392: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 709 ]
      // 395: fload 64
      // 397: fadd
      // 398: fload 69
      // 39a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40516 ]
      // 39d: lload 2
      // 39e: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: fstore 70
      // 3a5: fload 65
      // 3a7: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 710 ]
      // 3aa: fadd
      // 3ab: fstore 71
      // 3ad: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 711 ]
      // 3b0: fload 71
      // 3b2: fadd
      // 3b3: fstore 72
      // 3b5: aload 0
      // 3b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40517 ]
      // 3b9: lload 2
      // 3ba: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40518 ]
      // 3c2: lload 2
      // 3c3: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40519 ]
      // 3cb: lload 2
      // 3cc: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: istore 73
      // 3d3: aload 0
      // 3d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40520 ]
      // 3d7: lload 2
      // 3d8: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40521 ]
      // 3e0: lload 2
      // 3e1: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40522 ]
      // 3e9: lload 2
      // 3ea: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ef: istore 74
      // 3f1: aload 0
      // 3f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40523 ]
      // 3f5: lload 2
      // 3f6: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40524 ]
      // 3fe: lload 2
      // 3ff: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: astore 75
      // 406: aload 0
      // 407: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40525 ]
      // 40a: lload 2
      // 40b: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: lload 39
      // 412: bipush 1
      // 413: anewarray 313
      // 416: dup_x2
      // 417: dup_x2
      // 418: pop
      // 419: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41c: bipush 0
      // 41d: swap
      // 41e: aastore
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40526 ]
      // 422: lload 2
      // 423: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: aload 55
      // 42a: ifnonnull 48c
      // 42d: ifeq 48a
      // 430: goto 437
      // 433: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 436: athrow
      // 437: aload 0
      // 438: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40527 ]
      // 43b: lload 2
      // 43c: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: fload 70
      // 443: f2d
      // 444: dload 57
      // 446: ddiv
      // 447: lload 27
      // 449: dup2_x2
      // 44a: pop2
      // 44b: aload 75
      // 44d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40528 ]
      // 450: lload 2
      // 451: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: i2d
      // 457: bipush 3
      // 458: anewarray 313
      // 45b: dup_x2
      // 45c: dup_x2
      // 45d: pop
      // 45e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 461: bipush 2
      // 462: swap
      // 463: aastore
      // 464: dup_x2
      // 465: dup_x2
      // 466: pop
      // 467: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 46a: bipush 1
      // 46b: swap
      // 46c: aastore
      // 46d: dup_x2
      // 46e: dup_x2
      // 46f: pop
      // 470: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 473: bipush 0
      // 474: swap
      // 475: aastore
      // 476: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40529 ]
      // 479: lload 2
      // 47a: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: dload 57
      // 481: dmul
      // 482: d2f
      // 483: goto 494
      // 486: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 489: athrow
      // 48a: iload 73
      // 48c: i2f
      // 48d: fload 70
      // 48f: fsub
      // 490: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 712 ]
      // 493: fsub
      // 494: fstore 76
      // 496: aload 0
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40530 ]
      // 49a: lload 2
      // 49b: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: lload 39
      // 4a2: bipush 1
      // 4a3: anewarray 313
      // 4a6: dup_x2
      // 4a7: dup_x2
      // 4a8: pop
      // 4a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ac: bipush 0
      // 4ad: swap
      // 4ae: aastore
      // 4af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40531 ]
      // 4b2: lload 2
      // 4b3: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: aload 55
      // 4ba: ifnonnull 51c
      // 4bd: ifeq 51a
      // 4c0: goto 4c7
      // 4c3: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c6: athrow
      // 4c7: aload 0
      // 4c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40532 ]
      // 4cb: lload 2
      // 4cc: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: fload 72
      // 4d3: f2d
      // 4d4: dload 57
      // 4d6: ddiv
      // 4d7: aload 75
      // 4d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40533 ]
      // 4dc: lload 2
      // 4dd: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: i2d
      // 4e3: lload 6
      // 4e5: dup2_x2
      // 4e6: pop2
      // 4e7: bipush 3
      // 4e8: anewarray 313
      // 4eb: dup_x2
      // 4ec: dup_x2
      // 4ed: pop
      // 4ee: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4f1: bipush 2
      // 4f2: swap
      // 4f3: aastore
      // 4f4: dup_x2
      // 4f5: dup_x2
      // 4f6: pop
      // 4f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4fa: bipush 1
      // 4fb: swap
      // 4fc: aastore
      // 4fd: dup_x2
      // 4fe: dup_x2
      // 4ff: pop
      // 500: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 503: bipush 0
      // 504: swap
      // 505: aastore
      // 506: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40534 ]
      // 509: lload 2
      // 50a: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: dload 57
      // 511: dmul
      // 512: d2f
      // 513: goto 524
      // 516: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 519: athrow
      // 51a: iload 74
      // 51c: i2f
      // 51d: fload 72
      // 51f: fsub
      // 520: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 713 ]
      // 523: fsub
      // 524: fstore 77
      // 526: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4863 ]
      // 529: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 714 ]
      // 52c: fload 76
      // 52e: iload 73
      // 530: i2f
      // 531: fload 70
      // 533: fsub
      // 534: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40535 ]
      // 537: lload 2
      // 538: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40536 ]
      // 540: lload 2
      // 541: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: fstore 76
      // 548: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40537 ]
      // 54b: lload 2
      // 54c: lxor
      // 54d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 715 ]
      // 550: fload 77
      // 552: iload 74
      // 554: i2f
      // 555: fload 72
      // 557: fsub
      // 558: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40538 ]
      // 55b: lload 2
      // 55c: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 561: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40539 ]
      // 564: lload 2
      // 565: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56a: fstore 77
      // 56c: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/6m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: fload 76
      // 573: dload 57
      // 575: d2f
      // 576: fdiv
      // 577: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40540 ]
      // 57a: lload 2
      // 57b: invokedynamic w (FJJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 580: fload 77
      // 582: dload 57
      // 584: d2f
      // 585: fdiv
      // 586: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40541 ]
      // 589: lload 2
      // 58a: invokedynamic w (FJJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58f: lload 17
      // 591: dup2_x1
      // 592: pop2
      // 593: fload 70
      // 595: dload 57
      // 597: d2f
      // 598: fdiv
      // 599: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40542 ]
      // 59c: lload 2
      // 59d: invokedynamic w (FJJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: fload 72
      // 5a4: dload 57
      // 5a6: d2f
      // 5a7: fdiv
      // 5a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40543 ]
      // 5ab: lload 2
      // 5ac: invokedynamic w (FJJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b1: bipush 6
      // 5b3: anewarray 313
      // 5b6: dup_x1
      // 5b7: swap
      // 5b8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5bb: bipush 5
      // 5bc: swap
      // 5bd: aastore
      // 5be: dup_x1
      // 5bf: swap
      // 5c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5c3: bipush 4
      // 5c4: swap
      // 5c5: aastore
      // 5c6: dup_x1
      // 5c7: swap
      // 5c8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5cb: bipush 3
      // 5cc: swap
      // 5cd: aastore
      // 5ce: dup_x2
      // 5cf: dup_x2
      // 5d0: pop
      // 5d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d4: bipush 2
      // 5d5: swap
      // 5d6: aastore
      // 5d7: dup_x1
      // 5d8: swap
      // 5d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5dc: bipush 1
      // 5dd: swap
      // 5de: aastore
      // 5df: dup_x1
      // 5e0: swap
      // 5e1: bipush 0
      // 5e2: swap
      // 5e3: aastore
      // 5e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40544 ]
      // 5e7: lload 2
      // 5e8: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4864 ]
      // 5f0: lload 49
      // 5f2: bipush 1
      // 5f3: anewarray 313
      // 5f6: dup_x2
      // 5f7: dup_x2
      // 5f8: pop
      // 5f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5fc: bipush 0
      // 5fd: swap
      // 5fe: aastore
      // 5ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40545 ]
      // 602: lload 2
      // 603: invokedynamic w (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: astore 78
      // 60a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40546 ]
      // 60d: lload 2
      // 60e: lxor
      // 60f: aload 0
      // 610: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40547 ]
      // 613: lload 2
      // 614: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 619: lload 43
      // 61b: bipush 1
      // 61c: anewarray 313
      // 61f: dup_x2
      // 620: dup_x2
      // 621: pop
      // 622: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 625: bipush 0
      // 626: swap
      // 627: aastore
      // 628: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40548 ]
      // 62b: lload 2
      // 62c: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 631: astore 79
      // 633: lload 53
      // 635: bipush 1
      // 636: anewarray 313
      // 639: dup_x2
      // 63a: dup_x2
      // 63b: pop
      // 63c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 63f: bipush 0
      // 640: swap
      // 641: aastore
      // 642: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40549 ]
      // 645: lload 2
      // 646: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64b: lload 47
      // 64d: bipush 1
      // 64e: anewarray 313
      // 651: dup_x2
      // 652: dup_x2
      // 653: pop
      // 654: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 657: bipush 0
      // 658: swap
      // 659: aastore
      // 65a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40550 ]
      // 65d: lload 2
      // 65e: invokedynamic w (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 663: lload 31
      // 665: bipush 1
      // 666: anewarray 313
      // 669: dup_x2
      // 66a: dup_x2
      // 66b: pop
      // 66c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 66f: bipush 0
      // 670: swap
      // 671: aastore
      // 672: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40551 ]
      // 675: lload 2
      // 676: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40552 ]
      // 67e: lload 2
      // 67f: invokedynamic ø (JJ)Ldev/krypton/2z; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 684: lload 35
      // 686: bipush 1
      // 687: anewarray 313
      // 68a: dup_x2
      // 68b: dup_x2
      // 68c: pop
      // 68d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 690: bipush 0
      // 691: swap
      // 692: aastore
      // 693: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40553 ]
      // 696: lload 2
      // 697: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69c: aload 0
      // 69d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40554 ]
      // 6a0: lload 2
      // 6a1: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40555 ]
      // 6a9: lload 2
      // 6aa: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40556 ]
      // 6b2: lload 2
      // 6b3: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b8: astore 80
      // 6ba: fload 76
      // 6bc: f2d
      // 6bd: lload 41
      // 6bf: dup2_x2
      // 6c0: pop2
      // 6c1: fload 77
      // 6c3: f2d
      // 6c4: fload 76
      // 6c6: fload 70
      // 6c8: fadd
      // 6c9: f2d
      // 6ca: fload 77
      // 6cc: fload 72
      // 6ce: fadd
      // 6cf: f2d
      // 6d0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2381 ]
      // 6d3: aload 78
      // 6d5: bipush 7
      // 6d7: anewarray 313
      // 6da: dup_x1
      // 6db: swap
      // 6dc: bipush 6
      // 6de: swap
      // 6df: aastore
      // 6e0: dup_x2
      // 6e1: dup_x2
      // 6e2: pop
      // 6e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6e6: bipush 5
      // 6e7: swap
      // 6e8: aastore
      // 6e9: dup_x2
      // 6ea: dup_x2
      // 6eb: pop
      // 6ec: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ef: bipush 4
      // 6f0: swap
      // 6f1: aastore
      // 6f2: dup_x2
      // 6f3: dup_x2
      // 6f4: pop
      // 6f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6f8: bipush 3
      // 6f9: swap
      // 6fa: aastore
      // 6fb: dup_x2
      // 6fc: dup_x2
      // 6fd: pop
      // 6fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 701: bipush 2
      // 702: swap
      // 703: aastore
      // 704: dup_x2
      // 705: dup_x2
      // 706: pop
      // 707: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 70a: bipush 1
      // 70b: swap
      // 70c: aastore
      // 70d: dup_x2
      // 70e: dup_x2
      // 70f: pop
      // 710: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 713: bipush 0
      // 714: swap
      // 715: aastore
      // 716: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40557 ]
      // 719: lload 2
      // 71a: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71f: fload 77
      // 721: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 716 ]
      // 724: fadd
      // 725: fstore 81
      // 727: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40558 ]
      // 72a: lload 2
      // 72b: invokedynamic ø (JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 730: aload 79
      // 732: lload 37
      // 734: bipush 2
      // 735: anewarray 313
      // 738: dup_x2
      // 739: dup_x2
      // 73a: pop
      // 73b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73e: bipush 1
      // 73f: swap
      // 740: aastore
      // 741: dup_x1
      // 742: swap
      // 743: bipush 0
      // 744: swap
      // 745: aastore
      // 746: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40559 ]
      // 749: lload 2
      // 74a: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74f: lload 11
      // 751: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4865 ]
      // 754: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40560 ]
      // 757: lload 2
      // 758: lxor
      // 759: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75e: bipush 2
      // 75f: anewarray 313
      // 762: dup_x1
      // 763: swap
      // 764: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 767: bipush 1
      // 768: swap
      // 769: aastore
      // 76a: dup_x2
      // 76b: dup_x2
      // 76c: pop
      // 76d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 770: bipush 0
      // 771: swap
      // 772: aastore
      // 773: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40561 ]
      // 776: lload 2
      // 777: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77c: fload 76
      // 77e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 717 ]
      // 781: fadd
      // 782: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 718 ]
      // 785: fsub
      // 786: f2d
      // 787: fload 81
      // 789: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 719 ]
      // 78c: fsub
      // 78d: f2d
      // 78e: lload 8
      // 790: dup2_x2
      // 791: pop2
      // 792: fload 76
      // 794: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 720 ]
      // 797: fadd
      // 798: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 721 ]
      // 79b: fadd
      // 79c: f2d
      // 79d: fload 81
      // 79f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 722 ]
      // 7a2: fadd
      // 7a3: f2d
      // 7a4: iload 10
      // 7a6: i2s
      // 7a7: dup_x2
      // 7a8: pop
      // 7a9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2382 ]
      // 7ac: bipush 8
      // 7ae: anewarray 313
      // 7b1: dup_x2
      // 7b2: dup_x2
      // 7b3: pop
      // 7b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7b7: bipush 7
      // 7b9: swap
      // 7ba: aastore
      // 7bb: dup_x2
      // 7bc: dup_x2
      // 7bd: pop
      // 7be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7c1: bipush 6
      // 7c3: swap
      // 7c4: aastore
      // 7c5: dup_x1
      // 7c6: swap
      // 7c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7ca: bipush 5
      // 7cb: swap
      // 7cc: aastore
      // 7cd: dup_x2
      // 7ce: dup_x2
      // 7cf: pop
      // 7d0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7d3: bipush 4
      // 7d4: swap
      // 7d5: aastore
      // 7d6: dup_x2
      // 7d7: dup_x2
      // 7d8: pop
      // 7d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7dc: bipush 3
      // 7dd: swap
      // 7de: aastore
      // 7df: dup_x2
      // 7e0: dup_x2
      // 7e1: pop
      // 7e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e5: bipush 2
      // 7e6: swap
      // 7e7: aastore
      // 7e8: dup_x2
      // 7e9: dup_x2
      // 7ea: pop
      // 7eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7ee: bipush 1
      // 7ef: swap
      // 7f0: aastore
      // 7f1: dup_x1
      // 7f2: swap
      // 7f3: bipush 0
      // 7f4: swap
      // 7f5: aastore
      // 7f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40562 ]
      // 7f9: lload 2
      // 7fa: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ff: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/6m.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 804: fload 76
      // 806: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 723 ]
      // 809: fadd
      // 80a: f2d
      // 80b: fload 81
      // 80d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 724 ]
      // 810: fsub
      // 811: f2d
      // 812: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2383 ]
      // 815: aload 79
      // 817: lload 33
      // 819: bipush 6
      // 81b: anewarray 313
      // 81e: dup_x2
      // 81f: dup_x2
      // 820: pop
      // 821: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 824: bipush 5
      // 825: swap
      // 826: aastore
      // 827: dup_x1
      // 828: swap
      // 829: bipush 4
      // 82a: swap
      // 82b: aastore
      // 82c: dup_x2
      // 82d: dup_x2
      // 82e: pop
      // 82f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 832: bipush 3
      // 833: swap
      // 834: aastore
      // 835: dup_x2
      // 836: dup_x2
      // 837: pop
      // 838: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 83b: bipush 2
      // 83c: swap
      // 83d: aastore
      // 83e: dup_x2
      // 83f: dup_x2
      // 840: pop
      // 841: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 844: bipush 1
      // 845: swap
      // 846: aastore
      // 847: dup_x1
      // 848: swap
      // 849: bipush 0
      // 84a: swap
      // 84b: aastore
      // 84c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40563 ]
      // 84f: lload 2
      // 850: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 855: lload 47
      // 857: bipush 1
      // 858: anewarray 313
      // 85b: dup_x2
      // 85c: dup_x2
      // 85d: pop
      // 85e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 861: bipush 0
      // 862: swap
      // 863: aastore
      // 864: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40564 ]
      // 867: lload 2
      // 868: invokedynamic w (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86d: aload 66
      // 86f: fload 76
      // 871: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 725 ]
      // 874: fadd
      // 875: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 726 ]
      // 878: fadd
      // 879: f2d
      // 87a: fload 81
      // 87c: f2d
      // 87d: lload 47
      // 87f: bipush 1
      // 880: anewarray 313
      // 883: dup_x2
      // 884: dup_x2
      // 885: pop
      // 886: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 889: bipush 0
      // 88a: swap
      // 88b: aastore
      // 88c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40565 ]
      // 88f: lload 2
      // 890: invokedynamic w (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 895: lload 45
      // 897: bipush 1
      // 898: anewarray 313
      // 89b: dup_x2
      // 89c: dup_x2
      // 89d: pop
      // 89e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8a1: bipush 0
      // 8a2: swap
      // 8a3: aastore
      // 8a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40566 ]
      // 8a7: lload 2
      // 8a8: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ad: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2384 ]
      // 8b0: ddiv
      // 8b1: dsub
      // 8b2: lload 19
      // 8b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40567 ]
      // 8b7: lload 2
      // 8b8: invokedynamic ø (JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bd: bipush 0
      // 8be: bipush 6
      // 8c0: anewarray 313
      // 8c3: dup_x1
      // 8c4: swap
      // 8c5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 8c8: bipush 5
      // 8c9: swap
      // 8ca: aastore
      // 8cb: dup_x1
      // 8cc: swap
      // 8cd: bipush 4
      // 8ce: swap
      // 8cf: aastore
      // 8d0: dup_x2
      // 8d1: dup_x2
      // 8d2: pop
      // 8d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8d6: bipush 3
      // 8d7: swap
      // 8d8: aastore
      // 8d9: dup_x2
      // 8da: dup_x2
      // 8db: pop
      // 8dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8df: bipush 2
      // 8e0: swap
      // 8e1: aastore
      // 8e2: dup_x2
      // 8e3: dup_x2
      // 8e4: pop
      // 8e5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8e8: bipush 1
      // 8e9: swap
      // 8ea: aastore
      // 8eb: dup_x1
      // 8ec: swap
      // 8ed: bipush 0
      // 8ee: swap
      // 8ef: aastore
      // 8f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40568 ]
      // 8f3: lload 2
      // 8f4: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f9: pop2
      // 8fa: fload 76
      // 8fc: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 727 ]
      // 8ff: fadd
      // 900: f2d
      // 901: fload 77
      // 903: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 728 ]
      // 906: fadd
      // 907: f2d
      // 908: fload 76
      // 90a: fload 70
      // 90c: fadd
      // 90d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 729 ]
      // 910: fsub
      // 911: f2d
      // 912: lload 13
      // 914: dup2_x2
      // 915: pop2
      // 916: fload 77
      // 918: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 730 ]
      // 91b: fadd
      // 91c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 731 ]
      // 91f: fadd
      // 920: f2d
      // 921: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40569 ]
      // 924: lload 2
      // 925: invokedynamic ø (JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92a: bipush 6
      // 92c: anewarray 313
      // 92f: dup_x1
      // 930: swap
      // 931: bipush 5
      // 932: swap
      // 933: aastore
      // 934: dup_x2
      // 935: dup_x2
      // 936: pop
      // 937: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 93a: bipush 4
      // 93b: swap
      // 93c: aastore
      // 93d: dup_x2
      // 93e: dup_x2
      // 93f: pop
      // 940: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 943: bipush 3
      // 944: swap
      // 945: aastore
      // 946: dup_x2
      // 947: dup_x2
      // 948: pop
      // 949: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 94c: bipush 2
      // 94d: swap
      // 94e: aastore
      // 94f: dup_x2
      // 950: dup_x2
      // 951: pop
      // 952: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 955: bipush 1
      // 956: swap
      // 957: aastore
      // 958: dup_x2
      // 959: dup_x2
      // 95a: pop
      // 95b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 95e: bipush 0
      // 95f: swap
      // 960: aastore
      // 961: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40570 ]
      // 964: lload 2
      // 965: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96a: fload 76
      // 96c: fload 70
      // 96e: fload 64
      // 970: fsub
      // 971: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 732 ]
      // 974: fdiv
      // 975: fadd
      // 976: fstore 82
      // 978: fload 77
      // 97a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 733 ]
      // 97d: fadd
      // 97e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 734 ]
      // 981: fadd
      // 982: fstore 83
      // 984: bipush 0
      // 985: istore 84
      // 987: iload 84
      // 989: iload 59
      // 98b: if_icmpge b39
      // 98e: bipush 0
      // 98f: istore 85
      // 991: iload 85
      // 993: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4866 ]
      // 996: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40571 ]
      // 999: lload 2
      // 99a: lxor
      // 99b: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a0: if_icmpge b31
      // 9a3: fload 82
      // 9a5: iload 85
      // 9a7: i2f
      // 9a8: fload 63
      // 9aa: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 735 ]
      // 9ad: fadd
      // 9ae: fmul
      // 9af: fadd
      // 9b0: fstore 86
      // 9b2: aload 55
      // 9b4: fload 83
      // 9b6: iload 84
      // 9b8: i2f
      // 9b9: fload 63
      // 9bb: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 736 ]
      // 9be: fadd
      // 9bf: fmul
      // 9c0: fadd
      // 9c1: fstore 87
      // 9c3: ifnonnull b34
      // 9c6: iload 84
      // 9c8: aload 55
      // 9ca: ifnonnull a07
      // 9cd: goto 9d4
      // 9d0: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9d3: athrow
      // 9d4: bipush 3
      // 9d5: if_icmpge a0a
      // 9d8: goto 9df
      // 9db: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9de: athrow
      // 9df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4867 ]
      // 9e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40572 ]
      // 9e5: lload 2
      // 9e6: lxor
      // 9e7: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ec: iload 84
      // 9ee: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4868 ]
      // 9f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40573 ]
      // 9f4: lload 2
      // 9f5: lxor
      // 9f6: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fb: imul
      // 9fc: iadd
      // 9fd: iload 85
      // 9ff: iadd
      // a00: goto a07
      // a03: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a06: athrow
      // a07: goto a0c
      // a0a: iload 85
      // a0c: istore 88
      // a0e: aload 80
      // a10: iload 88
      // a12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40574 ]
      // a15: lload 2
      // a16: invokedynamic é (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40575 ]
      // a1e: lload 2
      // a1f: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a24: aload 55
      // a26: ifnonnull a34
      // a29: ifne a37
      // a2c: goto a33
      // a2f: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a32: athrow
      // a33: bipush 1
      // a34: goto a38
      // a37: bipush 0
      // a38: istore 89
      // a3a: iload 89
      // a3c: ifeq a9b
      // a3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40576 ]
      // a42: lload 2
      // a43: invokedynamic ø (JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a48: aload 79
      // a4a: lload 37
      // a4c: bipush 2
      // a4d: anewarray 313
      // a50: dup_x2
      // a51: dup_x2
      // a52: pop
      // a53: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a56: bipush 1
      // a57: swap
      // a58: aastore
      // a59: dup_x1
      // a5a: swap
      // a5b: bipush 0
      // a5c: swap
      // a5d: aastore
      // a5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40577 ]
      // a61: lload 2
      // a62: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a67: lload 11
      // a69: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4869 ]
      // a6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40578 ]
      // a6f: lload 2
      // a70: lxor
      // a71: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a76: bipush 2
      // a77: anewarray 313
      // a7a: dup_x1
      // a7b: swap
      // a7c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a7f: bipush 1
      // a80: swap
      // a81: aastore
      // a82: dup_x2
      // a83: dup_x2
      // a84: pop
      // a85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a88: bipush 0
      // a89: swap
      // a8a: aastore
      // a8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40579 ]
      // a8e: lload 2
      // a8f: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a94: goto aa4
      // a97: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a9a: athrow
      // a9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40580 ]
      // a9e: lload 2
      // a9f: invokedynamic ø (JJ)Ldev/krypton/2l; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa4: astore 90
      // aa6: aload 55
      // aa8: aload 90
      // aaa: fload 86
      // aac: f2d
      // aad: fload 87
      // aaf: f2d
      // ab0: lload 8
      // ab2: dup2_x2
      // ab3: pop2
      // ab4: fload 86
      // ab6: fload 63
      // ab8: fadd
      // ab9: f2d
      // aba: fload 87
      // abc: fload 63
      // abe: fadd
      // abf: f2d
      // ac0: iload 10
      // ac2: i2s
      // ac3: dup_x2
      // ac4: pop
      // ac5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 737 ]
      // ac8: fload 63
      // aca: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 738 ]
      // acd: fdiv
      // ace: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40581 ]
      // ad1: lload 2
      // ad2: invokedynamic w (FFJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad7: f2d
      // ad8: bipush 8
      // ada: anewarray 313
      // add: dup_x2
      // ade: dup_x2
      // adf: pop
      // ae0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ae3: bipush 7
      // ae5: swap
      // ae6: aastore
      // ae7: dup_x2
      // ae8: dup_x2
      // ae9: pop
      // aea: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aed: bipush 6
      // aef: swap
      // af0: aastore
      // af1: dup_x1
      // af2: swap
      // af3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // af6: bipush 5
      // af7: swap
      // af8: aastore
      // af9: dup_x2
      // afa: dup_x2
      // afb: pop
      // afc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aff: bipush 4
      // b00: swap
      // b01: aastore
      // b02: dup_x2
      // b03: dup_x2
      // b04: pop
      // b05: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b08: bipush 3
      // b09: swap
      // b0a: aastore
      // b0b: dup_x2
      // b0c: dup_x2
      // b0d: pop
      // b0e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b11: bipush 2
      // b12: swap
      // b13: aastore
      // b14: dup_x2
      // b15: dup_x2
      // b16: pop
      // b17: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b1a: bipush 1
      // b1b: swap
      // b1c: aastore
      // b1d: dup_x1
      // b1e: swap
      // b1f: bipush 0
      // b20: swap
      // b21: aastore
      // b22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40582 ]
      // b25: lload 2
      // b26: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2b: iinc 85 1
      // b2e: ifnull 991
      // b31: iinc 84 1
      // b34: aload 55
      // b36: ifnull 987
      // b39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40583 ]
      // b3c: lload 2
      // b3d: invokedynamic ø (JJ)Ldev/krypton/2z; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b42: lload 29
      // b44: bipush 1
      // b45: anewarray 313
      // b48: dup_x2
      // b49: dup_x2
      // b4a: pop
      // b4b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b4e: bipush 0
      // b4f: swap
      // b50: aastore
      // b51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40584 ]
      // b54: lload 2
      // b55: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5a: lload 47
      // b5c: bipush 1
      // b5d: anewarray 313
      // b60: dup_x2
      // b61: dup_x2
      // b62: pop
      // b63: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b66: bipush 0
      // b67: swap
      // b68: aastore
      // b69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40585 ]
      // b6c: lload 2
      // b6d: invokedynamic w (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b72: lload 21
      // b74: bipush 1
      // b75: anewarray 313
      // b78: dup_x2
      // b79: dup_x2
      // b7a: pop
      // b7b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b7e: bipush 0
      // b7f: swap
      // b80: aastore
      // b81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40586 ]
      // b84: lload 2
      // b85: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8a: aload 56
      // b8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40587 ]
      // b8f: lload 2
      // b90: invokedynamic é (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b95: astore 84
      // b97: aload 0
      // b98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40588 ]
      // b9b: lload 2
      // b9c: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40589 ]
      // ba4: lload 2
      // ba5: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // baa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40590 ]
      // bad: lload 2
      // bae: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_1796; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb3: astore 85
      // bb5: aload 0
      // bb6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40591 ]
      // bb9: lload 2
      // bba: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bbf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40592 ]
      // bc2: lload 2
      // bc3: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_9779; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc8: bipush 1
      // bc9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40593 ]
      // bcc: lload 2
      // bcd: invokedynamic é (Ljava/lang/Object;ZJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd2: fstore 86
      // bd4: bipush 0
      // bd5: istore 87
      // bd7: iload 87
      // bd9: iload 59
      // bdb: if_icmpge d71
      // bde: bipush 0
      // bdf: istore 88
      // be1: iload 88
      // be3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4870 ]
      // be6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40594 ]
      // be9: lload 2
      // bea: lxor
      // beb: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf0: if_icmpge d69
      // bf3: iload 87
      // bf5: aload 55
      // bf7: ifnonnull bd9
      // bfa: aload 55
      // bfc: ifnonnull c32
      // bff: bipush 3
      // c00: if_icmpge c35
      // c03: goto c0a
      // c06: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c09: athrow
      // c0a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4871 ]
      // c0d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40595 ]
      // c10: lload 2
      // c11: lxor
      // c12: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c17: iload 87
      // c19: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4872 ]
      // c1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40596 ]
      // c1f: lload 2
      // c20: lxor
      // c21: invokedynamic s (IJ)I bsm=dev/krypton/6m.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c26: imul
      // c27: iadd
      // c28: iload 88
      // c2a: iadd
      // c2b: goto c32
      // c2e: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c31: athrow
      // c32: goto c37
      // c35: iload 88
      // c37: istore 89
      // c39: aload 80
      // c3b: iload 89
      // c3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40597 ]
      // c40: lload 2
      // c41: invokedynamic é (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c46: astore 90
      // c48: aload 90
      // c4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40598 ]
      // c4d: lload 2
      // c4e: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c53: ifeq c5d
      // c56: goto d61
      // c59: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c5c: athrow
      // c5d: fload 82
      // c5f: iload 88
      // c61: i2f
      // c62: fload 63
      // c64: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 739 ]
      // c67: fadd
      // c68: fmul
      // c69: fadd
      // c6a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 740 ]
      // c6d: fadd
      // c6e: fstore 91
      // c70: fload 83
      // c72: iload 87
      // c74: i2f
      // c75: fload 63
      // c77: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 741 ]
      // c7a: fadd
      // c7b: fmul
      // c7c: fadd
      // c7d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 742 ]
      // c80: fadd
      // c81: fstore 92
      // c83: aload 84
      // c85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40599 ]
      // c88: lload 2
      // c89: invokedynamic é (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8e: pop
      // c8f: aload 84
      // c91: fload 91
      // c93: f2d
      // c94: dload 57
      // c96: ddiv
      // c97: d2f
      // c98: fload 92
      // c9a: f2d
      // c9b: dload 57
      // c9d: ddiv
      // c9e: d2f
      // c9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40600 ]
      // ca2: lload 2
      // ca3: invokedynamic é (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca8: pop
      // ca9: aload 84
      // cab: fload 62
      // cad: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 743 ]
      // cb0: fdiv
      // cb1: f2d
      // cb2: dload 57
      // cb4: ddiv
      // cb5: d2f
      // cb6: fload 62
      // cb8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 744 ]
      // cbb: fdiv
      // cbc: f2d
      // cbd: dload 57
      // cbf: ddiv
      // cc0: d2f
      // cc1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40601 ]
      // cc4: lload 2
      // cc5: invokedynamic é (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cca: pop
      // ccb: aload 56
      // ccd: aload 55
      // ccf: ifnonnull d35
      // cd2: aload 90
      // cd4: bipush 0
      // cd5: bipush 0
      // cd6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40602 ]
      // cd9: lload 2
      // cda: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cdf: aload 90
      // ce1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40603 ]
      // ce4: lload 2
      // ce5: invokedynamic é (Ljava/lang/Object;JJ)I bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cea: bipush 1
      // ceb: if_icmpne d33
      // cee: goto cf5
      // cf1: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cf4: athrow
      // cf5: aload 90
      // cf7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40604 ]
      // cfa: lload 2
      // cfb: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d00: aload 55
      // d02: ifnonnull d30
      // d05: goto d0c
      // d08: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d0b: athrow
      // d0c: ifne d33
      // d0f: goto d16
      // d12: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d15: athrow
      // d16: aload 85
      // d18: aload 90
      // d1a: fload 86
      // d1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40605 ]
      // d1f: lload 2
      // d20: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d25: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 745 ]
      // d28: fcmpl
      // d29: goto d30
      // d2c: invokestatic dev/krypton/6m.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d2f: athrow
      // d30: ifle d55
      // d33: aload 56
      // d35: aload 0
      // d36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40606 ]
      // d39: lload 2
      // d3a: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40607 ]
      // d42: lload 2
      // d43: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d48: aload 90
      // d4a: bipush 0
      // d4b: bipush 0
      // d4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40608 ]
      // d4f: lload 2
      // d50: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d55: aload 84
      // d57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40609 ]
      // d5a: lload 2
      // d5b: invokedynamic é (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d60: pop
      // d61: iinc 88 1
      // d64: aload 55
      // d66: ifnull be1
      // d69: iinc 87 1
      // d6c: aload 55
      // d6e: ifnull bd7
      // d71: lload 51
      // d73: bipush 1
      // d74: anewarray 313
      // d77: dup_x2
      // d78: dup_x2
      // d79: pop
      // d7a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d7d: bipush 0
      // d7e: swap
      // d7f: aastore
      // d80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40610 ]
      // d83: lload 2
      // d84: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/6m.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d89: return
   }

   static {
      a.b804821ee8d998c32.a.init(6m.class, 17);
      long var25 = b ^ 98701326599703L;
      long var10001 = (var25 ^ 5190181006947694748L) & -6352226119336628872L;
      int var27 = (int)(((var25 ^ 5190181006947694748L) & -6352226119336628872L) >>> 48);
      int var28 = (int)(((var25 ^ 5190181006947694748L) & -6352226119336628872L) << 16 >>> 48);
      int var29 = (int)(var10001 << 32 >>> 32);
      long var30 = (var25 ^ 738669184642214456L) & -747177766055313425L;
      b();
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
      String var20 = "\u0090³\u008b)}\u001c\u0084\u009a.LÓwlô\u0010p\r\u0095ÐáP)¶ÚW1I&ýà\u0085\u0005\u0018ðð+\u009då\u0014÷o\u008e\u0091\u0018[zï\u0017-Åü*jØëBU\u0018\u0098§A\u008eX~²§Ë\bäí\u0002\u000bm\u0012\u000eèÁ0'\u0095\u000bæ";
      int var22 = "\u0090³\u008b)}\u001c\u0084\u009a.LÓwlô\u0010p\r\u0095ÐáP)¶ÚW1I&ýà\u0085\u0005\u0018ðð+\u009då\u0014÷o\u008e\u0091\u0018[zï\u0017-Åü*jØëBU\u0018\u0098§A\u008eX~²§Ë\bäí\u0002\u000bm\u0012\u000eèÁ0'\u0095\u000bæ"
         .length();
      char var19 = ' ';
      int var18 = -1;

      while (true) {
         byte[] var24 = var16.doFinal(var20.substring(++var18, var18 + var19).getBytes("ISO-8859-1"));
         String var43 = a(var24).intern();
         byte var37 = -1;
         var23[var21++] = var43;
         if ((var18 += var19) >= var22) {
            c = var23;
            d = new String[3];
            k = new HashMap(13);
            Cipher var5;
            var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var6 = 1; var6 < 8; var6++) {
               var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var11 = new long[16];
            int var8 = 0;
            String var9 = "\nä\u0014¤\u001c},ðÙk½È2'2Ãì\u0005åÑ.Çø&J\u001d\u0086G h\u0080h\u0086©p°\u0091\u0012tkþ¾Ó\u0092ëûæ\u0006.C\u0010wÃiégö[ßW@\u0006?Düd¨\u0094Y\u008cR<bw}÷=Ü##uC.'\u008bj\u0089?ñ\u0014µ!\u008c¨À\u0001Äîÿ\u0091\u0018\u001aÑÜÆ|r-×Ã\u0002<";
            int var10 = "\nä\u0014¤\u001c},ðÙk½È2'2Ãì\u0005åÑ.Çø&J\u001d\u0086G h\u0080h\u0086©p°\u0091\u0012tkþ¾Ó\u0092ëûæ\u0006.C\u0010wÃiégö[ßW@\u0006?Düd¨\u0094Y\u008cR<bw}÷=Ü##uC.'\u008bj\u0089?ñ\u0014µ!\u008c¨À\u0001Äîÿ\u0091\u0018\u001aÑÜÆ|r-×Ã\u0002<"
               .length();
            byte var7 = 0;

            label42:
            while (true) {
               byte var39 = var7;
               var7 += 8;
               byte[] var12 = var9.substring(var39, var7).getBytes("ISO-8859-1");
               long[] var35 = var11;
               int var40 = var8++;
               long var46 = (var12[0] & 255L) << 56
                  | (var12[1] & 255L) << 48
                  | (var12[2] & 255L) << 40
                  | (var12[3] & 255L) << 32
                  | (var12[4] & 255L) << 24
                  | (var12[5] & 255L) << 16
                  | (var12[6] & 255L) << 8
                  | var12[7] & 255L;
               byte var51 = -1;

               while (true) {
                  long var13 = var46;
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
                  long var54 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  switch (var51) {
                     case 0:
                        var35[var40] = var54;
                        if (var7 >= var10) {
                           i = var11;
                           j = new Integer[16];
                           0 = c<"s">(9872, var25 ^ 9178377109871855213L);
                           9 = c<"s">(5120, var25 ^ 9055314394909586675L);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long var2 = -4219664034640088851L;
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
                           long var49 = (var4[0] & 255L) << 56
                              | (var4[1] & 255L) << 48
                              | (var4[2] & 255L) << 40
                              | (var4[3] & 255L) << 32
                              | (var4[4] & 255L) << 24
                              | (var4[5] & 255L) << 16
                              | (var4[6] & 255L) << 8
                              | var4[7] & 255L;
                           byte var42 = -1;
                           o = var49;
                           3 = new 2l((short)var27, (char)var28, var29);
                           4N = new 2l(
                              c<"s">(28967, 7237537213330805211L ^ var25),
                              c<"s">(6915, 5561917261760347130L ^ var25),
                              c<"s">(6915, 5561917261760347130L ^ var25),
                              c<"s">(1420, 8890969962840466802L ^ var25),
                              var30
                           );
                           6 = new 2l(
                              c<"s">(6915, 5561917261760347130L ^ var25),
                              c<"s">(6915, 5561917261760347130L ^ var25),
                              c<"s">(6915, 5561917261760347130L ^ var25),
                              c<"s">(13477, 45107890656613471L ^ var25),
                              var30
                           );
                           4J = new 2l((short)var27, (char)var28, var29);
                           return;
                        }
                        break;
                     default:
                        var35[var40] = var54;
                        if (var7 < var10) {
                           continue label42;
                        }

                        var9 = "\u0005jH\u00adí3/þUô¯Vå:ùP";
                        var10 = "\u0005jH\u00adí3/þUô¯Vå:ùP".length();
                        var7 = 0;
                  }

                  byte var41 = var7;
                  var7 += 8;
                  var12 = var9.substring(var41, var7).getBytes("ISO-8859-1");
                  var35 = var11;
                  var40 = var8++;
                  var46 = (var12[0] & 255L) << 56
                     | (var12[1] & 255L) << 48
                     | (var12[2] & 255L) << 40
                     | (var12[3] & 255L) << 32
                     | (var12[4] & 255L) << 24
                     | (var12[5] & 255L) << 16
                     | (var12[6] & 255L) << 8
                     | var12[7] & 255L;
                  var51 = 0;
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
         if ((var5 = (int)Constants.ci<"c",4873>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",40611>()) ^ (int)Constants.ci<"c",4874>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",24154>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",24155>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",24156>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",24157>());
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
            (String)Constants.cs<"c",24158>() + (String)Constants.cs<"c",24159>() + var1 + (String)Constants.cs<"c",24160>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",40612>()) ^ (int)Constants.ci<"c",4875>();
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
                  Cipher.getInstance((String)Constants.cs<"c",24161>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",24162>()),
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
            throw new RuntimeException((String)Constants.cs<"c",24163>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4876>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4877>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4878>()) << 8
            | var10[7] & (int)Constants.ci<"c",4879>();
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
            (String)Constants.cs<"c",24164>() + (String)Constants.cs<"c",24165>() + var1 + (String)Constants.cs<"c",24166>() + var2.toString(), var5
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
               case 0 -> 10;
               case 1 -> 36;
               case 2 -> 51;
               case 3 -> 12;
               case 4 -> 34;
               case 5 -> 63;
               case 6 -> 14;
               case 7 -> 61;
               case 8 -> 54;
               case 9 -> 27;
               case 10 -> 1;
               case 11 -> 16;
               case 12 -> 17;
               case 13 -> 21;
               case 14 -> 49;
               case 15 -> 4;
               case 16 -> 23;
               case 17 -> 41;
               case 18 -> 58;
               case 19 -> 57;
               case 20 -> 13;
               case 21 -> 48;
               case 22 -> 55;
               case 23 -> 45;
               case 24 -> 32;
               case 25 -> 5;
               case 26 -> 15;
               case 27 -> 30;
               case 28 -> 40;
               case 29 -> 42;
               case 30 -> 25;
               case 31 -> 59;
               case 32 -> 62;
               case 33 -> 43;
               case 34 -> 7;
               case 35 -> 11;
               case 36 -> 47;
               case 37 -> 33;
               case 38 -> 52;
               case 39 -> 35;
               case 40 -> 26;
               case 41 -> 19;
               case 42 -> 53;
               case 43 -> 9;
               case 44 -> 44;
               case 45 -> 50;
               case 46 -> 38;
               case 47 -> 2;
               case 48 -> 37;
               case 49 -> 8;
               case 50 -> 6;
               case 51 -> 31;
               case 52 -> 28;
               case 53 -> 3;
               case 54 -> 60;
               case 55 -> 0;
               case 56 -> 46;
               case 57 -> 24;
               case 58 -> 18;
               case 59 -> 20;
               case 60 -> 22;
               case 61 -> 39;
               case 62 -> 29;
               default -> 56;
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
      p[0] = (String)Constants.cs<"c",24167>();
      var10000[1] = (String)Constants.cs<"c",24168>();
      var10000[2] = (String)Constants.cs<"c",24169>();
      var10000[3] = float.class;
      q[3] = (String)Constants.cs<"c",24170>();
      var10000[4] = (String)Constants.cs<"c",24171>();
      var10000[5] = boolean.class;
      q[5] = (String)Constants.cs<"c",24172>();
      var10000[6] = (String)Constants.cs<"c",24173>();
      var10000[7] = (String)Constants.cs<"c",24174>();
      var10000[8] = (String)Constants.cs<"c",24175>();
      var10000[9] = (String)Constants.cs<"c",24176>();
      var10000[10] = (String)Constants.cs<"c",24177>();
      var10000[11] = (String)Constants.cs<"c",24178>();
      var10000[12] = void.class;
      q[12] = (String)Constants.cs<"c",24179>();
      var10000[13] = (String)Constants.cs<"c",24180>();
      var10000[14] = (String)Constants.cs<"c",24181>();
      var10000[15] = (String)Constants.cs<"c",24182>();
      var10000[16] = (String)Constants.cs<"c",24183>();
      var10000[17] = (String)Constants.cs<"c",24184>();
      var10000[18] = (String)Constants.cs<"c",24185>();
      var10000[19] = (String)Constants.cs<"c",24186>();
      var10000[20] = (String)Constants.cs<"c",24187>();
      var10000[21] = int.class;
      q[21] = (String)Constants.cs<"c",24188>();
      var10000[22] = (String)Constants.cs<"c",24189>();
      var10000[23] = (String)Constants.cs<"c",24190>();
      var10000[24] = double.class;
      q[24] = (String)Constants.cs<"c",24191>();
      var10000[25] = (String)Constants.cs<"c",24192>();
      var10000[26] = (String)Constants.cs<"c",24193>();
      var10000[27] = (String)Constants.cs<"c",24194>();
      var10000[28] = (String)Constants.cs<"c",24195>();
      var10000[29] = (String)Constants.cs<"c",24196>();
      var10000[30] = (String)Constants.cs<"c",24197>();
      var10000[31] = (String)Constants.cs<"c",24198>();
      var10000[32] = long.class;
      q[32] = (String)Constants.cs<"c",24199>();
      var10000[33] = (String)Constants.cs<"c",24200>();
      var10000[34] = (String)Constants.cs<"c",24201>();
      var10000[35] = (String)Constants.cs<"c",24202>();
      var10000[36] = (String)Constants.cs<"c",24203>();
      var10000[37] = (String)Constants.cs<"c",24204>();
      var10000[38] = (String)Constants.cs<"c",24205>();
      var10000[39] = (String)Constants.cs<"c",24206>();
      var10000[40] = (String)Constants.cs<"c",24207>();
      var10000[41] = (String)Constants.cs<"c",24208>();
      var10000[42] = (String)Constants.cs<"c",24209>();
      var10000[43] = (String)Constants.cs<"c",24210>();
      var10000[44] = (String)Constants.cs<"c",24211>();
      var10000[45] = (String)Constants.cs<"c",24212>();
      var10000[46] = (String)Constants.cs<"c",24213>();
      var10000[47] = (String)Constants.cs<"c",24214>();
      var10000[48] = (String)Constants.cs<"c",24215>();
      var10000[49] = (String)Constants.cs<"c",24216>();
      var10000[50] = (String)Constants.cs<"c",24217>();
      var10000[51] = (String)Constants.cs<"c",24218>();
      var10000[52] = (String)Constants.cs<"c",24219>();
      var10000[53] = (String)Constants.cs<"c",24220>();
      var10000[54] = (String)Constants.cs<"c",24221>();
      var10000[55] = (String)Constants.cs<"c",24222>();
      var10000[56] = (String)Constants.cs<"c",24223>();
      var10000[57] = (String)Constants.cs<"c",24224>();
      var10000[58] = (String)Constants.cs<"c",24225>();
      var10000[59] = (String)Constants.cs<"c",24226>();
      var10000[60] = (String)Constants.cs<"c",24227>();
      var10000[61] = (String)Constants.cs<"c",24228>();
      var10000[62] = (String)Constants.cs<"c",24229>();
      var10000[63] = (String)Constants.cs<"c",24230>();
      var10000[64] = (String)Constants.cs<"c",24231>();
      var10000[65] = (String)Constants.cs<"c",24232>();
      var10000[66] = (String)Constants.cs<"c",24233>();
      var10000[67] = (String)Constants.cs<"c",24234>();
      var10000[68] = (String)Constants.cs<"c",24235>();
      var10000[69] = (String)Constants.cs<"c",24236>();
      var10000[70] = (String)Constants.cs<"c",24237>();
      var10000[71] = (String)Constants.cs<"c",24238>();
      var10000[72] = (String)Constants.cs<"c",24239>();
      var10000[73] = (String)Constants.cs<"c",24240>();
      var10000[74] = (String)Constants.cs<"c",24241>();
      var10000[75] = (String)Constants.cs<"c",24242>();
      var10000[76] = (String)Constants.cs<"c",24243>();
      var10000[77] = (String)Constants.cs<"c",24244>();
      var10000[78] = (String)Constants.cs<"c",24245>();
      var10000[79] = (String)Constants.cs<"c",24246>();
      var10000[80] = (String)Constants.cs<"c",24247>();
      var10000[81] = (String)Constants.cs<"c",24248>();
      var10000[82] = (String)Constants.cs<"c",24249>();
      var10000[83] = (String)Constants.cs<"c",24250>();
      var10000[84] = (String)Constants.cs<"c",24251>();
      var10000[85] = (String)Constants.cs<"c",24252>();
      var10000[86] = (String)Constants.cs<"c",24253>();
      var10000[87] = (String)Constants.cs<"c",24254>();
      var10000[88] = (String)Constants.cs<"c",24255>();
      var10000[89] = (String)Constants.cs<"c",24256>();
      var10000[90] = (String)Constants.cs<"c",24257>();
      var10000[91] = (String)Constants.cs<"c",24258>();
      var10000[92] = (String)Constants.cs<"c",24259>();
      var10000[93] = (String)Constants.cs<"c",24260>();
      var10000[94] = (String)Constants.cs<"c",24261>();
      var10000[95] = (String)Constants.cs<"c",24262>();
      var10000[96] = (String)Constants.cs<"c",24263>();
      var10000[97] = (String)Constants.cs<"c",24264>();
      var10000[98] = (String)Constants.cs<"c",24265>();
      var10000[99] = (String)Constants.cs<"c",24266>();
      var10000[100] = (String)Constants.cs<"c",24267>();
      var10000[101] = (String)Constants.cs<"c",24268>();
      var10000[102] = (String)Constants.cs<"c",24269>();
      var10000[103] = (String)Constants.cs<"c",24270>();
      var10000[104] = (String)Constants.cs<"c",24271>();
      var10000[105] = (String)Constants.cs<"c",24272>();
      var10000[106] = (String)Constants.cs<"c",24273>();
      var10000[107] = (String)Constants.cs<"c",24274>();
      var10000[108] = (String)Constants.cs<"c",24275>();
      var10000[109] = (String)Constants.cs<"c",24276>();
      var10000[110] = (String)Constants.cs<"c",24277>();
      var10000[111] = (String)Constants.cs<"c",24278>();
      var10000[112] = (String)Constants.cs<"c",24279>();
      var10000[113] = (String)Constants.cs<"c",24280>();
      var10000[114] = (String)Constants.cs<"c",24281>();
      var10000[115] = (String)Constants.cs<"c",24282>();
      var10000[116] = (String)Constants.cs<"c",24283>();
      var10000[117] = (String)Constants.cs<"c",24284>();
      var10000[118] = (String)Constants.cs<"c",24285>();
      var10000[119] = (String)Constants.cs<"c",24286>();
      var10000[120] = (String)Constants.cs<"c",24287>();
      var10000[121] = (String)Constants.cs<"c",24288>();
      var10000[122] = (String)Constants.cs<"c",24289>();
      var10000[123] = (String)Constants.cs<"c",24290>();
      var10000[124] = (String)Constants.cs<"c",24291>();
      var10000[125] = (String)Constants.cs<"c",24292>();
      var10000[126] = (String)Constants.cs<"c",24293>();
      var10000[127] = (String)Constants.cs<"c",24294>();
      var10000[128] = (String)Constants.cs<"c",24295>();
      var10000[129] = (String)Constants.cs<"c",24296>();
      var10000[130] = (String)Constants.cs<"c",24297>();
      var10000[131] = (String)Constants.cs<"c",24298>();
      var10000[132] = (String)Constants.cs<"c",24299>();
      var10000[133] = (String)Constants.cs<"c",24300>();
      var10000[134] = (String)Constants.cs<"c",24301>();
      var10000[135] = (String)Constants.cs<"c",24302>();
      var10000[136] = (String)Constants.cs<"c",24303>();
      var10000[137] = (String)Constants.cs<"c",24304>();
      var10000[138] = (String)Constants.cs<"c",24305>();
      var10000[139] = (String)Constants.cs<"c",24306>();
      var10000[140] = (String)Constants.cs<"c",24307>();
      var10000[141] = (String)Constants.cs<"c",24308>();
      var10000[142] = (String)Constants.cs<"c",24309>();
      var10000[143] = (String)Constants.cs<"c",24310>();
      var10000[144] = (String)Constants.cs<"c",24311>();
      var10000[145] = (String)Constants.cs<"c",24312>();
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

            if (var12.getName().equals((String)Constants.cs<"c",24313>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",24314>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",40613>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",24315>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",40614>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",24316>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",24317>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",24318>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",40615>(), 0L);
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
         if (var8 != 'I' && var8 != 'h' && var8 != 248 && var8 != 203) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",24319>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",24320>()))
            .append((String)Constants.cs<"c",24321>())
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
            (String)Constants.cs<"c",24322>() + (String)Constants.cs<"c",24323>() + var1 + (String)Constants.cs<"c",24324>() + var2.toString(), var5
         );
      }
   }
}
