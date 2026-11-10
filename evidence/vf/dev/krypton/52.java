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

public class 52 extends 5u {
   public 4A 2;
   public 4j 4;
   private static final long b = dev.krypton.d.a(7833342884424645006L, -816885575061016450L, MethodHandles.lookup().lookupClass()).a(93124364032861L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[56];
   private static final String[] j = new String[56];

   public _2/* $VF was: 52*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",21816>()) & (long)Constants.cl<"c",21817>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @3T
   public void _/* $VF was: 2*/(24 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/52.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21818 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21819 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21820 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21821 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21822 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21823 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21824 ]
      // 027: land
      // 028: lstore 8
      // 02a: pop2
      // 02b: invokestatic dev/krypton/4b.1 ()Z
      // 02e: istore 10
      // 030: aload 0
      // 031: iload 10
      // 033: ifne 058
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21825 ]
      // 039: lload 2
      // 03a: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21826 ]
      // 042: lload 2
      // 043: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ifnonnull 057
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: return
      // 053: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 056: athrow
      // 057: aload 0
      // 058: iload 10
      // 05a: ifne 082
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21827 ]
      // 060: lload 2
      // 061: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21828 ]
      // 069: lload 2
      // 06a: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: instanceof net/minecraft/class_408
      // 072: ifeq 081
      // 075: goto 07c
      // 078: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07b: athrow
      // 07c: return
      // 07d: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 080: athrow
      // 081: aload 0
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21829 ]
      // 085: lload 2
      // 086: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: iload 10
      // 08d: ifne 0c1
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21830 ]
      // 093: lload 2
      // 094: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: instanceof dev/krypton/6X
      // 09c: ifeq 0ab
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: return
      // 0a7: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: iload 10
      // 0ae: ifne 0d6
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21831 ]
      // 0b4: lload 2
      // 0b5: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c0: athrow
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21832 ]
      // 0c4: lload 2
      // 0c5: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: instanceof dev/krypton/56
      // 0cd: ifeq 0d5
      // 0d0: return
      // 0d1: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21833 ]
      // 0d9: lload 2
      // 0da: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: lload 4
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21834 ]
      // 0e4: lload 2
      // 0e5: invokedynamic x (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: iload 10
      // 0ec: ifne 125
      // 0ef: ifne 11b
      // 0f2: goto 0f9
      // 0f5: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21835 ]
      // 0fd: lload 2
      // 0fe: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21836 ]
      // 106: lload 2
      // 107: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ifnull 11b
      // 10f: goto 116
      // 112: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 115: athrow
      // 116: return
      // 117: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11a: athrow
      // 11b: aload 1
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21837 ]
      // 11f: lload 2
      // 120: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: bipush 1
      // 126: if_icmpeq 12e
      // 129: return
      // 12a: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: aload 0
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21838 ]
      // 132: lload 2
      // 133: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4A; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: lload 6
      // 13a: bipush 1
      // 13b: anewarray 139
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 144: bipush 0
      // 145: swap
      // 146: aastore
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21839 ]
      // 14a: lload 2
      // 14b: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21840 ]
      // 153: lload 2
      // 154: invokedynamic x (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: astore 11
      // 15b: aload 11
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21841 ]
      // 160: lload 2
      // 161: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ifeq 1fd
      // 169: aload 11
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21842 ]
      // 16e: lload 2
      // 16f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: checkcast dev/krypton/4I
      // 177: astore 12
      // 179: aload 12
      // 17b: iload 10
      // 17d: ifne 1af
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21843 ]
      // 183: lload 2
      // 184: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 1
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21844 ]
      // 18d: lload 2
      // 18e: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21845 ]
      // 196: lload 2
      // 197: invokedynamic x (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: if_icmpne 1f1
      // 19f: goto 1a6
      // 1a2: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a5: athrow
      // 1a6: aload 12
      // 1a8: goto 1af
      // 1ab: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ae: athrow
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21846 ]
      // 1b2: lload 2
      // 1b3: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: bipush -1
      // 1b9: if_icmpeq 1f1
      // 1bc: aload 0
      // 1bd: aload 12
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21847 ]
      // 1c2: lload 2
      // 1c3: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: lload 8
      // 1ca: bipush 2
      // 1cb: anewarray 139
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: bipush 0
      // 1da: swap
      // 1db: aastore
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21848 ]
      // 1df: lload 2
      // 1e0: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: iload 10
      // 1e7: ifeq 1fd
      // 1ea: goto 1f1
      // 1ed: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f0: athrow
      // 1f1: iload 10
      // 1f3: ifeq 15b
      // 1f6: goto 1fd
      // 1f9: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fc: athrow
      // 1fd: return
   }

   @3T
   public void _/* $VF was: 9*/(25 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/52.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21849 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21850 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21851 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21852 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21853 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21854 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21855 ]
      // 027: land
      // 028: lstore 8
      // 02a: pop2
      // 02b: invokestatic dev/krypton/4b.1 ()Z
      // 02e: istore 10
      // 030: aload 0
      // 031: iload 10
      // 033: ifne 058
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21856 ]
      // 039: lload 2
      // 03a: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21857 ]
      // 042: lload 2
      // 043: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ifnonnull 057
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: return
      // 053: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 056: athrow
      // 057: aload 0
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21858 ]
      // 05b: lload 2
      // 05c: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iload 10
      // 063: ifne 08b
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21859 ]
      // 069: lload 2
      // 06a: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: instanceof net/minecraft/class_408
      // 072: ifeq 081
      // 075: goto 07c
      // 078: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07b: athrow
      // 07c: return
      // 07d: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 080: athrow
      // 081: aload 0
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21860 ]
      // 085: lload 2
      // 086: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21861 ]
      // 08e: lload 2
      // 08f: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: iload 10
      // 096: ifne 0ca
      // 099: instanceof dev/krypton/6X
      // 09c: ifeq 0ab
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: return
      // 0a7: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: iload 10
      // 0ae: ifne 0d6
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21862 ]
      // 0b4: lload 2
      // 0b5: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21863 ]
      // 0bd: lload 2
      // 0be: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: goto 0ca
      // 0c6: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c9: athrow
      // 0ca: instanceof dev/krypton/56
      // 0cd: ifeq 0d5
      // 0d0: return
      // 0d1: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21864 ]
      // 0d9: lload 2
      // 0da: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: lload 4
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21865 ]
      // 0e4: lload 2
      // 0e5: invokedynamic x (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: iload 10
      // 0ec: ifne 125
      // 0ef: ifne 11b
      // 0f2: goto 0f9
      // 0f5: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21866 ]
      // 0fd: lload 2
      // 0fe: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21867 ]
      // 106: lload 2
      // 107: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ifnull 11b
      // 10f: goto 116
      // 112: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 115: athrow
      // 116: return
      // 117: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11a: athrow
      // 11b: aload 1
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21868 ]
      // 11f: lload 2
      // 120: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: bipush 1
      // 126: if_icmpeq 12e
      // 129: return
      // 12a: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: aload 0
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21869 ]
      // 132: lload 2
      // 133: invokedynamic u (Ljava/lang/Object;JJ)Ldev/krypton/4A; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: lload 6
      // 13a: bipush 1
      // 13b: anewarray 139
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 144: bipush 0
      // 145: swap
      // 146: aastore
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21870 ]
      // 14a: lload 2
      // 14b: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21871 ]
      // 153: lload 2
      // 154: invokedynamic x (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: astore 11
      // 15b: aload 11
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21872 ]
      // 160: lload 2
      // 161: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ifeq 1fd
      // 169: aload 11
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21873 ]
      // 16e: lload 2
      // 16f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: checkcast dev/krypton/4I
      // 177: astore 12
      // 179: aload 12
      // 17b: iload 10
      // 17d: ifne 1af
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21874 ]
      // 183: lload 2
      // 184: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 1
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21875 ]
      // 18d: lload 2
      // 18e: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21876 ]
      // 196: lload 2
      // 197: invokedynamic x (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: if_icmpne 1f1
      // 19f: goto 1a6
      // 1a2: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a5: athrow
      // 1a6: aload 12
      // 1a8: goto 1af
      // 1ab: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ae: athrow
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21877 ]
      // 1b2: lload 2
      // 1b3: invokedynamic u (Ljava/lang/Object;JJ)I bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: bipush -1
      // 1b9: if_icmpeq 1f1
      // 1bc: aload 0
      // 1bd: aload 12
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21878 ]
      // 1c2: lload 2
      // 1c3: invokedynamic u (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: lload 8
      // 1ca: bipush 2
      // 1cb: anewarray 139
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 1
      // 1d5: swap
      // 1d6: aastore
      // 1d7: dup_x1
      // 1d8: swap
      // 1d9: bipush 0
      // 1da: swap
      // 1db: aastore
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21879 ]
      // 1df: lload 2
      // 1e0: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: iload 10
      // 1e7: ifeq 1fd
      // 1ea: goto 1f1
      // 1ed: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f0: athrow
      // 1f1: iload 10
      // 1f3: ifeq 15b
      // 1f6: goto 1fd
      // 1f9: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fc: athrow
      // 1fd: return
   }

   private void _t/* $VF was: 1t*/(Object[] param1) {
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
      // 04: checkcast java/lang/String
      // 07: astore 2
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic dev/krypton/52.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: invokestatic dev/krypton/4b.4 ()Z
      // 1c: istore 5
      // 1e: aload 2
      // 1f: iload 5
      // 21: ifeq 2f
      // 24: ifnull 47
      // 27: goto 2e
      // 2a: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d: athrow
      // 2e: aload 2
      // 2f: iload 5
      // 31: ifeq 4d
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21880 ]
      // 37: lload 3
      // 38: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ifeq 4c
      // 40: goto 47
      // 43: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46: athrow
      // 47: return
      // 48: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b: athrow
      // 4c: aload 2
      // 4d: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 12680 ]
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21881 ]
      // 53: lload 3
      // 54: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: lload 3
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21882 ]
      // 5d: lcmp
      // 5e: ifgt 8d
      // 61: ifeq 97
      // 64: aload 0
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21883 ]
      // 68: lload 3
      // 69: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21884 ]
      // 71: lload 3
      // 72: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: aload 2
      // 78: bipush 1
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21885 ]
      // 7c: lload 3
      // 7d: invokedynamic x (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21886 ]
      // 85: lload 3
      // 86: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: iload 5
      // 8d: ifne bb
      // 90: goto 97
      // 93: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 96: athrow
      // 97: aload 0
      // 98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21887 ]
      // 9b: lload 3
      // 9c: invokedynamic u (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21888 ]
      // a4: lload 3
      // a5: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: aload 2
      // ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21889 ]
      // ae: lload 3
      // af: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/52.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: goto bb
      // b7: invokestatic dev/krypton/52.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ba: athrow
      // bb: return
   }

   static {
      a.b804821ee8d998c32.a.init(52.class, 54);
      b();
      long var0 = b ^ 107778001287142L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "j3ÁÌ)Èºw\u0010\u0019P\u0097\u0007º¡¥B+^ò\n#Aø";
      int var7 = "j3ÁÌ)Èºw\u0010\u0019P\u0097\u0007º¡¥B+^ò\n#Aø".length();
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

      c = var8;
      d = new Integer[3];
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",21890>()) ^ (int)Constants.ci<"c",2428>();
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
                  Cipher.getInstance((String)Constants.cs<"c",12681>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12682>()),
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
            throw new RuntimeException((String)Constants.cs<"c",12683>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2429>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2430>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2431>()) << 8
            | var10[7] & (int)Constants.ci<"c",2432>();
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
            (String)Constants.cs<"c",12684>() + (String)Constants.cs<"c",12685>() + var1 + (String)Constants.cs<"c",12686>() + var2.toString(), var5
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
               case 0 -> 60;
               case 1 -> 59;
               case 2 -> 49;
               case 3 -> 24;
               case 4 -> 37;
               case 5 -> 35;
               case 6 -> 1;
               case 7 -> 16;
               case 8 -> 39;
               case 9 -> 57;
               case 10 -> 54;
               case 11 -> 20;
               case 12 -> 63;
               case 13 -> 6;
               case 14 -> 32;
               case 15 -> 9;
               case 16 -> 61;
               case 17 -> 0;
               case 18 -> 53;
               case 19 -> 40;
               case 20 -> 41;
               case 21 -> 46;
               case 22 -> 23;
               case 23 -> 34;
               case 24 -> 36;
               case 25 -> 33;
               case 26 -> 58;
               case 27 -> 13;
               case 28 -> 27;
               case 29 -> 10;
               case 30 -> 8;
               case 31 -> 2;
               case 32 -> 7;
               case 33 -> 43;
               case 34 -> 62;
               case 35 -> 31;
               case 36 -> 14;
               case 37 -> 4;
               case 38 -> 12;
               case 39 -> 18;
               case 40 -> 55;
               case 41 -> 3;
               case 42 -> 30;
               case 43 -> 17;
               case 44 -> 5;
               case 45 -> 15;
               case 46 -> 19;
               case 47 -> 21;
               case 48 -> 26;
               case 49 -> 38;
               case 50 -> 51;
               case 51 -> 47;
               case 52 -> 28;
               case 53 -> 22;
               case 54 -> 42;
               case 55 -> 29;
               case 56 -> 48;
               case 57 -> 52;
               case 58 -> 56;
               case 59 -> 50;
               case 60 -> 44;
               case 61 -> 45;
               case 62 -> 25;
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
      i[0] = (String)Constants.cs<"c",12687>();
      var10000[1] = (String)Constants.cs<"c",12688>();
      var10000[2] = (String)Constants.cs<"c",12689>();
      var10000[3] = (String)Constants.cs<"c",12690>();
      var10000[4] = boolean.class;
      j[4] = (String)Constants.cs<"c",12691>();
      var10000[5] = void.class;
      j[5] = (String)Constants.cs<"c",12692>();
      var10000[6] = int.class;
      j[6] = (String)Constants.cs<"c",12693>();
      var10000[7] = (String)Constants.cs<"c",12694>();
      var10000[8] = (String)Constants.cs<"c",12695>();
      var10000[9] = (String)Constants.cs<"c",12696>();
      var10000[10] = (String)Constants.cs<"c",12697>();
      var10000[11] = (String)Constants.cs<"c",12698>();
      var10000[12] = (String)Constants.cs<"c",12699>();
      var10000[13] = (String)Constants.cs<"c",12700>();
      var10000[14] = (String)Constants.cs<"c",12701>();
      var10000[15] = (String)Constants.cs<"c",12702>();
      var10000[16] = long.class;
      j[16] = (String)Constants.cs<"c",12703>();
      var10000[17] = (String)Constants.cs<"c",12704>();
      var10000[18] = (String)Constants.cs<"c",12705>();
      var10000[19] = (String)Constants.cs<"c",12706>();
      var10000[20] = (String)Constants.cs<"c",12707>();
      var10000[21] = (String)Constants.cs<"c",12708>();
      var10000[22] = (String)Constants.cs<"c",12709>();
      var10000[23] = (String)Constants.cs<"c",12710>();
      var10000[24] = (String)Constants.cs<"c",12711>();
      var10000[25] = (String)Constants.cs<"c",12712>();
      var10000[26] = (String)Constants.cs<"c",12713>();
      var10000[27] = (String)Constants.cs<"c",12714>();
      var10000[28] = (String)Constants.cs<"c",12715>();
      var10000[29] = (String)Constants.cs<"c",12716>();
      var10000[30] = (String)Constants.cs<"c",12717>();
      var10000[31] = (String)Constants.cs<"c",12718>();
      var10000[32] = (String)Constants.cs<"c",12719>();
      var10000[33] = (String)Constants.cs<"c",12720>();
      var10000[34] = (String)Constants.cs<"c",12721>();
      var10000[35] = (String)Constants.cs<"c",12722>();
      var10000[36] = (String)Constants.cs<"c",12723>();
      var10000[37] = (String)Constants.cs<"c",12724>();
      var10000[38] = (String)Constants.cs<"c",12725>();
      var10000[39] = (String)Constants.cs<"c",12726>();
      var10000[40] = (String)Constants.cs<"c",12727>();
      var10000[41] = (String)Constants.cs<"c",12728>();
      var10000[42] = (String)Constants.cs<"c",12729>();
      var10000[43] = (String)Constants.cs<"c",12730>();
      var10000[44] = (String)Constants.cs<"c",12731>();
      var10000[45] = (String)Constants.cs<"c",12732>();
      var10000[46] = (String)Constants.cs<"c",12733>();
      var10000[47] = (String)Constants.cs<"c",12734>();
      var10000[48] = (String)Constants.cs<"c",12735>();
      var10000[49] = (String)Constants.cs<"c",12736>();
      var10000[50] = (String)Constants.cs<"c",12737>();
      var10000[51] = (String)Constants.cs<"c",12738>();
      var10000[52] = (String)Constants.cs<"c",12739>();
      var10000[53] = (String)Constants.cs<"c",12740>();
      var10000[54] = (String)Constants.cs<"c",12741>();
      var10000[55] = (String)Constants.cs<"c",12742>();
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

            if (var12.getName().equals((String)Constants.cs<"c",12743>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12744>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",21891>(), 0L);
            }
         }
      }
   }

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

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

            if (var23.getName().equals((String)Constants.cs<"c",12745>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21892>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12746>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12747>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12748>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",21893>(), 0L);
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
         if (var8 != 'u' && var8 != 'h' && var8 != 'c' && var8 != 233) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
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
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12749>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12750>()))
            .append((String)Constants.cs<"c",12751>())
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
            (String)Constants.cs<"c",12752>() + (String)Constants.cs<"c",12753>() + var1 + (String)Constants.cs<"c",12754>() + var2.toString(), var5
         );
      }
   }
}
