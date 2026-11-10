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

public class 5L extends 5u {
   private 4j 3;
   private 4X 5;
   private 4X 8;
   private 4e 4;
   private long 1;
   private static final long b = dev.krypton.d.a(3235763533417304307L, -2814017904634705172L, MethodHandles.lookup().lookupClass()).a(206165945457325L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final long i;
   private static final Object[] j = new Object[77];
   private static final String[] k = new String[77];

   public _L/* $VF was: 5L*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",25173>()) & (long)Constants.cl<"c",25174>();
      super(var3);
      c<"Æ">(this, i, (long)Constants.cl<"c",25175>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @3T
   public void _/* $VF was: 4*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5L.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25176 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25177 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25178 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25179 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25180 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25181 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25182 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25183 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25184 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25185 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25186 ]
      // 03d: land
      // 03e: lstore 12
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25187 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25188 ]
      // 048: land
      // 049: lstore 14
      // 04b: pop2
      // 04c: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 04f: astore 16
      // 051: aload 0
      // 052: aload 16
      // 054: ifnull 079
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25189 ]
      // 05a: lload 2
      // 05b: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25190 ]
      // 063: lload 2
      // 064: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ifnonnull 078
      // 06c: goto 073
      // 06f: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 072: athrow
      // 073: return
      // 074: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 077: athrow
      // 078: aload 0
      // 079: aload 16
      // 07b: ifnull 0a0
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25191 ]
      // 081: lload 2
      // 082: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25192 ]
      // 08a: lload 2
      // 08b: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ifnull 09f
      // 093: goto 09a
      // 096: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: return
      // 09b: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25193 ]
      // 0a3: lload 2
      // 0a4: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25194 ]
      // 0ac: lload 2
      // 0ad: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ifnonnull 0ba
      // 0b5: return
      // 0b6: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b9: athrow
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25195 ]
      // 0bd: lload 2
      // 0be: invokedynamic à (JJ)J bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: lstore 17
      // 0c5: lload 17
      // 0c7: aload 0
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25196 ]
      // 0cb: lload 2
      // 0cc: invokedynamic ü (Ljava/lang/Object;JJ)J bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: lsub
      // 0d2: l2f
      // 0d3: aload 0
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25197 ]
      // 0d7: lload 2
      // 0d8: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: lload 10
      // 0df: bipush 1
      // 0e0: anewarray 151
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25198 ]
      // 0ef: lload 2
      // 0f0: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: fcmpg
      // 0f6: aload 16
      // 0f8: ifnull 134
      // 0fb: ifge 106
      // 0fe: goto 105
      // 101: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 104: athrow
      // 105: return
      // 106: aload 0
      // 107: aload 16
      // 109: ifnull 173
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25199 ]
      // 10f: lload 2
      // 110: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: lload 12
      // 117: bipush 1
      // 118: anewarray 151
      // 11b: dup_x2
      // 11c: dup_x2
      // 11d: pop
      // 11e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 121: bipush 0
      // 122: swap
      // 123: aastore
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25200 ]
      // 127: lload 2
      // 128: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: goto 134
      // 130: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 133: athrow
      // 134: aload 0
      // 135: bipush 1
      // 136: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2789 ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25201 ]
      // 13b: lload 2
      // 13c: lxor
      // 13d: invokedynamic d (IJ)I bsm=dev/krypton/5L.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: lload 6
      // 144: bipush 3
      // 145: anewarray 151
      // 148: dup_x2
      // 149: dup_x2
      // 14a: pop
      // 14b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14e: bipush 2
      // 14f: swap
      // 150: aastore
      // 151: dup_x1
      // 152: swap
      // 153: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 156: bipush 1
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25202 ]
      // 164: lload 2
      // 165: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: if_icmpge 172
      // 16d: return
      // 16e: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 171: athrow
      // 172: aload 0
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25203 ]
      // 176: lload 2
      // 177: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25204 ]
      // 17f: lload 2
      // 180: invokedynamic g (JJ)Ldev/krypton/3u; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 16
      // 187: ifnull 1f2
      // 18a: lload 4
      // 18c: dup2_x1
      // 18d: pop2
      // 18e: bipush 2
      // 18f: anewarray 151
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
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25205 ]
      // 1a3: lload 2
      // 1a4: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ifeq 1d3
      // 1ac: goto 1b3
      // 1af: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b2: athrow
      // 1b3: aload 0
      // 1b4: lload 14
      // 1b6: bipush 1
      // 1b7: anewarray 151
      // 1ba: dup_x2
      // 1bb: dup_x2
      // 1bc: pop
      // 1bd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25206 ]
      // 1c6: lload 2
      // 1c7: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: goto 1d3
      // 1cf: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d2: athrow
      // 1d3: aload 0
      // 1d4: aload 16
      // 1d6: ifnull 21c
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25207 ]
      // 1dc: lload 2
      // 1dd: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25208 ]
      // 1e5: lload 2
      // 1e6: invokedynamic g (JJ)Ldev/krypton/3u; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: goto 1f2
      // 1ee: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f1: athrow
      // 1f2: lload 4
      // 1f4: dup2_x1
      // 1f5: pop2
      // 1f6: bipush 2
      // 1f7: anewarray 151
      // 1fa: dup_x1
      // 1fb: swap
      // 1fc: bipush 1
      // 1fd: swap
      // 1fe: aastore
      // 1ff: dup_x2
      // 200: dup_x2
      // 201: pop
      // 202: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 205: bipush 0
      // 206: swap
      // 207: aastore
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25209 ]
      // 20b: lload 2
      // 20c: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ifeq 234
      // 214: aload 0
      // 215: goto 21c
      // 218: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21b: athrow
      // 21c: lload 8
      // 21e: bipush 1
      // 21f: anewarray 151
      // 222: dup_x2
      // 223: dup_x2
      // 224: pop
      // 225: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 228: bipush 0
      // 229: swap
      // 22a: aastore
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25210 ]
      // 22e: lload 2
      // 22f: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: return
   }

   private void _j/* $VF was: 2j*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5L.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25211 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25212 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: aload 0
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25213 ]
      // 023: lload 2
      // 024: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25214 ]
      // 02c: lload 2
      // 02d: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25215 ]
      // 035: lload 2
      // 036: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25216 ]
      // 03e: lload 2
      // 03f: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: astore 7
      // 046: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 049: aload 0
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25217 ]
      // 04d: lload 2
      // 04e: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25218 ]
      // 056: lload 2
      // 057: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25219 ]
      // 05f: lload 2
      // 060: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25220 ]
      // 068: lload 2
      // 069: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: astore 8
      // 070: astore 6
      // 072: aload 7
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25221 ]
      // 077: lload 2
      // 078: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: aload 6
      // 07f: ifnull 0c2
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25222 ]
      // 085: lload 2
      // 086: invokedynamic g (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25223 ]
      // 08e: lload 2
      // 08f: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ifeq 0a3
      // 097: goto 09e
      // 09a: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09d: athrow
      // 09e: return
      // 09f: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: aload 8
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25224 ]
      // 0a8: lload 2
      // 0a9: lcmp
      // 0aa: iflt 0de
      // 0ad: aload 6
      // 0af: ifnull 0de
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25225 ]
      // 0b5: lload 2
      // 0b6: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_9323; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25226 ]
      // 0c5: lload 2
      // 0c6: invokedynamic g (JJ)Lnet/minecraft/class_9331; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25227 ]
      // 0ce: lload 2
      // 0cf: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ifeq 0dc
      // 0d7: return
      // 0d8: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0db: athrow
      // 0dc: aload 7
      // 0de: aload 6
      // 0e0: ifnull 0f9
      // 0e3: instanceof net/minecraft/class_1811
      // 0e6: ifne 113
      // 0e9: goto 0f0
      // 0ec: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef: athrow
      // 0f0: aload 8
      // 0f2: goto 0f9
      // 0f5: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f8: athrow
      // 0f9: instanceof net/minecraft/class_1811
      // 0fc: lload 2
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25228 ]
      // 100: lcmp
      // 101: ifge 135
      // 104: aload 6
      // 106: ifnull 135
      // 109: ifeq 114
      // 10c: goto 113
      // 10f: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 112: athrow
      // 113: return
      // 114: aload 0
      // 115: aload 6
      // 117: ifnull 19f
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25229 ]
      // 11d: lload 2
      // 11e: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: lload 4
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25230 ]
      // 128: lload 2
      // 129: invokedynamic Å (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: goto 135
      // 131: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 134: athrow
      // 135: ifeq 182
      // 138: aload 0
      // 139: aload 6
      // 13b: ifnull 19f
      // 13e: goto 145
      // 141: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25231 ]
      // 148: lload 2
      // 149: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25232 ]
      // 151: lload 2
      // 152: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25233 ]
      // 15a: lload 2
      // 15b: invokedynamic Å (Ljava/lang/Object;JJ)J bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25234 ]
      // 163: lload 2
      // 164: lcmp
      // 165: ifle 185
      // 168: bipush 1
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25235 ]
      // 16c: lload 2
      // 16d: invokedynamic à (JIJJ)I bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: bipush 1
      // 173: if_icmpeq 182
      // 176: goto 17d
      // 179: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17c: athrow
      // 17d: return
      // 17e: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 181: athrow
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25236 ]
      // 185: lload 2
      // 186: invokedynamic g (JJ)Lnet/minecraft/class_3675$class_307; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: bipush 1
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25237 ]
      // 18f: lload 2
      // 190: invokedynamic Å (Ljava/lang/Object;IJJ)Lnet/minecraft/class_3675$class_306; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25238 ]
      // 198: lload 2
      // 199: invokedynamic à (Ljava/lang/Object;JJ)V bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: aload 0
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25239 ]
      // 1a2: lload 2
      // 1a3: invokedynamic à (JJ)J bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25240 ]
      // 1ab: lload 2
      // 1ac: invokedynamic Æ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: return
   }

   private void _h/* $VF was: 2h*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5L.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25241 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25242 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 022: astore 6
      // 024: aload 0
      // 025: aload 6
      // 027: ifnull 05e
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25243 ]
      // 02d: lload 2
      // 02e: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25244 ]
      // 036: lload 2
      // 037: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25245 ]
      // 03f: lload 2
      // 040: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25246 ]
      // 048: lload 2
      // 049: invokedynamic g (JJ)Lnet/minecraft/class_239$class_240; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: if_acmpne 05d
      // 051: goto 058
      // 054: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 057: athrow
      // 058: return
      // 059: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05c: athrow
      // 05d: aload 0
      // 05e: aload 6
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25247 ]
      // 063: lload 2
      // 064: lcmp
      // 065: ifle 098
      // 068: ifnull 096
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25248 ]
      // 06e: lload 2
      // 06f: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25249 ]
      // 077: lload 2
      // 078: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25250 ]
      // 080: lload 2
      // 081: invokedynamic Å (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ifeq 095
      // 089: goto 090
      // 08c: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08f: athrow
      // 090: return
      // 091: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 094: athrow
      // 095: aload 0
      // 096: aload 6
      // 098: ifnull 0c1
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25251 ]
      // 09e: lload 2
      // 09f: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: lload 4
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25252 ]
      // 0a9: lload 2
      // 0aa: invokedynamic Å (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ifeq 0f7
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c0: athrow
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25253 ]
      // 0c4: lload 2
      // 0c5: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25254 ]
      // 0cd: lload 2
      // 0ce: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25255 ]
      // 0d6: lload 2
      // 0d7: invokedynamic Å (Ljava/lang/Object;JJ)J bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25256 ]
      // 0df: lload 2
      // 0e0: lcmp
      // 0e1: ifle 0fa
      // 0e4: bipush 0
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25257 ]
      // 0e8: lload 2
      // 0e9: invokedynamic à (JIJJ)I bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: bipush 1
      // 0ef: if_icmpeq 0f7
      // 0f2: return
      // 0f3: invokestatic dev/krypton/5L.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25258 ]
      // 0fa: lload 2
      // 0fb: invokedynamic g (JJ)Lnet/minecraft/class_3675$class_307; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: bipush 0
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25259 ]
      // 104: lload 2
      // 105: invokedynamic Å (Ljava/lang/Object;IJJ)Lnet/minecraft/class_3675$class_306; bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25260 ]
      // 10d: lload 2
      // 10e: invokedynamic à (Ljava/lang/Object;JJ)V bsm=dev/krypton/5L.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: return
   }

   private int _/* $VF was: 9*/(Object[] var1) {
      int var2 = (Integer)var1[1];
      long var3 = (Long)var1[2];
      int var5 = (Integer)var1[0];
      var3 = b ^ var3;
      return var5 + (int)(c<"à">((long)Constants.cl<"c",25261>(), var3) * (var2 - var5 + 1));
   }

   static {
      a.b804821ee8d998c32.a.init(5L.class, 40);
      b();
      long var5 = b ^ 11255036498543L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[6];
      int var10 = 0;
      String var11 = " ¿3ÍÉlã\u0097jÝ¢\u0086Â(½\u0083úÖ°n£{_\u0080µ*\u0095\u0019\u0000Îsn";
      int var12 = " ¿3ÍÉlã\u0097jÝ¢\u0086Â(½\u0083úÖ°n£{_\u0080µ*\u0095\u0019\u0000Îsn".length();
      byte var9 = 0;

      label33:
      while (true) {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         long[] var19 = var13;
         var10001 = var10++;
         long var24 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var15 = var24;
            byte[] var17 = var7.doFinal(
               new byte[]{
                  (byte)(var15 >>> 56),
                  (byte)(var15 >>> 48),
                  (byte)(var15 >>> 40),
                  (byte)(var15 >>> 32),
                  (byte)(var15 >>> 24),
                  (byte)(var15 >>> 16),
                  (byte)(var15 >>> 8),
                  (byte)var15
               }
            );
            long var31 = (var17[0] & 255L) << 56
               | (var17[1] & 255L) << 48
               | (var17[2] & 255L) << 40
               | (var17[3] & 255L) << 32
               | (var17[4] & 255L) << 24
               | (var17[5] & 255L) << 16
               | (var17[6] & 255L) << 8
               | var17[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var31;
                  if (var9 >= var12) {
                     c = var13;
                     d = new Integer[6];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -364281486384642417L;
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
                     long var27 = (var4[0] & 255L) << 56
                        | (var4[1] & 255L) << 48
                        | (var4[2] & 255L) << 40
                        | (var4[3] & 255L) << 32
                        | (var4[4] & 255L) << 24
                        | (var4[5] & 255L) << 16
                        | (var4[6] & 255L) << 8
                        | var4[7] & 255L;
                     byte var23 = -1;
                     i = var27;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var9 < var12) {
                     continue label33;
                  }

                  var11 = "Ç¥õ`º^0×\u0096Ì6*ûPÎ&";
                  var12 = "Ç¥õ`º^0×\u0096Ì6*ûPÎ&".length();
                  var9 = 0;
            }

            byte var22 = var9;
            var9 += 8;
            var14 = var11.substring(var22, var9).getBytes("ISO-8859-1");
            var19 = var13;
            var10001 = var10++;
            var24 = (var14[0] & 255L) << 56
               | (var14[1] & 255L) << 48
               | (var14[2] & 255L) << 40
               | (var14[3] & 255L) << 32
               | (var14[4] & 255L) << 24
               | (var14[5] & 255L) << 16
               | (var14[6] & 255L) << 8
               | var14[7] & 255L;
            var28 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",25262>()) ^ (int)Constants.ci<"c",2790>();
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
                  Cipher.getInstance((String)Constants.cs<"c",14670>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",14671>()),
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
            throw new RuntimeException((String)Constants.cs<"c",14672>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2791>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2792>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2793>()) << 8
            | var10[7] & (int)Constants.ci<"c",2794>();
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
            (String)Constants.cs<"c",14673>() + (String)Constants.cs<"c",14674>() + var1 + (String)Constants.cs<"c",14675>() + var2.toString(), var5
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
               case 0 -> 52;
               case 1 -> 1;
               case 2 -> 13;
               case 3 -> 56;
               case 4 -> 27;
               case 5 -> 61;
               case 6 -> 38;
               case 7 -> 35;
               case 8 -> 20;
               case 9 -> 62;
               case 10 -> 48;
               case 11 -> 40;
               case 12 -> 53;
               case 13 -> 12;
               case 14 -> 19;
               case 15 -> 34;
               case 16 -> 31;
               case 17 -> 49;
               case 18 -> 36;
               case 19 -> 50;
               case 20 -> 5;
               case 21 -> 55;
               case 22 -> 26;
               case 23 -> 0;
               case 24 -> 30;
               case 25 -> 47;
               case 26 -> 16;
               case 27 -> 25;
               case 28 -> 37;
               case 29 -> 11;
               case 30 -> 6;
               case 31 -> 9;
               case 32 -> 32;
               case 33 -> 42;
               case 34 -> 17;
               case 35 -> 44;
               case 36 -> 46;
               case 37 -> 8;
               case 38 -> 2;
               case 39 -> 58;
               case 40 -> 10;
               case 41 -> 14;
               case 42 -> 59;
               case 43 -> 45;
               case 44 -> 43;
               case 45 -> 41;
               case 46 -> 4;
               case 47 -> 63;
               case 48 -> 60;
               case 49 -> 57;
               case 50 -> 3;
               case 51 -> 22;
               case 52 -> 54;
               case 53 -> 28;
               case 54 -> 33;
               case 55 -> 23;
               case 56 -> 18;
               case 57 -> 51;
               case 58 -> 7;
               case 59 -> 24;
               case 60 -> 29;
               case 61 -> 21;
               case 62 -> 15;
               default -> 39;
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
      j[0] = (String)Constants.cs<"c",14676>();
      var10000[1] = (String)Constants.cs<"c",14677>();
      var10000[2] = (String)Constants.cs<"c",14678>();
      var10000[3] = (String)Constants.cs<"c",14679>();
      var10000[4] = (String)Constants.cs<"c",14680>();
      var10000[5] = int.class;
      k[5] = (String)Constants.cs<"c",14681>();
      var10000[6] = (String)Constants.cs<"c",14682>();
      var10000[7] = (String)Constants.cs<"c",14683>();
      var10000[8] = boolean.class;
      k[8] = (String)Constants.cs<"c",14684>();
      var10000[9] = (String)Constants.cs<"c",14685>();
      var10000[10] = long.class;
      k[10] = (String)Constants.cs<"c",14686>();
      var10000[11] = (String)Constants.cs<"c",14687>();
      var10000[12] = (String)Constants.cs<"c",14688>();
      var10000[13] = (String)Constants.cs<"c",14689>();
      var10000[14] = (String)Constants.cs<"c",14690>();
      var10000[15] = (String)Constants.cs<"c",14691>();
      var10000[16] = (String)Constants.cs<"c",14692>();
      var10000[17] = void.class;
      k[17] = (String)Constants.cs<"c",14693>();
      var10000[18] = (String)Constants.cs<"c",14694>();
      var10000[19] = (String)Constants.cs<"c",14695>();
      var10000[20] = (String)Constants.cs<"c",14696>();
      var10000[21] = (String)Constants.cs<"c",14697>();
      var10000[22] = (String)Constants.cs<"c",14698>();
      var10000[23] = (String)Constants.cs<"c",14699>();
      var10000[24] = (String)Constants.cs<"c",14700>();
      var10000[25] = (String)Constants.cs<"c",14701>();
      var10000[26] = (String)Constants.cs<"c",14702>();
      var10000[27] = (String)Constants.cs<"c",14703>();
      var10000[28] = (String)Constants.cs<"c",14704>();
      var10000[29] = (String)Constants.cs<"c",14705>();
      var10000[30] = (String)Constants.cs<"c",14706>();
      var10000[31] = (String)Constants.cs<"c",14707>();
      var10000[32] = float.class;
      k[32] = (String)Constants.cs<"c",14708>();
      var10000[33] = (String)Constants.cs<"c",14709>();
      var10000[34] = double.class;
      k[34] = (String)Constants.cs<"c",14710>();
      var10000[35] = (String)Constants.cs<"c",14711>();
      var10000[36] = (String)Constants.cs<"c",14712>();
      var10000[37] = (String)Constants.cs<"c",14713>();
      var10000[38] = (String)Constants.cs<"c",14714>();
      var10000[39] = (String)Constants.cs<"c",14715>();
      var10000[40] = (String)Constants.cs<"c",14716>();
      var10000[41] = (String)Constants.cs<"c",14717>();
      var10000[42] = (String)Constants.cs<"c",14718>();
      var10000[43] = (String)Constants.cs<"c",14719>();
      var10000[44] = (String)Constants.cs<"c",14720>();
      var10000[45] = (String)Constants.cs<"c",14721>();
      var10000[46] = (String)Constants.cs<"c",14722>();
      var10000[47] = (String)Constants.cs<"c",14723>();
      var10000[48] = (String)Constants.cs<"c",14724>();
      var10000[49] = (String)Constants.cs<"c",14725>();
      var10000[50] = (String)Constants.cs<"c",14726>();
      var10000[51] = (String)Constants.cs<"c",14727>();
      var10000[52] = (String)Constants.cs<"c",14728>();
      var10000[53] = (String)Constants.cs<"c",14729>();
      var10000[54] = (String)Constants.cs<"c",14730>();
      var10000[55] = (String)Constants.cs<"c",14731>();
      var10000[56] = (String)Constants.cs<"c",14732>();
      var10000[57] = (String)Constants.cs<"c",14733>();
      var10000[58] = (String)Constants.cs<"c",14734>();
      var10000[59] = (String)Constants.cs<"c",14735>();
      var10000[60] = (String)Constants.cs<"c",14736>();
      var10000[61] = (String)Constants.cs<"c",14737>();
      var10000[62] = (String)Constants.cs<"c",14738>();
      var10000[63] = (String)Constants.cs<"c",14739>();
      var10000[64] = (String)Constants.cs<"c",14740>();
      var10000[65] = (String)Constants.cs<"c",14741>();
      var10000[66] = (String)Constants.cs<"c",14742>();
      var10000[67] = (String)Constants.cs<"c",14743>();
      var10000[68] = (String)Constants.cs<"c",14744>();
      var10000[69] = (String)Constants.cs<"c",14745>();
      var10000[70] = (String)Constants.cs<"c",14746>();
      var10000[71] = (String)Constants.cs<"c",14747>();
      var10000[72] = (String)Constants.cs<"c",14748>();
      var10000[73] = (String)Constants.cs<"c",14749>();
      var10000[74] = (String)Constants.cs<"c",14750>();
      var10000[75] = (String)Constants.cs<"c",14751>();
      var10000[76] = (String)Constants.cs<"c",14752>();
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

            if (var12.getName().equals((String)Constants.cs<"c",14753>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",14754>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",25263>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",14755>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",25264>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",14756>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",14757>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",14758>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",25265>(), 0L);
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
         if (var8 != 252 && var8 != 198 && var8 != 'g' && var8 != 235) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 224) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",14759>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",14760>()))
            .append((String)Constants.cs<"c",14761>())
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
            (String)Constants.cs<"c",14762>() + (String)Constants.cs<"c",14763>() + var1 + (String)Constants.cs<"c",14764>() + var2.toString(), var5
         );
      }
   }
}
