package dev.krypton;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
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

public class 58 extends 5u {
   private static final float 3 = 0.25F;
   private static final int 4;
   private static final int 0;
   private static final int[] 1D;
   private static final int[] 2;
   private static final int[] 8;
   private static final byte[] 12;
   private static final int 5;
   private 4T 9;
   private 4X 6;
   private 4X 1;
   private 4j 1p;
   private final 2l[] 1A;
   private final Long2ObjectOpenHashMap 11;
   private static final long b = dev.krypton.d.a(-6170434137577813285L, -5804056284543335840L, MethodHandles.lookup().lookupClass()).a(196657370277335L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[116];
   private static final String[] j = new String[116];

   public _8/* $VF was: 58*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",22141>()) & (long)Constants.cl<"c",22142>();
      super(var3);
      this.1A = new 2l[a<"v">((int)Constants.ci<"c",2456>(), (long)Constants.cl<"c",22143>() ^ var1)];
      this.11 = new Long2ObjectOpenHashMap();
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 2*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/58.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22144 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22145 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22146 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22147 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22148 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22149 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22150 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22151 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22152 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22153 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22154 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22155 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22156 ]
      // 048: land
      // 049: lstore 14
      // 04b: pop2
      // 04c: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 04f: astore 16
      // 051: aload 0
      // 052: aload 16
      // 054: ifnonnull 07b
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22157 ]
      // 05a: lload 2
      // 05b: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22158 ]
      // 063: lload 2
      // 064: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifnull 09c
      // 06c: goto 073
      // 06f: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 072: athrow
      // 073: aload 0
      // 074: goto 07b
      // 077: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07a: athrow
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22159 ]
      // 07e: lload 2
      // 07f: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 16
      // 086: ifnonnull 0ab
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22160 ]
      // 08c: lload 2
      // 08d: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifnonnull 0a1
      // 095: goto 09c
      // 098: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: return
      // 09d: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22161 ]
      // 0a5: lload 2
      // 0a6: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22162 ]
      // 0ae: lload 2
      // 0af: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22163 ]
      // 0b7: lload 2
      // 0b8: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: bipush 4
      // 0be: ishr
      // 0bf: istore 17
      // 0c1: aload 0
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22164 ]
      // 0c5: lload 2
      // 0c6: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22165 ]
      // 0ce: lload 2
      // 0cf: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22166 ]
      // 0d7: lload 2
      // 0d8: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: bipush 4
      // 0de: ishr
      // 0df: istore 18
      // 0e1: aload 0
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22167 ]
      // 0e5: lload 2
      // 0e6: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: lload 12
      // 0ed: bipush 1
      // 0ee: anewarray 182
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22168 ]
      // 0fd: lload 2
      // 0fe: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: istore 19
      // 105: aload 0
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22169 ]
      // 109: lload 2
      // 10a: invokedynamic $ (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22170 ]
      // 112: lload 2
      // 113: invokedynamic É (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/LongSet; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: iload 17
      // 11a: iload 18
      // 11c: lload 14
      // 11e: iload 19
      // 120: invokedynamic test (IIJI)Lit/unimi/dsi/fastutil/longs/LongPredicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (J)Z, dev/krypton/58.3 (IIJIJ)Z, (J)Z ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22171 ]
      // 128: lload 2
      // 129: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: pop
      // 12f: aload 0
      // 130: lconst_0
      // 131: lload 6
      // 133: bipush 2
      // 134: anewarray 182
      // 137: dup_x2
      // 138: dup_x2
      // 139: pop
      // 13a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13d: bipush 1
      // 13e: swap
      // 13f: aastore
      // 140: dup_x2
      // 141: dup_x2
      // 142: pop
      // 143: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 146: bipush 0
      // 147: swap
      // 148: aastore
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22172 ]
      // 14c: lload 2
      // 14d: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: l2i
      // 153: istore 20
      // 155: bipush 0
      // 156: istore 21
      // 158: lload 8
      // 15a: bipush 1
      // 15b: anewarray 182
      // 15e: dup_x2
      // 15f: dup_x2
      // 160: pop
      // 161: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 164: bipush 0
      // 165: swap
      // 166: aastore
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22173 ]
      // 16a: lload 2
      // 16b: invokedynamic A (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectMap; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22174 ]
      // 173: lload 2
      // 174: invokedynamic É (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/objects/ObjectSet; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22175 ]
      // 17c: lload 2
      // 17d: invokedynamic É (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/objects/ObjectIterator; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: astore 22
      // 184: aload 22
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22176 ]
      // 189: lload 2
      // 18a: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ifeq 3e3
      // 192: aload 22
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22177 ]
      // 197: lload 2
      // 198: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: checkcast it/unimi/dsi/fastutil/longs/Long2ObjectMap$Entry
      // 1a0: astore 23
      // 1a2: iload 21
      // 1a4: iload 20
      // 1a6: if_icmplt 1b0
      // 1a9: goto 3e3
      // 1ac: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1af: athrow
      // 1b0: aload 23
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22178 ]
      // 1b5: lload 2
      // 1b6: invokedynamic É (Ljava/lang/Object;JJ)J bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: lstore 24
      // 1bd: lload 24
      // 1bf: aload 16
      // 1c1: ifnonnull 1d9
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22179 ]
      // 1c7: lload 2
      // 1c8: invokedynamic A (JJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ifge 184
      // 1d0: goto 1d7
      // 1d3: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d6: athrow
      // 1d7: lload 24
      // 1d9: lload 10
      // 1db: iload 17
      // 1dd: iload 18
      // 1df: iload 19
      // 1e1: bipush 5
      // 1e2: anewarray 182
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ea: bipush 4
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x1
      // 1ee: swap
      // 1ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f2: bipush 3
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x2
      // 1fe: dup_x2
      // 1ff: pop
      // 200: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 203: bipush 1
      // 204: swap
      // 205: aastore
      // 206: dup_x2
      // 207: dup_x2
      // 208: pop
      // 209: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20c: bipush 0
      // 20d: swap
      // 20e: aastore
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22180 ]
      // 212: lload 2
      // 213: invokedynamic A (Ljava/lang/Object;JJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ifne 222
      // 21b: goto 184
      // 21e: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 221: athrow
      // 222: aload 23
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22181 ]
      // 227: lload 2
      // 228: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: checkcast dev/krypton/0z
      // 230: astore 26
      // 232: aload 0
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22182 ]
      // 236: lload 2
      // 237: invokedynamic $ (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: lload 24
      // 23e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22183 ]
      // 241: lload 2
      // 242: invokedynamic É (Ljava/lang/Object;JJJ)Ljava/lang/Object; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: checkcast dev/krypton/2
      // 24a: astore 27
      // 24c: aload 16
      // 24e: ifnonnull 308
      // 251: aload 27
      // 253: ifnull 2aa
      // 256: aload 27
      // 258: aload 16
      // 25a: ifnonnull 30a
      // 25d: goto 264
      // 260: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 263: athrow
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22184 ]
      // 267: lload 2
      // 268: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 26
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22185 ]
      // 272: lload 2
      // 273: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: if_icmpne 2aa
      // 27b: goto 282
      // 27e: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 281: athrow
      // 282: aload 27
      // 284: aload 16
      // 286: ifnonnull 30a
      // 289: goto 290
      // 28c: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 28f: athrow
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22186 ]
      // 293: lload 2
      // 294: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: ifne 2aa
      // 29c: goto 2a3
      // 29f: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a2: athrow
      // 2a3: goto 184
      // 2a6: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a9: athrow
      // 2aa: aload 0
      // 2ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22187 ]
      // 2ae: lload 2
      // 2af: invokedynamic $ (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: lload 24
      // 2b6: new dev/krypton/2
      // 2b9: dup
      // 2ba: aload 26
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22188 ]
      // 2bf: lload 2
      // 2c0: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: lload 24
      // 2c7: aload 26
      // 2c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22189 ]
      // 2cc: lload 2
      // 2cd: invokedynamic É (Ljava/lang/Object;JJ)[B bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: lload 4
      // 2d4: bipush 3
      // 2d5: anewarray 182
      // 2d8: dup_x2
      // 2d9: dup_x2
      // 2da: pop
      // 2db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2de: bipush 2
      // 2df: swap
      // 2e0: aastore
      // 2e1: dup_x1
      // 2e2: swap
      // 2e3: bipush 1
      // 2e4: swap
      // 2e5: aastore
      // 2e6: dup_x2
      // 2e7: dup_x2
      // 2e8: pop
      // 2e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ec: bipush 0
      // 2ed: swap
      // 2ee: aastore
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22190 ]
      // 2f2: lload 2
      // 2f3: invokedynamic A (Ljava/lang/Object;JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: invokespecial dev/krypton/2.<init> (I[I)V
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22191 ]
      // 2fe: lload 2
      // 2ff: invokedynamic É (Ljava/lang/Object;JLjava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: pop
      // 305: iinc 21 1
      // 308: aload 27
      // 30a: aload 16
      // 30c: ifnonnull 31b
      // 30f: ifnull 33e
      // 312: goto 319
      // 315: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 318: athrow
      // 319: aload 27
      // 31b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22192 ]
      // 31e: lload 2
      // 31f: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: aload 16
      // 326: ifnonnull 346
      // 329: aload 26
      // 32b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22193 ]
      // 32e: lload 2
      // 32f: invokedynamic É (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: if_icmpeq 3de
      // 337: goto 33e
      // 33a: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33d: athrow
      // 33e: bipush 0
      // 33f: goto 346
      // 342: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 345: athrow
      // 346: istore 28
      // 348: iload 28
      // 34a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2457 ]
      // 34d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22194 ]
      // 350: lload 2
      // 351: lxor
      // 352: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: if_icmpge 3de
      // 35a: aload 0
      // 35b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22195 ]
      // 35e: lload 2
      // 35f: invokedynamic $ (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: lload 24
      // 366: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22196 ]
      // 369: lload 2
      // 36a: invokedynamic Î (JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: iload 28
      // 371: iaload
      // 372: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22197 ]
      // 375: lload 2
      // 376: invokedynamic Î (JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: iload 28
      // 37d: iaload
      // 37e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22198 ]
      // 381: lload 2
      // 382: invokedynamic Î (JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: iload 28
      // 389: iaload
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22199 ]
      // 38d: lload 2
      // 38e: invokedynamic A (JIIIJJ)J bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: aload 16
      // 395: ifnonnull 23e
      // 398: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22200 ]
      // 39b: lload 2
      // 39c: invokedynamic É (Ljava/lang/Object;JJJ)Ljava/lang/Object; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: checkcast dev/krypton/2
      // 3a4: astore 29
      // 3a6: aload 16
      // 3a8: ifnonnull 3d9
      // 3ab: aload 29
      // 3ad: ifnull 3d6
      // 3b0: goto 3b7
      // 3b3: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b6: athrow
      // 3b7: aload 29
      // 3b9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2458 ]
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22201 ]
      // 3bf: lload 2
      // 3c0: lxor
      // 3c1: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22202 ]
      // 3c9: lload 2
      // 3ca: invokedynamic o (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: goto 3d6
      // 3d2: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d5: athrow
      // 3d6: iinc 28 1
      // 3d9: aload 16
      // 3db: ifnull 348
      // 3de: aload 16
      // 3e0: ifnull 184
      // 3e3: return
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
      // 000: getstatic dev/krypton/58.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22203 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22204 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22205 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22206 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22207 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 023: astore 8
      // 025: aload 0
      // 026: aload 8
      // 028: ifnonnull 04f
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22208 ]
      // 02e: lload 2
      // 02f: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22209 ]
      // 037: lload 2
      // 038: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ifnull 070
      // 040: goto 047
      // 043: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 046: athrow
      // 047: aload 0
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04e: athrow
      // 04f: aload 8
      // 051: ifnonnull 08f
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22210 ]
      // 057: lload 2
      // 058: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22211 ]
      // 060: lload 2
      // 061: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ifnonnull 075
      // 069: goto 070
      // 06c: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06f: athrow
      // 070: return
      // 071: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 074: athrow
      // 075: aload 0
      // 076: lload 4
      // 078: bipush 1
      // 079: anewarray 182
      // 07c: dup_x2
      // 07d: dup_x2
      // 07e: pop
      // 07f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 082: bipush 0
      // 083: swap
      // 084: aastore
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22212 ]
      // 088: lload 2
      // 089: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: aload 0
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22213 ]
      // 092: lload 2
      // 093: invokedynamic $ (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22214 ]
      // 09b: lload 2
      // 09c: invokedynamic É (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/longs/Long2ObjectMap$FastEntrySet; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22215 ]
      // 0a4: lload 2
      // 0a5: invokedynamic É (Ljava/lang/Object;JJ)Lit/unimi/dsi/fastutil/objects/ObjectIterator; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 9
      // 0ac: aload 9
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22216 ]
      // 0b1: lload 2
      // 0b2: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ifeq 221
      // 0ba: aload 9
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22217 ]
      // 0bf: lload 2
      // 0c0: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: checkcast it/unimi/dsi/fastutil/longs/Long2ObjectMap$Entry
      // 0c8: astore 10
      // 0ca: aload 10
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22218 ]
      // 0cf: lload 2
      // 0d0: invokedynamic É (Ljava/lang/Object;JJ)J bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: lstore 11
      // 0d7: lload 11
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22219 ]
      // 0dc: lload 2
      // 0dd: invokedynamic A (JJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: bipush 4
      // 0e3: ishl
      // 0e4: istore 13
      // 0e6: lload 11
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22220 ]
      // 0eb: lload 2
      // 0ec: invokedynamic A (JJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: bipush 4
      // 0f2: ishl
      // 0f3: istore 14
      // 0f5: lload 11
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22221 ]
      // 0fa: lload 2
      // 0fb: invokedynamic A (JJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: bipush 4
      // 101: ishl
      // 102: istore 15
      // 104: aload 10
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22222 ]
      // 109: lload 2
      // 10a: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: checkcast dev/krypton/2
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22223 ]
      // 115: lload 2
      // 116: invokedynamic $ (Ljava/lang/Object;JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: astore 16
      // 11d: aload 16
      // 11f: arraylength
      // 120: istore 17
      // 122: bipush 0
      // 123: istore 18
      // 125: iload 18
      // 127: iload 17
      // 129: if_icmpge 21c
      // 12c: aload 16
      // 12e: iload 18
      // 130: iaload
      // 131: istore 19
      // 133: iload 19
      // 135: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2459 ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22224 ]
      // 13b: lload 2
      // 13c: lxor
      // 13d: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: iand
      // 143: istore 20
      // 145: iload 13
      // 147: iload 20
      // 149: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2460 ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22225 ]
      // 14f: lload 2
      // 150: lxor
      // 151: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: iand
      // 157: iadd
      // 158: istore 21
      // 15a: iload 15
      // 15c: iload 20
      // 15e: bipush 4
      // 15f: ishr
      // 160: aload 8
      // 162: ifnonnull 101
      // 165: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2461 ]
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22226 ]
      // 16b: lload 2
      // 16c: lxor
      // 16d: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: iand
      // 173: iadd
      // 174: istore 22
      // 176: aload 8
      // 178: iload 14
      // 17a: iload 20
      // 17c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2462 ]
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22227 ]
      // 182: lload 2
      // 183: lxor
      // 184: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: ishr
      // 18a: iadd
      // 18b: istore 23
      // 18d: aload 1
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22228 ]
      // 191: lload 2
      // 192: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: iload 21
      // 199: iload 23
      // 19b: iload 22
      // 19d: aload 0
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22229 ]
      // 1a1: lload 2
      // 1a2: invokedynamic $ (Ljava/lang/Object;JJ)[Ldev/krypton/2l; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: iload 19
      // 1a9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2463 ]
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22230 ]
      // 1af: lload 2
      // 1b0: lxor
      // 1b1: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ishr
      // 1b7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2464 ]
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22231 ]
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: iand
      // 1c5: aaload
      // 1c6: iload 19
      // 1c8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2465 ]
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22232 ]
      // 1ce: lload 2
      // 1cf: lxor
      // 1d0: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: ishr
      // 1d6: lload 6
      // 1d8: dup2_x1
      // 1d9: pop2
      // 1da: bipush 6
      // 1dc: anewarray 182
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1e4: bipush 5
      // 1e5: swap
      // 1e6: aastore
      // 1e7: dup_x2
      // 1e8: dup_x2
      // 1e9: pop
      // 1ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ed: bipush 4
      // 1ee: swap
      // 1ef: aastore
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: bipush 3
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 202: bipush 1
      // 203: swap
      // 204: aastore
      // 205: dup_x1
      // 206: swap
      // 207: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20a: bipush 0
      // 20b: swap
      // 20c: aastore
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22233 ]
      // 210: lload 2
      // 211: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: iinc 18 1
      // 219: ifnull 125
      // 21c: aload 8
      // 21e: ifnull 0ac
      // 221: return
   }

   private static boolean _/* $VF was: 7*/(Object[] param0) {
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
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 3
      // 0d: aaload
      // 0e: checkcast java/lang/Integer
      // 11: invokevirtual java/lang/Integer.intValue ()I
      // 14: istore 1
      // 15: dup
      // 16: bipush 2
      // 17: aaload
      // 18: checkcast java/lang/Integer
      // 1b: invokevirtual java/lang/Integer.intValue ()I
      // 1e: istore 6
      // 20: dup
      // 21: bipush 1
      // 22: aaload
      // 23: checkcast java/lang/Long
      // 26: invokevirtual java/lang/Long.longValue ()J
      // 29: lstore 4
      // 2b: dup
      // 2c: bipush 4
      // 2d: aaload
      // 2e: checkcast java/lang/Integer
      // 31: invokevirtual java/lang/Integer.intValue ()I
      // 34: istore 7
      // 36: pop
      // 37: getstatic dev/krypton/58.b J
      // 3a: lload 4
      // 3c: lxor
      // 3d: lstore 4
      // 3f: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 42: astore 8
      // 44: lload 2
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22234 ]
      // 48: lload 4
      // 4a: invokedynamic A (JJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 8
      // 51: ifnonnull 97
      // 54: iload 6
      // 56: isub
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22235 ]
      // 5a: lload 4
      // 5c: invokedynamic A (IJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: iload 7
      // 63: if_icmpgt a7
      // 66: goto 6d
      // 69: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6c: athrow
      // 6d: lload 2
      // 6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22236 ]
      // 71: lload 4
      // 73: invokedynamic A (JJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: aload 8
      // 7a: ifnonnull a4
      // 7d: goto 84
      // 80: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 83: athrow
      // 84: iload 1
      // 85: isub
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22237 ]
      // 89: lload 4
      // 8b: invokedynamic A (IJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: goto 97
      // 93: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 96: athrow
      // 97: iload 7
      // 99: if_icmpgt a7
      // 9c: bipush 1
      // 9d: goto a4
      // a0: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a3: athrow
      // a4: goto a8
      // a7: bipush 0
      // a8: ireturn
   }

   private static int[] _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast [B
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 1
      // 01d: pop
      // 01e: getstatic dev/krypton/58.b J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22238 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22239 ]
      // 030: land
      // 031: lstore 6
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22240 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22241 ]
      // 03b: land
      // 03c: lstore 8
      // 03e: pop2
      // 03f: lload 1
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22242 ]
      // 043: lload 4
      // 045: invokedynamic A (JJJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: istore 11
      // 04c: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 04f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2466 ]
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22243 ]
      // 055: lload 4
      // 057: lxor
      // 058: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: newarray 10
      // 05f: astore 12
      // 061: astore 10
      // 063: bipush 0
      // 064: istore 13
      // 066: bipush 0
      // 067: istore 14
      // 069: iload 14
      // 06b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2467 ]
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22244 ]
      // 071: lload 4
      // 073: lxor
      // 074: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: if_icmpge 2be
      // 07c: bipush 0
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22245 ]
      // 080: lload 4
      // 082: lcmp
      // 083: iflt 2c9
      // 086: aload 10
      // 088: ifnonnull 2c9
      // 08b: istore 15
      // 08d: iload 15
      // 08f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2468 ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22246 ]
      // 095: lload 4
      // 097: lxor
      // 098: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: if_icmpge 2ad
      // 0a0: bipush 0
      // 0a1: aload 10
      // 0a3: ifnonnull 06b
      // 0a6: istore 16
      // 0a8: iload 16
      // 0aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2469 ]
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22247 ]
      // 0b0: lload 4
      // 0b2: lxor
      // 0b3: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: if_icmpge 29c
      // 0bb: aload 3
      // 0bc: iload 16
      // 0be: iload 14
      // 0c0: lload 6
      // 0c2: iload 15
      // 0c4: bipush 5
      // 0c5: anewarray 182
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cd: bipush 4
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 3
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x1
      // 0da: swap
      // 0db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0de: bipush 2
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 1
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: bipush 0
      // 0ec: swap
      // 0ed: aastore
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22248 ]
      // 0f1: lload 4
      // 0f3: invokedynamic A (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: istore 17
      // 0fa: aload 10
      // 0fc: lload 4
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22249 ]
      // 101: lcmp
      // 102: ifge 2aa
      // 105: ifnonnull 2a8
      // 108: iload 17
      // 10a: aload 10
      // 10c: ifnonnull 12a
      // 10f: goto 116
      // 112: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 115: athrow
      // 116: ifne 129
      // 119: goto 120
      // 11c: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11f: athrow
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22250 ]
      // 123: lload 4
      // 125: lcmp
      // 126: ifgt 294
      // 129: bipush 0
      // 12a: istore 18
      // 12c: bipush 0
      // 12d: istore 19
      // 12f: iload 19
      // 131: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2470 ]
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22251 ]
      // 137: lload 4
      // 139: lxor
      // 13a: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: if_icmpge 206
      // 142: lload 1
      // 143: aload 3
      // 144: iload 16
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22252 ]
      // 149: lload 4
      // 14b: invokedynamic Î (JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: iload 19
      // 152: iaload
      // 153: iadd
      // 154: iload 14
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22253 ]
      // 159: lload 4
      // 15b: invokedynamic Î (JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: iload 19
      // 162: iaload
      // 163: iadd
      // 164: lload 8
      // 166: dup2_x1
      // 167: pop2
      // 168: iload 15
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22254 ]
      // 16d: lload 4
      // 16f: invokedynamic Î (JJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: iload 19
      // 176: iaload
      // 177: iadd
      // 178: iload 11
      // 17a: bipush 7
      // 17c: anewarray 182
      // 17f: dup_x1
      // 180: swap
      // 181: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 184: bipush 6
      // 186: swap
      // 187: aastore
      // 188: dup_x1
      // 189: swap
      // 18a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18d: bipush 5
      // 18e: swap
      // 18f: aastore
      // 190: dup_x1
      // 191: swap
      // 192: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 195: bipush 4
      // 196: swap
      // 197: aastore
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 3
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1a6: bipush 2
      // 1a7: swap
      // 1a8: aastore
      // 1a9: dup_x1
      // 1aa: swap
      // 1ab: bipush 1
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x2
      // 1af: dup_x2
      // 1b0: pop
      // 1b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b4: bipush 0
      // 1b5: swap
      // 1b6: aastore
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22255 ]
      // 1ba: lload 4
      // 1bc: invokedynamic A (Ljava/lang/Object;JJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22256 ]
      // 1c4: lload 4
      // 1c6: lcmp
      // 1c7: iflt 211
      // 1ca: aload 10
      // 1cc: ifnonnull 211
      // 1cf: aload 10
      // 1d1: ifnonnull 1fc
      // 1d4: goto 1db
      // 1d7: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1da: athrow
      // 1db: ifeq 1fe
      // 1de: goto 1e5
      // 1e1: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e4: athrow
      // 1e5: iload 18
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22257 ]
      // 1ea: lload 4
      // 1ec: invokedynamic Î (JJ)[B bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: iload 19
      // 1f3: baload
      // 1f4: ior
      // 1f5: goto 1fc
      // 1f8: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fb: athrow
      // 1fc: istore 18
      // 1fe: iinc 19 1
      // 201: aload 10
      // 203: ifnull 12f
      // 206: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22258 ]
      // 209: lload 4
      // 20b: lcmp
      // 20c: ifle 24f
      // 20f: iload 18
      // 211: aload 10
      // 213: ifnonnull 237
      // 216: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2471 ]
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22259 ]
      // 21c: lload 4
      // 21e: lxor
      // 21f: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: if_icmpne 235
      // 227: goto 22e
      // 22a: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22d: athrow
      // 22e: goto 294
      // 231: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 234: athrow
      // 235: iload 13
      // 237: aload 12
      // 239: arraylength
      // 23a: if_icmpne 24f
      // 23d: aload 12
      // 23f: iload 13
      // 241: bipush 2
      // 242: imul
      // 243: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22260 ]
      // 246: lload 4
      // 248: invokedynamic A (Ljava/lang/Object;IJJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: astore 12
      // 24f: aload 12
      // 251: iload 13
      // 253: iinc 13 1
      // 256: iload 16
      // 258: iload 15
      // 25a: bipush 4
      // 25b: ishl
      // 25c: ior
      // 25d: iload 14
      // 25f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2472 ]
      // 262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22261 ]
      // 265: lload 4
      // 267: lxor
      // 268: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ishl
      // 26e: ior
      // 26f: iload 17
      // 271: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2473 ]
      // 274: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22262 ]
      // 277: lload 4
      // 279: lxor
      // 27a: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: ishl
      // 280: ior
      // 281: iload 18
      // 283: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2474 ]
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22263 ]
      // 289: lload 4
      // 28b: lxor
      // 28c: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ishl
      // 292: ior
      // 293: iastore
      // 294: iinc 16 1
      // 297: aload 10
      // 299: ifnull 0a8
      // 29c: lload 4
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22264 ]
      // 2a1: lcmp
      // 2a2: ifgt 2a8
      // 2a5: iinc 15 1
      // 2a8: aload 10
      // 2aa: ifnull 08d
      // 2ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22265 ]
      // 2b0: lload 4
      // 2b2: lcmp
      // 2b3: ifle 2c7
      // 2b6: iinc 14 1
      // 2b9: aload 10
      // 2bb: ifnull 069
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22266 ]
      // 2c1: lload 4
      // 2c3: lcmp
      // 2c4: ifle 2d8
      // 2c7: iload 13
      // 2c9: aload 12
      // 2cb: arraylength
      // 2cc: if_icmpne 2d8
      // 2cf: aload 12
      // 2d1: goto 2e6
      // 2d4: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d7: athrow
      // 2d8: aload 12
      // 2da: iload 13
      // 2dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22267 ]
      // 2df: lload 4
      // 2e1: invokedynamic A (Ljava/lang/Object;IJJ)[I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: areturn
   }

   private static boolean _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 7
      // 016: dup
      // 017: bipush 5
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 1
      // 020: dup
      // 021: bipush 2
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 6
      // 02b: dup
      // 02c: bipush 6
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 9
      // 037: dup
      // 038: bipush 4
      // 039: aaload
      // 03a: checkcast java/lang/Integer
      // 03d: invokevirtual java/lang/Integer.intValue ()I
      // 040: istore 5
      // 042: dup
      // 043: bipush 1
      // 044: aaload
      // 045: checkcast [B
      // 048: astore 4
      // 04a: pop
      // 04b: getstatic dev/krypton/58.b J
      // 04e: lload 2
      // 04f: lxor
      // 050: lstore 2
      // 051: lload 2
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22268 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22269 ]
      // 05a: land
      // 05b: lstore 10
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22270 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22271 ]
      // 065: land
      // 066: lstore 12
      // 068: pop2
      // 069: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 06c: astore 14
      // 06e: iload 6
      // 070: aload 14
      // 072: ifnonnull 16e
      // 075: iload 5
      // 077: ior
      // 078: lload 2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22272 ]
      // 07c: lcmp
      // 07d: ifgt 16c
      // 080: iload 1
      // 081: ior
      // 082: iflt 16a
      // 085: goto 08c
      // 088: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08b: athrow
      // 08c: iload 6
      // 08e: aload 14
      // 090: ifnonnull 16e
      // 093: goto 09a
      // 096: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2475 ]
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22273 ]
      // 0a0: lload 2
      // 0a1: lcmp
      // 0a2: ifle 16d
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22274 ]
      // 0a8: lload 2
      // 0a9: lxor
      // 0aa: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: if_icmpge 16a
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: iload 5
      // 0bb: aload 14
      // 0bd: ifnonnull 16e
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c6: athrow
      // 0c7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2476 ]
      // 0ca: lload 2
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22275 ]
      // 0ce: lcmp
      // 0cf: ifgt 16d
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22276 ]
      // 0d5: lload 2
      // 0d6: lxor
      // 0d7: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: if_icmpge 16a
      // 0df: goto 0e6
      // 0e2: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e5: athrow
      // 0e6: iload 1
      // 0e7: aload 14
      // 0e9: ifnonnull 16e
      // 0ec: goto 0f3
      // 0ef: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f2: athrow
      // 0f3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2477 ]
      // 0f6: lload 2
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22277 ]
      // 0fa: lcmp
      // 0fb: ifge 16d
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22278 ]
      // 101: lload 2
      // 102: lxor
      // 103: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: if_icmpge 16a
      // 10b: goto 112
      // 10e: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 111: athrow
      // 112: aload 4
      // 114: iload 6
      // 116: iload 5
      // 118: lload 10
      // 11a: iload 1
      // 11b: bipush 5
      // 11c: anewarray 182
      // 11f: dup_x1
      // 120: swap
      // 121: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 124: bipush 4
      // 125: swap
      // 126: aastore
      // 127: dup_x2
      // 128: dup_x2
      // 129: pop
      // 12a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12d: bipush 3
      // 12e: swap
      // 12f: aastore
      // 130: dup_x1
      // 131: swap
      // 132: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 135: bipush 2
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13d: bipush 1
      // 13e: swap
      // 13f: aastore
      // 140: dup_x1
      // 141: swap
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22279 ]
      // 148: lload 2
      // 149: invokedynamic A (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 14
      // 150: ifnonnull 165
      // 153: goto 15a
      // 156: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 159: athrow
      // 15a: ifle 168
      // 15d: goto 164
      // 160: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 163: athrow
      // 164: bipush 1
      // 165: goto 169
      // 168: bipush 0
      // 169: ireturn
      // 16a: iload 6
      // 16c: bipush 4
      // 16d: ishr
      // 16e: istore 15
      // 170: iload 5
      // 172: bipush 4
      // 173: ishr
      // 174: istore 16
      // 176: iload 1
      // 177: bipush 4
      // 178: ishr
      // 179: istore 17
      // 17b: iload 9
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22280 ]
      // 180: lload 2
      // 181: lcmp
      // 182: iflt 18d
      // 185: aload 14
      // 187: ifnonnull 19f
      // 18a: iload 16
      // 18c: iadd
      // 18d: iflt 1a0
      // 190: goto 197
      // 193: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 196: athrow
      // 197: bipush 0
      // 198: goto 19f
      // 19b: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19e: athrow
      // 19f: ireturn
      // 1a0: lload 7
      // 1a2: iload 15
      // 1a4: iload 16
      // 1a6: iload 17
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22281 ]
      // 1ab: lload 2
      // 1ac: invokedynamic A (JIIIJJ)J bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: lload 12
      // 1b3: bipush 2
      // 1b4: anewarray 182
      // 1b7: dup_x2
      // 1b8: dup_x2
      // 1b9: pop
      // 1ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bd: bipush 1
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x2
      // 1c1: dup_x2
      // 1c2: pop
      // 1c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c6: bipush 0
      // 1c7: swap
      // 1c8: aastore
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22282 ]
      // 1cc: lload 2
      // 1cd: invokedynamic A (Ljava/lang/Object;JJ)Ldev/krypton/0z; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: astore 18
      // 1d4: aload 18
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22283 ]
      // 1d9: lload 2
      // 1da: lcmp
      // 1db: iflt 1ef
      // 1de: aload 14
      // 1e0: ifnonnull 1ef
      // 1e3: ifnull 271
      // 1e6: goto 1ed
      // 1e9: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ec: athrow
      // 1ed: aload 18
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22284 ]
      // 1f2: lload 2
      // 1f3: invokedynamic É (Ljava/lang/Object;JJ)[B bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: iload 6
      // 1fa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2478 ]
      // 1fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22285 ]
      // 200: lload 2
      // 201: lxor
      // 202: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: iand
      // 208: iload 5
      // 20a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2479 ]
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22286 ]
      // 210: lload 2
      // 211: lxor
      // 212: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: iand
      // 218: iload 1
      // 219: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2480 ]
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22287 ]
      // 21f: lload 2
      // 220: lxor
      // 221: invokedynamic v (IJ)I bsm=dev/krypton/58.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: iand
      // 227: lload 10
      // 229: dup2_x1
      // 22a: pop2
      // 22b: bipush 5
      // 22c: anewarray 182
      // 22f: dup_x1
      // 230: swap
      // 231: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 234: bipush 4
      // 235: swap
      // 236: aastore
      // 237: dup_x2
      // 238: dup_x2
      // 239: pop
      // 23a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 23d: bipush 3
      // 23e: swap
      // 23f: aastore
      // 240: dup_x1
      // 241: swap
      // 242: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 245: bipush 2
      // 246: swap
      // 247: aastore
      // 248: dup_x1
      // 249: swap
      // 24a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24d: bipush 1
      // 24e: swap
      // 24f: aastore
      // 250: dup_x1
      // 251: swap
      // 252: bipush 0
      // 253: swap
      // 254: aastore
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22288 ]
      // 258: lload 2
      // 259: invokedynamic A (Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: aload 14
      // 260: ifnonnull 26e
      // 263: ifle 271
      // 266: goto 26d
      // 269: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 26c: athrow
      // 26d: bipush 1
      // 26e: goto 272
      // 271: bipush 0
      // 272: ireturn
   }

   private void _Z/* $VF was: 7Z*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/58.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22289 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22290 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22291 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22292 ]
      // 026: land
      // 027: dup2
      // 028: bipush 48
      // 02a: lushr
      // 02b: l2i
      // 02c: istore 6
      // 02e: dup2
      // 02f: bipush 16
      // 031: lshl
      // 032: bipush 32
      // 034: lushr
      // 035: l2i
      // 036: istore 7
      // 038: dup2
      // 039: bipush 48
      // 03b: lshl
      // 03c: bipush 48
      // 03e: lushr
      // 03f: l2i
      // 040: istore 8
      // 042: pop2
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22293 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22294 ]
      // 04b: land
      // 04c: lstore 9
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22295 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22296 ]
      // 056: land
      // 057: lstore 11
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22297 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22298 ]
      // 061: land
      // 062: lstore 13
      // 064: dup2
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22299 ]
      // 068: lxor
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22300 ]
      // 06c: land
      // 06d: lstore 15
      // 06f: dup2
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22301 ]
      // 073: lxor
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22302 ]
      // 077: land
      // 078: lstore 17
      // 07a: pop2
      // 07b: aload 0
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22303 ]
      // 07f: lload 2
      // 080: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: lload 11
      // 087: bipush 1
      // 088: anewarray 182
      // 08b: dup_x2
      // 08c: dup_x2
      // 08d: pop
      // 08e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 091: bipush 0
      // 092: swap
      // 093: aastore
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22304 ]
      // 097: lload 2
      // 098: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: istore 20
      // 09f: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 0a2: aload 0
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22305 ]
      // 0a6: lload 2
      // 0a7: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: lload 15
      // 0ae: bipush 1
      // 0af: anewarray 182
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b8: bipush 0
      // 0b9: swap
      // 0ba: aastore
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22306 ]
      // 0be: lload 2
      // 0bf: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: istore 21
      // 0c6: astore 19
      // 0c8: aload 0
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22307 ]
      // 0cc: lload 2
      // 0cd: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: iload 6
      // 0d4: i2s
      // 0d5: iload 7
      // 0d7: iload 8
      // 0d9: bipush 3
      // 0da: anewarray 182
      // 0dd: dup_x1
      // 0de: swap
      // 0df: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e2: bipush 2
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ea: bipush 1
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f2: bipush 0
      // 0f3: swap
      // 0f4: aastore
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22308 ]
      // 0f8: lload 2
      // 0f9: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: istore 22
      // 100: aload 0
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22309 ]
      // 104: lload 2
      // 105: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: lload 13
      // 10c: bipush 1
      // 10d: anewarray 182
      // 110: dup_x2
      // 111: dup_x2
      // 112: pop
      // 113: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116: bipush 0
      // 117: swap
      // 118: aastore
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22310 ]
      // 11c: lload 2
      // 11d: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: istore 23
      // 124: aload 0
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22311 ]
      // 128: lload 2
      // 129: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: lload 9
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22312 ]
      // 133: lload 2
      // 134: invokedynamic É (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: istore 24
      // 13b: bipush 1
      // 13c: istore 25
      // 13e: iload 25
      // 140: aload 0
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22313 ]
      // 144: lload 2
      // 145: invokedynamic $ (Ljava/lang/Object;JJ)[Ldev/krypton/2l; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: arraylength
      // 14b: if_icmpge 232
      // 14e: iload 24
      // 150: ifeq 169
      // 153: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 275 ]
      // 156: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 276 ]
      // 159: iload 25
      // 15b: i2f
      // 15c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 277 ]
      // 15f: fdiv
      // 160: fmul
      // 161: fadd
      // 162: goto 16c
      // 165: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 278 ]
      // 16c: fstore 26
      // 16e: aload 0
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22314 ]
      // 172: lload 2
      // 173: invokedynamic $ (Ljava/lang/Object;JJ)[Ldev/krypton/2l; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: iload 25
      // 17a: aaload
      // 17b: astore 27
      // 17d: aload 27
      // 17f: aload 19
      // 181: ifnonnull 229
      // 184: ifnonnull 1cf
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18d: athrow
      // 18e: aload 0
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22315 ]
      // 192: lload 2
      // 193: invokedynamic $ (Ljava/lang/Object;JJ)[Ldev/krypton/2l; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: iload 25
      // 19a: new dev/krypton/2l
      // 19d: dup
      // 19e: iload 20
      // 1a0: i2f
      // 1a1: fload 26
      // 1a3: fmul
      // 1a4: f2i
      // 1a5: iload 21
      // 1a7: i2f
      // 1a8: fload 26
      // 1aa: fmul
      // 1ab: f2i
      // 1ac: iload 22
      // 1ae: i2f
      // 1af: fload 26
      // 1b1: fmul
      // 1b2: f2i
      // 1b3: iload 23
      // 1b5: lload 17
      // 1b7: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 1ba: aastore
      // 1bb: lload 2
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22316 ]
      // 1bf: lcmp
      // 1c0: ifge 22d
      // 1c3: aload 19
      // 1c5: ifnull 22a
      // 1c8: goto 1cf
      // 1cb: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ce: athrow
      // 1cf: aload 27
      // 1d1: iload 20
      // 1d3: i2f
      // 1d4: fload 26
      // 1d6: fmul
      // 1d7: f2i
      // 1d8: lload 4
      // 1da: dup2_x1
      // 1db: pop2
      // 1dc: iload 21
      // 1de: i2f
      // 1df: fload 26
      // 1e1: fmul
      // 1e2: f2i
      // 1e3: iload 22
      // 1e5: i2f
      // 1e6: fload 26
      // 1e8: fmul
      // 1e9: f2i
      // 1ea: iload 23
      // 1ec: bipush 5
      // 1ed: anewarray 182
      // 1f0: dup_x1
      // 1f1: swap
      // 1f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f5: bipush 4
      // 1f6: swap
      // 1f7: aastore
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fd: bipush 3
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x1
      // 201: swap
      // 202: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 205: bipush 2
      // 206: swap
      // 207: aastore
      // 208: dup_x1
      // 209: swap
      // 20a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20d: bipush 1
      // 20e: swap
      // 20f: aastore
      // 210: dup_x2
      // 211: dup_x2
      // 212: pop
      // 213: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 216: bipush 0
      // 217: swap
      // 218: aastore
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22317 ]
      // 21c: lload 2
      // 21d: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: goto 229
      // 225: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 228: athrow
      // 229: pop
      // 22a: iinc 25 1
      // 22d: aload 19
      // 22f: ifnull 13e
      // 232: lload 2
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22318 ]
      // 236: lcmp
      // 237: ifgt 169
      // 23a: return
   }

   private static boolean _/* $VF was: 3*/(int param0, int param1, long param2, int param4, long param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/58.b J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: lload 2
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22319 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22320 ]
      // 0f: land
      // 10: lstore 7
      // 12: dup2
      // 13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22321 ]
      // 16: lxor
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22322 ]
      // 1a: land
      // 1b: lstore 9
      // 1d: pop2
      // 1e: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 21: astore 11
      // 23: lload 5
      // 25: aload 11
      // 27: ifnonnull 5e
      // 2a: lload 9
      // 2c: bipush 2
      // 2d: anewarray 182
      // 30: dup_x2
      // 31: dup_x2
      // 32: pop
      // 33: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 36: bipush 1
      // 37: swap
      // 38: aastore
      // 39: dup_x2
      // 3a: dup_x2
      // 3b: pop
      // 3c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f: bipush 0
      // 40: swap
      // 41: aastore
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22323 ]
      // 45: lload 2
      // 46: invokedynamic A (Ljava/lang/Object;JJ)Ldev/krypton/0z; bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ifnull aa
      // 4e: goto 55
      // 51: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 54: athrow
      // 55: lload 5
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d: athrow
      // 5e: lload 7
      // 60: iload 0
      // 61: iload 1
      // 62: iload 4
      // 64: bipush 5
      // 65: anewarray 182
      // 68: dup_x1
      // 69: swap
      // 6a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6d: bipush 4
      // 6e: swap
      // 6f: aastore
      // 70: dup_x1
      // 71: swap
      // 72: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75: bipush 3
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d: bipush 2
      // 7e: swap
      // 7f: aastore
      // 80: dup_x2
      // 81: dup_x2
      // 82: pop
      // 83: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 86: bipush 1
      // 87: swap
      // 88: aastore
      // 89: dup_x2
      // 8a: dup_x2
      // 8b: pop
      // 8c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8f: bipush 0
      // 90: swap
      // 91: aastore
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 22324 ]
      // 95: lload 2
      // 96: invokedynamic A (Ljava/lang/Object;JJ)Z bsm=dev/krypton/58.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: aload 11
      // 9d: ifnonnull ab
      // a0: ifne ae
      // a3: goto aa
      // a6: invokestatic dev/krypton/58.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a9: athrow
      // aa: bipush 1
      // ab: goto af
      // ae: bipush 0
      // af: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(58.class, 118);
      long var11 = b ^ 48319141422690L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[27];
      int var3 = 0;
      String var4 = "\rnçµiFí\u0095\u0093~ µÙÄ@\u001f5jèiï¸Í\u0010*]#\u0004Þ÷Û\u009dø\u000f>±/£GG\u0017ä@\u0084ÒsÔõ\u0014è¾ÃVÞ±G\u0016¸r\u0001}%7«\u008f\u001aV\u0019\u001f\u0088ýß]WVÁ\u0016ËËá7s³\u001cmÝp\u0086\u0098Ä\u0019§r×T½R\u0013WáAE*Y \u0099Íä\u0003\u001cB&Ô\u0004èè¸ÕíÓô\u0082é\u0095\u009e\u007f¤Ö,ò\\à_\u000565\u008b\u00ad\u0087D\u0015X\u0080K.\u0083×A°\u0094Æ\f¶A\rk+®\u001f\u009dÏðtI=\u0005GT\u0002G\u008e¨\u0001¼\u0013\u0091Ú\u0087Å±Ï\u0099w+\u001e\u0089\u009e\u009cY\u001d¶Yç}=Å\u00021´¤";
      int var5 = "\rnçµiFí\u0095\u0093~ µÙÄ@\u001f5jèiï¸Í\u0010*]#\u0004Þ÷Û\u009dø\u000f>±/£GG\u0017ä@\u0084ÒsÔõ\u0014è¾ÃVÞ±G\u0016¸r\u0001}%7«\u008f\u001aV\u0019\u001f\u0088ýß]WVÁ\u0016ËËá7s³\u001cmÝp\u0086\u0098Ä\u0019§r×T½R\u0013WáAE*Y \u0099Íä\u0003\u001cB&Ô\u0004èè¸ÕíÓô\u0082é\u0095\u009e\u007f¤Ö,ò\\à_\u000565\u008b\u00ad\u0087D\u0015X\u0080K.\u0083×A°\u0094Æ\f¶A\rk+®\u001f\u009dÏðtI=\u0005GT\u0002G\u008e¨\u0001¼\u0013\u0091Ú\u0087Å±Ï\u0099w+\u001e\u0089\u009e\u009cY\u001d¶Yç}=Å\u00021´¤"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var21 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var23 = -1;

         while (true) {
            long var8 = var21;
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
            long var25 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var23) {
               case 0:
                  var14[var10001] = var25;
                  if (var2 >= var5) {
                     c = var6;
                     d = new Integer[27];
                     0 = a<"v">(115, var11 ^ 5484358679063907984L);
                     5 = a<"v">(21679, var11 ^ 3158863207175625290L);
                     4 = a<"v">(14743, var11 ^ 6348012768043923312L);
                     int[] var15 = new int[a<"v">(26783, 6473717620861675112L ^ var11)];
                     var15[0] = 0;
                     var15[1] = 0;
                     var15[2] = 0;
                     var15[3] = 0;
                     var15[4] = -1;
                     var15[5] = 1;
                     1D = var15;
                     int[] var16 = new int[a<"v">(26783, 6473717620861675112L ^ var11)];
                     var16[0] = 1;
                     var16[1] = -1;
                     var16[2] = 0;
                     var16[3] = 0;
                     var16[4] = 0;
                     var16[5] = 0;
                     2 = var16;
                     int[] var17 = new int[a<"v">(26783, 6473717620861675112L ^ var11)];
                     var17[0] = 0;
                     var17[1] = 0;
                     var17[2] = -1;
                     var17[3] = 1;
                     var17[4] = 0;
                     var17[5] = 0;
                     8 = var17;
                     byte[] var18 = new byte[a<"v">(26783, 6473717620861675112L ^ var11)];
                     var18[0] = 2;
                     var18[1] = 4;
                     var18[2] = (byte)a<"v">(2328, 7162691001755912183L ^ var11);
                     var18[3] = (byte)a<"v">(2061, 6319433436020229856L ^ var11);
                     var18[4] = (byte)a<"v">(31761, 6083480759604851443L ^ var11);
                     var18[5] = (byte)a<"v">(30524, 138655224191629774L ^ var11);
                     12 = var18;
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var25;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "ô\u0004\u0017Ù\u0015ð?d¾\u0010E0FÚ&]";
                  var5 = "ô\u0004\u0017Ù\u0015ð?d¾\u0010E0FÚ&]".length();
                  var2 = 0;
            }

            byte var20 = var2;
            var2 += 8;
            var7 = var4.substring(var20, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var21 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var23 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",22325>()) ^ (int)Constants.ci<"c",2481>();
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
                  Cipher.getInstance((String)Constants.cs<"c",13017>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",13018>()),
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
            throw new RuntimeException((String)Constants.cs<"c",13019>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2482>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2483>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2484>()) << 8
            | var10[7] & (int)Constants.ci<"c",2485>();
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
            (String)Constants.cs<"c",13020>() + (String)Constants.cs<"c",13021>() + var1 + (String)Constants.cs<"c",13022>() + var2.toString(), var5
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
               case 0 -> 41;
               case 1 -> 45;
               case 2 -> 3;
               case 3 -> 30;
               case 4 -> 57;
               case 5 -> 50;
               case 6 -> 40;
               case 7 -> 43;
               case 8 -> 18;
               case 9 -> 10;
               case 10 -> 7;
               case 11 -> 11;
               case 12 -> 36;
               case 13 -> 20;
               case 14 -> 53;
               case 15 -> 33;
               case 16 -> 38;
               case 17 -> 60;
               case 18 -> 14;
               case 19 -> 24;
               case 20 -> 6;
               case 21 -> 8;
               case 22 -> 22;
               case 23 -> 17;
               case 24 -> 63;
               case 25 -> 62;
               case 26 -> 42;
               case 27 -> 47;
               case 28 -> 49;
               case 29 -> 39;
               case 30 -> 12;
               case 31 -> 4;
               case 32 -> 31;
               case 33 -> 56;
               case 34 -> 27;
               case 35 -> 0;
               case 36 -> 28;
               case 37 -> 52;
               case 38 -> 37;
               case 39 -> 21;
               case 40 -> 2;
               case 41 -> 26;
               case 42 -> 34;
               case 43 -> 59;
               case 44 -> 46;
               case 45 -> 23;
               case 46 -> 25;
               case 47 -> 48;
               case 48 -> 5;
               case 49 -> 29;
               case 50 -> 1;
               case 51 -> 44;
               case 52 -> 61;
               case 53 -> 32;
               case 54 -> 16;
               case 55 -> 55;
               case 56 -> 58;
               case 57 -> 9;
               case 58 -> 35;
               case 59 -> 51;
               case 60 -> 54;
               case 61 -> 19;
               case 62 -> 13;
               default -> 15;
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
      i[0] = (String)Constants.cs<"c",13023>();
      var10000[1] = long.class;
      j[1] = (String)Constants.cs<"c",13024>();
      var10000[2] = int.class;
      j[2] = (String)Constants.cs<"c",13025>();
      var10000[3] = (String)Constants.cs<"c",13026>();
      var10000[4] = (String)Constants.cs<"c",13027>();
      var10000[5] = (String)Constants.cs<"c",13028>();
      var10000[6] = (String)Constants.cs<"c",13029>();
      var10000[7] = (String)Constants.cs<"c",13030>();
      var10000[8] = (String)Constants.cs<"c",13031>();
      var10000[9] = (String)Constants.cs<"c",13032>();
      var10000[10] = (String)Constants.cs<"c",13033>();
      var10000[11] = (String)Constants.cs<"c",13034>();
      var10000[12] = void.class;
      j[12] = (String)Constants.cs<"c",13035>();
      var10000[13] = (String)Constants.cs<"c",13036>();
      var10000[14] = (String)Constants.cs<"c",13037>();
      var10000[15] = (String)Constants.cs<"c",13038>();
      var10000[16] = (String)Constants.cs<"c",13039>();
      var10000[17] = (String)Constants.cs<"c",13040>();
      var10000[18] = boolean.class;
      j[18] = (String)Constants.cs<"c",13041>();
      var10000[19] = (String)Constants.cs<"c",13042>();
      var10000[20] = (String)Constants.cs<"c",13043>();
      var10000[21] = (String)Constants.cs<"c",13044>();
      var10000[22] = (String)Constants.cs<"c",13045>();
      var10000[23] = (String)Constants.cs<"c",13046>();
      var10000[24] = (String)Constants.cs<"c",13047>();
      var10000[25] = (String)Constants.cs<"c",13048>();
      var10000[26] = (String)Constants.cs<"c",13049>();
      var10000[27] = (String)Constants.cs<"c",13050>();
      var10000[28] = (String)Constants.cs<"c",13051>();
      var10000[29] = (String)Constants.cs<"c",13052>();
      var10000[30] = (String)Constants.cs<"c",13053>();
      var10000[31] = (String)Constants.cs<"c",13054>();
      var10000[32] = (String)Constants.cs<"c",13055>();
      var10000[33] = (String)Constants.cs<"c",13056>();
      var10000[34] = (String)Constants.cs<"c",13057>();
      var10000[35] = (String)Constants.cs<"c",13058>();
      var10000[36] = (String)Constants.cs<"c",13059>();
      var10000[37] = (String)Constants.cs<"c",13060>();
      var10000[38] = (String)Constants.cs<"c",13061>();
      var10000[39] = (String)Constants.cs<"c",13062>();
      var10000[40] = (String)Constants.cs<"c",13063>();
      var10000[41] = (String)Constants.cs<"c",13064>();
      var10000[42] = (String)Constants.cs<"c",13065>();
      var10000[43] = (String)Constants.cs<"c",13066>();
      var10000[44] = (String)Constants.cs<"c",13067>();
      var10000[45] = (String)Constants.cs<"c",13068>();
      var10000[46] = (String)Constants.cs<"c",13069>();
      var10000[47] = (String)Constants.cs<"c",13070>();
      var10000[48] = (String)Constants.cs<"c",13071>();
      var10000[49] = (String)Constants.cs<"c",13072>();
      var10000[50] = (String)Constants.cs<"c",13073>();
      var10000[51] = (String)Constants.cs<"c",13074>();
      var10000[52] = (String)Constants.cs<"c",13075>();
      var10000[53] = (String)Constants.cs<"c",13076>();
      var10000[54] = (String)Constants.cs<"c",13077>();
      var10000[55] = (String)Constants.cs<"c",13078>();
      var10000[56] = (String)Constants.cs<"c",13079>();
      var10000[57] = (String)Constants.cs<"c",13080>();
      var10000[58] = (String)Constants.cs<"c",13081>();
      var10000[59] = (String)Constants.cs<"c",13082>();
      var10000[60] = (String)Constants.cs<"c",13083>();
      var10000[61] = (String)Constants.cs<"c",13084>();
      var10000[62] = (String)Constants.cs<"c",13085>();
      var10000[63] = (String)Constants.cs<"c",13086>();
      var10000[64] = (String)Constants.cs<"c",13087>();
      var10000[65] = (String)Constants.cs<"c",13088>();
      var10000[66] = (String)Constants.cs<"c",13089>();
      var10000[67] = (String)Constants.cs<"c",13090>();
      var10000[68] = (String)Constants.cs<"c",13091>();
      var10000[69] = (String)Constants.cs<"c",13092>();
      var10000[70] = (String)Constants.cs<"c",13093>();
      var10000[71] = (String)Constants.cs<"c",13094>();
      var10000[72] = (String)Constants.cs<"c",13095>();
      var10000[73] = (String)Constants.cs<"c",13096>();
      var10000[74] = (String)Constants.cs<"c",13097>();
      var10000[75] = (String)Constants.cs<"c",13098>();
      var10000[76] = (String)Constants.cs<"c",13099>();
      var10000[77] = (String)Constants.cs<"c",13100>();
      var10000[78] = (String)Constants.cs<"c",13101>();
      var10000[79] = (String)Constants.cs<"c",13102>();
      var10000[80] = (String)Constants.cs<"c",13103>();
      var10000[81] = (String)Constants.cs<"c",13104>();
      var10000[82] = (String)Constants.cs<"c",13105>();
      var10000[83] = (String)Constants.cs<"c",13106>();
      var10000[84] = (String)Constants.cs<"c",13107>();
      var10000[85] = (String)Constants.cs<"c",13108>();
      var10000[86] = (String)Constants.cs<"c",13109>();
      var10000[87] = (String)Constants.cs<"c",13110>();
      var10000[88] = (String)Constants.cs<"c",13111>();
      var10000[89] = (String)Constants.cs<"c",13112>();
      var10000[90] = (String)Constants.cs<"c",13113>();
      var10000[91] = (String)Constants.cs<"c",13114>();
      var10000[92] = (String)Constants.cs<"c",13115>();
      var10000[93] = (String)Constants.cs<"c",13116>();
      var10000[94] = (String)Constants.cs<"c",13117>();
      var10000[95] = (String)Constants.cs<"c",13118>();
      var10000[96] = (String)Constants.cs<"c",13119>();
      var10000[97] = (String)Constants.cs<"c",13120>();
      var10000[98] = (String)Constants.cs<"c",13121>();
      var10000[99] = (String)Constants.cs<"c",13122>();
      var10000[100] = (String)Constants.cs<"c",13123>();
      var10000[101] = (String)Constants.cs<"c",13124>();
      var10000[102] = (String)Constants.cs<"c",13125>();
      var10000[103] = (String)Constants.cs<"c",13126>();
      var10000[104] = (String)Constants.cs<"c",13127>();
      var10000[105] = (String)Constants.cs<"c",13128>();
      var10000[106] = (String)Constants.cs<"c",13129>();
      var10000[107] = (String)Constants.cs<"c",13130>();
      var10000[108] = (String)Constants.cs<"c",13131>();
      var10000[109] = (String)Constants.cs<"c",13132>();
      var10000[110] = (String)Constants.cs<"c",13133>();
      var10000[111] = (String)Constants.cs<"c",13134>();
      var10000[112] = (String)Constants.cs<"c",13135>();
      var10000[113] = (String)Constants.cs<"c",13136>();
      var10000[114] = (String)Constants.cs<"c",13137>();
      var10000[115] = (String)Constants.cs<"c",13138>();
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

            if (var12.getName().equals((String)Constants.cs<"c",13139>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",13140>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",22326>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13141>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22327>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",13142>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",13143>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",13144>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",22328>(), 0L);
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
         if (var8 != '$' && var8 != 'o' && var8 != 206 && var8 != 186) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",13145>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",13146>()))
            .append((String)Constants.cs<"c",13147>())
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
            (String)Constants.cs<"c",13148>() + (String)Constants.cs<"c",13149>() + var1 + (String)Constants.cs<"c",13150>() + var2.toString(), var5
         );
      }
   }
}
