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
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_2338;

public class 91 {
   public static final int 1;
   public static final int 4;
   public static final int 5;
   private static final long a = dev.krypton.d.a(1372087799133519977L, -2090897707358979190L, MethodHandles.lookup().lookupClass()).a(52256961655363L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[69];
   private static final String[] f = new String[69];

   private _1/* $VF was: 91*/() {
   }

   public static int _/* $VF was: 2*/(Object[] var0) {
      long var2 = (Long)var0[0];
      byte var1 = (Boolean)var0[1];
      var2 = a ^ var2;
      String[] var4 = 39.3();

      try {
         if (var4 == null) {
            return var1;
         }

         if (var1 != 0) {
            return a<"c">((int)Constants.ci<"c",5556>(), (long)Constants.cl<"c",47159>() ^ var2);
         }
      } catch (2Q var5) {
         throw a(var5);
      }

      return a<"c">((int)Constants.ci<"c",5557>(), (long)Constants.cl<"c",47160>() ^ var2);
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
      // 004: checkcast dev/krypton/6Z
      // 007: astore 9
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 6
      // 014: dup
      // 015: bipush 6
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 1
      // 01f: dup
      // 020: bipush 4
      // 021: aaload
      // 022: checkcast java/lang/Integer
      // 025: invokevirtual java/lang/Integer.intValue ()I
      // 028: istore 3
      // 029: dup
      // 02a: bipush 3
      // 02b: aaload
      // 02c: checkcast java/lang/Integer
      // 02f: invokevirtual java/lang/Integer.intValue ()I
      // 032: istore 4
      // 034: dup
      // 035: bipush 0
      // 036: aaload
      // 037: checkcast net/minecraft/class_1937
      // 03a: astore 2
      // 03b: dup
      // 03c: bipush 7
      // 03e: aaload
      // 03f: checkcast java/lang/Integer
      // 042: invokevirtual java/lang/Integer.intValue ()I
      // 045: istore 7
      // 047: dup
      // 048: bipush 8
      // 04a: aaload
      // 04b: checkcast java/lang/Integer
      // 04e: invokevirtual java/lang/Integer.intValue ()I
      // 051: istore 5
      // 053: pop
      // 054: iload 7
      // 056: i2l
      // 057: bipush 32
      // 059: lshl
      // 05a: iload 5
      // 05c: i2l
      // 05d: bipush 32
      // 05f: lshl
      // 060: bipush 32
      // 062: lushr
      // 063: lor
      // 064: getstatic dev/krypton/91.a J
      // 067: lxor
      // 068: lstore 10
      // 06a: lload 10
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47161 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47162 ]
      // 074: land
      // 075: lstore 12
      // 077: dup2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47163 ]
      // 07b: lxor
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47164 ]
      // 07f: land
      // 080: lstore 14
      // 082: dup2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47165 ]
      // 086: lxor
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47166 ]
      // 08a: land
      // 08b: lstore 16
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47167 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47168 ]
      // 095: land
      // 096: lstore 18
      // 098: pop2
      // 099: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 09c: astore 20
      // 09e: aload 2
      // 09f: iload 4
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47169 ]
      // 0a4: lload 10
      // 0a6: invokedynamic x (Ljava/lang/Object;IJJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 20
      // 0ad: ifnull 102
      // 0b0: ifeq 0c0
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b9: athrow
      // 0ba: bipush 0
      // 0bb: ireturn
      // 0bc: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bf: athrow
      // 0c0: aload 9
      // 0c2: iload 6
      // 0c4: iload 4
      // 0c6: lload 12
      // 0c8: iload 3
      // 0c9: bipush 4
      // 0ca: anewarray 4
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d2: bipush 3
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0db: bipush 2
      // 0dc: swap
      // 0dd: aastore
      // 0de: dup_x1
      // 0df: swap
      // 0e0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e3: bipush 1
      // 0e4: swap
      // 0e5: aastore
      // 0e6: dup_x1
      // 0e7: swap
      // 0e8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0eb: bipush 0
      // 0ec: swap
      // 0ed: aastore
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47170 ]
      // 0f1: lload 10
      // 0f3: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47171 ]
      // 0fb: lload 10
      // 0fd: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 20
      // 104: iload 5
      // 106: ifle 162
      // 109: ifnull 160
      // 10c: ifne 11c
      // 10f: goto 116
      // 112: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 115: athrow
      // 116: bipush 0
      // 117: ireturn
      // 118: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11b: athrow
      // 11c: lload 16
      // 11e: aload 2
      // 11f: aload 9
      // 121: iload 6
      // 123: iload 4
      // 125: iload 3
      // 126: bipush 6
      // 128: anewarray 4
      // 12b: dup_x1
      // 12c: swap
      // 12d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 130: bipush 5
      // 131: swap
      // 132: aastore
      // 133: dup_x1
      // 134: swap
      // 135: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 138: bipush 4
      // 139: swap
      // 13a: aastore
      // 13b: dup_x1
      // 13c: swap
      // 13d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 140: bipush 3
      // 141: swap
      // 142: aastore
      // 143: dup_x1
      // 144: swap
      // 145: bipush 2
      // 146: swap
      // 147: aastore
      // 148: dup_x1
      // 149: swap
      // 14a: bipush 1
      // 14b: swap
      // 14c: aastore
      // 14d: dup_x2
      // 14e: dup_x2
      // 14f: pop
      // 150: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 153: bipush 0
      // 154: swap
      // 155: aastore
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47172 ]
      // 159: lload 10
      // 15b: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 20
      // 162: ifnull 170
      // 165: ifne 171
      // 168: goto 16f
      // 16b: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16e: athrow
      // 16f: bipush 0
      // 170: ireturn
      // 171: new net/minecraft/class_2338
      // 174: dup
      // 175: iload 6
      // 177: iload 4
      // 179: iload 3
      // 17a: invokespecial net/minecraft/class_2338.<init> (III)V
      // 17d: astore 21
      // 17f: aload 2
      // 180: aload 20
      // 182: iload 5
      // 184: iflt 21d
      // 187: ifnull 1df
      // 18a: aload 21
      // 18c: lload 18
      // 18e: bipush 3
      // 18f: anewarray 4
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 2
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 1
      // 19e: swap
      // 19f: aastore
      // 1a0: dup_x1
      // 1a1: swap
      // 1a2: bipush 0
      // 1a3: swap
      // 1a4: aastore
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47173 ]
      // 1a8: lload 10
      // 1aa: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_1959; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aload 21
      // 1b1: aload 0
      // 1b2: bipush 5
      // 1b3: aaload
      // 1b4: checkcast java/lang/Integer
      // 1b7: invokevirtual java/lang/Integer.intValue ()I
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47174 ]
      // 1bd: lload 10
      // 1bf: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;IJJ)Lnet/minecraft/class_1959$class_1963; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47175 ]
      // 1c7: lload 10
      // 1c9: invokedynamic Ë (JJ)Lnet/minecraft/class_1959$class_1963; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: if_acmpeq 1de
      // 1d1: goto 1d8
      // 1d4: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d7: athrow
      // 1d8: bipush 0
      // 1d9: ireturn
      // 1da: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1dd: athrow
      // 1de: aload 2
      // 1df: aload 9
      // 1e1: lload 14
      // 1e3: iload 6
      // 1e5: iload 4
      // 1e7: iload 3
      // 1e8: iload 1
      // 1e9: bipush 7
      // 1eb: anewarray 4
      // 1ee: dup_x1
      // 1ef: swap
      // 1f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f3: bipush 6
      // 1f5: swap
      // 1f6: aastore
      // 1f7: dup_x1
      // 1f8: swap
      // 1f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fc: bipush 5
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x1
      // 200: swap
      // 201: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 204: bipush 4
      // 205: swap
      // 206: aastore
      // 207: dup_x1
      // 208: swap
      // 209: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20c: bipush 3
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x2
      // 210: dup_x2
      // 211: pop
      // 212: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 215: bipush 2
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: bipush 1
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x1
      // 21e: swap
      // 21f: bipush 0
      // 220: swap
      // 221: aastore
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47176 ]
      // 225: lload 10
      // 227: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ireturn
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
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 7
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_1937
      // 012: astore 8
      // 014: dup
      // 015: bipush 4
      // 016: aaload
      // 017: checkcast java/lang/Integer
      // 01a: invokevirtual java/lang/Integer.intValue ()I
      // 01d: istore 6
      // 01f: dup
      // 020: bipush 1
      // 021: aaload
      // 022: checkcast dev/krypton/6Z
      // 025: astore 1
      // 026: dup
      // 027: bipush 2
      // 028: aaload
      // 029: checkcast java/lang/Long
      // 02c: invokevirtual java/lang/Long.longValue ()J
      // 02f: lstore 2
      // 030: dup
      // 031: bipush 5
      // 032: aaload
      // 033: checkcast java/lang/Integer
      // 036: invokevirtual java/lang/Integer.intValue ()I
      // 039: istore 9
      // 03b: dup
      // 03c: bipush 7
      // 03e: aaload
      // 03f: checkcast java/lang/Integer
      // 042: invokevirtual java/lang/Integer.intValue ()I
      // 045: istore 4
      // 047: pop
      // 048: getstatic dev/krypton/91.a J
      // 04b: lload 2
      // 04c: lxor
      // 04d: lstore 2
      // 04e: lload 2
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47177 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47178 ]
      // 057: land
      // 058: lstore 10
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47179 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47180 ]
      // 062: land
      // 063: lstore 12
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47181 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47182 ]
      // 06d: land
      // 06e: lstore 14
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47183 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47184 ]
      // 078: land
      // 079: lstore 16
      // 07b: dup2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47185 ]
      // 07f: lxor
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47186 ]
      // 083: land
      // 084: lstore 18
      // 086: pop2
      // 087: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 08a: astore 20
      // 08c: iload 6
      // 08e: bipush 1
      // 08f: isub
      // 090: istore 21
      // 092: aload 8
      // 094: iload 21
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47187 ]
      // 099: lload 2
      // 09a: invokedynamic x (Ljava/lang/Object;IJJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: aload 20
      // 0a1: ifnull 0af
      // 0a4: ifeq 0b0
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ad: athrow
      // 0ae: bipush 0
      // 0af: ireturn
      // 0b0: aload 1
      // 0b1: iload 7
      // 0b3: iload 21
      // 0b5: lload 10
      // 0b7: iload 9
      // 0b9: bipush 4
      // 0ba: anewarray 4
      // 0bd: dup_x1
      // 0be: swap
      // 0bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c2: bipush 3
      // 0c3: swap
      // 0c4: aastore
      // 0c5: dup_x2
      // 0c6: dup_x2
      // 0c7: pop
      // 0c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cb: bipush 2
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x1
      // 0cf: swap
      // 0d0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d3: bipush 1
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x1
      // 0d7: swap
      // 0d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47188 ]
      // 0e1: lload 2
      // 0e2: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: astore 22
      // 0e9: aload 22
      // 0eb: lload 2
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47189 ]
      // 0ef: lcmp
      // 0f0: ifgt 116
      // 0f3: aload 20
      // 0f5: ifnull 116
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47190 ]
      // 0fb: lload 2
      // 0fc: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: instanceof net/minecraft/class_2404
      // 104: ifne 114
      // 107: goto 10e
      // 10a: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10d: athrow
      // 10e: bipush 0
      // 10f: ireturn
      // 110: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 113: athrow
      // 114: aload 22
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47191 ]
      // 119: lload 2
      // 11a: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_3610; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47192 ]
      // 122: lload 2
      // 123: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_3611; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47193 ]
      // 12b: lload 2
      // 12c: invokedynamic Ë (JJ)Lnet/minecraft/class_3609; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: if_acmpeq 13a
      // 134: bipush 0
      // 135: ireturn
      // 136: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 139: athrow
      // 13a: lload 16
      // 13c: aload 8
      // 13e: iload 7
      // 140: bipush 1
      // 141: isub
      // 142: iload 9
      // 144: bipush 4
      // 145: anewarray 4
      // 148: dup_x1
      // 149: swap
      // 14a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14d: bipush 3
      // 14e: swap
      // 14f: aastore
      // 150: dup_x1
      // 151: swap
      // 152: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 155: bipush 2
      // 156: swap
      // 157: aastore
      // 158: dup_x1
      // 159: swap
      // 15a: bipush 1
      // 15b: swap
      // 15c: aastore
      // 15d: dup_x2
      // 15e: dup_x2
      // 15f: pop
      // 160: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 163: bipush 0
      // 164: swap
      // 165: aastore
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47194 ]
      // 169: lload 2
      // 16a: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: aload 20
      // 171: ifnull 268
      // 174: ifeq 267
      // 177: goto 17e
      // 17a: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17d: athrow
      // 17e: lload 16
      // 180: aload 8
      // 182: iload 7
      // 184: bipush 1
      // 185: iadd
      // 186: iload 9
      // 188: bipush 4
      // 189: anewarray 4
      // 18c: dup_x1
      // 18d: swap
      // 18e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 191: bipush 3
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 199: bipush 2
      // 19a: swap
      // 19b: aastore
      // 19c: dup_x1
      // 19d: swap
      // 19e: bipush 1
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a7: bipush 0
      // 1a8: swap
      // 1a9: aastore
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47195 ]
      // 1ad: lload 2
      // 1ae: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 20
      // 1b5: ifnull 268
      // 1b8: goto 1bf
      // 1bb: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1be: athrow
      // 1bf: ifeq 267
      // 1c2: goto 1c9
      // 1c5: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c8: athrow
      // 1c9: lload 16
      // 1cb: aload 8
      // 1cd: iload 7
      // 1cf: iload 9
      // 1d1: bipush 1
      // 1d2: isub
      // 1d3: bipush 4
      // 1d4: anewarray 4
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1dc: bipush 3
      // 1dd: swap
      // 1de: aastore
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e4: bipush 2
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x1
      // 1e8: swap
      // 1e9: bipush 1
      // 1ea: swap
      // 1eb: aastore
      // 1ec: dup_x2
      // 1ed: dup_x2
      // 1ee: pop
      // 1ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f2: bipush 0
      // 1f3: swap
      // 1f4: aastore
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47196 ]
      // 1f8: lload 2
      // 1f9: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 20
      // 200: ifnull 268
      // 203: goto 20a
      // 206: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 209: athrow
      // 20a: ifeq 267
      // 20d: goto 214
      // 210: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 213: athrow
      // 214: lload 16
      // 216: aload 8
      // 218: iload 7
      // 21a: iload 9
      // 21c: bipush 1
      // 21d: iadd
      // 21e: bipush 4
      // 21f: anewarray 4
      // 222: dup_x1
      // 223: swap
      // 224: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 227: bipush 3
      // 228: swap
      // 229: aastore
      // 22a: dup_x1
      // 22b: swap
      // 22c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22f: bipush 2
      // 230: swap
      // 231: aastore
      // 232: dup_x1
      // 233: swap
      // 234: bipush 1
      // 235: swap
      // 236: aastore
      // 237: dup_x2
      // 238: dup_x2
      // 239: pop
      // 23a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23d: bipush 0
      // 23e: swap
      // 23f: aastore
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47197 ]
      // 243: lload 2
      // 244: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47198 ]
      // 24c: lload 2
      // 24d: lcmp
      // 24e: ifle 2bb
      // 251: aload 20
      // 253: ifnull 2bb
      // 256: goto 25d
      // 259: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25c: athrow
      // 25d: ifne 269
      // 260: goto 267
      // 263: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 266: athrow
      // 267: bipush 0
      // 268: ireturn
      // 269: aload 1
      // 26a: iload 7
      // 26c: bipush 1
      // 26d: lload 2
      // 26e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47199 ]
      // 271: lcmp
      // 272: ifge 2e0
      // 275: aload 20
      // 277: ifnull 2e0
      // 27a: isub
      // 27b: iload 21
      // 27d: lload 12
      // 27f: iload 9
      // 281: bipush 5
      // 282: anewarray 4
      // 285: dup_x1
      // 286: swap
      // 287: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28a: bipush 4
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x2
      // 28e: dup_x2
      // 28f: pop
      // 290: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 293: bipush 3
      // 294: swap
      // 295: aastore
      // 296: dup_x1
      // 297: swap
      // 298: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 29b: bipush 2
      // 29c: swap
      // 29d: aastore
      // 29e: dup_x1
      // 29f: swap
      // 2a0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2a3: bipush 1
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x1
      // 2a7: swap
      // 2a8: bipush 0
      // 2a9: swap
      // 2aa: aastore
      // 2ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47200 ]
      // 2ae: lload 2
      // 2af: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: goto 2bb
      // 2b7: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ba: athrow
      // 2bb: ifeq 3d2
      // 2be: aload 1
      // 2bf: iload 7
      // 2c1: bipush 1
      // 2c2: lload 2
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47201 ]
      // 2c6: lcmp
      // 2c7: ifge 326
      // 2ca: aload 20
      // 2cc: ifnull 326
      // 2cf: goto 2d6
      // 2d2: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d5: athrow
      // 2d6: iadd
      // 2d7: iload 21
      // 2d9: goto 2e0
      // 2dc: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2df: athrow
      // 2e0: lload 12
      // 2e2: iload 9
      // 2e4: bipush 5
      // 2e5: anewarray 4
      // 2e8: dup_x1
      // 2e9: swap
      // 2ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ed: bipush 4
      // 2ee: swap
      // 2ef: aastore
      // 2f0: dup_x2
      // 2f1: dup_x2
      // 2f2: pop
      // 2f3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f6: bipush 3
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fe: bipush 2
      // 2ff: swap
      // 300: aastore
      // 301: dup_x1
      // 302: swap
      // 303: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 306: bipush 1
      // 307: swap
      // 308: aastore
      // 309: dup_x1
      // 30a: swap
      // 30b: bipush 0
      // 30c: swap
      // 30d: aastore
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47202 ]
      // 311: lload 2
      // 312: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: ifeq 3d2
      // 31a: aload 1
      // 31b: iload 7
      // 31d: iload 21
      // 31f: goto 326
      // 322: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 325: athrow
      // 326: iload 9
      // 328: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47203 ]
      // 32b: lload 2
      // 32c: lcmp
      // 32d: ifle 388
      // 330: bipush 1
      // 331: isub
      // 332: aload 20
      // 334: ifnull 388
      // 337: lload 12
      // 339: dup2_x1
      // 33a: pop2
      // 33b: bipush 5
      // 33c: anewarray 4
      // 33f: dup_x1
      // 340: swap
      // 341: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 344: bipush 4
      // 345: swap
      // 346: aastore
      // 347: dup_x2
      // 348: dup_x2
      // 349: pop
      // 34a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 34d: bipush 3
      // 34e: swap
      // 34f: aastore
      // 350: dup_x1
      // 351: swap
      // 352: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 355: bipush 2
      // 356: swap
      // 357: aastore
      // 358: dup_x1
      // 359: swap
      // 35a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35d: bipush 1
      // 35e: swap
      // 35f: aastore
      // 360: dup_x1
      // 361: swap
      // 362: bipush 0
      // 363: swap
      // 364: aastore
      // 365: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47204 ]
      // 368: lload 2
      // 369: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: ifeq 3d2
      // 371: goto 378
      // 374: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 377: athrow
      // 378: aload 1
      // 379: iload 7
      // 37b: iload 21
      // 37d: iload 9
      // 37f: bipush 1
      // 380: iadd
      // 381: goto 388
      // 384: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 387: athrow
      // 388: lload 12
      // 38a: dup2_x1
      // 38b: pop2
      // 38c: bipush 5
      // 38d: anewarray 4
      // 390: dup_x1
      // 391: swap
      // 392: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 395: bipush 4
      // 396: swap
      // 397: aastore
      // 398: dup_x2
      // 399: dup_x2
      // 39a: pop
      // 39b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39e: bipush 3
      // 39f: swap
      // 3a0: aastore
      // 3a1: dup_x1
      // 3a2: swap
      // 3a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a6: bipush 2
      // 3a7: swap
      // 3a8: aastore
      // 3a9: dup_x1
      // 3aa: swap
      // 3ab: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3ae: bipush 1
      // 3af: swap
      // 3b0: aastore
      // 3b1: dup_x1
      // 3b2: swap
      // 3b3: bipush 0
      // 3b4: swap
      // 3b5: aastore
      // 3b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47205 ]
      // 3b9: lload 2
      // 3ba: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: aload 20
      // 3c1: ifnull 3cf
      // 3c4: ifeq 3d2
      // 3c7: goto 3ce
      // 3ca: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3cd: athrow
      // 3ce: bipush 1
      // 3cf: goto 3d3
      // 3d2: bipush 0
      // 3d3: istore 23
      // 3d5: iload 23
      // 3d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47206 ]
      // 3da: lload 2
      // 3db: lcmp
      // 3dc: iflt 459
      // 3df: aload 20
      // 3e1: ifnull 459
      // 3e4: ifeq 3f4
      // 3e7: goto 3ee
      // 3ea: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ed: athrow
      // 3ee: bipush 0
      // 3ef: ireturn
      // 3f0: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f3: athrow
      // 3f4: aload 8
      // 3f6: aload 20
      // 3f8: lload 2
      // 3f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47207 ]
      // 3fc: lcmp
      // 3fd: ifgt 4a3
      // 400: ifnull 464
      // 403: new net/minecraft/class_2338
      // 406: dup
      // 407: iload 7
      // 409: iload 6
      // 40b: iload 9
      // 40d: invokespecial net/minecraft/class_2338.<init> (III)V
      // 410: lload 18
      // 412: bipush 3
      // 413: anewarray 4
      // 416: dup_x2
      // 417: dup_x2
      // 418: pop
      // 419: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41c: bipush 2
      // 41d: swap
      // 41e: aastore
      // 41f: dup_x1
      // 420: swap
      // 421: bipush 1
      // 422: swap
      // 423: aastore
      // 424: dup_x1
      // 425: swap
      // 426: bipush 0
      // 427: swap
      // 428: aastore
      // 429: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47208 ]
      // 42c: lload 2
      // 42d: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_1959; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 432: new net/minecraft/class_2338
      // 435: dup
      // 436: iload 7
      // 438: iload 21
      // 43a: iload 9
      // 43c: invokespecial net/minecraft/class_2338.<init> (III)V
      // 43f: aload 0
      // 440: bipush 6
      // 442: aaload
      // 443: checkcast java/lang/Integer
      // 446: invokevirtual java/lang/Integer.intValue ()I
      // 449: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47209 ]
      // 44c: lload 2
      // 44d: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;IJJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: goto 459
      // 455: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 458: athrow
      // 459: ifeq 462
      // 45c: bipush 0
      // 45d: ireturn
      // 45e: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 461: athrow
      // 462: aload 8
      // 464: aload 1
      // 465: lload 14
      // 467: iload 7
      // 469: iload 21
      // 46b: iload 9
      // 46d: iload 4
      // 46f: bipush 7
      // 471: anewarray 4
      // 474: dup_x1
      // 475: swap
      // 476: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 479: bipush 6
      // 47b: swap
      // 47c: aastore
      // 47d: dup_x1
      // 47e: swap
      // 47f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 482: bipush 5
      // 483: swap
      // 484: aastore
      // 485: dup_x1
      // 486: swap
      // 487: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 48a: bipush 4
      // 48b: swap
      // 48c: aastore
      // 48d: dup_x1
      // 48e: swap
      // 48f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 492: bipush 3
      // 493: swap
      // 494: aastore
      // 495: dup_x2
      // 496: dup_x2
      // 497: pop
      // 498: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49b: bipush 2
      // 49c: swap
      // 49d: aastore
      // 49e: dup_x1
      // 49f: swap
      // 4a0: bipush 1
      // 4a1: swap
      // 4a2: aastore
      // 4a3: dup_x1
      // 4a4: swap
      // 4a5: bipush 0
      // 4a6: swap
      // 4a7: aastore
      // 4a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47210 ]
      // 4ab: lload 2
      // 4ac: invokedynamic m (Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b1: ireturn
   }

   public static boolean _/* $VF was: 9*/(Object[] var0) {
      long var1 = (Long)var0[3];
      int var3 = (Integer)var0[4];
      6Z var6 = (6Z)var0[0];
      int var5 = (Integer)var0[1];
      int var4 = (Integer)var0[2];
      var1 = a ^ var1;
      long var7 = (var1 ^ (long)Constants.cl<"c",47211>()) & (long)Constants.cl<"c",47212>();
      int var10002 = var4 - 1;
      Object[] var10006 = new Object[]{null, null, null, var3};
      var10006[2] = var7;
      var10006[1] = var10002;
      var10006[0] = var5;
      return b<"x">(
         b<"x">(var6, var10006, (long)Constants.cl<"c",47213>(), var1), b<"Ë">((long)Constants.cl<"c",47214>(), var1), (long)Constants.cl<"c",47215>(), var1
      );
   }

   private static class_1959 _/* $VF was: 2*/(Object[] var0) {
      long var1 = (Long)var0[2];
      var1 = a ^ var1;
      return (class_1959)b<"x">(b<"x">((class_1937)var0[0], (class_2338)var0[1], (long)Constants.cl<"c",47216>(), var1), (long)Constants.cl<"c",47217>(), var1);
   }

   private static boolean _/* $VF was: 3*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 5
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 7
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 1
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 5
      // 021: dup
      // 022: bipush 4
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 3
      // 02b: dup
      // 02c: bipush 1
      // 02d: aaload
      // 02e: checkcast net/minecraft/class_1937
      // 031: astore 2
      // 032: dup
      // 033: bipush 2
      // 034: aaload
      // 035: checkcast dev/krypton/6Z
      // 038: astore 4
      // 03a: pop
      // 03b: getstatic dev/krypton/91.a J
      // 03e: lload 5
      // 040: lxor
      // 041: lstore 5
      // 043: lload 5
      // 045: dup2
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47218 ]
      // 049: lxor
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47219 ]
      // 04d: land
      // 04e: lstore 8
      // 050: pop2
      // 051: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 054: astore 10
      // 056: aload 4
      // 058: iload 1
      // 059: iload 3
      // 05a: bipush 1
      // 05b: isub
      // 05c: lload 8
      // 05e: iload 7
      // 060: bipush 4
      // 061: anewarray 4
      // 064: dup_x1
      // 065: swap
      // 066: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 069: bipush 3
      // 06a: swap
      // 06b: aastore
      // 06c: dup_x2
      // 06d: dup_x2
      // 06e: pop
      // 06f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 072: bipush 2
      // 073: swap
      // 074: aastore
      // 075: dup_x1
      // 076: swap
      // 077: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07a: bipush 1
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x1
      // 07e: swap
      // 07f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 082: bipush 0
      // 083: swap
      // 084: aastore
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47220 ]
      // 088: lload 5
      // 08a: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: astore 11
      // 091: aload 11
      // 093: aload 10
      // 095: ifnull 0be
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47221 ]
      // 09b: lload 5
      // 09d: invokedynamic Ë (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47222 ]
      // 0a5: lload 5
      // 0a7: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ifeq 0bc
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: bipush 0
      // 0b7: ireturn
      // 0b8: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bb: athrow
      // 0bc: aload 11
      // 0be: aload 10
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47223 ]
      // 0c3: lload 5
      // 0c5: lcmp
      // 0c6: iflt 0f4
      // 0c9: ifnull 0f2
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47224 ]
      // 0cf: lload 5
      // 0d1: invokedynamic Ë (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47225 ]
      // 0d9: lload 5
      // 0db: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ifeq 0f0
      // 0e3: goto 0ea
      // 0e6: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e9: athrow
      // 0ea: bipush 1
      // 0eb: ireturn
      // 0ec: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef: athrow
      // 0f0: aload 11
      // 0f2: aload 10
      // 0f4: ifnull 164
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47226 ]
      // 0fa: lload 5
      // 0fc: invokedynamic Ë (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47227 ]
      // 104: lload 5
      // 106: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifeq 162
      // 10e: goto 115
      // 111: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: aload 11
      // 117: aload 10
      // 119: ifnull 164
      // 11c: goto 123
      // 11f: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 122: athrow
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47228 ]
      // 126: lload 5
      // 128: invokedynamic Ë (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47229 ]
      // 130: lload 5
      // 132: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: checkcast java/lang/Integer
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47230 ]
      // 13d: lload 5
      // 13f: invokedynamic x (Ljava/lang/Object;JJ)I bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5558 ]
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47231 ]
      // 14a: lload 5
      // 14c: lxor
      // 14d: invokedynamic c (IJ)I bsm=dev/krypton/91.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: if_icmpne 162
      // 155: goto 15c
      // 158: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15b: athrow
      // 15c: bipush 1
      // 15d: ireturn
      // 15e: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: aload 11
      // 164: aload 2
      // 165: new net/minecraft/class_2338
      // 168: dup
      // 169: iload 1
      // 16a: iload 3
      // 16b: bipush 1
      // 16c: isub
      // 16d: iload 7
      // 16f: invokespecial net/minecraft/class_2338.<init> (III)V
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47232 ]
      // 175: lload 5
      // 177: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47233 ]
      // 17f: lload 5
      // 181: invokedynamic Ë (JJ)Lnet/minecraft/class_2350; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47234 ]
      // 189: lload 5
      // 18b: invokedynamic m (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ireturn
   }

   private static boolean _/* $VF was: 1*/(Object[] var0) {
      int var5 = (Integer)var0[1];
      int var4 = (Integer)var0[4];
      int var6 = (Integer)var0[2];
      long var2 = (Long)var0[3];
      6Z var1 = (6Z)var0[0];
      var2 = a ^ var2;
      long var7 = (var2 ^ (long)Constants.cl<"c",47235>()) & (long)Constants.cl<"c",47236>();
      Object[] var10006 = new Object[]{null, null, null, var4};
      var10006[2] = var7;
      var10006[1] = var6;
      var10006[0] = var5;
      return b<"x">(
         b<"x">(b<"x">(var1, var10006, (long)Constants.cl<"c",47237>(), var2), (long)Constants.cl<"c",47238>(), var2),
         b<"Ë">((long)Constants.cl<"c",47239>(), var2),
         (long)Constants.cl<"c",47240>(),
         var2
      );
   }

   private static boolean _/* $VF was: 5*/(Object[] var0) {
      int var3 = (Integer)var0[3];
      long var4 = (Long)var0[0];
      int var1 = (Integer)var0[2];
      var4 = a ^ var4;
      return b<"x">((class_1937)var0[1], var1 >> 4, var3 >> 4, (long)Constants.cl<"c",47241>(), var4);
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
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast dev/krypton/6Z
      // 007: astore 2
      // 008: dup
      // 009: bipush 4
      // 00a: aaload
      // 00b: checkcast java/lang/Integer
      // 00e: invokevirtual java/lang/Integer.intValue ()I
      // 011: istore 4
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 7
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 1
      // 028: dup
      // 029: bipush 6
      // 02b: aaload
      // 02c: checkcast java/lang/Integer
      // 02f: invokevirtual java/lang/Integer.intValue ()I
      // 032: istore 5
      // 034: dup
      // 035: bipush 5
      // 036: aaload
      // 037: checkcast java/lang/Integer
      // 03a: invokevirtual java/lang/Integer.intValue ()I
      // 03d: istore 6
      // 03f: pop
      // 040: getstatic dev/krypton/91.a J
      // 043: lload 7
      // 045: lxor
      // 046: lstore 7
      // 048: lload 7
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47242 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47243 ]
      // 052: land
      // 053: lstore 9
      // 055: pop2
      // 056: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 059: astore 11
      // 05b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5559 ]
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47244 ]
      // 061: lload 7
      // 063: lxor
      // 064: invokedynamic c (IJ)I bsm=dev/krypton/91.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: iload 5
      // 06b: isub
      // 06c: istore 12
      // 06e: iload 12
      // 070: aload 11
      // 072: ifnull 087
      // 075: ifge 085
      // 078: goto 07f
      // 07b: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07e: athrow
      // 07f: bipush 1
      // 080: ireturn
      // 081: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 084: athrow
      // 085: iload 12
      // 087: aload 11
      // 089: ifnull 0c3
      // 08c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5560 ]
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47245 ]
      // 092: lload 7
      // 094: lcmp
      // 095: iflt 0c2
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47246 ]
      // 09b: lload 7
      // 09d: lxor
      // 09e: invokedynamic c (IJ)I bsm=dev/krypton/91.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: if_icmple 0bd
      // 0a6: goto 0ad
      // 0a9: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ac: athrow
      // 0ad: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5561 ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47247 ]
      // 0b3: lload 7
      // 0b5: lxor
      // 0b6: invokedynamic c (IJ)I bsm=dev/krypton/91.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: istore 12
      // 0bd: iload 1
      // 0be: iload 12
      // 0c0: isub
      // 0c1: bipush 4
      // 0c2: ishr
      // 0c3: istore 13
      // 0c5: iload 13
      // 0c7: iload 1
      // 0c8: iload 12
      // 0ca: iadd
      // 0cb: bipush 4
      // 0cc: ishr
      // 0cd: if_icmpgt 13f
      // 0d0: iload 6
      // 0d2: iload 12
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47248 ]
      // 0d7: lload 7
      // 0d9: lcmp
      // 0da: iflt 151
      // 0dd: aload 11
      // 0df: ifnull 151
      // 0e2: isub
      // 0e3: bipush 4
      // 0e4: ishr
      // 0e5: istore 14
      // 0e7: iload 14
      // 0e9: iload 6
      // 0eb: iload 12
      // 0ed: iadd
      // 0ee: bipush 4
      // 0ef: ishr
      // 0f0: if_icmpgt 12e
      // 0f3: aload 0
      // 0f4: bipush 0
      // 0f5: aaload
      // 0f6: checkcast net/minecraft/class_1937
      // 0f9: iload 13
      // 0fb: iload 14
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47249 ]
      // 100: lload 7
      // 102: invokedynamic x (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 11
      // 109: ifnull 0c7
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47250 ]
      // 10f: lload 7
      // 111: lcmp
      // 112: ifle 0d2
      // 115: aload 11
      // 117: ifnull 125
      // 11a: ifne 126
      // 11d: goto 124
      // 120: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 123: athrow
      // 124: bipush 0
      // 125: ireturn
      // 126: iinc 14 1
      // 129: aload 11
      // 12b: ifnonnull 0e7
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47251 ]
      // 131: lload 7
      // 133: lcmp
      // 134: iflt 13f
      // 137: iinc 13 1
      // 13a: aload 11
      // 13c: ifnonnull 0c5
      // 13f: iload 12
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47252 ]
      // 144: lload 7
      // 146: lcmp
      // 147: iflt 0d2
      // 14a: ineg
      // 14b: istore 13
      // 14d: iload 13
      // 14f: iload 12
      // 151: if_icmpgt 295
      // 154: iload 12
      // 156: aload 11
      // 158: ifnull 296
      // 15b: goto 162
      // 15e: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: iload 13
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47253 ]
      // 167: lload 7
      // 169: invokedynamic m (IJJ)I bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: isub
      // 16f: istore 14
      // 171: iload 14
      // 173: ineg
      // 174: istore 15
      // 176: iload 15
      // 178: iload 14
      // 17a: if_icmpgt 284
      // 17d: iload 14
      // 17f: aload 11
      // 181: ifnull 14f
      // 184: iload 15
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47254 ]
      // 189: lload 7
      // 18b: invokedynamic m (IJJ)I bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: lload 7
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47255 ]
      // 195: lcmp
      // 196: ifge 151
      // 199: isub
      // 19a: istore 16
      // 19c: iload 16
      // 19e: ineg
      // 19f: istore 17
      // 1a1: iload 17
      // 1a3: iload 16
      // 1a5: if_icmpgt 273
      // 1a8: aload 2
      // 1a9: iload 1
      // 1aa: iload 13
      // 1ac: iadd
      // 1ad: iload 4
      // 1af: iload 15
      // 1b1: iadd
      // 1b2: iload 6
      // 1b4: iload 17
      // 1b6: iadd
      // 1b7: lload 9
      // 1b9: dup2_x1
      // 1ba: pop2
      // 1bb: bipush 4
      // 1bc: anewarray 4
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c4: bipush 3
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x2
      // 1c8: dup_x2
      // 1c9: pop
      // 1ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cd: bipush 2
      // 1ce: swap
      // 1cf: aastore
      // 1d0: dup_x1
      // 1d1: swap
      // 1d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1d5: bipush 1
      // 1d6: swap
      // 1d7: aastore
      // 1d8: dup_x1
      // 1d9: swap
      // 1da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1dd: bipush 0
      // 1de: swap
      // 1df: aastore
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47256 ]
      // 1e3: lload 7
      // 1e5: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47257 ]
      // 1ed: lload 7
      // 1ef: invokedynamic x (Ljava/lang/Object;JJ)I bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: aload 11
      // 1f6: ifnull 178
      // 1f9: istore 18
      // 1fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47258 ]
      // 1fe: lload 7
      // 200: lcmp
      // 201: ifle 295
      // 204: iload 18
      // 206: aload 11
      // 208: ifnull 244
      // 20b: ifne 21e
      // 20e: goto 215
      // 211: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 214: athrow
      // 215: lload 7
      // 217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47259 ]
      // 21a: lcmp
      // 21b: ifle 26b
      // 21e: iload 13
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47260 ]
      // 223: lload 7
      // 225: invokedynamic m (IJJ)I bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: iload 15
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47261 ]
      // 22f: lload 7
      // 231: invokedynamic m (IJJ)I bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: iadd
      // 237: iload 17
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47262 ]
      // 23c: lload 7
      // 23e: invokedynamic m (IJJ)I bsm=dev/krypton/91.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: iadd
      // 244: istore 19
      // 246: aload 11
      // 248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47263 ]
      // 24b: lload 7
      // 24d: lcmp
      // 24e: iflt 270
      // 251: ifnull 26e
      // 254: iload 18
      // 256: iload 19
      // 258: isub
      // 259: iload 5
      // 25b: if_icmplt 26b
      // 25e: goto 265
      // 261: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 264: athrow
      // 265: bipush 0
      // 266: ireturn
      // 267: invokestatic dev/krypton/91.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26a: athrow
      // 26b: iinc 17 1
      // 26e: aload 11
      // 270: ifnonnull 1a1
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47264 ]
      // 276: lload 7
      // 278: lcmp
      // 279: ifle 290
      // 27c: iinc 15 1
      // 27f: aload 11
      // 281: ifnonnull 176
      // 284: lload 7
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47265 ]
      // 289: lcmp
      // 28a: ifge 295
      // 28d: iinc 13 1
      // 290: aload 11
      // 292: ifnonnull 14d
      // 295: bipush 1
      // 296: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(91.class, 105);
      a();
      long var0 = a ^ 103806117326100L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[8];
      int var5 = 0;
      String var6 = "Ûh ë6\u0011vx\u009fP¦HW~Í\u0089Í\u0093\u001a/íVXTÙ\u007fn\u009b\u0019\u0092g³â£ß\u0007\u0083\u0012Nr\u001dÍ\u0012áØX·×";
      int var7 = "Ûh ë6\u0011vx\u009fP¦HW~Í\u0089Í\u0093\u001a/íVXTÙ\u007fn\u009b\u0019\u0092g³â£ß\u0007\u0083\u0012Nr\u001dÍ\u0012áØX·×".length();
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
                     b = var8;
                     c = new Integer[8];
                     4 = a<"c">(2944, var0 ^ 2639625228128710902L);
                     5 = a<"c">(14302, var0 ^ 8796400319854398636L);
                     1 = a<"c">(30542, var0 ^ 813102646169799738L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = ";ú|öî\u009d\u0085\n\u0085e°-u¼\u008cÝ";
                  var7 = ";ú|öî\u009d\u0085\n\u0085e°-u¼\u008cÝ".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",47266>()) ^ (int)Constants.ci<"c",5562>();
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
                  Cipher.getInstance((String)Constants.cs<"c",28935>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28936>()),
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
            throw new RuntimeException((String)Constants.cs<"c",28937>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5563>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5564>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5565>()) << 8
            | var10[7] & (int)Constants.ci<"c",5566>();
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
            (String)Constants.cs<"c",28938>() + (String)Constants.cs<"c",28939>() + var1 + (String)Constants.cs<"c",28940>() + var2.toString(), var5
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
               case 0 -> 0;
               case 1 -> 55;
               case 2 -> 42;
               case 3 -> 48;
               case 4 -> 1;
               case 5 -> 3;
               case 6 -> 58;
               case 7 -> 12;
               case 8 -> 27;
               case 9 -> 47;
               case 10 -> 56;
               case 11 -> 7;
               case 12 -> 29;
               case 13 -> 30;
               case 14 -> 18;
               case 15 -> 20;
               case 16 -> 49;
               case 17 -> 15;
               case 18 -> 61;
               case 19 -> 63;
               case 20 -> 25;
               case 21 -> 59;
               case 22 -> 4;
               case 23 -> 34;
               case 24 -> 52;
               case 25 -> 14;
               case 26 -> 36;
               case 27 -> 24;
               case 28 -> 46;
               case 29 -> 39;
               case 30 -> 31;
               case 31 -> 16;
               case 32 -> 26;
               case 33 -> 41;
               case 34 -> 22;
               case 35 -> 54;
               case 36 -> 38;
               case 37 -> 57;
               case 38 -> 6;
               case 39 -> 50;
               case 40 -> 37;
               case 41 -> 2;
               case 42 -> 45;
               case 43 -> 62;
               case 44 -> 17;
               case 45 -> 23;
               case 46 -> 13;
               case 47 -> 51;
               case 48 -> 28;
               case 49 -> 60;
               case 50 -> 8;
               case 51 -> 10;
               case 52 -> 35;
               case 53 -> 43;
               case 54 -> 44;
               case 55 -> 33;
               case 56 -> 19;
               case 57 -> 9;
               case 58 -> 5;
               case 59 -> 21;
               case 60 -> 32;
               case 61 -> 53;
               case 62 -> 40;
               default -> 11;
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
      e[0] = (String)Constants.cs<"c",28941>();
      var10000[1] = (String)Constants.cs<"c",28942>();
      var10000[2] = (String)Constants.cs<"c",28943>();
      var10000[3] = boolean.class;
      f[3] = (String)Constants.cs<"c",28944>();
      var10000[4] = (String)Constants.cs<"c",28945>();
      var10000[5] = (String)Constants.cs<"c",28946>();
      var10000[6] = (String)Constants.cs<"c",28947>();
      var10000[7] = (String)Constants.cs<"c",28948>();
      var10000[8] = (String)Constants.cs<"c",28949>();
      var10000[9] = (String)Constants.cs<"c",28950>();
      var10000[10] = (String)Constants.cs<"c",28951>();
      var10000[11] = (String)Constants.cs<"c",28952>();
      var10000[12] = (String)Constants.cs<"c",28953>();
      var10000[13] = (String)Constants.cs<"c",28954>();
      var10000[14] = (String)Constants.cs<"c",28955>();
      var10000[15] = int.class;
      f[15] = (String)Constants.cs<"c",28956>();
      var10000[16] = (String)Constants.cs<"c",28957>();
      var10000[17] = (String)Constants.cs<"c",28958>();
      var10000[18] = (String)Constants.cs<"c",28959>();
      var10000[19] = (String)Constants.cs<"c",28960>();
      var10000[20] = (String)Constants.cs<"c",28961>();
      var10000[21] = (String)Constants.cs<"c",28962>();
      var10000[22] = (String)Constants.cs<"c",28963>();
      var10000[23] = (String)Constants.cs<"c",28964>();
      var10000[24] = (String)Constants.cs<"c",28965>();
      var10000[25] = (String)Constants.cs<"c",28966>();
      var10000[26] = (String)Constants.cs<"c",28967>();
      var10000[27] = (String)Constants.cs<"c",28968>();
      var10000[28] = (String)Constants.cs<"c",28969>();
      var10000[29] = (String)Constants.cs<"c",28970>();
      var10000[30] = (String)Constants.cs<"c",28971>();
      var10000[31] = (String)Constants.cs<"c",28972>();
      var10000[32] = (String)Constants.cs<"c",28973>();
      var10000[33] = (String)Constants.cs<"c",28974>();
      var10000[34] = (String)Constants.cs<"c",28975>();
      var10000[35] = (String)Constants.cs<"c",28976>();
      var10000[36] = (String)Constants.cs<"c",28977>();
      var10000[37] = (String)Constants.cs<"c",28978>();
      var10000[38] = (String)Constants.cs<"c",28979>();
      var10000[39] = (String)Constants.cs<"c",28980>();
      var10000[40] = (String)Constants.cs<"c",28981>();
      var10000[41] = (String)Constants.cs<"c",28982>();
      var10000[42] = (String)Constants.cs<"c",28983>();
      var10000[43] = (String)Constants.cs<"c",28984>();
      var10000[44] = (String)Constants.cs<"c",28985>();
      var10000[45] = (String)Constants.cs<"c",28986>();
      var10000[46] = (String)Constants.cs<"c",28987>();
      var10000[47] = (String)Constants.cs<"c",28988>();
      var10000[48] = (String)Constants.cs<"c",28989>();
      var10000[49] = (String)Constants.cs<"c",28990>();
      var10000[50] = (String)Constants.cs<"c",28991>();
      var10000[51] = (String)Constants.cs<"c",28992>();
      var10000[52] = (String)Constants.cs<"c",28993>();
      var10000[53] = (String)Constants.cs<"c",28994>();
      var10000[54] = (String)Constants.cs<"c",28995>();
      var10000[55] = (String)Constants.cs<"c",28996>();
      var10000[56] = (String)Constants.cs<"c",28997>();
      var10000[57] = (String)Constants.cs<"c",28998>();
      var10000[58] = (String)Constants.cs<"c",28999>();
      var10000[59] = (String)Constants.cs<"c",29000>();
      var10000[60] = (String)Constants.cs<"c",29001>();
      var10000[61] = (String)Constants.cs<"c",29002>();
      var10000[62] = (String)Constants.cs<"c",29003>();
      var10000[63] = (String)Constants.cs<"c",29004>();
      var10000[64] = (String)Constants.cs<"c",29005>();
      var10000[65] = (String)Constants.cs<"c",29006>();
      var10000[66] = (String)Constants.cs<"c",29007>();
      var10000[67] = (String)Constants.cs<"c",29008>();
      var10000[68] = (String)Constants.cs<"c",29009>();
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

   private static native Field a(Class var0, String var1, Class var2);

   private static native Field b(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",29010>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29011>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",47267>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29012>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47268>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",29013>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29014>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29015>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",47269>(), 0L);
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
         if (var8 != 199 && var8 != 'p' && var8 != 203 && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29016>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29017>()))
            .append((String)Constants.cs<"c",29018>())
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
            (String)Constants.cs<"c",29019>() + (String)Constants.cs<"c",29020>() + var1 + (String)Constants.cs<"c",29021>() + var2.toString(), var5
         );
      }
   }
}
