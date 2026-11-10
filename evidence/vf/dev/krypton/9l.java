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

public class 9l {
   private final String 1;
   private int 9;
   private static final long a = dev.krypton.d.a(-954198340981222148L, 8765026875910484860L, MethodHandles.lookup().lookupClass()).a(146929093127638L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;
   private static final Object[] f = new Object[26];
   private static final String[] g = new String[26];

   _l/* $VF was: 9l*/(String var1, long var2) {
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",47948>()) & (long)Constants.cl<"c",47949>();
      super();
      this.1 = var1;
      b<"Ú">(this, new Object[]{var4}, (long)Constants.cl<"c",47950>(), var2);
   }

   boolean _/* $VF was: 6*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/9l.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47951 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47952 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 22: astore 6
      // 24: aload 0
      // 25: lload 4
      // 27: bipush 1
      // 28: anewarray 4
      // 2b: dup_x2
      // 2c: dup_x2
      // 2d: pop
      // 2e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31: bipush 0
      // 32: swap
      // 33: aastore
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47953 ]
      // 37: lload 2
      // 38: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 0
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47954 ]
      // 41: lload 2
      // 42: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 6
      // 49: ifnonnull 71
      // 4c: aload 0
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47955 ]
      // 50: lload 2
      // 51: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47956 ]
      // 59: lload 2
      // 5a: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: if_icmpge 74
      // 62: goto 69
      // 65: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 68: athrow
      // 69: bipush 1
      // 6a: goto 71
      // 6d: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 70: athrow
      // 71: goto 75
      // 74: bipush 0
      // 75: ireturn
   }

   boolean _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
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
      // 00b: pop
      // 00c: getstatic dev/krypton/9l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnonnull 04a
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47957 ]
      // 020: lload 2
      // 021: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 0
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47958 ]
      // 02a: lload 2
      // 02b: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47959 ]
      // 033: lload 2
      // 034: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: if_icmplt 049
      // 03c: goto 043
      // 03f: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 042: athrow
      // 043: bipush 0
      // 044: ireturn
      // 045: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 048: athrow
      // 049: aload 0
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47960 ]
      // 04d: lload 2
      // 04e: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: aload 0
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47961 ]
      // 057: lload 2
      // 058: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47962 ]
      // 060: lload 2
      // 061: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: istore 5
      // 068: iload 5
      // 06a: lload 2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47963 ]
      // 06e: lcmp
      // 06f: ifge 0ba
      // 072: aload 4
      // 074: ifnonnull 0ba
      // 077: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5633 ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47964 ]
      // 07c: lload 2
      // 07d: lxor
      // 07e: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: if_icmplt 0b1
      // 086: goto 08d
      // 089: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 08c: athrow
      // 08d: iload 5
      // 08f: aload 4
      // 091: ifnonnull 109
      // 094: goto 09b
      // 097: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 09a: athrow
      // 09b: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5634 ]
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47965 ]
      // 0a0: lload 2
      // 0a1: lxor
      // 0a2: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: if_icmple 101
      // 0aa: goto 0b1
      // 0ad: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b0: athrow
      // 0b1: iload 5
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b9: athrow
      // 0ba: aload 4
      // 0bc: lload 2
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47966 ]
      // 0c0: lcmp
      // 0c1: ifge 0e8
      // 0c4: ifnonnull 0e6
      // 0c7: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5635 ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47967 ]
      // 0cc: lload 2
      // 0cd: lxor
      // 0ce: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: if_icmplt 10c
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0dc: athrow
      // 0dd: iload 5
      // 0df: goto 0e6
      // 0e2: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e5: athrow
      // 0e6: aload 4
      // 0e8: ifnonnull 109
      // 0eb: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5636 ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47968 ]
      // 0f0: lload 2
      // 0f1: lxor
      // 0f2: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: if_icmpgt 10c
      // 0fa: goto 101
      // 0fd: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 100: athrow
      // 101: bipush 1
      // 102: goto 109
      // 105: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 108: athrow
      // 109: goto 10d
      // 10c: bipush 0
      // 10d: ireturn
   }

   char _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",47969>()) & (long)Constants.cl<"c",47970>();
      String var10000 = b<"ù">(this, (long)Constants.cl<"c",47971>(), var2);
      int var10003 = b<"ù">(this, (long)Constants.cl<"c",47972>(), var2);
      b<"Ý">(this, var10003 + 1, (long)Constants.cl<"c",47973>(), var2);
      char var6 = b<"Ú">(var10000, var10003, (long)Constants.cl<"c",47974>(), var2);
      b<"Ú">(this, new Object[]{var4}, (long)Constants.cl<"c",47975>(), var2);
      return var6;
   }

   double _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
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
      // 00b: pop
      // 00c: getstatic dev/krypton/9l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47976 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47977 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: aload 0
      // 020: lload 4
      // 022: bipush 1
      // 023: anewarray 4
      // 026: dup_x2
      // 027: dup_x2
      // 028: pop
      // 029: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02c: bipush 0
      // 02d: swap
      // 02e: aastore
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47978 ]
      // 032: lload 2
      // 033: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 0
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47979 ]
      // 03c: lload 2
      // 03d: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: istore 7
      // 044: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 047: aload 0
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47980 ]
      // 04b: lload 2
      // 04c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47981 ]
      // 054: lload 2
      // 055: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: istore 8
      // 05c: astore 6
      // 05e: aload 0
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47982 ]
      // 062: lload 2
      // 063: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 6
      // 06a: ifnonnull 115
      // 06d: iload 8
      // 06f: if_icmpge 114
      // 072: goto 079
      // 075: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 078: athrow
      // 079: aload 0
      // 07a: aload 6
      // 07c: ifnonnull 0ff
      // 07f: goto 086
      // 082: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 085: athrow
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47983 ]
      // 089: lload 2
      // 08a: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 0
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47984 ]
      // 093: lload 2
      // 094: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47985 ]
      // 09c: lload 2
      // 09d: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5637 ]
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47986 ]
      // 0a7: lload 2
      // 0a8: lxor
      // 0a9: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: if_icmpeq 0f7
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b7: athrow
      // 0b8: aload 0
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47987 ]
      // 0bc: lload 2
      // 0bd: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 0
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47988 ]
      // 0c6: lload 2
      // 0c7: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47989 ]
      // 0cf: lload 2
      // 0d0: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 6
      // 0d7: ifnonnull 115
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e0: athrow
      // 0e1: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5638 ]
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47990 ]
      // 0e6: lload 2
      // 0e7: lxor
      // 0e8: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: if_icmpne 114
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0fe: athrow
      // 0ff: dup
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47991 ]
      // 103: lload 2
      // 104: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: bipush 1
      // 10a: iadd
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47992 ]
      // 10e: lload 2
      // 10f: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: bipush 0
      // 115: istore 9
      // 117: aload 0
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47993 ]
      // 11b: lload 2
      // 11c: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: iload 8
      // 123: if_icmpge 200
      // 126: aload 0
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47994 ]
      // 12a: lload 2
      // 12b: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 0
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47995 ]
      // 134: lload 2
      // 135: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47996 ]
      // 13d: lload 2
      // 13e: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: istore 10
      // 145: iload 10
      // 147: aload 6
      // 149: lload 2
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47997 ]
      // 14d: lcmp
      // 14e: ifgt 156
      // 151: ifnonnull 212
      // 154: aload 6
      // 156: lload 2
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47998 ]
      // 15a: lcmp
      // 15b: ifge 1a9
      // 15e: ifnonnull 1a7
      // 161: goto 168
      // 164: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 167: athrow
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 47999 ]
      // 16b: lload 2
      // 16c: invokedynamic ß (CJJ)Z bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ifeq 1a5
      // 174: goto 17b
      // 177: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 17a: athrow
      // 17b: aload 0
      // 17c: lload 2
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48000 ]
      // 180: lcmp
      // 181: ifge 118
      // 184: dup
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48001 ]
      // 188: lload 2
      // 189: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: bipush 1
      // 18f: iadd
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48002 ]
      // 193: lload 2
      // 194: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: aload 6
      // 19b: ifnull 117
      // 19e: goto 1a5
      // 1a1: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1a4: athrow
      // 1a5: iload 10
      // 1a7: aload 6
      // 1a9: ifnonnull 212
      // 1ac: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5639 ]
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48003 ]
      // 1b1: lload 2
      // 1b2: lxor
      // 1b3: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: if_icmpne 200
      // 1bb: goto 1c2
      // 1be: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1c1: athrow
      // 1c2: iload 9
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48004 ]
      // 1c7: lload 2
      // 1c8: lcmp
      // 1c9: iflt 212
      // 1cc: aload 6
      // 1ce: ifnonnull 212
      // 1d1: goto 1d8
      // 1d4: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1d7: athrow
      // 1d8: ifne 200
      // 1db: goto 1e2
      // 1de: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 1e1: athrow
      // 1e2: bipush 1
      // 1e3: istore 9
      // 1e5: aload 6
      // 1e7: aload 0
      // 1e8: dup
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48005 ]
      // 1ec: lload 2
      // 1ed: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: bipush 1
      // 1f3: iadd
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48006 ]
      // 1f7: lload 2
      // 1f8: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ifnull 117
      // 200: aload 0
      // 201: lload 2
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48007 ]
      // 205: lcmp
      // 206: ifge 127
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48008 ]
      // 20c: lload 2
      // 20d: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 6
      // 214: ifnonnull 40b
      // 217: iload 8
      // 219: if_icmpge 409
      // 21c: goto 223
      // 21f: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 222: athrow
      // 223: aload 0
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48009 ]
      // 227: lload 2
      // 228: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: aload 0
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48010 ]
      // 231: lload 2
      // 232: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48011 ]
      // 23a: lload 2
      // 23b: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: lload 2
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48012 ]
      // 244: lcmp
      // 245: ifge 2de
      // 248: aload 6
      // 24a: ifnonnull 2de
      // 24d: goto 254
      // 250: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 253: athrow
      // 254: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5640 ]
      // 257: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48013 ]
      // 25a: lload 2
      // 25b: lxor
      // 25c: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: if_icmpeq 2ab
      // 264: goto 26b
      // 267: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 26a: athrow
      // 26b: aload 0
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48014 ]
      // 26f: lload 2
      // 270: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: aload 0
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48015 ]
      // 279: lload 2
      // 27a: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48016 ]
      // 282: lload 2
      // 283: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: aload 6
      // 28a: ifnonnull 40b
      // 28d: goto 294
      // 290: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 293: athrow
      // 294: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5641 ]
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48017 ]
      // 29a: lload 2
      // 29b: lxor
      // 29c: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: if_icmpne 409
      // 2a4: goto 2ab
      // 2a7: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2aa: athrow
      // 2ab: aload 0
      // 2ac: aload 6
      // 2ae: ifnonnull 389
      // 2b1: goto 2b8
      // 2b4: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2b7: athrow
      // 2b8: dup
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48018 ]
      // 2bc: lload 2
      // 2bd: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: bipush 1
      // 2c3: iadd
      // 2c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48019 ]
      // 2c7: lload 2
      // 2c8: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: aload 0
      // 2ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48020 ]
      // 2d1: lload 2
      // 2d2: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: goto 2de
      // 2da: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2dd: athrow
      // 2de: iload 8
      // 2e0: if_icmpge 388
      // 2e3: aload 0
      // 2e4: aload 6
      // 2e6: ifnonnull 373
      // 2e9: goto 2f0
      // 2ec: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 2ef: athrow
      // 2f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48021 ]
      // 2f3: lload 2
      // 2f4: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: aload 0
      // 2fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48022 ]
      // 2fd: lload 2
      // 2fe: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48023 ]
      // 306: lload 2
      // 307: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5642 ]
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48024 ]
      // 312: lload 2
      // 313: lxor
      // 314: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: if_icmpeq 36b
      // 31c: goto 323
      // 31f: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 322: athrow
      // 323: aload 0
      // 324: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48025 ]
      // 327: lload 2
      // 328: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: aload 0
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48026 ]
      // 331: lload 2
      // 332: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48027 ]
      // 33a: lload 2
      // 33b: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48028 ]
      // 343: lload 2
      // 344: lcmp
      // 345: iflt 392
      // 348: aload 6
      // 34a: ifnonnull 392
      // 34d: goto 354
      // 350: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 353: athrow
      // 354: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5643 ]
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48029 ]
      // 35a: lload 2
      // 35b: lxor
      // 35c: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: if_icmpne 388
      // 364: goto 36b
      // 367: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 36a: athrow
      // 36b: aload 0
      // 36c: goto 373
      // 36f: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 372: athrow
      // 373: dup
      // 374: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48030 ]
      // 377: lload 2
      // 378: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: bipush 1
      // 37e: iadd
      // 37f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48031 ]
      // 382: lload 2
      // 383: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: aload 0
      // 389: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48032 ]
      // 38c: lload 2
      // 38d: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: iload 8
      // 394: if_icmpge 409
      // 397: aload 0
      // 398: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48033 ]
      // 39b: lload 2
      // 39c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: aload 0
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48034 ]
      // 3a5: lload 2
      // 3a6: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48035 ]
      // 3ae: lload 2
      // 3af: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: aload 6
      // 3b6: ifnonnull 40b
      // 3b9: goto 3c0
      // 3bc: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3bf: athrow
      // 3c0: aload 6
      // 3c2: ifnonnull 40b
      // 3c5: goto 3cc
      // 3c8: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3cb: athrow
      // 3cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48036 ]
      // 3cf: lload 2
      // 3d0: invokedynamic ß (CJJ)Z bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: ifeq 409
      // 3d8: goto 3df
      // 3db: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 3de: athrow
      // 3df: aload 0
      // 3e0: dup
      // 3e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48037 ]
      // 3e4: lload 2
      // 3e5: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: bipush 1
      // 3eb: iadd
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48038 ]
      // 3ef: lload 2
      // 3f0: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: aload 6
      // 3f7: ifnull 388
      // 3fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48039 ]
      // 3fd: lload 2
      // 3fe: lcmp
      // 3ff: iflt 409
      // 402: goto 409
      // 405: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 408: athrow
      // 409: iload 7
      // 40b: aload 0
      // 40c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48040 ]
      // 40f: lload 2
      // 410: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: if_icmpne 453
      // 418: new java/lang/IllegalStateException
      // 41b: dup
      // 41c: new java/lang/StringBuilder
      // 41f: dup
      // 420: invokespecial java/lang/StringBuilder.<init> ()V
      // 423: getstatic dev/krypton/9l.b Ljava/lang/String;
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48041 ]
      // 429: lload 2
      // 42a: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: aload 0
      // 430: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48042 ]
      // 433: lload 2
      // 434: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48043 ]
      // 43c: lload 2
      // 43d: invokedynamic Ú (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48044 ]
      // 445: lload 2
      // 446: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 44e: athrow
      // 44f: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 452: athrow
      // 453: aload 0
      // 454: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48045 ]
      // 457: lload 2
      // 458: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: iload 7
      // 45f: aload 0
      // 460: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48046 ]
      // 463: lload 2
      // 464: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48047 ]
      // 46c: lload 2
      // 46d: invokedynamic Ú (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48048 ]
      // 475: lload 2
      // 476: invokedynamic ß (Ljava/lang/Object;JJ)D bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: dstore 10
      // 47d: aload 0
      // 47e: lload 4
      // 480: bipush 1
      // 481: anewarray 4
      // 484: dup_x2
      // 485: dup_x2
      // 486: pop
      // 487: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48a: bipush 0
      // 48b: swap
      // 48c: aastore
      // 48d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48049 ]
      // 490: lload 2
      // 491: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: dload 10
      // 498: lload 2
      // 499: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48050 ]
      // 49c: lcmp
      // 49d: ifge 4ac
      // 4a0: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 4a3: ifnonnull 4b3
      // 4a6: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 29762 ]
      // 4a9: invokestatic dev/krypton/4.4 (Ljava/lang/String;)V
      // 4ac: goto 4b3
      // 4af: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 4b2: athrow
      // 4b3: dreturn
   }

   private void _/* $VF was: 6*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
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
      // 00b: pop
      // 00c: getstatic dev/krypton/9l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48051 ]
      // 01b: lload 2
      // 01c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48052 ]
      // 024: lload 2
      // 025: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: istore 5
      // 02c: aload 0
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48053 ]
      // 030: lload 2
      // 031: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: iload 5
      // 038: if_icmpge 13a
      // 03b: aload 0
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48054 ]
      // 03f: lload 2
      // 040: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: aload 0
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48055 ]
      // 049: lload 2
      // 04a: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48056 ]
      // 052: lload 2
      // 053: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: istore 6
      // 05a: aload 4
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48057 ]
      // 05f: lload 2
      // 060: lcmp
      // 061: iflt 137
      // 064: ifnonnull 135
      // 067: iload 6
      // 069: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5644 ]
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48058 ]
      // 06f: lload 2
      // 070: lxor
      // 071: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: if_icmpeq 118
      // 079: goto 080
      // 07c: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 07f: athrow
      // 080: iload 6
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48059 ]
      // 085: lload 2
      // 086: lcmp
      // 087: ifle 0b6
      // 08a: aload 4
      // 08c: ifnonnull 0b6
      // 08f: goto 096
      // 092: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 095: athrow
      // 096: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5645 ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48060 ]
      // 09c: lload 2
      // 09d: lxor
      // 09e: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: if_icmpeq 118
      // 0a6: goto 0ad
      // 0a9: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0ac: athrow
      // 0ad: iload 6
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0b5: athrow
      // 0b6: aload 4
      // 0b8: lload 2
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48061 ]
      // 0bc: lcmp
      // 0bd: ifgt 0e5
      // 0c0: ifnonnull 0e3
      // 0c3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5646 ]
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48062 ]
      // 0c9: lload 2
      // 0ca: lxor
      // 0cb: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: if_icmpeq 118
      // 0d3: goto 0da
      // 0d6: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0d9: athrow
      // 0da: iload 6
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0e2: athrow
      // 0e3: aload 4
      // 0e5: ifnonnull 108
      // 0e8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5647 ]
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48063 ]
      // 0ee: lload 2
      // 0ef: lxor
      // 0f0: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: if_icmpeq 118
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 0fe: athrow
      // 0ff: iload 6
      // 101: goto 108
      // 104: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 107: athrow
      // 108: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5648 ]
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48064 ]
      // 10e: lload 2
      // 10f: lxor
      // 110: invokedynamic a (IJ)I bsm=dev/krypton/9l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: if_icmpne 13a
      // 118: aload 0
      // 119: dup
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48065 ]
      // 11d: lload 2
      // 11e: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: bipush 1
      // 124: iadd
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48066 ]
      // 128: lload 2
      // 129: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: goto 135
      // 131: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 134: athrow
      // 135: aload 4
      // 137: ifnull 02c
      // 13a: return
   }

   private void _/* $VF was: 2*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/9l.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/4.4 ()Ljava/lang/String;
      // 15: astore 4
      // 17: aload 0
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48067 ]
      // 1b: lload 2
      // 1c: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48068 ]
      // 24: lload 2
      // 25: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: istore 5
      // 2c: aload 0
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48069 ]
      // 30: lload 2
      // 31: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: iload 5
      // 38: if_icmpge 92
      // 3b: aload 0
      // 3c: aload 4
      // 3e: ifnonnull 78
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48070 ]
      // 44: lload 2
      // 45: invokedynamic ù (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 0
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48071 ]
      // 4e: lload 2
      // 4f: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48072 ]
      // 57: lload 2
      // 58: invokedynamic Ú (Ljava/lang/Object;IJJ)C bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48073 ]
      // 60: lload 2
      // 61: invokedynamic ß (CJJ)Z bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ifeq 92
      // 69: goto 70
      // 6c: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 6f: athrow
      // 70: aload 0
      // 71: goto 78
      // 74: invokestatic dev/krypton/9l.a (Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;
      // 77: athrow
      // 78: dup
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48074 ]
      // 7c: lload 2
      // 7d: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: bipush 1
      // 83: iadd
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48075 ]
      // 87: lload 2
      // 88: invokedynamic Ý (Ljava/lang/Object;IJJ)V bsm=dev/krypton/9l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: aload 4
      // 8f: ifnull 2c
      // 92: lload 2
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 48076 ]
      // 96: lcmp
      // 97: ifge 8d
      // 9a: return
   }

   static {
      a();
      long var11 = a ^ 4551714158798L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("j&Bà«>çg\u0000}\u0013ü\u0015M\u000e\u001aÛBõ\u0081°¹qU\u0080!Ý[\u0090Sgd¤ÕÓ\u0005*^\u009a(".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      b = var22;
      e = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[16];
      int var3 = 0;
      String var4 = "²¥ã*Û&#\u00adöõ¶VÛ\u009aCýãJA~Z\u001c{Ùù÷ù\u0000>ÂWbÆé×Ï\u0014\u001c\u0082;°RßÝ¯ÂWÕ\u0011\u0098\u000ee¾ÏU\u0005\u008cz\u008a\u0005qfm}ZBðÒ?í¿'\u000e\u0084Z\u009fw\"\"\u0017=¢ÿ/º;ç\u00859üÝ1L(bF¼\u00185øb\u0090Îµ\u009du\u0091\u001f»èÈN";
      int var5 = "²¥ã*Û&#\u00adöõ¶VÛ\u009aCýãJA~Z\u001c{Ùù÷ù\u0000>ÂWbÆé×Ï\u0014\u001c\u0082;°RßÝ¯ÂWÕ\u0011\u0098\u000ee¾ÏU\u0005\u008cz\u008a\u0005qfm}ZBðÒ?í¿'\u000e\u0084Z\u009fw\"\"\u0017=¢ÿ/º;ç\u00859üÝ1L(bF¼\u00185øb\u0090Îµ\u009du\u0091\u001f»èÈN"
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[16];
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "z\u0095lðÅFF=°÷ä¸Ø\u0090`\u0004";
                  var5 = "z\u0095lðÅFF=°÷ä¸Ø\u0090`\u0004".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
         }
      }
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5649>() & var0[var4]) < 192) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",48077>()) ^ (int)Constants.ci<"c",5650>();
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
                  Cipher.getInstance((String)Constants.cs<"c",29763>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",29764>()),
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
            throw new RuntimeException((String)Constants.cs<"c",29765>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5651>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5652>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5653>()) << 8
            | var10[7] & (int)Constants.ci<"c",5654>();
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
            (String)Constants.cs<"c",29766>() + (String)Constants.cs<"c",29767>() + var1 + (String)Constants.cs<"c",29768>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 59;
               case 1 -> 4;
               case 2 -> 1;
               case 3 -> 33;
               case 4 -> 31;
               case 5 -> 35;
               case 6 -> 29;
               case 7 -> 6;
               case 8 -> 10;
               case 9 -> 2;
               case 10 -> 11;
               case 11 -> 43;
               case 12 -> 28;
               case 13 -> 34;
               case 14 -> 15;
               case 15 -> 3;
               case 16 -> 51;
               case 17 -> 16;
               case 18 -> 44;
               case 19 -> 54;
               case 20 -> 37;
               case 21 -> 58;
               case 22 -> 13;
               case 23 -> 30;
               case 24 -> 26;
               case 25 -> 27;
               case 26 -> 9;
               case 27 -> 22;
               case 28 -> 7;
               case 29 -> 42;
               case 30 -> 63;
               case 31 -> 39;
               case 32 -> 57;
               case 33 -> 41;
               case 34 -> 24;
               case 35 -> 50;
               case 36 -> 8;
               case 37 -> 53;
               case 38 -> 19;
               case 39 -> 38;
               case 40 -> 20;
               case 41 -> 18;
               case 42 -> 52;
               case 43 -> 62;
               case 44 -> 0;
               case 45 -> 25;
               case 46 -> 32;
               case 47 -> 60;
               case 48 -> 17;
               case 49 -> 56;
               case 50 -> 48;
               case 51 -> 36;
               case 52 -> 45;
               case 53 -> 47;
               case 54 -> 49;
               case 55 -> 61;
               case 56 -> 55;
               case 57 -> 5;
               case 58 -> 12;
               case 59 -> 23;
               case 60 -> 46;
               case 61 -> 14;
               case 62 -> 40;
               default -> 21;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = f;
      f[0] = (String)Constants.cs<"c",29769>();
      var10000[1] = int.class;
      g[1] = (String)Constants.cs<"c",29770>();
      var10000[2] = char.class;
      g[2] = (String)Constants.cs<"c",29771>();
      var10000[3] = (String)Constants.cs<"c",29772>();
      var10000[4] = (String)Constants.cs<"c",29773>();
      var10000[5] = (String)Constants.cs<"c",29774>();
      var10000[6] = void.class;
      g[6] = (String)Constants.cs<"c",29775>();
      var10000[7] = (String)Constants.cs<"c",29776>();
      var10000[8] = boolean.class;
      g[8] = (String)Constants.cs<"c",29777>();
      var10000[9] = (String)Constants.cs<"c",29778>();
      var10000[10] = double.class;
      g[10] = (String)Constants.cs<"c",29779>();
      var10000[11] = (String)Constants.cs<"c",29780>();
      var10000[12] = (String)Constants.cs<"c",29781>();
      var10000[13] = (String)Constants.cs<"c",29782>();
      var10000[14] = (String)Constants.cs<"c",29783>();
      var10000[15] = (String)Constants.cs<"c",29784>();
      var10000[16] = (String)Constants.cs<"c",29785>();
      var10000[17] = (String)Constants.cs<"c",29786>();
      var10000[18] = (String)Constants.cs<"c",29787>();
      var10000[19] = (String)Constants.cs<"c",29788>();
      var10000[20] = (String)Constants.cs<"c",29789>();
      var10000[21] = (String)Constants.cs<"c",29790>();
      var10000[22] = (String)Constants.cs<"c",29791>();
      var10000[23] = (String)Constants.cs<"c",29792>();
      var10000[24] = (String)Constants.cs<"c",29793>();
      var10000[25] = (String)Constants.cs<"c",29794>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",29795>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",29796>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",48078>(), 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",29797>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",48079>(), 0L);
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
                     f[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",29798>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",29799>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",29800>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",48080>(), 0L);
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
         if (var8 != 249 && var8 != 221 && var8 != 'm' && var8 != 'v') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 223) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 221) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",29801>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",29802>()))
            .append((String)Constants.cs<"c",29803>())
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
            (String)Constants.cs<"c",29804>() + (String)Constants.cs<"c",29805>() + var1 + (String)Constants.cs<"c",29806>() + var2.toString(), var5
         );
      }
   }
}
