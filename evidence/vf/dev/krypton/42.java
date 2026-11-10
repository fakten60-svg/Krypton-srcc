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

public class 42 {
   private static final int 3;
   private static final int 1;
   private static String 0;
   private static int 21;
   private static int 9;
   private static boolean 5;
   private static double 8;
   private static double 2;
   private static boolean 7;
   private static int 2E;
   private static int 4;
   private static boolean 6;
   private static final long a = dev.krypton.d.a(-963502264751885354L, -5484304942222268900L, MethodHandles.lookup().lookupClass()).a(165755689377273L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[98];
   private static final String[] f = new String[98];

   public static boolean _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 1
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast java/lang/Double
      // 01b: invokevirtual java/lang/Double.doubleValue ()D
      // 01e: dstore 7
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast java/lang/Long
      // 026: invokevirtual java/lang/Long.longValue ()J
      // 029: lstore 5
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast java/lang/Double
      // 031: invokevirtual java/lang/Double.doubleValue ()D
      // 034: dstore 3
      // 035: pop
      // 036: getstatic dev/krypton/42.a J
      // 039: lload 5
      // 03b: lxor
      // 03c: lstore 5
      // 03e: lload 5
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19092 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19093 ]
      // 048: land
      // 049: lstore 9
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19094 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19095 ]
      // 053: land
      // 054: lstore 11
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19096 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19097 ]
      // 05e: land
      // 05f: lstore 13
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19098 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19099 ]
      // 069: land
      // 06a: lstore 15
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19100 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19101 ]
      // 074: land
      // 075: lstore 17
      // 077: dup2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19102 ]
      // 07b: lxor
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19103 ]
      // 07f: land
      // 080: lstore 19
      // 082: dup2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19104 ]
      // 086: lxor
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19105 ]
      // 08a: land
      // 08b: lstore 21
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19106 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19107 ]
      // 095: land
      // 096: lstore 23
      // 098: pop2
      // 099: invokestatic dev/krypton/2F.2 ()[Ljava/lang/String;
      // 09c: astore 29
      // 09e: lload 21
      // 0a0: bipush 1
      // 0a1: anewarray 4
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19108 ]
      // 0b0: lload 5
      // 0b2: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 29
      // 0b9: ifnull 102
      // 0bc: ifeq 0fa
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c5: athrow
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19109 ]
      // 0c9: lload 5
      // 0cb: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 29
      // 0d2: ifnull 10d
      // 0d5: goto 0dc
      // 0d8: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0db: athrow
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19110 ]
      // 0df: lload 5
      // 0e1: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19111 ]
      // 0e9: lload 5
      // 0eb: invokedynamic J (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ifeq 103
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9: athrow
      // 0fa: bipush 0
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 101: athrow
      // 102: ireturn
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19112 ]
      // 106: lload 5
      // 108: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19113 ]
      // 110: lload 5
      // 112: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19114 ]
      // 11a: lload 5
      // 11c: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: i2d
      // 122: dstore 30
      // 124: dload 3
      // 125: dload 30
      // 127: dmul
      // 128: dstore 32
      // 12a: dload 7
      // 12c: dload 30
      // 12e: dmul
      // 12f: dstore 34
      // 131: iload 2
      // 132: aload 29
      // 134: ifnull 338
      // 137: bipush 1
      // 138: if_icmpne 31f
      // 13b: goto 142
      // 13e: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 141: athrow
      // 142: iload 1
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19115 ]
      // 146: lload 5
      // 148: lcmp
      // 149: ifle 338
      // 14c: aload 29
      // 14e: ifnull 338
      // 151: goto 158
      // 154: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 157: athrow
      // 158: bipush 1
      // 159: if_icmpne 31f
      // 15c: goto 163
      // 15f: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 162: athrow
      // 163: dload 32
      // 165: aload 29
      // 167: lload 5
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19116 ]
      // 16c: lcmp
      // 16d: ifgt 21c
      // 170: ifnull 202
      // 173: goto 17a
      // 176: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 179: athrow
      // 17a: dload 34
      // 17c: dstore 25
      // 17e: dstore 27
      // 180: lload 13
      // 182: dload 27
      // 184: dload 25
      // 186: bipush 3
      // 187: anewarray 4
      // 18a: dup_x2
      // 18b: dup_x2
      // 18c: pop
      // 18d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 190: bipush 2
      // 191: swap
      // 192: aastore
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 199: bipush 1
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x2
      // 19d: dup_x2
      // 19e: pop
      // 19f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a2: bipush 0
      // 1a3: swap
      // 1a4: aastore
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19117 ]
      // 1a8: lload 5
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19118 ]
      // 1ad: lload 5
      // 1af: lcmp
      // 1b0: iflt 1f7
      // 1b3: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ifeq 201
      // 1bb: dload 32
      // 1bd: dload 34
      // 1bf: lload 23
      // 1c1: iload 2
      // 1c2: iload 1
      // 1c3: bipush 5
      // 1c4: anewarray 4
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cc: bipush 4
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x1
      // 1d0: swap
      // 1d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d4: bipush 3
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x2
      // 1d8: dup_x2
      // 1d9: pop
      // 1da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1dd: bipush 2
      // 1de: swap
      // 1df: aastore
      // 1e0: dup_x2
      // 1e1: dup_x2
      // 1e2: pop
      // 1e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e6: bipush 1
      // 1e7: swap
      // 1e8: aastore
      // 1e9: dup_x2
      // 1ea: dup_x2
      // 1eb: pop
      // 1ec: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ef: bipush 0
      // 1f0: swap
      // 1f1: aastore
      // 1f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19119 ]
      // 1f5: lload 5
      // 1f7: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ireturn
      // 1fd: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 200: athrow
      // 201: dload 3
      // 202: lload 19
      // 204: dload 7
      // 206: bipush 3
      // 207: anewarray 4
      // 20a: dup_x2
      // 20b: dup_x2
      // 20c: pop
      // 20d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 210: bipush 2
      // 211: swap
      // 212: aastore
      // 213: dup_x2
      // 214: dup_x2
      // 215: pop
      // 216: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 219: bipush 1
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19120 ]
      // 228: lload 5
      // 22a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: astore 36
      // 231: aload 29
      // 233: lload 17
      // 235: bipush 1
      // 236: anewarray 4
      // 239: dup_x2
      // 23a: dup_x2
      // 23b: pop
      // 23c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23f: bipush 0
      // 240: swap
      // 241: aastore
      // 242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19121 ]
      // 245: lload 5
      // 247: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: istore 37
      // 24e: lload 5
      // 250: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19122 ]
      // 253: lcmp
      // 254: ifge 2a5
      // 257: ifnull 2a3
      // 25a: aload 36
      // 25c: ifnull 2b1
      // 25f: goto 266
      // 262: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 265: athrow
      // 266: aload 36
      // 268: dload 32
      // 26a: lload 11
      // 26c: dload 34
      // 26e: bipush 4
      // 26f: anewarray 4
      // 272: dup_x2
      // 273: dup_x2
      // 274: pop
      // 275: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 278: bipush 3
      // 279: swap
      // 27a: aastore
      // 27b: dup_x2
      // 27c: dup_x2
      // 27d: pop
      // 27e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 281: bipush 2
      // 282: swap
      // 283: aastore
      // 284: dup_x2
      // 285: dup_x2
      // 286: pop
      // 287: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28a: bipush 1
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x1
      // 28e: swap
      // 28f: bipush 0
      // 290: swap
      // 291: aastore
      // 292: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19123 ]
      // 295: lload 5
      // 297: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: goto 2a3
      // 29f: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a2: athrow
      // 2a3: aload 29
      // 2a5: lload 5
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19124 ]
      // 2aa: lcmp
      // 2ab: ifgt 2eb
      // 2ae: ifnonnull 2d1
      // 2b1: lload 15
      // 2b3: bipush 1
      // 2b4: anewarray 4
      // 2b7: dup_x2
      // 2b8: dup_x2
      // 2b9: pop
      // 2ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bd: bipush 0
      // 2be: swap
      // 2bf: aastore
      // 2c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19125 ]
      // 2c3: lload 5
      // 2c5: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: goto 2d1
      // 2cd: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d0: athrow
      // 2d1: aconst_null
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19126 ]
      // 2d5: lload 5
      // 2d7: invokedynamic ¥ (Ljava/lang/String;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: lload 9
      // 2de: bipush 1
      // 2df: anewarray 4
      // 2e2: dup_x2
      // 2e3: dup_x2
      // 2e4: pop
      // 2e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e8: bipush 0
      // 2e9: swap
      // 2ea: aastore
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19127 ]
      // 2ee: lload 5
      // 2f0: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: iload 37
      // 2f7: aload 29
      // 2f9: ifnull 31a
      // 2fc: ifne 312
      // 2ff: goto 306
      // 302: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 305: athrow
      // 306: aload 36
      // 308: ifnull 31d
      // 30b: goto 312
      // 30e: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 311: athrow
      // 312: bipush 1
      // 313: goto 31a
      // 316: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 319: athrow
      // 31a: goto 31e
      // 31d: bipush 0
      // 31e: ireturn
      // 31f: lload 17
      // 321: bipush 1
      // 322: anewarray 4
      // 325: dup_x2
      // 326: dup_x2
      // 327: pop
      // 328: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32b: bipush 0
      // 32c: swap
      // 32d: aastore
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19128 ]
      // 331: lload 5
      // 333: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: aload 29
      // 33a: ifnull 3a5
      // 33d: ifeq 3a4
      // 340: goto 347
      // 343: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 346: athrow
      // 347: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2132 ]
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19129 ]
      // 34c: lload 5
      // 34e: lxor
      // 34f: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19130 ]
      // 357: lload 5
      // 359: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: dload 32
      // 360: dload 34
      // 362: lload 23
      // 364: iload 2
      // 365: iload 1
      // 366: bipush 5
      // 367: anewarray 4
      // 36a: dup_x1
      // 36b: swap
      // 36c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36f: bipush 4
      // 370: swap
      // 371: aastore
      // 372: dup_x1
      // 373: swap
      // 374: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 377: bipush 3
      // 378: swap
      // 379: aastore
      // 37a: dup_x2
      // 37b: dup_x2
      // 37c: pop
      // 37d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 380: bipush 2
      // 381: swap
      // 382: aastore
      // 383: dup_x2
      // 384: dup_x2
      // 385: pop
      // 386: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 389: bipush 1
      // 38a: swap
      // 38b: aastore
      // 38c: dup_x2
      // 38d: dup_x2
      // 38e: pop
      // 38f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 392: bipush 0
      // 393: swap
      // 394: aastore
      // 395: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19131 ]
      // 398: lload 5
      // 39a: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: ireturn
      // 3a0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a3: athrow
      // 3a4: bipush 0
      // 3a5: ireturn
   }

   private static String _/* $VF was: 2*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 1
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 5
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 3
      // 020: pop
      // 021: getstatic dev/krypton/42.a J
      // 024: lload 3
      // 025: lxor
      // 026: lstore 3
      // 027: lload 3
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19132 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19133 ]
      // 030: land
      // 031: dup2
      // 032: bipush 48
      // 034: lushr
      // 035: l2i
      // 036: istore 7
      // 038: dup2
      // 039: bipush 16
      // 03b: lshl
      // 03c: bipush 16
      // 03e: lushr
      // 03f: lstore 8
      // 041: pop2
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19134 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19135 ]
      // 04a: land
      // 04b: lstore 10
      // 04d: dup2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19136 ]
      // 051: lxor
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19137 ]
      // 055: land
      // 056: lstore 12
      // 058: pop2
      // 059: aconst_null
      // 05a: astore 15
      // 05c: invokestatic dev/krypton/2F.2 ()[Ljava/lang/String;
      // 05f: lload 10
      // 061: bipush 1
      // 062: anewarray 4
      // 065: dup_x2
      // 066: dup_x2
      // 067: pop
      // 068: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06b: bipush 0
      // 06c: swap
      // 06d: aastore
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19138 ]
      // 071: lload 3
      // 072: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19139 ]
      // 07a: lload 3
      // 07b: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 16
      // 082: astore 14
      // 084: aload 16
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19140 ]
      // 089: lload 3
      // 08a: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ifeq 1ad
      // 092: aload 16
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19141 ]
      // 097: lload 3
      // 098: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: checkcast java/lang/String
      // 0a0: aload 14
      // 0a2: ifnull 1af
      // 0a5: astore 17
      // 0a7: iload 7
      // 0a9: i2c
      // 0aa: lload 8
      // 0ac: bipush 2
      // 0ad: anewarray 4
      // 0b0: dup_x2
      // 0b1: dup_x2
      // 0b2: pop
      // 0b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b6: bipush 1
      // 0b7: swap
      // 0b8: aastore
      // 0b9: dup_x1
      // 0ba: swap
      // 0bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19142 ]
      // 0c4: lload 3
      // 0c5: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 17
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19143 ]
      // 0cf: lload 3
      // 0d0: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: checkcast [I
      // 0d8: astore 18
      // 0da: lload 12
      // 0dc: bipush 1
      // 0dd: anewarray 4
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19144 ]
      // 0ec: lload 3
      // 0ed: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: aload 17
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19145 ]
      // 0f7: lload 3
      // 0f8: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: checkcast [I
      // 100: astore 19
      // 102: aload 18
      // 104: lload 3
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19146 ]
      // 108: lcmp
      // 109: ifge 11d
      // 10c: aload 14
      // 10e: ifnull 11d
      // 111: ifnull 1a8
      // 114: goto 11b
      // 117: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11a: athrow
      // 11b: aload 19
      // 11d: ifnull 1a8
      // 120: dload 1
      // 121: aload 18
      // 123: bipush 0
      // 124: iaload
      // 125: i2d
      // 126: lload 3
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19147 ]
      // 12a: lcmp
      // 12b: ifge 16b
      // 12e: aload 14
      // 130: ifnull 16b
      // 133: goto 13a
      // 136: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 139: athrow
      // 13a: dcmpl
      // 13b: iflt 1a8
      // 13e: goto 145
      // 141: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: dload 1
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19148 ]
      // 149: lload 3
      // 14a: lcmp
      // 14b: iflt 178
      // 14e: aload 14
      // 150: ifnull 178
      // 153: goto 15a
      // 156: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 159: athrow
      // 15a: aload 18
      // 15c: bipush 0
      // 15d: iaload
      // 15e: aload 19
      // 160: bipush 0
      // 161: iaload
      // 162: iadd
      // 163: i2d
      // 164: goto 16b
      // 167: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16a: athrow
      // 16b: dcmpg
      // 16c: ifge 1a8
      // 16f: dload 5
      // 171: goto 178
      // 174: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 177: athrow
      // 178: aload 18
      // 17a: bipush 1
      // 17b: iaload
      // 17c: i2d
      // 17d: aload 14
      // 17f: ifnull 1a0
      // 182: dcmpl
      // 183: iflt 1a8
      // 186: goto 18d
      // 189: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18c: athrow
      // 18d: dload 5
      // 18f: aload 18
      // 191: bipush 1
      // 192: iaload
      // 193: aload 19
      // 195: bipush 1
      // 196: iaload
      // 197: iadd
      // 198: i2d
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: dcmpg
      // 1a1: ifge 1a8
      // 1a4: aload 17
      // 1a6: astore 15
      // 1a8: aload 14
      // 1aa: ifnonnull 084
      // 1ad: aload 15
      // 1af: areturn
   }

   public static boolean _/* $VF was: 0*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: pop
      // 0c: getstatic dev/krypton/42.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic dev/krypton/2F.2 ()[Ljava/lang/String;
      // 15: astore 3
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19149 ]
      // 19: lload 1
      // 1a: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: aload 3
      // 20: ifnull 49
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19150 ]
      // 26: lload 1
      // 27: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: instanceof net/minecraft/class_408
      // 2f: ifeq 94
      // 32: goto 39
      // 35: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38: athrow
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19151 ]
      // 3c: lload 1
      // 3d: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: goto 49
      // 45: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48: athrow
      // 49: aload 3
      // 4a: ifnull 70
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19152 ]
      // 50: lload 1
      // 51: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ifeq 94
      // 59: goto 60
      // 5c: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f: athrow
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19153 ]
      // 63: lload 1
      // 64: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: goto 70
      // 6c: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f: athrow
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19154 ]
      // 73: lload 1
      // 74: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_312; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19155 ]
      // 7c: lload 1
      // 7d: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 3
      // 83: ifnull 91
      // 86: ifne 94
      // 89: goto 90
      // 8c: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f: athrow
      // 90: bipush 1
      // 91: goto 95
      // 94: bipush 0
      // 95: ireturn
   }

   public static void _/* $VF was: 5*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast net/minecraft/class_332
      // 007: astore 1
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic dev/krypton/42.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19156 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19157 ]
      // 022: land
      // 023: lstore 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19158 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19159 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19160 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19161 ]
      // 038: land
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19162 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19163 ]
      // 043: land
      // 044: lstore 10
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19164 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19165 ]
      // 04e: land
      // 04f: lstore 12
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19166 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19167 ]
      // 059: land
      // 05a: lstore 14
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19168 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19169 ]
      // 064: land
      // 065: lstore 16
      // 067: pop2
      // 068: invokestatic dev/krypton/2F.2 ()[Ljava/lang/String;
      // 06b: astore 18
      // 06d: lload 16
      // 06f: bipush 1
      // 070: anewarray 4
      // 073: dup_x2
      // 074: dup_x2
      // 075: pop
      // 076: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 079: bipush 0
      // 07a: swap
      // 07b: aastore
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19170 ]
      // 07f: lload 2
      // 080: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 18
      // 087: ifnull 11a
      // 08a: ifne 0ff
      // 08d: goto 094
      // 090: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: aconst_null
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19171 ]
      // 098: lload 2
      // 099: invokedynamic ¥ (Ljava/lang/String;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2133 ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19172 ]
      // 0a4: lload 2
      // 0a5: lxor
      // 0a6: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19173 ]
      // 0ae: lload 2
      // 0af: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2134 ]
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19174 ]
      // 0ba: lload 2
      // 0bb: lxor
      // 0bc: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19175 ]
      // 0c4: lload 2
      // 0c5: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: lload 4
      // 0cc: bipush 1
      // 0cd: anewarray 4
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 0
      // 0d7: swap
      // 0d8: aastore
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19176 ]
      // 0dc: lload 2
      // 0dd: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: lload 10
      // 0e4: bipush 1
      // 0e5: anewarray 4
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19177 ]
      // 0f4: lload 2
      // 0f5: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: return
      // 0fb: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fe: athrow
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19178 ]
      // 102: lload 2
      // 103: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19179 ]
      // 10b: lload 2
      // 10c: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19180 ]
      // 114: lload 2
      // 115: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: istore 19
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19181 ]
      // 11f: lload 2
      // 120: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19182 ]
      // 128: lload 2
      // 129: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19183 ]
      // 131: lload 2
      // 132: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: istore 20
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19184 ]
      // 13c: lload 2
      // 13d: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19185 ]
      // 145: lload 2
      // 146: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_312; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19186 ]
      // 14e: lload 2
      // 14f: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19187 ]
      // 157: lload 2
      // 158: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19188 ]
      // 160: lload 2
      // 161: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: dstore 21
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19189 ]
      // 16b: lload 2
      // 16c: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19190 ]
      // 174: lload 2
      // 175: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_312; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19191 ]
      // 17d: lload 2
      // 17e: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19192 ]
      // 186: lload 2
      // 187: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19193 ]
      // 18f: lload 2
      // 190: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: dstore 23
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19194 ]
      // 19a: lload 2
      // 19b: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19195 ]
      // 1a3: lload 2
      // 1a4: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19196 ]
      // 1ac: lload 2
      // 1ad: invokedynamic ß (Ljava/lang/Object;JJ)J bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: bipush 0
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19197 ]
      // 1b6: lload 2
      // 1b7: invokedynamic é (JIJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 18
      // 1be: ifnull 1d4
      // 1c1: bipush 1
      // 1c2: if_icmpne 1d7
      // 1c5: goto 1cc
      // 1c8: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cb: athrow
      // 1cc: bipush 1
      // 1cd: goto 1d4
      // 1d0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d3: athrow
      // 1d4: goto 1d8
      // 1d7: bipush 0
      // 1d8: istore 25
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19198 ]
      // 1dd: lload 2
      // 1de: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19199 ]
      // 1e6: lload 2
      // 1e7: invokedynamic ß (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19200 ]
      // 1ef: lload 2
      // 1f0: invokedynamic ß (Ljava/lang/Object;JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: i2d
      // 1f6: dstore 26
      // 1f8: dload 21
      // 1fa: dload 26
      // 1fc: dmul
      // 1fd: dload 23
      // 1ff: dload 26
      // 201: dmul
      // 202: iload 25
      // 204: lload 6
      // 206: bipush 4
      // 207: anewarray 4
      // 20a: dup_x2
      // 20b: dup_x2
      // 20c: pop
      // 20d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 210: bipush 3
      // 211: swap
      // 212: aastore
      // 213: dup_x1
      // 214: swap
      // 215: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 218: bipush 2
      // 219: swap
      // 21a: aastore
      // 21b: dup_x2
      // 21c: dup_x2
      // 21d: pop
      // 21e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 221: bipush 1
      // 222: swap
      // 223: aastore
      // 224: dup_x2
      // 225: dup_x2
      // 226: pop
      // 227: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22a: bipush 0
      // 22b: swap
      // 22c: aastore
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19201 ]
      // 230: lload 2
      // 231: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: lload 12
      // 238: bipush 1
      // 239: anewarray 4
      // 23c: dup_x2
      // 23d: dup_x2
      // 23e: pop
      // 23f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 242: bipush 0
      // 243: swap
      // 244: aastore
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19202 ]
      // 248: lload 2
      // 249: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: lload 2
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19203 ]
      // 252: lcmp
      // 253: ifge 2a0
      // 256: aload 18
      // 258: ifnull 2a0
      // 25b: ifeq 297
      // 25e: goto 265
      // 261: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 264: athrow
      // 265: aconst_null
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19204 ]
      // 269: lload 2
      // 26a: invokedynamic ¥ (Ljava/lang/String;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: lload 4
      // 271: bipush 1
      // 272: anewarray 4
      // 275: dup_x2
      // 276: dup_x2
      // 277: pop
      // 278: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27b: bipush 0
      // 27c: swap
      // 27d: aastore
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19205 ]
      // 281: lload 2
      // 282: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: iload 25
      // 289: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19206 ]
      // 28c: lload 2
      // 28d: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: return
      // 293: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 296: athrow
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19207 ]
      // 29a: lload 2
      // 29b: invokedynamic ù (JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: aload 18
      // 2a2: ifnull 2dc
      // 2a5: ifeq 308
      // 2a8: goto 2af
      // 2ab: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ae: athrow
      // 2af: lload 4
      // 2b1: bipush 1
      // 2b2: anewarray 4
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bb: bipush 0
      // 2bc: swap
      // 2bd: aastore
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19208 ]
      // 2c1: lload 2
      // 2c2: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: aload 18
      // 2c9: ifnull 307
      // 2cc: goto 2d3
      // 2cf: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d2: athrow
      // 2d3: iload 25
      // 2d5: goto 2dc
      // 2d8: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2db: athrow
      // 2dc: ifne 2fc
      // 2df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2135 ]
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19209 ]
      // 2e5: lload 2
      // 2e6: lxor
      // 2e7: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19210 ]
      // 2ef: lload 2
      // 2f0: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: goto 2fc
      // 2f8: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fb: athrow
      // 2fc: iload 25
      // 2fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19211 ]
      // 301: lload 2
      // 302: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: return
      // 308: dload 21
      // 30a: dload 23
      // 30c: iload 25
      // 30e: lload 14
      // 310: iload 19
      // 312: iload 20
      // 314: bipush 6
      // 316: anewarray 4
      // 319: dup_x1
      // 31a: swap
      // 31b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 31e: bipush 5
      // 31f: swap
      // 320: aastore
      // 321: dup_x1
      // 322: swap
      // 323: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 326: bipush 4
      // 327: swap
      // 328: aastore
      // 329: dup_x2
      // 32a: dup_x2
      // 32b: pop
      // 32c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32f: bipush 3
      // 330: swap
      // 331: aastore
      // 332: dup_x1
      // 333: swap
      // 334: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 337: bipush 2
      // 338: swap
      // 339: aastore
      // 33a: dup_x2
      // 33b: dup_x2
      // 33c: pop
      // 33d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 340: bipush 1
      // 341: swap
      // 342: aastore
      // 343: dup_x2
      // 344: dup_x2
      // 345: pop
      // 346: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 349: bipush 0
      // 34a: swap
      // 34b: aastore
      // 34c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19212 ]
      // 34f: lload 2
      // 350: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: aload 1
      // 356: lload 8
      // 358: dload 21
      // 35a: dload 23
      // 35c: iload 19
      // 35e: iload 20
      // 360: bipush 6
      // 362: anewarray 4
      // 365: dup_x1
      // 366: swap
      // 367: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36a: bipush 5
      // 36b: swap
      // 36c: aastore
      // 36d: dup_x1
      // 36e: swap
      // 36f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 372: bipush 4
      // 373: swap
      // 374: aastore
      // 375: dup_x2
      // 376: dup_x2
      // 377: pop
      // 378: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 37b: bipush 3
      // 37c: swap
      // 37d: aastore
      // 37e: dup_x2
      // 37f: dup_x2
      // 380: pop
      // 381: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 384: bipush 2
      // 385: swap
      // 386: aastore
      // 387: dup_x2
      // 388: dup_x2
      // 389: pop
      // 38a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38d: bipush 1
      // 38e: swap
      // 38f: aastore
      // 390: dup_x1
      // 391: swap
      // 392: bipush 0
      // 393: swap
      // 394: aastore
      // 395: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19213 ]
      // 398: lload 2
      // 399: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: return
   }

   private static void _/* $VF was: 1*/(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 7
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 5
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast net/minecraft/class_332
      // 027: astore 1
      // 028: pop
      // 029: getstatic dev/krypton/42.a J
      // 02c: lload 3
      // 02d: lxor
      // 02e: lstore 3
      // 02f: lload 3
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19214 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19215 ]
      // 038: land
      // 039: lstore 10
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19216 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19217 ]
      // 043: land
      // 044: dup2
      // 045: bipush 48
      // 047: lushr
      // 048: l2i
      // 049: istore 12
      // 04b: dup2
      // 04c: bipush 16
      // 04e: lshl
      // 04f: bipush 16
      // 051: lushr
      // 052: lstore 13
      // 054: pop2
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19218 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19219 ]
      // 05d: land
      // 05e: lstore 15
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19220 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19221 ]
      // 068: land
      // 069: lstore 17
      // 06b: pop2
      // 06c: lload 10
      // 06e: bipush 1
      // 06f: anewarray 4
      // 072: dup_x2
      // 073: dup_x2
      // 074: pop
      // 075: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 078: bipush 0
      // 079: swap
      // 07a: aastore
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19222 ]
      // 07e: lload 3
      // 07f: invokedynamic é (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: astore 20
      // 086: invokestatic dev/krypton/2F.2 ()[Ljava/lang/String;
      // 089: aload 20
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19223 ]
      // 08e: lload 3
      // 08f: invokedynamic J (Ljava/lang/Object;JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2136 ]
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19224 ]
      // 09a: lload 3
      // 09b: lxor
      // 09c: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ishl
      // 0a2: aload 20
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19225 ]
      // 0a7: lload 3
      // 0a8: invokedynamic J (Ljava/lang/Object;JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2137 ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19226 ]
      // 0b3: lload 3
      // 0b4: lxor
      // 0b5: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ishl
      // 0bb: ior
      // 0bc: aload 20
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19227 ]
      // 0c1: lload 3
      // 0c2: invokedynamic J (Ljava/lang/Object;JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ior
      // 0c8: istore 21
      // 0ca: astore 19
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19228 ]
      // 0cf: lload 3
      // 0d0: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 19
      // 0d7: ifnull 119
      // 0da: ifnonnull 11c
      // 0dd: goto 0e4
      // 0e0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e3: athrow
      // 0e4: dload 5
      // 0e6: lload 15
      // 0e8: dload 7
      // 0ea: bipush 3
      // 0eb: anewarray 4
      // 0ee: dup_x2
      // 0ef: dup_x2
      // 0f0: pop
      // 0f1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f4: bipush 2
      // 0f5: swap
      // 0f6: aastore
      // 0f7: dup_x2
      // 0f8: dup_x2
      // 0f9: pop
      // 0fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fd: bipush 1
      // 0fe: swap
      // 0ff: aastore
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19229 ]
      // 10c: lload 3
      // 10d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: goto 119
      // 115: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 118: athrow
      // 119: goto 11d
      // 11c: aconst_null
      // 11d: astore 22
      // 11f: aload 22
      // 121: aload 19
      // 123: ifnull 165
      // 126: ifnull 1fc
      // 129: goto 130
      // 12c: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12f: athrow
      // 130: iload 12
      // 132: i2c
      // 133: lload 13
      // 135: bipush 2
      // 136: anewarray 4
      // 139: dup_x2
      // 13a: dup_x2
      // 13b: pop
      // 13c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13f: bipush 1
      // 140: swap
      // 141: aastore
      // 142: dup_x1
      // 143: swap
      // 144: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 147: bipush 0
      // 148: swap
      // 149: aastore
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19230 ]
      // 14d: lload 3
      // 14e: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: aload 22
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19231 ]
      // 158: lload 3
      // 159: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: goto 165
      // 161: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 164: athrow
      // 165: checkcast [I
      // 168: astore 23
      // 16a: lload 17
      // 16c: bipush 1
      // 16d: anewarray 4
      // 170: dup_x2
      // 171: dup_x2
      // 172: pop
      // 173: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 176: bipush 0
      // 177: swap
      // 178: aastore
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19232 ]
      // 17c: lload 3
      // 17d: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 22
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19233 ]
      // 187: lload 3
      // 188: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: checkcast [I
      // 190: astore 24
      // 192: aload 23
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19234 ]
      // 197: lload 3
      // 198: lcmp
      // 199: iflt 1ad
      // 19c: aload 19
      // 19e: ifnull 1ad
      // 1a1: ifnull 1fc
      // 1a4: goto 1ab
      // 1a7: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1aa: athrow
      // 1ab: aload 24
      // 1ad: aload 19
      // 1af: ifnull 1be
      // 1b2: ifnull 1fc
      // 1b5: goto 1bc
      // 1b8: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bb: athrow
      // 1bc: aload 23
      // 1be: bipush 0
      // 1bf: iaload
      // 1c0: istore 25
      // 1c2: aload 23
      // 1c4: bipush 1
      // 1c5: iaload
      // 1c6: istore 26
      // 1c8: aload 24
      // 1ca: bipush 0
      // 1cb: iaload
      // 1cc: istore 27
      // 1ce: aload 24
      // 1d0: bipush 1
      // 1d1: iaload
      // 1d2: istore 28
      // 1d4: aload 1
      // 1d5: iload 25
      // 1d7: iload 26
      // 1d9: iload 25
      // 1db: iload 27
      // 1dd: iadd
      // 1de: iload 26
      // 1e0: iload 28
      // 1e2: iadd
      // 1e3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2138 ]
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19235 ]
      // 1e9: lload 3
      // 1ea: lxor
      // 1eb: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: iload 21
      // 1f2: ior
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19236 ]
      // 1f6: lload 3
      // 1f7: invokedynamic ß (Ljava/lang/Object;IIIIIJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19237 ]
      // 1ff: lload 3
      // 200: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19238 ]
      // 208: lload 3
      // 209: lcmp
      // 20a: ifle 271
      // 20d: aload 19
      // 20f: ifnull 271
      // 212: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2139 ]
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19239 ]
      // 218: lload 3
      // 219: lxor
      // 21a: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: if_icmpeq 268
      // 222: goto 229
      // 225: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 228: athrow
      // 229: aload 1
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19240 ]
      // 22d: lload 3
      // 22e: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: bipush 0
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19241 ]
      // 237: lload 3
      // 238: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: bipush 1
      // 23e: iadd
      // 23f: aload 0
      // 240: bipush 5
      // 241: aaload
      // 242: checkcast java/lang/Integer
      // 245: invokevirtual java/lang/Integer.intValue ()I
      // 248: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2140 ]
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19242 ]
      // 24e: lload 3
      // 24f: lxor
      // 250: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: iload 21
      // 257: ior
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19243 ]
      // 25b: lload 3
      // 25c: invokedynamic ß (Ljava/lang/Object;IIIIIJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: goto 268
      // 264: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 267: athrow
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19244 ]
      // 26b: lload 3
      // 26c: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2141 ]
      // 274: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19245 ]
      // 277: lload 3
      // 278: lxor
      // 279: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: if_icmpeq 2c0
      // 281: aload 1
      // 282: bipush 0
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19246 ]
      // 286: lload 3
      // 287: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: aload 0
      // 28d: bipush 4
      // 28e: aaload
      // 28f: checkcast java/lang/Integer
      // 292: invokevirtual java/lang/Integer.intValue ()I
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19247 ]
      // 298: lload 3
      // 299: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: bipush 1
      // 29f: iadd
      // 2a0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2142 ]
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19248 ]
      // 2a6: lload 3
      // 2a7: lxor
      // 2a8: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: iload 21
      // 2af: ior
      // 2b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19249 ]
      // 2b3: lload 3
      // 2b4: invokedynamic ß (Ljava/lang/Object;IIIIIJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: goto 2c0
      // 2bc: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2bf: athrow
      // 2c0: return
   }

   private static void _/* $VF was: 9*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      b<"¥">(a<"z">((int)Constants.ci<"c",2143>(), (long)Constants.cl<"c",19250>() ^ var1), (long)Constants.cl<"c",19251>(), var1);
      b<"¥">(a<"z">((int)Constants.ci<"c",2144>(), (long)Constants.cl<"c",19252>() ^ var1), (long)Constants.cl<"c",19253>(), var1);
   }

   private static void _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 5
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 7
      // 016: dup
      // 017: bipush 4
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 1
      // 020: dup
      // 021: bipush 3
      // 022: aaload
      // 023: checkcast java/lang/Long
      // 026: invokevirtual java/lang/Long.longValue ()J
      // 029: lstore 8
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast java/lang/Double
      // 031: invokevirtual java/lang/Double.doubleValue ()D
      // 034: dstore 3
      // 035: dup
      // 036: bipush 1
      // 037: aaload
      // 038: checkcast java/lang/Double
      // 03b: invokevirtual java/lang/Double.doubleValue ()D
      // 03e: dstore 5
      // 040: pop
      // 041: getstatic dev/krypton/42.a J
      // 044: lload 8
      // 046: lxor
      // 047: lstore 8
      // 049: lload 8
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19254 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19255 ]
      // 053: land
      // 054: lstore 10
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19256 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19257 ]
      // 05e: land
      // 05f: lstore 12
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19258 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19259 ]
      // 069: land
      // 06a: lstore 14
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19260 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19261 ]
      // 074: land
      // 075: dup2
      // 076: bipush 48
      // 078: lushr
      // 079: l2i
      // 07a: istore 16
      // 07c: dup2
      // 07d: bipush 16
      // 07f: lshl
      // 080: bipush 16
      // 082: lushr
      // 083: lstore 17
      // 085: pop2
      // 086: dup2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19262 ]
      // 08a: lxor
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19263 ]
      // 08e: land
      // 08f: lstore 19
      // 091: dup2
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19264 ]
      // 095: lxor
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19265 ]
      // 099: land
      // 09a: lstore 21
      // 09c: dup2
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19266 ]
      // 0a0: lxor
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19267 ]
      // 0a4: land
      // 0a5: lstore 23
      // 0a7: dup2
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19268 ]
      // 0ab: lxor
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19269 ]
      // 0af: land
      // 0b0: lstore 25
      // 0b2: pop2
      // 0b3: lload 10
      // 0b5: bipush 1
      // 0b6: anewarray 4
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 0
      // 0c0: swap
      // 0c1: aastore
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19270 ]
      // 0c5: lload 8
      // 0c7: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: invokestatic dev/krypton/2F.2 ()[Ljava/lang/String;
      // 0cf: iload 16
      // 0d1: i2c
      // 0d2: lload 17
      // 0d4: bipush 2
      // 0d5: anewarray 4
      // 0d8: dup_x2
      // 0d9: dup_x2
      // 0da: pop
      // 0db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0de: bipush 1
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19271 ]
      // 0ec: lload 8
      // 0ee: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: astore 31
      // 0f5: astore 30
      // 0f7: lload 25
      // 0f9: bipush 1
      // 0fa: anewarray 4
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19272 ]
      // 109: lload 8
      // 10b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: astore 32
      // 112: iload 2
      // 113: aload 30
      // 115: ifnull 12c
      // 118: ifeq 260
      // 11b: goto 122
      // 11e: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 121: athrow
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19273 ]
      // 125: lload 8
      // 127: invokedynamic ù (JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ifne 260
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19274 ]
      // 132: lload 8
      // 134: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: aload 30
      // 13b: ifnull 26a
      // 13e: goto 145
      // 141: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: ifnonnull 260
      // 148: goto 14f
      // 14b: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14e: athrow
      // 14f: dload 3
      // 150: aload 30
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19275 ]
      // 155: lload 8
      // 157: lcmp
      // 158: iflt 1be
      // 15b: ifnull 1a4
      // 15e: goto 165
      // 161: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 164: athrow
      // 165: dload 5
      // 167: lload 12
      // 169: bipush 3
      // 16a: anewarray 4
      // 16d: dup_x2
      // 16e: dup_x2
      // 16f: pop
      // 170: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 173: bipush 2
      // 174: swap
      // 175: aastore
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 17c: bipush 1
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x2
      // 180: dup_x2
      // 181: pop
      // 182: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 185: bipush 0
      // 186: swap
      // 187: aastore
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19276 ]
      // 18b: lload 8
      // 18d: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ifne 260
      // 195: goto 19c
      // 198: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19b: athrow
      // 19c: dload 3
      // 19d: goto 1a4
      // 1a0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a3: athrow
      // 1a4: lload 21
      // 1a6: dload 5
      // 1a8: bipush 3
      // 1a9: anewarray 4
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b2: bipush 2
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 1
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x2
      // 1bf: dup_x2
      // 1c0: pop
      // 1c1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c4: bipush 0
      // 1c5: swap
      // 1c6: aastore
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19277 ]
      // 1ca: lload 8
      // 1cc: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19278 ]
      // 1d4: lload 8
      // 1d6: lcmp
      // 1d7: iflt 26a
      // 1da: aload 30
      // 1dc: ifnull 26a
      // 1df: astore 33
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19279 ]
      // 1e4: lload 8
      // 1e6: lcmp
      // 1e7: iflt 22a
      // 1ea: aload 33
      // 1ec: ifnull 260
      // 1ef: aload 33
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19280 ]
      // 1f4: lload 8
      // 1f6: invokedynamic ¥ (Ljava/lang/String;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2145 ]
      // 1fe: dload 3
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19281 ]
      // 202: lload 8
      // 204: invokedynamic ¥ (DJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19282 ]
      // 20c: lload 8
      // 20e: lxor
      // 20f: dload 5
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19283 ]
      // 214: lload 8
      // 216: invokedynamic ¥ (DJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19284 ]
      // 223: lload 8
      // 225: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: aload 31
      // 22c: aload 33
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19285 ]
      // 231: lload 8
      // 233: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: checkcast [I
      // 23b: astore 34
      // 23d: dload 3
      // 23e: d2i
      // 23f: aload 34
      // 241: bipush 0
      // 242: iaload
      // 243: isub
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19286 ]
      // 247: lload 8
      // 249: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: dload 5
      // 250: d2i
      // 251: aload 34
      // 253: bipush 1
      // 254: iaload
      // 255: isub
      // 256: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19287 ]
      // 259: lload 8
      // 25b: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19288 ]
      // 263: lload 8
      // 265: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: aload 30
      // 26c: lload 8
      // 26e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19289 ]
      // 271: lcmp
      // 272: ifge 29b
      // 275: ifnull 28c
      // 278: ifnull 2d4
      // 27b: goto 282
      // 27e: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 281: athrow
      // 282: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19290 ]
      // 285: lload 8
      // 287: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: lload 14
      // 28e: bipush 2
      // 28f: anewarray 4
      // 292: dup_x2
      // 293: dup_x2
      // 294: pop
      // 295: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 298: bipush 1
      // 299: swap
      // 29a: aastore
      // 29b: dup_x1
      // 29c: swap
      // 29d: bipush 0
      // 29e: swap
      // 29f: aastore
      // 2a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19291 ]
      // 2a3: lload 8
      // 2a5: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19292 ]
      // 2ad: lload 8
      // 2af: lcmp
      // 2b0: iflt 2d5
      // 2b3: aload 30
      // 2b5: ifnull 2d5
      // 2b8: ifne 2d4
      // 2bb: goto 2c2
      // 2be: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c1: athrow
      // 2c2: aconst_null
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19293 ]
      // 2c6: lload 8
      // 2c8: invokedynamic ¥ (Ljava/lang/String;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: goto 2d4
      // 2d0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d3: athrow
      // 2d4: iload 2
      // 2d5: ifne 2ea
      // 2d8: aconst_null
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19294 ]
      // 2dc: lload 8
      // 2de: invokedynamic ¥ (Ljava/lang/String;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: goto 2ea
      // 2e6: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e9: athrow
      // 2ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19295 ]
      // 2ed: lload 8
      // 2ef: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: lload 8
      // 2f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19296 ]
      // 2f9: lcmp
      // 2fa: ifgt 37e
      // 2fd: aload 30
      // 2ff: ifnull 37e
      // 302: ifnull 374
      // 305: goto 30c
      // 308: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30b: athrow
      // 30c: iload 2
      // 30d: lload 8
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19297 ]
      // 312: lcmp
      // 313: ifgt 35a
      // 316: aload 30
      // 318: ifnull 35a
      // 31b: goto 322
      // 31e: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 321: athrow
      // 322: ifeq 374
      // 325: goto 32c
      // 328: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32b: athrow
      // 32c: dload 3
      // 32d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19298 ]
      // 330: lload 8
      // 332: invokedynamic ù (JJ)D bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: dsub
      // 338: dload 5
      // 33a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19299 ]
      // 33d: lload 8
      // 33f: invokedynamic ù (JJ)D bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: dsub
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19300 ]
      // 348: lload 8
      // 34a: invokedynamic é (DDJJ)D bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1873 ]
      // 352: dcmpl
      // 353: goto 35a
      // 356: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 359: athrow
      // 35a: aload 30
      // 35c: ifnull 36a
      // 35f: iflt 374
      // 362: goto 369
      // 365: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 368: athrow
      // 369: bipush 1
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19301 ]
      // 36d: lload 8
      // 36f: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19302 ]
      // 377: lload 8
      // 379: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: ifnull a40
      // 381: iload 2
      // 382: aload 30
      // 384: ifnull a41
      // 387: goto 38e
      // 38a: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38d: athrow
      // 38e: ifeq a40
      // 391: goto 398
      // 394: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 397: athrow
      // 398: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19303 ]
      // 39b: lload 8
      // 39d: invokedynamic ù (JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: aload 30
      // 3a4: ifnull a41
      // 3a7: goto 3ae
      // 3aa: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ad: athrow
      // 3ae: ifeq a40
      // 3b1: goto 3b8
      // 3b4: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b7: athrow
      // 3b8: aload 32
      // 3ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19304 ]
      // 3bd: lload 8
      // 3bf: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19305 ]
      // 3c7: lload 8
      // 3c9: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: checkcast [I
      // 3d1: astore 33
      // 3d3: aload 33
      // 3d5: aload 30
      // 3d7: ifnull 3e6
      // 3da: ifnull 3eb
      // 3dd: goto 3e4
      // 3e0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e3: athrow
      // 3e4: aload 33
      // 3e6: bipush 0
      // 3e7: iaload
      // 3e8: goto 3f9
      // 3eb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2146 ]
      // 3ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19306 ]
      // 3f1: lload 8
      // 3f3: lxor
      // 3f4: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: istore 34
      // 3fb: aload 33
      // 3fd: aload 30
      // 3ff: ifnull 40e
      // 402: ifnull 413
      // 405: goto 40c
      // 408: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40b: athrow
      // 40c: aload 33
      // 40e: bipush 1
      // 40f: iaload
      // 410: goto 421
      // 413: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2147 ]
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19307 ]
      // 419: lload 8
      // 41b: lxor
      // 41c: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: istore 35
      // 423: bipush 0
      // 424: iload 1
      // 425: iload 34
      // 427: isub
      // 428: dload 3
      // 429: d2i
      // 42a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19308 ]
      // 42d: lload 8
      // 42f: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: isub
      // 435: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19309 ]
      // 438: lload 8
      // 43a: invokedynamic é (IIJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19310 ]
      // 442: lload 8
      // 444: invokedynamic é (IIJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: istore 36
      // 44b: bipush 0
      // 44c: iload 7
      // 44e: iload 35
      // 450: isub
      // 451: dload 5
      // 453: d2i
      // 454: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19311 ]
      // 457: lload 8
      // 459: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45e: isub
      // 45f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19312 ]
      // 462: lload 8
      // 464: invokedynamic é (IIJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19313 ]
      // 46c: lload 8
      // 46e: invokedynamic é (IIJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 473: istore 37
      // 475: iload 36
      // 477: istore 38
      // 479: iload 37
      // 47b: istore 39
      // 47d: iload 1
      // 47e: bipush 2
      // 47f: idiv
      // 480: istore 40
      // 482: iload 7
      // 484: bipush 2
      // 485: idiv
      // 486: istore 41
      // 488: iload 36
      // 48a: iload 34
      // 48c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19314 ]
      // 48f: lload 8
      // 491: lcmp
      // 492: ifle 4b4
      // 495: bipush 2
      // 496: idiv
      // 497: iadd
      // 498: iload 40
      // 49a: aload 30
      // 49c: ifnull 500
      // 49f: isub
      // 4a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19315 ]
      // 4a3: lload 8
      // 4a5: lcmp
      // 4a6: iflt 4e3
      // 4a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19316 ]
      // 4ac: lload 8
      // 4ae: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b3: bipush 5
      // 4b4: if_icmpgt 4e1
      // 4b7: goto 4be
      // 4ba: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4bd: athrow
      // 4be: iload 40
      // 4c0: iload 34
      // 4c2: lload 8
      // 4c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19317 ]
      // 4c7: lcmp
      // 4c8: ifge 580
      // 4cb: bipush 2
      // 4cc: idiv
      // 4cd: isub
      // 4ce: istore 36
      // 4d0: aload 30
      // 4d2: iload 40
      // 4d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19318 ]
      // 4d7: lload 8
      // 4d9: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: ifnonnull 577
      // 4e1: iload 36
      // 4e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19319 ]
      // 4e6: lload 8
      // 4e8: lcmp
      // 4e9: iflt 544
      // 4ec: aload 30
      // 4ee: ifnull 544
      // 4f1: goto 4f8
      // 4f4: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f7: athrow
      // 4f8: bipush 5
      // 4f9: goto 500
      // 4fc: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4ff: athrow
      // 500: if_icmpgt 52c
      // 503: bipush 0
      // 504: lload 8
      // 506: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19320 ]
      // 509: lcmp
      // 50a: ifgt 581
      // 50d: istore 36
      // 50f: aload 30
      // 511: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2148 ]
      // 514: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19321 ]
      // 517: lload 8
      // 519: lxor
      // 51a: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19322 ]
      // 522: lload 8
      // 524: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: ifnonnull 577
      // 52c: iload 36
      // 52e: iload 34
      // 530: iadd
      // 531: iload 1
      // 532: isub
      // 533: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19323 ]
      // 536: lload 8
      // 538: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53d: goto 544
      // 540: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 543: athrow
      // 544: aload 30
      // 546: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19324 ]
      // 549: lload 8
      // 54b: lcmp
      // 54c: iflt 58d
      // 54f: ifnull 58b
      // 552: bipush 5
      // 553: lload 8
      // 555: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19325 ]
      // 558: lcmp
      // 559: ifgt 580
      // 55c: if_icmpgt 577
      // 55f: goto 566
      // 562: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 565: athrow
      // 566: iload 1
      // 567: iload 34
      // 569: isub
      // 56a: istore 36
      // 56c: iload 1
      // 56d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19326 ]
      // 570: lload 8
      // 572: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 577: iload 37
      // 579: iload 35
      // 57b: bipush 2
      // 57c: idiv
      // 57d: iadd
      // 57e: iload 41
      // 580: isub
      // 581: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19327 ]
      // 584: lload 8
      // 586: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: aload 30
      // 58d: lload 8
      // 58f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19328 ]
      // 592: lcmp
      // 593: ifgt 5d2
      // 596: ifnull 5d0
      // 599: bipush 5
      // 59a: if_icmpgt 5c7
      // 59d: goto 5a4
      // 5a0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a3: athrow
      // 5a4: iload 41
      // 5a6: iload 35
      // 5a8: bipush 2
      // 5a9: idiv
      // 5aa: isub
      // 5ab: istore 37
      // 5ad: aload 30
      // 5af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19329 ]
      // 5b2: lload 8
      // 5b4: lcmp
      // 5b5: iflt 676
      // 5b8: iload 41
      // 5ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19330 ]
      // 5bd: lload 8
      // 5bf: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c4: ifnonnull 667
      // 5c7: iload 37
      // 5c9: goto 5d0
      // 5cc: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5cf: athrow
      // 5d0: aload 30
      // 5d2: ifnull 640
      // 5d5: bipush 5
      // 5d6: lload 8
      // 5d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19331 ]
      // 5db: lcmp
      // 5dc: ifge 622
      // 5df: if_icmpgt 612
      // 5e2: goto 5e9
      // 5e5: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e8: athrow
      // 5e9: bipush 0
      // 5ea: istore 37
      // 5ec: aload 30
      // 5ee: lload 8
      // 5f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19332 ]
      // 5f3: lcmp
      // 5f4: ifge 676
      // 5f7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2149 ]
      // 5fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19333 ]
      // 5fd: lload 8
      // 5ff: lxor
      // 600: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 605: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19334 ]
      // 608: lload 8
      // 60a: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: ifnonnull 667
      // 612: iload 37
      // 614: lload 8
      // 616: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19335 ]
      // 619: lcmp
      // 61a: ifge 65d
      // 61d: iload 35
      // 61f: iadd
      // 620: iload 7
      // 622: aload 30
      // 624: ifnull 658
      // 627: goto 62e
      // 62a: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 62d: athrow
      // 62e: isub
      // 62f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19336 ]
      // 632: lload 8
      // 634: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 639: goto 640
      // 63c: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 63f: athrow
      // 640: bipush 5
      // 641: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19337 ]
      // 644: lload 8
      // 646: lcmp
      // 647: iflt 651
      // 64a: if_icmpgt 667
      // 64d: iload 7
      // 64f: iload 35
      // 651: goto 658
      // 654: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 657: athrow
      // 658: isub
      // 659: istore 37
      // 65b: iload 7
      // 65d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19338 ]
      // 660: lload 8
      // 662: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 667: lload 23
      // 669: bipush 1
      // 66a: anewarray 4
      // 66d: dup_x2
      // 66e: dup_x2
      // 66f: pop
      // 670: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 673: bipush 0
      // 674: swap
      // 675: aastore
      // 676: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19339 ]
      // 679: lload 8
      // 67b: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19340 ]
      // 683: lload 8
      // 685: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68a: astore 42
      // 68c: aload 42
      // 68e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19341 ]
      // 691: lload 8
      // 693: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 698: ifeq 946
      // 69b: aload 42
      // 69d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19342 ]
      // 6a0: lload 8
      // 6a2: invokedynamic ß (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a7: checkcast java/lang/String
      // 6aa: astore 43
      // 6ac: lload 8
      // 6ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19343 ]
      // 6b1: lcmp
      // 6b2: ifge 946
      // 6b5: aload 43
      // 6b7: aload 30
      // 6b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19344 ]
      // 6bc: lload 8
      // 6be: lcmp
      // 6bf: ifle 6c7
      // 6c2: ifnull a02
      // 6c5: aload 30
      // 6c7: ifnull 704
      // 6ca: goto 6d1
      // 6cd: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d0: athrow
      // 6d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19345 ]
      // 6d4: lload 8
      // 6d6: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19346 ]
      // 6de: lload 8
      // 6e0: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e5: ifeq 6f6
      // 6e8: goto 6ef
      // 6eb: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6ee: athrow
      // 6ef: goto 68c
      // 6f2: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f5: athrow
      // 6f6: aload 31
      // 6f8: aload 43
      // 6fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19347 ]
      // 6fd: lload 8
      // 6ff: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 704: checkcast [I
      // 707: astore 44
      // 709: aload 32
      // 70b: aload 43
      // 70d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19348 ]
      // 710: lload 8
      // 712: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 717: checkcast [I
      // 71a: astore 45
      // 71c: aload 44
      // 71e: aload 30
      // 720: ifnull 72f
      // 723: ifnull 68c
      // 726: goto 72d
      // 729: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72c: athrow
      // 72d: aload 45
      // 72f: ifnonnull 735
      // 732: goto 68c
      // 735: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19349 ]
      // 738: lload 8
      // 73a: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73f: aload 30
      // 741: ifnull 81c
      // 744: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2150 ]
      // 747: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19350 ]
      // 74a: lload 8
      // 74c: lxor
      // 74d: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 752: if_icmpne 812
      // 755: goto 75c
      // 758: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75b: athrow
      // 75c: iload 36
      // 75e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19351 ]
      // 761: lload 8
      // 763: lcmp
      // 764: ifle 7d8
      // 767: aload 30
      // 769: ifnull 7d8
      // 76c: goto 773
      // 76f: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 772: athrow
      // 773: aload 44
      // 775: bipush 0
      // 776: iaload
      // 777: isub
      // 778: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19352 ]
      // 77b: lload 8
      // 77d: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 782: lload 8
      // 784: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19353 ]
      // 787: lcmp
      // 788: ifgt 7d1
      // 78b: bipush 5
      // 78c: if_icmpgt 7b8
      // 78f: goto 796
      // 792: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 795: athrow
      // 796: aload 44
      // 798: bipush 0
      // 799: iaload
      // 79a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19354 ]
      // 79d: lload 8
      // 79f: lcmp
      // 7a0: iflt 7d1
      // 7a3: istore 36
      // 7a5: aload 30
      // 7a7: aload 44
      // 7a9: bipush 0
      // 7aa: iaload
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19355 ]
      // 7ae: lload 8
      // 7b0: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b5: ifnonnull 812
      // 7b8: iload 36
      // 7ba: iload 34
      // 7bc: iadd
      // 7bd: aload 44
      // 7bf: bipush 0
      // 7c0: iaload
      // 7c1: aload 45
      // 7c3: bipush 0
      // 7c4: iaload
      // 7c5: iadd
      // 7c6: isub
      // 7c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19356 ]
      // 7ca: lload 8
      // 7cc: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d1: goto 7d8
      // 7d4: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d7: athrow
      // 7d8: aload 30
      // 7da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19357 ]
      // 7dd: lload 8
      // 7df: lcmp
      // 7e0: ifle 81e
      // 7e3: ifnull 81c
      // 7e6: bipush 5
      // 7e7: if_icmpgt 812
      // 7ea: goto 7f1
      // 7ed: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f0: athrow
      // 7f1: aload 44
      // 7f3: bipush 0
      // 7f4: iaload
      // 7f5: aload 45
      // 7f7: bipush 0
      // 7f8: iaload
      // 7f9: iadd
      // 7fa: iload 34
      // 7fc: isub
      // 7fd: istore 36
      // 7ff: aload 44
      // 801: bipush 0
      // 802: iaload
      // 803: aload 45
      // 805: bipush 0
      // 806: iaload
      // 807: iadd
      // 808: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19358 ]
      // 80b: lload 8
      // 80d: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 812: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19359 ]
      // 815: lload 8
      // 817: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81c: aload 30
      // 81e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19360 ]
      // 821: lload 8
      // 823: lcmp
      // 824: iflt 904
      // 827: ifnull 902
      // 82a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2151 ]
      // 82d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19361 ]
      // 830: lload 8
      // 832: lxor
      // 833: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 838: if_icmpne 8f8
      // 83b: goto 842
      // 83e: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 841: athrow
      // 842: iload 37
      // 844: aload 44
      // 846: bipush 1
      // 847: iaload
      // 848: lload 8
      // 84a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19362 ]
      // 84d: lcmp
      // 84e: ifge 8cb
      // 851: isub
      // 852: aload 30
      // 854: ifnull 8ca
      // 857: goto 85e
      // 85a: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 85d: athrow
      // 85e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19363 ]
      // 861: lload 8
      // 863: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 868: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19364 ]
      // 86b: lload 8
      // 86d: lcmp
      // 86e: iflt 8a3
      // 871: bipush 5
      // 872: if_icmpgt 89e
      // 875: goto 87c
      // 878: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87b: athrow
      // 87c: aload 44
      // 87e: bipush 1
      // 87f: iaload
      // 880: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19365 ]
      // 883: lload 8
      // 885: lcmp
      // 886: iflt 8a3
      // 889: istore 37
      // 88b: aload 30
      // 88d: aload 44
      // 88f: bipush 1
      // 890: iaload
      // 891: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19366 ]
      // 894: lload 8
      // 896: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89b: ifnonnull 8f8
      // 89e: iload 37
      // 8a0: iload 35
      // 8a2: iadd
      // 8a3: aload 44
      // 8a5: bipush 1
      // 8a6: iaload
      // 8a7: aload 45
      // 8a9: bipush 1
      // 8aa: iaload
      // 8ab: iadd
      // 8ac: aload 30
      // 8ae: ifnull 91c
      // 8b1: goto 8b8
      // 8b4: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8b7: athrow
      // 8b8: isub
      // 8b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19367 ]
      // 8bc: lload 8
      // 8be: invokedynamic é (IJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c3: goto 8ca
      // 8c6: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c9: athrow
      // 8ca: bipush 5
      // 8cb: lload 8
      // 8cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19368 ]
      // 8d0: lcmp
      // 8d1: ifge 8ed
      // 8d4: if_icmpgt 8f8
      // 8d7: aload 44
      // 8d9: bipush 1
      // 8da: iaload
      // 8db: aload 45
      // 8dd: bipush 1
      // 8de: iaload
      // 8df: iadd
      // 8e0: iload 35
      // 8e2: isub
      // 8e3: istore 37
      // 8e5: aload 44
      // 8e7: bipush 1
      // 8e8: iaload
      // 8e9: aload 45
      // 8eb: bipush 1
      // 8ec: iaload
      // 8ed: iadd
      // 8ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19369 ]
      // 8f1: lload 8
      // 8f3: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19370 ]
      // 8fb: lload 8
      // 8fd: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 902: aload 30
      // 904: ifnull 929
      // 907: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2152 ]
      // 90a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19371 ]
      // 90d: lload 8
      // 90f: lxor
      // 910: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 915: goto 91c
      // 918: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91b: athrow
      // 91c: if_icmpeq 941
      // 91f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19372 ]
      // 922: lload 8
      // 924: invokedynamic ù (JJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 929: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2153 ]
      // 92c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19373 ]
      // 92f: lload 8
      // 931: lxor
      // 932: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 937: if_icmpeq 941
      // 93a: goto 946
      // 93d: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 940: athrow
      // 941: aload 30
      // 943: ifnonnull 68c
      // 946: iload 36
      // 948: aload 30
      // 94a: ifnull 999
      // 94d: iflt 987
      // 950: goto 957
      // 953: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 956: athrow
      // 957: iload 36
      // 959: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19374 ]
      // 95c: lload 8
      // 95e: lcmp
      // 95f: iflt 9a5
      // 962: aload 30
      // 964: ifnull 9a5
      // 967: goto 96e
      // 96a: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 96d: athrow
      // 96e: bipush 0
      // 96f: iload 1
      // 970: iload 34
      // 972: isub
      // 973: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19375 ]
      // 976: lload 8
      // 978: invokedynamic é (IIJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97d: if_icmple 9a3
      // 980: goto 987
      // 983: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 986: athrow
      // 987: iload 38
      // 989: istore 36
      // 98b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2154 ]
      // 98e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19376 ]
      // 991: lload 8
      // 993: lxor
      // 994: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 999: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19377 ]
      // 99c: lload 8
      // 99e: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a3: iload 37
      // 9a5: aload 30
      // 9a7: ifnull 9ee
      // 9aa: iflt 9dc
      // 9ad: goto 9b4
      // 9b0: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9b3: athrow
      // 9b4: iload 37
      // 9b6: aload 30
      // 9b8: ifnull 9ee
      // 9bb: goto 9c2
      // 9be: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9c1: athrow
      // 9c2: bipush 0
      // 9c3: iload 7
      // 9c5: iload 35
      // 9c7: isub
      // 9c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19378 ]
      // 9cb: lload 8
      // 9cd: invokedynamic é (IIJJ)I bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d2: if_icmple 9f8
      // 9d5: goto 9dc
      // 9d8: invokestatic dev/krypton/42.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9db: athrow
      // 9dc: iload 39
      // 9de: istore 37
      // 9e0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2155 ]
      // 9e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19379 ]
      // 9e6: lload 8
      // 9e8: lxor
      // 9e9: invokedynamic z (IJ)I bsm=dev/krypton/42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19380 ]
      // 9f1: lload 8
      // 9f3: invokedynamic ¥ (IJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19381 ]
      // 9fb: lload 8
      // 9fd: invokedynamic ù (JJ)Ljava/lang/String; bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a02: iload 36
      // a04: iload 37
      // a06: istore 27
      // a08: istore 28
      // a0a: astore 29
      // a0c: lload 19
      // a0e: aload 29
      // a10: iload 28
      // a12: iload 27
      // a14: bipush 4
      // a15: anewarray 4
      // a18: dup_x1
      // a19: swap
      // a1a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a1d: bipush 3
      // a1e: swap
      // a1f: aastore
      // a20: dup_x1
      // a21: swap
      // a22: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a25: bipush 2
      // a26: swap
      // a27: aastore
      // a28: dup_x1
      // a29: swap
      // a2a: bipush 1
      // a2b: swap
      // a2c: aastore
      // a2d: dup_x2
      // a2e: dup_x2
      // a2f: pop
      // a30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a33: bipush 0
      // a34: swap
      // a35: aastore
      // a36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19382 ]
      // a39: lload 8
      // a3b: invokedynamic é (Ljava/lang/Object;JJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a40: iload 2
      // a41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 19383 ]
      // a44: lload 8
      // a46: invokedynamic ¥ (ZJJ)V bsm=dev/krypton/42.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4b: return
   }

   static {
      long var11 = a ^ 78706932355739L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[14];
      int var3 = 0;
      String var4 = "ü¬¸\u0010²X\u00828Yª«\u009a_Q\u0091\u0083\u0095æ«gþ\u008anÅr´Æl|´î¯\u008eßrkÌ3.*\u008bå\u0080Ú]´i\u0014¹Öm£gÈD\u000e\u008az4æ'T\u00819æ¡b\u008e\u0095ÓÚ~\u008fùÐ½\b\u009dÊ\u000b\u001dÌÕ\bäÚUgÅ2\u0082Ö8'ÃË";
      int var5 = "ü¬¸\u0010²X\u00828Yª«\u009a_Q\u0091\u0083\u0095æ«gþ\u008anÅr´Æl|´î¯\u008eßrkÌ3.*\u008bå\u0080Ú]´i\u0014¹Öm£gÈD\u000e\u008az4æ'T\u00819æ¡b\u008e\u0095ÓÚ~\u008fùÐ½\b\u009dÊ\u000b\u001dÌÕ\bäÚUgÅ2\u0082Ö8'ÃË"
         .length();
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
                     c = new Integer[14];
                     1 = a<"z">(11367, var11 ^ 2247474938829975432L);
                     3 = a<"z">(12603, var11 ^ 1879206755445682903L);
                     b<"¥">(a<"z">(17488, 2902507816239450043L ^ var11), -132763367023179308L, var11);
                     b<"¥">(a<"z">(17488, 2902507816239450043L ^ var11), -127097820777369587L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "M9Ð\u009f·Ù`\u0085Ø\u0082D\u009bTÞ\u008a\u0005";
                  var5 = "M9Ð\u009f·Ù`\u0085Ø\u0082D\u009bTÞ\u008a\u0005".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",19384>()) ^ (int)Constants.ci<"c",2156>();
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
                  Cipher.getInstance((String)Constants.cs<"c",10377>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",10378>()),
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
            throw new RuntimeException((String)Constants.cs<"c",10379>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2157>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2158>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2159>()) << 8
            | var10[7] & (int)Constants.ci<"c",2160>();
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
            (String)Constants.cs<"c",10380>() + (String)Constants.cs<"c",10381>() + var1 + (String)Constants.cs<"c",10382>() + var2.toString(), var5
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
               case 0 -> 50;
               case 1 -> 46;
               case 2 -> 7;
               case 3 -> 13;
               case 4 -> 31;
               case 5 -> 22;
               case 6 -> 53;
               case 7 -> 52;
               case 8 -> 60;
               case 9 -> 19;
               case 10 -> 12;
               case 11 -> 28;
               case 12 -> 24;
               case 13 -> 29;
               case 14 -> 54;
               case 15 -> 2;
               case 16 -> 38;
               case 17 -> 35;
               case 18 -> 34;
               case 19 -> 18;
               case 20 -> 57;
               case 21 -> 32;
               case 22 -> 15;
               case 23 -> 62;
               case 24 -> 45;
               case 25 -> 16;
               case 26 -> 1;
               case 27 -> 61;
               case 28 -> 63;
               case 29 -> 3;
               case 30 -> 58;
               case 31 -> 51;
               case 32 -> 27;
               case 33 -> 21;
               case 34 -> 6;
               case 35 -> 33;
               case 36 -> 56;
               case 37 -> 5;
               case 38 -> 44;
               case 39 -> 42;
               case 40 -> 25;
               case 41 -> 59;
               case 42 -> 4;
               case 43 -> 49;
               case 44 -> 9;
               case 45 -> 10;
               case 46 -> 17;
               case 47 -> 20;
               case 48 -> 0;
               case 49 -> 48;
               case 50 -> 55;
               case 51 -> 11;
               case 52 -> 23;
               case 53 -> 8;
               case 54 -> 14;
               case 55 -> 39;
               case 56 -> 36;
               case 57 -> 47;
               case 58 -> 26;
               case 59 -> 43;
               case 60 -> 41;
               case 61 -> 40;
               case 62 -> 37;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",10383>();
      var10000[1] = (String)Constants.cs<"c",10384>();
      var10000[2] = boolean.class;
      f[2] = (String)Constants.cs<"c",10385>();
      var10000[3] = (String)Constants.cs<"c",10386>();
      var10000[4] = (String)Constants.cs<"c",10387>();
      var10000[5] = (String)Constants.cs<"c",10388>();
      var10000[6] = int.class;
      f[6] = (String)Constants.cs<"c",10389>();
      var10000[7] = (String)Constants.cs<"c",10390>();
      var10000[8] = (String)Constants.cs<"c",10391>();
      var10000[9] = (String)Constants.cs<"c",10392>();
      var10000[10] = (String)Constants.cs<"c",10393>();
      var10000[11] = (String)Constants.cs<"c",10394>();
      var10000[12] = (String)Constants.cs<"c",10395>();
      var10000[13] = (String)Constants.cs<"c",10396>();
      var10000[14] = void.class;
      f[14] = (String)Constants.cs<"c",10397>();
      var10000[15] = (String)Constants.cs<"c",10398>();
      var10000[16] = (String)Constants.cs<"c",10399>();
      var10000[17] = (String)Constants.cs<"c",10400>();
      var10000[18] = (String)Constants.cs<"c",10401>();
      var10000[19] = (String)Constants.cs<"c",10402>();
      var10000[20] = (String)Constants.cs<"c",10403>();
      var10000[21] = (String)Constants.cs<"c",10404>();
      var10000[22] = (String)Constants.cs<"c",10405>();
      var10000[23] = double.class;
      f[23] = (String)Constants.cs<"c",10406>();
      var10000[24] = (String)Constants.cs<"c",10407>();
      var10000[25] = (String)Constants.cs<"c",10408>();
      var10000[26] = (String)Constants.cs<"c",10409>();
      var10000[27] = (String)Constants.cs<"c",10410>();
      var10000[28] = (String)Constants.cs<"c",10411>();
      var10000[29] = (String)Constants.cs<"c",10412>();
      var10000[30] = (String)Constants.cs<"c",10413>();
      var10000[31] = (String)Constants.cs<"c",10414>();
      var10000[32] = (String)Constants.cs<"c",10415>();
      var10000[33] = (String)Constants.cs<"c",10416>();
      var10000[34] = (String)Constants.cs<"c",10417>();
      var10000[35] = (String)Constants.cs<"c",10418>();
      var10000[36] = (String)Constants.cs<"c",10419>();
      var10000[37] = (String)Constants.cs<"c",10420>();
      var10000[38] = (String)Constants.cs<"c",10421>();
      var10000[39] = (String)Constants.cs<"c",10422>();
      var10000[40] = long.class;
      f[40] = (String)Constants.cs<"c",10423>();
      var10000[41] = (String)Constants.cs<"c",10424>();
      var10000[42] = (String)Constants.cs<"c",10425>();
      var10000[43] = (String)Constants.cs<"c",10426>();
      var10000[44] = (String)Constants.cs<"c",10427>();
      var10000[45] = (String)Constants.cs<"c",10428>();
      var10000[46] = (String)Constants.cs<"c",10429>();
      var10000[47] = (String)Constants.cs<"c",10430>();
      var10000[48] = (String)Constants.cs<"c",10431>();
      var10000[49] = (String)Constants.cs<"c",10432>();
      var10000[50] = (String)Constants.cs<"c",10433>();
      var10000[51] = (String)Constants.cs<"c",10434>();
      var10000[52] = (String)Constants.cs<"c",10435>();
      var10000[53] = (String)Constants.cs<"c",10436>();
      var10000[54] = (String)Constants.cs<"c",10437>();
      var10000[55] = (String)Constants.cs<"c",10438>();
      var10000[56] = (String)Constants.cs<"c",10439>();
      var10000[57] = (String)Constants.cs<"c",10440>();
      var10000[58] = (String)Constants.cs<"c",10441>();
      var10000[59] = (String)Constants.cs<"c",10442>();
      var10000[60] = (String)Constants.cs<"c",10443>();
      var10000[61] = (String)Constants.cs<"c",10444>();
      var10000[62] = (String)Constants.cs<"c",10445>();
      var10000[63] = (String)Constants.cs<"c",10446>();
      var10000[64] = (String)Constants.cs<"c",10447>();
      var10000[65] = (String)Constants.cs<"c",10448>();
      var10000[66] = (String)Constants.cs<"c",10449>();
      var10000[67] = (String)Constants.cs<"c",10450>();
      var10000[68] = (String)Constants.cs<"c",10451>();
      var10000[69] = (String)Constants.cs<"c",10452>();
      var10000[70] = (String)Constants.cs<"c",10453>();
      var10000[71] = (String)Constants.cs<"c",10454>();
      var10000[72] = (String)Constants.cs<"c",10455>();
      var10000[73] = (String)Constants.cs<"c",10456>();
      var10000[74] = (String)Constants.cs<"c",10457>();
      var10000[75] = (String)Constants.cs<"c",10458>();
      var10000[76] = (String)Constants.cs<"c",10459>();
      var10000[77] = (String)Constants.cs<"c",10460>();
      var10000[78] = (String)Constants.cs<"c",10461>();
      var10000[79] = (String)Constants.cs<"c",10462>();
      var10000[80] = (String)Constants.cs<"c",10463>();
      var10000[81] = (String)Constants.cs<"c",10464>();
      var10000[82] = (String)Constants.cs<"c",10465>();
      var10000[83] = (String)Constants.cs<"c",10466>();
      var10000[84] = (String)Constants.cs<"c",10467>();
      var10000[85] = (String)Constants.cs<"c",10468>();
      var10000[86] = (String)Constants.cs<"c",10469>();
      var10000[87] = (String)Constants.cs<"c",10470>();
      var10000[88] = (String)Constants.cs<"c",10471>();
      var10000[89] = (String)Constants.cs<"c",10472>();
      var10000[90] = (String)Constants.cs<"c",10473>();
      var10000[91] = (String)Constants.cs<"c",10474>();
      var10000[92] = (String)Constants.cs<"c",10475>();
      var10000[93] = (String)Constants.cs<"c",10476>();
      var10000[94] = (String)Constants.cs<"c",10477>();
      var10000[95] = (String)Constants.cs<"c",10478>();
      var10000[96] = (String)Constants.cs<"c",10479>();
      var10000[97] = (String)Constants.cs<"c",10480>();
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

            if (var12.getName().equals((String)Constants.cs<"c",10481>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",10482>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",19385>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",10483>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",19386>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",10484>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",10485>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",10486>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",19387>(), 0L);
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
         if (var8 != 'J' && var8 != 205 && var8 != 249 && var8 != 165) {
            var11 = d(var4, var6);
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
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",10487>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",10488>()))
            .append((String)Constants.cs<"c",10489>())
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
            (String)Constants.cs<"c",10490>() + (String)Constants.cs<"c",10491>() + var1 + (String)Constants.cs<"c",10492>() + var2.toString(), var5
         );
      }
   }
}
