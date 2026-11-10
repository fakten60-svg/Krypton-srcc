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
import net.minecraft.class_2680;

public class 7M {
   private static final long a = dev.krypton.d.a(-7139935623163247301L, 2200542103755021467L, MethodHandles.lookup().lookupClass()).a(42614128646878L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[35];
   private static final String[] f = new String[35];

   private _M/* $VF was: 7M*/() {
   }

   public static boolean _/* $VF was: 3*/(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      return b<"º">(
         b<"º">(
            (class_2680)var0[1],
            b<"ë">(b<"s">((long)Constants.cl<"c",43428>(), var2), (long)Constants.cl<"c",43429>(), var2),
            b<"s">((long)Constants.cl<"c",43430>(), var2),
            (long)Constants.cl<"c",43431>(),
            var2
         ),
         (long)Constants.cl<"c",43432>(),
         var2
      );
   }

   public static boolean _/* $VF was: 8*/(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 3
      // 015: dup
      // 016: bipush 2
      // 017: aaload
      // 018: checkcast java/lang/Long
      // 01b: invokevirtual java/lang/Long.longValue ()J
      // 01e: lstore 5
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast dev/krypton/6Z
      // 026: astore 1
      // 027: dup
      // 028: bipush 3
      // 029: aaload
      // 02a: checkcast java/lang/Integer
      // 02d: invokevirtual java/lang/Integer.intValue ()I
      // 030: istore 4
      // 032: pop
      // 033: getstatic dev/krypton/7M.a J
      // 036: lload 5
      // 038: lxor
      // 039: lstore 5
      // 03b: lload 5
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43433 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43434 ]
      // 045: land
      // 046: lstore 7
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43435 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43436 ]
      // 050: land
      // 051: lstore 9
      // 053: pop2
      // 054: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 057: astore 11
      // 059: aload 1
      // 05a: aload 11
      // 05c: ifnull 0c5
      // 05f: iload 2
      // 060: iload 4
      // 062: lload 7
      // 064: iload 3
      // 065: bipush 4
      // 066: anewarray 4
      // 069: dup_x1
      // 06a: swap
      // 06b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06e: bipush 3
      // 06f: swap
      // 070: aastore
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 077: bipush 2
      // 078: swap
      // 079: aastore
      // 07a: dup_x1
      // 07b: swap
      // 07c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07f: bipush 1
      // 080: swap
      // 081: aastore
      // 082: dup_x1
      // 083: swap
      // 084: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43437 ]
      // 08d: lload 5
      // 08f: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: lload 9
      // 096: dup2_x1
      // 097: pop2
      // 098: bipush 2
      // 099: anewarray 4
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 1
      // 09f: swap
      // 0a0: aastore
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43438 ]
      // 0ad: lload 5
      // 0af: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ifne 0c4
      // 0b7: goto 0be
      // 0ba: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bd: athrow
      // 0be: bipush 0
      // 0bf: ireturn
      // 0c0: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c3: athrow
      // 0c4: aload 1
      // 0c5: iload 2
      // 0c6: bipush 1
      // 0c7: isub
      // 0c8: iload 4
      // 0ca: iload 3
      // 0cb: lload 5
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43439 ]
      // 0d0: lcmp
      // 0d1: ifgt 159
      // 0d4: aload 11
      // 0d6: ifnull 159
      // 0d9: lload 7
      // 0db: dup2_x1
      // 0dc: pop2
      // 0dd: bipush 4
      // 0de: anewarray 4
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 3
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x2
      // 0ea: dup_x2
      // 0eb: pop
      // 0ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ef: bipush 2
      // 0f0: swap
      // 0f1: aastore
      // 0f2: dup_x1
      // 0f3: swap
      // 0f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ff: bipush 0
      // 100: swap
      // 101: aastore
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43440 ]
      // 105: lload 5
      // 107: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: lload 9
      // 10e: dup2_x1
      // 10f: pop2
      // 110: bipush 2
      // 111: anewarray 4
      // 114: dup_x1
      // 115: swap
      // 116: bipush 1
      // 117: swap
      // 118: aastore
      // 119: dup_x2
      // 11a: dup_x2
      // 11b: pop
      // 11c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11f: bipush 0
      // 120: swap
      // 121: aastore
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43441 ]
      // 125: lload 5
      // 127: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ifne 29c
      // 12f: goto 136
      // 132: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 135: athrow
      // 136: aload 1
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43442 ]
      // 13a: lload 5
      // 13c: lcmp
      // 13d: iflt 1b7
      // 140: aload 11
      // 142: ifnull 1b7
      // 145: goto 14c
      // 148: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14b: athrow
      // 14c: iload 2
      // 14d: bipush 1
      // 14e: iadd
      // 14f: iload 4
      // 151: iload 3
      // 152: goto 159
      // 155: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 158: athrow
      // 159: lload 7
      // 15b: dup2_x1
      // 15c: pop2
      // 15d: bipush 4
      // 15e: anewarray 4
      // 161: dup_x1
      // 162: swap
      // 163: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 166: bipush 3
      // 167: swap
      // 168: aastore
      // 169: dup_x2
      // 16a: dup_x2
      // 16b: pop
      // 16c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16f: bipush 2
      // 170: swap
      // 171: aastore
      // 172: dup_x1
      // 173: swap
      // 174: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 177: bipush 1
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17f: bipush 0
      // 180: swap
      // 181: aastore
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43443 ]
      // 185: lload 5
      // 187: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: lload 9
      // 18e: dup2_x1
      // 18f: pop2
      // 190: bipush 2
      // 191: anewarray 4
      // 194: dup_x1
      // 195: swap
      // 196: bipush 1
      // 197: swap
      // 198: aastore
      // 199: dup_x2
      // 19a: dup_x2
      // 19b: pop
      // 19c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19f: bipush 0
      // 1a0: swap
      // 1a1: aastore
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43444 ]
      // 1a5: lload 5
      // 1a7: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ifne 29c
      // 1af: aload 1
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b6: athrow
      // 1b7: iload 2
      // 1b8: iload 4
      // 1ba: iload 3
      // 1bb: lload 5
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43445 ]
      // 1c0: lcmp
      // 1c1: ifgt 236
      // 1c4: bipush 1
      // 1c5: isub
      // 1c6: aload 11
      // 1c8: ifnull 236
      // 1cb: lload 7
      // 1cd: dup2_x1
      // 1ce: pop2
      // 1cf: bipush 4
      // 1d0: anewarray 4
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d8: bipush 3
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e1: bipush 2
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e9: bipush 1
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x1
      // 1ed: swap
      // 1ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f1: bipush 0
      // 1f2: swap
      // 1f3: aastore
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43446 ]
      // 1f7: lload 5
      // 1f9: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: lload 9
      // 200: dup2_x1
      // 201: pop2
      // 202: bipush 2
      // 203: anewarray 4
      // 206: dup_x1
      // 207: swap
      // 208: bipush 1
      // 209: swap
      // 20a: aastore
      // 20b: dup_x2
      // 20c: dup_x2
      // 20d: pop
      // 20e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 211: bipush 0
      // 212: swap
      // 213: aastore
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43447 ]
      // 217: lload 5
      // 219: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ifne 29c
      // 221: goto 228
      // 224: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 227: athrow
      // 228: aload 1
      // 229: iload 2
      // 22a: iload 4
      // 22c: iload 3
      // 22d: bipush 1
      // 22e: iadd
      // 22f: goto 236
      // 232: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 235: athrow
      // 236: lload 7
      // 238: dup2_x1
      // 239: pop2
      // 23a: bipush 4
      // 23b: anewarray 4
      // 23e: dup_x1
      // 23f: swap
      // 240: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 243: bipush 3
      // 244: swap
      // 245: aastore
      // 246: dup_x2
      // 247: dup_x2
      // 248: pop
      // 249: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24c: bipush 2
      // 24d: swap
      // 24e: aastore
      // 24f: dup_x1
      // 250: swap
      // 251: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 254: bipush 1
      // 255: swap
      // 256: aastore
      // 257: dup_x1
      // 258: swap
      // 259: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25c: bipush 0
      // 25d: swap
      // 25e: aastore
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43448 ]
      // 262: lload 5
      // 264: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: lload 9
      // 26b: dup2_x1
      // 26c: pop2
      // 26d: bipush 2
      // 26e: anewarray 4
      // 271: dup_x1
      // 272: swap
      // 273: bipush 1
      // 274: swap
      // 275: aastore
      // 276: dup_x2
      // 277: dup_x2
      // 278: pop
      // 279: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 27c: bipush 0
      // 27d: swap
      // 27e: aastore
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43449 ]
      // 282: lload 5
      // 284: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: aload 11
      // 28b: ifnull 299
      // 28e: ifne 29c
      // 291: goto 298
      // 294: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 297: athrow
      // 298: bipush 1
      // 299: goto 29d
      // 29c: bipush 0
      // 29d: ireturn
   }

   public static boolean _/* $VF was: 7*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 1
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 2
      // 020: dup
      // 021: bipush 2
      // 022: aaload
      // 023: checkcast java/lang/Long
      // 026: invokevirtual java/lang/Long.longValue ()J
      // 029: lstore 5
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast dev/krypton/6Z
      // 031: astore 3
      // 032: pop
      // 033: getstatic dev/krypton/7M.a J
      // 036: lload 5
      // 038: lxor
      // 039: lstore 5
      // 03b: lload 5
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43450 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43451 ]
      // 045: land
      // 046: lstore 7
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43452 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43453 ]
      // 050: land
      // 051: lstore 9
      // 053: pop2
      // 054: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 057: astore 11
      // 059: aload 3
      // 05a: iload 2
      // 05b: aload 11
      // 05d: ifnull 0d1
      // 060: iload 1
      // 061: lload 5
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43454 ]
      // 066: lcmp
      // 067: ifge 0d0
      // 06a: lload 7
      // 06c: iload 4
      // 06e: bipush 4
      // 06f: anewarray 4
      // 072: dup_x1
      // 073: swap
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: bipush 3
      // 078: swap
      // 079: aastore
      // 07a: dup_x2
      // 07b: dup_x2
      // 07c: pop
      // 07d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 080: bipush 2
      // 081: swap
      // 082: aastore
      // 083: dup_x1
      // 084: swap
      // 085: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 088: bipush 1
      // 089: swap
      // 08a: aastore
      // 08b: dup_x1
      // 08c: swap
      // 08d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 090: bipush 0
      // 091: swap
      // 092: aastore
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43455 ]
      // 096: lload 5
      // 098: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: lload 9
      // 09f: dup2_x1
      // 0a0: pop2
      // 0a1: bipush 2
      // 0a2: anewarray 4
      // 0a5: dup_x1
      // 0a6: swap
      // 0a7: bipush 1
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x2
      // 0ab: dup_x2
      // 0ac: pop
      // 0ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b0: bipush 0
      // 0b1: swap
      // 0b2: aastore
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43456 ]
      // 0b6: lload 5
      // 0b8: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ifne 0cd
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c6: athrow
      // 0c7: bipush 0
      // 0c8: ireturn
      // 0c9: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: aload 3
      // 0ce: iload 2
      // 0cf: bipush 1
      // 0d0: iadd
      // 0d1: aload 11
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43457 ]
      // 0d6: lload 5
      // 0d8: lcmp
      // 0d9: iflt 187
      // 0dc: ifnull 15c
      // 0df: iload 1
      // 0e0: lload 7
      // 0e2: iload 4
      // 0e4: bipush 4
      // 0e5: anewarray 4
      // 0e8: dup_x1
      // 0e9: swap
      // 0ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ed: bipush 3
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x2
      // 0f1: dup_x2
      // 0f2: pop
      // 0f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f6: bipush 2
      // 0f7: swap
      // 0f8: aastore
      // 0f9: dup_x1
      // 0fa: swap
      // 0fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fe: bipush 1
      // 0ff: swap
      // 100: aastore
      // 101: dup_x1
      // 102: swap
      // 103: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43458 ]
      // 10c: lload 5
      // 10e: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: lload 9
      // 115: dup2_x1
      // 116: pop2
      // 117: bipush 2
      // 118: anewarray 4
      // 11b: dup_x1
      // 11c: swap
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43459 ]
      // 12c: lload 5
      // 12e: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ifne 143
      // 136: goto 13d
      // 139: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13c: athrow
      // 13d: bipush 0
      // 13e: ireturn
      // 13f: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 142: athrow
      // 143: aload 3
      // 144: iload 2
      // 145: lload 5
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43460 ]
      // 14a: lcmp
      // 14b: ifge 1db
      // 14e: aload 11
      // 150: ifnull 1db
      // 153: bipush 2
      // 154: iadd
      // 155: goto 15c
      // 158: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15b: athrow
      // 15c: iload 1
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43461 ]
      // 160: lload 5
      // 162: lcmp
      // 163: iflt 1c5
      // 166: lload 7
      // 168: iload 4
      // 16a: bipush 4
      // 16b: anewarray 4
      // 16e: dup_x1
      // 16f: swap
      // 170: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 173: bipush 3
      // 174: swap
      // 175: aastore
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17c: bipush 2
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 184: bipush 1
      // 185: swap
      // 186: aastore
      // 187: dup_x1
      // 188: swap
      // 189: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18c: bipush 0
      // 18d: swap
      // 18e: aastore
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43462 ]
      // 192: lload 5
      // 194: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: lload 9
      // 19b: dup2_x1
      // 19c: pop2
      // 19d: bipush 2
      // 19e: anewarray 4
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: bipush 1
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x2
      // 1a7: dup_x2
      // 1a8: pop
      // 1a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ac: bipush 0
      // 1ad: swap
      // 1ae: aastore
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43463 ]
      // 1b2: lload 5
      // 1b4: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ifne 1c2
      // 1bc: bipush 0
      // 1bd: ireturn
      // 1be: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c1: athrow
      // 1c2: aload 3
      // 1c3: iload 2
      // 1c4: bipush 1
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43464 ]
      // 1c8: lload 5
      // 1ca: lcmp
      // 1cb: ifle 247
      // 1ce: aload 11
      // 1d0: ifnull 247
      // 1d3: isub
      // 1d4: goto 1db
      // 1d7: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1da: athrow
      // 1db: iload 1
      // 1dc: lload 5
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43465 ]
      // 1e1: lcmp
      // 1e2: ifgt 240
      // 1e5: lload 7
      // 1e7: iload 4
      // 1e9: bipush 4
      // 1ea: anewarray 4
      // 1ed: dup_x1
      // 1ee: swap
      // 1ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f2: bipush 3
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x2
      // 1f6: dup_x2
      // 1f7: pop
      // 1f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fb: bipush 2
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x1
      // 1ff: swap
      // 200: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 203: bipush 1
      // 204: swap
      // 205: aastore
      // 206: dup_x1
      // 207: swap
      // 208: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20b: bipush 0
      // 20c: swap
      // 20d: aastore
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43466 ]
      // 211: lload 5
      // 213: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: lload 9
      // 21a: dup2_x1
      // 21b: pop2
      // 21c: bipush 2
      // 21d: anewarray 4
      // 220: dup_x1
      // 221: swap
      // 222: bipush 1
      // 223: swap
      // 224: aastore
      // 225: dup_x2
      // 226: dup_x2
      // 227: pop
      // 228: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22b: bipush 0
      // 22c: swap
      // 22d: aastore
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43467 ]
      // 231: lload 5
      // 233: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: ifne 582
      // 23b: aload 3
      // 23c: iload 2
      // 23d: bipush 3
      // 23e: iadd
      // 23f: iload 1
      // 240: goto 247
      // 243: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 246: athrow
      // 247: lload 7
      // 249: iload 4
      // 24b: bipush 4
      // 24c: anewarray 4
      // 24f: dup_x1
      // 250: swap
      // 251: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 254: bipush 3
      // 255: swap
      // 256: aastore
      // 257: dup_x2
      // 258: dup_x2
      // 259: pop
      // 25a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25d: bipush 2
      // 25e: swap
      // 25f: aastore
      // 260: dup_x1
      // 261: swap
      // 262: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 265: bipush 1
      // 266: swap
      // 267: aastore
      // 268: dup_x1
      // 269: swap
      // 26a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 26d: bipush 0
      // 26e: swap
      // 26f: aastore
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43468 ]
      // 273: lload 5
      // 275: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: lload 5
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43469 ]
      // 27f: lcmp
      // 280: ifgt 308
      // 283: aload 11
      // 285: ifnull 308
      // 288: lload 9
      // 28a: dup2_x1
      // 28b: pop2
      // 28c: bipush 2
      // 28d: anewarray 4
      // 290: dup_x1
      // 291: swap
      // 292: bipush 1
      // 293: swap
      // 294: aastore
      // 295: dup_x2
      // 296: dup_x2
      // 297: pop
      // 298: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29b: bipush 0
      // 29c: swap
      // 29d: aastore
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43470 ]
      // 2a1: lload 5
      // 2a3: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ifne 582
      // 2ab: goto 2b2
      // 2ae: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b1: athrow
      // 2b2: aload 3
      // 2b3: iload 2
      // 2b4: iload 1
      // 2b5: iload 4
      // 2b7: lload 5
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43471 ]
      // 2bc: lcmp
      // 2bd: ifge 339
      // 2c0: aload 11
      // 2c2: ifnull 339
      // 2c5: goto 2cc
      // 2c8: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cb: athrow
      // 2cc: bipush 1
      // 2cd: isub
      // 2ce: lload 7
      // 2d0: dup2_x1
      // 2d1: pop2
      // 2d2: bipush 4
      // 2d3: anewarray 4
      // 2d6: dup_x1
      // 2d7: swap
      // 2d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2db: bipush 3
      // 2dc: swap
      // 2dd: aastore
      // 2de: dup_x2
      // 2df: dup_x2
      // 2e0: pop
      // 2e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e4: bipush 2
      // 2e5: swap
      // 2e6: aastore
      // 2e7: dup_x1
      // 2e8: swap
      // 2e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ec: bipush 1
      // 2ed: swap
      // 2ee: aastore
      // 2ef: dup_x1
      // 2f0: swap
      // 2f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f4: bipush 0
      // 2f5: swap
      // 2f6: aastore
      // 2f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43472 ]
      // 2fa: lload 5
      // 2fc: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: goto 308
      // 304: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 307: athrow
      // 308: lload 9
      // 30a: dup2_x1
      // 30b: pop2
      // 30c: bipush 2
      // 30d: anewarray 4
      // 310: dup_x1
      // 311: swap
      // 312: bipush 1
      // 313: swap
      // 314: aastore
      // 315: dup_x2
      // 316: dup_x2
      // 317: pop
      // 318: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31b: bipush 0
      // 31c: swap
      // 31d: aastore
      // 31e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43473 ]
      // 321: lload 5
      // 323: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: ifne 582
      // 32b: aload 3
      // 32c: iload 2
      // 32d: iload 1
      // 32e: iload 4
      // 330: bipush 1
      // 331: iadd
      // 332: goto 339
      // 335: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 338: athrow
      // 339: aload 11
      // 33b: ifnull 3c0
      // 33e: lload 7
      // 340: dup2_x1
      // 341: pop2
      // 342: bipush 4
      // 343: anewarray 4
      // 346: dup_x1
      // 347: swap
      // 348: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 34b: bipush 3
      // 34c: swap
      // 34d: aastore
      // 34e: dup_x2
      // 34f: dup_x2
      // 350: pop
      // 351: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 354: bipush 2
      // 355: swap
      // 356: aastore
      // 357: dup_x1
      // 358: swap
      // 359: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35c: bipush 1
      // 35d: swap
      // 35e: aastore
      // 35f: dup_x1
      // 360: swap
      // 361: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 364: bipush 0
      // 365: swap
      // 366: aastore
      // 367: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43474 ]
      // 36a: lload 5
      // 36c: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 371: lload 9
      // 373: dup2_x1
      // 374: pop2
      // 375: bipush 2
      // 376: anewarray 4
      // 379: dup_x1
      // 37a: swap
      // 37b: bipush 1
      // 37c: swap
      // 37d: aastore
      // 37e: dup_x2
      // 37f: dup_x2
      // 380: pop
      // 381: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 384: bipush 0
      // 385: swap
      // 386: aastore
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43475 ]
      // 38a: lload 5
      // 38c: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: ifne 582
      // 394: goto 39b
      // 397: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 39a: athrow
      // 39b: aload 3
      // 39c: iload 2
      // 39d: bipush 1
      // 39e: iadd
      // 39f: iload 1
      // 3a0: iload 4
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43476 ]
      // 3a5: lload 5
      // 3a7: lcmp
      // 3a8: iflt 43b
      // 3ab: bipush 1
      // 3ac: aload 11
      // 3ae: ifnull 43a
      // 3b1: goto 3b8
      // 3b4: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b7: athrow
      // 3b8: isub
      // 3b9: goto 3c0
      // 3bc: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3bf: athrow
      // 3c0: lload 7
      // 3c2: dup2_x1
      // 3c3: pop2
      // 3c4: bipush 4
      // 3c5: anewarray 4
      // 3c8: dup_x1
      // 3c9: swap
      // 3ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3cd: bipush 3
      // 3ce: swap
      // 3cf: aastore
      // 3d0: dup_x2
      // 3d1: dup_x2
      // 3d2: pop
      // 3d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d6: bipush 2
      // 3d7: swap
      // 3d8: aastore
      // 3d9: dup_x1
      // 3da: swap
      // 3db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3de: bipush 1
      // 3df: swap
      // 3e0: aastore
      // 3e1: dup_x1
      // 3e2: swap
      // 3e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e6: bipush 0
      // 3e7: swap
      // 3e8: aastore
      // 3e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43477 ]
      // 3ec: lload 5
      // 3ee: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: lload 9
      // 3f5: dup2_x1
      // 3f6: pop2
      // 3f7: bipush 2
      // 3f8: anewarray 4
      // 3fb: dup_x1
      // 3fc: swap
      // 3fd: bipush 1
      // 3fe: swap
      // 3ff: aastore
      // 400: dup_x2
      // 401: dup_x2
      // 402: pop
      // 403: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 406: bipush 0
      // 407: swap
      // 408: aastore
      // 409: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43478 ]
      // 40c: lload 5
      // 40e: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: ifne 582
      // 416: aload 3
      // 417: iload 2
      // 418: bipush 1
      // 419: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43479 ]
      // 41c: lload 5
      // 41e: lcmp
      // 41f: ifle 49d
      // 422: aload 11
      // 424: ifnull 49d
      // 427: goto 42e
      // 42a: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 42d: athrow
      // 42e: iadd
      // 42f: iload 1
      // 430: iload 4
      // 432: bipush 1
      // 433: goto 43a
      // 436: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 439: athrow
      // 43a: iadd
      // 43b: lload 7
      // 43d: dup2_x1
      // 43e: pop2
      // 43f: bipush 4
      // 440: anewarray 4
      // 443: dup_x1
      // 444: swap
      // 445: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 448: bipush 3
      // 449: swap
      // 44a: aastore
      // 44b: dup_x2
      // 44c: dup_x2
      // 44d: pop
      // 44e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 451: bipush 2
      // 452: swap
      // 453: aastore
      // 454: dup_x1
      // 455: swap
      // 456: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 459: bipush 1
      // 45a: swap
      // 45b: aastore
      // 45c: dup_x1
      // 45d: swap
      // 45e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 461: bipush 0
      // 462: swap
      // 463: aastore
      // 464: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43480 ]
      // 467: lload 5
      // 469: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: lload 9
      // 470: dup2_x1
      // 471: pop2
      // 472: bipush 2
      // 473: anewarray 4
      // 476: dup_x1
      // 477: swap
      // 478: bipush 1
      // 479: swap
      // 47a: aastore
      // 47b: dup_x2
      // 47c: dup_x2
      // 47d: pop
      // 47e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 481: bipush 0
      // 482: swap
      // 483: aastore
      // 484: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43481 ]
      // 487: lload 5
      // 489: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: ifne 582
      // 491: aload 3
      // 492: iload 2
      // 493: bipush 2
      // 494: iadd
      // 495: iload 1
      // 496: goto 49d
      // 499: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 49c: athrow
      // 49d: aload 11
      // 49f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43482 ]
      // 4a2: lload 5
      // 4a4: lcmp
      // 4a5: ifle 535
      // 4a8: ifnull 518
      // 4ab: iload 4
      // 4ad: bipush 1
      // 4ae: isub
      // 4af: lload 7
      // 4b1: dup2_x1
      // 4b2: pop2
      // 4b3: bipush 4
      // 4b4: anewarray 4
      // 4b7: dup_x1
      // 4b8: swap
      // 4b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4bc: bipush 3
      // 4bd: swap
      // 4be: aastore
      // 4bf: dup_x2
      // 4c0: dup_x2
      // 4c1: pop
      // 4c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c5: bipush 2
      // 4c6: swap
      // 4c7: aastore
      // 4c8: dup_x1
      // 4c9: swap
      // 4ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4cd: bipush 1
      // 4ce: swap
      // 4cf: aastore
      // 4d0: dup_x1
      // 4d1: swap
      // 4d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4d5: bipush 0
      // 4d6: swap
      // 4d7: aastore
      // 4d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43483 ]
      // 4db: lload 5
      // 4dd: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: lload 9
      // 4e4: dup2_x1
      // 4e5: pop2
      // 4e6: bipush 2
      // 4e7: anewarray 4
      // 4ea: dup_x1
      // 4eb: swap
      // 4ec: bipush 1
      // 4ed: swap
      // 4ee: aastore
      // 4ef: dup_x2
      // 4f0: dup_x2
      // 4f1: pop
      // 4f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f5: bipush 0
      // 4f6: swap
      // 4f7: aastore
      // 4f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43484 ]
      // 4fb: lload 5
      // 4fd: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: ifne 582
      // 505: goto 50c
      // 508: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 50b: athrow
      // 50c: aload 3
      // 50d: iload 2
      // 50e: bipush 2
      // 50f: iadd
      // 510: iload 1
      // 511: goto 518
      // 514: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 517: athrow
      // 518: iload 4
      // 51a: bipush 1
      // 51b: iadd
      // 51c: lload 7
      // 51e: dup2_x1
      // 51f: pop2
      // 520: bipush 4
      // 521: anewarray 4
      // 524: dup_x1
      // 525: swap
      // 526: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 529: bipush 3
      // 52a: swap
      // 52b: aastore
      // 52c: dup_x2
      // 52d: dup_x2
      // 52e: pop
      // 52f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 532: bipush 2
      // 533: swap
      // 534: aastore
      // 535: dup_x1
      // 536: swap
      // 537: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53a: bipush 1
      // 53b: swap
      // 53c: aastore
      // 53d: dup_x1
      // 53e: swap
      // 53f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 542: bipush 0
      // 543: swap
      // 544: aastore
      // 545: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43485 ]
      // 548: lload 5
      // 54a: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54f: lload 9
      // 551: dup2_x1
      // 552: pop2
      // 553: bipush 2
      // 554: anewarray 4
      // 557: dup_x1
      // 558: swap
      // 559: bipush 1
      // 55a: swap
      // 55b: aastore
      // 55c: dup_x2
      // 55d: dup_x2
      // 55e: pop
      // 55f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 562: bipush 0
      // 563: swap
      // 564: aastore
      // 565: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43486 ]
      // 568: lload 5
      // 56a: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56f: aload 11
      // 571: ifnull 57f
      // 574: ifne 582
      // 577: goto 57e
      // 57a: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57d: athrow
      // 57e: bipush 1
      // 57f: goto 583
      // 582: bipush 0
      // 583: ireturn
   }

   public static boolean _/* $VF was: 4*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 3
      // 020: dup
      // 021: bipush 0
      // 022: aaload
      // 023: checkcast dev/krypton/6Z
      // 026: astore 1
      // 027: dup
      // 028: bipush 1
      // 029: aaload
      // 02a: checkcast java/lang/Long
      // 02d: invokevirtual java/lang/Long.longValue ()J
      // 030: lstore 5
      // 032: pop
      // 033: getstatic dev/krypton/7M.a J
      // 036: lload 5
      // 038: lxor
      // 039: lstore 5
      // 03b: lload 5
      // 03d: dup2
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43487 ]
      // 041: lxor
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43488 ]
      // 045: land
      // 046: lstore 7
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43489 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43490 ]
      // 050: land
      // 051: lstore 9
      // 053: pop2
      // 054: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 057: astore 11
      // 059: aload 1
      // 05a: iload 3
      // 05b: iload 2
      // 05c: iload 4
      // 05e: aload 11
      // 060: ifnull 0cd
      // 063: lload 7
      // 065: dup2_x1
      // 066: pop2
      // 067: bipush 4
      // 068: anewarray 4
      // 06b: dup_x1
      // 06c: swap
      // 06d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 070: bipush 3
      // 071: swap
      // 072: aastore
      // 073: dup_x2
      // 074: dup_x2
      // 075: pop
      // 076: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 079: bipush 2
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x1
      // 07d: swap
      // 07e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 081: bipush 1
      // 082: swap
      // 083: aastore
      // 084: dup_x1
      // 085: swap
      // 086: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43491 ]
      // 08f: lload 5
      // 091: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: lload 9
      // 098: dup2_x1
      // 099: pop2
      // 09a: bipush 2
      // 09b: anewarray 4
      // 09e: dup_x1
      // 09f: swap
      // 0a0: bipush 1
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 0
      // 0aa: swap
      // 0ab: aastore
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43492 ]
      // 0af: lload 5
      // 0b1: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ifne 0c6
      // 0b9: goto 0c0
      // 0bc: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bf: athrow
      // 0c0: bipush 0
      // 0c1: ireturn
      // 0c2: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c5: athrow
      // 0c6: aload 1
      // 0c7: iload 3
      // 0c8: iload 2
      // 0c9: iload 4
      // 0cb: bipush 1
      // 0cc: iadd
      // 0cd: lload 7
      // 0cf: dup2_x1
      // 0d0: pop2
      // 0d1: bipush 4
      // 0d2: anewarray 4
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0da: bipush 3
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x2
      // 0de: dup_x2
      // 0df: pop
      // 0e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e3: bipush 2
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0eb: bipush 1
      // 0ec: swap
      // 0ed: aastore
      // 0ee: dup_x1
      // 0ef: swap
      // 0f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f3: bipush 0
      // 0f4: swap
      // 0f5: aastore
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43493 ]
      // 0f9: lload 5
      // 0fb: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: lload 5
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43494 ]
      // 105: lcmp
      // 106: ifgt 18d
      // 109: aload 11
      // 10b: ifnull 18d
      // 10e: lload 9
      // 110: dup2_x1
      // 111: pop2
      // 112: bipush 2
      // 113: anewarray 4
      // 116: dup_x1
      // 117: swap
      // 118: bipush 1
      // 119: swap
      // 11a: aastore
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 0
      // 122: swap
      // 123: aastore
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43495 ]
      // 127: lload 5
      // 129: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ifne 13e
      // 131: goto 138
      // 134: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 137: athrow
      // 138: bipush 0
      // 139: ireturn
      // 13a: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13d: athrow
      // 13e: aload 1
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43496 ]
      // 142: lload 5
      // 144: lcmp
      // 145: iflt 1c0
      // 148: aload 11
      // 14a: ifnull 1c0
      // 14d: iload 3
      // 14e: iload 2
      // 14f: iload 4
      // 151: bipush 2
      // 152: iadd
      // 153: lload 7
      // 155: dup2_x1
      // 156: pop2
      // 157: bipush 4
      // 158: anewarray 4
      // 15b: dup_x1
      // 15c: swap
      // 15d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 160: bipush 3
      // 161: swap
      // 162: aastore
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 2
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x1
      // 16d: swap
      // 16e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 171: bipush 1
      // 172: swap
      // 173: aastore
      // 174: dup_x1
      // 175: swap
      // 176: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 179: bipush 0
      // 17a: swap
      // 17b: aastore
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43497 ]
      // 17f: lload 5
      // 181: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: goto 18d
      // 189: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18c: athrow
      // 18d: lload 9
      // 18f: dup2_x1
      // 190: pop2
      // 191: bipush 2
      // 192: anewarray 4
      // 195: dup_x1
      // 196: swap
      // 197: bipush 1
      // 198: swap
      // 199: aastore
      // 19a: dup_x2
      // 19b: dup_x2
      // 19c: pop
      // 19d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a0: bipush 0
      // 1a1: swap
      // 1a2: aastore
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43498 ]
      // 1a6: lload 5
      // 1a8: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: lload 5
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43499 ]
      // 1b2: lcmp
      // 1b3: ifgt 1ba
      // 1b6: ifne 1bf
      // 1b9: bipush 0
      // 1ba: ireturn
      // 1bb: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1be: athrow
      // 1bf: aload 1
      // 1c0: iload 3
      // 1c1: iload 2
      // 1c2: iload 4
      // 1c4: lload 5
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43500 ]
      // 1c9: lcmp
      // 1ca: ifge 254
      // 1cd: aload 11
      // 1cf: ifnull 254
      // 1d2: bipush 1
      // 1d3: isub
      // 1d4: lload 7
      // 1d6: dup2_x1
      // 1d7: pop2
      // 1d8: bipush 4
      // 1d9: anewarray 4
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e1: bipush 3
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x2
      // 1e5: dup_x2
      // 1e6: pop
      // 1e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ea: bipush 2
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x1
      // 1ee: swap
      // 1ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f2: bipush 1
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fa: bipush 0
      // 1fb: swap
      // 1fc: aastore
      // 1fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43501 ]
      // 200: lload 5
      // 202: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: lload 9
      // 209: dup2_x1
      // 20a: pop2
      // 20b: bipush 2
      // 20c: anewarray 4
      // 20f: dup_x1
      // 210: swap
      // 211: bipush 1
      // 212: swap
      // 213: aastore
      // 214: dup_x2
      // 215: dup_x2
      // 216: pop
      // 217: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21a: bipush 0
      // 21b: swap
      // 21c: aastore
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43502 ]
      // 220: lload 5
      // 222: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: ifne 57f
      // 22a: goto 231
      // 22d: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 230: athrow
      // 231: aload 1
      // 232: iload 3
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43503 ]
      // 236: lload 5
      // 238: lcmp
      // 239: ifle 2ca
      // 23c: aload 11
      // 23e: ifnull 2ca
      // 241: goto 248
      // 244: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 247: athrow
      // 248: iload 2
      // 249: iload 4
      // 24b: bipush 3
      // 24c: iadd
      // 24d: goto 254
      // 250: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 253: athrow
      // 254: lload 7
      // 256: dup2_x1
      // 257: pop2
      // 258: bipush 4
      // 259: anewarray 4
      // 25c: dup_x1
      // 25d: swap
      // 25e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 261: bipush 3
      // 262: swap
      // 263: aastore
      // 264: dup_x2
      // 265: dup_x2
      // 266: pop
      // 267: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26a: bipush 2
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x1
      // 26e: swap
      // 26f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 272: bipush 1
      // 273: swap
      // 274: aastore
      // 275: dup_x1
      // 276: swap
      // 277: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27a: bipush 0
      // 27b: swap
      // 27c: aastore
      // 27d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43504 ]
      // 280: lload 5
      // 282: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: lload 9
      // 289: dup2_x1
      // 28a: pop2
      // 28b: bipush 2
      // 28c: anewarray 4
      // 28f: dup_x1
      // 290: swap
      // 291: bipush 1
      // 292: swap
      // 293: aastore
      // 294: dup_x2
      // 295: dup_x2
      // 296: pop
      // 297: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29a: bipush 0
      // 29b: swap
      // 29c: aastore
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43505 ]
      // 2a0: lload 5
      // 2a2: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ifne 57f
      // 2aa: aload 1
      // 2ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43506 ]
      // 2ae: lload 5
      // 2b0: lcmp
      // 2b1: ifle 329
      // 2b4: aload 11
      // 2b6: ifnull 329
      // 2b9: goto 2c0
      // 2bc: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2bf: athrow
      // 2c0: iload 3
      // 2c1: bipush 1
      // 2c2: isub
      // 2c3: goto 2ca
      // 2c6: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c9: athrow
      // 2ca: iload 2
      // 2cb: lload 7
      // 2cd: iload 4
      // 2cf: bipush 4
      // 2d0: anewarray 4
      // 2d3: dup_x1
      // 2d4: swap
      // 2d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d8: bipush 3
      // 2d9: swap
      // 2da: aastore
      // 2db: dup_x2
      // 2dc: dup_x2
      // 2dd: pop
      // 2de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e1: bipush 2
      // 2e2: swap
      // 2e3: aastore
      // 2e4: dup_x1
      // 2e5: swap
      // 2e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e9: bipush 1
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f1: bipush 0
      // 2f2: swap
      // 2f3: aastore
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43507 ]
      // 2f7: lload 5
      // 2f9: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: lload 9
      // 300: dup2_x1
      // 301: pop2
      // 302: bipush 2
      // 303: anewarray 4
      // 306: dup_x1
      // 307: swap
      // 308: bipush 1
      // 309: swap
      // 30a: aastore
      // 30b: dup_x2
      // 30c: dup_x2
      // 30d: pop
      // 30e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 311: bipush 0
      // 312: swap
      // 313: aastore
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43508 ]
      // 317: lload 5
      // 319: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: ifne 57f
      // 321: aload 1
      // 322: goto 329
      // 325: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 328: athrow
      // 329: iload 3
      // 32a: bipush 1
      // 32b: iadd
      // 32c: iload 2
      // 32d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43509 ]
      // 330: lload 5
      // 332: lcmp
      // 333: ifle 3a4
      // 336: aload 11
      // 338: ifnull 3a4
      // 33b: lload 7
      // 33d: iload 4
      // 33f: bipush 4
      // 340: anewarray 4
      // 343: dup_x1
      // 344: swap
      // 345: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 348: bipush 3
      // 349: swap
      // 34a: aastore
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 351: bipush 2
      // 352: swap
      // 353: aastore
      // 354: dup_x1
      // 355: swap
      // 356: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 359: bipush 1
      // 35a: swap
      // 35b: aastore
      // 35c: dup_x1
      // 35d: swap
      // 35e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 361: bipush 0
      // 362: swap
      // 363: aastore
      // 364: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43510 ]
      // 367: lload 5
      // 369: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: lload 9
      // 370: dup2_x1
      // 371: pop2
      // 372: bipush 2
      // 373: anewarray 4
      // 376: dup_x1
      // 377: swap
      // 378: bipush 1
      // 379: swap
      // 37a: aastore
      // 37b: dup_x2
      // 37c: dup_x2
      // 37d: pop
      // 37e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 381: bipush 0
      // 382: swap
      // 383: aastore
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43511 ]
      // 387: lload 5
      // 389: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: ifne 57f
      // 391: goto 398
      // 394: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 397: athrow
      // 398: aload 1
      // 399: iload 3
      // 39a: bipush 1
      // 39b: isub
      // 39c: iload 2
      // 39d: goto 3a4
      // 3a0: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a3: athrow
      // 3a4: aload 11
      // 3a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43512 ]
      // 3a9: lload 5
      // 3ab: lcmp
      // 3ac: iflt 451
      // 3af: ifnull 434
      // 3b2: iload 4
      // 3b4: bipush 1
      // 3b5: iadd
      // 3b6: lload 7
      // 3b8: dup2_x1
      // 3b9: pop2
      // 3ba: bipush 4
      // 3bb: anewarray 4
      // 3be: dup_x1
      // 3bf: swap
      // 3c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c3: bipush 3
      // 3c4: swap
      // 3c5: aastore
      // 3c6: dup_x2
      // 3c7: dup_x2
      // 3c8: pop
      // 3c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3cc: bipush 2
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x1
      // 3d0: swap
      // 3d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3d4: bipush 1
      // 3d5: swap
      // 3d6: aastore
      // 3d7: dup_x1
      // 3d8: swap
      // 3d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3dc: bipush 0
      // 3dd: swap
      // 3de: aastore
      // 3df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43513 ]
      // 3e2: lload 5
      // 3e4: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: lload 9
      // 3eb: dup2_x1
      // 3ec: pop2
      // 3ed: bipush 2
      // 3ee: anewarray 4
      // 3f1: dup_x1
      // 3f2: swap
      // 3f3: bipush 1
      // 3f4: swap
      // 3f5: aastore
      // 3f6: dup_x2
      // 3f7: dup_x2
      // 3f8: pop
      // 3f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3fc: bipush 0
      // 3fd: swap
      // 3fe: aastore
      // 3ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43514 ]
      // 402: lload 5
      // 404: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: ifne 57f
      // 40c: goto 413
      // 40f: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 412: athrow
      // 413: aload 1
      // 414: lload 5
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43515 ]
      // 419: lcmp
      // 41a: ifge 496
      // 41d: aload 11
      // 41f: ifnull 496
      // 422: goto 429
      // 425: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 428: athrow
      // 429: iload 3
      // 42a: bipush 1
      // 42b: iadd
      // 42c: iload 2
      // 42d: goto 434
      // 430: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 433: athrow
      // 434: iload 4
      // 436: bipush 1
      // 437: iadd
      // 438: lload 7
      // 43a: dup2_x1
      // 43b: pop2
      // 43c: bipush 4
      // 43d: anewarray 4
      // 440: dup_x1
      // 441: swap
      // 442: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 445: bipush 3
      // 446: swap
      // 447: aastore
      // 448: dup_x2
      // 449: dup_x2
      // 44a: pop
      // 44b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44e: bipush 2
      // 44f: swap
      // 450: aastore
      // 451: dup_x1
      // 452: swap
      // 453: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 456: bipush 1
      // 457: swap
      // 458: aastore
      // 459: dup_x1
      // 45a: swap
      // 45b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 45e: bipush 0
      // 45f: swap
      // 460: aastore
      // 461: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43516 ]
      // 464: lload 5
      // 466: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: lload 9
      // 46d: dup2_x1
      // 46e: pop2
      // 46f: bipush 2
      // 470: anewarray 4
      // 473: dup_x1
      // 474: swap
      // 475: bipush 1
      // 476: swap
      // 477: aastore
      // 478: dup_x2
      // 479: dup_x2
      // 47a: pop
      // 47b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47e: bipush 0
      // 47f: swap
      // 480: aastore
      // 481: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43517 ]
      // 484: lload 5
      // 486: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: ifne 57f
      // 48e: aload 1
      // 48f: goto 496
      // 492: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 495: athrow
      // 496: iload 3
      // 497: bipush 1
      // 498: isub
      // 499: lload 5
      // 49b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43518 ]
      // 49e: lcmp
      // 49f: ifgt 514
      // 4a2: aload 11
      // 4a4: ifnull 514
      // 4a7: iload 2
      // 4a8: iload 4
      // 4aa: bipush 2
      // 4ab: iadd
      // 4ac: lload 7
      // 4ae: dup2_x1
      // 4af: pop2
      // 4b0: bipush 4
      // 4b1: anewarray 4
      // 4b4: dup_x1
      // 4b5: swap
      // 4b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4b9: bipush 3
      // 4ba: swap
      // 4bb: aastore
      // 4bc: dup_x2
      // 4bd: dup_x2
      // 4be: pop
      // 4bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c2: bipush 2
      // 4c3: swap
      // 4c4: aastore
      // 4c5: dup_x1
      // 4c6: swap
      // 4c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ca: bipush 1
      // 4cb: swap
      // 4cc: aastore
      // 4cd: dup_x1
      // 4ce: swap
      // 4cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4d2: bipush 0
      // 4d3: swap
      // 4d4: aastore
      // 4d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43519 ]
      // 4d8: lload 5
      // 4da: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: lload 9
      // 4e1: dup2_x1
      // 4e2: pop2
      // 4e3: bipush 2
      // 4e4: anewarray 4
      // 4e7: dup_x1
      // 4e8: swap
      // 4e9: bipush 1
      // 4ea: swap
      // 4eb: aastore
      // 4ec: dup_x2
      // 4ed: dup_x2
      // 4ee: pop
      // 4ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f2: bipush 0
      // 4f3: swap
      // 4f4: aastore
      // 4f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43520 ]
      // 4f8: lload 5
      // 4fa: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ff: ifne 57f
      // 502: goto 509
      // 505: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 508: athrow
      // 509: aload 1
      // 50a: iload 3
      // 50b: bipush 1
      // 50c: iadd
      // 50d: goto 514
      // 510: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 513: athrow
      // 514: iload 2
      // 515: iload 4
      // 517: bipush 2
      // 518: iadd
      // 519: lload 7
      // 51b: dup2_x1
      // 51c: pop2
      // 51d: bipush 4
      // 51e: anewarray 4
      // 521: dup_x1
      // 522: swap
      // 523: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 526: bipush 3
      // 527: swap
      // 528: aastore
      // 529: dup_x2
      // 52a: dup_x2
      // 52b: pop
      // 52c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52f: bipush 2
      // 530: swap
      // 531: aastore
      // 532: dup_x1
      // 533: swap
      // 534: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 537: bipush 1
      // 538: swap
      // 539: aastore
      // 53a: dup_x1
      // 53b: swap
      // 53c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 53f: bipush 0
      // 540: swap
      // 541: aastore
      // 542: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43521 ]
      // 545: lload 5
      // 547: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: lload 9
      // 54e: dup2_x1
      // 54f: pop2
      // 550: bipush 2
      // 551: anewarray 4
      // 554: dup_x1
      // 555: swap
      // 556: bipush 1
      // 557: swap
      // 558: aastore
      // 559: dup_x2
      // 55a: dup_x2
      // 55b: pop
      // 55c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55f: bipush 0
      // 560: swap
      // 561: aastore
      // 562: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43522 ]
      // 565: lload 5
      // 567: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: aload 11
      // 56e: ifnull 57c
      // 571: ifne 57f
      // 574: goto 57b
      // 577: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57a: athrow
      // 57b: bipush 1
      // 57c: goto 580
      // 57f: bipush 0
      // 580: ireturn
   }

   public static boolean _/* $VF was: 0*/(Object[] param0) {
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
      // 004: checkcast net/minecraft/class_1923
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 1
      // 01c: pop
      // 01d: getstatic dev/krypton/7M.a J
      // 020: lload 3
      // 021: lxor
      // 022: lstore 3
      // 023: lload 3
      // 024: dup2
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43523 ]
      // 028: lxor
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43524 ]
      // 02c: land
      // 02d: lstore 5
      // 02f: dup2
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43525 ]
      // 033: lxor
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43526 ]
      // 037: land
      // 038: lstore 7
      // 03a: dup2
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43527 ]
      // 03e: lxor
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43528 ]
      // 042: land
      // 043: lstore 9
      // 045: dup2
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43529 ]
      // 049: lxor
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43530 ]
      // 04d: land
      // 04e: lstore 11
      // 050: pop2
      // 051: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 054: astore 16
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43531 ]
      // 059: lload 3
      // 05a: invokedynamic s (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43532 ]
      // 062: lload 3
      // 063: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 17
      // 06a: aload 17
      // 06c: ifnonnull 075
      // 06f: bipush 0
      // 070: ireturn
      // 071: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 074: athrow
      // 075: new dev/krypton/6Z
      // 078: dup
      // 079: aload 17
      // 07b: invokespecial dev/krypton/6Z.<init> (Lnet/minecraft/class_1937;)V
      // 07e: astore 18
      // 080: aload 2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43533 ]
      // 084: lload 3
      // 085: invokedynamic º (Ljava/lang/Object;JJ)I bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: istore 19
      // 08c: aload 2
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43534 ]
      // 090: lload 3
      // 091: invokedynamic º (Ljava/lang/Object;JJ)I bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: istore 20
      // 098: aload 17
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43535 ]
      // 09d: lload 3
      // 09e: invokedynamic º (Ljava/lang/Object;JJ)I bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: istore 21
      // 0a5: aload 17
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43536 ]
      // 0aa: lload 3
      // 0ab: invokedynamic º (Ljava/lang/Object;JJ)I bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 17
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43537 ]
      // 0b5: lload 3
      // 0b6: invokedynamic º (Ljava/lang/Object;JJ)I bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: iadd
      // 0bc: istore 22
      // 0be: iload 19
      // 0c0: istore 23
      // 0c2: iload 23
      // 0c4: iload 19
      // 0c6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5156 ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43538 ]
      // 0cc: lload 3
      // 0cd: lxor
      // 0ce: invokedynamic f (IJ)I bsm=dev/krypton/7M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: iadd
      // 0d4: if_icmpge 3e4
      // 0d7: iload 20
      // 0d9: aload 16
      // 0db: ifnull 3e5
      // 0de: istore 24
      // 0e0: iload 24
      // 0e2: iload 20
      // 0e4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5157 ]
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43539 ]
      // 0ea: lload 3
      // 0eb: lxor
      // 0ec: invokedynamic f (IJ)I bsm=dev/krypton/7M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: iadd
      // 0f2: if_icmpge 3d4
      // 0f5: bipush 0
      // 0f6: istore 25
      // 0f8: aload 16
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43540 ]
      // 0fd: lload 3
      // 0fe: lcmp
      // 0ff: iflt 3e1
      // 102: bipush 0
      // 103: istore 26
      // 105: bipush 0
      // 106: istore 27
      // 108: ifnull 3df
      // 10b: iload 21
      // 10d: istore 28
      // 10f: iload 28
      // 111: iload 22
      // 113: if_icmpge 3c4
      // 116: aload 18
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43541 ]
      // 11b: lload 3
      // 11c: lcmp
      // 11d: iflt 197
      // 120: aload 16
      // 122: ifnull 197
      // 125: iload 23
      // 127: lload 5
      // 129: iload 28
      // 12b: iload 24
      // 12d: bipush 5
      // 12e: anewarray 4
      // 131: dup_x1
      // 132: swap
      // 133: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 136: bipush 4
      // 137: swap
      // 138: aastore
      // 139: dup_x1
      // 13a: swap
      // 13b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13e: bipush 3
      // 13f: swap
      // 140: aastore
      // 141: dup_x2
      // 142: dup_x2
      // 143: pop
      // 144: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 147: bipush 2
      // 148: swap
      // 149: aastore
      // 14a: dup_x1
      // 14b: swap
      // 14c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14f: bipush 1
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: bipush 0
      // 155: swap
      // 156: aastore
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43542 ]
      // 15a: lload 3
      // 15b: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 16
      // 162: ifnull 0e2
      // 165: lload 3
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43543 ]
      // 169: lcmp
      // 16a: ifgt 0f6
      // 16d: goto 174
      // 170: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 173: athrow
      // 174: ifeq 18e
      // 177: iinc 25 1
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43544 ]
      // 17d: lload 3
      // 17e: lcmp
      // 17f: ifle 1ff
      // 182: aload 16
      // 184: ifnonnull 1ff
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18d: athrow
      // 18e: aload 18
      // 190: goto 197
      // 193: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 196: athrow
      // 197: iload 23
      // 199: lload 9
      // 19b: iload 28
      // 19d: iload 24
      // 19f: iload 25
      // 1a1: iload 1
      // 1a2: bipush 7
      // 1a4: anewarray 4
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ac: bipush 6
      // 1ae: swap
      // 1af: aastore
      // 1b0: dup_x1
      // 1b1: swap
      // 1b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b5: bipush 5
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x1
      // 1b9: swap
      // 1ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bd: bipush 4
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c5: bipush 3
      // 1c6: swap
      // 1c7: aastore
      // 1c8: dup_x2
      // 1c9: dup_x2
      // 1ca: pop
      // 1cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ce: bipush 2
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x1
      // 1d2: swap
      // 1d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d6: bipush 1
      // 1d7: swap
      // 1d8: aastore
      // 1d9: dup_x1
      // 1da: swap
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43545 ]
      // 1e1: lload 3
      // 1e2: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: aload 16
      // 1e9: ifnull 1fd
      // 1ec: ifeq 1fc
      // 1ef: goto 1f6
      // 1f2: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f5: athrow
      // 1f6: bipush 1
      // 1f7: ireturn
      // 1f8: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fb: athrow
      // 1fc: bipush 0
      // 1fd: istore 25
      // 1ff: aload 18
      // 201: iload 23
      // 203: lload 3
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43546 ]
      // 207: lcmp
      // 208: ifge 26d
      // 20b: aload 16
      // 20d: ifnull 26d
      // 210: lload 11
      // 212: iload 28
      // 214: iload 24
      // 216: bipush 5
      // 217: anewarray 4
      // 21a: dup_x1
      // 21b: swap
      // 21c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21f: bipush 4
      // 220: swap
      // 221: aastore
      // 222: dup_x1
      // 223: swap
      // 224: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 227: bipush 3
      // 228: swap
      // 229: aastore
      // 22a: dup_x2
      // 22b: dup_x2
      // 22c: pop
      // 22d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 230: bipush 2
      // 231: swap
      // 232: aastore
      // 233: dup_x1
      // 234: swap
      // 235: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 238: bipush 1
      // 239: swap
      // 23a: aastore
      // 23b: dup_x1
      // 23c: swap
      // 23d: bipush 0
      // 23e: swap
      // 23f: aastore
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43547 ]
      // 243: lload 3
      // 244: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ifeq 262
      // 24c: goto 253
      // 24f: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 252: athrow
      // 253: iinc 26 1
      // 256: aload 16
      // 258: ifnonnull 2d3
      // 25b: goto 262
      // 25e: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 261: athrow
      // 262: aload 18
      // 264: iload 23
      // 266: goto 26d
      // 269: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26c: athrow
      // 26d: lload 9
      // 26f: iload 28
      // 271: iload 24
      // 273: iload 26
      // 275: iload 1
      // 276: bipush 7
      // 278: anewarray 4
      // 27b: dup_x1
      // 27c: swap
      // 27d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 280: bipush 6
      // 282: swap
      // 283: aastore
      // 284: dup_x1
      // 285: swap
      // 286: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 289: bipush 5
      // 28a: swap
      // 28b: aastore
      // 28c: dup_x1
      // 28d: swap
      // 28e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 291: bipush 4
      // 292: swap
      // 293: aastore
      // 294: dup_x1
      // 295: swap
      // 296: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 299: bipush 3
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x2
      // 29d: dup_x2
      // 29e: pop
      // 29f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a2: bipush 2
      // 2a3: swap
      // 2a4: aastore
      // 2a5: dup_x1
      // 2a6: swap
      // 2a7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2aa: bipush 1
      // 2ab: swap
      // 2ac: aastore
      // 2ad: dup_x1
      // 2ae: swap
      // 2af: bipush 0
      // 2b0: swap
      // 2b1: aastore
      // 2b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43548 ]
      // 2b5: lload 3
      // 2b6: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: aload 16
      // 2bd: ifnull 2d1
      // 2c0: ifeq 2d0
      // 2c3: goto 2ca
      // 2c6: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c9: athrow
      // 2ca: bipush 1
      // 2cb: ireturn
      // 2cc: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cf: athrow
      // 2d0: bipush 0
      // 2d1: istore 26
      // 2d3: aload 18
      // 2d5: iload 23
      // 2d7: lload 3
      // 2d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43549 ]
      // 2db: lcmp
      // 2dc: ifgt 356
      // 2df: aload 16
      // 2e1: ifnull 356
      // 2e4: iload 28
      // 2e6: iload 24
      // 2e8: istore 13
      // 2ea: istore 14
      // 2ec: istore 15
      // 2ee: lload 3
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43550 ]
      // 2f2: lcmp
      // 2f3: ifge 34d
      // 2f6: lload 7
      // 2f8: iload 15
      // 2fa: iload 14
      // 2fc: iload 13
      // 2fe: bipush 5
      // 2ff: anewarray 4
      // 302: dup_x1
      // 303: swap
      // 304: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 307: bipush 4
      // 308: swap
      // 309: aastore
      // 30a: dup_x1
      // 30b: swap
      // 30c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30f: bipush 3
      // 310: swap
      // 311: aastore
      // 312: dup_x1
      // 313: swap
      // 314: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 317: bipush 2
      // 318: swap
      // 319: aastore
      // 31a: dup_x2
      // 31b: dup_x2
      // 31c: pop
      // 31d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 320: bipush 1
      // 321: swap
      // 322: aastore
      // 323: dup_x1
      // 324: swap
      // 325: bipush 0
      // 326: swap
      // 327: aastore
      // 328: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43551 ]
      // 32b: lload 3
      // 32c: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: ifeq 34b
      // 334: iinc 27 1
      // 337: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43552 ]
      // 33a: lload 3
      // 33b: lcmp
      // 33c: ifle 3bf
      // 33f: aload 16
      // 341: ifnonnull 3bc
      // 344: goto 34b
      // 347: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34a: athrow
      // 34b: aload 18
      // 34d: iload 23
      // 34f: goto 356
      // 352: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 355: athrow
      // 356: lload 9
      // 358: iload 28
      // 35a: iload 24
      // 35c: iload 27
      // 35e: iload 1
      // 35f: bipush 7
      // 361: anewarray 4
      // 364: dup_x1
      // 365: swap
      // 366: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 369: bipush 6
      // 36b: swap
      // 36c: aastore
      // 36d: dup_x1
      // 36e: swap
      // 36f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 372: bipush 5
      // 373: swap
      // 374: aastore
      // 375: dup_x1
      // 376: swap
      // 377: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 37a: bipush 4
      // 37b: swap
      // 37c: aastore
      // 37d: dup_x1
      // 37e: swap
      // 37f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 382: bipush 3
      // 383: swap
      // 384: aastore
      // 385: dup_x2
      // 386: dup_x2
      // 387: pop
      // 388: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38b: bipush 2
      // 38c: swap
      // 38d: aastore
      // 38e: dup_x1
      // 38f: swap
      // 390: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 393: bipush 1
      // 394: swap
      // 395: aastore
      // 396: dup_x1
      // 397: swap
      // 398: bipush 0
      // 399: swap
      // 39a: aastore
      // 39b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43553 ]
      // 39e: lload 3
      // 39f: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: aload 16
      // 3a6: ifnull 3ba
      // 3a9: ifeq 3b9
      // 3ac: goto 3b3
      // 3af: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b2: athrow
      // 3b3: bipush 1
      // 3b4: ireturn
      // 3b5: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b8: athrow
      // 3b9: bipush 0
      // 3ba: istore 27
      // 3bc: iinc 28 1
      // 3bf: aload 16
      // 3c1: ifnonnull 10f
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43554 ]
      // 3c7: lload 3
      // 3c8: lcmp
      // 3c9: iflt 1ff
      // 3cc: iinc 24 1
      // 3cf: aload 16
      // 3d1: ifnonnull 0e0
      // 3d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43555 ]
      // 3d7: lload 3
      // 3d8: lcmp
      // 3d9: ifle 3df
      // 3dc: iinc 23 1
      // 3df: aload 16
      // 3e1: ifnonnull 0c2
      // 3e4: bipush 0
      // 3e5: ireturn
   }

   private static boolean _/* $VF was: 5*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 7
      // 00c: dup
      // 00d: bipush 6
      // 00f: aaload
      // 010: checkcast java/lang/Integer
      // 013: invokevirtual java/lang/Integer.intValue ()I
      // 016: istore 1
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: checkcast dev/krypton/6Z
      // 01d: astore 6
      // 01f: dup
      // 020: bipush 1
      // 021: aaload
      // 022: checkcast java/lang/Integer
      // 025: invokevirtual java/lang/Integer.intValue ()I
      // 028: istore 4
      // 02a: dup
      // 02b: bipush 2
      // 02c: aaload
      // 02d: checkcast java/lang/Long
      // 030: invokevirtual java/lang/Long.longValue ()J
      // 033: lstore 2
      // 034: dup
      // 035: bipush 5
      // 036: aaload
      // 037: checkcast java/lang/Integer
      // 03a: invokevirtual java/lang/Integer.intValue ()I
      // 03d: istore 8
      // 03f: dup
      // 040: bipush 3
      // 041: aaload
      // 042: checkcast java/lang/Integer
      // 045: invokevirtual java/lang/Integer.intValue ()I
      // 048: istore 5
      // 04a: pop
      // 04b: getstatic dev/krypton/7M.a J
      // 04e: lload 2
      // 04f: lxor
      // 050: lstore 2
      // 051: lload 2
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43556 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43557 ]
      // 05a: land
      // 05b: lstore 9
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43558 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43559 ]
      // 065: land
      // 066: lstore 11
      // 068: pop2
      // 069: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 06c: astore 13
      // 06e: iload 8
      // 070: aload 13
      // 072: ifnull 0f4
      // 075: iload 1
      // 076: if_icmplt 16f
      // 079: goto 080
      // 07c: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: aload 6
      // 082: iload 4
      // 084: iload 5
      // 086: iload 7
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43560 ]
      // 08b: lload 2
      // 08c: lcmp
      // 08d: iflt 10b
      // 090: aload 13
      // 092: ifnull 10b
      // 095: goto 09c
      // 098: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: lload 9
      // 09e: dup2_x1
      // 09f: pop2
      // 0a0: bipush 4
      // 0a1: anewarray 4
      // 0a4: dup_x1
      // 0a5: swap
      // 0a6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a9: bipush 3
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x2
      // 0ad: dup_x2
      // 0ae: pop
      // 0af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b2: bipush 2
      // 0b3: swap
      // 0b4: aastore
      // 0b5: dup_x1
      // 0b6: swap
      // 0b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ba: bipush 1
      // 0bb: swap
      // 0bc: aastore
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c2: bipush 0
      // 0c3: swap
      // 0c4: aastore
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43561 ]
      // 0c8: lload 2
      // 0c9: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: lload 11
      // 0d0: dup2_x1
      // 0d1: pop2
      // 0d2: bipush 2
      // 0d3: anewarray 4
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: bipush 1
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43562 ]
      // 0e7: lload 2
      // 0e8: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: goto 0f4
      // 0f0: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: ifeq 16f
      // 0f7: aload 6
      // 0f9: iload 4
      // 0fb: iload 5
      // 0fd: iload 8
      // 0ff: isub
      // 100: bipush 1
      // 101: isub
      // 102: iload 7
      // 104: goto 10b
      // 107: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10a: athrow
      // 10b: lload 9
      // 10d: dup2_x1
      // 10e: pop2
      // 10f: bipush 4
      // 110: anewarray 4
      // 113: dup_x1
      // 114: swap
      // 115: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 118: bipush 3
      // 119: swap
      // 11a: aastore
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 2
      // 122: swap
      // 123: aastore
      // 124: dup_x1
      // 125: swap
      // 126: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 129: bipush 1
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 131: bipush 0
      // 132: swap
      // 133: aastore
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43563 ]
      // 137: lload 2
      // 138: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: lload 11
      // 13f: dup2_x1
      // 140: pop2
      // 141: bipush 2
      // 142: anewarray 4
      // 145: dup_x1
      // 146: swap
      // 147: bipush 1
      // 148: swap
      // 149: aastore
      // 14a: dup_x2
      // 14b: dup_x2
      // 14c: pop
      // 14d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 150: bipush 0
      // 151: swap
      // 152: aastore
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43564 ]
      // 156: lload 2
      // 157: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 13
      // 15e: ifnull 16c
      // 161: ifne 16f
      // 164: goto 16b
      // 167: invokestatic dev/krypton/7M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16a: athrow
      // 16b: bipush 1
      // 16c: goto 170
      // 16f: bipush 0
      // 170: ireturn
   }

   static {
      a();
      long var0 = a ^ 19109229145136L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "S\f¯v\u009dl\u0081ôÉC\u0017ø\"3®9";
      int var7 = "S\f¯v\u009dl\u0081ôÉC\u0017ø\"3®9".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Integer[2];
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43565>()) ^ (int)Constants.ci<"c",5158>();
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
                  Cipher.getInstance((String)Constants.cs<"c",26378>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26379>()),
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
            throw new RuntimeException((String)Constants.cs<"c",26380>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5159>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5160>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5161>()) << 8
            | var10[7] & (int)Constants.ci<"c",5162>();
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
            (String)Constants.cs<"c",26381>() + (String)Constants.cs<"c",26382>() + var1 + (String)Constants.cs<"c",26383>() + var2.toString(), var5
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
               case 0 -> 30;
               case 1 -> 10;
               case 2 -> 51;
               case 3 -> 55;
               case 4 -> 26;
               case 5 -> 33;
               case 6 -> 28;
               case 7 -> 3;
               case 8 -> 54;
               case 9 -> 34;
               case 10 -> 1;
               case 11 -> 62;
               case 12 -> 5;
               case 13 -> 11;
               case 14 -> 47;
               case 15 -> 2;
               case 16 -> 45;
               case 17 -> 59;
               case 18 -> 32;
               case 19 -> 7;
               case 20 -> 46;
               case 21 -> 61;
               case 22 -> 16;
               case 23 -> 17;
               case 24 -> 41;
               case 25 -> 23;
               case 26 -> 42;
               case 27 -> 18;
               case 28 -> 50;
               case 29 -> 31;
               case 30 -> 53;
               case 31 -> 44;
               case 32 -> 40;
               case 33 -> 57;
               case 34 -> 36;
               case 35 -> 37;
               case 36 -> 27;
               case 37 -> 48;
               case 38 -> 12;
               case 39 -> 13;
               case 40 -> 49;
               case 41 -> 0;
               case 42 -> 29;
               case 43 -> 14;
               case 44 -> 24;
               case 45 -> 63;
               case 46 -> 19;
               case 47 -> 56;
               case 48 -> 60;
               case 49 -> 20;
               case 50 -> 52;
               case 51 -> 35;
               case 52 -> 6;
               case 53 -> 4;
               case 54 -> 22;
               case 55 -> 38;
               case 56 -> 8;
               case 57 -> 21;
               case 58 -> 9;
               case 59 -> 25;
               case 60 -> 39;
               case 61 -> 43;
               case 62 -> 15;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",26384>();
      var10000[1] = (String)Constants.cs<"c",26385>();
      var10000[2] = boolean.class;
      f[2] = (String)Constants.cs<"c",26386>();
      var10000[3] = (String)Constants.cs<"c",26387>();
      var10000[4] = (String)Constants.cs<"c",26388>();
      var10000[5] = (String)Constants.cs<"c",26389>();
      var10000[6] = (String)Constants.cs<"c",26390>();
      var10000[7] = int.class;
      f[7] = (String)Constants.cs<"c",26391>();
      var10000[8] = (String)Constants.cs<"c",26392>();
      var10000[9] = (String)Constants.cs<"c",26393>();
      var10000[10] = (String)Constants.cs<"c",26394>();
      var10000[11] = (String)Constants.cs<"c",26395>();
      var10000[12] = (String)Constants.cs<"c",26396>();
      var10000[13] = (String)Constants.cs<"c",26397>();
      var10000[14] = (String)Constants.cs<"c",26398>();
      var10000[15] = (String)Constants.cs<"c",26399>();
      var10000[16] = (String)Constants.cs<"c",26400>();
      var10000[17] = (String)Constants.cs<"c",26401>();
      var10000[18] = (String)Constants.cs<"c",26402>();
      var10000[19] = (String)Constants.cs<"c",26403>();
      var10000[20] = (String)Constants.cs<"c",26404>();
      var10000[21] = (String)Constants.cs<"c",26405>();
      var10000[22] = (String)Constants.cs<"c",26406>();
      var10000[23] = (String)Constants.cs<"c",26407>();
      var10000[24] = (String)Constants.cs<"c",26408>();
      var10000[25] = (String)Constants.cs<"c",26409>();
      var10000[26] = (String)Constants.cs<"c",26410>();
      var10000[27] = (String)Constants.cs<"c",26411>();
      var10000[28] = (String)Constants.cs<"c",26412>();
      var10000[29] = (String)Constants.cs<"c",26413>();
      var10000[30] = (String)Constants.cs<"c",26414>();
      var10000[31] = (String)Constants.cs<"c",26415>();
      var10000[32] = (String)Constants.cs<"c",26416>();
      var10000[33] = (String)Constants.cs<"c",26417>();
      var10000[34] = (String)Constants.cs<"c",26418>();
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

            if (var12.getName().equals((String)Constants.cs<"c",26419>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26420>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43566>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26421>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43567>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",26422>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26423>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26424>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43568>(), 0L);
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
         if (var8 != 235 && var8 != 'R' && var8 != 's' && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26425>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26426>()))
            .append((String)Constants.cs<"c",26427>())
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
            (String)Constants.cs<"c",26428>() + (String)Constants.cs<"c",26429>() + var1 + (String)Constants.cs<"c",26430>() + var2.toString(), var5
         );
      }
   }
}
