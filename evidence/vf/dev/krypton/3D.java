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

public class 3D implements 4r {
   private final 4j 7;
   private final 4d 0;
   private int 2;
   private String 1;
   private float 3;
   private long 6;
   private static final long a = dev.krypton.d.a(3204527391525593589L, -7893890971915924257L, MethodHandles.lookup().lookupClass()).a(264872552478600L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long f;
   private static final Object[] g = new Object[46];
   private static final String[] h = new String[46];

   _D/* $VF was: 3D*/(int var1, byte var2, 4j var3, int var4, 4d var5) {
      long var6 = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var4 << 40 >>> 40) ^ a;
      super();
      b<"Z">(this, (int)e, (long)Constants.cl<"c",10608>(), var6);
      b<"Z">(this, a<"m">((int)Constants.ci<"c",1180>(), (long)Constants.cl<"c",10609>() ^ var6), (long)Constants.cl<"c",10610>(), var6);
      b<"Z">(this, f, (long)Constants.cl<"c",10611>(), var6);
      this.7 = var3;
      this.0 = var5;
   }

   @Override
   public void _/* $VF was: 4*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/6n
      // 007: astore 4
      // 009: dup
      // 00a: bipush 4
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10612 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10613 ]
      // 01d: land
      // 01e: lstore 5
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10614 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10615 ]
      // 028: land
      // 029: lstore 7
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10616 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10617 ]
      // 033: land
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10618 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10619 ]
      // 03e: land
      // 03f: lstore 11
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10620 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10621 ]
      // 049: land
      // 04a: lstore 13
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10622 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10623 ]
      // 054: land
      // 055: lstore 15
      // 057: pop2
      // 058: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 05b: astore 17
      // 05d: aload 0
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10624 ]
      // 061: lload 2
      // 062: invokedynamic ¤ (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: lload 9
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10625 ]
      // 06c: lload 2
      // 06d: invokedynamic Û (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 17
      // 074: ifnonnull 09a
      // 077: ifne 082
      // 07a: goto 081
      // 07d: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 080: athrow
      // 081: return
      // 082: lload 5
      // 084: bipush 1
      // 085: anewarray 4
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 0
      // 08f: swap
      // 090: aastore
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10626 ]
      // 094: lload 2
      // 095: invokedynamic n (Ljava/lang/Object;JJ)I bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: istore 18
      // 09c: aload 17
      // 09e: lload 11
      // 0a0: bipush 1
      // 0a1: anewarray 4
      // 0a4: dup_x2
      // 0a5: dup_x2
      // 0a6: pop
      // 0a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0aa: bipush 0
      // 0ab: swap
      // 0ac: aastore
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10627 ]
      // 0b0: lload 2
      // 0b1: invokedynamic n (Ljava/lang/Object;JJ)J bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: lstore 19
      // 0b8: ifnonnull 15d
      // 0bb: aload 0
      // 0bc: lload 2
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10628 ]
      // 0c0: lcmp
      // 0c1: ifge 11d
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10629 ]
      // 0c7: lload 2
      // 0c8: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: iload 18
      // 0cf: if_icmpne 104
      // 0d2: goto 0d9
      // 0d5: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: aload 17
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10630 ]
      // 0df: lload 2
      // 0e0: lcmp
      // 0e1: iflt 16d
      // 0e4: ifnonnull 15e
      // 0e7: goto 0ee
      // 0ea: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ed: athrow
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10631 ]
      // 0f1: lload 2
      // 0f2: invokedynamic ¤ (Ljava/lang/Object;JJ)J bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: lload 19
      // 0f9: lcmp
      // 0fa: ifeq 1aa
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 103: athrow
      // 104: aload 0
      // 105: iload 18
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10632 ]
      // 10a: lload 2
      // 10b: invokedynamic Z (Ljava/lang/Object;IJJ)V bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 0
      // 111: lload 19
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10633 ]
      // 116: lload 2
      // 117: invokedynamic Z (Ljava/lang/Object;JJJ)V bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 0
      // 11d: new java/lang/StringBuilder
      // 120: dup
      // 121: invokespecial java/lang/StringBuilder.<init> ()V
      // 124: iload 18
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10634 ]
      // 129: lload 2
      // 12a: invokedynamic Û (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1181 ]
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10635 ]
      // 134: lload 2
      // 135: lxor
      // 136: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/3D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10636 ]
      // 13e: lload 2
      // 13f: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10637 ]
      // 147: lload 2
      // 148: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10638 ]
      // 150: lload 2
      // 151: invokedynamic Z (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: goto 15d
      // 159: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15c: athrow
      // 15d: aload 0
      // 15e: lload 7
      // 160: bipush 1
      // 161: anewarray 4
      // 164: dup_x2
      // 165: dup_x2
      // 166: pop
      // 167: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16a: bipush 0
      // 16b: swap
      // 16c: aastore
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10639 ]
      // 170: lload 2
      // 171: invokedynamic n (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: aload 0
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10640 ]
      // 17a: lload 2
      // 17b: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: lload 15
      // 182: dup2_x1
      // 183: pop2
      // 184: bipush 2
      // 185: anewarray 4
      // 188: dup_x1
      // 189: swap
      // 18a: bipush 1
      // 18b: swap
      // 18c: aastore
      // 18d: dup_x2
      // 18e: dup_x2
      // 18f: pop
      // 190: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 193: bipush 0
      // 194: swap
      // 195: aastore
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10641 ]
      // 199: lload 2
      // 19a: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: d2i
      // 1a0: i2f
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10642 ]
      // 1a4: lload 2
      // 1a5: invokedynamic Z (Ljava/lang/Object;FJJ)V bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 4
      // 1ac: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1182 ]
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10643 ]
      // 1b1: lload 2
      // 1b2: lxor
      // 1b3: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/3D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: aload 0
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10644 ]
      // 1bc: lload 2
      // 1bd: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: aload 0
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10645 ]
      // 1c6: lload 2
      // 1c7: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: aload 0
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10646 ]
      // 1d0: lload 2
      // 1d1: invokedynamic ¤ (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1183 ]
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10647 ]
      // 1db: lload 2
      // 1dc: lxor
      // 1dd: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/3D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: lload 13
      // 1e4: bipush 7
      // 1e6: anewarray 4
      // 1e9: dup_x2
      // 1ea: dup_x2
      // 1eb: pop
      // 1ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ef: bipush 6
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x1
      // 1f4: swap
      // 1f5: bipush 5
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: bipush 4
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 202: bipush 3
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: bipush 2
      // 208: swap
      // 209: aastore
      // 20a: dup_x1
      // 20b: swap
      // 20c: bipush 1
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x1
      // 210: swap
      // 211: bipush 0
      // 212: swap
      // 213: aastore
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10648 ]
      // 217: lload 2
      // 218: invokedynamic n (Ljava/lang/Object;JJ)V bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: return
   }

   private static int _/* $VF was: 4*/(Object[] param0) {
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
      // 0c: getstatic dev/krypton/3D.a J
      // 0f: lload 1
      // 10: lxor
      // 11: lstore 1
      // 12: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 15: astore 3
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10649 ]
      // 19: lload 1
      // 1a: invokedynamic n (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: astore 4
      // 21: aload 4
      // 23: aload 3
      // 24: ifnonnull 43
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10650 ]
      // 2a: lload 1
      // 2b: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: ifnull a7
      // 33: goto 3a
      // 36: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 39: athrow
      // 3a: aload 4
      // 3c: goto 43
      // 3f: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 42: athrow
      // 43: aload 3
      // 44: ifnonnull 63
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10651 ]
      // 4a: lload 1
      // 4b: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifnull a7
      // 53: goto 5a
      // 56: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59: athrow
      // 5a: aload 4
      // 5c: goto 63
      // 5f: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 62: athrow
      // 63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10652 ]
      // 66: lload 1
      // 67: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: aload 4
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10653 ]
      // 71: lload 1
      // 72: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10654 ]
      // 7a: lload 1
      // 7b: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10655 ]
      // 83: lload 1
      // 84: invokedynamic Û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_640; bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: astore 5
      // 8b: aload 5
      // 8d: aload 3
      // 8e: ifnonnull 9d
      // 91: ifnull a7
      // 94: goto 9b
      // 97: invokestatic dev/krypton/3D.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9a: athrow
      // 9b: aload 5
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 10656 ]
      // a0: lload 1
      // a1: invokedynamic Û (Ljava/lang/Object;JJ)I bsm=dev/krypton/3D.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ireturn
      // a7: bipush 0
      // a8: ireturn
   }

   static {
      a();
      long var10 = a ^ 78746158332453L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var10 << var13 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[4];
      int var17 = 0;
      String var16 = "\u0013u¦Å\u0011R-K\u0002Ñ\u0019\u0001\u009d5\u008eD\u0010\tL@\u0087aSf¦jÿÙ29¤U\u0095";
      int var18 = "\u0013u¦Å\u0011R-K\u0002Ñ\u0019\u0001\u009d5\u008eD\u0010\tL@\u0087aSf¦jÿÙ29¤U\u0095".length();
      char var15 = 16;
      int var22 = -1;

      label49:
      while (true) {
         String var23 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var23.getBytes("ISO-8859-1"));
            String var33 = a(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var33;
                  if ((var22 += var15) >= var18) {
                     b = var19;
                     c = new String[4];
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var10 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = -4656146954413521519L;
                     byte[] var9 = var5.doFinal(
                        new byte[]{
                           (byte)(var7 >>> 56),
                           (byte)(var7 >>> 48),
                           (byte)(var7 >>> 40),
                           (byte)(var7 >>> 32),
                           (byte)(var7 >>> 24),
                           (byte)(var7 >>> 16),
                           (byte)(var7 >>> 8),
                           (byte)var7
                        }
                     );
                     long var37 = (var9[0] & 255L) << 56
                        | (var9[1] & 255L) << 48
                        | (var9[2] & 255L) << 40
                        | (var9[3] & 255L) << 32
                        | (var9[4] & 255L) << 24
                        | (var9[5] & 255L) << 16
                        | (var9[6] & 255L) << 8
                        | var9[7] & 255L;
                     var10001 = -1;
                     e = var37;
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var10 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var10 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -8868706963275090189L;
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
                     long var39 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     var10001 = -1;
                     f = var39;
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var33;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "\u0012ÅêX¶ä¢ëÏ%ùÏ,\u000e\u0017\u001b\u0010i{Ô\u00896àF\u001b ÕbÐ_ö#å";
                  var18 = "\u0012ÅêX¶ä¢ëÏ%ùÏ,\u000e\u0017\u001b\u0010i{Ô\u00896àF\u001b ÕbÐ_ö#å".length();
                  var15 = 16;
                  var22 = -1;
            }

            var23 = var16.substring(++var22, var22 + var15);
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
         if ((var5 = (int)Constants.ci<"c",1184>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",10657>()) ^ (int)Constants.ci<"c",1185>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",6866>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",6867>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",6868>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",6869>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
            (String)Constants.cs<"c",6870>() + (String)Constants.cs<"c",6871>() + var1 + (String)Constants.cs<"c",6872>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 53;
               case 2 -> 30;
               case 3 -> 19;
               case 4 -> 31;
               case 5 -> 20;
               case 6 -> 21;
               case 7 -> 10;
               case 8 -> 38;
               case 9 -> 61;
               case 10 -> 58;
               case 11 -> 37;
               case 12 -> 6;
               case 13 -> 59;
               case 14 -> 16;
               case 15 -> 62;
               case 16 -> 47;
               case 17 -> 51;
               case 18 -> 0;
               case 19 -> 17;
               case 20 -> 36;
               case 21 -> 15;
               case 22 -> 23;
               case 23 -> 24;
               case 24 -> 7;
               case 25 -> 1;
               case 26 -> 12;
               case 27 -> 43;
               case 28 -> 49;
               case 29 -> 44;
               case 30 -> 5;
               case 31 -> 60;
               case 32 -> 25;
               case 33 -> 56;
               case 34 -> 42;
               case 35 -> 8;
               case 36 -> 39;
               case 37 -> 26;
               case 38 -> 29;
               case 39 -> 11;
               case 40 -> 35;
               case 41 -> 4;
               case 42 -> 41;
               case 43 -> 9;
               case 44 -> 27;
               case 45 -> 32;
               case 46 -> 28;
               case 47 -> 40;
               case 48 -> 55;
               case 49 -> 3;
               case 50 -> 2;
               case 51 -> 48;
               case 52 -> 46;
               case 53 -> 50;
               case 54 -> 18;
               case 55 -> 63;
               case 56 -> 57;
               case 57 -> 52;
               case 58 -> 54;
               case 59 -> 33;
               case 60 -> 45;
               case 61 -> 34;
               case 62 -> 13;
               default -> 14;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = g;
      g[0] = (String)Constants.cs<"c",6873>();
      var10000[1] = (String)Constants.cs<"c",6874>();
      var10000[2] = void.class;
      h[2] = (String)Constants.cs<"c",6875>();
      var10000[3] = (String)Constants.cs<"c",6876>();
      var10000[4] = (String)Constants.cs<"c",6877>();
      var10000[5] = (String)Constants.cs<"c",6878>();
      var10000[6] = (String)Constants.cs<"c",6879>();
      var10000[7] = (String)Constants.cs<"c",6880>();
      var10000[8] = double.class;
      h[8] = (String)Constants.cs<"c",6881>();
      var10000[9] = float.class;
      h[9] = (String)Constants.cs<"c",6882>();
      var10000[10] = (String)Constants.cs<"c",6883>();
      var10000[11] = long.class;
      h[11] = (String)Constants.cs<"c",6884>();
      var10000[12] = boolean.class;
      h[12] = (String)Constants.cs<"c",6885>();
      var10000[13] = (String)Constants.cs<"c",6886>();
      var10000[14] = int.class;
      h[14] = (String)Constants.cs<"c",6887>();
      var10000[15] = (String)Constants.cs<"c",6888>();
      var10000[16] = (String)Constants.cs<"c",6889>();
      var10000[17] = (String)Constants.cs<"c",6890>();
      var10000[18] = (String)Constants.cs<"c",6891>();
      var10000[19] = (String)Constants.cs<"c",6892>();
      var10000[20] = (String)Constants.cs<"c",6893>();
      var10000[21] = (String)Constants.cs<"c",6894>();
      var10000[22] = (String)Constants.cs<"c",6895>();
      var10000[23] = (String)Constants.cs<"c",6896>();
      var10000[24] = (String)Constants.cs<"c",6897>();
      var10000[25] = (String)Constants.cs<"c",6898>();
      var10000[26] = (String)Constants.cs<"c",6899>();
      var10000[27] = (String)Constants.cs<"c",6900>();
      var10000[28] = (String)Constants.cs<"c",6901>();
      var10000[29] = (String)Constants.cs<"c",6902>();
      var10000[30] = (String)Constants.cs<"c",6903>();
      var10000[31] = (String)Constants.cs<"c",6904>();
      var10000[32] = (String)Constants.cs<"c",6905>();
      var10000[33] = (String)Constants.cs<"c",6906>();
      var10000[34] = (String)Constants.cs<"c",6907>();
      var10000[35] = (String)Constants.cs<"c",6908>();
      var10000[36] = (String)Constants.cs<"c",6909>();
      var10000[37] = (String)Constants.cs<"c",6910>();
      var10000[38] = (String)Constants.cs<"c",6911>();
      var10000[39] = (String)Constants.cs<"c",6912>();
      var10000[40] = (String)Constants.cs<"c",6913>();
      var10000[41] = (String)Constants.cs<"c",6914>();
      var10000[42] = (String)Constants.cs<"c",6915>();
      var10000[43] = (String)Constants.cs<"c",6916>();
      var10000[44] = (String)Constants.cs<"c",6917>();
      var10000[45] = (String)Constants.cs<"c",6918>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",6919>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",6920>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",10658>(), 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",6921>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10659>(), 0L);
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
                     g[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",6922>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",6923>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",6924>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",10660>(), 0L);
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
         if (var8 != 164 && var8 != 'Z' && var8 != 'T' && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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
            .append((String)Constants.cs<"c",6925>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",6926>()))
            .append((String)Constants.cs<"c",6927>())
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
            (String)Constants.cs<"c",6928>() + (String)Constants.cs<"c",6929>() + var1 + (String)Constants.cs<"c",6930>() + var2.toString(), var5
         );
      }
   }
}
