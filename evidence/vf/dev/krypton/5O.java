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

public class 5O extends 5u {
   private 4e 4;
   private final 4e 2;
   private 4h 5;
   private 4X 0;
   private 4X 9;
   private 4X 3;
   private int 85;
   private int 6;
   private boolean 8;
   private static final long b = dev.krypton.d.a(-1106227985465673323L, -3905749427401919512L, MethodHandles.lookup().lookupClass()).a(39283989763701L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[97];
   private static final String[] p = new String[97];

   public _O/* $VF was: 5O*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",26208>()) & (long)Constants.cl<"c",26209>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",26210>()) & (long)Constants.cl<"c",26211>();
      int var5 = (int)(var10001 >>> 56);
      int var6 = (int)(var10001 << 8 >>> 32);
      int var7 = (int)(var10001 << 40 >>> 40);
      long var8 = (var1 ^ (long)Constants.cl<"c",26212>()) & (long)Constants.cl<"c",26213>();
      super(var3);
      this.2 = e<"k">(
         e<"k">(
            new 4e(
               (byte)var5,
               c<"d">((int)Constants.ci<"c",2897>(), (long)Constants.cl<"c",26214>() ^ var1),
               e<"h">((long)Constants.cl<"c",26215>(), var1),
               var6,
               2P.class,
               var7
            ),
            new Object[]{e<"h">((long)Constants.cl<"c",26216>(), var1), var8},
            (long)Constants.cl<"c",26217>(),
            var1
         ),
         new Object[]{e<"h">((long)Constants.cl<"c",26218>(), var1), var8},
         (long)Constants.cl<"c",26219>(),
         var1
      );
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 5*/(24 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5O.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26220 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26221 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26222 ]
      // 11: land
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 18: astore 6
      // 1a: aload 1
      // 1b: aload 6
      // 1d: ifnonnull 50
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26223 ]
      // 23: lload 2
      // 24: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26224 ]
      // 2c: lload 2
      // 2d: invokedynamic k (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2898 ]
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26225 ]
      // 37: lload 2
      // 38: lxor
      // 39: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: if_icmpne b7
      // 41: goto 48
      // 44: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: aload 1
      // 49: goto 50
      // 4c: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26226 ]
      // 53: lload 2
      // 54: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: aload 6
      // 5b: ifnonnull 92
      // 5e: bipush 1
      // 5f: if_icmpne b7
      // 62: goto 69
      // 65: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 0
      // 6a: aload 6
      // 6c: ifnonnull 96
      // 6f: goto 76
      // 72: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75: athrow
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26227 ]
      // 79: lload 2
      // 7a: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26228 ]
      // 82: lload 2
      // 83: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: instanceof dev/krypton/56
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: ifne b7
      // 95: aload 0
      // 96: lload 4
      // 98: bipush 0
      // 99: bipush 2
      // 9a: anewarray 102
      // 9d: dup_x1
      // 9e: swap
      // 9f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a2: bipush 1
      // a3: swap
      // a4: aastore
      // a5: dup_x2
      // a6: dup_x2
      // a7: pop
      // a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ab: bipush 0
      // ac: swap
      // ad: aastore
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26229 ]
      // b1: lload 2
      // b2: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: return
   }

   @3T
   public void _/* $VF was: 9*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5O.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26230 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26231 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26232 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26233 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26234 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26235 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26236 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26237 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26238 ]
      // 032: land
      // 033: lstore 10
      // 035: pop2
      // 036: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 039: astore 12
      // 03b: aload 0
      // 03c: aload 12
      // 03e: ifnonnull 070
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26239 ]
      // 044: lload 2
      // 045: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ifle 06f
      // 04d: goto 054
      // 050: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 053: athrow
      // 054: aload 0
      // 055: dup
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26240 ]
      // 059: lload 2
      // 05a: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: bipush 1
      // 060: isub
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26241 ]
      // 064: lload 2
      // 065: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: return
      // 06b: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06e: athrow
      // 06f: aload 0
      // 070: aload 12
      // 072: ifnonnull 097
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26242 ]
      // 078: lload 2
      // 079: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26243 ]
      // 081: lload 2
      // 082: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ifnonnull 096
      // 08a: goto 091
      // 08d: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 090: athrow
      // 091: return
      // 092: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: aload 0
      // 097: lconst_0
      // 098: lload 6
      // 09a: bipush 2
      // 09b: anewarray 102
      // 09e: dup_x2
      // 09f: dup_x2
      // 0a0: pop
      // 0a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a4: bipush 1
      // 0a5: swap
      // 0a6: aastore
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26244 ]
      // 0b3: lload 2
      // 0b4: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: l2i
      // 0ba: istore 13
      // 0bc: aload 0
      // 0bd: aload 12
      // 0bf: ifnonnull 7b1
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26245 ]
      // 0c5: lload 2
      // 0c6: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: lload 4
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26246 ]
      // 0d0: lload 2
      // 0d1: invokedynamic h (JJ)Ldev/krypton/0U; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: bipush 2
      // 0d7: anewarray 102
      // 0da: dup_x1
      // 0db: swap
      // 0dc: bipush 1
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x2
      // 0e0: dup_x2
      // 0e1: pop
      // 0e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26247 ]
      // 0eb: lload 2
      // 0ec: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifeq 7a9
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26248 ]
      // 0ff: lload 2
      // 100: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26249 ]
      // 108: lload 2
      // 109: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26250 ]
      // 111: lload 2
      // 112: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: astore 15
      // 119: aload 12
      // 11b: ifnonnull 173
      // 11e: aload 15
      // 120: instanceof net/minecraft/class_1707
      // 123: ifeq 139
      // 126: goto 12d
      // 129: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12c: athrow
      // 12d: aload 15
      // 12f: checkcast net/minecraft/class_1707
      // 132: astore 14
      // 134: aload 12
      // 136: ifnull 174
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26251 ]
      // 13c: lload 2
      // 13d: invokedynamic h (JJ)Lnet/minecraft/class_3675$class_307; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: bipush 1
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26252 ]
      // 146: lload 2
      // 147: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_3675$class_306; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26253 ]
      // 14f: lload 2
      // 150: invokedynamic l (Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 0
      // 156: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2899 ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26254 ]
      // 15c: lload 2
      // 15d: lxor
      // 15e: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26255 ]
      // 166: lload 2
      // 167: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: goto 173
      // 16f: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 172: athrow
      // 173: return
      // 174: aload 0
      // 175: aload 12
      // 177: ifnonnull 2e4
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26256 ]
      // 17d: lload 2
      // 17e: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: lload 4
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26257 ]
      // 188: lload 2
      // 189: invokedynamic h (JJ)Ldev/krypton/2P; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: bipush 2
      // 18f: anewarray 102
      // 192: dup_x1
      // 193: swap
      // 194: bipush 1
      // 195: swap
      // 196: aastore
      // 197: dup_x2
      // 198: dup_x2
      // 199: pop
      // 19a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19d: bipush 0
      // 19e: swap
      // 19f: aastore
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26258 ]
      // 1a3: lload 2
      // 1a4: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ifeq 2e3
      // 1ac: goto 1b3
      // 1af: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b2: athrow
      // 1b3: bipush 0
      // 1b4: istore 15
      // 1b6: iload 15
      // 1b8: iload 13
      // 1ba: if_icmpge 29a
      // 1bd: aload 14
      // 1bf: iload 15
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26259 ]
      // 1c4: lload 2
      // 1c5: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26260 ]
      // 1cd: lload 2
      // 1ce: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: aload 0
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26261 ]
      // 1d7: lload 2
      // 1d8: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: lload 8
      // 1df: bipush 1
      // 1e0: anewarray 102
      // 1e3: dup_x2
      // 1e4: dup_x2
      // 1e5: pop
      // 1e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e9: bipush 0
      // 1ea: swap
      // 1eb: aastore
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26262 ]
      // 1ef: lload 2
      // 1f0: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26263 ]
      // 1f8: lload 2
      // 1f9: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ifeq 292
      // 201: aload 0
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26264 ]
      // 205: lload 2
      // 206: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26265 ]
      // 20e: lload 2
      // 20f: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 0
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26266 ]
      // 218: lload 2
      // 219: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26267 ]
      // 221: lload 2
      // 222: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26268 ]
      // 22a: lload 2
      // 22b: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26269 ]
      // 233: lload 2
      // 234: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: iload 15
      // 23b: bipush 1
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26270 ]
      // 23f: lload 2
      // 240: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: aload 0
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26271 ]
      // 249: lload 2
      // 24a: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26272 ]
      // 252: lload 2
      // 253: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26273 ]
      // 25b: lload 2
      // 25c: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: aload 0
      // 262: aload 0
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26274 ]
      // 266: lload 2
      // 267: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: lload 10
      // 26e: bipush 1
      // 26f: anewarray 102
      // 272: dup_x2
      // 273: dup_x2
      // 274: pop
      // 275: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 278: bipush 0
      // 279: swap
      // 27a: aastore
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26275 ]
      // 27e: lload 2
      // 27f: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26276 ]
      // 287: lload 2
      // 288: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: return
      // 28e: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 291: athrow
      // 292: iinc 15 1
      // 295: aload 12
      // 297: ifnull 1b6
      // 29a: aload 0
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26277 ]
      // 29e: lload 2
      // 29f: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26278 ]
      // 2a7: lload 2
      // 2a8: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26279 ]
      // 2b0: lload 2
      // 2b1: invokedynamic k (Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: aload 0
      // 2b7: aload 0
      // 2b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26280 ]
      // 2bb: lload 2
      // 2bc: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: lload 10
      // 2c3: bipush 1
      // 2c4: anewarray 102
      // 2c7: dup_x2
      // 2c8: dup_x2
      // 2c9: pop
      // 2ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cd: bipush 0
      // 2ce: swap
      // 2cf: aastore
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26281 ]
      // 2d3: lload 2
      // 2d4: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26282 ]
      // 2dc: lload 2
      // 2dd: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: return
      // 2e3: aload 0
      // 2e4: aload 12
      // 2e6: ifnonnull 378
      // 2e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26283 ]
      // 2ec: lload 2
      // 2ed: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26284 ]
      // 2f5: lload 2
      // 2f6: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26285 ]
      // 2fe: lload 2
      // 2ff: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2900 ]
      // 307: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26286 ]
      // 30a: lload 2
      // 30b: lxor
      // 30c: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26287 ]
      // 314: lload 2
      // 315: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26288 ]
      // 31d: lload 2
      // 31e: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26289 ]
      // 326: lload 2
      // 327: invokedynamic h (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26290 ]
      // 32f: lload 2
      // 330: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: ifne 377
      // 338: goto 33f
      // 33b: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33e: athrow
      // 33f: aload 0
      // 340: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26291 ]
      // 343: lload 2
      // 344: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26292 ]
      // 34c: lload 2
      // 34d: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26293 ]
      // 355: lload 2
      // 356: invokedynamic k (Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: aload 0
      // 35c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2901 ]
      // 35f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26294 ]
      // 362: lload 2
      // 363: lxor
      // 364: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26295 ]
      // 36c: lload 2
      // 36d: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: return
      // 373: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 376: athrow
      // 377: aload 0
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26296 ]
      // 37b: lload 2
      // 37c: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: aload 12
      // 383: ifnonnull 425
      // 386: aload 0
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26297 ]
      // 38a: lload 2
      // 38b: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: lload 10
      // 392: bipush 1
      // 393: anewarray 102
      // 396: dup_x2
      // 397: dup_x2
      // 398: pop
      // 399: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39c: bipush 0
      // 39d: swap
      // 39e: aastore
      // 39f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26298 ]
      // 3a2: lload 2
      // 3a3: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: if_icmplt 424
      // 3ab: goto 3b2
      // 3ae: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b1: athrow
      // 3b2: aload 0
      // 3b3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2902 ]
      // 3b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26299 ]
      // 3b9: lload 2
      // 3ba: lxor
      // 3bb: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26300 ]
      // 3c3: lload 2
      // 3c4: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: aload 0
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26301 ]
      // 3cd: lload 2
      // 3ce: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26302 ]
      // 3d6: lload 2
      // 3d7: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26303 ]
      // 3df: lload 2
      // 3e0: invokedynamic k (Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: aload 0
      // 3e6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2903 ]
      // 3e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26304 ]
      // 3ec: lload 2
      // 3ed: lxor
      // 3ee: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: aload 0
      // 3f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26305 ]
      // 3f7: lload 2
      // 3f8: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: lload 10
      // 3ff: bipush 1
      // 400: anewarray 102
      // 403: dup_x2
      // 404: dup_x2
      // 405: pop
      // 406: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 409: bipush 0
      // 40a: swap
      // 40b: aastore
      // 40c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26306 ]
      // 40f: lload 2
      // 410: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: imul
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26307 ]
      // 419: lload 2
      // 41a: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: return
      // 420: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 423: athrow
      // 424: bipush 1
      // 425: istore 15
      // 427: bipush 0
      // 428: istore 16
      // 42a: bipush 0
      // 42b: istore 17
      // 42d: iload 17
      // 42f: iload 13
      // 431: if_icmpge 51f
      // 434: aload 0
      // 435: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26308 ]
      // 438: lload 2
      // 439: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: aload 12
      // 440: ifnonnull 758
      // 443: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26309 ]
      // 446: lload 2
      // 447: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26310 ]
      // 44f: lload 2
      // 450: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: iload 17
      // 457: aload 12
      // 459: ifnonnull 4de
      // 45c: goto 463
      // 45f: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 462: athrow
      // 463: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26311 ]
      // 466: lload 2
      // 467: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26312 ]
      // 46f: lload 2
      // 470: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: aload 0
      // 476: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26313 ]
      // 479: lload 2
      // 47a: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: lload 8
      // 481: bipush 1
      // 482: anewarray 102
      // 485: dup_x2
      // 486: dup_x2
      // 487: pop
      // 488: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48b: bipush 0
      // 48c: swap
      // 48d: aastore
      // 48e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26314 ]
      // 491: lload 2
      // 492: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26315 ]
      // 49a: lload 2
      // 49b: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: ifeq 4b9
      // 4a3: goto 4aa
      // 4a6: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4a9: athrow
      // 4aa: iinc 16 1
      // 4ad: aload 12
      // 4af: ifnull 510
      // 4b2: goto 4b9
      // 4b5: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b8: athrow
      // 4b9: aload 0
      // 4ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26316 ]
      // 4bd: lload 2
      // 4be: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26317 ]
      // 4c6: lload 2
      // 4c7: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26318 ]
      // 4cf: lload 2
      // 4d0: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: iload 17
      // 4d7: goto 4de
      // 4da: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4dd: athrow
      // 4de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26319 ]
      // 4e1: lload 2
      // 4e2: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26320 ]
      // 4ea: lload 2
      // 4eb: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26321 ]
      // 4f3: lload 2
      // 4f4: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: aload 12
      // 4fb: ifnonnull 509
      // 4fe: ifne 510
      // 501: goto 508
      // 504: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 507: athrow
      // 508: bipush 0
      // 509: istore 15
      // 50b: aload 12
      // 50d: ifnull 51f
      // 510: iinc 17 1
      // 513: aload 12
      // 515: ifnull 42d
      // 518: goto 51f
      // 51b: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 51e: athrow
      // 51f: iload 16
      // 521: aload 12
      // 523: ifnonnull 542
      // 526: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2904 ]
      // 529: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26322 ]
      // 52c: lload 2
      // 52d: lxor
      // 52e: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 533: if_icmpeq 540
      // 536: goto 53d
      // 539: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53c: athrow
      // 53d: bipush 0
      // 53e: istore 15
      // 540: iload 15
      // 542: aload 12
      // 544: ifnonnull 63e
      // 547: ifeq 621
      // 54a: goto 551
      // 54d: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 550: athrow
      // 551: aload 0
      // 552: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26323 ]
      // 555: lload 2
      // 556: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26324 ]
      // 55e: lload 2
      // 55f: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: aload 0
      // 565: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26325 ]
      // 568: lload 2
      // 569: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26326 ]
      // 571: lload 2
      // 572: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 577: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26327 ]
      // 57a: lload 2
      // 57b: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 580: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26328 ]
      // 583: lload 2
      // 584: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2905 ]
      // 58c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26329 ]
      // 58f: lload 2
      // 590: lxor
      // 591: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 596: bipush 1
      // 597: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26330 ]
      // 59a: lload 2
      // 59b: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a0: aload 0
      // 5a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26331 ]
      // 5a4: lload 2
      // 5a5: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26332 ]
      // 5ad: lload 2
      // 5ae: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26333 ]
      // 5b6: lload 2
      // 5b7: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: aload 12
      // 5be: aload 0
      // 5bf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2906 ]
      // 5c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26334 ]
      // 5c5: lload 2
      // 5c6: lxor
      // 5c7: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26335 ]
      // 5cf: lload 2
      // 5d0: invokedynamic b (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d5: aload 0
      // 5d6: aload 0
      // 5d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26336 ]
      // 5da: lload 2
      // 5db: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e0: lload 10
      // 5e2: bipush 1
      // 5e3: anewarray 102
      // 5e6: dup_x2
      // 5e7: dup_x2
      // 5e8: pop
      // 5e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ec: bipush 0
      // 5ed: swap
      // 5ee: aastore
      // 5ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26337 ]
      // 5f2: lload 2
      // 5f3: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26338 ]
      // 5fb: lload 2
      // 5fc: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 601: aload 0
      // 602: dup
      // 603: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26339 ]
      // 606: lload 2
      // 607: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: bipush 1
      // 60d: iadd
      // 60e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26340 ]
      // 611: lload 2
      // 612: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 617: ifnull 7a4
      // 61a: goto 621
      // 61d: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 620: athrow
      // 621: aload 0
      // 622: aload 12
      // 624: ifnonnull 6ee
      // 627: goto 62e
      // 62a: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 62d: athrow
      // 62e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26341 ]
      // 631: lload 2
      // 632: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 637: goto 63e
      // 63a: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 63d: athrow
      // 63e: ifeq 6e6
      // 641: aload 0
      // 642: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2907 ]
      // 645: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26342 ]
      // 648: lload 2
      // 649: lxor
      // 64a: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26343 ]
      // 652: lload 2
      // 653: invokedynamic b (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 658: aload 12
      // 65a: aload 0
      // 65b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26344 ]
      // 65e: lload 2
      // 65f: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 664: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26345 ]
      // 667: lload 2
      // 668: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66d: aload 0
      // 66e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26346 ]
      // 671: lload 2
      // 672: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 677: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26347 ]
      // 67a: lload 2
      // 67b: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26348 ]
      // 683: lload 2
      // 684: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 689: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26349 ]
      // 68c: lload 2
      // 68d: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 692: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2908 ]
      // 695: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26350 ]
      // 698: lload 2
      // 699: lxor
      // 69a: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69f: bipush 0
      // 6a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26351 ]
      // 6a3: lload 2
      // 6a4: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: aload 0
      // 6aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26352 ]
      // 6ad: lload 2
      // 6ae: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26353 ]
      // 6b6: lload 2
      // 6b7: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26354 ]
      // 6bf: lload 2
      // 6c0: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c5: aload 0
      // 6c6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2909 ]
      // 6c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26355 ]
      // 6cc: lload 2
      // 6cd: lxor
      // 6ce: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26356 ]
      // 6d6: lload 2
      // 6d7: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dc: ifnull 7a4
      // 6df: goto 6e6
      // 6e2: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e5: athrow
      // 6e6: aload 0
      // 6e7: goto 6ee
      // 6ea: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6ed: athrow
      // 6ee: aload 12
      // 6f0: ifnonnull 76b
      // 6f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26357 ]
      // 6f6: lload 2
      // 6f7: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fc: ifeq 74e
      // 6ff: goto 706
      // 702: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 705: athrow
      // 706: aload 0
      // 707: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2910 ]
      // 70a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26358 ]
      // 70d: lload 2
      // 70e: lxor
      // 70f: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 714: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26359 ]
      // 717: lload 2
      // 718: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71d: aload 0
      // 71e: aload 0
      // 71f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26360 ]
      // 722: lload 2
      // 723: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 728: lload 10
      // 72a: bipush 1
      // 72b: anewarray 102
      // 72e: dup_x2
      // 72f: dup_x2
      // 730: pop
      // 731: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 734: bipush 0
      // 735: swap
      // 736: aastore
      // 737: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26361 ]
      // 73a: lload 2
      // 73b: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 740: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26362 ]
      // 743: lload 2
      // 744: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 749: return
      // 74a: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 74d: athrow
      // 74e: aload 0
      // 74f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26363 ]
      // 752: lload 2
      // 753: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 758: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26364 ]
      // 75b: lload 2
      // 75c: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 761: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26365 ]
      // 764: lload 2
      // 765: invokedynamic k (Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76a: aload 0
      // 76b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2911 ]
      // 76e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26366 ]
      // 771: lload 2
      // 772: lxor
      // 773: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 778: aload 0
      // 779: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26367 ]
      // 77c: lload 2
      // 77d: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 782: lload 10
      // 784: bipush 1
      // 785: anewarray 102
      // 788: dup_x2
      // 789: dup_x2
      // 78a: pop
      // 78b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78e: bipush 0
      // 78f: swap
      // 790: aastore
      // 791: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26368 ]
      // 794: lload 2
      // 795: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: imul
      // 79b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26369 ]
      // 79e: lload 2
      // 79f: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a4: aload 12
      // 7a6: ifnull f14
      // 7a9: aload 0
      // 7aa: goto 7b1
      // 7ad: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7b0: athrow
      // 7b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26370 ]
      // 7b4: lload 2
      // 7b5: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26371 ]
      // 7bd: lload 2
      // 7be: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26372 ]
      // 7c6: lload 2
      // 7c7: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cc: astore 15
      // 7ce: aload 12
      // 7d0: ifnonnull 835
      // 7d3: aload 15
      // 7d5: instanceof net/minecraft/class_1707
      // 7d8: ifeq 7ee
      // 7db: goto 7e2
      // 7de: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e1: athrow
      // 7e2: aload 15
      // 7e4: checkcast net/minecraft/class_1707
      // 7e7: astore 14
      // 7e9: aload 12
      // 7eb: ifnull 836
      // 7ee: aload 0
      // 7ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26373 ]
      // 7f2: lload 2
      // 7f3: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26374 ]
      // 7fb: lload 2
      // 7fc: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 801: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2912 ]
      // 804: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26375 ]
      // 807: lload 2
      // 808: lxor
      // 809: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/5O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26376 ]
      // 811: lload 2
      // 812: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 817: aload 0
      // 818: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2913 ]
      // 81b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26377 ]
      // 81e: lload 2
      // 81f: lxor
      // 820: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 825: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26378 ]
      // 828: lload 2
      // 829: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82e: goto 835
      // 831: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 834: athrow
      // 835: return
      // 836: aload 0
      // 837: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26379 ]
      // 83a: lload 2
      // 83b: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 840: aload 12
      // 842: ifnonnull 867
      // 845: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26380 ]
      // 848: lload 2
      // 849: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84e: ifnonnull 85d
      // 851: goto 858
      // 854: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 857: athrow
      // 858: return
      // 859: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 85c: athrow
      // 85d: aload 0
      // 85e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26381 ]
      // 861: lload 2
      // 862: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 867: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26382 ]
      // 86a: lload 2
      // 86b: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 870: aload 12
      // 872: ifnonnull 94d
      // 875: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26383 ]
      // 878: lload 2
      // 879: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26384 ]
      // 881: lload 2
      // 882: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 887: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2914 ]
      // 88a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26385 ]
      // 88d: lload 2
      // 88e: lxor
      // 88f: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/5O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 894: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26386 ]
      // 897: lload 2
      // 898: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89d: ifeq 92e
      // 8a0: goto 8a7
      // 8a3: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8a6: athrow
      // 8a7: aload 0
      // 8a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26387 ]
      // 8ab: lload 2
      // 8ac: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26388 ]
      // 8b4: lload 2
      // 8b5: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ba: aload 0
      // 8bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26389 ]
      // 8be: lload 2
      // 8bf: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26390 ]
      // 8c7: lload 2
      // 8c8: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26391 ]
      // 8d0: lload 2
      // 8d1: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26392 ]
      // 8d9: lload 2
      // 8da: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2915 ]
      // 8e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26393 ]
      // 8e5: lload 2
      // 8e6: lxor
      // 8e7: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ec: bipush 0
      // 8ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26394 ]
      // 8f0: lload 2
      // 8f1: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f6: aload 0
      // 8f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26395 ]
      // 8fa: lload 2
      // 8fb: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 900: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26396 ]
      // 903: lload 2
      // 904: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 909: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26397 ]
      // 90c: lload 2
      // 90d: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 912: aload 0
      // 913: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2916 ]
      // 916: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26398 ]
      // 919: lload 2
      // 91a: lxor
      // 91b: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 920: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26399 ]
      // 923: lload 2
      // 924: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 929: return
      // 92a: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 92d: athrow
      // 92e: aload 0
      // 92f: aload 12
      // 931: ifnonnull a63
      // 934: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26400 ]
      // 937: lload 2
      // 938: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26401 ]
      // 940: lload 2
      // 941: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 946: goto 94d
      // 949: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 94c: athrow
      // 94d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26402 ]
      // 950: lload 2
      // 951: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 956: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26403 ]
      // 959: lload 2
      // 95a: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2917 ]
      // 962: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26404 ]
      // 965: lload 2
      // 966: lxor
      // 967: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/5O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26405 ]
      // 96f: lload 2
      // 970: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 975: ifeq a62
      // 978: bipush 0
      // 979: istore 15
      // 97b: iload 15
      // 97d: iload 13
      // 97f: if_icmpge a4a
      // 982: aload 14
      // 984: iload 15
      // 986: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26406 ]
      // 989: lload 2
      // 98a: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26407 ]
      // 992: lload 2
      // 993: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 998: aload 0
      // 999: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26408 ]
      // 99c: lload 2
      // 99d: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a2: lload 8
      // 9a4: bipush 1
      // 9a5: anewarray 102
      // 9a8: dup_x2
      // 9a9: dup_x2
      // 9aa: pop
      // 9ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9ae: bipush 0
      // 9af: swap
      // 9b0: aastore
      // 9b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26409 ]
      // 9b4: lload 2
      // 9b5: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26410 ]
      // 9bd: lload 2
      // 9be: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c3: ifeq a42
      // 9c6: aload 0
      // 9c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26411 ]
      // 9ca: lload 2
      // 9cb: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26412 ]
      // 9d3: lload 2
      // 9d4: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d9: aload 0
      // 9da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26413 ]
      // 9dd: lload 2
      // 9de: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26414 ]
      // 9e6: lload 2
      // 9e7: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26415 ]
      // 9ef: lload 2
      // 9f0: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26416 ]
      // 9f8: lload 2
      // 9f9: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fe: iload 15
      // a00: bipush 0
      // a01: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26417 ]
      // a04: lload 2
      // a05: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0a: aload 0
      // a0b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26418 ]
      // a0e: lload 2
      // a0f: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26419 ]
      // a17: lload 2
      // a18: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26420 ]
      // a20: lload 2
      // a21: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a26: aload 0
      // a27: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2918 ]
      // a2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26421 ]
      // a2d: lload 2
      // a2e: lxor
      // a2f: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26422 ]
      // a37: lload 2
      // a38: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3d: return
      // a3e: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a41: athrow
      // a42: iinc 15 1
      // a45: aload 12
      // a47: ifnull 97b
      // a4a: aload 0
      // a4b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2919 ]
      // a4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26423 ]
      // a51: lload 2
      // a52: lxor
      // a53: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26424 ]
      // a5b: lload 2
      // a5c: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a61: return
      // a62: aload 0
      // a63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26425 ]
      // a66: lload 2
      // a67: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26426 ]
      // a6f: lload 2
      // a70: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26427 ]
      // a78: lload 2
      // a79: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7e: aload 12
      // a80: ifnonnull c61
      // a83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26428 ]
      // a86: lload 2
      // a87: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2920 ]
      // a8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26429 ]
      // a92: lload 2
      // a93: lxor
      // a94: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/5O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26430 ]
      // a9c: lload 2
      // a9d: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa2: ifeq c45
      // aa5: goto aac
      // aa8: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // aab: athrow
      // aac: aload 14
      // aae: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2921 ]
      // ab1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26431 ]
      // ab4: lload 2
      // ab5: lxor
      // ab6: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // abb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26432 ]
      // abe: lload 2
      // abf: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26433 ]
      // ac7: lload 2
      // ac8: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // acd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26434 ]
      // ad0: lload 2
      // ad1: invokedynamic h (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad6: aload 12
      // ad8: ifnonnull ba6
      // adb: goto ae2
      // ade: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ae1: athrow
      // ae2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26435 ]
      // ae5: lload 2
      // ae6: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aeb: ifeq b7c
      // aee: goto af5
      // af1: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // af4: athrow
      // af5: aload 0
      // af6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26436 ]
      // af9: lload 2
      // afa: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26437 ]
      // b02: lload 2
      // b03: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b08: aload 0
      // b09: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26438 ]
      // b0c: lload 2
      // b0d: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26439 ]
      // b15: lload 2
      // b16: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26440 ]
      // b1e: lload 2
      // b1f: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26441 ]
      // b27: lload 2
      // b28: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2922 ]
      // b30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26442 ]
      // b33: lload 2
      // b34: lxor
      // b35: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3a: bipush 0
      // b3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26443 ]
      // b3e: lload 2
      // b3f: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b44: aload 0
      // b45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26444 ]
      // b48: lload 2
      // b49: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26445 ]
      // b51: lload 2
      // b52: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26446 ]
      // b5a: lload 2
      // b5b: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b60: aload 0
      // b61: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2923 ]
      // b64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26447 ]
      // b67: lload 2
      // b68: lxor
      // b69: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26448 ]
      // b71: lload 2
      // b72: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b77: return
      // b78: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b7b: athrow
      // b7c: aload 14
      // b7e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2924 ]
      // b81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26449 ]
      // b84: lload 2
      // b85: lxor
      // b86: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26450 ]
      // b8e: lload 2
      // b8f: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26451 ]
      // b97: lload 2
      // b98: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26452 ]
      // ba0: lload 2
      // ba1: invokedynamic h (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26453 ]
      // ba9: lload 2
      // baa: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // baf: aload 12
      // bb1: ifnonnull c80
      // bb4: ifeq c45
      // bb7: goto bbe
      // bba: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bbd: athrow
      // bbe: aload 0
      // bbf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26454 ]
      // bc2: lload 2
      // bc3: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26455 ]
      // bcb: lload 2
      // bcc: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd1: aload 0
      // bd2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26456 ]
      // bd5: lload 2
      // bd6: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26457 ]
      // bde: lload 2
      // bdf: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26458 ]
      // be7: lload 2
      // be8: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26459 ]
      // bf0: lload 2
      // bf1: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2925 ]
      // bf9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26460 ]
      // bfc: lload 2
      // bfd: lxor
      // bfe: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c03: bipush 0
      // c04: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26461 ]
      // c07: lload 2
      // c08: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0d: aload 0
      // c0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26462 ]
      // c11: lload 2
      // c12: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26463 ]
      // c1a: lload 2
      // c1b: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26464 ]
      // c23: lload 2
      // c24: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c29: aload 0
      // c2a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2926 ]
      // c2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26465 ]
      // c30: lload 2
      // c31: lxor
      // c32: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26466 ]
      // c3a: lload 2
      // c3b: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c40: return
      // c41: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c44: athrow
      // c45: aload 0
      // c46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26467 ]
      // c49: lload 2
      // c4a: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26468 ]
      // c52: lload 2
      // c53: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26469 ]
      // c5b: lload 2
      // c5c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26470 ]
      // c64: lload 2
      // c65: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2927 ]
      // c6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26471 ]
      // c70: lload 2
      // c71: lxor
      // c72: invokedynamic v (IJ)Ljava/lang/String; bsm=dev/krypton/5O.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26472 ]
      // c7a: lload 2
      // c7b: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c80: aload 12
      // c82: ifnonnull c90
      // c85: ifeq f14
      // c88: goto c8f
      // c8b: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c8e: athrow
      // c8f: bipush 0
      // c90: istore 15
      // c92: iload 15
      // c94: iload 13
      // c96: if_icmpge e67
      // c99: aload 14
      // c9b: iload 15
      // c9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26473 ]
      // ca0: lload 2
      // ca1: invokedynamic k (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26474 ]
      // ca9: lload 2
      // caa: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // caf: aload 0
      // cb0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26475 ]
      // cb3: lload 2
      // cb4: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4h; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb9: lload 8
      // cbb: bipush 1
      // cbc: anewarray 102
      // cbf: dup_x2
      // cc0: dup_x2
      // cc1: pop
      // cc2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cc5: bipush 0
      // cc6: swap
      // cc7: aastore
      // cc8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26476 ]
      // ccb: lload 2
      // ccc: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26477 ]
      // cd4: lload 2
      // cd5: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cda: aload 12
      // cdc: ifnonnull d97
      // cdf: ifeq e5f
      // ce2: goto ce9
      // ce5: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ce8: athrow
      // ce9: aload 0
      // cea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26478 ]
      // ced: lload 2
      // cee: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26479 ]
      // cf6: lload 2
      // cf7: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfc: aload 0
      // cfd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26480 ]
      // d00: lload 2
      // d01: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d06: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26481 ]
      // d09: lload 2
      // d0a: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26482 ]
      // d12: lload 2
      // d13: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26483 ]
      // d1b: lload 2
      // d1c: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d21: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2928 ]
      // d24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26484 ]
      // d27: lload 2
      // d28: lxor
      // d29: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2e: bipush 0
      // d2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26485 ]
      // d32: lload 2
      // d33: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d38: aload 0
      // d39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26486 ]
      // d3c: lload 2
      // d3d: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26487 ]
      // d45: lload 2
      // d46: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26488 ]
      // d4e: lload 2
      // d4f: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d54: aload 12
      // d56: ifnonnull e5e
      // d59: goto d60
      // d5c: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d5f: athrow
      // d60: aload 0
      // d61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26489 ]
      // d64: lload 2
      // d65: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6a: lload 4
      // d6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26490 ]
      // d6f: lload 2
      // d70: invokedynamic h (JJ)Ldev/krypton/2P; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d75: bipush 2
      // d76: anewarray 102
      // d79: dup_x1
      // d7a: swap
      // d7b: bipush 1
      // d7c: swap
      // d7d: aastore
      // d7e: dup_x2
      // d7f: dup_x2
      // d80: pop
      // d81: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d84: bipush 0
      // d85: swap
      // d86: aastore
      // d87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26491 ]
      // d8a: lload 2
      // d8b: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d90: goto d97
      // d93: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d96: athrow
      // d97: ifeq e32
      // d9a: aload 0
      // d9b: aload 12
      // d9d: ifnonnull e33
      // da0: goto da7
      // da3: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // da6: athrow
      // da7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26492 ]
      // daa: lload 2
      // dab: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db0: aload 0
      // db1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26493 ]
      // db4: lload 2
      // db5: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dba: lload 10
      // dbc: bipush 1
      // dbd: anewarray 102
      // dc0: dup_x2
      // dc1: dup_x2
      // dc2: pop
      // dc3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // dc6: bipush 0
      // dc7: swap
      // dc8: aastore
      // dc9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26494 ]
      // dcc: lload 2
      // dcd: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd2: if_icmplt e32
      // dd5: goto ddc
      // dd8: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ddb: athrow
      // ddc: aload 0
      // ddd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2929 ]
      // de0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26495 ]
      // de3: lload 2
      // de4: lxor
      // de5: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26496 ]
      // ded: lload 2
      // dee: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df3: aload 0
      // df4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2930 ]
      // df7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26497 ]
      // dfa: lload 2
      // dfb: lxor
      // dfc: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e01: aload 0
      // e02: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26498 ]
      // e05: lload 2
      // e06: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0b: lload 10
      // e0d: bipush 1
      // e0e: anewarray 102
      // e11: dup_x2
      // e12: dup_x2
      // e13: pop
      // e14: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e17: bipush 0
      // e18: swap
      // e19: aastore
      // e1a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26499 ]
      // e1d: lload 2
      // e1e: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e23: imul
      // e24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26500 ]
      // e27: lload 2
      // e28: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2d: return
      // e2e: invokestatic dev/krypton/5O.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e31: athrow
      // e32: aload 0
      // e33: aload 0
      // e34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26501 ]
      // e37: lload 2
      // e38: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3d: lload 10
      // e3f: bipush 1
      // e40: anewarray 102
      // e43: dup_x2
      // e44: dup_x2
      // e45: pop
      // e46: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e49: bipush 0
      // e4a: swap
      // e4b: aastore
      // e4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26502 ]
      // e4f: lload 2
      // e50: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26503 ]
      // e58: lload 2
      // e59: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5e: return
      // e5f: iinc 15 1
      // e62: aload 12
      // e64: ifnull c92
      // e67: aload 0
      // e68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26504 ]
      // e6b: lload 2
      // e6c: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26505 ]
      // e74: lload 2
      // e75: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7a: aload 0
      // e7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26506 ]
      // e7e: lload 2
      // e7f: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26507 ]
      // e87: lload 2
      // e88: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26508 ]
      // e90: lload 2
      // e91: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26509 ]
      // e99: lload 2
      // e9a: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2931 ]
      // ea2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26510 ]
      // ea5: lload 2
      // ea6: lxor
      // ea7: invokedynamic d (IJ)I bsm=dev/krypton/5O.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eac: bipush 0
      // ead: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26511 ]
      // eb0: lload 2
      // eb1: invokedynamic h (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb6: aload 0
      // eb7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26512 ]
      // eba: lload 2
      // ebb: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26513 ]
      // ec3: lload 2
      // ec4: invokedynamic ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26514 ]
      // ecc: lload 2
      // ecd: invokedynamic k (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ed2: aload 0
      // ed3: dup
      // ed4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26515 ]
      // ed7: lload 2
      // ed8: invokedynamic ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // edd: bipush 1
      // ede: iadd
      // edf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26516 ]
      // ee2: lload 2
      // ee3: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ee8: aload 0
      // ee9: aload 0
      // eea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26517 ]
      // eed: lload 2
      // eee: invokedynamic ä (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef3: lload 10
      // ef5: bipush 1
      // ef6: anewarray 102
      // ef9: dup_x2
      // efa: dup_x2
      // efb: pop
      // efc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // eff: bipush 0
      // f00: swap
      // f01: aastore
      // f02: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26518 ]
      // f05: lload 2
      // f06: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26519 ]
      // f0e: lload 2
      // f0f: invokedynamic b (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5O.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f14: return
   }

   private Boolean _/* $VF was: 7*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",26520>()) & (long)Constants.cl<"c",26521>();
      return e<"l">(
         e<"k">(
            e<"ä">(this, (long)Constants.cl<"c",26522>(), var1),
            new Object[]{var3, e<"h">((long)Constants.cl<"c",26523>(), var1)},
            (long)Constants.cl<"c",26524>(),
            var1
         ),
         (long)Constants.cl<"c",26525>(),
         var1
      );
   }

   static {
      a.b804821ee8d998c32.a.init(5O.class, 104);
      b();
      long var11 = b ^ 38029832799060L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = ";(tCh\u009b'\u001eçò\u0014¾r\u0015³\u0095Û\u001d<R\u00adÐ\u0086ü\u0096¯ÊyÝ\u0087nj è\u009e2«Ö¼Ò\u0006\u001aVÎô\u001a\u00ad\u0085F8*^\rGG\u0000\u000euéÈirÄ\u001f¯\u0010\u009ae_\u0006\u0083¦\u0083\u0010\u0016\u0001\u0015_²Ë`-";
      int var19 = ";(tCh\u009b'\u001eçò\u0014¾r\u0015³\u0095Û\u001d<R\u00adÐ\u0086ü\u0096¯ÊyÝ\u0087nj è\u009e2«Ö¼Ò\u0006\u001aVÎô\u001a\u00ad\u0085F8*^\rGG\u0000\u000euéÈirÄ\u001f¯\u0010\u009ae_\u0006\u0083¦\u0083\u0010\u0016\u0001\u0015_²Ë`-"
         .length();
      char var16 = ' ';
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
                     d = new String[5];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[28];
                     int var3 = 0;
                     String var4 = "¯×\u008b\u008d?ThÄæ¯Õ\f\u0096X\u009bíÙÞxÓÒJæ`Û¹Â´*kvþW'¨#\u0082}s7\u0099ì¦\u008e\u0018É\u0013®\u0093ÅÈI¾ë»w\u0084¼NÈ\u0014\u008cþÖæãôeFÝB\föô2\u008f5ÿúØÕ\u001d\u008b\u0014Ø¥\u0089¹|b0Ó\u0090¤\u0090\u0005\u001düR¢é_t3\u001bØöÖæÆ¿Pvn\u00adâ\u0088z}Û~³©\u008b¤¥\u009e7&\u0081]¯)C58ßY4Küâs«ÛÔ=\u0086\u0090ae!µ\u0019c®|\u0003ÊÊû¤/µ=Ì\u001a\u0017ßâ\u0010\u0089_ú\u0010~ìÐ\u001aÿøô\u0083¤½»V\u0001*¬\u0096\bJ¾\u0095O\u008aëÊ\u001b\u000eN\u0091ã\u000bªM-";
                     int var5 = "¯×\u008b\u008d?ThÄæ¯Õ\f\u0096X\u009bíÙÞxÓÒJæ`Û¹Â´*kvþW'¨#\u0082}s7\u0099ì¦\u008e\u0018É\u0013®\u0093ÅÈI¾ë»w\u0084¼NÈ\u0014\u008cþÖæãôeFÝB\föô2\u008f5ÿúØÕ\u001d\u008b\u0014Ø¥\u0089¹|b0Ó\u0090¤\u0090\u0005\u001düR¢é_t3\u001bØöÖæÆ¿Pvn\u00adâ\u0088z}Û~³©\u008b¤¥\u009e7&\u0081]¯)C58ßY4Küâs«ÛÔ=\u0086\u0090ae!µ\u0019c®|\u0003ÊÊû¤/µ=Ì\u001a\u0017ßâ\u0010\u0089_ú\u0010~ìÐ\u001aÿøô\u0083¤½»V\u0001*¬\u0096\bJ¾\u0095O\u008aëÊ\u001b\u000eN\u0091ã\u000bªM-"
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
                                    j = new Integer[28];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "«\u001b\u0011ÉK\u000e\u001b4±\u0098kÐÉß~-";
                                 var5 = "«\u001b\u0011ÉK\u000e\u001b4±\u0098kÐÉß~-".length();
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

                  var17 = "\\×0\u0004V»\u0094)Ð \u0097\u0010B\u0099§'\\ý?hP\u008d\u001bó\u0010oøÖJ²ª*\u0007ª¹tµùéñv";
                  var19 = "\\×0\u0004V»\u0094)Ð \u0097\u0010B\u0099§'\\ý?hP\u008d\u001bó\u0010oøÖJ²ª*\u0007ª¹tµùéñv".length();
                  var16 = 24;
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
         if ((var5 = (int)Constants.ci<"c",2932>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26526>()) ^ (int)Constants.ci<"c",2933>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",15163>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15164>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",15165>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",15166>());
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
            (String)Constants.cs<"c",15167>() + (String)Constants.cs<"c",15168>() + var1 + (String)Constants.cs<"c",15169>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26527>()) ^ (int)Constants.ci<"c",2934>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15170>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15171>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15172>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2935>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2936>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2937>()) << 8
            | var10[7] & (int)Constants.ci<"c",2938>();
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
            (String)Constants.cs<"c",15173>() + (String)Constants.cs<"c",15174>() + var1 + (String)Constants.cs<"c",15175>() + var2.toString(), var5
         );
      }
   }

   private static native int e(long var0, long var2);

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",15176>();
      var10000[1] = int.class;
      p[1] = (String)Constants.cs<"c",15177>();
      var10000[2] = boolean.class;
      p[2] = (String)Constants.cs<"c",15178>();
      var10000[3] = (String)Constants.cs<"c",15179>();
      var10000[4] = (String)Constants.cs<"c",15180>();
      var10000[5] = (String)Constants.cs<"c",15181>();
      var10000[6] = (String)Constants.cs<"c",15182>();
      var10000[7] = (String)Constants.cs<"c",15183>();
      var10000[8] = void.class;
      p[8] = (String)Constants.cs<"c",15184>();
      var10000[9] = (String)Constants.cs<"c",15185>();
      var10000[10] = (String)Constants.cs<"c",15186>();
      var10000[11] = (String)Constants.cs<"c",15187>();
      var10000[12] = (String)Constants.cs<"c",15188>();
      var10000[13] = (String)Constants.cs<"c",15189>();
      var10000[14] = (String)Constants.cs<"c",15190>();
      var10000[15] = (String)Constants.cs<"c",15191>();
      var10000[16] = (String)Constants.cs<"c",15192>();
      var10000[17] = (String)Constants.cs<"c",15193>();
      var10000[18] = (String)Constants.cs<"c",15194>();
      var10000[19] = (String)Constants.cs<"c",15195>();
      var10000[20] = (String)Constants.cs<"c",15196>();
      var10000[21] = (String)Constants.cs<"c",15197>();
      var10000[22] = (String)Constants.cs<"c",15198>();
      var10000[23] = (String)Constants.cs<"c",15199>();
      var10000[24] = (String)Constants.cs<"c",15200>();
      var10000[25] = (String)Constants.cs<"c",15201>();
      var10000[26] = (String)Constants.cs<"c",15202>();
      var10000[27] = (String)Constants.cs<"c",15203>();
      var10000[28] = (String)Constants.cs<"c",15204>();
      var10000[29] = (String)Constants.cs<"c",15205>();
      var10000[30] = (String)Constants.cs<"c",15206>();
      var10000[31] = (String)Constants.cs<"c",15207>();
      var10000[32] = (String)Constants.cs<"c",15208>();
      var10000[33] = (String)Constants.cs<"c",15209>();
      var10000[34] = (String)Constants.cs<"c",15210>();
      var10000[35] = (String)Constants.cs<"c",15211>();
      var10000[36] = (String)Constants.cs<"c",15212>();
      var10000[37] = (String)Constants.cs<"c",15213>();
      var10000[38] = (String)Constants.cs<"c",15214>();
      var10000[39] = (String)Constants.cs<"c",15215>();
      var10000[40] = (String)Constants.cs<"c",15216>();
      var10000[41] = (String)Constants.cs<"c",15217>();
      var10000[42] = (String)Constants.cs<"c",15218>();
      var10000[43] = long.class;
      p[43] = (String)Constants.cs<"c",15219>();
      var10000[44] = (String)Constants.cs<"c",15220>();
      var10000[45] = (String)Constants.cs<"c",15221>();
      var10000[46] = (String)Constants.cs<"c",15222>();
      var10000[47] = (String)Constants.cs<"c",15223>();
      var10000[48] = (String)Constants.cs<"c",15224>();
      var10000[49] = (String)Constants.cs<"c",15225>();
      var10000[50] = (String)Constants.cs<"c",15226>();
      var10000[51] = (String)Constants.cs<"c",15227>();
      var10000[52] = (String)Constants.cs<"c",15228>();
      var10000[53] = (String)Constants.cs<"c",15229>();
      var10000[54] = (String)Constants.cs<"c",15230>();
      var10000[55] = (String)Constants.cs<"c",15231>();
      var10000[56] = (String)Constants.cs<"c",15232>();
      var10000[57] = (String)Constants.cs<"c",15233>();
      var10000[58] = (String)Constants.cs<"c",15234>();
      var10000[59] = (String)Constants.cs<"c",15235>();
      var10000[60] = (String)Constants.cs<"c",15236>();
      var10000[61] = (String)Constants.cs<"c",15237>();
      var10000[62] = (String)Constants.cs<"c",15238>();
      var10000[63] = (String)Constants.cs<"c",15239>();
      var10000[64] = (String)Constants.cs<"c",15240>();
      var10000[65] = (String)Constants.cs<"c",15241>();
      var10000[66] = (String)Constants.cs<"c",15242>();
      var10000[67] = (String)Constants.cs<"c",15243>();
      var10000[68] = (String)Constants.cs<"c",15244>();
      var10000[69] = (String)Constants.cs<"c",15245>();
      var10000[70] = (String)Constants.cs<"c",15246>();
      var10000[71] = (String)Constants.cs<"c",15247>();
      var10000[72] = (String)Constants.cs<"c",15248>();
      var10000[73] = (String)Constants.cs<"c",15249>();
      var10000[74] = (String)Constants.cs<"c",15250>();
      var10000[75] = (String)Constants.cs<"c",15251>();
      var10000[76] = (String)Constants.cs<"c",15252>();
      var10000[77] = (String)Constants.cs<"c",15253>();
      var10000[78] = (String)Constants.cs<"c",15254>();
      var10000[79] = (String)Constants.cs<"c",15255>();
      var10000[80] = (String)Constants.cs<"c",15256>();
      var10000[81] = (String)Constants.cs<"c",15257>();
      var10000[82] = (String)Constants.cs<"c",15258>();
      var10000[83] = (String)Constants.cs<"c",15259>();
      var10000[84] = (String)Constants.cs<"c",15260>();
      var10000[85] = (String)Constants.cs<"c",15261>();
      var10000[86] = (String)Constants.cs<"c",15262>();
      var10000[87] = (String)Constants.cs<"c",15263>();
      var10000[88] = (String)Constants.cs<"c",15264>();
      var10000[89] = (String)Constants.cs<"c",15265>();
      var10000[90] = (String)Constants.cs<"c",15266>();
      var10000[91] = (String)Constants.cs<"c",15267>();
      var10000[92] = (String)Constants.cs<"c",15268>();
      var10000[93] = (String)Constants.cs<"c",15269>();
      var10000[94] = (String)Constants.cs<"c",15270>();
      var10000[95] = (String)Constants.cs<"c",15271>();
      var10000[96] = (String)Constants.cs<"c",15272>();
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

            if (var12.getName().equals((String)Constants.cs<"c",15273>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",15274>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",26528>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15275>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26529>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15276>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",15277>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",15278>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26530>(), 0L);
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
         if (var8 != 228 && var8 != 'b' && var8 != 'h' && var8 != 233) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",15279>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",15280>()))
            .append((String)Constants.cs<"c",15281>())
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
            (String)Constants.cs<"c",15282>() + (String)Constants.cs<"c",15283>() + var1 + (String)Constants.cs<"c",15284>() + var2.toString(), var5
         );
      }
   }
}
