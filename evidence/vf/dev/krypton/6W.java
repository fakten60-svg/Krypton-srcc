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

public class 6W extends 5u {
   private static final long 1;
   private static final long 6;
   private static final 2l 5;
   private static final 2l 8r;
   private static final 2l 8Q;
   private 4T 8;
   private 4T 8j;
   private 4T 8b;
   private 4d 3;
   private 57 8K;
   private boolean 4;
   private long 8l;
   private 57 0;
   private final 2l 9;
   private 57 8B;
   private long 8a;
   private double 8h;
   private double 2;
   private static final long b = dev.krypton.d.a(-5458855679037591586L, 5965319384347288666L, MethodHandles.lookup().lookupClass()).a(101426374122233L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long[] o;
   private static final Long[] p;
   private static final Map q;
   private static final Object[] t = new Object[126];
   private static final String[] u = new String[126];

   public _W/* $VF was: 6W*/(int var1, int var2, int var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var10001 = (var4 ^ (long)Constants.cl<"c",36155>()) & (long)Constants.cl<"c",36156>();
      int var6 = (int)(var10001 >>> 48);
      int var7 = (int)(var10001 << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      long var9 = (var4 ^ (long)Constants.cl<"c",36157>()) & (long)Constants.cl<"c",36158>();
      super(var9);
      g<"B">(this, null, (long)Constants.cl<"c",36159>(), var4);
      g<"B">(this, (boolean)c<"v">((int)Constants.ci<"c",4153>(), (long)Constants.cl<"c",36160>() ^ var4), (long)Constants.cl<"c",36161>(), var4);
      g<"B">(this, e<"d">((int)Constants.ci<"c",4154>(), (long)Constants.cl<"c",36162>() ^ var4), (long)Constants.cl<"c",36163>(), var4);
      g<"B">(this, null, (long)Constants.cl<"c",36164>(), var4);
      this.9 = new 2l((short)var6, (char)var7, var8);
      g<"B">(this, e<"d">((int)Constants.ci<"c",4155>(), (long)Constants.cl<"c",36165>() ^ var4), (long)Constants.cl<"c",36166>(), var4);
      g<"B">(this, (double)Constants.cd<"c",2143>(), (long)Constants.cl<"c",36167>(), var4);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 0*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6W.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36168 ]
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 00b: astore 4
      // 00d: aload 0
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36169 ]
      // 011: lload 2
      // 012: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: aload 4
      // 019: ifnull 03e
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36170 ]
      // 01f: lload 2
      // 020: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ifnonnull 034
      // 028: goto 02f
      // 02b: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02e: athrow
      // 02f: return
      // 030: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 033: athrow
      // 034: aload 0
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36171 ]
      // 038: lload 2
      // 039: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36172 ]
      // 041: lload 2
      // 042: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: aload 4
      // 049: ifnull 089
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36173 ]
      // 04f: lload 2
      // 050: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ifeq 06f
      // 058: goto 05f
      // 05b: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05e: athrow
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36174 ]
      // 062: lload 2
      // 063: invokedynamic È (JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 5
      // 06a: aload 4
      // 06c: ifnonnull 0b0
      // 06f: aload 0
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36175 ]
      // 073: lload 2
      // 074: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36176 ]
      // 07c: lload 2
      // 07d: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: goto 089
      // 085: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 088: athrow
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36177 ]
      // 08c: lload 2
      // 08d: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifeq 0a5
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36178 ]
      // 098: lload 2
      // 099: invokedynamic È (JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: astore 5
      // 0a0: aload 4
      // 0a2: ifnonnull 0b0
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36179 ]
      // 0a8: lload 2
      // 0a9: invokedynamic È (JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: astore 5
      // 0b0: aload 0
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36180 ]
      // 0b4: lload 2
      // 0b5: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 4
      // 0bc: ifnull 0dc
      // 0bf: ifnonnull 0da
      // 0c2: goto 0c9
      // 0c5: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: aload 5
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36181 ]
      // 0cf: lload 2
      // 0d0: invokedynamic B (Ljava/lang/Object;Ldev/krypton/57;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: return
      // 0d6: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d9: athrow
      // 0da: aload 5
      // 0dc: aload 0
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36182 ]
      // 0e0: lload 2
      // 0e1: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: if_acmpeq 185
      // 0e9: aload 0
      // 0ea: aload 4
      // 0ec: ifnull 17a
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f5: athrow
      // 0f6: aload 5
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36183 ]
      // 0fb: lload 2
      // 0fc: invokedynamic B (Ljava/lang/Object;Ldev/krypton/57;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 0
      // 102: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4156 ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36184 ]
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36185 ]
      // 111: lload 2
      // 112: invokedynamic B (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 0
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36186 ]
      // 11b: lload 2
      // 11c: invokedynamic I (JJ)J bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36187 ]
      // 124: lload 2
      // 125: invokedynamic B (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: aload 0
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36188 ]
      // 12e: lload 2
      // 12f: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36189 ]
      // 137: lload 2
      // 138: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ifnull 179
      // 140: goto 147
      // 143: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 146: athrow
      // 147: aload 0
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36190 ]
      // 14b: lload 2
      // 14c: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36191 ]
      // 154: lload 2
      // 155: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36192 ]
      // 15d: lload 2
      // 15e: invokedynamic È (JJ)Lnet/minecraft/class_3414; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 521 ]
      // 166: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 522 ]
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36193 ]
      // 16c: lload 2
      // 16d: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: goto 179
      // 175: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 178: athrow
      // 179: aload 0
      // 17a: aload 5
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36194 ]
      // 17f: lload 2
      // 180: invokedynamic B (Ljava/lang/Object;Ldev/krypton/57;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: return
   }

   @3T
   public void _/* $VF was: 7*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6W.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36195 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36196 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36197 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36198 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36199 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36200 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36201 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36202 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36203 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36204 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36205 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36206 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36207 ]
      // 048: land
      // 049: lstore 14
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36208 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36209 ]
      // 053: land
      // 054: lstore 16
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36210 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36211 ]
      // 05e: land
      // 05f: lstore 18
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36212 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36213 ]
      // 069: land
      // 06a: lstore 20
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36214 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36215 ]
      // 074: land
      // 075: lstore 22
      // 077: dup2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36216 ]
      // 07b: lxor
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36217 ]
      // 07f: land
      // 080: lstore 24
      // 082: dup2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36218 ]
      // 086: lxor
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36219 ]
      // 08a: land
      // 08b: lstore 26
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36220 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36221 ]
      // 095: land
      // 096: lstore 28
      // 098: dup2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36222 ]
      // 09c: lxor
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36223 ]
      // 0a0: land
      // 0a1: lstore 30
      // 0a3: dup2
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36224 ]
      // 0a7: lxor
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36225 ]
      // 0ab: land
      // 0ac: lstore 32
      // 0ae: dup2
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36226 ]
      // 0b2: lxor
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36227 ]
      // 0b6: land
      // 0b7: lstore 34
      // 0b9: dup2
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36228 ]
      // 0bd: lxor
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36229 ]
      // 0c1: land
      // 0c2: lstore 36
      // 0c4: dup2
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36230 ]
      // 0c8: lxor
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36231 ]
      // 0cc: land
      // 0cd: lstore 38
      // 0cf: pop2
      // 0d0: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 0d3: astore 40
      // 0d5: aload 0
      // 0d6: aload 40
      // 0d8: ifnull 0f6
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36232 ]
      // 0de: lload 2
      // 0df: invokedynamic O (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ifeq 102
      // 0e7: goto 0ee
      // 0ea: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ed: athrow
      // 0ee: aload 0
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f5: athrow
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36233 ]
      // 0f9: lload 2
      // 0fa: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ifnonnull 107
      // 102: return
      // 103: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 106: athrow
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36234 ]
      // 10a: lload 2
      // 10b: invokedynamic I (JJ)J bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 0
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36235 ]
      // 114: lload 2
      // 115: invokedynamic O (Ljava/lang/Object;JJ)J bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: lsub
      // 11b: lstore 41
      // 11d: lload 41
      // 11f: aload 40
      // 121: ifnull 15a
      // 124: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4157 ]
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36236 ]
      // 12a: lload 2
      // 12b: lxor
      // 12c: invokedynamic d (IJ)J bsm=dev/krypton/6W.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: lcmp
      // 132: ifle 158
      // 135: goto 13c
      // 138: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13b: athrow
      // 13c: aload 0
      // 13d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4158 ]
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36237 ]
      // 143: lload 2
      // 144: lxor
      // 145: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36238 ]
      // 14d: lload 2
      // 14e: invokedynamic B (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: return
      // 154: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 157: athrow
      // 158: lload 41
      // 15a: aload 40
      // 15c: ifnull 18e
      // 15f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4159 ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36239 ]
      // 165: lload 2
      // 166: lxor
      // 167: invokedynamic d (IJ)J bsm=dev/krypton/6W.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: lcmp
      // 16d: ifge 185
      // 170: goto 177
      // 173: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 176: athrow
      // 177: lload 41
      // 179: l2f
      // 17a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 523 ]
      // 17d: fdiv
      // 17e: fstore 43
      // 180: aload 40
      // 182: ifnonnull 1c4
      // 185: lload 41
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18d: athrow
      // 18e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4160 ]
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36240 ]
      // 194: lload 2
      // 195: lxor
      // 196: invokedynamic d (IJ)J bsm=dev/krypton/6W.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: lcmp
      // 19c: ifle 1bf
      // 19f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 524 ]
      // 1a2: lload 41
      // 1a4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4161 ]
      // 1a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36241 ]
      // 1aa: lload 2
      // 1ab: lxor
      // 1ac: invokedynamic d (IJ)J bsm=dev/krypton/6W.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: lsub
      // 1b2: l2f
      // 1b3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 525 ]
      // 1b6: fdiv
      // 1b7: fsub
      // 1b8: fstore 43
      // 1ba: aload 40
      // 1bc: ifnonnull 1c4
      // 1bf: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 526 ]
      // 1c2: fstore 43
      // 1c4: fload 43
      // 1c6: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 527 ]
      // 1c9: fcmpg
      // 1ca: ifgt 1d2
      // 1cd: return
      // 1ce: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d1: athrow
      // 1d2: aload 1
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36242 ]
      // 1d6: lload 2
      // 1d7: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: astore 44
      // 1de: aload 40
      // 1e0: aload 0
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36243 ]
      // 1e4: lload 2
      // 1e5: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36244 ]
      // 1ed: lload 2
      // 1ee: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36245 ]
      // 1f6: lload 2
      // 1f7: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: i2d
      // 1fd: dstore 45
      // 1ff: lload 20
      // 201: bipush 1
      // 202: anewarray 415
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20b: bipush 0
      // 20c: swap
      // 20d: aastore
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36246 ]
      // 211: lload 2
      // 212: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: astore 47
      // 219: dload 45
      // 21b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2144 ]
      // 21e: ddiv
      // 21f: dstore 48
      // 221: lload 28
      // 223: bipush 1
      // 224: anewarray 415
      // 227: dup_x2
      // 228: dup_x2
      // 229: pop
      // 22a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22d: bipush 0
      // 22e: swap
      // 22f: aastore
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36247 ]
      // 233: lload 2
      // 234: invokedynamic I (Ljava/lang/Object;JJ)J bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: lstore 50
      // 23b: ifnull 2d5
      // 23e: aload 0
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36248 ]
      // 242: lload 2
      // 243: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: aload 0
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36249 ]
      // 24c: lload 2
      // 24d: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: if_acmpne 2a2
      // 255: goto 25c
      // 258: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25b: athrow
      // 25c: aload 0
      // 25d: aload 40
      // 25f: ifnull 2d6
      // 262: goto 269
      // 265: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 268: athrow
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36250 ]
      // 26c: lload 2
      // 26d: invokedynamic O (Ljava/lang/Object;JJ)J bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: lload 50
      // 274: lcmp
      // 275: ifne 2a2
      // 278: goto 27f
      // 27b: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 27e: athrow
      // 27f: aload 0
      // 280: aload 40
      // 282: ifnull 378
      // 285: goto 28c
      // 288: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 28b: athrow
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36251 ]
      // 28f: lload 2
      // 290: invokedynamic O (Ljava/lang/Object;JJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: dload 48
      // 297: dcmpl
      // 298: ifeq 377
      // 29b: goto 2a2
      // 29e: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2a1: athrow
      // 2a2: aload 0
      // 2a3: aload 0
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36252 ]
      // 2a7: lload 2
      // 2a8: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36253 ]
      // 2b0: lload 2
      // 2b1: invokedynamic B (Ljava/lang/Object;Ldev/krypton/57;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: aload 0
      // 2b7: lload 50
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36254 ]
      // 2bc: lload 2
      // 2bd: invokedynamic B (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: aload 0
      // 2c3: dload 48
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36255 ]
      // 2c8: lload 2
      // 2c9: invokedynamic B (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: goto 2d5
      // 2d1: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d4: athrow
      // 2d5: aload 0
      // 2d6: aload 47
      // 2d8: aload 0
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36256 ]
      // 2dc: lload 2
      // 2dd: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36257 ]
      // 2e5: lload 2
      // 2e6: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: lload 4
      // 2ed: bipush 0
      // 2ee: dload 48
      // 2f0: bipush 4
      // 2f1: anewarray 415
      // 2f4: dup_x2
      // 2f5: dup_x2
      // 2f6: pop
      // 2f7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2fa: bipush 3
      // 2fb: swap
      // 2fc: aastore
      // 2fd: dup_x1
      // 2fe: swap
      // 2ff: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 302: bipush 2
      // 303: swap
      // 304: aastore
      // 305: dup_x2
      // 306: dup_x2
      // 307: pop
      // 308: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30b: bipush 1
      // 30c: swap
      // 30d: aastore
      // 30e: dup_x1
      // 30f: swap
      // 310: bipush 0
      // 311: swap
      // 312: aastore
      // 313: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36258 ]
      // 316: lload 2
      // 317: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: aload 47
      // 31e: aload 0
      // 31f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36259 ]
      // 322: lload 2
      // 323: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36260 ]
      // 32b: lload 2
      // 32c: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: lload 4
      // 333: bipush 0
      // 334: dload 48
      // 336: bipush 4
      // 337: anewarray 415
      // 33a: dup_x2
      // 33b: dup_x2
      // 33c: pop
      // 33d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 340: bipush 3
      // 341: swap
      // 342: aastore
      // 343: dup_x1
      // 344: swap
      // 345: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 348: bipush 2
      // 349: swap
      // 34a: aastore
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 351: bipush 1
      // 352: swap
      // 353: aastore
      // 354: dup_x1
      // 355: swap
      // 356: bipush 0
      // 357: swap
      // 358: aastore
      // 359: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36261 ]
      // 35c: lload 2
      // 35d: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36262 ]
      // 365: lload 2
      // 366: invokedynamic I (DDJJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: dload 45
      // 36d: ddiv
      // 36e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36263 ]
      // 371: lload 2
      // 372: invokedynamic B (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: aload 0
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36264 ]
      // 37b: lload 2
      // 37c: invokedynamic O (Ljava/lang/Object;JJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: dstore 52
      // 383: aload 0
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36265 ]
      // 387: lload 2
      // 388: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36266 ]
      // 390: lload 2
      // 391: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36267 ]
      // 399: lload 2
      // 39a: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: istore 54
      // 3a1: aload 0
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36268 ]
      // 3a5: lload 2
      // 3a6: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36269 ]
      // 3ae: lload 2
      // 3af: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36270 ]
      // 3b7: lload 2
      // 3b8: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: istore 55
      // 3bf: iload 54
      // 3c1: bipush 4
      // 3c2: isub
      // 3c3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4162 ]
      // 3c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36271 ]
      // 3c9: lload 2
      // 3ca: lxor
      // 3cb: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: dload 52
      // 3d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36272 ]
      // 3d5: lload 2
      // 3d6: invokedynamic I (DJJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: d2i
      // 3dc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4163 ]
      // 3df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36273 ]
      // 3e2: lload 2
      // 3e3: lxor
      // 3e4: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: iadd
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36274 ]
      // 3ed: lload 2
      // 3ee: invokedynamic I (IIJJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36275 ]
      // 3f6: lload 2
      // 3f7: invokedynamic I (IIJJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: istore 56
      // 3fe: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4164 ]
      // 401: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36276 ]
      // 404: lload 2
      // 405: lxor
      // 406: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: istore 57
      // 40d: iload 56
      // 40f: aload 40
      // 411: ifnull 434
      // 414: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4165 ]
      // 417: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36277 ]
      // 41a: lload 2
      // 41b: lxor
      // 41c: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: if_icmple 447
      // 424: goto 42b
      // 427: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 42a: athrow
      // 42b: iload 55
      // 42d: goto 434
      // 430: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 433: athrow
      // 434: aload 40
      // 436: ifnull 46e
      // 439: iload 57
      // 43b: bipush 4
      // 43c: iadd
      // 43d: if_icmpge 44c
      // 440: goto 447
      // 443: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 446: athrow
      // 447: return
      // 448: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 44b: athrow
      // 44c: aload 0
      // 44d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36278 ]
      // 450: lload 2
      // 451: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: lload 10
      // 458: bipush 1
      // 459: anewarray 415
      // 45c: dup_x2
      // 45d: dup_x2
      // 45e: pop
      // 45f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 462: bipush 0
      // 463: swap
      // 464: aastore
      // 465: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36279 ]
      // 468: lload 2
      // 469: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: aload 40
      // 470: ifnull 4bf
      // 473: ifeq 4ba
      // 476: goto 47d
      // 479: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 47c: athrow
      // 47d: aload 0
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36280 ]
      // 481: lload 2
      // 482: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: lload 30
      // 489: iload 56
      // 48b: iload 54
      // 48d: bipush 3
      // 48e: anewarray 415
      // 491: dup_x1
      // 492: swap
      // 493: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 496: bipush 2
      // 497: swap
      // 498: aastore
      // 499: dup_x1
      // 49a: swap
      // 49b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 49e: bipush 1
      // 49f: swap
      // 4a0: aastore
      // 4a1: dup_x2
      // 4a2: dup_x2
      // 4a3: pop
      // 4a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a7: bipush 0
      // 4a8: swap
      // 4a9: aastore
      // 4aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36281 ]
      // 4ad: lload 2
      // 4ae: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b3: goto 4c1
      // 4b6: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4b9: athrow
      // 4ba: iload 54
      // 4bc: iload 56
      // 4be: isub
      // 4bf: bipush 2
      // 4c0: idiv
      // 4c1: istore 58
      // 4c3: aload 0
      // 4c4: aload 40
      // 4c6: ifnull 4fc
      // 4c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36282 ]
      // 4cc: lload 2
      // 4cd: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: lload 10
      // 4d4: bipush 1
      // 4d5: anewarray 415
      // 4d8: dup_x2
      // 4d9: dup_x2
      // 4da: pop
      // 4db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4de: bipush 0
      // 4df: swap
      // 4e0: aastore
      // 4e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36283 ]
      // 4e4: lload 2
      // 4e5: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: ifeq 534
      // 4ed: goto 4f4
      // 4f0: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4f3: athrow
      // 4f4: aload 0
      // 4f5: goto 4fc
      // 4f8: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4fb: athrow
      // 4fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36284 ]
      // 4ff: lload 2
      // 500: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: lload 24
      // 507: iload 57
      // 509: iload 55
      // 50b: bipush 3
      // 50c: anewarray 415
      // 50f: dup_x1
      // 510: swap
      // 511: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 514: bipush 2
      // 515: swap
      // 516: aastore
      // 517: dup_x1
      // 518: swap
      // 519: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 51c: bipush 1
      // 51d: swap
      // 51e: aastore
      // 51f: dup_x2
      // 520: dup_x2
      // 521: pop
      // 522: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 525: bipush 0
      // 526: swap
      // 527: aastore
      // 528: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36285 ]
      // 52b: lload 2
      // 52c: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 531: goto 541
      // 534: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4166 ]
      // 537: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36286 ]
      // 53a: lload 2
      // 53b: lxor
      // 53c: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 541: istore 59
      // 543: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4167 ]
      // 546: bipush 0
      // 547: iload 58
      // 549: iload 54
      // 54b: iload 56
      // 54d: isub
      // 54e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36287 ]
      // 551: lload 2
      // 552: invokedynamic I (IIJJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36288 ]
      // 55a: lload 2
      // 55b: invokedynamic I (IIJJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 560: istore 58
      // 562: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36289 ]
      // 565: lload 2
      // 566: lxor
      // 567: bipush 0
      // 568: iload 59
      // 56a: iload 55
      // 56c: iload 57
      // 56e: isub
      // 56f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36290 ]
      // 572: lload 2
      // 573: invokedynamic I (IIJJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36291 ]
      // 57b: lload 2
      // 57c: invokedynamic I (IIJJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: istore 59
      // 583: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/6W.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 588: iload 58
      // 58a: lload 16
      // 58c: iload 59
      // 58e: iload 56
      // 590: iload 57
      // 592: bipush 6
      // 594: anewarray 415
      // 597: dup_x1
      // 598: swap
      // 599: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 59c: bipush 5
      // 59d: swap
      // 59e: aastore
      // 59f: dup_x1
      // 5a0: swap
      // 5a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5a4: bipush 4
      // 5a5: swap
      // 5a6: aastore
      // 5a7: dup_x1
      // 5a8: swap
      // 5a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5ac: bipush 3
      // 5ad: swap
      // 5ae: aastore
      // 5af: dup_x2
      // 5b0: dup_x2
      // 5b1: pop
      // 5b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b5: bipush 2
      // 5b6: swap
      // 5b7: aastore
      // 5b8: dup_x1
      // 5b9: swap
      // 5ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5bd: bipush 1
      // 5be: swap
      // 5bf: aastore
      // 5c0: dup_x1
      // 5c1: swap
      // 5c2: bipush 0
      // 5c3: swap
      // 5c4: aastore
      // 5c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36292 ]
      // 5c8: lload 2
      // 5c9: invokedynamic I (Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ce: dload 48
      // 5d0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2145 ]
      // 5d3: iload 56
      // 5d5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4168 ]
      // 5d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36293 ]
      // 5db: lload 2
      // 5dc: lxor
      // 5dd: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e2: isub
      // 5e3: i2d
      // 5e4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2146 ]
      // 5e7: dload 52
      // 5e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36294 ]
      // 5ec: lload 2
      // 5ed: invokedynamic I (DDJJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f2: ddiv
      // 5f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36295 ]
      // 5f6: lload 2
      // 5f7: invokedynamic I (DDJJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fc: dmul
      // 5fd: dstore 48
      // 5ff: aload 47
      // 601: bipush 0
      // 602: dload 48
      // 604: lload 36
      // 606: bipush 3
      // 607: anewarray 415
      // 60a: dup_x2
      // 60b: dup_x2
      // 60c: pop
      // 60d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 610: bipush 2
      // 611: swap
      // 612: aastore
      // 613: dup_x2
      // 614: dup_x2
      // 615: pop
      // 616: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 619: bipush 1
      // 61a: swap
      // 61b: aastore
      // 61c: dup_x1
      // 61d: swap
      // 61e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 621: bipush 0
      // 622: swap
      // 623: aastore
      // 624: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36296 ]
      // 627: lload 2
      // 628: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: dstore 60
      // 62f: aload 0
      // 630: aload 40
      // 632: ifnull 6bd
      // 635: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36297 ]
      // 638: lload 2
      // 639: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36298 ]
      // 641: lload 2
      // 642: invokedynamic Þ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 647: tableswitch 29 0 2 43 80 117
      // 660: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 663: athrow
      // 664: new java/lang/MatchException
      // 667: dup
      // 668: aconst_null
      // 669: aconst_null
      // 66a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 66d: athrow
      // 66e: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 671: athrow
      // 672: aload 0
      // 673: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36299 ]
      // 676: lload 2
      // 677: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67c: lload 12
      // 67e: bipush 1
      // 67f: anewarray 415
      // 682: dup_x2
      // 683: dup_x2
      // 684: pop
      // 685: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 688: bipush 0
      // 689: swap
      // 68a: aastore
      // 68b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36300 ]
      // 68e: lload 2
      // 68f: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 694: goto 6de
      // 697: aload 0
      // 698: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36301 ]
      // 69b: lload 2
      // 69c: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a1: lload 12
      // 6a3: bipush 1
      // 6a4: anewarray 415
      // 6a7: dup_x2
      // 6a8: dup_x2
      // 6a9: pop
      // 6aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ad: bipush 0
      // 6ae: swap
      // 6af: aastore
      // 6b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36302 ]
      // 6b3: lload 2
      // 6b4: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b9: goto 6de
      // 6bc: aload 0
      // 6bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36303 ]
      // 6c0: lload 2
      // 6c1: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c6: lload 12
      // 6c8: bipush 1
      // 6c9: anewarray 415
      // 6cc: dup_x2
      // 6cd: dup_x2
      // 6ce: pop
      // 6cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6d2: bipush 0
      // 6d3: swap
      // 6d4: aastore
      // 6d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36304 ]
      // 6d8: lload 2
      // 6d9: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6de: astore 62
      // 6e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36305 ]
      // 6e3: lload 2
      // 6e4: invokedynamic È (JJ)Ldev/krypton/3h; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e9: astore 63
      // 6eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36306 ]
      // 6ee: lload 2
      // 6ef: invokedynamic È (JJ)Z bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f4: istore 64
      // 6f6: aload 63
      // 6f8: lload 18
      // 6fa: aload 44
      // 6fc: bipush 2
      // 6fd: anewarray 415
      // 700: dup_x1
      // 701: swap
      // 702: bipush 1
      // 703: swap
      // 704: aastore
      // 705: dup_x2
      // 706: dup_x2
      // 707: pop
      // 708: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 70b: bipush 0
      // 70c: swap
      // 70d: aastore
      // 70e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36307 ]
      // 711: lload 2
      // 712: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 717: iload 58
      // 719: i2d
      // 71a: dload 45
      // 71c: dmul
      // 71d: lload 32
      // 71f: dup2_x2
      // 720: pop2
      // 721: iload 59
      // 723: i2d
      // 724: dload 45
      // 726: dmul
      // 727: iload 58
      // 729: iload 56
      // 72b: iadd
      // 72c: i2d
      // 72d: dload 45
      // 72f: dmul
      // 730: iload 59
      // 732: iload 57
      // 734: iadd
      // 735: i2d
      // 736: dload 45
      // 738: dmul
      // 739: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2147 ]
      // 73c: dload 45
      // 73e: dmul
      // 73f: lload 26
      // 741: bipush 1
      // 742: anewarray 415
      // 745: dup_x2
      // 746: dup_x2
      // 747: pop
      // 748: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 74b: bipush 0
      // 74c: swap
      // 74d: aastore
      // 74e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36308 ]
      // 751: lload 2
      // 752: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 757: fload 43
      // 759: f2d
      // 75a: bipush 8
      // 75c: anewarray 415
      // 75f: dup_x2
      // 760: dup_x2
      // 761: pop
      // 762: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 765: bipush 7
      // 767: swap
      // 768: aastore
      // 769: dup_x1
      // 76a: swap
      // 76b: bipush 6
      // 76d: swap
      // 76e: aastore
      // 76f: dup_x2
      // 770: dup_x2
      // 771: pop
      // 772: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 775: bipush 5
      // 776: swap
      // 777: aastore
      // 778: dup_x2
      // 779: dup_x2
      // 77a: pop
      // 77b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 77e: bipush 4
      // 77f: swap
      // 780: aastore
      // 781: dup_x2
      // 782: dup_x2
      // 783: pop
      // 784: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 787: bipush 3
      // 788: swap
      // 789: aastore
      // 78a: dup_x2
      // 78b: dup_x2
      // 78c: pop
      // 78d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 790: bipush 2
      // 791: swap
      // 792: aastore
      // 793: dup_x2
      // 794: dup_x2
      // 795: pop
      // 796: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 799: bipush 1
      // 79a: swap
      // 79b: aastore
      // 79c: dup_x2
      // 79d: dup_x2
      // 79e: pop
      // 79f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7a2: bipush 0
      // 7a3: swap
      // 7a4: aastore
      // 7a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36309 ]
      // 7a8: lload 2
      // 7a9: invokedynamic I (Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ae: aload 40
      // 7b0: aload 63
      // 7b2: fload 43
      // 7b4: f2d
      // 7b5: lload 34
      // 7b7: bipush 2
      // 7b8: anewarray 415
      // 7bb: dup_x2
      // 7bc: dup_x2
      // 7bd: pop
      // 7be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c1: bipush 1
      // 7c2: swap
      // 7c3: aastore
      // 7c4: dup_x2
      // 7c5: dup_x2
      // 7c6: pop
      // 7c7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7ca: bipush 0
      // 7cb: swap
      // 7cc: aastore
      // 7cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36310 ]
      // 7d0: lload 2
      // 7d1: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d6: aload 63
      // 7d8: aload 0
      // 7d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36311 ]
      // 7dc: lload 2
      // 7dd: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e2: aload 62
      // 7e4: lload 6
      // 7e6: bipush 2
      // 7e7: anewarray 415
      // 7ea: dup_x2
      // 7eb: dup_x2
      // 7ec: pop
      // 7ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f0: bipush 1
      // 7f1: swap
      // 7f2: aastore
      // 7f3: dup_x1
      // 7f4: swap
      // 7f5: bipush 0
      // 7f6: swap
      // 7f7: aastore
      // 7f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36312 ]
      // 7fb: lload 2
      // 7fc: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 801: lload 8
      // 803: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4169 ]
      // 806: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36313 ]
      // 809: lload 2
      // 80a: lxor
      // 80b: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 810: bipush 2
      // 811: anewarray 415
      // 814: dup_x1
      // 815: swap
      // 816: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 819: bipush 1
      // 81a: swap
      // 81b: aastore
      // 81c: dup_x2
      // 81d: dup_x2
      // 81e: pop
      // 81f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 822: bipush 0
      // 823: swap
      // 824: aastore
      // 825: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36314 ]
      // 828: lload 2
      // 829: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82e: iload 58
      // 830: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4170 ]
      // 833: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36315 ]
      // 836: lload 2
      // 837: lxor
      // 838: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83d: iadd
      // 83e: i2d
      // 83f: dload 45
      // 841: dmul
      // 842: iload 59
      // 844: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4171 ]
      // 847: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36316 ]
      // 84a: lload 2
      // 84b: lxor
      // 84c: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 851: iadd
      // 852: i2d
      // 853: dload 45
      // 855: dmul
      // 856: lload 22
      // 858: dup2_x2
      // 859: pop2
      // 85a: iload 58
      // 85c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4172 ]
      // 85f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36317 ]
      // 862: lload 2
      // 863: lxor
      // 864: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 869: iadd
      // 86a: i2d
      // 86b: dload 45
      // 86d: dmul
      // 86e: iload 59
      // 870: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4173 ]
      // 873: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36318 ]
      // 876: lload 2
      // 877: lxor
      // 878: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87d: iadd
      // 87e: i2d
      // 87f: dload 45
      // 881: dmul
      // 882: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2148 ]
      // 885: dload 45
      // 887: dmul
      // 888: bipush 7
      // 88a: anewarray 415
      // 88d: dup_x2
      // 88e: dup_x2
      // 88f: pop
      // 890: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 893: bipush 6
      // 895: swap
      // 896: aastore
      // 897: dup_x2
      // 898: dup_x2
      // 899: pop
      // 89a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 89d: bipush 5
      // 89e: swap
      // 89f: aastore
      // 8a0: dup_x2
      // 8a1: dup_x2
      // 8a2: pop
      // 8a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8a6: bipush 4
      // 8a7: swap
      // 8a8: aastore
      // 8a9: dup_x2
      // 8aa: dup_x2
      // 8ab: pop
      // 8ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8af: bipush 3
      // 8b0: swap
      // 8b1: aastore
      // 8b2: dup_x2
      // 8b3: dup_x2
      // 8b4: pop
      // 8b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8b8: bipush 2
      // 8b9: swap
      // 8ba: aastore
      // 8bb: dup_x2
      // 8bc: dup_x2
      // 8bd: pop
      // 8be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8c1: bipush 1
      // 8c2: swap
      // 8c3: aastore
      // 8c4: dup_x1
      // 8c5: swap
      // 8c6: bipush 0
      // 8c7: swap
      // 8c8: aastore
      // 8c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36319 ]
      // 8cc: lload 2
      // 8cd: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d2: iload 58
      // 8d4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4174 ]
      // 8d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36320 ]
      // 8da: lload 2
      // 8db: lxor
      // 8dc: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e1: iadd
      // 8e2: i2d
      // 8e3: dload 45
      // 8e5: dmul
      // 8e6: dstore 65
      // 8e8: iload 59
      // 8ea: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4175 ]
      // 8ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36321 ]
      // 8f0: lload 2
      // 8f1: lxor
      // 8f2: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f7: iadd
      // 8f8: i2d
      // 8f9: dload 45
      // 8fb: dmul
      // 8fc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2149 ]
      // 8ff: dload 45
      // 901: dmul
      // 902: dload 60
      // 904: dsub
      // 905: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2150 ]
      // 908: ddiv
      // 909: dadd
      // 90a: dstore 67
      // 90c: aload 63
      // 90e: aload 0
      // 90f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36322 ]
      // 912: lload 2
      // 913: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 918: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36323 ]
      // 91b: lload 2
      // 91c: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 921: dload 65
      // 923: lload 38
      // 925: dload 67
      // 927: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36324 ]
      // 92a: lload 2
      // 92b: invokedynamic È (JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 930: dload 48
      // 932: bipush 6
      // 934: anewarray 415
      // 937: dup_x2
      // 938: dup_x2
      // 939: pop
      // 93a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 93d: bipush 5
      // 93e: swap
      // 93f: aastore
      // 940: dup_x1
      // 941: swap
      // 942: bipush 4
      // 943: swap
      // 944: aastore
      // 945: dup_x2
      // 946: dup_x2
      // 947: pop
      // 948: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 94b: bipush 3
      // 94c: swap
      // 94d: aastore
      // 94e: dup_x2
      // 94f: dup_x2
      // 950: pop
      // 951: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 954: bipush 2
      // 955: swap
      // 956: aastore
      // 957: dup_x2
      // 958: dup_x2
      // 959: pop
      // 95a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 95d: bipush 1
      // 95e: swap
      // 95f: aastore
      // 960: dup_x1
      // 961: swap
      // 962: bipush 0
      // 963: swap
      // 964: aastore
      // 965: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36325 ]
      // 968: lload 2
      // 969: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96e: pop2
      // 96f: aload 63
      // 971: aload 0
      // 972: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36326 ]
      // 975: lload 2
      // 976: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36327 ]
      // 97e: lload 2
      // 97f: invokedynamic O (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 984: dload 65
      // 986: dload 67
      // 988: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2151 ]
      // 98b: dload 45
      // 98d: dmul
      // 98e: dadd
      // 98f: lload 38
      // 991: dup2_x2
      // 992: pop2
      // 993: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36328 ]
      // 996: lload 2
      // 997: invokedynamic È (JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99c: dload 48
      // 99e: bipush 6
      // 9a0: anewarray 415
      // 9a3: dup_x2
      // 9a4: dup_x2
      // 9a5: pop
      // 9a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9a9: bipush 5
      // 9aa: swap
      // 9ab: aastore
      // 9ac: dup_x1
      // 9ad: swap
      // 9ae: bipush 4
      // 9af: swap
      // 9b0: aastore
      // 9b1: dup_x2
      // 9b2: dup_x2
      // 9b3: pop
      // 9b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9b7: bipush 3
      // 9b8: swap
      // 9b9: aastore
      // 9ba: dup_x2
      // 9bb: dup_x2
      // 9bc: pop
      // 9bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c0: bipush 2
      // 9c1: swap
      // 9c2: aastore
      // 9c3: dup_x2
      // 9c4: dup_x2
      // 9c5: pop
      // 9c6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9c9: bipush 1
      // 9ca: swap
      // 9cb: aastore
      // 9cc: dup_x1
      // 9cd: swap
      // 9ce: bipush 0
      // 9cf: swap
      // 9d0: aastore
      // 9d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36329 ]
      // 9d4: lload 2
      // 9d5: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9da: pop2
      // 9db: iload 58
      // 9dd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4176 ]
      // 9e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36330 ]
      // 9e3: lload 2
      // 9e4: lxor
      // 9e5: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ea: iadd
      // 9eb: i2d
      // 9ec: dload 45
      // 9ee: dmul
      // 9ef: dstore 69
      // 9f1: iload 59
      // 9f3: iload 57
      // 9f5: iadd
      // 9f6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4177 ]
      // 9f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36331 ]
      // 9fc: lload 2
      // 9fd: lxor
      // 9fe: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a03: isub
      // a04: i2d
      // a05: dload 45
      // a07: dmul
      // a08: dstore 71
      // a0a: iload 56
      // a0c: bipush 24
      // a0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36332 ]
      // a11: lload 2
      // a12: lxor
      // a13: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a18: isub
      // a19: i2d
      // a1a: dload 45
      // a1c: dmul
      // a1d: dstore 73
      // a1f: aload 63
      // a21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36333 ]
      // a24: lload 2
      // a25: invokedynamic È (JJ)Ldev/krypton/2l; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2a: dload 69
      // a2c: lload 22
      // a2e: dload 71
      // a30: dload 69
      // a32: dload 73
      // a34: dadd
      // a35: dload 71
      // a37: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2152 ]
      // a3a: dload 45
      // a3c: dmul
      // a3d: dadd
      // a3e: dload 45
      // a40: bipush 7
      // a42: anewarray 415
      // a45: dup_x2
      // a46: dup_x2
      // a47: pop
      // a48: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a4b: bipush 6
      // a4d: swap
      // a4e: aastore
      // a4f: dup_x2
      // a50: dup_x2
      // a51: pop
      // a52: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a55: bipush 5
      // a56: swap
      // a57: aastore
      // a58: dup_x2
      // a59: dup_x2
      // a5a: pop
      // a5b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a5e: bipush 4
      // a5f: swap
      // a60: aastore
      // a61: dup_x2
      // a62: dup_x2
      // a63: pop
      // a64: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a67: bipush 3
      // a68: swap
      // a69: aastore
      // a6a: dup_x2
      // a6b: dup_x2
      // a6c: pop
      // a6d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a70: bipush 2
      // a71: swap
      // a72: aastore
      // a73: dup_x2
      // a74: dup_x2
      // a75: pop
      // a76: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a79: bipush 1
      // a7a: swap
      // a7b: aastore
      // a7c: dup_x1
      // a7d: swap
      // a7e: bipush 0
      // a7f: swap
      // a80: aastore
      // a81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36334 ]
      // a84: lload 2
      // a85: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2153 ]
      // a8d: lload 41
      // a8f: l2d
      // a90: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2154 ]
      // a93: ddiv
      // a94: dsub
      // a95: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2155 ]
      // a98: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2156 ]
      // a9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36335 ]
      // a9e: lload 2
      // a9f: invokedynamic I (DDDJJ)D bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa4: dstore 75
      // aa6: ifnull b41
      // aa9: dload 75
      // aab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2157 ]
      // aae: dcmpl
      // aaf: ifle b27
      // ab2: goto ab9
      // ab5: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ab8: athrow
      // ab9: aload 63
      // abb: aload 62
      // abd: dload 69
      // abf: lload 22
      // ac1: dload 71
      // ac3: dload 69
      // ac5: dload 73
      // ac7: dload 75
      // ac9: dmul
      // aca: dadd
      // acb: dload 71
      // acd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2158 ]
      // ad0: dload 45
      // ad2: dmul
      // ad3: dadd
      // ad4: dload 45
      // ad6: bipush 7
      // ad8: anewarray 415
      // adb: dup_x2
      // adc: dup_x2
      // add: pop
      // ade: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ae1: bipush 6
      // ae3: swap
      // ae4: aastore
      // ae5: dup_x2
      // ae6: dup_x2
      // ae7: pop
      // ae8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aeb: bipush 5
      // aec: swap
      // aed: aastore
      // aee: dup_x2
      // aef: dup_x2
      // af0: pop
      // af1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // af4: bipush 4
      // af5: swap
      // af6: aastore
      // af7: dup_x2
      // af8: dup_x2
      // af9: pop
      // afa: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // afd: bipush 3
      // afe: swap
      // aff: aastore
      // b00: dup_x2
      // b01: dup_x2
      // b02: pop
      // b03: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b06: bipush 2
      // b07: swap
      // b08: aastore
      // b09: dup_x2
      // b0a: dup_x2
      // b0b: pop
      // b0c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b0f: bipush 1
      // b10: swap
      // b11: aastore
      // b12: dup_x1
      // b13: swap
      // b14: bipush 0
      // b15: swap
      // b16: aastore
      // b17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36336 ]
      // b1a: lload 2
      // b1b: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b20: goto b27
      // b23: invokestatic dev/krypton/6W.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b26: athrow
      // b27: aload 63
      // b29: lload 14
      // b2b: bipush 1
      // b2c: anewarray 415
      // b2f: dup_x2
      // b30: dup_x2
      // b31: pop
      // b32: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b35: bipush 0
      // b36: swap
      // b37: aastore
      // b38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36337 ]
      // b3b: lload 2
      // b3c: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b41: goto b63
      // b44: astore 77
      // b46: aload 63
      // b48: lload 14
      // b4a: bipush 1
      // b4b: anewarray 415
      // b4e: dup_x2
      // b4f: dup_x2
      // b50: pop
      // b51: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b54: bipush 0
      // b55: swap
      // b56: aastore
      // b57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36338 ]
      // b5a: lload 2
      // b5b: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b60: aload 77
      // b62: athrow
      // b63: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4178 ]
      // b66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36339 ]
      // b69: lload 2
      // b6a: lxor
      // b6b: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36340 ]
      // b73: lload 2
      // b74: invokedynamic £ (ZJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b79: aload 44
      // b7b: aload 0
      // b7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36341 ]
      // b7f: lload 2
      // b80: invokedynamic O (Ljava/lang/Object;JJ)Ldev/krypton/57; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36342 ]
      // b88: lload 2
      // b89: invokedynamic O (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8e: iload 58
      // b90: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4179 ]
      // b93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36343 ]
      // b96: lload 2
      // b97: lxor
      // b98: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9d: iadd
      // b9e: iload 59
      // ba0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4180 ]
      // ba3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36344 ]
      // ba6: lload 2
      // ba7: lxor
      // ba8: invokedynamic v (IJ)I bsm=dev/krypton/6W.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bad: iadd
      // bae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36345 ]
      // bb1: lload 2
      // bb2: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb7: iload 64
      // bb9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36346 ]
      // bbc: lload 2
      // bbd: invokedynamic £ (ZJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc2: goto bd5
      // bc5: astore 78
      // bc7: iload 64
      // bc9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36347 ]
      // bcc: lload 2
      // bcd: invokedynamic £ (ZJJ)V bsm=dev/krypton/6W.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd2: aload 78
      // bd4: athrow
      // bd5: return
   }

   static {
      a.b804821ee8d998c32.a.init(6W.class, 46);
      long var31 = b ^ 18670259742166L;
      long var33 = (var31 ^ 154603028608041281L) & -5347244527643011110L;
      long var35 = (var31 ^ 216311692530239443L) & -1952873628943123457L;
      b();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[2];
      int var27 = 0;
      String var26 = "¢]ÛúÄ\u007fÞ«\u000bF:@<°¹\u0013\u0010ßê\u008eð ·\u001f\u001c1ã\u0083Mc®z\u0082";
      int var28 = "¢]ÛúÄ\u007fÞ«\u000bF:@<°¹\u0013\u0010ßê\u008eð ·\u001f\u001c1ã\u0083Mc®z\u0082".length();
      char var25 = 16;
      int var24 = -1;

      while (true) {
         byte[] var30 = var22.doFinal(var26.substring(++var24, var24 + var25).getBytes("ISO-8859-1"));
         String var51 = a(var30).intern();
         int var10001 = -1;
         var29[var27++] = var51;
         if ((var24 += var25) >= var28) {
            c = var29;
            d = new String[2];
            k = new HashMap(13);
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var17 = new long[42];
            int var14 = 0;
            String var15 = "%*|fÆó\u0091ÜÛ´¼Âå*Ì\u0083°G\u009cÿ\u009a{\u001a\u008b`\u0099:½\u00ad_Îô ö6!\u0090{á\u008cÔù½sY¶¼? _n\u0092ßÿ\u00ad\u0011\u0099E¿\u0013ãÛZ\u009b\u000baf:ß\u0004C\u001feÑ\u009f(/kîö\u0096ï(k\u0082ä*Ç\u0094ÂþãÚ\u0016\u009a[\u0006z\u009c\u0080ôMùæÜúvp]9Þ{\u009cV¶q\u001c\t.>\u009dKé\u0083ÃMke\u0094ñE]\u0003\u001bó\"Fh\u001b\u0012\u008c\u0003A\u0097û¡q¥:0²\u0015ólL»\u001cÆ\u0004ú\u0001s%êù \u0019@\u0003\u0003\u0018ô\u00adÑÐ\u0003®=Ù\f\u001eß¹ü¼Z\nØ\u0093H¢!\r,\u008aój¹ìWAä\u0095\u008b\"Èð\u0019C\u0087Ã}y®Z\u001dßzÉ¶m0Æ\u008b´\u007fÏÌvµ\tw\u009a\u001e\u0015Ð\u000b\u000fÈ§!HUà[\u0098{V¦¯4k·Æ:\u001c°\u00ad$r_¦cØ\u0094xÃ©÷g\u0093)êêò\u00adÔ\u0004C¦¼¼Q£B9]ek¦&*Êí\u009dû\u0011Ì±@^þ¢p¦és#+[Óv\u001b\u0087\u001c\u0011ä®oà";
            int var16 = "%*|fÆó\u0091ÜÛ´¼Âå*Ì\u0083°G\u009cÿ\u009a{\u001a\u008b`\u0099:½\u00ad_Îô ö6!\u0090{á\u008cÔù½sY¶¼? _n\u0092ßÿ\u00ad\u0011\u0099E¿\u0013ãÛZ\u009b\u000baf:ß\u0004C\u001feÑ\u009f(/kîö\u0096ï(k\u0082ä*Ç\u0094ÂþãÚ\u0016\u009a[\u0006z\u009c\u0080ôMùæÜúvp]9Þ{\u009cV¶q\u001c\t.>\u009dKé\u0083ÃMke\u0094ñE]\u0003\u001bó\"Fh\u001b\u0012\u008c\u0003A\u0097û¡q¥:0²\u0015ólL»\u001cÆ\u0004ú\u0001s%êù \u0019@\u0003\u0003\u0018ô\u00adÑÐ\u0003®=Ù\f\u001eß¹ü¼Z\nØ\u0093H¢!\r,\u008aój¹ìWAä\u0095\u008b\"Èð\u0019C\u0087Ã}y®Z\u001dßzÉ¶m0Æ\u008b´\u007fÏÌvµ\tw\u009a\u001e\u0015Ð\u000b\u000fÈ§!HUà[\u0098{V¦¯4k·Æ:\u001c°\u00ad$r_¦cØ\u0094xÃ©÷g\u0093)êêò\u00adÔ\u0004C¦¼¼Q£B9]ek¦&*Êí\u009dû\u0011Ì±@^þ¢p¦és#+[Óv\u001b\u0087\u001c\u0011ä®oà"
               .length();
            byte var13 = 0;

            label59:
            while (true) {
               var10001 = var13;
               var13 += 8;
               byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
               long[] var41 = var17;
               var10001 = var14++;
               long var54 = (var18[0] & 255L) << 56
                  | (var18[1] & 255L) << 48
                  | (var18[2] & 255L) << 40
                  | (var18[3] & 255L) << 32
                  | (var18[4] & 255L) << 24
                  | (var18[5] & 255L) << 16
                  | (var18[6] & 255L) << 8
                  | var18[7] & 255L;
               byte var60 = -1;

               while (true) {
                  long var19 = var54;
                  byte[] var21 = var11.doFinal(
                     new byte[]{
                        (byte)(var19 >>> 56),
                        (byte)(var19 >>> 48),
                        (byte)(var19 >>> 40),
                        (byte)(var19 >>> 32),
                        (byte)(var19 >>> 24),
                        (byte)(var19 >>> 16),
                        (byte)(var19 >>> 8),
                        (byte)var19
                     }
                  );
                  long var65 = (var21[0] & 255L) << 56
                     | (var21[1] & 255L) << 48
                     | (var21[2] & 255L) << 40
                     | (var21[3] & 255L) << 32
                     | (var21[4] & 255L) << 24
                     | (var21[5] & 255L) << 16
                     | (var21[6] & 255L) << 8
                     | var21[7] & 255L;
                  switch (var60) {
                     case 0:
                        var41[var10001] = var65;
                        if (var13 >= var16) {
                           i = var17;
                           j = new Integer[42];
                           q = new HashMap(13);
                           Cipher var0;
                           var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                           var10002 = SecretKeyFactory.getInstance("DES");
                           var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                           for (int var1 = 1; var1 < 8; var1++) {
                              var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                           }

                           var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                           long[] var6 = new long[8];
                           int var3 = 0;
                           String var4 = "\u0001\u000eø\n=Ê\u00867ã\u00892\u009e;\u009b\f\u0004îÉ\u0093Óô*a<üXtôþ^á×nÊ°&R=\u000e\u0086åØ<\u0016Ç2KÁ";
                           int var5 = "\u0001\u000eø\n=Ê\u00867ã\u00892\u009e;\u009b\f\u0004îÉ\u0093Óô*a<üXtôþ^á×nÊ°&R=\u000e\u0086åØ<\u0016Ç2KÁ".length();
                           byte var2 = 0;

                           label43:
                           while (true) {
                              int var48 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var48, var2).getBytes("ISO-8859-1");
                              long[] var43 = var6;
                              var48 = var3++;
                              long var57 = (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L;
                              byte var63 = -1;

                              while (true) {
                                 long var8 = var57;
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
                                 var65 = (var10[0] & 255L) << 56
                                    | (var10[1] & 255L) << 48
                                    | (var10[2] & 255L) << 40
                                    | (var10[3] & 255L) << 32
                                    | (var10[4] & 255L) << 24
                                    | (var10[5] & 255L) << 16
                                    | (var10[6] & 255L) << 8
                                    | var10[7] & 255L;
                                 switch (var63) {
                                    case 0:
                                       var43[var48] = var65;
                                       if (var2 >= var5) {
                                          o = var6;
                                          p = new Long[8];
                                          6 = e<"d">(24843, var31 ^ 4386068681840155673L);
                                          1 = e<"d">(24494, var31 ^ 5445309859785106111L);
                                          5 = new 2l(
                                             c<"v">(25842, 4837356018738148795L ^ var31),
                                             c<"v">(32558, 940035043208048252L ^ var31),
                                             var33,
                                             c<"v">(24913, 1447141601736208415L ^ var31)
                                          );
                                          8r = new 2l(
                                             c<"v">(24897, 7200426915329683478L ^ var31),
                                             c<"v">(18971, 8291164486903339857L ^ var31),
                                             c<"v">(2745, 5859593506639666145L ^ var31),
                                             c<"v">(4809, 2099232826839843730L ^ var31),
                                             var35
                                          );
                                          8Q = new 2l(
                                             c<"v">(2144, 1517280959824058643L ^ var31),
                                             c<"v">(2144, 1517280959824058643L ^ var31),
                                             c<"v">(2144, 1517280959824058643L ^ var31),
                                             c<"v">(4385, 4270887851949834348L ^ var31),
                                             var35
                                          );
                                          return;
                                       }
                                       break;
                                    default:
                                       var43[var48] = var65;
                                       if (var2 < var5) {
                                          continue label43;
                                       }

                                       var4 = "JÊM\u009fi\r·íü\u001bï\u001bL&þz";
                                       var5 = "JÊM\u009fi\r·íü\u001bï\u001bL&þz".length();
                                       var2 = 0;
                                 }

                                 byte var50 = var2;
                                 var2 += 8;
                                 var7 = var4.substring(var50, var2).getBytes("ISO-8859-1");
                                 var43 = var6;
                                 var48 = var3++;
                                 var57 = (var7[0] & 255L) << 56
                                    | (var7[1] & 255L) << 48
                                    | (var7[2] & 255L) << 40
                                    | (var7[3] & 255L) << 32
                                    | (var7[4] & 255L) << 24
                                    | (var7[5] & 255L) << 16
                                    | (var7[6] & 255L) << 8
                                    | var7[7] & 255L;
                                 var63 = 0;
                              }
                           }
                        }
                        break;
                     default:
                        var41[var10001] = var65;
                        if (var13 < var16) {
                           continue label59;
                        }

                        var15 = "d\u0087#\u008d\u0099Á(µÒÀ²\u001e\u0098Eç®";
                        var16 = "d\u0087#\u008d\u0099Á(µÒÀ²\u001e\u0098Eç®".length();
                        var13 = 0;
                  }

                  byte var47 = var13;
                  var13 += 8;
                  var18 = var15.substring(var47, var13).getBytes("ISO-8859-1");
                  var41 = var17;
                  var10001 = var14++;
                  var54 = (var18[0] & 255L) << 56
                     | (var18[1] & 255L) << 48
                     | (var18[2] & 255L) << 40
                     | (var18[3] & 255L) << 32
                     | (var18[4] & 255L) << 24
                     | (var18[5] & 255L) << 16
                     | (var18[6] & 255L) << 8
                     | var18[7] & 255L;
                  var60 = 0;
               }
            }
         }

         var25 = var26.charAt(var24);
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",4181>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",36348>()) ^ (int)Constants.ci<"c",4182>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",21693>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",21694>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",21695>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",21696>());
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
            (String)Constants.cs<"c",21697>() + (String)Constants.cs<"c",21698>() + var1 + (String)Constants.cs<"c",21699>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",36349>()) ^ (int)Constants.ci<"c",4183>();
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
                  Cipher.getInstance((String)Constants.cs<"c",21700>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",21701>()),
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
            throw new RuntimeException((String)Constants.cs<"c",21702>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4184>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4185>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4186>()) << 8
            | var10[7] & (int)Constants.ci<"c",4187>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",21703>() + (String)Constants.cs<"c",21704>() + var1 + (String)Constants.cs<"c",21705>() + var2.toString(), var5
         );
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",36350>()) ^ (int)Constants.ci<"c",4188>();
      if (p[var3] == null) {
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
         long var5 = o[var3];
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
         Object[] var9 = (Object[])q.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",21706>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",21707>()),
                  new IvParameterSpec(new byte[8])
               };
               q.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",21708>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",36351>()) << 56
            | (var10[1] & (long)Constants.cl<"c",36352>()) << 48
            | (var10[2] & (long)Constants.cl<"c",36353>()) << 40
            | (var10[3] & (long)Constants.cl<"c",36354>()) << 32
            | (var10[4] & (long)Constants.cl<"c",36355>()) << 24
            | (var10[5] & (long)Constants.cl<"c",36356>()) << 16
            | (var10[6] & (long)Constants.cl<"c",36357>()) << 8
            | var10[7] & (long)Constants.cl<"c",36358>();
         p[var3] = var15;
      }

      return p[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",21709>() + (String)Constants.cs<"c",21710>() + var1 + (String)Constants.cs<"c",21711>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = t[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 4;
               case 2 -> 26;
               case 3 -> 5;
               case 4 -> 52;
               case 5 -> 45;
               case 6 -> 53;
               case 7 -> 34;
               case 8 -> 41;
               case 9 -> 12;
               case 10 -> 38;
               case 11 -> 32;
               case 12 -> 6;
               case 13 -> 57;
               case 14 -> 60;
               case 15 -> 2;
               case 16 -> 37;
               case 17 -> 16;
               case 18 -> 30;
               case 19 -> 7;
               case 20 -> 35;
               case 21 -> 10;
               case 22 -> 17;
               case 23 -> 22;
               case 24 -> 42;
               case 25 -> 20;
               case 26 -> 15;
               case 27 -> 0;
               case 28 -> 61;
               case 29 -> 3;
               case 30 -> 59;
               case 31 -> 40;
               case 32 -> 36;
               case 33 -> 46;
               case 34 -> 11;
               case 35 -> 28;
               case 36 -> 50;
               case 37 -> 58;
               case 38 -> 55;
               case 39 -> 21;
               case 40 -> 62;
               case 41 -> 54;
               case 42 -> 51;
               case 43 -> 14;
               case 44 -> 29;
               case 45 -> 49;
               case 46 -> 47;
               case 47 -> 48;
               case 48 -> 19;
               case 49 -> 33;
               case 50 -> 1;
               case 51 -> 56;
               case 52 -> 9;
               case 53 -> 39;
               case 54 -> 27;
               case 55 -> 44;
               case 56 -> 13;
               case 57 -> 8;
               case 58 -> 18;
               case 59 -> 63;
               case 60 -> 25;
               case 61 -> 31;
               case 62 -> 43;
               default -> 23;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = t;
      t[0] = (String)Constants.cs<"c",21712>();
      var10000[1] = (String)Constants.cs<"c",21713>();
      var10000[2] = void.class;
      u[2] = (String)Constants.cs<"c",21714>();
      var10000[3] = (String)Constants.cs<"c",21715>();
      var10000[4] = (String)Constants.cs<"c",21716>();
      var10000[5] = (String)Constants.cs<"c",21717>();
      var10000[6] = (String)Constants.cs<"c",21718>();
      var10000[7] = (String)Constants.cs<"c",21719>();
      var10000[8] = (String)Constants.cs<"c",21720>();
      var10000[9] = boolean.class;
      u[9] = (String)Constants.cs<"c",21721>();
      var10000[10] = long.class;
      u[10] = (String)Constants.cs<"c",21722>();
      var10000[11] = (String)Constants.cs<"c",21723>();
      var10000[12] = (String)Constants.cs<"c",21724>();
      var10000[13] = double.class;
      u[13] = (String)Constants.cs<"c",21725>();
      var10000[14] = (String)Constants.cs<"c",21726>();
      var10000[15] = (String)Constants.cs<"c",21727>();
      var10000[16] = (String)Constants.cs<"c",21728>();
      var10000[17] = (String)Constants.cs<"c",21729>();
      var10000[18] = (String)Constants.cs<"c",21730>();
      var10000[19] = int.class;
      u[19] = (String)Constants.cs<"c",21731>();
      var10000[20] = (String)Constants.cs<"c",21732>();
      var10000[21] = (String)Constants.cs<"c",21733>();
      var10000[22] = (String)Constants.cs<"c",21734>();
      var10000[23] = (String)Constants.cs<"c",21735>();
      var10000[24] = (String)Constants.cs<"c",21736>();
      var10000[25] = (String)Constants.cs<"c",21737>();
      var10000[26] = (String)Constants.cs<"c",21738>();
      var10000[27] = (String)Constants.cs<"c",21739>();
      var10000[28] = (String)Constants.cs<"c",21740>();
      var10000[29] = (String)Constants.cs<"c",21741>();
      var10000[30] = (String)Constants.cs<"c",21742>();
      var10000[31] = (String)Constants.cs<"c",21743>();
      var10000[32] = (String)Constants.cs<"c",21744>();
      var10000[33] = (String)Constants.cs<"c",21745>();
      var10000[34] = (String)Constants.cs<"c",21746>();
      var10000[35] = (String)Constants.cs<"c",21747>();
      var10000[36] = (String)Constants.cs<"c",21748>();
      var10000[37] = (String)Constants.cs<"c",21749>();
      var10000[38] = (String)Constants.cs<"c",21750>();
      var10000[39] = (String)Constants.cs<"c",21751>();
      var10000[40] = (String)Constants.cs<"c",21752>();
      var10000[41] = (String)Constants.cs<"c",21753>();
      var10000[42] = (String)Constants.cs<"c",21754>();
      var10000[43] = (String)Constants.cs<"c",21755>();
      var10000[44] = (String)Constants.cs<"c",21756>();
      var10000[45] = (String)Constants.cs<"c",21757>();
      var10000[46] = (String)Constants.cs<"c",21758>();
      var10000[47] = (String)Constants.cs<"c",21759>();
      var10000[48] = (String)Constants.cs<"c",21760>();
      var10000[49] = (String)Constants.cs<"c",21761>();
      var10000[50] = (String)Constants.cs<"c",21762>();
      var10000[51] = (String)Constants.cs<"c",21763>();
      var10000[52] = (String)Constants.cs<"c",21764>();
      var10000[53] = (String)Constants.cs<"c",21765>();
      var10000[54] = float.class;
      u[54] = (String)Constants.cs<"c",21766>();
      var10000[55] = (String)Constants.cs<"c",21767>();
      var10000[56] = (String)Constants.cs<"c",21768>();
      var10000[57] = (String)Constants.cs<"c",21769>();
      var10000[58] = (String)Constants.cs<"c",21770>();
      var10000[59] = (String)Constants.cs<"c",21771>();
      var10000[60] = (String)Constants.cs<"c",21772>();
      var10000[61] = (String)Constants.cs<"c",21773>();
      var10000[62] = (String)Constants.cs<"c",21774>();
      var10000[63] = (String)Constants.cs<"c",21775>();
      var10000[64] = (String)Constants.cs<"c",21776>();
      var10000[65] = (String)Constants.cs<"c",21777>();
      var10000[66] = (String)Constants.cs<"c",21778>();
      var10000[67] = (String)Constants.cs<"c",21779>();
      var10000[68] = (String)Constants.cs<"c",21780>();
      var10000[69] = (String)Constants.cs<"c",21781>();
      var10000[70] = (String)Constants.cs<"c",21782>();
      var10000[71] = (String)Constants.cs<"c",21783>();
      var10000[72] = (String)Constants.cs<"c",21784>();
      var10000[73] = (String)Constants.cs<"c",21785>();
      var10000[74] = (String)Constants.cs<"c",21786>();
      var10000[75] = (String)Constants.cs<"c",21787>();
      var10000[76] = (String)Constants.cs<"c",21788>();
      var10000[77] = (String)Constants.cs<"c",21789>();
      var10000[78] = (String)Constants.cs<"c",21790>();
      var10000[79] = (String)Constants.cs<"c",21791>();
      var10000[80] = (String)Constants.cs<"c",21792>();
      var10000[81] = (String)Constants.cs<"c",21793>();
      var10000[82] = (String)Constants.cs<"c",21794>();
      var10000[83] = (String)Constants.cs<"c",21795>();
      var10000[84] = (String)Constants.cs<"c",21796>();
      var10000[85] = (String)Constants.cs<"c",21797>();
      var10000[86] = (String)Constants.cs<"c",21798>();
      var10000[87] = (String)Constants.cs<"c",21799>();
      var10000[88] = (String)Constants.cs<"c",21800>();
      var10000[89] = (String)Constants.cs<"c",21801>();
      var10000[90] = (String)Constants.cs<"c",21802>();
      var10000[91] = (String)Constants.cs<"c",21803>();
      var10000[92] = (String)Constants.cs<"c",21804>();
      var10000[93] = (String)Constants.cs<"c",21805>();
      var10000[94] = (String)Constants.cs<"c",21806>();
      var10000[95] = (String)Constants.cs<"c",21807>();
      var10000[96] = (String)Constants.cs<"c",21808>();
      var10000[97] = (String)Constants.cs<"c",21809>();
      var10000[98] = (String)Constants.cs<"c",21810>();
      var10000[99] = (String)Constants.cs<"c",21811>();
      var10000[100] = (String)Constants.cs<"c",21812>();
      var10000[101] = (String)Constants.cs<"c",21813>();
      var10000[102] = (String)Constants.cs<"c",21814>();
      var10000[103] = (String)Constants.cs<"c",21815>();
      var10000[104] = (String)Constants.cs<"c",21816>();
      var10000[105] = (String)Constants.cs<"c",21817>();
      var10000[106] = (String)Constants.cs<"c",21818>();
      var10000[107] = (String)Constants.cs<"c",21819>();
      var10000[108] = (String)Constants.cs<"c",21820>();
      var10000[109] = (String)Constants.cs<"c",21821>();
      var10000[110] = (String)Constants.cs<"c",21822>();
      var10000[111] = (String)Constants.cs<"c",21823>();
      var10000[112] = (String)Constants.cs<"c",21824>();
      var10000[113] = (String)Constants.cs<"c",21825>();
      var10000[114] = (String)Constants.cs<"c",21826>();
      var10000[115] = (String)Constants.cs<"c",21827>();
      var10000[116] = (String)Constants.cs<"c",21828>();
      var10000[117] = (String)Constants.cs<"c",21829>();
      var10000[118] = (String)Constants.cs<"c",21830>();
      var10000[119] = (String)Constants.cs<"c",21831>();
      var10000[120] = (String)Constants.cs<"c",21832>();
      var10000[121] = (String)Constants.cs<"c",21833>();
      var10000[122] = (String)Constants.cs<"c",21834>();
      var10000[123] = (String)Constants.cs<"c",21835>();
      var10000[124] = (String)Constants.cs<"c",21836>();
      var10000[125] = (String)Constants.cs<"c",21837>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            t[var4] = var5;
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

   private static native Field d(Class var0, String var1, Class var2);

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     t[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",21838>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",21839>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",36359>(), 0L);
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",21840>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",36360>(), 0L);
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
                     t[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",21841>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",21842>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",21843>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",36361>(), 0L);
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
         if (var8 != 'O' && var8 != 'B' && var8 != 200 && var8 != 163) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",21844>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",21845>()))
            .append((String)Constants.cs<"c",21846>())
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",21847>() + (String)Constants.cs<"c",21848>() + var1 + (String)Constants.cs<"c",21849>() + var2.toString(), var5
         );
      }
   }
}
