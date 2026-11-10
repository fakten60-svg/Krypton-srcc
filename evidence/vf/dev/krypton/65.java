package dev.krypton;

import java.awt.image.BufferedImage;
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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;

public class 65 extends 5u {
   private static final class_2960 2;
   private static boolean 9;
   private 4X 1;
   private 4X 5;
   private 4X 1y;
   private 4X 3;
   private 4j 0;
   private 4j 6;
   private final List 1X;
   private final 2l 4;
   private final double[] 1Q;
   private final double[] 1W;
   private final 9s 1B;
   private boolean 8;
   private static final long b = dev.krypton.d.a(-7894120222978856771L, 1020141619071610986L, MethodHandles.lookup().lookupClass()).a(262028719110355L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[195];
   private static final String[] p = new String[195];

   public _5/* $VF was: 65*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",34246>()) & (long)Constants.cl<"c",34247>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",34248>()) & (long)Constants.cl<"c",34249>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = (var1 ^ (long)Constants.cl<"c",34250>()) & (long)Constants.cl<"c",34251>();
      super(var8);
      this.1X = new ArrayList();
      this.4 = new 2l((short)var5, (char)var6, var7);
      this.1Q = new double[4];
      this.1W = new double[4];
      this.1B = new 9s(e<"ú">((long)Constants.cl<"c",34252>(), var1), var3);
      e<"e">(this, (boolean)c<"g">((int)Constants.ci<"c",3813>(), (long)Constants.cl<"c",34253>() ^ var1), (long)Constants.cl<"c",34254>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   private static BufferedImage _/* $VF was: 7*/(Object[] param0) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic dev/krypton/65.b J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: new java/awt/image/BufferedImage
      // 020: dup
      // 021: iload 4
      // 023: iload 4
      // 025: bipush 2
      // 026: invokespecial java/awt/image/BufferedImage.<init> (III)V
      // 029: astore 6
      // 02b: aload 6
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34255 ]
      // 030: lload 2
      // 031: invokedynamic w (Ljava/lang/Object;JJ)Ljava/awt/Graphics2D; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 7
      // 038: aload 7
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34256 ]
      // 03d: lload 2
      // 03e: invokedynamic ú (JJ)Ljava/awt/RenderingHints$Key; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34257 ]
      // 046: lload 2
      // 047: invokedynamic ú (JJ)Ljava/lang/Object; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34258 ]
      // 04f: lload 2
      // 050: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: aload 7
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34259 ]
      // 05a: lload 2
      // 05b: invokedynamic ú (JJ)Ljava/awt/RenderingHints$Key; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34260 ]
      // 063: lload 2
      // 064: invokedynamic ú (JJ)Ljava/lang/Object; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34261 ]
      // 06c: lload 2
      // 06d: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: iload 4
      // 074: i2f
      // 075: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 460 ]
      // 077: fdiv
      // 078: fstore 8
      // 07a: iload 4
      // 07c: i2f
      // 07d: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 461 ]
      // 07f: fdiv
      // 080: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 462 ]
      // 082: fsub
      // 083: fstore 9
      // 085: fload 9
      // 087: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 463 ]
      // 089: fmul
      // 08a: fstore 10
      // 08c: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 08f: fload 9
      // 091: fload 10
      // 093: fadd
      // 094: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 464 ]
      // 096: fdiv
      // 097: fstore 11
      // 099: astore 5
      // 09b: aload 7
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34262 ]
      // 0a0: lload 2
      // 0a1: invokedynamic ú (JJ)Ljava/awt/AlphaComposite; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 465 ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34263 ]
      // 0ab: lload 2
      // 0ac: invokedynamic w (Ljava/lang/Object;FJJ)Ljava/awt/AlphaComposite; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34264 ]
      // 0b4: lload 2
      // 0b5: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 7
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34265 ]
      // 0bf: lload 2
      // 0c0: invokedynamic ú (JJ)Ljava/awt/Color; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34266 ]
      // 0c8: lload 2
      // 0c9: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: aload 7
      // 0d0: fload 8
      // 0d2: fload 9
      // 0d4: fsub
      // 0d5: f2i
      // 0d6: fload 8
      // 0d8: fload 9
      // 0da: fsub
      // 0db: f2i
      // 0dc: fload 9
      // 0de: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 466 ]
      // 0e0: fmul
      // 0e1: f2i
      // 0e2: fload 9
      // 0e4: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 467 ]
      // 0e6: fmul
      // 0e7: f2i
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34267 ]
      // 0eb: lload 2
      // 0ec: invokedynamic w (Ljava/lang/Object;IIIIJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 7
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34268 ]
      // 0f6: lload 2
      // 0f7: invokedynamic ú (JJ)Ljava/awt/AlphaComposite; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34269 ]
      // 0ff: lload 2
      // 100: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 7
      // 107: fload 8
      // 109: fload 10
      // 10b: fsub
      // 10c: f2i
      // 10d: fload 8
      // 10f: fload 10
      // 111: fsub
      // 112: f2i
      // 113: fload 10
      // 115: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 468 ]
      // 117: fmul
      // 118: f2i
      // 119: fload 10
      // 11b: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 469 ]
      // 11d: fmul
      // 11e: f2i
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34270 ]
      // 122: lload 2
      // 123: invokedynamic w (Ljava/lang/Object;IIIIJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: aload 7
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34271 ]
      // 12d: lload 2
      // 12e: invokedynamic ú (JJ)Ljava/awt/AlphaComposite; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 470 ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34272 ]
      // 138: lload 2
      // 139: invokedynamic w (Ljava/lang/Object;FJJ)Ljava/awt/AlphaComposite; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34273 ]
      // 141: lload 2
      // 142: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: aload 7
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34274 ]
      // 14c: lload 2
      // 14d: invokedynamic ú (JJ)Ljava/awt/Color; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34275 ]
      // 155: lload 2
      // 156: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aload 7
      // 15d: new java/awt/BasicStroke
      // 160: dup
      // 161: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 471 ]
      // 164: invokespecial java/awt/BasicStroke.<init> (F)V
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34276 ]
      // 16a: lload 2
      // 16b: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aload 7
      // 172: fload 8
      // 174: fload 9
      // 176: fsub
      // 177: f2i
      // 178: fload 8
      // 17a: fload 9
      // 17c: fsub
      // 17d: f2i
      // 17e: fload 9
      // 180: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 472 ]
      // 183: fmul
      // 184: f2i
      // 185: fload 9
      // 187: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 473 ]
      // 18a: fmul
      // 18b: f2i
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34277 ]
      // 18f: lload 2
      // 190: invokedynamic w (Ljava/lang/Object;IIIIJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: aload 7
      // 197: fload 8
      // 199: fload 10
      // 19b: fsub
      // 19c: f2i
      // 19d: fload 8
      // 19f: fload 10
      // 1a1: fsub
      // 1a2: f2i
      // 1a3: fload 10
      // 1a5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 474 ]
      // 1a8: fmul
      // 1a9: f2i
      // 1aa: fload 10
      // 1ac: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 475 ]
      // 1af: fmul
      // 1b0: f2i
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34278 ]
      // 1b4: lload 2
      // 1b5: invokedynamic w (Ljava/lang/Object;IIIIJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: aload 7
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34279 ]
      // 1bf: lload 2
      // 1c0: invokedynamic ú (JJ)Ljava/awt/AlphaComposite; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34280 ]
      // 1c8: lload 2
      // 1c9: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: aload 7
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34281 ]
      // 1d3: lload 2
      // 1d4: invokedynamic ú (JJ)Ljava/awt/Color; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34282 ]
      // 1dc: lload 2
      // 1dd: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: iload 4
      // 1e4: i2f
      // 1e5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 476 ]
      // 1e8: fmul
      // 1e9: fstore 12
      // 1eb: new java/awt/Font
      // 1ee: dup
      // 1ef: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3814 ]
      // 1f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34283 ]
      // 1f5: lload 2
      // 1f6: lxor
      // 1f7: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/65.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: bipush 1
      // 1fd: fload 12
      // 1ff: f2i
      // 200: invokespecial java/awt/Font.<init> (Ljava/lang/String;II)V
      // 203: astore 13
      // 205: aload 7
      // 207: aload 13
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34284 ]
      // 20c: lload 2
      // 20d: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 7
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34285 ]
      // 217: lload 2
      // 218: invokedynamic w (Ljava/lang/Object;JJ)Ljava/awt/FontMetrics; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: astore 14
      // 21f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3815 ]
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34286 ]
      // 225: lload 2
      // 226: lxor
      // 227: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/65.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: astore 15
      // 22e: new java/lang/StringBuilder
      // 231: dup
      // 232: invokespecial java/lang/StringBuilder.<init> ()V
      // 235: aload 0
      // 236: bipush 1
      // 237: aaload
      // 238: checkcast java/lang/String
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34287 ]
      // 23e: lload 2
      // 23f: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 15
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34288 ]
      // 249: lload 2
      // 24a: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34289 ]
      // 252: lload 2
      // 253: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: bipush 3
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34290 ]
      // 25c: lload 2
      // 25d: invokedynamic w (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: astore 16
      // 264: aload 14
      // 266: aload 16
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34291 ]
      // 26b: lload 2
      // 26c: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: i2f
      // 272: fstore 17
      // 274: bipush 0
      // 275: istore 18
      // 277: iload 18
      // 279: aload 16
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34292 ]
      // 27e: lload 2
      // 27f: invokedynamic w (Ljava/lang/Object;JJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: if_icmpge 3a7
      // 287: aload 16
      // 289: iload 18
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34293 ]
      // 28e: lload 2
      // 28f: invokedynamic w (Ljava/lang/Object;IJJ)C bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: istore 19
      // 296: aload 5
      // 298: ifnonnull 3ba
      // 29b: iload 19
      // 29d: aload 5
      // 29f: ifnonnull 2e0
      // 2a2: goto 2a9
      // 2a5: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a8: athrow
      // 2a9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3816 ]
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34294 ]
      // 2af: lload 2
      // 2b0: lxor
      // 2b1: invokedynamic g (IJ)I bsm=dev/krypton/65.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: if_icmpne 2c7
      // 2b9: goto 2c0
      // 2bc: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2bf: athrow
      // 2c0: goto 39f
      // 2c3: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c6: athrow
      // 2c7: aload 14
      // 2c9: aload 16
      // 2cb: bipush 0
      // 2cc: iload 18
      // 2ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34295 ]
      // 2d1: lload 2
      // 2d2: invokedynamic w (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34296 ]
      // 2da: lload 2
      // 2db: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: i2f
      // 2e1: aload 14
      // 2e3: iload 19
      // 2e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34297 ]
      // 2e8: lload 2
      // 2e9: invokedynamic w (Ljava/lang/Object;CJJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ee: i2f
      // 2ef: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 477 ]
      // 2f2: fdiv
      // 2f3: fadd
      // 2f4: fstore 20
      // 2f6: fload 20
      // 2f8: fload 17
      // 2fa: fdiv
      // 2fb: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 478 ]
      // 2fe: fmul
      // 2ff: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 479 ]
      // 302: fsub
      // 303: fstore 21
      // 305: fload 8
      // 307: fload 21
      // 309: f2d
      // 30a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34298 ]
      // 30d: lload 2
      // 30e: invokedynamic £ (DJJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: d2f
      // 314: fload 11
      // 316: fmul
      // 317: fadd
      // 318: fstore 22
      // 31a: fload 8
      // 31c: fload 21
      // 31e: f2d
      // 31f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34299 ]
      // 322: lload 2
      // 323: invokedynamic £ (DJJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: d2f
      // 329: fload 11
      // 32b: fmul
      // 32c: fadd
      // 32d: fstore 23
      // 32f: aload 7
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34300 ]
      // 334: lload 2
      // 335: invokedynamic w (Ljava/lang/Object;JJ)Ljava/awt/geom/AffineTransform; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: astore 24
      // 33c: aload 7
      // 33e: fload 22
      // 340: f2d
      // 341: fload 23
      // 343: f2d
      // 344: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34301 ]
      // 347: lload 2
      // 348: invokedynamic w (Ljava/lang/Object;DDJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: aload 7
      // 34f: fload 21
      // 351: f2d
      // 352: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2117 ]
      // 355: dadd
      // 356: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34302 ]
      // 359: lload 2
      // 35a: invokedynamic w (Ljava/lang/Object;DJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: aload 14
      // 361: iload 19
      // 363: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34303 ]
      // 366: lload 2
      // 367: invokedynamic w (Ljava/lang/Object;CJJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: i2f
      // 36d: fstore 25
      // 36f: aload 7
      // 371: iload 19
      // 373: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34304 ]
      // 376: lload 2
      // 377: invokedynamic £ (CJJ)Ljava/lang/String; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: fload 25
      // 37e: fneg
      // 37f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 480 ]
      // 382: fdiv
      // 383: fload 12
      // 385: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 481 ]
      // 388: fmul
      // 389: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34305 ]
      // 38c: lload 2
      // 38d: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: aload 7
      // 394: aload 24
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34306 ]
      // 399: lload 2
      // 39a: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: iinc 18 1
      // 3a2: aload 5
      // 3a4: ifnull 277
      // 3a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34307 ]
      // 3aa: lload 2
      // 3ab: lcmp
      // 3ac: iflt 3ba
      // 3af: aload 7
      // 3b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34308 ]
      // 3b4: lload 2
      // 3b5: invokedynamic w (Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: aload 6
      // 3bc: areturn
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static class_1011 _/* $VF was: 5*/(Object[] var0) {
      long var2 = (Long)var0[0];
      BufferedImage var1 = (BufferedImage)var0[1];
      var2 = b ^ var2;
      int var5 = e<"w">(var1, (long)Constants.cl<"c",34309>(), var2);
      int var6 = e<"w">(var1, (long)Constants.cl<"c",34310>(), var2);
      0Z[] var10000 = 7G.1();
      class_1011 var7 = new class_1011(var5, var6, true);
      0Z[] var4 = var10000;

      for (int var8 = 0; var8 < var6; var8++) {
         int var9 = 0;

         label35:
         while (var9 < var5) {
            try {
               if (var4 != null) {
                  return var7;
               }

               e<"w">(var7, var5 - 1 - var9, var8, e<"w">(var1, var9, var8, (long)Constants.cl<"c",34311>(), var2), (long)Constants.cl<"c",34312>(), var2);
            } catch (2Q var10) {
               throw a(var10);
            }

            do {
               try {
                  var9++;
                  if (var4 == null) {
                     continue label35;
                  }
               } catch (2Q var11) {
                  throw a(var11);
               }
            } while ((long)Constants.cl<"c",34313>() <= var2);

            return var7;
         }
         break;
      }

      return var7;
   }

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   private void _U/* $VF was: 3U*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",34314>()) & (long)Constants.cl<"c",34315>();
      long var6 = (var2 ^ (long)Constants.cl<"c",34316>()) & (long)Constants.cl<"c",34317>();
      long var8 = (var2 ^ (long)Constants.cl<"c",34318>()) & (long)Constants.cl<"c",34319>();

      try {
         if (e<"ú">((long)Constants.cl<"c",34320>(), var2)) {
            return;
         }
      } catch (Exception var13) {
         throw a(var13);
      }

      try {
         Object[] var10004 = new Object[]{
            null,
            a<"q">((int)Constants.ci<"c",3817>(), (long)Constants.cl<"c",34321>() ^ var2),
            c<"g">((int)Constants.ci<"c",3818>(), (long)Constants.cl<"c",34322>() ^ var2)
         };
         var10004[0] = var6;
         BufferedImage var10 = e<"£">(var10004, (long)Constants.cl<"c",34323>(), var2);
         int var10000 = (int)Constants.ci<"c",3819>();
         class_1011 var11 = e<"£">(new Object[]{var4, var10}, (long)Constants.cl<"c",34324>(), var2);
         long var10001 = (long)Constants.cl<"c",34325>() ^ var2;
         e<"w">(
            e<"w">(e<"f">(this, (long)Constants.cl<"c",34326>(), var2), (long)Constants.cl<"c",34327>(), var2),
            e<"ú">((long)Constants.cl<"c",34328>(), var2),
            new class_1043(65::9, var11),
            (long)Constants.cl<"c",34329>(),
            var2
         );
         e<"¢">((boolean)c<"g">(var10000, var10001), (long)Constants.cl<"c",34330>(), var2);
      } catch (Exception var12) {
         e<"w">(var12, (long)Constants.cl<"c",34331>(), var2);
      }
   }

   @3T
   public void _/* $VF was: 6*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/65.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34332 ]
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 00b: astore 4
      // 00d: aload 0
      // 00e: aload 4
      // 010: ifnonnull 035
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34333 ]
      // 016: lload 2
      // 017: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34334 ]
      // 01f: lload 2
      // 020: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ifnonnull 034
      // 028: goto 02f
      // 02b: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02e: athrow
      // 02f: return
      // 030: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 033: athrow
      // 034: aload 0
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34335 ]
      // 038: lload 2
      // 039: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34336 ]
      // 041: lload 2
      // 042: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34337 ]
      // 04a: lload 2
      // 04b: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: istore 5
      // 052: aload 4
      // 054: ifnonnull 136
      // 057: iload 5
      // 059: ifne 12a
      // 05c: goto 063
      // 05f: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 062: athrow
      // 063: aload 0
      // 064: aload 4
      // 066: ifnonnull 12b
      // 069: goto 070
      // 06c: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06f: athrow
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34338 ]
      // 073: lload 2
      // 074: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ifeq 12a
      // 07c: goto 083
      // 07f: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 082: athrow
      // 083: aload 0
      // 084: aload 4
      // 086: ifnonnull 12b
      // 089: goto 090
      // 08c: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08f: athrow
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34339 ]
      // 093: lload 2
      // 094: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34340 ]
      // 09c: lload 2
      // 09d: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34341 ]
      // 0a5: lload 2
      // 0a6: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34342 ]
      // 0ae: lload 2
      // 0af: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ifeq 12a
      // 0b7: goto 0be
      // 0ba: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34343 ]
      // 0c2: lload 2
      // 0c3: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: new dev/krypton/6l
      // 0cb: dup
      // 0cc: aload 0
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34344 ]
      // 0d0: lload 2
      // 0d1: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34345 ]
      // 0d9: lload 2
      // 0da: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34346 ]
      // 0e2: lload 2
      // 0e3: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: aload 0
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34347 ]
      // 0ec: lload 2
      // 0ed: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34348 ]
      // 0f5: lload 2
      // 0f6: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34349 ]
      // 0fe: lload 2
      // 0ff: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34350 ]
      // 107: lload 2
      // 108: invokedynamic w (Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34351 ]
      // 110: lload 2
      // 111: invokedynamic £ (JJ)J bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: invokespecial dev/krypton/6l.<init> (Lnet/minecraft/class_243;DJ)V
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34352 ]
      // 11c: lload 2
      // 11d: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: pop
      // 123: goto 12a
      // 126: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 129: athrow
      // 12a: aload 0
      // 12b: iload 5
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34353 ]
      // 130: lload 2
      // 131: invokedynamic e (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: return
   }

   @3T
   public void _/* $VF was: 7*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/65.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34354 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34355 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34356 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34357 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34358 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34359 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34360 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34361 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34362 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34363 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34364 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34365 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34366 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34367 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34368 ]
      // 053: land
      // 054: lstore 16
      // 056: pop2
      // 057: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 05a: astore 18
      // 05c: aload 0
      // 05d: aload 18
      // 05f: ifnonnull 086
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34369 ]
      // 065: lload 2
      // 066: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34370 ]
      // 06e: lload 2
      // 06f: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifnull 0a7
      // 077: goto 07e
      // 07a: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07d: athrow
      // 07e: aload 0
      // 07f: goto 086
      // 082: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 085: athrow
      // 086: aload 18
      // 088: ifnonnull 0ad
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34371 ]
      // 08e: lload 2
      // 08f: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34372 ]
      // 097: lload 2
      // 098: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifnonnull 0ac
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a6: athrow
      // 0a7: return
      // 0a8: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: aload 18
      // 0af: ifnonnull 0e3
      // 0b2: lload 16
      // 0b4: bipush 1
      // 0b5: anewarray 494
      // 0b8: dup_x2
      // 0b9: dup_x2
      // 0ba: pop
      // 0bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0be: bipush 0
      // 0bf: swap
      // 0c0: aastore
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34373 ]
      // 0c4: lload 2
      // 0c5: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34374 ]
      // 0cd: lload 2
      // 0ce: invokedynamic ú (JJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ifne 0e2
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0dc: athrow
      // 0dd: return
      // 0de: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34375 ]
      // 0e6: lload 2
      // 0e7: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: lload 6
      // 0ee: bipush 1
      // 0ef: anewarray 494
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34376 ]
      // 0fe: lload 2
      // 0ff: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: d2f
      // 105: fstore 19
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34377 ]
      // 10a: lload 2
      // 10b: invokedynamic £ (JJ)J bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: lstore 20
      // 112: aload 0
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34378 ]
      // 116: lload 2
      // 117: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34379 ]
      // 11f: lload 2
      // 120: invokedynamic w (Ljava/lang/Object;JJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: bipush 1
      // 126: isub
      // 127: istore 22
      // 129: iload 22
      // 12b: iflt 18e
      // 12e: lload 20
      // 130: aload 0
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34380 ]
      // 134: lload 2
      // 135: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: iload 22
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34381 ]
      // 13f: lload 2
      // 140: invokedynamic w (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: checkcast dev/krypton/6l
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34382 ]
      // 14b: lload 2
      // 14c: invokedynamic f (Ljava/lang/Object;JJ)J bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: lsub
      // 152: l2f
      // 153: aload 18
      // 155: ifnonnull 1b5
      // 158: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 482 ]
      // 15b: fdiv
      // 15c: fload 19
      // 15e: fcmpl
      // 15f: ifle 186
      // 162: goto 169
      // 165: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 168: athrow
      // 169: aload 0
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34383 ]
      // 16d: lload 2
      // 16e: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: iload 22
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34384 ]
      // 178: lload 2
      // 179: invokedynamic w (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: pop
      // 17f: goto 186
      // 182: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 185: athrow
      // 186: iinc 22 -1
      // 189: aload 18
      // 18b: ifnull 129
      // 18e: aload 0
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34385 ]
      // 192: lload 2
      // 193: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: lload 6
      // 19a: bipush 1
      // 19b: anewarray 494
      // 19e: dup_x2
      // 19f: dup_x2
      // 1a0: pop
      // 1a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a4: bipush 0
      // 1a5: swap
      // 1a6: aastore
      // 1a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34386 ]
      // 1aa: lload 2
      // 1ab: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2118 ]
      // 1b3: ddiv
      // 1b4: d2f
      // 1b5: fstore 22
      // 1b7: aload 0
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34387 ]
      // 1bb: lload 2
      // 1bc: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34388 ]
      // 1c4: lload 2
      // 1c5: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/class_1060; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34389 ]
      // 1cd: lload 2
      // 1ce: invokedynamic ú (JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34390 ]
      // 1d6: lload 2
      // 1d7: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1044; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: astore 23
      // 1de: aload 23
      // 1e0: aload 18
      // 1e2: ifnonnull 1f1
      // 1e5: ifnull 1fd
      // 1e8: goto 1ef
      // 1eb: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ee: athrow
      // 1ef: aload 23
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34391 ]
      // 1f4: lload 2
      // 1f5: invokedynamic w (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTexture; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ifnonnull 202
      // 1fd: return
      // 1fe: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 201: athrow
      // 202: aload 0
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34392 ]
      // 206: lload 2
      // 207: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34393 ]
      // 20f: lload 2
      // 210: invokedynamic w (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: astore 24
      // 217: aload 24
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34394 ]
      // 21c: lload 2
      // 21d: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: ifeq 48a
      // 225: aload 24
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34395 ]
      // 22a: lload 2
      // 22b: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: checkcast dev/krypton/6l
      // 233: astore 25
      // 235: lload 20
      // 237: aload 25
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34396 ]
      // 23c: lload 2
      // 23d: invokedynamic f (Ljava/lang/Object;JJ)J bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: lsub
      // 243: l2f
      // 244: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 483 ]
      // 247: fdiv
      // 248: fstore 26
      // 24a: fload 26
      // 24c: fload 19
      // 24e: fdiv
      // 24f: fstore 27
      // 251: fload 27
      // 253: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 484 ]
      // 256: fmul
      // 257: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 485 ]
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34397 ]
      // 25d: lload 2
      // 25e: invokedynamic £ (FFJJ)F bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: fload 22
      // 265: fmul
      // 266: fstore 28
      // 268: aload 0
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34398 ]
      // 26c: lload 2
      // 26d: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: lload 8
      // 274: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34399 ]
      // 277: lload 2
      // 278: invokedynamic w (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: aload 18
      // 27f: ifnonnull 2c1
      // 282: ifeq 2bb
      // 285: goto 28c
      // 288: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 28b: athrow
      // 28c: fload 27
      // 28e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 486 ]
      // 291: aload 18
      // 293: ifnonnull 2c0
      // 296: goto 29d
      // 299: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 29c: athrow
      // 29d: fcmpl
      // 29e: ifle 2bb
      // 2a1: goto 2a8
      // 2a4: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a7: athrow
      // 2a8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 487 ]
      // 2ab: fload 27
      // 2ad: fsub
      // 2ae: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 488 ]
      // 2b1: fdiv
      // 2b2: fstore 29
      // 2b4: fload 28
      // 2b6: fload 29
      // 2b8: fmul
      // 2b9: fstore 28
      // 2bb: fload 28
      // 2bd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 489 ]
      // 2c0: fcmpg
      // 2c1: aload 18
      // 2c3: ifnonnull 2f5
      // 2c6: ifgt 2d3
      // 2c9: goto 2d0
      // 2cc: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2cf: athrow
      // 2d0: goto 217
      // 2d3: aload 0
      // 2d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34400 ]
      // 2d7: lload 2
      // 2d8: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: lload 14
      // 2df: bipush 1
      // 2e0: anewarray 494
      // 2e3: dup_x2
      // 2e4: dup_x2
      // 2e5: pop
      // 2e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e9: bipush 0
      // 2ea: swap
      // 2eb: aastore
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34401 ]
      // 2ef: lload 2
      // 2f0: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: istore 29
      // 2f7: aload 18
      // 2f9: iload 29
      // 2fb: istore 30
      // 2fd: ifnonnull 347
      // 300: aload 0
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34402 ]
      // 304: lload 2
      // 305: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: lload 8
      // 30c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34403 ]
      // 30f: lload 2
      // 310: invokedynamic w (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: ifeq 32c
      // 318: goto 31f
      // 31b: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 31e: athrow
      // 31f: iload 29
      // 321: i2f
      // 322: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 490 ]
      // 325: fload 27
      // 327: fsub
      // 328: fmul
      // 329: f2i
      // 32a: istore 30
      // 32c: iload 30
      // 32e: bipush 0
      // 32f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3820 ]
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34404 ]
      // 335: lload 2
      // 336: lxor
      // 337: invokedynamic g (IJ)I bsm=dev/krypton/65.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34405 ]
      // 33f: lload 2
      // 340: invokedynamic £ (IIIJJ)I bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: istore 30
      // 347: iload 30
      // 349: ifgt 353
      // 34c: goto 217
      // 34f: invokestatic dev/krypton/65.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 352: athrow
      // 353: aload 0
      // 354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34406 ]
      // 357: lload 2
      // 358: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: iload 30
      // 35f: lload 4
      // 361: bipush 1
      // 362: bipush 3
      // 363: anewarray 494
      // 366: dup_x1
      // 367: swap
      // 368: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36b: bipush 2
      // 36c: swap
      // 36d: aastore
      // 36e: dup_x2
      // 36f: dup_x2
      // 370: pop
      // 371: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 374: bipush 1
      // 375: swap
      // 376: aastore
      // 377: dup_x1
      // 378: swap
      // 379: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 37c: bipush 0
      // 37d: swap
      // 37e: aastore
      // 37f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34407 ]
      // 382: lload 2
      // 383: invokedynamic £ (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: lload 12
      // 38a: bipush 2
      // 38b: anewarray 494
      // 38e: dup_x2
      // 38f: dup_x2
      // 390: pop
      // 391: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 394: bipush 1
      // 395: swap
      // 396: aastore
      // 397: dup_x1
      // 398: swap
      // 399: bipush 0
      // 39a: swap
      // 39b: aastore
      // 39c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34408 ]
      // 39f: lload 2
      // 3a0: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: astore 31
      // 3a7: aload 18
      // 3a9: aload 25
      // 3ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34409 ]
      // 3ae: lload 2
      // 3af: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34410 ]
      // 3b7: lload 2
      // 3b8: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: dstore 32
      // 3bf: aload 25
      // 3c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34411 ]
      // 3c4: lload 2
      // 3c5: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34412 ]
      // 3cd: lload 2
      // 3ce: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: aload 25
      // 3d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34413 ]
      // 3d8: lload 2
      // 3d9: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: dsub
      // 3df: dstore 34
      // 3e1: aload 25
      // 3e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34414 ]
      // 3e6: lload 2
      // 3e7: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34415 ]
      // 3ef: lload 2
      // 3f0: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: dstore 36
      // 3f7: aload 0
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34416 ]
      // 3fb: lload 2
      // 3fc: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: lload 6
      // 403: bipush 1
      // 404: anewarray 494
      // 407: dup_x2
      // 408: dup_x2
      // 409: pop
      // 40a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40d: bipush 0
      // 40e: swap
      // 40f: aastore
      // 410: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34417 ]
      // 413: lload 2
      // 414: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 419: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34418 ]
      // 41c: lload 2
      // 41d: invokedynamic £ (DJJ)D bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: d2f
      // 423: fload 26
      // 425: fmul
      // 426: fstore 38
      // 428: aload 0
      // 429: aload 23
      // 42b: dload 32
      // 42d: dload 34
      // 42f: dload 36
      // 431: fload 28
      // 433: fload 38
      // 435: aload 31
      // 437: lload 10
      // 439: bipush 8
      // 43b: anewarray 494
      // 43e: dup_x2
      // 43f: dup_x2
      // 440: pop
      // 441: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 444: bipush 7
      // 446: swap
      // 447: aastore
      // 448: dup_x1
      // 449: swap
      // 44a: bipush 6
      // 44c: swap
      // 44d: aastore
      // 44e: dup_x1
      // 44f: swap
      // 450: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 453: bipush 5
      // 454: swap
      // 455: aastore
      // 456: dup_x1
      // 457: swap
      // 458: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 45b: bipush 4
      // 45c: swap
      // 45d: aastore
      // 45e: dup_x2
      // 45f: dup_x2
      // 460: pop
      // 461: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 464: bipush 3
      // 465: swap
      // 466: aastore
      // 467: dup_x2
      // 468: dup_x2
      // 469: pop
      // 46a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 46d: bipush 2
      // 46e: swap
      // 46f: aastore
      // 470: dup_x2
      // 471: dup_x2
      // 472: pop
      // 473: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 476: bipush 1
      // 477: swap
      // 478: aastore
      // 479: dup_x1
      // 47a: swap
      // 47b: bipush 0
      // 47c: swap
      // 47d: aastore
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34419 ]
      // 481: lload 2
      // 482: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/65.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: ifnull 217
      // 48a: return
   }

   private void _u/* $VF was: 9u*/(Object[] var1) {
      2l var8 = (2l)var1[6];
      float var9 = (Float)var1[5];
      double var2 = (Double)var1[1];
      double var6 = (Double)var1[3];
      float var13 = (Float)var1[4];
      long var11 = (Long)var1[7];
      double var4 = (Double)var1[2];
      class_1044 var10 = (class_1044)var1[0];
      var11 = b ^ var11;
      long var14 = (var11 ^ (long)Constants.cl<"c",34420>()) & (long)Constants.cl<"c",34421>();
      long var16 = (var11 ^ (long)Constants.cl<"c",34422>()) & (long)Constants.cl<"c",34423>();
      long var18 = (var11 ^ (long)Constants.cl<"c",34424>()) & (long)Constants.cl<"c",34425>();
      long var20 = (var11 ^ (long)Constants.cl<"c",34426>()) & (long)Constants.cl<"c",34427>();
      long var22 = (var11 ^ (long)Constants.cl<"c",34428>()) & (long)Constants.cl<"c",34429>();
      long var24 = (var11 ^ (long)Constants.cl<"c",34430>()) & (long)Constants.cl<"c",34431>();
      long var26 = (var11 ^ (long)Constants.cl<"c",34432>()) & (long)Constants.cl<"c",34433>();
      long var28 = (var11 ^ (long)Constants.cl<"c",34434>()) & (long)Constants.cl<"c",34435>();
      long var30 = (var11 ^ (long)Constants.cl<"c",34436>()) & (long)Constants.cl<"c",34437>();
      long var32 = (var11 ^ (long)Constants.cl<"c",34438>()) & (long)Constants.cl<"c",34439>();
      long var34 = (var11 ^ (long)Constants.cl<"c",34440>()) & (long)Constants.cl<"c",34441>();
      long var36 = (var11 ^ (long)Constants.cl<"c",34442>()) & (long)Constants.cl<"c",34443>();
      long var38 = (var11 ^ (long)Constants.cl<"c",34444>()) & (long)Constants.cl<"c",34445>();
      long var40 = (var11 ^ (long)Constants.cl<"c",34446>()) & (long)Constants.cl<"c",34447>();
      float var42 = (float)e<"£">(var9, (long)Constants.cl<"c",34448>(), var11);
      float var43 = (float)e<"£">(var9, (long)Constants.cl<"c",34449>(), var11);
      float var10005 = -var13;
      float var10006 = -var13;
      Object[] var10010 = new Object[]{null, null, null, null, null, null, null, var43};
      var10010[6] = var42;
      var10010[5] = var10006;
      var10010[4] = var10005;
      var10010[3] = var6;
      var10010[2] = var2;
      var10010[1] = 0;
      var10010[0] = var28;
      e<"w">(this, var10010, (long)Constants.cl<"c",34450>(), var11);
      var10006 = -var13;
      var10010 = new Object[]{null, null, null, null, null, null, null, var43};
      var10010[6] = var42;
      var10010[5] = var10006;
      var10010[4] = var13;
      var10010[3] = var6;
      var10010[2] = var2;
      var10010[1] = 1;
      var10010[0] = var28;
      e<"w">(this, var10010, (long)Constants.cl<"c",34451>(), var11);
      var10010 = new Object[]{null, null, null, null, null, null, null, var43};
      var10010[6] = var42;
      var10010[5] = var13;
      var10010[4] = var13;
      var10010[3] = var6;
      var10010[2] = var2;
      var10010[1] = 2;
      var10010[0] = var28;
      e<"w">(this, var10010, (long)Constants.cl<"c",34452>(), var11);
      var10005 = -var13;
      var10010 = new Object[]{null, null, null, null, null, null, null, var43};
      var10010[6] = var42;
      var10010[5] = var13;
      var10010[4] = var10005;
      var10010[3] = var6;
      var10010[2] = var2;
      var10010[1] = 3;
      var10010[0] = var28;
      e<"w">(this, var10010, (long)Constants.cl<"c",34453>(), var11);
      9s var44 = e<"f">(this, (long)Constants.cl<"c",34454>(), var11);
      e<"w">(var44, new Object[]{var30}, (long)Constants.cl<"c",34455>(), var11);
      Object[] var63 = new Object[]{null, null, c<"g">((int)Constants.ci<"c",3821>(), (long)Constants.cl<"c",34456>() ^ var11)};
      var63[1] = var40;
      var63[0] = 4;
      e<"w">(var44, var63, (long)Constants.cl<"c",34457>(), var11);
      double var10001 = e<"f">(this, (long)Constants.cl<"c",34458>(), var11)[0];
      double var10003 = e<"f">(this, (long)Constants.cl<"c",34459>(), var11)[0];
      Object[] var69 = new Object[]{null, null, null, var18};
      var69[2] = var10003;
      var69[1] = var4;
      var69[0] = var10001;
      9s var10000 = e<"w">(var44, var69, (long)Constants.cl<"c",34460>(), var11);
      float var10002 = (float)Constants.cf<"c",491>();
      Object[] var64 = new Object[]{null, null, (float)Constants.cf<"c",492>()};
      var64[1] = var10002;
      var64[0] = var20;
      int var45 = e<"w">(
         e<"w">(e<"w">(var10000, var64, (long)Constants.cl<"c",34461>(), var11), new Object[]{var8, var32}, (long)Constants.cl<"c",34462>(), var11),
         new Object[]{var14},
         (long)Constants.cl<"c",34463>(),
         var11
      );
      var10001 = e<"f">(this, (long)Constants.cl<"c",34464>(), var11)[1];
      var10003 = e<"f">(this, (long)Constants.cl<"c",34465>(), var11)[1];
      Object[] var70 = new Object[]{null, null, null, var18};
      var70[2] = var10003;
      var70[1] = var4;
      var70[0] = var10001;
      var10000 = e<"w">(var44, var70, (long)Constants.cl<"c",34466>(), var11);
      var10002 = (float)Constants.cf<"c",493>();
      Object[] var65 = new Object[]{null, null, (float)Constants.cf<"c",494>()};
      var65[1] = var10002;
      var65[0] = var20;
      int var46 = e<"w">(
         e<"w">(e<"w">(var10000, var65, (long)Constants.cl<"c",34467>(), var11), new Object[]{var8, var32}, (long)Constants.cl<"c",34468>(), var11),
         new Object[]{var14},
         (long)Constants.cl<"c",34469>(),
         var11
      );
      var10001 = e<"f">(this, (long)Constants.cl<"c",34470>(), var11)[2];
      var10003 = e<"f">(this, (long)Constants.cl<"c",34471>(), var11)[2];
      Object[] var71 = new Object[]{null, null, null, var18};
      var71[2] = var10003;
      var71[1] = var4;
      var71[0] = var10001;
      var10000 = e<"w">(var44, var71, (long)Constants.cl<"c",34472>(), var11);
      var10002 = (float)Constants.cf<"c",495>();
      Object[] var66 = new Object[]{null, null, (float)Constants.cf<"c",496>()};
      var66[1] = var10002;
      var66[0] = var20;
      int var47 = e<"w">(
         e<"w">(e<"w">(var10000, var66, (long)Constants.cl<"c",34473>(), var11), new Object[]{var8, var32}, (long)Constants.cl<"c",34474>(), var11),
         new Object[]{var14},
         (long)Constants.cl<"c",34475>(),
         var11
      );
      var10001 = e<"f">(this, (long)Constants.cl<"c",34476>(), var11)[3];
      var10003 = e<"f">(this, (long)Constants.cl<"c",34477>(), var11)[3];
      Object[] var72 = new Object[]{null, null, null, var18};
      var72[2] = var10003;
      var72[1] = var4;
      var72[0] = var10001;
      var10000 = e<"w">(var44, var72, (long)Constants.cl<"c",34478>(), var11);
      var10002 = (float)Constants.cf<"c",497>();
      Object[] var67 = new Object[]{null, null, (float)Constants.cf<"c",498>()};
      var67[1] = var10002;
      var67[0] = var20;
      int var48 = e<"w">(
         e<"w">(e<"w">(var10000, var67, (long)Constants.cl<"c",34479>(), var11), new Object[]{var8, var32}, (long)Constants.cl<"c",34480>(), var11),
         new Object[]{var14},
         (long)Constants.cl<"c",34481>(),
         var11
      );
      Object[] var10007 = new Object[]{null, null, null, null, var48};
      var10007[3] = var34;
      var10007[2] = var47;
      var10007[1] = var46;
      var10007[0] = var45;
      e<"w">(var44, var10007, (long)Constants.cl<"c",34482>(), var11);
      e<"w">(
         e<"w">(
            e<"w">(
               e<"w">(
                  e<"w">(
                     e<"£">(new Object[]{var16}, (long)Constants.cl<"c",34483>(), var11),
                     new Object[]{var36, e<"w">(e<"f">(this, (long)Constants.cl<"c",34484>(), var11), (long)Constants.cl<"c",34485>(), var11)},
                     (long)Constants.cl<"c",34486>(),
                     var11
                  ),
                  new Object[]{var22, e<"ú">((long)Constants.cl<"c",34487>(), var11)},
                  (long)Constants.cl<"c",34488>(),
                  var11
               ),
               new Object[]{var38, var44},
               (long)Constants.cl<"c",34489>(),
               var11
            ),
            new Object[]{
               var26,
               a<"q">((int)Constants.ci<"c",3822>(), (long)Constants.cl<"c",34490>() ^ var11),
               e<"w">(var10, (long)Constants.cl<"c",34491>(), var11),
               e<"w">(var10, (long)Constants.cl<"c",34492>(), var11)
            },
            (long)Constants.cl<"c",34493>(),
            var11
         ),
         new Object[]{var24},
         (long)Constants.cl<"c",34494>(),
         var11
      );
   }

   private void _v/* $VF was: 2v*/(Object[] var1) {
      double var4 = (Double)var1[2];
      long var11 = (Long)var1[0];
      int var3 = (Integer)var1[1];
      double var6 = (Double)var1[3];
      float var9 = (Float)var1[5];
      float var2 = (Float)var1[6];
      float var10 = (Float)var1[4];
      float var8 = (Float)var1[7];
      var11 = b ^ var11;
      e<"f">(this, (long)Constants.cl<"c",34495>(), var11)[var3] = var4 + var10 * var2 - var9 * var8;
      e<"f">(this, (long)Constants.cl<"c",34496>(), var11)[var3] = var6 + var10 * var8 + var9 * var2;
   }

   private static String _/* $VF was: 9*/(long var0) {
      var0 = b ^ var0;
      return a<"q">((int)Constants.ci<"c",3823>(), (long)Constants.cl<"c",34497>() ^ var0);
   }

   static {
      a.b804821ee8d998c32.a.init(65.class, 147);
      long var20 = b ^ 120388689854592L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "åùyá'\u0019Ãn\u0096\u0003\u0099ÿ\u0093]©\u0089pCµ\u0093ôc\u0095\u009fÕt\u008f\u00adþ\u007fÄí¸\u0088\u001fÇÚ/L\u0083\u0010XÕÀÏy\u009b/\u0018ÿ\u008eÔ&\u0087¯\u0003\u0084 \u008eýåL\u0019\u001bÎ'\u0000\u009eµØr\u0095þæÐÇ8&¼çDÑ»]§[\u001f;\u001b÷\u0010\u001c.Û)K¿d\u000e5IÃÒX`\u008dJ\u0010OQî ì¹oh2\u0092\u001dv\u0097\u008a\u001eÅ";
      int var17 = "åùyá'\u0019Ãn\u0096\u0003\u0099ÿ\u0093]©\u0089pCµ\u0093ôc\u0095\u009fÕt\u008f\u00adþ\u007fÄí¸\u0088\u001fÇÚ/L\u0083\u0010XÕÀÏy\u009b/\u0018ÿ\u008eÔ&\u0087¯\u0003\u0084 \u008eýåL\u0019\u001bÎ'\u0000\u009eµØr\u0095þæÐÇ8&¼çDÑ»]§[\u001f;\u001b÷\u0010\u001c.Û)K¿d\u000e5IÃÒX`\u008dJ\u0010OQî ì¹oh2\u0092\u001dv\u0097\u008a\u001eÅ"
         .length();
      char var14 = '(';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     c = var18;
                     d = new String[7];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "å_\u0017\"À\u008b#G\u009dt\u00adRû[eÿp~\u001cÃÆ¢Ñ\u001b\u000büó\u009b\u008f¹\u00ad|Í;\u008cÕùt«ÈÖbCÇFãq¨\u0097\u008eÖqª\u000bÖÎÍíe\u0098\u009d<hÇÓædþÛaü\u0019´\rØ\u000fÓ\u009cD\u0007W\\\u0014}cã^3\u000eã\u009c\u0018xè\u0084{";
                     int var5 = "å_\u0017\"À\u008b#G\u009dt\u00adRû[eÿp~\u001cÃÆ¢Ñ\u001b\u000büó\u009b\u008f¹\u00ad|Í;\u008cÕùt«ÈÖbCÇFãq¨\u0097\u008eÖqª\u000bÖÎÍíe\u0098\u009d<hÇÓædþÛaü\u0019´\rØ\u000fÓ\u009cD\u0007W\\\u0014}cã^3\u000eã\u009c\u0018xè\u0084{"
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
                                    j = new Integer[14];
                                    2 = e<"£">(
                                       a<"q">(21275, 1000422968355743782L ^ var20), a<"q">(13995, 5468301119350476180L ^ var20), -5549008598716940865L, var20
                                    );
                                    e<"¢">((boolean)c<"g">(8938, 2351489455748626907L ^ var20), -5550573635293709595L, var20);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¡\u0085Q\u001eÙ;\u009d@äZÿi\u009f[|%";
                                 var5 = "¡\u0085Q\u001eÙ;\u009d@äZÿi\u009f[|%".length();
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

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "F\u001bà\u001a\u008a}\u0011tÉ\u00177*8õ¬\u0003öW¯ëì.\u0019`eûý\u0096\u0004\u009e\f\u000f0+D\u009d´Q\u0091H2\u00182uÖ\u001aU}êÜ\u0003;í\u00007³\u0015ÔË¥Ñ£äy¾\u0080ñ\u000ftÛÖYï½Ì>\u0097_Ímú";
                  var17 = "F\u001bà\u001a\u008a}\u0011tÉ\u00177*8õ¬\u0003öW¯ëì.\u0019`eûý\u0096\u0004\u009e\f\u000f0+D\u009d´Q\u0091H2\u00182uÖ\u001aU}êÜ\u0003;í\u00007³\u0015ÔË¥Ñ£äy¾\u0080ñ\u000ftÛÖYï½Ì>\u0097_Ímú"
                     .length();
                  var14 = ' ';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",3824>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34498>()) ^ (int)Constants.ci<"c",3825>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",20157>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",20158>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",20159>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",20160>());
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
            (String)Constants.cs<"c",20161>() + (String)Constants.cs<"c",20162>() + var1 + (String)Constants.cs<"c",20163>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34499>()) ^ (int)Constants.ci<"c",3826>();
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
                  Cipher.getInstance((String)Constants.cs<"c",20164>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",20165>()),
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
            throw new RuntimeException((String)Constants.cs<"c",20166>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3827>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3828>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3829>()) << 8
            | var10[7] & (int)Constants.ci<"c",3830>();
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
            (String)Constants.cs<"c",20167>() + (String)Constants.cs<"c",20168>() + var1 + (String)Constants.cs<"c",20169>() + var2.toString(), var5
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
               case 0 -> 20;
               case 1 -> 18;
               case 2 -> 3;
               case 3 -> 15;
               case 4 -> 50;
               case 5 -> 29;
               case 6 -> 55;
               case 7 -> 0;
               case 8 -> 41;
               case 9 -> 26;
               case 10 -> 12;
               case 11 -> 40;
               case 12 -> 13;
               case 13 -> 48;
               case 14 -> 16;
               case 15 -> 63;
               case 16 -> 47;
               case 17 -> 46;
               case 18 -> 45;
               case 19 -> 23;
               case 20 -> 31;
               case 21 -> 56;
               case 22 -> 32;
               case 23 -> 61;
               case 24 -> 14;
               case 25 -> 5;
               case 26 -> 17;
               case 27 -> 60;
               case 28 -> 36;
               case 29 -> 2;
               case 30 -> 33;
               case 31 -> 57;
               case 32 -> 22;
               case 33 -> 39;
               case 34 -> 53;
               case 35 -> 62;
               case 36 -> 25;
               case 37 -> 8;
               case 38 -> 10;
               case 39 -> 59;
               case 40 -> 52;
               case 41 -> 38;
               case 42 -> 49;
               case 43 -> 28;
               case 44 -> 51;
               case 45 -> 43;
               case 46 -> 4;
               case 47 -> 9;
               case 48 -> 30;
               case 49 -> 24;
               case 50 -> 58;
               case 51 -> 21;
               case 52 -> 44;
               case 53 -> 6;
               case 54 -> 35;
               case 55 -> 42;
               case 56 -> 34;
               case 57 -> 11;
               case 58 -> 37;
               case 59 -> 54;
               case 60 -> 1;
               case 61 -> 27;
               case 62 -> 7;
               default -> 19;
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
      o[0] = (String)Constants.cs<"c",20170>();
      var10000[1] = (String)Constants.cs<"c",20171>();
      var10000[2] = (String)Constants.cs<"c",20172>();
      var10000[3] = (String)Constants.cs<"c",20173>();
      var10000[4] = (String)Constants.cs<"c",20174>();
      var10000[5] = (String)Constants.cs<"c",20175>();
      var10000[6] = (String)Constants.cs<"c",20176>();
      var10000[7] = (String)Constants.cs<"c",20177>();
      var10000[8] = void.class;
      p[8] = (String)Constants.cs<"c",20178>();
      var10000[9] = (String)Constants.cs<"c",20179>();
      var10000[10] = double.class;
      p[10] = (String)Constants.cs<"c",20180>();
      var10000[11] = (String)Constants.cs<"c",20181>();
      var10000[12] = (String)Constants.cs<"c",20182>();
      var10000[13] = (String)Constants.cs<"c",20183>();
      var10000[14] = (String)Constants.cs<"c",20184>();
      var10000[15] = (String)Constants.cs<"c",20185>();
      var10000[16] = (String)Constants.cs<"c",20186>();
      var10000[17] = (String)Constants.cs<"c",20187>();
      var10000[18] = (String)Constants.cs<"c",20188>();
      var10000[19] = (String)Constants.cs<"c",20189>();
      var10000[20] = (String)Constants.cs<"c",20190>();
      var10000[21] = (String)Constants.cs<"c",20191>();
      var10000[22] = (String)Constants.cs<"c",20192>();
      var10000[23] = (String)Constants.cs<"c",20193>();
      var10000[24] = (String)Constants.cs<"c",20194>();
      var10000[25] = (String)Constants.cs<"c",20195>();
      var10000[26] = (String)Constants.cs<"c",20196>();
      var10000[27] = (String)Constants.cs<"c",20197>();
      var10000[28] = (String)Constants.cs<"c",20198>();
      var10000[29] = int.class;
      p[29] = (String)Constants.cs<"c",20199>();
      var10000[30] = (String)Constants.cs<"c",20200>();
      var10000[31] = boolean.class;
      p[31] = (String)Constants.cs<"c",20201>();
      var10000[32] = (String)Constants.cs<"c",20202>();
      var10000[33] = (String)Constants.cs<"c",20203>();
      var10000[34] = (String)Constants.cs<"c",20204>();
      var10000[35] = (String)Constants.cs<"c",20205>();
      var10000[36] = (String)Constants.cs<"c",20206>();
      var10000[37] = (String)Constants.cs<"c",20207>();
      var10000[38] = (String)Constants.cs<"c",20208>();
      var10000[39] = (String)Constants.cs<"c",20209>();
      var10000[40] = (String)Constants.cs<"c",20210>();
      var10000[41] = (String)Constants.cs<"c",20211>();
      var10000[42] = long.class;
      p[42] = (String)Constants.cs<"c",20212>();
      var10000[43] = (String)Constants.cs<"c",20213>();
      var10000[44] = (String)Constants.cs<"c",20214>();
      var10000[45] = (String)Constants.cs<"c",20215>();
      var10000[46] = (String)Constants.cs<"c",20216>();
      var10000[47] = (String)Constants.cs<"c",20217>();
      var10000[48] = (String)Constants.cs<"c",20218>();
      var10000[49] = (String)Constants.cs<"c",20219>();
      var10000[50] = (String)Constants.cs<"c",20220>();
      var10000[51] = (String)Constants.cs<"c",20221>();
      var10000[52] = (String)Constants.cs<"c",20222>();
      var10000[53] = (String)Constants.cs<"c",20223>();
      var10000[54] = (String)Constants.cs<"c",20224>();
      var10000[55] = (String)Constants.cs<"c",20225>();
      var10000[56] = (String)Constants.cs<"c",20226>();
      var10000[57] = (String)Constants.cs<"c",20227>();
      var10000[58] = (String)Constants.cs<"c",20228>();
      var10000[59] = float.class;
      p[59] = (String)Constants.cs<"c",20229>();
      var10000[60] = char.class;
      p[60] = (String)Constants.cs<"c",20230>();
      var10000[61] = (String)Constants.cs<"c",20231>();
      var10000[62] = (String)Constants.cs<"c",20232>();
      var10000[63] = (String)Constants.cs<"c",20233>();
      var10000[64] = (String)Constants.cs<"c",20234>();
      var10000[65] = (String)Constants.cs<"c",20235>();
      var10000[66] = (String)Constants.cs<"c",20236>();
      var10000[67] = (String)Constants.cs<"c",20237>();
      var10000[68] = (String)Constants.cs<"c",20238>();
      var10000[69] = (String)Constants.cs<"c",20239>();
      var10000[70] = (String)Constants.cs<"c",20240>();
      var10000[71] = (String)Constants.cs<"c",20241>();
      var10000[72] = (String)Constants.cs<"c",20242>();
      var10000[73] = (String)Constants.cs<"c",20243>();
      var10000[74] = (String)Constants.cs<"c",20244>();
      var10000[75] = (String)Constants.cs<"c",20245>();
      var10000[76] = (String)Constants.cs<"c",20246>();
      var10000[77] = (String)Constants.cs<"c",20247>();
      var10000[78] = (String)Constants.cs<"c",20248>();
      var10000[79] = (String)Constants.cs<"c",20249>();
      var10000[80] = (String)Constants.cs<"c",20250>();
      var10000[81] = (String)Constants.cs<"c",20251>();
      var10000[82] = (String)Constants.cs<"c",20252>();
      var10000[83] = (String)Constants.cs<"c",20253>();
      var10000[84] = (String)Constants.cs<"c",20254>();
      var10000[85] = (String)Constants.cs<"c",20255>();
      var10000[86] = (String)Constants.cs<"c",20256>();
      var10000[87] = (String)Constants.cs<"c",20257>();
      var10000[88] = (String)Constants.cs<"c",20258>();
      var10000[89] = (String)Constants.cs<"c",20259>();
      var10000[90] = (String)Constants.cs<"c",20260>();
      var10000[91] = (String)Constants.cs<"c",20261>();
      var10000[92] = (String)Constants.cs<"c",20262>();
      var10000[93] = (String)Constants.cs<"c",20263>();
      var10000[94] = (String)Constants.cs<"c",20264>();
      var10000[95] = (String)Constants.cs<"c",20265>();
      var10000[96] = (String)Constants.cs<"c",20266>();
      var10000[97] = (String)Constants.cs<"c",20267>();
      var10000[98] = (String)Constants.cs<"c",20268>();
      var10000[99] = (String)Constants.cs<"c",20269>();
      var10000[100] = (String)Constants.cs<"c",20270>();
      var10000[101] = (String)Constants.cs<"c",20271>();
      var10000[102] = (String)Constants.cs<"c",20272>();
      var10000[103] = (String)Constants.cs<"c",20273>();
      var10000[104] = (String)Constants.cs<"c",20274>();
      var10000[105] = (String)Constants.cs<"c",20275>();
      var10000[106] = (String)Constants.cs<"c",20276>();
      var10000[107] = (String)Constants.cs<"c",20277>();
      var10000[108] = (String)Constants.cs<"c",20278>();
      var10000[109] = (String)Constants.cs<"c",20279>();
      var10000[110] = (String)Constants.cs<"c",20280>();
      var10000[111] = (String)Constants.cs<"c",20281>();
      var10000[112] = (String)Constants.cs<"c",20282>();
      var10000[113] = (String)Constants.cs<"c",20283>();
      var10000[114] = (String)Constants.cs<"c",20284>();
      var10000[115] = (String)Constants.cs<"c",20285>();
      var10000[116] = (String)Constants.cs<"c",20286>();
      var10000[117] = (String)Constants.cs<"c",20287>();
      var10000[118] = (String)Constants.cs<"c",20288>();
      var10000[119] = (String)Constants.cs<"c",20289>();
      var10000[120] = (String)Constants.cs<"c",20290>();
      var10000[121] = (String)Constants.cs<"c",20291>();
      var10000[122] = (String)Constants.cs<"c",20292>();
      var10000[123] = (String)Constants.cs<"c",20293>();
      var10000[124] = (String)Constants.cs<"c",20294>();
      var10000[125] = (String)Constants.cs<"c",20295>();
      var10000[126] = (String)Constants.cs<"c",20296>();
      var10000[127] = (String)Constants.cs<"c",20297>();
      var10000[128] = (String)Constants.cs<"c",20298>();
      var10000[129] = (String)Constants.cs<"c",20299>();
      var10000[130] = (String)Constants.cs<"c",20300>();
      var10000[131] = (String)Constants.cs<"c",20301>();
      var10000[132] = (String)Constants.cs<"c",20302>();
      var10000[133] = (String)Constants.cs<"c",20303>();
      var10000[134] = (String)Constants.cs<"c",20304>();
      var10000[135] = (String)Constants.cs<"c",20305>();
      var10000[136] = (String)Constants.cs<"c",20306>();
      var10000[137] = (String)Constants.cs<"c",20307>();
      var10000[138] = (String)Constants.cs<"c",20308>();
      var10000[139] = (String)Constants.cs<"c",20309>();
      var10000[140] = (String)Constants.cs<"c",20310>();
      var10000[141] = (String)Constants.cs<"c",20311>();
      var10000[142] = (String)Constants.cs<"c",20312>();
      var10000[143] = (String)Constants.cs<"c",20313>();
      var10000[144] = (String)Constants.cs<"c",20314>();
      var10000[145] = (String)Constants.cs<"c",20315>();
      var10000[146] = (String)Constants.cs<"c",20316>();
      var10000[147] = (String)Constants.cs<"c",20317>();
      var10000[148] = (String)Constants.cs<"c",20318>();
      var10000[149] = (String)Constants.cs<"c",20319>();
      var10000[150] = (String)Constants.cs<"c",20320>();
      var10000[151] = (String)Constants.cs<"c",20321>();
      var10000[152] = (String)Constants.cs<"c",20322>();
      var10000[153] = (String)Constants.cs<"c",20323>();
      var10000[154] = (String)Constants.cs<"c",20324>();
      var10000[155] = (String)Constants.cs<"c",20325>();
      var10000[156] = (String)Constants.cs<"c",20326>();
      var10000[157] = (String)Constants.cs<"c",20327>();
      var10000[158] = (String)Constants.cs<"c",20328>();
      var10000[159] = (String)Constants.cs<"c",20329>();
      var10000[160] = (String)Constants.cs<"c",20330>();
      var10000[161] = (String)Constants.cs<"c",20331>();
      var10000[162] = (String)Constants.cs<"c",20332>();
      var10000[163] = (String)Constants.cs<"c",20333>();
      var10000[164] = (String)Constants.cs<"c",20334>();
      var10000[165] = (String)Constants.cs<"c",20335>();
      var10000[166] = (String)Constants.cs<"c",20336>();
      var10000[167] = (String)Constants.cs<"c",20337>();
      var10000[168] = (String)Constants.cs<"c",20338>();
      var10000[169] = (String)Constants.cs<"c",20339>();
      var10000[170] = (String)Constants.cs<"c",20340>();
      var10000[171] = (String)Constants.cs<"c",20341>();
      var10000[172] = (String)Constants.cs<"c",20342>();
      var10000[173] = (String)Constants.cs<"c",20343>();
      var10000[174] = (String)Constants.cs<"c",20344>();
      var10000[175] = (String)Constants.cs<"c",20345>();
      var10000[176] = (String)Constants.cs<"c",20346>();
      var10000[177] = (String)Constants.cs<"c",20347>();
      var10000[178] = (String)Constants.cs<"c",20348>();
      var10000[179] = (String)Constants.cs<"c",20349>();
      var10000[180] = (String)Constants.cs<"c",20350>();
      var10000[181] = (String)Constants.cs<"c",20351>();
      var10000[182] = (String)Constants.cs<"c",20352>();
      var10000[183] = (String)Constants.cs<"c",20353>();
      var10000[184] = (String)Constants.cs<"c",20354>();
      var10000[185] = (String)Constants.cs<"c",20355>();
      var10000[186] = (String)Constants.cs<"c",20356>();
      var10000[187] = (String)Constants.cs<"c",20357>();
      var10000[188] = (String)Constants.cs<"c",20358>();
      var10000[189] = (String)Constants.cs<"c",20359>();
      var10000[190] = (String)Constants.cs<"c",20360>();
      var10000[191] = (String)Constants.cs<"c",20361>();
      var10000[192] = (String)Constants.cs<"c",20362>();
      var10000[193] = (String)Constants.cs<"c",20363>();
      var10000[194] = (String)Constants.cs<"c",20364>();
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

            if (var12.getName().equals((String)Constants.cs<"c",20365>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",20366>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",34500>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20367>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34501>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20368>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",20369>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",20370>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34502>(), 0L);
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
         if (var8 != 'f' && var8 != 'e' && var8 != 250 && var8 != 162) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 163) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",20371>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",20372>()))
            .append((String)Constants.cs<"c",20373>())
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
            (String)Constants.cs<"c",20374>() + (String)Constants.cs<"c",20375>() + var1 + (String)Constants.cs<"c",20376>() + var2.toString(), var5
         );
      }
   }
}
