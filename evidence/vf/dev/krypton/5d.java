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

public class 5D extends 5u {
   private 4j 3l;
   private 4Y 2;
   private 4j 8;
   private 4j 5;
   private 4j 4;
   private 4j 3N;
   private 4j 6;
   private 4j 1;
   private 4j 0;
   private 4h 3;
   private int 85;
   private 5p 9;
   private static final long b = dev.krypton.d.a(-7075473735075410616L, 7226976105045527676L, MethodHandles.lookup().lookupClass()).a(218845066976498L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[106];
   private static final String[] j = new String[106];

   public _D/* $VF was: 5D*/(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",22607>()) & (long)Constants.cl<"c",22608>();
      super(var6);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   private boolean _/* $VF was: 9*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5D.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22609 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22610 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22611 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22612 ]
      // 26: land
      // 27: lstore 6
      // 29: pop2
      // 2a: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 2d: astore 8
      // 2f: aload 0
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22613 ]
      // 33: lload 2
      // 34: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: lload 6
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22614 ]
      // 3e: lload 2
      // 3f: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: aload 8
      // 46: ifnull af
      // 49: ifeq ae
      // 4c: goto 53
      // 4f: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52: athrow
      // 53: aload 0
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22615 ]
      // 57: lload 2
      // 58: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22616 ]
      // 60: lload 2
      // 61: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22617 ]
      // 69: lload 2
      // 6a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22618 ]
      // 72: lload 2
      // 73: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 0
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22619 ]
      // 7c: lload 2
      // 7d: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: lload 4
      // 84: bipush 1
      // 85: anewarray 130
      // 88: dup_x2
      // 89: dup_x2
      // 8a: pop
      // 8b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8e: bipush 0
      // 8f: swap
      // 90: aastore
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22620 ]
      // 94: lload 2
      // 95: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: if_acmpne ac
      // 9d: goto a4
      // a0: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a3: athrow
      // a4: bipush 1
      // a5: goto ad
      // a8: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ab: athrow
      // ac: bipush 0
      // ad: ireturn
      // ae: bipush 1
      // af: ireturn
   }

   @3T
   public void _/* $VF was: 0*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5D.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22621 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22622 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22623 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22624 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22625 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22626 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22627 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22628 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22629 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22630 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22631 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22632 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22633 ]
      // 048: land
      // 049: lstore 14
      // 04b: pop2
      // 04c: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 04f: astore 16
      // 051: aload 0
      // 052: aload 16
      // 054: ifnull 086
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22634 ]
      // 05a: lload 2
      // 05b: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ifle 085
      // 063: goto 06a
      // 066: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 069: athrow
      // 06a: aload 0
      // 06b: dup
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22635 ]
      // 06f: lload 2
      // 070: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: bipush 1
      // 076: isub
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22636 ]
      // 07a: lload 2
      // 07b: invokedynamic Â (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: return
      // 081: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 084: athrow
      // 085: aload 0
      // 086: aload 16
      // 088: ifnull 0ad
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22637 ]
      // 08e: lload 2
      // 08f: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22638 ]
      // 097: lload 2
      // 098: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifnull 0ac
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a6: athrow
      // 0a7: return
      // 0a8: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: aload 16
      // 0af: ifnull 0d4
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22639 ]
      // 0b5: lload 2
      // 0b6: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22640 ]
      // 0be: lload 2
      // 0bf: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ifnonnull 0d3
      // 0c7: goto 0ce
      // 0ca: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cd: athrow
      // 0ce: return
      // 0cf: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: aload 16
      // 0d6: ifnull 101
      // 0d9: lload 12
      // 0db: bipush 1
      // 0dc: anewarray 130
      // 0df: dup_x2
      // 0e0: dup_x2
      // 0e1: pop
      // 0e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22641 ]
      // 0eb: lload 2
      // 0ec: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifne 100
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: return
      // 0fc: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ff: athrow
      // 100: aload 0
      // 101: aload 16
      // 103: ifnull 167
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22642 ]
      // 109: lload 2
      // 10a: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: lload 8
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22643 ]
      // 114: lload 2
      // 115: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ifeq 166
      // 11d: goto 124
      // 120: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 123: athrow
      // 124: aload 0
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22644 ]
      // 128: lload 2
      // 129: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 16
      // 130: ifnull 170
      // 133: goto 13a
      // 136: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 139: athrow
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22645 ]
      // 13d: lload 2
      // 13e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22646 ]
      // 146: lload 2
      // 147: invokedynamic z (Ljava/lang/Object;JJ)J bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: bipush 0
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22647 ]
      // 150: lload 2
      // 151: invokedynamic í (JIJJ)I bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: bipush 1
      // 157: if_icmpeq 166
      // 15a: goto 161
      // 15d: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 160: athrow
      // 161: return
      // 162: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 165: athrow
      // 166: aload 0
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22648 ]
      // 16a: lload 2
      // 16b: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aload 16
      // 172: ifnull 2a4
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22649 ]
      // 178: lload 2
      // 179: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22650 ]
      // 181: lload 2
      // 182: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22651 ]
      // 18a: lload 2
      // 18b: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22652 ]
      // 193: lload 2
      // 194: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22653 ]
      // 19c: lload 2
      // 19d: invokedynamic ÿ (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22654 ]
      // 1a5: lload 2
      // 1a6: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ifne 287
      // 1ae: goto 1b5
      // 1b1: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b4: athrow
      // 1b5: aload 0
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22655 ]
      // 1b9: lload 2
      // 1ba: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: aload 16
      // 1c1: ifnull 2a4
      // 1c4: goto 1cb
      // 1c7: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ca: athrow
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22656 ]
      // 1ce: lload 2
      // 1cf: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22657 ]
      // 1d7: lload 2
      // 1d8: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22658 ]
      // 1e0: lload 2
      // 1e1: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22659 ]
      // 1e9: lload 2
      // 1ea: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22660 ]
      // 1f2: lload 2
      // 1f3: invokedynamic ÿ (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22661 ]
      // 1fb: lload 2
      // 1fc: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ifne 287
      // 204: goto 20b
      // 207: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 20a: athrow
      // 20b: aload 0
      // 20c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22662 ]
      // 20f: lload 2
      // 210: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: aload 16
      // 217: ifnull 2a4
      // 21a: goto 221
      // 21d: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 220: athrow
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22663 ]
      // 224: lload 2
      // 225: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22664 ]
      // 22d: lload 2
      // 22e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22665 ]
      // 236: lload 2
      // 237: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: instanceof net/minecraft/class_1819
      // 23f: ifne 287
      // 242: goto 249
      // 245: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 248: athrow
      // 249: aload 0
      // 24a: aload 16
      // 24c: ifnull 2ca
      // 24f: goto 256
      // 252: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 255: athrow
      // 256: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22666 ]
      // 259: lload 2
      // 25a: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22667 ]
      // 262: lload 2
      // 263: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22668 ]
      // 26b: lload 2
      // 26c: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22669 ]
      // 274: lload 2
      // 275: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: instanceof net/minecraft/class_1819
      // 27d: ifeq 2c9
      // 280: goto 287
      // 283: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 286: athrow
      // 287: aload 0
      // 288: aload 16
      // 28a: ifnull 2ca
      // 28d: goto 294
      // 290: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 293: athrow
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22670 ]
      // 297: lload 2
      // 298: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: goto 2a4
      // 2a0: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a3: athrow
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22671 ]
      // 2a7: lload 2
      // 2a8: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22672 ]
      // 2b0: lload 2
      // 2b1: invokedynamic z (Ljava/lang/Object;JJ)J bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: bipush 1
      // 2b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22673 ]
      // 2ba: lload 2
      // 2bb: invokedynamic í (JIJJ)I bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: bipush 1
      // 2c1: if_icmpne 2c9
      // 2c4: return
      // 2c5: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c8: athrow
      // 2c9: aload 0
      // 2ca: aload 16
      // 2cc: ifnull 44b
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22674 ]
      // 2d2: lload 2
      // 2d3: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: lload 8
      // 2da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22675 ]
      // 2dd: lload 2
      // 2de: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: ifne 44a
      // 2e6: goto 2ed
      // 2e9: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ec: athrow
      // 2ed: aload 0
      // 2ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22676 ]
      // 2f1: lload 2
      // 2f2: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22677 ]
      // 2fa: lload 2
      // 2fb: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: aload 16
      // 302: ifnull 403
      // 305: goto 30c
      // 308: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30b: athrow
      // 30c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22678 ]
      // 30f: lload 2
      // 310: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: ifne 3dd
      // 318: goto 31f
      // 31b: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31e: athrow
      // 31f: aload 0
      // 320: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22679 ]
      // 323: lload 2
      // 324: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: aload 16
      // 32b: ifnull 3fa
      // 32e: goto 335
      // 331: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 334: athrow
      // 335: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22680 ]
      // 338: lload 2
      // 339: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22681 ]
      // 341: lload 2
      // 342: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22682 ]
      // 34a: lload 2
      // 34b: invokedynamic u (Ljava/lang/Object;JJ)D bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1908 ]
      // 353: dcmpl
      // 354: ifle 3dd
      // 357: goto 35e
      // 35a: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35d: athrow
      // 35e: aload 0
      // 35f: aload 16
      // 361: ifnull 3e5
      // 364: goto 36b
      // 367: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36a: athrow
      // 36b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22683 ]
      // 36e: lload 2
      // 36f: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22684 ]
      // 377: lload 2
      // 378: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22685 ]
      // 380: lload 2
      // 381: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: ifne 3dd
      // 389: goto 390
      // 38c: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38f: athrow
      // 390: aload 0
      // 391: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22686 ]
      // 394: lload 2
      // 395: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22687 ]
      // 39d: lload 2
      // 39e: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: aload 16
      // 3a5: ifnull 403
      // 3a8: goto 3af
      // 3ab: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ae: athrow
      // 3af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22688 ]
      // 3b2: lload 2
      // 3b3: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22689 ]
      // 3bb: lload 2
      // 3bc: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22690 ]
      // 3c4: lload 2
      // 3c5: invokedynamic ÿ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22691 ]
      // 3cd: lload 2
      // 3ce: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: ifeq 445
      // 3d6: goto 3dd
      // 3d9: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3dc: athrow
      // 3dd: aload 0
      // 3de: goto 3e5
      // 3e1: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e4: athrow
      // 3e5: aload 16
      // 3e7: ifnull 44b
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22692 ]
      // 3ed: lload 2
      // 3ee: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: goto 3fa
      // 3f6: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f9: athrow
      // 3fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22693 ]
      // 3fd: lload 2
      // 3fe: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22694 ]
      // 406: lload 2
      // 407: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: ifne 44a
      // 40f: aload 0
      // 410: aload 16
      // 412: ifnull 44b
      // 415: goto 41c
      // 418: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41b: athrow
      // 41c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22695 ]
      // 41f: lload 2
      // 420: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22696 ]
      // 428: lload 2
      // 429: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22697 ]
      // 431: lload 2
      // 432: invokedynamic u (Ljava/lang/Object;JJ)D bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1909 ]
      // 43a: dcmpg
      // 43b: ifgt 44a
      // 43e: goto 445
      // 441: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 444: athrow
      // 445: return
      // 446: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 449: athrow
      // 44a: aload 0
      // 44b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22698 ]
      // 44e: lload 2
      // 44f: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22699 ]
      // 457: lload 2
      // 458: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: astore 18
      // 45f: aload 18
      // 461: aload 16
      // 463: ifnull 47c
      // 466: instanceof net/minecraft/class_3966
      // 469: ifeq 77c
      // 46c: goto 473
      // 46f: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 472: athrow
      // 473: aload 18
      // 475: goto 47c
      // 478: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47b: athrow
      // 47c: checkcast net/minecraft/class_3966
      // 47f: astore 17
      // 481: aload 0
      // 482: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22700 ]
      // 485: lload 2
      // 486: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22701 ]
      // 48e: lload 2
      // 48f: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22702 ]
      // 497: lload 2
      // 498: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22703 ]
      // 4a0: lload 2
      // 4a1: invokedynamic ÿ (JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: if_acmpne 77c
      // 4a9: aload 17
      // 4ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22704 ]
      // 4ae: lload 2
      // 4af: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b4: astore 18
      // 4b6: aload 0
      // 4b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22705 ]
      // 4ba: lload 2
      // 4bb: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22706 ]
      // 4c3: lload 2
      // 4c4: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: aload 16
      // 4cb: ifnull 547
      // 4ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22707 ]
      // 4d1: lload 2
      // 4d2: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1309; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d7: ifnull 545
      // 4da: goto 4e1
      // 4dd: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e0: athrow
      // 4e1: aload 0
      // 4e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22708 ]
      // 4e5: lload 2
      // 4e6: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4eb: lload 8
      // 4ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22709 ]
      // 4f0: lload 2
      // 4f1: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: aload 16
      // 4f8: ifnull 556
      // 4fb: goto 502
      // 4fe: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 501: athrow
      // 502: ifeq 545
      // 505: goto 50c
      // 508: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 50b: athrow
      // 50c: aload 18
      // 50e: aload 16
      // 510: ifnull 547
      // 513: goto 51a
      // 516: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 519: athrow
      // 51a: aload 0
      // 51b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22710 ]
      // 51e: lload 2
      // 51f: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 524: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22711 ]
      // 527: lload 2
      // 528: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22712 ]
      // 530: lload 2
      // 531: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1309; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 536: if_acmpeq 545
      // 539: goto 540
      // 53c: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53f: athrow
      // 540: return
      // 541: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 544: athrow
      // 545: aload 18
      // 547: aload 16
      // 549: ifnull 5ad
      // 54c: instanceof net/minecraft/class_1657
      // 54f: goto 556
      // 552: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 555: athrow
      // 556: ifne 5ab
      // 559: aload 18
      // 55b: aload 16
      // 55d: ifnull 5ad
      // 560: goto 567
      // 563: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 566: athrow
      // 567: instanceof net/minecraft/class_1642
      // 56a: ifne 5ab
      // 56d: goto 574
      // 570: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 573: athrow
      // 574: aload 0
      // 575: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22713 ]
      // 578: lload 2
      // 579: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57e: lload 8
      // 580: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22714 ]
      // 583: lload 2
      // 584: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: ifeq 77c
      // 58c: goto 593
      // 58f: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 592: athrow
      // 593: aload 18
      // 595: aload 16
      // 597: ifnull 5ad
      // 59a: goto 5a1
      // 59d: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a0: athrow
      // 5a1: ifnull 77c
      // 5a4: goto 5ab
      // 5a7: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5aa: athrow
      // 5ab: aload 18
      // 5ad: instanceof net/minecraft/class_1657
      // 5b0: aload 16
      // 5b2: ifnull 6ea
      // 5b5: ifeq 6c9
      // 5b8: goto 5bf
      // 5bb: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5be: athrow
      // 5bf: aload 18
      // 5c1: checkcast net/minecraft/class_1657
      // 5c4: astore 19
      // 5c6: aload 0
      // 5c7: aload 16
      // 5c9: ifnull 64f
      // 5cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22715 ]
      // 5cf: lload 2
      // 5d0: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d5: lload 8
      // 5d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22716 ]
      // 5da: lload 2
      // 5db: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e0: ifeq 64e
      // 5e3: goto 5ea
      // 5e6: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e9: athrow
      // 5ea: aload 0
      // 5eb: aload 16
      // 5ed: ifnull 64f
      // 5f0: goto 5f7
      // 5f3: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f6: athrow
      // 5f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22717 ]
      // 5fa: lload 2
      // 5fb: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 600: ifnull 64e
      // 603: goto 60a
      // 606: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 609: athrow
      // 60a: aload 0
      // 60b: aload 16
      // 60d: ifnull 64f
      // 610: goto 617
      // 613: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 616: athrow
      // 617: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22718 ]
      // 61a: lload 2
      // 61b: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 620: aload 19
      // 622: lload 14
      // 624: bipush 2
      // 625: anewarray 130
      // 628: dup_x2
      // 629: dup_x2
      // 62a: pop
      // 62b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 62e: bipush 1
      // 62f: swap
      // 630: aastore
      // 631: dup_x1
      // 632: swap
      // 633: bipush 0
      // 634: swap
      // 635: aastore
      // 636: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22719 ]
      // 639: lload 2
      // 63a: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: ifeq 64e
      // 642: goto 649
      // 645: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 648: athrow
      // 649: return
      // 64a: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64d: athrow
      // 64e: aload 0
      // 64f: aload 16
      // 651: ifnull 6ca
      // 654: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22720 ]
      // 657: lload 2
      // 658: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65d: lload 8
      // 65f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22721 ]
      // 662: lload 2
      // 663: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 668: ifeq 6c9
      // 66b: goto 672
      // 66e: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 671: athrow
      // 672: aload 19
      // 674: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22722 ]
      // 677: lload 2
      // 678: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67d: aload 16
      // 67f: ifnull 6ea
      // 682: goto 689
      // 685: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 688: athrow
      // 689: ifeq 6c9
      // 68c: goto 693
      // 68f: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 692: athrow
      // 693: lload 4
      // 695: aload 19
      // 697: bipush 2
      // 698: anewarray 130
      // 69b: dup_x1
      // 69c: swap
      // 69d: bipush 1
      // 69e: swap
      // 69f: aastore
      // 6a0: dup_x2
      // 6a1: dup_x2
      // 6a2: pop
      // 6a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a6: bipush 0
      // 6a7: swap
      // 6a8: aastore
      // 6a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22723 ]
      // 6ac: lload 2
      // 6ad: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: aload 16
      // 6b4: ifnull 6ea
      // 6b7: goto 6be
      // 6ba: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6bd: athrow
      // 6be: ifne 6c9
      // 6c1: goto 6c8
      // 6c4: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6c7: athrow
      // 6c8: return
      // 6c9: aload 0
      // 6ca: aload 16
      // 6cc: ifnull 751
      // 6cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22724 ]
      // 6d2: lload 2
      // 6d3: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: lload 8
      // 6da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22725 ]
      // 6dd: lload 2
      // 6de: invokedynamic z (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e3: goto 6ea
      // 6e6: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e9: athrow
      // 6ea: ifeq 728
      // 6ed: aload 0
      // 6ee: aload 16
      // 6f0: ifnull 751
      // 6f3: goto 6fa
      // 6f6: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f9: athrow
      // 6fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22726 ]
      // 6fd: lload 2
      // 6fe: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 703: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22727 ]
      // 706: lload 2
      // 707: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22728 ]
      // 70f: lload 2
      // 710: invokedynamic u (Ljava/lang/Object;JJ)D bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 715: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1910 ]
      // 718: dcmpg
      // 719: ifgt 728
      // 71c: goto 723
      // 71f: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 722: athrow
      // 723: return
      // 724: invokestatic dev/krypton/5D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 727: athrow
      // 728: aload 18
      // 72a: bipush 1
      // 72b: lload 6
      // 72d: bipush 3
      // 72e: anewarray 130
      // 731: dup_x2
      // 732: dup_x2
      // 733: pop
      // 734: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 737: bipush 2
      // 738: swap
      // 739: aastore
      // 73a: dup_x1
      // 73b: swap
      // 73c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 73f: bipush 1
      // 740: swap
      // 741: aastore
      // 742: dup_x1
      // 743: swap
      // 744: bipush 0
      // 745: swap
      // 746: aastore
      // 747: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22729 ]
      // 74a: lload 2
      // 74b: invokedynamic í (Ljava/lang/Object;JJ)V bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 750: aload 0
      // 751: aload 0
      // 752: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22730 ]
      // 755: lload 2
      // 756: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75b: lload 10
      // 75d: bipush 1
      // 75e: anewarray 130
      // 761: dup_x2
      // 762: dup_x2
      // 763: pop
      // 764: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 767: bipush 0
      // 768: swap
      // 769: aastore
      // 76a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22731 ]
      // 76d: lload 2
      // 76e: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 773: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22732 ]
      // 776: lload 2
      // 777: invokedynamic Â (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77c: return
   }

   @3T
   public void _/* $VF was: 7*/(2v var1) {
      long var2 = b ^ (long)Constants.cl<"c",22733>();

      try {
         if (c<"í">(
               c<"z">(c<"z">(c<"u">(this, (long)Constants.cl<"c",22734>(), var2), (long)Constants.cl<"c",22735>(), var2), (long)Constants.cl<"c",22736>(), var2),
               0,
               (long)Constants.cl<"c",22737>(),
               var2
            )
            != 1) {
            c<"z">(var1, (long)Constants.cl<"c",22738>(), var2);
         }
      } catch (2Q var4) {
         throw a(var4);
      }
   }

   static {
      a.b804821ee8d998c32.a.init(5D.class, 113);
      b();
      long var0 = b ^ 82989117389873L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[16];
      int var5 = 0;
      String var6 = "\u0015\u0014\u0003¤áÿFÔÛ²h\u0095\u0080I/v\u0094c±\u0095umtJv\u001cPÍ\u0087\u0001\u0082¢õ\u001c\u0013ÔiØ¶\u0084\u0092Øa;¯¨H\tØ'Ekñ¹'Ã\nÆÁ±1X³\u008b\u0086\tª\u0014\u008aæ*¨\u00ad\u0088:·ø´Ã£~q«+¦ù°3ovi\u008fáæÃ3æ*\u0083eæÔ\u000f\rp,Øõø\u00ad\u009f\u000e";
      int var7 = "\u0015\u0014\u0003¤áÿFÔÛ²h\u0095\u0080I/v\u0094c±\u0095umtJv\u001cPÍ\u0087\u0001\u0082¢õ\u001c\u0013ÔiØ¶\u0084\u0092Øa;¯¨H\tØ'Ekñ¹'Ã\nÆÁ±1X³\u008b\u0086\tª\u0014\u008aæ*¨\u00ad\u0088:·ø´Ã£~q«+¦ù°3ovi\u008fáæÃ3æ*\u0083eæÔ\u000f\rp,Øõø\u00ad\u009f\u000e"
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
                     d = new Integer[16];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "ýG\u0082êÃ\u0083×$¥\u008drÀÀØ\u001dE";
                  var7 = "ýG\u0082êÃ\u0083×$¥\u008drÀÀØ\u001dE".length();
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",22739>()) ^ (int)Constants.ci<"c",2510>();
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
                  Cipher.getInstance((String)Constants.cs<"c",13431>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",13432>()),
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
            throw new RuntimeException((String)Constants.cs<"c",13433>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2511>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2512>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2513>()) << 8
            | var10[7] & (int)Constants.ci<"c",2514>();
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
            (String)Constants.cs<"c",13434>() + (String)Constants.cs<"c",13435>() + var1 + (String)Constants.cs<"c",13436>() + var2.toString(), var5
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
               case 0 -> 0;
               case 1 -> 20;
               case 2 -> 52;
               case 3 -> 14;
               case 4 -> 1;
               case 5 -> 60;
               case 6 -> 28;
               case 7 -> 49;
               case 8 -> 16;
               case 9 -> 45;
               case 10 -> 57;
               case 11 -> 21;
               case 12 -> 8;
               case 13 -> 41;
               case 14 -> 17;
               case 15 -> 55;
               case 16 -> 9;
               case 17 -> 63;
               case 18 -> 11;
               case 19 -> 62;
               case 20 -> 36;
               case 21 -> 50;
               case 22 -> 56;
               case 23 -> 19;
               case 24 -> 43;
               case 25 -> 58;
               case 26 -> 27;
               case 27 -> 42;
               case 28 -> 13;
               case 29 -> 44;
               case 30 -> 35;
               case 31 -> 53;
               case 32 -> 4;
               case 33 -> 47;
               case 34 -> 46;
               case 35 -> 48;
               case 36 -> 31;
               case 37 -> 30;
               case 38 -> 26;
               case 39 -> 37;
               case 40 -> 25;
               case 41 -> 10;
               case 42 -> 23;
               case 43 -> 3;
               case 44 -> 12;
               case 45 -> 6;
               case 46 -> 29;
               case 47 -> 38;
               case 48 -> 54;
               case 49 -> 24;
               case 50 -> 22;
               case 51 -> 32;
               case 52 -> 7;
               case 53 -> 15;
               case 54 -> 40;
               case 55 -> 61;
               case 56 -> 59;
               case 57 -> 18;
               case 58 -> 39;
               case 59 -> 34;
               case 60 -> 33;
               case 61 -> 2;
               case 62 -> 5;
               default -> 51;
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
      i[0] = (String)Constants.cs<"c",13437>();
      var10000[1] = (String)Constants.cs<"c",13438>();
      var10000[2] = (String)Constants.cs<"c",13439>();
      var10000[3] = (String)Constants.cs<"c",13440>();
      var10000[4] = (String)Constants.cs<"c",13441>();
      var10000[5] = (String)Constants.cs<"c",13442>();
      var10000[6] = (String)Constants.cs<"c",13443>();
      var10000[7] = (String)Constants.cs<"c",13444>();
      var10000[8] = void.class;
      j[8] = (String)Constants.cs<"c",13445>();
      var10000[9] = (String)Constants.cs<"c",13446>();
      var10000[10] = (String)Constants.cs<"c",13447>();
      var10000[11] = (String)Constants.cs<"c",13448>();
      var10000[12] = (String)Constants.cs<"c",13449>();
      var10000[13] = (String)Constants.cs<"c",13450>();
      var10000[14] = (String)Constants.cs<"c",13451>();
      var10000[15] = (String)Constants.cs<"c",13452>();
      var10000[16] = boolean.class;
      j[16] = (String)Constants.cs<"c",13453>();
      var10000[17] = (String)Constants.cs<"c",13454>();
      var10000[18] = (String)Constants.cs<"c",13455>();
      var10000[19] = (String)Constants.cs<"c",13456>();
      var10000[20] = (String)Constants.cs<"c",13457>();
      var10000[21] = (String)Constants.cs<"c",13458>();
      var10000[22] = (String)Constants.cs<"c",13459>();
      var10000[23] = (String)Constants.cs<"c",13460>();
      var10000[24] = (String)Constants.cs<"c",13461>();
      var10000[25] = (String)Constants.cs<"c",13462>();
      var10000[26] = long.class;
      j[26] = (String)Constants.cs<"c",13463>();
      var10000[27] = int.class;
      j[27] = (String)Constants.cs<"c",13464>();
      var10000[28] = (String)Constants.cs<"c",13465>();
      var10000[29] = double.class;
      j[29] = (String)Constants.cs<"c",13466>();
      var10000[30] = (String)Constants.cs<"c",13467>();
      var10000[31] = (String)Constants.cs<"c",13468>();
      var10000[32] = (String)Constants.cs<"c",13469>();
      var10000[33] = (String)Constants.cs<"c",13470>();
      var10000[34] = (String)Constants.cs<"c",13471>();
      var10000[35] = (String)Constants.cs<"c",13472>();
      var10000[36] = (String)Constants.cs<"c",13473>();
      var10000[37] = (String)Constants.cs<"c",13474>();
      var10000[38] = (String)Constants.cs<"c",13475>();
      var10000[39] = (String)Constants.cs<"c",13476>();
      var10000[40] = (String)Constants.cs<"c",13477>();
      var10000[41] = (String)Constants.cs<"c",13478>();
      var10000[42] = (String)Constants.cs<"c",13479>();
      var10000[43] = (String)Constants.cs<"c",13480>();
      var10000[44] = (String)Constants.cs<"c",13481>();
      var10000[45] = (String)Constants.cs<"c",13482>();
      var10000[46] = (String)Constants.cs<"c",13483>();
      var10000[47] = (String)Constants.cs<"c",13484>();
      var10000[48] = (String)Constants.cs<"c",13485>();
      var10000[49] = (String)Constants.cs<"c",13486>();
      var10000[50] = (String)Constants.cs<"c",13487>();
      var10000[51] = (String)Constants.cs<"c",13488>();
      var10000[52] = (String)Constants.cs<"c",13489>();
      var10000[53] = (String)Constants.cs<"c",13490>();
      var10000[54] = (String)Constants.cs<"c",13491>();
      var10000[55] = (String)Constants.cs<"c",13492>();
      var10000[56] = (String)Constants.cs<"c",13493>();
      var10000[57] = (String)Constants.cs<"c",13494>();
      var10000[58] = (String)Constants.cs<"c",13495>();
      var10000[59] = (String)Constants.cs<"c",13496>();
      var10000[60] = (String)Constants.cs<"c",13497>();
      var10000[61] = (String)Constants.cs<"c",13498>();
      var10000[62] = (String)Constants.cs<"c",13499>();
      var10000[63] = (String)Constants.cs<"c",13500>();
      var10000[64] = (String)Constants.cs<"c",13501>();
      var10000[65] = (String)Constants.cs<"c",13502>();
      var10000[66] = (String)Constants.cs<"c",13503>();
      var10000[67] = (String)Constants.cs<"c",13504>();
      var10000[68] = (String)Constants.cs<"c",13505>();
      var10000[69] = (String)Constants.cs<"c",13506>();
      var10000[70] = (String)Constants.cs<"c",13507>();
      var10000[71] = (String)Constants.cs<"c",13508>();
      var10000[72] = (String)Constants.cs<"c",13509>();
      var10000[73] = (String)Constants.cs<"c",13510>();
      var10000[74] = (String)Constants.cs<"c",13511>();
      var10000[75] = (String)Constants.cs<"c",13512>();
      var10000[76] = (String)Constants.cs<"c",13513>();
      var10000[77] = (String)Constants.cs<"c",13514>();
      var10000[78] = (String)Constants.cs<"c",13515>();
      var10000[79] = (String)Constants.cs<"c",13516>();
      var10000[80] = (String)Constants.cs<"c",13517>();
      var10000[81] = (String)Constants.cs<"c",13518>();
      var10000[82] = (String)Constants.cs<"c",13519>();
      var10000[83] = (String)Constants.cs<"c",13520>();
      var10000[84] = (String)Constants.cs<"c",13521>();
      var10000[85] = (String)Constants.cs<"c",13522>();
      var10000[86] = (String)Constants.cs<"c",13523>();
      var10000[87] = (String)Constants.cs<"c",13524>();
      var10000[88] = (String)Constants.cs<"c",13525>();
      var10000[89] = (String)Constants.cs<"c",13526>();
      var10000[90] = (String)Constants.cs<"c",13527>();
      var10000[91] = (String)Constants.cs<"c",13528>();
      var10000[92] = (String)Constants.cs<"c",13529>();
      var10000[93] = (String)Constants.cs<"c",13530>();
      var10000[94] = (String)Constants.cs<"c",13531>();
      var10000[95] = (String)Constants.cs<"c",13532>();
      var10000[96] = (String)Constants.cs<"c",13533>();
      var10000[97] = (String)Constants.cs<"c",13534>();
      var10000[98] = (String)Constants.cs<"c",13535>();
      var10000[99] = (String)Constants.cs<"c",13536>();
      var10000[100] = (String)Constants.cs<"c",13537>();
      var10000[101] = (String)Constants.cs<"c",13538>();
      var10000[102] = (String)Constants.cs<"c",13539>();
      var10000[103] = (String)Constants.cs<"c",13540>();
      var10000[104] = (String)Constants.cs<"c",13541>();
      var10000[105] = (String)Constants.cs<"c",13542>();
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

            if (var12.getName().equals((String)Constants.cs<"c",13543>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13544>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",22740>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13545>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22741>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13546>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13547>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13548>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22742>(), 0L);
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
         if (var8 != 'u' && var8 != 194 && var8 != (int)Constants.ci<"c",2515>() && var8 != 'F') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 237) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == (int)Constants.ci<"c",2516>()) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13549>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13550>()))
            .append((String)Constants.cs<"c",13551>())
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
            (String)Constants.cs<"c",13552>() + (String)Constants.cs<"c",13553>() + var1 + (String)Constants.cs<"c",13554>() + var2.toString(), var5
         );
      }
   }
}
