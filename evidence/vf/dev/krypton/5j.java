package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2791;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2919;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6880;

public class 5J extends 5u {
   private static final 2l 9;
   private 4X 3;
   private 4X 5;
   private final Map 8;
   private Map 6;
   private static final long b = dev.krypton.d.a(8247636344439425655L, -9184054697080259806L, MethodHandles.lookup().lookupClass()).a(40010612818759L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final long i;
   private static final Object[] j = new Object[233];
   private static final String[] k = new String[233];

   public _J/* $VF was: 5J*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",24810>()) & (long)Constants.cl<"c",24811>();
      super(var3);
      this.8 = new ConcurrentHashMap();
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 5*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5J.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24812 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24813 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24814 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24815 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24816 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 023: astore 8
      // 025: aload 0
      // 026: aload 8
      // 028: ifnonnull 04f
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24817 ]
      // 02e: lload 2
      // 02f: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24818 ]
      // 037: lload 2
      // 038: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ifnull 067
      // 040: goto 047
      // 043: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 046: athrow
      // 047: aload 0
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04e: athrow
      // 04f: aload 8
      // 051: ifnonnull 06d
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24819 ]
      // 057: lload 2
      // 058: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ifnonnull 06c
      // 060: goto 067
      // 063: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 066: athrow
      // 067: return
      // 068: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06b: athrow
      // 06c: aload 0
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24820 ]
      // 070: lload 2
      // 071: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24821 ]
      // 079: lload 2
      // 07a: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24822 ]
      // 082: lload 2
      // 083: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: astore 9
      // 08a: aload 9
      // 08c: ifnull 135
      // 08f: aload 1
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24823 ]
      // 093: lload 2
      // 094: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: astore 10
      // 09b: aload 10
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24824 ]
      // 0a0: lload 2
      // 0a1: invokedynamic P (Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 9
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24825 ]
      // 0ab: lload 2
      // 0ac: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: astore 11
      // 0b3: aload 10
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24826 ]
      // 0b8: lload 2
      // 0b9: invokedynamic o (JJ)Lnet/minecraft/class_7833; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 9
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24827 ]
      // 0c3: lload 2
      // 0c4: invokedynamic P (Ljava/lang/Object;JJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24828 ]
      // 0cc: lload 2
      // 0cd: invokedynamic P (Ljava/lang/Object;FJJ)Lorg/joml/Quaternionf; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24829 ]
      // 0d5: lload 2
      // 0d6: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 10
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24830 ]
      // 0e0: lload 2
      // 0e1: invokedynamic o (JJ)Lnet/minecraft/class_7833; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: aload 9
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24831 ]
      // 0eb: lload 2
      // 0ec: invokedynamic P (Ljava/lang/Object;JJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 282 ]
      // 0f3: fadd
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24832 ]
      // 0f7: lload 2
      // 0f8: invokedynamic P (Ljava/lang/Object;FJJ)Lorg/joml/Quaternionf; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24833 ]
      // 100: lload 2
      // 101: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 10
      // 108: aload 11
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24834 ]
      // 10d: lload 2
      // 10e: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: dneg
      // 114: aload 11
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24835 ]
      // 119: lload 2
      // 11a: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: dneg
      // 120: aload 11
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24836 ]
      // 125: lload 2
      // 126: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: dneg
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24837 ]
      // 12f: lload 2
      // 130: invokedynamic P (Ljava/lang/Object;DDDJJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aload 0
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24838 ]
      // 139: lload 2
      // 13a: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24839 ]
      // 142: lload 2
      // 143: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24840 ]
      // 14b: lload 2
      // 14c: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24841 ]
      // 154: lload 2
      // 155: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: istore 10
      // 15c: aload 0
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24842 ]
      // 160: lload 2
      // 161: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24843 ]
      // 169: lload 2
      // 16a: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24844 ]
      // 172: lload 2
      // 173: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24845 ]
      // 17b: lload 2
      // 17c: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: istore 11
      // 183: aload 0
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24846 ]
      // 187: lload 2
      // 188: invokedynamic Ì (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: lload 6
      // 18f: bipush 1
      // 190: anewarray 213
      // 193: dup_x2
      // 194: dup_x2
      // 195: pop
      // 196: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 199: bipush 0
      // 19a: swap
      // 19b: aastore
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24847 ]
      // 19f: lload 2
      // 1a0: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: istore 12
      // 1a7: bipush 0
      // 1a8: istore 13
      // 1aa: iload 13
      // 1ac: iload 12
      // 1ae: if_icmpgt 274
      // 1b1: iload 13
      // 1b3: ineg
      // 1b4: iload 10
      // 1b6: iadd
      // 1b7: istore 14
      // 1b9: iload 14
      // 1bb: iload 13
      // 1bd: iload 10
      // 1bf: iadd
      // 1c0: if_icmpgt 210
      // 1c3: aload 0
      // 1c4: iload 14
      // 1c6: iload 11
      // 1c8: aload 8
      // 1ca: ifnonnull 236
      // 1cd: iload 13
      // 1cf: iadd
      // 1d0: iload 12
      // 1d2: goto 1d9
      // 1d5: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d8: athrow
      // 1d9: isub
      // 1da: aload 1
      // 1db: lload 4
      // 1dd: bipush 4
      // 1de: anewarray 213
      // 1e1: dup_x2
      // 1e2: dup_x2
      // 1e3: pop
      // 1e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e7: bipush 3
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: bipush 2
      // 1ed: swap
      // 1ee: aastore
      // 1ef: dup_x1
      // 1f0: swap
      // 1f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f4: bipush 1
      // 1f5: swap
      // 1f6: aastore
      // 1f7: dup_x1
      // 1f8: swap
      // 1f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fc: bipush 0
      // 1fd: swap
      // 1fe: aastore
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24848 ]
      // 202: lload 2
      // 203: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: aload 8
      // 20a: iinc 14 1
      // 20d: ifnull 1b9
      // 210: iload 13
      // 212: ineg
      // 213: bipush 1
      // 214: iadd
      // 215: iload 10
      // 217: iadd
      // 218: istore 14
      // 21a: iload 14
      // 21c: iload 13
      // 21e: iload 10
      // 220: iadd
      // 221: if_icmpge 26c
      // 224: aload 0
      // 225: iload 14
      // 227: iload 11
      // 229: iload 13
      // 22b: aload 8
      // 22d: ifnonnull 1d9
      // 230: isub
      // 231: iload 12
      // 233: iadd
      // 234: bipush 1
      // 235: iadd
      // 236: aload 1
      // 237: lload 4
      // 239: bipush 4
      // 23a: anewarray 213
      // 23d: dup_x2
      // 23e: dup_x2
      // 23f: pop
      // 240: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 243: bipush 3
      // 244: swap
      // 245: aastore
      // 246: dup_x1
      // 247: swap
      // 248: bipush 2
      // 249: swap
      // 24a: aastore
      // 24b: dup_x1
      // 24c: swap
      // 24d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 250: bipush 1
      // 251: swap
      // 252: aastore
      // 253: dup_x1
      // 254: swap
      // 255: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 258: bipush 0
      // 259: swap
      // 25a: aastore
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24849 ]
      // 25e: lload 2
      // 25f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: aload 8
      // 266: iinc 14 1
      // 269: ifnull 21a
      // 26c: iinc 13 1
      // 26f: aload 8
      // 271: ifnull 1aa
      // 274: aload 1
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24850 ]
      // 278: lload 2
      // 279: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: astore 13
      // 280: aload 13
      // 282: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24851 ]
      // 285: lload 2
      // 286: invokedynamic P (Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: return
   }

   private void _Z/* $VF was: 3Z*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast dev/krypton/71
      // 011: astore 2
      // 012: dup
      // 013: bipush 3
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 5
      // 01d: pop
      // 01e: getstatic dev/krypton/5J.b J
      // 021: lload 5
      // 023: lxor
      // 024: lstore 5
      // 026: lload 5
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24852 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24853 ]
      // 030: land
      // 031: lstore 7
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24854 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24855 ]
      // 03b: land
      // 03c: lstore 9
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24856 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24857 ]
      // 046: land
      // 047: lstore 11
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24858 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24859 ]
      // 051: land
      // 052: lstore 13
      // 054: pop2
      // 055: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 058: astore 15
      // 05a: iload 3
      // 05b: aload 1
      // 05c: bipush 1
      // 05d: aaload
      // 05e: checkcast java/lang/Integer
      // 061: invokevirtual java/lang/Integer.intValue ()I
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24860 ]
      // 067: lload 5
      // 069: invokedynamic ü (IIJJ)J bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: lstore 16
      // 070: aload 0
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24861 ]
      // 074: lload 5
      // 076: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: aload 15
      // 07d: ifnonnull 0cb
      // 080: lload 16
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24862 ]
      // 085: lload 5
      // 087: invokedynamic ü (JJJ)Ljava/lang/Long; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24863 ]
      // 08f: lload 5
      // 091: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ifeq 32b
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24864 ]
      // 0a4: lload 5
      // 0a6: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: lload 16
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24865 ]
      // 0b0: lload 5
      // 0b2: invokedynamic ü (JJJ)Ljava/lang/Long; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24866 ]
      // 0ba: lload 5
      // 0bc: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: checkcast java/util/Map
      // 0c4: goto 0cb
      // 0c7: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ca: athrow
      // 0cb: astore 18
      // 0cd: aload 18
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24867 ]
      // 0d2: lload 5
      // 0d4: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24868 ]
      // 0dc: lload 5
      // 0de: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: astore 19
      // 0e5: aload 19
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24869 ]
      // 0ea: lload 5
      // 0ec: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifeq 32b
      // 0f4: aload 19
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24870 ]
      // 0f9: lload 5
      // 0fb: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: checkcast java/util/Map$Entry
      // 103: astore 20
      // 105: aload 20
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24871 ]
      // 10a: lload 5
      // 10c: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: checkcast dev/krypton/0K
      // 114: aload 15
      // 116: ifnonnull 175
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24872 ]
      // 11c: lload 5
      // 11e: invokedynamic Ì (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: lload 7
      // 125: bipush 1
      // 126: anewarray 213
      // 129: dup_x2
      // 12a: dup_x2
      // 12b: pop
      // 12c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12f: bipush 0
      // 130: swap
      // 131: aastore
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24873 ]
      // 135: lload 5
      // 137: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24874 ]
      // 13f: lload 5
      // 141: invokedynamic o (JJ)Ldev/krypton/2l; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: lload 7
      // 148: bipush 1
      // 149: anewarray 213
      // 14c: dup_x2
      // 14d: dup_x2
      // 14e: pop
      // 14f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 152: bipush 0
      // 153: swap
      // 154: aastore
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24875 ]
      // 158: lload 5
      // 15a: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: if_icmpeq 169
      // 162: goto 0e5
      // 165: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: aload 20
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24876 ]
      // 16e: lload 5
      // 170: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: checkcast java/util/Set
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24877 ]
      // 17b: lload 5
      // 17d: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: astore 21
      // 184: aload 21
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24878 ]
      // 189: lload 5
      // 18b: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ifeq 31d
      // 193: aload 21
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24879 ]
      // 198: lload 5
      // 19a: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 15
      // 1a1: ifnonnull 111
      // 1a4: checkcast net/minecraft/class_243
      // 1a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24880 ]
      // 1aa: lload 5
      // 1ac: lcmp
      // 1ad: ifle 175
      // 1b0: astore 22
      // 1b2: aload 15
      // 1b4: aload 2
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24881 ]
      // 1b8: lload 5
      // 1ba: invokedynamic Ì (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: aload 22
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24882 ]
      // 1c4: lload 5
      // 1c6: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: aload 22
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24883 ]
      // 1d0: lload 5
      // 1d2: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: aload 22
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24884 ]
      // 1dc: lload 5
      // 1de: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: aload 22
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24885 ]
      // 1e8: lload 5
      // 1ea: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1928 ]
      // 1f2: dadd
      // 1f3: aload 22
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24886 ]
      // 1f8: lload 5
      // 1fa: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1929 ]
      // 202: dadd
      // 203: aload 22
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24887 ]
      // 208: lload 5
      // 20a: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1930 ]
      // 212: dadd
      // 213: aload 0
      // 214: aload 0
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24888 ]
      // 218: lload 5
      // 21a: invokedynamic Ì (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: lload 11
      // 221: bipush 1
      // 222: anewarray 213
      // 225: dup_x2
      // 226: dup_x2
      // 227: pop
      // 228: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22b: bipush 0
      // 22c: swap
      // 22d: aastore
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24889 ]
      // 231: lload 5
      // 233: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: lload 13
      // 23a: dup2_x1
      // 23b: pop2
      // 23c: bipush 2
      // 23d: anewarray 213
      // 240: dup_x1
      // 241: swap
      // 242: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 245: bipush 1
      // 246: swap
      // 247: aastore
      // 248: dup_x2
      // 249: dup_x2
      // 24a: pop
      // 24b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24e: bipush 0
      // 24f: swap
      // 250: aastore
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24890 ]
      // 254: lload 5
      // 256: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: aload 0
      // 25c: aload 0
      // 25d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24891 ]
      // 260: lload 5
      // 262: invokedynamic Ì (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: lload 11
      // 269: bipush 1
      // 26a: anewarray 213
      // 26d: dup_x2
      // 26e: dup_x2
      // 26f: pop
      // 270: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 273: bipush 0
      // 274: swap
      // 275: aastore
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24892 ]
      // 279: lload 5
      // 27b: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: lload 13
      // 282: dup2_x1
      // 283: pop2
      // 284: bipush 2
      // 285: anewarray 213
      // 288: dup_x1
      // 289: swap
      // 28a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28d: bipush 1
      // 28e: swap
      // 28f: aastore
      // 290: dup_x2
      // 291: dup_x2
      // 292: pop
      // 293: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 296: bipush 0
      // 297: swap
      // 298: aastore
      // 299: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24893 ]
      // 29c: lload 5
      // 29e: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24894 ]
      // 2a6: lload 5
      // 2a8: invokedynamic o (JJ)Ldev/krypton/1H; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: bipush 0
      // 2ae: lload 9
      // 2b0: bipush 11
      // 2b2: anewarray 213
      // 2b5: dup_x2
      // 2b6: dup_x2
      // 2b7: pop
      // 2b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2bb: bipush 10
      // 2bd: swap
      // 2be: aastore
      // 2bf: dup_x1
      // 2c0: swap
      // 2c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2c4: bipush 9
      // 2c6: swap
      // 2c7: aastore
      // 2c8: dup_x1
      // 2c9: swap
      // 2ca: bipush 8
      // 2cc: swap
      // 2cd: aastore
      // 2ce: dup_x1
      // 2cf: swap
      // 2d0: bipush 7
      // 2d2: swap
      // 2d3: aastore
      // 2d4: dup_x1
      // 2d5: swap
      // 2d6: bipush 6
      // 2d8: swap
      // 2d9: aastore
      // 2da: dup_x2
      // 2db: dup_x2
      // 2dc: pop
      // 2dd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e0: bipush 5
      // 2e1: swap
      // 2e2: aastore
      // 2e3: dup_x2
      // 2e4: dup_x2
      // 2e5: pop
      // 2e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e9: bipush 4
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x2
      // 2ed: dup_x2
      // 2ee: pop
      // 2ef: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2f2: bipush 3
      // 2f3: swap
      // 2f4: aastore
      // 2f5: dup_x2
      // 2f6: dup_x2
      // 2f7: pop
      // 2f8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2fb: bipush 2
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x2
      // 2ff: dup_x2
      // 300: pop
      // 301: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 304: bipush 1
      // 305: swap
      // 306: aastore
      // 307: dup_x2
      // 308: dup_x2
      // 309: pop
      // 30a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30d: bipush 0
      // 30e: swap
      // 30f: aastore
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24895 ]
      // 313: lload 5
      // 315: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ifnull 184
      // 31d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24896 ]
      // 320: lload 5
      // 322: lcmp
      // 323: iflt 184
      // 326: aload 15
      // 328: ifnull 0e5
      // 32b: return
   }

   private void _0/* $VF was: 80*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5J.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24897 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24898 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24899 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24900 ]
      // 26: land
      // 27: lstore 6
      // 29: pop2
      // 2a: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 2d: astore 8
      // 2f: aload 0
      // 30: aload 8
      // 32: ifnonnull 8e
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24901 ]
      // 38: lload 2
      // 39: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24902 ]
      // 41: lload 2
      // 42: invokedynamic P (Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 0
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24903 ]
      // 4b: lload 2
      // 4c: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24904 ]
      // 54: lload 2
      // 55: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifnull a6
      // 5d: goto 64
      // 60: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 63: athrow
      // 64: aload 0
      // 65: lload 6
      // 67: bipush 1
      // 68: anewarray 213
      // 6b: dup_x2
      // 6c: dup_x2
      // 6d: pop
      // 6e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 71: bipush 0
      // 72: swap
      // 73: aastore
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24905 ]
      // 77: lload 2
      // 78: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24906 ]
      // 80: lload 2
      // 81: invokedynamic V (Ljava/lang/Object;Ljava/util/Map;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: aload 0
      // 87: goto 8e
      // 8a: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8d: athrow
      // 8e: lload 4
      // 90: bipush 1
      // 91: anewarray 213
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 0
      // 9b: swap
      // 9c: aastore
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24907 ]
      // a0: lload 2
      // a1: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: return
   }

   private 2l _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",24908>()) & (long)Constants.cl<"c",24909>();
      return new 2l(
         a<"g">((int)Constants.ci<"c",2777>(), (long)Constants.cl<"c",24910>() ^ var2),
         a<"g">((int)Constants.ci<"c",2778>(), (long)Constants.cl<"c",24911>() ^ var2),
         a<"g">((int)Constants.ci<"c",2779>(), (long)Constants.cl<"c",24912>() ^ var2),
         (Integer)var1[1],
         var5
      );
   }

   @3T
   public void _/* $VF was: 2*/(1E param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5J.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24913 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24914 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24915 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24916 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24917 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 23: astore 8
      // 25: aload 0
      // 26: aload 8
      // 28: ifnonnull 91
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24918 ]
      // 2e: lload 2
      // 2f: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ifnonnull 90
      // 37: goto 3e
      // 3a: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d: athrow
      // 3e: aload 0
      // 3f: aload 8
      // 41: ifnonnull 91
      // 44: goto 4b
      // 47: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a: athrow
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24919 ]
      // 4e: lload 2
      // 4f: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24920 ]
      // 57: lload 2
      // 58: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ifnull 90
      // 60: goto 67
      // 63: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 66: athrow
      // 67: aload 0
      // 68: lload 6
      // 6a: bipush 1
      // 6b: anewarray 213
      // 6e: dup_x2
      // 6f: dup_x2
      // 70: pop
      // 71: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 74: bipush 0
      // 75: swap
      // 76: aastore
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24921 ]
      // 7a: lload 2
      // 7b: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24922 ]
      // 83: lload 2
      // 84: invokedynamic V (Ljava/lang/Object;Ljava/util/Map;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 90
      // 8c: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f: athrow
      // 90: aload 0
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24923 ]
      // 94: lload 2
      // 95: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24924 ]
      // 9d: lload 2
      // 9e: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: aload 1
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24925 ]
      // a7: lload 2
      // a8: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2672; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24926 ]
      // b0: lload 2
      // b1: invokedynamic P (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: aload 1
      // b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24927 ]
      // ba: lload 2
      // bb: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2672; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24928 ]
      // c3: lload 2
      // c4: invokedynamic P (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24929 ]
      // cc: lload 2
      // cd: invokedynamic P (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: astore 9
      // d4: aload 0
      // d5: lload 4
      // d7: aload 9
      // d9: bipush 2
      // da: anewarray 213
      // dd: dup_x1
      // de: swap
      // df: bipush 1
      // e0: swap
      // e1: aastore
      // e2: dup_x2
      // e3: dup_x2
      // e4: pop
      // e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e8: bipush 0
      // e9: swap
      // ea: aastore
      // eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24930 ]
      // ee: lload 2
      // ef: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f4: return
   }

   @3T
   public void _/* $VF was: 7*/(2K param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5J.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24931 ]
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 0b: astore 4
      // 0d: aload 1
      // 0e: aload 4
      // 10: ifnonnull 47
      // 13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24932 ]
      // 16: lload 2
      // 17: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24933 ]
      // 1f: lload 2
      // 20: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24934 ]
      // 28: lload 2
      // 29: invokedynamic o (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24935 ]
      // 31: lload 2
      // 32: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ifne 46
      // 3a: goto 41
      // 3d: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40: athrow
      // 41: return
      // 42: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45: athrow
      // 46: aload 1
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24936 ]
      // 4a: lload 2
      // 4b: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24937 ]
      // 53: lload 2
      // 54: invokedynamic ü (Ljava/lang/Object;JJ)J bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: lstore 5
      // 5b: aload 0
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24938 ]
      // 5f: lload 2
      // 60: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: lload 5
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24939 ]
      // 6a: lload 2
      // 6b: invokedynamic ü (JJJ)Ljava/lang/Long; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24940 ]
      // 73: lload 2
      // 74: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ifeq f7
      // 7c: aload 1
      // 7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24941 ]
      // 80: lload 2
      // 81: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24942 ]
      // 89: lload 2
      // 8a: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: astore 7
      // 91: aload 0
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24943 ]
      // 95: lload 2
      // 96: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: lload 5
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24944 ]
      // a0: lload 2
      // a1: invokedynamic ü (JJJ)Ljava/lang/Long; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24945 ]
      // a9: lload 2
      // aa: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: checkcast java/util/Map
      // b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24946 ]
      // b5: lload 2
      // b6: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24947 ]
      // be: lload 2
      // bf: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: astore 8
      // c6: aload 8
      // c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24948 ]
      // cb: lload 2
      // cc: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: ifeq f7
      // d4: aload 8
      // d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24949 ]
      // d9: lload 2
      // da: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df: checkcast java/util/Set
      // e2: astore 9
      // e4: aload 4
      // e6: aload 9
      // e8: aload 7
      // ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24950 ]
      // ed: lload 2
      // ee: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: pop
      // f4: ifnull c6
      // f7: return
   }

   private void _2/* $VF was: 82*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",24951>()) & (long)Constants.cl<"c",24952>();
      long var6 = (var2 ^ (long)Constants.cl<"c",24953>()) & (long)Constants.cl<"c",24954>();
      String[] var8 = 0U.0();

      try {
         if (c<"Ì">(c<"Ì">(this, (long)Constants.cl<"c",24955>(), var2), (long)Constants.cl<"c",24956>(), var2) == null) {
            return;
         }
      } catch (2Q var11) {
         throw a(var11);
      }

      Iterator var9 = c<"P">(c<"ü">(new Object[]{var4}, (long)Constants.cl<"c",24957>(), var2), (long)Constants.cl<"c",24958>(), var2);

      while (c<"P">(var9, (long)Constants.cl<"c",24959>(), var2)) {
         class_2818 var10 = (class_2818)c<"P">(var9, (long)Constants.cl<"c",24960>(), var2);
         c<"P">(this, new Object[]{var6, var10}, (long)Constants.cl<"c",24961>(), var2);
         if (var8 != null) {
            break;
         }
      }
   }

   private void _e/* $VF was: 0e*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_2791
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/5J.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24962 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24963 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24964 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24965 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24966 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24967 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24968 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24969 ]
      // 044: land
      // 045: lstore 11
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24970 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24971 ]
      // 04f: land
      // 050: dup2
      // 051: bipush 32
      // 053: lushr
      // 054: l2i
      // 055: istore 13
      // 057: dup2
      // 058: bipush 32
      // 05a: lshl
      // 05b: bipush 48
      // 05d: lushr
      // 05e: l2i
      // 05f: istore 14
      // 061: dup2
      // 062: bipush 48
      // 064: lshl
      // 065: bipush 48
      // 067: lushr
      // 068: l2i
      // 069: istore 15
      // 06b: pop2
      // 06c: pop2
      // 06d: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 070: astore 16
      // 072: aload 0
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24972 ]
      // 076: lload 2
      // 077: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ifnonnull 084
      // 07f: return
      // 080: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: aload 4
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24973 ]
      // 089: lload 2
      // 08a: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: astore 17
      // 091: aload 17
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24974 ]
      // 096: lload 2
      // 097: invokedynamic P (Ljava/lang/Object;JJ)J bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: lstore 18
      // 09e: aload 0
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24975 ]
      // 0a2: lload 2
      // 0a3: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24976 ]
      // 0ab: lload 2
      // 0ac: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: astore 20
      // 0b3: aload 0
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24977 ]
      // 0b7: lload 2
      // 0b8: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: lload 18
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24978 ]
      // 0c2: lload 2
      // 0c3: invokedynamic ü (JJJ)Ljava/lang/Long; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24979 ]
      // 0cb: lload 2
      // 0cc: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifne 0e0
      // 0d4: aload 20
      // 0d6: ifnonnull 0e5
      // 0d9: goto 0e0
      // 0dc: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0df: athrow
      // 0e0: return
      // 0e1: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e4: athrow
      // 0e5: new java/util/HashSet
      // 0e8: dup
      // 0e9: invokespecial java/util/HashSet.<init> ()V
      // 0ec: astore 21
      // 0ee: aload 17
      // 0f0: bipush 1
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24980 ]
      // 0f4: lload 2
      // 0f5: invokedynamic ü (Ljava/lang/Object;IJJ)Ljava/util/stream/Stream; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: lload 11
      // 0fc: aload 20
      // 0fe: aload 21
      // 100: invokedynamic accept (JLnet/minecraft/class_638;Ljava/util/Set;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/krypton/5J.8 (JLnet/minecraft/class_638;Ljava/util/Set;Lnet/minecraft/class_1923;)V, (Lnet/minecraft/class_1923;)V ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24981 ]
      // 108: lload 2
      // 109: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 21
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24982 ]
      // 113: lload 2
      // 114: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 0
      // 11a: lload 7
      // 11c: invokedynamic apply (Ldev/krypton/5J;J)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/5J.8 (JLnet/minecraft/class_5321;)Ljava/util/stream/Stream;, (Lnet/minecraft/class_5321;)Ljava/util/stream/Stream; ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24983 ]
      // 124: lload 2
      // 125: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24984 ]
      // 12d: lload 2
      // 12e: invokedynamic ü (JJ)Ljava/util/stream/Collector; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24985 ]
      // 136: lload 2
      // 137: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: checkcast java/util/Set
      // 13f: astore 22
      // 141: aload 17
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24986 ]
      // 146: lload 2
      // 147: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: bipush 4
      // 14d: ishl
      // 14e: istore 23
      // 150: aload 17
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24987 ]
      // 155: lload 2
      // 156: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: bipush 4
      // 15c: ishl
      // 15d: istore 24
      // 15f: new net/minecraft/class_2919
      // 162: dup
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24988 ]
      // 166: lload 2
      // 167: invokedynamic o (JJ)Lnet/minecraft/class_2919$class_6675; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: lconst_0
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24989 ]
      // 170: lload 2
      // 171: invokedynamic P (Ljava/lang/Object;JJJ)Lnet/minecraft/class_5819; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: invokespecial net/minecraft/class_2919.<init> (Lnet/minecraft/class_5819;)V
      // 179: astore 25
      // 17b: aload 25
      // 17d: getstatic dev/krypton/5J.i J
      // 180: iload 23
      // 182: iload 24
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24990 ]
      // 187: lload 2
      // 188: invokedynamic P (Ljava/lang/Object;JIIJJ)J bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: lstore 26
      // 18f: new java/util/HashMap
      // 192: dup
      // 193: invokespecial java/util/HashMap.<init> ()V
      // 196: astore 28
      // 198: aload 22
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24991 ]
      // 19d: lload 2
      // 19e: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: astore 29
      // 1a5: aload 29
      // 1a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24992 ]
      // 1aa: lload 2
      // 1ab: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ifeq 495
      // 1b3: aload 29
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24993 ]
      // 1b8: lload 2
      // 1b9: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: checkcast dev/krypton/0K
      // 1c1: astore 30
      // 1c3: new java/util/HashSet
      // 1c6: dup
      // 1c7: invokespecial java/util/HashSet.<init> ()V
      // 1ca: astore 31
      // 1cc: aload 25
      // 1ce: lload 26
      // 1d0: aload 30
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24994 ]
      // 1d5: lload 2
      // 1d6: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 30
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24995 ]
      // 1e0: lload 2
      // 1e1: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24996 ]
      // 1e9: lload 2
      // 1ea: invokedynamic P (Ljava/lang/Object;JIIJJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: aload 30
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24997 ]
      // 1f4: lload 2
      // 1f5: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_6017; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: aload 16
      // 1fc: ifnonnull 4bd
      // 1ff: aload 25
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24998 ]
      // 204: lload 2
      // 205: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: istore 32
      // 20c: bipush 0
      // 20d: istore 33
      // 20f: iload 33
      // 211: iload 32
      // 213: if_icmpge 457
      // 216: aload 30
      // 218: aload 16
      // 21a: ifnonnull 4bd
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24999 ]
      // 220: lload 2
      // 221: invokedynamic Ì (Ljava/lang/Object;JJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 283 ]
      // 229: fcmpl
      // 22a: aload 16
      // 22c: ifnonnull 293
      // 22f: goto 236
      // 232: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 235: athrow
      // 236: ifeq 278
      // 239: goto 240
      // 23c: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23f: athrow
      // 240: aload 25
      // 242: aload 16
      // 244: ifnonnull 27a
      // 247: goto 24e
      // 24a: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24d: athrow
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25000 ]
      // 251: lload 2
      // 252: invokedynamic P (Ljava/lang/Object;JJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 284 ]
      // 25a: aload 30
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25001 ]
      // 25f: lload 2
      // 260: invokedynamic Ì (Ljava/lang/Object;JJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: fdiv
      // 266: fcmpl
      // 267: iflt 278
      // 26a: goto 271
      // 26d: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 270: athrow
      // 271: goto 44f
      // 274: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 277: athrow
      // 278: aload 25
      // 27a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2780 ]
      // 27d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25002 ]
      // 280: lload 2
      // 281: lxor
      // 282: invokedynamic g (IJ)I bsm=dev/krypton/5J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25003 ]
      // 28a: lload 2
      // 28b: invokedynamic P (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: iload 23
      // 292: iadd
      // 293: istore 34
      // 295: aload 25
      // 297: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2781 ]
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25004 ]
      // 29d: lload 2
      // 29e: lxor
      // 29f: invokedynamic g (IJ)I bsm=dev/krypton/5J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25005 ]
      // 2a7: lload 2
      // 2a8: invokedynamic P (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: iload 24
      // 2af: iadd
      // 2b0: istore 35
      // 2b2: aload 30
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25006 ]
      // 2b7: lload 2
      // 2b8: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_6122; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: aload 25
      // 2bf: aload 30
      // 2c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25007 ]
      // 2c4: lload 2
      // 2c5: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_5868; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25008 ]
      // 2cd: lload 2
      // 2ce: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: istore 36
      // 2d5: new net/minecraft/class_2338
      // 2d8: dup
      // 2d9: iload 34
      // 2db: iload 36
      // 2dd: iload 35
      // 2df: invokespecial net/minecraft/class_2338.<init> (III)V
      // 2e2: astore 37
      // 2e4: aload 4
      // 2e6: iload 34
      // 2e8: iload 36
      // 2ea: iload 35
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25009 ]
      // 2ef: lload 2
      // 2f0: invokedynamic P (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_6880; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25010 ]
      // 2f8: lload 2
      // 2f9: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25011 ]
      // 301: lload 2
      // 302: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: checkcast net/minecraft/class_5321
      // 30a: astore 38
      // 30c: aload 0
      // 30d: lload 5
      // 30f: aload 38
      // 311: bipush 2
      // 312: anewarray 213
      // 315: dup_x1
      // 316: swap
      // 317: bipush 1
      // 318: swap
      // 319: aastore
      // 31a: dup_x2
      // 31b: dup_x2
      // 31c: pop
      // 31d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 320: bipush 0
      // 321: swap
      // 322: aastore
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25012 ]
      // 326: lload 2
      // 327: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: aload 30
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25013 ]
      // 331: lload 2
      // 332: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25014 ]
      // 33a: lload 2
      // 33b: lcmp
      // 33c: iflt 361
      // 33f: aload 16
      // 341: ifnonnull 361
      // 344: ifne 356
      // 347: goto 34e
      // 34a: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34d: athrow
      // 34e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25015 ]
      // 351: lload 2
      // 352: lcmp
      // 353: ifge 44f
      // 356: aload 30
      // 358: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25016 ]
      // 35b: lload 2
      // 35c: invokedynamic Ì (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: aload 16
      // 363: ifnonnull 44e
      // 366: ifeq 3e7
      // 369: goto 370
      // 36c: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36f: athrow
      // 370: aload 31
      // 372: aload 0
      // 373: aload 20
      // 375: iload 13
      // 377: iload 14
      // 379: i2c
      // 37a: aload 25
      // 37c: aload 37
      // 37e: aload 30
      // 380: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25017 ]
      // 383: lload 2
      // 384: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: iload 15
      // 38b: bipush 7
      // 38d: anewarray 213
      // 390: dup_x1
      // 391: swap
      // 392: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 395: bipush 6
      // 397: swap
      // 398: aastore
      // 399: dup_x1
      // 39a: swap
      // 39b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39e: bipush 5
      // 39f: swap
      // 3a0: aastore
      // 3a1: dup_x1
      // 3a2: swap
      // 3a3: bipush 4
      // 3a4: swap
      // 3a5: aastore
      // 3a6: dup_x1
      // 3a7: swap
      // 3a8: bipush 3
      // 3a9: swap
      // 3aa: aastore
      // 3ab: dup_x1
      // 3ac: swap
      // 3ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3b0: bipush 2
      // 3b1: swap
      // 3b2: aastore
      // 3b3: dup_x1
      // 3b4: swap
      // 3b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3b8: bipush 1
      // 3b9: swap
      // 3ba: aastore
      // 3bb: dup_x1
      // 3bc: swap
      // 3bd: bipush 0
      // 3be: swap
      // 3bf: aastore
      // 3c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25018 ]
      // 3c3: lload 2
      // 3c4: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25019 ]
      // 3cc: lload 2
      // 3cd: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: pop
      // 3d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25020 ]
      // 3d6: lload 2
      // 3d7: lcmp
      // 3d8: iflt 452
      // 3db: aload 16
      // 3dd: ifnull 44f
      // 3e0: goto 3e7
      // 3e3: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e6: athrow
      // 3e7: aload 31
      // 3e9: aload 0
      // 3ea: lload 9
      // 3ec: aload 20
      // 3ee: aload 25
      // 3f0: aload 37
      // 3f2: aload 30
      // 3f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25021 ]
      // 3f7: lload 2
      // 3f8: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: aload 30
      // 3ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25022 ]
      // 402: lload 2
      // 403: invokedynamic Ì (Ljava/lang/Object;JJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: bipush 6
      // 40a: anewarray 213
      // 40d: dup_x1
      // 40e: swap
      // 40f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 412: bipush 5
      // 413: swap
      // 414: aastore
      // 415: dup_x1
      // 416: swap
      // 417: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 41a: bipush 4
      // 41b: swap
      // 41c: aastore
      // 41d: dup_x1
      // 41e: swap
      // 41f: bipush 3
      // 420: swap
      // 421: aastore
      // 422: dup_x1
      // 423: swap
      // 424: bipush 2
      // 425: swap
      // 426: aastore
      // 427: dup_x1
      // 428: swap
      // 429: bipush 1
      // 42a: swap
      // 42b: aastore
      // 42c: dup_x2
      // 42d: dup_x2
      // 42e: pop
      // 42f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 432: bipush 0
      // 433: swap
      // 434: aastore
      // 435: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25023 ]
      // 438: lload 2
      // 439: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25024 ]
      // 441: lload 2
      // 442: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: goto 44e
      // 44a: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44d: athrow
      // 44e: pop
      // 44f: iinc 33 1
      // 452: aload 16
      // 454: ifnull 20f
      // 457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25025 ]
      // 45a: lload 2
      // 45b: lcmp
      // 45c: iflt 4be
      // 45f: aload 31
      // 461: aload 16
      // 463: ifnonnull 48f
      // 466: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25026 ]
      // 469: lload 2
      // 46a: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46f: ifne 490
      // 472: goto 479
      // 475: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 478: athrow
      // 479: aload 28
      // 47b: aload 30
      // 47d: aload 31
      // 47f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25027 ]
      // 482: lload 2
      // 483: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: goto 48f
      // 48b: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48e: athrow
      // 48f: pop
      // 490: aload 16
      // 492: ifnull 1a5
      // 495: aload 0
      // 496: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25028 ]
      // 499: lload 2
      // 49a: lcmp
      // 49b: iflt 1be
      // 49e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25029 ]
      // 4a1: lload 2
      // 4a2: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a7: lload 18
      // 4a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25030 ]
      // 4ac: lload 2
      // 4ad: invokedynamic ü (JJJ)Ljava/lang/Long; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: aload 28
      // 4b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25031 ]
      // 4b7: lload 2
      // 4b8: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: pop
      // 4be: return
   }

   private List _/* $VF was: 0*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast net/minecraft/class_5321
      // 07: astore 4
      // 09: dup
      // 0a: bipush 0
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic dev/krypton/5J.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25032 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25033 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 2a: astore 7
      // 2c: aload 0
      // 2d: aload 7
      // 2f: ifnonnull 6f
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25034 ]
      // 35: lload 2
      // 36: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ifnonnull 6e
      // 3e: goto 45
      // 41: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44: athrow
      // 45: aload 0
      // 46: lload 5
      // 48: bipush 1
      // 49: anewarray 213
      // 4c: dup_x2
      // 4d: dup_x2
      // 4e: pop
      // 4f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 52: bipush 0
      // 53: swap
      // 54: aastore
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25035 ]
      // 58: lload 2
      // 59: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25036 ]
      // 61: lload 2
      // 62: invokedynamic V (Ljava/lang/Object;Ljava/util/Map;JJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: goto 6e
      // 6a: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d: athrow
      // 6e: aload 0
      // 6f: aload 7
      // 71: ifnonnull e5
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25037 ]
      // 77: lload 2
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25038 ]
      // 7b: lcmp
      // 7c: ifgt bb
      // 7f: lload 2
      // 80: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: aload 4
      // 87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25039 ]
      // 8a: lload 2
      // 8b: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: ifeq b7
      // 93: goto 9a
      // 96: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 99: athrow
      // 9a: aload 0
      // 9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25040 ]
      // 9e: lload 2
      // 9f: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: aload 4
      // a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25041 ]
      // a9: lload 2
      // aa: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: checkcast java/util/List
      // b2: areturn
      // b3: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b6: athrow
      // b7: aload 0
      // b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25042 ]
      // bb: lload 2
      // bc: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25043 ]
      // c4: lload 2
      // c5: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25044 ]
      // cd: lload 2
      // ce: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25045 ]
      // d6: lload 2
      // d7: invokedynamic P (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25046 ]
      // df: lload 2
      // e0: invokedynamic P (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: checkcast java/util/List
      // e8: areturn
   }

   private ArrayList _/* $VF was: 7*/(Object[] var1) {
      class_638 var2 = (class_638)var1[1];
      float var8 = (Float)var1[5];
      class_2338 var5 = (class_2338)var1[3];
      long var3 = (Long)var1[0];
      class_2919 var6 = (class_2919)var1[2];
      int var7 = (Integer)var1[4];
      var3 = b ^ var3;
      long var9 = (var3 ^ (long)Constants.cl<"c",25047>()) & (long)Constants.cl<"c",25048>();
      float var12 = c<"P">(var6, (long)Constants.cl<"c",25049>(), var3) * (float)Constants.cf<"c",285>();
      float var13 = var7 / (float)Constants.cf<"c",286>();
      int var14 = c<"ü">(
         (var7 / (float)Constants.cf<"c",287>() * (float)Constants.cf<"c",288>() + (float)Constants.cf<"c",289>()) / (float)Constants.cf<"c",290>(),
         (long)Constants.cl<"c",25050>(),
         var3
      );
      String[] var10000 = 0U.0();
      double var15 = c<"P">(var5, (long)Constants.cl<"c",25051>(), var3) + c<"ü">(var12, (long)Constants.cl<"c",25052>(), var3) * var13;
      double var17 = c<"P">(var5, (long)Constants.cl<"c",25053>(), var3) - c<"ü">(var12, (long)Constants.cl<"c",25054>(), var3) * var13;
      String[] var11 = var10000;
      double var19 = c<"P">(var5, (long)Constants.cl<"c",25055>(), var3) + c<"ü">(var12, (long)Constants.cl<"c",25056>(), var3) * var13;
      double var21 = c<"P">(var5, (long)Constants.cl<"c",25057>(), var3) - c<"ü">(var12, (long)Constants.cl<"c",25058>(), var3) * var13;
      double var23 = c<"P">(var5, (long)Constants.cl<"c",25059>(), var3) + c<"P">(var6, 3, (long)Constants.cl<"c",25060>(), var3) - 2;
      double var25 = c<"P">(var5, (long)Constants.cl<"c",25061>(), var3) + c<"P">(var6, 3, (long)Constants.cl<"c",25062>(), var3) - 2;
      int var27 = c<"P">(var5, (long)Constants.cl<"c",25063>(), var3) - c<"ü">(var13, (long)Constants.cl<"c",25064>(), var3) - var14;
      int var28 = c<"P">(var5, (long)Constants.cl<"c",25065>(), var3) - 2 - var14;
      int var29 = c<"P">(var5, (long)Constants.cl<"c",25066>(), var3) - c<"ü">(var13, (long)Constants.cl<"c",25067>(), var3) - var14;
      int var30 = 2 * (c<"ü">(var13, (long)Constants.cl<"c",25068>(), var3) + var14);
      int var31 = 2 * (2 + var14);
      int var32 = var27;

      do {
         int var36 = var32;

         label43:
         while (true) {
            if (var36 > var27 + var30) {
               return new ArrayList();
            }

            var36 = var29;

            while (true) {
               int var33 = var36;

               while (true) {
                  if (var33 > var29 + var30) {
                     break label43;
                  }

                  var36 = var28;
                  if (var11 != null) {
                     continue label43;
                  }

                  try {
                     if ((long)Constants.cl<"c",25069>() <= var3) {
                        break;
                     }

                     if (var36 <= c<"P">(var2, c<"o">((long)Constants.cl<"c",25070>(), var3), var32, var33, (long)Constants.cl<"c",25071>(), var3)) {
                        Object[] var10018 = new Object[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, var8};
                        var10018[14] = var31;
                        var10018[13] = var30;
                        var10018[12] = var29;
                        var10018[11] = var28;
                        var10018[10] = var27;
                        var10018[9] = var25;
                        var10018[8] = var23;
                        var10018[7] = var21;
                        var10018[6] = var19;
                        var10018[5] = var9;
                        var10018[4] = var17;
                        var10018[3] = var15;
                        var10018[2] = var7;
                        var10018[1] = var6;
                        var10018[0] = var2;
                        return c<"P">(this, var10018, (long)Constants.cl<"c",25072>(), var3);
                     }
                  } catch (2Q var34) {
                     throw a(var34);
                  }

                  var33++;
                  if (var11 != null) {
                     break label43;
                  }
               }
            }
         }

         if (var3 > (long)Constants.cl<"c",25073>()) {
            break;
         }

         var32++;
      } while (var11 == null);

      return new ArrayList();
   }

   private ArrayList _/* $VF was: 5*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast net/minecraft/class_638
      // 007: astore 24
      // 009: dup
      // 00a: bipush 11
      // 00c: aaload
      // 00d: checkcast java/lang/Integer
      // 010: invokevirtual java/lang/Integer.intValue ()I
      // 013: istore 2
      // 014: dup
      // 015: bipush 14
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 22
      // 020: dup
      // 021: bipush 12
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 6
      // 02c: dup
      // 02d: bipush 10
      // 02f: aaload
      // 030: checkcast java/lang/Integer
      // 033: invokevirtual java/lang/Integer.intValue ()I
      // 036: istore 23
      // 038: dup
      // 039: bipush 13
      // 03b: aaload
      // 03c: checkcast java/lang/Integer
      // 03f: invokevirtual java/lang/Integer.intValue ()I
      // 042: istore 5
      // 044: dup
      // 045: bipush 5
      // 046: aaload
      // 047: checkcast java/lang/Long
      // 04a: invokevirtual java/lang/Long.longValue ()J
      // 04d: lstore 11
      // 04f: dup
      // 050: bipush 15
      // 052: aaload
      // 053: checkcast java/lang/Float
      // 056: invokevirtual java/lang/Float.floatValue ()F
      // 059: fstore 3
      // 05a: dup
      // 05b: bipush 1
      // 05c: aaload
      // 05d: checkcast net/minecraft/class_2919
      // 060: astore 21
      // 062: dup
      // 063: bipush 2
      // 064: aaload
      // 065: checkcast java/lang/Integer
      // 068: invokevirtual java/lang/Integer.intValue ()I
      // 06b: istore 4
      // 06d: pop
      // 06e: getstatic dev/krypton/5J.b J
      // 071: lload 11
      // 073: lxor
      // 074: lstore 11
      // 076: lload 11
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25074 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25075 ]
      // 080: land
      // 081: lstore 25
      // 083: dup2
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25076 ]
      // 087: lxor
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25077 ]
      // 08b: land
      // 08c: lstore 27
      // 08e: pop2
      // 08f: new java/util/BitSet
      // 092: dup
      // 093: iload 5
      // 095: iload 22
      // 097: imul
      // 098: iload 5
      // 09a: imul
      // 09b: invokespecial java/util/BitSet.<init> (I)V
      // 09e: astore 30
      // 0a0: new net/minecraft/class_2338$class_2339
      // 0a3: dup
      // 0a4: invokespecial net/minecraft/class_2338$class_2339.<init> ()V
      // 0a7: astore 31
      // 0a9: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 0ac: iload 4
      // 0ae: bipush 4
      // 0af: imul
      // 0b0: newarray 7
      // 0b2: astore 32
      // 0b4: new java/util/ArrayList
      // 0b7: dup
      // 0b8: invokespecial java/util/ArrayList.<init> ()V
      // 0bb: astore 33
      // 0bd: aload 0
      // 0be: lconst_0
      // 0bf: lload 25
      // 0c1: bipush 2
      // 0c2: anewarray 213
      // 0c5: dup_x2
      // 0c6: dup_x2
      // 0c7: pop
      // 0c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cb: bipush 1
      // 0cc: swap
      // 0cd: aastore
      // 0ce: dup_x2
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d4: bipush 0
      // 0d5: swap
      // 0d6: aastore
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25078 ]
      // 0da: lload 11
      // 0dc: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: l2i
      // 0e2: istore 34
      // 0e4: bipush 0
      // 0e5: istore 35
      // 0e7: astore 29
      // 0e9: iload 35
      // 0eb: iload 4
      // 0ed: if_icmpge 1e9
      // 0f0: iload 35
      // 0f2: i2f
      // 0f3: iload 4
      // 0f5: i2f
      // 0f6: fdiv
      // 0f7: fstore 44
      // 0f9: fload 44
      // 0fb: f2d
      // 0fc: aload 1
      // 0fd: bipush 3
      // 0fe: aaload
      // 0ff: checkcast java/lang/Double
      // 102: invokevirtual java/lang/Double.doubleValue ()D
      // 105: aload 1
      // 106: bipush 4
      // 107: aaload
      // 108: checkcast java/lang/Double
      // 10b: invokevirtual java/lang/Double.doubleValue ()D
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25079 ]
      // 111: lload 11
      // 113: invokedynamic ü (DDDJJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: dstore 36
      // 11a: fload 44
      // 11c: f2d
      // 11d: aload 1
      // 11e: bipush 8
      // 120: aaload
      // 121: checkcast java/lang/Double
      // 124: invokevirtual java/lang/Double.doubleValue ()D
      // 127: aload 1
      // 128: bipush 9
      // 12a: aaload
      // 12b: checkcast java/lang/Double
      // 12e: invokevirtual java/lang/Double.doubleValue ()D
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25080 ]
      // 134: lload 11
      // 136: invokedynamic ü (DDDJJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: dstore 38
      // 13d: fload 44
      // 13f: f2d
      // 140: aload 1
      // 141: bipush 6
      // 143: aaload
      // 144: checkcast java/lang/Double
      // 147: invokevirtual java/lang/Double.doubleValue ()D
      // 14a: aload 1
      // 14b: bipush 7
      // 14d: aaload
      // 14e: checkcast java/lang/Double
      // 151: invokevirtual java/lang/Double.doubleValue ()D
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25081 ]
      // 157: lload 11
      // 159: invokedynamic ü (DDDJJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: dstore 40
      // 160: aload 21
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25082 ]
      // 165: lload 11
      // 167: invokedynamic P (Ljava/lang/Object;JJ)D bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: iload 4
      // 16e: i2d
      // 16f: dmul
      // 170: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1931 ]
      // 173: ddiv
      // 174: dstore 42
      // 176: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 291 ]
      // 179: fload 44
      // 17b: fmul
      // 17c: f2d
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25083 ]
      // 180: lload 11
      // 182: invokedynamic ü (DJJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 292 ]
      // 18a: fadd
      // 18b: f2d
      // 18c: dload 42
      // 18e: dmul
      // 18f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1932 ]
      // 192: dadd
      // 193: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1933 ]
      // 196: ddiv
      // 197: dstore 45
      // 199: aload 32
      // 19b: iload 35
      // 19d: bipush 4
      // 19e: imul
      // 19f: dload 36
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25084 ]
      // 1a4: lload 11
      // 1a6: lcmp
      // 1a7: iflt 1ba
      // 1aa: dastore
      // 1ab: aload 32
      // 1ad: iload 35
      // 1af: bipush 4
      // 1b0: aload 29
      // 1b2: ifnonnull 361
      // 1b5: imul
      // 1b6: bipush 1
      // 1b7: iadd
      // 1b8: dload 38
      // 1ba: dastore
      // 1bb: aload 29
      // 1bd: aload 32
      // 1bf: iload 35
      // 1c1: bipush 4
      // 1c2: imul
      // 1c3: bipush 2
      // 1c4: iadd
      // 1c5: dload 40
      // 1c7: dastore
      // 1c8: aload 32
      // 1ca: iload 35
      // 1cc: bipush 4
      // 1cd: imul
      // 1ce: bipush 3
      // 1cf: iadd
      // 1d0: dload 45
      // 1d2: dastore
      // 1d3: iinc 35 1
      // 1d6: ifnull 0e9
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25085 ]
      // 1dc: lload 11
      // 1de: lcmp
      // 1df: iflt 1ab
      // 1e2: goto 1e9
      // 1e5: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e8: athrow
      // 1e9: bipush 0
      // 1ea: istore 35
      // 1ec: iload 35
      // 1ee: iload 4
      // 1f0: bipush 1
      // 1f1: isub
      // 1f2: if_icmpge 347
      // 1f5: aload 32
      // 1f7: iload 35
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25086 ]
      // 1fc: lload 11
      // 1fe: lcmp
      // 1ff: iflt 20b
      // 202: bipush 4
      // 203: aload 29
      // 205: ifnonnull 361
      // 208: imul
      // 209: bipush 3
      // 20a: iadd
      // 20b: daload
      // 20c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1934 ]
      // 20f: dcmpg
      // 210: aload 29
      // 212: ifnonnull 231
      // 215: goto 21c
      // 218: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21b: athrow
      // 21c: ifle 336
      // 21f: goto 226
      // 222: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 225: athrow
      // 226: iload 35
      // 228: bipush 1
      // 229: iadd
      // 22a: goto 231
      // 22d: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 230: athrow
      // 231: istore 44
      // 233: iload 44
      // 235: iload 4
      // 237: if_icmpge 336
      // 23a: aload 32
      // 23c: iload 44
      // 23e: bipush 4
      // 23f: imul
      // 240: bipush 3
      // 241: iadd
      // 242: aload 29
      // 244: lload 11
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25087 ]
      // 249: lcmp
      // 24a: ifge 252
      // 24d: ifnonnull 362
      // 250: aload 29
      // 252: ifnonnull 278
      // 255: goto 25c
      // 258: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25b: athrow
      // 25c: daload
      // 25d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1935 ]
      // 260: dcmpg
      // 261: ifle 32e
      // 264: goto 26b
      // 267: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26a: athrow
      // 26b: aload 32
      // 26d: iload 35
      // 26f: bipush 4
      // 270: imul
      // 271: goto 278
      // 274: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 277: athrow
      // 278: daload
      // 279: aload 32
      // 27b: iload 44
      // 27d: bipush 4
      // 27e: imul
      // 27f: daload
      // 280: dsub
      // 281: dstore 36
      // 283: aload 29
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25088 ]
      // 288: lload 11
      // 28a: lcmp
      // 28b: iflt 333
      // 28e: aload 32
      // 290: iload 35
      // 292: bipush 4
      // 293: imul
      // 294: bipush 1
      // 295: iadd
      // 296: daload
      // 297: aload 32
      // 299: iload 44
      // 29b: bipush 4
      // 29c: imul
      // 29d: bipush 1
      // 29e: iadd
      // 29f: daload
      // 2a0: dsub
      // 2a1: dstore 38
      // 2a3: ifnonnull 331
      // 2a6: aload 32
      // 2a8: iload 35
      // 2aa: bipush 4
      // 2ab: imul
      // 2ac: bipush 2
      // 2ad: iadd
      // 2ae: daload
      // 2af: aload 32
      // 2b1: iload 44
      // 2b3: bipush 4
      // 2b4: imul
      // 2b5: bipush 2
      // 2b6: iadd
      // 2b7: daload
      // 2b8: dsub
      // 2b9: dstore 40
      // 2bb: aload 32
      // 2bd: iload 35
      // 2bf: bipush 4
      // 2c0: imul
      // 2c1: bipush 3
      // 2c2: iadd
      // 2c3: daload
      // 2c4: aload 32
      // 2c6: iload 44
      // 2c8: bipush 4
      // 2c9: imul
      // 2ca: bipush 3
      // 2cb: iadd
      // 2cc: daload
      // 2cd: dsub
      // 2ce: dstore 42
      // 2d0: dload 42
      // 2d2: dload 42
      // 2d4: dmul
      // 2d5: dload 36
      // 2d7: dload 36
      // 2d9: dmul
      // 2da: dload 38
      // 2dc: dload 38
      // 2de: dmul
      // 2df: dadd
      // 2e0: dload 40
      // 2e2: dload 40
      // 2e4: dmul
      // 2e5: dadd
      // 2e6: lload 11
      // 2e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25089 ]
      // 2eb: lcmp
      // 2ec: ifge 2f8
      // 2ef: dcmpl
      // 2f0: ifle 32e
      // 2f3: dload 42
      // 2f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1936 ]
      // 2f8: dcmpl
      // 2f9: ifle 31b
      // 2fc: goto 303
      // 2ff: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 302: athrow
      // 303: aload 32
      // 305: iload 44
      // 307: bipush 4
      // 308: imul
      // 309: bipush 3
      // 30a: iadd
      // 30b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1937 ]
      // 30e: dastore
      // 30f: aload 29
      // 311: ifnull 32e
      // 314: goto 31b
      // 317: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31a: athrow
      // 31b: aload 32
      // 31d: iload 35
      // 31f: bipush 4
      // 320: imul
      // 321: bipush 3
      // 322: iadd
      // 323: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1938 ]
      // 326: dastore
      // 327: goto 32e
      // 32a: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32d: athrow
      // 32e: iinc 44 1
      // 331: aload 29
      // 333: ifnull 233
      // 336: lload 11
      // 338: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25090 ]
      // 33b: lcmp
      // 33c: ifge 353
      // 33f: iinc 35 1
      // 342: aload 29
      // 344: ifnull 1ec
      // 347: lload 11
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25091 ]
      // 34c: lcmp
      // 34d: ifge 353
      // 350: bipush 0
      // 351: istore 35
      // 353: iload 35
      // 355: iload 4
      // 357: if_icmpge 6cb
      // 35a: aload 32
      // 35c: iload 35
      // 35e: bipush 4
      // 35f: imul
      // 360: bipush 3
      // 361: iadd
      // 362: daload
      // 363: dstore 44
      // 365: aload 29
      // 367: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25092 ]
      // 36a: lload 11
      // 36c: lcmp
      // 36d: iflt 6c8
      // 370: ifnonnull 6c6
      // 373: dload 44
      // 375: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1939 ]
      // 378: goto 37f
      // 37b: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37e: athrow
      // 37f: dcmpg
      // 380: iflt 6c3
      // 383: aload 32
      // 385: iload 35
      // 387: bipush 4
      // 388: imul
      // 389: daload
      // 38a: dstore 46
      // 38c: aload 32
      // 38e: iload 35
      // 390: bipush 4
      // 391: imul
      // 392: bipush 1
      // 393: iadd
      // 394: daload
      // 395: dstore 48
      // 397: aload 32
      // 399: iload 35
      // 39b: bipush 4
      // 39c: imul
      // 39d: bipush 2
      // 39e: iadd
      // 39f: daload
      // 3a0: dstore 50
      // 3a2: dload 46
      // 3a4: dload 44
      // 3a6: dsub
      // 3a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25093 ]
      // 3aa: lload 11
      // 3ac: invokedynamic ü (DJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: iload 23
      // 3b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25094 ]
      // 3b6: lload 11
      // 3b8: invokedynamic ü (IIJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: istore 52
      // 3bf: dload 48
      // 3c1: dload 44
      // 3c3: dsub
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25095 ]
      // 3c7: lload 11
      // 3c9: invokedynamic ü (DJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: iload 2
      // 3cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25096 ]
      // 3d2: lload 11
      // 3d4: invokedynamic ü (IIJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: istore 53
      // 3db: dload 50
      // 3dd: dload 44
      // 3df: dsub
      // 3e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25097 ]
      // 3e3: lload 11
      // 3e5: invokedynamic ü (DJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: iload 6
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25098 ]
      // 3ef: lload 11
      // 3f1: invokedynamic ü (IIJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f6: istore 54
      // 3f8: dload 46
      // 3fa: dload 44
      // 3fc: dadd
      // 3fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25099 ]
      // 400: lload 11
      // 402: invokedynamic ü (DJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: iload 52
      // 409: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25100 ]
      // 40c: lload 11
      // 40e: invokedynamic ü (IIJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: istore 55
      // 415: dload 48
      // 417: dload 44
      // 419: dadd
      // 41a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25101 ]
      // 41d: lload 11
      // 41f: invokedynamic ü (DJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: iload 53
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25102 ]
      // 429: lload 11
      // 42b: invokedynamic ü (IIJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: istore 56
      // 432: dload 50
      // 434: dload 44
      // 436: dadd
      // 437: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25103 ]
      // 43a: lload 11
      // 43c: invokedynamic ü (DJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: iload 54
      // 443: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25104 ]
      // 446: lload 11
      // 448: invokedynamic ü (IIJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: istore 57
      // 44f: iload 52
      // 451: istore 58
      // 453: iload 58
      // 455: iload 55
      // 457: if_icmpgt 6c3
      // 45a: iload 58
      // 45c: i2d
      // 45d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1940 ]
      // 460: dadd
      // 461: dload 46
      // 463: aload 29
      // 465: ifnonnull 37f
      // 468: dsub
      // 469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25105 ]
      // 46c: lload 11
      // 46e: lcmp
      // 46f: ifle 363
      // 472: dload 44
      // 474: ddiv
      // 475: dstore 59
      // 477: aload 29
      // 479: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25106 ]
      // 47c: lload 11
      // 47e: lcmp
      // 47f: iflt 6c0
      // 482: ifnonnull 6be
      // 485: dload 59
      // 487: dload 59
      // 489: dmul
      // 48a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1941 ]
      // 48d: dcmpg
      // 48e: ifge 6b2
      // 491: goto 498
      // 494: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 497: athrow
      // 498: iload 53
      // 49a: istore 61
      // 49c: iload 61
      // 49e: iload 56
      // 4a0: if_icmpgt 6b2
      // 4a3: iload 61
      // 4a5: i2d
      // 4a6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1942 ]
      // 4a9: dadd
      // 4aa: dload 48
      // 4ac: dsub
      // 4ad: dload 44
      // 4af: ddiv
      // 4b0: dstore 62
      // 4b2: aload 29
      // 4b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25107 ]
      // 4b7: lload 11
      // 4b9: lcmp
      // 4ba: iflt 6af
      // 4bd: ifnonnull 6ad
      // 4c0: dload 59
      // 4c2: dload 59
      // 4c4: dmul
      // 4c5: dload 62
      // 4c7: dload 62
      // 4c9: dmul
      // 4ca: aload 29
      // 4cc: ifnonnull 37f
      // 4cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25108 ]
      // 4d2: lload 11
      // 4d4: lcmp
      // 4d5: ifle 378
      // 4d8: goto 4df
      // 4db: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4de: athrow
      // 4df: dadd
      // 4e0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1943 ]
      // 4e3: dcmpg
      // 4e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25109 ]
      // 4e7: lload 11
      // 4e9: lcmp
      // 4ea: ifle 4f2
      // 4ed: ifge 6a1
      // 4f0: iload 54
      // 4f2: istore 64
      // 4f4: iload 64
      // 4f6: iload 57
      // 4f8: if_icmpgt 6a1
      // 4fb: iload 64
      // 4fd: i2d
      // 4fe: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1944 ]
      // 501: dadd
      // 502: dload 50
      // 504: dsub
      // 505: dload 44
      // 507: ddiv
      // 508: dstore 65
      // 50a: aload 29
      // 50c: ifnonnull 69c
      // 50f: dload 59
      // 511: dload 59
      // 513: dmul
      // 514: dload 62
      // 516: aload 29
      // 518: ifnonnull 37f
      // 51b: lload 11
      // 51d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25110 ]
      // 520: lcmp
      // 521: ifgt 436
      // 524: goto 52b
      // 527: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52a: athrow
      // 52b: dload 62
      // 52d: dmul
      // 52e: dadd
      // 52f: dload 65
      // 531: dload 65
      // 533: dmul
      // 534: dadd
      // 535: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1945 ]
      // 538: dcmpg
      // 539: lload 11
      // 53b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25111 ]
      // 53e: lcmp
      // 53f: ifge 55e
      // 542: ifge 699
      // 545: iload 58
      // 547: iload 23
      // 549: isub
      // 54a: iload 61
      // 54c: iload 2
      // 54d: isub
      // 54e: iload 5
      // 550: imul
      // 551: iadd
      // 552: iload 64
      // 554: iload 6
      // 556: isub
      // 557: iload 5
      // 559: imul
      // 55a: iload 22
      // 55c: imul
      // 55d: iadd
      // 55e: istore 67
      // 560: aload 29
      // 562: ifnonnull 69c
      // 565: aload 30
      // 567: iload 67
      // 569: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25112 ]
      // 56c: lload 11
      // 56e: invokedynamic P (Ljava/lang/Object;IJJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: ifne 699
      // 576: goto 57d
      // 579: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57c: athrow
      // 57d: aload 30
      // 57f: iload 67
      // 581: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25113 ]
      // 584: lload 11
      // 586: invokedynamic P (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: aload 29
      // 58d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25114 ]
      // 590: lload 11
      // 592: lcmp
      // 593: iflt 69e
      // 596: ifnonnull 69c
      // 599: goto 5a0
      // 59c: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59f: athrow
      // 5a0: aload 31
      // 5a2: iload 58
      // 5a4: iload 61
      // 5a6: iload 64
      // 5a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25115 ]
      // 5ab: lload 11
      // 5ad: invokedynamic P (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2338$class_2339; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b2: pop
      // 5b3: iload 61
      // 5b5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2782 ]
      // 5b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25116 ]
      // 5bb: lload 11
      // 5bd: lxor
      // 5be: invokedynamic g (IJ)I bsm=dev/krypton/5J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c3: if_icmplt 699
      // 5c6: goto 5cd
      // 5c9: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5cc: athrow
      // 5cd: iload 61
      // 5cf: lload 11
      // 5d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25117 ]
      // 5d4: lcmp
      // 5d5: ifgt 60f
      // 5d8: aload 29
      // 5da: ifnonnull 60f
      // 5dd: goto 5e4
      // 5e0: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e3: athrow
      // 5e4: iload 34
      // 5e6: if_icmpge 699
      // 5e9: goto 5f0
      // 5ec: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5ef: athrow
      // 5f0: aload 24
      // 5f2: aload 31
      // 5f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25118 ]
      // 5f7: lload 11
      // 5f9: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25119 ]
      // 601: lload 11
      // 603: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: goto 60f
      // 60b: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 60e: athrow
      // 60f: aload 29
      // 611: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25120 ]
      // 614: lload 11
      // 616: lcmp
      // 617: iflt 668
      // 61a: ifnonnull 666
      // 61d: ifeq 699
      // 620: goto 627
      // 623: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 626: athrow
      // 627: aload 0
      // 628: lload 27
      // 62a: aload 24
      // 62c: aload 31
      // 62e: fload 3
      // 62f: aload 21
      // 631: bipush 5
      // 632: anewarray 213
      // 635: dup_x1
      // 636: swap
      // 637: bipush 4
      // 638: swap
      // 639: aastore
      // 63a: dup_x1
      // 63b: swap
      // 63c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 63f: bipush 3
      // 640: swap
      // 641: aastore
      // 642: dup_x1
      // 643: swap
      // 644: bipush 2
      // 645: swap
      // 646: aastore
      // 647: dup_x1
      // 648: swap
      // 649: bipush 1
      // 64a: swap
      // 64b: aastore
      // 64c: dup_x2
      // 64d: dup_x2
      // 64e: pop
      // 64f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 652: bipush 0
      // 653: swap
      // 654: aastore
      // 655: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25121 ]
      // 658: lload 11
      // 65a: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65f: goto 666
      // 662: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 665: athrow
      // 666: aload 29
      // 668: ifnonnull 698
      // 66b: ifeq 699
      // 66e: goto 675
      // 671: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 674: athrow
      // 675: aload 33
      // 677: new net/minecraft/class_243
      // 67a: dup
      // 67b: iload 58
      // 67d: i2d
      // 67e: iload 61
      // 680: i2d
      // 681: iload 64
      // 683: i2d
      // 684: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 687: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25122 ]
      // 68a: lload 11
      // 68c: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 691: goto 698
      // 694: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 697: athrow
      // 698: pop
      // 699: iinc 64 1
      // 69c: aload 29
      // 69e: ifnull 4f4
      // 6a1: lload 11
      // 6a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25123 ]
      // 6a6: lcmp
      // 6a7: ifge 6c3
      // 6aa: iinc 61 1
      // 6ad: aload 29
      // 6af: ifnull 49c
      // 6b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25124 ]
      // 6b5: lload 11
      // 6b7: lcmp
      // 6b8: iflt 6c3
      // 6bb: iinc 58 1
      // 6be: aload 29
      // 6c0: ifnull 453
      // 6c3: iinc 35 1
      // 6c6: aload 29
      // 6c8: ifnull 353
      // 6cb: aload 33
      // 6cd: areturn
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 4
      // 017: pop
      // 018: getstatic dev/krypton/5J.b J
      // 01b: lload 5
      // 01d: lxor
      // 01e: lstore 5
      // 020: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 023: astore 8
      // 025: fload 4
      // 027: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 293 ]
      // 02a: fcmpl
      // 02b: aload 8
      // 02d: ifnonnull 089
      // 030: ifeq 088
      // 033: goto 03a
      // 036: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 039: athrow
      // 03a: fload 4
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25125 ]
      // 03f: lload 5
      // 041: lcmp
      // 042: ifle 076
      // 045: aload 8
      // 047: ifnonnull 076
      // 04a: goto 051
      // 04d: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 050: athrow
      // 051: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 294 ]
      // 054: fcmpl
      // 055: ifeq 08a
      // 058: goto 05f
      // 05b: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05e: athrow
      // 05f: aload 1
      // 060: bipush 4
      // 061: aaload
      // 062: checkcast net/minecraft/class_2919
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25126 ]
      // 068: lload 5
      // 06a: invokedynamic P (Ljava/lang/Object;JJ)F bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: goto 076
      // 072: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 075: athrow
      // 076: fload 4
      // 078: fcmpl
      // 079: aload 8
      // 07b: ifnonnull 089
      // 07e: iflt 08a
      // 081: goto 088
      // 084: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 087: athrow
      // 088: bipush 1
      // 089: ireturn
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25127 ]
      // 08d: lload 5
      // 08f: invokedynamic ü (JJ)[Lnet/minecraft/class_2350; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: astore 9
      // 096: aload 9
      // 098: arraylength
      // 099: istore 10
      // 09b: bipush 0
      // 09c: istore 11
      // 09e: iload 11
      // 0a0: iload 10
      // 0a2: if_icmpge 12c
      // 0a5: aload 9
      // 0a7: iload 11
      // 0a9: aaload
      // 0aa: astore 12
      // 0ac: aload 8
      // 0ae: lload 5
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25128 ]
      // 0b3: lcmp
      // 0b4: ifgt 129
      // 0b7: ifnonnull 127
      // 0ba: aload 1
      // 0bb: bipush 1
      // 0bc: aaload
      // 0bd: checkcast net/minecraft/class_638
      // 0c0: aload 1
      // 0c1: bipush 2
      // 0c2: aaload
      // 0c3: checkcast net/minecraft/class_2338
      // 0c6: aload 12
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25129 ]
      // 0cb: lload 5
      // 0cd: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_2382; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25130 ]
      // 0d5: lload 5
      // 0d7: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25131 ]
      // 0df: lload 5
      // 0e1: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25132 ]
      // 0e9: lload 5
      // 0eb: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 8
      // 0f2: ifnonnull 12d
      // 0f5: goto 0fc
      // 0f8: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fb: athrow
      // 0fc: ifne 124
      // 0ff: goto 106
      // 102: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 105: athrow
      // 106: fload 4
      // 108: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 295 ]
      // 10b: fcmpl
      // 10c: aload 8
      // 10e: ifnonnull 123
      // 111: goto 118
      // 114: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 117: athrow
      // 118: ifeq 124
      // 11b: goto 122
      // 11e: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 121: athrow
      // 122: bipush 0
      // 123: ireturn
      // 124: iinc 11 1
      // 127: aload 8
      // 129: ifnull 09e
      // 12c: bipush 1
      // 12d: ireturn
   }

   private ArrayList _/* $VF was: 3*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast net/minecraft/class_2338
      // 007: astore 6
      // 009: dup
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 8
      // 014: dup
      // 015: bipush 5
      // 016: aaload
      // 017: checkcast java/lang/Integer
      // 01a: invokevirtual java/lang/Integer.intValue ()I
      // 01d: istore 3
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast net/minecraft/class_2919
      // 024: astore 2
      // 025: dup
      // 026: bipush 6
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 5
      // 031: dup
      // 032: bipush 0
      // 033: aaload
      // 034: checkcast net/minecraft/class_638
      // 037: astore 4
      // 039: dup
      // 03a: bipush 1
      // 03b: aaload
      // 03c: checkcast java/lang/Integer
      // 03f: invokevirtual java/lang/Integer.intValue ()I
      // 042: istore 7
      // 044: pop
      // 045: iload 7
      // 047: i2l
      // 048: bipush 32
      // 04a: lshl
      // 04b: iload 8
      // 04d: i2l
      // 04e: bipush 48
      // 050: lshl
      // 051: bipush 32
      // 053: lushr
      // 054: lor
      // 055: iload 5
      // 057: i2l
      // 058: bipush 48
      // 05a: lshl
      // 05b: bipush 48
      // 05d: lushr
      // 05e: lor
      // 05f: getstatic dev/krypton/5J.b J
      // 062: lxor
      // 063: lstore 9
      // 065: lload 9
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25133 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25134 ]
      // 06f: land
      // 070: lstore 11
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25135 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25136 ]
      // 07a: land
      // 07b: lstore 13
      // 07d: pop2
      // 07e: new java/util/ArrayList
      // 081: dup
      // 082: invokespecial java/util/ArrayList.<init> ()V
      // 085: astore 16
      // 087: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 08a: aload 2
      // 08b: iload 3
      // 08c: bipush 1
      // 08d: iadd
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25137 ]
      // 091: lload 9
      // 093: invokedynamic P (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: istore 17
      // 09a: astore 15
      // 09c: bipush 0
      // 09d: istore 18
      // 09f: iload 18
      // 0a1: iload 17
      // 0a3: if_icmpge 226
      // 0a6: iload 18
      // 0a8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2783 ]
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25138 ]
      // 0ae: lload 9
      // 0b0: lxor
      // 0b1: invokedynamic g (IJ)I bsm=dev/krypton/5J.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25139 ]
      // 0b9: lload 9
      // 0bb: invokedynamic ü (IIJJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: istore 3
      // 0c1: aload 15
      // 0c3: aload 0
      // 0c4: lload 13
      // 0c6: aload 2
      // 0c7: iload 3
      // 0c8: bipush 3
      // 0c9: anewarray 213
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d1: bipush 2
      // 0d2: swap
      // 0d3: aastore
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25140 ]
      // 0e5: lload 9
      // 0e7: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 6
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25141 ]
      // 0f1: lload 9
      // 0f3: invokedynamic P (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: iadd
      // 0f9: istore 19
      // 0fb: aload 0
      // 0fc: lload 13
      // 0fe: aload 2
      // 0ff: iload 3
      // 100: bipush 3
      // 101: anewarray 213
      // 104: dup_x1
      // 105: swap
      // 106: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 109: bipush 2
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x1
      // 10d: swap
      // 10e: bipush 1
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25142 ]
      // 11d: lload 9
      // 11f: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 6
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25143 ]
      // 129: lload 9
      // 12b: invokedynamic P (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: iadd
      // 131: istore 20
      // 133: aload 0
      // 134: lload 13
      // 136: aload 2
      // 137: iload 3
      // 138: bipush 3
      // 139: anewarray 213
      // 13c: dup_x1
      // 13d: swap
      // 13e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 141: bipush 2
      // 142: swap
      // 143: aastore
      // 144: dup_x1
      // 145: swap
      // 146: bipush 1
      // 147: swap
      // 148: aastore
      // 149: dup_x2
      // 14a: dup_x2
      // 14b: pop
      // 14c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14f: bipush 0
      // 150: swap
      // 151: aastore
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25144 ]
      // 155: lload 9
      // 157: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 6
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25145 ]
      // 161: lload 9
      // 163: invokedynamic P (Ljava/lang/Object;JJ)I bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: iadd
      // 169: istore 21
      // 16b: iload 5
      // 16d: iflt 223
      // 170: ifnonnull 221
      // 173: aload 4
      // 175: new net/minecraft/class_2338
      // 178: dup
      // 179: iload 19
      // 17b: iload 20
      // 17d: iload 21
      // 17f: invokespecial net/minecraft/class_2338.<init> (III)V
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25146 ]
      // 185: lload 9
      // 187: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25147 ]
      // 18f: lload 9
      // 191: invokedynamic P (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ifeq 21e
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: lload 11
      // 1a3: aload 4
      // 1a5: new net/minecraft/class_2338
      // 1a8: dup
      // 1a9: iload 19
      // 1ab: iload 20
      // 1ad: iload 21
      // 1af: invokespecial net/minecraft/class_2338.<init> (III)V
      // 1b2: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 296 ]
      // 1b5: aload 2
      // 1b6: bipush 5
      // 1b7: anewarray 213
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: bipush 4
      // 1bd: swap
      // 1be: aastore
      // 1bf: dup_x1
      // 1c0: swap
      // 1c1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1c4: bipush 3
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: bipush 2
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x1
      // 1cd: swap
      // 1ce: bipush 1
      // 1cf: swap
      // 1d0: aastore
      // 1d1: dup_x2
      // 1d2: dup_x2
      // 1d3: pop
      // 1d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d7: bipush 0
      // 1d8: swap
      // 1d9: aastore
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25148 ]
      // 1dd: lload 9
      // 1df: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: aload 15
      // 1e6: ifnonnull 21d
      // 1e9: goto 1f0
      // 1ec: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ef: athrow
      // 1f0: ifeq 21e
      // 1f3: goto 1fa
      // 1f6: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f9: athrow
      // 1fa: aload 16
      // 1fc: new net/minecraft/class_243
      // 1ff: dup
      // 200: iload 19
      // 202: i2d
      // 203: iload 20
      // 205: i2d
      // 206: iload 21
      // 208: i2d
      // 209: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 20c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25149 ]
      // 20f: lload 9
      // 211: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5J.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: goto 21d
      // 219: invokestatic dev/krypton/5J.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21c: athrow
      // 21d: pop
      // 21e: iinc 18 1
      // 221: aload 15
      // 223: ifnull 09f
      // 226: iload 5
      // 228: ifle 0c1
      // 22b: aload 16
      // 22d: areturn
   }

   private int _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[0];
      class_2919 var2 = (class_2919)var1[1];
      int var5 = (Integer)var1[2];
      var3 = b ^ var3;
      return c<"ü">(
         (c<"P">(var2, (long)Constants.cl<"c",25150>(), var3) - c<"P">(var2, (long)Constants.cl<"c",25151>(), var3)) * var5,
         (long)Constants.cl<"c",25152>(),
         var3
      );
   }

   private Stream _/* $VF was: 8*/(long var1, class_5321 var3) {
      var1 = b ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",25153>()) & (long)Constants.cl<"c",25154>();
      return c<"P">(c<"P">(this, new Object[]{var4, var3}, (long)Constants.cl<"c",25155>(), var1), (long)Constants.cl<"c",25156>(), var1);
   }

   private static void _/* $VF was: 8*/(long var0, class_638 var2, Set var3, class_1923 var4) {
      var0 = b ^ var0;
      long var10001 = (var0 ^ (long)Constants.cl<"c",25157>()) & (long)Constants.cl<"c",25158>();
      int var5 = (int)(var10001 >>> 32);
      int var6 = (int)(var10001 << 32 >>> 56);
      int var7 = (int)(var10001 << 40 >>> 40);
      String[] var8 = 0U.0();
      class_2791 var9 = c<"P">(
         var2,
         c<"Ì">(var4, (long)Constants.cl<"c",25159>(), var0),
         c<"Ì">(var4, (long)Constants.cl<"c",25160>(), var0),
         c<"o">((long)Constants.cl<"c",25161>(), var0),
         false,
         (long)Constants.cl<"c",25162>(),
         var0
      );

      class_2791 var10000;
      label32: {
         try {
            var10000 = var9;
            if (var8 != null) {
               break label32;
            }

            if (var9 == null) {
               return;
            }
         } catch (2Q var14) {
            throw a(var14);
         }

         var10000 = var9;
      }

      for (class_2826 var13 : c<"P">(var10000, (long)Constants.cl<"c",25163>(), var0)) {
         c<"P">(c<"P">(var13, (long)Constants.cl<"c",25164>(), var0), 5J::4, (long)Constants.cl<"c",25165>(), var0);
         if (var8 != null) {
            break;
         }
      }
   }

   private static void _/* $VF was: 4*/(int var0, byte var1, Set var2, int var3, class_6880 var4) {
      long var5 = ((long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ b;
      c<"P">(
         var2,
         (class_5321)c<"P">(c<"P">(var4, (long)Constants.cl<"c",25166>(), var5), (long)Constants.cl<"c",25167>(), var5),
         (long)Constants.cl<"c",25168>(),
         var5
      );
   }

   static {
      a.b804821ee8d998c32.a.init(5J.class, 38);
      long var16 = b ^ 78446973156701L;
      long var18 = (var16 ^ 2308723778156097312L) & -7034141582165158914L;
      b();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[13];
      int var8 = 0;
      String var9 = "æ\u001fDì$\u0010W]\u0006¡\u0094ËîN>\u00816¸ÛÅX\u0002Í\tÂD\u00008%\u000f@¤vÝÙë}\f\u0094P\b.+Ò3aÛã^\bËo\u0003\"\\ý;}ÐZ!\u001cÈÃ\u0017§\u0005qB\u001bÐµ\u0082é\u0093í»\u0099@ô^wÙy\u0090\u0098\u0018.";
      int var10 = "æ\u001fDì$\u0010W]\u0006¡\u0094ËîN>\u00816¸ÛÅX\u0002Í\tÂD\u00008%\u000f@¤vÝÙë}\f\u0094P\b.+Ò3aÛã^\bËo\u0003\"\\ý;}ÐZ!\u001cÈÃ\u0017§\u0005qB\u001bÐµ\u0082é\u0093í»\u0099@ô^wÙy\u0090\u0098\u0018."
         .length();
      byte var7 = 0;

      label33:
      while (true) {
         int var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         long[] var21 = var11;
         var10001 = var8++;
         long var26 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var13 = var26;
            byte[] var15 = var5.doFinal(
               new byte[]{
                  (byte)(var13 >>> 56),
                  (byte)(var13 >>> 48),
                  (byte)(var13 >>> 40),
                  (byte)(var13 >>> 32),
                  (byte)(var13 >>> 24),
                  (byte)(var13 >>> 16),
                  (byte)(var13 >>> 8),
                  (byte)var13
               }
            );
            long var33 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            switch (var30) {
               case 0:
                  var21[var10001] = var33;
                  if (var7 >= var10) {
                     c = var11;
                     d = new Integer[13];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4941029977643884153L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)(var2 >>> 56),
                           (byte)(var2 >>> 48),
                           (byte)(var2 >>> 40),
                           (byte)(var2 >>> 32),
                           (byte)(var2 >>> 24),
                           (byte)(var2 >>> 16),
                           (byte)(var2 >>> 8),
                           (byte)var2
                        }
                     );
                     long var29 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var25 = -1;
                     i = var29;
                     9 = new 2l(
                        a<"g">(5923, 9192897096451028780L ^ var16),
                        a<"g">(28528, 5802309277349056380L ^ var16),
                        var18,
                        a<"g">(8534, 6047225726910185812L ^ var16)
                     );
                     return;
                  }
                  break;
               default:
                  var21[var10001] = var33;
                  if (var7 < var10) {
                     continue label33;
                  }

                  var9 = "\u0011B\u0080/Ò\u008dÀ\u0017ý¶~\u007fÞ'Þ^";
                  var10 = "\u0011B\u0080/Ò\u008dÀ\u0017ý¶~\u007fÞ'Þ^".length();
                  var7 = 0;
            }

            byte var24 = var7;
            var7 += 8;
            var12 = var9.substring(var24, var7).getBytes("ISO-8859-1");
            var21 = var11;
            var10001 = var8++;
            var26 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            var30 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",25169>()) ^ (int)Constants.ci<"c",2784>();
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
                  Cipher.getInstance((String)Constants.cs<"c",14419>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",14420>()),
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
            throw new RuntimeException((String)Constants.cs<"c",14421>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2785>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2786>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2787>()) << 8
            | var10[7] & (int)Constants.ci<"c",2788>();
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
            (String)Constants.cs<"c",14422>() + (String)Constants.cs<"c",14423>() + var1 + (String)Constants.cs<"c",14424>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 26;
               case 1 -> 25;
               case 2 -> 57;
               case 3 -> 61;
               case 4 -> 4;
               case 5 -> 58;
               case 6 -> 5;
               case 7 -> 10;
               case 8 -> 20;
               case 9 -> 12;
               case 10 -> 53;
               case 11 -> 21;
               case 12 -> 32;
               case 13 -> 24;
               case 14 -> 13;
               case 15 -> 19;
               case 16 -> 36;
               case 17 -> 0;
               case 18 -> 35;
               case 19 -> 45;
               case 20 -> 47;
               case 21 -> 62;
               case 22 -> 56;
               case 23 -> 44;
               case 24 -> 9;
               case 25 -> 55;
               case 26 -> 54;
               case 27 -> 50;
               case 28 -> 59;
               case 29 -> 27;
               case 30 -> 8;
               case 31 -> 17;
               case 32 -> 49;
               case 33 -> 40;
               case 34 -> 46;
               case 35 -> 7;
               case 36 -> 14;
               case 37 -> 52;
               case 38 -> 51;
               case 39 -> 16;
               case 40 -> 43;
               case 41 -> 29;
               case 42 -> 22;
               case 43 -> 11;
               case 44 -> 23;
               case 45 -> 42;
               case 46 -> 28;
               case 47 -> 63;
               case 48 -> 1;
               case 49 -> 15;
               case 50 -> 39;
               case 51 -> 34;
               case 52 -> 60;
               case 53 -> 2;
               case 54 -> 48;
               case 55 -> 3;
               case 56 -> 37;
               case 57 -> 33;
               case 58 -> 41;
               case 59 -> 30;
               case 60 -> 18;
               case 61 -> 38;
               case 62 -> 31;
               default -> 6;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = j;
      j[0] = (String)Constants.cs<"c",14425>();
      var10000[1] = float.class;
      k[1] = (String)Constants.cs<"c",14426>();
      var10000[2] = (String)Constants.cs<"c",14427>();
      var10000[3] = int.class;
      k[3] = (String)Constants.cs<"c",14428>();
      var10000[4] = (String)Constants.cs<"c",14429>();
      var10000[5] = (String)Constants.cs<"c",14430>();
      var10000[6] = (String)Constants.cs<"c",14431>();
      var10000[7] = (String)Constants.cs<"c",14432>();
      var10000[8] = (String)Constants.cs<"c",14433>();
      var10000[9] = double.class;
      k[9] = (String)Constants.cs<"c",14434>();
      var10000[10] = (String)Constants.cs<"c",14435>();
      var10000[11] = (String)Constants.cs<"c",14436>();
      var10000[12] = (String)Constants.cs<"c",14437>();
      var10000[13] = (String)Constants.cs<"c",14438>();
      var10000[14] = (String)Constants.cs<"c",14439>();
      var10000[15] = (String)Constants.cs<"c",14440>();
      var10000[16] = long.class;
      k[16] = (String)Constants.cs<"c",14441>();
      var10000[17] = (String)Constants.cs<"c",14442>();
      var10000[18] = (String)Constants.cs<"c",14443>();
      var10000[19] = (String)Constants.cs<"c",14444>();
      var10000[20] = (String)Constants.cs<"c",14445>();
      var10000[21] = (String)Constants.cs<"c",14446>();
      var10000[22] = (String)Constants.cs<"c",14447>();
      var10000[23] = (String)Constants.cs<"c",14448>();
      var10000[24] = (String)Constants.cs<"c",14449>();
      var10000[25] = boolean.class;
      k[25] = (String)Constants.cs<"c",14450>();
      var10000[26] = (String)Constants.cs<"c",14451>();
      var10000[27] = (String)Constants.cs<"c",14452>();
      var10000[28] = (String)Constants.cs<"c",14453>();
      var10000[29] = (String)Constants.cs<"c",14454>();
      var10000[30] = (String)Constants.cs<"c",14455>();
      var10000[31] = (String)Constants.cs<"c",14456>();
      var10000[32] = (String)Constants.cs<"c",14457>();
      var10000[33] = void.class;
      k[33] = (String)Constants.cs<"c",14458>();
      var10000[34] = (String)Constants.cs<"c",14459>();
      var10000[35] = (String)Constants.cs<"c",14460>();
      var10000[36] = (String)Constants.cs<"c",14461>();
      var10000[37] = (String)Constants.cs<"c",14462>();
      var10000[38] = (String)Constants.cs<"c",14463>();
      var10000[39] = (String)Constants.cs<"c",14464>();
      var10000[40] = (String)Constants.cs<"c",14465>();
      var10000[41] = (String)Constants.cs<"c",14466>();
      var10000[42] = (String)Constants.cs<"c",14467>();
      var10000[43] = (String)Constants.cs<"c",14468>();
      var10000[44] = (String)Constants.cs<"c",14469>();
      var10000[45] = (String)Constants.cs<"c",14470>();
      var10000[46] = (String)Constants.cs<"c",14471>();
      var10000[47] = (String)Constants.cs<"c",14472>();
      var10000[48] = (String)Constants.cs<"c",14473>();
      var10000[49] = (String)Constants.cs<"c",14474>();
      var10000[50] = (String)Constants.cs<"c",14475>();
      var10000[51] = (String)Constants.cs<"c",14476>();
      var10000[52] = (String)Constants.cs<"c",14477>();
      var10000[53] = (String)Constants.cs<"c",14478>();
      var10000[54] = (String)Constants.cs<"c",14479>();
      var10000[55] = (String)Constants.cs<"c",14480>();
      var10000[56] = (String)Constants.cs<"c",14481>();
      var10000[57] = (String)Constants.cs<"c",14482>();
      var10000[58] = (String)Constants.cs<"c",14483>();
      var10000[59] = (String)Constants.cs<"c",14484>();
      var10000[60] = (String)Constants.cs<"c",14485>();
      var10000[61] = (String)Constants.cs<"c",14486>();
      var10000[62] = (String)Constants.cs<"c",14487>();
      var10000[63] = (String)Constants.cs<"c",14488>();
      var10000[64] = (String)Constants.cs<"c",14489>();
      var10000[65] = (String)Constants.cs<"c",14490>();
      var10000[66] = (String)Constants.cs<"c",14491>();
      var10000[67] = (String)Constants.cs<"c",14492>();
      var10000[68] = (String)Constants.cs<"c",14493>();
      var10000[69] = (String)Constants.cs<"c",14494>();
      var10000[70] = (String)Constants.cs<"c",14495>();
      var10000[71] = (String)Constants.cs<"c",14496>();
      var10000[72] = (String)Constants.cs<"c",14497>();
      var10000[73] = (String)Constants.cs<"c",14498>();
      var10000[74] = (String)Constants.cs<"c",14499>();
      var10000[75] = (String)Constants.cs<"c",14500>();
      var10000[76] = (String)Constants.cs<"c",14501>();
      var10000[77] = (String)Constants.cs<"c",14502>();
      var10000[78] = (String)Constants.cs<"c",14503>();
      var10000[79] = (String)Constants.cs<"c",14504>();
      var10000[80] = (String)Constants.cs<"c",14505>();
      var10000[81] = (String)Constants.cs<"c",14506>();
      var10000[82] = (String)Constants.cs<"c",14507>();
      var10000[83] = (String)Constants.cs<"c",14508>();
      var10000[84] = (String)Constants.cs<"c",14509>();
      var10000[85] = (String)Constants.cs<"c",14510>();
      var10000[86] = (String)Constants.cs<"c",14511>();
      var10000[87] = (String)Constants.cs<"c",14512>();
      var10000[88] = (String)Constants.cs<"c",14513>();
      var10000[89] = (String)Constants.cs<"c",14514>();
      var10000[90] = (String)Constants.cs<"c",14515>();
      var10000[91] = (String)Constants.cs<"c",14516>();
      var10000[92] = (String)Constants.cs<"c",14517>();
      var10000[93] = (String)Constants.cs<"c",14518>();
      var10000[94] = (String)Constants.cs<"c",14519>();
      var10000[95] = (String)Constants.cs<"c",14520>();
      var10000[96] = (String)Constants.cs<"c",14521>();
      var10000[97] = (String)Constants.cs<"c",14522>();
      var10000[98] = (String)Constants.cs<"c",14523>();
      var10000[99] = (String)Constants.cs<"c",14524>();
      var10000[100] = (String)Constants.cs<"c",14525>();
      var10000[101] = (String)Constants.cs<"c",14526>();
      var10000[102] = (String)Constants.cs<"c",14527>();
      var10000[103] = (String)Constants.cs<"c",14528>();
      var10000[104] = (String)Constants.cs<"c",14529>();
      var10000[105] = (String)Constants.cs<"c",14530>();
      var10000[106] = (String)Constants.cs<"c",14531>();
      var10000[107] = (String)Constants.cs<"c",14532>();
      var10000[108] = (String)Constants.cs<"c",14533>();
      var10000[109] = (String)Constants.cs<"c",14534>();
      var10000[110] = (String)Constants.cs<"c",14535>();
      var10000[111] = (String)Constants.cs<"c",14536>();
      var10000[112] = (String)Constants.cs<"c",14537>();
      var10000[113] = (String)Constants.cs<"c",14538>();
      var10000[114] = (String)Constants.cs<"c",14539>();
      var10000[115] = (String)Constants.cs<"c",14540>();
      var10000[116] = (String)Constants.cs<"c",14541>();
      var10000[117] = (String)Constants.cs<"c",14542>();
      var10000[118] = (String)Constants.cs<"c",14543>();
      var10000[119] = (String)Constants.cs<"c",14544>();
      var10000[120] = (String)Constants.cs<"c",14545>();
      var10000[121] = (String)Constants.cs<"c",14546>();
      var10000[122] = (String)Constants.cs<"c",14547>();
      var10000[123] = (String)Constants.cs<"c",14548>();
      var10000[124] = (String)Constants.cs<"c",14549>();
      var10000[125] = (String)Constants.cs<"c",14550>();
      var10000[126] = (String)Constants.cs<"c",14551>();
      var10000[127] = (String)Constants.cs<"c",14552>();
      var10000[128] = (String)Constants.cs<"c",14553>();
      var10000[129] = (String)Constants.cs<"c",14554>();
      var10000[130] = (String)Constants.cs<"c",14555>();
      var10000[131] = (String)Constants.cs<"c",14556>();
      var10000[132] = (String)Constants.cs<"c",14557>();
      var10000[133] = (String)Constants.cs<"c",14558>();
      var10000[134] = (String)Constants.cs<"c",14559>();
      var10000[135] = (String)Constants.cs<"c",14560>();
      var10000[136] = (String)Constants.cs<"c",14561>();
      var10000[137] = (String)Constants.cs<"c",14562>();
      var10000[138] = (String)Constants.cs<"c",14563>();
      var10000[139] = (String)Constants.cs<"c",14564>();
      var10000[140] = (String)Constants.cs<"c",14565>();
      var10000[141] = (String)Constants.cs<"c",14566>();
      var10000[142] = (String)Constants.cs<"c",14567>();
      var10000[143] = (String)Constants.cs<"c",14568>();
      var10000[144] = (String)Constants.cs<"c",14569>();
      var10000[145] = (String)Constants.cs<"c",14570>();
      var10000[146] = (String)Constants.cs<"c",14571>();
      var10000[147] = (String)Constants.cs<"c",14572>();
      var10000[148] = (String)Constants.cs<"c",14573>();
      var10000[149] = (String)Constants.cs<"c",14574>();
      var10000[150] = (String)Constants.cs<"c",14575>();
      var10000[151] = (String)Constants.cs<"c",14576>();
      var10000[152] = (String)Constants.cs<"c",14577>();
      var10000[153] = (String)Constants.cs<"c",14578>();
      var10000[154] = (String)Constants.cs<"c",14579>();
      var10000[155] = (String)Constants.cs<"c",14580>();
      var10000[156] = (String)Constants.cs<"c",14581>();
      var10000[157] = (String)Constants.cs<"c",14582>();
      var10000[158] = (String)Constants.cs<"c",14583>();
      var10000[159] = (String)Constants.cs<"c",14584>();
      var10000[160] = (String)Constants.cs<"c",14585>();
      var10000[161] = (String)Constants.cs<"c",14586>();
      var10000[162] = (String)Constants.cs<"c",14587>();
      var10000[163] = (String)Constants.cs<"c",14588>();
      var10000[164] = (String)Constants.cs<"c",14589>();
      var10000[165] = (String)Constants.cs<"c",14590>();
      var10000[166] = (String)Constants.cs<"c",14591>();
      var10000[167] = (String)Constants.cs<"c",14592>();
      var10000[168] = (String)Constants.cs<"c",14593>();
      var10000[169] = (String)Constants.cs<"c",14594>();
      var10000[170] = (String)Constants.cs<"c",14595>();
      var10000[171] = (String)Constants.cs<"c",14596>();
      var10000[172] = (String)Constants.cs<"c",14597>();
      var10000[173] = (String)Constants.cs<"c",14598>();
      var10000[174] = (String)Constants.cs<"c",14599>();
      var10000[175] = (String)Constants.cs<"c",14600>();
      var10000[176] = (String)Constants.cs<"c",14601>();
      var10000[177] = (String)Constants.cs<"c",14602>();
      var10000[178] = (String)Constants.cs<"c",14603>();
      var10000[179] = (String)Constants.cs<"c",14604>();
      var10000[180] = (String)Constants.cs<"c",14605>();
      var10000[181] = (String)Constants.cs<"c",14606>();
      var10000[182] = (String)Constants.cs<"c",14607>();
      var10000[183] = (String)Constants.cs<"c",14608>();
      var10000[184] = (String)Constants.cs<"c",14609>();
      var10000[185] = (String)Constants.cs<"c",14610>();
      var10000[186] = (String)Constants.cs<"c",14611>();
      var10000[187] = (String)Constants.cs<"c",14612>();
      var10000[188] = (String)Constants.cs<"c",14613>();
      var10000[189] = (String)Constants.cs<"c",14614>();
      var10000[190] = (String)Constants.cs<"c",14615>();
      var10000[191] = (String)Constants.cs<"c",14616>();
      var10000[192] = (String)Constants.cs<"c",14617>();
      var10000[193] = (String)Constants.cs<"c",14618>();
      var10000[194] = (String)Constants.cs<"c",14619>();
      var10000[195] = (String)Constants.cs<"c",14620>();
      var10000[196] = (String)Constants.cs<"c",14621>();
      var10000[197] = (String)Constants.cs<"c",14622>();
      var10000[198] = (String)Constants.cs<"c",14623>();
      var10000[199] = (String)Constants.cs<"c",14624>();
      var10000[200] = (String)Constants.cs<"c",14625>();
      var10000[201] = (String)Constants.cs<"c",14626>();
      var10000[202] = (String)Constants.cs<"c",14627>();
      var10000[203] = (String)Constants.cs<"c",14628>();
      var10000[204] = (String)Constants.cs<"c",14629>();
      var10000[205] = (String)Constants.cs<"c",14630>();
      var10000[206] = (String)Constants.cs<"c",14631>();
      var10000[207] = (String)Constants.cs<"c",14632>();
      var10000[208] = (String)Constants.cs<"c",14633>();
      var10000[209] = (String)Constants.cs<"c",14634>();
      var10000[210] = (String)Constants.cs<"c",14635>();
      var10000[211] = (String)Constants.cs<"c",14636>();
      var10000[212] = (String)Constants.cs<"c",14637>();
      var10000[213] = (String)Constants.cs<"c",14638>();
      var10000[214] = (String)Constants.cs<"c",14639>();
      var10000[215] = (String)Constants.cs<"c",14640>();
      var10000[216] = (String)Constants.cs<"c",14641>();
      var10000[217] = (String)Constants.cs<"c",14642>();
      var10000[218] = (String)Constants.cs<"c",14643>();
      var10000[219] = (String)Constants.cs<"c",14644>();
      var10000[220] = (String)Constants.cs<"c",14645>();
      var10000[221] = (String)Constants.cs<"c",14646>();
      var10000[222] = (String)Constants.cs<"c",14647>();
      var10000[223] = (String)Constants.cs<"c",14648>();
      var10000[224] = (String)Constants.cs<"c",14649>();
      var10000[225] = (String)Constants.cs<"c",14650>();
      var10000[226] = (String)Constants.cs<"c",14651>();
      var10000[227] = (String)Constants.cs<"c",14652>();
      var10000[228] = (String)Constants.cs<"c",14653>();
      var10000[229] = (String)Constants.cs<"c",14654>();
      var10000[230] = (String)Constants.cs<"c",14655>();
      var10000[231] = (String)Constants.cs<"c",14656>();
      var10000[232] = (String)Constants.cs<"c",14657>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",14658>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",14659>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",25170>(), 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",14660>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",25171>(), 0L);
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
                     j[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",14661>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",14662>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",14663>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",25172>(), 0L);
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
         if (var8 != 204 && var8 != 'V' && var8 != 'o' && var8 != 'd') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 252) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",14664>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",14665>()))
            .append((String)Constants.cs<"c",14666>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
            (String)Constants.cs<"c",14667>() + (String)Constants.cs<"c",14668>() + var1 + (String)Constants.cs<"c",14669>() + var2.toString(), var5
         );
      }
   }
}
