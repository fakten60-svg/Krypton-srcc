package dev.krypton;

import java.io.IOException;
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
import net.minecraft.class_1657;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_638;

public class 5G extends 5u {
   private 4X 5;
   private 4X 0q;
   private 4X 6;
   private 4X 0M;
   private 4j 0k;
   private 4j 0r;
   private 4j 0X;
   private 4j 06;
   private 4X 0K;
   private 49 0x;
   private static final int 0i;
   private static final int 1;
   private static final int 0A;
   private int 0l;
   private int 0u;
   private int 0P;
   private int 0F;
   private 2r 07;
   private boolean 3;
   private String 8_;
   private class_2338 0L;
   private class_2338 0m;
   private int 01;
   private boolean 8;
   private int 85;
   private boolean 9;
   private boolean 0f;
   private boolean 0W;
   private int 0t;
   private double 0;
   private double 02;
   private double 0p;
   private boolean 0c;
   private boolean 0B;
   private int 0y;
   private boolean 0d;
   private boolean 2;
   private 5p 4;
   private static final long b = dev.krypton.d.a(-7245137759590791010L, -7446518693743743747L, MethodHandles.lookup().lookupClass()).a(20929881362888L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[283];
   private static final String[] p = new String[283];

   public _G/* $VF was: 5G*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",23406>()) & (long)Constants.cl<"c",23407>();
      super(var3);
      e<"q">(this, e<"T">((long)Constants.cl<"c",23408>(), var1), (long)Constants.cl<"c",23409>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 7*/(2f param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5G.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23410 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23411 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23412 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23413 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23414 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 023: astore 8
      // 025: aload 0
      // 026: aload 8
      // 028: ifnonnull 04f
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23415 ]
      // 02e: lload 2
      // 02f: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: lload 4
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23416 ]
      // 039: lload 2
      // 03a: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ifne 04e
      // 042: goto 049
      // 045: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 048: athrow
      // 049: return
      // 04a: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04d: athrow
      // 04e: aload 0
      // 04f: aload 8
      // 051: ifnonnull 078
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23417 ]
      // 057: lload 2
      // 058: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23418 ]
      // 060: lload 2
      // 061: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ifnull 08d
      // 069: goto 070
      // 06c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06f: athrow
      // 070: aload 0
      // 071: goto 078
      // 074: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23419 ]
      // 07b: lload 2
      // 07c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23420 ]
      // 084: lload 2
      // 085: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ifnonnull 092
      // 08d: return
      // 08e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 091: athrow
      // 092: aload 1
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23421 ]
      // 096: lload 2
      // 097: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: astore 10
      // 09e: aload 10
      // 0a0: aload 8
      // 0a2: ifnonnull 0bb
      // 0a5: instanceof net/minecraft/class_2673
      // 0a8: ifeq 28e
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: aload 10
      // 0b4: goto 0bb
      // 0b7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ba: athrow
      // 0bb: checkcast net/minecraft/class_2673
      // 0be: astore 9
      // 0c0: aload 9
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23422 ]
      // 0c5: lload 2
      // 0c6: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 8
      // 0cd: ifnonnull 0f5
      // 0d0: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2570 ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23423 ]
      // 0d5: lload 2
      // 0d6: lxor
      // 0d7: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: if_icmpeq 0eb
      // 0df: goto 0e6
      // 0e2: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e5: athrow
      // 0e6: return
      // 0e7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23424 ]
      // 0ef: lload 2
      // 0f0: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ifeq 0f9
      // 0f8: return
      // 0f9: aload 9
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23425 ]
      // 0fe: lload 2
      // 0ff: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: astore 10
      // 106: aload 0
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23426 ]
      // 10a: lload 2
      // 10b: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23427 ]
      // 113: lload 2
      // 114: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: new java/lang/StringBuilder
      // 11c: dup
      // 11d: invokespecial java/lang/StringBuilder.<init> ()V
      // 120: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2571 ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23428 ]
      // 125: lload 2
      // 126: lxor
      // 127: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: aload 8
      // 12e: ifnonnull 25f
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23429 ]
      // 134: lload 2
      // 135: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 10
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23430 ]
      // 13f: lload 2
      // 140: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23431 ]
      // 148: lload 2
      // 149: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2572 ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23432 ]
      // 153: lload 2
      // 154: lxor
      // 155: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23433 ]
      // 15d: lload 2
      // 15e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 10
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23434 ]
      // 168: lload 2
      // 169: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23435 ]
      // 171: lload 2
      // 172: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2573 ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23436 ]
      // 17c: lload 2
      // 17d: lxor
      // 17e: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23437 ]
      // 186: lload 2
      // 187: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: aload 10
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23438 ]
      // 191: lload 2
      // 192: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23439 ]
      // 19a: lload 2
      // 19b: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23440 ]
      // 1a3: lload 2
      // 1a4: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23441 ]
      // 1ac: lload 2
      // 1ad: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: bipush 0
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23442 ]
      // 1b6: lload 2
      // 1b7: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 0
      // 1bd: dup
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23443 ]
      // 1c1: lload 2
      // 1c2: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: bipush 1
      // 1c8: iadd
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23444 ]
      // 1cc: lload 2
      // 1cd: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: aload 0
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23445 ]
      // 1d6: lload 2
      // 1d7: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: aload 0
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23446 ]
      // 1e0: lload 2
      // 1e1: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: lload 6
      // 1e8: bipush 1
      // 1e9: anewarray 289
      // 1ec: dup_x2
      // 1ed: dup_x2
      // 1ee: pop
      // 1ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f2: bipush 0
      // 1f3: swap
      // 1f4: aastore
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23447 ]
      // 1f8: lload 2
      // 1f9: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: if_icmplt 28e
      // 201: goto 208
      // 204: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 207: athrow
      // 208: aload 0
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23448 ]
      // 20c: lload 2
      // 20d: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23449 ]
      // 215: lload 2
      // 216: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: new java/lang/StringBuilder
      // 21e: dup
      // 21f: invokespecial java/lang/StringBuilder.<init> ()V
      // 222: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2574 ]
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23450 ]
      // 228: lload 2
      // 229: lxor
      // 22a: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23451 ]
      // 232: lload 2
      // 233: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: aload 0
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23452 ]
      // 23c: lload 2
      // 23d: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23453 ]
      // 245: lload 2
      // 246: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2575 ]
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23454 ]
      // 251: lload 2
      // 252: lxor
      // 253: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: goto 25f
      // 25b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25e: athrow
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23455 ]
      // 262: lload 2
      // 263: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23456 ]
      // 26b: lload 2
      // 26c: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23457 ]
      // 274: lload 2
      // 275: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: bipush 0
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23458 ]
      // 27e: lload 2
      // 27f: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: aload 0
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23459 ]
      // 288: lload 2
      // 289: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: return
   }

   @3T
   public void _/* $VF was: 8*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5G.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23460 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23461 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23462 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23463 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23464 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23465 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23466 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23467 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23468 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23469 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23470 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23471 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23472 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23473 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23474 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23475 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23476 ]
      // 05e: land
      // 05f: lstore 18
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23477 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23478 ]
      // 069: land
      // 06a: lstore 20
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23479 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23480 ]
      // 074: land
      // 075: lstore 22
      // 077: dup2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23481 ]
      // 07b: lxor
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23482 ]
      // 07f: land
      // 080: lstore 24
      // 082: dup2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23483 ]
      // 086: lxor
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23484 ]
      // 08a: land
      // 08b: lstore 26
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23485 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23486 ]
      // 095: land
      // 096: lstore 28
      // 098: dup2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23487 ]
      // 09c: lxor
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23488 ]
      // 0a0: land
      // 0a1: lstore 30
      // 0a3: dup2
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23489 ]
      // 0a7: lxor
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23490 ]
      // 0ab: land
      // 0ac: lstore 32
      // 0ae: pop2
      // 0af: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 0b2: astore 34
      // 0b4: aload 0
      // 0b5: aload 34
      // 0b7: ifnonnull 0de
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23491 ]
      // 0bd: lload 2
      // 0be: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23492 ]
      // 0c6: lload 2
      // 0c7: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ifnull 0ff
      // 0cf: goto 0d6
      // 0d2: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d5: athrow
      // 0d6: aload 0
      // 0d7: goto 0de
      // 0da: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dd: athrow
      // 0de: aload 34
      // 0e0: ifnonnull 105
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23493 ]
      // 0e6: lload 2
      // 0e7: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23494 ]
      // 0ef: lload 2
      // 0f0: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ifnonnull 104
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fe: athrow
      // 0ff: return
      // 100: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 103: athrow
      // 104: aload 0
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23495 ]
      // 108: lload 2
      // 109: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23496 ]
      // 111: lload 2
      // 112: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23497 ]
      // 11a: lload 2
      // 11b: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: dstore 35
      // 122: aload 34
      // 124: aload 0
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23498 ]
      // 128: lload 2
      // 129: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23499 ]
      // 131: lload 2
      // 132: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23500 ]
      // 13a: lload 2
      // 13b: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: dstore 37
      // 142: aload 0
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23501 ]
      // 146: lload 2
      // 147: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23502 ]
      // 14f: lload 2
      // 150: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23503 ]
      // 158: lload 2
      // 159: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: dstore 39
      // 160: ifnonnull 344
      // 163: aload 0
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23504 ]
      // 167: lload 2
      // 168: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ifeq 309
      // 170: goto 177
      // 173: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 176: athrow
      // 177: dload 35
      // 179: aload 0
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23505 ]
      // 17d: lload 2
      // 17e: invokedynamic L (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: dsub
      // 184: dload 35
      // 186: aload 0
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23506 ]
      // 18a: lload 2
      // 18b: invokedynamic L (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: dsub
      // 191: dmul
      // 192: dload 37
      // 194: aload 0
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23507 ]
      // 198: lload 2
      // 199: invokedynamic L (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: dsub
      // 19f: dload 37
      // 1a1: aload 0
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23508 ]
      // 1a5: lload 2
      // 1a6: invokedynamic L (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: dsub
      // 1ac: dmul
      // 1ad: dadd
      // 1ae: dload 39
      // 1b0: aload 0
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23509 ]
      // 1b4: lload 2
      // 1b5: invokedynamic L (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: dsub
      // 1bb: dload 39
      // 1bd: aload 0
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23510 ]
      // 1c1: lload 2
      // 1c2: invokedynamic L (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: dsub
      // 1c8: dmul
      // 1c9: dadd
      // 1ca: dstore 41
      // 1cc: aload 34
      // 1ce: ifnonnull 344
      // 1d1: dload 41
      // 1d3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1915 ]
      // 1d6: dcmpl
      // 1d7: ifle 309
      // 1da: goto 1e1
      // 1dd: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e0: athrow
      // 1e1: aload 0
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23511 ]
      // 1e5: lload 2
      // 1e6: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23512 ]
      // 1ee: lload 2
      // 1ef: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2576 ]
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23513 ]
      // 1fa: lload 2
      // 1fb: lxor
      // 1fc: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23514 ]
      // 204: lload 2
      // 205: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: bipush 0
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23515 ]
      // 20e: lload 2
      // 20f: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 34
      // 216: aload 0
      // 217: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2577 ]
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23516 ]
      // 21d: lload 2
      // 21e: lxor
      // 21f: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23517 ]
      // 227: lload 2
      // 228: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: aload 0
      // 22e: aload 0
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23518 ]
      // 232: lload 2
      // 233: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: lload 30
      // 23a: bipush 1
      // 23b: anewarray 289
      // 23e: dup_x2
      // 23f: dup_x2
      // 240: pop
      // 241: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 244: bipush 0
      // 245: swap
      // 246: aastore
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23519 ]
      // 24a: lload 2
      // 24b: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23520 ]
      // 253: lload 2
      // 254: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: bipush 0
      // 25a: lload 4
      // 25c: bipush 2
      // 25d: anewarray 289
      // 260: dup_x2
      // 261: dup_x2
      // 262: pop
      // 263: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 266: bipush 1
      // 267: swap
      // 268: aastore
      // 269: dup_x1
      // 26a: swap
      // 26b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 26e: bipush 0
      // 26f: swap
      // 270: aastore
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23521 ]
      // 274: lload 2
      // 275: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: lload 16
      // 27c: bipush 0
      // 27d: bipush 1
      // 27e: bipush 3
      // 27f: anewarray 289
      // 282: dup_x1
      // 283: swap
      // 284: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 287: bipush 2
      // 288: swap
      // 289: aastore
      // 28a: dup_x1
      // 28b: swap
      // 28c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 28f: bipush 1
      // 290: swap
      // 291: aastore
      // 292: dup_x2
      // 293: dup_x2
      // 294: pop
      // 295: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 298: bipush 0
      // 299: swap
      // 29a: aastore
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23522 ]
      // 29e: lload 2
      // 29f: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: aload 0
      // 2a5: aconst_null
      // 2a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23523 ]
      // 2a9: lload 2
      // 2aa: invokedynamic q (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ifnonnull 344
      // 2b2: goto 2b9
      // 2b5: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b8: athrow
      // 2b9: aload 0
      // 2ba: aconst_null
      // 2bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23524 ]
      // 2be: lload 2
      // 2bf: invokedynamic q (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: aload 0
      // 2c5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2578 ]
      // 2c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23525 ]
      // 2cb: lload 2
      // 2cc: lxor
      // 2cd: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23526 ]
      // 2d5: lload 2
      // 2d6: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: aload 0
      // 2dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23527 ]
      // 2df: lload 2
      // 2e0: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: ifne 309
      // 2e8: goto 2ef
      // 2eb: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ee: athrow
      // 2ef: aload 0
      // 2f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23528 ]
      // 2f3: lload 2
      // 2f4: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23529 ]
      // 2fc: lload 2
      // 2fd: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: goto 309
      // 305: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 308: athrow
      // 309: aload 0
      // 30a: dload 35
      // 30c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23530 ]
      // 30f: lload 2
      // 310: invokedynamic q (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: aload 0
      // 316: dload 37
      // 318: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23531 ]
      // 31b: lload 2
      // 31c: invokedynamic q (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: aload 0
      // 322: dload 39
      // 324: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23532 ]
      // 327: lload 2
      // 328: invokedynamic q (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: aload 0
      // 32e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2579 ]
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23533 ]
      // 334: lload 2
      // 335: lxor
      // 336: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23534 ]
      // 33e: lload 2
      // 33f: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: aload 0
      // 345: aload 34
      // 347: ifnonnull 4a2
      // 34a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23535 ]
      // 34d: lload 2
      // 34e: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: ifeq 4a1
      // 356: goto 35d
      // 359: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35c: athrow
      // 35d: aload 0
      // 35e: dup
      // 35f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23536 ]
      // 362: lload 2
      // 363: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: bipush 1
      // 369: isub
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23537 ]
      // 36d: lload 2
      // 36e: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: aload 0
      // 374: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23538 ]
      // 377: lload 2
      // 378: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23539 ]
      // 380: lload 2
      // 381: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: dload 35
      // 388: d2i
      // 389: bipush 4
      // 38a: ishr
      // 38b: dload 39
      // 38d: d2i
      // 38e: bipush 4
      // 38f: ishr
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23540 ]
      // 393: lload 2
      // 394: invokedynamic R (Ljava/lang/Object;IIJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: istore 41
      // 39b: aload 0
      // 39c: aload 34
      // 39e: ifnonnull 42a
      // 3a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23541 ]
      // 3a4: lload 2
      // 3a5: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: ifgt 422
      // 3ad: goto 3b4
      // 3b0: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b3: athrow
      // 3b4: iload 41
      // 3b6: aload 34
      // 3b8: ifnonnull 43f
      // 3bb: goto 3c2
      // 3be: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c1: athrow
      // 3c2: ifeq 422
      // 3c5: goto 3cc
      // 3c8: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3cb: athrow
      // 3cc: aload 0
      // 3cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23542 ]
      // 3d0: lload 2
      // 3d1: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23543 ]
      // 3d9: lload 2
      // 3da: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2580 ]
      // 3e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23544 ]
      // 3e5: lload 2
      // 3e6: lxor
      // 3e7: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23545 ]
      // 3ef: lload 2
      // 3f0: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: bipush 0
      // 3f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23546 ]
      // 3f9: lload 2
      // 3fa: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: aload 34
      // 401: aload 0
      // 402: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2581 ]
      // 405: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23547 ]
      // 408: lload 2
      // 409: lxor
      // 40a: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23548 ]
      // 412: lload 2
      // 413: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: ifnull 4a0
      // 41b: goto 422
      // 41e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 421: athrow
      // 422: aload 0
      // 423: goto 42a
      // 426: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 429: athrow
      // 42a: aload 34
      // 42c: ifnonnull 48a
      // 42f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23549 ]
      // 432: lload 2
      // 433: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: goto 43f
      // 43b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43e: athrow
      // 43f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2582 ]
      // 442: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23550 ]
      // 445: lload 2
      // 446: lxor
      // 447: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44c: if_icmpgt 4a0
      // 44f: aload 0
      // 450: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23551 ]
      // 453: lload 2
      // 454: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23552 ]
      // 45c: lload 2
      // 45d: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2583 ]
      // 465: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23553 ]
      // 468: lload 2
      // 469: lxor
      // 46a: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23554 ]
      // 472: lload 2
      // 473: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: bipush 0
      // 479: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23555 ]
      // 47c: lload 2
      // 47d: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: aload 0
      // 483: goto 48a
      // 486: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 489: athrow
      // 48a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2584 ]
      // 48d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23556 ]
      // 490: lload 2
      // 491: lxor
      // 492: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23557 ]
      // 49a: lload 2
      // 49b: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: return
      // 4a1: aload 0
      // 4a2: aload 34
      // 4a4: ifnonnull 4cf
      // 4a7: lload 18
      // 4a9: bipush 1
      // 4aa: anewarray 289
      // 4ad: dup_x2
      // 4ae: dup_x2
      // 4af: pop
      // 4b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b3: bipush 0
      // 4b4: swap
      // 4b5: aastore
      // 4b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23558 ]
      // 4b9: lload 2
      // 4ba: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: ifeq 4ce
      // 4c2: goto 4c9
      // 4c5: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c8: athrow
      // 4c9: return
      // 4ca: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4cd: athrow
      // 4ce: aload 0
      // 4cf: aload 34
      // 4d1: ifnonnull 503
      // 4d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23559 ]
      // 4d7: lload 2
      // 4d8: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dd: ifle 502
      // 4e0: goto 4e7
      // 4e3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e6: athrow
      // 4e7: aload 0
      // 4e8: dup
      // 4e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23560 ]
      // 4ec: lload 2
      // 4ed: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f2: bipush 1
      // 4f3: isub
      // 4f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23561 ]
      // 4f7: lload 2
      // 4f8: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: return
      // 4fe: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 501: athrow
      // 502: aload 0
      // 503: aload 34
      // 505: ifnonnull 550
      // 508: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23562 ]
      // 50b: lload 2
      // 50c: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 511: ifne 54f
      // 514: goto 51b
      // 517: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 51a: athrow
      // 51b: aload 0
      // 51c: lload 10
      // 51e: bipush 1
      // 51f: anewarray 289
      // 522: dup_x2
      // 523: dup_x2
      // 524: pop
      // 525: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 528: bipush 0
      // 529: swap
      // 52a: aastore
      // 52b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23563 ]
      // 52e: lload 2
      // 52f: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: astore 41
      // 536: aload 41
      // 538: ifnull 54e
      // 53b: aload 0
      // 53c: aload 41
      // 53e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23564 ]
      // 541: lload 2
      // 542: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: goto 54e
      // 54a: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 54d: athrow
      // 54e: return
      // 54f: aload 0
      // 550: lload 26
      // 552: bipush 1
      // 553: anewarray 289
      // 556: dup_x2
      // 557: dup_x2
      // 558: pop
      // 559: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55c: bipush 0
      // 55d: swap
      // 55e: aastore
      // 55f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23565 ]
      // 562: lload 2
      // 563: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 568: dstore 41
      // 56a: dload 41
      // 56c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1916 ]
      // 56f: aload 34
      // 571: ifnonnull 62b
      // 574: dcmpg
      // 575: ifge 5fa
      // 578: goto 57f
      // 57b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 57e: athrow
      // 57f: aload 0
      // 580: new java/lang/StringBuilder
      // 583: dup
      // 584: invokespecial java/lang/StringBuilder.<init> ()V
      // 587: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2585 ]
      // 58a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23566 ]
      // 58d: lload 2
      // 58e: lxor
      // 58f: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 594: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23567 ]
      // 597: lload 2
      // 598: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: aload 0
      // 59e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23568 ]
      // 5a1: lload 2
      // 5a2: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23569 ]
      // 5aa: lload 2
      // 5ab: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2586 ]
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23570 ]
      // 5b6: lload 2
      // 5b7: lxor
      // 5b8: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23571 ]
      // 5c0: lload 2
      // 5c1: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23572 ]
      // 5c9: lload 2
      // 5ca: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: bipush 1
      // 5d0: lload 32
      // 5d2: bipush 3
      // 5d3: anewarray 289
      // 5d6: dup_x2
      // 5d7: dup_x2
      // 5d8: pop
      // 5d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5dc: bipush 2
      // 5dd: swap
      // 5de: aastore
      // 5df: dup_x1
      // 5e0: swap
      // 5e1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5e4: bipush 1
      // 5e5: swap
      // 5e6: aastore
      // 5e7: dup_x1
      // 5e8: swap
      // 5e9: bipush 0
      // 5ea: swap
      // 5eb: aastore
      // 5ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23573 ]
      // 5ef: lload 2
      // 5f0: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: return
      // 5f6: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f9: athrow
      // 5fa: dload 41
      // 5fc: aload 0
      // 5fd: aload 34
      // 5ff: ifnonnull 7e4
      // 602: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23574 ]
      // 605: lload 2
      // 606: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60b: lload 30
      // 60d: bipush 1
      // 60e: anewarray 289
      // 611: dup_x2
      // 612: dup_x2
      // 613: pop
      // 614: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 617: bipush 0
      // 618: swap
      // 619: aastore
      // 61a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23575 ]
      // 61d: lload 2
      // 61e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 623: i2d
      // 624: goto 62b
      // 627: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 62a: athrow
      // 62b: dcmpg
      // 62c: ifge 7e1
      // 62f: aload 0
      // 630: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23576 ]
      // 633: lload 2
      // 634: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 639: aload 34
      // 63b: ifnonnull 807
      // 63e: goto 645
      // 641: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 644: athrow
      // 645: ifne 7e1
      // 648: goto 64f
      // 64b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64e: athrow
      // 64f: aload 0
      // 650: aload 34
      // 652: ifnonnull 6ba
      // 655: goto 65c
      // 658: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65b: athrow
      // 65c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23577 ]
      // 65f: lload 2
      // 660: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 665: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23578 ]
      // 668: lload 2
      // 669: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66e: if_acmpne 7e1
      // 671: goto 678
      // 674: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 677: athrow
      // 678: aload 0
      // 679: aload 34
      // 67b: ifnonnull 7af
      // 67e: goto 685
      // 681: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 684: athrow
      // 685: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2587 ]
      // 688: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23579 ]
      // 68b: lload 2
      // 68c: lxor
      // 68d: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 692: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23580 ]
      // 695: lload 2
      // 696: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69b: aload 0
      // 69c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2588 ]
      // 69f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23581 ]
      // 6a2: lload 2
      // 6a3: lxor
      // 6a4: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23582 ]
      // 6ac: lload 2
      // 6ad: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: aload 0
      // 6b3: goto 6ba
      // 6b6: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6b9: athrow
      // 6ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23583 ]
      // 6bd: lload 2
      // 6be: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c3: ifeq 7a7
      // 6c6: aload 0
      // 6c7: aload 34
      // 6c9: ifnonnull 7af
      // 6cc: goto 6d3
      // 6cf: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d2: athrow
      // 6d3: lload 8
      // 6d5: bipush 1
      // 6d6: anewarray 289
      // 6d9: dup_x2
      // 6da: dup_x2
      // 6db: pop
      // 6dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6df: bipush 0
      // 6e0: swap
      // 6e1: aastore
      // 6e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23584 ]
      // 6e5: lload 2
      // 6e6: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6eb: ifeq 7a7
      // 6ee: goto 6f5
      // 6f1: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f4: athrow
      // 6f5: aload 0
      // 6f6: aload 34
      // 6f8: ifnonnull 7af
      // 6fb: goto 702
      // 6fe: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 701: athrow
      // 702: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23585 ]
      // 705: lload 2
      // 706: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70b: lload 12
      // 70d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23586 ]
      // 710: lload 2
      // 711: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 716: ifeq 7a7
      // 719: goto 720
      // 71c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 71f: athrow
      // 720: aload 0
      // 721: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23587 ]
      // 724: lload 2
      // 725: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23588 ]
      // 72d: lload 2
      // 72e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 733: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2589 ]
      // 736: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23589 ]
      // 739: lload 2
      // 73a: lxor
      // 73b: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 740: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23590 ]
      // 743: lload 2
      // 744: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 749: bipush 0
      // 74a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23591 ]
      // 74d: lload 2
      // 74e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 753: aload 34
      // 755: aload 0
      // 756: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23592 ]
      // 759: lload 2
      // 75a: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23593 ]
      // 762: lload 2
      // 763: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 768: lload 16
      // 76a: bipush 0
      // 76b: bipush 1
      // 76c: bipush 3
      // 76d: anewarray 289
      // 770: dup_x1
      // 771: swap
      // 772: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 775: bipush 2
      // 776: swap
      // 777: aastore
      // 778: dup_x1
      // 779: swap
      // 77a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 77d: bipush 1
      // 77e: swap
      // 77f: aastore
      // 780: dup_x2
      // 781: dup_x2
      // 782: pop
      // 783: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 786: bipush 0
      // 787: swap
      // 788: aastore
      // 789: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23594 ]
      // 78c: lload 2
      // 78d: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 792: aload 0
      // 793: aconst_null
      // 794: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23595 ]
      // 797: lload 2
      // 798: invokedynamic q (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79d: ifnull 7e1
      // 7a0: goto 7a7
      // 7a3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7a6: athrow
      // 7a7: aload 0
      // 7a8: goto 7af
      // 7ab: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7ae: athrow
      // 7af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23596 ]
      // 7b2: lload 2
      // 7b3: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23597 ]
      // 7bb: lload 2
      // 7bc: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2590 ]
      // 7c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23598 ]
      // 7c7: lload 2
      // 7c8: lxor
      // 7c9: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23599 ]
      // 7d1: lload 2
      // 7d2: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d7: bipush 0
      // 7d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23600 ]
      // 7db: lload 2
      // 7dc: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e1: dload 41
      // 7e3: aload 0
      // 7e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23601 ]
      // 7e7: lload 2
      // 7e8: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ed: lload 30
      // 7ef: bipush 1
      // 7f0: anewarray 289
      // 7f3: dup_x2
      // 7f4: dup_x2
      // 7f5: pop
      // 7f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f9: bipush 0
      // 7fa: swap
      // 7fb: aastore
      // 7fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23602 ]
      // 7ff: lload 2
      // 800: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 805: i2d
      // 806: dcmpg
      // 807: aload 34
      // 809: ifnonnull 9f0
      // 80c: ifge 9d1
      // 80f: goto 816
      // 812: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 815: athrow
      // 816: aload 0
      // 817: aload 34
      // 819: ifnonnull 9d2
      // 81c: goto 823
      // 81f: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 822: athrow
      // 823: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23603 ]
      // 826: lload 2
      // 827: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82c: ifne 9d1
      // 82f: goto 836
      // 832: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 835: athrow
      // 836: aload 0
      // 837: aload 34
      // 839: ifnonnull 9d2
      // 83c: goto 843
      // 83f: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 842: athrow
      // 843: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23604 ]
      // 846: lload 2
      // 847: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84c: ifne 9d1
      // 84f: goto 856
      // 852: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 855: athrow
      // 856: aload 0
      // 857: aload 34
      // 859: ifnonnull 9d2
      // 85c: goto 863
      // 85f: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 862: athrow
      // 863: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23605 ]
      // 866: lload 2
      // 867: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23606 ]
      // 86f: lload 2
      // 870: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 875: if_acmpne 9d1
      // 878: goto 87f
      // 87b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87e: athrow
      // 87f: aload 0
      // 880: aload 34
      // 882: ifnonnull 99f
      // 885: goto 88c
      // 888: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 88b: athrow
      // 88c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2591 ]
      // 88f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23607 ]
      // 892: lload 2
      // 893: lxor
      // 894: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 899: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23608 ]
      // 89c: lload 2
      // 89d: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a2: aload 0
      // 8a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23609 ]
      // 8a6: lload 2
      // 8a7: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ac: ifeq 997
      // 8af: goto 8b6
      // 8b2: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8b5: athrow
      // 8b6: aload 0
      // 8b7: aload 34
      // 8b9: ifnonnull 99f
      // 8bc: goto 8c3
      // 8bf: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c2: athrow
      // 8c3: lload 8
      // 8c5: bipush 1
      // 8c6: anewarray 289
      // 8c9: dup_x2
      // 8ca: dup_x2
      // 8cb: pop
      // 8cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8cf: bipush 0
      // 8d0: swap
      // 8d1: aastore
      // 8d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23610 ]
      // 8d5: lload 2
      // 8d6: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8db: ifeq 997
      // 8de: goto 8e5
      // 8e1: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e4: athrow
      // 8e5: aload 0
      // 8e6: aload 34
      // 8e8: ifnonnull 99f
      // 8eb: goto 8f2
      // 8ee: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f1: athrow
      // 8f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23611 ]
      // 8f5: lload 2
      // 8f6: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fb: lload 12
      // 8fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23612 ]
      // 900: lload 2
      // 901: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 906: ifeq 997
      // 909: goto 910
      // 90c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 90f: athrow
      // 910: aload 0
      // 911: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23613 ]
      // 914: lload 2
      // 915: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23614 ]
      // 91d: lload 2
      // 91e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 923: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2592 ]
      // 926: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23615 ]
      // 929: lload 2
      // 92a: lxor
      // 92b: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 930: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23616 ]
      // 933: lload 2
      // 934: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 939: bipush 0
      // 93a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23617 ]
      // 93d: lload 2
      // 93e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 943: aload 34
      // 945: aload 0
      // 946: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23618 ]
      // 949: lload 2
      // 94a: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23619 ]
      // 952: lload 2
      // 953: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 958: lload 16
      // 95a: bipush 0
      // 95b: bipush 1
      // 95c: bipush 3
      // 95d: anewarray 289
      // 960: dup_x1
      // 961: swap
      // 962: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 965: bipush 2
      // 966: swap
      // 967: aastore
      // 968: dup_x1
      // 969: swap
      // 96a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 96d: bipush 1
      // 96e: swap
      // 96f: aastore
      // 970: dup_x2
      // 971: dup_x2
      // 972: pop
      // 973: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 976: bipush 0
      // 977: swap
      // 978: aastore
      // 979: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23620 ]
      // 97c: lload 2
      // 97d: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 982: aload 0
      // 983: aconst_null
      // 984: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23621 ]
      // 987: lload 2
      // 988: invokedynamic q (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98d: ifnull 9d1
      // 990: goto 997
      // 993: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 996: athrow
      // 997: aload 0
      // 998: goto 99f
      // 99b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 99e: athrow
      // 99f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23622 ]
      // 9a2: lload 2
      // 9a3: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23623 ]
      // 9ab: lload 2
      // 9ac: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2593 ]
      // 9b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23624 ]
      // 9b7: lload 2
      // 9b8: lxor
      // 9b9: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23625 ]
      // 9c1: lload 2
      // 9c2: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c7: bipush 0
      // 9c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23626 ]
      // 9cb: lload 2
      // 9cc: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d1: aload 0
      // 9d2: aload 34
      // 9d4: ifnonnull a1d
      // 9d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23627 ]
      // 9da: lload 2
      // 9db: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23628 ]
      // 9e3: lload 2
      // 9e4: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e9: goto 9f0
      // 9ec: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9ef: athrow
      // 9f0: tableswitch 399 0 6 44 108 145 229 266 303 340
      // a1c: aload 0
      // a1d: aload 0
      // a1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23629 ]
      // a21: lload 2
      // a22: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a27: lload 12
      // a29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23630 ]
      // a2c: lload 2
      // a2d: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a32: ifeq a45
      // a35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23631 ]
      // a38: lload 2
      // a39: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3e: goto a4e
      // a41: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a44: athrow
      // a45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23632 ]
      // a48: lload 2
      // a49: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23633 ]
      // a51: lload 2
      // a52: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a57: aload 34
      // a59: ifnull b7f
      // a5c: aload 0
      // a5d: lload 28
      // a5f: bipush 1
      // a60: anewarray 289
      // a63: dup_x2
      // a64: dup_x2
      // a65: pop
      // a66: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a69: bipush 0
      // a6a: swap
      // a6b: aastore
      // a6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23634 ]
      // a6f: lload 2
      // a70: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a75: aload 34
      // a77: ifnull b7f
      // a7a: goto a81
      // a7d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a80: athrow
      // a81: aload 0
      // a82: aload 34
      // a84: ifnonnull ab8
      // a87: goto a8e
      // a8a: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a8d: athrow
      // a8e: lload 6
      // a90: bipush 1
      // a91: anewarray 289
      // a94: dup_x2
      // a95: dup_x2
      // a96: pop
      // a97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a9a: bipush 0
      // a9b: swap
      // a9c: aastore
      // a9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23635 ]
      // aa0: lload 2
      // aa1: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa6: ifeq ab7
      // aa9: goto ab0
      // aac: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // aaf: athrow
      // ab0: goto b7f
      // ab3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ab6: athrow
      // ab7: aload 0
      // ab8: lload 22
      // aba: bipush 1
      // abb: anewarray 289
      // abe: dup_x2
      // abf: dup_x2
      // ac0: pop
      // ac1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ac4: bipush 0
      // ac5: swap
      // ac6: aastore
      // ac7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23636 ]
      // aca: lload 2
      // acb: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad0: aload 34
      // ad2: ifnull b7f
      // ad5: aload 0
      // ad6: lload 20
      // ad8: bipush 1
      // ad9: anewarray 289
      // adc: dup_x2
      // add: dup_x2
      // ade: pop
      // adf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ae2: bipush 0
      // ae3: swap
      // ae4: aastore
      // ae5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23637 ]
      // ae8: lload 2
      // ae9: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aee: aload 34
      // af0: ifnull b7f
      // af3: goto afa
      // af6: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // af9: athrow
      // afa: aload 0
      // afb: lload 14
      // afd: bipush 1
      // afe: anewarray 289
      // b01: dup_x2
      // b02: dup_x2
      // b03: pop
      // b04: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b07: bipush 0
      // b08: swap
      // b09: aastore
      // b0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23638 ]
      // b0d: lload 2
      // b0e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b13: aload 34
      // b15: ifnull b7f
      // b18: goto b1f
      // b1b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b1e: athrow
      // b1f: aload 0
      // b20: lload 24
      // b22: bipush 1
      // b23: anewarray 289
      // b26: dup_x2
      // b27: dup_x2
      // b28: pop
      // b29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b2c: bipush 0
      // b2d: swap
      // b2e: aastore
      // b2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23639 ]
      // b32: lload 2
      // b33: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b38: aload 34
      // b3a: ifnull b7f
      // b3d: goto b44
      // b40: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b43: athrow
      // b44: aload 0
      // b45: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2594 ]
      // b48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23640 ]
      // b4b: lload 2
      // b4c: lxor
      // b4d: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b52: bipush 1
      // b53: lload 32
      // b55: bipush 3
      // b56: anewarray 289
      // b59: dup_x2
      // b5a: dup_x2
      // b5b: pop
      // b5c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b5f: bipush 2
      // b60: swap
      // b61: aastore
      // b62: dup_x1
      // b63: swap
      // b64: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b67: bipush 1
      // b68: swap
      // b69: aastore
      // b6a: dup_x1
      // b6b: swap
      // b6c: bipush 0
      // b6d: swap
      // b6e: aastore
      // b6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23641 ]
      // b72: lload 2
      // b73: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b78: goto b7f
      // b7b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b7e: athrow
      // b7f: return
   }

   private boolean _/* $VF was: 6*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23642 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23643 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 022: astore 6
      // 024: aload 0
      // 025: aload 6
      // 027: ifnonnull 084
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23644 ]
      // 02d: lload 2
      // 02e: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ifne 065
      // 036: goto 03d
      // 039: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 03c: athrow
      // 03d: aload 0
      // 03e: lload 2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23645 ]
      // 042: lcmp
      // 043: ifge 09d
      // 046: aload 6
      // 048: ifnonnull 09d
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 051: athrow
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23646 ]
      // 055: lload 2
      // 056: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ifeq 09c
      // 05e: goto 065
      // 061: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 064: athrow
      // 065: aload 0
      // 066: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2595 ]
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23647 ]
      // 06c: lload 2
      // 06d: lxor
      // 06e: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23648 ]
      // 076: lload 2
      // 077: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 0
      // 07d: goto 084
      // 080: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2596 ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23649 ]
      // 08a: lload 2
      // 08b: lxor
      // 08c: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23650 ]
      // 094: lload 2
      // 095: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: bipush 0
      // 09b: ireturn
      // 09c: aload 0
      // 09d: aload 6
      // 09f: ifnonnull 154
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23651 ]
      // 0a5: lload 2
      // 0a6: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ifle 153
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: dup
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23652 ]
      // 0ba: lload 2
      // 0bb: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: bipush 1
      // 0c1: isub
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23653 ]
      // 0c5: lload 2
      // 0c6: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: bipush 0
      // 0cc: aload 6
      // 0ce: ifnonnull 152
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: bipush 1
      // 0d9: lload 4
      // 0db: dup2_x2
      // 0dc: pop2
      // 0dd: bipush 3
      // 0de: anewarray 289
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e6: bipush 2
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23654 ]
      // 0fd: lload 2
      // 0fe: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 0
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23655 ]
      // 107: lload 2
      // 108: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ifne 151
      // 110: goto 117
      // 113: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 116: athrow
      // 117: aload 0
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23656 ]
      // 11b: lload 2
      // 11c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23657 ]
      // 124: lload 2
      // 125: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2597 ]
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23658 ]
      // 130: lload 2
      // 131: lxor
      // 132: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23659 ]
      // 13a: lload 2
      // 13b: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: bipush 0
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23660 ]
      // 144: lload 2
      // 145: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: goto 151
      // 14d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 150: athrow
      // 151: bipush 1
      // 152: ireturn
      // 153: aload 0
      // 154: dup
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23661 ]
      // 158: lload 2
      // 159: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: bipush 1
      // 15f: iadd
      // 160: dup_x1
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23662 ]
      // 164: lload 2
      // 165: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 6
      // 16c: ifnonnull 260
      // 16f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2598 ]
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23663 ]
      // 175: lload 2
      // 176: lxor
      // 177: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: if_icmplt 25f
      // 17f: goto 186
      // 182: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 185: athrow
      // 186: aload 0
      // 187: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2599 ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23664 ]
      // 18d: lload 2
      // 18e: lxor
      // 18f: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23665 ]
      // 197: lload 2
      // 198: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 0
      // 19e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2600 ]
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23666 ]
      // 1a4: lload 2
      // 1a5: lxor
      // 1a6: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23667 ]
      // 1ae: lload 2
      // 1af: invokedynamic $ (JJ)Ljava/util/concurrent/ThreadLocalRandom; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2601 ]
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23668 ]
      // 1ba: lload 2
      // 1bb: lxor
      // 1bc: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23669 ]
      // 1c4: lload 2
      // 1c5: invokedynamic R (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: iadd
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23670 ]
      // 1ce: lload 2
      // 1cf: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: lload 4
      // 1d6: bipush 0
      // 1d7: bipush 1
      // 1d8: bipush 3
      // 1d9: anewarray 289
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1e1: bipush 2
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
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
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23671 ]
      // 1f8: lload 2
      // 1f9: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 0
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23672 ]
      // 202: lload 2
      // 203: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23673 ]
      // 20b: lload 2
      // 20c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2602 ]
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23674 ]
      // 217: lload 2
      // 218: lxor
      // 219: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: bipush 1
      // 21f: anewarray 289
      // 222: dup
      // 223: bipush 0
      // 224: aload 0
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23675 ]
      // 228: lload 2
      // 229: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: i2d
      // 22f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1917 ]
      // 232: ddiv
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23676 ]
      // 236: lload 2
      // 237: invokedynamic $ (DJJ)Ljava/lang/Double; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: aastore
      // 23d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23677 ]
      // 240: lload 2
      // 241: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23678 ]
      // 249: lload 2
      // 24a: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: bipush 0
      // 250: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23679 ]
      // 253: lload 2
      // 254: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: bipush 1
      // 25a: ireturn
      // 25b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25e: athrow
      // 25f: bipush 0
      // 260: ireturn
   }

   private void _y/* $VF was: 0y*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23680 ]
      // 01b: lload 2
      // 01c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23681 ]
      // 024: lload 2
      // 025: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23682 ]
      // 02d: lload 2
      // 02e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 6
      // 035: aload 4
      // 037: ifnonnull 0b2
      // 03a: aload 6
      // 03c: instanceof net/minecraft/class_1707
      // 03f: ifeq 06b
      // 042: goto 049
      // 045: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 048: athrow
      // 049: aload 6
      // 04b: checkcast net/minecraft/class_1707
      // 04e: astore 5
      // 050: aload 5
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23683 ]
      // 055: lload 2
      // 056: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: aload 4
      // 05d: ifnonnull 0c9
      // 060: bipush 4
      // 061: if_icmpeq 0b3
      // 064: goto 06b
      // 067: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06a: athrow
      // 06b: aload 0
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23684 ]
      // 06f: lload 2
      // 070: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23685 ]
      // 078: lload 2
      // 079: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2603 ]
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23686 ]
      // 084: lload 2
      // 085: lxor
      // 086: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23687 ]
      // 08e: lload 2
      // 08f: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 0
      // 095: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2604 ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23688 ]
      // 09b: lload 2
      // 09c: lxor
      // 09d: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23689 ]
      // 0a5: lload 2
      // 0a6: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b1: athrow
      // 0b2: return
      // 0b3: aload 0
      // 0b4: aload 4
      // 0b6: ifnonnull 280
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23690 ]
      // 0bc: lload 2
      // 0bd: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: goto 0c9
      // 0c5: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c8: athrow
      // 0c9: ifne 250
      // 0cc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2605 ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23691 ]
      // 0d2: lload 2
      // 0d3: lxor
      // 0d4: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: istore 6
      // 0db: iload 6
      // 0dd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2606 ]
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23692 ]
      // 0e3: lload 2
      // 0e4: lxor
      // 0e5: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: if_icmpgt 219
      // 0ed: aload 0
      // 0ee: lload 2
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23693 ]
      // 0f2: lcmp
      // 0f3: ifge 12a
      // 0f6: aload 4
      // 0f8: ifnonnull 239
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23694 ]
      // 0fe: lload 2
      // 0ff: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23695 ]
      // 107: lload 2
      // 108: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23696 ]
      // 110: lload 2
      // 111: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23697 ]
      // 119: lload 2
      // 11a: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: iload 6
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23698 ]
      // 124: lload 2
      // 125: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: checkcast net/minecraft/class_1799
      // 12d: astore 7
      // 12f: aload 4
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23699 ]
      // 134: lload 2
      // 135: lcmp
      // 136: ifle 216
      // 139: ifnonnull 214
      // 13c: aload 7
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23700 ]
      // 141: lload 2
      // 142: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23701 ]
      // 14a: lload 2
      // 14b: invokedynamic T (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: if_acmpeq 211
      // 153: goto 15a
      // 156: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 159: athrow
      // 15a: aload 7
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23702 ]
      // 15f: lload 2
      // 160: lcmp
      // 161: iflt 195
      // 164: aload 4
      // 166: ifnonnull 195
      // 169: goto 170
      // 16c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16f: athrow
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23703 ]
      // 173: lload 2
      // 174: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23704 ]
      // 17c: lload 2
      // 17d: invokedynamic T (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: if_acmpeq 211
      // 185: goto 18c
      // 188: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18b: athrow
      // 18c: aload 7
      // 18e: goto 195
      // 191: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 194: athrow
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23705 ]
      // 198: lload 2
      // 199: invokedynamic T (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23706 ]
      // 1a1: lload 2
      // 1a2: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: ifne 211
      // 1aa: aload 0
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23707 ]
      // 1ae: lload 2
      // 1af: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23708 ]
      // 1b7: lload 2
      // 1b8: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: aload 0
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23709 ]
      // 1c1: lload 2
      // 1c2: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23710 ]
      // 1ca: lload 2
      // 1cb: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23711 ]
      // 1d3: lload 2
      // 1d4: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23712 ]
      // 1dc: lload 2
      // 1dd: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: iload 6
      // 1e4: bipush 0
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23713 ]
      // 1e8: lload 2
      // 1e9: invokedynamic T (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: aload 0
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23714 ]
      // 1f2: lload 2
      // 1f3: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23715 ]
      // 1fb: lload 2
      // 1fc: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23716 ]
      // 204: lload 2
      // 205: invokedynamic R (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: goto 211
      // 20d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 210: athrow
      // 211: iinc 6 1
      // 214: aload 4
      // 216: ifnull 0db
      // 219: aload 0
      // 21a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2607 ]
      // 21d: lload 2
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23717 ]
      // 221: lcmp
      // 222: ifge 246
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23718 ]
      // 228: lload 2
      // 229: lxor
      // 22a: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23719 ]
      // 232: lload 2
      // 233: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: aload 0
      // 239: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2608 ]
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23720 ]
      // 23f: lload 2
      // 240: lxor
      // 241: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23721 ]
      // 249: lload 2
      // 24a: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: return
      // 250: aload 0
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23722 ]
      // 254: lload 2
      // 255: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23723 ]
      // 25d: lload 2
      // 25e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23724 ]
      // 266: lload 2
      // 267: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: aload 0
      // 26d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23725 ]
      // 270: lload 2
      // 271: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23726 ]
      // 279: lload 2
      // 27a: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: aload 0
      // 280: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2609 ]
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23727 ]
      // 286: lload 2
      // 287: lxor
      // 288: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23728 ]
      // 290: lload 2
      // 291: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: return
   }

   private void _i/* $VF was: 0i*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23729 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23730 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23731 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23732 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23733 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23734 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23735 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23736 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23737 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23738 ]
      // 047: land
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23739 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23740 ]
      // 052: land
      // 053: lstore 14
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23741 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23742 ]
      // 05d: land
      // 05e: lstore 16
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23743 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23744 ]
      // 068: land
      // 069: lstore 18
      // 06b: dup2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23745 ]
      // 06f: lxor
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23746 ]
      // 073: land
      // 074: lstore 20
      // 076: dup2
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23747 ]
      // 07a: lxor
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23748 ]
      // 07e: land
      // 07f: lstore 22
      // 081: dup2
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23749 ]
      // 085: lxor
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23750 ]
      // 089: land
      // 08a: lstore 24
      // 08c: dup2
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23751 ]
      // 090: lxor
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23752 ]
      // 094: land
      // 095: lstore 26
      // 097: pop2
      // 098: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 09b: astore 28
      // 09d: aload 0
      // 09e: aload 28
      // 0a0: ifnonnull 1f4
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23753 ]
      // 0a6: lload 2
      // 0a7: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ifne 1f3
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23754 ]
      // 0ba: lload 2
      // 0bb: lcmp
      // 0bc: ifle 16e
      // 0bf: aload 28
      // 0c1: ifnonnull 16e
      // 0c4: goto 0cb
      // 0c7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ca: athrow
      // 0cb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2610 ]
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23755 ]
      // 0d1: lload 2
      // 0d2: lxor
      // 0d3: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23756 ]
      // 0db: lload 2
      // 0dc: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23757 ]
      // 0e5: lload 2
      // 0e6: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: lload 16
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23758 ]
      // 0f0: lload 2
      // 0f1: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ifeq 16d
      // 0f9: goto 100
      // 0fc: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ff: athrow
      // 100: aload 0
      // 101: aload 0
      // 102: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2611 ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23759 ]
      // 108: lload 2
      // 109: lxor
      // 10a: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23760 ]
      // 112: lload 2
      // 113: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: lload 26
      // 11a: bipush 3
      // 11b: anewarray 289
      // 11e: dup_x2
      // 11f: dup_x2
      // 120: pop
      // 121: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 124: bipush 2
      // 125: swap
      // 126: aastore
      // 127: dup_x1
      // 128: swap
      // 129: bipush 1
      // 12a: swap
      // 12b: aastore
      // 12c: dup_x1
      // 12d: swap
      // 12e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 131: bipush 0
      // 132: swap
      // 133: aastore
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23761 ]
      // 137: lload 2
      // 138: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23762 ]
      // 140: lload 2
      // 141: invokedynamic q (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 0
      // 147: aload 0
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23763 ]
      // 14b: lload 2
      // 14c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ifnull 163
      // 154: goto 15b
      // 157: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15a: athrow
      // 15b: bipush 1
      // 15c: goto 164
      // 15f: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 162: athrow
      // 163: bipush 0
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23764 ]
      // 167: lload 2
      // 168: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: aload 0
      // 16e: aload 28
      // 170: ifnonnull 1f4
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23765 ]
      // 176: lload 2
      // 177: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: lload 16
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23766 ]
      // 181: lload 2
      // 182: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ifeq 1f3
      // 18a: goto 191
      // 18d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 190: athrow
      // 191: aload 0
      // 192: lload 2
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23767 ]
      // 196: lcmp
      // 197: ifge 1f4
      // 19a: aload 28
      // 19c: ifnonnull 1f4
      // 19f: goto 1a6
      // 1a2: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a5: athrow
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23768 ]
      // 1a9: lload 2
      // 1aa: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ifne 1f3
      // 1b2: goto 1b9
      // 1b5: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b8: athrow
      // 1b9: aload 0
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23769 ]
      // 1bd: lload 2
      // 1be: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23770 ]
      // 1c6: lload 2
      // 1c7: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2612 ]
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23771 ]
      // 1d2: lload 2
      // 1d3: lxor
      // 1d4: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23772 ]
      // 1dc: lload 2
      // 1dd: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: bipush 0
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23773 ]
      // 1e6: lload 2
      // 1e7: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: goto 1f3
      // 1ef: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f2: athrow
      // 1f3: aload 0
      // 1f4: aload 28
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23774 ]
      // 1f9: lload 2
      // 1fa: lcmp
      // 1fb: iflt 28d
      // 1fe: ifnonnull 28b
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23775 ]
      // 204: lload 2
      // 205: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23776 ]
      // 20d: lload 2
      // 20e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23777 ]
      // 216: lload 2
      // 217: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: instanceof net/minecraft/class_1707
      // 21f: lload 2
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23778 ]
      // 223: lcmp
      // 224: ifgt 26a
      // 227: ifeq 269
      // 22a: goto 231
      // 22d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 230: athrow
      // 231: aload 0
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23779 ]
      // 235: lload 2
      // 236: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23780 ]
      // 23e: lload 2
      // 23f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23781 ]
      // 247: lload 2
      // 248: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: aload 0
      // 24e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2613 ]
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23782 ]
      // 254: lload 2
      // 255: lxor
      // 256: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23783 ]
      // 25e: lload 2
      // 25f: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: return
      // 265: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 268: athrow
      // 269: bipush 1
      // 26a: lload 10
      // 26c: bipush 2
      // 26d: anewarray 289
      // 270: dup_x2
      // 271: dup_x2
      // 272: pop
      // 273: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 276: bipush 1
      // 277: swap
      // 278: aastore
      // 279: dup_x1
      // 27a: swap
      // 27b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27e: bipush 0
      // 27f: swap
      // 280: aastore
      // 281: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23784 ]
      // 284: lload 2
      // 285: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: aload 0
      // 28b: aload 28
      // 28d: lload 2
      // 28e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23785 ]
      // 291: lcmp
      // 292: ifge 33d
      // 295: ifnonnull 33b
      // 298: lload 4
      // 29a: bipush 1
      // 29b: anewarray 289
      // 29e: dup_x2
      // 29f: dup_x2
      // 2a0: pop
      // 2a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a4: bipush 0
      // 2a5: swap
      // 2a6: aastore
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23786 ]
      // 2aa: lload 2
      // 2ab: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ifne 33a
      // 2b3: goto 2ba
      // 2b6: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2b9: athrow
      // 2ba: aload 0
      // 2bb: aload 28
      // 2bd: ifnonnull 323
      // 2c0: goto 2c7
      // 2c3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c6: athrow
      // 2c7: lload 6
      // 2c9: bipush 1
      // 2ca: anewarray 289
      // 2cd: dup_x2
      // 2ce: dup_x2
      // 2cf: pop
      // 2d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d3: bipush 0
      // 2d4: swap
      // 2d5: aastore
      // 2d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23787 ]
      // 2d9: lload 2
      // 2da: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: ifne 322
      // 2e2: goto 2e9
      // 2e5: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e8: athrow
      // 2e9: aload 0
      // 2ea: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2614 ]
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23788 ]
      // 2f0: lload 2
      // 2f1: lxor
      // 2f2: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: bipush 1
      // 2f8: lload 24
      // 2fa: bipush 3
      // 2fb: anewarray 289
      // 2fe: dup_x2
      // 2ff: dup_x2
      // 300: pop
      // 301: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 304: bipush 2
      // 305: swap
      // 306: aastore
      // 307: dup_x1
      // 308: swap
      // 309: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 30c: bipush 1
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x1
      // 310: swap
      // 311: bipush 0
      // 312: swap
      // 313: aastore
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23789 ]
      // 317: lload 2
      // 318: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: return
      // 31e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 321: athrow
      // 322: aload 0
      // 323: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2615 ]
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23790 ]
      // 329: lload 2
      // 32a: lxor
      // 32b: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23791 ]
      // 333: lload 2
      // 334: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: return
      // 33a: aload 0
      // 33b: aload 28
      // 33d: ifnonnull 5bd
      // 340: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23792 ]
      // 343: lload 2
      // 344: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: ifnonnull 5bc
      // 34c: goto 353
      // 34f: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 352: athrow
      // 353: aload 0
      // 354: lconst_0
      // 355: lload 12
      // 357: bipush 2
      // 358: anewarray 289
      // 35b: dup_x2
      // 35c: dup_x2
      // 35d: pop
      // 35e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 361: bipush 1
      // 362: swap
      // 363: aastore
      // 364: dup_x2
      // 365: dup_x2
      // 366: pop
      // 367: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36a: bipush 0
      // 36b: swap
      // 36c: aastore
      // 36d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23793 ]
      // 370: lload 2
      // 371: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: l2i
      // 377: istore 29
      // 379: lload 2
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23794 ]
      // 37d: lcmp
      // 37e: ifge 3c1
      // 381: aload 0
      // 382: aload 28
      // 384: ifnonnull 5a6
      // 387: aload 0
      // 388: iload 29
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23795 ]
      // 38d: lload 2
      // 38e: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: lload 26
      // 395: bipush 3
      // 396: anewarray 289
      // 399: dup_x2
      // 39a: dup_x2
      // 39b: pop
      // 39c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39f: bipush 2
      // 3a0: swap
      // 3a1: aastore
      // 3a2: dup_x1
      // 3a3: swap
      // 3a4: bipush 1
      // 3a5: swap
      // 3a6: aastore
      // 3a7: dup_x1
      // 3a8: swap
      // 3a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3ac: bipush 0
      // 3ad: swap
      // 3ae: aastore
      // 3af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23796 ]
      // 3b2: lload 2
      // 3b3: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23797 ]
      // 3bb: lload 2
      // 3bc: invokedynamic q (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: aload 0
      // 3c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23798 ]
      // 3c5: lload 2
      // 3c6: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: ifnonnull 5a5
      // 3ce: goto 3d5
      // 3d1: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d4: athrow
      // 3d5: bipush 0
      // 3d6: lload 2
      // 3d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23799 ]
      // 3da: lcmp
      // 3db: ifgt 49f
      // 3de: lload 10
      // 3e0: bipush 2
      // 3e1: anewarray 289
      // 3e4: dup_x2
      // 3e5: dup_x2
      // 3e6: pop
      // 3e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ea: bipush 1
      // 3eb: swap
      // 3ec: aastore
      // 3ed: dup_x1
      // 3ee: swap
      // 3ef: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3f2: bipush 0
      // 3f3: swap
      // 3f4: aastore
      // 3f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23800 ]
      // 3f8: lload 2
      // 3f9: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: bipush 0
      // 3ff: aload 28
      // 401: ifnonnull 49f
      // 404: goto 40b
      // 407: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40a: athrow
      // 40b: bipush 1
      // 40c: lload 20
      // 40e: dup2_x2
      // 40f: pop2
      // 410: bipush 3
      // 411: anewarray 289
      // 414: dup_x1
      // 415: swap
      // 416: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 419: bipush 2
      // 41a: swap
      // 41b: aastore
      // 41c: dup_x1
      // 41d: swap
      // 41e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 421: bipush 1
      // 422: swap
      // 423: aastore
      // 424: dup_x2
      // 425: dup_x2
      // 426: pop
      // 427: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42a: bipush 0
      // 42b: swap
      // 42c: aastore
      // 42d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23801 ]
      // 430: lload 2
      // 431: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23802 ]
      // 439: lload 2
      // 43a: lcmp
      // 43b: ifle 489
      // 43e: aload 0
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23803 ]
      // 442: lload 2
      // 443: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: ifne 489
      // 44b: goto 452
      // 44e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 451: athrow
      // 452: aload 0
      // 453: lload 18
      // 455: bipush 1
      // 456: anewarray 289
      // 459: dup_x2
      // 45a: dup_x2
      // 45b: pop
      // 45c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45f: bipush 0
      // 460: swap
      // 461: aastore
      // 462: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23804 ]
      // 465: lload 2
      // 466: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: aload 0
      // 46c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2616 ]
      // 46f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23805 ]
      // 472: lload 2
      // 473: lxor
      // 474: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23806 ]
      // 47c: lload 2
      // 47d: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: goto 489
      // 485: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 488: athrow
      // 489: aload 0
      // 48a: aload 28
      // 48c: ifnonnull 4fa
      // 48f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23807 ]
      // 492: lload 2
      // 493: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: goto 49f
      // 49b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 49e: athrow
      // 49f: ifne 4f2
      // 4a2: aload 0
      // 4a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23808 ]
      // 4a6: lload 2
      // 4a7: lcmp
      // 4a8: ifle 4fa
      // 4ab: aload 28
      // 4ad: ifnonnull 4fa
      // 4b0: goto 4b7
      // 4b3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b6: athrow
      // 4b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23809 ]
      // 4ba: lload 2
      // 4bb: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c0: ifne 4f2
      // 4c3: goto 4ca
      // 4c6: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c9: athrow
      // 4ca: aload 0
      // 4cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23810 ]
      // 4ce: lload 2
      // 4cf: lcmp
      // 4d0: iflt 519
      // 4d3: aload 28
      // 4d5: ifnonnull 519
      // 4d8: goto 4df
      // 4db: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4de: athrow
      // 4df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23811 ]
      // 4e2: lload 2
      // 4e3: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: ifne 511
      // 4eb: goto 4f2
      // 4ee: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f1: athrow
      // 4f2: aload 0
      // 4f3: goto 4fa
      // 4f6: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f9: athrow
      // 4fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23812 ]
      // 4fd: lload 2
      // 4fe: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23813 ]
      // 506: lload 2
      // 507: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: aload 28
      // 50e: ifnull 5a4
      // 511: aload 0
      // 512: goto 519
      // 515: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 518: athrow
      // 519: aload 28
      // 51b: ifnonnull 592
      // 51e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23814 ]
      // 521: lload 2
      // 522: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: lload 16
      // 529: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23815 ]
      // 52c: lload 2
      // 52d: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: ifeq 58a
      // 535: goto 53c
      // 538: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53b: athrow
      // 53c: aload 0
      // 53d: aload 28
      // 53f: ifnonnull 592
      // 542: goto 549
      // 545: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 548: athrow
      // 549: lload 14
      // 54b: bipush 1
      // 54c: anewarray 289
      // 54f: dup_x2
      // 550: dup_x2
      // 551: pop
      // 552: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 555: bipush 0
      // 556: swap
      // 557: aastore
      // 558: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23816 ]
      // 55b: lload 2
      // 55c: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 561: ifeq 58a
      // 564: goto 56b
      // 567: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56a: athrow
      // 56b: aload 0
      // 56c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23817 ]
      // 56f: lload 2
      // 570: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 575: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23818 ]
      // 578: lload 2
      // 579: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57e: aload 28
      // 580: ifnull 5a4
      // 583: goto 58a
      // 586: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 589: athrow
      // 58a: aload 0
      // 58b: goto 592
      // 58e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 591: athrow
      // 592: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23819 ]
      // 595: lload 2
      // 596: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23820 ]
      // 59e: lload 2
      // 59f: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a4: return
      // 5a5: aload 0
      // 5a6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2617 ]
      // 5a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23821 ]
      // 5ac: lload 2
      // 5ad: lxor
      // 5ae: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23822 ]
      // 5b6: lload 2
      // 5b7: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: aload 0
      // 5bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23823 ]
      // 5c0: lload 2
      // 5c1: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23824 ]
      // 5c9: lload 2
      // 5ca: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: aload 0
      // 5d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23825 ]
      // 5d3: lload 2
      // 5d4: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23826 ]
      // 5dc: lload 2
      // 5dd: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23827 ]
      // 5e5: lload 2
      // 5e6: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5eb: astore 29
      // 5ed: aload 28
      // 5ef: lload 2
      // 5f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23828 ]
      // 5f3: lcmp
      // 5f4: ifgt 7f3
      // 5f7: ifnonnull 7b4
      // 5fa: aload 29
      // 5fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23829 ]
      // 5ff: lload 2
      // 600: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 605: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23830 ]
      // 608: lload 2
      // 609: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60e: ifne 79d
      // 611: goto 618
      // 614: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 617: athrow
      // 618: bipush 0
      // 619: aload 28
      // 61b: ifnonnull 70f
      // 61e: goto 625
      // 621: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 624: athrow
      // 625: bipush 1
      // 626: lload 20
      // 628: dup2_x2
      // 629: pop2
      // 62a: bipush 3
      // 62b: anewarray 289
      // 62e: dup_x1
      // 62f: swap
      // 630: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 633: bipush 2
      // 634: swap
      // 635: aastore
      // 636: dup_x1
      // 637: swap
      // 638: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 63b: bipush 1
      // 63c: swap
      // 63d: aastore
      // 63e: dup_x2
      // 63f: dup_x2
      // 640: pop
      // 641: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 644: bipush 0
      // 645: swap
      // 646: aastore
      // 647: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23831 ]
      // 64a: lload 2
      // 64b: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 650: aload 0
      // 651: dup
      // 652: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23832 ]
      // 655: lload 2
      // 656: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65b: bipush 1
      // 65c: iadd
      // 65d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23833 ]
      // 660: lload 2
      // 661: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 666: aload 0
      // 667: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23834 ]
      // 66a: lload 2
      // 66b: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 670: aload 0
      // 671: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23835 ]
      // 674: lload 2
      // 675: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67a: lload 22
      // 67c: bipush 1
      // 67d: anewarray 289
      // 680: dup_x2
      // 681: dup_x2
      // 682: pop
      // 683: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 686: bipush 0
      // 687: swap
      // 688: aastore
      // 689: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23836 ]
      // 68c: lload 2
      // 68d: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 692: if_icmple 79c
      // 695: goto 69c
      // 698: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69b: athrow
      // 69c: aload 0
      // 69d: dup
      // 69e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23837 ]
      // 6a1: lload 2
      // 6a2: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a7: bipush 1
      // 6a8: iadd
      // 6a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23838 ]
      // 6ac: lload 2
      // 6ad: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: aload 0
      // 6b3: dup
      // 6b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23839 ]
      // 6b7: lload 2
      // 6b8: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bd: bipush 1
      // 6be: iadd
      // 6bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23840 ]
      // 6c2: lload 2
      // 6c3: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c8: aload 0
      // 6c9: lload 2
      // 6ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23841 ]
      // 6cd: lcmp
      // 6ce: ifgt 713
      // 6d1: aload 28
      // 6d3: ifnonnull 713
      // 6d6: goto 6dd
      // 6d9: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6dc: athrow
      // 6dd: aconst_null
      // 6de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23842 ]
      // 6e1: lload 2
      // 6e2: invokedynamic q (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e7: aload 0
      // 6e8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2618 ]
      // 6eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23843 ]
      // 6ee: lload 2
      // 6ef: lxor
      // 6f0: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23844 ]
      // 6f8: lload 2
      // 6f9: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fe: aload 0
      // 6ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23845 ]
      // 702: lload 2
      // 703: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 708: goto 70f
      // 70b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70e: athrow
      // 70f: ifeq 79c
      // 712: aload 0
      // 713: aload 28
      // 715: lload 2
      // 716: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23846 ]
      // 719: lcmp
      // 71a: ifgt 73e
      // 71d: ifnonnull 73c
      // 720: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23847 ]
      // 723: lload 2
      // 724: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 729: bipush 1
      // 72a: if_icmplt 79c
      // 72d: goto 734
      // 730: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 733: athrow
      // 734: aload 0
      // 735: goto 73c
      // 738: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 73b: athrow
      // 73c: aload 28
      // 73e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23848 ]
      // 741: lload 2
      // 742: lcmp
      // 743: ifle 758
      // 746: ifnonnull 78a
      // 749: lload 14
      // 74b: bipush 1
      // 74c: anewarray 289
      // 74f: dup_x2
      // 750: dup_x2
      // 751: pop
      // 752: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 755: bipush 0
      // 756: swap
      // 757: aastore
      // 758: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23849 ]
      // 75b: lload 2
      // 75c: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 761: ifeq 79c
      // 764: goto 76b
      // 767: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 76a: athrow
      // 76b: aload 0
      // 76c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2619 ]
      // 76f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23850 ]
      // 772: lload 2
      // 773: lxor
      // 774: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 779: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23851 ]
      // 77c: lload 2
      // 77d: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 782: aload 0
      // 783: goto 78a
      // 786: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 789: athrow
      // 78a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23852 ]
      // 78d: lload 2
      // 78e: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 793: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23853 ]
      // 796: lload 2
      // 797: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79c: return
      // 79d: aload 0
      // 79e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2620 ]
      // 7a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23854 ]
      // 7a4: lload 2
      // 7a5: lxor
      // 7a6: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23855 ]
      // 7ae: lload 2
      // 7af: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b4: aload 0
      // 7b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23856 ]
      // 7b8: lload 2
      // 7b9: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23857 ]
      // 7c1: lload 2
      // 7c2: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c7: aload 0
      // 7c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23858 ]
      // 7cb: lload 2
      // 7cc: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23859 ]
      // 7d4: lload 2
      // 7d5: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7da: lload 8
      // 7dc: bipush 3
      // 7dd: anewarray 289
      // 7e0: dup_x2
      // 7e1: dup_x2
      // 7e2: pop
      // 7e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e6: bipush 2
      // 7e7: swap
      // 7e8: aastore
      // 7e9: dup_x1
      // 7ea: swap
      // 7eb: bipush 1
      // 7ec: swap
      // 7ed: aastore
      // 7ee: dup_x1
      // 7ef: swap
      // 7f0: bipush 0
      // 7f1: swap
      // 7f2: aastore
      // 7f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23860 ]
      // 7f6: lload 2
      // 7f7: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4S; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fc: astore 30
      // 7fe: aload 0
      // 7ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23861 ]
      // 802: lload 2
      // 803: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 808: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23862 ]
      // 80b: lload 2
      // 80c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 811: aload 30
      // 813: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23863 ]
      // 816: lload 2
      // 817: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81c: d2f
      // 81d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23864 ]
      // 820: lload 2
      // 821: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 826: aload 0
      // 827: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23865 ]
      // 82a: lload 2
      // 82b: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 830: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23866 ]
      // 833: lload 2
      // 834: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 839: aload 30
      // 83b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23867 ]
      // 83e: lload 2
      // 83f: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 844: d2f
      // 845: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23868 ]
      // 848: lload 2
      // 849: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84e: lload 20
      // 850: bipush 1
      // 851: bipush 1
      // 852: bipush 3
      // 853: anewarray 289
      // 856: dup_x1
      // 857: swap
      // 858: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 85b: bipush 2
      // 85c: swap
      // 85d: aastore
      // 85e: dup_x1
      // 85f: swap
      // 860: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 863: bipush 1
      // 864: swap
      // 865: aastore
      // 866: dup_x2
      // 867: dup_x2
      // 868: pop
      // 869: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 86c: bipush 0
      // 86d: swap
      // 86e: aastore
      // 86f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23869 ]
      // 872: lload 2
      // 873: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 878: return
   }

   private void _O/* $VF was: 0O*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23870 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23871 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23872 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23873 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23874 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23875 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23876 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23877 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: pop2
      // 040: lload 10
      // 042: bipush 0
      // 043: bipush 1
      // 044: bipush 3
      // 045: anewarray 289
      // 048: dup_x1
      // 049: swap
      // 04a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 04d: bipush 2
      // 04e: swap
      // 04f: aastore
      // 050: dup_x1
      // 051: swap
      // 052: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 055: bipush 1
      // 056: swap
      // 057: aastore
      // 058: dup_x2
      // 059: dup_x2
      // 05a: pop
      // 05b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05e: bipush 0
      // 05f: swap
      // 060: aastore
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23878 ]
      // 064: lload 2
      // 065: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 06d: bipush 0
      // 06e: lload 8
      // 070: bipush 2
      // 071: anewarray 289
      // 074: dup_x2
      // 075: dup_x2
      // 076: pop
      // 077: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07a: bipush 1
      // 07b: swap
      // 07c: aastore
      // 07d: dup_x1
      // 07e: swap
      // 07f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 082: bipush 0
      // 083: swap
      // 084: aastore
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23879 ]
      // 088: lload 2
      // 089: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: aload 0
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23880 ]
      // 092: lload 2
      // 093: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23881 ]
      // 09b: lload 2
      // 09c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23882 ]
      // 0a4: lload 2
      // 0a5: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 14
      // 0ac: astore 12
      // 0ae: aload 14
      // 0b0: aload 12
      // 0b2: ifnonnull 0cb
      // 0b5: instanceof net/minecraft/class_1707
      // 0b8: ifeq 143
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: aload 14
      // 0c4: goto 0cb
      // 0c7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ca: athrow
      // 0cb: checkcast net/minecraft/class_1707
      // 0ce: astore 13
      // 0d0: aload 12
      // 0d2: ifnonnull 142
      // 0d5: aload 13
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23883 ]
      // 0da: lload 2
      // 0db: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2621 ]
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23884 ]
      // 0e6: lload 2
      // 0e7: lxor
      // 0e8: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: if_icmpne 10f
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23885 ]
      // 0fb: lload 2
      // 0fc: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23886 ]
      // 104: lload 2
      // 105: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: return
      // 10b: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10e: athrow
      // 10f: aload 0
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23887 ]
      // 113: lload 2
      // 114: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23888 ]
      // 11c: lload 2
      // 11d: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23889 ]
      // 125: lload 2
      // 126: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aload 0
      // 12c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2622 ]
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23890 ]
      // 132: lload 2
      // 133: lxor
      // 134: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23891 ]
      // 13c: lload 2
      // 13d: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: return
      // 143: aload 0
      // 144: aload 12
      // 146: ifnonnull 1ed
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23892 ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23893 ]
      // 14f: lload 2
      // 150: lcmp
      // 151: iflt 1b6
      // 154: lload 2
      // 155: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ifnull 1b2
      // 15d: goto 164
      // 160: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 163: athrow
      // 164: aload 0
      // 165: aload 12
      // 167: ifnonnull 201
      // 16a: goto 171
      // 16d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 170: athrow
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23894 ]
      // 174: lload 2
      // 175: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23895 ]
      // 17d: lload 2
      // 17e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: aload 0
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23896 ]
      // 187: lload 2
      // 188: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23897 ]
      // 190: lload 2
      // 191: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23898 ]
      // 199: lload 2
      // 19a: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23899 ]
      // 1a2: lload 2
      // 1a3: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: if_acmpeq 200
      // 1ab: goto 1b2
      // 1ae: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b1: athrow
      // 1b2: aload 0
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23900 ]
      // 1b6: lload 2
      // 1b7: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23901 ]
      // 1bf: lload 2
      // 1c0: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2623 ]
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23902 ]
      // 1cb: lload 2
      // 1cc: lxor
      // 1cd: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23903 ]
      // 1d5: lload 2
      // 1d6: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: bipush 0
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23904 ]
      // 1df: lload 2
      // 1e0: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 0
      // 1e6: goto 1ed
      // 1e9: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ec: athrow
      // 1ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23905 ]
      // 1f0: lload 2
      // 1f1: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23906 ]
      // 1f9: lload 2
      // 1fa: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: return
      // 200: aload 0
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23907 ]
      // 204: lload 2
      // 205: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23908 ]
      // 20d: lload 2
      // 20e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: aload 0
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23909 ]
      // 217: lload 2
      // 218: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23910 ]
      // 220: lload 2
      // 221: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: lload 4
      // 228: bipush 3
      // 229: anewarray 289
      // 22c: dup_x2
      // 22d: dup_x2
      // 22e: pop
      // 22f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 232: bipush 2
      // 233: swap
      // 234: aastore
      // 235: dup_x1
      // 236: swap
      // 237: bipush 1
      // 238: swap
      // 239: aastore
      // 23a: dup_x1
      // 23b: swap
      // 23c: bipush 0
      // 23d: swap
      // 23e: aastore
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23911 ]
      // 242: lload 2
      // 243: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4S; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: astore 13
      // 24a: aload 0
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23912 ]
      // 24e: lload 2
      // 24f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23913 ]
      // 257: lload 2
      // 258: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 13
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23914 ]
      // 262: lload 2
      // 263: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: d2f
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23915 ]
      // 26c: lload 2
      // 26d: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aload 0
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23916 ]
      // 276: lload 2
      // 277: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23917 ]
      // 27f: lload 2
      // 280: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: aload 13
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23918 ]
      // 28a: lload 2
      // 28b: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: d2f
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23919 ]
      // 294: lload 2
      // 295: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: aload 0
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23920 ]
      // 29e: lload 2
      // 29f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23921 ]
      // 2a7: lload 2
      // 2a8: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: astore 15
      // 2af: aload 15
      // 2b1: aload 12
      // 2b3: ifnonnull 2cc
      // 2b6: instanceof net/minecraft/class_3965
      // 2b9: ifeq 35f
      // 2bc: goto 2c3
      // 2bf: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c2: athrow
      // 2c3: aload 15
      // 2c5: goto 2cc
      // 2c8: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cb: athrow
      // 2cc: checkcast net/minecraft/class_3965
      // 2cf: astore 14
      // 2d1: aload 12
      // 2d3: ifnonnull 348
      // 2d6: aload 0
      // 2d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23922 ]
      // 2da: lload 2
      // 2db: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23923 ]
      // 2e3: lload 2
      // 2e4: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: aload 14
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23924 ]
      // 2ee: lload 2
      // 2ef: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23925 ]
      // 2f7: lload 2
      // 2f8: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23926 ]
      // 300: lload 2
      // 301: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23927 ]
      // 309: lload 2
      // 30a: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: if_acmpne 35f
      // 312: goto 319
      // 315: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 318: athrow
      // 319: aload 14
      // 31b: bipush 1
      // 31c: lload 6
      // 31e: bipush 3
      // 31f: anewarray 289
      // 322: dup_x2
      // 323: dup_x2
      // 324: pop
      // 325: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 328: bipush 2
      // 329: swap
      // 32a: aastore
      // 32b: dup_x1
      // 32c: swap
      // 32d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 330: bipush 1
      // 331: swap
      // 332: aastore
      // 333: dup_x1
      // 334: swap
      // 335: bipush 0
      // 336: swap
      // 337: aastore
      // 338: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23928 ]
      // 33b: lload 2
      // 33c: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: goto 348
      // 344: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 347: athrow
      // 348: aload 0
      // 349: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2624 ]
      // 34c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23929 ]
      // 34f: lload 2
      // 350: lxor
      // 351: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23930 ]
      // 359: lload 2
      // 35a: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: return
   }

   private void _T/* $VF was: 0T*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23931 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23932 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 022: astore 6
      // 024: aload 0
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23933 ]
      // 028: lload 2
      // 029: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23934 ]
      // 031: lload 2
      // 032: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23935 ]
      // 03a: lload 2
      // 03b: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: astore 8
      // 042: aload 6
      // 044: ifnonnull 0d1
      // 047: aload 8
      // 049: instanceof net/minecraft/class_1707
      // 04c: ifeq 084
      // 04f: goto 056
      // 052: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 055: athrow
      // 056: aload 8
      // 058: checkcast net/minecraft/class_1707
      // 05b: astore 7
      // 05d: aload 7
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23936 ]
      // 062: lload 2
      // 063: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 6
      // 06a: ifnonnull 0d3
      // 06d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2625 ]
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23937 ]
      // 073: lload 2
      // 074: lxor
      // 075: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: if_icmpeq 0d2
      // 07d: goto 084
      // 080: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 083: athrow
      // 084: aload 0
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23938 ]
      // 088: lload 2
      // 089: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23939 ]
      // 091: lload 2
      // 092: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23940 ]
      // 09a: lload 2
      // 09b: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: aload 0
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23941 ]
      // 0a4: lload 2
      // 0a5: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23942 ]
      // 0ad: lload 2
      // 0ae: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 0
      // 0b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2626 ]
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23943 ]
      // 0ba: lload 2
      // 0bb: lxor
      // 0bc: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23944 ]
      // 0c4: lload 2
      // 0c5: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: goto 0d1
      // 0cd: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d0: athrow
      // 0d1: return
      // 0d2: bipush 0
      // 0d3: istore 8
      // 0d5: bipush 0
      // 0d6: istore 9
      // 0d8: iload 9
      // 0da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2627 ]
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23945 ]
      // 0e0: lload 2
      // 0e1: lxor
      // 0e2: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: if_icmpge 158
      // 0ea: aload 0
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23946 ]
      // 0ee: lload 2
      // 0ef: lcmp
      // 0f0: iflt 195
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23947 ]
      // 0f6: lload 2
      // 0f7: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: aload 6
      // 0fe: ifnonnull 182
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23948 ]
      // 104: lload 2
      // 105: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23949 ]
      // 10d: lload 2
      // 10e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23950 ]
      // 116: lload 2
      // 117: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: iload 9
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23951 ]
      // 121: lload 2
      // 122: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: checkcast net/minecraft/class_1799
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23952 ]
      // 12d: lload 2
      // 12e: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23953 ]
      // 136: lload 2
      // 137: invokedynamic T (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: if_acmpne 150
      // 13f: goto 146
      // 142: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 145: athrow
      // 146: iinc 8 1
      // 149: goto 150
      // 14c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14f: athrow
      // 150: iinc 9 1
      // 153: aload 6
      // 155: ifnull 0d8
      // 158: lload 2
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23954 ]
      // 15c: lcmp
      // 15d: ifgt 1c8
      // 160: iload 8
      // 162: aload 6
      // 164: ifnonnull 1d9
      // 167: ifne 1c9
      // 16a: goto 171
      // 16d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 170: athrow
      // 171: aload 0
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23955 ]
      // 175: lload 2
      // 176: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: goto 182
      // 17e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 181: athrow
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23956 ]
      // 185: lload 2
      // 186: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23957 ]
      // 18e: lload 2
      // 18f: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 0
      // 195: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2628 ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23958 ]
      // 19b: lload 2
      // 19c: lxor
      // 19d: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: bipush 1
      // 1a3: lload 4
      // 1a5: bipush 3
      // 1a6: anewarray 289
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1af: bipush 2
      // 1b0: swap
      // 1b1: aastore
      // 1b2: dup_x1
      // 1b3: swap
      // 1b4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b7: bipush 1
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23959 ]
      // 1c2: lload 2
      // 1c3: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: return
      // 1c9: bipush 0
      // 1ca: istore 9
      // 1cc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2629 ]
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23960 ]
      // 1d2: lload 2
      // 1d3: lxor
      // 1d4: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: istore 10
      // 1db: iload 10
      // 1dd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2630 ]
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23961 ]
      // 1e3: lload 2
      // 1e4: lxor
      // 1e5: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: if_icmpge 2dd
      // 1ed: aload 0
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23962 ]
      // 1f1: lload 2
      // 1f2: lcmp
      // 1f3: iflt 22a
      // 1f6: aload 6
      // 1f8: ifnonnull 325
      // 1fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23963 ]
      // 1fe: lload 2
      // 1ff: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23964 ]
      // 207: lload 2
      // 208: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23965 ]
      // 210: lload 2
      // 211: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23966 ]
      // 219: lload 2
      // 21a: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: iload 10
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23967 ]
      // 224: lload 2
      // 225: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: checkcast net/minecraft/class_1799
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23968 ]
      // 230: lload 2
      // 231: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: astore 11
      // 238: aload 6
      // 23a: lload 2
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23969 ]
      // 23e: lcmp
      // 23f: ifgt 2da
      // 242: ifnonnull 2d8
      // 245: aload 11
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23970 ]
      // 24a: lload 2
      // 24b: invokedynamic T (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: if_acmpne 2d5
      // 253: goto 25a
      // 256: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 259: athrow
      // 25a: aload 0
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23971 ]
      // 25e: lload 2
      // 25f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23972 ]
      // 267: lload 2
      // 268: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 0
      // 26e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23973 ]
      // 271: lload 2
      // 272: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23974 ]
      // 27a: lload 2
      // 27b: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23975 ]
      // 283: lload 2
      // 284: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23976 ]
      // 28c: lload 2
      // 28d: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: iload 10
      // 294: bipush 0
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23977 ]
      // 298: lload 2
      // 299: invokedynamic T (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: aload 0
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23978 ]
      // 2a2: lload 2
      // 2a3: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23979 ]
      // 2ab: lload 2
      // 2ac: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23980 ]
      // 2b4: lload 2
      // 2b5: invokedynamic R (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: bipush 1
      // 2bb: istore 9
      // 2bd: aload 0
      // 2be: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2631 ]
      // 2c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23981 ]
      // 2c4: lload 2
      // 2c5: lxor
      // 2c6: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23982 ]
      // 2ce: lload 2
      // 2cf: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: return
      // 2d5: iinc 10 1
      // 2d8: aload 6
      // 2da: ifnull 1db
      // 2dd: lload 2
      // 2de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23983 ]
      // 2e1: lcmp
      // 2e2: ifgt 337
      // 2e5: iload 9
      // 2e7: ifne 337
      // 2ea: aload 0
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23984 ]
      // 2ee: lload 2
      // 2ef: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23985 ]
      // 2f7: lload 2
      // 2f8: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23986 ]
      // 300: lload 2
      // 301: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: aload 0
      // 307: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2632 ]
      // 30a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23987 ]
      // 30d: lload 2
      // 30e: lxor
      // 30f: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23988 ]
      // 317: lload 2
      // 318: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: aload 0
      // 31e: goto 325
      // 321: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 324: athrow
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23989 ]
      // 328: lload 2
      // 329: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23990 ]
      // 331: lload 2
      // 332: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: return
   }

   private void _c/* $VF was: 0c*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23991 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23992 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23993 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23994 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23995 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23996 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23997 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23998 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 23999 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24000 ]
      // 047: land
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24001 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24002 ]
      // 052: land
      // 053: lstore 14
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24003 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24004 ]
      // 05d: land
      // 05e: lstore 16
      // 060: pop2
      // 061: lload 12
      // 063: bipush 0
      // 064: bipush 1
      // 065: bipush 3
      // 066: anewarray 289
      // 069: dup_x1
      // 06a: swap
      // 06b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 06e: bipush 2
      // 06f: swap
      // 070: aastore
      // 071: dup_x1
      // 072: swap
      // 073: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 076: bipush 1
      // 077: swap
      // 078: aastore
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 0
      // 080: swap
      // 081: aastore
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24005 ]
      // 085: lload 2
      // 086: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 08e: bipush 0
      // 08f: lload 8
      // 091: bipush 2
      // 092: anewarray 289
      // 095: dup_x2
      // 096: dup_x2
      // 097: pop
      // 098: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09b: bipush 1
      // 09c: swap
      // 09d: aastore
      // 09e: dup_x1
      // 09f: swap
      // 0a0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a3: bipush 0
      // 0a4: swap
      // 0a5: aastore
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24006 ]
      // 0a9: lload 2
      // 0aa: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 0
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24007 ]
      // 0b3: lload 2
      // 0b4: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24008 ]
      // 0bc: lload 2
      // 0bd: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24009 ]
      // 0c5: lload 2
      // 0c6: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 20
      // 0cd: astore 18
      // 0cf: aload 20
      // 0d1: aload 18
      // 0d3: ifnonnull 0ec
      // 0d6: instanceof net/minecraft/class_1707
      // 0d9: ifeq 564
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e2: athrow
      // 0e3: aload 20
      // 0e5: goto 0ec
      // 0e8: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eb: athrow
      // 0ec: checkcast net/minecraft/class_1707
      // 0ef: astore 19
      // 0f1: aload 18
      // 0f3: ifnonnull 563
      // 0f6: aload 19
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24010 ]
      // 0fb: lload 2
      // 0fc: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2633 ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24011 ]
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: if_icmpne 530
      // 111: goto 118
      // 114: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 117: athrow
      // 118: bipush 0
      // 119: istore 20
      // 11b: bipush 0
      // 11c: istore 21
      // 11e: iload 21
      // 120: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2634 ]
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24012 ]
      // 126: lload 2
      // 127: lxor
      // 128: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: if_icmpge 19e
      // 130: aload 0
      // 131: aload 18
      // 133: lload 2
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24013 ]
      // 137: lcmp
      // 138: ifge 205
      // 13b: ifnonnull 1db
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24014 ]
      // 141: lload 2
      // 142: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24015 ]
      // 14a: lload 2
      // 14b: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24016 ]
      // 153: lload 2
      // 154: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24017 ]
      // 15c: lload 2
      // 15d: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: iload 21
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24018 ]
      // 167: lload 2
      // 168: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: checkcast net/minecraft/class_1799
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24019 ]
      // 173: lload 2
      // 174: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24020 ]
      // 17c: lload 2
      // 17d: invokedynamic T (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: if_acmpne 196
      // 185: goto 18c
      // 188: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18b: athrow
      // 18c: iinc 20 1
      // 18f: goto 196
      // 192: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 195: athrow
      // 196: iinc 21 1
      // 199: aload 18
      // 19b: ifnull 11e
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24021 ]
      // 1a1: lload 2
      // 1a2: lcmp
      // 1a3: iflt 20e
      // 1a6: iload 20
      // 1a8: aload 18
      // 1aa: ifnonnull 21f
      // 1ad: ifne 20f
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24022 ]
      // 1bb: lload 2
      // 1bc: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24023 ]
      // 1c4: lload 2
      // 1c5: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24024 ]
      // 1cd: lload 2
      // 1ce: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: aload 0
      // 1d4: goto 1db
      // 1d7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1da: athrow
      // 1db: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2635 ]
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24025 ]
      // 1e1: lload 2
      // 1e2: lxor
      // 1e3: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: bipush 1
      // 1e9: lload 14
      // 1eb: bipush 3
      // 1ec: anewarray 289
      // 1ef: dup_x2
      // 1f0: dup_x2
      // 1f1: pop
      // 1f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1f5: bipush 2
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1fd: bipush 1
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x1
      // 201: swap
      // 202: bipush 0
      // 203: swap
      // 204: aastore
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24026 ]
      // 208: lload 2
      // 209: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: return
      // 20f: bipush 0
      // 210: istore 21
      // 212: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2636 ]
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24027 ]
      // 218: lload 2
      // 219: lxor
      // 21a: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: istore 22
      // 221: iload 22
      // 223: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2637 ]
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24028 ]
      // 229: lload 2
      // 22a: lxor
      // 22b: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: if_icmpge 323
      // 233: aload 0
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24029 ]
      // 237: lload 2
      // 238: lcmp
      // 239: ifle 36b
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24030 ]
      // 23f: lload 2
      // 240: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: aload 18
      // 247: ifnonnull 341
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24031 ]
      // 24d: lload 2
      // 24e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24032 ]
      // 256: lload 2
      // 257: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24033 ]
      // 25f: lload 2
      // 260: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2371; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: iload 22
      // 267: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24034 ]
      // 26a: lload 2
      // 26b: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: checkcast net/minecraft/class_1799
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24035 ]
      // 276: lload 2
      // 277: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: astore 23
      // 27e: aload 18
      // 280: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24036 ]
      // 283: lload 2
      // 284: lcmp
      // 285: iflt 320
      // 288: ifnonnull 31e
      // 28b: aload 23
      // 28d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24037 ]
      // 290: lload 2
      // 291: invokedynamic T (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: if_acmpne 31b
      // 299: goto 2a0
      // 29c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29f: athrow
      // 2a0: aload 0
      // 2a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24038 ]
      // 2a4: lload 2
      // 2a5: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24039 ]
      // 2ad: lload 2
      // 2ae: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: aload 0
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24040 ]
      // 2b7: lload 2
      // 2b8: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24041 ]
      // 2c0: lload 2
      // 2c1: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24042 ]
      // 2c9: lload 2
      // 2ca: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24043 ]
      // 2d2: lload 2
      // 2d3: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: iload 22
      // 2da: bipush 0
      // 2db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24044 ]
      // 2de: lload 2
      // 2df: invokedynamic T (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: aload 0
      // 2e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24045 ]
      // 2e8: lload 2
      // 2e9: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24046 ]
      // 2f1: lload 2
      // 2f2: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24047 ]
      // 2fa: lload 2
      // 2fb: invokedynamic R (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: bipush 1
      // 301: istore 21
      // 303: aload 0
      // 304: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2638 ]
      // 307: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24048 ]
      // 30a: lload 2
      // 30b: lxor
      // 30c: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24049 ]
      // 314: lload 2
      // 315: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: return
      // 31b: iinc 22 1
      // 31e: aload 18
      // 320: ifnull 221
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24050 ]
      // 326: lload 2
      // 327: lcmp
      // 328: iflt 36a
      // 32b: iload 21
      // 32d: ifne 52f
      // 330: aload 0
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24051 ]
      // 334: lload 2
      // 335: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: goto 341
      // 33d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 340: athrow
      // 341: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24052 ]
      // 344: lload 2
      // 345: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24053 ]
      // 34d: lload 2
      // 34e: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: aload 0
      // 354: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2639 ]
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24054 ]
      // 35a: lload 2
      // 35b: lxor
      // 35c: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24055 ]
      // 364: lload 2
      // 365: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: aload 0
      // 36b: bipush 5
      // 36c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24056 ]
      // 36f: lload 2
      // 370: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: lload 16
      // 377: bipush 3
      // 378: anewarray 289
      // 37b: dup_x2
      // 37c: dup_x2
      // 37d: pop
      // 37e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 381: bipush 2
      // 382: swap
      // 383: aastore
      // 384: dup_x1
      // 385: swap
      // 386: bipush 1
      // 387: swap
      // 388: aastore
      // 389: dup_x1
      // 38a: swap
      // 38b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 38e: bipush 0
      // 38f: swap
      // 390: aastore
      // 391: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24057 ]
      // 394: lload 2
      // 395: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: astore 22
      // 39c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24058 ]
      // 39f: lload 2
      // 3a0: lcmp
      // 3a1: iflt 48a
      // 3a4: aload 22
      // 3a6: ifnull 48a
      // 3a9: aload 0
      // 3aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24059 ]
      // 3ad: lload 2
      // 3ae: lcmp
      // 3af: ifle 418
      // 3b2: aload 18
      // 3b4: ifnonnull 418
      // 3b7: goto 3be
      // 3ba: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3bd: athrow
      // 3be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24060 ]
      // 3c1: lload 2
      // 3c2: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: ifeq 410
      // 3ca: goto 3d1
      // 3cd: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d0: athrow
      // 3d1: aload 0
      // 3d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24061 ]
      // 3d5: lload 2
      // 3d6: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24062 ]
      // 3de: lload 2
      // 3df: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2640 ]
      // 3e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24063 ]
      // 3ea: lload 2
      // 3eb: lxor
      // 3ec: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24064 ]
      // 3f4: lload 2
      // 3f5: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: bipush 0
      // 3fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24065 ]
      // 3fe: lload 2
      // 3ff: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: aload 18
      // 406: ifnull 46a
      // 409: goto 410
      // 40c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40f: athrow
      // 410: aload 0
      // 411: goto 418
      // 414: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 417: athrow
      // 418: aload 18
      // 41a: ifnonnull 46b
      // 41d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24066 ]
      // 420: lload 2
      // 421: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 426: ifeq 46a
      // 429: goto 430
      // 42c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 42f: athrow
      // 430: aload 0
      // 431: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24067 ]
      // 434: lload 2
      // 435: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24068 ]
      // 43d: lload 2
      // 43e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2641 ]
      // 446: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24069 ]
      // 449: lload 2
      // 44a: lxor
      // 44b: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24070 ]
      // 453: lload 2
      // 454: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: bipush 0
      // 45a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24071 ]
      // 45d: lload 2
      // 45e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 463: goto 46a
      // 466: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 469: athrow
      // 46a: aload 0
      // 46b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24072 ]
      // 46e: lload 2
      // 46f: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24073 ]
      // 477: lload 2
      // 478: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: lload 2
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24074 ]
      // 481: lcmp
      // 482: ifge 48a
      // 485: aload 18
      // 487: ifnull 52f
      // 48a: aload 0
      // 48b: aload 18
      // 48d: ifnonnull 51d
      // 490: goto 497
      // 493: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 496: athrow
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24075 ]
      // 49a: lload 2
      // 49b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24076 ]
      // 49e: lcmp
      // 49f: ifge 4ed
      // 4a2: lload 2
      // 4a3: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a8: ifne 4e9
      // 4ab: goto 4b2
      // 4ae: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b1: athrow
      // 4b2: aload 0
      // 4b3: lload 10
      // 4b5: bipush 1
      // 4b6: anewarray 289
      // 4b9: dup_x2
      // 4ba: dup_x2
      // 4bb: pop
      // 4bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4bf: bipush 0
      // 4c0: swap
      // 4c1: aastore
      // 4c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24077 ]
      // 4c5: lload 2
      // 4c6: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: aload 0
      // 4cc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2642 ]
      // 4cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24078 ]
      // 4d2: lload 2
      // 4d3: lxor
      // 4d4: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24079 ]
      // 4dc: lload 2
      // 4dd: invokedynamic q (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: goto 4e9
      // 4e5: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e8: athrow
      // 4e9: aload 0
      // 4ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24080 ]
      // 4ed: lload 2
      // 4ee: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24081 ]
      // 4f6: lload 2
      // 4f7: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2643 ]
      // 4ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24082 ]
      // 502: lload 2
      // 503: lxor
      // 504: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24083 ]
      // 50c: lload 2
      // 50d: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 512: bipush 0
      // 513: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24084 ]
      // 516: lload 2
      // 517: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51c: aload 0
      // 51d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24085 ]
      // 520: lload 2
      // 521: invokedynamic T (JJ)Ldev/krypton/2r; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 526: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24086 ]
      // 529: lload 2
      // 52a: invokedynamic q (Ljava/lang/Object;Ldev/krypton/2r;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52f: return
      // 530: aload 0
      // 531: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24087 ]
      // 534: lload 2
      // 535: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24088 ]
      // 53d: lload 2
      // 53e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 543: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24089 ]
      // 546: lload 2
      // 547: invokedynamic R (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: aload 0
      // 54d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2644 ]
      // 550: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24090 ]
      // 553: lload 2
      // 554: lxor
      // 555: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24091 ]
      // 55d: lload 2
      // 55e: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 563: return
      // 564: aload 0
      // 565: aload 18
      // 567: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24092 ]
      // 56a: lload 2
      // 56b: lcmp
      // 56c: iflt 605
      // 56f: ifnonnull 5db
      // 572: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24093 ]
      // 575: lload 2
      // 576: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57b: ifnull 5d3
      // 57e: goto 585
      // 581: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 584: athrow
      // 585: aload 0
      // 586: aload 18
      // 588: ifnonnull 610
      // 58b: goto 592
      // 58e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 591: athrow
      // 592: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24094 ]
      // 595: lload 2
      // 596: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24095 ]
      // 59e: lload 2
      // 59f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a4: aload 0
      // 5a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24096 ]
      // 5a8: lload 2
      // 5a9: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24097 ]
      // 5b1: lload 2
      // 5b2: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24098 ]
      // 5ba: lload 2
      // 5bb: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24099 ]
      // 5c3: lload 2
      // 5c4: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c9: if_acmpeq 60f
      // 5cc: goto 5d3
      // 5cf: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d2: athrow
      // 5d3: aload 0
      // 5d4: goto 5db
      // 5d7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5da: athrow
      // 5db: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2645 ]
      // 5de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24100 ]
      // 5e1: lload 2
      // 5e2: lxor
      // 5e3: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: bipush 1
      // 5e9: lload 14
      // 5eb: bipush 3
      // 5ec: anewarray 289
      // 5ef: dup_x2
      // 5f0: dup_x2
      // 5f1: pop
      // 5f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f5: bipush 2
      // 5f6: swap
      // 5f7: aastore
      // 5f8: dup_x1
      // 5f9: swap
      // 5fa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5fd: bipush 1
      // 5fe: swap
      // 5ff: aastore
      // 600: dup_x1
      // 601: swap
      // 602: bipush 0
      // 603: swap
      // 604: aastore
      // 605: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24101 ]
      // 608: lload 2
      // 609: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60e: return
      // 60f: aload 0
      // 610: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24102 ]
      // 613: lload 2
      // 614: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 619: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24103 ]
      // 61c: lload 2
      // 61d: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 622: aload 0
      // 623: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24104 ]
      // 626: lload 2
      // 627: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24105 ]
      // 62f: lload 2
      // 630: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 635: lload 4
      // 637: bipush 3
      // 638: anewarray 289
      // 63b: dup_x2
      // 63c: dup_x2
      // 63d: pop
      // 63e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 641: bipush 2
      // 642: swap
      // 643: aastore
      // 644: dup_x1
      // 645: swap
      // 646: bipush 1
      // 647: swap
      // 648: aastore
      // 649: dup_x1
      // 64a: swap
      // 64b: bipush 0
      // 64c: swap
      // 64d: aastore
      // 64e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24106 ]
      // 651: lload 2
      // 652: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4S; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: astore 19
      // 659: aload 0
      // 65a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24107 ]
      // 65d: lload 2
      // 65e: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 663: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24108 ]
      // 666: lload 2
      // 667: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66c: aload 19
      // 66e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24109 ]
      // 671: lload 2
      // 672: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 677: d2f
      // 678: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24110 ]
      // 67b: lload 2
      // 67c: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 681: aload 0
      // 682: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24111 ]
      // 685: lload 2
      // 686: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24112 ]
      // 68e: lload 2
      // 68f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 694: aload 19
      // 696: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24113 ]
      // 699: lload 2
      // 69a: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69f: d2f
      // 6a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24114 ]
      // 6a3: lload 2
      // 6a4: invokedynamic R (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: aload 0
      // 6aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24115 ]
      // 6ad: lload 2
      // 6ae: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24116 ]
      // 6b6: lload 2
      // 6b7: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bc: astore 21
      // 6be: aload 21
      // 6c0: aload 18
      // 6c2: ifnonnull 6db
      // 6c5: instanceof net/minecraft/class_3965
      // 6c8: ifeq 76e
      // 6cb: goto 6d2
      // 6ce: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d1: athrow
      // 6d2: aload 21
      // 6d4: goto 6db
      // 6d7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6da: athrow
      // 6db: checkcast net/minecraft/class_3965
      // 6de: astore 20
      // 6e0: aload 18
      // 6e2: ifnonnull 757
      // 6e5: aload 0
      // 6e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24117 ]
      // 6e9: lload 2
      // 6ea: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24118 ]
      // 6f2: lload 2
      // 6f3: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f8: aload 20
      // 6fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24119 ]
      // 6fd: lload 2
      // 6fe: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 703: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24120 ]
      // 706: lload 2
      // 707: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24121 ]
      // 70f: lload 2
      // 710: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 715: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24122 ]
      // 718: lload 2
      // 719: invokedynamic T (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71e: if_acmpne 76e
      // 721: goto 728
      // 724: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 727: athrow
      // 728: aload 20
      // 72a: bipush 1
      // 72b: lload 6
      // 72d: bipush 3
      // 72e: anewarray 289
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
      // 747: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24123 ]
      // 74a: lload 2
      // 74b: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 750: goto 757
      // 753: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 756: athrow
      // 757: aload 0
      // 758: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2646 ]
      // 75b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24124 ]
      // 75e: lload 2
      // 75f: lxor
      // 760: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 765: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24125 ]
      // 768: lload 2
      // 769: invokedynamic q (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76e: return
   }

   private void _/* $VF was: 6*/(class_1657 var1) {
      long var2 = b ^ (long)Constants.cl<"c",24126>();
      long var4 = (var2 ^ (long)Constants.cl<"c",24127>()) & (long)Constants.cl<"c",24128>();
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2647>(), (long)Constants.cl<"c",24129>() ^ var2), (long)Constants.cl<"c",24130>(), var2);
      e<"q">(this, e<"R">(e<"R">(var1, (long)Constants.cl<"c",24131>(), var2), (long)Constants.cl<"c",24132>(), var2), (long)Constants.cl<"c",24133>(), var2);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2648>(), (long)Constants.cl<"c",24134>() ^ var2), (long)Constants.cl<"c",24135>(), var2);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2649>(), (long)Constants.cl<"c",24136>() ^ var2), (long)Constants.cl<"c",24137>(), var2);
      e<"q">(this, e<"T">((long)Constants.cl<"c",24138>(), var2), (long)Constants.cl<"c",24139>(), var2);
      e<"R">(
         e<"L">(e<"L">(this, (long)Constants.cl<"c",24140>(), var2), (long)Constants.cl<"c",24141>(), var2),
         e<"$">(
            e<"R">(
               e<"R">(
                  e<"R">(
                     new StringBuilder(), a<"t">((int)Constants.ci<"c",2650>(), (long)Constants.cl<"c",24142>() ^ var2), (long)Constants.cl<"c",24143>(), var2
                  ),
                  e<"L">(this, (long)Constants.cl<"c",24144>(), var2),
                  (long)Constants.cl<"c",24145>(),
                  var2
               ),
               (long)Constants.cl<"c",24146>(),
               var2
            ),
            (long)Constants.cl<"c",24147>(),
            var2
         ),
         false,
         (long)Constants.cl<"c",24148>(),
         var2
      );
      e<"R">(this, new Object[]{var1, var4}, (long)Constants.cl<"c",24149>(), var2);
   }

   private void _H/* $VF was: 0H*/() {
      long var1 = b ^ (long)Constants.cl<"c",24150>();
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2651>(), (long)Constants.cl<"c",24151>() ^ var1), (long)Constants.cl<"c",24152>(), var1);
      e<"q">(this, a<"t">((int)Constants.ci<"c",2652>(), (long)Constants.cl<"c",24153>() ^ var1), (long)Constants.cl<"c",24154>(), var1);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2653>(), (long)Constants.cl<"c",24155>() ^ var1), (long)Constants.cl<"c",24156>(), var1);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2654>(), (long)Constants.cl<"c",24157>() ^ var1), (long)Constants.cl<"c",24158>(), var1);
      e<"q">(this, e<"T">((long)Constants.cl<"c",24159>(), var1), (long)Constants.cl<"c",24160>(), var1);
   }

   private class_1657 _/* $VF was: 1*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24161 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24162 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24163 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24164 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: aconst_null
      // 02b: astore 9
      // 02d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1918 ]
      // 030: dstore 10
      // 032: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 035: aload 0
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24165 ]
      // 039: lload 2
      // 03a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24166 ]
      // 042: lload 2
      // 043: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24167 ]
      // 04b: lload 2
      // 04c: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24168 ]
      // 054: lload 2
      // 055: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: astore 12
      // 05c: astore 8
      // 05e: aload 12
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24169 ]
      // 063: lload 2
      // 064: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifeq 162
      // 06c: aload 12
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24170 ]
      // 071: lload 2
      // 072: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: checkcast net/minecraft/class_1657
      // 07a: lload 2
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24171 ]
      // 07e: lcmp
      // 07f: ifge 164
      // 082: aload 8
      // 084: ifnonnull 164
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08d: athrow
      // 08e: astore 13
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24172 ]
      // 093: lload 2
      // 094: lcmp
      // 095: iflt 0b7
      // 098: aload 13
      // 09a: aload 0
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24173 ]
      // 09e: lload 2
      // 09f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24174 ]
      // 0a7: lload 2
      // 0a8: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: if_acmpne 0b7
      // 0b0: goto 05e
      // 0b3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: aload 8
      // 0ba: ifnonnull 122
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24175 ]
      // 0c0: lload 2
      // 0c1: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: lload 4
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24176 ]
      // 0cb: lload 2
      // 0cc: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifeq 121
      // 0d4: goto 0db
      // 0d7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: aload 8
      // 0de: ifnonnull 122
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e7: athrow
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24177 ]
      // 0eb: lload 2
      // 0ec: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 13
      // 0f3: lload 6
      // 0f5: bipush 2
      // 0f6: anewarray 289
      // 0f9: dup_x2
      // 0fa: dup_x2
      // 0fb: pop
      // 0fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x1
      // 103: swap
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24178 ]
      // 10a: lload 2
      // 10b: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ifeq 121
      // 113: goto 11a
      // 116: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 119: athrow
      // 11a: goto 05e
      // 11d: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 120: athrow
      // 121: aload 0
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24179 ]
      // 125: lload 2
      // 126: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24180 ]
      // 12e: lload 2
      // 12f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: aload 13
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24181 ]
      // 139: lload 2
      // 13a: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: dstore 14
      // 141: aload 8
      // 143: ifnonnull 159
      // 146: dload 14
      // 148: dload 10
      // 14a: dcmpg
      // 14b: ifge 15d
      // 14e: goto 155
      // 151: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 154: athrow
      // 155: dload 14
      // 157: dstore 10
      // 159: aload 13
      // 15b: astore 9
      // 15d: aload 8
      // 15f: ifnull 05e
      // 162: aload 9
      // 164: areturn
   }

   private double _/* $VF was: 3*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24182 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24183 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24184 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24185 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1919 ]
      // 02d: dstore 9
      // 02f: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 032: aload 0
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24186 ]
      // 036: lload 2
      // 037: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24187 ]
      // 03f: lload 2
      // 040: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24188 ]
      // 048: lload 2
      // 049: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24189 ]
      // 051: lload 2
      // 052: invokedynamic R (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: astore 11
      // 059: astore 8
      // 05b: aload 11
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24190 ]
      // 060: lload 2
      // 061: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ifeq 160
      // 069: aload 11
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24191 ]
      // 06e: lload 2
      // 06f: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: checkcast net/minecraft/class_1657
      // 077: astore 12
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24192 ]
      // 07c: lload 2
      // 07d: lcmp
      // 07e: ifle 0a0
      // 081: aload 12
      // 083: aload 0
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24193 ]
      // 087: lload 2
      // 088: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24194 ]
      // 090: lload 2
      // 091: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: if_acmpne 0a0
      // 099: goto 05b
      // 09c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: aload 8
      // 0a3: ifnonnull 10b
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24195 ]
      // 0a9: lload 2
      // 0aa: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: lload 4
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24196 ]
      // 0b4: lload 2
      // 0b5: invokedynamic R (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ifeq 10a
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: aload 8
      // 0c7: ifnonnull 10b
      // 0ca: goto 0d1
      // 0cd: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d0: athrow
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24197 ]
      // 0d4: lload 2
      // 0d5: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 12
      // 0dc: lload 6
      // 0de: bipush 2
      // 0df: anewarray 289
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 1
      // 0e9: swap
      // 0ea: aastore
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: bipush 0
      // 0ee: swap
      // 0ef: aastore
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24198 ]
      // 0f3: lload 2
      // 0f4: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ifeq 10a
      // 0fc: goto 103
      // 0ff: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 102: athrow
      // 103: goto 05b
      // 106: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 109: athrow
      // 10a: aload 0
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24199 ]
      // 10e: lload 2
      // 10f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24200 ]
      // 117: lload 2
      // 118: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24201 ]
      // 120: lload 2
      // 121: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 12
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24202 ]
      // 12b: lload 2
      // 12c: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24203 ]
      // 134: lload 2
      // 135: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: dstore 13
      // 13c: dload 13
      // 13e: aload 8
      // 140: ifnonnull 159
      // 143: dload 9
      // 145: dcmpg
      // 146: ifge 15b
      // 149: goto 150
      // 14c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14f: athrow
      // 150: dload 13
      // 152: goto 159
      // 155: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 158: athrow
      // 159: dstore 9
      // 15b: aload 8
      // 15d: ifnull 05b
      // 160: dload 9
      // 162: dreturn
   }

   private boolean _/* $VF was: 8*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5G.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24204 ]
      // 16: lload 2
      // 17: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24205 ]
      // 1f: lload 2
      // 20: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24206 ]
      // 28: lload 2
      // 29: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: dstore 5
      // 30: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 33: aload 0
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24207 ]
      // 37: lload 2
      // 38: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24208 ]
      // 40: lload 2
      // 41: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24209 ]
      // 49: lload 2
      // 4a: invokedynamic R (Ljava/lang/Object;JJ)D bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: dstore 7
      // 51: astore 4
      // 53: dload 5
      // 55: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1920 ]
      // 58: aload 4
      // 5a: ifnonnull 88
      // 5d: dcmpg
      // 5e: ifge c8
      // 61: goto 68
      // 64: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 67: athrow
      // 68: dload 5
      // 6a: lload 2
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24210 ]
      // 6e: lcmp
      // 6f: ifgt 95
      // 72: aload 4
      // 74: ifnonnull 95
      // 77: goto 7e
      // 7a: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d: athrow
      // 7e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1921 ]
      // 81: goto 88
      // 84: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87: athrow
      // 88: dcmpl
      // 89: ifle c8
      // 8c: dload 7
      // 8e: goto 95
      // 91: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 94: athrow
      // 95: aload 4
      // 97: ifnonnull b1
      // 9a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1922 ]
      // 9d: dcmpg
      // 9e: ifge c8
      // a1: goto a8
      // a4: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a7: athrow
      // a8: dload 7
      // aa: goto b1
      // ad: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b0: athrow
      // b1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1923 ]
      // b4: dcmpl
      // b5: aload 4
      // b7: ifnonnull c5
      // ba: ifle c8
      // bd: goto c4
      // c0: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c3: athrow
      // c4: bipush 1
      // c5: goto c9
      // c8: bipush 0
      // c9: ireturn
   }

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
      // 0c: getstatic dev/krypton/5G.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24211 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24212 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: aload 0
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24213 ]
      // 23: lload 2
      // 24: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24214 ]
      // 2c: lload 2
      // 2d: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24215 ]
      // 35: lload 2
      // 36: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: astore 7
      // 3d: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 40: bipush 0
      // 41: istore 8
      // 43: astore 6
      // 45: iload 8
      // 47: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2655 ]
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24216 ]
      // 4d: lload 2
      // 4e: lxor
      // 4f: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: if_icmpge ea
      // 57: aload 7
      // 59: iload 8
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24217 ]
      // 5e: lload 2
      // 5f: invokedynamic R (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: astore 9
      // 66: aload 6
      // 68: lload 2
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24218 ]
      // 6c: lcmp
      // 6d: ifge e7
      // 70: ifnonnull e5
      // 73: aload 9
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24219 ]
      // 78: lload 2
      // 79: invokedynamic T (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24220 ]
      // 81: lload 2
      // 82: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: aload 6
      // 89: ifnonnull eb
      // 8c: goto 93
      // 8f: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 92: athrow
      // 93: ifeq e2
      // 96: goto 9d
      // 99: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9c: athrow
      // 9d: aload 9
      // 9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24221 ]
      // a2: lload 2
      // a3: invokedynamic T (JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: lload 4
      // aa: bipush 3
      // ab: anewarray 289
      // ae: dup_x2
      // af: dup_x2
      // b0: pop
      // b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b4: bipush 2
      // b5: swap
      // b6: aastore
      // b7: dup_x1
      // b8: swap
      // b9: bipush 1
      // ba: swap
      // bb: aastore
      // bc: dup_x1
      // bd: swap
      // be: bipush 0
      // bf: swap
      // c0: aastore
      // c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24222 ]
      // c4: lload 2
      // c5: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: aload 6
      // cc: ifnonnull e1
      // cf: goto d6
      // d2: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d5: athrow
      // d6: ifeq e2
      // d9: goto e0
      // dc: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // df: athrow
      // e0: bipush 1
      // e1: ireturn
      // e2: iinc 8 1
      // e5: aload 6
      // e7: ifnull 45
      // ea: bipush 0
      // eb: ireturn
   }

   private boolean _x/* $VF was: 3x*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5G.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24223 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24224 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 22: astore 6
      // 24: aload 0
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24225 ]
      // 28: lload 2
      // 29: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24226 ]
      // 31: lload 2
      // 32: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24227 ]
      // 3a: lload 2
      // 3b: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24228 ]
      // 43: lload 2
      // 44: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: astore 7
      // 4b: aload 7
      // 4d: aload 6
      // 4f: ifnonnull 77
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24229 ]
      // 55: lload 2
      // 56: invokedynamic T (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24230 ]
      // 5e: lload 2
      // 5f: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ifeq b5
      // 67: goto 6e
      // 6a: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d: athrow
      // 6e: aload 7
      // 70: goto 77
      // 73: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 76: athrow
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24231 ]
      // 7a: lload 2
      // 7b: invokedynamic T (JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: lload 4
      // 82: bipush 3
      // 83: anewarray 289
      // 86: dup_x2
      // 87: dup_x2
      // 88: pop
      // 89: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8c: bipush 2
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 1
      // 92: swap
      // 93: aastore
      // 94: dup_x1
      // 95: swap
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24232 ]
      // 9c: lload 2
      // 9d: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: aload 6
      // a4: ifnonnull b2
      // a7: ifeq b5
      // aa: goto b1
      // ad: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b0: athrow
      // b1: bipush 1
      // b2: goto b6
      // b5: bipush 0
      // b6: ireturn
   }

   private boolean _r/* $VF was: 3r*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24233 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24234 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24235 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24236 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: aload 0
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24237 ]
      // 02e: lload 2
      // 02f: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24238 ]
      // 037: lload 2
      // 038: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24239 ]
      // 040: lload 2
      // 041: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: astore 9
      // 048: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 04b: bipush 0
      // 04c: istore 10
      // 04e: astore 8
      // 050: iload 10
      // 052: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2656 ]
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24240 ]
      // 058: lload 2
      // 059: lxor
      // 05a: invokedynamic a (IJ)I bsm=dev/krypton/5G.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: if_icmpge 11e
      // 062: aload 9
      // 064: iload 10
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24241 ]
      // 069: lload 2
      // 06a: invokedynamic R (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: astore 11
      // 071: aload 8
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24242 ]
      // 076: lload 2
      // 077: lcmp
      // 078: ifle 11b
      // 07b: ifnonnull 119
      // 07e: aload 11
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24243 ]
      // 083: lload 2
      // 084: invokedynamic T (JJ)Lnet/minecraft/class_6862; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24244 ]
      // 08c: lload 2
      // 08d: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: aload 8
      // 094: ifnonnull 11f
      // 097: goto 09e
      // 09a: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09d: athrow
      // 09e: ifeq 116
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: aload 11
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24245 ]
      // 0ad: lload 2
      // 0ae: invokedynamic T (JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: lload 6
      // 0b5: bipush 3
      // 0b6: anewarray 289
      // 0b9: dup_x2
      // 0ba: dup_x2
      // 0bb: pop
      // 0bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0bf: bipush 2
      // 0c0: swap
      // 0c1: aastore
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: bipush 1
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x1
      // 0c8: swap
      // 0c9: bipush 0
      // 0ca: swap
      // 0cb: aastore
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24246 ]
      // 0cf: lload 2
      // 0d0: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 8
      // 0d7: ifnonnull 115
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: ifeq 116
      // 0e4: goto 0eb
      // 0e7: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ea: athrow
      // 0eb: lload 4
      // 0ed: iload 10
      // 0ef: bipush 2
      // 0f0: anewarray 289
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f8: bipush 1
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24247 ]
      // 107: lload 2
      // 108: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: bipush 1
      // 10e: goto 115
      // 111: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: ireturn
      // 116: iinc 10 1
      // 119: aload 8
      // 11b: ifnull 050
      // 11e: bipush 0
      // 11f: ireturn
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5G.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: aload 0
      // 13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24248 ]
      // 16: lload 2
      // 17: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24249 ]
      // 1f: lload 2
      // 20: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24250 ]
      // 28: lload 2
      // 29: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: astore 5
      // 30: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 33: bipush 0
      // 34: istore 6
      // 36: astore 4
      // 38: iload 6
      // 3a: aload 5
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24251 ]
      // 3f: lload 2
      // 40: invokedynamic R (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: if_icmpge 78
      // 48: aload 5
      // 4a: iload 6
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24252 ]
      // 4f: lload 2
      // 50: invokedynamic R (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24253 ]
      // 58: lload 2
      // 59: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24254 ]
      // 61: lload 2
      // 62: invokedynamic T (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: if_acmpne 70
      // 6a: bipush 1
      // 6b: ireturn
      // 6c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f: athrow
      // 70: iinc 6 1
      // 73: aload 4
      // 75: ifnull 38
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24255 ]
      // 7b: lload 2
      // 7c: lcmp
      // 7d: ifle 73
      // 80: bipush 0
      // 81: ireturn
   }

   private class_2338 _/* $VF was: 4*/(Object[] var1) {
      int var5 = (Integer)var1[0];
      class_2248 var4 = (class_2248)var1[1];
      long var2 = (Long)var1[2];
      var2 = b ^ var2;
      class_638 var7 = e<"L">(e<"L">(this, (long)Constants.cl<"c",24256>(), var2), (long)Constants.cl<"c",24257>(), var2);
      String[] var10000 = 0U.0();
      class_2338 var8 = e<"R">(
         e<"L">(e<"L">(this, (long)Constants.cl<"c",24258>(), var2), (long)Constants.cl<"c",24259>(), var2), (long)Constants.cl<"c",24260>(), var2
      );
      String[] var6 = var10000;
      class_2338 var9 = null;
      double var10 = (double)Constants.cd<"c",1924>();
      int var12 = -var5;

      label91:
      while (true) {
         int var21 = var12;

         label88:
         while (var21 <= var5) {
            int var22 = -var5;

            label85:
            while (true) {
               int var13 = var22;

               while (true) {
                  if (var13 > var5) {
                     break label85;
                  }

                  var21 = var5;
                  if (var6 != null) {
                     continue label88;
                  }

                  var22 = -var5;
                  if (var2 > (long)Constants.cl<"c",24261>()) {
                     break;
                  }

                  int var14 = var22;

                  while (var14 <= var5) {
                     class_2338 var23 = e<"R">(var8, var12, var13, var14, (long)Constants.cl<"c",24262>(), var2);
                     if (var6 != null) {
                        return var23;
                     }

                     class_2338 var15 = var23;

                     label77: {
                        label76: {
                           label99: {
                              try {
                                 if (var6 != null) {
                                    break label76;
                                 }

                                 if (e<"R">(e<"R">(var7, var15, (long)Constants.cl<"c",24263>(), var2), (long)Constants.cl<"c",24264>(), var2) != var4) {
                                    break label99;
                                 }
                              } catch (2Q var19) {
                                 throw a(var19);
                              }

                              double var16 = e<"R">(var8, var15, (long)Constants.cl<"c",24265>(), var2);

                              try {
                                 var10000 = var6;
                                 if ((long)Constants.cl<"c",24266>() <= var2) {
                                    break label77;
                                 }

                                 if (var6 != null) {
                                    break label76;
                                 }

                                 if (!(var16 < var10)) {
                                    break label99;
                                 }
                              } catch (2Q var18) {
                                 throw a(var18);
                              }

                              var10 = var16;
                              var9 = var15;
                           }

                           var14++;
                        }

                        var10000 = var6;
                     }

                     if (var10000 != null) {
                        break;
                     }
                  }

                  var13++;
                  if (var6 != null) {
                     break label85;
                  }
               }
            }

            if (var2 < (long)Constants.cl<"c",24267>()) {
               var12++;
               if (var6 == null) {
                  continue label91;
               }
            }
            break;
         }

         return var9;
      }
   }

   private void _G/* $VF was: 6G*/(Object[] var1) {
      long var2 = (Long)var1[1];
      class_1657 var4 = (class_1657)var1[0];
      var2 = b ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",24268>()) & (long)Constants.cl<"c",24269>();
      long var7 = (var2 ^ (long)Constants.cl<"c",24270>()) & (long)Constants.cl<"c",24271>();
      long var9 = (var2 ^ (long)Constants.cl<"c",24272>()) & (long)Constants.cl<"c",24273>();
      long var11 = (var2 ^ (long)Constants.cl<"c",24274>()) & (long)Constants.cl<"c",24275>();
      long var13 = (var2 ^ (long)Constants.cl<"c",24276>()) & (long)Constants.cl<"c",24277>();
      long var15 = (var2 ^ (long)Constants.cl<"c",24278>()) & (long)Constants.cl<"c",24279>();
      long var17 = (var2 ^ (long)Constants.cl<"c",24280>()) & (long)Constants.cl<"c",24281>();
      long var19 = (var2 ^ (long)Constants.cl<"c",24282>()) & (long)Constants.cl<"c",24283>();
      String var21 = e<"R">(e<"L">(this, (long)Constants.cl<"c",24284>(), var2), new Object[]{var17}, (long)Constants.cl<"c",24285>(), var2);

      try {
         if (e<"R">(var21, (long)Constants.cl<"c",24286>(), var2)) {
            return;
         }
      } catch (2Q var27) {
         throw a(var27);
      }

      class_2338 var22 = e<"R">(var4, (long)Constants.cl<"c",24287>(), var2);
      4Q var23 = new 4Q(var21);
      e<"R">(var23, new Object[]{a<"t">((int)Constants.ci<"c",2657>(), (long)Constants.cl<"c",24288>() ^ var2), var7}, (long)Constants.cl<"c",24289>(), var2);
      double var24 = e<"R">(
         e<"R">(e<"L">(e<"L">(this, (long)Constants.cl<"c",24290>(), var2), (long)Constants.cl<"c",24291>(), var2), (long)Constants.cl<"c",24292>(), var2),
         e<"R">(var4, (long)Constants.cl<"c",24293>(), var2),
         (long)Constants.cl<"c",24294>(),
         var2
      );
      7f var26 = new 7f();
      e<"R">(var26, new Object[]{var13, a<"t">((int)Constants.ci<"c",2658>(), (long)Constants.cl<"c",24295>() ^ var2)}, (long)Constants.cl<"c",24296>(), var2);
      e<"R">(var26, new Object[]{var19, e<"T">((long)Constants.cl<"c",24297>(), var2)}, (long)Constants.cl<"c",24298>(), var2);
      e<"R">(var26, new Object[]{a<"t">((int)Constants.ci<"c",2659>(), (long)Constants.cl<"c",24299>() ^ var2), var15}, (long)Constants.cl<"c",24300>(), var2);
      String var10001 = a<"t">((int)Constants.ci<"c",2660>(), (long)Constants.cl<"c",24301>() ^ var2);
      String var10002 = e<"R">(e<"R">(var4, (long)Constants.cl<"c",24302>(), var2), (long)Constants.cl<"c",24303>(), var2);
      Object[] var10006 = new Object[]{null, null, null, var9};
      var10006[2] = true;
      var10006[1] = var10002;
      var10006[0] = var10001;
      e<"R">(var26, var10006, (long)Constants.cl<"c",24304>(), var2);
      var10001 = a<"t">((int)Constants.ci<"c",2661>(), (long)Constants.cl<"c",24305>() ^ var2);
      var10002 = e<"$">(
         a<"t">((int)Constants.ci<"c",2662>(), (long)Constants.cl<"c",24306>() ^ var2),
         new Object[]{e<"$">(var24, (long)Constants.cl<"c",24307>(), var2)},
         (long)Constants.cl<"c",24308>(),
         var2
      );
      var10006 = new Object[]{null, null, null, var9};
      var10006[2] = true;
      var10006[1] = var10002;
      var10006[0] = var10001;
      e<"R">(var26, var10006, (long)Constants.cl<"c",24309>(), var2);
      var10001 = a<"t">((int)Constants.ci<"c",2663>(), (long)Constants.cl<"c",24310>() ^ var2);
      var10002 = e<"R">(
         e<"R">(
            e<"R">(
               e<"R">(
                  e<"R">(
                     e<"R">(new StringBuilder(), e<"R">(var22, (long)Constants.cl<"c",24311>(), var2), (long)Constants.cl<"c",24312>(), var2),
                     (String)Constants.cs<"c",13901>(),
                     (long)Constants.cl<"c",24313>(),
                     var2
                  ),
                  e<"R">(var22, (long)Constants.cl<"c",24314>(), var2),
                  (long)Constants.cl<"c",24315>(),
                  var2
               ),
               (String)Constants.cs<"c",13902>(),
               (long)Constants.cl<"c",24316>(),
               var2
            ),
            e<"R">(var22, (long)Constants.cl<"c",24317>(), var2),
            (long)Constants.cl<"c",24318>(),
            var2
         ),
         (long)Constants.cl<"c",24319>(),
         var2
      );
      var10006 = new Object[]{null, null, null, var9};
      var10006[2] = false;
      var10006[1] = var10002;
      var10006[0] = var10001;
      e<"R">(var26, var10006, (long)Constants.cl<"c",24320>(), var2);
      var10001 = a<"t">((int)Constants.ci<"c",2664>(), (long)Constants.cl<"c",24321>() ^ var2);
      var10002 = a<"t">((int)Constants.ci<"c",2665>(), (long)Constants.cl<"c",24322>() ^ var2);
      var10006 = new Object[]{null, null, null, var9};
      var10006[2] = false;
      var10006[1] = var10002;
      var10006[0] = var10001;
      e<"R">(var26, var10006, (long)Constants.cl<"c",24323>(), var2);
      e<"R">(var23, new Object[]{var11, var26}, (long)Constants.cl<"c",24324>(), var2);
      e<"$">(5G::5, (long)Constants.cl<"c",24325>(), var2);
   }

   private void _V/* $VF was: 0V*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5G.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24326 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24327 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24328 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24329 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24330 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24331 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24332 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24333 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24334 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24335 ]
      // 047: land
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24336 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24337 ]
      // 052: land
      // 053: lstore 14
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24338 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24339 ]
      // 05d: land
      // 05e: lstore 16
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24340 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24341 ]
      // 068: land
      // 069: lstore 18
      // 06b: pop2
      // 06c: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 06f: astore 20
      // 071: aload 0
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24342 ]
      // 075: lload 2
      // 076: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: lload 16
      // 07d: bipush 1
      // 07e: anewarray 289
      // 081: dup_x2
      // 082: dup_x2
      // 083: pop
      // 084: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 087: bipush 0
      // 088: swap
      // 089: aastore
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24343 ]
      // 08d: lload 2
      // 08e: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: astore 21
      // 095: aload 21
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24344 ]
      // 09a: lload 2
      // 09b: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ifeq 0a8
      // 0a3: return
      // 0a4: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: new dev/krypton/4Q
      // 0ab: dup
      // 0ac: aload 21
      // 0ae: invokespecial dev/krypton/4Q.<init> (Ljava/lang/String;)V
      // 0b1: astore 22
      // 0b3: aload 22
      // 0b5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2666 ]
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24345 ]
      // 0bb: lload 2
      // 0bc: lxor
      // 0bd: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: lload 6
      // 0c4: bipush 2
      // 0c5: anewarray 289
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ce: bipush 1
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 0
      // 0d4: swap
      // 0d5: aastore
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24346 ]
      // 0d9: lload 2
      // 0da: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: new dev/krypton/7f
      // 0e2: dup
      // 0e3: invokespecial dev/krypton/7f.<init> ()V
      // 0e6: astore 23
      // 0e8: aload 23
      // 0ea: lload 12
      // 0ec: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2667 ]
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24347 ]
      // 0f2: lload 2
      // 0f3: lxor
      // 0f4: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: bipush 2
      // 0fa: anewarray 289
      // 0fd: dup_x1
      // 0fe: swap
      // 0ff: bipush 1
      // 100: swap
      // 101: aastore
      // 102: dup_x2
      // 103: dup_x2
      // 104: pop
      // 105: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 108: bipush 0
      // 109: swap
      // 10a: aastore
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24348 ]
      // 10e: lload 2
      // 10f: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: pop
      // 115: aload 23
      // 117: lload 18
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24349 ]
      // 11c: lload 2
      // 11d: invokedynamic T (JJ)Ldev/krypton/2l; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: bipush 2
      // 123: anewarray 289
      // 126: dup_x1
      // 127: swap
      // 128: bipush 1
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 131: bipush 0
      // 132: swap
      // 133: aastore
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24350 ]
      // 137: lload 2
      // 138: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: lload 2
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24351 ]
      // 141: lcmp
      // 142: ifge 233
      // 145: pop
      // 146: aload 23
      // 148: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2668 ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24352 ]
      // 14e: lload 2
      // 14f: lxor
      // 150: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: lload 14
      // 157: bipush 2
      // 158: anewarray 289
      // 15b: dup_x2
      // 15c: dup_x2
      // 15d: pop
      // 15e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 161: bipush 1
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: bipush 0
      // 167: swap
      // 168: aastore
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24353 ]
      // 16c: lload 2
      // 16d: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: pop
      // 173: aload 23
      // 175: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2669 ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24354 ]
      // 17b: lload 2
      // 17c: lxor
      // 17d: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 0
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24355 ]
      // 186: lload 2
      // 187: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: aload 20
      // 18e: ifnonnull 270
      // 191: bipush 1
      // 192: lload 8
      // 194: bipush 4
      // 195: anewarray 289
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 3
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1a6: bipush 2
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: bipush 1
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x1
      // 1af: swap
      // 1b0: bipush 0
      // 1b1: swap
      // 1b2: aastore
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24356 ]
      // 1b6: lload 2
      // 1b7: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: pop
      // 1bd: aload 23
      // 1bf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2670 ]
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24357 ]
      // 1c5: lload 2
      // 1c6: lxor
      // 1c7: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: new java/lang/StringBuilder
      // 1cf: dup
      // 1d0: invokespecial java/lang/StringBuilder.<init> ()V
      // 1d3: aload 0
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24358 ]
      // 1d7: lload 2
      // 1d8: invokedynamic L (Ljava/lang/Object;JJ)I bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24359 ]
      // 1e0: lload 2
      // 1e1: invokedynamic R (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2671 ]
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24360 ]
      // 1ec: lload 2
      // 1ed: lxor
      // 1ee: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24361 ]
      // 1f6: lload 2
      // 1f7: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24362 ]
      // 1ff: lload 2
      // 200: invokedynamic R (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: bipush 1
      // 206: lload 8
      // 208: bipush 4
      // 209: anewarray 289
      // 20c: dup_x2
      // 20d: dup_x2
      // 20e: pop
      // 20f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 212: bipush 3
      // 213: swap
      // 214: aastore
      // 215: dup_x1
      // 216: swap
      // 217: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21a: bipush 2
      // 21b: swap
      // 21c: aastore
      // 21d: dup_x1
      // 21e: swap
      // 21f: bipush 1
      // 220: swap
      // 221: aastore
      // 222: dup_x1
      // 223: swap
      // 224: bipush 0
      // 225: swap
      // 226: aastore
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24363 ]
      // 22a: lload 2
      // 22b: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: pop
      // 231: aload 23
      // 233: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2672 ]
      // 236: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24364 ]
      // 239: lload 2
      // 23a: lxor
      // 23b: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: aload 0
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24365 ]
      // 244: lload 2
      // 245: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24366 ]
      // 24d: lload 2
      // 24e: lcmp
      // 24f: ifle 276
      // 252: ifeq 273
      // 255: goto 25c
      // 258: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25b: athrow
      // 25c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2673 ]
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24367 ]
      // 262: lload 2
      // 263: lxor
      // 264: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: goto 270
      // 26c: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26f: athrow
      // 270: goto 280
      // 273: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2674 ]
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24368 ]
      // 279: lload 2
      // 27a: lxor
      // 27b: invokedynamic t (IJ)Ljava/lang/String; bsm=dev/krypton/5G.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: bipush 0
      // 281: lload 8
      // 283: bipush 4
      // 284: anewarray 289
      // 287: dup_x2
      // 288: dup_x2
      // 289: pop
      // 28a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28d: bipush 3
      // 28e: swap
      // 28f: aastore
      // 290: dup_x1
      // 291: swap
      // 292: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 295: bipush 2
      // 296: swap
      // 297: aastore
      // 298: dup_x1
      // 299: swap
      // 29a: bipush 1
      // 29b: swap
      // 29c: aastore
      // 29d: dup_x1
      // 29e: swap
      // 29f: bipush 0
      // 2a0: swap
      // 2a1: aastore
      // 2a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24369 ]
      // 2a5: lload 2
      // 2a6: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7f; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: pop
      // 2ac: aload 22
      // 2ae: lload 10
      // 2b0: aload 23
      // 2b2: bipush 2
      // 2b3: anewarray 289
      // 2b6: dup_x1
      // 2b7: swap
      // 2b8: bipush 1
      // 2b9: swap
      // 2ba: aastore
      // 2bb: dup_x2
      // 2bc: dup_x2
      // 2bd: pop
      // 2be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c1: bipush 0
      // 2c2: swap
      // 2c3: aastore
      // 2c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24370 ]
      // 2c7: lload 2
      // 2c8: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: aload 22
      // 2cf: lload 4
      // 2d1: invokedynamic run (Ldev/krypton/4Q;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/5G.5 (Ldev/krypton/4Q;J)V, ()V ]
      // 2d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24371 ]
      // 2d9: lload 2
      // 2da: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: pop
      // 2e0: return
   }

   private void _g/* $VF was: 5g*/(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: getstatic dev/krypton/5G.b J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24372 ]
      // 025: lxor
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24373 ]
      // 029: land
      // 02a: lstore 6
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24374 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24375 ]
      // 034: land
      // 035: lstore 8
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24376 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24377 ]
      // 03f: land
      // 040: lstore 10
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24378 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24379 ]
      // 04a: land
      // 04b: lstore 12
      // 04d: dup2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24380 ]
      // 051: lxor
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24381 ]
      // 055: land
      // 056: lstore 14
      // 058: pop2
      // 059: bipush 0
      // 05a: lload 8
      // 05c: bipush 2
      // 05d: anewarray 289
      // 060: dup_x2
      // 061: dup_x2
      // 062: pop
      // 063: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 066: bipush 1
      // 067: swap
      // 068: aastore
      // 069: dup_x1
      // 06a: swap
      // 06b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 06e: bipush 0
      // 06f: swap
      // 070: aastore
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24382 ]
      // 074: lload 4
      // 076: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 07e: lload 10
      // 080: bipush 0
      // 081: bipush 1
      // 082: bipush 3
      // 083: anewarray 289
      // 086: dup_x1
      // 087: swap
      // 088: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08b: bipush 2
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x1
      // 08f: swap
      // 090: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 093: bipush 1
      // 094: swap
      // 095: aastore
      // 096: dup_x2
      // 097: dup_x2
      // 098: pop
      // 099: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09c: bipush 0
      // 09d: swap
      // 09e: aastore
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24383 ]
      // 0a2: lload 4
      // 0a4: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: astore 16
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24384 ]
      // 0ae: lload 4
      // 0b0: invokedynamic T (JJ)Ldev/krypton/2E; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24385 ]
      // 0b8: lload 4
      // 0ba: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/2W; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc_w dev/krypton/6Q
      // 0c2: lload 12
      // 0c4: bipush 2
      // 0c5: anewarray 289
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ce: bipush 1
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 0
      // 0d4: swap
      // 0d5: aastore
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24386 ]
      // 0d9: lload 4
      // 0db: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: checkcast dev/krypton/6Q
      // 0e3: astore 17
      // 0e5: aload 16
      // 0e7: ifnonnull 1a7
      // 0ea: aload 17
      // 0ec: ifnull 152
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f5: athrow
      // 0f6: aload 17
      // 0f8: lload 6
      // 0fa: bipush 1
      // 0fb: anewarray 289
      // 0fe: dup_x2
      // 0ff: dup_x2
      // 100: pop
      // 101: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 104: bipush 0
      // 105: swap
      // 106: aastore
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24387 ]
      // 10a: lload 4
      // 10c: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 16
      // 113: ifnonnull 1a8
      // 116: goto 11d
      // 119: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11c: athrow
      // 11d: ifeq 152
      // 120: goto 127
      // 123: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 126: athrow
      // 127: aload 17
      // 129: lload 14
      // 12b: bipush 0
      // 12c: bipush 2
      // 12d: anewarray 289
      // 130: dup_x1
      // 131: swap
      // 132: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 135: bipush 1
      // 136: swap
      // 137: aastore
      // 138: dup_x2
      // 139: dup_x2
      // 13a: pop
      // 13b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13e: bipush 0
      // 13f: swap
      // 140: aastore
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24388 ]
      // 144: lload 4
      // 146: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: goto 152
      // 14e: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 151: athrow
      // 152: aload 0
      // 153: aload 16
      // 155: lload 4
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24389 ]
      // 15a: lcmp
      // 15b: ifge 1c4
      // 15e: ifnonnull 1ac
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24390 ]
      // 164: lload 4
      // 166: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24391 ]
      // 16e: lload 4
      // 170: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24392 ]
      // 178: lload 4
      // 17a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: new net/minecraft/class_2661
      // 182: dup
      // 183: aload 1
      // 184: bipush 0
      // 185: aaload
      // 186: checkcast java/lang/String
      // 189: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24393 ]
      // 18c: lload 4
      // 18e: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: invokespecial net/minecraft/class_2661.<init> (Lnet/minecraft/class_2561;)V
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24394 ]
      // 199: lload 4
      // 19b: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: goto 1a7
      // 1a3: invokestatic dev/krypton/5G.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a6: athrow
      // 1a7: iload 2
      // 1a8: ifeq 1ce
      // 1ab: aload 0
      // 1ac: lload 14
      // 1ae: bipush 0
      // 1af: bipush 2
      // 1b0: anewarray 289
      // 1b3: dup_x1
      // 1b4: swap
      // 1b5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b8: bipush 1
      // 1b9: swap
      // 1ba: aastore
      // 1bb: dup_x2
      // 1bc: dup_x2
      // 1bd: pop
      // 1be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c1: bipush 0
      // 1c2: swap
      // 1c3: aastore
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 24395 ]
      // 1c7: lload 4
      // 1c9: invokedynamic R (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5G.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: return
   }

   private void _a/* $VF was: 0a*/(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = ((long)var3 << 48 | (long)var2 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ b;
      e<"q">(this, c<"a">((int)Constants.ci<"c",2675>(), (long)Constants.cl<"c",24396>() ^ var5), (long)Constants.cl<"c",24397>(), var5);
      e<"q">(this, c<"a">((int)Constants.ci<"c",2676>(), (long)Constants.cl<"c",24398>() ^ var5), (long)Constants.cl<"c",24399>(), var5);
      e<"q">(this, c<"a">((int)Constants.ci<"c",2677>(), (long)Constants.cl<"c",24400>() ^ var5), (long)Constants.cl<"c",24401>(), var5);
      e<"q">(this, c<"a">((int)Constants.ci<"c",2678>(), (long)Constants.cl<"c",24402>() ^ var5), (long)Constants.cl<"c",24403>(), var5);
      e<"q">(this, e<"T">((long)Constants.cl<"c",24404>(), var5), (long)Constants.cl<"c",24405>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2679>(), (long)Constants.cl<"c",24406>() ^ var5), (long)Constants.cl<"c",24407>(), var5);
      e<"q">(this, null, (long)Constants.cl<"c",24408>(), var5);
      e<"q">(this, null, (long)Constants.cl<"c",24409>(), var5);
      e<"q">(this, null, (long)Constants.cl<"c",24410>(), var5);
      e<"q">(this, c<"a">((int)Constants.ci<"c",2680>(), (long)Constants.cl<"c",24411>() ^ var5), (long)Constants.cl<"c",24412>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2681>(), (long)Constants.cl<"c",24413>() ^ var5), (long)Constants.cl<"c",24414>(), var5);
      e<"q">(this, c<"a">((int)Constants.ci<"c",2682>(), (long)Constants.cl<"c",24415>() ^ var5), (long)Constants.cl<"c",24416>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2683>(), (long)Constants.cl<"c",24417>() ^ var5), (long)Constants.cl<"c",24418>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2684>(), (long)Constants.cl<"c",24419>() ^ var5), (long)Constants.cl<"c",24420>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2685>(), (long)Constants.cl<"c",24421>() ^ var5), (long)Constants.cl<"c",24422>(), var5);
      e<"q">(this, c<"a">((int)Constants.ci<"c",2686>(), (long)Constants.cl<"c",24423>() ^ var5), (long)Constants.cl<"c",24424>(), var5);
      e<"q">(this, (double)Constants.cd<"c",1925>(), (long)Constants.cl<"c",24425>(), var5);
      e<"q">(this, (double)Constants.cd<"c",1926>(), (long)Constants.cl<"c",24426>(), var5);
      e<"q">(this, (double)Constants.cd<"c",1927>(), (long)Constants.cl<"c",24427>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2687>(), (long)Constants.cl<"c",24428>() ^ var5), (long)Constants.cl<"c",24429>(), var5);
      e<"q">(this, c<"a">((int)Constants.ci<"c",2688>(), (long)Constants.cl<"c",24430>() ^ var5), (long)Constants.cl<"c",24431>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2689>(), (long)Constants.cl<"c",24432>() ^ var5), (long)Constants.cl<"c",24433>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2690>(), (long)Constants.cl<"c",24434>() ^ var5), (long)Constants.cl<"c",24435>(), var5);
      e<"q">(this, (boolean)c<"a">((int)Constants.ci<"c",2691>(), (long)Constants.cl<"c",24436>() ^ var5), (long)Constants.cl<"c",24437>(), var5);
   }

   private static void _/* $VF was: 5*/(4Q var0, long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",24438>()) & (long)Constants.cl<"c",24439>();

      try {
         e<"R">(var0, new Object[]{var3}, (long)Constants.cl<"c",24440>(), var1);
      } catch (IOException var6) {
      }
   }

   static {
      a.b804821ee8d998c32.a.init(5G.class, 80);
      b();
      long var11 = b ^ 90710110242131L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[50];
      int var18 = 0;
      String var17 = "\u0005\u0083\u0088U \u0087úAÂ¿ì©ª¿hQX¿\u000ep·\u0099ä\u009a£¡Ê\u000b®\b(Ý.r/\u0016ÜÜ\u0090ë(>{7\u009aÙSÈfKØT\u0098Ü\"y\u001fO¨k&Á\u009b\u0097Ì=&sä\u0099´Ù1>tî»EEÐc\u009e#üö¦w\u0086´\"*\u000b\u0098\u0091×ì¨Y£l6±v-A\u0010±µÉ\u008b1=PIf±Ó=ì\\6Î\u0018½a\u001c\u0081\u00976P)¼\\\u001a_2\u0017þä\u0082¹6Ðìl ¼\u0010>,iÉ/·ìe|Ew@\u009aYÉ\u0007X\u0014Ú¢\u0015ÿ\r\u0082X\u001efâ\u0003\u0094uMÏö\u0016B3«£\u0090î\u0010\u0003\u0097n\u001a\u0005¯Ëz\u009c\u000f!È< Üàd(f\u0005[Ç7,\u0001É\\(Î0l\u0018ºJ\u0083H!ü#\u008cj\u0019\u001a©\u0096)\u008d°ÀQ´\u0098Ë\u000b&)\u0082Â`«cµ\u0007 c;ÝÁ:BG\u0098o»öS\u0011koÏø²Q\u0019\u001cÑ\u000fn\u0002\u009eoç¬ZÓøPgæú\u0099ÒtöZÑ\u0081u\u0006^ã6Ûg\u000e³Ä±qP²í\u0095Ñ¯ríl¿ï\u0003^\u008eD\u0080t`\u000fÐ\u008f÷\u0088º]ñL(\u0090SÆÑÂ\u0003¾m\u0017Ñô\"N 2»\u007f1È\u008dñu\u001bnº\u001cc± \u009d@Póæ³ÔÞÍ\u001dæU}{\n¤@\u0089ü\u000f\u001d\u0017\u0001JÊXñ\u008bí\u000e\u0092çH\u0090ÓrÛ2ÓõWÑÃ\u0080}h\u008eÎ{\u0019;¶×\u0004óè=<ÁÒ\u001c \u001eùüáh\u0094X\u0010svm´\u0017\u0093z³ÇÏ\t×®\u009cþ\u0083\u0097ÌÚÒ°îÊõ\u0000G\u0098°r\u0082æOÇÕ6\u0091\u0005$\rvÝå.iæ\u0095p\u0099\u0094Q\u0096\u0087]\u0099\u000f\u008d%ûú^x¬}\u0018d\u0094FF¦PÁ>{;ËJVêðg8@¥\u009dl|ûDj\u0080,G(\u0014\u0002\u0096q\u0096z\u001d_8\u000eB\tr¤\u009drp\u000b=z\u0083\u0018ÁP¡öÌ²+\u0086\u0005\u009fs\\uÙÐ\u001f@¨äîÕ±\u0084!\u0015~Èäý=o\u0080Ñ¦Þt\u009fª\u008dS,à$x\u00ad\u009eZÍ\\Ü'§¿5Â\u009dA©ã«Ú\u009c!\u008dá=ª\u0002 rø¾\u0094\u00ad\u0094sö»\u0081jíÏ\u000fVn\u001dè+\u0012\u0012\u00907N\u0085£nô®\u009a\u009e\tà\u009f\u001brÍûì6í\u009e#Øûx\u0013E\u008f{\bÈ\u009a\u0088£[r£\u0093\u0098Ë³\u0019\u009e¶\u009aN;tÅ\u0082Ôô\u0093\u009a~Í\u0089\u009aÐ\bËårxÒ\u0088\u008bc\u00adõ\u00ad\u0014ýêP¾2ÓÑ\u0093¯UÔ.`u\u0095S\u0097Â\u001dÈ\u009cäkWªA\u0017R3AóÙ\u009fw\u0095ÿ\u0012¹]+`Ö%±\u0080·ë~f\u001eÔ\u009d2]ÀêìSßGO}¥1é\\zÊIÉðdæ§\u0094!çºk\"Êÿ²p\u0090Ì×\u008eôÁ\u0091<öüÝ/\u009dKÅ\fÔ\fÝ\u008f<½\u00adªÜo(A:l5\u0098\u001d-0àè\u0090\u0098]S^ÅEÓÚx\u0083S³Ç\u0010\u00831¬\u0092É>\rÕþîMÄ#\u0019b\u0086\u0015\u0084E\n°L\u0094Qì\u0015v|\u0096\u0016¸\u0080|f\u0092\u001aºz7\"\u0084Âsf\u0013í\u0007\u0010'ÃÜÔå£\u008a½¤ÈèB`2\u008f\u0018k\u0017_%B\u0015À\u00831\u0083\u0084ð\u0002\u0001m¨ÍÔ@þzÑ3G5\u00078 J¦F\u0085Iæî\u007f\u0094\u0094°\"\u0005\u000eOCSG\u0088*gGF¶ögÔÜ«\u0018\u0085i\fZ\u009b P}$ø\u008cgUtäûòZýD÷<\u008dzë\u001b¤Rü\nì8Eei`å\u0085Ê\u0013àË'W\rvà\u0017N6\u009fZ p\bÓµ\u0089\u001c\u0014»\u0007\b5;ËH9l\u0010B8u\u008c\u009fR\u0084¾Ñ\u0083\u0089\u000fL}©äÛk\u0095ÉÚ¾8þ\u001e¨ìaH\u0010\rëª\u0085ï\\U[\u009f¢\u0013$Ò¯ëæ¦\u0003ÝÅ ¦\u009f±\u008eVMç\u008cÝ_T@,\u0094C,[·\u0018´L\u008a£J±\u0015\u0089\u009c§\u0081dÜü\u009b/\u009cøs\"øK¢\u0010\u0006h~ÈÃh\u0017Il¹X\u009d7\u0015ÁùX=-\u008d\u0088-Ø\u001a¼ÔX\u0000\u0012\u0012.O\u0001\u0010¿\u000fS\u0013f9ãGv\u0098\u008c)!`\u009f¹\u0090qÈ[eµ\u0083©\u0019\u001f\u0005¨°Î>ß\u0000ðéÄ!\u009a\u0082\u009eÓnTTá\b«ï&\u001ddYu°âý\u0015KNëì@\u009f\u000f:ìÂ\u0005nbâÎo\u0018\u008d\u0001º¼Ð\u0084C-õ\u0099ø\u000fâ\u0085,^©Íò[×TìgY\u009e\u007f´üÑ\u008bÏó\u001fIjOÚ\u000bÙ\u000e?M6ºµOôm¯ëmñA\u0087\u0013~ôaä\u0019¸£[MÁ×\u000fxóÃ%ðR\u0007óÉ\u00177?qñc^\u0004ß\"8b@%!i=Ò¯b\u008dØ´r\u0081²$Ú\u0015mûæ\u008dÏ\u0098ò\u001e\n ¢\u008aJÏ¥\u008b_³GX\u0010qâ´ñmÖf\u0083U\u0006~\bªH\u008e!\u001d\u0018\u0089»\u00adâ¸uV>¿\u001d¶í³÷cÔ®\u0004\nô\u0012hÏUH\u0088í¢xpz\u0085%zåTV «Å\u000e\"¸ü\u0086\u0086iH|í\u001e\u009c2/\u0099\b>¨ÎUÝ\u001cÕ\u0086\u0087c2Y\u0081r\u0093½XëÿXÆ\u001fÖË¯Ge°è¿ú}I\u009eQ\u0096~\u0083,»m\u0088\u0094-w3q\n.\u0093nf\u001fE £\u0093Î½\\¤\u008fç \f+©\u0005NÃÄgûÇè©Om\u008b\u008f]o<^\u000f\u0083I¦Q¸#!qm±}6¿j2\u0014õ\u009cÔM4«rê>\u001eãÉ\u0014\u000eÿÄZ$<©¼!\u0016Û?ÓÖÕ\u0088\u0086\u008b\u0011hKGúóTÕ[Å}Ón\u009fk\u001föÏte\u008búäh·\u0099ðJêi¶äÉ\u009fØØàjþ(/ç\u0091uj)X\tÙ \u0084âÈ\u009czõ?y4bECáô\b?ºx*\u0007ñ£B\u0085\u001d~EêÞtävkñIÆðÎ\u001e3*ô=¤\u0014ÅrTTÍ\u008a2\u008a\u0000§¨aC\u0084\u0012+\u0007Jß´\u009fµ¤Çz\u001e\u001f\u009cÖHF*D¤ô`sÊ\u008fz a\u009d\u0096ä8X\t<9\u001b)ÓlÍ¹\u0082\u001bÕjµ\b{\u0096õ¨Ü´Ü\u001d\u0012¿sxuÍèHKêT\u00801\u0000}O¼{I*²ÿ·y\u0094AZ\u0006<t\u009dG\u0084\b÷·È±Ô\u001d«\\)\u008aè¢Up\u0084ièß\u0093OwëÄöÓB\u0005\u0083'ÆÌòÆêSk\u0010\u008bÏ*°µ\u0084z¥$æðv\u0002¢Ëa~F\u0082ÒÍeëÅV%ÿ\u0091©31ì´ü\u008aøû\u001cä:Ó£\u008fkTp\f;.tqèa «þ@ÄÅ\u0002\u0014AÀ\u0098\u0015Zra²R\u0004\u0091ÃË\u0097hL(ÍÍ\u001dÆk\u0005\u0001Ó\u0010ºoÄ)º\u0016RæàëÛ\u008d\u0088Ñ\u009e{\u0010×\f\u00956\u008d\u001d\u0092åXõK]ÂÜî×pª4Ê*ÌáÏ»·\u009a<\u0084*B(F\u001e¶Xu6$\u001aK8Ï¨Õrç(Q\n\u0012c\rö\u0007\"\u00ad0âø(\u0001v[p\u009dq{~¼élûº\u0005\u00ad®\u0080b«ö@ø¢\u0084\u009a±ôCîÕè¥\u0011HöUèM¥\b\fË$¶\u0098ûn£\u009eÝ1oÈW 5ò=\u0093\b\u0090Ê0Ç\u009f\u0098s\u001bhÉG\u0011EÜí2:\u0080Þ\u0085\u001d\u0017¸nl\u0098{E\u008cz\u0083\u0089Ò·±ë(IG\u0091w\u008a@\u0082¾u\u0090\u0006Xúå\\S|Hq\u0092¥\u008eÜÊ\u0092¾\f\u0015\u0097²ß'9®Ãm\u000bù°å\u000646(¹{[Íõ\u008aÌ\u0085\u00adFr®Ë?Ü¸,\u0011Q±:-\"|\u009dÃÒ/\u001eþ\u0004(Xnö°h\n\"ÂQñ@m\u0081ÿe¹\u008bÑ\u0086\u0080¯\u00880ÉÄÖ¡\u001eÎ&\nªô =tÅýª\u009cW\u0006\u0094\u0017¬ÊDW?C\u0004§À9¨`ë\u001c\u009c\u008b\u0003B\u0080\u009a\u00977\\\u008b\u0091Ø{ç-É\u0015°Hù¢ÁÂPÝõÐ{wÀv0\u0085£Jö\u0081®5T\u009dR¨\u0003¯ç\u0006{µ\u0007µï\u0084\u0089\u0091\u000fmø\u00936#\u00147'éÔQw\u0080x2Â{U{eÃÍ\u0013\u0090(&Þ\u0097c´íDÇ@Ø&0(¿õâÀt\u00adk¾&úún\u0098!\u0003ç\u009a§×\u0010^\u0096\u0089¤#ÞÔPº0µaN¬\u009e@kIyX[³\u0014Ïrûª.Ð\b;¦\u00ad:ò´ÇÛë\u007f¦]¥,QIt\u0088ì%Ã\u0083BB\u0010µô#\u0083¼Ì\nÔ\u008fo¥]ÒÕpÕ.\u0094U,jÛ\u00187NÑÏ\u009f~}ë\u001fw`\u0085\u001f¤-(\u0012Ïä±Dü\u0017u!×ì\u009fw«0`êº\u001c¢ï'\u009d\u0097\u001cùLv±\u0086ß´À\n-O>}ô\u001eíÔ\u0004¨wn¨ZY]\u0089ëì}®Q½~³]\u001bç*Ç8cÝu\u0094ª!Ê4¶\u008fn\u0014ôq,\u0019\u0007\nà/®\u0011\u0089£?Æ(¨ñK\u0084\u009a¿ÑÜö³A¡t\u0082R?\u008bÂÐ¶rÏÃÿá\u0007.\u0013\u00adÉ\b\u0096ºk\u0013Íö#ÜÆ(°w\u008a¤\u0090ä>ùd«:8\u0004£W\"\u001a^m»Û[DrÏìù\u0098_ k\u0098\u0011øô\u001e$xÉn\u0010\u001cÓ¡Ý¥\u008b}i\u009c\u0088Ë5Æ\u0092\u008c\u008b(ùë\u000e\u0000xF¡DhyÙ\u0018~Oi\tåm}$býiytäLFÊsæïÑO¬ñ\u0087¦DûP-\u0097\u009eHÔkÀPÊ<ó¤^\u009dÝsÜ\u0089BY\u000b°©\u0018ßÖ¾îñ×\u0097û\u000f\u0010\u0018«I»\u0003\f\u0006 \u0002\u0091`Ñ\u009c®ë»\\»wNJ\u0097/ã\u0089\u008d<\u009bÏ\u0096²ÍÑ\u0013À\u008b´17Y;}\u008b*û\u001b\u0010\u00adVcGbËµ\u0012\u009dJ&©Ñ9,9Pù\u007faßö]\u0099Ê\u0003õ¡ãì\u0014®Ó\u008b°&²\u001b\u001fñÇ\u008d\u0085W{[\u0081\u0014èÚ¡\u001d¤s\u00ad\u008aS²eo\u0005¬Ñµ\u0081Yv\u0088ÙyÜ\u0087*þæ¸a¦\u0083_\u0016mj\u009aó°\u0082Oê\u0004¦ìP\u0087Í.6(\u0012µp\u0091*D~*a\u001b¦_)é¯ã\u0001\u0014\u0011\u0081\u00ad\u0083!:@è|\u0091EGCJ¾6äzä\u0002HÍ03ñZp\u0085®Ó\u0003\bá×$\u0010iT¸\u009aÀ\u00164$ö84\u0084Måê\u008dï6\u0007{î\u0082\u0007\u0014¬\u0014è\b24 XW\u0015Ú0ü>äø¸;\u001fèuÚ¾Ö\u009dI\u0081gí4º¸nS\u009dÞ\u008b'1vc©?\u0098\u009f9\u0002\r\t½D5\u00867I\u0091OL`jh\u0013=WÏko\t¬[\u0004:ÒÞ8Y2\r<uÝ:Ëà#øG`±\u008a&ÆÌÖ\u0089 \u007f\u0084Ñ\u0089¶\u001c\u008dâ\u0019\u009f¥\u0001lf¸-F1~\u0002\u007fÀÑV¥\u001d\u007fåÏ5$e\u0091º\bê\\·D-²Æù¥²\u0096u\u008bÒ\"g·¸oÉýø\u009fÎ\u0007ÈõQ«÷ô'÷µhÙ\u0003ÃË\u009f\u0085«y\u0010ëÞNz$e{2¥ÉA´úÜ{.¶úa\u0001Ï(lõ\u0011\u001fÆù\u0011¶?âþ\u008cq\u0011â(Ò}Ô×Ô*Aõi³¿SpV+ÐuüÜê\u001bÇ8/>å|$\u0005e\u0018òØ÷ï¯\u0001yÿF3Óê£HÑÎ\u0003ûn:\u0086ýÀ\u0010¸Ç";
      int var19 = "\u0005\u0083\u0088U \u0087úAÂ¿ì©ª¿hQX¿\u000ep·\u0099ä\u009a£¡Ê\u000b®\b(Ý.r/\u0016ÜÜ\u0090ë(>{7\u009aÙSÈfKØT\u0098Ü\"y\u001fO¨k&Á\u009b\u0097Ì=&sä\u0099´Ù1>tî»EEÐc\u009e#üö¦w\u0086´\"*\u000b\u0098\u0091×ì¨Y£l6±v-A\u0010±µÉ\u008b1=PIf±Ó=ì\\6Î\u0018½a\u001c\u0081\u00976P)¼\\\u001a_2\u0017þä\u0082¹6Ðìl ¼\u0010>,iÉ/·ìe|Ew@\u009aYÉ\u0007X\u0014Ú¢\u0015ÿ\r\u0082X\u001efâ\u0003\u0094uMÏö\u0016B3«£\u0090î\u0010\u0003\u0097n\u001a\u0005¯Ëz\u009c\u000f!È< Üàd(f\u0005[Ç7,\u0001É\\(Î0l\u0018ºJ\u0083H!ü#\u008cj\u0019\u001a©\u0096)\u008d°ÀQ´\u0098Ë\u000b&)\u0082Â`«cµ\u0007 c;ÝÁ:BG\u0098o»öS\u0011koÏø²Q\u0019\u001cÑ\u000fn\u0002\u009eoç¬ZÓøPgæú\u0099ÒtöZÑ\u0081u\u0006^ã6Ûg\u000e³Ä±qP²í\u0095Ñ¯ríl¿ï\u0003^\u008eD\u0080t`\u000fÐ\u008f÷\u0088º]ñL(\u0090SÆÑÂ\u0003¾m\u0017Ñô\"N 2»\u007f1È\u008dñu\u001bnº\u001cc± \u009d@Póæ³ÔÞÍ\u001dæU}{\n¤@\u0089ü\u000f\u001d\u0017\u0001JÊXñ\u008bí\u000e\u0092çH\u0090ÓrÛ2ÓõWÑÃ\u0080}h\u008eÎ{\u0019;¶×\u0004óè=<ÁÒ\u001c \u001eùüáh\u0094X\u0010svm´\u0017\u0093z³ÇÏ\t×®\u009cþ\u0083\u0097ÌÚÒ°îÊõ\u0000G\u0098°r\u0082æOÇÕ6\u0091\u0005$\rvÝå.iæ\u0095p\u0099\u0094Q\u0096\u0087]\u0099\u000f\u008d%ûú^x¬}\u0018d\u0094FF¦PÁ>{;ËJVêðg8@¥\u009dl|ûDj\u0080,G(\u0014\u0002\u0096q\u0096z\u001d_8\u000eB\tr¤\u009drp\u000b=z\u0083\u0018ÁP¡öÌ²+\u0086\u0005\u009fs\\uÙÐ\u001f@¨äîÕ±\u0084!\u0015~Èäý=o\u0080Ñ¦Þt\u009fª\u008dS,à$x\u00ad\u009eZÍ\\Ü'§¿5Â\u009dA©ã«Ú\u009c!\u008dá=ª\u0002 rø¾\u0094\u00ad\u0094sö»\u0081jíÏ\u000fVn\u001dè+\u0012\u0012\u00907N\u0085£nô®\u009a\u009e\tà\u009f\u001brÍûì6í\u009e#Øûx\u0013E\u008f{\bÈ\u009a\u0088£[r£\u0093\u0098Ë³\u0019\u009e¶\u009aN;tÅ\u0082Ôô\u0093\u009a~Í\u0089\u009aÐ\bËårxÒ\u0088\u008bc\u00adõ\u00ad\u0014ýêP¾2ÓÑ\u0093¯UÔ.`u\u0095S\u0097Â\u001dÈ\u009cäkWªA\u0017R3AóÙ\u009fw\u0095ÿ\u0012¹]+`Ö%±\u0080·ë~f\u001eÔ\u009d2]ÀêìSßGO}¥1é\\zÊIÉðdæ§\u0094!çºk\"Êÿ²p\u0090Ì×\u008eôÁ\u0091<öüÝ/\u009dKÅ\fÔ\fÝ\u008f<½\u00adªÜo(A:l5\u0098\u001d-0àè\u0090\u0098]S^ÅEÓÚx\u0083S³Ç\u0010\u00831¬\u0092É>\rÕþîMÄ#\u0019b\u0086\u0015\u0084E\n°L\u0094Qì\u0015v|\u0096\u0016¸\u0080|f\u0092\u001aºz7\"\u0084Âsf\u0013í\u0007\u0010'ÃÜÔå£\u008a½¤ÈèB`2\u008f\u0018k\u0017_%B\u0015À\u00831\u0083\u0084ð\u0002\u0001m¨ÍÔ@þzÑ3G5\u00078 J¦F\u0085Iæî\u007f\u0094\u0094°\"\u0005\u000eOCSG\u0088*gGF¶ögÔÜ«\u0018\u0085i\fZ\u009b P}$ø\u008cgUtäûòZýD÷<\u008dzë\u001b¤Rü\nì8Eei`å\u0085Ê\u0013àË'W\rvà\u0017N6\u009fZ p\bÓµ\u0089\u001c\u0014»\u0007\b5;ËH9l\u0010B8u\u008c\u009fR\u0084¾Ñ\u0083\u0089\u000fL}©äÛk\u0095ÉÚ¾8þ\u001e¨ìaH\u0010\rëª\u0085ï\\U[\u009f¢\u0013$Ò¯ëæ¦\u0003ÝÅ ¦\u009f±\u008eVMç\u008cÝ_T@,\u0094C,[·\u0018´L\u008a£J±\u0015\u0089\u009c§\u0081dÜü\u009b/\u009cøs\"øK¢\u0010\u0006h~ÈÃh\u0017Il¹X\u009d7\u0015ÁùX=-\u008d\u0088-Ø\u001a¼ÔX\u0000\u0012\u0012.O\u0001\u0010¿\u000fS\u0013f9ãGv\u0098\u008c)!`\u009f¹\u0090qÈ[eµ\u0083©\u0019\u001f\u0005¨°Î>ß\u0000ðéÄ!\u009a\u0082\u009eÓnTTá\b«ï&\u001ddYu°âý\u0015KNëì@\u009f\u000f:ìÂ\u0005nbâÎo\u0018\u008d\u0001º¼Ð\u0084C-õ\u0099ø\u000fâ\u0085,^©Íò[×TìgY\u009e\u007f´üÑ\u008bÏó\u001fIjOÚ\u000bÙ\u000e?M6ºµOôm¯ëmñA\u0087\u0013~ôaä\u0019¸£[MÁ×\u000fxóÃ%ðR\u0007óÉ\u00177?qñc^\u0004ß\"8b@%!i=Ò¯b\u008dØ´r\u0081²$Ú\u0015mûæ\u008dÏ\u0098ò\u001e\n ¢\u008aJÏ¥\u008b_³GX\u0010qâ´ñmÖf\u0083U\u0006~\bªH\u008e!\u001d\u0018\u0089»\u00adâ¸uV>¿\u001d¶í³÷cÔ®\u0004\nô\u0012hÏUH\u0088í¢xpz\u0085%zåTV «Å\u000e\"¸ü\u0086\u0086iH|í\u001e\u009c2/\u0099\b>¨ÎUÝ\u001cÕ\u0086\u0087c2Y\u0081r\u0093½XëÿXÆ\u001fÖË¯Ge°è¿ú}I\u009eQ\u0096~\u0083,»m\u0088\u0094-w3q\n.\u0093nf\u001fE £\u0093Î½\\¤\u008fç \f+©\u0005NÃÄgûÇè©Om\u008b\u008f]o<^\u000f\u0083I¦Q¸#!qm±}6¿j2\u0014õ\u009cÔM4«rê>\u001eãÉ\u0014\u000eÿÄZ$<©¼!\u0016Û?ÓÖÕ\u0088\u0086\u008b\u0011hKGúóTÕ[Å}Ón\u009fk\u001föÏte\u008búäh·\u0099ðJêi¶äÉ\u009fØØàjþ(/ç\u0091uj)X\tÙ \u0084âÈ\u009czõ?y4bECáô\b?ºx*\u0007ñ£B\u0085\u001d~EêÞtävkñIÆðÎ\u001e3*ô=¤\u0014ÅrTTÍ\u008a2\u008a\u0000§¨aC\u0084\u0012+\u0007Jß´\u009fµ¤Çz\u001e\u001f\u009cÖHF*D¤ô`sÊ\u008fz a\u009d\u0096ä8X\t<9\u001b)ÓlÍ¹\u0082\u001bÕjµ\b{\u0096õ¨Ü´Ü\u001d\u0012¿sxuÍèHKêT\u00801\u0000}O¼{I*²ÿ·y\u0094AZ\u0006<t\u009dG\u0084\b÷·È±Ô\u001d«\\)\u008aè¢Up\u0084ièß\u0093OwëÄöÓB\u0005\u0083'ÆÌòÆêSk\u0010\u008bÏ*°µ\u0084z¥$æðv\u0002¢Ëa~F\u0082ÒÍeëÅV%ÿ\u0091©31ì´ü\u008aøû\u001cä:Ó£\u008fkTp\f;.tqèa «þ@ÄÅ\u0002\u0014AÀ\u0098\u0015Zra²R\u0004\u0091ÃË\u0097hL(ÍÍ\u001dÆk\u0005\u0001Ó\u0010ºoÄ)º\u0016RæàëÛ\u008d\u0088Ñ\u009e{\u0010×\f\u00956\u008d\u001d\u0092åXõK]ÂÜî×pª4Ê*ÌáÏ»·\u009a<\u0084*B(F\u001e¶Xu6$\u001aK8Ï¨Õrç(Q\n\u0012c\rö\u0007\"\u00ad0âø(\u0001v[p\u009dq{~¼élûº\u0005\u00ad®\u0080b«ö@ø¢\u0084\u009a±ôCîÕè¥\u0011HöUèM¥\b\fË$¶\u0098ûn£\u009eÝ1oÈW 5ò=\u0093\b\u0090Ê0Ç\u009f\u0098s\u001bhÉG\u0011EÜí2:\u0080Þ\u0085\u001d\u0017¸nl\u0098{E\u008cz\u0083\u0089Ò·±ë(IG\u0091w\u008a@\u0082¾u\u0090\u0006Xúå\\S|Hq\u0092¥\u008eÜÊ\u0092¾\f\u0015\u0097²ß'9®Ãm\u000bù°å\u000646(¹{[Íõ\u008aÌ\u0085\u00adFr®Ë?Ü¸,\u0011Q±:-\"|\u009dÃÒ/\u001eþ\u0004(Xnö°h\n\"ÂQñ@m\u0081ÿe¹\u008bÑ\u0086\u0080¯\u00880ÉÄÖ¡\u001eÎ&\nªô =tÅýª\u009cW\u0006\u0094\u0017¬ÊDW?C\u0004§À9¨`ë\u001c\u009c\u008b\u0003B\u0080\u009a\u00977\\\u008b\u0091Ø{ç-É\u0015°Hù¢ÁÂPÝõÐ{wÀv0\u0085£Jö\u0081®5T\u009dR¨\u0003¯ç\u0006{µ\u0007µï\u0084\u0089\u0091\u000fmø\u00936#\u00147'éÔQw\u0080x2Â{U{eÃÍ\u0013\u0090(&Þ\u0097c´íDÇ@Ø&0(¿õâÀt\u00adk¾&úún\u0098!\u0003ç\u009a§×\u0010^\u0096\u0089¤#ÞÔPº0µaN¬\u009e@kIyX[³\u0014Ïrûª.Ð\b;¦\u00ad:ò´ÇÛë\u007f¦]¥,QIt\u0088ì%Ã\u0083BB\u0010µô#\u0083¼Ì\nÔ\u008fo¥]ÒÕpÕ.\u0094U,jÛ\u00187NÑÏ\u009f~}ë\u001fw`\u0085\u001f¤-(\u0012Ïä±Dü\u0017u!×ì\u009fw«0`êº\u001c¢ï'\u009d\u0097\u001cùLv±\u0086ß´À\n-O>}ô\u001eíÔ\u0004¨wn¨ZY]\u0089ëì}®Q½~³]\u001bç*Ç8cÝu\u0094ª!Ê4¶\u008fn\u0014ôq,\u0019\u0007\nà/®\u0011\u0089£?Æ(¨ñK\u0084\u009a¿ÑÜö³A¡t\u0082R?\u008bÂÐ¶rÏÃÿá\u0007.\u0013\u00adÉ\b\u0096ºk\u0013Íö#ÜÆ(°w\u008a¤\u0090ä>ùd«:8\u0004£W\"\u001a^m»Û[DrÏìù\u0098_ k\u0098\u0011øô\u001e$xÉn\u0010\u001cÓ¡Ý¥\u008b}i\u009c\u0088Ë5Æ\u0092\u008c\u008b(ùë\u000e\u0000xF¡DhyÙ\u0018~Oi\tåm}$býiytäLFÊsæïÑO¬ñ\u0087¦DûP-\u0097\u009eHÔkÀPÊ<ó¤^\u009dÝsÜ\u0089BY\u000b°©\u0018ßÖ¾îñ×\u0097û\u000f\u0010\u0018«I»\u0003\f\u0006 \u0002\u0091`Ñ\u009c®ë»\\»wNJ\u0097/ã\u0089\u008d<\u009bÏ\u0096²ÍÑ\u0013À\u008b´17Y;}\u008b*û\u001b\u0010\u00adVcGbËµ\u0012\u009dJ&©Ñ9,9Pù\u007faßö]\u0099Ê\u0003õ¡ãì\u0014®Ó\u008b°&²\u001b\u001fñÇ\u008d\u0085W{[\u0081\u0014èÚ¡\u001d¤s\u00ad\u008aS²eo\u0005¬Ñµ\u0081Yv\u0088ÙyÜ\u0087*þæ¸a¦\u0083_\u0016mj\u009aó°\u0082Oê\u0004¦ìP\u0087Í.6(\u0012µp\u0091*D~*a\u001b¦_)é¯ã\u0001\u0014\u0011\u0081\u00ad\u0083!:@è|\u0091EGCJ¾6äzä\u0002HÍ03ñZp\u0085®Ó\u0003\bá×$\u0010iT¸\u009aÀ\u00164$ö84\u0084Måê\u008dï6\u0007{î\u0082\u0007\u0014¬\u0014è\b24 XW\u0015Ú0ü>äø¸;\u001fèuÚ¾Ö\u009dI\u0081gí4º¸nS\u009dÞ\u008b'1vc©?\u0098\u009f9\u0002\r\t½D5\u00867I\u0091OL`jh\u0013=WÏko\t¬[\u0004:ÒÞ8Y2\r<uÝ:Ëà#øG`±\u008a&ÆÌÖ\u0089 \u007f\u0084Ñ\u0089¶\u001c\u008dâ\u0019\u009f¥\u0001lf¸-F1~\u0002\u007fÀÑV¥\u001d\u007fåÏ5$e\u0091º\bê\\·D-²Æù¥²\u0096u\u008bÒ\"g·¸oÉýø\u009fÎ\u0007ÈõQ«÷ô'÷µhÙ\u0003ÃË\u009f\u0085«y\u0010ëÞNz$e{2¥ÉA´úÜ{.¶úa\u0001Ï(lõ\u0011\u001fÆù\u0011¶?âþ\u008cq\u0011â(Ò}Ô×Ô*Aõi³¿SpV+ÐuüÜê\u001bÇ8/>å|$\u0005e\u0018òØ÷ï¯\u0001yÿF3Óê£HÑÎ\u0003ûn:\u0086ýÀ\u0010¸Ç"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new String[50];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[40];
                     int var3 = 0;
                     String var4 = "\u001b\u0018\u007fg{;\u0096¼kÊëÛîÍ¨¹ô!\u00169æ`Ò\u0013W\u0098)Îé\u0006Û\u0005\u008b\rAà\u0097@²Ãÿ\u0094e\u008bìM\u0000\n£3\u0088\u008e~9\u0000rõUxXj\u0019\u0081÷«\u0013\u0010pP\n\u0090\u009b8N¯AOù\u0012nm\u008d©¬\u0096Ã¶¿y¨\u0085üÓØ0\u001aµb6s®<Rç+<\t@¸ ¹M\"Ãñ\u0012a^\bú\u0015ªsu\u0019Èð\u00013p°\u009eyH\u0086\u001emÊ÷\u0099;)²\\\u001e:Y\u0093ÂµÃsòì\u0093A=Ô;\u0002Ð\u0007ã\u0013§¡J³\u0004s\u0014{NÇêOi\u0082q\u001d\u001aõHß\u0003}\u009fB\u008c~ãfTÿ¡Ù=\u007f :cÓkZð·f^F¿\u0014¤#þ\u0011ELº\u0085T\u0091aàcsß}\u0017±\u007f!K\u009d\u0001è)\u0098GN\u0098´æÚ\u0089lÏ7à\fG\u0006\u0087(\u0011½J0±\u009dÄ±âOiã#c¦7u\u008d¤7\u0089&Ó.î\u001aáÒ\u008d«=hå~î%ÅZ\u0096kê¶Øü\u008d@É.})>";
                     int var5 = "\u001b\u0018\u007fg{;\u0096¼kÊëÛîÍ¨¹ô!\u00169æ`Ò\u0013W\u0098)Îé\u0006Û\u0005\u008b\rAà\u0097@²Ãÿ\u0094e\u008bìM\u0000\n£3\u0088\u008e~9\u0000rõUxXj\u0019\u0081÷«\u0013\u0010pP\n\u0090\u009b8N¯AOù\u0012nm\u008d©¬\u0096Ã¶¿y¨\u0085üÓØ0\u001aµb6s®<Rç+<\t@¸ ¹M\"Ãñ\u0012a^\bú\u0015ªsu\u0019Èð\u00013p°\u009eyH\u0086\u001emÊ÷\u0099;)²\\\u001e:Y\u0093ÂµÃsòì\u0093A=Ô;\u0002Ð\u0007ã\u0013§¡J³\u0004s\u0014{NÇêOi\u0082q\u001d\u001aõHß\u0003}\u009fB\u008c~ãfTÿ¡Ù=\u007f :cÓkZð·f^F¿\u0014¤#þ\u0011ELº\u0085T\u0091aàcsß}\u0017±\u007f!K\u009d\u0001è)\u0098GN\u0098´æÚ\u0089lÏ7à\fG\u0006\u0087(\u0011½J0±\u009dÄ±âOiã#c¦7u\u008d¤7\u0089&Ó.î\u001aáÒ\u008d«=hå~î%ÅZ\u0096kê¶Øü\u008d@É.})>"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = (var10[0] & 255L) << 56
                              | (var10[1] & 255L) << 48
                              | (var10[2] & 255L) << 40
                              | (var10[3] & 255L) << 32
                              | (var10[4] & 255L) << 24
                              | (var10[5] & 255L) << 16
                              | (var10[6] & 255L) << 8
                              | var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    i = var6;
                                    j = new Integer[40];
                                    0i = c<"a">(16692, var11 ^ 460799654090940972L);
                                    1 = c<"a">(2997, var11 ^ 2555080342636456092L);
                                    0A = c<"a">(26011, var11 ^ 7781731920049899168L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "3Ù\u008cjÎ¶|Þ1-{¬\\\bÕk";
                                 var5 = "3Ù\u008cjÎ¶|Þ1-{¬\\\bÕk".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u0099®\u008a´\u0083\t\u0017\u009fTÿ\u0096K®ûº#\u009eÜn\u0084\u008cÁTöÇ$\u0016¿?à¶b\t»ÏØòÀß©µçb\u0085z\nÜ)\u0096\u008akk3ß¡\u009fp¼\u0010\u0091ÕÜàseB/*\u0089gm\u000f4â~t×Ø?\u009e\u0098\u008d\f\u001e \\åí\u009f\u001e;0Þt.ÞÓ\u0001VpÑ\u0092ÙTùs\u0084\u001a \u009b&_(\u0002Ý\u001b\u0010±\u0083\u008d\u001d¥ÓJÔûtk&ÉO{a\u0017c\u0093ïÂ\u0094\u0093û\u0002ç²9@²\u0094«\u001e¤å´©\u0007g%B×cêO\u008c\u0091\u0014ËýÉv";
                  var19 = "\u0099®\u008a´\u0083\t\u0017\u009fTÿ\u0096K®ûº#\u009eÜn\u0084\u008cÁTöÇ$\u0016¿?à¶b\t»ÏØòÀß©µçb\u0085z\nÜ)\u0096\u008akk3ß¡\u009fp¼\u0010\u0091ÕÜàseB/*\u0089gm\u000f4â~t×Ø?\u009e\u0098\u008d\f\u001e \\åí\u009f\u001e;0Þt.ÞÓ\u0001VpÑ\u0092ÙTùs\u0084\u001a \u009b&_(\u0002Ý\u001b\u0010±\u0083\u008d\u001d¥ÓJÔûtk&ÉO{a\u0017c\u0093ïÂ\u0094\u0093û\u0002ç²9@²\u0094«\u001e¤å´©\u0007g%B×cêO\u008c\u0091\u0014ËýÉv"
                     .length();
                  var16 = '8';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
         if ((var5 = (int)Constants.ci<"c",2692>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",24441>()) ^ (int)Constants.ci<"c",2693>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",13903>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",13904>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",13905>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",13906>());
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
            (String)Constants.cs<"c",13907>() + (String)Constants.cs<"c",13908>() + var1 + (String)Constants.cs<"c",13909>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",24442>()) ^ (int)Constants.ci<"c",2694>();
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
                  Cipher.getInstance((String)Constants.cs<"c",13910>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",13911>()),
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
            throw new RuntimeException((String)Constants.cs<"c",13912>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2695>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2696>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2697>()) << 8
            | var10[7] & (int)Constants.ci<"c",2698>();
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
            (String)Constants.cs<"c",13913>() + (String)Constants.cs<"c",13914>() + var1 + (String)Constants.cs<"c",13915>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 21;
               case 2 -> 55;
               case 3 -> 19;
               case 4 -> 9;
               case 5 -> 0;
               case 6 -> 56;
               case 7 -> 12;
               case 8 -> 18;
               case 9 -> 5;
               case 10 -> 44;
               case 11 -> 1;
               case 12 -> 26;
               case 13 -> 36;
               case 14 -> 33;
               case 15 -> 13;
               case 16 -> 6;
               case 17 -> 7;
               case 18 -> 39;
               case 19 -> 14;
               case 20 -> 43;
               case 21 -> 58;
               case 22 -> 8;
               case 23 -> 38;
               case 24 -> 42;
               case 25 -> 2;
               case 26 -> 54;
               case 27 -> 30;
               case 28 -> 35;
               case 29 -> 15;
               case 30 -> 4;
               case 31 -> 24;
               case 32 -> 37;
               case 33 -> 34;
               case 34 -> 17;
               case 35 -> 25;
               case 36 -> 62;
               case 37 -> 20;
               case 38 -> 51;
               case 39 -> 29;
               case 40 -> 52;
               case 41 -> 32;
               case 42 -> 61;
               case 43 -> 27;
               case 44 -> 57;
               case 45 -> 23;
               case 46 -> 46;
               case 47 -> 48;
               case 48 -> 60;
               case 49 -> 50;
               case 50 -> 41;
               case 51 -> 45;
               case 52 -> 3;
               case 53 -> 28;
               case 54 -> 40;
               case 55 -> 49;
               case 56 -> 59;
               case 57 -> 63;
               case 58 -> 22;
               case 59 -> 10;
               case 60 -> 11;
               case 61 -> 31;
               case 62 -> 53;
               default -> 16;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",13916>();
      var10000[1] = (String)Constants.cs<"c",13917>();
      var10000[2] = (String)Constants.cs<"c",13918>();
      var10000[3] = (String)Constants.cs<"c",13919>();
      var10000[4] = (String)Constants.cs<"c",13920>();
      var10000[5] = (String)Constants.cs<"c",13921>();
      var10000[6] = void.class;
      p[6] = (String)Constants.cs<"c",13922>();
      var10000[7] = (String)Constants.cs<"c",13923>();
      var10000[8] = (String)Constants.cs<"c",13924>();
      var10000[9] = (String)Constants.cs<"c",13925>();
      var10000[10] = (String)Constants.cs<"c",13926>();
      var10000[11] = boolean.class;
      p[11] = (String)Constants.cs<"c",13927>();
      var10000[12] = (String)Constants.cs<"c",13928>();
      var10000[13] = (String)Constants.cs<"c",13929>();
      var10000[14] = (String)Constants.cs<"c",13930>();
      var10000[15] = (String)Constants.cs<"c",13931>();
      var10000[16] = int.class;
      p[16] = (String)Constants.cs<"c",13932>();
      var10000[17] = (String)Constants.cs<"c",13933>();
      var10000[18] = (String)Constants.cs<"c",13934>();
      var10000[19] = (String)Constants.cs<"c",13935>();
      var10000[20] = double.class;
      p[20] = (String)Constants.cs<"c",13936>();
      var10000[21] = (String)Constants.cs<"c",13937>();
      var10000[22] = (String)Constants.cs<"c",13938>();
      var10000[23] = (String)Constants.cs<"c",13939>();
      var10000[24] = (String)Constants.cs<"c",13940>();
      var10000[25] = (String)Constants.cs<"c",13941>();
      var10000[26] = (String)Constants.cs<"c",13942>();
      var10000[27] = (String)Constants.cs<"c",13943>();
      var10000[28] = (String)Constants.cs<"c",13944>();
      var10000[29] = (String)Constants.cs<"c",13945>();
      var10000[30] = long.class;
      p[30] = (String)Constants.cs<"c",13946>();
      var10000[31] = (String)Constants.cs<"c",13947>();
      var10000[32] = (String)Constants.cs<"c",13948>();
      var10000[33] = (String)Constants.cs<"c",13949>();
      var10000[34] = (String)Constants.cs<"c",13950>();
      var10000[35] = (String)Constants.cs<"c",13951>();
      var10000[36] = (String)Constants.cs<"c",13952>();
      var10000[37] = (String)Constants.cs<"c",13953>();
      var10000[38] = (String)Constants.cs<"c",13954>();
      var10000[39] = (String)Constants.cs<"c",13955>();
      var10000[40] = (String)Constants.cs<"c",13956>();
      var10000[41] = (String)Constants.cs<"c",13957>();
      var10000[42] = (String)Constants.cs<"c",13958>();
      var10000[43] = (String)Constants.cs<"c",13959>();
      var10000[44] = (String)Constants.cs<"c",13960>();
      var10000[45] = (String)Constants.cs<"c",13961>();
      var10000[46] = (String)Constants.cs<"c",13962>();
      var10000[47] = (String)Constants.cs<"c",13963>();
      var10000[48] = (String)Constants.cs<"c",13964>();
      var10000[49] = (String)Constants.cs<"c",13965>();
      var10000[50] = float.class;
      p[50] = (String)Constants.cs<"c",13966>();
      var10000[51] = (String)Constants.cs<"c",13967>();
      var10000[52] = (String)Constants.cs<"c",13968>();
      var10000[53] = (String)Constants.cs<"c",13969>();
      var10000[54] = (String)Constants.cs<"c",13970>();
      var10000[55] = (String)Constants.cs<"c",13971>();
      var10000[56] = (String)Constants.cs<"c",13972>();
      var10000[57] = (String)Constants.cs<"c",13973>();
      var10000[58] = (String)Constants.cs<"c",13974>();
      var10000[59] = (String)Constants.cs<"c",13975>();
      var10000[60] = (String)Constants.cs<"c",13976>();
      var10000[61] = (String)Constants.cs<"c",13977>();
      var10000[62] = (String)Constants.cs<"c",13978>();
      var10000[63] = (String)Constants.cs<"c",13979>();
      var10000[64] = (String)Constants.cs<"c",13980>();
      var10000[65] = (String)Constants.cs<"c",13981>();
      var10000[66] = (String)Constants.cs<"c",13982>();
      var10000[67] = (String)Constants.cs<"c",13983>();
      var10000[68] = (String)Constants.cs<"c",13984>();
      var10000[69] = (String)Constants.cs<"c",13985>();
      var10000[70] = (String)Constants.cs<"c",13986>();
      var10000[71] = (String)Constants.cs<"c",13987>();
      var10000[72] = (String)Constants.cs<"c",13988>();
      var10000[73] = (String)Constants.cs<"c",13989>();
      var10000[74] = (String)Constants.cs<"c",13990>();
      var10000[75] = (String)Constants.cs<"c",13991>();
      var10000[76] = (String)Constants.cs<"c",13992>();
      var10000[77] = (String)Constants.cs<"c",13993>();
      var10000[78] = (String)Constants.cs<"c",13994>();
      var10000[79] = (String)Constants.cs<"c",13995>();
      var10000[80] = (String)Constants.cs<"c",13996>();
      var10000[81] = (String)Constants.cs<"c",13997>();
      var10000[82] = (String)Constants.cs<"c",13998>();
      var10000[83] = (String)Constants.cs<"c",13999>();
      var10000[84] = (String)Constants.cs<"c",14000>();
      var10000[85] = (String)Constants.cs<"c",14001>();
      var10000[86] = (String)Constants.cs<"c",14002>();
      var10000[87] = (String)Constants.cs<"c",14003>();
      var10000[88] = (String)Constants.cs<"c",14004>();
      var10000[89] = (String)Constants.cs<"c",14005>();
      var10000[90] = (String)Constants.cs<"c",14006>();
      var10000[91] = (String)Constants.cs<"c",14007>();
      var10000[92] = (String)Constants.cs<"c",14008>();
      var10000[93] = (String)Constants.cs<"c",14009>();
      var10000[94] = (String)Constants.cs<"c",14010>();
      var10000[95] = (String)Constants.cs<"c",14011>();
      var10000[96] = (String)Constants.cs<"c",14012>();
      var10000[97] = (String)Constants.cs<"c",14013>();
      var10000[98] = (String)Constants.cs<"c",14014>();
      var10000[99] = (String)Constants.cs<"c",14015>();
      var10000[100] = (String)Constants.cs<"c",14016>();
      var10000[101] = (String)Constants.cs<"c",14017>();
      var10000[102] = (String)Constants.cs<"c",14018>();
      var10000[103] = (String)Constants.cs<"c",14019>();
      var10000[104] = (String)Constants.cs<"c",14020>();
      var10000[105] = (String)Constants.cs<"c",14021>();
      var10000[106] = (String)Constants.cs<"c",14022>();
      var10000[107] = (String)Constants.cs<"c",14023>();
      var10000[108] = (String)Constants.cs<"c",14024>();
      var10000[109] = (String)Constants.cs<"c",14025>();
      var10000[110] = (String)Constants.cs<"c",14026>();
      var10000[111] = (String)Constants.cs<"c",14027>();
      var10000[112] = (String)Constants.cs<"c",14028>();
      var10000[113] = (String)Constants.cs<"c",14029>();
      var10000[114] = (String)Constants.cs<"c",14030>();
      var10000[115] = (String)Constants.cs<"c",14031>();
      var10000[116] = (String)Constants.cs<"c",14032>();
      var10000[117] = (String)Constants.cs<"c",14033>();
      var10000[118] = (String)Constants.cs<"c",14034>();
      var10000[119] = (String)Constants.cs<"c",14035>();
      var10000[120] = (String)Constants.cs<"c",14036>();
      var10000[121] = (String)Constants.cs<"c",14037>();
      var10000[122] = (String)Constants.cs<"c",14038>();
      var10000[123] = (String)Constants.cs<"c",14039>();
      var10000[124] = (String)Constants.cs<"c",14040>();
      var10000[125] = (String)Constants.cs<"c",14041>();
      var10000[126] = (String)Constants.cs<"c",14042>();
      var10000[127] = (String)Constants.cs<"c",14043>();
      var10000[128] = (String)Constants.cs<"c",14044>();
      var10000[129] = (String)Constants.cs<"c",14045>();
      var10000[130] = (String)Constants.cs<"c",14046>();
      var10000[131] = (String)Constants.cs<"c",14047>();
      var10000[132] = (String)Constants.cs<"c",14048>();
      var10000[133] = (String)Constants.cs<"c",14049>();
      var10000[134] = (String)Constants.cs<"c",14050>();
      var10000[135] = (String)Constants.cs<"c",14051>();
      var10000[136] = (String)Constants.cs<"c",14052>();
      var10000[137] = (String)Constants.cs<"c",14053>();
      var10000[138] = (String)Constants.cs<"c",14054>();
      var10000[139] = (String)Constants.cs<"c",14055>();
      var10000[140] = (String)Constants.cs<"c",14056>();
      var10000[141] = (String)Constants.cs<"c",14057>();
      var10000[142] = (String)Constants.cs<"c",14058>();
      var10000[143] = (String)Constants.cs<"c",14059>();
      var10000[144] = (String)Constants.cs<"c",14060>();
      var10000[145] = (String)Constants.cs<"c",14061>();
      var10000[146] = (String)Constants.cs<"c",14062>();
      var10000[147] = (String)Constants.cs<"c",14063>();
      var10000[148] = (String)Constants.cs<"c",14064>();
      var10000[149] = (String)Constants.cs<"c",14065>();
      var10000[150] = (String)Constants.cs<"c",14066>();
      var10000[151] = (String)Constants.cs<"c",14067>();
      var10000[152] = (String)Constants.cs<"c",14068>();
      var10000[153] = (String)Constants.cs<"c",14069>();
      var10000[154] = (String)Constants.cs<"c",14070>();
      var10000[155] = (String)Constants.cs<"c",14071>();
      var10000[156] = (String)Constants.cs<"c",14072>();
      var10000[157] = (String)Constants.cs<"c",14073>();
      var10000[158] = (String)Constants.cs<"c",14074>();
      var10000[159] = (String)Constants.cs<"c",14075>();
      var10000[160] = (String)Constants.cs<"c",14076>();
      var10000[161] = (String)Constants.cs<"c",14077>();
      var10000[162] = (String)Constants.cs<"c",14078>();
      var10000[163] = (String)Constants.cs<"c",14079>();
      var10000[164] = (String)Constants.cs<"c",14080>();
      var10000[165] = (String)Constants.cs<"c",14081>();
      var10000[166] = (String)Constants.cs<"c",14082>();
      var10000[167] = (String)Constants.cs<"c",14083>();
      var10000[168] = (String)Constants.cs<"c",14084>();
      var10000[169] = (String)Constants.cs<"c",14085>();
      var10000[170] = (String)Constants.cs<"c",14086>();
      var10000[171] = (String)Constants.cs<"c",14087>();
      var10000[172] = (String)Constants.cs<"c",14088>();
      var10000[173] = (String)Constants.cs<"c",14089>();
      var10000[174] = (String)Constants.cs<"c",14090>();
      var10000[175] = (String)Constants.cs<"c",14091>();
      var10000[176] = (String)Constants.cs<"c",14092>();
      var10000[177] = (String)Constants.cs<"c",14093>();
      var10000[178] = (String)Constants.cs<"c",14094>();
      var10000[179] = (String)Constants.cs<"c",14095>();
      var10000[180] = (String)Constants.cs<"c",14096>();
      var10000[181] = (String)Constants.cs<"c",14097>();
      var10000[182] = (String)Constants.cs<"c",14098>();
      var10000[183] = (String)Constants.cs<"c",14099>();
      var10000[184] = (String)Constants.cs<"c",14100>();
      var10000[185] = (String)Constants.cs<"c",14101>();
      var10000[186] = (String)Constants.cs<"c",14102>();
      var10000[187] = (String)Constants.cs<"c",14103>();
      var10000[188] = (String)Constants.cs<"c",14104>();
      var10000[189] = (String)Constants.cs<"c",14105>();
      var10000[190] = (String)Constants.cs<"c",14106>();
      var10000[191] = (String)Constants.cs<"c",14107>();
      var10000[192] = (String)Constants.cs<"c",14108>();
      var10000[193] = (String)Constants.cs<"c",14109>();
      var10000[194] = (String)Constants.cs<"c",14110>();
      var10000[195] = (String)Constants.cs<"c",14111>();
      var10000[196] = (String)Constants.cs<"c",14112>();
      var10000[197] = (String)Constants.cs<"c",14113>();
      var10000[198] = (String)Constants.cs<"c",14114>();
      var10000[199] = (String)Constants.cs<"c",14115>();
      var10000[200] = (String)Constants.cs<"c",14116>();
      var10000[201] = (String)Constants.cs<"c",14117>();
      var10000[202] = (String)Constants.cs<"c",14118>();
      var10000[203] = (String)Constants.cs<"c",14119>();
      var10000[204] = (String)Constants.cs<"c",14120>();
      var10000[205] = (String)Constants.cs<"c",14121>();
      var10000[206] = (String)Constants.cs<"c",14122>();
      var10000[207] = (String)Constants.cs<"c",14123>();
      var10000[208] = (String)Constants.cs<"c",14124>();
      var10000[209] = (String)Constants.cs<"c",14125>();
      var10000[210] = (String)Constants.cs<"c",14126>();
      var10000[211] = (String)Constants.cs<"c",14127>();
      var10000[212] = (String)Constants.cs<"c",14128>();
      var10000[213] = (String)Constants.cs<"c",14129>();
      var10000[214] = (String)Constants.cs<"c",14130>();
      var10000[215] = (String)Constants.cs<"c",14131>();
      var10000[216] = (String)Constants.cs<"c",14132>();
      var10000[217] = (String)Constants.cs<"c",14133>();
      var10000[218] = (String)Constants.cs<"c",14134>();
      var10000[219] = (String)Constants.cs<"c",14135>();
      var10000[220] = (String)Constants.cs<"c",14136>();
      var10000[221] = (String)Constants.cs<"c",14137>();
      var10000[222] = (String)Constants.cs<"c",14138>();
      var10000[223] = (String)Constants.cs<"c",14139>();
      var10000[224] = (String)Constants.cs<"c",14140>();
      var10000[225] = (String)Constants.cs<"c",14141>();
      var10000[226] = (String)Constants.cs<"c",14142>();
      var10000[227] = (String)Constants.cs<"c",14143>();
      var10000[228] = (String)Constants.cs<"c",14144>();
      var10000[229] = (String)Constants.cs<"c",14145>();
      var10000[230] = (String)Constants.cs<"c",14146>();
      var10000[231] = (String)Constants.cs<"c",14147>();
      var10000[232] = (String)Constants.cs<"c",14148>();
      var10000[233] = (String)Constants.cs<"c",14149>();
      var10000[234] = (String)Constants.cs<"c",14150>();
      var10000[235] = (String)Constants.cs<"c",14151>();
      var10000[236] = (String)Constants.cs<"c",14152>();
      var10000[237] = (String)Constants.cs<"c",14153>();
      var10000[238] = (String)Constants.cs<"c",14154>();
      var10000[239] = (String)Constants.cs<"c",14155>();
      var10000[240] = (String)Constants.cs<"c",14156>();
      var10000[241] = (String)Constants.cs<"c",14157>();
      var10000[242] = (String)Constants.cs<"c",14158>();
      var10000[243] = (String)Constants.cs<"c",14159>();
      var10000[244] = (String)Constants.cs<"c",14160>();
      var10000[245] = (String)Constants.cs<"c",14161>();
      var10000[246] = (String)Constants.cs<"c",14162>();
      var10000[247] = (String)Constants.cs<"c",14163>();
      var10000[248] = (String)Constants.cs<"c",14164>();
      var10000[249] = (String)Constants.cs<"c",14165>();
      var10000[250] = (String)Constants.cs<"c",14166>();
      var10000[251] = (String)Constants.cs<"c",14167>();
      var10000[252] = (String)Constants.cs<"c",14168>();
      var10000[253] = (String)Constants.cs<"c",14169>();
      var10000[254] = (String)Constants.cs<"c",14170>();
      var10000[(int)Constants.ci<"c",2699>()] = (String)Constants.cs<"c",14171>();
      var10000[(int)Constants.ci<"c",2700>()] = (String)Constants.cs<"c",14172>();
      var10000[(int)Constants.ci<"c",2701>()] = (String)Constants.cs<"c",14173>();
      var10000[(int)Constants.ci<"c",2702>()] = (String)Constants.cs<"c",14174>();
      var10000[(int)Constants.ci<"c",2703>()] = (String)Constants.cs<"c",14175>();
      var10000[(int)Constants.ci<"c",2704>()] = (String)Constants.cs<"c",14176>();
      var10000[(int)Constants.ci<"c",2705>()] = (String)Constants.cs<"c",14177>();
      var10000[(int)Constants.ci<"c",2706>()] = (String)Constants.cs<"c",14178>();
      var10000[(int)Constants.ci<"c",2707>()] = (String)Constants.cs<"c",14179>();
      var10000[(int)Constants.ci<"c",2708>()] = (String)Constants.cs<"c",14180>();
      var10000[(int)Constants.ci<"c",2709>()] = (String)Constants.cs<"c",14181>();
      var10000[(int)Constants.ci<"c",2710>()] = (String)Constants.cs<"c",14182>();
      var10000[(int)Constants.ci<"c",2711>()] = (String)Constants.cs<"c",14183>();
      var10000[(int)Constants.ci<"c",2712>()] = (String)Constants.cs<"c",14184>();
      var10000[(int)Constants.ci<"c",2713>()] = (String)Constants.cs<"c",14185>();
      var10000[(int)Constants.ci<"c",2714>()] = (String)Constants.cs<"c",14186>();
      var10000[(int)Constants.ci<"c",2715>()] = (String)Constants.cs<"c",14187>();
      var10000[(int)Constants.ci<"c",2716>()] = (String)Constants.cs<"c",14188>();
      var10000[(int)Constants.ci<"c",2717>()] = (String)Constants.cs<"c",14189>();
      var10000[(int)Constants.ci<"c",2718>()] = (String)Constants.cs<"c",14190>();
      var10000[(int)Constants.ci<"c",2719>()] = (String)Constants.cs<"c",14191>();
      var10000[(int)Constants.ci<"c",2720>()] = (String)Constants.cs<"c",14192>();
      var10000[(int)Constants.ci<"c",2721>()] = (String)Constants.cs<"c",14193>();
      var10000[(int)Constants.ci<"c",2722>()] = (String)Constants.cs<"c",14194>();
      var10000[(int)Constants.ci<"c",2723>()] = (String)Constants.cs<"c",14195>();
      var10000[(int)Constants.ci<"c",2724>()] = (String)Constants.cs<"c",14196>();
      var10000[(int)Constants.ci<"c",2725>()] = (String)Constants.cs<"c",14197>();
      var10000[(int)Constants.ci<"c",2726>()] = (String)Constants.cs<"c",14198>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",14199>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",14200>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",24443>(), 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",14201>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",24444>(), 0L);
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
                     o[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",14202>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",14203>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",14204>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",24445>(), 0L);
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
         if (var8 != 'L' && var8 != 'q' && var8 != 'T' && var8 != 'm') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == '$') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",14205>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",14206>()))
            .append((String)Constants.cs<"c",14207>())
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
            (String)Constants.cs<"c",14208>() + (String)Constants.cs<"c",14209>() + var1 + (String)Constants.cs<"c",14210>() + var2.toString(), var5
         );
      }
   }
}
