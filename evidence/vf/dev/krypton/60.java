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

public class 60 extends 5u {
   private 4X 1;
   private 4j 9;
   private 4U 8;
   private final Map 6;
   private static final long b = dev.krypton.d.a(-2443843966361924798L, 8300746171326167809L, MethodHandles.lookup().lookupClass()).a(247658060020894L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[91];
   private static final String[] j = new String[91];

   public _0/* $VF was: 60*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",33228>()) & (long)Constants.cl<"c",33229>();
      super(var3);
      this.6 = new HashMap();
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 4*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/60.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33230 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33231 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33232 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33233 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33234 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33235 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33236 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33237 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33238 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33239 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33240 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33241 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33242 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33243 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33244 ]
      // 053: land
      // 054: lstore 16
      // 056: pop2
      // 057: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 05a: astore 29
      // 05c: aload 0
      // 05d: aload 29
      // 05f: ifnonnull 086
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33245 ]
      // 065: lload 2
      // 066: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33246 ]
      // 06e: lload 2
      // 06f: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifnull 0a7
      // 077: goto 07e
      // 07a: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07d: athrow
      // 07e: aload 0
      // 07f: goto 086
      // 082: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 085: athrow
      // 086: aload 29
      // 088: ifnonnull 0ad
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33247 ]
      // 08e: lload 2
      // 08f: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33248 ]
      // 097: lload 2
      // 098: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifnonnull 0ac
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a6: athrow
      // 0a7: return
      // 0a8: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33249 ]
      // 0b0: lload 2
      // 0b1: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/4U; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: lload 14
      // 0b8: bipush 1
      // 0b9: anewarray 131
      // 0bc: dup_x2
      // 0bd: dup_x2
      // 0be: pop
      // 0bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c2: bipush 0
      // 0c3: swap
      // 0c4: aastore
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33250 ]
      // 0c8: lload 2
      // 0c9: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33251 ]
      // 0d1: lload 2
      // 0d2: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ifeq 0df
      // 0da: return
      // 0db: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0de: athrow
      // 0df: aload 1
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33252 ]
      // 0e3: lload 2
      // 0e4: invokedynamic ý (Ljava/lang/Object;JJ)F bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: fstore 30
      // 0eb: aload 0
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33253 ]
      // 0ef: lload 2
      // 0f0: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33254 ]
      // 0f8: lload 2
      // 0f9: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33255 ]
      // 101: lload 2
      // 102: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33256 ]
      // 10a: lload 2
      // 10b: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: astore 31
      // 112: aload 31
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33257 ]
      // 117: lload 2
      // 118: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ifeq 44d
      // 120: aload 31
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33258 ]
      // 125: lload 2
      // 126: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: checkcast net/minecraft/class_1297
      // 12e: astore 32
      // 130: aload 32
      // 132: aload 29
      // 134: ifnonnull 15d
      // 137: aload 0
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33259 ]
      // 13b: lload 2
      // 13c: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33260 ]
      // 144: lload 2
      // 145: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: if_acmpne 15b
      // 14d: goto 154
      // 150: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 153: athrow
      // 154: goto 112
      // 157: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15a: athrow
      // 15b: aload 32
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33261 ]
      // 160: lload 2
      // 161: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1299; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: astore 33
      // 168: aload 0
      // 169: aload 29
      // 16b: ifnonnull 1a8
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33262 ]
      // 171: lload 2
      // 172: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/4U; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: lload 6
      // 179: aload 33
      // 17b: bipush 2
      // 17c: anewarray 131
      // 17f: dup_x1
      // 180: swap
      // 181: bipush 1
      // 182: swap
      // 183: aastore
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33263 ]
      // 190: lload 2
      // 191: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ifne 1a7
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: goto 112
      // 1a3: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a6: athrow
      // 1a7: aload 0
      // 1a8: aload 33
      // 1aa: aload 0
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33264 ]
      // 1ae: lload 2
      // 1af: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: lload 16
      // 1b6: bipush 1
      // 1b7: anewarray 131
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33265 ]
      // 1c6: lload 2
      // 1c7: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: lload 10
      // 1ce: bipush 3
      // 1cf: anewarray 131
      // 1d2: dup_x2
      // 1d3: dup_x2
      // 1d4: pop
      // 1d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d8: bipush 2
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x1
      // 1dc: swap
      // 1dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e0: bipush 1
      // 1e1: swap
      // 1e2: aastore
      // 1e3: dup_x1
      // 1e4: swap
      // 1e5: bipush 0
      // 1e6: swap
      // 1e7: aastore
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33266 ]
      // 1eb: lload 2
      // 1ec: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: astore 34
      // 1f3: fload 30
      // 1f5: f2d
      // 1f6: aload 32
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33267 ]
      // 1fb: lload 2
      // 1fc: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aload 32
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33268 ]
      // 206: lload 2
      // 207: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33269 ]
      // 20f: lload 2
      // 210: invokedynamic f (DDDJJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: dstore 35
      // 217: fload 30
      // 219: f2d
      // 21a: aload 32
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33270 ]
      // 21f: lload 2
      // 220: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: aload 32
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33271 ]
      // 22a: lload 2
      // 22b: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33272 ]
      // 233: lload 2
      // 234: invokedynamic f (DDDJJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: dstore 37
      // 23b: fload 30
      // 23d: f2d
      // 23e: aload 32
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33273 ]
      // 243: lload 2
      // 244: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: aload 32
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33274 ]
      // 24e: lload 2
      // 24f: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33275 ]
      // 257: lload 2
      // 258: invokedynamic f (DDDJJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: dstore 39
      // 25f: aload 32
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33276 ]
      // 264: lload 2
      // 265: invokedynamic Æ (Ljava/lang/Object;JJ)F bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 410 ]
      // 26d: fdiv
      // 26e: fstore 41
      // 270: aload 1
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33277 ]
      // 274: lload 2
      // 275: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: dload 35
      // 27c: d2f
      // 27d: fload 41
      // 27f: fsub
      // 280: f2d
      // 281: dload 37
      // 283: aload 29
      // 285: ifnonnull 37c
      // 288: d2f
      // 289: f2d
      // 28a: dload 39
      // 28c: d2f
      // 28d: fload 41
      // 28f: fsub
      // 290: f2d
      // 291: dload 35
      // 293: d2f
      // 294: fload 41
      // 296: fadd
      // 297: f2d
      // 298: dload 37
      // 29a: d2f
      // 29b: aload 32
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33278 ]
      // 2a0: lload 2
      // 2a1: invokedynamic Æ (Ljava/lang/Object;JJ)F bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: fadd
      // 2a7: f2d
      // 2a8: dload 39
      // 2aa: d2f
      // 2ab: fload 41
      // 2ad: fadd
      // 2ae: f2d
      // 2af: aload 34
      // 2b1: aload 34
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33279 ]
      // 2b6: lload 2
      // 2b7: invokedynamic L (JJ)Ldev/krypton/1H; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: bipush 0
      // 2bd: lload 12
      // 2bf: bipush 11
      // 2c1: anewarray 131
      // 2c4: dup_x2
      // 2c5: dup_x2
      // 2c6: pop
      // 2c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ca: bipush 10
      // 2cc: swap
      // 2cd: aastore
      // 2ce: dup_x1
      // 2cf: swap
      // 2d0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d3: bipush 9
      // 2d5: swap
      // 2d6: aastore
      // 2d7: dup_x1
      // 2d8: swap
      // 2d9: bipush 8
      // 2db: swap
      // 2dc: aastore
      // 2dd: dup_x1
      // 2de: swap
      // 2df: bipush 7
      // 2e1: swap
      // 2e2: aastore
      // 2e3: dup_x1
      // 2e4: swap
      // 2e5: bipush 6
      // 2e7: swap
      // 2e8: aastore
      // 2e9: dup_x2
      // 2ea: dup_x2
      // 2eb: pop
      // 2ec: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ef: bipush 5
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x2
      // 2f3: dup_x2
      // 2f4: pop
      // 2f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2f8: bipush 4
      // 2f9: swap
      // 2fa: aastore
      // 2fb: dup_x2
      // 2fc: dup_x2
      // 2fd: pop
      // 2fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 301: bipush 3
      // 302: swap
      // 303: aastore
      // 304: dup_x2
      // 305: dup_x2
      // 306: pop
      // 307: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30a: bipush 2
      // 30b: swap
      // 30c: aastore
      // 30d: dup_x2
      // 30e: dup_x2
      // 30f: pop
      // 310: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 313: bipush 1
      // 314: swap
      // 315: aastore
      // 316: dup_x2
      // 317: dup_x2
      // 318: pop
      // 319: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31c: bipush 0
      // 31d: swap
      // 31e: aastore
      // 31f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33280 ]
      // 322: lload 2
      // 323: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: aload 0
      // 329: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33281 ]
      // 32c: lload 2
      // 32d: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: lload 8
      // 334: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33282 ]
      // 337: lload 2
      // 338: invokedynamic Æ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: ifeq 448
      // 340: goto 347
      // 343: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 346: athrow
      // 347: aload 1
      // 348: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33283 ]
      // 34b: lload 2
      // 34c: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33284 ]
      // 354: lload 2
      // 355: invokedynamic L (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33285 ]
      // 35d: lload 2
      // 35e: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33286 ]
      // 366: lload 2
      // 367: invokedynamic L (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33287 ]
      // 36f: lload 2
      // 370: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: goto 37c
      // 378: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37b: athrow
      // 37c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33288 ]
      // 37f: lload 2
      // 380: invokedynamic L (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33289 ]
      // 388: lload 2
      // 389: invokedynamic ý (Ljava/lang/Object;JJ)D bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: dload 35
      // 390: dload 37
      // 392: aload 32
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33290 ]
      // 397: lload 2
      // 398: invokedynamic Æ (Ljava/lang/Object;JJ)F bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 411 ]
      // 3a0: fdiv
      // 3a1: f2d
      // 3a2: dadd
      // 3a3: dload 39
      // 3a5: aload 0
      // 3a6: aload 33
      // 3a8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3720 ]
      // 3ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33291 ]
      // 3ae: lload 2
      // 3af: lxor
      // 3b0: invokedynamic e (IJ)I bsm=dev/krypton/60.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: lload 10
      // 3b7: bipush 3
      // 3b8: anewarray 131
      // 3bb: dup_x2
      // 3bc: dup_x2
      // 3bd: pop
      // 3be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c1: bipush 2
      // 3c2: swap
      // 3c3: aastore
      // 3c4: dup_x1
      // 3c5: swap
      // 3c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c9: bipush 1
      // 3ca: swap
      // 3cb: aastore
      // 3cc: dup_x1
      // 3cd: swap
      // 3ce: bipush 0
      // 3cf: swap
      // 3d0: aastore
      // 3d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33292 ]
      // 3d4: lload 2
      // 3d5: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: astore 18
      // 3dc: dstore 19
      // 3de: dstore 21
      // 3e0: dstore 23
      // 3e2: dstore 25
      // 3e4: dstore 27
      // 3e6: lload 4
      // 3e8: dload 27
      // 3ea: dload 25
      // 3ec: dload 23
      // 3ee: dload 21
      // 3f0: dload 19
      // 3f2: aload 18
      // 3f4: bipush 8
      // 3f6: anewarray 131
      // 3f9: dup_x1
      // 3fa: swap
      // 3fb: bipush 7
      // 3fd: swap
      // 3fe: aastore
      // 3ff: dup_x2
      // 400: dup_x2
      // 401: pop
      // 402: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 405: bipush 6
      // 407: swap
      // 408: aastore
      // 409: dup_x2
      // 40a: dup_x2
      // 40b: pop
      // 40c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 40f: bipush 5
      // 410: swap
      // 411: aastore
      // 412: dup_x2
      // 413: dup_x2
      // 414: pop
      // 415: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 418: bipush 4
      // 419: swap
      // 41a: aastore
      // 41b: dup_x2
      // 41c: dup_x2
      // 41d: pop
      // 41e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 421: bipush 3
      // 422: swap
      // 423: aastore
      // 424: dup_x2
      // 425: dup_x2
      // 426: pop
      // 427: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 42a: bipush 2
      // 42b: swap
      // 42c: aastore
      // 42d: dup_x2
      // 42e: dup_x2
      // 42f: pop
      // 430: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 433: bipush 1
      // 434: swap
      // 435: aastore
      // 436: dup_x2
      // 437: dup_x2
      // 438: pop
      // 439: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 43c: bipush 0
      // 43d: swap
      // 43e: aastore
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33293 ]
      // 442: lload 2
      // 443: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: aload 29
      // 44a: ifnull 112
      // 44d: return
   }

   private 2l _/* $VF was: 0*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast net/minecraft/class_1299
      // 01c: astore 3
      // 01d: pop
      // 01e: getstatic dev/krypton/60.b J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33294 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33295 ]
      // 030: land
      // 031: lstore 6
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33296 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33297 ]
      // 03b: land
      // 03c: lstore 8
      // 03e: pop2
      // 03f: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 042: astore 10
      // 044: aload 0
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33298 ]
      // 048: lload 4
      // 04a: invokedynamic ý (Ljava/lang/Object;JJ)Ldev/krypton/4U; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: lload 6
      // 051: aload 3
      // 052: bipush 2
      // 053: anewarray 131
      // 056: dup_x1
      // 057: swap
      // 058: bipush 1
      // 059: swap
      // 05a: aastore
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 061: bipush 0
      // 062: swap
      // 063: aastore
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33299 ]
      // 067: lload 4
      // 069: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 11
      // 070: aload 11
      // 072: aload 10
      // 074: ifnonnull 0ca
      // 077: ifnull 0b4
      // 07a: goto 081
      // 07d: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 080: athrow
      // 081: new dev/krypton/2l
      // 084: dup
      // 085: aload 11
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33300 ]
      // 08a: lload 4
      // 08c: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: aload 11
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33301 ]
      // 096: lload 4
      // 098: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: aload 11
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33302 ]
      // 0a2: lload 4
      // 0a4: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: iload 2
      // 0aa: lload 8
      // 0ac: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 0af: areturn
      // 0b0: invokestatic dev/krypton/60.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33303 ]
      // 0b8: lload 4
      // 0ba: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: aload 3
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33304 ]
      // 0c3: lload 4
      // 0c5: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: checkcast [I
      // 0cd: astore 12
      // 0cf: aload 12
      // 0d1: ifnonnull 19f
      // 0d4: new java/util/Random
      // 0d7: dup
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33305 ]
      // 0db: lload 4
      // 0dd: invokedynamic L (JJ)Lnet/minecraft/class_7922; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: aload 3
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33306 ]
      // 0e6: lload 4
      // 0e8: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33307 ]
      // 0f0: lload 4
      // 0f2: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: i2l
      // 0f8: invokespecial java/util/Random.<init> (J)V
      // 0fb: astore 13
      // 0fd: bipush 3
      // 0fe: newarray 10
      // 100: dup
      // 101: bipush 0
      // 102: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3721 ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33308 ]
      // 108: lload 4
      // 10a: lxor
      // 10b: invokedynamic e (IJ)I bsm=dev/krypton/60.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 13
      // 112: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3722 ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33309 ]
      // 118: lload 4
      // 11a: lxor
      // 11b: invokedynamic e (IJ)I bsm=dev/krypton/60.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33310 ]
      // 123: lload 4
      // 125: invokedynamic Æ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: iadd
      // 12b: iastore
      // 12c: dup
      // 12d: bipush 1
      // 12e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3723 ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33311 ]
      // 134: lload 4
      // 136: lxor
      // 137: invokedynamic e (IJ)I bsm=dev/krypton/60.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: aload 13
      // 13e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3724 ]
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33312 ]
      // 144: lload 4
      // 146: lxor
      // 147: invokedynamic e (IJ)I bsm=dev/krypton/60.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33313 ]
      // 14f: lload 4
      // 151: invokedynamic Æ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: iadd
      // 157: iastore
      // 158: dup
      // 159: bipush 2
      // 15a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3725 ]
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33314 ]
      // 160: lload 4
      // 162: lxor
      // 163: invokedynamic e (IJ)I bsm=dev/krypton/60.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: aload 13
      // 16a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3726 ]
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33315 ]
      // 170: lload 4
      // 172: lxor
      // 173: invokedynamic e (IJ)I bsm=dev/krypton/60.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33316 ]
      // 17b: lload 4
      // 17d: invokedynamic Æ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: iadd
      // 183: iastore
      // 184: astore 12
      // 186: aload 0
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33317 ]
      // 18a: lload 4
      // 18c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: aload 3
      // 192: aload 12
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33318 ]
      // 197: lload 4
      // 199: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/60.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: pop
      // 19f: new dev/krypton/2l
      // 1a2: dup
      // 1a3: aload 12
      // 1a5: bipush 0
      // 1a6: iaload
      // 1a7: aload 12
      // 1a9: bipush 1
      // 1aa: iaload
      // 1ab: aload 12
      // 1ad: bipush 2
      // 1ae: iaload
      // 1af: iload 2
      // 1b0: lload 8
      // 1b2: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 1b5: areturn
   }

   static {
      a.b804821ee8d998c32.a.init(60.class, 35);
      b();
      long var0 = b ^ 132541805441318L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[9];
      int var5 = 0;
      String var6 = "#\u0088BL(ÿ\u0001\u0080\u0014'pß\u008dVH¤-\u0080l\u0084\nô!ÙÌ0\u009e¶\u001cbFÞß\u0014#\u0088ÅT\u008c\u0083`3à\u001fÊå&Þçê\u008a/K\u0000ØB";
      int var7 = "#\u0088BL(ÿ\u0001\u0080\u0014'pß\u008dVH¤-\u0080l\u0084\nô!ÙÌ0\u009e¶\u001cbFÞß\u0014#\u0088ÅT\u008c\u0083`3à\u001fÊå&Þçê\u008a/K\u0000ØB"
         .length();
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
                     c = var8;
                     d = new Integer[9];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "#\u009fé\u007fGT\u0089¿]\u0006\u0001\u0006J Eª";
                  var7 = "#\u009fé\u007fGT\u0089¿]\u0006\u0001\u0006J Eª".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",33319>()) ^ (int)Constants.ci<"c",3727>();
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
                  Cipher.getInstance((String)Constants.cs<"c",19413>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",19414>()),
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
            throw new RuntimeException((String)Constants.cs<"c",19415>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3728>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3729>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3730>()) << 8
            | var10[7] & (int)Constants.ci<"c",3731>();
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
            (String)Constants.cs<"c",19416>() + (String)Constants.cs<"c",19417>() + var1 + (String)Constants.cs<"c",19418>() + var2.toString(), var5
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
               case 0 -> 55;
               case 1 -> 29;
               case 2 -> 19;
               case 3 -> 38;
               case 4 -> 56;
               case 5 -> 17;
               case 6 -> 39;
               case 7 -> 4;
               case 8 -> 3;
               case 9 -> 42;
               case 10 -> 31;
               case 11 -> 30;
               case 12 -> 60;
               case 13 -> 7;
               case 14 -> 22;
               case 15 -> 41;
               case 16 -> 54;
               case 17 -> 20;
               case 18 -> 15;
               case 19 -> 44;
               case 20 -> 21;
               case 21 -> 49;
               case 22 -> 12;
               case 23 -> 36;
               case 24 -> 35;
               case 25 -> 8;
               case 26 -> 24;
               case 27 -> 34;
               case 28 -> 50;
               case 29 -> 53;
               case 30 -> 10;
               case 31 -> 47;
               case 32 -> 43;
               case 33 -> 32;
               case 34 -> 57;
               case 35 -> 51;
               case 36 -> 5;
               case 37 -> 23;
               case 38 -> 18;
               case 39 -> 13;
               case 40 -> 6;
               case 41 -> 46;
               case 42 -> 63;
               case 43 -> 33;
               case 44 -> 1;
               case 45 -> 45;
               case 46 -> 61;
               case 47 -> 14;
               case 48 -> 40;
               case 49 -> 16;
               case 50 -> 27;
               case 51 -> 52;
               case 52 -> 26;
               case 53 -> 37;
               case 54 -> 62;
               case 55 -> 2;
               case 56 -> 0;
               case 57 -> 28;
               case 58 -> 25;
               case 59 -> 48;
               case 60 -> 9;
               case 61 -> 58;
               case 62 -> 11;
               default -> 59;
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
      i[0] = (String)Constants.cs<"c",19419>();
      var10000[1] = int.class;
      j[1] = (String)Constants.cs<"c",19420>();
      var10000[2] = (String)Constants.cs<"c",19421>();
      var10000[3] = (String)Constants.cs<"c",19422>();
      var10000[4] = (String)Constants.cs<"c",19423>();
      var10000[5] = (String)Constants.cs<"c",19424>();
      var10000[6] = (String)Constants.cs<"c",19425>();
      var10000[7] = (String)Constants.cs<"c",19426>();
      var10000[8] = (String)Constants.cs<"c",19427>();
      var10000[9] = (String)Constants.cs<"c",19428>();
      var10000[10] = (String)Constants.cs<"c",19429>();
      var10000[11] = (String)Constants.cs<"c",19430>();
      var10000[12] = (String)Constants.cs<"c",19431>();
      var10000[13] = double.class;
      j[13] = (String)Constants.cs<"c",19432>();
      var10000[14] = (String)Constants.cs<"c",19433>();
      var10000[15] = (String)Constants.cs<"c",19434>();
      var10000[16] = (String)Constants.cs<"c",19435>();
      var10000[17] = float.class;
      j[17] = (String)Constants.cs<"c",19436>();
      var10000[18] = (String)Constants.cs<"c",19437>();
      var10000[19] = boolean.class;
      j[19] = (String)Constants.cs<"c",19438>();
      var10000[20] = (String)Constants.cs<"c",19439>();
      var10000[21] = (String)Constants.cs<"c",19440>();
      var10000[22] = (String)Constants.cs<"c",19441>();
      var10000[23] = (String)Constants.cs<"c",19442>();
      var10000[24] = (String)Constants.cs<"c",19443>();
      var10000[25] = (String)Constants.cs<"c",19444>();
      var10000[26] = (String)Constants.cs<"c",19445>();
      var10000[27] = (String)Constants.cs<"c",19446>();
      var10000[28] = (String)Constants.cs<"c",19447>();
      var10000[29] = void.class;
      j[29] = (String)Constants.cs<"c",19448>();
      var10000[30] = (String)Constants.cs<"c",19449>();
      var10000[31] = (String)Constants.cs<"c",19450>();
      var10000[32] = (String)Constants.cs<"c",19451>();
      var10000[33] = (String)Constants.cs<"c",19452>();
      var10000[34] = long.class;
      j[34] = (String)Constants.cs<"c",19453>();
      var10000[35] = (String)Constants.cs<"c",19454>();
      var10000[36] = (String)Constants.cs<"c",19455>();
      var10000[37] = (String)Constants.cs<"c",19456>();
      var10000[38] = (String)Constants.cs<"c",19457>();
      var10000[39] = (String)Constants.cs<"c",19458>();
      var10000[40] = (String)Constants.cs<"c",19459>();
      var10000[41] = (String)Constants.cs<"c",19460>();
      var10000[42] = (String)Constants.cs<"c",19461>();
      var10000[43] = (String)Constants.cs<"c",19462>();
      var10000[44] = (String)Constants.cs<"c",19463>();
      var10000[45] = (String)Constants.cs<"c",19464>();
      var10000[46] = (String)Constants.cs<"c",19465>();
      var10000[47] = (String)Constants.cs<"c",19466>();
      var10000[48] = (String)Constants.cs<"c",19467>();
      var10000[49] = (String)Constants.cs<"c",19468>();
      var10000[50] = (String)Constants.cs<"c",19469>();
      var10000[51] = (String)Constants.cs<"c",19470>();
      var10000[52] = (String)Constants.cs<"c",19471>();
      var10000[53] = (String)Constants.cs<"c",19472>();
      var10000[54] = (String)Constants.cs<"c",19473>();
      var10000[55] = (String)Constants.cs<"c",19474>();
      var10000[56] = (String)Constants.cs<"c",19475>();
      var10000[57] = (String)Constants.cs<"c",19476>();
      var10000[58] = (String)Constants.cs<"c",19477>();
      var10000[59] = (String)Constants.cs<"c",19478>();
      var10000[60] = (String)Constants.cs<"c",19479>();
      var10000[61] = (String)Constants.cs<"c",19480>();
      var10000[62] = (String)Constants.cs<"c",19481>();
      var10000[63] = (String)Constants.cs<"c",19482>();
      var10000[64] = (String)Constants.cs<"c",19483>();
      var10000[65] = (String)Constants.cs<"c",19484>();
      var10000[66] = (String)Constants.cs<"c",19485>();
      var10000[67] = (String)Constants.cs<"c",19486>();
      var10000[68] = (String)Constants.cs<"c",19487>();
      var10000[69] = (String)Constants.cs<"c",19488>();
      var10000[70] = (String)Constants.cs<"c",19489>();
      var10000[71] = (String)Constants.cs<"c",19490>();
      var10000[72] = (String)Constants.cs<"c",19491>();
      var10000[73] = (String)Constants.cs<"c",19492>();
      var10000[74] = (String)Constants.cs<"c",19493>();
      var10000[75] = (String)Constants.cs<"c",19494>();
      var10000[76] = (String)Constants.cs<"c",19495>();
      var10000[77] = (String)Constants.cs<"c",19496>();
      var10000[78] = (String)Constants.cs<"c",19497>();
      var10000[79] = (String)Constants.cs<"c",19498>();
      var10000[80] = (String)Constants.cs<"c",19499>();
      var10000[81] = (String)Constants.cs<"c",19500>();
      var10000[82] = (String)Constants.cs<"c",19501>();
      var10000[83] = (String)Constants.cs<"c",19502>();
      var10000[84] = (String)Constants.cs<"c",19503>();
      var10000[85] = (String)Constants.cs<"c",19504>();
      var10000[86] = (String)Constants.cs<"c",19505>();
      var10000[87] = (String)Constants.cs<"c",19506>();
      var10000[88] = (String)Constants.cs<"c",19507>();
      var10000[89] = (String)Constants.cs<"c",19508>();
      var10000[90] = (String)Constants.cs<"c",19509>();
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

            if (var12.getName().equals((String)Constants.cs<"c",19510>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",19511>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",33320>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",19512>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",33321>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",19513>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",19514>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",19515>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",33322>(), 0L);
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
         if (var8 != 253 && var8 != 233 && var8 != 'L' && var8 != 'b') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",19516>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",19517>()))
            .append((String)Constants.cs<"c",19518>())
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
            (String)Constants.cs<"c",19519>() + (String)Constants.cs<"c",19520>() + var1 + (String)Constants.cs<"c",19521>() + var2.toString(), var5
         );
      }
   }
}
