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

public class 8Q extends 0L {
   private static final 2l 5;
   private static final 2l 3;
   private static final 2l 4;
   private static final 2l 0d;
   private static final float 0_ = 5.0F;
   private static final float 2 = 10.0F;
   private static final float 7 = 60.0F;
   private final 4C 1;
   private float 9;
   private int 0;
   private String 0O;
   private static final long a = dev.krypton.d.a(1067289553500548060L, -6655216261371255660L, MethodHandles.lookup().lookupClass()).a(91699616956501L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map l;
   private static final Object[] m = new Object[96];
   private static final String[] p = new String[96];

   public _Q/* $VF was: 8Q*/(5M var1, byte var2, long var3, 4q var5, int var6) {
      long var7 = ((long)var2 << 56 | var3 << 8 >>> 8) ^ a;
      long var9 = (var7 ^ (long)Constants.cl<"c",46089>()) & (long)Constants.cl<"c",46090>();
      super(var1, var5, var9, var6);
      e<"ç">(this, (float)Constants.cf<"c",862>(), (long)Constants.cl<"c",46091>(), var7);
      e<"ç">(this, c<"s">((int)Constants.ci<"c",5426>(), (long)Constants.cl<"c",46092>() ^ var7), (long)Constants.cl<"c",46093>(), var7);
      e<"ç">(this, (String)Constants.cs<"c",28224>(), (long)Constants.cl<"c",46094>(), var7);
      this.1 = (4C)var5;
   }

   private String _/* $VF was: 0*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/8Q.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46095 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46096 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46097 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46098 ]
      // 26: land
      // 27: lstore 6
      // 29: pop2
      // 2a: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 2d: astore 8
      // 2f: aload 0
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46099 ]
      // 33: lload 2
      // 34: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: lload 6
      // 3b: bipush 1
      // 3c: anewarray 147
      // 3f: dup_x2
      // 40: dup_x2
      // 41: pop
      // 42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45: bipush 0
      // 46: swap
      // 47: aastore
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46100 ]
      // 4b: lload 2
      // 4c: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: istore 9
      // 53: aload 8
      // 55: ifnull 81
      // 58: iload 9
      // 5a: aload 0
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46101 ]
      // 5e: lload 2
      // 5f: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: if_icmpeq ad
      // 67: goto 6e
      // 6a: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d: athrow
      // 6e: aload 0
      // 6f: iload 9
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46102 ]
      // 74: lload 2
      // 75: invokedynamic ç (Ljava/lang/Object;IJJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: goto 81
      // 7d: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 80: athrow
      // 81: aload 0
      // 82: iload 9
      // 84: lload 4
      // 86: bipush 2
      // 87: anewarray 147
      // 8a: dup_x2
      // 8b: dup_x2
      // 8c: pop
      // 8d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 90: bipush 1
      // 91: swap
      // 92: aastore
      // 93: dup_x1
      // 94: swap
      // 95: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 98: bipush 0
      // 99: swap
      // 9a: aastore
      // 9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46103 ]
      // 9e: lload 2
      // 9f: invokedynamic W (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46104 ]
      // a7: lload 2
      // a8: invokedynamic ç (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: aload 0
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46105 ]
      // b1: lload 2
      // b2: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: areturn
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3h
      // 007: astore 4
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 6
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 5
      // 029: pop
      // 02a: lload 2
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46106 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46107 ]
      // 033: land
      // 034: lstore 7
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46108 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46109 ]
      // 03e: land
      // 03f: dup2
      // 040: bipush 56
      // 042: lushr
      // 043: l2i
      // 044: istore 9
      // 046: dup2
      // 047: bipush 8
      // 049: lshl
      // 04a: bipush 32
      // 04c: lushr
      // 04d: l2i
      // 04e: istore 10
      // 050: dup2
      // 051: bipush 40
      // 053: lshl
      // 054: bipush 40
      // 056: lushr
      // 057: l2i
      // 058: istore 11
      // 05a: pop2
      // 05b: dup2
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46110 ]
      // 05f: lxor
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46111 ]
      // 063: land
      // 064: lstore 12
      // 066: dup2
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46112 ]
      // 06a: lxor
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46113 ]
      // 06e: land
      // 06f: lstore 14
      // 071: dup2
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46114 ]
      // 075: lxor
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46115 ]
      // 079: land
      // 07a: lstore 16
      // 07c: dup2
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46116 ]
      // 080: lxor
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46117 ]
      // 084: land
      // 085: lstore 18
      // 087: dup2
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46118 ]
      // 08b: lxor
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46119 ]
      // 08f: land
      // 090: lstore 20
      // 092: dup2
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46120 ]
      // 096: lxor
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46121 ]
      // 09a: land
      // 09b: lstore 22
      // 09d: dup2
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46122 ]
      // 0a1: lxor
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46123 ]
      // 0a5: land
      // 0a6: lstore 24
      // 0a8: dup2
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46124 ]
      // 0ac: lxor
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46125 ]
      // 0b0: land
      // 0b1: lstore 26
      // 0b3: dup2
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46126 ]
      // 0b7: lxor
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46127 ]
      // 0bb: land
      // 0bc: lstore 28
      // 0be: dup2
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46128 ]
      // 0c2: lxor
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46129 ]
      // 0c6: land
      // 0c7: lstore 30
      // 0c9: dup2
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46130 ]
      // 0cd: lxor
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46131 ]
      // 0d1: land
      // 0d2: lstore 32
      // 0d4: dup2
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46132 ]
      // 0d8: lxor
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46133 ]
      // 0dc: land
      // 0dd: dup2
      // 0de: bipush 48
      // 0e0: lushr
      // 0e1: l2i
      // 0e2: istore 34
      // 0e4: dup2
      // 0e5: bipush 16
      // 0e7: lshl
      // 0e8: bipush 16
      // 0ea: lushr
      // 0eb: lstore 35
      // 0ed: pop2
      // 0ee: dup2
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46134 ]
      // 0f2: lxor
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46135 ]
      // 0f6: land
      // 0f7: lstore 37
      // 0f9: dup2
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46136 ]
      // 0fd: lxor
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46137 ]
      // 101: land
      // 102: lstore 39
      // 104: dup2
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46138 ]
      // 108: lxor
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46139 ]
      // 10c: land
      // 10d: lstore 41
      // 10f: dup2
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46140 ]
      // 113: lxor
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46141 ]
      // 117: land
      // 118: lstore 43
      // 11a: dup2
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46142 ]
      // 11e: lxor
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46143 ]
      // 122: land
      // 123: lstore 45
      // 125: dup2
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46144 ]
      // 129: lxor
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46145 ]
      // 12d: land
      // 12e: lstore 47
      // 130: dup2
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46146 ]
      // 134: lxor
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46147 ]
      // 138: land
      // 139: lstore 49
      // 13b: pop2
      // 13c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 13f: astore 51
      // 141: aload 0
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46148 ]
      // 145: lload 2
      // 146: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: lload 37
      // 14d: bipush 1
      // 14e: anewarray 147
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 157: bipush 0
      // 158: swap
      // 159: aastore
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46149 ]
      // 15d: lload 2
      // 15e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ifeq 170
      // 166: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 863 ]
      // 169: goto 173
      // 16c: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16f: athrow
      // 170: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 864 ]
      // 173: fstore 52
      // 175: aload 0
      // 176: aload 0
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46150 ]
      // 17a: lload 2
      // 17b: invokedynamic f (Ljava/lang/Object;JJ)F bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: f2d
      // 181: fload 52
      // 183: f2d
      // 184: lload 39
      // 186: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2619 ]
      // 189: bipush 4
      // 18a: anewarray 147
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 193: bipush 3
      // 194: swap
      // 195: aastore
      // 196: dup_x2
      // 197: dup_x2
      // 198: pop
      // 199: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19c: bipush 2
      // 19d: swap
      // 19e: aastore
      // 19f: dup_x2
      // 1a0: dup_x2
      // 1a1: pop
      // 1a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a5: bipush 1
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x2
      // 1a9: dup_x2
      // 1aa: pop
      // 1ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ae: bipush 0
      // 1af: swap
      // 1b0: aastore
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46151 ]
      // 1b4: lload 2
      // 1b5: invokedynamic W (Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: d2f
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46152 ]
      // 1be: lload 2
      // 1bf: invokedynamic ç (Ljava/lang/Object;FJJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: aload 0
      // 1c5: lload 28
      // 1c7: bipush 1
      // 1c8: anewarray 147
      // 1cb: dup_x2
      // 1cc: dup_x2
      // 1cd: pop
      // 1ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d1: bipush 0
      // 1d2: swap
      // 1d3: aastore
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46153 ]
      // 1d7: lload 2
      // 1d8: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: aload 0
      // 1de: lload 43
      // 1e0: bipush 1
      // 1e1: anewarray 147
      // 1e4: dup_x2
      // 1e5: dup_x2
      // 1e6: pop
      // 1e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ea: bipush 0
      // 1eb: swap
      // 1ec: aastore
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46154 ]
      // 1f0: lload 2
      // 1f1: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: iadd
      // 1f7: aload 0
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46155 ]
      // 1fb: lload 2
      // 1fc: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: iadd
      // 202: istore 53
      // 204: aload 4
      // 206: lload 12
      // 208: bipush 1
      // 209: anewarray 147
      // 20c: dup_x2
      // 20d: dup_x2
      // 20e: pop
      // 20f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 212: bipush 0
      // 213: swap
      // 214: aastore
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46156 ]
      // 218: lload 2
      // 219: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: d2f
      // 21f: fstore 54
      // 221: aload 0
      // 222: aload 51
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46157 ]
      // 227: lload 2
      // 228: lcmp
      // 229: iflt 27e
      // 22c: ifnull 26f
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46158 ]
      // 232: lload 2
      // 233: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: lload 37
      // 23a: bipush 1
      // 23b: anewarray 147
      // 23e: dup_x2
      // 23f: dup_x2
      // 240: pop
      // 241: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 244: bipush 0
      // 245: swap
      // 246: aastore
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46159 ]
      // 24a: lload 2
      // 24b: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ifeq 26e
      // 253: goto 25a
      // 256: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 259: athrow
      // 25a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5427 ]
      // 25d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46160 ]
      // 260: lload 2
      // 261: lxor
      // 262: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/8Q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: goto 287
      // 26a: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26d: athrow
      // 26e: aload 0
      // 26f: lload 45
      // 271: bipush 1
      // 272: anewarray 147
      // 275: dup_x2
      // 276: dup_x2
      // 277: pop
      // 278: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27b: bipush 0
      // 27c: swap
      // 27d: aastore
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46161 ]
      // 281: lload 2
      // 282: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: astore 55
      // 289: aload 0
      // 28a: aload 4
      // 28c: lload 30
      // 28e: aload 55
      // 290: bipush 3
      // 291: anewarray 147
      // 294: dup_x1
      // 295: swap
      // 296: bipush 2
      // 297: swap
      // 298: aastore
      // 299: dup_x2
      // 29a: dup_x2
      // 29b: pop
      // 29c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29f: bipush 1
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x1
      // 2a3: swap
      // 2a4: bipush 0
      // 2a5: swap
      // 2a6: aastore
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46162 ]
      // 2aa: lload 2
      // 2ab: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: fstore 56
      // 2b2: fload 54
      // 2b4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 865 ]
      // 2b7: fadd
      // 2b8: fstore 57
      // 2ba: aload 0
      // 2bb: lload 24
      // 2bd: bipush 1
      // 2be: anewarray 147
      // 2c1: dup_x2
      // 2c2: dup_x2
      // 2c3: pop
      // 2c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c7: bipush 0
      // 2c8: swap
      // 2c9: aastore
      // 2ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46163 ]
      // 2cd: lload 2
      // 2ce: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aload 0
      // 2d4: lload 32
      // 2d6: bipush 1
      // 2d7: anewarray 147
      // 2da: dup_x2
      // 2db: dup_x2
      // 2dc: pop
      // 2dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e0: bipush 0
      // 2e1: swap
      // 2e2: aastore
      // 2e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46164 ]
      // 2e6: lload 2
      // 2e7: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: iadd
      // 2ed: i2f
      // 2ee: fload 56
      // 2f0: fsub
      // 2f1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 866 ]
      // 2f4: fsub
      // 2f5: fstore 58
      // 2f7: iload 53
      // 2f9: i2f
      // 2fa: aload 0
      // 2fb: lload 47
      // 2fd: bipush 1
      // 2fe: anewarray 147
      // 301: dup_x2
      // 302: dup_x2
      // 303: pop
      // 304: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 307: bipush 0
      // 308: swap
      // 309: aastore
      // 30a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46165 ]
      // 30d: lload 2
      // 30e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: i2f
      // 314: fload 57
      // 316: fsub
      // 317: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 867 ]
      // 31a: fdiv
      // 31b: fadd
      // 31c: fstore 59
      // 31e: fload 58
      // 320: aload 0
      // 321: lload 24
      // 323: bipush 1
      // 324: anewarray 147
      // 327: dup_x2
      // 328: dup_x2
      // 329: pop
      // 32a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32d: bipush 0
      // 32e: swap
      // 32f: aastore
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46166 ]
      // 333: lload 2
      // 334: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: i2f
      // 33a: fsub
      // 33b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 868 ]
      // 33e: fsub
      // 33f: fstore 60
      // 341: aload 4
      // 343: aload 0
      // 344: lload 20
      // 346: bipush 1
      // 347: anewarray 147
      // 34a: dup_x2
      // 34b: dup_x2
      // 34c: pop
      // 34d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 350: bipush 0
      // 351: swap
      // 352: aastore
      // 353: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46167 ]
      // 356: lload 2
      // 357: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35c: lload 26
      // 35e: dup2_x1
      // 35f: pop2
      // 360: fload 60
      // 362: f2d
      // 363: bipush 3
      // 364: anewarray 147
      // 367: dup_x2
      // 368: dup_x2
      // 369: pop
      // 36a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 36d: bipush 2
      // 36e: swap
      // 36f: aastore
      // 370: dup_x1
      // 371: swap
      // 372: bipush 1
      // 373: swap
      // 374: aastore
      // 375: dup_x2
      // 376: dup_x2
      // 377: pop
      // 378: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37b: bipush 0
      // 37c: swap
      // 37d: aastore
      // 37e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46168 ]
      // 381: lload 2
      // 382: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: astore 61
      // 389: aload 4
      // 38b: aload 61
      // 38d: aload 0
      // 38e: lload 24
      // 390: bipush 1
      // 391: anewarray 147
      // 394: dup_x2
      // 395: dup_x2
      // 396: pop
      // 397: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39a: bipush 0
      // 39b: swap
      // 39c: aastore
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46169 ]
      // 3a0: lload 2
      // 3a1: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5428 ]
      // 3a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46170 ]
      // 3ac: lload 2
      // 3ad: lxor
      // 3ae: invokedynamic s (IJ)I bsm=dev/krypton/8Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: iadd
      // 3b4: i2d
      // 3b5: aload 4
      // 3b7: iload 53
      // 3b9: i2d
      // 3ba: aload 0
      // 3bb: lload 47
      // 3bd: bipush 1
      // 3be: anewarray 147
      // 3c1: dup_x2
      // 3c2: dup_x2
      // 3c3: pop
      // 3c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c7: bipush 0
      // 3c8: swap
      // 3c9: aastore
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46171 ]
      // 3cd: lload 2
      // 3ce: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: i2d
      // 3d4: lload 7
      // 3d6: dup2_x2
      // 3d7: pop2
      // 3d8: bipush 3
      // 3d9: anewarray 147
      // 3dc: dup_x2
      // 3dd: dup_x2
      // 3de: pop
      // 3df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e2: bipush 2
      // 3e3: swap
      // 3e4: aastore
      // 3e5: dup_x2
      // 3e6: dup_x2
      // 3e7: pop
      // 3e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3eb: bipush 1
      // 3ec: swap
      // 3ed: aastore
      // 3ee: dup_x2
      // 3ef: dup_x2
      // 3f0: pop
      // 3f1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f4: bipush 0
      // 3f5: swap
      // 3f6: aastore
      // 3f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46172 ]
      // 3fa: lload 2
      // 3fb: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: lload 14
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46173 ]
      // 405: lload 2
      // 406: invokedynamic Ü (JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: bipush 5
      // 40c: anewarray 147
      // 40f: dup_x1
      // 410: swap
      // 411: bipush 4
      // 412: swap
      // 413: aastore
      // 414: dup_x2
      // 415: dup_x2
      // 416: pop
      // 417: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41a: bipush 3
      // 41b: swap
      // 41c: aastore
      // 41d: dup_x2
      // 41e: dup_x2
      // 41f: pop
      // 420: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 423: bipush 2
      // 424: swap
      // 425: aastore
      // 426: dup_x2
      // 427: dup_x2
      // 428: pop
      // 429: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 42c: bipush 1
      // 42d: swap
      // 42e: aastore
      // 42f: dup_x1
      // 430: swap
      // 431: bipush 0
      // 432: swap
      // 433: aastore
      // 434: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46174 ]
      // 437: lload 2
      // 438: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: pop2
      // 43e: aload 0
      // 43f: iload 5
      // 441: i2d
      // 442: iload 6
      // 444: i2d
      // 445: fload 58
      // 447: fload 59
      // 449: lload 16
      // 44b: fload 56
      // 44d: fload 57
      // 44f: bipush 7
      // 451: anewarray 147
      // 454: dup_x1
      // 455: swap
      // 456: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 459: bipush 6
      // 45b: swap
      // 45c: aastore
      // 45d: dup_x1
      // 45e: swap
      // 45f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 462: bipush 5
      // 463: swap
      // 464: aastore
      // 465: dup_x2
      // 466: dup_x2
      // 467: pop
      // 468: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46b: bipush 4
      // 46c: swap
      // 46d: aastore
      // 46e: dup_x1
      // 46f: swap
      // 470: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 473: bipush 3
      // 474: swap
      // 475: aastore
      // 476: dup_x1
      // 477: swap
      // 478: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 47b: bipush 2
      // 47c: swap
      // 47d: aastore
      // 47e: dup_x2
      // 47f: dup_x2
      // 480: pop
      // 481: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 484: bipush 1
      // 485: swap
      // 486: aastore
      // 487: dup_x2
      // 488: dup_x2
      // 489: pop
      // 48a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48d: bipush 0
      // 48e: swap
      // 48f: aastore
      // 490: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46175 ]
      // 493: lload 2
      // 494: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: istore 62
      // 49b: aload 0
      // 49c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46176 ]
      // 49f: lload 2
      // 4a0: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: lload 37
      // 4a7: bipush 1
      // 4a8: anewarray 147
      // 4ab: dup_x2
      // 4ac: dup_x2
      // 4ad: pop
      // 4ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b1: bipush 0
      // 4b2: swap
      // 4b3: aastore
      // 4b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46177 ]
      // 4b7: lload 2
      // 4b8: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: istore 63
      // 4bf: iload 63
      // 4c1: lload 2
      // 4c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46178 ]
      // 4c5: lcmp
      // 4c6: ifgt 4ea
      // 4c9: aload 51
      // 4cb: ifnull 4ea
      // 4ce: ifeq 4e8
      // 4d1: goto 4d8
      // 4d4: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d7: athrow
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46179 ]
      // 4db: lload 2
      // 4dc: invokedynamic Ü (JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e1: goto 506
      // 4e4: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e7: athrow
      // 4e8: iload 62
      // 4ea: ifeq 4fd
      // 4ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46180 ]
      // 4f0: lload 2
      // 4f1: invokedynamic Ü (JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: goto 506
      // 4f9: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4fc: athrow
      // 4fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46181 ]
      // 500: lload 2
      // 501: invokedynamic Ü (JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: astore 64
      // 508: aload 4
      // 50a: aload 51
      // 50c: lload 2
      // 50d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46182 ]
      // 510: lcmp
      // 511: ifgt 76d
      // 514: ifnull 744
      // 517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46183 ]
      // 51a: lload 2
      // 51b: invokedynamic Ü (JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: fload 58
      // 522: f2d
      // 523: fload 59
      // 525: f2d
      // 526: fload 58
      // 528: fload 56
      // 52a: fadd
      // 52b: f2d
      // 52c: fload 59
      // 52e: fload 57
      // 530: fadd
      // 531: f2d
      // 532: lload 41
      // 534: dup2_x2
      // 535: pop2
      // 536: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2620 ]
      // 539: bipush 7
      // 53b: anewarray 147
      // 53e: dup_x2
      // 53f: dup_x2
      // 540: pop
      // 541: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 544: bipush 6
      // 546: swap
      // 547: aastore
      // 548: dup_x2
      // 549: dup_x2
      // 54a: pop
      // 54b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54e: bipush 5
      // 54f: swap
      // 550: aastore
      // 551: dup_x2
      // 552: dup_x2
      // 553: pop
      // 554: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 557: bipush 4
      // 558: swap
      // 559: aastore
      // 55a: dup_x2
      // 55b: dup_x2
      // 55c: pop
      // 55d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 560: bipush 3
      // 561: swap
      // 562: aastore
      // 563: dup_x2
      // 564: dup_x2
      // 565: pop
      // 566: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 569: bipush 2
      // 56a: swap
      // 56b: aastore
      // 56c: dup_x2
      // 56d: dup_x2
      // 56e: pop
      // 56f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 572: bipush 1
      // 573: swap
      // 574: aastore
      // 575: dup_x1
      // 576: swap
      // 577: bipush 0
      // 578: swap
      // 579: aastore
      // 57a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46184 ]
      // 57d: lload 2
      // 57e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 583: aload 4
      // 585: aload 64
      // 587: fload 58
      // 589: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 869 ]
      // 58c: fadd
      // 58d: f2d
      // 58e: fload 59
      // 590: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 870 ]
      // 593: fadd
      // 594: f2d
      // 595: fload 58
      // 597: fload 56
      // 599: fadd
      // 59a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 871 ]
      // 59d: fsub
      // 59e: f2d
      // 59f: fload 59
      // 5a1: fload 57
      // 5a3: fadd
      // 5a4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 872 ]
      // 5a7: fsub
      // 5a8: f2d
      // 5a9: lload 41
      // 5ab: dup2_x2
      // 5ac: pop2
      // 5ad: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2621 ]
      // 5b0: bipush 7
      // 5b2: anewarray 147
      // 5b5: dup_x2
      // 5b6: dup_x2
      // 5b7: pop
      // 5b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5bb: bipush 6
      // 5bd: swap
      // 5be: aastore
      // 5bf: dup_x2
      // 5c0: dup_x2
      // 5c1: pop
      // 5c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5c5: bipush 5
      // 5c6: swap
      // 5c7: aastore
      // 5c8: dup_x2
      // 5c9: dup_x2
      // 5ca: pop
      // 5cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ce: bipush 4
      // 5cf: swap
      // 5d0: aastore
      // 5d1: dup_x2
      // 5d2: dup_x2
      // 5d3: pop
      // 5d4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d7: bipush 3
      // 5d8: swap
      // 5d9: aastore
      // 5da: dup_x2
      // 5db: dup_x2
      // 5dc: pop
      // 5dd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5e0: bipush 2
      // 5e1: swap
      // 5e2: aastore
      // 5e3: dup_x2
      // 5e4: dup_x2
      // 5e5: pop
      // 5e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5e9: bipush 1
      // 5ea: swap
      // 5eb: aastore
      // 5ec: dup_x1
      // 5ed: swap
      // 5ee: bipush 0
      // 5ef: swap
      // 5f0: aastore
      // 5f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46185 ]
      // 5f4: lload 2
      // 5f5: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fa: aload 0
      // 5fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46186 ]
      // 5fe: lload 2
      // 5ff: invokedynamic f (Ljava/lang/Object;JJ)F bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 604: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 873 ]
      // 607: fcmpl
      // 608: ifle 742
      // 60b: goto 612
      // 60e: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 611: athrow
      // 612: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46187 ]
      // 615: lload 2
      // 616: invokedynamic W (JJ)J bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: l2d
      // 61c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2622 ]
      // 61f: ddiv
      // 620: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46188 ]
      // 623: lload 2
      // 624: invokedynamic W (DJJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 629: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46189 ]
      // 62c: lload 2
      // 62d: invokedynamic W (DJJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 632: d2f
      // 633: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 874 ]
      // 636: fmul
      // 637: aload 0
      // 638: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46190 ]
      // 63b: lload 2
      // 63c: invokedynamic f (Ljava/lang/Object;JJ)F bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 641: fmul
      // 642: fstore 65
      // 644: new dev/krypton/2l
      // 647: dup
      // 648: aload 0
      // 649: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46191 ]
      // 64c: lload 2
      // 64d: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 652: iload 34
      // 654: i2s
      // 655: lload 35
      // 657: bipush 2
      // 658: anewarray 147
      // 65b: dup_x2
      // 65c: dup_x2
      // 65d: pop
      // 65e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 661: bipush 1
      // 662: swap
      // 663: aastore
      // 664: dup_x1
      // 665: swap
      // 666: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 669: bipush 0
      // 66a: swap
      // 66b: aastore
      // 66c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46192 ]
      // 66f: lload 2
      // 670: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 675: aload 0
      // 676: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46193 ]
      // 679: lload 2
      // 67a: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67f: iload 9
      // 681: i2b
      // 682: iload 10
      // 684: iload 11
      // 686: bipush 3
      // 687: anewarray 147
      // 68a: dup_x1
      // 68b: swap
      // 68c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 68f: bipush 2
      // 690: swap
      // 691: aastore
      // 692: dup_x1
      // 693: swap
      // 694: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 697: bipush 1
      // 698: swap
      // 699: aastore
      // 69a: dup_x1
      // 69b: swap
      // 69c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 69f: bipush 0
      // 6a0: swap
      // 6a1: aastore
      // 6a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46194 ]
      // 6a5: lload 2
      // 6a6: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: aload 0
      // 6ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46195 ]
      // 6af: lload 2
      // 6b0: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b5: lload 22
      // 6b7: bipush 1
      // 6b8: anewarray 147
      // 6bb: dup_x2
      // 6bc: dup_x2
      // 6bd: pop
      // 6be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c1: bipush 0
      // 6c2: swap
      // 6c3: aastore
      // 6c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46196 ]
      // 6c7: lload 2
      // 6c8: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 875 ]
      // 6d0: fload 65
      // 6d2: fmul
      // 6d3: f2i
      // 6d4: lload 49
      // 6d6: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 6d9: astore 66
      // 6db: aload 4
      // 6dd: aload 66
      // 6df: fload 58
      // 6e1: f2d
      // 6e2: fload 59
      // 6e4: f2d
      // 6e5: fload 58
      // 6e7: fload 56
      // 6e9: fadd
      // 6ea: f2d
      // 6eb: fload 59
      // 6ed: fload 57
      // 6ef: fadd
      // 6f0: f2d
      // 6f1: lload 41
      // 6f3: dup2_x2
      // 6f4: pop2
      // 6f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2623 ]
      // 6f8: bipush 7
      // 6fa: anewarray 147
      // 6fd: dup_x2
      // 6fe: dup_x2
      // 6ff: pop
      // 700: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 703: bipush 6
      // 705: swap
      // 706: aastore
      // 707: dup_x2
      // 708: dup_x2
      // 709: pop
      // 70a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 70d: bipush 5
      // 70e: swap
      // 70f: aastore
      // 710: dup_x2
      // 711: dup_x2
      // 712: pop
      // 713: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 716: bipush 4
      // 717: swap
      // 718: aastore
      // 719: dup_x2
      // 71a: dup_x2
      // 71b: pop
      // 71c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 71f: bipush 3
      // 720: swap
      // 721: aastore
      // 722: dup_x2
      // 723: dup_x2
      // 724: pop
      // 725: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 728: bipush 2
      // 729: swap
      // 72a: aastore
      // 72b: dup_x2
      // 72c: dup_x2
      // 72d: pop
      // 72e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 731: bipush 1
      // 732: swap
      // 733: aastore
      // 734: dup_x1
      // 735: swap
      // 736: bipush 0
      // 737: swap
      // 738: aastore
      // 739: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46197 ]
      // 73c: lload 2
      // 73d: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 742: aload 4
      // 744: fload 59
      // 746: f2d
      // 747: fload 57
      // 749: f2d
      // 74a: lload 7
      // 74c: dup2_x2
      // 74d: pop2
      // 74e: bipush 3
      // 74f: anewarray 147
      // 752: dup_x2
      // 753: dup_x2
      // 754: pop
      // 755: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 758: bipush 2
      // 759: swap
      // 75a: aastore
      // 75b: dup_x2
      // 75c: dup_x2
      // 75d: pop
      // 75e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 761: bipush 1
      // 762: swap
      // 763: aastore
      // 764: dup_x2
      // 765: dup_x2
      // 766: pop
      // 767: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 76a: bipush 0
      // 76b: swap
      // 76c: aastore
      // 76d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46198 ]
      // 770: lload 2
      // 771: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 776: dstore 65
      // 778: aload 4
      // 77a: lload 26
      // 77c: aload 55
      // 77e: fload 56
      // 780: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 876 ]
      // 783: fsub
      // 784: f2d
      // 785: bipush 3
      // 786: anewarray 147
      // 789: dup_x2
      // 78a: dup_x2
      // 78b: pop
      // 78c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 78f: bipush 2
      // 790: swap
      // 791: aastore
      // 792: dup_x1
      // 793: swap
      // 794: bipush 1
      // 795: swap
      // 796: aastore
      // 797: dup_x2
      // 798: dup_x2
      // 799: pop
      // 79a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 79d: bipush 0
      // 79e: swap
      // 79f: aastore
      // 7a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46199 ]
      // 7a3: lload 2
      // 7a4: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a9: astore 67
      // 7ab: fload 58
      // 7ad: f2d
      // 7ae: fload 56
      // 7b0: f2d
      // 7b1: aload 4
      // 7b3: lload 18
      // 7b5: aload 67
      // 7b7: bipush 2
      // 7b8: anewarray 147
      // 7bb: dup_x1
      // 7bc: swap
      // 7bd: bipush 1
      // 7be: swap
      // 7bf: aastore
      // 7c0: dup_x2
      // 7c1: dup_x2
      // 7c2: pop
      // 7c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c6: bipush 0
      // 7c7: swap
      // 7c8: aastore
      // 7c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46200 ]
      // 7cc: lload 2
      // 7cd: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d2: dsub
      // 7d3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2624 ]
      // 7d6: ddiv
      // 7d7: dadd
      // 7d8: dstore 68
      // 7da: aload 4
      // 7dc: aload 67
      // 7de: dload 68
      // 7e0: dload 65
      // 7e2: iload 63
      // 7e4: ifeq 7f7
      // 7e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46201 ]
      // 7ea: lload 2
      // 7eb: invokedynamic Ü (JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f0: goto 801
      // 7f3: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f6: athrow
      // 7f7: aload 0
      // 7f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46202 ]
      // 7fb: lload 2
      // 7fc: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 801: lload 14
      // 803: dup2_x1
      // 804: pop2
      // 805: bipush 5
      // 806: anewarray 147
      // 809: dup_x1
      // 80a: swap
      // 80b: bipush 4
      // 80c: swap
      // 80d: aastore
      // 80e: dup_x2
      // 80f: dup_x2
      // 810: pop
      // 811: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 814: bipush 3
      // 815: swap
      // 816: aastore
      // 817: dup_x2
      // 818: dup_x2
      // 819: pop
      // 81a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 81d: bipush 2
      // 81e: swap
      // 81f: aastore
      // 820: dup_x2
      // 821: dup_x2
      // 822: pop
      // 823: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 826: bipush 1
      // 827: swap
      // 828: aastore
      // 829: dup_x1
      // 82a: swap
      // 82b: bipush 0
      // 82c: swap
      // 82d: aastore
      // 82e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46203 ]
      // 831: lload 2
      // 832: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 837: pop2
      // 838: return
   }

   private float _/* $VF was: 5*/(Object[] var1) {
      3h var5 = (3h)var1[0];
      long var3 = (Long)var1[1];
      String var2 = (String)var1[2];
      var3 = a ^ var3;
      long var6 = (var3 ^ (long)Constants.cl<"c",46204>()) & (long)Constants.cl<"c",46205>();
      long var8 = (var3 ^ (long)Constants.cl<"c",46206>()) & (long)Constants.cl<"c",46207>();
      return e<"W">(
         e<"µ">(this, new Object[]{var6}, (long)Constants.cl<"c",46208>(), var3) * (float)Constants.cf<"c",877>(),
         e<"W">(
            (float)e<"W">(e<"µ">(var5, new Object[]{var8, var2}, (long)Constants.cl<"c",46209>(), var3), (long)Constants.cl<"c",46210>(), var3)
               + (float)Constants.cf<"c",878>(),
            (float)Constants.cf<"c",879>(),
            (long)Constants.cl<"c",46211>(),
            var3
         ),
         (long)Constants.cl<"c",46212>(),
         var3
      );
   }

   private boolean _/* $VF was: 4*/(Object[] param1) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 8
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Float
      // 12: invokevirtual java/lang/Float.floatValue ()F
      // 15: fstore 4
      // 17: dup
      // 18: bipush 6
      // 1a: aaload
      // 1b: checkcast java/lang/Float
      // 1e: invokevirtual java/lang/Float.floatValue ()F
      // 21: fstore 3
      // 22: dup
      // 23: bipush 4
      // 24: aaload
      // 25: checkcast java/lang/Long
      // 28: invokevirtual java/lang/Long.longValue ()J
      // 2b: lstore 10
      // 2d: dup
      // 2e: bipush 5
      // 2f: aaload
      // 30: checkcast java/lang/Float
      // 33: invokevirtual java/lang/Float.floatValue ()F
      // 36: fstore 2
      // 37: dup
      // 38: bipush 0
      // 39: aaload
      // 3a: checkcast java/lang/Double
      // 3d: invokevirtual java/lang/Double.doubleValue ()D
      // 40: dstore 6
      // 42: dup
      // 43: bipush 2
      // 44: aaload
      // 45: checkcast java/lang/Float
      // 48: invokevirtual java/lang/Float.floatValue ()F
      // 4b: fstore 5
      // 4d: pop
      // 4e: getstatic dev/krypton/8Q.a J
      // 51: lload 10
      // 53: lxor
      // 54: lstore 10
      // 56: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 59: astore 12
      // 5b: dload 6
      // 5d: aload 12
      // 5f: ifnull 79
      // 62: fload 5
      // 64: f2d
      // 65: dcmpl
      // 66: iflt d5
      // 69: goto 70
      // 6c: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f: athrow
      // 70: dload 6
      // 72: goto 79
      // 75: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78: athrow
      // 79: aload 12
      // 7b: ifnull 97
      // 7e: fload 5
      // 80: fload 2
      // 81: fadd
      // 82: f2d
      // 83: dcmpg
      // 84: ifgt d5
      // 87: goto 8e
      // 8a: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d: athrow
      // 8e: dload 8
      // 90: goto 97
      // 93: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 96: athrow
      // 97: fload 4
      // 99: f2d
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46213 ]
      // 9d: lload 10
      // 9f: lcmp
      // a0: ifle c1
      // a3: aload 12
      // a5: ifnull c1
      // a8: dcmpl
      // a9: iflt d5
      // ac: goto b3
      // af: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b2: athrow
      // b3: dload 8
      // b5: fload 4
      // b7: fload 3
      // b8: fadd
      // b9: f2d
      // ba: goto c1
      // bd: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c0: athrow
      // c1: dcmpg
      // c2: aload 12
      // c4: ifnull d2
      // c7: ifgt d5
      // ca: goto d1
      // cd: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d0: athrow
      // d1: bipush 1
      // d2: goto d6
      // d5: bipush 0
      // d6: ireturn
   }

   public boolean _/* $VF was: 2*/(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic dev/krypton/8Q.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: lload 3
      // 1d: dup2
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46214 ]
      // 21: lxor
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46215 ]
      // 25: land
      // 26: lstore 5
      // 28: dup2
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46216 ]
      // 2c: lxor
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46217 ]
      // 30: land
      // 31: lstore 7
      // 33: dup2
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46218 ]
      // 37: lxor
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46219 ]
      // 3b: land
      // 3c: lstore 9
      // 3e: pop2
      // 3f: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 42: astore 11
      // 44: aload 0
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46220 ]
      // 48: lload 3
      // 49: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: aload 11
      // 50: ifnull b8
      // 53: lload 7
      // 55: bipush 1
      // 56: anewarray 147
      // 59: dup_x2
      // 5a: dup_x2
      // 5b: pop
      // 5c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f: bipush 0
      // 60: swap
      // 61: aastore
      // 62: lload 3
      // 63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46221 ]
      // 66: lcmp
      // 67: ifgt a5
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46222 ]
      // 6d: lload 3
      // 6e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ifne 83
      // 76: goto 7d
      // 79: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: bipush 0
      // 7e: ireturn
      // 7f: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 82: athrow
      // 83: aload 0
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46223 ]
      // 87: lload 3
      // 88: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: iload 2
      // 8e: lload 5
      // 90: bipush 2
      // 91: anewarray 147
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 1
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a2: bipush 0
      // a3: swap
      // a4: aastore
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46224 ]
      // a8: lload 3
      // a9: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: aload 0
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46225 ]
      // b2: lload 3
      // b3: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: lload 9
      // ba: bipush 0
      // bb: bipush 2
      // bc: anewarray 147
      // bf: dup_x1
      // c0: swap
      // c1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // c4: bipush 1
      // c5: swap
      // c6: aastore
      // c7: dup_x2
      // c8: dup_x2
      // c9: pop
      // ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cd: bipush 0
      // ce: swap
      // cf: aastore
      // d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46226 ]
      // d3: lload 3
      // d4: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: bipush 1
      // da: ireturn
   }

   public boolean _/* $VF was: 5*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_11908
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/8Q.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46227 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46228 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46229 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46230 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46231 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46232 ]
      // 038: land
      // 039: lstore 9
      // 03b: pop2
      // 03c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 03f: astore 11
      // 041: aload 0
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46233 ]
      // 045: lload 3
      // 046: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: lload 7
      // 04d: bipush 1
      // 04e: anewarray 147
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 0
      // 058: swap
      // 059: aastore
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46234 ]
      // 05d: lload 3
      // 05e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 11
      // 065: ifnull 096
      // 068: ifne 078
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: bipush 0
      // 073: ireturn
      // 074: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: aload 2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46235 ]
      // 07c: lload 3
      // 07d: lcmp
      // 07e: ifle 0e5
      // 081: aload 11
      // 083: ifnull 0e5
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46236 ]
      // 089: lload 3
      // 08a: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: goto 096
      // 092: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5429 ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46237 ]
      // 09c: lload 3
      // 09d: lxor
      // 09e: invokedynamic s (IJ)I bsm=dev/krypton/8Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: if_icmpne 0dd
      // 0a6: aload 0
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46238 ]
      // 0aa: lload 3
      // 0ab: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: lload 9
      // 0b2: bipush 0
      // 0b3: bipush 2
      // 0b4: anewarray 147
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0bc: bipush 1
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 0
      // 0c6: swap
      // 0c7: aastore
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46239 ]
      // 0cb: lload 3
      // 0cc: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 11
      // 0d3: ifnonnull 1c6
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc: athrow
      // 0dd: aload 2
      // 0de: goto 0e5
      // 0e1: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e4: athrow
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46240 ]
      // 0e8: lload 3
      // 0e9: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5430 ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46241 ]
      // 0f4: lload 3
      // 0f5: lxor
      // 0f6: invokedynamic s (IJ)I bsm=dev/krypton/8Q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: if_icmpne 160
      // 0fe: aload 0
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46242 ]
      // 102: lload 3
      // 103: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: bipush -1
      // 109: lload 5
      // 10b: bipush 2
      // 10c: anewarray 147
      // 10f: dup_x2
      // 110: dup_x2
      // 111: pop
      // 112: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 115: bipush 1
      // 116: swap
      // 117: aastore
      // 118: dup_x1
      // 119: swap
      // 11a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11d: bipush 0
      // 11e: swap
      // 11f: aastore
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46243 ]
      // 123: lload 3
      // 124: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: aload 11
      // 12b: aload 0
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46244 ]
      // 12f: lload 3
      // 130: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: lload 9
      // 137: bipush 0
      // 138: bipush 2
      // 139: anewarray 147
      // 13c: dup_x1
      // 13d: swap
      // 13e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14a: bipush 0
      // 14b: swap
      // 14c: aastore
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46245 ]
      // 150: lload 3
      // 151: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ifnonnull 1c6
      // 159: goto 160
      // 15c: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15f: athrow
      // 160: aload 0
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46246 ]
      // 164: lload 3
      // 165: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 2
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46247 ]
      // 16e: lload 3
      // 16f: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: lload 5
      // 176: bipush 2
      // 177: anewarray 147
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 1
      // 181: swap
      // 182: aastore
      // 183: dup_x1
      // 184: swap
      // 185: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 188: bipush 0
      // 189: swap
      // 18a: aastore
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46248 ]
      // 18e: lload 3
      // 18f: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 0
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46249 ]
      // 198: lload 3
      // 199: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: lload 9
      // 1a0: bipush 0
      // 1a1: bipush 2
      // 1a2: anewarray 147
      // 1a5: dup_x1
      // 1a6: swap
      // 1a7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1aa: bipush 1
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x2
      // 1ae: dup_x2
      // 1af: pop
      // 1b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b3: bipush 0
      // 1b4: swap
      // 1b5: aastore
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46250 ]
      // 1b9: lload 3
      // 1ba: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: goto 1c6
      // 1c2: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c5: athrow
      // 1c6: bipush 1
      // 1c7: ireturn
   }

   @Override
   public void _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_11909
      // 012: astore 4
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: pop
      // 01f: lload 2
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46251 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46252 ]
      // 028: land
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46253 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46254 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46255 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46256 ]
      // 03e: land
      // 03f: lstore 10
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46257 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46258 ]
      // 049: land
      // 04a: lstore 12
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46259 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46260 ]
      // 054: land
      // 055: lstore 14
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46261 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46262 ]
      // 05f: land
      // 060: lstore 16
      // 062: dup2
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46263 ]
      // 066: lxor
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46264 ]
      // 06a: land
      // 06b: lstore 18
      // 06d: dup2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46265 ]
      // 071: lxor
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46266 ]
      // 075: land
      // 076: lstore 20
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46267 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46268 ]
      // 080: land
      // 081: lstore 22
      // 083: dup2
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46269 ]
      // 087: lxor
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46270 ]
      // 08b: land
      // 08c: lstore 24
      // 08e: dup2
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46271 ]
      // 092: lxor
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46272 ]
      // 096: land
      // 097: lstore 26
      // 099: dup2
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46273 ]
      // 09d: lxor
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46274 ]
      // 0a1: land
      // 0a2: lstore 28
      // 0a4: dup2
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46275 ]
      // 0a8: lxor
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46276 ]
      // 0ac: land
      // 0ad: lstore 30
      // 0af: dup2
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46277 ]
      // 0b3: lxor
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46278 ]
      // 0b7: land
      // 0b8: lstore 32
      // 0ba: pop2
      // 0bb: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0be: astore 34
      // 0c0: aload 0
      // 0c1: aload 34
      // 0c3: ifnull 125
      // 0c6: aload 4
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46279 ]
      // 0cb: lload 2
      // 0cc: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: lload 32
      // 0d3: bipush 2
      // 0d4: anewarray 147
      // 0d7: dup_x2
      // 0d8: dup_x2
      // 0d9: pop
      // 0da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46280 ]
      // 0eb: lload 2
      // 0ec: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifeq 124
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: lload 22
      // 0fe: aload 4
      // 100: iload 5
      // 102: bipush 3
      // 103: anewarray 147
      // 106: dup_x1
      // 107: swap
      // 108: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 10b: bipush 2
      // 10c: swap
      // 10d: aastore
      // 10e: dup_x1
      // 10f: swap
      // 110: bipush 1
      // 111: swap
      // 112: aastore
      // 113: dup_x2
      // 114: dup_x2
      // 115: pop
      // 116: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 11f: return
      // 120: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 123: athrow
      // 124: aload 0
      // 125: lload 14
      // 127: bipush 1
      // 128: anewarray 147
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 131: bipush 0
      // 132: swap
      // 133: aastore
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46281 ]
      // 137: lload 2
      // 138: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: aload 0
      // 13e: lload 24
      // 140: bipush 1
      // 141: anewarray 147
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14a: bipush 0
      // 14b: swap
      // 14c: aastore
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46282 ]
      // 150: lload 2
      // 151: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: iadd
      // 157: aload 0
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46283 ]
      // 15b: lload 2
      // 15c: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iadd
      // 162: istore 35
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46284 ]
      // 167: lload 2
      // 168: invokedynamic Ü (JJ)Ldev/krypton/3h; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: lload 6
      // 16f: bipush 1
      // 170: anewarray 147
      // 173: dup_x2
      // 174: dup_x2
      // 175: pop
      // 176: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 179: bipush 0
      // 17a: swap
      // 17b: aastore
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46285 ]
      // 17f: lload 2
      // 180: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: d2f
      // 186: fstore 36
      // 188: aload 0
      // 189: aload 34
      // 18b: lload 2
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46286 ]
      // 18f: lcmp
      // 190: ifge 1e5
      // 193: ifnull 1d6
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46287 ]
      // 199: lload 2
      // 19a: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: lload 20
      // 1a1: bipush 1
      // 1a2: anewarray 147
      // 1a5: dup_x2
      // 1a6: dup_x2
      // 1a7: pop
      // 1a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ab: bipush 0
      // 1ac: swap
      // 1ad: aastore
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46288 ]
      // 1b1: lload 2
      // 1b2: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ifeq 1d5
      // 1ba: goto 1c1
      // 1bd: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c0: athrow
      // 1c1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5431 ]
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46289 ]
      // 1c7: lload 2
      // 1c8: lxor
      // 1c9: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/8Q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: goto 1ee
      // 1d1: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d4: athrow
      // 1d5: aload 0
      // 1d6: lload 28
      // 1d8: bipush 1
      // 1d9: anewarray 147
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e2: bipush 0
      // 1e3: swap
      // 1e4: aastore
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46290 ]
      // 1e8: lload 2
      // 1e9: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: astore 37
      // 1f0: aload 34
      // 1f2: aload 0
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46291 ]
      // 1f6: lload 2
      // 1f7: invokedynamic Ü (JJ)Ldev/krypton/3h; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: lload 16
      // 1fe: aload 37
      // 200: bipush 3
      // 201: anewarray 147
      // 204: dup_x1
      // 205: swap
      // 206: bipush 2
      // 207: swap
      // 208: aastore
      // 209: dup_x2
      // 20a: dup_x2
      // 20b: pop
      // 20c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20f: bipush 1
      // 210: swap
      // 211: aastore
      // 212: dup_x1
      // 213: swap
      // 214: bipush 0
      // 215: swap
      // 216: aastore
      // 217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46292 ]
      // 21a: lload 2
      // 21b: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: fstore 38
      // 222: fload 36
      // 224: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 880 ]
      // 227: fadd
      // 228: fstore 39
      // 22a: aload 0
      // 22b: lload 12
      // 22d: bipush 1
      // 22e: anewarray 147
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 237: bipush 0
      // 238: swap
      // 239: aastore
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46293 ]
      // 23d: lload 2
      // 23e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: aload 0
      // 244: lload 18
      // 246: bipush 1
      // 247: anewarray 147
      // 24a: dup_x2
      // 24b: dup_x2
      // 24c: pop
      // 24d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 250: bipush 0
      // 251: swap
      // 252: aastore
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46294 ]
      // 256: lload 2
      // 257: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: iadd
      // 25d: i2f
      // 25e: fload 38
      // 260: fsub
      // 261: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 881 ]
      // 264: fsub
      // 265: fstore 40
      // 267: iload 35
      // 269: i2f
      // 26a: aload 0
      // 26b: lload 30
      // 26d: bipush 1
      // 26e: anewarray 147
      // 271: dup_x2
      // 272: dup_x2
      // 273: pop
      // 274: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 277: bipush 0
      // 278: swap
      // 279: aastore
      // 27a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46295 ]
      // 27d: lload 2
      // 27e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: i2f
      // 284: fload 39
      // 286: fsub
      // 287: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 882 ]
      // 28a: fdiv
      // 28b: fadd
      // 28c: fstore 41
      // 28e: ifnull 3d2
      // 291: aload 0
      // 292: aload 4
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46296 ]
      // 297: lload 2
      // 298: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: lload 8
      // 29f: dup2_x2
      // 2a0: pop2
      // 2a1: aload 4
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46297 ]
      // 2a6: lload 2
      // 2a7: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: bipush 3
      // 2ad: anewarray 147
      // 2b0: dup_x2
      // 2b1: dup_x2
      // 2b2: pop
      // 2b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b6: bipush 2
      // 2b7: swap
      // 2b8: aastore
      // 2b9: dup_x2
      // 2ba: dup_x2
      // 2bb: pop
      // 2bc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2bf: bipush 1
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x2
      // 2c3: dup_x2
      // 2c4: pop
      // 2c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c8: bipush 0
      // 2c9: swap
      // 2ca: aastore
      // 2cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46298 ]
      // 2ce: lload 2
      // 2cf: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: ifeq 3ae
      // 2d7: goto 2de
      // 2da: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2dd: athrow
      // 2de: aload 0
      // 2df: aload 34
      // 2e1: lload 2
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46299 ]
      // 2e5: lcmp
      // 2e6: ifge 3cf
      // 2e9: ifnull 3af
      // 2ec: goto 2f3
      // 2ef: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f2: athrow
      // 2f3: aload 4
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46300 ]
      // 2f8: lload 2
      // 2f9: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: aload 4
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46301 ]
      // 303: lload 2
      // 304: invokedynamic µ (Ljava/lang/Object;JJ)D bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: fload 40
      // 30b: fload 41
      // 30d: lload 10
      // 30f: fload 38
      // 311: fload 39
      // 313: bipush 7
      // 315: anewarray 147
      // 318: dup_x1
      // 319: swap
      // 31a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 31d: bipush 6
      // 31f: swap
      // 320: aastore
      // 321: dup_x1
      // 322: swap
      // 323: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 326: bipush 5
      // 327: swap
      // 328: aastore
      // 329: dup_x2
      // 32a: dup_x2
      // 32b: pop
      // 32c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32f: bipush 4
      // 330: swap
      // 331: aastore
      // 332: dup_x1
      // 333: swap
      // 334: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 337: bipush 3
      // 338: swap
      // 339: aastore
      // 33a: dup_x1
      // 33b: swap
      // 33c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 33f: bipush 2
      // 340: swap
      // 341: aastore
      // 342: dup_x2
      // 343: dup_x2
      // 344: pop
      // 345: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 348: bipush 1
      // 349: swap
      // 34a: aastore
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 351: bipush 0
      // 352: swap
      // 353: aastore
      // 354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46302 ]
      // 357: lload 2
      // 358: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: ifeq 3ae
      // 360: goto 367
      // 363: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 366: athrow
      // 367: aload 4
      // 369: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46303 ]
      // 36c: lload 2
      // 36d: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: ifne 3ae
      // 375: goto 37c
      // 378: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37b: athrow
      // 37c: aload 0
      // 37d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46304 ]
      // 380: lload 2
      // 381: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4C; bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: lload 26
      // 388: bipush 1
      // 389: bipush 2
      // 38a: anewarray 147
      // 38d: dup_x1
      // 38e: swap
      // 38f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 392: bipush 1
      // 393: swap
      // 394: aastore
      // 395: dup_x2
      // 396: dup_x2
      // 397: pop
      // 398: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39b: bipush 0
      // 39c: swap
      // 39d: aastore
      // 39e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46305 ]
      // 3a1: lload 2
      // 3a2: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: goto 3ae
      // 3aa: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ad: athrow
      // 3ae: aload 0
      // 3af: lload 22
      // 3b1: aload 4
      // 3b3: iload 5
      // 3b5: bipush 3
      // 3b6: anewarray 147
      // 3b9: dup_x1
      // 3ba: swap
      // 3bb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3be: bipush 2
      // 3bf: swap
      // 3c0: aastore
      // 3c1: dup_x1
      // 3c2: swap
      // 3c3: bipush 1
      // 3c4: swap
      // 3c5: aastore
      // 3c6: dup_x2
      // 3c7: dup_x2
      // 3c8: pop
      // 3c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3cc: bipush 0
      // 3cd: swap
      // 3ce: aastore
      // 3cf: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 3d2: return
   }

   @Override
   public void _L/* $VF was: 6L*/(Object[] param1) {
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
      // 04: checkcast net/minecraft/class_11908
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: lload 2
      // 15: dup2
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46306 ]
      // 19: lxor
      // 1a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46307 ]
      // 1d: land
      // 1e: lstore 5
      // 20: dup2
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46308 ]
      // 24: lxor
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46309 ]
      // 28: land
      // 29: lstore 7
      // 2b: pop2
      // 2c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 2f: astore 9
      // 31: aload 0
      // 32: aload 9
      // 34: ifnull 66
      // 37: aload 4
      // 39: lload 5
      // 3b: bipush 2
      // 3c: anewarray 147
      // 3f: dup_x2
      // 40: dup_x2
      // 41: pop
      // 42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45: bipush 1
      // 46: swap
      // 47: aastore
      // 48: dup_x1
      // 49: swap
      // 4a: bipush 0
      // 4b: swap
      // 4c: aastore
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46310 ]
      // 50: lload 2
      // 51: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8Q.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ifeq 65
      // 59: goto 60
      // 5c: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f: athrow
      // 60: return
      // 61: invokestatic dev/krypton/8Q.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64: athrow
      // 65: aload 0
      // 66: lload 7
      // 68: aload 4
      // 6a: bipush 2
      // 6b: anewarray 147
      // 6e: dup_x1
      // 6f: swap
      // 70: bipush 1
      // 71: swap
      // 72: aastore
      // 73: dup_x2
      // 74: dup_x2
      // 75: pop
      // 76: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 79: bipush 0
      // 7a: swap
      // 7b: aastore
      // 7c: invokespecial dev/krypton/0L.6L ([Ljava/lang/Object;)V
      // 7f: return
   }

   @Override
   public void _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",46311>()) & (long)Constants.cl<"c",46312>();
      long var6 = (var2 ^ (long)Constants.cl<"c",46313>()) & (long)Constants.cl<"c",46314>();
      super.8(new Object[]{var6});
      4C var10000 = e<"f">(this, (long)Constants.cl<"c",46315>(), var2);
      Object[] var10004 = new Object[]{null, false};
      var10004[0] = var4;
      e<"µ">(var10000, var10004, (long)Constants.cl<"c",46316>(), var2);
      e<"ç">(this, (float)Constants.cf<"c",883>(), (long)Constants.cl<"c",46317>(), var2);
   }

   static {
      long var20 = a ^ 78898862072372L;
      long var22 = (var20 ^ 5769286814895439846L) & 571739449050790255L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "ñ\u0010ôùLÜ\u0003QI\"\u0004°¼.®\tXôaB=h\u008b«n\u0018ÆÏlË¦Í \b´Òh\u0096ÓL>ó\u00835|KÇ\u001b·Y¬ÓN\u007fù\u000e\u0019Aùü\u009atIÂÕ";
      int var17 = "ñ\u0010ôùLÜ\u0003QI\"\u0004°¼.®\tXôaB=h\u008b«n\u0018ÆÏlË¦Í \b´Òh\u0096ÓL>ó\u00835|KÇ\u001b·Y¬ÓN\u007fù\u000e\u0019Aùü\u009atIÂÕ".length();
      char var14 = ' ';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var32 = b(var19).intern();
         int var10001 = -1;
         var18[var16++] = var32;
         if ((var13 += var14) >= var17) {
            d = var18;
            e = new String[2];
            l = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[17];
            int var3 = 0;
            String var4 = "\u0094c\r\u008eÄ\u0097Ð|ÃB\u0087\u0081aZ6/8\u000f\u008cc¶é)eïõ\\q+7ÂXED\u009eÚ\u0019áú\u0002Z6\u0017\u0097å\u0019£NÚ\u0086'\u0004Sï´\u001c£\u009e5ù\u0011\u00849@\u008f\u00ad\u008fÔø\u001eÜ\u0013$$mv\u009búù}Â\u000bUê×js\u0087ý\u001d\u0001\u0085×fÿÒFÚ§\u0015Ë\u0095r¸\u0081^e\u00890H\u0001ñÕ\u0001\u0091sA\u0082\u0017Ê";
            int var5 = "\u0094c\r\u008eÄ\u0097Ð|ÃB\u0087\u0081aZ6/8\u000f\u008cc¶é)eïõ\\q+7ÂXED\u009eÚ\u0019áú\u0002Z6\u0017\u0097å\u0019£NÚ\u0086'\u0004Sï´\u001c£\u009e5ù\u0011\u00849@\u008f\u00ad\u008fÔø\u001eÜ\u0013$$mv\u009búù}Â\u000bUê×js\u0087ý\u001d\u0001\u0085×fÿÒFÚ§\u0015Ë\u0095r¸\u0081^e\u00890H\u0001ñÕ\u0001\u0091sA\u0082\u0017Ê"
               .length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var27 = var6;
               var10001 = var3++;
               long var35 = (var7[0] & 255L) << 56
                  | (var7[1] & 255L) << 48
                  | (var7[2] & 255L) << 40
                  | (var7[3] & 255L) << 32
                  | (var7[4] & 255L) << 24
                  | (var7[5] & 255L) << 16
                  | (var7[6] & 255L) << 8
                  | var7[7] & 255L;
               byte var38 = -1;

               while (true) {
                  long var8 = var35;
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
                  long var40 = (var10[0] & 255L) << 56
                     | (var10[1] & 255L) << 48
                     | (var10[2] & 255L) << 40
                     | (var10[3] & 255L) << 32
                     | (var10[4] & 255L) << 24
                     | (var10[5] & 255L) << 16
                     | (var10[6] & 255L) << 8
                     | var10[7] & 255L;
                  switch (var38) {
                     case 0:
                        var27[var10001] = var40;
                        if (var2 >= var5) {
                           j = var6;
                           k = new Integer[17];
                           5 = new 2l(
                              c<"s">(5493, 6214899786906803967L ^ var20),
                              c<"s">(14122, 8260506625160264879L ^ var20),
                              c<"s">(476, 1980054068337904210L ^ var20),
                              c<"s">(6317, 3024803716252308268L ^ var20),
                              var22
                           );
                           3 = new 2l(
                              c<"s">(3076, 6772873849385060228L ^ var20),
                              c<"s">(29110, 2683995941282871866L ^ var20),
                              c<"s">(29081, 4474959510625974814L ^ var20),
                              c<"s">(1101, 2433572642330775488L ^ var20),
                              var22
                           );
                           4 = new 2l(
                              c<"s">(19797, 6438807676737079002L ^ var20),
                              c<"s">(29110, 2683995941282871866L ^ var20),
                              c<"s">(18366, 4584831696191147066L ^ var20),
                              c<"s">(12501, 5065540767527615308L ^ var20),
                              var22
                           );
                           0d = new 2l(
                              c<"s">(6792, 9012171889658335488L ^ var20),
                              c<"s">(22221, 6130704325659974980L ^ var20),
                              c<"s">(22221, 6130704325659974980L ^ var20),
                              c<"s">(14122, 8260506625160264879L ^ var20),
                              var22
                           );
                           return;
                        }
                        break;
                     default:
                        var27[var10001] = var40;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "\u000e\u009a `\u001a)\u0015\u009c\u001e\u001bÒO ÀUO";
                        var5 = "\u000e\u009a `\u001a)\u0015\u009c\u001e\u001bÒO ÀUO".length();
                        var2 = 0;
                  }

                  byte var31 = var2;
                  var2 += 8;
                  var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                  var27 = var6;
                  var10001 = var3++;
                  var35 = (var7[0] & 255L) << 56
                     | (var7[1] & 255L) << 48
                     | (var7[2] & 255L) << 40
                     | (var7[3] & 255L) << 32
                     | (var7[4] & 255L) << 24
                     | (var7[5] & 255L) << 16
                     | (var7[6] & 255L) << 8
                     | var7[7] & 255L;
                  var38 = 0;
               }
            }
         }

         var14 = var15.charAt(var13);
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5432>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",46318>()) ^ (int)Constants.ci<"c",5433>();
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",28225>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28226>()),
                  new IvParameterSpec(new byte[8])
               };
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",28227>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes((String)Constants.cs<"c",28228>());
         e[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
            (String)Constants.cs<"c",28229>() + (String)Constants.cs<"c",28230>() + var1 + (String)Constants.cs<"c",28231>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",46319>()) ^ (int)Constants.ci<"c",5434>();
      if (k[var3] == null) {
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
         long var5 = j[var3];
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
         Object[] var9 = (Object[])l.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",28232>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28233>()),
                  new IvParameterSpec(new byte[8])
               };
               l.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",28234>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5435>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5436>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5437>()) << 8
            | var10[7] & (int)Constants.ci<"c",5438>();
         k[var3] = var15;
      }

      return k[var3];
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
            (String)Constants.cs<"c",28235>() + (String)Constants.cs<"c",28236>() + var1 + (String)Constants.cs<"c",28237>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 37;
               case 2 -> 56;
               case 3 -> 32;
               case 4 -> 7;
               case 5 -> 16;
               case 6 -> 29;
               case 7 -> 36;
               case 8 -> 38;
               case 9 -> 0;
               case 10 -> 42;
               case 11 -> 13;
               case 12 -> 25;
               case 13 -> 50;
               case 14 -> 48;
               case 15 -> 3;
               case 16 -> 45;
               case 17 -> 62;
               case 18 -> 26;
               case 19 -> 10;
               case 20 -> 23;
               case 21 -> 15;
               case 22 -> 39;
               case 23 -> 17;
               case 24 -> 20;
               case 25 -> 54;
               case 26 -> 28;
               case 27 -> 4;
               case 28 -> 9;
               case 29 -> 30;
               case 30 -> 27;
               case 31 -> 59;
               case 32 -> 2;
               case 33 -> 6;
               case 34 -> 8;
               case 35 -> 40;
               case 36 -> 63;
               case 37 -> 1;
               case 38 -> 46;
               case 39 -> 18;
               case 40 -> 43;
               case 41 -> 34;
               case 42 -> 61;
               case 43 -> 35;
               case 44 -> 31;
               case 45 -> 53;
               case 46 -> 49;
               case 47 -> 57;
               case 48 -> 11;
               case 49 -> 21;
               case 50 -> 33;
               case 51 -> 19;
               case 52 -> 60;
               case 53 -> 47;
               case 54 -> 44;
               case 55 -> 12;
               case 56 -> 14;
               case 57 -> 24;
               case 58 -> 51;
               case 59 -> 55;
               case 60 -> 52;
               case 61 -> 5;
               case 62 -> 58;
               default -> 41;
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
      Object[] var10000 = m;
      m[0] = (String)Constants.cs<"c",28238>();
      var10000[1] = int.class;
      p[1] = (String)Constants.cs<"c",28239>();
      var10000[2] = (String)Constants.cs<"c",28240>();
      var10000[3] = float.class;
      p[3] = (String)Constants.cs<"c",28241>();
      var10000[4] = (String)Constants.cs<"c",28242>();
      var10000[5] = double.class;
      p[5] = (String)Constants.cs<"c",28243>();
      var10000[6] = (String)Constants.cs<"c",28244>();
      var10000[7] = (String)Constants.cs<"c",28245>();
      var10000[8] = (String)Constants.cs<"c",28246>();
      var10000[9] = (String)Constants.cs<"c",28247>();
      var10000[10] = (String)Constants.cs<"c",28248>();
      var10000[11] = (String)Constants.cs<"c",28249>();
      var10000[12] = boolean.class;
      p[12] = (String)Constants.cs<"c",28250>();
      var10000[13] = (String)Constants.cs<"c",28251>();
      var10000[14] = void.class;
      p[14] = (String)Constants.cs<"c",28252>();
      var10000[15] = (String)Constants.cs<"c",28253>();
      var10000[16] = (String)Constants.cs<"c",28254>();
      var10000[17] = (String)Constants.cs<"c",28255>();
      var10000[18] = (String)Constants.cs<"c",28256>();
      var10000[19] = (String)Constants.cs<"c",28257>();
      var10000[20] = (String)Constants.cs<"c",28258>();
      var10000[21] = (String)Constants.cs<"c",28259>();
      var10000[22] = (String)Constants.cs<"c",28260>();
      var10000[23] = (String)Constants.cs<"c",28261>();
      var10000[24] = (String)Constants.cs<"c",28262>();
      var10000[25] = (String)Constants.cs<"c",28263>();
      var10000[26] = (String)Constants.cs<"c",28264>();
      var10000[27] = (String)Constants.cs<"c",28265>();
      var10000[28] = (String)Constants.cs<"c",28266>();
      var10000[29] = (String)Constants.cs<"c",28267>();
      var10000[30] = (String)Constants.cs<"c",28268>();
      var10000[31] = (String)Constants.cs<"c",28269>();
      var10000[32] = long.class;
      p[32] = (String)Constants.cs<"c",28270>();
      var10000[33] = (String)Constants.cs<"c",28271>();
      var10000[34] = (String)Constants.cs<"c",28272>();
      var10000[35] = (String)Constants.cs<"c",28273>();
      var10000[36] = (String)Constants.cs<"c",28274>();
      var10000[37] = (String)Constants.cs<"c",28275>();
      var10000[38] = (String)Constants.cs<"c",28276>();
      var10000[39] = (String)Constants.cs<"c",28277>();
      var10000[40] = (String)Constants.cs<"c",28278>();
      var10000[41] = (String)Constants.cs<"c",28279>();
      var10000[42] = (String)Constants.cs<"c",28280>();
      var10000[43] = (String)Constants.cs<"c",28281>();
      var10000[44] = (String)Constants.cs<"c",28282>();
      var10000[45] = (String)Constants.cs<"c",28283>();
      var10000[46] = (String)Constants.cs<"c",28284>();
      var10000[47] = (String)Constants.cs<"c",28285>();
      var10000[48] = (String)Constants.cs<"c",28286>();
      var10000[49] = (String)Constants.cs<"c",28287>();
      var10000[50] = (String)Constants.cs<"c",28288>();
      var10000[51] = (String)Constants.cs<"c",28289>();
      var10000[52] = (String)Constants.cs<"c",28290>();
      var10000[53] = (String)Constants.cs<"c",28291>();
      var10000[54] = (String)Constants.cs<"c",28292>();
      var10000[55] = (String)Constants.cs<"c",28293>();
      var10000[56] = (String)Constants.cs<"c",28294>();
      var10000[57] = (String)Constants.cs<"c",28295>();
      var10000[58] = (String)Constants.cs<"c",28296>();
      var10000[59] = (String)Constants.cs<"c",28297>();
      var10000[60] = (String)Constants.cs<"c",28298>();
      var10000[61] = (String)Constants.cs<"c",28299>();
      var10000[62] = (String)Constants.cs<"c",28300>();
      var10000[63] = (String)Constants.cs<"c",28301>();
      var10000[64] = (String)Constants.cs<"c",28302>();
      var10000[65] = (String)Constants.cs<"c",28303>();
      var10000[66] = (String)Constants.cs<"c",28304>();
      var10000[67] = (String)Constants.cs<"c",28305>();
      var10000[68] = (String)Constants.cs<"c",28306>();
      var10000[69] = (String)Constants.cs<"c",28307>();
      var10000[70] = (String)Constants.cs<"c",28308>();
      var10000[71] = (String)Constants.cs<"c",28309>();
      var10000[72] = (String)Constants.cs<"c",28310>();
      var10000[73] = (String)Constants.cs<"c",28311>();
      var10000[74] = (String)Constants.cs<"c",28312>();
      var10000[75] = (String)Constants.cs<"c",28313>();
      var10000[76] = (String)Constants.cs<"c",28314>();
      var10000[77] = (String)Constants.cs<"c",28315>();
      var10000[78] = (String)Constants.cs<"c",28316>();
      var10000[79] = (String)Constants.cs<"c",28317>();
      var10000[80] = (String)Constants.cs<"c",28318>();
      var10000[81] = (String)Constants.cs<"c",28319>();
      var10000[82] = (String)Constants.cs<"c",28320>();
      var10000[83] = (String)Constants.cs<"c",28321>();
      var10000[84] = (String)Constants.cs<"c",28322>();
      var10000[85] = (String)Constants.cs<"c",28323>();
      var10000[86] = (String)Constants.cs<"c",28324>();
      var10000[87] = (String)Constants.cs<"c",28325>();
      var10000[88] = (String)Constants.cs<"c",28326>();
      var10000[89] = (String)Constants.cs<"c",28327>();
      var10000[90] = (String)Constants.cs<"c",28328>();
      var10000[91] = (String)Constants.cs<"c",28329>();
      var10000[92] = (String)Constants.cs<"c",28330>();
      var10000[93] = (String)Constants.cs<"c",28331>();
      var10000[94] = (String)Constants.cs<"c",28332>();
      var10000[95] = (String)Constants.cs<"c",28333>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            m[var4] = var5;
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
      Object var5 = m[var4];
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
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",28334>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",28335>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",46320>(), 0L);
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
      Object var5 = m[var4];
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
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",28336>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46321>(), 0L);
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
                     m[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",28337>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",28338>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",28339>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46322>(), 0L);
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
         if (var8 != 'f' && var8 != 231 && var8 != 220 && var8 != 'a') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",28340>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",28341>()))
            .append((String)Constants.cs<"c",28342>())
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
            (String)Constants.cs<"c",28343>() + (String)Constants.cs<"c",28344>() + var1 + (String)Constants.cs<"c",28345>() + var2.toString(), var5
         );
      }
   }
}
