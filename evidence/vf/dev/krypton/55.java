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

public class 55 extends 5u {
   private 4X 1;
   private 4X 0;
   private 4X 8;
   private 4X 9;
   private int 4;
   private int 85;
   private int 2;
   private static final long b = dev.krypton.d.a(-6517153528661863212L, -6169248028484879521L, MethodHandles.lookup().lookupClass()).a(234219426247839L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[90];
   private static final String[] j = new String[90];

   public _5/* $VF was: 55*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",21978>()) & (long)Constants.cl<"c",21979>();
      super(var3);
      c<"í">(this, a<"z">((int)Constants.ci<"c",2440>(), (long)Constants.cl<"c",21980>() ^ var1), (long)Constants.cl<"c",21981>(), var1);
      c<"í">(this, a<"z">((int)Constants.ci<"c",2441>(), (long)Constants.cl<"c",21982>() ^ var1), (long)Constants.cl<"c",21983>(), var1);
      c<"í">(this, a<"z">((int)Constants.ci<"c",2442>(), (long)Constants.cl<"c",21984>() ^ var1), (long)Constants.cl<"c",21985>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 6*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/55.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21986 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21987 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21988 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21989 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21990 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: dup2
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21991 ]
      // 23: lxor
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21992 ]
      // 27: land
      // 28: lstore 8
      // 2a: pop2
      // 2b: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 2e: astore 10
      // 30: aload 0
      // 31: aload 10
      // 33: ifnull 58
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21993 ]
      // 39: lload 2
      // 3a: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21994 ]
      // 42: lload 2
      // 43: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ifnull 57
      // 4b: goto 52
      // 4e: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 51: athrow
      // 52: return
      // 53: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56: athrow
      // 57: aload 0
      // 58: lload 6
      // 5a: bipush 1
      // 5b: anewarray 134
      // 5e: dup_x2
      // 5f: dup_x2
      // 60: pop
      // 61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21995 ]
      // 6a: lload 2
      // 6b: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: aload 10
      // 72: ifnull a1
      // 75: ifeq 80
      // 78: goto 7f
      // 7b: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e: athrow
      // 7f: return
      // 80: bipush 1
      // 81: lload 4
      // 83: bipush 2
      // 84: anewarray 134
      // 87: dup_x2
      // 88: dup_x2
      // 89: pop
      // 8a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8d: bipush 1
      // 8e: swap
      // 8f: aastore
      // 90: dup_x1
      // 91: swap
      // 92: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 95: bipush 0
      // 96: swap
      // 97: aastore
      // 98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21996 ]
      // 9b: lload 2
      // 9c: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ifeq c4
      // a4: aload 0
      // a5: lload 8
      // a7: bipush 1
      // a8: anewarray 134
      // ab: dup_x2
      // ac: dup_x2
      // ad: pop
      // ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b1: bipush 0
      // b2: swap
      // b3: aastore
      // b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21997 ]
      // b7: lload 2
      // b8: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: goto c4
      // c0: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c3: athrow
      // c4: return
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
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic dev/krypton/55.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 015: astore 4
      // 017: aload 0
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21998 ]
      // 01b: lload 2
      // 01c: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21999 ]
      // 024: lload 2
      // 025: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22000 ]
      // 02d: lload 2
      // 02e: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22001 ]
      // 036: lload 2
      // 037: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22002 ]
      // 03f: lload 2
      // 040: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22003 ]
      // 048: lload 2
      // 049: invokedynamic £ (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22004 ]
      // 051: lload 2
      // 052: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: aload 4
      // 059: ifnull 0bd
      // 05c: ifne 0bc
      // 05f: goto 066
      // 062: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 065: athrow
      // 066: aload 0
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22005 ]
      // 06a: lload 2
      // 06b: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22006 ]
      // 073: lload 2
      // 074: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22007 ]
      // 07c: lload 2
      // 07d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22008 ]
      // 085: lload 2
      // 086: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22009 ]
      // 08e: lload 2
      // 08f: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22010 ]
      // 097: lload 2
      // 098: invokedynamic £ (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22011 ]
      // 0a0: lload 2
      // 0a1: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 4
      // 0a8: ifnull 0bd
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: ifeq 0c0
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bb: athrow
      // 0bc: bipush 1
      // 0bd: goto 0c1
      // 0c0: bipush 0
      // 0c1: istore 5
      // 0c3: aload 0
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22012 ]
      // 0c7: lload 2
      // 0c8: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22013 ]
      // 0d0: lload 2
      // 0d1: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22014 ]
      // 0d9: lload 2
      // 0da: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22015 ]
      // 0e2: lload 2
      // 0e3: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: instanceof net/minecraft/class_1819
      // 0eb: aload 4
      // 0ed: ifnull 139
      // 0f0: ifne 138
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22016 ]
      // 0fe: lload 2
      // 0ff: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22017 ]
      // 107: lload 2
      // 108: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22018 ]
      // 110: lload 2
      // 111: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22019 ]
      // 119: lload 2
      // 11a: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: instanceof net/minecraft/class_1819
      // 122: aload 4
      // 124: ifnull 139
      // 127: goto 12e
      // 12a: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: ifeq 13c
      // 131: goto 138
      // 134: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 137: athrow
      // 138: bipush 1
      // 139: goto 13d
      // 13c: bipush 0
      // 13d: istore 6
      // 13f: aload 0
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22020 ]
      // 143: lload 2
      // 144: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22021 ]
      // 14c: lload 2
      // 14d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22022 ]
      // 155: lload 2
      // 156: invokedynamic F (Ljava/lang/Object;JJ)J bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: bipush 1
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22023 ]
      // 15f: lload 2
      // 160: invokedynamic w (JIJJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aload 4
      // 167: ifnull 17d
      // 16a: bipush 1
      // 16b: if_icmpne 180
      // 16e: goto 175
      // 171: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 174: athrow
      // 175: bipush 1
      // 176: goto 17d
      // 179: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17c: athrow
      // 17d: goto 181
      // 180: bipush 0
      // 181: istore 7
      // 183: iload 5
      // 185: aload 4
      // 187: ifnull 1b6
      // 18a: ifne 1b4
      // 18d: goto 194
      // 190: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 193: athrow
      // 194: iload 6
      // 196: lload 2
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22024 ]
      // 19a: lcmp
      // 19b: ifge 1b6
      // 19e: aload 4
      // 1a0: ifnull 1b6
      // 1a3: goto 1aa
      // 1a6: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a9: athrow
      // 1aa: ifeq 1c9
      // 1ad: goto 1b4
      // 1b0: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b3: athrow
      // 1b4: iload 7
      // 1b6: aload 4
      // 1b8: ifnull 1c6
      // 1bb: ifeq 1c9
      // 1be: goto 1c5
      // 1c1: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c4: athrow
      // 1c5: bipush 1
      // 1c6: goto 1ca
      // 1c9: bipush 0
      // 1ca: ireturn
   }

   private void __/* $VF was: 3_*/(Object[] param1) {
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
      // 00b: pop
      // 00c: getstatic dev/krypton/55.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22025 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22026 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22027 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22028 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22029 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22030 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22031 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22032 ]
      // 03c: land
      // 03d: dup2
      // 03e: bipush 32
      // 040: lushr
      // 041: lstore 10
      // 043: dup2
      // 044: bipush 32
      // 046: lshl
      // 047: bipush 32
      // 049: lushr
      // 04a: l2i
      // 04b: istore 12
      // 04d: pop2
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22033 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22034 ]
      // 056: land
      // 057: lstore 13
      // 059: pop2
      // 05a: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 05d: astore 15
      // 05f: aload 0
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22035 ]
      // 063: lload 2
      // 064: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22036 ]
      // 06c: lload 2
      // 06d: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: astore 17
      // 074: aload 17
      // 076: aload 15
      // 078: ifnull 091
      // 07b: instanceof net/minecraft/class_3965
      // 07e: ifeq 0a3
      // 081: goto 088
      // 084: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 087: athrow
      // 088: aload 17
      // 08a: goto 091
      // 08d: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 090: athrow
      // 091: checkcast net/minecraft/class_3965
      // 094: astore 16
      // 096: lload 2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22037 ]
      // 09a: lcmp
      // 09b: ifgt 0a8
      // 09e: aload 15
      // 0a0: ifnonnull 0a8
      // 0a3: return
      // 0a4: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: aload 16
      // 0aa: lload 2
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22038 ]
      // 0ae: lcmp
      // 0af: ifge 122
      // 0b2: aload 15
      // 0b4: ifnull 122
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22039 ]
      // 0ba: lload 2
      // 0bb: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22040 ]
      // 0c3: lload 2
      // 0c4: invokedynamic £ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: lload 8
      // 0cb: bipush 3
      // 0cc: anewarray 134
      // 0cf: dup_x2
      // 0d0: dup_x2
      // 0d1: pop
      // 0d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d5: bipush 2
      // 0d6: swap
      // 0d7: aastore
      // 0d8: dup_x1
      // 0d9: swap
      // 0da: bipush 1
      // 0db: swap
      // 0dc: aastore
      // 0dd: dup_x1
      // 0de: swap
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22041 ]
      // 0e5: lload 2
      // 0e6: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ifne 0fa
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: return
      // 0f6: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22042 ]
      // 0fe: lload 2
      // 0ff: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22043 ]
      // 107: lload 2
      // 108: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22044 ]
      // 110: lload 2
      // 111: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: bipush 0
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22045 ]
      // 11a: lload 2
      // 11b: invokedynamic F (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 16
      // 122: aload 15
      // 124: ifnull 196
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22046 ]
      // 12a: lload 2
      // 12b: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: lload 10
      // 132: iload 12
      // 134: bipush 3
      // 135: anewarray 134
      // 138: dup_x1
      // 139: swap
      // 13a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13d: bipush 2
      // 13e: swap
      // 13f: aastore
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 1
      // 147: swap
      // 148: aastore
      // 149: dup_x1
      // 14a: swap
      // 14b: bipush 0
      // 14c: swap
      // 14d: aastore
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22047 ]
      // 151: lload 2
      // 152: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ifeq 18d
      // 15a: goto 161
      // 15d: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 160: athrow
      // 161: aload 0
      // 162: lload 13
      // 164: aload 16
      // 166: bipush 2
      // 167: anewarray 134
      // 16a: dup_x1
      // 16b: swap
      // 16c: bipush 1
      // 16d: swap
      // 16e: aastore
      // 16f: dup_x2
      // 170: dup_x2
      // 171: pop
      // 172: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 175: bipush 0
      // 176: swap
      // 177: aastore
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22048 ]
      // 17b: lload 2
      // 17c: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 15
      // 183: ifnonnull 1e8
      // 186: goto 18d
      // 189: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18c: athrow
      // 18d: aload 16
      // 18f: goto 196
      // 192: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 195: athrow
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22049 ]
      // 199: lload 2
      // 19a: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: lload 4
      // 1a1: dup2_x1
      // 1a2: pop2
      // 1a3: bipush 2
      // 1a4: anewarray 134
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: bipush 1
      // 1aa: swap
      // 1ab: aastore
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b2: bipush 0
      // 1b3: swap
      // 1b4: aastore
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22050 ]
      // 1b8: lload 2
      // 1b9: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ifeq 1e8
      // 1c1: aload 0
      // 1c2: lload 6
      // 1c4: aload 16
      // 1c6: bipush 2
      // 1c7: anewarray 134
      // 1ca: dup_x1
      // 1cb: swap
      // 1cc: bipush 1
      // 1cd: swap
      // 1ce: aastore
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 0
      // 1d6: swap
      // 1d7: aastore
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22051 ]
      // 1db: lload 2
      // 1dc: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: goto 1e8
      // 1e4: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e7: athrow
      // 1e8: return
   }

   private void _D/* $VF was: 5D*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_3965
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/55.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22052 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22053 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22054 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22055 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22056 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22057 ]
      // 038: land
      // 039: lstore 9
      // 03b: pop2
      // 03c: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 03f: astore 11
      // 041: aload 0
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22058 ]
      // 045: lload 3
      // 046: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22059 ]
      // 04e: lload 3
      // 04f: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22060 ]
      // 057: lload 3
      // 058: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22061 ]
      // 060: lload 3
      // 061: invokedynamic £ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: aload 11
      // 068: ifnull 152
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22062 ]
      // 06e: lload 3
      // 06f: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifne 119
      // 077: goto 07e
      // 07a: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07d: athrow
      // 07e: aload 0
      // 07f: aload 11
      // 081: ifnull 0dc
      // 084: goto 08b
      // 087: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22063 ]
      // 08e: lload 3
      // 08f: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 0
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22064 ]
      // 098: lload 3
      // 099: invokedynamic ö (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: lload 9
      // 0a0: bipush 1
      // 0a1: anewarray 134
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22065 ]
      // 0b0: lload 3
      // 0b1: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: if_icmpge 0db
      // 0b9: goto 0c0
      // 0bc: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: dup
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22066 ]
      // 0c5: lload 3
      // 0c6: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: bipush 1
      // 0cc: iadd
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22067 ]
      // 0d0: lload 3
      // 0d1: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: return
      // 0d7: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2443 ]
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22068 ]
      // 0e2: lload 3
      // 0e3: lxor
      // 0e4: invokedynamic z (IJ)I bsm=dev/krypton/55.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22069 ]
      // 0ec: lload 3
      // 0ed: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22070 ]
      // 0f5: lload 3
      // 0f6: invokedynamic £ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: lload 7
      // 0fd: bipush 2
      // 0fe: anewarray 134
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 1
      // 108: swap
      // 109: aastore
      // 10a: dup_x1
      // 10b: swap
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22071 ]
      // 112: lload 3
      // 113: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: pop
      // 119: aload 0
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22072 ]
      // 11d: lload 3
      // 11e: lcmp
      // 11f: iflt 166
      // 122: aload 11
      // 124: ifnull 166
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22073 ]
      // 12a: lload 3
      // 12b: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22074 ]
      // 133: lload 3
      // 134: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22075 ]
      // 13c: lload 3
      // 13d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22076 ]
      // 145: lload 3
      // 146: invokedynamic £ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: goto 152
      // 14e: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 151: athrow
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22077 ]
      // 155: lload 3
      // 156: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ifeq 1f9
      // 15e: aload 0
      // 15f: goto 166
      // 162: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 165: athrow
      // 166: aload 11
      // 168: ifnull 1bc
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22078 ]
      // 16e: lload 3
      // 16f: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 0
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22079 ]
      // 178: lload 3
      // 179: invokedynamic ö (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: lload 9
      // 180: bipush 1
      // 181: anewarray 134
      // 184: dup_x2
      // 185: dup_x2
      // 186: pop
      // 187: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18a: bipush 0
      // 18b: swap
      // 18c: aastore
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22080 ]
      // 190: lload 3
      // 191: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: if_icmpge 1bb
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: dup
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22081 ]
      // 1a5: lload 3
      // 1a6: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: bipush 1
      // 1ac: iadd
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22082 ]
      // 1b0: lload 3
      // 1b1: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: return
      // 1b7: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ba: athrow
      // 1bb: aload 0
      // 1bc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2444 ]
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22083 ]
      // 1c2: lload 3
      // 1c3: lxor
      // 1c4: invokedynamic z (IJ)I bsm=dev/krypton/55.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22084 ]
      // 1cc: lload 3
      // 1cd: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: aload 2
      // 1d3: bipush 1
      // 1d4: lload 5
      // 1d6: bipush 3
      // 1d7: anewarray 134
      // 1da: dup_x2
      // 1db: dup_x2
      // 1dc: pop
      // 1dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e0: bipush 2
      // 1e1: swap
      // 1e2: aastore
      // 1e3: dup_x1
      // 1e4: swap
      // 1e5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1e8: bipush 1
      // 1e9: swap
      // 1ea: aastore
      // 1eb: dup_x1
      // 1ec: swap
      // 1ed: bipush 0
      // 1ee: swap
      // 1ef: aastore
      // 1f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22085 ]
      // 1f3: lload 3
      // 1f4: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: return
   }

   private void _C/* $VF was: 5C*/(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_3965
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/55.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22086 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22087 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22088 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22089 ]
      // 02d: land
      // 02e: lstore 7
      // 030: pop2
      // 031: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 034: astore 9
      // 036: aload 0
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22090 ]
      // 03a: lload 3
      // 03b: invokedynamic ö (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: lload 7
      // 042: bipush 1
      // 043: anewarray 134
      // 046: dup_x2
      // 047: dup_x2
      // 048: pop
      // 049: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04c: bipush 0
      // 04d: swap
      // 04e: aastore
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22091 ]
      // 052: lload 3
      // 053: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: bipush 1
      // 059: isub
      // 05a: istore 10
      // 05c: aload 0
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22092 ]
      // 060: lload 3
      // 061: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22093 ]
      // 069: lload 3
      // 06a: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22094 ]
      // 072: lload 3
      // 073: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22095 ]
      // 07b: lload 3
      // 07c: invokedynamic F (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 9
      // 083: ifnull 166
      // 086: iload 10
      // 088: if_icmpeq 12d
      // 08b: goto 092
      // 08e: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 091: athrow
      // 092: aload 0
      // 093: aload 9
      // 095: ifnull 107
      // 098: goto 09f
      // 09b: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09e: athrow
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22096 ]
      // 0a2: lload 3
      // 0a3: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: aload 0
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22097 ]
      // 0ac: lload 3
      // 0ad: invokedynamic ö (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: lload 7
      // 0b4: bipush 1
      // 0b5: anewarray 134
      // 0b8: dup_x2
      // 0b9: dup_x2
      // 0ba: pop
      // 0bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22098 ]
      // 0c4: lload 3
      // 0c5: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: if_icmpge 0ef
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: dup
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22099 ]
      // 0d9: lload 3
      // 0da: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: bipush 1
      // 0e0: iadd
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22100 ]
      // 0e4: lload 3
      // 0e5: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: return
      // 0eb: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ee: athrow
      // 0ef: aload 0
      // 0f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2445 ]
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22101 ]
      // 0f6: lload 3
      // 0f7: lxor
      // 0f8: invokedynamic z (IJ)I bsm=dev/krypton/55.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22102 ]
      // 100: lload 3
      // 101: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 0
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22103 ]
      // 10a: lload 3
      // 10b: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22104 ]
      // 113: lload 3
      // 114: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22105 ]
      // 11c: lload 3
      // 11d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: iload 10
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22106 ]
      // 127: lload 3
      // 128: invokedynamic F (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: aload 0
      // 12e: lload 3
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22107 ]
      // 132: lcmp
      // 133: ifgt 173
      // 136: aload 9
      // 138: ifnull 173
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22108 ]
      // 13e: lload 3
      // 13f: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22109 ]
      // 147: lload 3
      // 148: invokedynamic ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22110 ]
      // 150: lload 3
      // 151: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22111 ]
      // 159: lload 3
      // 15a: invokedynamic F (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: goto 166
      // 162: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 165: athrow
      // 166: iload 10
      // 168: if_icmpne 206
      // 16b: aload 0
      // 16c: goto 173
      // 16f: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 172: athrow
      // 173: aload 9
      // 175: ifnull 1c9
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22112 ]
      // 17b: lload 3
      // 17c: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 0
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22113 ]
      // 185: lload 3
      // 186: invokedynamic ö (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: lload 7
      // 18d: bipush 1
      // 18e: anewarray 134
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22114 ]
      // 19d: lload 3
      // 19e: invokedynamic F (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: if_icmpge 1c8
      // 1a6: goto 1ad
      // 1a9: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ac: athrow
      // 1ad: aload 0
      // 1ae: dup
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22115 ]
      // 1b2: lload 3
      // 1b3: invokedynamic ö (Ljava/lang/Object;JJ)I bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: bipush 1
      // 1b9: iadd
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22116 ]
      // 1bd: lload 3
      // 1be: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: return
      // 1c4: invokestatic dev/krypton/55.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c7: athrow
      // 1c8: aload 0
      // 1c9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2446 ]
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22117 ]
      // 1cf: lload 3
      // 1d0: lxor
      // 1d1: invokedynamic z (IJ)I bsm=dev/krypton/55.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22118 ]
      // 1d9: lload 3
      // 1da: invokedynamic í (Ljava/lang/Object;IJJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: aload 2
      // 1e0: bipush 1
      // 1e1: lload 5
      // 1e3: bipush 3
      // 1e4: anewarray 134
      // 1e7: dup_x2
      // 1e8: dup_x2
      // 1e9: pop
      // 1ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ed: bipush 2
      // 1ee: swap
      // 1ef: aastore
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1f5: bipush 1
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: bipush 0
      // 1fb: swap
      // 1fc: aastore
      // 1fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22119 ]
      // 200: lload 3
      // 201: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/55.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: return
   }

   private void _O/* $VF was: 3O*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      c<"í">(this, a<"z">((int)Constants.ci<"c",2447>(), (long)Constants.cl<"c",22120>() ^ var2), (long)Constants.cl<"c",22121>(), var2);
      c<"í">(this, a<"z">((int)Constants.ci<"c",2448>(), (long)Constants.cl<"c",22122>() ^ var2), (long)Constants.cl<"c",22123>(), var2);
      c<"í">(this, a<"z">((int)Constants.ci<"c",2449>(), (long)Constants.cl<"c",22124>() ^ var2), (long)Constants.cl<"c",22125>(), var2);
   }

   static {
      a.b804821ee8d998c32.a.init(55.class, 200);
      b();
      long var0 = b ^ 106781003269166L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[7];
      int var5 = 0;
      String var6 = "¨\u007fEx;1*r\u0085Q²~÷\u0095÷ýÖª®zj!\u0084]\u009f/M\u0003\u0017\u001bé°a\u0092\"¯ç¤\u0094æ";
      int var7 = "¨\u007fEx;1*r\u0085Q²~÷\u0095÷ýÖª®zj!\u0084]\u009f/M\u0003\u0017\u001bé°a\u0092\"¯ç¤\u0094æ".length();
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
                     d = new Integer[7];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u0002/!¿K-¦µD\u0007\f\u0001¾Vä|";
                  var7 = "\u0002/!¿K-¦µD\u0007\f\u0001¾Vä|".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",22126>()) ^ (int)Constants.ci<"c",2450>();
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
                  Cipher.getInstance((String)Constants.cs<"c",12879>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12880>()),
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
            throw new RuntimeException((String)Constants.cs<"c",12881>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2451>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2452>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2453>()) << 8
            | var10[7] & (int)Constants.ci<"c",2454>();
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
            (String)Constants.cs<"c",12882>() + (String)Constants.cs<"c",12883>() + var1 + (String)Constants.cs<"c",12884>() + var2.toString(), var5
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
               case 0 -> 42;
               case 1 -> 44;
               case 2 -> 26;
               case 3 -> 55;
               case 4 -> 39;
               case 5 -> 22;
               case 6 -> 47;
               case 7 -> 25;
               case 8 -> 52;
               case 9 -> 14;
               case 10 -> 46;
               case 11 -> 8;
               case 12 -> 5;
               case 13 -> 30;
               case 14 -> 59;
               case 15 -> 50;
               case 16 -> 0;
               case 17 -> 28;
               case 18 -> 20;
               case 19 -> 16;
               case 20 -> 36;
               case 21 -> 60;
               case 22 -> 53;
               case 23 -> 43;
               case 24 -> 41;
               case 25 -> 11;
               case 26 -> 17;
               case 27 -> 19;
               case 28 -> 45;
               case 29 -> 2;
               case 30 -> 6;
               case 31 -> 40;
               case 32 -> 49;
               case 33 -> 48;
               case 34 -> 3;
               case 35 -> 13;
               case 36 -> 24;
               case 37 -> 21;
               case 38 -> 32;
               case 39 -> 54;
               case 40 -> 15;
               case 41 -> 61;
               case 42 -> 27;
               case 43 -> 23;
               case 44 -> 51;
               case 45 -> 58;
               case 46 -> 56;
               case 47 -> 10;
               case 48 -> 34;
               case 49 -> 62;
               case 50 -> 29;
               case 51 -> 57;
               case 52 -> 9;
               case 53 -> 38;
               case 54 -> 31;
               case 55 -> 35;
               case 56 -> 63;
               case 57 -> 18;
               case 58 -> 4;
               case 59 -> 1;
               case 60 -> 7;
               case 61 -> 37;
               case 62 -> 12;
               default -> 33;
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
      i[0] = (String)Constants.cs<"c",12885>();
      var10000[1] = (String)Constants.cs<"c",12886>();
      var10000[2] = (String)Constants.cs<"c",12887>();
      var10000[3] = (String)Constants.cs<"c",12888>();
      var10000[4] = (String)Constants.cs<"c",12889>();
      var10000[5] = void.class;
      j[5] = (String)Constants.cs<"c",12890>();
      var10000[6] = (String)Constants.cs<"c",12891>();
      var10000[7] = (String)Constants.cs<"c",12892>();
      var10000[8] = (String)Constants.cs<"c",12893>();
      var10000[9] = (String)Constants.cs<"c",12894>();
      var10000[10] = (String)Constants.cs<"c",12895>();
      var10000[11] = boolean.class;
      j[11] = (String)Constants.cs<"c",12896>();
      var10000[12] = (String)Constants.cs<"c",12897>();
      var10000[13] = (String)Constants.cs<"c",12898>();
      var10000[14] = (String)Constants.cs<"c",12899>();
      var10000[15] = (String)Constants.cs<"c",12900>();
      var10000[16] = long.class;
      j[16] = (String)Constants.cs<"c",12901>();
      var10000[17] = int.class;
      j[17] = (String)Constants.cs<"c",12902>();
      var10000[18] = (String)Constants.cs<"c",12903>();
      var10000[19] = (String)Constants.cs<"c",12904>();
      var10000[20] = (String)Constants.cs<"c",12905>();
      var10000[21] = (String)Constants.cs<"c",12906>();
      var10000[22] = (String)Constants.cs<"c",12907>();
      var10000[23] = (String)Constants.cs<"c",12908>();
      var10000[24] = (String)Constants.cs<"c",12909>();
      var10000[25] = (String)Constants.cs<"c",12910>();
      var10000[26] = (String)Constants.cs<"c",12911>();
      var10000[27] = (String)Constants.cs<"c",12912>();
      var10000[28] = (String)Constants.cs<"c",12913>();
      var10000[29] = (String)Constants.cs<"c",12914>();
      var10000[30] = (String)Constants.cs<"c",12915>();
      var10000[31] = (String)Constants.cs<"c",12916>();
      var10000[32] = (String)Constants.cs<"c",12917>();
      var10000[33] = (String)Constants.cs<"c",12918>();
      var10000[34] = (String)Constants.cs<"c",12919>();
      var10000[35] = (String)Constants.cs<"c",12920>();
      var10000[36] = (String)Constants.cs<"c",12921>();
      var10000[37] = (String)Constants.cs<"c",12922>();
      var10000[38] = (String)Constants.cs<"c",12923>();
      var10000[39] = (String)Constants.cs<"c",12924>();
      var10000[40] = (String)Constants.cs<"c",12925>();
      var10000[41] = (String)Constants.cs<"c",12926>();
      var10000[42] = (String)Constants.cs<"c",12927>();
      var10000[43] = (String)Constants.cs<"c",12928>();
      var10000[44] = (String)Constants.cs<"c",12929>();
      var10000[45] = (String)Constants.cs<"c",12930>();
      var10000[46] = (String)Constants.cs<"c",12931>();
      var10000[47] = (String)Constants.cs<"c",12932>();
      var10000[48] = (String)Constants.cs<"c",12933>();
      var10000[49] = (String)Constants.cs<"c",12934>();
      var10000[50] = (String)Constants.cs<"c",12935>();
      var10000[51] = (String)Constants.cs<"c",12936>();
      var10000[52] = (String)Constants.cs<"c",12937>();
      var10000[53] = (String)Constants.cs<"c",12938>();
      var10000[54] = (String)Constants.cs<"c",12939>();
      var10000[55] = (String)Constants.cs<"c",12940>();
      var10000[56] = (String)Constants.cs<"c",12941>();
      var10000[57] = (String)Constants.cs<"c",12942>();
      var10000[58] = (String)Constants.cs<"c",12943>();
      var10000[59] = (String)Constants.cs<"c",12944>();
      var10000[60] = (String)Constants.cs<"c",12945>();
      var10000[61] = (String)Constants.cs<"c",12946>();
      var10000[62] = (String)Constants.cs<"c",12947>();
      var10000[63] = (String)Constants.cs<"c",12948>();
      var10000[64] = (String)Constants.cs<"c",12949>();
      var10000[65] = (String)Constants.cs<"c",12950>();
      var10000[66] = (String)Constants.cs<"c",12951>();
      var10000[67] = (String)Constants.cs<"c",12952>();
      var10000[68] = (String)Constants.cs<"c",12953>();
      var10000[69] = (String)Constants.cs<"c",12954>();
      var10000[70] = (String)Constants.cs<"c",12955>();
      var10000[71] = (String)Constants.cs<"c",12956>();
      var10000[72] = (String)Constants.cs<"c",12957>();
      var10000[73] = (String)Constants.cs<"c",12958>();
      var10000[74] = (String)Constants.cs<"c",12959>();
      var10000[75] = (String)Constants.cs<"c",12960>();
      var10000[76] = (String)Constants.cs<"c",12961>();
      var10000[77] = (String)Constants.cs<"c",12962>();
      var10000[78] = (String)Constants.cs<"c",12963>();
      var10000[79] = (String)Constants.cs<"c",12964>();
      var10000[80] = (String)Constants.cs<"c",12965>();
      var10000[81] = (String)Constants.cs<"c",12966>();
      var10000[82] = (String)Constants.cs<"c",12967>();
      var10000[83] = (String)Constants.cs<"c",12968>();
      var10000[84] = (String)Constants.cs<"c",12969>();
      var10000[85] = (String)Constants.cs<"c",12970>();
      var10000[86] = (String)Constants.cs<"c",12971>();
      var10000[87] = (String)Constants.cs<"c",12972>();
      var10000[88] = (String)Constants.cs<"c",12973>();
      var10000[89] = (String)Constants.cs<"c",12974>();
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

   private static native Field c(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",12975>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12976>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",22127>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12977>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22128>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12978>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12979>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12980>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22129>(), 0L);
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
         if (var8 != 246 && var8 != 237 && var8 != 163 && var8 != 250) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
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
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12981>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12982>()))
            .append((String)Constants.cs<"c",12983>())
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
            (String)Constants.cs<"c",12984>() + (String)Constants.cs<"c",12985>() + var1 + (String)Constants.cs<"c",12986>() + var2.toString(), var5
         );
      }
   }
}
