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
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2248;

public class 6T extends 5u {
   private static final Set 3;
   private static final List 5;
   private 4X 9;
   private 4j 6;
   private 4X 4;
   private 4t 1;
   private final 2l 8;
   private static final long b = dev.krypton.d.a(-3126031912034425589L, 1495431961647107607L, MethodHandles.lookup().lookupClass()).a(193726466399253L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[137];
   private static final String[] j = new String[137];

   public _T/* $VF was: 6T*/(int var1, short var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var10001 = (var4 ^ (long)Constants.cl<"c",35956>()) & (long)Constants.cl<"c",35957>();
      int var6 = (int)(var10001 >>> 48);
      int var7 = (int)(var10001 << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      long var9 = (var4 ^ (long)Constants.cl<"c",35958>()) & (long)Constants.cl<"c",35959>();
      super(var9);
      this.8 = new 2l((short)var6, (char)var7, var8);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   private static Map _/* $VF was: 2*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",35960>()) & (long)Constants.cl<"c",35961>();
      HashMap var5 = new HashMap();
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35962>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4118>(), (long)Constants.cl<"c",35963>() ^ var1),
            a<"i">((int)Constants.ci<"c",4119>(), (long)Constants.cl<"c",35964>() ^ var1),
            var3,
            0
         ),
         (long)Constants.cl<"c",35965>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35966>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4120>(), (long)Constants.cl<"c",35967>() ^ var1),
            a<"i">((int)Constants.ci<"c",4121>(), (long)Constants.cl<"c",35968>() ^ var1),
            var3,
            0
         ),
         (long)Constants.cl<"c",35969>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35970>(), var1),
         new 2l(a<"i">(179, (long)Constants.cl<"c",35971>() ^ var1), 0, var3, a<"i">((int)Constants.ci<"c",4122>(), (long)Constants.cl<"c",35972>() ^ var1)),
         (long)Constants.cl<"c",35973>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35974>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4123>(), (long)Constants.cl<"c",35975>() ^ var1),
            a<"i">((int)Constants.ci<"c",4124>(), (long)Constants.cl<"c",35976>() ^ var1),
            var3,
            a<"i">((int)Constants.ci<"c",4125>(), (long)Constants.cl<"c",35977>() ^ var1)
         ),
         (long)Constants.cl<"c",35978>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35979>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4126>(), (long)Constants.cl<"c",35980>() ^ var1),
            a<"i">((int)Constants.ci<"c",4127>(), (long)Constants.cl<"c",35981>() ^ var1),
            var3,
            a<"i">((int)Constants.ci<"c",4128>(), (long)Constants.cl<"c",35982>() ^ var1)
         ),
         (long)Constants.cl<"c",35983>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35984>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4129>(), (long)Constants.cl<"c",35985>() ^ var1),
            0,
            var3,
            a<"i">((int)Constants.ci<"c",4130>(), (long)Constants.cl<"c",35986>() ^ var1)
         ),
         (long)Constants.cl<"c",35987>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35988>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4131>(), (long)Constants.cl<"c",35989>() ^ var1),
            a<"i">((int)Constants.ci<"c",4132>(), (long)Constants.cl<"c",35990>() ^ var1),
            var3,
            a<"i">((int)Constants.ci<"c",4133>(), (long)Constants.cl<"c",35991>() ^ var1)
         ),
         (long)Constants.cl<"c",35992>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35993>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4134>(), (long)Constants.cl<"c",35994>() ^ var1),
            a<"i">((int)Constants.ci<"c",4135>(), (long)Constants.cl<"c",35995>() ^ var1),
            var3,
            a<"i">((int)Constants.ci<"c",4136>(), (long)Constants.cl<"c",35996>() ^ var1)
         ),
         (long)Constants.cl<"c",35997>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",35998>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4137>(), (long)Constants.cl<"c",35999>() ^ var1),
            a<"i">((int)Constants.ci<"c",4138>(), (long)Constants.cl<"c",36000>() ^ var1),
            var3,
            a<"i">((int)Constants.ci<"c",4139>(), (long)Constants.cl<"c",36001>() ^ var1)
         ),
         (long)Constants.cl<"c",36002>(),
         var1
      );
      c<"E">(
         var5,
         c<"r">((long)Constants.cl<"c",36003>(), var1),
         new 2l(
            a<"i">((int)Constants.ci<"c",4140>(), (long)Constants.cl<"c",36004>() ^ var1),
            a<"i">((int)Constants.ci<"c",4141>(), (long)Constants.cl<"c",36005>() ^ var1),
            var3,
            0
         ),
         (long)Constants.cl<"c",36006>(),
         var1
      );
      return var5;
   }

   @3T
   public void _z/* $VF was: 2z*/(71 var1) {
      long var2 = b ^ (long)Constants.cl<"c",36007>();
      long var4 = (var2 ^ (long)Constants.cl<"c",36008>()) & (long)Constants.cl<"c",36009>();
      c<"E">(this, new Object[]{var1, var4}, (long)Constants.cl<"c",36010>(), var2);
   }

   private 2l _/* $VF was: 8*/(Object[] param1) {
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
      // 00e: checkcast net/minecraft/class_2586
      // 011: astore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 5
      // 01d: pop
      // 01e: getstatic dev/krypton/6T.b J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36011 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36012 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36013 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36014 ]
      // 038: land
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36015 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36016 ]
      // 043: land
      // 044: lstore 10
      // 046: pop2
      // 047: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 04a: astore 12
      // 04c: aload 2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36017 ]
      // 050: lload 3
      // 051: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36018 ]
      // 059: lload 3
      // 05a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: astore 13
      // 061: aload 2
      // 062: instanceof net/minecraft/class_2627
      // 065: aload 12
      // 067: ifnonnull 166
      // 06a: ifeq 152
      // 06d: goto 074
      // 070: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: aload 0
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36019 ]
      // 078: lload 3
      // 079: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4t; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: lload 6
      // 080: aload 13
      // 082: bipush 2
      // 083: anewarray 260
      // 086: dup_x1
      // 087: swap
      // 088: bipush 1
      // 089: swap
      // 08a: aastore
      // 08b: dup_x2
      // 08c: dup_x2
      // 08d: pop
      // 08e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36020 ]
      // 097: lload 3
      // 098: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: astore 14
      // 09f: aload 14
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36021 ]
      // 0a4: lload 3
      // 0a5: lcmp
      // 0a6: ifle 0ec
      // 0a9: aload 12
      // 0ab: ifnonnull 0ec
      // 0ae: ifnonnull 0ea
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: aload 0
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36022 ]
      // 0bc: lload 3
      // 0bd: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4t; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lload 6
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36023 ]
      // 0c7: lload 3
      // 0c8: invokedynamic r (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: bipush 2
      // 0ce: anewarray 260
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 1
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36024 ]
      // 0e2: lload 3
      // 0e3: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: astore 14
      // 0ea: aload 14
      // 0ec: aload 12
      // 0ee: ifnonnull 14d
      // 0f1: ifnull 150
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36025 ]
      // 0ff: lload 3
      // 100: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 14
      // 107: lload 8
      // 109: bipush 2
      // 10a: anewarray 260
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 1
      // 114: swap
      // 115: aastore
      // 116: dup_x1
      // 117: swap
      // 118: bipush 0
      // 119: swap
      // 11a: aastore
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36026 ]
      // 11e: lload 3
      // 11f: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: lload 10
      // 126: iload 5
      // 128: bipush 2
      // 129: anewarray 260
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 131: bipush 1
      // 132: swap
      // 133: aastore
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36027 ]
      // 140: lload 3
      // 141: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: goto 14d
      // 149: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14c: athrow
      // 14d: goto 151
      // 150: aconst_null
      // 151: areturn
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36028 ]
      // 155: lload 3
      // 156: invokedynamic r (JJ)Ljava/util/Set; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aload 13
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36029 ]
      // 160: lload 3
      // 161: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 12
      // 168: ifnonnull 257
      // 16b: ifeq 253
      // 16e: goto 175
      // 171: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 174: athrow
      // 175: aload 0
      // 176: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36030 ]
      // 179: lload 3
      // 17a: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4t; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: lload 6
      // 181: aload 13
      // 183: bipush 2
      // 184: anewarray 260
      // 187: dup_x1
      // 188: swap
      // 189: bipush 1
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 0
      // 193: swap
      // 194: aastore
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36031 ]
      // 198: lload 3
      // 199: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: astore 14
      // 1a0: aload 14
      // 1a2: lload 3
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36032 ]
      // 1a6: lcmp
      // 1a7: ifgt 1ed
      // 1aa: aload 12
      // 1ac: ifnonnull 1ed
      // 1af: ifnonnull 1eb
      // 1b2: goto 1b9
      // 1b5: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b8: athrow
      // 1b9: aload 0
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36033 ]
      // 1bd: lload 3
      // 1be: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4t; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: lload 6
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36034 ]
      // 1c8: lload 3
      // 1c9: invokedynamic r (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: bipush 2
      // 1cf: anewarray 260
      // 1d2: dup_x1
      // 1d3: swap
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x2
      // 1d8: dup_x2
      // 1d9: pop
      // 1da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1dd: bipush 0
      // 1de: swap
      // 1df: aastore
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36035 ]
      // 1e3: lload 3
      // 1e4: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: astore 14
      // 1eb: aload 14
      // 1ed: aload 12
      // 1ef: ifnonnull 24e
      // 1f2: ifnull 251
      // 1f5: goto 1fc
      // 1f8: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fb: athrow
      // 1fc: aload 0
      // 1fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36036 ]
      // 200: lload 3
      // 201: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: aload 14
      // 208: lload 8
      // 20a: bipush 2
      // 20b: anewarray 260
      // 20e: dup_x2
      // 20f: dup_x2
      // 210: pop
      // 211: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 214: bipush 1
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: bipush 0
      // 21a: swap
      // 21b: aastore
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36037 ]
      // 21f: lload 3
      // 220: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: lload 10
      // 227: iload 5
      // 229: bipush 2
      // 22a: anewarray 260
      // 22d: dup_x1
      // 22e: swap
      // 22f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 232: bipush 1
      // 233: swap
      // 234: aastore
      // 235: dup_x2
      // 236: dup_x2
      // 237: pop
      // 238: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23b: bipush 0
      // 23c: swap
      // 23d: aastore
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36038 ]
      // 241: lload 3
      // 242: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: goto 24e
      // 24a: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24d: athrow
      // 24e: goto 252
      // 251: aconst_null
      // 252: areturn
      // 253: aload 2
      // 254: instanceof net/minecraft/class_2669
      // 257: ifeq 338
      // 25a: aload 0
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36039 ]
      // 25e: lload 3
      // 25f: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4t; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: lload 6
      // 266: aload 13
      // 268: bipush 2
      // 269: anewarray 260
      // 26c: dup_x1
      // 26d: swap
      // 26e: bipush 1
      // 26f: swap
      // 270: aastore
      // 271: dup_x2
      // 272: dup_x2
      // 273: pop
      // 274: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 277: bipush 0
      // 278: swap
      // 279: aastore
      // 27a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36040 ]
      // 27d: lload 3
      // 27e: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: astore 14
      // 285: aload 14
      // 287: lload 3
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36041 ]
      // 28b: lcmp
      // 28c: ifge 2d2
      // 28f: aload 12
      // 291: ifnonnull 2d2
      // 294: ifnonnull 2d0
      // 297: goto 29e
      // 29a: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29d: athrow
      // 29e: aload 0
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36042 ]
      // 2a2: lload 3
      // 2a3: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4t; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: lload 6
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36043 ]
      // 2ad: lload 3
      // 2ae: invokedynamic r (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: bipush 2
      // 2b4: anewarray 260
      // 2b7: dup_x1
      // 2b8: swap
      // 2b9: bipush 1
      // 2ba: swap
      // 2bb: aastore
      // 2bc: dup_x2
      // 2bd: dup_x2
      // 2be: pop
      // 2bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c2: bipush 0
      // 2c3: swap
      // 2c4: aastore
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36044 ]
      // 2c8: lload 3
      // 2c9: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: astore 14
      // 2d0: aload 14
      // 2d2: aload 12
      // 2d4: ifnonnull 333
      // 2d7: ifnull 336
      // 2da: goto 2e1
      // 2dd: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e0: athrow
      // 2e1: aload 0
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36045 ]
      // 2e5: lload 3
      // 2e6: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: aload 14
      // 2ed: lload 8
      // 2ef: bipush 2
      // 2f0: anewarray 260
      // 2f3: dup_x2
      // 2f4: dup_x2
      // 2f5: pop
      // 2f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f9: bipush 1
      // 2fa: swap
      // 2fb: aastore
      // 2fc: dup_x1
      // 2fd: swap
      // 2fe: bipush 0
      // 2ff: swap
      // 300: aastore
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36046 ]
      // 304: lload 3
      // 305: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: lload 10
      // 30c: iload 5
      // 30e: bipush 2
      // 30f: anewarray 260
      // 312: dup_x1
      // 313: swap
      // 314: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 317: bipush 1
      // 318: swap
      // 319: aastore
      // 31a: dup_x2
      // 31b: dup_x2
      // 31c: pop
      // 31d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 320: bipush 0
      // 321: swap
      // 322: aastore
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36047 ]
      // 326: lload 3
      // 327: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: goto 333
      // 32f: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 332: athrow
      // 333: goto 337
      // 336: aconst_null
      // 337: areturn
      // 338: aload 0
      // 339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36048 ]
      // 33c: lload 3
      // 33d: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4t; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: lload 6
      // 344: aload 13
      // 346: bipush 2
      // 347: anewarray 260
      // 34a: dup_x1
      // 34b: swap
      // 34c: bipush 1
      // 34d: swap
      // 34e: aastore
      // 34f: dup_x2
      // 350: dup_x2
      // 351: pop
      // 352: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 355: bipush 0
      // 356: swap
      // 357: aastore
      // 358: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36049 ]
      // 35b: lload 3
      // 35c: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: astore 14
      // 363: aload 14
      // 365: aload 12
      // 367: ifnonnull 3c6
      // 36a: ifnull 3c9
      // 36d: goto 374
      // 370: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 373: athrow
      // 374: aload 0
      // 375: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36050 ]
      // 378: lload 3
      // 379: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: aload 14
      // 380: lload 8
      // 382: bipush 2
      // 383: anewarray 260
      // 386: dup_x2
      // 387: dup_x2
      // 388: pop
      // 389: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38c: bipush 1
      // 38d: swap
      // 38e: aastore
      // 38f: dup_x1
      // 390: swap
      // 391: bipush 0
      // 392: swap
      // 393: aastore
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36051 ]
      // 397: lload 3
      // 398: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: lload 10
      // 39f: iload 5
      // 3a1: bipush 2
      // 3a2: anewarray 260
      // 3a5: dup_x1
      // 3a6: swap
      // 3a7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3aa: bipush 1
      // 3ab: swap
      // 3ac: aastore
      // 3ad: dup_x2
      // 3ae: dup_x2
      // 3af: pop
      // 3b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b3: bipush 0
      // 3b4: swap
      // 3b5: aastore
      // 3b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36052 ]
      // 3b9: lload 3
      // 3ba: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: goto 3c6
      // 3c2: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c5: athrow
      // 3c6: goto 3ca
      // 3c9: aconst_null
      // 3ca: areturn
   }

   private void _D/* $VF was: 2D*/(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/71
      // 011: astore 4
      // 013: pop
      // 014: getstatic dev/krypton/6T.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36053 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36054 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36055 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36056 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36057 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36058 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36059 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36060 ]
      // 044: land
      // 045: lstore 11
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36061 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36062 ]
      // 04f: land
      // 050: lstore 13
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36063 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36064 ]
      // 05a: land
      // 05b: lstore 15
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36065 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36066 ]
      // 065: land
      // 066: lstore 17
      // 068: pop2
      // 069: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 06c: astore 19
      // 06e: lload 9
      // 070: bipush 1
      // 071: anewarray 260
      // 074: dup_x2
      // 075: dup_x2
      // 076: pop
      // 077: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07a: bipush 0
      // 07b: swap
      // 07c: aastore
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36067 ]
      // 080: lload 2
      // 081: invokedynamic î (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36068 ]
      // 089: lload 2
      // 08a: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: astore 20
      // 091: aload 20
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36069 ]
      // 096: lload 2
      // 097: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ifeq 456
      // 09f: aload 20
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36070 ]
      // 0a4: lload 2
      // 0a5: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: goto 0b1
      // 0ad: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b0: athrow
      // 0b1: checkcast net/minecraft/class_2818
      // 0b4: astore 21
      // 0b6: aload 0
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36071 ]
      // 0ba: lload 2
      // 0bb: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 21
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36072 ]
      // 0c5: lload 2
      // 0c6: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36073 ]
      // 0ce: lload 2
      // 0cf: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: lload 7
      // 0d6: dup2_x1
      // 0d7: pop2
      // 0d8: aload 21
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36074 ]
      // 0dd: lload 2
      // 0de: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36075 ]
      // 0e6: lload 2
      // 0e7: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: bipush 4
      // 0ed: anewarray 260
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f5: bipush 3
      // 0f6: swap
      // 0f7: aastore
      // 0f8: dup_x1
      // 0f9: swap
      // 0fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fd: bipush 2
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 1
      // 107: swap
      // 108: aastore
      // 109: dup_x1
      // 10a: swap
      // 10b: bipush 0
      // 10c: swap
      // 10d: aastore
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36076 ]
      // 111: lload 2
      // 112: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ifne 11d
      // 11a: goto 091
      // 11d: aload 21
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36077 ]
      // 122: lload 2
      // 123: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36078 ]
      // 12b: lload 2
      // 12c: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: astore 22
      // 133: aload 22
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36079 ]
      // 138: lload 2
      // 139: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ifeq 451
      // 141: aload 22
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36080 ]
      // 146: lload 2
      // 147: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: checkcast net/minecraft/class_2338
      // 14f: astore 23
      // 151: aload 0
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36081 ]
      // 155: lload 2
      // 156: lcmp
      // 157: ifle 0aa
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36082 ]
      // 15d: lload 2
      // 15e: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36083 ]
      // 166: lload 2
      // 167: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aload 23
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36084 ]
      // 171: lload 2
      // 172: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: aload 19
      // 179: ifnonnull 0b1
      // 17c: astore 24
      // 17e: lload 2
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36085 ]
      // 182: lcmp
      // 183: ifgt 091
      // 186: aload 24
      // 188: ifnonnull 192
      // 18b: goto 133
      // 18e: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 191: athrow
      // 192: aload 0
      // 193: aload 24
      // 195: aload 0
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36086 ]
      // 199: lload 2
      // 19a: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: lload 15
      // 1a1: bipush 1
      // 1a2: anewarray 260
      // 1a5: dup_x2
      // 1a6: dup_x2
      // 1a7: pop
      // 1a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ab: bipush 0
      // 1ac: swap
      // 1ad: aastore
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36087 ]
      // 1b1: lload 2
      // 1b2: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: lload 17
      // 1b9: dup2_x1
      // 1ba: pop2
      // 1bb: bipush 3
      // 1bc: anewarray 260
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c4: bipush 2
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x2
      // 1c8: dup_x2
      // 1c9: pop
      // 1ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cd: bipush 1
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: bipush 0
      // 1d3: swap
      // 1d4: aastore
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36088 ]
      // 1d8: lload 2
      // 1d9: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: astore 25
      // 1e0: aload 25
      // 1e2: ifnonnull 1ec
      // 1e5: goto 133
      // 1e8: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1eb: athrow
      // 1ec: aload 23
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36089 ]
      // 1f1: lload 2
      // 1f2: invokedynamic E (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: i2d
      // 1f8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2134 ]
      // 1fb: dadd
      // 1fc: dstore 26
      // 1fe: aload 23
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36090 ]
      // 203: lload 2
      // 204: invokedynamic E (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: i2d
      // 20a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2135 ]
      // 20d: dadd
      // 20e: dstore 28
      // 210: aload 23
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36091 ]
      // 215: lload 2
      // 216: invokedynamic E (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: i2d
      // 21c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2136 ]
      // 21f: dadd
      // 220: dstore 30
      // 222: aload 23
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36092 ]
      // 227: lload 2
      // 228: invokedynamic E (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: i2d
      // 22e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2137 ]
      // 231: dadd
      // 232: dstore 32
      // 234: aload 23
      // 236: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36093 ]
      // 239: lload 2
      // 23a: invokedynamic E (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: i2d
      // 240: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2138 ]
      // 243: dadd
      // 244: dstore 34
      // 246: aload 23
      // 248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36094 ]
      // 24b: lload 2
      // 24c: invokedynamic E (Ljava/lang/Object;JJ)I bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: i2d
      // 252: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2139 ]
      // 255: dadd
      // 256: dstore 36
      // 258: aload 4
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36095 ]
      // 25d: lload 2
      // 25e: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: dload 26
      // 265: dload 28
      // 267: dload 30
      // 269: dload 32
      // 26b: dload 34
      // 26d: dload 36
      // 26f: aload 25
      // 271: aload 25
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36096 ]
      // 276: lload 2
      // 277: invokedynamic r (JJ)Ldev/krypton/1H; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: bipush 0
      // 27d: lload 13
      // 27f: bipush 11
      // 281: anewarray 260
      // 284: dup_x2
      // 285: dup_x2
      // 286: pop
      // 287: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28a: bipush 10
      // 28c: swap
      // 28d: aastore
      // 28e: dup_x1
      // 28f: swap
      // 290: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 293: bipush 9
      // 295: swap
      // 296: aastore
      // 297: dup_x1
      // 298: swap
      // 299: bipush 8
      // 29b: swap
      // 29c: aastore
      // 29d: dup_x1
      // 29e: swap
      // 29f: bipush 7
      // 2a1: swap
      // 2a2: aastore
      // 2a3: dup_x1
      // 2a4: swap
      // 2a5: bipush 6
      // 2a7: swap
      // 2a8: aastore
      // 2a9: dup_x2
      // 2aa: dup_x2
      // 2ab: pop
      // 2ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2af: bipush 5
      // 2b0: swap
      // 2b1: aastore
      // 2b2: dup_x2
      // 2b3: dup_x2
      // 2b4: pop
      // 2b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b8: bipush 4
      // 2b9: swap
      // 2ba: aastore
      // 2bb: dup_x2
      // 2bc: dup_x2
      // 2bd: pop
      // 2be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c1: bipush 3
      // 2c2: swap
      // 2c3: aastore
      // 2c4: dup_x2
      // 2c5: dup_x2
      // 2c6: pop
      // 2c7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ca: bipush 2
      // 2cb: swap
      // 2cc: aastore
      // 2cd: dup_x2
      // 2ce: dup_x2
      // 2cf: pop
      // 2d0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d3: bipush 1
      // 2d4: swap
      // 2d5: aastore
      // 2d6: dup_x2
      // 2d7: dup_x2
      // 2d8: pop
      // 2d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2dc: bipush 0
      // 2dd: swap
      // 2de: aastore
      // 2df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36097 ]
      // 2e2: lload 2
      // 2e3: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: aload 0
      // 2e9: lload 2
      // 2ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36098 ]
      // 2ed: lcmp
      // 2ee: ifge 31c
      // 2f1: aload 19
      // 2f3: ifnonnull 31c
      // 2f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36099 ]
      // 2f9: lload 2
      // 2fa: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: lload 11
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36100 ]
      // 304: lload 2
      // 305: invokedynamic E (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: ifeq 444
      // 30d: goto 314
      // 310: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 313: athrow
      // 314: aload 0
      // 315: goto 31c
      // 318: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31b: athrow
      // 31c: aload 19
      // 31e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36101 ]
      // 321: lload 2
      // 322: lcmp
      // 323: iflt 378
      // 326: ifnonnull 34d
      // 329: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36102 ]
      // 32c: lload 2
      // 32d: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36103 ]
      // 335: lload 2
      // 336: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: ifnull 444
      // 33e: goto 345
      // 341: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 344: athrow
      // 345: aload 0
      // 346: goto 34d
      // 349: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34c: athrow
      // 34d: aload 24
      // 34f: lload 17
      // 351: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4142 ]
      // 354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36104 ]
      // 357: lload 2
      // 358: lxor
      // 359: invokedynamic i (IJ)I bsm=dev/krypton/6T.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: bipush 3
      // 35f: anewarray 260
      // 362: dup_x1
      // 363: swap
      // 364: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 367: bipush 2
      // 368: swap
      // 369: aastore
      // 36a: dup_x2
      // 36b: dup_x2
      // 36c: pop
      // 36d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 370: bipush 1
      // 371: swap
      // 372: aastore
      // 373: dup_x1
      // 374: swap
      // 375: bipush 0
      // 376: swap
      // 377: aastore
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36105 ]
      // 37b: lload 2
      // 37c: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: astore 38
      // 383: lload 2
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36106 ]
      // 387: lcmp
      // 388: ifgt 43d
      // 38b: aload 38
      // 38d: ifnull 444
      // 390: aload 4
      // 392: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36107 ]
      // 395: lload 2
      // 396: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: dload 26
      // 39d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2140 ]
      // 3a0: dadd
      // 3a1: dload 28
      // 3a3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2141 ]
      // 3a6: dadd
      // 3a7: lload 5
      // 3a9: dup2_x2
      // 3aa: pop2
      // 3ab: dload 30
      // 3ad: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2142 ]
      // 3b0: dadd
      // 3b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36108 ]
      // 3b4: lload 2
      // 3b5: invokedynamic r (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36109 ]
      // 3bd: lload 2
      // 3be: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36110 ]
      // 3c6: lload 2
      // 3c7: invokedynamic r (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36111 ]
      // 3cf: lload 2
      // 3d0: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36112 ]
      // 3d8: lload 2
      // 3d9: invokedynamic r (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36113 ]
      // 3e1: lload 2
      // 3e2: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: aload 38
      // 3e9: bipush 8
      // 3eb: anewarray 260
      // 3ee: dup_x1
      // 3ef: swap
      // 3f0: bipush 7
      // 3f2: swap
      // 3f3: aastore
      // 3f4: dup_x2
      // 3f5: dup_x2
      // 3f6: pop
      // 3f7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3fa: bipush 6
      // 3fc: swap
      // 3fd: aastore
      // 3fe: dup_x2
      // 3ff: dup_x2
      // 400: pop
      // 401: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 404: bipush 5
      // 405: swap
      // 406: aastore
      // 407: dup_x2
      // 408: dup_x2
      // 409: pop
      // 40a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 40d: bipush 4
      // 40e: swap
      // 40f: aastore
      // 410: dup_x2
      // 411: dup_x2
      // 412: pop
      // 413: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 416: bipush 3
      // 417: swap
      // 418: aastore
      // 419: dup_x2
      // 41a: dup_x2
      // 41b: pop
      // 41c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41f: bipush 2
      // 420: swap
      // 421: aastore
      // 422: dup_x2
      // 423: dup_x2
      // 424: pop
      // 425: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 428: bipush 1
      // 429: swap
      // 42a: aastore
      // 42b: dup_x2
      // 42c: dup_x2
      // 42d: pop
      // 42e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 431: bipush 0
      // 432: swap
      // 433: aastore
      // 434: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36114 ]
      // 437: lload 2
      // 438: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6T.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: goto 444
      // 440: invokestatic dev/krypton/6T.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 443: athrow
      // 444: aload 19
      // 446: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36115 ]
      // 449: lload 2
      // 44a: lcmp
      // 44b: iflt 453
      // 44e: ifnull 133
      // 451: aload 19
      // 453: ifnull 091
      // 456: return
   }

   static {
      a.b804821ee8d998c32.a.init(6T.class, 15);
      long var11 = b ^ 102129342775125L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[63];
      int var3 = 0;
      String var4 = "ã²Ç/ÊÜMÆ\t`\u009b p¨÷\u00904¢õ¹\\/½¼?|÷Æ#C\u0001ãÿ\u0016@4\u0083vH¡Q¼\u0088\u0097År[B}ñQúa«ý¯P<OE((#Y\u00931îâ\u0016è$Ñ÷«\u008f»òÙ¦\u009b÷\u001f(9(Î\u0082¸d\u0087¶£'Ñ\u0084¦\u0092×\n6¢Þ.6o;\u009f¾\u0083uéß8HºÉT\u0094\u0096¢·:\u0010síØÓ<ïút\u0018.{¢\u0015¹\u0097F\u0018ÌÎÉù\u0015M@G.\u0092\u007f¨ÿAÒÊ¹©è¡\u0002$ãL\u009f\u0093j.+*©Õ\r\u0093ôä¹¾g\"\u0001ØuñÙ>\u008e@Â?¸f\u008dc4ìÆÒ\u0089Þ\u001fûmÖÅ`\"oð\u0019Ð²¸^\u0000ùÝ;A«ñÞ\u0000T±\u0098\bðkìÑz\u0096XBçU\"»\u0016ª²\t]í\u0002éû.¬\u0091OþF+o\u0094\u0086Æ\u0081ÇºT\u0089\nì¡u\u0089rr-\u008f3\u001cW\u0015¾ì+ 460ËrIþ·«Õ»\u0087'\u0085¡«å\u0086ò\u008aöY\u0093´\u001d½?e½\u0085\u009b>\u0085L\u0010\u0082mÜß\u000b\u008eF³ ùaÆÙ¢Ì\u0093ÚA\u0013\u0011î¹çO#0·í>\u0082=\u0093ìÐ;4l'¥\t±µÔ\u009aC\u008d¾¼<ÕÁ³£\nzDK:¸¬(EÂ«\u0005<;[ec\u0012\u0091Sß£\u0017Î\"tÏv½ªìéù.[`û\u000e\u0087\u0086\u009b«\u0016Ë|9\u0016\u0017Ð»ãÑûòÖKkê\\\u0001L¢ãÎô\u0095Q**$\u001a¼\r4þ\u0092 åäµ\u008ftÚù\u0012Ø\u001aö\u00ad\u0005>\u0013Â\u0092\u0080\u0002N\u008bÂ\u0099ÁÂµ*!%X;æØü]] {\u000f³þ¡";
      int var5 = "ã²Ç/ÊÜMÆ\t`\u009b p¨÷\u00904¢õ¹\\/½¼?|÷Æ#C\u0001ãÿ\u0016@4\u0083vH¡Q¼\u0088\u0097År[B}ñQúa«ý¯P<OE((#Y\u00931îâ\u0016è$Ñ÷«\u008f»òÙ¦\u009b÷\u001f(9(Î\u0082¸d\u0087¶£'Ñ\u0084¦\u0092×\n6¢Þ.6o;\u009f¾\u0083uéß8HºÉT\u0094\u0096¢·:\u0010síØÓ<ïút\u0018.{¢\u0015¹\u0097F\u0018ÌÎÉù\u0015M@G.\u0092\u007f¨ÿAÒÊ¹©è¡\u0002$ãL\u009f\u0093j.+*©Õ\r\u0093ôä¹¾g\"\u0001ØuñÙ>\u008e@Â?¸f\u008dc4ìÆÒ\u0089Þ\u001fûmÖÅ`\"oð\u0019Ð²¸^\u0000ùÝ;A«ñÞ\u0000T±\u0098\bðkìÑz\u0096XBçU\"»\u0016ª²\t]í\u0002éû.¬\u0091OþF+o\u0094\u0086Æ\u0081ÇºT\u0089\nì¡u\u0089rr-\u008f3\u001cW\u0015¾ì+ 460ËrIþ·«Õ»\u0087'\u0085¡«å\u0086ò\u008aöY\u0093´\u001d½?e½\u0085\u009b>\u0085L\u0010\u0082mÜß\u000b\u008eF³ ùaÆÙ¢Ì\u0093ÚA\u0013\u0011î¹çO#0·í>\u0082=\u0093ìÐ;4l'¥\t±µÔ\u009aC\u008d¾¼<ÕÁ³£\nzDK:¸¬(EÂ«\u0005<;[ec\u0012\u0091Sß£\u0017Î\"tÏv½ªìéù.[`û\u000e\u0087\u0086\u009b«\u0016Ë|9\u0016\u0017Ð»ãÑûòÖKkê\\\u0001L¢ãÎô\u0095Q**$\u001a¼\r4þ\u0092 åäµ\u008ftÚù\u0012Ø\u001aö\u00ad\u0005>\u0013Â\u0092\u0080\u0002N\u008bÂ\u0099ÁÂµ*!%X;æØü]] {\u000f³þ¡"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var18 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var20 = -1;

         while (true) {
            long var8 = var18;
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
            long var22 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var20) {
               case 0:
                  var14[var10001] = var22;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[63];
                     3 = c<"î">(
                        c<"r">(174350777797659030L, var11),
                        c<"r">(173642135448640264L, var11),
                        c<"r">(179877979374190507L, var11),
                        c<"r">(175021989035838107L, var11),
                        c<"r">(173978942523750140L, var11),
                        c<"r">(173861155901851142L, var11),
                        c<"r">(171518213858510526L, var11),
                        c<"r">(173753675406460868L, var11),
                        172963431309155084L,
                        var11
                     );
                     class_2248[] var15 = new class_2248[a<"i">(24182, 43879591637108958L ^ var11)];
                     var15[0] = c<"r">(179672401887041463L, var11);
                     var15[1] = c<"r">(173296028536857451L, var11);
                     var15[2] = c<"r">(171469212991413274L, var11);
                     var15[3] = c<"r">(174350777797659030L, var11);
                     var15[4] = c<"r">(173642135448640264L, var11);
                     var15[5] = c<"r">(179877979374190507L, var11);
                     var15[a<"i">(9951, 2652597835824574548L ^ var11)] = c<"r">(175021989035838107L, var11);
                     var15[a<"i">(26248, 5084236941493563416L ^ var11)] = c<"r">(173978942523750140L, var11);
                     var15[a<"i">(24922, 1583203439249356771L ^ var11)] = c<"r">(173861155901851142L, var11);
                     var15[a<"i">(16901, 1975752147535582388L ^ var11)] = c<"r">(171518213858510526L, var11);
                     var15[a<"i">(3245, 2155324585142950448L ^ var11)] = c<"r">(173753675406460868L, var11);
                     var15[a<"i">(15299, 922227763930738000L ^ var11)] = c<"r">(173944099808777139L, var11);
                     var15[a<"i">(19707, 4100346089357564521L ^ var11)] = c<"r">(173069982596849826L, var11);
                     var15[a<"i">(11738, 6373133019587525452L ^ var11)] = c<"r">(172584536455464799L, var11);
                     var15[a<"i">(1816, 442963702011400637L ^ var11)] = c<"r">(172655233119217812L, var11);
                     var15[a<"i">(10820, 3743633671535639758L ^ var11)] = c<"r">(171401500292798930L, var11);
                     var15[a<"i">(23836, 93362276666952589L ^ var11)] = c<"r">(167347753728927183L, var11);
                     var15[a<"i">(18043, 5578895443179720903L ^ var11)] = c<"r">(180000016729861329L, var11);
                     var15[a<"i">(12026, 6424244361509648470L ^ var11)] = c<"r">(173151595453591271L, var11);
                     var15[a<"i">(23923, 2178326957032852436L ^ var11)] = c<"r">(179162327610619356L, var11);
                     var15[a<"i">(20961, 4274268927232165711L ^ var11)] = c<"r">(172189626033341030L, var11);
                     var15[a<"i">(5501, 8890752193730184156L ^ var11)] = c<"r">(174401092002066565L, var11);
                     var15[a<"i">(15578, 5552954860498266744L ^ var11)] = c<"r">(180126923416103682L, var11);
                     var15[a<"i">(24485, 8378406097667705122L ^ var11)] = c<"r">(173229630483154623L, var11);
                     var15[a<"i">(3589, 2899423381483624602L ^ var11)] = c<"r">(175415386440407476L, var11);
                     var15[a<"i">(90, 5824241175151122149L ^ var11)] = c<"r">(174035716172064412L, var11);
                     var15[a<"i">(3336, 6750751263814228908L ^ var11)] = c<"r">(174134355766159427L, var11);
                     var15[a<"i">(32156, 1751787781975304968L ^ var11)] = c<"r">(174496460333390678L, var11);
                     var15[a<"i">(9657, 7383240169513857841L ^ var11)] = c<"r">(173734515779587731L, var11);
                     var15[a<"i">(10961, 644722802932071530L ^ var11)] = c<"r">(174936164989389074L, var11);
                     var15[a<"i">(24329, 3751729462286469512L ^ var11)] = c<"r">(172120234050712694L, var11);
                     var15[a<"i">(11402, 6732615097128794684L ^ var11)] = c<"r">(172491225201550039L, var11);
                     var15[a<"i">(8087, 2874303567539276047L ^ var11)] = c<"r">(174977548007888311L, var11);
                     var15[a<"i">(5485, 8801679397134369777L ^ var11)] = c<"r">(171747820742382240L, var11);
                     var15[a<"i">(1189, 7219822872494772759L ^ var11)] = c<"r">(180042509341656184L, var11);
                     var15[a<"i">(4949, 2591550295592109525L ^ var11)] = c<"r">(172367891869933329L, var11);
                     var15[a<"i">(10453, 5787926139468955224L ^ var11)] = c<"r">(179579968337324366L, var11);
                     var15[a<"i">(11342, 4228075764874328778L ^ var11)] = c<"r">(179276092436861646L, var11);
                     var15[a<"i">(5796, 7584834233630261259L ^ var11)] = c<"r">(172262085016042294L, var11);
                     var15[a<"i">(3340, 2045623881569737621L ^ var11)] = c<"r">(167318339416745027L, var11);
                     5 = c<"î">(var15, 179464020533114253L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var22;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "h©\u0000«\u000fI;ÆÅÚ[\u0000¸5\u008d±";
                  var5 = "h©\u0000«\u000fI;ÆÅÚ[\u0000¸5\u008d±".length();
                  var2 = 0;
            }

            byte var17 = var2;
            var2 += 8;
            var7 = var4.substring(var17, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var18 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var20 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",36116>()) ^ (int)Constants.ci<"c",4143>();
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
                  Cipher.getInstance((String)Constants.cs<"c",21481>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",21482>()),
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
            throw new RuntimeException((String)Constants.cs<"c",21483>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4144>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4145>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4146>()) << 8
            | var10[7] & (int)Constants.ci<"c",4147>();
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
            (String)Constants.cs<"c",21484>() + (String)Constants.cs<"c",21485>() + var1 + (String)Constants.cs<"c",21486>() + var2.toString(), var5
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
               case 0 -> 54;
               case 1 -> 61;
               case 2 -> 29;
               case 3 -> 7;
               case 4 -> 21;
               case 5 -> 15;
               case 6 -> 18;
               case 7 -> 36;
               case 8 -> 53;
               case 9 -> 4;
               case 10 -> 13;
               case 11 -> 56;
               case 12 -> 43;
               case 13 -> 41;
               case 14 -> 32;
               case 15 -> 60;
               case 16 -> 47;
               case 17 -> 11;
               case 18 -> 28;
               case 19 -> 50;
               case 20 -> 23;
               case 21 -> 58;
               case 22 -> 35;
               case 23 -> 30;
               case 24 -> 33;
               case 25 -> 46;
               case 26 -> 8;
               case 27 -> 31;
               case 28 -> 9;
               case 29 -> 5;
               case 30 -> 42;
               case 31 -> 63;
               case 32 -> 34;
               case 33 -> 51;
               case 34 -> 27;
               case 35 -> 3;
               case 36 -> 2;
               case 37 -> 55;
               case 38 -> 40;
               case 39 -> 20;
               case 40 -> 59;
               case 41 -> 44;
               case 42 -> 49;
               case 43 -> 6;
               case 44 -> 24;
               case 45 -> 52;
               case 46 -> 57;
               case 47 -> 16;
               case 48 -> 0;
               case 49 -> 38;
               case 50 -> 22;
               case 51 -> 37;
               case 52 -> 45;
               case 53 -> 1;
               case 54 -> 25;
               case 55 -> 17;
               case 56 -> 19;
               case 57 -> 48;
               case 58 -> 62;
               case 59 -> 12;
               case 60 -> 14;
               case 61 -> 10;
               case 62 -> 39;
               default -> 26;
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
      i[0] = (String)Constants.cs<"c",21487>();
      var10000[1] = (String)Constants.cs<"c",21488>();
      var10000[2] = (String)Constants.cs<"c",21489>();
      var10000[3] = (String)Constants.cs<"c",21490>();
      var10000[4] = (String)Constants.cs<"c",21491>();
      var10000[5] = (String)Constants.cs<"c",21492>();
      var10000[6] = (String)Constants.cs<"c",21493>();
      var10000[7] = (String)Constants.cs<"c",21494>();
      var10000[8] = (String)Constants.cs<"c",21495>();
      var10000[9] = (String)Constants.cs<"c",21496>();
      var10000[10] = (String)Constants.cs<"c",21497>();
      var10000[11] = (String)Constants.cs<"c",21498>();
      var10000[12] = (String)Constants.cs<"c",21499>();
      var10000[13] = (String)Constants.cs<"c",21500>();
      var10000[14] = boolean.class;
      j[14] = (String)Constants.cs<"c",21501>();
      var10000[15] = (String)Constants.cs<"c",21502>();
      var10000[16] = (String)Constants.cs<"c",21503>();
      var10000[17] = (String)Constants.cs<"c",21504>();
      var10000[18] = (String)Constants.cs<"c",21505>();
      var10000[19] = (String)Constants.cs<"c",21506>();
      var10000[20] = (String)Constants.cs<"c",21507>();
      var10000[21] = (String)Constants.cs<"c",21508>();
      var10000[22] = void.class;
      j[22] = (String)Constants.cs<"c",21509>();
      var10000[23] = (String)Constants.cs<"c",21510>();
      var10000[24] = (String)Constants.cs<"c",21511>();
      var10000[25] = (String)Constants.cs<"c",21512>();
      var10000[26] = (String)Constants.cs<"c",21513>();
      var10000[27] = int.class;
      j[27] = (String)Constants.cs<"c",21514>();
      var10000[28] = (String)Constants.cs<"c",21515>();
      var10000[29] = (String)Constants.cs<"c",21516>();
      var10000[30] = (String)Constants.cs<"c",21517>();
      var10000[31] = (String)Constants.cs<"c",21518>();
      var10000[32] = double.class;
      j[32] = (String)Constants.cs<"c",21519>();
      var10000[33] = (String)Constants.cs<"c",21520>();
      var10000[34] = (String)Constants.cs<"c",21521>();
      var10000[35] = (String)Constants.cs<"c",21522>();
      var10000[36] = (String)Constants.cs<"c",21523>();
      var10000[37] = (String)Constants.cs<"c",21524>();
      var10000[38] = (String)Constants.cs<"c",21525>();
      var10000[39] = (String)Constants.cs<"c",21526>();
      var10000[40] = (String)Constants.cs<"c",21527>();
      var10000[41] = (String)Constants.cs<"c",21528>();
      var10000[42] = long.class;
      j[42] = (String)Constants.cs<"c",21529>();
      var10000[43] = (String)Constants.cs<"c",21530>();
      var10000[44] = (String)Constants.cs<"c",21531>();
      var10000[45] = (String)Constants.cs<"c",21532>();
      var10000[46] = (String)Constants.cs<"c",21533>();
      var10000[47] = (String)Constants.cs<"c",21534>();
      var10000[48] = (String)Constants.cs<"c",21535>();
      var10000[49] = (String)Constants.cs<"c",21536>();
      var10000[50] = (String)Constants.cs<"c",21537>();
      var10000[51] = (String)Constants.cs<"c",21538>();
      var10000[52] = (String)Constants.cs<"c",21539>();
      var10000[53] = (String)Constants.cs<"c",21540>();
      var10000[54] = (String)Constants.cs<"c",21541>();
      var10000[55] = (String)Constants.cs<"c",21542>();
      var10000[56] = (String)Constants.cs<"c",21543>();
      var10000[57] = (String)Constants.cs<"c",21544>();
      var10000[58] = (String)Constants.cs<"c",21545>();
      var10000[59] = (String)Constants.cs<"c",21546>();
      var10000[60] = (String)Constants.cs<"c",21547>();
      var10000[61] = (String)Constants.cs<"c",21548>();
      var10000[62] = (String)Constants.cs<"c",21549>();
      var10000[63] = (String)Constants.cs<"c",21550>();
      var10000[64] = (String)Constants.cs<"c",21551>();
      var10000[65] = (String)Constants.cs<"c",21552>();
      var10000[66] = (String)Constants.cs<"c",21553>();
      var10000[67] = (String)Constants.cs<"c",21554>();
      var10000[68] = (String)Constants.cs<"c",21555>();
      var10000[69] = (String)Constants.cs<"c",21556>();
      var10000[70] = (String)Constants.cs<"c",21557>();
      var10000[71] = (String)Constants.cs<"c",21558>();
      var10000[72] = (String)Constants.cs<"c",21559>();
      var10000[73] = (String)Constants.cs<"c",21560>();
      var10000[74] = (String)Constants.cs<"c",21561>();
      var10000[75] = (String)Constants.cs<"c",21562>();
      var10000[76] = (String)Constants.cs<"c",21563>();
      var10000[77] = (String)Constants.cs<"c",21564>();
      var10000[78] = (String)Constants.cs<"c",21565>();
      var10000[79] = (String)Constants.cs<"c",21566>();
      var10000[80] = (String)Constants.cs<"c",21567>();
      var10000[81] = (String)Constants.cs<"c",21568>();
      var10000[82] = (String)Constants.cs<"c",21569>();
      var10000[83] = (String)Constants.cs<"c",21570>();
      var10000[84] = (String)Constants.cs<"c",21571>();
      var10000[85] = (String)Constants.cs<"c",21572>();
      var10000[86] = (String)Constants.cs<"c",21573>();
      var10000[87] = (String)Constants.cs<"c",21574>();
      var10000[88] = (String)Constants.cs<"c",21575>();
      var10000[89] = (String)Constants.cs<"c",21576>();
      var10000[90] = (String)Constants.cs<"c",21577>();
      var10000[91] = (String)Constants.cs<"c",21578>();
      var10000[92] = (String)Constants.cs<"c",21579>();
      var10000[93] = (String)Constants.cs<"c",21580>();
      var10000[94] = (String)Constants.cs<"c",21581>();
      var10000[95] = (String)Constants.cs<"c",21582>();
      var10000[96] = (String)Constants.cs<"c",21583>();
      var10000[97] = (String)Constants.cs<"c",21584>();
      var10000[98] = (String)Constants.cs<"c",21585>();
      var10000[99] = (String)Constants.cs<"c",21586>();
      var10000[100] = (String)Constants.cs<"c",21587>();
      var10000[101] = (String)Constants.cs<"c",21588>();
      var10000[102] = (String)Constants.cs<"c",21589>();
      var10000[103] = (String)Constants.cs<"c",21590>();
      var10000[104] = (String)Constants.cs<"c",21591>();
      var10000[105] = (String)Constants.cs<"c",21592>();
      var10000[106] = (String)Constants.cs<"c",21593>();
      var10000[107] = (String)Constants.cs<"c",21594>();
      var10000[108] = (String)Constants.cs<"c",21595>();
      var10000[109] = (String)Constants.cs<"c",21596>();
      var10000[110] = (String)Constants.cs<"c",21597>();
      var10000[111] = (String)Constants.cs<"c",21598>();
      var10000[112] = (String)Constants.cs<"c",21599>();
      var10000[113] = (String)Constants.cs<"c",21600>();
      var10000[114] = (String)Constants.cs<"c",21601>();
      var10000[115] = (String)Constants.cs<"c",21602>();
      var10000[116] = (String)Constants.cs<"c",21603>();
      var10000[117] = (String)Constants.cs<"c",21604>();
      var10000[118] = (String)Constants.cs<"c",21605>();
      var10000[119] = (String)Constants.cs<"c",21606>();
      var10000[120] = (String)Constants.cs<"c",21607>();
      var10000[121] = (String)Constants.cs<"c",21608>();
      var10000[122] = (String)Constants.cs<"c",21609>();
      var10000[123] = (String)Constants.cs<"c",21610>();
      var10000[124] = (String)Constants.cs<"c",21611>();
      var10000[125] = (String)Constants.cs<"c",21612>();
      var10000[126] = (String)Constants.cs<"c",21613>();
      var10000[127] = (String)Constants.cs<"c",21614>();
      var10000[128] = (String)Constants.cs<"c",21615>();
      var10000[129] = (String)Constants.cs<"c",21616>();
      var10000[130] = (String)Constants.cs<"c",21617>();
      var10000[131] = (String)Constants.cs<"c",21618>();
      var10000[132] = (String)Constants.cs<"c",21619>();
      var10000[133] = (String)Constants.cs<"c",21620>();
      var10000[134] = (String)Constants.cs<"c",21621>();
      var10000[135] = (String)Constants.cs<"c",21622>();
      var10000[136] = (String)Constants.cs<"c",21623>();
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

            if (var12.getName().equals((String)Constants.cs<"c",21624>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",21625>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",36117>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",21626>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",36118>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",21627>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",21628>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",21629>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",36119>(), 0L);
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
         if (var8 != 'h' && var8 != 201 && var8 != 'r' && var8 != 250) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 238) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",21630>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",21631>()))
            .append((String)Constants.cs<"c",21632>())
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
            (String)Constants.cs<"c",21633>() + (String)Constants.cs<"c",21634>() + var1 + (String)Constants.cs<"c",21635>() + var2.toString(), var5
         );
      }
   }
}
