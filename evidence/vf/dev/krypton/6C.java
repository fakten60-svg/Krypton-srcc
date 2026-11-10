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

public class 6c extends 5u {
   private 4j 8;
   private 4j 1;
   private 4j 5;
   private 4X 4;
   private static final long b = dev.krypton.d.a(-5550404770195290701L, -1467840023478689339L, MethodHandles.lookup().lookupClass()).a(145593436198530L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[49];
   private static final String[] j = new String[49];

   public _c/* $VF was: 6c*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",37941>()) & (long)Constants.cl<"c",37942>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 6*/(2m param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6c.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37943 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37944 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37945 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37946 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37947 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: aload 0
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37948 ]
      // 024: lload 2
      // 025: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37949 ]
      // 02d: lload 2
      // 02e: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37950 ]
      // 036: lload 2
      // 037: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: astore 9
      // 03e: aload 0
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37951 ]
      // 042: lload 2
      // 043: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37952 ]
      // 04b: lload 2
      // 04c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37953 ]
      // 054: lload 2
      // 055: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: astore 10
      // 05c: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 05f: aload 9
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37954 ]
      // 064: lload 2
      // 065: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: astore 11
      // 06c: aload 0
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37955 ]
      // 070: lload 2
      // 071: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37956 ]
      // 079: lload 2
      // 07a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37957 ]
      // 082: lload 2
      // 083: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37958 ]
      // 08b: lload 2
      // 08c: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: astore 12
      // 093: astore 8
      // 095: aload 9
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37959 ]
      // 09a: lload 2
      // 09b: invokedynamic ô (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37960 ]
      // 0a3: lload 2
      // 0a4: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 8
      // 0ab: ifnull 133
      // 0ae: ifne 112
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: aload 10
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37961 ]
      // 0bd: lload 2
      // 0be: invokedynamic ô (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37962 ]
      // 0c6: lload 2
      // 0c7: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 8
      // 0ce: ifnull 133
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: ifne 112
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: aload 8
      // 0e5: ifnull 113
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ee: athrow
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37963 ]
      // 0f2: lload 2
      // 0f3: invokedynamic E (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: lload 4
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37964 ]
      // 0fd: lload 2
      // 0fe: invokedynamic s (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ifeq 112
      // 106: goto 10d
      // 109: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10c: athrow
      // 10d: return
      // 10e: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 111: athrow
      // 112: aload 0
      // 113: aload 8
      // 115: ifnull 1e6
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37965 ]
      // 11b: lload 2
      // 11c: invokedynamic E (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: lload 4
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37966 ]
      // 126: lload 2
      // 127: invokedynamic s (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: goto 133
      // 12f: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 132: athrow
      // 133: ifne 1bd
      // 136: aload 11
      // 138: instanceof net/minecraft/class_1747
      // 13b: aload 8
      // 13d: ifnull 194
      // 140: goto 147
      // 143: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 146: athrow
      // 147: ifne 16c
      // 14a: goto 151
      // 14d: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 150: athrow
      // 151: aload 12
      // 153: instanceof net/minecraft/class_1747
      // 156: aload 8
      // 158: ifnull 1b9
      // 15b: goto 162
      // 15e: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: ifeq 198
      // 165: goto 16c
      // 168: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16b: athrow
      // 16c: aload 0
      // 16d: aload 8
      // 16f: ifnull 1e6
      // 172: goto 179
      // 175: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 178: athrow
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37967 ]
      // 17c: lload 2
      // 17d: invokedynamic E (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: lload 4
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37968 ]
      // 187: lload 2
      // 188: invokedynamic s (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: goto 194
      // 190: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 193: athrow
      // 194: ifne 1bd
      // 197: return
      // 198: aload 0
      // 199: aload 8
      // 19b: ifnull 1e6
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37969 ]
      // 1a1: lload 2
      // 1a2: invokedynamic E (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: lload 4
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37970 ]
      // 1ac: lload 2
      // 1ad: invokedynamic s (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: goto 1b9
      // 1b5: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b8: athrow
      // 1b9: ifne 1bd
      // 1bc: return
      // 1bd: aload 11
      // 1bf: aload 8
      // 1c1: ifnull 207
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37971 ]
      // 1c7: lload 2
      // 1c8: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37972 ]
      // 1d0: lload 2
      // 1d1: invokedynamic ô (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37973 ]
      // 1d9: lload 2
      // 1da: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: goto 1e6
      // 1e2: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e5: athrow
      // 1e6: ifnull 1ea
      // 1e9: return
      // 1ea: aload 12
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37974 ]
      // 1ef: lload 2
      // 1f0: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37975 ]
      // 1f8: lload 2
      // 1f9: invokedynamic ô (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37976 ]
      // 201: lload 2
      // 202: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: ifnull 20b
      // 20a: return
      // 20b: aload 9
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37977 ]
      // 210: lload 2
      // 211: invokedynamic ô (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: aload 8
      // 218: ifnull 240
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37978 ]
      // 21e: lload 2
      // 21f: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ifne 2ac
      // 227: goto 22e
      // 22a: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22d: athrow
      // 22e: aload 9
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37979 ]
      // 233: lload 2
      // 234: invokedynamic ô (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: goto 240
      // 23c: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23f: athrow
      // 240: aload 8
      // 242: ifnull 276
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37980 ]
      // 248: lload 2
      // 249: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ifne 2ac
      // 251: goto 258
      // 254: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 257: athrow
      // 258: aload 10
      // 25a: aload 8
      // 25c: ifnull 28b
      // 25f: goto 266
      // 262: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 265: athrow
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37981 ]
      // 269: lload 2
      // 26a: invokedynamic ô (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: goto 276
      // 272: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 275: athrow
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37982 ]
      // 279: lload 2
      // 27a: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: ifne 2ac
      // 282: aload 10
      // 284: goto 28b
      // 287: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28a: athrow
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37983 ]
      // 28e: lload 2
      // 28f: invokedynamic ô (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37984 ]
      // 297: lload 2
      // 298: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: aload 8
      // 29f: ifnull 2be
      // 2a2: ifeq 2ad
      // 2a5: goto 2ac
      // 2a8: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ab: athrow
      // 2ac: return
      // 2ad: aload 11
      // 2af: aload 8
      // 2b1: ifnull 2c3
      // 2b4: instanceof net/minecraft/class_1811
      // 2b7: goto 2be
      // 2ba: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2bd: athrow
      // 2be: ifne 2c9
      // 2c1: aload 12
      // 2c3: instanceof net/minecraft/class_1811
      // 2c6: ifeq 2ce
      // 2c9: return
      // 2ca: invokestatic dev/krypton/6c.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cd: athrow
      // 2ce: aload 1
      // 2cf: aload 0
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37985 ]
      // 2d3: lload 2
      // 2d4: invokedynamic E (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: lload 6
      // 2db: bipush 1
      // 2dc: anewarray 174
      // 2df: dup_x2
      // 2e0: dup_x2
      // 2e1: pop
      // 2e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e5: bipush 0
      // 2e6: swap
      // 2e7: aastore
      // 2e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37986 ]
      // 2eb: lload 2
      // 2ec: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 37987 ]
      // 2f4: lload 2
      // 2f5: invokedynamic K (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6c.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: return
   }

   private Boolean _/* $VF was: 1*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",37988>()) & (long)Constants.cl<"c",37989>();
      0Z[] var5 = dev.krypton.1.6();

      try {
         boolean var10000 = c<"s">(c<"E">(this, (long)Constants.cl<"c",37990>(), var1), var3, (long)Constants.cl<"c",37991>(), var1);
         if (var5 == null) {
            return c<"N">(var10000, (long)Constants.cl<"c",37992>(), var1);
         }

         if (!var10000) {
            return c<"N">(true, (long)Constants.cl<"c",37992>(), var1);
         }
      } catch (2Q var6) {
         throw a(var6);
      }

      return c<"N">(false, (long)Constants.cl<"c",37992>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(6c.class, 169);
      b();
      long var0 = b ^ 86787537769851L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[5];
      int var5 = 0;
      String var6 = "lÊ)ÛTõ\u0013\u00820\u0002û\u0095\u007fA½o»ÊGðù\u008a\u001c\u0006";
      int var7 = "lÊ)ÛTõ\u0013\u00820\u0002û\u0095\u007fA½o»ÊGðù\u008a\u001c\u0006".length();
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
                     d = new Integer[5];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "¥)9\u0015/úT3\u001cu¯î6w¥ó";
                  var7 = "¥)9\u0015/úT3\u001cu¯î6w¥ó".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",37993>()) ^ (int)Constants.ci<"c",4509>();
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
                  Cipher.getInstance((String)Constants.cs<"c",22577>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",22578>()),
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
            throw new RuntimeException((String)Constants.cs<"c",22579>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4510>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4511>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4512>()) << 8
            | var10[7] & (int)Constants.ci<"c",4513>();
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
            (String)Constants.cs<"c",22580>() + (String)Constants.cs<"c",22581>() + var1 + (String)Constants.cs<"c",22582>() + var2.toString(), var5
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
               case 0 -> 14;
               case 1 -> 52;
               case 2 -> 32;
               case 3 -> 7;
               case 4 -> 55;
               case 5 -> 58;
               case 6 -> 62;
               case 7 -> 31;
               case 8 -> 4;
               case 9 -> 16;
               case 10 -> 57;
               case 11 -> 54;
               case 12 -> 24;
               case 13 -> 60;
               case 14 -> 27;
               case 15 -> 26;
               case 16 -> 35;
               case 17 -> 61;
               case 18 -> 41;
               case 19 -> 42;
               case 20 -> 43;
               case 21 -> 34;
               case 22 -> 28;
               case 23 -> 40;
               case 24 -> 19;
               case 25 -> 47;
               case 26 -> 39;
               case 27 -> 13;
               case 28 -> 53;
               case 29 -> 15;
               case 30 -> 23;
               case 31 -> 48;
               case 32 -> 49;
               case 33 -> 12;
               case 34 -> 5;
               case 35 -> 10;
               case 36 -> 37;
               case 37 -> 18;
               case 38 -> 59;
               case 39 -> 36;
               case 40 -> 1;
               case 41 -> 17;
               case 42 -> 25;
               case 43 -> 51;
               case 44 -> 21;
               case 45 -> 8;
               case 46 -> 56;
               case 47 -> 9;
               case 48 -> 6;
               case 49 -> 29;
               case 50 -> 2;
               case 51 -> 20;
               case 52 -> 0;
               case 53 -> 3;
               case 54 -> 38;
               case 55 -> 45;
               case 56 -> 44;
               case 57 -> 30;
               case 58 -> 33;
               case 59 -> 50;
               case 60 -> 63;
               case 61 -> 46;
               case 62 -> 22;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",22583>();
      var10000[1] = int.class;
      j[1] = (String)Constants.cs<"c",22584>();
      var10000[2] = (String)Constants.cs<"c",22585>();
      var10000[3] = (String)Constants.cs<"c",22586>();
      var10000[4] = (String)Constants.cs<"c",22587>();
      var10000[5] = (String)Constants.cs<"c",22588>();
      var10000[6] = (String)Constants.cs<"c",22589>();
      var10000[7] = (String)Constants.cs<"c",22590>();
      var10000[8] = (String)Constants.cs<"c",22591>();
      var10000[9] = (String)Constants.cs<"c",22592>();
      var10000[10] = long.class;
      j[10] = (String)Constants.cs<"c",22593>();
      var10000[11] = boolean.class;
      j[11] = (String)Constants.cs<"c",22594>();
      var10000[12] = (String)Constants.cs<"c",22595>();
      var10000[13] = (String)Constants.cs<"c",22596>();
      var10000[14] = (String)Constants.cs<"c",22597>();
      var10000[15] = (String)Constants.cs<"c",22598>();
      var10000[16] = (String)Constants.cs<"c",22599>();
      var10000[17] = (String)Constants.cs<"c",22600>();
      var10000[18] = (String)Constants.cs<"c",22601>();
      var10000[19] = (String)Constants.cs<"c",22602>();
      var10000[20] = (String)Constants.cs<"c",22603>();
      var10000[21] = void.class;
      j[21] = (String)Constants.cs<"c",22604>();
      var10000[22] = (String)Constants.cs<"c",22605>();
      var10000[23] = (String)Constants.cs<"c",22606>();
      var10000[24] = (String)Constants.cs<"c",22607>();
      var10000[25] = (String)Constants.cs<"c",22608>();
      var10000[26] = (String)Constants.cs<"c",22609>();
      var10000[27] = (String)Constants.cs<"c",22610>();
      var10000[28] = (String)Constants.cs<"c",22611>();
      var10000[29] = (String)Constants.cs<"c",22612>();
      var10000[30] = (String)Constants.cs<"c",22613>();
      var10000[31] = (String)Constants.cs<"c",22614>();
      var10000[32] = (String)Constants.cs<"c",22615>();
      var10000[33] = (String)Constants.cs<"c",22616>();
      var10000[34] = (String)Constants.cs<"c",22617>();
      var10000[35] = (String)Constants.cs<"c",22618>();
      var10000[36] = (String)Constants.cs<"c",22619>();
      var10000[37] = (String)Constants.cs<"c",22620>();
      var10000[38] = (String)Constants.cs<"c",22621>();
      var10000[39] = (String)Constants.cs<"c",22622>();
      var10000[40] = (String)Constants.cs<"c",22623>();
      var10000[41] = (String)Constants.cs<"c",22624>();
      var10000[42] = (String)Constants.cs<"c",22625>();
      var10000[43] = (String)Constants.cs<"c",22626>();
      var10000[44] = (String)Constants.cs<"c",22627>();
      var10000[45] = (String)Constants.cs<"c",22628>();
      var10000[46] = (String)Constants.cs<"c",22629>();
      var10000[47] = (String)Constants.cs<"c",22630>();
      var10000[48] = (String)Constants.cs<"c",22631>();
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

            if (var12.getName().equals((String)Constants.cs<"c",22632>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",22633>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",37994>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",22634>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",37995>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",22635>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",22636>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",22637>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",37996>(), 0L);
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
         if (var8 != 'E' && var8 != 'K' && var8 != 244 && var8 != 210) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",22638>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",22639>()))
            .append((String)Constants.cs<"c",22640>())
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
            (String)Constants.cs<"c",22641>() + (String)Constants.cs<"c",22642>() + var1 + (String)Constants.cs<"c",22643>() + var2.toString(), var5
         );
      }
   }
}
