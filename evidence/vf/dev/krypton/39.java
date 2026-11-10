package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;

public class 39 {
   private static String[] 5;
   private static final long a = d.a(-7186700255899719137L, -701948345282605536L, MethodHandles.lookup().lookupClass()).a(82520797436747L);
   private static final Object[] b = new Object[110];
   private static final String[] c = new String[110];

   public static List _/* $VF was: 7*/(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/39.a J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: bipush 2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9778 ]
      // 016: lload 1
      // 017: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9779 ]
      // 01f: lload 1
      // 020: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9780 ]
      // 028: lload 1
      // 029: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9781 ]
      // 031: lload 1
      // 032: invokedynamic á (IIJJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: bipush 3
      // 038: iadd
      // 039: istore 4
      // 03b: bipush 2
      // 03c: iload 4
      // 03e: imul
      // 03f: bipush 1
      // 040: iadd
      // 041: istore 5
      // 043: new java/util/ArrayList
      // 046: dup
      // 047: iload 5
      // 049: iload 5
      // 04b: imul
      // 04c: invokespecial java/util/ArrayList.<init> (I)V
      // 04f: astore 6
      // 051: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9782 ]
      // 057: lload 1
      // 058: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9783 ]
      // 060: lload 1
      // 061: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9784 ]
      // 069: lload 1
      // 06a: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: astore 7
      // 071: astore 3
      // 072: aload 7
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9785 ]
      // 077: lload 1
      // 078: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: istore 8
      // 07f: aload 7
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9786 ]
      // 084: lload 1
      // 085: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: istore 9
      // 08c: iload 8
      // 08e: iload 4
      // 090: isub
      // 091: istore 10
      // 093: iload 8
      // 095: iload 4
      // 097: iadd
      // 098: istore 11
      // 09a: iload 9
      // 09c: iload 4
      // 09e: isub
      // 09f: istore 12
      // 0a1: iload 9
      // 0a3: iload 4
      // 0a5: iadd
      // 0a6: istore 13
      // 0a8: iload 10
      // 0aa: istore 14
      // 0ac: iload 14
      // 0ae: iload 11
      // 0b0: if_icmpgt 15b
      // 0b3: iload 12
      // 0b5: istore 15
      // 0b7: iload 15
      // 0b9: iload 13
      // 0bb: if_icmpgt 14c
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9787 ]
      // 0c1: lload 1
      // 0c2: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 3
      // 0c8: ifnull 100
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9788 ]
      // 0ce: lload 1
      // 0cf: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: iload 14
      // 0d6: iload 15
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9789 ]
      // 0db: lload 1
      // 0dc: invokedynamic t (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 3
      // 0e2: ifnull 0ae
      // 0e5: lload 1
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9790 ]
      // 0e9: lcmp
      // 0ea: ifgt 0b5
      // 0ed: goto 0f4
      // 0f0: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: ifeq 145
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9791 ]
      // 0fa: lload 1
      // 0fb: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9792 ]
      // 103: lload 1
      // 104: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: iload 14
      // 10b: iload 15
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9793 ]
      // 110: lload 1
      // 111: invokedynamic t (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: astore 16
      // 118: aload 3
      // 119: lload 1
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9794 ]
      // 11d: lcmp
      // 11e: ifgt 149
      // 121: ifnull 148
      // 124: aload 16
      // 126: ifnull 145
      // 129: goto 130
      // 12c: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12f: athrow
      // 130: aload 6
      // 132: aload 16
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9795 ]
      // 137: lload 1
      // 138: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: pop
      // 13e: goto 145
      // 141: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: iinc 15 1
      // 148: aload 3
      // 149: ifnonnull 0b7
      // 14c: lload 1
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9796 ]
      // 150: lcmp
      // 151: ifge 148
      // 154: iinc 14 1
      // 157: aload 3
      // 158: ifnonnull 0ac
      // 15b: aload 6
      // 15d: lload 1
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9797 ]
      // 161: lcmp
      // 162: ifge 172
      // 165: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 168: ifnonnull 179
      // 16b: bipush 5
      // 16c: anewarray 145
      // 16f: invokestatic dev/krypton/39.2 ([Ljava/lang/String;)V
      // 172: goto 179
      // 175: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 178: athrow
      // 179: areturn
   }

   public static boolean _/* $VF was: 9*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/39.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 15: astore 3
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9798 ]
      // 19: lload 1
      // 1a: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9799 ]
      // 22: lload 1
      // 23: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9800 ]
      // 2b: lload 1
      // 2c: invokedynamic t (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9801 ]
      // 34: lload 1
      // 35: invokedynamic t (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: astore 4
      // 3c: aload 4
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9802 ]
      // 41: lload 1
      // 42: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ifeq e0
      // 4a: aload 4
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9803 ]
      // 4f: lload 1
      // 50: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: checkcast net/minecraft/class_1657
      // 58: astore 5
      // 5a: aload 5
      // 5c: lload 1
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9804 ]
      // 60: lcmp
      // 61: ifgt 8d
      // 64: aload 3
      // 65: ifnull 8d
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9805 ]
      // 6b: lload 1
      // 6c: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9806 ]
      // 74: lload 1
      // 75: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: if_acmpeq dc
      // 7d: goto 84
      // 80: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 83: athrow
      // 84: aload 5
      // 86: goto 8d
      // 89: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c: athrow
      // 8d: aload 3
      // 8e: ifnull c3
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9807 ]
      // 94: lload 1
      // 95: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9808 ]
      // 9d: lload 1
      // 9e: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9809 ]
      // a6: lload 1
      // a7: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 763 ]
      // af: dcmpg
      // b0: ifgt dc
      // b3: goto ba
      // b6: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b9: athrow
      // ba: aload 5
      // bc: goto c3
      // bf: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c2: athrow
      // c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9810 ]
      // c6: lload 1
      // c7: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: aload 3
      // cd: ifnull db
      // d0: ifeq dc
      // d3: goto da
      // d6: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d9: athrow
      // da: bipush 1
      // db: ireturn
      // dc: aload 3
      // dd: ifnonnull 3c
      // e0: bipush 0
      // e1: ireturn
   }

   public static boolean _/* $VF was: 6*/(Object[] var0) {
      class_2248 var2 = (class_2248)var0[1];
      long var3 = (Long)var0[2];
      var3 = a ^ var3;

      try {
         if (a<"t">(
               a<"t">(
                  a<"É">(a<"¤">((long)Constants.cl<"c",9811>(), var3), (long)Constants.cl<"c",9812>(), var3),
                  (class_2338)var0[0],
                  (long)Constants.cl<"c",9813>(),
                  var3
               ),
               (long)Constants.cl<"c",9814>(),
               var3
            )
            == var2) {
            return true;
         }
      } catch (2Q var5) {
         throw a(var5);
      }

      return false;
   }

   public static boolean _/* $VF was: 4*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast net/minecraft/class_2338
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic dev/krypton/39.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: lload 1
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9815 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9816 ]
      // 22: land
      // 23: lstore 4
      // 25: pop2
      // 26: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 29: astore 6
      // 2b: aload 3
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9817 ]
      // 2f: lload 1
      // 30: invokedynamic ¤ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: lload 4
      // 37: bipush 3
      // 38: anewarray 4
      // 3b: dup_x2
      // 3c: dup_x2
      // 3d: pop
      // 3e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41: bipush 2
      // 42: swap
      // 43: aastore
      // 44: dup_x1
      // 45: swap
      // 46: bipush 1
      // 47: swap
      // 48: aastore
      // 49: dup_x1
      // 4a: swap
      // 4b: bipush 0
      // 4c: swap
      // 4d: aastore
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9818 ]
      // 51: lload 1
      // 52: invokedynamic á (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 6
      // 59: ifnull bd
      // 5c: ifeq bc
      // 5f: goto 66
      // 62: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65: athrow
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9819 ]
      // 69: lload 1
      // 6a: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9820 ]
      // 72: lload 1
      // 73: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 3
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9821 ]
      // 7c: lload 1
      // 7d: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9822 ]
      // 85: lload 1
      // 86: invokedynamic ¤ (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9823 ]
      // 8e: lload 1
      // 8f: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: checkcast java/lang/Integer
      // 97: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9824 ]
      // 9a: lload 1
      // 9b: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: aload 6
      // a2: ifnull b7
      // a5: goto ac
      // a8: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ab: athrow
      // ac: ifeq ba
      // af: goto b6
      // b2: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b5: athrow
      // b6: bipush 1
      // b7: goto bb
      // ba: bipush 0
      // bb: ireturn
      // bc: bipush 0
      // bd: ireturn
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
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_2338
      // 11: astore 2
      // 12: dup
      // 13: bipush 1
      // 14: aaload
      // 15: checkcast java/lang/Long
      // 18: invokevirtual java/lang/Long.longValue ()J
      // 1b: lstore 3
      // 1c: pop
      // 1d: lload 3
      // 1e: bipush 32
      // 20: lshl
      // 21: iload 1
      // 22: i2l
      // 23: bipush 32
      // 25: lshl
      // 26: bipush 32
      // 28: lushr
      // 29: lor
      // 2a: getstatic dev/krypton/39.a J
      // 2d: lxor
      // 2e: lstore 5
      // 30: lload 5
      // 32: dup2
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9825 ]
      // 36: lxor
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9826 ]
      // 3a: land
      // 3b: lstore 7
      // 3d: pop2
      // 3e: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 41: astore 9
      // 43: aload 2
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9827 ]
      // 47: lload 5
      // 49: invokedynamic ¤ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: lload 7
      // 50: bipush 3
      // 51: anewarray 4
      // 54: dup_x2
      // 55: dup_x2
      // 56: pop
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: bipush 2
      // 5b: swap
      // 5c: aastore
      // 5d: dup_x1
      // 5e: swap
      // 5f: bipush 1
      // 60: swap
      // 61: aastore
      // 62: dup_x1
      // 63: swap
      // 64: bipush 0
      // 65: swap
      // 66: aastore
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9828 ]
      // 6a: lload 5
      // 6c: invokedynamic á (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aload 9
      // 73: ifnull dd
      // 76: ifeq dc
      // 79: goto 80
      // 7c: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f: athrow
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9829 ]
      // 83: lload 5
      // 85: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9830 ]
      // 8d: lload 5
      // 8f: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: aload 2
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9831 ]
      // 98: lload 5
      // 9a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9832 ]
      // a2: lload 5
      // a4: invokedynamic ¤ (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9833 ]
      // ac: lload 5
      // ae: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: checkcast java/lang/Integer
      // b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9834 ]
      // b9: lload 5
      // bb: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: aload 9
      // c2: ifnull d7
      // c5: goto cc
      // c8: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cb: athrow
      // cc: ifne da
      // cf: goto d6
      // d2: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d5: athrow
      // d6: bipush 1
      // d7: goto db
      // da: bipush 0
      // db: ireturn
      // dc: bipush 0
      // dd: ireturn
   }

   public static void _/* $VF was: 0*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 1
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Boolean
      // 11: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14: istore 3
      // 15: pop
      // 16: getstatic dev/krypton/39.a J
      // 19: lload 1
      // 1a: lxor
      // 1b: lstore 1
      // 1c: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 1f: astore 5
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9835 ]
      // 24: lload 1
      // 25: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9836 ]
      // 2d: lload 1
      // 2e: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9837 ]
      // 36: lload 1
      // 37: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9838 ]
      // 3f: lload 1
      // 40: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9839 ]
      // 48: lload 1
      // 49: invokedynamic ¤ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: aload 0
      // 4f: bipush 0
      // 50: aaload
      // 51: checkcast net/minecraft/class_3965
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9840 ]
      // 57: lload 1
      // 58: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: astore 6
      // 5f: aload 6
      // 61: aload 5
      // 63: ifnull 82
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9841 ]
      // 69: lload 1
      // 6a: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ifeq d1
      // 72: goto 79
      // 75: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78: athrow
      // 79: aload 6
      // 7b: goto 82
      // 7e: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 81: athrow
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9842 ]
      // 85: lload 1
      // 86: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9843 ]
      // 8e: lload 1
      // 8f: lcmp
      // 90: ifle a3
      // 93: aload 5
      // 95: ifnull a3
      // 98: ifeq d1
      // 9b: goto a2
      // 9e: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a1: athrow
      // a2: iload 3
      // a3: ifeq d1
      // a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9844 ]
      // a9: lload 1
      // aa: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9845 ]
      // b2: lload 1
      // b3: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9846 ]
      // bb: lload 1
      // bc: invokedynamic ¤ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9847 ]
      // c4: lload 1
      // c5: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: goto d1
      // cd: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d0: athrow
      // d1: return
   }

   public static void _/* $VF was: 7*/(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Boolean
      // 011: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 014: istore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Boolean
      // 01c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01f: istore 3
      // 020: pop
      // 021: getstatic dev/krypton/39.a J
      // 024: lload 1
      // 025: lxor
      // 026: lstore 1
      // 027: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 02a: astore 5
      // 02c: iload 3
      // 02d: aload 5
      // 02f: ifnull 058
      // 032: ifne 056
      // 035: goto 03c
      // 038: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 03b: athrow
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9848 ]
      // 03f: lload 1
      // 040: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: bipush 0
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9849 ]
      // 049: lload 1
      // 04a: invokedynamic Á (Ljava/lang/Object;IJJ)V bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: goto 056
      // 052: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 055: athrow
      // 056: iload 4
      // 058: aload 5
      // 05a: lload 1
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9850 ]
      // 05e: lcmp
      // 05f: ifgt 0bb
      // 062: ifnull 0b9
      // 065: ifne 097
      // 068: goto 06f
      // 06b: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06e: athrow
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9851 ]
      // 072: lload 1
      // 073: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 5
      // 07a: ifnull 0a7
      // 07d: goto 084
      // 080: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9852 ]
      // 087: lload 1
      // 088: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ifgt 22f
      // 090: goto 097
      // 093: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 096: athrow
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9853 ]
      // 09a: lload 1
      // 09b: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a6: athrow
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9854 ]
      // 0aa: lload 1
      // 0ab: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9855 ]
      // 0b3: lload 1
      // 0b4: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 5
      // 0bb: ifnull 0c9
      // 0be: ifne 22f
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: iload 3
      // 0c9: ifeq 20d
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9856 ]
      // 0cf: lload 1
      // 0d0: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 5
      // 0d7: ifnull 21d
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9857 ]
      // 0e4: lload 1
      // 0e5: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ifnull 20d
      // 0ed: goto 0f4
      // 0f0: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9858 ]
      // 0f7: lload 1
      // 0f8: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: aload 5
      // 0ff: ifnull 21d
      // 102: goto 109
      // 105: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 108: athrow
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9859 ]
      // 10c: lload 1
      // 10d: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9860 ]
      // 115: lload 1
      // 116: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9861 ]
      // 11e: lload 1
      // 11f: invokedynamic ¤ (JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: if_acmpne 20d
      // 127: goto 12e
      // 12a: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9862 ]
      // 131: lload 1
      // 132: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9863 ]
      // 13a: lload 1
      // 13b: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: checkcast net/minecraft/class_3965
      // 143: astore 6
      // 145: lload 1
      // 146: aload 6
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9864 ]
      // 14b: lload 1
      // 14c: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: astore 7
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9865 ]
      // 156: lcmp
      // 157: ifgt 208
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9866 ]
      // 15d: lload 1
      // 15e: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9867 ]
      // 166: lload 1
      // 167: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aload 7
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9868 ]
      // 171: lload 1
      // 172: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9869 ]
      // 17a: lload 1
      // 17b: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ifne 208
      // 183: aload 6
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9870 ]
      // 188: lload 1
      // 189: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: astore 8
      // 190: aload 5
      // 192: ifnull 1e4
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9871 ]
      // 198: lload 1
      // 199: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9872 ]
      // 1a1: lload 1
      // 1a2: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aload 7
      // 1a9: aload 8
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9873 ]
      // 1ae: lload 1
      // 1af: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ifeq 208
      // 1b7: goto 1be
      // 1ba: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bd: athrow
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9874 ]
      // 1c1: lload 1
      // 1c2: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9875 ]
      // 1ca: lload 1
      // 1cb: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: aload 7
      // 1d2: aload 8
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9876 ]
      // 1d7: lload 1
      // 1d8: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: goto 1e4
      // 1e0: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e3: athrow
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9877 ]
      // 1e7: lload 1
      // 1e8: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9878 ]
      // 1f0: lload 1
      // 1f1: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9879 ]
      // 1f9: lload 1
      // 1fa: invokedynamic ¤ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9880 ]
      // 202: lload 1
      // 203: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: aload 5
      // 20a: ifnonnull 22f
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9881 ]
      // 210: lload 1
      // 211: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: goto 21d
      // 219: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21c: athrow
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9882 ]
      // 220: lload 1
      // 221: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9883 ]
      // 229: lload 1
      // 22a: invokedynamic t (Ljava/lang/Object;JJ)V bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: return
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static boolean _/* $VF was: 8*/(Object[] var0) {
      class_1657 var1 = (class_1657)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      String[] var4 = 3();

      label60: {
         Object var10000;
         label48: {
            try {
               var10000 = a<"É">(a<"¤">((long)Constants.cl<"c",9884>(), var2), (long)Constants.cl<"c",9885>(), var2);
               if (var4 == null) {
                  break label48;
               }

               if (var10000 == null) {
                  break label60;
               }
            } catch (2Q var16) {
               throw a(var16);
            }

            var10000 = var1;
         }

         try {
            if (var10000 == null) {
               break label60;
            }
         } catch (2Q var15) {
            throw a(var15);
         }

         class_243 var5 = a<"t">(
            a<"É">(a<"¤">((long)Constants.cl<"c",9886>(), var2), (long)Constants.cl<"c",9887>(), var2), (long)Constants.cl<"c",9888>(), var2
         );
         class_243 var6 = a<"t">(var1, (long)Constants.cl<"c",9889>(), var2);
         class_243 var7 = a<"t">(a<"t">(var5, var6, (long)Constants.cl<"c",9890>(), var2), (long)Constants.cl<"c",9891>(), var2);
         float var8 = a<"t">(var1, (long)Constants.cl<"c",9892>(), var2);
         float var9 = a<"t">(var1, (long)Constants.cl<"c",9893>(), var2);
         class_243 var10 = a<"t">(
            new class_243(
               -a<"á">(a<"á">(var8, (long)Constants.cl<"c",9894>(), var2), (long)Constants.cl<"c",9895>(), var2)
                  * a<"á">(a<"á">(var9, (long)Constants.cl<"c",9896>(), var2), (long)Constants.cl<"c",9897>(), var2),
               -a<"á">(a<"á">(var9, (long)Constants.cl<"c",9898>(), var2), (long)Constants.cl<"c",9899>(), var2),
               a<"á">(a<"á">(var8, (long)Constants.cl<"c",9900>(), var2), (long)Constants.cl<"c",9901>(), var2)
                  * a<"á">(a<"á">(var9, (long)Constants.cl<"c",9902>(), var2), (long)Constants.cl<"c",9903>(), var2)
            ),
            (long)Constants.cl<"c",9904>(),
            var2
         );
         double var11 = a<"t">(var10, var7, (long)Constants.cl<"c",9905>(), var2);

         try {
            double var19;
            int var18 = (var19 = var11 - (double)Constants.cd<"c",764>()) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
            if (var4 == null) {
               return (boolean)var18;
            }

            if (var18 < 0) {
               return (boolean)1;
            }
         } catch (2Q var14) {
            throw a(var14);
         }

         return (boolean)0;
      }

      try {
         return false;
      } catch (2Q var13) {
         throw a(var13);
      }
   }

   public static boolean _/* $VF was: 3*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/39.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 15: astore 4
      // 17: aload 0
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast net/minecraft/class_2338
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9906 ]
      // 20: lload 2
      // 21: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 5
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9907 ]
      // 2b: lload 2
      // 2c: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9908 ]
      // 34: lload 2
      // 35: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: aload 5
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9909 ]
      // 3f: lload 2
      // 40: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: aload 4
      // 47: ifnull 65
      // 4a: ifne 5a
      // 4d: goto 54
      // 50: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53: athrow
      // 54: bipush 0
      // 55: ireturn
      // 56: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59: athrow
      // 5a: aload 5
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9910 ]
      // 5f: lload 2
      // 60: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: i2d
      // 66: dstore 6
      // 68: aload 5
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9911 ]
      // 6d: lload 2
      // 6e: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: i2d
      // 74: dstore 8
      // 76: aload 5
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9912 ]
      // 7b: lload 2
      // 7c: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: i2d
      // 82: dstore 10
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9913 ]
      // 87: lload 2
      // 88: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9914 ]
      // 90: lload 2
      // 91: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: aconst_null
      // 97: new net/minecraft/class_238
      // 9a: dup
      // 9b: dload 6
      // 9d: dload 8
      // 9f: dload 10
      // a1: dload 6
      // a3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 765 ]
      // a6: dadd
      // a7: dload 8
      // a9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 766 ]
      // ac: dadd
      // ad: dload 10
      // af: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 767 ]
      // b2: dadd
      // b3: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9915 ]
      // b9: lload 2
      // ba: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: astore 12
      // c1: aload 12
      // c3: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/39.8 (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9916 ]
      // cb: lload 2
      // cc: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: pop
      // d2: aload 12
      // d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9917 ]
      // d7: lload 2
      // d8: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: ireturn
   }

   public static void _/* $VF was: 3*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Boolean
      // 07: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic dev/krypton/39.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 1f: astore 5
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9918 ]
      // 24: lload 3
      // 25: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 5
      // 2c: ifnull 74
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9919 ]
      // 32: lload 3
      // 33: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9920 ]
      // 3b: lload 3
      // 3c: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9921 ]
      // 44: lload 3
      // 45: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 0
      // 4b: bipush 0
      // 4c: aaload
      // 4d: checkcast net/minecraft/class_1297
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9922 ]
      // 53: lload 3
      // 54: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: iload 2
      // 5a: ifeq 8f
      // 5d: goto 64
      // 60: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 63: athrow
      // 64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9923 ]
      // 67: lload 3
      // 68: invokedynamic ¤ (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: goto 74
      // 70: invokestatic dev/krypton/39.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 73: athrow
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9924 ]
      // 77: lload 3
      // 78: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9925 ]
      // 80: lload 3
      // 81: invokedynamic ¤ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9926 ]
      // 89: lload 3
      // 8a: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/39.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: return
   }

   public static 4S _/* $VF was: 7*/(Object[] var0) {
      class_243 var2 = (class_243)var0[1];
      class_1297 var1 = (class_1297)var0[0];
      long var3 = (Long)var0[2];
      var3 = a ^ var3;
      double var5 = a<"É">(var2, (long)Constants.cl<"c",9927>(), var3) - a<"t">(var1, (long)Constants.cl<"c",9928>(), var3);
      double var7 = a<"É">(var2, (long)Constants.cl<"c",9929>(), var3) - a<"t">(var1, (long)Constants.cl<"c",9930>(), var3);
      double var9 = a<"É">(var2, (long)Constants.cl<"c",9931>(), var3) - a<"t">(var1, (long)Constants.cl<"c",9932>(), var3);
      double var11 = a<"á">((float)(var5 * var5 + var9 * var9), (long)Constants.cl<"c",9933>(), var3);
      return new 4S(
         a<"á">(
            a<"á">(a<"á">(var9, var5, (long)Constants.cl<"c",9934>(), var3), (long)Constants.cl<"c",9935>(), var3) - (double)Constants.cd<"c",768>(),
            (long)Constants.cl<"c",9936>(),
            var3
         ),
         -a<"á">(a<"á">(a<"á">(var7, var11, (long)Constants.cl<"c",9937>(), var3), (long)Constants.cl<"c",9938>(), var3), (long)Constants.cl<"c",9939>(), var3)
      );
   }

   private static boolean _/* $VF was: 8*/(class_1297 var0) {
      return var0 instanceof class_1542;
   }

   public static void _/* $VF was: 2*/(String[] var0) {
      5 = var0;
   }

   public static String[] _/* $VF was: 3*/() {
      return 5;
   }

   static {
      a.b804821ee8d998c32.a.init(39.class, 43);
      a();
      if (3() == null) {
         2(new String[5]);
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 35;
               case 1 -> 7;
               case 2 -> 45;
               case 3 -> 24;
               case 4 -> 55;
               case 5 -> 61;
               case 6 -> 32;
               case 7 -> 2;
               case 8 -> 4;
               case 9 -> 44;
               case 10 -> 47;
               case 11 -> 21;
               case 12 -> 49;
               case 13 -> 50;
               case 14 -> 52;
               case 15 -> 40;
               case 16 -> 42;
               case 17 -> 27;
               case 18 -> 11;
               case 19 -> 43;
               case 20 -> 13;
               case 21 -> 20;
               case 22 -> 36;
               case 23 -> 1;
               case 24 -> 10;
               case 25 -> 28;
               case 26 -> 12;
               case 27 -> 39;
               case 28 -> 9;
               case 29 -> 34;
               case 30 -> 53;
               case 31 -> 57;
               case 32 -> 25;
               case 33 -> 60;
               case 34 -> 6;
               case 35 -> 41;
               case 36 -> 59;
               case 37 -> 22;
               case 38 -> 58;
               case 39 -> 30;
               case 40 -> 51;
               case 41 -> 29;
               case 42 -> 37;
               case 43 -> 0;
               case 44 -> 19;
               case 45 -> 54;
               case 46 -> 18;
               case 47 -> 17;
               case 48 -> 8;
               case 49 -> 5;
               case 50 -> 38;
               case 51 -> 62;
               case 52 -> 31;
               case 53 -> 15;
               case 54 -> 46;
               case 55 -> 48;
               case 56 -> 23;
               case 57 -> 14;
               case 58 -> 56;
               case 59 -> 26;
               case 60 -> 3;
               case 61 -> 33;
               case 62 -> 16;
               default -> 63;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = b;
      b[0] = (String)Constants.cs<"c",6418>();
      var10000[1] = (String)Constants.cs<"c",6419>();
      var10000[2] = (String)Constants.cs<"c",6420>();
      var10000[3] = (String)Constants.cs<"c",6421>();
      var10000[4] = (String)Constants.cs<"c",6422>();
      var10000[5] = (String)Constants.cs<"c",6423>();
      var10000[6] = (String)Constants.cs<"c",6424>();
      var10000[7] = double.class;
      c[7] = (String)Constants.cs<"c",6425>();
      var10000[8] = (String)Constants.cs<"c",6426>();
      var10000[9] = boolean.class;
      c[9] = (String)Constants.cs<"c",6427>();
      var10000[10] = (String)Constants.cs<"c",6428>();
      var10000[11] = int.class;
      c[11] = (String)Constants.cs<"c",6429>();
      var10000[12] = (String)Constants.cs<"c",6430>();
      var10000[13] = (String)Constants.cs<"c",6431>();
      var10000[14] = (String)Constants.cs<"c",6432>();
      var10000[15] = (String)Constants.cs<"c",6433>();
      var10000[16] = (String)Constants.cs<"c",6434>();
      var10000[17] = (String)Constants.cs<"c",6435>();
      var10000[18] = (String)Constants.cs<"c",6436>();
      var10000[19] = (String)Constants.cs<"c",6437>();
      var10000[20] = (String)Constants.cs<"c",6438>();
      var10000[21] = (String)Constants.cs<"c",6439>();
      var10000[22] = (String)Constants.cs<"c",6440>();
      var10000[23] = void.class;
      c[23] = (String)Constants.cs<"c",6441>();
      var10000[24] = (String)Constants.cs<"c",6442>();
      var10000[25] = (String)Constants.cs<"c",6443>();
      var10000[26] = (String)Constants.cs<"c",6444>();
      var10000[27] = (String)Constants.cs<"c",6445>();
      var10000[28] = (String)Constants.cs<"c",6446>();
      var10000[29] = (String)Constants.cs<"c",6447>();
      var10000[30] = (String)Constants.cs<"c",6448>();
      var10000[31] = (String)Constants.cs<"c",6449>();
      var10000[32] = (String)Constants.cs<"c",6450>();
      var10000[33] = float.class;
      c[33] = (String)Constants.cs<"c",6451>();
      var10000[34] = (String)Constants.cs<"c",6452>();
      var10000[35] = (String)Constants.cs<"c",6453>();
      var10000[36] = (String)Constants.cs<"c",6454>();
      var10000[37] = (String)Constants.cs<"c",6455>();
      var10000[38] = (String)Constants.cs<"c",6456>();
      var10000[39] = (String)Constants.cs<"c",6457>();
      var10000[40] = (String)Constants.cs<"c",6458>();
      var10000[41] = (String)Constants.cs<"c",6459>();
      var10000[42] = (String)Constants.cs<"c",6460>();
      var10000[43] = (String)Constants.cs<"c",6461>();
      var10000[44] = (String)Constants.cs<"c",6462>();
      var10000[45] = (String)Constants.cs<"c",6463>();
      var10000[46] = (String)Constants.cs<"c",6464>();
      var10000[47] = (String)Constants.cs<"c",6465>();
      var10000[48] = (String)Constants.cs<"c",6466>();
      var10000[49] = (String)Constants.cs<"c",6467>();
      var10000[50] = (String)Constants.cs<"c",6468>();
      var10000[51] = (String)Constants.cs<"c",6469>();
      var10000[52] = (String)Constants.cs<"c",6470>();
      var10000[53] = (String)Constants.cs<"c",6471>();
      var10000[54] = (String)Constants.cs<"c",6472>();
      var10000[55] = (String)Constants.cs<"c",6473>();
      var10000[56] = (String)Constants.cs<"c",6474>();
      var10000[57] = (String)Constants.cs<"c",6475>();
      var10000[58] = (String)Constants.cs<"c",6476>();
      var10000[59] = (String)Constants.cs<"c",6477>();
      var10000[60] = (String)Constants.cs<"c",6478>();
      var10000[61] = (String)Constants.cs<"c",6479>();
      var10000[62] = (String)Constants.cs<"c",6480>();
      var10000[63] = (String)Constants.cs<"c",6481>();
      var10000[64] = (String)Constants.cs<"c",6482>();
      var10000[65] = (String)Constants.cs<"c",6483>();
      var10000[66] = (String)Constants.cs<"c",6484>();
      var10000[67] = (String)Constants.cs<"c",6485>();
      var10000[68] = (String)Constants.cs<"c",6486>();
      var10000[69] = (String)Constants.cs<"c",6487>();
      var10000[70] = (String)Constants.cs<"c",6488>();
      var10000[71] = (String)Constants.cs<"c",6489>();
      var10000[72] = (String)Constants.cs<"c",6490>();
      var10000[73] = (String)Constants.cs<"c",6491>();
      var10000[74] = (String)Constants.cs<"c",6492>();
      var10000[75] = (String)Constants.cs<"c",6493>();
      var10000[76] = (String)Constants.cs<"c",6494>();
      var10000[77] = (String)Constants.cs<"c",6495>();
      var10000[78] = (String)Constants.cs<"c",6496>();
      var10000[79] = (String)Constants.cs<"c",6497>();
      var10000[80] = (String)Constants.cs<"c",6498>();
      var10000[81] = (String)Constants.cs<"c",6499>();
      var10000[82] = (String)Constants.cs<"c",6500>();
      var10000[83] = (String)Constants.cs<"c",6501>();
      var10000[84] = (String)Constants.cs<"c",6502>();
      var10000[85] = (String)Constants.cs<"c",6503>();
      var10000[86] = (String)Constants.cs<"c",6504>();
      var10000[87] = (String)Constants.cs<"c",6505>();
      var10000[88] = (String)Constants.cs<"c",6506>();
      var10000[89] = (String)Constants.cs<"c",6507>();
      var10000[90] = (String)Constants.cs<"c",6508>();
      var10000[91] = (String)Constants.cs<"c",6509>();
      var10000[92] = (String)Constants.cs<"c",6510>();
      var10000[93] = (String)Constants.cs<"c",6511>();
      var10000[94] = (String)Constants.cs<"c",6512>();
      var10000[95] = (String)Constants.cs<"c",6513>();
      var10000[96] = (String)Constants.cs<"c",6514>();
      var10000[97] = (String)Constants.cs<"c",6515>();
      var10000[98] = (String)Constants.cs<"c",6516>();
      var10000[99] = (String)Constants.cs<"c",6517>();
      var10000[100] = (String)Constants.cs<"c",6518>();
      var10000[101] = (String)Constants.cs<"c",6519>();
      var10000[102] = (String)Constants.cs<"c",6520>();
      var10000[103] = (String)Constants.cs<"c",6521>();
      var10000[104] = (String)Constants.cs<"c",6522>();
      var10000[105] = (String)Constants.cs<"c",6523>();
      var10000[106] = (String)Constants.cs<"c",6524>();
      var10000[107] = (String)Constants.cs<"c",6525>();
      var10000[108] = (String)Constants.cs<"c",6526>();
      var10000[109] = (String)Constants.cs<"c",6527>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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

   private static native Field b(Class var0, String var1, Class var2);

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",6528>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",6529>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",9940>(), 0L);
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

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",6530>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",9941>(), 0L);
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
                     b[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",6531>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",6532>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",6533>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",9942>(), 0L);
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
         if (var8 != 201 && var8 != 193 && var8 != 164 && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 225) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",6534>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",6535>()))
            .append((String)Constants.cs<"c",6536>())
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",6537>() + (String)Constants.cs<"c",6538>() + var1 + (String)Constants.cs<"c",6539>() + var2.toString(), var5
         );
      }
   }
}
