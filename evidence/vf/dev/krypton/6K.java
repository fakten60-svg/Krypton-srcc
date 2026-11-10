package dev.krypton;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_640;
import net.minecraft.class_8685;

public class 6k extends 5u {
   private 4T 3v;
   private static final 2l 0;
   private 4D 5;
   private 4j 3g;
   private 4d 4;
   private static final int 9;
   private static final int 3;
   private List 3m;
   private final Map 2;
   private WeakReference 3o;
   private int 85;
   private long 1;
   private List 3P;
   private float 8;
   private float 6;
   private static final long b = dev.krypton.d.a(-4145067199220660819L, 2695438828954488616L, MethodHandles.lookup().lookupClass()).a(144125881351105L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long o;
   private static final Object[] p = new Object[207];
   private static final String[] q = new String[207];

   public _k/* $VF was: 6k*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",40086>()) & (long)Constants.cl<"c",40087>();
      super(var3);
      e<"H">(this, e<"Ç">((long)Constants.cl<"c",40088>(), var1), (long)Constants.cl<"c",40089>(), var1);
      this.2 = new HashMap();
      e<"H">(this, new WeakReference(null), (long)Constants.cl<"c",40090>(), var1);
      e<"H">(this, o, (long)Constants.cl<"c",40091>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 3*/();

   private void _0/* $VF was: 60*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      e<"H">(this, e<"Ç">((long)Constants.cl<"c",40092>(), var2), (long)Constants.cl<"c",40093>(), var2);
      e<"Ü">(e<"J">(this, (long)Constants.cl<"c",40094>(), var2), (long)Constants.cl<"c",40095>(), var2);
      e<"Ü">(e<"J">(this, (long)Constants.cl<"c",40096>(), var2), (long)Constants.cl<"c",40097>(), var2);
      e<"H">(this, c<"u">((int)Constants.ci<"c",4830>(), (long)Constants.cl<"c",40098>() ^ var2), (long)Constants.cl<"c",40099>(), var2);
   }

   @3T
   public void _/* $VF was: 7*/(78 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6k.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40100 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40101 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40102 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40103 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40104 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40105 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40106 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40107 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40108 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40109 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40110 ]
      // 03d: land
      // 03e: dup2
      // 03f: bipush 48
      // 041: lushr
      // 042: l2i
      // 043: istore 12
      // 045: dup2
      // 046: bipush 16
      // 048: lshl
      // 049: bipush 32
      // 04b: lushr
      // 04c: l2i
      // 04d: istore 13
      // 04f: dup2
      // 050: bipush 48
      // 052: lshl
      // 053: bipush 48
      // 055: lushr
      // 056: l2i
      // 057: istore 14
      // 059: pop2
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40111 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40112 ]
      // 062: land
      // 063: lstore 15
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40113 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40114 ]
      // 06d: land
      // 06e: dup2
      // 06f: bipush 32
      // 071: lushr
      // 072: l2i
      // 073: istore 17
      // 075: dup2
      // 076: bipush 32
      // 078: lshl
      // 079: bipush 48
      // 07b: lushr
      // 07c: l2i
      // 07d: istore 18
      // 07f: dup2
      // 080: bipush 48
      // 082: lshl
      // 083: bipush 48
      // 085: lushr
      // 086: l2i
      // 087: istore 19
      // 089: pop2
      // 08a: pop2
      // 08b: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 08e: astore 20
      // 090: aload 0
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40115 ]
      // 094: lload 2
      // 095: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40116 ]
      // 09d: lload 2
      // 09e: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: astore 21
      // 0a5: aload 21
      // 0a7: aload 20
      // 0a9: ifnonnull 12b
      // 0ac: ifnonnull 129
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: aload 20
      // 0b9: ifnonnull 110
      // 0bc: goto 0c3
      // 0bf: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c2: athrow
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40117 ]
      // 0c6: lload 2
      // 0c7: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40118 ]
      // 0cf: lload 2
      // 0d0: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ifeq 108
      // 0d8: goto 0df
      // 0db: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0de: athrow
      // 0df: aload 0
      // 0e0: aload 20
      // 0e2: ifnonnull 110
      // 0e5: goto 0ec
      // 0e8: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eb: athrow
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40119 ]
      // 0ef: lload 2
      // 0f0: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40120 ]
      // 0f8: lload 2
      // 0f9: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ifne 128
      // 101: goto 108
      // 104: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 107: athrow
      // 108: aload 0
      // 109: goto 110
      // 10c: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10f: athrow
      // 110: lload 6
      // 112: bipush 1
      // 113: anewarray 238
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40121 ]
      // 122: lload 2
      // 123: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: return
      // 129: aload 21
      // 12b: aload 0
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40122 ]
      // 12f: lload 2
      // 130: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/ref/WeakReference; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40123 ]
      // 138: lload 2
      // 139: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: if_acmpeq 174
      // 141: aload 0
      // 142: lload 6
      // 144: bipush 1
      // 145: anewarray 238
      // 148: dup_x2
      // 149: dup_x2
      // 14a: pop
      // 14b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14e: bipush 0
      // 14f: swap
      // 150: aastore
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40124 ]
      // 154: lload 2
      // 155: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 0
      // 15b: new java/lang/ref/WeakReference
      // 15e: dup
      // 15f: aload 21
      // 161: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40125 ]
      // 167: lload 2
      // 168: invokedynamic H (Ljava/lang/Object;Ljava/lang/ref/WeakReference;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: goto 174
      // 170: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 173: athrow
      // 174: aload 0
      // 175: aload 20
      // 177: ifnonnull 1c6
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40126 ]
      // 17d: lload 2
      // 17e: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40127 ]
      // 186: lload 2
      // 187: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ifnonnull 1c5
      // 18f: goto 196
      // 192: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 195: athrow
      // 196: aload 0
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40128 ]
      // 19a: lload 2
      // 19b: invokedynamic Ç (JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40129 ]
      // 1a3: lload 2
      // 1a4: invokedynamic H (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 0
      // 1aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4831 ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40130 ]
      // 1b0: lload 2
      // 1b1: lxor
      // 1b2: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40131 ]
      // 1ba: lload 2
      // 1bb: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: return
      // 1c1: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c4: athrow
      // 1c5: aload 0
      // 1c6: aload 20
      // 1c8: ifnonnull 1f1
      // 1cb: dup
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40132 ]
      // 1cf: lload 2
      // 1d0: invokedynamic J (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: dup_x1
      // 1d6: bipush 1
      // 1d7: isub
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40133 ]
      // 1db: lload 2
      // 1dc: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ifle 1f0
      // 1e4: goto 1eb
      // 1e7: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ea: athrow
      // 1eb: return
      // 1ec: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ef: athrow
      // 1f0: aload 0
      // 1f1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4832 ]
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40134 ]
      // 1f7: lload 2
      // 1f8: lxor
      // 1f9: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40135 ]
      // 201: lload 2
      // 202: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: new java/util/HashMap
      // 20a: dup
      // 20b: invokespecial java/util/HashMap.<init> ()V
      // 20e: astore 22
      // 210: aload 21
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40136 ]
      // 215: lload 2
      // 216: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40137 ]
      // 21e: lload 2
      // 21f: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: astore 23
      // 226: aload 23
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40138 ]
      // 22b: lload 2
      // 22c: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ifeq 27d
      // 234: aload 23
      // 236: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40139 ]
      // 239: lload 2
      // 23a: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: checkcast net/minecraft/class_640
      // 242: astore 24
      // 244: aload 20
      // 246: aload 22
      // 248: aload 24
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40140 ]
      // 24d: lload 2
      // 24e: invokedynamic Ü (Ljava/lang/Object;JJ)Lcom/mojang/authlib/GameProfile; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40141 ]
      // 256: lload 2
      // 257: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40142 ]
      // 25f: lload 2
      // 260: invokedynamic X (JJ)Ljava/util/Locale; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40143 ]
      // 268: lload 2
      // 269: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: aload 24
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40144 ]
      // 273: lload 2
      // 274: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: pop
      // 27a: ifnull 226
      // 27d: new java/util/ArrayList
      // 280: dup
      // 281: invokespecial java/util/ArrayList.<init> ()V
      // 284: astore 23
      // 286: aload 0
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40145 ]
      // 28a: lload 2
      // 28b: invokedynamic J (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: lload 4
      // 292: bipush 1
      // 293: anewarray 238
      // 296: dup_x2
      // 297: dup_x2
      // 298: pop
      // 299: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29c: bipush 0
      // 29d: swap
      // 29e: aastore
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40146 ]
      // 2a2: lload 2
      // 2a3: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40147 ]
      // 2ab: lload 2
      // 2ac: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: astore 24
      // 2b3: aload 24
      // 2b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40148 ]
      // 2b8: lload 2
      // 2b9: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: ifeq 507
      // 2c1: aload 24
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40149 ]
      // 2c6: lload 2
      // 2c7: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: checkcast java/lang/String
      // 2cf: astore 25
      // 2d1: aload 20
      // 2d3: ifnonnull 52a
      // 2d6: aload 25
      // 2d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40150 ]
      // 2db: lload 2
      // 2dc: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: astore 26
      // 2e3: aload 26
      // 2e5: aload 20
      // 2e7: ifnonnull 318
      // 2ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40151 ]
      // 2ed: lload 2
      // 2ee: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: ifeq 304
      // 2f6: goto 2fd
      // 2f9: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fc: athrow
      // 2fd: goto 2b3
      // 300: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 303: athrow
      // 304: aload 26
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40152 ]
      // 309: lload 2
      // 30a: invokedynamic X (JJ)Ljava/util/Locale; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40153 ]
      // 312: lload 2
      // 313: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: astore 27
      // 31a: aload 22
      // 31c: aload 27
      // 31e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40154 ]
      // 321: lload 2
      // 322: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: checkcast net/minecraft/class_640
      // 32a: astore 28
      // 32c: aload 28
      // 32e: aload 20
      // 330: ifnonnull 359
      // 333: ifnull 479
      // 336: goto 33d
      // 339: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33c: athrow
      // 33d: aload 0
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40155 ]
      // 341: lload 2
      // 342: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: aload 27
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40156 ]
      // 34c: lload 2
      // 34d: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: goto 359
      // 355: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 358: athrow
      // 359: checkcast dev/krypton/23
      // 35c: astore 29
      // 35e: aload 29
      // 360: aload 20
      // 362: ifnonnull 3ba
      // 365: ifnonnull 3b8
      // 368: goto 36f
      // 36b: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36e: athrow
      // 36f: new dev/krypton/23
      // 372: dup
      // 373: aload 28
      // 375: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40157 ]
      // 378: lload 2
      // 379: invokedynamic Ü (Ljava/lang/Object;JJ)Lcom/mojang/authlib/GameProfile; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40158 ]
      // 381: lload 2
      // 382: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40159 ]
      // 38a: lload 2
      // 38b: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40160 ]
      // 393: lload 2
      // 394: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: lload 8
      // 39b: invokespecial dev/krypton/23.<init> (Lnet/minecraft/class_2960;J)V
      // 39e: astore 29
      // 3a0: aload 0
      // 3a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40161 ]
      // 3a4: lload 2
      // 3a5: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: aload 27
      // 3ac: aload 29
      // 3ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40162 ]
      // 3b1: lload 2
      // 3b2: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: pop
      // 3b8: aload 29
      // 3ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40163 ]
      // 3bd: lload 2
      // 3be: invokedynamic J (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: aload 20
      // 3c5: ifnonnull 473
      // 3c8: ifne 407
      // 3cb: goto 3d2
      // 3ce: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d1: athrow
      // 3d2: aload 0
      // 3d3: lload 15
      // 3d5: aload 27
      // 3d7: aload 29
      // 3d9: aload 28
      // 3db: bipush 4
      // 3dc: anewarray 238
      // 3df: dup_x1
      // 3e0: swap
      // 3e1: bipush 3
      // 3e2: swap
      // 3e3: aastore
      // 3e4: dup_x1
      // 3e5: swap
      // 3e6: bipush 2
      // 3e7: swap
      // 3e8: aastore
      // 3e9: dup_x1
      // 3ea: swap
      // 3eb: bipush 1
      // 3ec: swap
      // 3ed: aastore
      // 3ee: dup_x2
      // 3ef: dup_x2
      // 3f0: pop
      // 3f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f4: bipush 0
      // 3f5: swap
      // 3f6: aastore
      // 3f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40164 ]
      // 3fa: lload 2
      // 3fb: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: goto 407
      // 403: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 406: athrow
      // 407: aload 23
      // 409: new dev/krypton/79
      // 40c: dup
      // 40d: aload 28
      // 40f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40165 ]
      // 412: lload 2
      // 413: invokedynamic Ü (Ljava/lang/Object;JJ)Lcom/mojang/authlib/GameProfile; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40166 ]
      // 41b: lload 2
      // 41c: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: bipush 1
      // 422: new java/lang/StringBuilder
      // 425: dup
      // 426: invokespecial java/lang/StringBuilder.<init> ()V
      // 429: aload 28
      // 42b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40167 ]
      // 42e: lload 2
      // 42f: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40168 ]
      // 437: lload 2
      // 438: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4833 ]
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40169 ]
      // 443: lload 2
      // 444: lxor
      // 445: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40170 ]
      // 44d: lload 2
      // 44e: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 453: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40171 ]
      // 456: lload 2
      // 457: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: aload 29
      // 45e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40172 ]
      // 461: lload 2
      // 462: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: invokespecial dev/krypton/79.<init> (Ljava/lang/String;ZLjava/lang/String;Lnet/minecraft/class_2960;)V
      // 46a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40173 ]
      // 46d: lload 2
      // 46e: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 473: pop
      // 474: aload 20
      // 476: ifnull 502
      // 479: aload 0
      // 47a: aload 20
      // 47c: ifnonnull 4cf
      // 47f: goto 486
      // 482: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 485: athrow
      // 486: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40174 ]
      // 489: lload 2
      // 48a: invokedynamic J (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: lload 10
      // 491: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40175 ]
      // 494: lload 2
      // 495: invokedynamic Ü (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49a: ifeq 502
      // 49d: goto 4a4
      // 4a0: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a3: athrow
      // 4a4: aload 0
      // 4a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40176 ]
      // 4a8: lload 2
      // 4a9: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: aload 27
      // 4b0: aload 26
      // 4b2: iload 12
      // 4b4: i2s
      // 4b5: iload 13
      // 4b7: iload 14
      // 4b9: i2s
      // 4ba: invokedynamic apply (Ljava/lang/String;SIS)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/6k.9 (Ljava/lang/String;SISLjava/lang/String;)Ldev/krypton/23;, (Ljava/lang/String;)Ldev/krypton/23; ]
      // 4bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40177 ]
      // 4c2: lload 2
      // 4c3: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c8: goto 4cf
      // 4cb: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4ce: athrow
      // 4cf: checkcast dev/krypton/23
      // 4d2: astore 29
      // 4d4: aload 23
      // 4d6: new dev/krypton/79
      // 4d9: dup
      // 4da: aload 26
      // 4dc: bipush 0
      // 4dd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4834 ]
      // 4e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40178 ]
      // 4e3: lload 2
      // 4e4: lxor
      // 4e5: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: aload 29
      // 4ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40179 ]
      // 4ef: lload 2
      // 4f0: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f5: invokespecial dev/krypton/79.<init> (Ljava/lang/String;ZLjava/lang/String;Lnet/minecraft/class_2960;)V
      // 4f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40180 ]
      // 4fb: lload 2
      // 4fc: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 501: pop
      // 502: aload 20
      // 504: ifnull 2b3
      // 507: aload 23
      // 509: iload 17
      // 50b: iload 18
      // 50d: iload 19
      // 50f: i2c
      // 510: invokedynamic compare (IIC)Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, dev/krypton/6k.3 (IICLdev/krypton/79;Ldev/krypton/79;)I, (Ldev/krypton/79;Ldev/krypton/79;)I ]
      // 515: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40181 ]
      // 518: lload 2
      // 519: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: aload 0
      // 51f: aload 23
      // 521: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40182 ]
      // 524: lload 2
      // 525: invokedynamic H (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: return
   }

   private void _S/* $VF was: 5S*/(Object[] var1) {
      23 var3 = (23)var1[2];
      String var4 = (String)var1[1];
      long var5 = (Long)var1[0];
      var5 = b ^ var5;
      long var7 = (var5 ^ (long)Constants.cl<"c",40183>()) & (long)Constants.cl<"c",40184>();
      e<"H">(var3, (boolean)c<"u">((int)Constants.ci<"c",4835>(), (long)Constants.cl<"c",40185>() ^ var5), (long)Constants.cl<"c",40186>(), var5);
      GameProfile var10 = e<"Ü">((class_640)var1[3], (long)Constants.cl<"c",40187>(), var5);
      class_8685 var11 = e<"Ç">(var10, (long)Constants.cl<"c",40188>(), var5);
      0Z[] var10000 = 7G.1();
      e<"H">(var3, e<"Ü">(e<"Ü">(var11, (long)Constants.cl<"c",40189>(), var5), (long)Constants.cl<"c",40190>(), var5), (long)Constants.cl<"c",40191>(), var5);
      0Z[] var9 = var10000;

      label22: {
         label21: {
            try {
               var16 = e<"Ü">(
                  e<"J">(this, (long)Constants.cl<"c",40192>(), var5),
                  e<"Ü">(var10, (long)Constants.cl<"c",40193>(), var5),
                  (long)Constants.cl<"c",40194>(),
                  var5
               );
               if (var9 != null) {
                  break label22;
               }

               if (!var16) {
                  break label21;
               }
            } catch (2Q var14) {
               throw a(var14);
            }

            var16 = false;
            break label22;
         }

         var16 = true;
      }

      boolean var12 = var16;
      WeakReference var13 = e<"J">(this, (long)Constants.cl<"c",40195>(), var5);
      e<"Ü">(
         e<"Ü">(
            e<"Ü">(e<"J">(this, (long)Constants.cl<"c",40196>(), var5), (long)Constants.cl<"c",40197>(), var5), var10, (long)Constants.cl<"c",40198>(), var5
         ),
         this::4,
         (long)Constants.cl<"c",40199>(),
         var5
      );
   }

   @3T
   public void _/* $VF was: 8*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6k.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40200 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40201 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40202 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40203 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40204 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40205 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40206 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40207 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40208 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40209 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40210 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40211 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40212 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40213 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40214 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40215 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40216 ]
      // 05e: land
      // 05f: lstore 18
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40217 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40218 ]
      // 069: land
      // 06a: lstore 20
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40219 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40220 ]
      // 074: land
      // 075: lstore 22
      // 077: dup2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40221 ]
      // 07b: lxor
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40222 ]
      // 07f: land
      // 080: lstore 24
      // 082: dup2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40223 ]
      // 086: lxor
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40224 ]
      // 08a: land
      // 08b: lstore 26
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40225 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40226 ]
      // 095: land
      // 096: lstore 28
      // 098: dup2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40227 ]
      // 09c: lxor
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40228 ]
      // 0a0: land
      // 0a1: lstore 30
      // 0a3: dup2
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40229 ]
      // 0a7: lxor
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40230 ]
      // 0ab: land
      // 0ac: lstore 32
      // 0ae: dup2
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40231 ]
      // 0b2: lxor
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40232 ]
      // 0b6: land
      // 0b7: lstore 34
      // 0b9: dup2
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40233 ]
      // 0bd: lxor
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40234 ]
      // 0c1: land
      // 0c2: lstore 36
      // 0c4: pop2
      // 0c5: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0c8: astore 38
      // 0ca: aload 0
      // 0cb: aload 38
      // 0cd: ifnonnull 0f4
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40235 ]
      // 0d3: lload 2
      // 0d4: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40236 ]
      // 0dc: lload 2
      // 0dd: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ifnull 145
      // 0e5: goto 0ec
      // 0e8: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: goto 0f4
      // 0f0: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: aload 38
      // 0f6: ifnonnull 12f
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40237 ]
      // 0fc: lload 2
      // 0fd: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40238 ]
      // 105: lload 2
      // 106: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifnull 145
      // 10e: goto 115
      // 111: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: aload 0
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40239 ]
      // 119: lload 2
      // 11a: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/ref/WeakReference; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40240 ]
      // 122: lload 2
      // 123: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: goto 12f
      // 12b: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12e: athrow
      // 12f: aload 0
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40241 ]
      // 133: lload 2
      // 134: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40242 ]
      // 13c: lload 2
      // 13d: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: if_acmpeq 14a
      // 145: return
      // 146: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 149: athrow
      // 14a: lload 22
      // 14c: bipush 1
      // 14d: anewarray 238
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40243 ]
      // 15c: lload 2
      // 15d: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: astore 39
      // 164: aload 38
      // 166: aload 0
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40244 ]
      // 16a: lload 2
      // 16b: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40245 ]
      // 173: lload 2
      // 174: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40246 ]
      // 17c: lload 2
      // 17d: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: i2d
      // 183: dstore 40
      // 185: aload 0
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40247 ]
      // 189: lload 2
      // 18a: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40248 ]
      // 192: lload 2
      // 193: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40249 ]
      // 19b: lload 2
      // 19c: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: istore 42
      // 1a3: aload 0
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40250 ]
      // 1a7: lload 2
      // 1a8: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40251 ]
      // 1b0: lload 2
      // 1b1: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40252 ]
      // 1b9: lload 2
      // 1ba: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: istore 43
      // 1c1: aload 39
      // 1c3: lload 14
      // 1c5: bipush 1
      // 1c6: anewarray 238
      // 1c9: dup_x2
      // 1ca: dup_x2
      // 1cb: pop
      // 1cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cf: bipush 0
      // 1d0: swap
      // 1d1: aastore
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40253 ]
      // 1d5: lload 2
      // 1d6: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: d2f
      // 1dc: fstore 44
      // 1de: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4836 ]
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40254 ]
      // 1e4: lload 2
      // 1e5: lxor
      // 1e6: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: astore 45
      // 1ed: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4837 ]
      // 1f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40255 ]
      // 1f3: lload 2
      // 1f4: lxor
      // 1f5: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: astore 46
      // 1fc: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 668 ]
      // 1ff: fstore 47
      // 201: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 669 ]
      // 204: fstore 48
      // 206: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 670 ]
      // 209: fstore 49
      // 20b: fload 44
      // 20d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 671 ]
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40256 ]
      // 213: lload 2
      // 214: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 672 ]
      // 21c: fadd
      // 21d: fstore 50
      // 21f: lload 30
      // 221: bipush 1
      // 222: anewarray 238
      // 225: dup_x2
      // 226: dup_x2
      // 227: pop
      // 228: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22b: bipush 0
      // 22c: swap
      // 22d: aastore
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40257 ]
      // 231: lload 2
      // 232: invokedynamic Ç (Ljava/lang/Object;JJ)J bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: lstore 51
      // 239: ifnonnull 2fc
      // 23c: aload 0
      // 23d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40258 ]
      // 240: lload 2
      // 241: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: aload 0
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40259 ]
      // 24a: lload 2
      // 24b: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: if_acmpne 27d
      // 253: goto 25a
      // 256: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 259: athrow
      // 25a: aload 0
      // 25b: aload 38
      // 25d: ifnonnull 3af
      // 260: goto 267
      // 263: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 266: athrow
      // 267: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40260 ]
      // 26a: lload 2
      // 26b: invokedynamic J (Ljava/lang/Object;JJ)J bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: lload 51
      // 272: lcmp
      // 273: ifeq 3ae
      // 276: goto 27d
      // 279: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27c: athrow
      // 27d: aload 0
      // 27e: aload 0
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40261 ]
      // 282: lload 2
      // 283: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40262 ]
      // 28b: lload 2
      // 28c: invokedynamic H (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: aload 0
      // 292: lload 51
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40263 ]
      // 297: lload 2
      // 298: invokedynamic H (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: aload 0
      // 29e: aload 39
      // 2a0: lload 16
      // 2a2: aload 45
      // 2a4: bipush 2
      // 2a5: anewarray 238
      // 2a8: dup_x1
      // 2a9: swap
      // 2aa: bipush 1
      // 2ab: swap
      // 2ac: aastore
      // 2ad: dup_x2
      // 2ae: dup_x2
      // 2af: pop
      // 2b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b3: bipush 0
      // 2b4: swap
      // 2b5: aastore
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40264 ]
      // 2b9: lload 2
      // 2ba: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: d2f
      // 2c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40265 ]
      // 2c3: lload 2
      // 2c4: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: aload 0
      // 2ca: aload 39
      // 2cc: lload 16
      // 2ce: aload 46
      // 2d0: bipush 2
      // 2d1: anewarray 238
      // 2d4: dup_x1
      // 2d5: swap
      // 2d6: bipush 1
      // 2d7: swap
      // 2d8: aastore
      // 2d9: dup_x2
      // 2da: dup_x2
      // 2db: pop
      // 2dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2df: bipush 0
      // 2e0: swap
      // 2e1: aastore
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40266 ]
      // 2e5: lload 2
      // 2e6: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: d2f
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40267 ]
      // 2ef: lload 2
      // 2f0: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: goto 2fc
      // 2f8: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fb: athrow
      // 2fc: bipush 0
      // 2fd: istore 53
      // 2ff: iload 53
      // 301: aload 0
      // 302: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40268 ]
      // 305: lload 2
      // 306: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40269 ]
      // 30e: lload 2
      // 30f: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: if_icmpge 3ae
      // 317: aload 0
      // 318: aload 38
      // 31a: ifnonnull 3af
      // 31d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40270 ]
      // 320: lload 2
      // 321: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: iload 53
      // 328: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40271 ]
      // 32b: lload 2
      // 32c: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: checkcast dev/krypton/79
      // 334: astore 54
      // 336: aload 38
      // 338: aload 54
      // 33a: aload 39
      // 33c: aload 54
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40272 ]
      // 341: lload 2
      // 342: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: lload 16
      // 349: dup2_x1
      // 34a: pop2
      // 34b: bipush 2
      // 34c: anewarray 238
      // 34f: dup_x1
      // 350: swap
      // 351: bipush 1
      // 352: swap
      // 353: aastore
      // 354: dup_x2
      // 355: dup_x2
      // 356: pop
      // 357: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35a: bipush 0
      // 35b: swap
      // 35c: aastore
      // 35d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40273 ]
      // 360: lload 2
      // 361: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: d2f
      // 367: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40274 ]
      // 36a: lload 2
      // 36b: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: aload 54
      // 372: aload 39
      // 374: aload 54
      // 376: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40275 ]
      // 379: lload 2
      // 37a: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: lload 16
      // 381: dup2_x1
      // 382: pop2
      // 383: bipush 2
      // 384: anewarray 238
      // 387: dup_x1
      // 388: swap
      // 389: bipush 1
      // 38a: swap
      // 38b: aastore
      // 38c: dup_x2
      // 38d: dup_x2
      // 38e: pop
      // 38f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 392: bipush 0
      // 393: swap
      // 394: aastore
      // 395: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40276 ]
      // 398: lload 2
      // 399: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: d2f
      // 39f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40277 ]
      // 3a2: lload 2
      // 3a3: invokedynamic H (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: iinc 53 1
      // 3ab: ifnull 2ff
      // 3ae: aload 0
      // 3af: aload 38
      // 3b1: ifnonnull 3d8
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40278 ]
      // 3b7: lload 2
      // 3b8: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40279 ]
      // 3c0: lload 2
      // 3c1: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: ifeq 3e4
      // 3c9: goto 3d0
      // 3cc: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3cf: athrow
      // 3d0: aload 0
      // 3d1: goto 3d8
      // 3d4: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d7: athrow
      // 3d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40280 ]
      // 3db: lload 2
      // 3dc: invokedynamic J (Ljava/lang/Object;JJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: goto 3e7
      // 3e4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 673 ]
      // 3e7: fstore 53
      // 3e9: bipush 0
      // 3ea: istore 54
      // 3ec: iload 54
      // 3ee: aload 0
      // 3ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40281 ]
      // 3f2: lload 2
      // 3f3: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40282 ]
      // 3fb: lload 2
      // 3fc: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: if_icmpge 457
      // 404: aload 0
      // 405: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40283 ]
      // 408: lload 2
      // 409: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: iload 54
      // 410: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40284 ]
      // 413: lload 2
      // 414: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 419: checkcast dev/krypton/79
      // 41c: astore 55
      // 41e: fload 53
      // 420: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 674 ]
      // 423: aload 55
      // 425: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40285 ]
      // 428: lload 2
      // 429: invokedynamic J (Ljava/lang/Object;JJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: fadd
      // 42f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 675 ]
      // 432: fadd
      // 433: aload 38
      // 435: ifnonnull 467
      // 438: aload 55
      // 43a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40286 ]
      // 43d: lload 2
      // 43e: invokedynamic J (Ljava/lang/Object;JJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: fadd
      // 444: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40287 ]
      // 447: lload 2
      // 448: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: fstore 53
      // 44f: aload 38
      // 451: iinc 54 1
      // 454: ifnull 3ec
      // 457: fload 48
      // 459: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 676 ]
      // 45c: fadd
      // 45d: aload 0
      // 45e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40288 ]
      // 461: lload 2
      // 462: invokedynamic J (Ljava/lang/Object;JJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: fadd
      // 468: fstore 54
      // 46a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 677 ]
      // 46d: fload 47
      // 46f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 678 ]
      // 472: fmul
      // 473: fload 53
      // 475: fload 54
      // 477: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40289 ]
      // 47a: lload 2
      // 47b: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: fadd
      // 481: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40290 ]
      // 484: lload 2
      // 485: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: fstore 55
      // 48c: fload 47
      // 48e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 679 ]
      // 491: fmul
      // 492: fload 49
      // 494: fadd
      // 495: bipush 1
      // 496: aload 0
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40291 ]
      // 49a: lload 2
      // 49b: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40292 ]
      // 4a3: lload 2
      // 4a4: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40293 ]
      // 4ac: lload 2
      // 4ad: invokedynamic Ç (IIJJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: i2f
      // 4b3: fload 50
      // 4b5: fmul
      // 4b6: fadd
      // 4b7: fstore 56
      // 4b9: aload 0
      // 4ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40294 ]
      // 4bd: lload 2
      // 4be: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40295 ]
      // 4c6: lload 2
      // 4c7: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: astore 57
      // 4ce: aload 0
      // 4cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40296 ]
      // 4d2: lload 2
      // 4d3: invokedynamic J (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: lload 10
      // 4da: bipush 1
      // 4db: anewarray 238
      // 4de: dup_x2
      // 4df: dup_x2
      // 4e0: pop
      // 4e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e4: bipush 0
      // 4e5: swap
      // 4e6: aastore
      // 4e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40297 ]
      // 4ea: lload 2
      // 4eb: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: aload 38
      // 4f2: ifnonnull 554
      // 4f5: ifeq 552
      // 4f8: goto 4ff
      // 4fb: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4fe: athrow
      // 4ff: aload 0
      // 500: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40298 ]
      // 503: lload 2
      // 504: invokedynamic J (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: fload 55
      // 50b: f2d
      // 50c: dload 40
      // 50e: ddiv
      // 50f: lload 34
      // 511: dup2_x2
      // 512: pop2
      // 513: aload 57
      // 515: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40299 ]
      // 518: lload 2
      // 519: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: i2d
      // 51f: bipush 3
      // 520: anewarray 238
      // 523: dup_x2
      // 524: dup_x2
      // 525: pop
      // 526: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 529: bipush 2
      // 52a: swap
      // 52b: aastore
      // 52c: dup_x2
      // 52d: dup_x2
      // 52e: pop
      // 52f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 532: bipush 1
      // 533: swap
      // 534: aastore
      // 535: dup_x2
      // 536: dup_x2
      // 537: pop
      // 538: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53b: bipush 0
      // 53c: swap
      // 53d: aastore
      // 53e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40300 ]
      // 541: lload 2
      // 542: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: dload 40
      // 549: dmul
      // 54a: d2f
      // 54b: goto 560
      // 54e: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 551: athrow
      // 552: iload 42
      // 554: i2f
      // 555: fload 55
      // 557: fsub
      // 558: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2377 ]
      // 55b: dload 40
      // 55d: dmul
      // 55e: d2f
      // 55f: fsub
      // 560: fstore 58
      // 562: aload 0
      // 563: aload 38
      // 565: ifnonnull 59b
      // 568: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40301 ]
      // 56b: lload 2
      // 56c: invokedynamic J (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: lload 10
      // 573: bipush 1
      // 574: anewarray 238
      // 577: dup_x2
      // 578: dup_x2
      // 579: pop
      // 57a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 57d: bipush 0
      // 57e: swap
      // 57f: aastore
      // 580: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40302 ]
      // 583: lload 2
      // 584: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: ifeq 5e9
      // 58c: goto 593
      // 58f: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 592: athrow
      // 593: aload 0
      // 594: goto 59b
      // 597: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59a: athrow
      // 59b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40303 ]
      // 59e: lload 2
      // 59f: invokedynamic J (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a4: fload 56
      // 5a6: f2d
      // 5a7: dload 40
      // 5a9: ddiv
      // 5aa: aload 57
      // 5ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40304 ]
      // 5af: lload 2
      // 5b0: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: i2d
      // 5b6: lload 8
      // 5b8: dup2_x2
      // 5b9: pop2
      // 5ba: bipush 3
      // 5bb: anewarray 238
      // 5be: dup_x2
      // 5bf: dup_x2
      // 5c0: pop
      // 5c1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5c4: bipush 2
      // 5c5: swap
      // 5c6: aastore
      // 5c7: dup_x2
      // 5c8: dup_x2
      // 5c9: pop
      // 5ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5cd: bipush 1
      // 5ce: swap
      // 5cf: aastore
      // 5d0: dup_x2
      // 5d1: dup_x2
      // 5d2: pop
      // 5d3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d6: bipush 0
      // 5d7: swap
      // 5d8: aastore
      // 5d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40305 ]
      // 5dc: lload 2
      // 5dd: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e2: dload 40
      // 5e4: dmul
      // 5e5: d2f
      // 5e6: goto 5f0
      // 5e9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2378 ]
      // 5ec: dload 40
      // 5ee: dmul
      // 5ef: d2f
      // 5f0: fstore 59
      // 5f2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4838 ]
      // 5f5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 680 ]
      // 5f8: fload 58
      // 5fa: iload 42
      // 5fc: i2f
      // 5fd: fload 55
      // 5ff: fsub
      // 600: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40306 ]
      // 603: lload 2
      // 604: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40307 ]
      // 60c: lload 2
      // 60d: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 612: fstore 58
      // 614: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40308 ]
      // 617: lload 2
      // 618: lxor
      // 619: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 681 ]
      // 61c: fload 59
      // 61e: iload 43
      // 620: i2f
      // 621: fload 56
      // 623: fsub
      // 624: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40309 ]
      // 627: lload 2
      // 628: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40310 ]
      // 630: lload 2
      // 631: invokedynamic Ç (FFJJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 636: fstore 59
      // 638: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63d: fload 58
      // 63f: dload 40
      // 641: d2f
      // 642: fdiv
      // 643: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40311 ]
      // 646: lload 2
      // 647: invokedynamic Ç (FJJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64c: fload 59
      // 64e: dload 40
      // 650: d2f
      // 651: fdiv
      // 652: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40312 ]
      // 655: lload 2
      // 656: invokedynamic Ç (FJJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65b: lload 20
      // 65d: dup2_x1
      // 65e: pop2
      // 65f: fload 55
      // 661: dload 40
      // 663: d2f
      // 664: fdiv
      // 665: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40313 ]
      // 668: lload 2
      // 669: invokedynamic Ç (FJJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66e: fload 56
      // 670: dload 40
      // 672: d2f
      // 673: fdiv
      // 674: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40314 ]
      // 677: lload 2
      // 678: invokedynamic Ç (FJJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67d: bipush 6
      // 67f: anewarray 238
      // 682: dup_x1
      // 683: swap
      // 684: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 687: bipush 5
      // 688: swap
      // 689: aastore
      // 68a: dup_x1
      // 68b: swap
      // 68c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 68f: bipush 4
      // 690: swap
      // 691: aastore
      // 692: dup_x1
      // 693: swap
      // 694: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 697: bipush 3
      // 698: swap
      // 699: aastore
      // 69a: dup_x2
      // 69b: dup_x2
      // 69c: pop
      // 69d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a0: bipush 2
      // 6a1: swap
      // 6a2: aastore
      // 6a3: dup_x1
      // 6a4: swap
      // 6a5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6a8: bipush 1
      // 6a9: swap
      // 6aa: aastore
      // 6ab: dup_x1
      // 6ac: swap
      // 6ad: bipush 0
      // 6ae: swap
      // 6af: aastore
      // 6b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40315 ]
      // 6b3: lload 2
      // 6b4: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4839 ]
      // 6bc: lload 26
      // 6be: bipush 1
      // 6bf: anewarray 238
      // 6c2: dup_x2
      // 6c3: dup_x2
      // 6c4: pop
      // 6c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c8: bipush 0
      // 6c9: swap
      // 6ca: aastore
      // 6cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40316 ]
      // 6ce: lload 2
      // 6cf: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d4: astore 60
      // 6d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40317 ]
      // 6d9: lload 2
      // 6da: lxor
      // 6db: lload 36
      // 6dd: bipush 1
      // 6de: anewarray 238
      // 6e1: dup_x2
      // 6e2: dup_x2
      // 6e3: pop
      // 6e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e7: bipush 0
      // 6e8: swap
      // 6e9: aastore
      // 6ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40318 ]
      // 6ed: lload 2
      // 6ee: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f3: fload 58
      // 6f5: f2d
      // 6f6: lload 12
      // 6f8: dup2_x2
      // 6f9: pop2
      // 6fa: fload 59
      // 6fc: f2d
      // 6fd: fload 58
      // 6ff: fload 55
      // 701: fadd
      // 702: f2d
      // 703: fload 59
      // 705: fload 56
      // 707: fadd
      // 708: f2d
      // 709: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2379 ]
      // 70c: aload 60
      // 70e: bipush 7
      // 710: anewarray 238
      // 713: dup_x1
      // 714: swap
      // 715: bipush 6
      // 717: swap
      // 718: aastore
      // 719: dup_x2
      // 71a: dup_x2
      // 71b: pop
      // 71c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 71f: bipush 5
      // 720: swap
      // 721: aastore
      // 722: dup_x2
      // 723: dup_x2
      // 724: pop
      // 725: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 728: bipush 4
      // 729: swap
      // 72a: aastore
      // 72b: dup_x2
      // 72c: dup_x2
      // 72d: pop
      // 72e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 731: bipush 3
      // 732: swap
      // 733: aastore
      // 734: dup_x2
      // 735: dup_x2
      // 736: pop
      // 737: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 73a: bipush 2
      // 73b: swap
      // 73c: aastore
      // 73d: dup_x2
      // 73e: dup_x2
      // 73f: pop
      // 740: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 743: bipush 1
      // 744: swap
      // 745: aastore
      // 746: dup_x2
      // 747: dup_x2
      // 748: pop
      // 749: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 74c: bipush 0
      // 74d: swap
      // 74e: aastore
      // 74f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40319 ]
      // 752: lload 2
      // 753: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 758: aload 0
      // 759: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40320 ]
      // 75c: lload 2
      // 75d: invokedynamic J (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 762: lload 18
      // 764: bipush 1
      // 765: anewarray 238
      // 768: dup_x2
      // 769: dup_x2
      // 76a: pop
      // 76b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 76e: bipush 0
      // 76f: swap
      // 770: aastore
      // 771: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40321 ]
      // 774: lload 2
      // 775: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77a: astore 61
      // 77c: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6k.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 781: fload 58
      // 783: fload 47
      // 785: fadd
      // 786: f2d
      // 787: fload 59
      // 789: fload 47
      // 78b: fadd
      // 78c: f2d
      // 78d: fload 48
      // 78f: f2d
      // 790: aload 61
      // 792: lload 6
      // 794: bipush 6
      // 796: anewarray 238
      // 799: dup_x2
      // 79a: dup_x2
      // 79b: pop
      // 79c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 79f: bipush 5
      // 7a0: swap
      // 7a1: aastore
      // 7a2: dup_x1
      // 7a3: swap
      // 7a4: bipush 4
      // 7a5: swap
      // 7a6: aastore
      // 7a7: dup_x2
      // 7a8: dup_x2
      // 7a9: pop
      // 7aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7ad: bipush 3
      // 7ae: swap
      // 7af: aastore
      // 7b0: dup_x2
      // 7b1: dup_x2
      // 7b2: pop
      // 7b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7b6: bipush 2
      // 7b7: swap
      // 7b8: aastore
      // 7b9: dup_x2
      // 7ba: dup_x2
      // 7bb: pop
      // 7bc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7bf: bipush 1
      // 7c0: swap
      // 7c1: aastore
      // 7c2: dup_x1
      // 7c3: swap
      // 7c4: bipush 0
      // 7c5: swap
      // 7c6: aastore
      // 7c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40322 ]
      // 7ca: lload 2
      // 7cb: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d0: aload 39
      // 7d2: lload 4
      // 7d4: bipush 1
      // 7d5: anewarray 238
      // 7d8: dup_x2
      // 7d9: dup_x2
      // 7da: pop
      // 7db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7de: bipush 0
      // 7df: swap
      // 7e0: aastore
      // 7e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40323 ]
      // 7e4: lload 2
      // 7e5: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ea: aload 39
      // 7ec: aload 45
      // 7ee: fload 58
      // 7f0: fload 47
      // 7f2: fadd
      // 7f3: fload 48
      // 7f5: fadd
      // 7f6: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 682 ]
      // 7f9: fadd
      // 7fa: f2d
      // 7fb: fload 59
      // 7fd: fload 47
      // 7ff: fadd
      // 800: fload 48
      // 802: fload 44
      // 804: fsub
      // 805: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 683 ]
      // 808: fdiv
      // 809: fadd
      // 80a: f2d
      // 80b: lload 24
      // 80d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40324 ]
      // 810: lload 2
      // 811: invokedynamic X (JJ)Ldev/krypton/2l; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 816: bipush 0
      // 817: bipush 6
      // 819: anewarray 238
      // 81c: dup_x1
      // 81d: swap
      // 81e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 821: bipush 5
      // 822: swap
      // 823: aastore
      // 824: dup_x1
      // 825: swap
      // 826: bipush 4
      // 827: swap
      // 828: aastore
      // 829: dup_x2
      // 82a: dup_x2
      // 82b: pop
      // 82c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82f: bipush 3
      // 830: swap
      // 831: aastore
      // 832: dup_x2
      // 833: dup_x2
      // 834: pop
      // 835: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 838: bipush 2
      // 839: swap
      // 83a: aastore
      // 83b: dup_x2
      // 83c: dup_x2
      // 83d: pop
      // 83e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 841: bipush 1
      // 842: swap
      // 843: aastore
      // 844: dup_x1
      // 845: swap
      // 846: bipush 0
      // 847: swap
      // 848: aastore
      // 849: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40325 ]
      // 84c: lload 2
      // 84d: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 852: pop2
      // 853: fload 59
      // 855: fload 47
      // 857: fadd
      // 858: fload 49
      // 85a: fadd
      // 85b: fstore 62
      // 85d: aload 0
      // 85e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40326 ]
      // 861: lload 2
      // 862: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 867: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40327 ]
      // 86a: lload 2
      // 86b: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 870: aload 38
      // 872: ifnonnull 8e6
      // 875: ifeq 8e5
      // 878: goto 87f
      // 87b: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87e: athrow
      // 87f: aload 39
      // 881: aload 46
      // 883: fload 58
      // 885: fload 47
      // 887: fadd
      // 888: f2d
      // 889: fload 62
      // 88b: fload 50
      // 88d: fload 44
      // 88f: fsub
      // 890: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 684 ]
      // 893: fdiv
      // 894: fadd
      // 895: f2d
      // 896: lload 24
      // 898: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40328 ]
      // 89b: lload 2
      // 89c: invokedynamic X (JJ)Ldev/krypton/2l; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a1: bipush 0
      // 8a2: bipush 6
      // 8a4: anewarray 238
      // 8a7: dup_x1
      // 8a8: swap
      // 8a9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 8ac: bipush 5
      // 8ad: swap
      // 8ae: aastore
      // 8af: dup_x1
      // 8b0: swap
      // 8b1: bipush 4
      // 8b2: swap
      // 8b3: aastore
      // 8b4: dup_x2
      // 8b5: dup_x2
      // 8b6: pop
      // 8b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8ba: bipush 3
      // 8bb: swap
      // 8bc: aastore
      // 8bd: dup_x2
      // 8be: dup_x2
      // 8bf: pop
      // 8c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8c3: bipush 2
      // 8c4: swap
      // 8c5: aastore
      // 8c6: dup_x2
      // 8c7: dup_x2
      // 8c8: pop
      // 8c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8cc: bipush 1
      // 8cd: swap
      // 8ce: aastore
      // 8cf: dup_x1
      // 8d0: swap
      // 8d1: bipush 0
      // 8d2: swap
      // 8d3: aastore
      // 8d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40329 ]
      // 8d7: lload 2
      // 8d8: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8dd: pop2
      // 8de: goto 8e5
      // 8e1: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e4: athrow
      // 8e5: bipush 0
      // 8e6: istore 63
      // 8e8: iload 63
      // 8ea: aload 0
      // 8eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40330 ]
      // 8ee: lload 2
      // 8ef: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40331 ]
      // 8f7: lload 2
      // 8f8: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fd: if_icmpge a44
      // 900: aload 0
      // 901: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40332 ]
      // 904: lload 2
      // 905: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90a: iload 63
      // 90c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40333 ]
      // 90f: lload 2
      // 910: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 915: checkcast dev/krypton/79
      // 918: astore 64
      // 91a: aload 38
      // 91c: fload 62
      // 91e: iload 63
      // 920: i2f
      // 921: fload 50
      // 923: fmul
      // 924: fadd
      // 925: fload 50
      // 927: fload 44
      // 929: fsub
      // 92a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 685 ]
      // 92d: fdiv
      // 92e: fadd
      // 92f: fstore 65
      // 931: ifnonnull a76
      // 934: aload 64
      // 936: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40334 ]
      // 939: lload 2
      // 93a: invokedynamic J (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93f: istore 66
      // 941: aload 39
      // 943: aload 64
      // 945: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40335 ]
      // 948: lload 2
      // 949: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94e: fload 58
      // 950: fload 47
      // 952: fadd
      // 953: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 686 ]
      // 956: fadd
      // 957: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 687 ]
      // 95a: fadd
      // 95b: f2d
      // 95c: fload 65
      // 95e: f2d
      // 95f: iload 66
      // 961: ifeq 974
      // 964: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40336 ]
      // 967: lload 2
      // 968: invokedynamic X (JJ)Ldev/krypton/2l; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96d: goto 97d
      // 970: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 973: athrow
      // 974: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40337 ]
      // 977: lload 2
      // 978: invokedynamic X (JJ)Ldev/krypton/2l; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97d: iload 66
      // 97f: lload 24
      // 981: dup2_x2
      // 982: pop2
      // 983: bipush 6
      // 985: anewarray 238
      // 988: dup_x1
      // 989: swap
      // 98a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 98d: bipush 5
      // 98e: swap
      // 98f: aastore
      // 990: dup_x1
      // 991: swap
      // 992: bipush 4
      // 993: swap
      // 994: aastore
      // 995: dup_x2
      // 996: dup_x2
      // 997: pop
      // 998: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99b: bipush 3
      // 99c: swap
      // 99d: aastore
      // 99e: dup_x2
      // 99f: dup_x2
      // 9a0: pop
      // 9a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9a4: bipush 2
      // 9a5: swap
      // 9a6: aastore
      // 9a7: dup_x2
      // 9a8: dup_x2
      // 9a9: pop
      // 9aa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9ad: bipush 1
      // 9ae: swap
      // 9af: aastore
      // 9b0: dup_x1
      // 9b1: swap
      // 9b2: bipush 0
      // 9b3: swap
      // 9b4: aastore
      // 9b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40338 ]
      // 9b8: lload 2
      // 9b9: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9be: pop2
      // 9bf: aload 39
      // 9c1: aload 64
      // 9c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40339 ]
      // 9c6: lload 2
      // 9c7: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9cc: fload 58
      // 9ce: fload 55
      // 9d0: fadd
      // 9d1: fload 47
      // 9d3: fsub
      // 9d4: aload 64
      // 9d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40340 ]
      // 9d9: lload 2
      // 9da: invokedynamic J (Ljava/lang/Object;JJ)F bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9df: fsub
      // 9e0: f2d
      // 9e1: fload 65
      // 9e3: f2d
      // 9e4: iload 66
      // 9e6: ifeq 9f2
      // 9e9: aload 61
      // 9eb: goto 9fb
      // 9ee: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9f1: athrow
      // 9f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40341 ]
      // 9f5: lload 2
      // 9f6: invokedynamic X (JJ)Ldev/krypton/2l; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fb: bipush 0
      // 9fc: lload 24
      // 9fe: dup2_x2
      // 9ff: pop2
      // a00: bipush 6
      // a02: anewarray 238
      // a05: dup_x1
      // a06: swap
      // a07: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a0a: bipush 5
      // a0b: swap
      // a0c: aastore
      // a0d: dup_x1
      // a0e: swap
      // a0f: bipush 4
      // a10: swap
      // a11: aastore
      // a12: dup_x2
      // a13: dup_x2
      // a14: pop
      // a15: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a18: bipush 3
      // a19: swap
      // a1a: aastore
      // a1b: dup_x2
      // a1c: dup_x2
      // a1d: pop
      // a1e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a21: bipush 2
      // a22: swap
      // a23: aastore
      // a24: dup_x2
      // a25: dup_x2
      // a26: pop
      // a27: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a2a: bipush 1
      // a2b: swap
      // a2c: aastore
      // a2d: dup_x1
      // a2e: swap
      // a2f: bipush 0
      // a30: swap
      // a31: aastore
      // a32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40342 ]
      // a35: lload 2
      // a36: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3b: pop2
      // a3c: aload 38
      // a3e: iinc 63 1
      // a41: ifnull 8e8
      // a44: aload 39
      // a46: lload 28
      // a48: bipush 1
      // a49: anewarray 238
      // a4c: dup_x2
      // a4d: dup_x2
      // a4e: pop
      // a4f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a52: bipush 0
      // a53: swap
      // a54: aastore
      // a55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40343 ]
      // a58: lload 2
      // a59: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5e: lload 32
      // a60: bipush 1
      // a61: anewarray 238
      // a64: dup_x2
      // a65: dup_x2
      // a66: pop
      // a67: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a6a: bipush 0
      // a6b: swap
      // a6c: aastore
      // a6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40344 ]
      // a70: lload 2
      // a71: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a76: aload 1
      // a77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40345 ]
      // a7a: lload 2
      // a7b: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40346 ]
      // a83: lload 2
      // a84: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a89: astore 63
      // a8b: aload 63
      // a8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40347 ]
      // a90: lload 2
      // a91: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a96: pop
      // a97: aload 63
      // a99: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2380 ]
      // a9c: dload 40
      // a9e: ddiv
      // a9f: d2f
      // aa0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40348 ]
      // aa3: lload 2
      // aa4: invokedynamic Ü (Ljava/lang/Object;FJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa9: pop
      // aaa: fload 58
      // aac: fload 47
      // aae: fadd
      // aaf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40349 ]
      // ab2: lload 2
      // ab3: invokedynamic Ç (FJJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab8: istore 64
      // aba: bipush 0
      // abb: istore 65
      // abd: iload 65
      // abf: aload 0
      // ac0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40350 ]
      // ac3: lload 2
      // ac4: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40351 ]
      // acc: lload 2
      // acd: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad2: if_icmpge c47
      // ad5: fload 62
      // ad7: iload 65
      // ad9: i2f
      // ada: fload 50
      // adc: fmul
      // add: fadd
      // ade: fload 50
      // ae0: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 688 ]
      // ae3: fsub
      // ae4: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 689 ]
      // ae7: fdiv
      // ae8: fadd
      // ae9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40352 ]
      // aec: lload 2
      // aed: invokedynamic Ç (FJJ)I bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af2: istore 66
      // af4: aload 38
      // af6: ifnonnull c53
      // af9: iload 66
      // afb: aload 38
      // afd: ifnonnull b2a
      // b00: goto b07
      // b03: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b06: athrow
      // b07: iload 43
      // b09: if_icmplt b1a
      // b0c: goto b13
      // b0f: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b12: athrow
      // b13: goto c47
      // b16: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b19: athrow
      // b1a: iload 66
      // b1c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4840 ]
      // b1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40353 ]
      // b22: lload 2
      // b23: lxor
      // b24: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b29: iadd
      // b2a: ifgt b30
      // b2d: goto c3f
      // b30: aload 0
      // b31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40354 ]
      // b34: lload 2
      // b35: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3a: iload 65
      // b3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40355 ]
      // b3f: lload 2
      // b40: invokedynamic Ü (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b45: checkcast dev/krypton/79
      // b48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40356 ]
      // b4b: lload 2
      // b4c: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b51: astore 67
      // b53: aload 1
      // b54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40357 ]
      // b57: lload 2
      // b58: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40358 ]
      // b60: lload 2
      // b61: invokedynamic X (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b66: aload 67
      // b68: iload 64
      // b6a: iload 66
      // b6c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 690 ]
      // b6f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 691 ]
      // b72: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4841 ]
      // b75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40359 ]
      // b78: lload 2
      // b79: lxor
      // b7a: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4842 ]
      // b82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40360 ]
      // b85: lload 2
      // b86: lxor
      // b87: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4843 ]
      // b8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40361 ]
      // b92: lload 2
      // b93: lxor
      // b94: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b99: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4844 ]
      // b9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40362 ]
      // b9f: lload 2
      // ba0: lxor
      // ba1: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4845 ]
      // ba9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40363 ]
      // bac: lload 2
      // bad: lxor
      // bae: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4846 ]
      // bb6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40364 ]
      // bb9: lload 2
      // bba: lxor
      // bbb: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40365 ]
      // bc3: lload 2
      // bc4: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc9: aload 1
      // bca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40366 ]
      // bcd: lload 2
      // bce: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40367 ]
      // bd6: lload 2
      // bd7: invokedynamic X (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdc: aload 67
      // bde: iload 64
      // be0: iload 66
      // be2: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 692 ]
      // be5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 693 ]
      // be8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4847 ]
      // beb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40368 ]
      // bee: lload 2
      // bef: lxor
      // bf0: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4848 ]
      // bf8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40369 ]
      // bfb: lload 2
      // bfc: lxor
      // bfd: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c02: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4849 ]
      // c05: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40370 ]
      // c08: lload 2
      // c09: lxor
      // c0a: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4850 ]
      // c12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40371 ]
      // c15: lload 2
      // c16: lxor
      // c17: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4851 ]
      // c1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40372 ]
      // c22: lload 2
      // c23: lxor
      // c24: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c29: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4852 ]
      // c2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40373 ]
      // c2f: lload 2
      // c30: lxor
      // c31: invokedynamic u (IJ)I bsm=dev/krypton/6k.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40374 ]
      // c39: lload 2
      // c3a: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3f: iinc 65 1
      // c42: aload 38
      // c44: ifnull abd
      // c47: aload 63
      // c49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40375 ]
      // c4c: lload 2
      // c4d: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c52: pop
      // c53: goto c67
      // c56: astore 68
      // c58: aload 63
      // c5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40376 ]
      // c5d: lload 2
      // c5e: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c63: pop
      // c64: aload 68
      // c66: athrow
      // c67: return
   }

   private void _/* $VF was: 4*/(WeakReference var1, String var2, 23 var3, boolean var4, class_8685 var5, long var6, Optional var8, Throwable var9) {
      var6 = b ^ var6;
      long var10 = (var6 ^ (long)Constants.cl<"c",40377>()) & (long)Constants.cl<"c",40378>();
      e<"Ü">(e<"J">(this, (long)Constants.cl<"c",40379>(), var6), this::7, (long)Constants.cl<"c",40380>(), var6);
   }

   private void _/* $VF was: 7*/(
      WeakReference param1, long param2, String param4, 23 param5, Throwable param6, Optional param7, boolean param8, class_8685 param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6k.b J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40381 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40382 ]
      // 0f: land
      // 10: lstore 10
      // 12: pop2
      // 13: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 16: astore 12
      // 18: aload 1
      // 19: aload 12
      // 1b: ifnonnull 57
      // 1e: aload 0
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40383 ]
      // 22: lload 2
      // 23: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/ref/WeakReference; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: if_acmpne 8e
      // 2b: goto 32
      // 2e: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31: athrow
      // 32: aload 1
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40384 ]
      // 36: lload 2
      // 37: lcmp
      // 38: ifle 89
      // 3b: aload 12
      // 3d: ifnonnull 89
      // 40: goto 47
      // 43: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46: athrow
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40385 ]
      // 4a: lload 2
      // 4b: invokedynamic Ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: goto 57
      // 53: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40386 ]
      // 5b: lload 2
      // 5c: invokedynamic J (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40387 ]
      // 64: lload 2
      // 65: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: if_acmpne 8e
      // 6d: aload 0
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40388 ]
      // 71: lload 2
      // 72: invokedynamic J (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: aload 4
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40389 ]
      // 7c: lload 2
      // 7d: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: goto 89
      // 85: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 88: athrow
      // 89: aload 5
      // 8b: if_acmpeq 93
      // 8e: return
      // 8f: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 92: athrow
      // 93: aload 6
      // 95: ifnonnull fd
      // 98: aload 7
      // 9a: ifnull fd
      // 9d: goto a4
      // a0: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a3: athrow
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40390 ]
      // a7: lload 2
      // a8: invokedynamic X (JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ifne fd
      // b0: goto b7
      // b3: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b6: athrow
      // b7: aload 5
      // b9: aload 7
      // bb: lload 10
      // bd: iload 8
      // bf: invokedynamic test (JZ)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/6k.3 (JZLnet/minecraft/class_8685;)Z, (Lnet/minecraft/class_8685;)Z ]
      // c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40391 ]
      // c7: lload 2
      // c8: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: aload 9
      // cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40392 ]
      // d2: lload 2
      // d3: invokedynamic Ü (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: checkcast net/minecraft/class_8685
      // db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40393 ]
      // de: lload 2
      // df: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40394 ]
      // e7: lload 2
      // e8: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40395 ]
      // f0: lload 2
      // f1: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_2960;JJ)V bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f6: goto fd
      // f9: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // fc: athrow
      // fd: return
   }

   private static boolean _/* $VF was: 3*/(long param0, boolean param2, class_8685 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6k.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 09: astore 4
      // 0b: iload 2
      // 0c: aload 4
      // 0e: ifnonnull 3c
      // 11: ifeq 3b
      // 14: goto 1b
      // 17: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a: athrow
      // 1b: aload 3
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 40396 ]
      // 1f: lload 0
      // 20: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6k.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: aload 4
      // 27: ifnonnull 3c
      // 2a: goto 31
      // 2d: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30: athrow
      // 31: ifeq 3f
      // 34: goto 3b
      // 37: invokestatic dev/krypton/6k.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a: athrow
      // 3b: bipush 1
      // 3c: goto 40
      // 3f: bipush 0
      // 40: ireturn
   }

   private static int _/* $VF was: 3*/(int var0, int var1, char var2, 79 var3, 79 var4) {
      long var5 = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ b;
      0Z[] var7 = 7G.1();

      boolean var10000;
      label39: {
         label38: {
            try {
               var10000 = e<"J">(var3, (long)Constants.cl<"c",40397>(), var5);
               if (var7 != null) {
                  break label39;
               }

               if (!var10000) {
                  break label38;
               }
            } catch (2Q var9) {
               throw a(var9);
            }

            var10000 = false;
            break label39;
         }

         var10000 = true;
      }

      try {
         boolean var10001 = e<"J">(var4, (long)Constants.cl<"c",40398>(), var5);
         if (var7 != null) {
            return e<"Ç">(var10000, var10001, (long)Constants.cl<"c",40399>(), var5);
         }

         if (!var10001) {
            return e<"Ç">(var10000, true, (long)Constants.cl<"c",40399>(), var5);
         }
      } catch (2Q var8) {
         throw a(var8);
      }

      return e<"Ç">(var10000, false, (long)Constants.cl<"c",40399>(), var5);
   }

   private static 23 _/* $VF was: 9*/(String var0, short var1, int var2, short var3, String var4) {
      long var5 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ b;
      long var7 = (var5 ^ (long)Constants.cl<"c",40400>()) & (long)Constants.cl<"c",40401>();
      return new 23(
         e<"Ü">(
            e<"Ü">(
               e<"Ç">(
                  e<"Ç">(
                     e<"Ü">(
                        e<"Ü">(
                           e<"Ü">(
                              e<"Ü">(
                                 new StringBuilder(),
                                 a<"q">((int)Constants.ci<"c",4853>(), (long)Constants.cl<"c",40402>() ^ var5),
                                 (long)Constants.cl<"c",40403>(),
                                 var5
                              ),
                              var0,
                              (long)Constants.cl<"c",40404>(),
                              var5
                           ),
                           (long)Constants.cl<"c",40405>(),
                           var5
                        ),
                        e<"X">((long)Constants.cl<"c",40406>(), var5),
                        (long)Constants.cl<"c",40407>(),
                        var5
                     ),
                     (long)Constants.cl<"c",40408>(),
                     var5
                  ),
                  (long)Constants.cl<"c",40409>(),
                  var5
               ),
               (long)Constants.cl<"c",40410>(),
               var5
            ),
            (long)Constants.cl<"c",40411>(),
            var5
         ),
         var7
      );
   }

   private void _/* $VF was: 6*/(long var1) {
      var1 = b ^ var1;
      e<"H">(this, c<"u">((int)Constants.ci<"c",4854>(), (long)Constants.cl<"c",40412>() ^ var1), (long)Constants.cl<"c",40413>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(6k.class, 196);
      long var25 = b ^ 19807722567283L;
      long var27 = (var25 ^ 146506940912930226L) & 6725492621699185149L;
      b();
      Cipher var16;
      Cipher var10000 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)(var25 << var17 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[33];
      int var21 = 0;
      String var20 = "éÆé\u009b¦ãv\u0001\u001af9\u0017Î3kÇ \\I°Ãl¸W\u008bf«´¼ª{´ê1ïý\u00152äà\u0096\u0007(Ë\u0097°ñ\u0082` &mÒÞ^\u0082_Výà8Òò\u0002çö}£tÐU\u0091E¾ú\\\u008e'\u0016éÅè\u0018*35<rÞ\u0084ß?\u0085~¯\u0000û8^Ì>\u0094¶Ax\u009d, J¤ßUÜ\u0092!p\u008eMF\u008bH\u0016\"\u000fÖ¨¨üþ\u0000\u009e\u0092ãvaPw\u001ef°\u0010-Â`Ét\u001e\u0003\t\u0084a\u0083Xìõ§#\u0010è\u0000\u008aylÄ9 \u0017ãN¢Ê¿L\u009d\u0010\u0091\u0004&9 \u009d\u0095àTaÊ7Ó°\u001bS\u0010y\u0006Z'\u0017Df\u0013\u008d\u0086®sÕú©+\u0018Õ§Á\u0087Ùæ¯*ÑºÒò%«¨¹;%ªÀÚ®HI øÚ®bªÆÿ÷õ\u009cÚeÙ\u008aB\u0084×_ö°ß\u0098À\u0097¿3lÍq\u009f\u0015\u0004 \u001bJ^Ì\u000f\bà°}q@³\u0005õß¡Í=°ìPG\u009buqÈûà³Û.R L~zá\u008cjnë\u0089\u0083\u0019\f¦\u0083ù\u001c\u0016¿è¦Ehí\u0084¢Ã«§»¯O©\u00184Û#\u009eàÏ#ªÇíù¼\u0014X|\u0003õ¡c³Òæ¡\u009d \u008fso>jpïh[\u000b\u001eU\u0082CádwÓ\u0011wùt\u0014|õù?euV\u0017ü\u0018\u008f)a¬\u001eoý\u009an_\"ð<\u0094Ì¯§è¿sükC\u0005 \u0081\u007f^f\u0091½q\u0018\u009dE¹=ÿF\u009c\u001aHÎL\u0011R¬÷Æ$(c$\u0097|\u008eg CºÌZìb5î4\u009ej\\.¦A¨\u009bì7·NPl\u0004füô\u000eCP\fð\u0010gýi²Zø\u0099ß\u0089\u0003%J<%%·\u0010\u0004\u0085\u0097\u0096u£#¤bFÒª3\u0000¸?\u0010ÿW\r\u0087ZR\u0081Ú÷V\u0095ZûëÏð\u00102o»VÁ\u001d\u0017b\u0012J\u007fv\u0010¦Z\u0093 \"u\u0082\u0014ªL\u0087\u0010¹¯I'@o¼\b<G'Æ\u0092'·´\u001aèÓÏ\u001a·NÎ\u0010\u0098À\u009bÄJm©\u008aç Îßý\fÝ\u0087\u0018c¶?\u0012,Ù\u0095/2>\u008e+n\u0094Ì\u0091WVE\u0091\u0010\u0096ÉR îTdÓÔc5ü\u0093\u001f\u0082-sÏé\u009b\u0000\u0089a£ßôÄdCj\u00ad!(b\u008dO\u0010õËoE\u0081X»4¦\u000fz\u000e\u001fMÁè\u0010©A\u00178UÏ\u0080\u0091\u0097ÃQÊ\u00ad1ú\u008b\u0010Ö\u0084\u001dÃ\u0099)*4Ú±°Â»\u001fËÏ\u0010\u0082®ã%\u0002LÛÜu¯²y\u0098Î\u0087Ô\u0010v\u0092W{û}·!\u009b&;?\"\u009e\tv";
      int var22 = "éÆé\u009b¦ãv\u0001\u001af9\u0017Î3kÇ \\I°Ãl¸W\u008bf«´¼ª{´ê1ïý\u00152äà\u0096\u0007(Ë\u0097°ñ\u0082` &mÒÞ^\u0082_Výà8Òò\u0002çö}£tÐU\u0091E¾ú\\\u008e'\u0016éÅè\u0018*35<rÞ\u0084ß?\u0085~¯\u0000û8^Ì>\u0094¶Ax\u009d, J¤ßUÜ\u0092!p\u008eMF\u008bH\u0016\"\u000fÖ¨¨üþ\u0000\u009e\u0092ãvaPw\u001ef°\u0010-Â`Ét\u001e\u0003\t\u0084a\u0083Xìõ§#\u0010è\u0000\u008aylÄ9 \u0017ãN¢Ê¿L\u009d\u0010\u0091\u0004&9 \u009d\u0095àTaÊ7Ó°\u001bS\u0010y\u0006Z'\u0017Df\u0013\u008d\u0086®sÕú©+\u0018Õ§Á\u0087Ùæ¯*ÑºÒò%«¨¹;%ªÀÚ®HI øÚ®bªÆÿ÷õ\u009cÚeÙ\u008aB\u0084×_ö°ß\u0098À\u0097¿3lÍq\u009f\u0015\u0004 \u001bJ^Ì\u000f\bà°}q@³\u0005õß¡Í=°ìPG\u009buqÈûà³Û.R L~zá\u008cjnë\u0089\u0083\u0019\f¦\u0083ù\u001c\u0016¿è¦Ehí\u0084¢Ã«§»¯O©\u00184Û#\u009eàÏ#ªÇíù¼\u0014X|\u0003õ¡c³Òæ¡\u009d \u008fso>jpïh[\u000b\u001eU\u0082CádwÓ\u0011wùt\u0014|õù?euV\u0017ü\u0018\u008f)a¬\u001eoý\u009an_\"ð<\u0094Ì¯§è¿sükC\u0005 \u0081\u007f^f\u0091½q\u0018\u009dE¹=ÿF\u009c\u001aHÎL\u0011R¬÷Æ$(c$\u0097|\u008eg CºÌZìb5î4\u009ej\\.¦A¨\u009bì7·NPl\u0004füô\u000eCP\fð\u0010gýi²Zø\u0099ß\u0089\u0003%J<%%·\u0010\u0004\u0085\u0097\u0096u£#¤bFÒª3\u0000¸?\u0010ÿW\r\u0087ZR\u0081Ú÷V\u0095ZûëÏð\u00102o»VÁ\u001d\u0017b\u0012J\u007fv\u0010¦Z\u0093 \"u\u0082\u0014ªL\u0087\u0010¹¯I'@o¼\b<G'Æ\u0092'·´\u001aèÓÏ\u001a·NÎ\u0010\u0098À\u009bÄJm©\u008aç Îßý\fÝ\u0087\u0018c¶?\u0012,Ù\u0095/2>\u008e+n\u0094Ì\u0091WVE\u0091\u0010\u0096ÉR îTdÓÔc5ü\u0093\u001f\u0082-sÏé\u009b\u0000\u0089a£ßôÄdCj\u00ad!(b\u008dO\u0010õËoE\u0081X»4¦\u000fz\u000e\u001fMÁè\u0010©A\u00178UÏ\u0080\u0091\u0097ÃQÊ\u00ad1ú\u008b\u0010Ö\u0084\u001dÃ\u0099)*4Ú±°Â»\u001fËÏ\u0010\u0082®ã%\u0002LÛÜu¯²y\u0098Î\u0087Ô\u0010v\u0092W{û}·!\u009b&;?\"\u009e\tv"
         .length();
      char var19 = 16;
      int var31 = -1;

      label64:
      while (true) {
         String var32 = var20.substring(++var31, var31 + var19);
         int var10001 = -1;

         while (true) {
            byte[] var24 = var16.doFinal(var32.getBytes("ISO-8859-1"));
            String var45 = a(var24).intern();
            switch (var10001) {
               case 0:
                  var23[var21++] = var45;
                  if ((var31 += var19) >= var22) {
                     c = var23;
                     d = new String[33];
                     k = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var25 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[42];
                     int var8 = 0;
                     String var9 = "\u0096MG\u009f\u0097:ÎE\u0092:Í]©É\u001dCÎtüî\u0087\u0090\u009a\u0010¢³\u001a¥72Ø7Æ\u000fÁå\u007f\u0080lcÂß\u0085á»¼\u009dà²æXn´Ò\u0089°7ÐF·\u0088ç¹)BÏ¢Èý[÷P[ño\u008e\u0099b\u009cÙ~zâç\u0006Dm\u0002ÁVpè\u0096©\u0010\u0000}¯èÜÉ\u008a\u0090\u0080¾OÖ¸goé×\u0083³ì÷¼\u009e\u008dæ\u000f«^+ôîºØxsÚöl&»¹\u0085ús\"°l1\u0085Ï%\u008a\u0085-¼ËI½B\u0006\u0003\u008cqúßcÊ$éÊà\u0001ÀV\u0014\u0018\u001c¸_\u0019l,áË\u0010zO\u008fÓ\u0098-f\u0088=½Vâ\u000buLfï\u0090Øy+u\u001b\u009fÔ\u001b:\u009e»#\u0002\\í\u001fr\n\"®GR\u0097ö>ÖxËÌ\u009d\u0006\u0019ý¯\u001eb\u0088äÅòD_9R\u0080;7\tä°\u0081?\u0098÷['×&Ú\r%]<ê-Ù\\\u0000^\u0084È\u009e\u00ad\u009f;R|w±Z\n¾\u008d0\u009fïá\u0000ß:Ê0\u0091\u0000\u008dqxR>;\u0094ÝØsæD\u008b\u0018ù?\b+\u0080\u009a=é¶\u0082\u0088.7¼";
                     int var10 = "\u0096MG\u009f\u0097:ÎE\u0092:Í]©É\u001dCÎtüî\u0087\u0090\u009a\u0010¢³\u001a¥72Ø7Æ\u000fÁå\u007f\u0080lcÂß\u0085á»¼\u009dà²æXn´Ò\u0089°7ÐF·\u0088ç¹)BÏ¢Èý[÷P[ño\u008e\u0099b\u009cÙ~zâç\u0006Dm\u0002ÁVpè\u0096©\u0010\u0000}¯èÜÉ\u008a\u0090\u0080¾OÖ¸goé×\u0083³ì÷¼\u009e\u008dæ\u000f«^+ôîºØxsÚöl&»¹\u0085ús\"°l1\u0085Ï%\u008a\u0085-¼ËI½B\u0006\u0003\u008cqúßcÊ$éÊà\u0001ÀV\u0014\u0018\u001c¸_\u0019l,áË\u0010zO\u008fÓ\u0098-f\u0088=½Vâ\u000buLfï\u0090Øy+u\u001b\u009fÔ\u001b:\u009e»#\u0002\\í\u001fr\n\"®GR\u0097ö>ÖxËÌ\u009d\u0006\u0019ý¯\u001eb\u0088äÅòD_9R\u0080;7\tä°\u0081?\u0098÷['×&Ú\r%]<ê-Ù\\\u0000^\u0084È\u009e\u00ad\u009f;R|w±Z\n¾\u008d0\u009fïá\u0000ß:Ê0\u0091\u0000\u008dqxR>;\u0094ÝØsæD\u008b\u0018ù?\b+\u0080\u009a=é¶\u0082\u0088.7¼"
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var35 = var11;
                        var10001 = var8++;
                        long var49 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte var54 = -1;

                        while (true) {
                           long var13 = var49;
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
                           long var57 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           switch (var54) {
                              case 0:
                                 var35[var10001] = var57;
                                 if (var7 >= var10) {
                                    i = var11;
                                    j = new Integer[42];
                                    3 = c<"u">(32007, var25 ^ 4740928898966895639L);
                                    9 = c<"u">(5408, var25 ^ 8375395952263451689L);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 223017341527069663L;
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
                                    long var52 = (var4[0] & 255L) << 56
                                       | (var4[1] & 255L) << 48
                                       | (var4[2] & 255L) << 40
                                       | (var4[3] & 255L) << 32
                                       | (var4[4] & 255L) << 24
                                       | (var4[5] & 255L) << 16
                                       | (var4[6] & 255L) << 8
                                       | var4[7] & 255L;
                                    byte var43 = -1;
                                    o = var52;
                                    0 = new 2l(
                                       c<"u">(15287, 8851742264788253365L ^ var25),
                                       c<"u">(12769, 7434816980278407418L ^ var25),
                                       c<"u">(18210, 1538416703274911265L ^ var25),
                                       c<"u">(16917, 7281896150780674836L ^ var25),
                                       var27
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var35[var10001] = var57;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "ó\u000eUè\u0088-×Ý\u0018¬e\u0090.èÃ¶";
                                 var10 = "ó\u000eUè\u0088-×Ý\u0018¬e\u0090.èÃ¶".length();
                                 var7 = 0;
                           }

                           byte var42 = var7;
                           var7 += 8;
                           var12 = var9.substring(var42, var7).getBytes("ISO-8859-1");
                           var35 = var11;
                           var10001 = var8++;
                           var49 = (var12[0] & 255L) << 56
                              | (var12[1] & 255L) << 48
                              | (var12[2] & 255L) << 40
                              | (var12[3] & 255L) << 32
                              | (var12[4] & 255L) << 24
                              | (var12[5] & 255L) << 16
                              | (var12[6] & 255L) << 8
                              | var12[7] & 255L;
                           var54 = 0;
                        }
                     }
                  }

                  var19 = var20.charAt(var31);
                  break;
               default:
                  var23[var21++] = var45;
                  if ((var31 += var19) < var22) {
                     var19 = var20.charAt(var31);
                     continue label64;
                  }

                  var20 = "ÿ\u008f\u0001\u008f\u0080NãÝKÄ¨(|D¥\u0081:\u00904î\u0014\u000324\u0010pÔ\u008fUmÈ^MX\u0007 UûÛvÇ";
                  var22 = "ÿ\u008f\u0001\u008f\u0080NãÝKÄ¨(|D¥\u0081:\u00904î\u0014\u000324\u0010pÔ\u008fUmÈ^MX\u0007 UûÛvÇ".length();
                  var19 = 24;
                  var31 = -1;
            }

            var32 = var20.substring(++var31, var31 + var19);
            var10001 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",4855>() & var0[var4]) < 192) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",40414>()) ^ (int)Constants.ci<"c",4856>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",23902>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23903>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",23904>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",23905>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
            (String)Constants.cs<"c",23906>() + (String)Constants.cs<"c",23907>() + var1 + (String)Constants.cs<"c",23908>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",40415>()) ^ (int)Constants.ci<"c",4857>();
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",23909>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23910>()),
                  new IvParameterSpec(new byte[8])
               };
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",23911>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4858>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4859>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4860>()) << 8
            | var10[7] & (int)Constants.ci<"c",4861>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",23912>() + (String)Constants.cs<"c",23913>() + var1 + (String)Constants.cs<"c",23914>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 51;
               case 2 -> 4;
               case 3 -> 25;
               case 4 -> 1;
               case 5 -> 53;
               case 6 -> 56;
               case 7 -> 16;
               case 8 -> 60;
               case 9 -> 14;
               case 10 -> 57;
               case 11 -> 29;
               case 12 -> 40;
               case 13 -> 7;
               case 14 -> 26;
               case 15 -> 6;
               case 16 -> 23;
               case 17 -> 12;
               case 18 -> 44;
               case 19 -> 13;
               case 20 -> 63;
               case 21 -> 52;
               case 22 -> 15;
               case 23 -> 30;
               case 24 -> 48;
               case 25 -> 33;
               case 26 -> 42;
               case 27 -> 34;
               case 28 -> 0;
               case 29 -> 8;
               case 30 -> 27;
               case 31 -> 32;
               case 32 -> 50;
               case 33 -> 36;
               case 34 -> 47;
               case 35 -> 11;
               case 36 -> 9;
               case 37 -> 46;
               case 38 -> 37;
               case 39 -> 39;
               case 40 -> 45;
               case 41 -> 58;
               case 42 -> 55;
               case 43 -> 5;
               case 44 -> 10;
               case 45 -> 24;
               case 46 -> 49;
               case 47 -> 59;
               case 48 -> 19;
               case 49 -> 3;
               case 50 -> 18;
               case 51 -> 61;
               case 52 -> 62;
               case 53 -> 28;
               case 54 -> 31;
               case 55 -> 43;
               case 56 -> 17;
               case 57 -> 21;
               case 58 -> 22;
               case 59 -> 2;
               case 60 -> 35;
               case 61 -> 20;
               case 62 -> 54;
               default -> 41;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = p;
      p[0] = (String)Constants.cs<"c",23915>();
      var10000[1] = boolean.class;
      q[1] = (String)Constants.cs<"c",23916>();
      var10000[2] = (String)Constants.cs<"c",23917>();
      var10000[3] = float.class;
      q[3] = (String)Constants.cs<"c",23918>();
      var10000[4] = (String)Constants.cs<"c",23919>();
      var10000[5] = (String)Constants.cs<"c",23920>();
      var10000[6] = (String)Constants.cs<"c",23921>();
      var10000[7] = (String)Constants.cs<"c",23922>();
      var10000[8] = (String)Constants.cs<"c",23923>();
      var10000[9] = (String)Constants.cs<"c",23924>();
      var10000[10] = (String)Constants.cs<"c",23925>();
      var10000[11] = (String)Constants.cs<"c",23926>();
      var10000[12] = (String)Constants.cs<"c",23927>();
      var10000[13] = (String)Constants.cs<"c",23928>();
      var10000[14] = (String)Constants.cs<"c",23929>();
      var10000[15] = (String)Constants.cs<"c",23930>();
      var10000[16] = int.class;
      q[16] = (String)Constants.cs<"c",23931>();
      var10000[17] = void.class;
      q[17] = (String)Constants.cs<"c",23932>();
      var10000[18] = (String)Constants.cs<"c",23933>();
      var10000[19] = (String)Constants.cs<"c",23934>();
      var10000[20] = (String)Constants.cs<"c",23935>();
      var10000[21] = (String)Constants.cs<"c",23936>();
      var10000[22] = (String)Constants.cs<"c",23937>();
      var10000[23] = (String)Constants.cs<"c",23938>();
      var10000[24] = (String)Constants.cs<"c",23939>();
      var10000[25] = double.class;
      q[25] = (String)Constants.cs<"c",23940>();
      var10000[26] = (String)Constants.cs<"c",23941>();
      var10000[27] = (String)Constants.cs<"c",23942>();
      var10000[28] = (String)Constants.cs<"c",23943>();
      var10000[29] = (String)Constants.cs<"c",23944>();
      var10000[30] = (String)Constants.cs<"c",23945>();
      var10000[31] = (String)Constants.cs<"c",23946>();
      var10000[32] = (String)Constants.cs<"c",23947>();
      var10000[33] = (String)Constants.cs<"c",23948>();
      var10000[34] = (String)Constants.cs<"c",23949>();
      var10000[35] = (String)Constants.cs<"c",23950>();
      var10000[36] = (String)Constants.cs<"c",23951>();
      var10000[37] = (String)Constants.cs<"c",23952>();
      var10000[38] = (String)Constants.cs<"c",23953>();
      var10000[39] = long.class;
      q[39] = (String)Constants.cs<"c",23954>();
      var10000[40] = (String)Constants.cs<"c",23955>();
      var10000[41] = (String)Constants.cs<"c",23956>();
      var10000[42] = (String)Constants.cs<"c",23957>();
      var10000[43] = (String)Constants.cs<"c",23958>();
      var10000[44] = (String)Constants.cs<"c",23959>();
      var10000[45] = (String)Constants.cs<"c",23960>();
      var10000[46] = (String)Constants.cs<"c",23961>();
      var10000[47] = (String)Constants.cs<"c",23962>();
      var10000[48] = (String)Constants.cs<"c",23963>();
      var10000[49] = (String)Constants.cs<"c",23964>();
      var10000[50] = (String)Constants.cs<"c",23965>();
      var10000[51] = (String)Constants.cs<"c",23966>();
      var10000[52] = (String)Constants.cs<"c",23967>();
      var10000[53] = (String)Constants.cs<"c",23968>();
      var10000[54] = (String)Constants.cs<"c",23969>();
      var10000[55] = (String)Constants.cs<"c",23970>();
      var10000[56] = (String)Constants.cs<"c",23971>();
      var10000[57] = (String)Constants.cs<"c",23972>();
      var10000[58] = (String)Constants.cs<"c",23973>();
      var10000[59] = (String)Constants.cs<"c",23974>();
      var10000[60] = (String)Constants.cs<"c",23975>();
      var10000[61] = (String)Constants.cs<"c",23976>();
      var10000[62] = (String)Constants.cs<"c",23977>();
      var10000[63] = (String)Constants.cs<"c",23978>();
      var10000[64] = (String)Constants.cs<"c",23979>();
      var10000[65] = (String)Constants.cs<"c",23980>();
      var10000[66] = (String)Constants.cs<"c",23981>();
      var10000[67] = (String)Constants.cs<"c",23982>();
      var10000[68] = (String)Constants.cs<"c",23983>();
      var10000[69] = (String)Constants.cs<"c",23984>();
      var10000[70] = (String)Constants.cs<"c",23985>();
      var10000[71] = (String)Constants.cs<"c",23986>();
      var10000[72] = (String)Constants.cs<"c",23987>();
      var10000[73] = (String)Constants.cs<"c",23988>();
      var10000[74] = (String)Constants.cs<"c",23989>();
      var10000[75] = (String)Constants.cs<"c",23990>();
      var10000[76] = (String)Constants.cs<"c",23991>();
      var10000[77] = (String)Constants.cs<"c",23992>();
      var10000[78] = (String)Constants.cs<"c",23993>();
      var10000[79] = (String)Constants.cs<"c",23994>();
      var10000[80] = (String)Constants.cs<"c",23995>();
      var10000[81] = (String)Constants.cs<"c",23996>();
      var10000[82] = (String)Constants.cs<"c",23997>();
      var10000[83] = (String)Constants.cs<"c",23998>();
      var10000[84] = (String)Constants.cs<"c",23999>();
      var10000[85] = (String)Constants.cs<"c",24000>();
      var10000[86] = (String)Constants.cs<"c",24001>();
      var10000[87] = (String)Constants.cs<"c",24002>();
      var10000[88] = (String)Constants.cs<"c",24003>();
      var10000[89] = (String)Constants.cs<"c",24004>();
      var10000[90] = (String)Constants.cs<"c",24005>();
      var10000[91] = (String)Constants.cs<"c",24006>();
      var10000[92] = (String)Constants.cs<"c",24007>();
      var10000[93] = (String)Constants.cs<"c",24008>();
      var10000[94] = (String)Constants.cs<"c",24009>();
      var10000[95] = (String)Constants.cs<"c",24010>();
      var10000[96] = (String)Constants.cs<"c",24011>();
      var10000[97] = (String)Constants.cs<"c",24012>();
      var10000[98] = (String)Constants.cs<"c",24013>();
      var10000[99] = (String)Constants.cs<"c",24014>();
      var10000[100] = (String)Constants.cs<"c",24015>();
      var10000[101] = (String)Constants.cs<"c",24016>();
      var10000[102] = (String)Constants.cs<"c",24017>();
      var10000[103] = (String)Constants.cs<"c",24018>();
      var10000[104] = (String)Constants.cs<"c",24019>();
      var10000[105] = (String)Constants.cs<"c",24020>();
      var10000[106] = (String)Constants.cs<"c",24021>();
      var10000[107] = (String)Constants.cs<"c",24022>();
      var10000[108] = (String)Constants.cs<"c",24023>();
      var10000[109] = (String)Constants.cs<"c",24024>();
      var10000[110] = (String)Constants.cs<"c",24025>();
      var10000[111] = (String)Constants.cs<"c",24026>();
      var10000[112] = (String)Constants.cs<"c",24027>();
      var10000[113] = (String)Constants.cs<"c",24028>();
      var10000[114] = (String)Constants.cs<"c",24029>();
      var10000[115] = (String)Constants.cs<"c",24030>();
      var10000[116] = (String)Constants.cs<"c",24031>();
      var10000[117] = (String)Constants.cs<"c",24032>();
      var10000[118] = (String)Constants.cs<"c",24033>();
      var10000[119] = (String)Constants.cs<"c",24034>();
      var10000[120] = (String)Constants.cs<"c",24035>();
      var10000[121] = (String)Constants.cs<"c",24036>();
      var10000[122] = (String)Constants.cs<"c",24037>();
      var10000[123] = (String)Constants.cs<"c",24038>();
      var10000[124] = (String)Constants.cs<"c",24039>();
      var10000[125] = (String)Constants.cs<"c",24040>();
      var10000[126] = (String)Constants.cs<"c",24041>();
      var10000[127] = (String)Constants.cs<"c",24042>();
      var10000[128] = (String)Constants.cs<"c",24043>();
      var10000[129] = (String)Constants.cs<"c",24044>();
      var10000[130] = (String)Constants.cs<"c",24045>();
      var10000[131] = (String)Constants.cs<"c",24046>();
      var10000[132] = (String)Constants.cs<"c",24047>();
      var10000[133] = (String)Constants.cs<"c",24048>();
      var10000[134] = (String)Constants.cs<"c",24049>();
      var10000[135] = (String)Constants.cs<"c",24050>();
      var10000[136] = (String)Constants.cs<"c",24051>();
      var10000[137] = (String)Constants.cs<"c",24052>();
      var10000[138] = (String)Constants.cs<"c",24053>();
      var10000[139] = (String)Constants.cs<"c",24054>();
      var10000[140] = (String)Constants.cs<"c",24055>();
      var10000[141] = (String)Constants.cs<"c",24056>();
      var10000[142] = (String)Constants.cs<"c",24057>();
      var10000[143] = (String)Constants.cs<"c",24058>();
      var10000[144] = (String)Constants.cs<"c",24059>();
      var10000[145] = (String)Constants.cs<"c",24060>();
      var10000[146] = (String)Constants.cs<"c",24061>();
      var10000[147] = (String)Constants.cs<"c",24062>();
      var10000[148] = (String)Constants.cs<"c",24063>();
      var10000[149] = (String)Constants.cs<"c",24064>();
      var10000[150] = (String)Constants.cs<"c",24065>();
      var10000[151] = (String)Constants.cs<"c",24066>();
      var10000[152] = (String)Constants.cs<"c",24067>();
      var10000[153] = (String)Constants.cs<"c",24068>();
      var10000[154] = (String)Constants.cs<"c",24069>();
      var10000[155] = (String)Constants.cs<"c",24070>();
      var10000[156] = (String)Constants.cs<"c",24071>();
      var10000[157] = (String)Constants.cs<"c",24072>();
      var10000[158] = (String)Constants.cs<"c",24073>();
      var10000[159] = (String)Constants.cs<"c",24074>();
      var10000[160] = (String)Constants.cs<"c",24075>();
      var10000[161] = (String)Constants.cs<"c",24076>();
      var10000[162] = (String)Constants.cs<"c",24077>();
      var10000[163] = (String)Constants.cs<"c",24078>();
      var10000[164] = (String)Constants.cs<"c",24079>();
      var10000[165] = (String)Constants.cs<"c",24080>();
      var10000[166] = (String)Constants.cs<"c",24081>();
      var10000[167] = (String)Constants.cs<"c",24082>();
      var10000[168] = (String)Constants.cs<"c",24083>();
      var10000[169] = (String)Constants.cs<"c",24084>();
      var10000[170] = (String)Constants.cs<"c",24085>();
      var10000[171] = (String)Constants.cs<"c",24086>();
      var10000[172] = (String)Constants.cs<"c",24087>();
      var10000[173] = (String)Constants.cs<"c",24088>();
      var10000[174] = (String)Constants.cs<"c",24089>();
      var10000[175] = (String)Constants.cs<"c",24090>();
      var10000[176] = (String)Constants.cs<"c",24091>();
      var10000[177] = (String)Constants.cs<"c",24092>();
      var10000[178] = (String)Constants.cs<"c",24093>();
      var10000[179] = (String)Constants.cs<"c",24094>();
      var10000[180] = (String)Constants.cs<"c",24095>();
      var10000[181] = (String)Constants.cs<"c",24096>();
      var10000[182] = (String)Constants.cs<"c",24097>();
      var10000[183] = (String)Constants.cs<"c",24098>();
      var10000[184] = (String)Constants.cs<"c",24099>();
      var10000[185] = (String)Constants.cs<"c",24100>();
      var10000[186] = (String)Constants.cs<"c",24101>();
      var10000[187] = (String)Constants.cs<"c",24102>();
      var10000[188] = (String)Constants.cs<"c",24103>();
      var10000[189] = (String)Constants.cs<"c",24104>();
      var10000[190] = (String)Constants.cs<"c",24105>();
      var10000[191] = (String)Constants.cs<"c",24106>();
      var10000[192] = (String)Constants.cs<"c",24107>();
      var10000[193] = (String)Constants.cs<"c",24108>();
      var10000[194] = (String)Constants.cs<"c",24109>();
      var10000[195] = (String)Constants.cs<"c",24110>();
      var10000[196] = (String)Constants.cs<"c",24111>();
      var10000[197] = (String)Constants.cs<"c",24112>();
      var10000[198] = (String)Constants.cs<"c",24113>();
      var10000[199] = (String)Constants.cs<"c",24114>();
      var10000[200] = (String)Constants.cs<"c",24115>();
      var10000[201] = (String)Constants.cs<"c",24116>();
      var10000[202] = (String)Constants.cs<"c",24117>();
      var10000[203] = (String)Constants.cs<"c",24118>();
      var10000[204] = (String)Constants.cs<"c",24119>();
      var10000[205] = (String)Constants.cs<"c",24120>();
      var10000[206] = (String)Constants.cs<"c",24121>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",24122>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",24123>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",40416>(), 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",24124>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",40417>(), 0L);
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
                     p[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",24125>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",24126>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",24127>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",40418>(), 0L);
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
         if (var8 != 'J' && var8 != 'H' && var8 != 'X' && var8 != 209) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 199) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",24128>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",24129>()))
            .append((String)Constants.cs<"c",24130>())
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",24131>() + (String)Constants.cs<"c",24132>() + var1 + (String)Constants.cs<"c",24133>() + var2.toString(), var5
         );
      }
   }
}
