package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2791;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2919;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6880;

public class 6i extends 5u {
   private final Map 5;
   private 49 9;
   private 4X 6;
   private 4j 8;
   private 4j 2;
   private 4j 3;
   private 4Z 4;
   private long 1;
   private Map 0;
   private static final long b = dev.krypton.d.a(-6734778738119676663L, -1129442572513152095L, MethodHandles.lookup().lookupClass()).a(135872953966272L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[233];
   private static final String[] p = new String[233];

   public _i/* $VF was: 6i*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",39383>()) & (long)Constants.cl<"c",39384>();
      super(var3);
      this.5 = new ConcurrentHashMap();
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 6*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6i.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39385 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39386 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39387 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39388 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39389 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 023: astore 8
      // 025: aload 0
      // 026: aload 8
      // 028: ifnonnull 04f
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39390 ]
      // 02e: lload 2
      // 02f: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39391 ]
      // 037: lload 2
      // 038: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ifnull 067
      // 040: goto 047
      // 043: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 046: athrow
      // 047: aload 0
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 04e: athrow
      // 04f: aload 8
      // 051: ifnonnull 06d
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39392 ]
      // 057: lload 2
      // 058: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ifnonnull 06c
      // 060: goto 067
      // 063: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 066: athrow
      // 067: return
      // 068: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 06b: athrow
      // 06c: aload 0
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39393 ]
      // 070: lload 2
      // 071: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39394 ]
      // 079: lload 2
      // 07a: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39395 ]
      // 082: lload 2
      // 083: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39396 ]
      // 08b: lload 2
      // 08c: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: istore 9
      // 093: aload 0
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39397 ]
      // 097: lload 2
      // 098: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39398 ]
      // 0a0: lload 2
      // 0a1: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39399 ]
      // 0a9: lload 2
      // 0aa: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39400 ]
      // 0b2: lload 2
      // 0b3: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: istore 10
      // 0ba: aload 0
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39401 ]
      // 0be: lload 2
      // 0bf: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lload 6
      // 0c6: bipush 1
      // 0c7: anewarray 139
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39402 ]
      // 0d6: lload 2
      // 0d7: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: istore 11
      // 0de: bipush 0
      // 0df: istore 12
      // 0e1: iload 12
      // 0e3: iload 11
      // 0e5: if_icmpgt 1ab
      // 0e8: iload 12
      // 0ea: ineg
      // 0eb: iload 9
      // 0ed: iadd
      // 0ee: istore 13
      // 0f0: iload 13
      // 0f2: iload 12
      // 0f4: iload 9
      // 0f6: iadd
      // 0f7: if_icmpgt 140
      // 0fa: aload 0
      // 0fb: iload 13
      // 0fd: iload 10
      // 0ff: iload 12
      // 101: iadd
      // 102: iload 11
      // 104: isub
      // 105: aload 1
      // 106: lload 4
      // 108: bipush 4
      // 109: anewarray 139
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 3
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: bipush 2
      // 118: swap
      // 119: aastore
      // 11a: dup_x1
      // 11b: swap
      // 11c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11f: bipush 1
      // 120: swap
      // 121: aastore
      // 122: dup_x1
      // 123: swap
      // 124: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 127: bipush 0
      // 128: swap
      // 129: aastore
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39403 ]
      // 12d: lload 2
      // 12e: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 8
      // 135: ifnonnull 14a
      // 138: iinc 13 1
      // 13b: aload 8
      // 13d: ifnull 0f0
      // 140: iload 12
      // 142: ineg
      // 143: bipush 1
      // 144: iadd
      // 145: iload 9
      // 147: iadd
      // 148: istore 13
      // 14a: iload 13
      // 14c: iload 12
      // 14e: iload 9
      // 150: iadd
      // 151: if_icmpge 1a3
      // 154: aload 0
      // 155: iload 13
      // 157: iload 10
      // 159: iload 12
      // 15b: isub
      // 15c: iload 11
      // 15e: iadd
      // 15f: aload 8
      // 161: ifnonnull 105
      // 164: goto 16b
      // 167: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 16a: athrow
      // 16b: bipush 1
      // 16c: iadd
      // 16d: aload 1
      // 16e: lload 4
      // 170: bipush 4
      // 171: anewarray 139
      // 174: dup_x2
      // 175: dup_x2
      // 176: pop
      // 177: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17a: bipush 3
      // 17b: swap
      // 17c: aastore
      // 17d: dup_x1
      // 17e: swap
      // 17f: bipush 2
      // 180: swap
      // 181: aastore
      // 182: dup_x1
      // 183: swap
      // 184: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 187: bipush 1
      // 188: swap
      // 189: aastore
      // 18a: dup_x1
      // 18b: swap
      // 18c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18f: bipush 0
      // 190: swap
      // 191: aastore
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39404 ]
      // 195: lload 2
      // 196: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 8
      // 19d: iinc 13 1
      // 1a0: ifnull 14a
      // 1a3: iinc 12 1
      // 1a6: aload 8
      // 1a8: ifnull 0e1
      // 1ab: return
   }

   private void _K/* $VF was: 6K*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast dev/krypton/71
      // 007: astore 3
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Integer
      // 00e: invokevirtual java/lang/Integer.intValue ()I
      // 011: istore 6
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 4
      // 01e: pop
      // 01f: getstatic dev/krypton/6i.b J
      // 022: lload 4
      // 024: lxor
      // 025: lstore 4
      // 027: lload 4
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39405 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39406 ]
      // 031: land
      // 032: lstore 7
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39407 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39408 ]
      // 03c: land
      // 03d: lstore 9
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39409 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39410 ]
      // 047: land
      // 048: lstore 11
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39411 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39412 ]
      // 052: land
      // 053: lstore 13
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39413 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39414 ]
      // 05d: land
      // 05e: lstore 15
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39415 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39416 ]
      // 068: land
      // 069: lstore 17
      // 06b: pop2
      // 06c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 06f: astore 19
      // 071: iload 6
      // 073: aload 1
      // 074: bipush 1
      // 075: aaload
      // 076: checkcast java/lang/Integer
      // 079: invokevirtual java/lang/Integer.intValue ()I
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39417 ]
      // 07f: lload 4
      // 081: invokedynamic O (IIJJ)J bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: lstore 20
      // 088: aload 0
      // 089: aload 19
      // 08b: ifnonnull 0e0
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39418 ]
      // 091: lload 4
      // 093: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: lload 20
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39419 ]
      // 09d: lload 4
      // 09f: invokedynamic O (JJJ)Ljava/lang/Long; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39420 ]
      // 0a7: lload 4
      // 0a9: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ifeq 4d4
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0b7: athrow
      // 0b8: aload 0
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39421 ]
      // 0bc: lload 4
      // 0be: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: lload 20
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39422 ]
      // 0c8: lload 4
      // 0ca: invokedynamic O (JJJ)Ljava/lang/Long; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39423 ]
      // 0d2: lload 4
      // 0d4: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: goto 0e0
      // 0dc: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0df: athrow
      // 0e0: checkcast java/util/Map
      // 0e3: astore 22
      // 0e5: aload 22
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39424 ]
      // 0ea: lload 4
      // 0ec: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39425 ]
      // 0f4: lload 4
      // 0f6: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: astore 23
      // 0fd: aload 23
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39426 ]
      // 102: lload 4
      // 104: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ifeq 4d4
      // 10c: aload 23
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39427 ]
      // 111: lload 4
      // 113: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: checkcast java/util/Map$Entry
      // 11b: astore 24
      // 11d: aload 24
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39428 ]
      // 122: lload 4
      // 124: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: checkcast dev/krypton/0K
      // 12c: astore 25
      // 12e: bipush 0
      // 12f: istore 26
      // 131: aload 0
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39429 ]
      // 135: lload 4
      // 137: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4Z; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: lload 11
      // 13e: bipush 1
      // 13f: anewarray 139
      // 142: dup_x2
      // 143: dup_x2
      // 144: pop
      // 145: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39430 ]
      // 14e: lload 4
      // 150: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39431 ]
      // 158: lload 4
      // 15a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: astore 27
      // 161: aload 27
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39432 ]
      // 166: lload 4
      // 168: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ifeq 21e
      // 170: aload 27
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39433 ]
      // 175: lload 4
      // 177: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: checkcast dev/krypton/3Y
      // 17f: astore 28
      // 181: aload 19
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39434 ]
      // 186: lload 4
      // 188: lcmp
      // 189: iflt 191
      // 18c: ifnonnull 22a
      // 18f: aload 19
      // 191: lload 4
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39435 ]
      // 196: lcmp
      // 197: ifge 1fd
      // 19a: ifnonnull 1fb
      // 19d: goto 1a4
      // 1a0: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1a3: athrow
      // 1a4: aload 25
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39436 ]
      // 1a9: lload 4
      // 1ab: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: lload 9
      // 1b2: bipush 1
      // 1b3: anewarray 139
      // 1b6: dup_x2
      // 1b7: dup_x2
      // 1b8: pop
      // 1b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39437 ]
      // 1c2: lload 4
      // 1c4: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: aload 28
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39438 ]
      // 1ce: lload 4
      // 1d0: invokedynamic Õ (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: lload 9
      // 1d7: bipush 1
      // 1d8: anewarray 139
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e1: bipush 0
      // 1e2: swap
      // 1e3: aastore
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39439 ]
      // 1e7: lload 4
      // 1e9: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: if_icmpne 209
      // 1f1: goto 1f8
      // 1f4: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1f7: athrow
      // 1f8: bipush 1
      // 1f9: istore 26
      // 1fb: aload 19
      // 1fd: lload 4
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39440 ]
      // 202: lcmp
      // 203: ifge 20b
      // 206: ifnull 21e
      // 209: aload 19
      // 20b: ifnull 161
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39441 ]
      // 211: lload 4
      // 213: lcmp
      // 214: ifle 181
      // 217: goto 21e
      // 21a: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 21d: athrow
      // 21e: iload 26
      // 220: ifne 22a
      // 223: goto 0fd
      // 226: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 229: athrow
      // 22a: aload 25
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39442 ]
      // 22f: lload 4
      // 231: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: astore 27
      // 238: new dev/krypton/2l
      // 23b: dup
      // 23c: aload 27
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39443 ]
      // 241: lload 4
      // 243: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: aload 27
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39444 ]
      // 24d: lload 4
      // 24f: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aload 27
      // 256: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39445 ]
      // 259: lload 4
      // 25b: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4797 ]
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39446 ]
      // 266: lload 4
      // 268: lxor
      // 269: invokedynamic t (IJ)I bsm=dev/krypton/6i.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: lload 17
      // 270: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 273: astore 28
      // 275: aload 24
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39447 ]
      // 27a: lload 4
      // 27c: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: checkcast java/util/Set
      // 284: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39448 ]
      // 287: lload 4
      // 289: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: astore 29
      // 290: aload 29
      // 292: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39449 ]
      // 295: lload 4
      // 297: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: ifeq 4c6
      // 29f: aload 29
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39450 ]
      // 2a4: lload 4
      // 2a6: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: checkcast net/minecraft/class_243
      // 2ae: aload 19
      // 2b0: ifnonnull 129
      // 2b3: astore 30
      // 2b5: lload 4
      // 2b7: aload 3
      // 2b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39451 ]
      // 2bb: lload 4
      // 2bd: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: aload 30
      // 2c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39452 ]
      // 2c7: lload 4
      // 2c9: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: aload 30
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39453 ]
      // 2d3: lload 4
      // 2d5: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: aload 30
      // 2dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39454 ]
      // 2df: lload 4
      // 2e1: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: aload 30
      // 2e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39455 ]
      // 2eb: lload 4
      // 2ed: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2317 ]
      // 2f5: dadd
      // 2f6: aload 30
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39456 ]
      // 2fb: lload 4
      // 2fd: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2318 ]
      // 305: dadd
      // 306: aload 30
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39457 ]
      // 30b: lload 4
      // 30d: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2319 ]
      // 315: dadd
      // 316: aload 28
      // 318: aload 28
      // 31a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39458 ]
      // 31d: lload 4
      // 31f: invokedynamic ¥ (JJ)Ldev/krypton/1H; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: bipush 0
      // 325: lload 15
      // 327: bipush 11
      // 329: anewarray 139
      // 32c: dup_x2
      // 32d: dup_x2
      // 32e: pop
      // 32f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 332: bipush 10
      // 334: swap
      // 335: aastore
      // 336: dup_x1
      // 337: swap
      // 338: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 33b: bipush 9
      // 33d: swap
      // 33e: aastore
      // 33f: dup_x1
      // 340: swap
      // 341: bipush 8
      // 343: swap
      // 344: aastore
      // 345: dup_x1
      // 346: swap
      // 347: bipush 7
      // 349: swap
      // 34a: aastore
      // 34b: dup_x1
      // 34c: swap
      // 34d: bipush 6
      // 34f: swap
      // 350: aastore
      // 351: dup_x2
      // 352: dup_x2
      // 353: pop
      // 354: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 357: bipush 5
      // 358: swap
      // 359: aastore
      // 35a: dup_x2
      // 35b: dup_x2
      // 35c: pop
      // 35d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 360: bipush 4
      // 361: swap
      // 362: aastore
      // 363: dup_x2
      // 364: dup_x2
      // 365: pop
      // 366: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 369: bipush 3
      // 36a: swap
      // 36b: aastore
      // 36c: dup_x2
      // 36d: dup_x2
      // 36e: pop
      // 36f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 372: bipush 2
      // 373: swap
      // 374: aastore
      // 375: dup_x2
      // 376: dup_x2
      // 377: pop
      // 378: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37b: bipush 1
      // 37c: swap
      // 37d: aastore
      // 37e: dup_x2
      // 37f: dup_x2
      // 380: pop
      // 381: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 384: bipush 0
      // 385: swap
      // 386: aastore
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39459 ]
      // 38a: lload 4
      // 38c: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39460 ]
      // 394: lcmp
      // 395: ifge 275
      // 398: aload 0
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39461 ]
      // 39c: lload 4
      // 39e: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: lload 13
      // 3a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39462 ]
      // 3a8: lload 4
      // 3aa: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3af: ifeq 4c1
      // 3b2: new dev/krypton/2l
      // 3b5: dup
      // 3b6: aload 27
      // 3b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39463 ]
      // 3bb: lload 4
      // 3bd: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: aload 27
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39464 ]
      // 3c7: lload 4
      // 3c9: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: aload 27
      // 3d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39465 ]
      // 3d3: lload 4
      // 3d5: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4798 ]
      // 3dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39466 ]
      // 3e0: lload 4
      // 3e2: lxor
      // 3e3: invokedynamic t (IJ)I bsm=dev/krypton/6i.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: lload 17
      // 3ea: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 3ed: astore 31
      // 3ef: aload 3
      // 3f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39467 ]
      // 3f3: lload 4
      // 3f5: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39468 ]
      // 3fd: lload 4
      // 3ff: invokedynamic ¥ (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39469 ]
      // 407: lload 4
      // 409: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39470 ]
      // 411: lload 4
      // 413: invokedynamic ¥ (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39471 ]
      // 41b: lload 4
      // 41d: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: lload 7
      // 424: dup2_x2
      // 425: pop2
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39472 ]
      // 429: lload 4
      // 42b: invokedynamic ¥ (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39473 ]
      // 433: lload 4
      // 435: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: aload 30
      // 43c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39474 ]
      // 43f: lload 4
      // 441: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2320 ]
      // 449: dadd
      // 44a: aload 30
      // 44c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39475 ]
      // 44f: lload 4
      // 451: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2321 ]
      // 459: dadd
      // 45a: aload 30
      // 45c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39476 ]
      // 45f: lload 4
      // 461: invokedynamic Ä (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2322 ]
      // 469: dadd
      // 46a: aload 31
      // 46c: bipush 8
      // 46e: anewarray 139
      // 471: dup_x1
      // 472: swap
      // 473: bipush 7
      // 475: swap
      // 476: aastore
      // 477: dup_x2
      // 478: dup_x2
      // 479: pop
      // 47a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47d: bipush 6
      // 47f: swap
      // 480: aastore
      // 481: dup_x2
      // 482: dup_x2
      // 483: pop
      // 484: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 487: bipush 5
      // 488: swap
      // 489: aastore
      // 48a: dup_x2
      // 48b: dup_x2
      // 48c: pop
      // 48d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 490: bipush 4
      // 491: swap
      // 492: aastore
      // 493: dup_x2
      // 494: dup_x2
      // 495: pop
      // 496: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 499: bipush 3
      // 49a: swap
      // 49b: aastore
      // 49c: dup_x2
      // 49d: dup_x2
      // 49e: pop
      // 49f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a2: bipush 2
      // 4a3: swap
      // 4a4: aastore
      // 4a5: dup_x2
      // 4a6: dup_x2
      // 4a7: pop
      // 4a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ab: bipush 1
      // 4ac: swap
      // 4ad: aastore
      // 4ae: dup_x2
      // 4af: dup_x2
      // 4b0: pop
      // 4b1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b4: bipush 0
      // 4b5: swap
      // 4b6: aastore
      // 4b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39477 ]
      // 4ba: lload 4
      // 4bc: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c1: aload 19
      // 4c3: ifnull 290
      // 4c6: lload 4
      // 4c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39478 ]
      // 4cb: lcmp
      // 4cc: ifgt 131
      // 4cf: aload 19
      // 4d1: ifnull 0fd
      // 4d4: return
   }

   @3T
   public void _/* $VF was: 6*/(2K param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6i.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39479 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39480 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39481 ]
      // 011: land
      // 012: lstore 4
      // 014: pop2
      // 015: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 018: astore 6
      // 01a: aload 0
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39482 ]
      // 01e: lload 2
      // 01f: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: lload 4
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39483 ]
      // 029: lload 2
      // 02a: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 6
      // 031: ifnonnull 058
      // 034: ifeq 05b
      // 037: goto 03e
      // 03a: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 03d: athrow
      // 03e: aload 1
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39484 ]
      // 042: lload 2
      // 043: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39485 ]
      // 04b: lload 2
      // 04c: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: goto 058
      // 054: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 057: athrow
      // 058: ifeq 05c
      // 05b: return
      // 05c: new net/minecraft/class_1923
      // 05f: dup
      // 060: aload 1
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39486 ]
      // 064: lload 2
      // 065: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: invokespecial net/minecraft/class_1923.<init> (Lnet/minecraft/class_2338;)V
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39487 ]
      // 070: lload 2
      // 071: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: lstore 7
      // 078: aload 0
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39488 ]
      // 07c: lload 2
      // 07d: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: lload 7
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39489 ]
      // 087: lload 2
      // 088: invokedynamic O (JJJ)Ljava/lang/Long; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39490 ]
      // 090: lload 2
      // 091: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifeq 114
      // 099: aload 1
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39491 ]
      // 09d: lload 2
      // 09e: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39492 ]
      // 0a6: lload 2
      // 0a7: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: astore 9
      // 0ae: aload 0
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39493 ]
      // 0b2: lload 2
      // 0b3: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: lload 7
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39494 ]
      // 0bd: lload 2
      // 0be: invokedynamic O (JJJ)Ljava/lang/Long; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39495 ]
      // 0c6: lload 2
      // 0c7: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: checkcast java/util/Map
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39496 ]
      // 0d2: lload 2
      // 0d3: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39497 ]
      // 0db: lload 2
      // 0dc: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 10
      // 0e3: aload 10
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39498 ]
      // 0e8: lload 2
      // 0e9: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ifeq 114
      // 0f1: aload 10
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39499 ]
      // 0f6: lload 2
      // 0f7: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: checkcast java/util/Set
      // 0ff: astore 11
      // 101: aload 6
      // 103: aload 11
      // 105: aload 9
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39500 ]
      // 10a: lload 2
      // 10b: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: pop
      // 111: ifnull 0e3
      // 114: return
   }

   private void _z/* $VF was: 4z*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",39501>()) & (long)Constants.cl<"c",39502>();
      long var6 = (var2 ^ (long)Constants.cl<"c",39503>()) & (long)Constants.cl<"c",39504>();
      0Z[] var8 = 7G.1();

      try {
         if (e<"Ä">(e<"Ä">(this, (long)Constants.cl<"c",39505>(), var2), (long)Constants.cl<"c",39506>(), var2) == null) {
            return;
         }
      } catch (NumberFormatException var11) {
         throw a(var11);
      }

      Iterator var9 = e<"Õ">(e<"O">(new Object[]{var4}, (long)Constants.cl<"c",39507>(), var2), (long)Constants.cl<"c",39508>(), var2);

      while (e<"Õ">(var9, (long)Constants.cl<"c",39509>(), var2)) {
         class_2818 var10 = (class_2818)e<"Õ">(var9, (long)Constants.cl<"c",39510>(), var2);
         e<"Õ">(this, new Object[]{var6, var10}, (long)Constants.cl<"c",39511>(), var2);
         if (var8 != null) {
            break;
         }
      }
   }

   private void _4/* $VF was: 44*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/6i.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39512 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39513 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39514 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39515 ]
      // 26: land
      // 27: lstore 6
      // 29: pop2
      // 2a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2d: astore 8
      // 2f: aload 0
      // 30: aload 8
      // 32: ifnonnull 8e
      // 35: lload 4
      // 37: bipush 1
      // 38: anewarray 139
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 0
      // 42: swap
      // 43: aastore
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39516 ]
      // 47: lload 2
      // 48: invokedynamic O (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39517 ]
      // 50: lload 2
      // 51: invokedynamic h (Ljava/lang/Object;Ljava/util/Map;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: aload 0
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39518 ]
      // 5a: lload 2
      // 5b: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39519 ]
      // 63: lload 2
      // 64: invokedynamic Õ (Ljava/lang/Object;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 0
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39520 ]
      // 6d: lload 2
      // 6e: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39521 ]
      // 76: lload 2
      // 77: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ifnull a6
      // 7f: goto 86
      // 82: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 85: athrow
      // 86: aload 0
      // 87: goto 8e
      // 8a: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 8d: athrow
      // 8e: lload 6
      // 90: bipush 1
      // 91: anewarray 139
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 0
      // 9b: swap
      // 9c: aastore
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39522 ]
      // a0: lload 2
      // a1: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: return
   }

   @3T
   public void _/* $VF was: 6*/(1E var1) {
      long var2 = b ^ (long)Constants.cl<"c",39523>();
      long var4 = (var2 ^ (long)Constants.cl<"c",39524>()) & (long)Constants.cl<"c",39525>();
      class_2818 var6 = e<"Õ">(
         e<"Ä">(e<"Ä">(this, (long)Constants.cl<"c",39526>(), var2), (long)Constants.cl<"c",39527>(), var2),
         e<"Õ">(e<"Ä">(var1, (long)Constants.cl<"c",39528>(), var2), (long)Constants.cl<"c",39529>(), var2),
         e<"Õ">(e<"Ä">(var1, (long)Constants.cl<"c",39530>(), var2), (long)Constants.cl<"c",39531>(), var2),
         (long)Constants.cl<"c",39532>(),
         var2
      );
      e<"Õ">(this, new Object[]{var4, var6}, (long)Constants.cl<"c",39533>(), var2);
   }

   private void _M/* $VF was: 2M*/(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_2791
      // 011: astore 4
      // 013: pop
      // 014: getstatic dev/krypton/6i.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39534 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39535 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39536 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39537 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39538 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39539 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39540 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39541 ]
      // 044: land
      // 045: dup2
      // 046: bipush 32
      // 048: lushr
      // 049: l2i
      // 04a: istore 11
      // 04c: dup2
      // 04d: bipush 32
      // 04f: lshl
      // 050: bipush 32
      // 052: lushr
      // 053: l2i
      // 054: istore 12
      // 056: pop2
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39542 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39543 ]
      // 05f: land
      // 060: lstore 13
      // 062: pop2
      // 063: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 066: astore 15
      // 068: aload 0
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39544 ]
      // 06c: lload 2
      // 06d: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ifnonnull 07a
      // 075: return
      // 076: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 079: athrow
      // 07a: aload 4
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39545 ]
      // 07f: lload 2
      // 080: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: astore 16
      // 087: aload 16
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39546 ]
      // 08c: lload 2
      // 08d: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: lstore 17
      // 094: aload 0
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39547 ]
      // 098: lload 2
      // 099: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39548 ]
      // 0a1: lload 2
      // 0a2: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: astore 19
      // 0a9: aload 0
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39549 ]
      // 0ad: lload 2
      // 0ae: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: lload 17
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39550 ]
      // 0b8: lload 2
      // 0b9: invokedynamic O (JJJ)Ljava/lang/Long; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39551 ]
      // 0c1: lload 2
      // 0c2: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ifne 0d6
      // 0ca: aload 19
      // 0cc: ifnonnull 0db
      // 0cf: goto 0d6
      // 0d2: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0d5: athrow
      // 0d6: return
      // 0d7: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0da: athrow
      // 0db: new java/util/HashSet
      // 0de: dup
      // 0df: invokespecial java/util/HashSet.<init> ()V
      // 0e2: astore 20
      // 0e4: aload 16
      // 0e6: bipush 1
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39552 ]
      // 0ea: lload 2
      // 0eb: invokedynamic O (Ljava/lang/Object;IJJ)Ljava/util/stream/Stream; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 19
      // 0f2: lload 7
      // 0f4: aload 20
      // 0f6: invokedynamic accept (Lnet/minecraft/class_638;JLjava/util/Set;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/krypton/6i.8 (Lnet/minecraft/class_638;JLjava/util/Set;Lnet/minecraft/class_1923;)V, (Lnet/minecraft/class_1923;)V ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39553 ]
      // 0fe: lload 2
      // 0ff: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 20
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39554 ]
      // 109: lload 2
      // 10a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: iload 11
      // 112: iload 12
      // 114: invokedynamic apply (Ldev/krypton/6i;II)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/6i.3 (IILnet/minecraft/class_5321;)Ljava/util/stream/Stream;, (Lnet/minecraft/class_5321;)Ljava/util/stream/Stream; ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39555 ]
      // 11c: lload 2
      // 11d: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39556 ]
      // 125: lload 2
      // 126: invokedynamic O (JJ)Ljava/util/stream/Collector; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39557 ]
      // 12e: lload 2
      // 12f: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: checkcast java/util/Set
      // 137: astore 21
      // 139: aload 16
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39558 ]
      // 13e: lload 2
      // 13f: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: bipush 4
      // 145: ishl
      // 146: istore 22
      // 148: aload 16
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39559 ]
      // 14d: lload 2
      // 14e: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: bipush 4
      // 154: ishl
      // 155: istore 23
      // 157: new net/minecraft/class_2919
      // 15a: dup
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39560 ]
      // 15e: lload 2
      // 15f: invokedynamic ¥ (JJ)Lnet/minecraft/class_2919$class_6675; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: lconst_0
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39561 ]
      // 168: lload 2
      // 169: invokedynamic Õ (Ljava/lang/Object;JJJ)Lnet/minecraft/class_5819; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: invokespecial net/minecraft/class_2919.<init> (Lnet/minecraft/class_5819;)V
      // 171: astore 24
      // 173: aload 24
      // 175: aload 0
      // 176: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39562 ]
      // 179: lload 2
      // 17a: invokedynamic Ä (Ljava/lang/Object;JJ)J bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: iload 22
      // 181: iload 23
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39563 ]
      // 186: lload 2
      // 187: invokedynamic Õ (Ljava/lang/Object;JIIJJ)J bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: lstore 25
      // 18e: new java/util/HashMap
      // 191: dup
      // 192: invokespecial java/util/HashMap.<init> ()V
      // 195: astore 27
      // 197: aload 21
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39564 ]
      // 19c: lload 2
      // 19d: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: astore 28
      // 1a4: aload 28
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39565 ]
      // 1a9: lload 2
      // 1aa: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ifeq 47e
      // 1b2: aload 28
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39566 ]
      // 1b7: lload 2
      // 1b8: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: aload 15
      // 1bf: ifnonnull 4a6
      // 1c2: checkcast dev/krypton/0K
      // 1c5: astore 29
      // 1c7: new java/util/HashSet
      // 1ca: dup
      // 1cb: invokespecial java/util/HashSet.<init> ()V
      // 1ce: astore 30
      // 1d0: aload 24
      // 1d2: lload 25
      // 1d4: aload 29
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39567 ]
      // 1d9: lload 2
      // 1da: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: aload 29
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39568 ]
      // 1e4: lload 2
      // 1e5: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39569 ]
      // 1ed: lload 2
      // 1ee: invokedynamic Õ (Ljava/lang/Object;JIIJJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: aload 29
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39570 ]
      // 1f8: lload 2
      // 1f9: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_6017; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 24
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39571 ]
      // 203: lload 2
      // 204: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: istore 31
      // 20b: bipush 0
      // 20c: istore 32
      // 20e: iload 32
      // 210: iload 31
      // 212: if_icmpge 440
      // 215: aload 29
      // 217: aload 15
      // 219: ifnonnull 4a6
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39572 ]
      // 21f: lload 2
      // 220: invokedynamic Ä (Ljava/lang/Object;JJ)F bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 628 ]
      // 228: fcmpl
      // 229: aload 15
      // 22b: ifnonnull 292
      // 22e: goto 235
      // 231: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 234: athrow
      // 235: ifeq 277
      // 238: goto 23f
      // 23b: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 23e: athrow
      // 23f: aload 24
      // 241: aload 15
      // 243: ifnonnull 279
      // 246: goto 24d
      // 249: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 24c: athrow
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39573 ]
      // 250: lload 2
      // 251: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 629 ]
      // 259: aload 29
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39574 ]
      // 25e: lload 2
      // 25f: invokedynamic Ä (Ljava/lang/Object;JJ)F bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: fdiv
      // 265: fcmpl
      // 266: iflt 277
      // 269: goto 270
      // 26c: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 26f: athrow
      // 270: goto 438
      // 273: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 276: athrow
      // 277: aload 24
      // 279: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4799 ]
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39575 ]
      // 27f: lload 2
      // 280: lxor
      // 281: invokedynamic t (IJ)I bsm=dev/krypton/6i.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39576 ]
      // 289: lload 2
      // 28a: invokedynamic Õ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: iload 22
      // 291: iadd
      // 292: istore 33
      // 294: aload 24
      // 296: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4800 ]
      // 299: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39577 ]
      // 29c: lload 2
      // 29d: lxor
      // 29e: invokedynamic t (IJ)I bsm=dev/krypton/6i.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39578 ]
      // 2a6: lload 2
      // 2a7: invokedynamic Õ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: iload 23
      // 2ae: iadd
      // 2af: istore 34
      // 2b1: aload 29
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39579 ]
      // 2b6: lload 2
      // 2b7: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_6122; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: aload 24
      // 2be: aload 29
      // 2c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39580 ]
      // 2c3: lload 2
      // 2c4: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_5868; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39581 ]
      // 2cc: lload 2
      // 2cd: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: istore 35
      // 2d4: new net/minecraft/class_2338
      // 2d7: dup
      // 2d8: iload 33
      // 2da: iload 35
      // 2dc: iload 34
      // 2de: invokespecial net/minecraft/class_2338.<init> (III)V
      // 2e1: astore 36
      // 2e3: aload 4
      // 2e5: iload 33
      // 2e7: iload 35
      // 2e9: iload 34
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39582 ]
      // 2ee: lload 2
      // 2ef: invokedynamic Õ (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_6880; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39583 ]
      // 2f7: lload 2
      // 2f8: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39584 ]
      // 300: lload 2
      // 301: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: checkcast net/minecraft/class_5321
      // 309: astore 37
      // 30b: aload 0
      // 30c: lload 5
      // 30e: aload 37
      // 310: bipush 2
      // 311: anewarray 139
      // 314: dup_x1
      // 315: swap
      // 316: bipush 1
      // 317: swap
      // 318: aastore
      // 319: dup_x2
      // 31a: dup_x2
      // 31b: pop
      // 31c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31f: bipush 0
      // 320: swap
      // 321: aastore
      // 322: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39585 ]
      // 325: lload 2
      // 326: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: aload 29
      // 32d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39586 ]
      // 330: lload 2
      // 331: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39587 ]
      // 339: lload 2
      // 33a: lcmp
      // 33b: iflt 360
      // 33e: aload 15
      // 340: ifnonnull 360
      // 343: ifne 355
      // 346: goto 34d
      // 349: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 34c: athrow
      // 34d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39588 ]
      // 350: lload 2
      // 351: lcmp
      // 352: ifge 438
      // 355: aload 29
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39589 ]
      // 35a: lload 2
      // 35b: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: aload 15
      // 362: ifnonnull 437
      // 365: ifeq 3d0
      // 368: goto 36f
      // 36b: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 36e: athrow
      // 36f: aload 30
      // 371: aload 0
      // 372: lload 13
      // 374: aload 19
      // 376: aload 24
      // 378: aload 36
      // 37a: aload 29
      // 37c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39590 ]
      // 37f: lload 2
      // 380: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: bipush 5
      // 386: anewarray 139
      // 389: dup_x1
      // 38a: swap
      // 38b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 38e: bipush 4
      // 38f: swap
      // 390: aastore
      // 391: dup_x1
      // 392: swap
      // 393: bipush 3
      // 394: swap
      // 395: aastore
      // 396: dup_x1
      // 397: swap
      // 398: bipush 2
      // 399: swap
      // 39a: aastore
      // 39b: dup_x1
      // 39c: swap
      // 39d: bipush 1
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x2
      // 3a1: dup_x2
      // 3a2: pop
      // 3a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a6: bipush 0
      // 3a7: swap
      // 3a8: aastore
      // 3a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39591 ]
      // 3ac: lload 2
      // 3ad: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39592 ]
      // 3b5: lload 2
      // 3b6: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: pop
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39593 ]
      // 3bf: lload 2
      // 3c0: lcmp
      // 3c1: iflt 43b
      // 3c4: aload 15
      // 3c6: ifnull 438
      // 3c9: goto 3d0
      // 3cc: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 3cf: athrow
      // 3d0: aload 30
      // 3d2: aload 0
      // 3d3: aload 19
      // 3d5: lload 9
      // 3d7: aload 24
      // 3d9: aload 36
      // 3db: aload 29
      // 3dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39594 ]
      // 3e0: lload 2
      // 3e1: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: aload 29
      // 3e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39595 ]
      // 3eb: lload 2
      // 3ec: invokedynamic Ä (Ljava/lang/Object;JJ)F bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: bipush 6
      // 3f3: anewarray 139
      // 3f6: dup_x1
      // 3f7: swap
      // 3f8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3fb: bipush 5
      // 3fc: swap
      // 3fd: aastore
      // 3fe: dup_x1
      // 3ff: swap
      // 400: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 403: bipush 4
      // 404: swap
      // 405: aastore
      // 406: dup_x1
      // 407: swap
      // 408: bipush 3
      // 409: swap
      // 40a: aastore
      // 40b: dup_x1
      // 40c: swap
      // 40d: bipush 2
      // 40e: swap
      // 40f: aastore
      // 410: dup_x2
      // 411: dup_x2
      // 412: pop
      // 413: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 416: bipush 1
      // 417: swap
      // 418: aastore
      // 419: dup_x1
      // 41a: swap
      // 41b: bipush 0
      // 41c: swap
      // 41d: aastore
      // 41e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39596 ]
      // 421: lload 2
      // 422: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39597 ]
      // 42a: lload 2
      // 42b: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: goto 437
      // 433: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 436: athrow
      // 437: pop
      // 438: iinc 32 1
      // 43b: aload 15
      // 43d: ifnull 20e
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39598 ]
      // 443: lload 2
      // 444: lcmp
      // 445: ifle 4a7
      // 448: aload 30
      // 44a: aload 15
      // 44c: ifnonnull 478
      // 44f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39599 ]
      // 452: lload 2
      // 453: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: ifne 479
      // 45b: goto 462
      // 45e: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 461: athrow
      // 462: aload 27
      // 464: aload 29
      // 466: aload 30
      // 468: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39600 ]
      // 46b: lload 2
      // 46c: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 471: goto 478
      // 474: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 477: athrow
      // 478: pop
      // 479: aload 15
      // 47b: ifnull 1a4
      // 47e: aload 0
      // 47f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39601 ]
      // 482: lload 2
      // 483: lcmp
      // 484: iflt 1bd
      // 487: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39602 ]
      // 48a: lload 2
      // 48b: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: lload 17
      // 492: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39603 ]
      // 495: lload 2
      // 496: invokedynamic O (JJJ)Ljava/lang/Long; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49b: aload 27
      // 49d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39604 ]
      // 4a0: lload 2
      // 4a1: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: pop
      // 4a7: return
   }

   private List _/* $VF was: 8*/(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_5321
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/6i.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 1d: astore 5
      // 1f: aload 0
      // 20: aload 5
      // 22: ifnonnull 96
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39605 ]
      // 28: lload 2
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39606 ]
      // 2c: lload 2
      // 2d: lcmp
      // 2e: iflt 6d
      // 31: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 4
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39607 ]
      // 3b: lload 2
      // 3c: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ifeq 68
      // 44: goto 4b
      // 47: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 4a: athrow
      // 4b: aload 0
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39608 ]
      // 4f: lload 2
      // 50: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 4
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39609 ]
      // 5a: lload 2
      // 5b: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: checkcast java/util/List
      // 63: areturn
      // 64: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 67: athrow
      // 68: aload 0
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39610 ]
      // 6c: lload 2
      // 6d: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39611 ]
      // 75: lload 2
      // 76: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39612 ]
      // 7e: lload 2
      // 7f: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39613 ]
      // 87: lload 2
      // 88: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39614 ]
      // 90: lload 2
      // 91: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: checkcast java/util/List
      // 99: areturn
   }

   private ArrayList _/* $VF was: 1*/(Object[] var1) {
      int var5 = (Integer)var1[4];
      class_2919 var4 = (class_2919)var1[2];
      class_2338 var6 = (class_2338)var1[3];
      long var2 = (Long)var1[1];
      class_638 var7 = (class_638)var1[0];
      float var8 = (Float)var1[5];
      var2 = b ^ var2;
      long var9 = (var2 ^ (long)Constants.cl<"c",39615>()) & (long)Constants.cl<"c",39616>();
      float var12 = e<"Õ">(var4, (long)Constants.cl<"c",39617>(), var2) * (float)Constants.cf<"c",630>();
      0Z[] var10000 = 7G.1();
      float var13 = var5 / (float)Constants.cf<"c",631>();
      0Z[] var11 = var10000;
      int var14 = e<"O">(
         (var5 / (float)Constants.cf<"c",632>() * (float)Constants.cf<"c",633>() + (float)Constants.cf<"c",634>()) / (float)Constants.cf<"c",635>(),
         (long)Constants.cl<"c",39618>(),
         var2
      );
      double var15 = e<"Õ">(var6, (long)Constants.cl<"c",39619>(), var2) + e<"O">(var12, (long)Constants.cl<"c",39620>(), var2) * var13;
      double var17 = e<"Õ">(var6, (long)Constants.cl<"c",39621>(), var2) - e<"O">(var12, (long)Constants.cl<"c",39622>(), var2) * var13;
      double var19 = e<"Õ">(var6, (long)Constants.cl<"c",39623>(), var2) + e<"O">(var12, (long)Constants.cl<"c",39624>(), var2) * var13;
      double var21 = e<"Õ">(var6, (long)Constants.cl<"c",39625>(), var2) - e<"O">(var12, (long)Constants.cl<"c",39626>(), var2) * var13;
      double var23 = e<"Õ">(var6, (long)Constants.cl<"c",39627>(), var2) + e<"Õ">(var4, 3, (long)Constants.cl<"c",39628>(), var2) - 2;
      double var25 = e<"Õ">(var6, (long)Constants.cl<"c",39629>(), var2) + e<"Õ">(var4, 3, (long)Constants.cl<"c",39630>(), var2) - 2;
      int var27 = e<"Õ">(var6, (long)Constants.cl<"c",39631>(), var2) - e<"O">(var13, (long)Constants.cl<"c",39632>(), var2) - var14;
      int var28 = e<"Õ">(var6, (long)Constants.cl<"c",39633>(), var2) - 2 - var14;
      int var29 = e<"Õ">(var6, (long)Constants.cl<"c",39634>(), var2) - e<"O">(var13, (long)Constants.cl<"c",39635>(), var2) - var14;
      int var30 = 2 * (e<"O">(var13, (long)Constants.cl<"c",39636>(), var2) + var14);
      int var31 = 2 * (2 + var14);
      int var32 = var27;

      do {
         int var36 = var32;

         label43:
         while (true) {
            if (var36 > var27 + var30) {
               return new ArrayList();
            }

            var36 = var29;

            while (true) {
               int var33 = var36;

               while (true) {
                  if (var33 > var29 + var30) {
                     break label43;
                  }

                  var36 = var28;
                  if (var11 != null) {
                     continue label43;
                  }

                  try {
                     if ((long)Constants.cl<"c",39637>() < var2) {
                        break;
                     }

                     if (var36 <= e<"Õ">(var7, e<"¥">((long)Constants.cl<"c",39638>(), var2), var32, var33, (long)Constants.cl<"c",39639>(), var2)) {
                        Object[] var10018 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var8};
                        var10018[14] = var31;
                        var10018[13] = var30;
                        var10018[12] = var29;
                        var10018[11] = var28;
                        var10018[10] = var27;
                        var10018[9] = var25;
                        var10018[8] = var23;
                        var10018[7] = var21;
                        var10018[6] = var19;
                        var10018[5] = var17;
                        var10018[4] = var9;
                        var10018[3] = var15;
                        var10018[2] = var5;
                        var10018[1] = var4;
                        var10018[0] = var7;
                        return e<"Õ">(this, var10018, (long)Constants.cl<"c",39640>(), var2);
                     }
                  } catch (NumberFormatException var34) {
                     throw a(var34);
                  }

                  var33++;
                  if (var11 != null) {
                     break label43;
                  }
               }
            }
         }

         if ((long)Constants.cl<"c",39641>() <= var2) {
            break;
         }

         var32++;
      } while (var11 == null);

      return new ArrayList();
   }

   private ArrayList _/* $VF was: 6*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 15
      // 004: aaload
      // 005: checkcast java/lang/Float
      // 008: invokevirtual java/lang/Float.floatValue ()F
      // 00b: fstore 6
      // 00d: dup
      // 00e: bipush 10
      // 010: aaload
      // 011: checkcast java/lang/Integer
      // 014: invokevirtual java/lang/Integer.intValue ()I
      // 017: istore 8
      // 019: dup
      // 01a: bipush 12
      // 01c: aaload
      // 01d: checkcast java/lang/Integer
      // 020: invokevirtual java/lang/Integer.intValue ()I
      // 023: istore 23
      // 025: dup
      // 026: bipush 11
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 4
      // 031: dup
      // 032: bipush 0
      // 033: aaload
      // 034: checkcast net/minecraft/class_638
      // 037: astore 2
      // 038: dup
      // 039: bipush 14
      // 03b: aaload
      // 03c: checkcast java/lang/Integer
      // 03f: invokevirtual java/lang/Integer.intValue ()I
      // 042: istore 7
      // 044: dup
      // 045: bipush 6
      // 047: aaload
      // 048: checkcast java/lang/Double
      // 04b: invokevirtual java/lang/Double.doubleValue ()D
      // 04e: dstore 15
      // 050: dup
      // 051: bipush 4
      // 052: aaload
      // 053: checkcast java/lang/Long
      // 056: invokevirtual java/lang/Long.longValue ()J
      // 059: lstore 11
      // 05b: dup
      // 05c: bipush 13
      // 05e: aaload
      // 05f: checkcast java/lang/Integer
      // 062: invokevirtual java/lang/Integer.intValue ()I
      // 065: istore 24
      // 067: dup
      // 068: bipush 1
      // 069: aaload
      // 06a: checkcast net/minecraft/class_2919
      // 06d: astore 5
      // 06f: dup
      // 070: bipush 2
      // 071: aaload
      // 072: checkcast java/lang/Integer
      // 075: invokevirtual java/lang/Integer.intValue ()I
      // 078: istore 3
      // 079: pop
      // 07a: getstatic dev/krypton/6i.b J
      // 07d: lload 11
      // 07f: lxor
      // 080: lstore 11
      // 082: lload 11
      // 084: dup2
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39642 ]
      // 088: lxor
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39643 ]
      // 08c: land
      // 08d: lstore 25
      // 08f: dup2
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39644 ]
      // 093: lxor
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39645 ]
      // 097: land
      // 098: lstore 27
      // 09a: pop2
      // 09b: new java/util/BitSet
      // 09e: dup
      // 09f: iload 24
      // 0a1: iload 7
      // 0a3: imul
      // 0a4: iload 24
      // 0a6: imul
      // 0a7: invokespecial java/util/BitSet.<init> (I)V
      // 0aa: astore 30
      // 0ac: new net/minecraft/class_2338$class_2339
      // 0af: dup
      // 0b0: invokespecial net/minecraft/class_2338$class_2339.<init> ()V
      // 0b3: astore 31
      // 0b5: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0b8: iload 3
      // 0b9: bipush 4
      // 0ba: imul
      // 0bb: newarray 7
      // 0bd: astore 32
      // 0bf: astore 29
      // 0c1: new java/util/ArrayList
      // 0c4: dup
      // 0c5: invokespecial java/util/ArrayList.<init> ()V
      // 0c8: astore 33
      // 0ca: bipush 0
      // 0cb: istore 34
      // 0cd: iload 34
      // 0cf: iload 3
      // 0d0: if_icmpge 1b2
      // 0d3: iload 34
      // 0d5: i2f
      // 0d6: iload 3
      // 0d7: i2f
      // 0d8: fdiv
      // 0d9: fstore 43
      // 0db: fload 43
      // 0dd: f2d
      // 0de: aload 1
      // 0df: bipush 3
      // 0e0: aaload
      // 0e1: checkcast java/lang/Double
      // 0e4: invokevirtual java/lang/Double.doubleValue ()D
      // 0e7: aload 1
      // 0e8: bipush 5
      // 0e9: aaload
      // 0ea: checkcast java/lang/Double
      // 0ed: invokevirtual java/lang/Double.doubleValue ()D
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39646 ]
      // 0f3: lload 11
      // 0f5: invokedynamic O (DDDJJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: dstore 35
      // 0fc: fload 43
      // 0fe: f2d
      // 0ff: aload 1
      // 100: bipush 8
      // 102: aaload
      // 103: checkcast java/lang/Double
      // 106: invokevirtual java/lang/Double.doubleValue ()D
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39647 ]
      // 10c: lload 11
      // 10e: lcmp
      // 10f: iflt 1e7
      // 112: aload 1
      // 113: bipush 9
      // 115: aaload
      // 116: checkcast java/lang/Double
      // 119: invokevirtual java/lang/Double.doubleValue ()D
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39648 ]
      // 11f: lload 11
      // 121: invokedynamic O (DDDJJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: dstore 37
      // 128: fload 43
      // 12a: f2d
      // 12b: dload 15
      // 12d: aload 29
      // 12f: ifnonnull 1e7
      // 132: aload 1
      // 133: bipush 7
      // 135: aaload
      // 136: checkcast java/lang/Double
      // 139: invokevirtual java/lang/Double.doubleValue ()D
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39649 ]
      // 13f: lload 11
      // 141: invokedynamic O (DDDJJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: dstore 39
      // 148: aload 29
      // 14a: aload 5
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39650 ]
      // 14f: lload 11
      // 151: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: iload 3
      // 157: i2d
      // 158: dmul
      // 159: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2323 ]
      // 15c: ddiv
      // 15d: dstore 41
      // 15f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 636 ]
      // 162: fload 43
      // 164: fmul
      // 165: f2d
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39651 ]
      // 169: lload 11
      // 16b: invokedynamic O (DJJ)F bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 637 ]
      // 173: fadd
      // 174: f2d
      // 175: dload 41
      // 177: dmul
      // 178: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2324 ]
      // 17b: dadd
      // 17c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2325 ]
      // 17f: ddiv
      // 180: dstore 44
      // 182: aload 32
      // 184: iload 34
      // 186: bipush 4
      // 187: imul
      // 188: dload 35
      // 18a: dastore
      // 18b: aload 32
      // 18d: iload 34
      // 18f: bipush 4
      // 190: imul
      // 191: bipush 1
      // 192: iadd
      // 193: dload 37
      // 195: dastore
      // 196: aload 32
      // 198: iload 34
      // 19a: bipush 4
      // 19b: imul
      // 19c: bipush 2
      // 19d: iadd
      // 19e: dload 39
      // 1a0: dastore
      // 1a1: aload 32
      // 1a3: iload 34
      // 1a5: bipush 4
      // 1a6: imul
      // 1a7: bipush 3
      // 1a8: iadd
      // 1a9: dload 44
      // 1ab: dastore
      // 1ac: iinc 34 1
      // 1af: ifnull 0cd
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39652 ]
      // 1b5: lload 11
      // 1b7: lcmp
      // 1b8: ifle 312
      // 1bb: bipush 0
      // 1bc: istore 34
      // 1be: iload 34
      // 1c0: iload 3
      // 1c1: bipush 1
      // 1c2: isub
      // 1c3: if_icmpge 317
      // 1c6: aload 32
      // 1c8: iload 34
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39653 ]
      // 1cd: lload 11
      // 1cf: lcmp
      // 1d0: ifle 1dc
      // 1d3: aload 29
      // 1d5: ifnonnull 331
      // 1d8: bipush 4
      // 1d9: imul
      // 1da: bipush 3
      // 1db: iadd
      // 1dc: daload
      // 1dd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2326 ]
      // 1e0: goto 1e7
      // 1e3: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1e6: athrow
      // 1e7: dcmpg
      // 1e8: aload 29
      // 1ea: ifnonnull 202
      // 1ed: ifle 306
      // 1f0: goto 1f7
      // 1f3: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1f6: athrow
      // 1f7: iload 34
      // 1f9: bipush 1
      // 1fa: iadd
      // 1fb: goto 202
      // 1fe: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 201: athrow
      // 202: istore 43
      // 204: iload 43
      // 206: iload 3
      // 207: if_icmpge 306
      // 20a: aload 32
      // 20c: iload 43
      // 20e: lload 11
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39654 ]
      // 213: lcmp
      // 214: ifge 220
      // 217: bipush 4
      // 218: imul
      // 219: bipush 3
      // 21a: aload 29
      // 21c: ifnonnull 330
      // 21f: iadd
      // 220: daload
      // 221: aload 29
      // 223: ifnonnull 251
      // 226: goto 22d
      // 229: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 22c: athrow
      // 22d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2327 ]
      // 230: dcmpg
      // 231: ifle 2fe
      // 234: goto 23b
      // 237: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 23a: athrow
      // 23b: aload 32
      // 23d: iload 34
      // 23f: bipush 4
      // 240: imul
      // 241: daload
      // 242: aload 32
      // 244: iload 43
      // 246: bipush 4
      // 247: imul
      // 248: daload
      // 249: dsub
      // 24a: goto 251
      // 24d: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 250: athrow
      // 251: dstore 35
      // 253: aload 29
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39655 ]
      // 258: lload 11
      // 25a: lcmp
      // 25b: ifle 303
      // 25e: ifnonnull 301
      // 261: aload 32
      // 263: iload 34
      // 265: bipush 4
      // 266: imul
      // 267: bipush 1
      // 268: iadd
      // 269: daload
      // 26a: aload 32
      // 26c: iload 43
      // 26e: bipush 4
      // 26f: imul
      // 270: bipush 1
      // 271: iadd
      // 272: daload
      // 273: dsub
      // 274: dstore 37
      // 276: aload 32
      // 278: iload 34
      // 27a: bipush 4
      // 27b: imul
      // 27c: bipush 2
      // 27d: iadd
      // 27e: daload
      // 27f: aload 32
      // 281: iload 43
      // 283: bipush 4
      // 284: imul
      // 285: bipush 2
      // 286: iadd
      // 287: daload
      // 288: dsub
      // 289: dstore 39
      // 28b: aload 32
      // 28d: iload 34
      // 28f: bipush 4
      // 290: imul
      // 291: bipush 3
      // 292: iadd
      // 293: daload
      // 294: aload 32
      // 296: iload 43
      // 298: bipush 4
      // 299: imul
      // 29a: bipush 3
      // 29b: iadd
      // 29c: daload
      // 29d: dsub
      // 29e: dstore 41
      // 2a0: dload 41
      // 2a2: dload 41
      // 2a4: dmul
      // 2a5: dload 35
      // 2a7: dload 35
      // 2a9: dmul
      // 2aa: dload 37
      // 2ac: dload 37
      // 2ae: dmul
      // 2af: dadd
      // 2b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39656 ]
      // 2b3: lload 11
      // 2b5: lcmp
      // 2b6: ifle 2c8
      // 2b9: dload 39
      // 2bb: dload 39
      // 2bd: dmul
      // 2be: dadd
      // 2bf: dcmpl
      // 2c0: ifle 2fe
      // 2c3: dload 41
      // 2c5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2328 ]
      // 2c8: dcmpl
      // 2c9: ifle 2eb
      // 2cc: goto 2d3
      // 2cf: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 2d2: athrow
      // 2d3: aload 32
      // 2d5: iload 43
      // 2d7: bipush 4
      // 2d8: imul
      // 2d9: bipush 3
      // 2da: iadd
      // 2db: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2329 ]
      // 2de: dastore
      // 2df: aload 29
      // 2e1: ifnull 2fe
      // 2e4: goto 2eb
      // 2e7: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 2ea: athrow
      // 2eb: aload 32
      // 2ed: iload 34
      // 2ef: bipush 4
      // 2f0: imul
      // 2f1: bipush 3
      // 2f2: iadd
      // 2f3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2330 ]
      // 2f6: dastore
      // 2f7: goto 2fe
      // 2fa: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 2fd: athrow
      // 2fe: iinc 43 1
      // 301: aload 29
      // 303: ifnull 204
      // 306: lload 11
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39657 ]
      // 30b: lcmp
      // 30c: ifgt 323
      // 30f: iinc 34 1
      // 312: aload 29
      // 314: ifnull 1be
      // 317: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39658 ]
      // 31a: lload 11
      // 31c: lcmp
      // 31d: iflt 323
      // 320: bipush 0
      // 321: istore 34
      // 323: iload 34
      // 325: iload 3
      // 326: if_icmpge 6f0
      // 329: aload 32
      // 32b: iload 34
      // 32d: bipush 4
      // 32e: imul
      // 32f: bipush 3
      // 330: iadd
      // 331: daload
      // 332: dstore 43
      // 334: aload 29
      // 336: lload 11
      // 338: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39659 ]
      // 33b: lcmp
      // 33c: ifgt 6ed
      // 33f: ifnonnull 6eb
      // 342: dload 43
      // 344: goto 34b
      // 347: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 34a: athrow
      // 34b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2331 ]
      // 34e: dcmpg
      // 34f: iflt 6e8
      // 352: aload 32
      // 354: iload 34
      // 356: bipush 4
      // 357: imul
      // 358: daload
      // 359: dstore 45
      // 35b: aload 32
      // 35d: iload 34
      // 35f: bipush 4
      // 360: imul
      // 361: bipush 1
      // 362: iadd
      // 363: daload
      // 364: dstore 47
      // 366: aload 32
      // 368: iload 34
      // 36a: bipush 4
      // 36b: imul
      // 36c: bipush 2
      // 36d: iadd
      // 36e: daload
      // 36f: dstore 49
      // 371: dload 45
      // 373: dload 43
      // 375: dsub
      // 376: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39660 ]
      // 379: lload 11
      // 37b: invokedynamic O (DJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: iload 8
      // 382: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39661 ]
      // 385: lload 11
      // 387: invokedynamic O (IIJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: istore 51
      // 38e: dload 47
      // 390: dload 43
      // 392: dsub
      // 393: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39662 ]
      // 396: lload 11
      // 398: invokedynamic O (DJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: iload 4
      // 39f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39663 ]
      // 3a2: lload 11
      // 3a4: invokedynamic O (IIJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: istore 52
      // 3ab: dload 49
      // 3ad: dload 43
      // 3af: dsub
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39664 ]
      // 3b3: lload 11
      // 3b5: invokedynamic O (DJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: iload 23
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39665 ]
      // 3bf: lload 11
      // 3c1: invokedynamic O (IIJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: istore 53
      // 3c8: dload 45
      // 3ca: dload 43
      // 3cc: dadd
      // 3cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39666 ]
      // 3d0: lload 11
      // 3d2: invokedynamic O (DJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: iload 51
      // 3d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39667 ]
      // 3dc: lload 11
      // 3de: invokedynamic O (IIJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: istore 54
      // 3e5: dload 47
      // 3e7: dload 43
      // 3e9: dadd
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39668 ]
      // 3ed: lload 11
      // 3ef: invokedynamic O (DJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f4: iload 52
      // 3f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39669 ]
      // 3f9: lload 11
      // 3fb: invokedynamic O (IIJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: istore 55
      // 402: dload 49
      // 404: dload 43
      // 406: dadd
      // 407: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39670 ]
      // 40a: lload 11
      // 40c: invokedynamic O (DJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: iload 53
      // 413: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39671 ]
      // 416: lload 11
      // 418: invokedynamic O (IIJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: istore 56
      // 41f: iload 51
      // 421: istore 57
      // 423: iload 57
      // 425: iload 54
      // 427: if_icmpgt 6e8
      // 42a: iload 57
      // 42c: i2d
      // 42d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2332 ]
      // 430: dadd
      // 431: dload 45
      // 433: dsub
      // 434: dload 43
      // 436: ddiv
      // 437: dstore 58
      // 439: aload 29
      // 43b: lload 11
      // 43d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39672 ]
      // 440: lcmp
      // 441: ifgt 6e5
      // 444: ifnonnull 6e3
      // 447: dload 58
      // 449: dload 58
      // 44b: dmul
      // 44c: aload 29
      // 44e: ifnonnull 34b
      // 451: lload 11
      // 453: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39673 ]
      // 456: lcmp
      // 457: ifgt 332
      // 45a: goto 461
      // 45d: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 460: athrow
      // 461: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2333 ]
      // 464: dcmpg
      // 465: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39674 ]
      // 468: lload 11
      // 46a: lcmp
      // 46b: iflt 473
      // 46e: ifge 6d7
      // 471: iload 52
      // 473: istore 60
      // 475: iload 60
      // 477: iload 55
      // 479: if_icmpgt 6d7
      // 47c: iload 60
      // 47e: i2d
      // 47f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2334 ]
      // 482: dadd
      // 483: dload 47
      // 485: dsub
      // 486: dload 43
      // 488: aload 29
      // 48a: ifnonnull 34e
      // 48d: ddiv
      // 48e: dstore 61
      // 490: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39675 ]
      // 493: lload 11
      // 495: lcmp
      // 496: iflt 41f
      // 499: aload 29
      // 49b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39676 ]
      // 49e: lload 11
      // 4a0: lcmp
      // 4a1: ifle 6d4
      // 4a4: ifnonnull 6d2
      // 4a7: dload 58
      // 4a9: dload 58
      // 4ab: dmul
      // 4ac: dload 61
      // 4ae: dload 61
      // 4b0: dmul
      // 4b1: dadd
      // 4b2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2335 ]
      // 4b5: dcmpg
      // 4b6: ifge 6c6
      // 4b9: goto 4c0
      // 4bc: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 4bf: athrow
      // 4c0: iload 53
      // 4c2: istore 63
      // 4c4: iload 63
      // 4c6: iload 56
      // 4c8: if_icmpgt 6c6
      // 4cb: iload 63
      // 4cd: i2d
      // 4ce: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2336 ]
      // 4d1: dadd
      // 4d2: dload 49
      // 4d4: dsub
      // 4d5: dload 43
      // 4d7: ddiv
      // 4d8: dstore 64
      // 4da: aload 29
      // 4dc: lload 11
      // 4de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39677 ]
      // 4e1: lcmp
      // 4e2: ifgt 4ea
      // 4e5: ifnonnull 6d2
      // 4e8: aload 29
      // 4ea: ifnonnull 6c1
      // 4ed: goto 4f4
      // 4f0: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 4f3: athrow
      // 4f4: dload 58
      // 4f6: dload 58
      // 4f8: dmul
      // 4f9: dload 61
      // 4fb: dload 61
      // 4fd: dmul
      // 4fe: dadd
      // 4ff: dload 64
      // 501: dload 64
      // 503: dmul
      // 504: dadd
      // 505: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2337 ]
      // 508: dcmpg
      // 509: ifge 6be
      // 50c: goto 513
      // 50f: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 512: athrow
      // 513: iload 57
      // 515: iload 8
      // 517: isub
      // 518: iload 60
      // 51a: iload 4
      // 51c: isub
      // 51d: iload 24
      // 51f: imul
      // 520: iadd
      // 521: iload 63
      // 523: iload 23
      // 525: isub
      // 526: iload 24
      // 528: imul
      // 529: iload 7
      // 52b: imul
      // 52c: iadd
      // 52d: istore 66
      // 52f: aload 29
      // 531: ifnonnull 6c1
      // 534: aload 30
      // 536: iload 66
      // 538: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39678 ]
      // 53b: lload 11
      // 53d: invokedynamic Õ (Ljava/lang/Object;IJJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 542: ifne 6be
      // 545: goto 54c
      // 548: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 54b: athrow
      // 54c: aload 30
      // 54e: iload 66
      // 550: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39679 ]
      // 553: lload 11
      // 555: invokedynamic Õ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: aload 31
      // 55c: iload 57
      // 55e: iload 60
      // 560: iload 63
      // 562: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39680 ]
      // 565: lload 11
      // 567: invokedynamic Õ (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2338$class_2339; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: pop
      // 56d: aload 0
      // 56e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39681 ]
      // 571: lload 11
      // 573: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: lload 25
      // 57a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39682 ]
      // 57d: lload 11
      // 57f: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: aload 29
      // 586: ifnonnull 59b
      // 589: goto 590
      // 58c: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 58f: athrow
      // 590: ifne 59e
      // 593: goto 59a
      // 596: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 599: athrow
      // 59a: bipush 1
      // 59b: goto 59f
      // 59e: bipush 0
      // 59f: istore 67
      // 5a1: aload 29
      // 5a3: lload 11
      // 5a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39683 ]
      // 5a8: lcmp
      // 5a9: ifgt 6c3
      // 5ac: ifnonnull 6c1
      // 5af: iload 60
      // 5b1: aload 2
      // 5b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39684 ]
      // 5b5: lload 11
      // 5b7: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: if_icmplt 6be
      // 5bf: goto 5c6
      // 5c2: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 5c5: athrow
      // 5c6: iload 60
      // 5c8: lload 11
      // 5ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39685 ]
      // 5cd: lcmp
      // 5ce: ifgt 607
      // 5d1: aload 29
      // 5d3: ifnonnull 607
      // 5d6: goto 5dd
      // 5d9: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 5dc: athrow
      // 5dd: aload 2
      // 5de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39686 ]
      // 5e1: lload 11
      // 5e3: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: aload 2
      // 5e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39687 ]
      // 5ec: lload 11
      // 5ee: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f3: iadd
      // 5f4: if_icmpge 6be
      // 5f7: goto 5fe
      // 5fa: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 5fd: athrow
      // 5fe: iload 67
      // 600: goto 607
      // 603: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 606: athrow
      // 607: aload 29
      // 609: ifnonnull 68b
      // 60c: ifne 64c
      // 60f: goto 616
      // 612: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 615: athrow
      // 616: aload 2
      // 617: aload 31
      // 619: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39688 ]
      // 61c: lload 11
      // 61e: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 623: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39689 ]
      // 626: lload 11
      // 628: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: lload 11
      // 62f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39690 ]
      // 632: lcmp
      // 633: ifge 68b
      // 636: aload 29
      // 638: ifnonnull 68b
      // 63b: goto 642
      // 63e: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 641: athrow
      // 642: ifeq 6be
      // 645: goto 64c
      // 648: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 64b: athrow
      // 64c: aload 0
      // 64d: lload 27
      // 64f: aload 2
      // 650: aload 31
      // 652: fload 6
      // 654: aload 5
      // 656: bipush 5
      // 657: anewarray 139
      // 65a: dup_x1
      // 65b: swap
      // 65c: bipush 4
      // 65d: swap
      // 65e: aastore
      // 65f: dup_x1
      // 660: swap
      // 661: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 664: bipush 3
      // 665: swap
      // 666: aastore
      // 667: dup_x1
      // 668: swap
      // 669: bipush 2
      // 66a: swap
      // 66b: aastore
      // 66c: dup_x1
      // 66d: swap
      // 66e: bipush 1
      // 66f: swap
      // 670: aastore
      // 671: dup_x2
      // 672: dup_x2
      // 673: pop
      // 674: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 677: bipush 0
      // 678: swap
      // 679: aastore
      // 67a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39691 ]
      // 67d: lload 11
      // 67f: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 684: goto 68b
      // 687: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 68a: athrow
      // 68b: aload 29
      // 68d: ifnonnull 6bd
      // 690: ifeq 6be
      // 693: goto 69a
      // 696: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 699: athrow
      // 69a: aload 33
      // 69c: new net/minecraft/class_243
      // 69f: dup
      // 6a0: iload 57
      // 6a2: i2d
      // 6a3: iload 60
      // 6a5: i2d
      // 6a6: iload 63
      // 6a8: i2d
      // 6a9: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 6ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39692 ]
      // 6af: lload 11
      // 6b1: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b6: goto 6bd
      // 6b9: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 6bc: athrow
      // 6bd: pop
      // 6be: iinc 63 1
      // 6c1: aload 29
      // 6c3: ifnull 4c4
      // 6c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39693 ]
      // 6c9: lload 11
      // 6cb: lcmp
      // 6cc: iflt 6d2
      // 6cf: iinc 60 1
      // 6d2: aload 29
      // 6d4: ifnull 475
      // 6d7: lload 11
      // 6d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39694 ]
      // 6dc: lcmp
      // 6dd: ifgt 6e8
      // 6e0: iinc 57 1
      // 6e3: aload 29
      // 6e5: ifnull 423
      // 6e8: iinc 34 1
      // 6eb: aload 29
      // 6ed: ifnull 323
      // 6f0: aload 33
      // 6f2: areturn
   }

   private boolean _/* $VF was: 8*/(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 2
      // 015: pop
      // 016: getstatic dev/krypton/6i.b J
      // 019: lload 3
      // 01a: lxor
      // 01b: lstore 3
      // 01c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 01f: astore 8
      // 021: fload 2
      // 022: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 638 ]
      // 025: fcmpl
      // 026: aload 8
      // 028: ifnonnull 080
      // 02b: ifeq 07f
      // 02e: goto 035
      // 031: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 034: athrow
      // 035: fload 2
      // 036: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 639 ]
      // 039: lload 3
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39695 ]
      // 03d: lcmp
      // 03e: ifgt 06f
      // 041: aload 8
      // 043: ifnonnull 06f
      // 046: goto 04d
      // 049: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 04c: athrow
      // 04d: fcmpl
      // 04e: ifeq 081
      // 051: goto 058
      // 054: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 057: athrow
      // 058: aload 1
      // 059: bipush 4
      // 05a: aaload
      // 05b: checkcast net/minecraft/class_2919
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39696 ]
      // 061: lload 3
      // 062: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: fload 2
      // 068: goto 06f
      // 06b: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 06e: athrow
      // 06f: fcmpl
      // 070: aload 8
      // 072: ifnonnull 080
      // 075: iflt 081
      // 078: goto 07f
      // 07b: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 07e: athrow
      // 07f: bipush 1
      // 080: ireturn
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39697 ]
      // 084: lload 3
      // 085: invokedynamic O (JJ)[Lnet/minecraft/class_2350; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: astore 9
      // 08c: aload 9
      // 08e: arraylength
      // 08f: istore 10
      // 091: bipush 0
      // 092: istore 11
      // 094: iload 11
      // 096: iload 10
      // 098: if_icmpge 11c
      // 09b: aload 9
      // 09d: iload 11
      // 09f: aaload
      // 0a0: astore 12
      // 0a2: aload 8
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39698 ]
      // 0a7: lload 3
      // 0a8: lcmp
      // 0a9: iflt 119
      // 0ac: ifnonnull 117
      // 0af: aload 1
      // 0b0: bipush 1
      // 0b1: aaload
      // 0b2: checkcast net/minecraft/class_638
      // 0b5: aload 1
      // 0b6: bipush 2
      // 0b7: aaload
      // 0b8: checkcast net/minecraft/class_2338
      // 0bb: aload 12
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39699 ]
      // 0c0: lload 3
      // 0c1: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39700 ]
      // 0c9: lload 3
      // 0ca: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39701 ]
      // 0d2: lload 3
      // 0d3: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39702 ]
      // 0db: lload 3
      // 0dc: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 8
      // 0e3: ifnonnull 11d
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ec: athrow
      // 0ed: ifne 114
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0f6: athrow
      // 0f7: fload 2
      // 0f8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 640 ]
      // 0fb: fcmpl
      // 0fc: aload 8
      // 0fe: ifnonnull 113
      // 101: goto 108
      // 104: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 107: athrow
      // 108: ifeq 114
      // 10b: goto 112
      // 10e: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 111: athrow
      // 112: bipush 0
      // 113: ireturn
      // 114: iinc 11 1
      // 117: aload 8
      // 119: ifnull 094
      // 11c: bipush 1
      // 11d: ireturn
   }

   private ArrayList _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_2919
      // 011: astore 3
      // 012: dup
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 5
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast net/minecraft/class_2338
      // 023: astore 4
      // 025: dup
      // 026: bipush 1
      // 027: aaload
      // 028: checkcast net/minecraft/class_638
      // 02b: astore 7
      // 02d: pop
      // 02e: getstatic dev/krypton/6i.b J
      // 031: lload 5
      // 033: lxor
      // 034: lstore 5
      // 036: lload 5
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39703 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39704 ]
      // 040: land
      // 041: lstore 8
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39705 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39706 ]
      // 04b: land
      // 04c: lstore 10
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39707 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39708 ]
      // 056: land
      // 057: lstore 12
      // 059: pop2
      // 05a: new java/util/ArrayList
      // 05d: dup
      // 05e: invokespecial java/util/ArrayList.<init> ()V
      // 061: astore 15
      // 063: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 066: aload 3
      // 067: iload 2
      // 068: bipush 1
      // 069: iadd
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39709 ]
      // 06d: lload 5
      // 06f: invokedynamic Õ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: istore 16
      // 076: astore 14
      // 078: bipush 0
      // 079: istore 17
      // 07b: iload 17
      // 07d: iload 16
      // 07f: if_icmpge 24b
      // 082: iload 17
      // 084: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4801 ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39710 ]
      // 08a: lload 5
      // 08c: lxor
      // 08d: invokedynamic t (IJ)I bsm=dev/krypton/6i.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39711 ]
      // 095: lload 5
      // 097: invokedynamic O (IIJJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: istore 2
      // 09d: aload 0
      // 09e: aload 3
      // 09f: iload 2
      // 0a0: lload 10
      // 0a2: bipush 3
      // 0a3: anewarray 139
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 2
      // 0ad: swap
      // 0ae: aastore
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b4: bipush 1
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: bipush 0
      // 0ba: swap
      // 0bb: aastore
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39712 ]
      // 0bf: lload 5
      // 0c1: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: aload 4
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39713 ]
      // 0cb: lload 5
      // 0cd: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: iadd
      // 0d3: istore 18
      // 0d5: aload 0
      // 0d6: aload 3
      // 0d7: iload 2
      // 0d8: lload 10
      // 0da: bipush 3
      // 0db: anewarray 139
      // 0de: dup_x2
      // 0df: dup_x2
      // 0e0: pop
      // 0e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e4: bipush 2
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x1
      // 0e8: swap
      // 0e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x1
      // 0f0: swap
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39714 ]
      // 0f7: lload 5
      // 0f9: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 4
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39715 ]
      // 103: lload 5
      // 105: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: iadd
      // 10b: istore 19
      // 10d: aload 0
      // 10e: aload 3
      // 10f: iload 2
      // 110: lload 10
      // 112: bipush 3
      // 113: anewarray 139
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11c: bipush 2
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x1
      // 120: swap
      // 121: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 124: bipush 1
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 0
      // 12a: swap
      // 12b: aastore
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39716 ]
      // 12f: lload 5
      // 131: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: aload 4
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39717 ]
      // 13b: lload 5
      // 13d: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: iadd
      // 143: istore 20
      // 145: aload 0
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39718 ]
      // 149: lload 5
      // 14b: invokedynamic Ä (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: lload 8
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39719 ]
      // 155: lload 5
      // 157: invokedynamic Õ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 14
      // 15e: ifnonnull 16c
      // 161: ifne 16f
      // 164: goto 16b
      // 167: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 16a: athrow
      // 16b: bipush 1
      // 16c: goto 170
      // 16f: bipush 0
      // 170: istore 21
      // 172: iload 21
      // 174: aload 14
      // 176: ifnonnull 210
      // 179: ifne 1c5
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 182: athrow
      // 183: aload 7
      // 185: new net/minecraft/class_2338
      // 188: dup
      // 189: iload 18
      // 18b: iload 19
      // 18d: iload 20
      // 18f: invokespecial net/minecraft/class_2338.<init> (III)V
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39720 ]
      // 195: lload 5
      // 197: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39721 ]
      // 19f: lload 5
      // 1a1: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39722 ]
      // 1a9: lload 5
      // 1ab: lcmp
      // 1ac: iflt 210
      // 1af: aload 14
      // 1b1: ifnonnull 210
      // 1b4: goto 1bb
      // 1b7: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1ba: athrow
      // 1bb: ifeq 243
      // 1be: goto 1c5
      // 1c1: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1c4: athrow
      // 1c5: aload 0
      // 1c6: lload 12
      // 1c8: aload 7
      // 1ca: new net/minecraft/class_2338
      // 1cd: dup
      // 1ce: iload 18
      // 1d0: iload 19
      // 1d2: iload 20
      // 1d4: invokespecial net/minecraft/class_2338.<init> (III)V
      // 1d7: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 641 ]
      // 1da: aload 3
      // 1db: bipush 5
      // 1dc: anewarray 139
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: bipush 4
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1e9: bipush 3
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: bipush 2
      // 1ef: swap
      // 1f0: aastore
      // 1f1: dup_x1
      // 1f2: swap
      // 1f3: bipush 1
      // 1f4: swap
      // 1f5: aastore
      // 1f6: dup_x2
      // 1f7: dup_x2
      // 1f8: pop
      // 1f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fc: bipush 0
      // 1fd: swap
      // 1fe: aastore
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39723 ]
      // 202: lload 5
      // 204: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: goto 210
      // 20c: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 20f: athrow
      // 210: aload 14
      // 212: ifnonnull 242
      // 215: ifeq 243
      // 218: goto 21f
      // 21b: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 21e: athrow
      // 21f: aload 15
      // 221: new net/minecraft/class_243
      // 224: dup
      // 225: iload 18
      // 227: i2d
      // 228: iload 19
      // 22a: i2d
      // 22b: iload 20
      // 22d: i2d
      // 22e: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39724 ]
      // 234: lload 5
      // 236: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6i.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: goto 242
      // 23e: invokestatic dev/krypton/6i.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 241: athrow
      // 242: pop
      // 243: iinc 17 1
      // 246: aload 14
      // 248: ifnull 07b
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39725 ]
      // 24e: lload 5
      // 250: lcmp
      // 251: iflt 09d
      // 254: aload 15
      // 256: areturn
   }

   private int _/* $VF was: 8*/(Object[] var1) {
      class_2919 var3 = (class_2919)var1[0];
      long var4 = (Long)var1[2];
      int var2 = (Integer)var1[1];
      var4 = b ^ var4;
      return e<"O">(
         (e<"Õ">(var3, (long)Constants.cl<"c",39726>(), var4) - e<"Õ">(var3, (long)Constants.cl<"c",39727>(), var4)) * var2,
         (long)Constants.cl<"c",39728>(),
         var4
      );
   }

   private Stream _/* $VF was: 3*/(int var1, int var2, class_5321 var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",39729>()) & (long)Constants.cl<"c",39730>();
      return e<"Õ">(e<"Õ">(this, new Object[]{var6, var3}, (long)Constants.cl<"c",39731>(), var4), (long)Constants.cl<"c",39732>(), var4);
   }

   private static void _/* $VF was: 8*/(class_638 var0, long var1, Set var3, class_1923 var4) {
      var1 = b ^ var1;
      long var5 = (var1 ^ (long)Constants.cl<"c",39733>()) & (long)Constants.cl<"c",39734>();
      0Z[] var7 = 7G.1();
      class_2791 var8 = e<"Õ">(
         var0,
         e<"Ä">(var4, (long)Constants.cl<"c",39735>(), var1),
         e<"Ä">(var4, (long)Constants.cl<"c",39736>(), var1),
         e<"¥">((long)Constants.cl<"c",39737>(), var1),
         false,
         (long)Constants.cl<"c",39738>(),
         var1
      );

      class_2791 var10000;
      label32: {
         try {
            var10000 = var8;
            if (var7 != null) {
               break label32;
            }

            if (var8 == null) {
               return;
            }
         } catch (NumberFormatException var13) {
            throw a(var13);
         }

         var10000 = var8;
      }

      for (class_2826 var12 : e<"Õ">(var10000, (long)Constants.cl<"c",39739>(), var1)) {
         e<"Õ">(e<"Õ">(var12, (long)Constants.cl<"c",39740>(), var1), 6i::2, (long)Constants.cl<"c",39741>(), var1);
         if (var7 != null) {
            break;
         }
      }
   }

   private static void _/* $VF was: 2*/(long var0, Set var2, class_6880 var3) {
      var0 = b ^ var0;
      e<"Õ">(
         var2,
         (class_5321)e<"Õ">(e<"Õ">(var3, (long)Constants.cl<"c",39742>(), var0), (long)Constants.cl<"c",39743>(), var0),
         (long)Constants.cl<"c",39744>(),
         var0
      );
   }

   static {
      a.b804821ee8d998c32.a.init(6i.class, 90);
      b();
      long var11 = b ^ 59511765286391L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "8jÛ¶Úi0Ä·Ô±z°Üã7ûR\u001dÄè\u008e+ò|4«cd\u008bÄÂ¬b\u000eã¶\u0098ÒQ¤(\u008d|äTG\u0002fn\u0088ðXÂ¸Æ³É\u0017©]\rw80C7¤¼b\u0014gº\u009eÏ\n$Q\u0001¤YÖC<kO3\u0089}µ\u0098\u008b\u0093\u0011\u0013\u008f\u0012\u000e¼ËØYT3(ÿ¤fÃL]?\u009cHGàcn%áf\u009búÿBl\u008dÅ\u001a¾}P\u0081h¤\u0082pi\u001cn[[Wka6È\u0018É..\u0084=Mi\u0005¤\u0007°ß\u0087\u000eÇc¼¹\u00027ó\u0003\u009dT²=Ç\u0011C³\u0015ÆiH÷\u0006_ ";
      int var19 = "8jÛ¶Úi0Ä·Ô±z°Üã7ûR\u001dÄè\u008e+ò|4«cd\u008bÄÂ¬b\u000eã¶\u0098ÒQ¤(\u008d|äTG\u0002fn\u0088ðXÂ¸Æ³É\u0017©]\rw80C7¤¼b\u0014gº\u009eÏ\n$Q\u0001¤YÖC<kO3\u0089}µ\u0098\u008b\u0093\u0011\u0013\u008f\u0012\u000e¼ËØYT3(ÿ¤fÃL]?\u009cHGàcn%áf\u009búÿBl\u008dÅ\u001a¾}P\u0081h¤\u0082pi\u001cn[[Wka6È\u0018É..\u0084=Mi\u0005¤\u0007°ß\u0087\u000eÇc¼¹\u00027ó\u0003\u009dT²=Ç\u0011C³\u0015ÆiH÷\u0006_ "
         .length();
      char var16 = '@';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            c = var20;
            d = new String[3];
            k = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[13];
            int var3 = 0;
            String var4 = "í\u0019\u0097P°)\u0081éGÏ\u0093ÀÚUÑT¾G³Ç)^\u0018 Û\u007fhnè\u008c\bYücrýÙ1Æ&¹\u0096\u0013g\u008eÑC¡¾õÂ©¸O^\u008aòù\u0090j)u\u0088J·u_YÇ5aShÂlÊý®Ûiù¡Íú\u0082g)J";
            int var5 = "í\u0019\u0097P°)\u0081éGÏ\u0093ÀÚUÑT¾G³Ç)^\u0018 Û\u007fhnè\u008c\bYücrýÙ1Æ&¹\u0096\u0013g\u008eÑC¡¾õÂ©¸O^\u008aòù\u0090j)u\u0088J·u_YÇ5aShÂlÊý®Ûiù¡Íú\u0082g)J"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           i = var6;
                           j = new Integer[13];
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "\u009f\u0094öëz7úw¾F\u0090\\Ñ\u0016#s";
                        var5 = "\u009f\u0094öëz7úw¾F\u0090\\Ñ\u0016#s".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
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
         if ((var5 = (int)Constants.ci<"c",4802>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",39745>()) ^ (int)Constants.ci<"c",4803>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",23438>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23439>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",23440>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",23441>());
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
            (String)Constants.cs<"c",23442>() + (String)Constants.cs<"c",23443>() + var1 + (String)Constants.cs<"c",23444>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",39746>()) ^ (int)Constants.ci<"c",4804>();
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
                  Cipher.getInstance((String)Constants.cs<"c",23445>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23446>()),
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
            throw new RuntimeException((String)Constants.cs<"c",23447>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4805>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4806>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4807>()) << 8
            | var10[7] & (int)Constants.ci<"c",4808>();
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
            (String)Constants.cs<"c",23448>() + (String)Constants.cs<"c",23449>() + var1 + (String)Constants.cs<"c",23450>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 53;
               case 2 -> 26;
               case 3 -> 28;
               case 4 -> 2;
               case 5 -> 8;
               case 6 -> 57;
               case 7 -> 47;
               case 8 -> 46;
               case 9 -> 51;
               case 10 -> 45;
               case 11 -> 14;
               case 12 -> 60;
               case 13 -> 21;
               case 14 -> 1;
               case 15 -> 20;
               case 16 -> 22;
               case 17 -> 25;
               case 18 -> 59;
               case 19 -> 27;
               case 20 -> 16;
               case 21 -> 63;
               case 22 -> 31;
               case 23 -> 4;
               case 24 -> 56;
               case 25 -> 30;
               case 26 -> 15;
               case 27 -> 62;
               case 28 -> 13;
               case 29 -> 23;
               case 30 -> 7;
               case 31 -> 10;
               case 32 -> 0;
               case 33 -> 54;
               case 34 -> 50;
               case 35 -> 55;
               case 36 -> 34;
               case 37 -> 48;
               case 38 -> 19;
               case 39 -> 32;
               case 40 -> 41;
               case 41 -> 44;
               case 42 -> 5;
               case 43 -> 24;
               case 44 -> 3;
               case 45 -> 52;
               case 46 -> 33;
               case 47 -> 18;
               case 48 -> 36;
               case 49 -> 35;
               case 50 -> 6;
               case 51 -> 39;
               case 52 -> 58;
               case 53 -> 49;
               case 54 -> 43;
               case 55 -> 11;
               case 56 -> 12;
               case 57 -> 38;
               case 58 -> 40;
               case 59 -> 61;
               case 60 -> 9;
               case 61 -> 37;
               case 62 -> 42;
               default -> 29;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",23451>();
      var10000[1] = (String)Constants.cs<"c",23452>();
      var10000[2] = (String)Constants.cs<"c",23453>();
      var10000[3] = void.class;
      p[3] = (String)Constants.cs<"c",23454>();
      var10000[4] = (String)Constants.cs<"c",23455>();
      var10000[5] = (String)Constants.cs<"c",23456>();
      var10000[6] = (String)Constants.cs<"c",23457>();
      var10000[7] = (String)Constants.cs<"c",23458>();
      var10000[8] = (String)Constants.cs<"c",23459>();
      var10000[9] = (String)Constants.cs<"c",23460>();
      var10000[10] = (String)Constants.cs<"c",23461>();
      var10000[11] = (String)Constants.cs<"c",23462>();
      var10000[12] = (String)Constants.cs<"c",23463>();
      var10000[13] = (String)Constants.cs<"c",23464>();
      var10000[14] = (String)Constants.cs<"c",23465>();
      var10000[15] = (String)Constants.cs<"c",23466>();
      var10000[16] = (String)Constants.cs<"c",23467>();
      var10000[17] = (String)Constants.cs<"c",23468>();
      var10000[18] = (String)Constants.cs<"c",23469>();
      var10000[19] = (String)Constants.cs<"c",23470>();
      var10000[20] = boolean.class;
      p[20] = (String)Constants.cs<"c",23471>();
      var10000[21] = (String)Constants.cs<"c",23472>();
      var10000[22] = (String)Constants.cs<"c",23473>();
      var10000[23] = (String)Constants.cs<"c",23474>();
      var10000[24] = (String)Constants.cs<"c",23475>();
      var10000[25] = int.class;
      p[25] = (String)Constants.cs<"c",23476>();
      var10000[26] = (String)Constants.cs<"c",23477>();
      var10000[27] = (String)Constants.cs<"c",23478>();
      var10000[28] = (String)Constants.cs<"c",23479>();
      var10000[29] = (String)Constants.cs<"c",23480>();
      var10000[30] = (String)Constants.cs<"c",23481>();
      var10000[31] = (String)Constants.cs<"c",23482>();
      var10000[32] = double.class;
      p[32] = (String)Constants.cs<"c",23483>();
      var10000[33] = (String)Constants.cs<"c",23484>();
      var10000[34] = (String)Constants.cs<"c",23485>();
      var10000[35] = (String)Constants.cs<"c",23486>();
      var10000[36] = (String)Constants.cs<"c",23487>();
      var10000[37] = (String)Constants.cs<"c",23488>();
      var10000[38] = (String)Constants.cs<"c",23489>();
      var10000[39] = long.class;
      p[39] = (String)Constants.cs<"c",23490>();
      var10000[40] = (String)Constants.cs<"c",23491>();
      var10000[41] = (String)Constants.cs<"c",23492>();
      var10000[42] = (String)Constants.cs<"c",23493>();
      var10000[43] = (String)Constants.cs<"c",23494>();
      var10000[44] = (String)Constants.cs<"c",23495>();
      var10000[45] = float.class;
      p[45] = (String)Constants.cs<"c",23496>();
      var10000[46] = (String)Constants.cs<"c",23497>();
      var10000[47] = (String)Constants.cs<"c",23498>();
      var10000[48] = (String)Constants.cs<"c",23499>();
      var10000[49] = (String)Constants.cs<"c",23500>();
      var10000[50] = (String)Constants.cs<"c",23501>();
      var10000[51] = (String)Constants.cs<"c",23502>();
      var10000[52] = (String)Constants.cs<"c",23503>();
      var10000[53] = (String)Constants.cs<"c",23504>();
      var10000[54] = (String)Constants.cs<"c",23505>();
      var10000[55] = (String)Constants.cs<"c",23506>();
      var10000[56] = (String)Constants.cs<"c",23507>();
      var10000[57] = (String)Constants.cs<"c",23508>();
      var10000[58] = (String)Constants.cs<"c",23509>();
      var10000[59] = (String)Constants.cs<"c",23510>();
      var10000[60] = (String)Constants.cs<"c",23511>();
      var10000[61] = (String)Constants.cs<"c",23512>();
      var10000[62] = (String)Constants.cs<"c",23513>();
      var10000[63] = (String)Constants.cs<"c",23514>();
      var10000[64] = (String)Constants.cs<"c",23515>();
      var10000[65] = (String)Constants.cs<"c",23516>();
      var10000[66] = (String)Constants.cs<"c",23517>();
      var10000[67] = (String)Constants.cs<"c",23518>();
      var10000[68] = (String)Constants.cs<"c",23519>();
      var10000[69] = (String)Constants.cs<"c",23520>();
      var10000[70] = (String)Constants.cs<"c",23521>();
      var10000[71] = (String)Constants.cs<"c",23522>();
      var10000[72] = (String)Constants.cs<"c",23523>();
      var10000[73] = (String)Constants.cs<"c",23524>();
      var10000[74] = (String)Constants.cs<"c",23525>();
      var10000[75] = (String)Constants.cs<"c",23526>();
      var10000[76] = (String)Constants.cs<"c",23527>();
      var10000[77] = (String)Constants.cs<"c",23528>();
      var10000[78] = (String)Constants.cs<"c",23529>();
      var10000[79] = (String)Constants.cs<"c",23530>();
      var10000[80] = (String)Constants.cs<"c",23531>();
      var10000[81] = (String)Constants.cs<"c",23532>();
      var10000[82] = (String)Constants.cs<"c",23533>();
      var10000[83] = (String)Constants.cs<"c",23534>();
      var10000[84] = (String)Constants.cs<"c",23535>();
      var10000[85] = (String)Constants.cs<"c",23536>();
      var10000[86] = (String)Constants.cs<"c",23537>();
      var10000[87] = (String)Constants.cs<"c",23538>();
      var10000[88] = (String)Constants.cs<"c",23539>();
      var10000[89] = (String)Constants.cs<"c",23540>();
      var10000[90] = (String)Constants.cs<"c",23541>();
      var10000[91] = (String)Constants.cs<"c",23542>();
      var10000[92] = (String)Constants.cs<"c",23543>();
      var10000[93] = (String)Constants.cs<"c",23544>();
      var10000[94] = (String)Constants.cs<"c",23545>();
      var10000[95] = (String)Constants.cs<"c",23546>();
      var10000[96] = (String)Constants.cs<"c",23547>();
      var10000[97] = (String)Constants.cs<"c",23548>();
      var10000[98] = (String)Constants.cs<"c",23549>();
      var10000[99] = (String)Constants.cs<"c",23550>();
      var10000[100] = (String)Constants.cs<"c",23551>();
      var10000[101] = (String)Constants.cs<"c",23552>();
      var10000[102] = (String)Constants.cs<"c",23553>();
      var10000[103] = (String)Constants.cs<"c",23554>();
      var10000[104] = (String)Constants.cs<"c",23555>();
      var10000[105] = (String)Constants.cs<"c",23556>();
      var10000[106] = (String)Constants.cs<"c",23557>();
      var10000[107] = (String)Constants.cs<"c",23558>();
      var10000[108] = (String)Constants.cs<"c",23559>();
      var10000[109] = (String)Constants.cs<"c",23560>();
      var10000[110] = (String)Constants.cs<"c",23561>();
      var10000[111] = (String)Constants.cs<"c",23562>();
      var10000[112] = (String)Constants.cs<"c",23563>();
      var10000[113] = (String)Constants.cs<"c",23564>();
      var10000[114] = (String)Constants.cs<"c",23565>();
      var10000[115] = (String)Constants.cs<"c",23566>();
      var10000[116] = (String)Constants.cs<"c",23567>();
      var10000[117] = (String)Constants.cs<"c",23568>();
      var10000[118] = (String)Constants.cs<"c",23569>();
      var10000[119] = (String)Constants.cs<"c",23570>();
      var10000[120] = (String)Constants.cs<"c",23571>();
      var10000[121] = (String)Constants.cs<"c",23572>();
      var10000[122] = (String)Constants.cs<"c",23573>();
      var10000[123] = (String)Constants.cs<"c",23574>();
      var10000[124] = (String)Constants.cs<"c",23575>();
      var10000[125] = (String)Constants.cs<"c",23576>();
      var10000[126] = (String)Constants.cs<"c",23577>();
      var10000[127] = (String)Constants.cs<"c",23578>();
      var10000[128] = (String)Constants.cs<"c",23579>();
      var10000[129] = (String)Constants.cs<"c",23580>();
      var10000[130] = (String)Constants.cs<"c",23581>();
      var10000[131] = (String)Constants.cs<"c",23582>();
      var10000[132] = (String)Constants.cs<"c",23583>();
      var10000[133] = (String)Constants.cs<"c",23584>();
      var10000[134] = (String)Constants.cs<"c",23585>();
      var10000[135] = (String)Constants.cs<"c",23586>();
      var10000[136] = (String)Constants.cs<"c",23587>();
      var10000[137] = (String)Constants.cs<"c",23588>();
      var10000[138] = (String)Constants.cs<"c",23589>();
      var10000[139] = (String)Constants.cs<"c",23590>();
      var10000[140] = (String)Constants.cs<"c",23591>();
      var10000[141] = (String)Constants.cs<"c",23592>();
      var10000[142] = (String)Constants.cs<"c",23593>();
      var10000[143] = (String)Constants.cs<"c",23594>();
      var10000[144] = (String)Constants.cs<"c",23595>();
      var10000[145] = (String)Constants.cs<"c",23596>();
      var10000[146] = (String)Constants.cs<"c",23597>();
      var10000[147] = (String)Constants.cs<"c",23598>();
      var10000[148] = (String)Constants.cs<"c",23599>();
      var10000[149] = (String)Constants.cs<"c",23600>();
      var10000[150] = (String)Constants.cs<"c",23601>();
      var10000[151] = (String)Constants.cs<"c",23602>();
      var10000[152] = (String)Constants.cs<"c",23603>();
      var10000[153] = (String)Constants.cs<"c",23604>();
      var10000[154] = (String)Constants.cs<"c",23605>();
      var10000[155] = (String)Constants.cs<"c",23606>();
      var10000[156] = (String)Constants.cs<"c",23607>();
      var10000[157] = (String)Constants.cs<"c",23608>();
      var10000[158] = (String)Constants.cs<"c",23609>();
      var10000[159] = (String)Constants.cs<"c",23610>();
      var10000[160] = (String)Constants.cs<"c",23611>();
      var10000[161] = (String)Constants.cs<"c",23612>();
      var10000[162] = (String)Constants.cs<"c",23613>();
      var10000[163] = (String)Constants.cs<"c",23614>();
      var10000[164] = (String)Constants.cs<"c",23615>();
      var10000[165] = (String)Constants.cs<"c",23616>();
      var10000[166] = (String)Constants.cs<"c",23617>();
      var10000[167] = (String)Constants.cs<"c",23618>();
      var10000[168] = (String)Constants.cs<"c",23619>();
      var10000[169] = (String)Constants.cs<"c",23620>();
      var10000[170] = (String)Constants.cs<"c",23621>();
      var10000[171] = (String)Constants.cs<"c",23622>();
      var10000[172] = (String)Constants.cs<"c",23623>();
      var10000[173] = (String)Constants.cs<"c",23624>();
      var10000[174] = (String)Constants.cs<"c",23625>();
      var10000[175] = (String)Constants.cs<"c",23626>();
      var10000[176] = (String)Constants.cs<"c",23627>();
      var10000[177] = (String)Constants.cs<"c",23628>();
      var10000[178] = (String)Constants.cs<"c",23629>();
      var10000[179] = (String)Constants.cs<"c",23630>();
      var10000[180] = (String)Constants.cs<"c",23631>();
      var10000[181] = (String)Constants.cs<"c",23632>();
      var10000[182] = (String)Constants.cs<"c",23633>();
      var10000[183] = (String)Constants.cs<"c",23634>();
      var10000[184] = (String)Constants.cs<"c",23635>();
      var10000[185] = (String)Constants.cs<"c",23636>();
      var10000[186] = (String)Constants.cs<"c",23637>();
      var10000[187] = (String)Constants.cs<"c",23638>();
      var10000[188] = (String)Constants.cs<"c",23639>();
      var10000[189] = (String)Constants.cs<"c",23640>();
      var10000[190] = (String)Constants.cs<"c",23641>();
      var10000[191] = (String)Constants.cs<"c",23642>();
      var10000[192] = (String)Constants.cs<"c",23643>();
      var10000[193] = (String)Constants.cs<"c",23644>();
      var10000[194] = (String)Constants.cs<"c",23645>();
      var10000[195] = (String)Constants.cs<"c",23646>();
      var10000[196] = (String)Constants.cs<"c",23647>();
      var10000[197] = (String)Constants.cs<"c",23648>();
      var10000[198] = (String)Constants.cs<"c",23649>();
      var10000[199] = (String)Constants.cs<"c",23650>();
      var10000[200] = (String)Constants.cs<"c",23651>();
      var10000[201] = (String)Constants.cs<"c",23652>();
      var10000[202] = (String)Constants.cs<"c",23653>();
      var10000[203] = (String)Constants.cs<"c",23654>();
      var10000[204] = (String)Constants.cs<"c",23655>();
      var10000[205] = (String)Constants.cs<"c",23656>();
      var10000[206] = (String)Constants.cs<"c",23657>();
      var10000[207] = (String)Constants.cs<"c",23658>();
      var10000[208] = (String)Constants.cs<"c",23659>();
      var10000[209] = (String)Constants.cs<"c",23660>();
      var10000[210] = (String)Constants.cs<"c",23661>();
      var10000[211] = (String)Constants.cs<"c",23662>();
      var10000[212] = (String)Constants.cs<"c",23663>();
      var10000[213] = (String)Constants.cs<"c",23664>();
      var10000[214] = (String)Constants.cs<"c",23665>();
      var10000[215] = (String)Constants.cs<"c",23666>();
      var10000[216] = (String)Constants.cs<"c",23667>();
      var10000[217] = (String)Constants.cs<"c",23668>();
      var10000[218] = (String)Constants.cs<"c",23669>();
      var10000[219] = (String)Constants.cs<"c",23670>();
      var10000[220] = (String)Constants.cs<"c",23671>();
      var10000[221] = (String)Constants.cs<"c",23672>();
      var10000[222] = (String)Constants.cs<"c",23673>();
      var10000[223] = (String)Constants.cs<"c",23674>();
      var10000[224] = (String)Constants.cs<"c",23675>();
      var10000[225] = (String)Constants.cs<"c",23676>();
      var10000[226] = (String)Constants.cs<"c",23677>();
      var10000[227] = (String)Constants.cs<"c",23678>();
      var10000[228] = (String)Constants.cs<"c",23679>();
      var10000[229] = (String)Constants.cs<"c",23680>();
      var10000[230] = (String)Constants.cs<"c",23681>();
      var10000[231] = (String)Constants.cs<"c",23682>();
      var10000[232] = (String)Constants.cs<"c",23683>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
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

            if (var12.getName().equals((String)Constants.cs<"c",23684>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",23685>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",39747>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23686>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",39748>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23687>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",23688>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",23689>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",39749>(), 0L);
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
         if (var8 != 196 && var8 != 'h' && var8 != 165 && var8 != 244) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'O') {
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
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",23690>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",23691>()))
            .append((String)Constants.cs<"c",23692>())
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
            (String)Constants.cs<"c",23693>() + (String)Constants.cs<"c",23694>() + var1 + (String)Constants.cs<"c",23695>() + var2.toString(), var5
         );
      }
   }
}
