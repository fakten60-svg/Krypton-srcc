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

public class 0t {
   private static final int 2;
   private static final int 4;
   private static final int 1;
   private static final int 6;
   private static final int 5;
   public static final 2x[] 0;
   private static final long a = dev.krypton.d.a(5531101671901547389L, -6791039723444439490L, MethodHandles.lookup().lookupClass()).a(91057871760606L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[99];
   private static final String[] f = new String[99];

   private _t/* $VF was: 0t*/() {
   }

   public static 2x _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: pop
      // 00c: getstatic dev/krypton/0t.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast net/minecraft/class_2680
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1320 ]
      // 020: lload 2
      // 021: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 5
      // 028: aload 5
      // 02a: aload 4
      // 02c: ifnull 052
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1321 ]
      // 032: lload 2
      // 033: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: if_acmpne 050
      // 03b: goto 042
      // 03e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 041: athrow
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1322 ]
      // 045: lload 2
      // 046: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: areturn
      // 04c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04f: athrow
      // 050: aload 5
      // 052: aload 4
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1323 ]
      // 057: lload 2
      // 058: lcmp
      // 059: ifle 084
      // 05c: ifnull 082
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1324 ]
      // 062: lload 2
      // 063: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: if_acmpne 080
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1325 ]
      // 075: lload 2
      // 076: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: areturn
      // 07c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07f: athrow
      // 080: aload 5
      // 082: aload 4
      // 084: lload 2
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1326 ]
      // 088: lcmp
      // 089: ifgt 0b4
      // 08c: ifnull 0b2
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1327 ]
      // 092: lload 2
      // 093: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: if_acmpne 0b0
      // 09b: goto 0a2
      // 09e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a1: athrow
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1328 ]
      // 0a5: lload 2
      // 0a6: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: areturn
      // 0ac: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0af: athrow
      // 0b0: aload 5
      // 0b2: aload 4
      // 0b4: lload 2
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1329 ]
      // 0b8: lcmp
      // 0b9: ifgt 0e4
      // 0bc: ifnull 0e2
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1330 ]
      // 0c2: lload 2
      // 0c3: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: if_acmpne 0e0
      // 0cb: goto 0d2
      // 0ce: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d1: athrow
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1331 ]
      // 0d5: lload 2
      // 0d6: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: areturn
      // 0dc: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0df: athrow
      // 0e0: aload 5
      // 0e2: aload 4
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1332 ]
      // 0e7: lload 2
      // 0e8: lcmp
      // 0e9: iflt 114
      // 0ec: ifnull 112
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1333 ]
      // 0f2: lload 2
      // 0f3: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: if_acmpne 110
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 101: athrow
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1334 ]
      // 105: lload 2
      // 106: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: areturn
      // 10c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10f: athrow
      // 110: aload 5
      // 112: aload 4
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1335 ]
      // 117: lload 2
      // 118: lcmp
      // 119: iflt 144
      // 11c: ifnull 142
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1336 ]
      // 122: lload 2
      // 123: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: if_acmpne 140
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 131: athrow
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1337 ]
      // 135: lload 2
      // 136: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: areturn
      // 13c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13f: athrow
      // 140: aload 5
      // 142: aload 4
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1338 ]
      // 147: lload 2
      // 148: lcmp
      // 149: ifle 174
      // 14c: ifnull 172
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1339 ]
      // 152: lload 2
      // 153: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: if_acmpne 170
      // 15b: goto 162
      // 15e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 161: athrow
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1340 ]
      // 165: lload 2
      // 166: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: areturn
      // 16c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16f: athrow
      // 170: aload 5
      // 172: aload 4
      // 174: lload 2
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1341 ]
      // 178: lcmp
      // 179: ifgt 1a4
      // 17c: ifnull 1a2
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1342 ]
      // 182: lload 2
      // 183: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: if_acmpne 1a0
      // 18b: goto 192
      // 18e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 191: athrow
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1343 ]
      // 195: lload 2
      // 196: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: areturn
      // 19c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: aload 5
      // 1a2: aload 4
      // 1a4: lload 2
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1344 ]
      // 1a8: lcmp
      // 1a9: ifgt 1d4
      // 1ac: ifnull 1d2
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1345 ]
      // 1b2: lload 2
      // 1b3: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: if_acmpne 1d0
      // 1bb: goto 1c2
      // 1be: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c1: athrow
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1346 ]
      // 1c5: lload 2
      // 1c6: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: areturn
      // 1cc: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cf: athrow
      // 1d0: aload 5
      // 1d2: aload 4
      // 1d4: lload 2
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1347 ]
      // 1d8: lcmp
      // 1d9: ifge 1fd
      // 1dc: ifnull 1fb
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1348 ]
      // 1e2: lload 2
      // 1e3: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: if_acmpeq 21b
      // 1eb: goto 1f2
      // 1ee: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f1: athrow
      // 1f2: aload 5
      // 1f4: goto 1fb
      // 1f7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fa: athrow
      // 1fb: aload 4
      // 1fd: lload 2
      // 1fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1349 ]
      // 201: lcmp
      // 202: ifge 22d
      // 205: ifnull 22b
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1350 ]
      // 20b: lload 2
      // 20c: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: if_acmpne 229
      // 214: goto 21b
      // 217: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21a: athrow
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1351 ]
      // 21e: lload 2
      // 21f: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: areturn
      // 225: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 228: athrow
      // 229: aload 5
      // 22b: aload 4
      // 22d: lload 2
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1352 ]
      // 231: lcmp
      // 232: ifgt 25d
      // 235: ifnull 25b
      // 238: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1353 ]
      // 23b: lload 2
      // 23c: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: if_acmpne 259
      // 244: goto 24b
      // 247: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24a: athrow
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1354 ]
      // 24e: lload 2
      // 24f: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: areturn
      // 255: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 258: athrow
      // 259: aload 5
      // 25b: aload 4
      // 25d: lload 2
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1355 ]
      // 261: lcmp
      // 262: ifgt 286
      // 265: ifnull 284
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1356 ]
      // 26b: lload 2
      // 26c: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: if_acmpeq 31f
      // 274: goto 27b
      // 277: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27a: athrow
      // 27b: aload 5
      // 27d: goto 284
      // 280: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 283: athrow
      // 284: aload 4
      // 286: lload 2
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1357 ]
      // 28a: lcmp
      // 28b: ifge 2af
      // 28e: ifnull 2ad
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1358 ]
      // 294: lload 2
      // 295: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: if_acmpeq 31f
      // 29d: goto 2a4
      // 2a0: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a3: athrow
      // 2a4: aload 5
      // 2a6: goto 2ad
      // 2a9: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ac: athrow
      // 2ad: aload 4
      // 2af: lload 2
      // 2b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1359 ]
      // 2b3: lcmp
      // 2b4: ifgt 2d8
      // 2b7: ifnull 2d6
      // 2ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1360 ]
      // 2bd: lload 2
      // 2be: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: if_acmpeq 31f
      // 2c6: goto 2cd
      // 2c9: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2cc: athrow
      // 2cd: aload 5
      // 2cf: goto 2d6
      // 2d2: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d5: athrow
      // 2d6: aload 4
      // 2d8: lload 2
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1361 ]
      // 2dc: lcmp
      // 2dd: ifge 301
      // 2e0: ifnull 2ff
      // 2e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1362 ]
      // 2e6: lload 2
      // 2e7: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: if_acmpeq 31f
      // 2ef: goto 2f6
      // 2f2: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f5: athrow
      // 2f6: aload 5
      // 2f8: goto 2ff
      // 2fb: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fe: athrow
      // 2ff: aload 4
      // 301: lload 2
      // 302: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1363 ]
      // 305: lcmp
      // 306: ifge 331
      // 309: ifnull 32f
      // 30c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1364 ]
      // 30f: lload 2
      // 310: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: if_acmpne 32d
      // 318: goto 31f
      // 31b: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31e: athrow
      // 31f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1365 ]
      // 322: lload 2
      // 323: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: areturn
      // 329: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32c: athrow
      // 32d: aload 5
      // 32f: aload 4
      // 331: ifnull 351
      // 334: instanceof net/minecraft/class_2302
      // 337: ifeq 34f
      // 33a: goto 341
      // 33d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 340: athrow
      // 341: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1366 ]
      // 344: lload 2
      // 345: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: areturn
      // 34b: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34e: athrow
      // 34f: aload 5
      // 351: instanceof net/minecraft/class_2397
      // 354: ifeq 365
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1367 ]
      // 35a: lload 2
      // 35b: invokedynamic Ê (JJ)Ldev/krypton/2x; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: areturn
      // 361: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 364: athrow
      // 365: aconst_null
      // 366: areturn
   }

   public static boolean _/* $VF was: 3*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 5
      // 018: aaload
      // 019: checkcast net/minecraft/class_2680
      // 01c: astore 5
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 1
      // 028: dup
      // 029: bipush 0
      // 02a: aaload
      // 02b: checkcast java/lang/Long
      // 02e: invokevirtual java/lang/Long.longValue ()J
      // 031: lstore 3
      // 032: dup
      // 033: bipush 1
      // 034: aaload
      // 035: checkcast dev/krypton/6Z
      // 038: astore 7
      // 03a: pop
      // 03b: getstatic dev/krypton/0t.a J
      // 03e: lload 3
      // 03f: lxor
      // 040: lstore 3
      // 041: lload 3
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1368 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1369 ]
      // 04a: land
      // 04b: lstore 8
      // 04d: dup2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1370 ]
      // 051: lxor
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1371 ]
      // 055: land
      // 056: lstore 10
      // 058: dup2
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1372 ]
      // 05c: lxor
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1373 ]
      // 060: land
      // 061: lstore 12
      // 063: dup2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1374 ]
      // 067: lxor
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1375 ]
      // 06b: land
      // 06c: lstore 14
      // 06e: dup2
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1376 ]
      // 072: lxor
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1377 ]
      // 076: land
      // 077: lstore 16
      // 079: dup2
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1378 ]
      // 07d: lxor
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1379 ]
      // 081: land
      // 082: lstore 18
      // 084: dup2
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1380 ]
      // 088: lxor
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1381 ]
      // 08c: land
      // 08d: lstore 20
      // 08f: pop2
      // 090: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 093: astore 25
      // 095: aload 5
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1382 ]
      // 09a: lload 3
      // 09b: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: astore 26
      // 0a2: aload 26
      // 0a4: aload 25
      // 0a6: ifnull 16e
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1383 ]
      // 0ac: lload 3
      // 0ad: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: if_acmpne 16c
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bb: athrow
      // 0bc: aload 5
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1384 ]
      // 0c1: lload 3
      // 0c2: lcmp
      // 0c3: iflt 145
      // 0c6: aload 25
      // 0c8: ifnull 145
      // 0cb: goto 0d2
      // 0ce: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d1: athrow
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1385 ]
      // 0d5: lload 3
      // 0d6: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1386 ]
      // 0de: lload 3
      // 0df: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: checkcast java/lang/Integer
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1387 ]
      // 0ea: lload 3
      // 0eb: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 210 ]
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1388 ]
      // 0f5: lload 3
      // 0f6: lxor
      // 0f7: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: if_icmpge 16a
      // 0ff: goto 106
      // 102: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 105: athrow
      // 106: aload 7
      // 108: iload 1
      // 109: iload 6
      // 10b: bipush 1
      // 10c: iadd
      // 10d: lload 12
      // 10f: iload 2
      // 110: bipush 4
      // 111: anewarray 4
      // 114: dup_x1
      // 115: swap
      // 116: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 119: bipush 3
      // 11a: swap
      // 11b: aastore
      // 11c: dup_x2
      // 11d: dup_x2
      // 11e: pop
      // 11f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 122: bipush 2
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12a: bipush 1
      // 12b: swap
      // 12c: aastore
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 0
      // 133: swap
      // 134: aastore
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1389 ]
      // 138: lload 3
      // 139: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: goto 145
      // 141: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 144: athrow
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1390 ]
      // 148: lload 3
      // 149: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1391 ]
      // 151: lload 3
      // 152: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 25
      // 159: ifnull 167
      // 15c: ifeq 16a
      // 15f: goto 166
      // 162: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 165: athrow
      // 166: bipush 1
      // 167: goto 16b
      // 16a: bipush 0
      // 16b: ireturn
      // 16c: aload 26
      // 16e: aload 25
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1392 ]
      // 173: lload 3
      // 174: lcmp
      // 175: iflt 199
      // 178: ifnull 197
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1393 ]
      // 17e: lload 3
      // 17f: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: if_acmpeq 1b7
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18d: athrow
      // 18e: aload 26
      // 190: goto 197
      // 193: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 196: athrow
      // 197: aload 25
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1394 ]
      // 19c: lload 3
      // 19d: lcmp
      // 19e: iflt 263
      // 1a1: ifnull 261
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1395 ]
      // 1a7: lload 3
      // 1a8: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: if_acmpne 25f
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b6: athrow
      // 1b7: aload 5
      // 1b9: lload 3
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1396 ]
      // 1bd: lcmp
      // 1be: ifge 241
      // 1c1: aload 25
      // 1c3: ifnull 241
      // 1c6: goto 1cd
      // 1c9: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cc: athrow
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1397 ]
      // 1d0: lload 3
      // 1d1: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1398 ]
      // 1d9: lload 3
      // 1da: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: checkcast java/lang/Integer
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1399 ]
      // 1e5: lload 3
      // 1e6: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 211 ]
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1400 ]
      // 1f1: lload 3
      // 1f2: lxor
      // 1f3: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: if_icmpge 25d
      // 1fb: goto 202
      // 1fe: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 201: athrow
      // 202: aload 7
      // 204: iload 1
      // 205: iload 6
      // 207: bipush 1
      // 208: isub
      // 209: lload 12
      // 20b: iload 2
      // 20c: bipush 4
      // 20d: anewarray 4
      // 210: dup_x1
      // 211: swap
      // 212: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 215: bipush 3
      // 216: swap
      // 217: aastore
      // 218: dup_x2
      // 219: dup_x2
      // 21a: pop
      // 21b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21e: bipush 2
      // 21f: swap
      // 220: aastore
      // 221: dup_x1
      // 222: swap
      // 223: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 226: bipush 1
      // 227: swap
      // 228: aastore
      // 229: dup_x1
      // 22a: swap
      // 22b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22e: bipush 0
      // 22f: swap
      // 230: aastore
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1401 ]
      // 234: lload 3
      // 235: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: goto 241
      // 23d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 240: athrow
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1402 ]
      // 244: lload 3
      // 245: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: aload 25
      // 24c: ifnull 25a
      // 24f: ifeq 25d
      // 252: goto 259
      // 255: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 258: athrow
      // 259: bipush 1
      // 25a: goto 25e
      // 25d: bipush 0
      // 25e: ireturn
      // 25f: aload 26
      // 261: aload 25
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1403 ]
      // 266: lload 3
      // 267: lcmp
      // 268: ifle 40b
      // 26b: ifnull 409
      // 26e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1404 ]
      // 271: lload 3
      // 272: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: if_acmpne 407
      // 27a: goto 281
      // 27d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 280: athrow
      // 281: aload 5
      // 283: lload 3
      // 284: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1405 ]
      // 287: lcmp
      // 288: ifge 311
      // 28b: aload 25
      // 28d: ifnull 311
      // 290: goto 297
      // 293: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 296: athrow
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1406 ]
      // 29a: lload 3
      // 29b: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1407 ]
      // 2a3: lload 3
      // 2a4: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: checkcast java/lang/Integer
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1408 ]
      // 2af: lload 3
      // 2b0: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: ifeq 2c5
      // 2b8: goto 2bf
      // 2bb: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2be: athrow
      // 2bf: bipush 0
      // 2c0: ireturn
      // 2c1: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c4: athrow
      // 2c5: aload 7
      // 2c7: iload 1
      // 2c8: iload 6
      // 2ca: lload 3
      // 2cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1409 ]
      // 2ce: lcmp
      // 2cf: ifge 2d9
      // 2d2: aload 25
      // 2d4: ifnull 344
      // 2d7: bipush 1
      // 2d8: iadd
      // 2d9: lload 12
      // 2db: iload 2
      // 2dc: bipush 4
      // 2dd: anewarray 4
      // 2e0: dup_x1
      // 2e1: swap
      // 2e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e5: bipush 3
      // 2e6: swap
      // 2e7: aastore
      // 2e8: dup_x2
      // 2e9: dup_x2
      // 2ea: pop
      // 2eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ee: bipush 2
      // 2ef: swap
      // 2f0: aastore
      // 2f1: dup_x1
      // 2f2: swap
      // 2f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f6: bipush 1
      // 2f7: swap
      // 2f8: aastore
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fe: bipush 0
      // 2ff: swap
      // 300: aastore
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1410 ]
      // 304: lload 3
      // 305: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: goto 311
      // 30d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 310: athrow
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1411 ]
      // 314: lload 3
      // 315: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: lload 3
      // 31b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1412 ]
      // 31e: lcmp
      // 31f: ifgt 326
      // 322: ifne 32b
      // 325: bipush 0
      // 326: ireturn
      // 327: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32a: athrow
      // 32b: aload 7
      // 32d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1413 ]
      // 330: lload 3
      // 331: lcmp
      // 332: iflt 3a8
      // 335: aload 25
      // 337: ifnull 3a8
      // 33a: iload 1
      // 33b: iload 6
      // 33d: goto 344
      // 340: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 343: athrow
      // 344: iload 2
      // 345: istore 22
      // 347: istore 23
      // 349: istore 24
      // 34b: lload 20
      // 34d: iload 24
      // 34f: iload 23
      // 351: iload 22
      // 353: bipush 5
      // 354: anewarray 4
      // 357: dup_x1
      // 358: swap
      // 359: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 35c: bipush 4
      // 35d: swap
      // 35e: aastore
      // 35f: dup_x1
      // 360: swap
      // 361: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 364: bipush 3
      // 365: swap
      // 366: aastore
      // 367: dup_x1
      // 368: swap
      // 369: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36c: bipush 2
      // 36d: swap
      // 36e: aastore
      // 36f: dup_x2
      // 370: dup_x2
      // 371: pop
      // 372: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 375: bipush 1
      // 376: swap
      // 377: aastore
      // 378: dup_x1
      // 379: swap
      // 37a: bipush 0
      // 37b: swap
      // 37c: aastore
      // 37d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1414 ]
      // 380: lload 3
      // 381: invokedynamic ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1415 ]
      // 389: lload 3
      // 38a: lcmp
      // 38b: iflt 3a1
      // 38e: bipush 1
      // 38f: iadd
      // 390: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 212 ]
      // 393: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1416 ]
      // 396: lload 3
      // 397: lxor
      // 398: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: if_icmplt 3a6
      // 3a0: bipush 0
      // 3a1: ireturn
      // 3a2: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a5: athrow
      // 3a6: aload 7
      // 3a8: iload 1
      // 3a9: iload 6
      // 3ab: bipush 1
      // 3ac: iadd
      // 3ad: lload 8
      // 3af: iload 2
      // 3b0: bipush 4
      // 3b1: anewarray 4
      // 3b4: dup_x1
      // 3b5: swap
      // 3b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3b9: bipush 3
      // 3ba: swap
      // 3bb: aastore
      // 3bc: dup_x2
      // 3bd: dup_x2
      // 3be: pop
      // 3bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c2: bipush 2
      // 3c3: swap
      // 3c4: aastore
      // 3c5: dup_x1
      // 3c6: swap
      // 3c7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3ca: bipush 1
      // 3cb: swap
      // 3cc: aastore
      // 3cd: dup_x1
      // 3ce: swap
      // 3cf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3d2: bipush 0
      // 3d3: swap
      // 3d4: aastore
      // 3d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1417 ]
      // 3d8: lload 3
      // 3d9: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: aload 25
      // 3e0: ifnull 402
      // 3e3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 213 ]
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1418 ]
      // 3e9: lload 3
      // 3ea: lxor
      // 3eb: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: if_icmplt 405
      // 3f3: goto 3fa
      // 3f6: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f9: athrow
      // 3fa: bipush 1
      // 3fb: goto 402
      // 3fe: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 401: athrow
      // 402: goto 406
      // 405: bipush 0
      // 406: ireturn
      // 407: aload 26
      // 409: aload 25
      // 40b: lload 3
      // 40c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1419 ]
      // 40f: lcmp
      // 410: ifgt 504
      // 413: ifnull 502
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1420 ]
      // 419: lload 3
      // 41a: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: if_acmpne 500
      // 422: goto 429
      // 425: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 428: athrow
      // 429: aload 7
      // 42b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1421 ]
      // 42e: lload 3
      // 42f: lcmp
      // 430: ifle 491
      // 433: aload 25
      // 435: ifnull 491
      // 438: goto 43f
      // 43b: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43e: athrow
      // 43f: iload 1
      // 440: iload 6
      // 442: bipush 1
      // 443: iadd
      // 444: lload 12
      // 446: iload 2
      // 447: bipush 4
      // 448: anewarray 4
      // 44b: dup_x1
      // 44c: swap
      // 44d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 450: bipush 3
      // 451: swap
      // 452: aastore
      // 453: dup_x2
      // 454: dup_x2
      // 455: pop
      // 456: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 459: bipush 2
      // 45a: swap
      // 45b: aastore
      // 45c: dup_x1
      // 45d: swap
      // 45e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 461: bipush 1
      // 462: swap
      // 463: aastore
      // 464: dup_x1
      // 465: swap
      // 466: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 469: bipush 0
      // 46a: swap
      // 46b: aastore
      // 46c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1422 ]
      // 46f: lload 3
      // 470: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1423 ]
      // 478: lload 3
      // 479: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47e: ifeq 4fe
      // 481: goto 488
      // 484: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 487: athrow
      // 488: aload 7
      // 48a: goto 491
      // 48d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 490: athrow
      // 491: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1424 ]
      // 494: lload 3
      // 495: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49a: iload 1
      // 49b: lload 10
      // 49d: iload 6
      // 49f: iload 2
      // 4a0: bipush 3
      // 4a1: bipush 7
      // 4a3: anewarray 4
      // 4a6: dup_x1
      // 4a7: swap
      // 4a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4ab: bipush 6
      // 4ad: swap
      // 4ae: aastore
      // 4af: dup_x1
      // 4b0: swap
      // 4b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4b4: bipush 5
      // 4b5: swap
      // 4b6: aastore
      // 4b7: dup_x1
      // 4b8: swap
      // 4b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4bc: bipush 4
      // 4bd: swap
      // 4be: aastore
      // 4bf: dup_x2
      // 4c0: dup_x2
      // 4c1: pop
      // 4c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c5: bipush 3
      // 4c6: swap
      // 4c7: aastore
      // 4c8: dup_x1
      // 4c9: swap
      // 4ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4cd: bipush 2
      // 4ce: swap
      // 4cf: aastore
      // 4d0: dup_x1
      // 4d1: swap
      // 4d2: bipush 1
      // 4d3: swap
      // 4d4: aastore
      // 4d5: dup_x1
      // 4d6: swap
      // 4d7: bipush 0
      // 4d8: swap
      // 4d9: aastore
      // 4da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1425 ]
      // 4dd: lload 3
      // 4de: invokedynamic ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: aload 25
      // 4e5: ifnull 4fb
      // 4e8: bipush 3
      // 4e9: if_icmpge 4fe
      // 4ec: goto 4f3
      // 4ef: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f2: athrow
      // 4f3: bipush 1
      // 4f4: goto 4fb
      // 4f7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4fa: athrow
      // 4fb: goto 4ff
      // 4fe: bipush 0
      // 4ff: ireturn
      // 500: aload 26
      // 502: aload 25
      // 504: lload 3
      // 505: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1426 ]
      // 508: lcmp
      // 509: ifge 63f
      // 50c: ifnull 63d
      // 50f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1427 ]
      // 512: lload 3
      // 513: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: if_acmpne 63b
      // 51b: goto 522
      // 51e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 521: athrow
      // 522: aload 7
      // 524: iload 1
      // 525: iload 6
      // 527: bipush 1
      // 528: iadd
      // 529: lload 12
      // 52b: iload 2
      // 52c: bipush 4
      // 52d: anewarray 4
      // 530: dup_x1
      // 531: swap
      // 532: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 535: bipush 3
      // 536: swap
      // 537: aastore
      // 538: dup_x2
      // 539: dup_x2
      // 53a: pop
      // 53b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53e: bipush 2
      // 53f: swap
      // 540: aastore
      // 541: dup_x1
      // 542: swap
      // 543: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 546: bipush 1
      // 547: swap
      // 548: aastore
      // 549: dup_x1
      // 54a: swap
      // 54b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 54e: bipush 0
      // 54f: swap
      // 550: aastore
      // 551: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1428 ]
      // 554: lload 3
      // 555: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1429 ]
      // 55d: lload 3
      // 55e: lcmp
      // 55f: ifle 589
      // 562: aload 25
      // 564: ifnull 589
      // 567: goto 56e
      // 56a: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56d: athrow
      // 56e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1430 ]
      // 571: lload 3
      // 572: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 577: ifne 587
      // 57a: goto 581
      // 57d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 580: athrow
      // 581: bipush 0
      // 582: ireturn
      // 583: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 586: athrow
      // 587: aload 5
      // 589: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1431 ]
      // 58c: lload 3
      // 58d: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1432 ]
      // 595: lload 3
      // 596: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59b: checkcast java/lang/Integer
      // 59e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1433 ]
      // 5a1: lload 3
      // 5a2: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a7: aload 25
      // 5a9: ifnull 636
      // 5ac: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 214 ]
      // 5af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1434 ]
      // 5b2: lload 3
      // 5b3: lxor
      // 5b4: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b9: if_icmplt 62e
      // 5bc: goto 5c3
      // 5bf: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5c2: athrow
      // 5c3: aload 7
      // 5c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1435 ]
      // 5c8: lload 3
      // 5c9: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ce: iload 1
      // 5cf: lload 10
      // 5d1: iload 6
      // 5d3: iload 2
      // 5d4: bipush 3
      // 5d5: bipush 7
      // 5d7: anewarray 4
      // 5da: dup_x1
      // 5db: swap
      // 5dc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5df: bipush 6
      // 5e1: swap
      // 5e2: aastore
      // 5e3: dup_x1
      // 5e4: swap
      // 5e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e8: bipush 5
      // 5e9: swap
      // 5ea: aastore
      // 5eb: dup_x1
      // 5ec: swap
      // 5ed: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5f0: bipush 4
      // 5f1: swap
      // 5f2: aastore
      // 5f3: dup_x2
      // 5f4: dup_x2
      // 5f5: pop
      // 5f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f9: bipush 3
      // 5fa: swap
      // 5fb: aastore
      // 5fc: dup_x1
      // 5fd: swap
      // 5fe: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 601: bipush 2
      // 602: swap
      // 603: aastore
      // 604: dup_x1
      // 605: swap
      // 606: bipush 1
      // 607: swap
      // 608: aastore
      // 609: dup_x1
      // 60a: swap
      // 60b: bipush 0
      // 60c: swap
      // 60d: aastore
      // 60e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1436 ]
      // 611: lload 3
      // 612: invokedynamic ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 617: aload 25
      // 619: ifnull 636
      // 61c: goto 623
      // 61f: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 622: athrow
      // 623: bipush 3
      // 624: if_icmpge 639
      // 627: goto 62e
      // 62a: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 62d: athrow
      // 62e: bipush 1
      // 62f: goto 636
      // 632: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 635: athrow
      // 636: goto 63a
      // 639: bipush 0
      // 63a: ireturn
      // 63b: aload 26
      // 63d: aload 25
      // 63f: lload 3
      // 640: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1437 ]
      // 643: lcmp
      // 644: ifge 6a5
      // 647: ifnull 6a3
      // 64a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1438 ]
      // 64d: lload 3
      // 64e: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 653: if_acmpne 6a1
      // 656: goto 65d
      // 659: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65c: athrow
      // 65d: aload 5
      // 65f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1439 ]
      // 662: lload 3
      // 663: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 668: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1440 ]
      // 66b: lload 3
      // 66c: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 671: checkcast java/lang/Integer
      // 674: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1441 ]
      // 677: lload 3
      // 678: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67d: aload 25
      // 67f: ifnull 69c
      // 682: goto 689
      // 685: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 688: athrow
      // 689: bipush 2
      // 68a: if_icmpge 69f
      // 68d: goto 694
      // 690: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 693: athrow
      // 694: bipush 1
      // 695: goto 69c
      // 698: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69b: athrow
      // 69c: goto 6a0
      // 69f: bipush 0
      // 6a0: ireturn
      // 6a1: aload 26
      // 6a3: aload 25
      // 6a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1442 ]
      // 6a8: lload 3
      // 6a9: lcmp
      // 6aa: ifle 70b
      // 6ad: ifnull 709
      // 6b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1443 ]
      // 6b3: lload 3
      // 6b4: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b9: if_acmpne 707
      // 6bc: goto 6c3
      // 6bf: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6c2: athrow
      // 6c3: aload 5
      // 6c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1444 ]
      // 6c8: lload 3
      // 6c9: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1445 ]
      // 6d1: lload 3
      // 6d2: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d7: checkcast java/lang/Integer
      // 6da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1446 ]
      // 6dd: lload 3
      // 6de: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e3: aload 25
      // 6e5: ifnull 702
      // 6e8: goto 6ef
      // 6eb: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6ee: athrow
      // 6ef: bipush 3
      // 6f0: if_icmpge 705
      // 6f3: goto 6fa
      // 6f6: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6f9: athrow
      // 6fa: bipush 1
      // 6fb: goto 702
      // 6fe: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 701: athrow
      // 702: goto 706
      // 705: bipush 0
      // 706: ireturn
      // 707: aload 26
      // 709: aload 25
      // 70b: lload 3
      // 70c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1447 ]
      // 70f: lcmp
      // 710: ifgt 7d4
      // 713: ifnull 7d2
      // 716: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1448 ]
      // 719: lload 3
      // 71a: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71f: if_acmpne 7d0
      // 722: goto 729
      // 725: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 728: athrow
      // 729: aload 5
      // 72b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1449 ]
      // 72e: lload 3
      // 72f: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 734: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1450 ]
      // 737: lload 3
      // 738: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73d: checkcast java/lang/Integer
      // 740: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1451 ]
      // 743: lload 3
      // 744: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 749: lload 3
      // 74a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1452 ]
      // 74d: lcmp
      // 74e: ifgt 7a7
      // 751: aload 25
      // 753: ifnull 7a7
      // 756: goto 75d
      // 759: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 75c: athrow
      // 75d: bipush 3
      // 75e: if_icmpge 7ce
      // 761: goto 768
      // 764: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 767: athrow
      // 768: aload 7
      // 76a: iload 1
      // 76b: iload 6
      // 76d: bipush 1
      // 76e: iadd
      // 76f: lload 8
      // 771: iload 2
      // 772: bipush 4
      // 773: anewarray 4
      // 776: dup_x1
      // 777: swap
      // 778: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 77b: bipush 3
      // 77c: swap
      // 77d: aastore
      // 77e: dup_x2
      // 77f: dup_x2
      // 780: pop
      // 781: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 784: bipush 2
      // 785: swap
      // 786: aastore
      // 787: dup_x1
      // 788: swap
      // 789: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 78c: bipush 1
      // 78d: swap
      // 78e: aastore
      // 78f: dup_x1
      // 790: swap
      // 791: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 794: bipush 0
      // 795: swap
      // 796: aastore
      // 797: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1453 ]
      // 79a: lload 3
      // 79b: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a0: goto 7a7
      // 7a3: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7a6: athrow
      // 7a7: aload 25
      // 7a9: ifnull 7cb
      // 7ac: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 215 ]
      // 7af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1454 ]
      // 7b2: lload 3
      // 7b3: lxor
      // 7b4: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b9: if_icmplt 7ce
      // 7bc: goto 7c3
      // 7bf: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c2: athrow
      // 7c3: bipush 1
      // 7c4: goto 7cb
      // 7c7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7ca: athrow
      // 7cb: goto 7cf
      // 7ce: bipush 0
      // 7cf: ireturn
      // 7d0: aload 26
      // 7d2: aload 25
      // 7d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1455 ]
      // 7d7: lload 3
      // 7d8: lcmp
      // 7d9: iflt 7fd
      // 7dc: ifnull 7fb
      // 7df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1456 ]
      // 7e2: lload 3
      // 7e3: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: if_acmpeq 81b
      // 7eb: goto 7f2
      // 7ee: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f1: athrow
      // 7f2: aload 26
      // 7f4: goto 7fb
      // 7f7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7fa: athrow
      // 7fb: aload 25
      // 7fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1457 ]
      // 800: lload 3
      // 801: lcmp
      // 802: iflt 8d0
      // 805: ifnull 8ce
      // 808: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1458 ]
      // 80b: lload 3
      // 80c: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 811: if_acmpne 8cc
      // 814: goto 81b
      // 817: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 81a: athrow
      // 81b: aload 5
      // 81d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1459 ]
      // 820: lload 3
      // 821: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 826: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1460 ]
      // 829: lload 3
      // 82a: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82f: checkcast java/lang/Integer
      // 832: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1461 ]
      // 835: lload 3
      // 836: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1462 ]
      // 83e: lload 3
      // 83f: lcmp
      // 840: iflt 8a3
      // 843: aload 25
      // 845: ifnull 8a3
      // 848: goto 84f
      // 84b: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 84e: athrow
      // 84f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 216 ]
      // 852: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1463 ]
      // 855: lload 3
      // 856: lxor
      // 857: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85c: if_icmpge 8ca
      // 85f: goto 866
      // 862: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 865: athrow
      // 866: aload 7
      // 868: iload 1
      // 869: iload 6
      // 86b: lload 8
      // 86d: iload 2
      // 86e: bipush 4
      // 86f: anewarray 4
      // 872: dup_x1
      // 873: swap
      // 874: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 877: bipush 3
      // 878: swap
      // 879: aastore
      // 87a: dup_x2
      // 87b: dup_x2
      // 87c: pop
      // 87d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 880: bipush 2
      // 881: swap
      // 882: aastore
      // 883: dup_x1
      // 884: swap
      // 885: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 888: bipush 1
      // 889: swap
      // 88a: aastore
      // 88b: dup_x1
      // 88c: swap
      // 88d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 890: bipush 0
      // 891: swap
      // 892: aastore
      // 893: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1464 ]
      // 896: lload 3
      // 897: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89c: goto 8a3
      // 89f: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8a2: athrow
      // 8a3: aload 25
      // 8a5: ifnull 8c7
      // 8a8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 217 ]
      // 8ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1465 ]
      // 8ae: lload 3
      // 8af: lxor
      // 8b0: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b5: if_icmplt 8ca
      // 8b8: goto 8bf
      // 8bb: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8be: athrow
      // 8bf: bipush 1
      // 8c0: goto 8c7
      // 8c3: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c6: athrow
      // 8c7: goto 8cb
      // 8ca: bipush 0
      // 8cb: ireturn
      // 8cc: aload 26
      // 8ce: aload 25
      // 8d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1466 ]
      // 8d3: lload 3
      // 8d4: lcmp
      // 8d5: ifle 97d
      // 8d8: ifnull 97b
      // 8db: instanceof net/minecraft/class_2302
      // 8de: ifeq 979
      // 8e1: goto 8e8
      // 8e4: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e7: athrow
      // 8e8: aload 26
      // 8ea: checkcast net/minecraft/class_2302
      // 8ed: astore 27
      // 8ef: aload 27
      // 8f1: aload 5
      // 8f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1467 ]
      // 8f6: lload 3
      // 8f7: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fc: lload 3
      // 8fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1468 ]
      // 900: lcmp
      // 901: ifgt 950
      // 904: aload 25
      // 906: ifnull 950
      // 909: ifne 977
      // 90c: goto 913
      // 90f: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 912: athrow
      // 913: aload 7
      // 915: iload 1
      // 916: iload 6
      // 918: lload 8
      // 91a: iload 2
      // 91b: bipush 4
      // 91c: anewarray 4
      // 91f: dup_x1
      // 920: swap
      // 921: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 924: bipush 3
      // 925: swap
      // 926: aastore
      // 927: dup_x2
      // 928: dup_x2
      // 929: pop
      // 92a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 92d: bipush 2
      // 92e: swap
      // 92f: aastore
      // 930: dup_x1
      // 931: swap
      // 932: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 935: bipush 1
      // 936: swap
      // 937: aastore
      // 938: dup_x1
      // 939: swap
      // 93a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 93d: bipush 0
      // 93e: swap
      // 93f: aastore
      // 940: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1469 ]
      // 943: lload 3
      // 944: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 949: goto 950
      // 94c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 94f: athrow
      // 950: aload 25
      // 952: ifnull 974
      // 955: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 218 ]
      // 958: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1470 ]
      // 95b: lload 3
      // 95c: lxor
      // 95d: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 962: if_icmplt 977
      // 965: goto 96c
      // 968: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 96b: athrow
      // 96c: bipush 1
      // 96d: goto 974
      // 970: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 973: athrow
      // 974: goto 978
      // 977: bipush 0
      // 978: ireturn
      // 979: aload 26
      // 97b: aload 25
      // 97d: ifnull 9dd
      // 980: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1471 ]
      // 983: lload 3
      // 984: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 989: if_acmpne 9db
      // 98c: goto 993
      // 98f: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 992: athrow
      // 993: aload 7
      // 995: lload 18
      // 997: iload 1
      // 998: iload 6
      // 99a: iload 2
      // 99b: aload 5
      // 99d: bipush 6
      // 99f: anewarray 4
      // 9a2: dup_x1
      // 9a3: swap
      // 9a4: bipush 5
      // 9a5: swap
      // 9a6: aastore
      // 9a7: dup_x1
      // 9a8: swap
      // 9a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9ac: bipush 4
      // 9ad: swap
      // 9ae: aastore
      // 9af: dup_x1
      // 9b0: swap
      // 9b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9b4: bipush 3
      // 9b5: swap
      // 9b6: aastore
      // 9b7: dup_x1
      // 9b8: swap
      // 9b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9bc: bipush 2
      // 9bd: swap
      // 9be: aastore
      // 9bf: dup_x2
      // 9c0: dup_x2
      // 9c1: pop
      // 9c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9c5: bipush 1
      // 9c6: swap
      // 9c7: aastore
      // 9c8: dup_x1
      // 9c9: swap
      // 9ca: bipush 0
      // 9cb: swap
      // 9cc: aastore
      // 9cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1472 ]
      // 9d0: lload 3
      // 9d1: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d6: ireturn
      // 9d7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9da: athrow
      // 9db: aload 26
      // 9dd: instanceof net/minecraft/class_2397
      // 9e0: aload 25
      // 9e2: ifnull a5e
      // 9e5: ifeq a13
      // 9e8: goto 9ef
      // 9eb: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9ee: athrow
      // 9ef: aload 5
      // 9f1: lload 16
      // 9f3: bipush 2
      // 9f4: anewarray 4
      // 9f7: dup_x2
      // 9f8: dup_x2
      // 9f9: pop
      // 9fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9fd: bipush 1
      // 9fe: swap
      // 9ff: aastore
      // a00: dup_x1
      // a01: swap
      // a02: bipush 0
      // a03: swap
      // a04: aastore
      // a05: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1473 ]
      // a08: lload 3
      // a09: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0e: ireturn
      // a0f: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a12: athrow
      // a13: aload 7
      // a15: iload 1
      // a16: lload 14
      // a18: iload 6
      // a1a: iload 2
      // a1b: aload 5
      // a1d: aload 26
      // a1f: bipush 7
      // a21: anewarray 4
      // a24: dup_x1
      // a25: swap
      // a26: bipush 6
      // a28: swap
      // a29: aastore
      // a2a: dup_x1
      // a2b: swap
      // a2c: bipush 5
      // a2d: swap
      // a2e: aastore
      // a2f: dup_x1
      // a30: swap
      // a31: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a34: bipush 4
      // a35: swap
      // a36: aastore
      // a37: dup_x1
      // a38: swap
      // a39: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a3c: bipush 3
      // a3d: swap
      // a3e: aastore
      // a3f: dup_x2
      // a40: dup_x2
      // a41: pop
      // a42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a45: bipush 2
      // a46: swap
      // a47: aastore
      // a48: dup_x1
      // a49: swap
      // a4a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a4d: bipush 1
      // a4e: swap
      // a4f: aastore
      // a50: dup_x1
      // a51: swap
      // a52: bipush 0
      // a53: swap
      // a54: aastore
      // a55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1474 ]
      // a58: lload 3
      // a59: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5e: ireturn
   }

   private static boolean _/* $VF was: 9*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 5
      // 017: dup
      // 018: bipush 5
      // 019: aaload
      // 01a: checkcast net/minecraft/class_2680
      // 01d: astore 7
      // 01f: dup
      // 020: bipush 0
      // 021: aaload
      // 022: checkcast dev/krypton/6Z
      // 025: astore 1
      // 026: dup
      // 027: bipush 1
      // 028: aaload
      // 029: checkcast java/lang/Long
      // 02c: invokevirtual java/lang/Long.longValue ()J
      // 02f: lstore 2
      // 030: dup
      // 031: bipush 4
      // 032: aaload
      // 033: checkcast java/lang/Integer
      // 036: invokevirtual java/lang/Integer.intValue ()I
      // 039: istore 6
      // 03b: pop
      // 03c: getstatic dev/krypton/0t.a J
      // 03f: lload 2
      // 040: lxor
      // 041: lstore 2
      // 042: lload 2
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1475 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1476 ]
      // 04b: land
      // 04c: lstore 8
      // 04e: pop2
      // 04f: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 052: astore 10
      // 054: aload 1
      // 055: iload 4
      // 057: iload 5
      // 059: bipush 1
      // 05a: isub
      // 05b: lload 8
      // 05d: iload 6
      // 05f: bipush 4
      // 060: anewarray 4
      // 063: dup_x1
      // 064: swap
      // 065: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 068: bipush 3
      // 069: swap
      // 06a: aastore
      // 06b: dup_x2
      // 06c: dup_x2
      // 06d: pop
      // 06e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 071: bipush 2
      // 072: swap
      // 073: aastore
      // 074: dup_x1
      // 075: swap
      // 076: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 079: bipush 1
      // 07a: swap
      // 07b: aastore
      // 07c: dup_x1
      // 07d: swap
      // 07e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 081: bipush 0
      // 082: swap
      // 083: aastore
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1477 ]
      // 087: lload 2
      // 088: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: aload 10
      // 08f: ifnull 0ad
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1478 ]
      // 095: lload 2
      // 096: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ifne 0ab
      // 09e: goto 0a5
      // 0a1: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a4: athrow
      // 0a5: bipush 0
      // 0a6: ireturn
      // 0a7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa: athrow
      // 0ab: aload 7
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1479 ]
      // 0b0: lload 2
      // 0b1: invokedynamic Ê (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1480 ]
      // 0b9: lload 2
      // 0ba: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: checkcast java/lang/Boolean
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1481 ]
      // 0c5: lload 2
      // 0c6: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 10
      // 0cd: ifnull 17d
      // 0d0: ifne 17c
      // 0d3: goto 0da
      // 0d6: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d9: athrow
      // 0da: aload 7
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1482 ]
      // 0df: lload 2
      // 0e0: invokedynamic Ê (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1483 ]
      // 0e8: lload 2
      // 0e9: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: checkcast java/lang/Boolean
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1484 ]
      // 0f4: lload 2
      // 0f5: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 10
      // 0fc: ifnull 17d
      // 0ff: goto 106
      // 102: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 105: athrow
      // 106: ifne 17c
      // 109: goto 110
      // 10c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10f: athrow
      // 110: aload 7
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1485 ]
      // 115: lload 2
      // 116: invokedynamic Ê (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1486 ]
      // 11e: lload 2
      // 11f: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: checkcast java/lang/Boolean
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1487 ]
      // 12a: lload 2
      // 12b: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 10
      // 132: ifnull 17d
      // 135: goto 13c
      // 138: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13b: athrow
      // 13c: ifne 17c
      // 13f: goto 146
      // 142: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 145: athrow
      // 146: aload 7
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1488 ]
      // 14b: lload 2
      // 14c: invokedynamic Ê (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1489 ]
      // 154: lload 2
      // 155: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: checkcast java/lang/Boolean
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1490 ]
      // 160: lload 2
      // 161: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 10
      // 168: ifnull 17d
      // 16b: goto 172
      // 16e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 171: athrow
      // 172: ifeq 180
      // 175: goto 17c
      // 178: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17b: athrow
      // 17c: bipush 1
      // 17d: goto 181
      // 180: bipush 0
      // 181: ireturn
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
      // 04: checkcast net/minecraft/class_2680
      // 07: astore 1
      // 08: dup
      // 09: bipush 1
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 2
      // 12: pop
      // 13: getstatic dev/krypton/0t.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 1c: astore 4
      // 1e: aload 1
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1491 ]
      // 22: lload 2
      // 23: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1492 ]
      // 2b: lload 2
      // 2c: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: aload 4
      // 33: ifnull 79
      // 36: ifeq 71
      // 39: goto 40
      // 3c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: aload 1
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1493 ]
      // 44: lload 2
      // 45: lcmp
      // 46: iflt 7b
      // 49: aload 4
      // 4b: ifnull 7b
      // 4e: goto 55
      // 51: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 54: athrow
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1494 ]
      // 58: lload 2
      // 59: invokedynamic Ê (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1495 ]
      // 61: lload 2
      // 62: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ifne 7a
      // 6a: goto 71
      // 6d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70: athrow
      // 71: bipush 0
      // 72: goto 79
      // 75: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78: athrow
      // 79: ireturn
      // 7a: aload 1
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1496 ]
      // 7e: lload 2
      // 7f: invokedynamic Ê (JJ)Lnet/minecraft/class_2758; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1497 ]
      // 87: lload 2
      // 88: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1498 ]
      // 90: lload 2
      // 91: lcmp
      // 92: ifle d7
      // 95: checkcast java/lang/Integer
      // 98: aload 4
      // 9a: ifnull d7
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1499 ]
      // a0: lload 2
      // a1: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 219 ]
      // a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1500 ]
      // ac: lload 2
      // ad: lxor
      // ae: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: if_icmpne f6
      // b6: goto bd
      // b9: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bc: athrow
      // bd: aload 1
      // be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1501 ]
      // c1: lload 2
      // c2: invokedynamic Ê (JJ)Lnet/minecraft/class_2746; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1502 ]
      // ca: lload 2
      // cb: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: goto d7
      // d3: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d6: athrow
      // d7: checkcast java/lang/Boolean
      // da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1503 ]
      // dd: lload 2
      // de: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: aload 4
      // e5: ifnull f3
      // e8: ifne f6
      // eb: goto f2
      // ee: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // f1: athrow
      // f2: bipush 1
      // f3: goto f7
      // f6: bipush 0
      // f7: ireturn
   }

   private static boolean _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 6
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_2248
      // 012: astore 1
      // 013: dup
      // 014: bipush 5
      // 015: aaload
      // 016: checkcast net/minecraft/class_2680
      // 019: astore 5
      // 01b: dup
      // 01c: bipush 4
      // 01d: aaload
      // 01e: checkcast java/lang/Integer
      // 021: invokevirtual java/lang/Integer.intValue ()I
      // 024: istore 6
      // 026: dup
      // 027: bipush 3
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 7
      // 031: dup
      // 032: bipush 0
      // 033: aaload
      // 034: checkcast dev/krypton/6Z
      // 037: astore 8
      // 039: dup
      // 03a: bipush 1
      // 03b: aaload
      // 03c: checkcast java/lang/Integer
      // 03f: invokevirtual java/lang/Integer.intValue ()I
      // 042: istore 2
      // 043: pop
      // 044: getstatic dev/krypton/0t.a J
      // 047: lload 3
      // 048: lxor
      // 049: lstore 3
      // 04a: lload 3
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1504 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1505 ]
      // 053: land
      // 054: lstore 9
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1506 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1507 ]
      // 05e: land
      // 05f: lstore 11
      // 061: pop2
      // 062: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 065: astore 13
      // 067: aload 1
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1508 ]
      // 06b: lload 3
      // 06c: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: if_acmpne 195
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1509 ]
      // 077: lload 3
      // 078: invokedynamic ì (JJ)[Lnet/minecraft/class_2350; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: astore 14
      // 07f: aload 14
      // 081: arraylength
      // 082: istore 15
      // 084: bipush 0
      // 085: istore 16
      // 087: iload 16
      // 089: iload 15
      // 08b: if_icmpge 193
      // 08e: aload 14
      // 090: iload 16
      // 092: aaload
      // 093: astore 17
      // 095: aload 8
      // 097: iload 2
      // 098: aload 17
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1510 ]
      // 09d: lload 3
      // 09e: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: iadd
      // 0a4: iload 7
      // 0a6: aload 17
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1511 ]
      // 0ab: lload 3
      // 0ac: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: iadd
      // 0b2: iload 6
      // 0b4: aload 17
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1512 ]
      // 0b9: lload 3
      // 0ba: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: iadd
      // 0c0: lload 9
      // 0c2: dup2_x1
      // 0c3: pop2
      // 0c4: bipush 4
      // 0c5: anewarray 4
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0cd: bipush 3
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x2
      // 0d1: dup_x2
      // 0d2: pop
      // 0d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d6: bipush 2
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x1
      // 0da: swap
      // 0db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0de: bipush 1
      // 0df: swap
      // 0e0: aastore
      // 0e1: dup_x1
      // 0e2: swap
      // 0e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1513 ]
      // 0ec: lload 3
      // 0ed: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: astore 18
      // 0f4: aload 18
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1514 ]
      // 0f9: lload 3
      // 0fa: lcmp
      // 0fb: ifle 12a
      // 0fe: aload 13
      // 100: ifnull 12a
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1515 ]
      // 106: lload 3
      // 107: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: aload 13
      // 10e: ifnull 194
      // 111: goto 118
      // 114: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 117: athrow
      // 118: ifeq 128
      // 11b: goto 122
      // 11e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 121: athrow
      // 122: bipush 1
      // 123: ireturn
      // 124: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 127: athrow
      // 128: aload 18
      // 12a: aload 13
      // 12c: ifnull 154
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1516 ]
      // 132: lload 3
      // 133: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1517 ]
      // 13b: lload 3
      // 13c: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ifeq 18b
      // 144: goto 14b
      // 147: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14a: athrow
      // 14b: aload 18
      // 14d: goto 154
      // 150: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 153: athrow
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1518 ]
      // 157: lload 3
      // 158: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_3610; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1519 ]
      // 160: lload 3
      // 161: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 13
      // 168: ifnull 18a
      // 16b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 220 ]
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1520 ]
      // 171: lload 3
      // 172: lxor
      // 173: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: if_icmpne 18b
      // 17b: goto 182
      // 17e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 181: athrow
      // 182: bipush 1
      // 183: goto 18a
      // 186: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 189: athrow
      // 18a: ireturn
      // 18b: iinc 16 1
      // 18e: aload 13
      // 190: ifnonnull 087
      // 193: bipush 0
      // 194: ireturn
      // 195: aload 5
      // 197: lload 3
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1521 ]
      // 19b: lcmp
      // 19c: ifge 1d5
      // 19f: aload 13
      // 1a1: ifnull 1d5
      // 1a4: lload 11
      // 1a6: dup2_x1
      // 1a7: pop2
      // 1a8: bipush 2
      // 1a9: anewarray 4
      // 1ac: dup_x1
      // 1ad: swap
      // 1ae: bipush 1
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x2
      // 1b2: dup_x2
      // 1b3: pop
      // 1b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b7: bipush 0
      // 1b8: swap
      // 1b9: aastore
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1522 ]
      // 1bd: lload 3
      // 1be: invokedynamic ì (Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: ifne 1d3
      // 1c6: goto 1cd
      // 1c9: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cc: athrow
      // 1cd: bipush 0
      // 1ce: ireturn
      // 1cf: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d2: athrow
      // 1d3: aload 5
      // 1d5: aload 13
      // 1d7: ifnull 1fe
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1523 ]
      // 1dd: lload 3
      // 1de: invokedynamic Ê (JJ)Lnet/minecraft/class_2754; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1524 ]
      // 1e6: lload 3
      // 1e7: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ifne 1fc
      // 1ef: goto 1f6
      // 1f2: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f5: athrow
      // 1f6: bipush 0
      // 1f7: ireturn
      // 1f8: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fb: athrow
      // 1fc: aload 5
      // 1fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1525 ]
      // 201: lload 3
      // 202: invokedynamic Ê (JJ)Lnet/minecraft/class_2754; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1526 ]
      // 20a: lload 3
      // 20b: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: checkcast net/minecraft/class_2350
      // 213: astore 14
      // 215: aload 8
      // 217: iload 2
      // 218: aload 14
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1527 ]
      // 21d: lload 3
      // 21e: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: isub
      // 224: iload 7
      // 226: aload 14
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1528 ]
      // 22b: lload 3
      // 22c: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: isub
      // 232: iload 6
      // 234: aload 14
      // 236: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1529 ]
      // 239: lload 3
      // 23a: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: isub
      // 240: lload 9
      // 242: dup2_x1
      // 243: pop2
      // 244: bipush 4
      // 245: anewarray 4
      // 248: dup_x1
      // 249: swap
      // 24a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24d: bipush 3
      // 24e: swap
      // 24f: aastore
      // 250: dup_x2
      // 251: dup_x2
      // 252: pop
      // 253: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 256: bipush 2
      // 257: swap
      // 258: aastore
      // 259: dup_x1
      // 25a: swap
      // 25b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25e: bipush 1
      // 25f: swap
      // 260: aastore
      // 261: dup_x1
      // 262: swap
      // 263: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 266: bipush 0
      // 267: swap
      // 268: aastore
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1530 ]
      // 26c: lload 3
      // 26d: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1531 ]
      // 275: lload 3
      // 276: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1532 ]
      // 27e: lload 3
      // 27f: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ireturn
   }

   public static boolean _/* $VF was: 4*/(Object[] param0) {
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
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_2680
      // 11: astore 1
      // 12: pop
      // 13: getstatic dev/krypton/0t.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 1c: astore 4
      // 1e: aload 1
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1533 ]
      // 22: lload 2
      // 23: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1534 ]
      // 2b: lload 2
      // 2c: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: aload 4
      // 33: ifnull 93
      // 36: ifne 92
      // 39: goto 40
      // 3c: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: aload 1
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1535 ]
      // 44: lload 2
      // 45: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1536 ]
      // 4d: lload 2
      // 4e: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 4
      // 55: ifnull 93
      // 58: goto 5f
      // 5b: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e: athrow
      // 5f: ifne 92
      // 62: goto 69
      // 65: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 1
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1537 ]
      // 6d: lload 2
      // 6e: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1538 ]
      // 76: lload 2
      // 77: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 4
      // 7e: ifnull 93
      // 81: goto 88
      // 84: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87: athrow
      // 88: ifeq 96
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: bipush 1
      // 93: goto 97
      // 96: bipush 0
      // 97: ireturn
   }

   public static boolean _/* $VF was: 8*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 7
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 3
      // 021: dup
      // 022: bipush 5
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 1
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast dev/krypton/6Z
      // 031: astore 2
      // 032: dup
      // 033: bipush 2
      // 034: aaload
      // 035: checkcast java/lang/Long
      // 038: invokevirtual java/lang/Long.longValue ()J
      // 03b: lstore 5
      // 03d: pop
      // 03e: getstatic dev/krypton/0t.a J
      // 041: lload 5
      // 043: lxor
      // 044: lstore 5
      // 046: lload 5
      // 048: dup2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1539 ]
      // 04c: lxor
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1540 ]
      // 050: land
      // 051: lstore 8
      // 053: pop2
      // 054: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 057: astore 10
      // 059: aload 2
      // 05a: iload 3
      // 05b: iload 4
      // 05d: bipush 1
      // 05e: iadd
      // 05f: lload 8
      // 061: iload 7
      // 063: bipush 4
      // 064: anewarray 4
      // 067: dup_x1
      // 068: swap
      // 069: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06c: bipush 3
      // 06d: swap
      // 06e: aastore
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 2
      // 076: swap
      // 077: aastore
      // 078: dup_x1
      // 079: swap
      // 07a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 07d: bipush 1
      // 07e: swap
      // 07f: aastore
      // 080: dup_x1
      // 081: swap
      // 082: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 085: bipush 0
      // 086: swap
      // 087: aastore
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1541 ]
      // 08b: lload 5
      // 08d: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1542 ]
      // 095: lload 5
      // 097: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1543 ]
      // 09f: lload 5
      // 0a1: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 10
      // 0a8: ifnull 0bc
      // 0ab: ifne 0bb
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b4: athrow
      // 0b5: bipush 0
      // 0b6: ireturn
      // 0b7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ba: athrow
      // 0bb: bipush 1
      // 0bc: istore 11
      // 0be: iload 11
      // 0c0: iload 1
      // 0c1: if_icmpge 157
      // 0c4: aload 2
      // 0c5: iload 3
      // 0c6: iload 4
      // 0c8: iload 11
      // 0ca: isub
      // 0cb: lload 8
      // 0cd: iload 7
      // 0cf: bipush 4
      // 0d0: anewarray 4
      // 0d3: dup_x1
      // 0d4: swap
      // 0d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d8: bipush 3
      // 0d9: swap
      // 0da: aastore
      // 0db: dup_x2
      // 0dc: dup_x2
      // 0dd: pop
      // 0de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e1: bipush 2
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x1
      // 0e5: swap
      // 0e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e9: bipush 1
      // 0ea: swap
      // 0eb: aastore
      // 0ec: dup_x1
      // 0ed: swap
      // 0ee: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f1: bipush 0
      // 0f2: swap
      // 0f3: aastore
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1544 ]
      // 0f7: lload 5
      // 0f9: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1545 ]
      // 101: lload 5
      // 103: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1546 ]
      // 10b: lload 5
      // 10d: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 10
      // 114: lload 5
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1547 ]
      // 119: lcmp
      // 11a: ifge 122
      // 11d: ifnull 159
      // 120: aload 10
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1548 ]
      // 125: lload 5
      // 127: lcmp
      // 128: iflt 15b
      // 12b: ifnull 159
      // 12e: goto 135
      // 131: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 134: athrow
      // 135: ifeq 157
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13e: athrow
      // 13f: iinc 11 1
      // 142: aload 10
      // 144: ifnonnull 0be
      // 147: lload 5
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1549 ]
      // 14c: lcmp
      // 14d: ifge 174
      // 150: goto 157
      // 153: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 156: athrow
      // 157: iload 11
      // 159: aload 10
      // 15b: ifnull 171
      // 15e: iload 1
      // 15f: if_icmpge 174
      // 162: goto 169
      // 165: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: bipush 1
      // 16a: goto 171
      // 16d: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 170: athrow
      // 171: goto 175
      // 174: bipush 0
      // 175: ireturn
   }

   private static int _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 6
      // 17: dup
      // 18: bipush 5
      // 19: aaload
      // 1a: checkcast java/lang/Integer
      // 1d: invokevirtual java/lang/Integer.intValue ()I
      // 20: istore 8
      // 22: dup
      // 23: bipush 0
      // 24: aaload
      // 25: checkcast dev/krypton/6Z
      // 28: astore 4
      // 2a: dup
      // 2b: bipush 4
      // 2c: aaload
      // 2d: checkcast java/lang/Integer
      // 30: invokevirtual java/lang/Integer.intValue ()I
      // 33: istore 1
      // 34: dup
      // 35: bipush 6
      // 37: aaload
      // 38: checkcast java/lang/Integer
      // 3b: invokevirtual java/lang/Integer.intValue ()I
      // 3e: istore 3
      // 3f: pop
      // 40: getstatic dev/krypton/0t.a J
      // 43: lload 6
      // 45: lxor
      // 46: lstore 6
      // 48: lload 6
      // 4a: dup2
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1550 ]
      // 4e: lxor
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1551 ]
      // 52: land
      // 53: lstore 9
      // 55: pop2
      // 56: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 59: astore 11
      // 5b: bipush 1
      // 5c: istore 12
      // 5e: iload 12
      // 60: iload 3
      // 61: if_icmpge eb
      // 64: aload 4
      // 66: iload 5
      // 68: iload 1
      // 69: iload 12
      // 6b: isub
      // 6c: lload 9
      // 6e: iload 8
      // 70: bipush 4
      // 71: anewarray 4
      // 74: dup_x1
      // 75: swap
      // 76: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 79: bipush 3
      // 7a: swap
      // 7b: aastore
      // 7c: dup_x2
      // 7d: dup_x2
      // 7e: pop
      // 7f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 82: bipush 2
      // 83: swap
      // 84: aastore
      // 85: dup_x1
      // 86: swap
      // 87: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8a: bipush 1
      // 8b: swap
      // 8c: aastore
      // 8d: dup_x1
      // 8e: swap
      // 8f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 92: bipush 0
      // 93: swap
      // 94: aastore
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1552 ]
      // 98: lload 6
      // 9a: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: aload 0
      // a0: bipush 1
      // a1: aaload
      // a2: checkcast net/minecraft/class_2248
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1553 ]
      // a8: lload 6
      // aa: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: aload 11
      // b1: lload 6
      // b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1554 ]
      // b6: lcmp
      // b7: ifgt bf
      // ba: ifnull ed
      // bd: aload 11
      // bf: ifnull ed
      // c2: goto c9
      // c5: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c8: athrow
      // c9: ifeq eb
      // cc: goto d3
      // cf: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d2: athrow
      // d3: iinc 12 1
      // d6: aload 11
      // d8: ifnonnull 5e
      // db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1555 ]
      // de: lload 6
      // e0: lcmp
      // e1: iflt eb
      // e4: goto eb
      // e7: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ea: athrow
      // eb: iload 12
      // ed: ireturn
   }

   private static int _/* $VF was: 2*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 4
      // 03: aaload
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 1
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast dev/krypton/6Z
      // 11: astore 2
      // 12: dup
      // 13: bipush 3
      // 14: aaload
      // 15: checkcast java/lang/Integer
      // 18: invokevirtual java/lang/Integer.intValue ()I
      // 1b: istore 6
      // 1d: dup
      // 1e: bipush 1
      // 1f: aaload
      // 20: checkcast java/lang/Long
      // 23: invokevirtual java/lang/Long.longValue ()J
      // 26: lstore 3
      // 27: dup
      // 28: bipush 2
      // 29: aaload
      // 2a: checkcast java/lang/Integer
      // 2d: invokevirtual java/lang/Integer.intValue ()I
      // 30: istore 5
      // 32: pop
      // 33: getstatic dev/krypton/0t.a J
      // 36: lload 3
      // 37: lxor
      // 38: lstore 3
      // 39: lload 3
      // 3a: dup2
      // 3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1556 ]
      // 3e: lxor
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1557 ]
      // 42: land
      // 43: lstore 7
      // 45: pop2
      // 46: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 49: astore 9
      // 4b: bipush 0
      // 4c: istore 10
      // 4e: iload 10
      // 50: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 221 ]
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1558 ]
      // 56: lload 3
      // 57: lxor
      // 58: invokedynamic z (IJ)I bsm=dev/krypton/0t.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: if_icmpge e7
      // 60: aload 2
      // 61: iload 5
      // 63: iload 6
      // 65: iload 10
      // 67: isub
      // 68: bipush 1
      // 69: isub
      // 6a: lload 7
      // 6c: iload 1
      // 6d: bipush 4
      // 6e: anewarray 4
      // 71: dup_x1
      // 72: swap
      // 73: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 76: bipush 3
      // 77: swap
      // 78: aastore
      // 79: dup_x2
      // 7a: dup_x2
      // 7b: pop
      // 7c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f: bipush 2
      // 80: swap
      // 81: aastore
      // 82: dup_x1
      // 83: swap
      // 84: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 87: bipush 1
      // 88: swap
      // 89: aastore
      // 8a: dup_x1
      // 8b: swap
      // 8c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8f: bipush 0
      // 90: swap
      // 91: aastore
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1559 ]
      // 95: lload 3
      // 96: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1560 ]
      // 9e: lload 3
      // 9f: invokedynamic Ê (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1561 ]
      // a7: lload 3
      // a8: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/0t.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: aload 9
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1562 ]
      // b2: lload 3
      // b3: lcmp
      // b4: ifle bc
      // b7: ifnull e9
      // ba: aload 9
      // bc: ifnull e9
      // bf: goto c6
      // c2: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c5: athrow
      // c6: ifeq e7
      // c9: goto d0
      // cc: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // cf: athrow
      // d0: iinc 10 1
      // d3: aload 9
      // d5: ifnonnull 4e
      // d8: lload 3
      // d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1563 ]
      // dc: lcmp
      // dd: ifge e7
      // e0: goto e7
      // e3: invokestatic dev/krypton/0t.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e6: athrow
      // e7: iload 10
      // e9: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(0t.class, 171);
      long var11 = a ^ 59141597865829L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[14];
      int var3 = 0;
      String var4 = "\u009a\u0003²\u0007\u0087\u007f\u001ejvøßÄ\b2\u0098wÝ°$Hb\n³î\u008eóy\u008dÞé{\u000bY?\u001f)÷\u0017\"ó93fóü9WÎ\u008ew\u0090H¯Zâ¸\u0092¸2;/§¡°\u0010>¼:çêSÊ¾Ã2÷\u0007Ã\u009fë}Ú\u0088Pf\u00845* A\u0081\u0084\u0012\u0097Õ6";
      int var5 = "\u009a\u0003²\u0007\u0087\u007f\u001ejvøßÄ\b2\u0098wÝ°$Hb\n³î\u008eóy\u008dÞé{\u000bY?\u001f)÷\u0017\"ó93fóü9WÎ\u008ew\u0090H¯Zâ¸\u0092¸2;/§¡°\u0010>¼:çêSÊ¾Ã2÷\u0007Ã\u009fë}Ú\u0088Pf\u00845* A\u0081\u0084\u0012\u0097Õ6"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var14 = var6;
         var10001 = var3++;
         long var17 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var8 = var17;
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
            long var21 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[14];
                     2 = a<"z">(8173, var11 ^ 238152447293462027L);
                     6 = a<"z">(1419, var11 ^ 8660099152578415723L);
                     1 = a<"z">(26316, var11 ^ 2109114306287365929L);
                     5 = a<"z">(7437, var11 ^ 2954950210737181922L);
                     4 = a<"z">(26316, var11 ^ 2109114306287365929L);
                     0 = b<"ì">(-7595177111591133198L, var11);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "O¥á\u0090\u0099\u0089\u008aZ#E°\u0011ð`S½";
                  var5 = "O¥á\u0090\u0099\u0089\u008aZ#E°\u0011ð`S½".length();
                  var2 = 0;
            }

            byte var16 = var2;
            var2 += 8;
            var7 = var4.substring(var16, var2).getBytes("ISO-8859-1");
            var14 = var6;
            var10001 = var3++;
            var17 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",1564>()) ^ (int)Constants.ci<"c",222>();
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",1267>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",1268>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",1269>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",223>()) << 24
            | (var10[5] & (int)Constants.ci<"c",224>()) << 16
            | (var10[6] & (int)Constants.ci<"c",225>()) << 8
            | var10[7] & (int)Constants.ci<"c",226>();
         c[var3] = var15;
      }

      return c[var3];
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
            (String)Constants.cs<"c",1270>() + (String)Constants.cs<"c",1271>() + var1 + (String)Constants.cs<"c",1272>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 28;
               case 2 -> 57;
               case 3 -> 18;
               case 4 -> 60;
               case 5 -> 40;
               case 6 -> 14;
               case 7 -> 7;
               case 8 -> 45;
               case 9 -> 53;
               case 10 -> 33;
               case 11 -> 26;
               case 12 -> 42;
               case 13 -> 9;
               case 14 -> 36;
               case 15 -> 20;
               case 16 -> 50;
               case 17 -> 63;
               case 18 -> 2;
               case 19 -> 41;
               case 20 -> 47;
               case 21 -> 3;
               case 22 -> 46;
               case 23 -> 48;
               case 24 -> 31;
               case 25 -> 22;
               case 26 -> 27;
               case 27 -> 44;
               case 28 -> 30;
               case 29 -> 51;
               case 30 -> 35;
               case 31 -> 0;
               case 32 -> 43;
               case 33 -> 25;
               case 34 -> 13;
               case 35 -> 29;
               case 36 -> 12;
               case 37 -> 24;
               case 38 -> 17;
               case 39 -> 32;
               case 40 -> 49;
               case 41 -> 56;
               case 42 -> 19;
               case 43 -> 15;
               case 44 -> 1;
               case 45 -> 59;
               case 46 -> 58;
               case 47 -> 21;
               case 48 -> 16;
               case 49 -> 52;
               case 50 -> 11;
               case 51 -> 4;
               case 52 -> 55;
               case 53 -> 8;
               case 54 -> 38;
               case 55 -> 62;
               case 56 -> 37;
               case 57 -> 39;
               case 58 -> 10;
               case 59 -> 61;
               case 60 -> 5;
               case 61 -> 23;
               case 62 -> 54;
               default -> 34;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",1273>();
      var10000[1] = (String)Constants.cs<"c",1274>();
      var10000[2] = (String)Constants.cs<"c",1275>();
      var10000[3] = (String)Constants.cs<"c",1276>();
      var10000[4] = (String)Constants.cs<"c",1277>();
      var10000[5] = (String)Constants.cs<"c",1278>();
      var10000[6] = (String)Constants.cs<"c",1279>();
      var10000[7] = (String)Constants.cs<"c",1280>();
      var10000[8] = boolean.class;
      f[8] = (String)Constants.cs<"c",1281>();
      var10000[9] = (String)Constants.cs<"c",1282>();
      var10000[10] = int.class;
      f[10] = (String)Constants.cs<"c",1283>();
      var10000[11] = (String)Constants.cs<"c",1284>();
      var10000[12] = (String)Constants.cs<"c",1285>();
      var10000[13] = (String)Constants.cs<"c",1286>();
      var10000[14] = (String)Constants.cs<"c",1287>();
      var10000[15] = (String)Constants.cs<"c",1288>();
      var10000[16] = (String)Constants.cs<"c",1289>();
      var10000[17] = (String)Constants.cs<"c",1290>();
      var10000[18] = (String)Constants.cs<"c",1291>();
      var10000[19] = (String)Constants.cs<"c",1292>();
      var10000[20] = (String)Constants.cs<"c",1293>();
      var10000[21] = (String)Constants.cs<"c",1294>();
      var10000[22] = (String)Constants.cs<"c",1295>();
      var10000[23] = (String)Constants.cs<"c",1296>();
      var10000[24] = (String)Constants.cs<"c",1297>();
      var10000[25] = (String)Constants.cs<"c",1298>();
      var10000[26] = (String)Constants.cs<"c",1299>();
      var10000[27] = (String)Constants.cs<"c",1300>();
      var10000[28] = (String)Constants.cs<"c",1301>();
      var10000[29] = (String)Constants.cs<"c",1302>();
      var10000[30] = (String)Constants.cs<"c",1303>();
      var10000[31] = (String)Constants.cs<"c",1304>();
      var10000[32] = (String)Constants.cs<"c",1305>();
      var10000[33] = (String)Constants.cs<"c",1306>();
      var10000[34] = (String)Constants.cs<"c",1307>();
      var10000[35] = (String)Constants.cs<"c",1308>();
      var10000[36] = (String)Constants.cs<"c",1309>();
      var10000[37] = (String)Constants.cs<"c",1310>();
      var10000[38] = (String)Constants.cs<"c",1311>();
      var10000[39] = (String)Constants.cs<"c",1312>();
      var10000[40] = (String)Constants.cs<"c",1313>();
      var10000[41] = (String)Constants.cs<"c",1314>();
      var10000[42] = (String)Constants.cs<"c",1315>();
      var10000[43] = (String)Constants.cs<"c",1316>();
      var10000[44] = (String)Constants.cs<"c",1317>();
      var10000[45] = (String)Constants.cs<"c",1318>();
      var10000[46] = (String)Constants.cs<"c",1319>();
      var10000[47] = (String)Constants.cs<"c",1320>();
      var10000[48] = (String)Constants.cs<"c",1321>();
      var10000[49] = (String)Constants.cs<"c",1322>();
      var10000[50] = (String)Constants.cs<"c",1323>();
      var10000[51] = (String)Constants.cs<"c",1324>();
      var10000[52] = (String)Constants.cs<"c",1325>();
      var10000[53] = (String)Constants.cs<"c",1326>();
      var10000[54] = (String)Constants.cs<"c",1327>();
      var10000[55] = (String)Constants.cs<"c",1328>();
      var10000[56] = (String)Constants.cs<"c",1329>();
      var10000[57] = (String)Constants.cs<"c",1330>();
      var10000[58] = (String)Constants.cs<"c",1331>();
      var10000[59] = (String)Constants.cs<"c",1332>();
      var10000[60] = (String)Constants.cs<"c",1333>();
      var10000[61] = (String)Constants.cs<"c",1334>();
      var10000[62] = (String)Constants.cs<"c",1335>();
      var10000[63] = (String)Constants.cs<"c",1336>();
      var10000[64] = (String)Constants.cs<"c",1337>();
      var10000[65] = (String)Constants.cs<"c",1338>();
      var10000[66] = (String)Constants.cs<"c",1339>();
      var10000[67] = (String)Constants.cs<"c",1340>();
      var10000[68] = (String)Constants.cs<"c",1341>();
      var10000[69] = (String)Constants.cs<"c",1342>();
      var10000[70] = (String)Constants.cs<"c",1343>();
      var10000[71] = (String)Constants.cs<"c",1344>();
      var10000[72] = (String)Constants.cs<"c",1345>();
      var10000[73] = (String)Constants.cs<"c",1346>();
      var10000[74] = (String)Constants.cs<"c",1347>();
      var10000[75] = (String)Constants.cs<"c",1348>();
      var10000[76] = (String)Constants.cs<"c",1349>();
      var10000[77] = (String)Constants.cs<"c",1350>();
      var10000[78] = (String)Constants.cs<"c",1351>();
      var10000[79] = (String)Constants.cs<"c",1352>();
      var10000[80] = (String)Constants.cs<"c",1353>();
      var10000[81] = (String)Constants.cs<"c",1354>();
      var10000[82] = (String)Constants.cs<"c",1355>();
      var10000[83] = (String)Constants.cs<"c",1356>();
      var10000[84] = (String)Constants.cs<"c",1357>();
      var10000[85] = (String)Constants.cs<"c",1358>();
      var10000[86] = (String)Constants.cs<"c",1359>();
      var10000[87] = (String)Constants.cs<"c",1360>();
      var10000[88] = (String)Constants.cs<"c",1361>();
      var10000[89] = (String)Constants.cs<"c",1362>();
      var10000[90] = (String)Constants.cs<"c",1363>();
      var10000[91] = (String)Constants.cs<"c",1364>();
      var10000[92] = (String)Constants.cs<"c",1365>();
      var10000[93] = (String)Constants.cs<"c",1366>();
      var10000[94] = (String)Constants.cs<"c",1367>();
      var10000[95] = (String)Constants.cs<"c",1368>();
      var10000[96] = (String)Constants.cs<"c",1369>();
      var10000[97] = (String)Constants.cs<"c",1370>();
      var10000[98] = (String)Constants.cs<"c",1371>();
   }

   private static native Class b(long var0, long var2);

   private static native Field a(Class var0, String var1, Class var2);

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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",1372>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",1373>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",1565>(), 0L);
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

   private static native Method b(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",1374>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1566>(), 0L);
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
                     e[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",1375>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",1376>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",1377>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",1567>(), 0L);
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
         if (var8 != 194 && var8 != 'o' && var8 != 202 && var8 != 240) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 236) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",1378>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",1379>()))
            .append((String)Constants.cs<"c",1380>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
            (String)Constants.cs<"c",1381>() + (String)Constants.cs<"c",1382>() + var1 + (String)Constants.cs<"c",1383>() + var2.toString(), var5
         );
      }
   }
}
