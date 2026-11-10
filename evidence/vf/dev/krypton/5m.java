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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 5M {
   private static final int 8m;
   private static final int 0;
   private static final int 4;
   private static final int 8j;
   private static final int 8v;
   private final float 5;
   private static final 2l 8O;
   private static final 2l 86;
   private static final 2l 84;
   private static final 2l 8r;
   private final 2l 8P;
   public List 8a;
   public 7z 1;
   public 5u 8w;
   public int 8I;
   public boolean 6;
   public int 2;
   public double 8;
   private float 83;
   private float 8U;
   private boolean 8L;
   private float 3;
   private int 8N;
   private String 8p;
   private String 8n;
   private long 8H;
   private int 8t;
   private String 7;
   private double 9;
   private boolean 8s;
   private static boolean 85;
   private static final long a = dev.krypton.d.a(6292003544848944351L, 6800823182258277612L, MethodHandles.lookup().lookupClass()).a(107975264484810L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;
   private static final Object[] i = new Object[201];
   private static final String[] j = new String[201];

   public _M/* $VF was: 5M*/(long param1, 7z param3, 5u param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5M.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25266 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25267 ]
      // 00f: land
      // 010: lstore 6
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25268 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25269 ]
      // 01a: land
      // 01b: dup2
      // 01c: bipush 48
      // 01e: lushr
      // 01f: l2i
      // 020: istore 8
      // 022: dup2
      // 023: bipush 16
      // 025: lshl
      // 026: bipush 48
      // 028: lushr
      // 029: l2i
      // 02a: istore 9
      // 02c: dup2
      // 02d: bipush 32
      // 02f: lshl
      // 030: bipush 32
      // 032: lushr
      // 033: l2i
      // 034: istore 10
      // 036: pop2
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25270 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25271 ]
      // 03f: land
      // 040: lstore 11
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25272 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25273 ]
      // 04a: land
      // 04b: lstore 13
      // 04d: pop2
      // 04e: aload 0
      // 04f: invokespecial java/lang/Object.<init> ()V
      // 052: aload 0
      // 053: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 297 ]
      // 055: putfield dev/krypton/5M.5 F
      // 058: aload 0
      // 059: new dev/krypton/2l
      // 05c: dup
      // 05d: iload 8
      // 05f: i2s
      // 060: iload 9
      // 062: i2c
      // 063: iload 10
      // 065: invokespecial dev/krypton/2l.<init> (SCI)V
      // 068: putfield dev/krypton/5M.8P Ldev/krypton/2l;
      // 06b: aload 0
      // 06c: new java/util/ArrayList
      // 06f: dup
      // 070: invokespecial java/util/ArrayList.<init> ()V
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25274 ]
      // 076: lload 1
      // 077: invokedynamic V (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 0
      // 07d: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 298 ]
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25275 ]
      // 082: lload 1
      // 083: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 0
      // 089: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 299 ]
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25276 ]
      // 08e: lload 1
      // 08f: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 0
      // 095: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2795 ]
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25277 ]
      // 09a: lload 1
      // 09b: lxor
      // 09c: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25278 ]
      // 0a4: lload 1
      // 0a5: invokedynamic V (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: invokestatic dev/krypton/5M.7 ()Z
      // 0ad: aload 0
      // 0ae: ldc c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 300 ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25279 ]
      // 0b3: lload 1
      // 0b4: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 0
      // 0ba: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2796 ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25280 ]
      // 0bf: lload 1
      // 0c0: lxor
      // 0c1: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25281 ]
      // 0c9: lload 1
      // 0ca: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 0
      // 0d0: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14765 ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25282 ]
      // 0d5: lload 1
      // 0d6: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 0
      // 0dc: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14766 ]
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25283 ]
      // 0e1: lload 1
      // 0e2: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 0
      // 0e8: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2797 ]
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25284 ]
      // 0ed: lload 1
      // 0ee: lxor
      // 0ef: invokedynamic s (IJ)J bsm=dev/krypton/5M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25285 ]
      // 0f7: lload 1
      // 0f8: invokedynamic V (Ljava/lang/Object;JJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: istore 15
      // 0ff: aload 0
      // 100: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2798 ]
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25286 ]
      // 105: lload 1
      // 106: lxor
      // 107: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25287 ]
      // 10f: lload 1
      // 110: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 0
      // 116: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14767 ]
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25288 ]
      // 11b: lload 1
      // 11c: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 0
      // 122: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1946 ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25289 ]
      // 128: lload 1
      // 129: invokedynamic V (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 0
      // 12f: aload 3
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25290 ]
      // 133: lload 1
      // 134: invokedynamic V (Ljava/lang/Object;Ldev/krypton/7z;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: aload 0
      // 13a: aload 4
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25291 ]
      // 13f: lload 1
      // 140: invokedynamic V (Ljava/lang/Object;Ldev/krypton/5u;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 0
      // 146: iload 5
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25292 ]
      // 14b: lload 1
      // 14c: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 0
      // 152: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2799 ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25293 ]
      // 157: lload 1
      // 158: lxor
      // 159: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25294 ]
      // 161: lload 1
      // 162: invokedynamic V (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 0
      // 168: aload 3
      // 169: lload 6
      // 16b: bipush 1
      // 16c: anewarray 4
      // 16f: dup_x2
      // 170: dup_x2
      // 171: pop
      // 172: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 175: bipush 0
      // 176: swap
      // 177: aastore
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25295 ]
      // 17b: lload 1
      // 17c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25296 ]
      // 184: lload 1
      // 185: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: aload 0
      // 18b: aload 3
      // 18c: lload 6
      // 18e: bipush 1
      // 18f: anewarray 4
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 0
      // 199: swap
      // 19a: aastore
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25297 ]
      // 19e: lload 1
      // 19f: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: i2d
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25298 ]
      // 1a8: lload 1
      // 1a9: invokedynamic V (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 4
      // 1b0: lload 13
      // 1b2: bipush 1
      // 1b3: anewarray 4
      // 1b6: dup_x2
      // 1b7: dup_x2
      // 1b8: pop
      // 1b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25299 ]
      // 1c2: lload 1
      // 1c3: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25300 ]
      // 1cb: lload 1
      // 1cc: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: astore 16
      // 1d3: aload 16
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25301 ]
      // 1d8: lload 1
      // 1d9: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ifeq 2a2
      // 1e1: aload 16
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25302 ]
      // 1e6: lload 1
      // 1e7: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: checkcast dev/krypton/4q
      // 1ef: astore 17
      // 1f1: iload 15
      // 1f3: aload 0
      // 1f4: lload 11
      // 1f6: aload 17
      // 1f8: aload 0
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25303 ]
      // 1fc: lload 1
      // 1fd: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: bipush 4
      // 203: anewarray 4
      // 206: dup_x1
      // 207: swap
      // 208: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 20b: bipush 3
      // 20c: swap
      // 20d: aastore
      // 20e: dup_x1
      // 20f: swap
      // 210: bipush 2
      // 211: swap
      // 212: aastore
      // 213: dup_x2
      // 214: dup_x2
      // 215: pop
      // 216: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 219: bipush 1
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x1
      // 21d: swap
      // 21e: bipush 0
      // 21f: swap
      // 220: aastore
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25304 ]
      // 224: lload 1
      // 225: invokedynamic ð (Ljava/lang/Object;JJ)Ldev/krypton/0L; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: astore 18
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25305 ]
      // 22f: lload 1
      // 230: lcmp
      // 231: ifle 290
      // 234: ifeq 28e
      // 237: aload 18
      // 239: ifnull 260
      // 23c: goto 243
      // 23f: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 242: athrow
      // 243: aload 0
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25306 ]
      // 247: lload 1
      // 248: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: aload 18
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25307 ]
      // 252: lload 1
      // 253: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: pop
      // 259: goto 260
      // 25c: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25f: athrow
      // 260: aload 0
      // 261: dup
      // 262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25308 ]
      // 265: lload 1
      // 266: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: aload 3
      // 26c: lload 6
      // 26e: bipush 1
      // 26f: anewarray 4
      // 272: dup_x2
      // 273: dup_x2
      // 274: pop
      // 275: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 278: bipush 0
      // 279: swap
      // 27a: aastore
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25309 ]
      // 27e: lload 1
      // 27f: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: iadd
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25310 ]
      // 288: lload 1
      // 289: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: iload 15
      // 290: ifne 1d3
      // 293: bipush 2
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25311 ]
      // 297: lload 1
      // 298: lcmp
      // 299: iflt 234
      // 29c: anewarray 341
      // 29f: invokestatic dev/krypton/0Z.7 ([Ljava/lang/String;)V
      // 2a2: return
   }

   public boolean _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return c<"C">(this, (long)Constants.cl<"c",25312>(), var2);
   }

   public void _/* $VF was: 3*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      c<"V">(this, (Boolean)var1[1], (long)Constants.cl<"c",25313>(), var3);
   }

   public void _x/* $VF was: 7x*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 7
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 5
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 4
      // 022: dup
      // 023: bipush 0
      // 024: aaload
      // 025: checkcast dev/krypton/3h
      // 028: astore 6
      // 02a: dup
      // 02b: bipush 3
      // 02c: aaload
      // 02d: checkcast java/lang/Long
      // 030: invokevirtual java/lang/Long.longValue ()J
      // 033: lstore 2
      // 034: pop
      // 035: getstatic dev/krypton/5M.a J
      // 038: lload 2
      // 039: lxor
      // 03a: lstore 2
      // 03b: lload 2
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25314 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25315 ]
      // 044: land
      // 045: lstore 8
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25316 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25317 ]
      // 04f: land
      // 050: lstore 10
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25318 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25319 ]
      // 05a: land
      // 05b: lstore 12
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25320 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25321 ]
      // 065: land
      // 066: lstore 14
      // 068: dup2
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25322 ]
      // 06c: lxor
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25323 ]
      // 070: land
      // 071: lstore 16
      // 073: dup2
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25324 ]
      // 077: lxor
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25325 ]
      // 07b: land
      // 07c: lstore 18
      // 07e: dup2
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25326 ]
      // 082: lxor
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25327 ]
      // 086: land
      // 087: lstore 20
      // 089: dup2
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25328 ]
      // 08d: lxor
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25329 ]
      // 091: land
      // 092: lstore 22
      // 094: dup2
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25330 ]
      // 098: lxor
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25331 ]
      // 09c: land
      // 09d: lstore 24
      // 09f: dup2
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25332 ]
      // 0a3: lxor
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25333 ]
      // 0a7: land
      // 0a8: lstore 26
      // 0aa: dup2
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25334 ]
      // 0ae: lxor
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25335 ]
      // 0b2: land
      // 0b3: lstore 28
      // 0b5: dup2
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25336 ]
      // 0b9: lxor
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25337 ]
      // 0bd: land
      // 0be: lstore 30
      // 0c0: dup2
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25338 ]
      // 0c4: lxor
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25339 ]
      // 0c8: land
      // 0c9: lstore 32
      // 0cb: dup2
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25340 ]
      // 0cf: lxor
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25341 ]
      // 0d3: land
      // 0d4: lstore 34
      // 0d6: dup2
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25342 ]
      // 0da: lxor
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25343 ]
      // 0de: land
      // 0df: lstore 36
      // 0e1: dup2
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25344 ]
      // 0e5: lxor
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25345 ]
      // 0e9: land
      // 0ea: lstore 38
      // 0ec: dup2
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25346 ]
      // 0f0: lxor
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25347 ]
      // 0f4: land
      // 0f5: lstore 40
      // 0f7: pop2
      // 0f8: invokestatic dev/krypton/5M.4 ()Z
      // 0fb: istore 42
      // 0fd: aload 0
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25348 ]
      // 101: lload 2
      // 102: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ifeq 114
      // 10a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 301 ]
      // 10d: goto 117
      // 110: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 113: athrow
      // 114: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 302 ]
      // 117: fstore 43
      // 119: iload 42
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25349 ]
      // 11e: lload 2
      // 11f: lcmp
      // 120: ifle 21a
      // 123: ifne 1f8
      // 126: aload 0
      // 127: aload 0
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25350 ]
      // 12b: lload 2
      // 12c: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: f2d
      // 132: fload 43
      // 134: f2d
      // 135: lload 40
      // 137: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1947 ]
      // 13a: bipush 4
      // 13b: anewarray 4
      // 13e: dup_x2
      // 13f: dup_x2
      // 140: pop
      // 141: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 144: bipush 3
      // 145: swap
      // 146: aastore
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14d: bipush 2
      // 14e: swap
      // 14f: aastore
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 156: bipush 1
      // 157: swap
      // 158: aastore
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25351 ]
      // 165: lload 2
      // 166: lload 2
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25352 ]
      // 16a: lcmp
      // 16b: ifge 1cc
      // 16e: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: d2f
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25353 ]
      // 177: lload 2
      // 178: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: aload 0
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25354 ]
      // 181: lload 2
      // 182: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 303 ]
      // 18a: fcmpg
      // 18b: ifge 19a
      // 18e: goto 195
      // 191: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 194: athrow
      // 195: return
      // 196: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 199: athrow
      // 19a: aload 0
      // 19b: iload 4
      // 19d: iload 7
      // 19f: lload 10
      // 1a1: fload 5
      // 1a3: bipush 4
      // 1a4: anewarray 4
      // 1a7: dup_x1
      // 1a8: swap
      // 1a9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1ac: bipush 3
      // 1ad: swap
      // 1ae: aastore
      // 1af: dup_x2
      // 1b0: dup_x2
      // 1b1: pop
      // 1b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b5: bipush 2
      // 1b6: swap
      // 1b7: aastore
      // 1b8: dup_x1
      // 1b9: swap
      // 1ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1bd: bipush 1
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x1
      // 1c1: swap
      // 1c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c5: bipush 0
      // 1c6: swap
      // 1c7: aastore
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25355 ]
      // 1cb: lload 2
      // 1cc: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aload 0
      // 1d2: aload 0
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25356 ]
      // 1d6: lload 2
      // 1d7: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25357 ]
      // 1df: lload 2
      // 1e0: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 0
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25358 ]
      // 1e9: lload 2
      // 1ea: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25359 ]
      // 1f2: lload 2
      // 1f3: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: aload 0
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25360 ]
      // 1fc: lload 2
      // 1fd: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: lload 32
      // 204: bipush 1
      // 205: anewarray 4
      // 208: dup_x2
      // 209: dup_x2
      // 20a: pop
      // 20b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20e: bipush 0
      // 20f: swap
      // 210: aastore
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25361 ]
      // 214: lload 2
      // 215: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: istore 44
      // 21c: aload 0
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25362 ]
      // 220: lload 2
      // 221: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: lload 22
      // 228: bipush 1
      // 229: anewarray 4
      // 22c: dup_x2
      // 22d: dup_x2
      // 22e: pop
      // 22f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 232: bipush 0
      // 233: swap
      // 234: aastore
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25363 ]
      // 238: lload 2
      // 239: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: aload 0
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25364 ]
      // 242: lload 2
      // 243: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: iadd
      // 249: istore 45
      // 24b: aload 0
      // 24c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25365 ]
      // 24f: lload 2
      // 250: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: lload 8
      // 257: bipush 1
      // 258: anewarray 4
      // 25b: dup_x2
      // 25c: dup_x2
      // 25d: pop
      // 25e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 261: bipush 0
      // 262: swap
      // 263: aastore
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25366 ]
      // 267: lload 2
      // 268: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: istore 46
      // 26f: aload 0
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25367 ]
      // 273: lload 2
      // 274: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: lload 30
      // 27b: bipush 1
      // 27c: anewarray 4
      // 27f: dup_x2
      // 280: dup_x2
      // 281: pop
      // 282: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 285: bipush 0
      // 286: swap
      // 287: aastore
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25368 ]
      // 28b: lload 2
      // 28c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: istore 47
      // 293: aload 0
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25369 ]
      // 297: lload 2
      // 298: lcmp
      // 299: ifle 465
      // 29c: iload 42
      // 29e: ifne 465
      // 2a1: aload 6
      // 2a3: iload 44
      // 2a5: iload 45
      // 2a7: lload 24
      // 2a9: iload 46
      // 2ab: iload 47
      // 2ad: bipush 6
      // 2af: anewarray 4
      // 2b2: dup_x1
      // 2b3: swap
      // 2b4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2b7: bipush 5
      // 2b8: swap
      // 2b9: aastore
      // 2ba: dup_x1
      // 2bb: swap
      // 2bc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2bf: bipush 4
      // 2c0: swap
      // 2c1: aastore
      // 2c2: dup_x2
      // 2c3: dup_x2
      // 2c4: pop
      // 2c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c8: bipush 3
      // 2c9: swap
      // 2ca: aastore
      // 2cb: dup_x1
      // 2cc: swap
      // 2cd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d0: bipush 2
      // 2d1: swap
      // 2d2: aastore
      // 2d3: dup_x1
      // 2d4: swap
      // 2d5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2d8: bipush 1
      // 2d9: swap
      // 2da: aastore
      // 2db: dup_x1
      // 2dc: swap
      // 2dd: bipush 0
      // 2de: swap
      // 2df: aastore
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25370 ]
      // 2e3: lload 2
      // 2e4: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: aload 0
      // 2ea: aload 6
      // 2ec: iload 44
      // 2ee: lload 34
      // 2f0: iload 45
      // 2f2: iload 47
      // 2f4: bipush 5
      // 2f5: anewarray 4
      // 2f8: dup_x1
      // 2f9: swap
      // 2fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fd: bipush 4
      // 2fe: swap
      // 2ff: aastore
      // 300: dup_x1
      // 301: swap
      // 302: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 305: bipush 3
      // 306: swap
      // 307: aastore
      // 308: dup_x2
      // 309: dup_x2
      // 30a: pop
      // 30b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30e: bipush 2
      // 30f: swap
      // 310: aastore
      // 311: dup_x1
      // 312: swap
      // 313: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 316: bipush 1
      // 317: swap
      // 318: aastore
      // 319: dup_x1
      // 31a: swap
      // 31b: bipush 0
      // 31c: swap
      // 31d: aastore
      // 31e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25371 ]
      // 321: lload 2
      // 322: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: aload 0
      // 328: aload 6
      // 32a: lload 14
      // 32c: iload 44
      // 32e: iload 45
      // 330: iload 46
      // 332: iload 47
      // 334: bipush 6
      // 336: anewarray 4
      // 339: dup_x1
      // 33a: swap
      // 33b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 33e: bipush 5
      // 33f: swap
      // 340: aastore
      // 341: dup_x1
      // 342: swap
      // 343: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 346: bipush 4
      // 347: swap
      // 348: aastore
      // 349: dup_x1
      // 34a: swap
      // 34b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 34e: bipush 3
      // 34f: swap
      // 350: aastore
      // 351: dup_x1
      // 352: swap
      // 353: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 356: bipush 2
      // 357: swap
      // 358: aastore
      // 359: dup_x2
      // 35a: dup_x2
      // 35b: pop
      // 35c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35f: bipush 1
      // 360: swap
      // 361: aastore
      // 362: dup_x1
      // 363: swap
      // 364: bipush 0
      // 365: swap
      // 366: aastore
      // 367: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25372 ]
      // 36a: lload 2
      // 36b: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: aload 0
      // 371: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25373 ]
      // 374: lload 2
      // 375: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: ifeq 464
      // 37d: goto 384
      // 380: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 383: athrow
      // 384: aload 6
      // 386: iload 44
      // 388: i2d
      // 389: iload 45
      // 38b: iload 47
      // 38d: iadd
      // 38e: i2d
      // 38f: iload 46
      // 391: i2d
      // 392: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1948 ]
      // 395: aload 0
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25374 ]
      // 399: lload 2
      // 39a: invokedynamic C (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: iload 47
      // 3a1: i2d
      // 3a2: dsub
      // 3a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25375 ]
      // 3a6: lload 2
      // 3a7: invokedynamic ð (DDJJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: lload 26
      // 3ae: dup2_x2
      // 3af: pop2
      // 3b0: bipush 5
      // 3b1: anewarray 4
      // 3b4: dup_x2
      // 3b5: dup_x2
      // 3b6: pop
      // 3b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ba: bipush 4
      // 3bb: swap
      // 3bc: aastore
      // 3bd: dup_x2
      // 3be: dup_x2
      // 3bf: pop
      // 3c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c3: bipush 3
      // 3c4: swap
      // 3c5: aastore
      // 3c6: dup_x2
      // 3c7: dup_x2
      // 3c8: pop
      // 3c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3cc: bipush 2
      // 3cd: swap
      // 3ce: aastore
      // 3cf: dup_x2
      // 3d0: dup_x2
      // 3d1: pop
      // 3d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d5: bipush 1
      // 3d6: swap
      // 3d7: aastore
      // 3d8: dup_x2
      // 3d9: dup_x2
      // 3da: pop
      // 3db: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3de: bipush 0
      // 3df: swap
      // 3e0: aastore
      // 3e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25376 ]
      // 3e4: lload 2
      // 3e5: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: aload 0
      // 3eb: lload 20
      // 3ed: aload 6
      // 3ef: iload 4
      // 3f1: iload 7
      // 3f3: fload 5
      // 3f5: bipush 5
      // 3f6: anewarray 4
      // 3f9: dup_x1
      // 3fa: swap
      // 3fb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3fe: bipush 4
      // 3ff: swap
      // 400: aastore
      // 401: dup_x1
      // 402: swap
      // 403: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 406: bipush 3
      // 407: swap
      // 408: aastore
      // 409: dup_x1
      // 40a: swap
      // 40b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 40e: bipush 2
      // 40f: swap
      // 410: aastore
      // 411: dup_x1
      // 412: swap
      // 413: bipush 1
      // 414: swap
      // 415: aastore
      // 416: dup_x2
      // 417: dup_x2
      // 418: pop
      // 419: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41c: bipush 0
      // 41d: swap
      // 41e: aastore
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25377 ]
      // 422: lload 2
      // 423: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: aload 6
      // 42a: lload 28
      // 42c: bipush 1
      // 42d: anewarray 4
      // 430: dup_x2
      // 431: dup_x2
      // 432: pop
      // 433: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 436: bipush 0
      // 437: swap
      // 438: aastore
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25378 ]
      // 43c: lload 2
      // 43d: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: goto 464
      // 445: astore 48
      // 447: aload 6
      // 449: lload 28
      // 44b: bipush 1
      // 44c: anewarray 4
      // 44f: dup_x2
      // 450: dup_x2
      // 451: pop
      // 452: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 455: bipush 0
      // 456: swap
      // 457: aastore
      // 458: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25379 ]
      // 45b: lload 2
      // 45c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: aload 48
      // 463: athrow
      // 464: aload 0
      // 465: iload 42
      // 467: lload 2
      // 468: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25380 ]
      // 46b: lcmp
      // 46c: ifge 4b8
      // 46f: ifne 4b6
      // 472: iload 4
      // 474: i2d
      // 475: iload 7
      // 477: i2d
      // 478: lload 16
      // 47a: dup2_x2
      // 47b: pop2
      // 47c: bipush 3
      // 47d: anewarray 4
      // 480: dup_x2
      // 481: dup_x2
      // 482: pop
      // 483: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 486: bipush 2
      // 487: swap
      // 488: aastore
      // 489: dup_x2
      // 48a: dup_x2
      // 48b: pop
      // 48c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48f: bipush 1
      // 490: swap
      // 491: aastore
      // 492: dup_x2
      // 493: dup_x2
      // 494: pop
      // 495: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 498: bipush 0
      // 499: swap
      // 49a: aastore
      // 49b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25381 ]
      // 49e: lload 2
      // 49f: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: ifeq 689
      // 4a7: goto 4ae
      // 4aa: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4ad: athrow
      // 4ae: aload 0
      // 4af: goto 4b6
      // 4b2: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4b5: athrow
      // 4b6: iload 42
      // 4b8: lload 2
      // 4b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25382 ]
      // 4bc: lcmp
      // 4bd: ifgt 4e9
      // 4c0: ifne 4e7
      // 4c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25383 ]
      // 4c6: lload 2
      // 4c7: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25384 ]
      // 4cf: lload 2
      // 4d0: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: ifne 689
      // 4d8: goto 4df
      // 4db: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4de: athrow
      // 4df: aload 0
      // 4e0: goto 4e7
      // 4e3: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e6: athrow
      // 4e7: iload 42
      // 4e9: ifne 53c
      // 4ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25385 ]
      // 4ef: lload 2
      // 4f0: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25386 ]
      // 4f8: lload 2
      // 4f9: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: ifeq 53b
      // 501: goto 508
      // 504: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 507: athrow
      // 508: aload 0
      // 509: aload 0
      // 50a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25387 ]
      // 50d: lload 2
      // 50e: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: lload 38
      // 515: bipush 1
      // 516: anewarray 4
      // 519: dup_x2
      // 51a: dup_x2
      // 51b: pop
      // 51c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51f: bipush 0
      // 520: swap
      // 521: aastore
      // 522: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25388 ]
      // 525: lload 2
      // 526: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25389 ]
      // 52e: lload 2
      // 52f: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: goto 53b
      // 537: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 53a: athrow
      // 53b: aload 0
      // 53c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25390 ]
      // 53f: lload 2
      // 540: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 545: astore 48
      // 547: aload 0
      // 548: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25391 ]
      // 54b: lload 2
      // 54c: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: instanceof dev/krypton/5g
      // 554: iload 42
      // 556: ifne 5d8
      // 559: ifeq 58c
      // 55c: goto 563
      // 55f: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 562: athrow
      // 563: new java/lang/StringBuilder
      // 566: dup
      // 567: invokespecial java/lang/StringBuilder.<init> ()V
      // 56a: aload 48
      // 56c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25392 ]
      // 56f: lload 2
      // 570: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 575: getstatic dev/krypton/5M.b Ljava/lang/String;
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25393 ]
      // 57b: lload 2
      // 57c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25394 ]
      // 584: lload 2
      // 585: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58a: astore 48
      // 58c: aload 6
      // 58e: aload 0
      // 58f: lload 18
      // 591: bipush 1
      // 592: anewarray 4
      // 595: dup_x2
      // 596: dup_x2
      // 597: pop
      // 598: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 59b: bipush 0
      // 59c: swap
      // 59d: aastore
      // 59e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25395 ]
      // 5a1: lload 2
      // 5a2: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a7: lload 12
      // 5a9: dup2_x1
      // 5aa: pop2
      // 5ab: bipush 2
      // 5ac: anewarray 4
      // 5af: dup_x1
      // 5b0: swap
      // 5b1: bipush 1
      // 5b2: swap
      // 5b3: aastore
      // 5b4: dup_x2
      // 5b5: dup_x2
      // 5b6: pop
      // 5b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ba: bipush 0
      // 5bb: swap
      // 5bc: aastore
      // 5bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25396 ]
      // 5c0: lload 2
      // 5c1: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c6: iload 46
      // 5c8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2800 ]
      // 5cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25397 ]
      // 5ce: lload 2
      // 5cf: lxor
      // 5d0: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d5: isub
      // 5d6: i2d
      // 5d7: dcmpl
      // 5d8: ifle 626
      // 5db: new java/lang/StringBuilder
      // 5de: dup
      // 5df: invokespecial java/lang/StringBuilder.<init> ()V
      // 5e2: aload 0
      // 5e3: lload 18
      // 5e5: bipush 1
      // 5e6: anewarray 4
      // 5e9: dup_x2
      // 5ea: dup_x2
      // 5eb: pop
      // 5ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ef: bipush 0
      // 5f0: swap
      // 5f1: aastore
      // 5f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25398 ]
      // 5f5: lload 2
      // 5f6: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25399 ]
      // 5fe: lload 2
      // 5ff: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 604: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14768 ]
      // 607: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25400 ]
      // 60a: lload 2
      // 60b: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 610: aload 48
      // 612: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25401 ]
      // 615: lload 2
      // 616: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25402 ]
      // 61e: lload 2
      // 61f: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 624: astore 48
      // 626: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25403 ]
      // 629: lload 2
      // 62a: invokedynamic ì (JJ)Ldev/krypton/2E; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25404 ]
      // 632: lload 2
      // 633: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 638: aload 48
      // 63a: iload 4
      // 63c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2801 ]
      // 63f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25405 ]
      // 642: lload 2
      // 643: lxor
      // 644: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 649: iadd
      // 64a: iload 7
      // 64c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2802 ]
      // 64f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25406 ]
      // 652: lload 2
      // 653: lxor
      // 654: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 659: iadd
      // 65a: lload 36
      // 65c: dup2_x1
      // 65d: pop2
      // 65e: bipush 4
      // 65f: anewarray 4
      // 662: dup_x1
      // 663: swap
      // 664: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 667: bipush 3
      // 668: swap
      // 669: aastore
      // 66a: dup_x2
      // 66b: dup_x2
      // 66c: pop
      // 66d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 670: bipush 2
      // 671: swap
      // 672: aastore
      // 673: dup_x1
      // 674: swap
      // 675: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 678: bipush 1
      // 679: swap
      // 67a: aastore
      // 67b: dup_x1
      // 67c: swap
      // 67d: bipush 0
      // 67e: swap
      // 67f: aastore
      // 680: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25407 ]
      // 683: lload 2
      // 684: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 689: return
   }

   public String _/* $VF was: 8*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5M.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25408 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25409 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/5M.7 ()Z
      // 22: istore 6
      // 24: aload 0
      // 25: iload 6
      // 27: ifeq 91
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25410 ]
      // 2d: lload 2
      // 2e: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25411 ]
      // 36: lload 2
      // 37: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifeq 90
      // 3f: goto 46
      // 42: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45: athrow
      // 46: aload 0
      // 47: aload 0
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25412 ]
      // 4b: lload 2
      // 4c: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: lload 4
      // 53: bipush 1
      // 54: anewarray 4
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: bipush 0
      // 5e: swap
      // 5f: aastore
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25413 ]
      // 63: lload 2
      // 64: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25414 ]
      // 6c: lload 2
      // 6d: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: aload 0
      // 73: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2803 ]
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25415 ]
      // 79: lload 2
      // 7a: lxor
      // 7b: invokedynamic s (IJ)J bsm=dev/krypton/5M.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25416 ]
      // 83: lload 2
      // 84: invokedynamic V (Ljava/lang/Object;JJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto 90
      // 8c: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8f: athrow
      // 90: aload 0
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25417 ]
      // 94: lload 2
      // 95: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: areturn
   }

   private void _/* $VF was: 5*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Float
      // 011: invokevirtual java/lang/Float.floatValue ()F
      // 014: fstore 2
      // 015: dup
      // 016: bipush 0
      // 017: aaload
      // 018: checkcast java/lang/Integer
      // 01b: invokevirtual java/lang/Integer.intValue ()I
      // 01e: istore 5
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 6
      // 02b: pop
      // 02c: getstatic dev/krypton/5M.a J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: lload 3
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25418 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25419 ]
      // 03b: land
      // 03c: lstore 7
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25420 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25421 ]
      // 046: land
      // 047: lstore 9
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25422 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25423 ]
      // 051: land
      // 052: lstore 11
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25424 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25425 ]
      // 05c: land
      // 05d: lstore 13
      // 05f: pop2
      // 060: invokestatic dev/krypton/5M.4 ()Z
      // 063: istore 15
      // 065: fload 2
      // 066: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 304 ]
      // 069: fmul
      // 06a: fstore 16
      // 06c: aload 0
      // 06d: iload 15
      // 06f: ifne 0b6
      // 072: iload 5
      // 074: i2d
      // 075: iload 6
      // 077: i2d
      // 078: lload 9
      // 07a: dup2_x2
      // 07b: pop2
      // 07c: bipush 3
      // 07d: anewarray 4
      // 080: dup_x2
      // 081: dup_x2
      // 082: pop
      // 083: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 086: bipush 2
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 1
      // 090: swap
      // 091: aastore
      // 092: dup_x2
      // 093: dup_x2
      // 094: pop
      // 095: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25426 ]
      // 09e: lload 3
      // 09f: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifeq 0d5
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ad: athrow
      // 0ae: aload 0
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25427 ]
      // 0b9: lload 3
      // 0ba: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25428 ]
      // 0c2: lload 3
      // 0c3: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ifne 0d5
      // 0cb: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 305 ]
      // 0ce: goto 0d8
      // 0d1: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 306 ]
      // 0d8: fstore 17
      // 0da: aload 0
      // 0db: aload 0
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25429 ]
      // 0df: lload 3
      // 0e0: lload 3
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25430 ]
      // 0e4: lcmp
      // 0e5: ifge 168
      // 0e8: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: f2d
      // 0ee: fload 17
      // 0f0: f2d
      // 0f1: iload 15
      // 0f3: ifne 18c
      // 0f6: lload 11
      // 0f8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1949 ]
      // 0fb: bipush 4
      // 0fc: anewarray 4
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 105: bipush 3
      // 106: swap
      // 107: aastore
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 2
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 117: bipush 1
      // 118: swap
      // 119: aastore
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25431 ]
      // 126: lload 3
      // 127: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: d2f
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25432 ]
      // 130: lload 3
      // 131: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: aload 0
      // 137: aload 0
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25433 ]
      // 13b: lload 3
      // 13c: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: lload 7
      // 143: bipush 1
      // 144: anewarray 4
      // 147: dup_x2
      // 148: dup_x2
      // 149: pop
      // 14a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14d: bipush 0
      // 14e: swap
      // 14f: aastore
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25434 ]
      // 153: lload 3
      // 154: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25435 ]
      // 15c: lload 3
      // 15d: invokedynamic V (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 0
      // 163: aload 0
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25436 ]
      // 167: lload 3
      // 168: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: f2d
      // 16e: aload 0
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25437 ]
      // 172: lload 3
      // 173: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ifeq 18f
      // 17b: goto 182
      // 17e: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 181: athrow
      // 182: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1950 ]
      // 185: goto 18c
      // 188: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18b: athrow
      // 18c: goto 192
      // 18f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1951 ]
      // 192: lload 11
      // 194: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1952 ]
      // 197: bipush 4
      // 198: anewarray 4
      // 19b: dup_x2
      // 19c: dup_x2
      // 19d: pop
      // 19e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a1: bipush 3
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x2
      // 1a5: dup_x2
      // 1a6: pop
      // 1a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1aa: bipush 2
      // 1ab: swap
      // 1ac: aastore
      // 1ad: dup_x2
      // 1ae: dup_x2
      // 1af: pop
      // 1b0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b3: bipush 1
      // 1b4: swap
      // 1b5: aastore
      // 1b6: dup_x2
      // 1b7: dup_x2
      // 1b8: pop
      // 1b9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25438 ]
      // 1c2: lload 3
      // 1c3: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: d2f
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25439 ]
      // 1cc: lload 3
      // 1cd: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: aload 0
      // 1d3: aload 0
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25440 ]
      // 1d7: lload 3
      // 1d8: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: f2d
      // 1de: lload 13
      // 1e0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1953 ]
      // 1e3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1954 ]
      // 1e6: bipush 4
      // 1e7: anewarray 4
      // 1ea: dup_x2
      // 1eb: dup_x2
      // 1ec: pop
      // 1ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f0: bipush 3
      // 1f1: swap
      // 1f2: aastore
      // 1f3: dup_x2
      // 1f4: dup_x2
      // 1f5: pop
      // 1f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f9: bipush 2
      // 1fa: swap
      // 1fb: aastore
      // 1fc: dup_x2
      // 1fd: dup_x2
      // 1fe: pop
      // 1ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 202: bipush 1
      // 203: swap
      // 204: aastore
      // 205: dup_x2
      // 206: dup_x2
      // 207: pop
      // 208: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20b: bipush 0
      // 20c: swap
      // 20d: aastore
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25441 ]
      // 211: lload 3
      // 212: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: d2f
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25442 ]
      // 21b: lload 3
      // 21c: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: return
   }

   private void _/* $VF was: 8*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 6
      // 00c: dup
      // 00d: bipush 5
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 4
      // 017: dup
      // 018: bipush 4
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 8
      // 022: dup
      // 023: bipush 1
      // 024: aaload
      // 025: checkcast java/lang/Integer
      // 028: invokevirtual java/lang/Integer.intValue ()I
      // 02b: istore 2
      // 02c: dup
      // 02d: bipush 2
      // 02e: aaload
      // 02f: checkcast java/lang/Integer
      // 032: invokevirtual java/lang/Integer.intValue ()I
      // 035: istore 3
      // 036: dup
      // 037: bipush 0
      // 038: aaload
      // 039: checkcast dev/krypton/3h
      // 03c: astore 5
      // 03e: pop
      // 03f: getstatic dev/krypton/5M.a J
      // 042: lload 6
      // 044: lxor
      // 045: lstore 6
      // 047: lload 6
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25443 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25444 ]
      // 051: land
      // 052: lstore 9
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25445 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25446 ]
      // 05c: land
      // 05d: dup2
      // 05e: bipush 32
      // 060: lushr
      // 061: l2i
      // 062: istore 11
      // 064: dup2
      // 065: bipush 32
      // 067: lshl
      // 068: bipush 48
      // 06a: lushr
      // 06b: l2i
      // 06c: istore 12
      // 06e: dup2
      // 06f: bipush 48
      // 071: lshl
      // 072: bipush 48
      // 074: lushr
      // 075: l2i
      // 076: istore 13
      // 078: pop2
      // 079: dup2
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25447 ]
      // 07d: lxor
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25448 ]
      // 081: land
      // 082: lstore 14
      // 084: pop2
      // 085: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 307 ]
      // 088: aload 0
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25449 ]
      // 08c: lload 6
      // 08e: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: fmul
      // 094: f2i
      // 095: istore 17
      // 097: invokestatic dev/krypton/5M.7 ()Z
      // 09a: iload 17
      // 09c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2804 ]
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25450 ]
      // 0a2: lload 6
      // 0a4: lxor
      // 0a5: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ishl
      // 0ab: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2805 ]
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25451 ]
      // 0b1: lload 6
      // 0b3: lxor
      // 0b4: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ior
      // 0ba: istore 18
      // 0bc: istore 16
      // 0be: aload 0
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25452 ]
      // 0c2: lload 6
      // 0c4: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 308 ]
      // 0cc: fcmpl
      // 0cd: iload 16
      // 0cf: ifeq 162
      // 0d2: ifle 160
      // 0d5: goto 0dc
      // 0d8: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0db: athrow
      // 0dc: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 309 ]
      // 0df: aload 0
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25453 ]
      // 0e3: lload 6
      // 0e5: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: fmul
      // 0eb: f2i
      // 0ec: istore 20
      // 0ee: iload 16
      // 0f0: iload 20
      // 0f2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2806 ]
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25454 ]
      // 0f8: lload 6
      // 0fa: lxor
      // 0fb: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ishl
      // 101: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2807 ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25455 ]
      // 107: lload 6
      // 109: lxor
      // 10a: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ior
      // 110: istore 21
      // 112: lload 14
      // 114: iload 18
      // 116: iload 21
      // 118: aload 0
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25456 ]
      // 11c: lload 6
      // 11e: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: bipush 4
      // 124: anewarray 4
      // 127: dup_x1
      // 128: swap
      // 129: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 12c: bipush 3
      // 12d: swap
      // 12e: aastore
      // 12f: dup_x1
      // 130: swap
      // 131: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 134: bipush 2
      // 135: swap
      // 136: aastore
      // 137: dup_x1
      // 138: swap
      // 139: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13c: bipush 1
      // 13d: swap
      // 13e: aastore
      // 13f: dup_x2
      // 140: dup_x2
      // 141: pop
      // 142: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 145: bipush 0
      // 146: swap
      // 147: aastore
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25457 ]
      // 14b: lload 6
      // 14d: invokedynamic ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: istore 19
      // 154: lload 6
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25458 ]
      // 159: lcmp
      // 15a: ifge 16f
      // 15d: ifne 164
      // 160: iload 18
      // 162: istore 19
      // 164: aload 0
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25459 ]
      // 168: lload 6
      // 16a: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: iload 16
      // 171: lload 6
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25460 ]
      // 176: lcmp
      // 177: ifge 19e
      // 17a: ifeq 1b0
      // 17d: aload 0
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25461 ]
      // 181: lload 6
      // 183: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25462 ]
      // 18b: lload 6
      // 18d: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25463 ]
      // 195: lload 6
      // 197: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: bipush 1
      // 19d: isub
      // 19e: if_icmpne 1b3
      // 1a1: goto 1a8
      // 1a4: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a7: athrow
      // 1a8: bipush 1
      // 1a9: goto 1b0
      // 1ac: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1af: athrow
      // 1b0: goto 1b4
      // 1b3: bipush 0
      // 1b4: istore 20
      // 1b6: iload 20
      // 1b8: iload 16
      // 1ba: ifeq 29d
      // 1bd: ifeq 294
      // 1c0: goto 1c7
      // 1c3: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c6: athrow
      // 1c7: aload 0
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25464 ]
      // 1cb: lload 6
      // 1cd: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25465 ]
      // 1d5: lload 6
      // 1d7: lcmp
      // 1d8: ifle 29d
      // 1db: iload 16
      // 1dd: ifeq 29d
      // 1e0: goto 1e7
      // 1e3: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e6: athrow
      // 1e7: ifne 294
      // 1ea: goto 1f1
      // 1ed: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f0: athrow
      // 1f1: aload 5
      // 1f3: iload 19
      // 1f5: iload 2
      // 1f6: i2d
      // 1f7: iload 3
      // 1f8: i2d
      // 1f9: lload 9
      // 1fb: dup2_x2
      // 1fc: pop2
      // 1fd: iload 2
      // 1fe: iload 8
      // 200: iadd
      // 201: i2d
      // 202: iload 3
      // 203: iload 4
      // 205: iadd
      // 206: i2d
      // 207: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1955 ]
      // 20a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1956 ]
      // 20d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1957 ]
      // 210: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1958 ]
      // 213: bipush 10
      // 215: anewarray 4
      // 218: dup_x2
      // 219: dup_x2
      // 21a: pop
      // 21b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21e: bipush 9
      // 220: swap
      // 221: aastore
      // 222: dup_x2
      // 223: dup_x2
      // 224: pop
      // 225: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 228: bipush 8
      // 22a: swap
      // 22b: aastore
      // 22c: dup_x2
      // 22d: dup_x2
      // 22e: pop
      // 22f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 232: bipush 7
      // 234: swap
      // 235: aastore
      // 236: dup_x2
      // 237: dup_x2
      // 238: pop
      // 239: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 23c: bipush 6
      // 23e: swap
      // 23f: aastore
      // 240: dup_x2
      // 241: dup_x2
      // 242: pop
      // 243: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 246: bipush 5
      // 247: swap
      // 248: aastore
      // 249: dup_x2
      // 24a: dup_x2
      // 24b: pop
      // 24c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 24f: bipush 4
      // 250: swap
      // 251: aastore
      // 252: dup_x2
      // 253: dup_x2
      // 254: pop
      // 255: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 258: bipush 3
      // 259: swap
      // 25a: aastore
      // 25b: dup_x2
      // 25c: dup_x2
      // 25d: pop
      // 25e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 261: bipush 2
      // 262: swap
      // 263: aastore
      // 264: dup_x2
      // 265: dup_x2
      // 266: pop
      // 267: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26a: bipush 1
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x1
      // 26e: swap
      // 26f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 272: bipush 0
      // 273: swap
      // 274: aastore
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25466 ]
      // 278: lload 6
      // 27a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: lload 6
      // 281: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25467 ]
      // 284: lcmp
      // 285: ifgt 3db
      // 288: iload 16
      // 28a: ifne 3db
      // 28d: goto 294
      // 290: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 293: athrow
      // 294: iload 20
      // 296: goto 29d
      // 299: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29c: athrow
      // 29d: iload 16
      // 29f: ifeq 2be
      // 2a2: ifeq 364
      // 2a5: goto 2ac
      // 2a8: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ab: athrow
      // 2ac: aload 0
      // 2ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25468 ]
      // 2b0: lload 6
      // 2b2: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: goto 2be
      // 2ba: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2bd: athrow
      // 2be: ifeq 364
      // 2c1: aload 5
      // 2c3: iload 19
      // 2c5: iload 2
      // 2c6: i2d
      // 2c7: iload 3
      // 2c8: i2d
      // 2c9: lload 9
      // 2cb: dup2_x2
      // 2cc: pop2
      // 2cd: iload 2
      // 2ce: iload 8
      // 2d0: iadd
      // 2d1: i2d
      // 2d2: iload 3
      // 2d3: iload 4
      // 2d5: iadd
      // 2d6: i2d
      // 2d7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1959 ]
      // 2da: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1960 ]
      // 2dd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1961 ]
      // 2e0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1962 ]
      // 2e3: bipush 10
      // 2e5: anewarray 4
      // 2e8: dup_x2
      // 2e9: dup_x2
      // 2ea: pop
      // 2eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ee: bipush 9
      // 2f0: swap
      // 2f1: aastore
      // 2f2: dup_x2
      // 2f3: dup_x2
      // 2f4: pop
      // 2f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2f8: bipush 8
      // 2fa: swap
      // 2fb: aastore
      // 2fc: dup_x2
      // 2fd: dup_x2
      // 2fe: pop
      // 2ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 302: bipush 7
      // 304: swap
      // 305: aastore
      // 306: dup_x2
      // 307: dup_x2
      // 308: pop
      // 309: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30c: bipush 6
      // 30e: swap
      // 30f: aastore
      // 310: dup_x2
      // 311: dup_x2
      // 312: pop
      // 313: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 316: bipush 5
      // 317: swap
      // 318: aastore
      // 319: dup_x2
      // 31a: dup_x2
      // 31b: pop
      // 31c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31f: bipush 4
      // 320: swap
      // 321: aastore
      // 322: dup_x2
      // 323: dup_x2
      // 324: pop
      // 325: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 328: bipush 3
      // 329: swap
      // 32a: aastore
      // 32b: dup_x2
      // 32c: dup_x2
      // 32d: pop
      // 32e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 331: bipush 2
      // 332: swap
      // 333: aastore
      // 334: dup_x2
      // 335: dup_x2
      // 336: pop
      // 337: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 33a: bipush 1
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x1
      // 33e: swap
      // 33f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 342: bipush 0
      // 343: swap
      // 344: aastore
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25469 ]
      // 348: lload 6
      // 34a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: lload 6
      // 351: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25470 ]
      // 354: lcmp
      // 355: ifgt 3db
      // 358: iload 16
      // 35a: ifne 3db
      // 35d: goto 364
      // 360: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 363: athrow
      // 364: aload 5
      // 366: iload 2
      // 367: i2d
      // 368: iload 3
      // 369: i2d
      // 36a: iload 2
      // 36b: iload 8
      // 36d: iadd
      // 36e: i2d
      // 36f: iload 3
      // 370: iload 4
      // 372: iadd
      // 373: i2d
      // 374: iload 11
      // 376: dup_x2
      // 377: pop
      // 378: iload 12
      // 37a: iload 13
      // 37c: i2c
      // 37d: iload 19
      // 37f: bipush 8
      // 381: anewarray 4
      // 384: dup_x1
      // 385: swap
      // 386: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 389: bipush 7
      // 38b: swap
      // 38c: aastore
      // 38d: dup_x1
      // 38e: swap
      // 38f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 392: bipush 6
      // 394: swap
      // 395: aastore
      // 396: dup_x1
      // 397: swap
      // 398: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 39b: bipush 5
      // 39c: swap
      // 39d: aastore
      // 39e: dup_x2
      // 39f: dup_x2
      // 3a0: pop
      // 3a1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a4: bipush 4
      // 3a5: swap
      // 3a6: aastore
      // 3a7: dup_x1
      // 3a8: swap
      // 3a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3ac: bipush 3
      // 3ad: swap
      // 3ae: aastore
      // 3af: dup_x2
      // 3b0: dup_x2
      // 3b1: pop
      // 3b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b5: bipush 2
      // 3b6: swap
      // 3b7: aastore
      // 3b8: dup_x2
      // 3b9: dup_x2
      // 3ba: pop
      // 3bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3be: bipush 1
      // 3bf: swap
      // 3c0: aastore
      // 3c1: dup_x2
      // 3c2: dup_x2
      // 3c3: pop
      // 3c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c7: bipush 0
      // 3c8: swap
      // 3c9: aastore
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25471 ]
      // 3cd: lload 6
      // 3cf: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: goto 3db
      // 3d7: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3da: athrow
      // 3db: aload 0
      // 3dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25472 ]
      // 3df: lload 6
      // 3e1: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: iload 16
      // 3e8: ifeq 40c
      // 3eb: ifle 4a1
      // 3ee: goto 3f5
      // 3f1: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f4: athrow
      // 3f5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 310 ]
      // 3f8: aload 0
      // 3f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25473 ]
      // 3fc: lload 6
      // 3fe: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: fmul
      // 404: f2i
      // 405: goto 40c
      // 408: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40b: athrow
      // 40c: istore 21
      // 40e: aload 5
      // 410: iload 2
      // 411: bipush 4
      // 412: iadd
      // 413: i2d
      // 414: iload 3
      // 415: i2d
      // 416: iload 2
      // 417: iload 8
      // 419: iadd
      // 41a: bipush 4
      // 41b: isub
      // 41c: i2d
      // 41d: iload 3
      // 41e: bipush 1
      // 41f: iadd
      // 420: i2d
      // 421: iload 11
      // 423: dup_x2
      // 424: pop
      // 425: iload 21
      // 427: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2808 ]
      // 42a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25474 ]
      // 42d: lload 6
      // 42f: lxor
      // 430: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: ishl
      // 436: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2809 ]
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25475 ]
      // 43c: lload 6
      // 43e: lxor
      // 43f: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: ior
      // 445: iload 12
      // 447: swap
      // 448: iload 13
      // 44a: i2c
      // 44b: swap
      // 44c: bipush 8
      // 44e: anewarray 4
      // 451: dup_x1
      // 452: swap
      // 453: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 456: bipush 7
      // 458: swap
      // 459: aastore
      // 45a: dup_x1
      // 45b: swap
      // 45c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 45f: bipush 6
      // 461: swap
      // 462: aastore
      // 463: dup_x1
      // 464: swap
      // 465: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 468: bipush 5
      // 469: swap
      // 46a: aastore
      // 46b: dup_x2
      // 46c: dup_x2
      // 46d: pop
      // 46e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 471: bipush 4
      // 472: swap
      // 473: aastore
      // 474: dup_x1
      // 475: swap
      // 476: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 479: bipush 3
      // 47a: swap
      // 47b: aastore
      // 47c: dup_x2
      // 47d: dup_x2
      // 47e: pop
      // 47f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 482: bipush 2
      // 483: swap
      // 484: aastore
      // 485: dup_x2
      // 486: dup_x2
      // 487: pop
      // 488: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 48b: bipush 1
      // 48c: swap
      // 48d: aastore
      // 48e: dup_x2
      // 48f: dup_x2
      // 490: pop
      // 491: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 494: bipush 0
      // 495: swap
      // 496: aastore
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25476 ]
      // 49a: lload 6
      // 49c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: return
   }

   private void _/* $VF was: 7*/(Object[] var1) {
      long var6 = (Long)var1[2];
      3h var3 = (3h)var1[0];
      int var2 = (Integer)var1[4];
      int var5 = (Integer)var1[3];
      int var4 = (Integer)var1[1];
      var6 = a ^ var6;
      long var10001 = (var6 ^ (long)Constants.cl<"c",25477>()) & (long)Constants.cl<"c",25478>();
      int var8 = (int)(var10001 >>> 56);
      int var9 = (int)(var10001 << 8 >>> 32);
      int var10 = (int)(var10001 << 40 >>> 40);
      long var11 = (var6 ^ (long)Constants.cl<"c",25479>()) & (long)Constants.cl<"c",25480>();
      var10001 = (var6 ^ (long)Constants.cl<"c",25481>()) & (long)Constants.cl<"c",25482>();
      int var13 = (int)(var10001 >>> 48);
      long var14 = var10001 << 16 >>> 16;
      long var16 = (var6 ^ (long)Constants.cl<"c",25483>()) & (long)Constants.cl<"c",25484>();
      long var18 = (var6 ^ (long)Constants.cl<"c",25485>()) & (long)Constants.cl<"c",25486>();
      long var20 = (var6 ^ (long)Constants.cl<"c",25487>()) & (long)Constants.cl<"c",25488>();
      long var22 = (var6 ^ (long)Constants.cl<"c",25489>()) & (long)Constants.cl<"c",25490>();
      boolean var24 = 7();
      float var25 = (float)Constants.cf<"c",311>() * c<"C">(this, (long)Constants.cl<"c",25491>(), var6) * c<"C">(this, (long)Constants.cl<"c",25492>(), var6);

      2l var37;
      label36: {
         label40: {
            label34: {
               try {
                  float var47;
                  var10000 = (var47 = var25 - (float)Constants.cf<"c",312>()) == 0.0F ? 0 : (var47 < 0.0F ? -1 : 1);
                  if (!var24) {
                     break label34;
                  }

                  if (var10000 <= 0) {
                     return;
                  }
               } catch (2Q var33) {
                  throw a(var33);
               }

               try {
                  var35 = this;
                  if (!var24) {
                     break label40;
                  }

                  var10000 = c<"C">(this, (long)Constants.cl<"c",25493>(), var6);
               } catch (2Q var32) {
                  throw a(var32);
               }
            }

            if (var10000 == 0) {
               var37 = c<"ì">((long)Constants.cl<"c",25497>(), var6);
               break label36;
            }

            var35 = this;
         }

         7z var36 = c<"C">(var35, (long)Constants.cl<"c",25494>(), var6);
         Object[] var10004 = new Object[]{null, c<"C">(this, (long)Constants.cl<"c",25495>(), var6)};
         var10004[0] = var20;
         var37 = c<"ú">(var36, var10004, (long)Constants.cl<"c",25496>(), var6);
      }

      2l var26 = var37;
      int var27 = (int)((float)Constants.cf<"c",313>() * c<"C">(this, (long)Constants.cl<"c",25498>(), var6));
      int var28 = (int)(
         c<"ú">(c<"ì">((long)Constants.cl<"c",25499>(), var6), new Object[]{var18}, (long)Constants.cl<"c",25500>(), var6)
            * c<"C">(this, (long)Constants.cl<"c",25501>(), var6)
      );
      int var29 = var28 << a<"m">((int)Constants.ci<"c",2810>(), (long)Constants.cl<"c",25502>() ^ var6)
         | a<"m">((int)Constants.ci<"c",2811>(), (long)Constants.cl<"c",25503>() ^ var6);
      int var38 = var27 << a<"m">((int)Constants.ci<"c",2812>(), (long)Constants.cl<"c",25504>() ^ var6);
      short var10002 = (short)var13;
      Object[] var10005 = new Object[]{null, var14};
      var10005[0] = Integer.valueOf(var10002);
      int var39 = var38
         | c<"ú">(var26, var10005, (long)Constants.cl<"c",25505>(), var6) << a<"m">((int)Constants.ci<"c",2813>(), (long)Constants.cl<"c",25506>() ^ var6);
      byte var41 = (byte)var8;
      Object[] var10006 = new Object[]{null, null, var10};
      var10006[1] = var9;
      var10006[0] = Integer.valueOf(var41);
      int var30 = var39
         | c<"ú">(var26, var10006, (long)Constants.cl<"c",25507>(), var6) << a<"m">((int)Constants.ci<"c",2814>(), (long)Constants.cl<"c",25508>() ^ var6)
         | c<"ú">(var26, new Object[]{var16}, (long)Constants.cl<"c",25509>(), var6);
      var10005 = new Object[]{null, null, null, c<"C">(this, (long)Constants.cl<"c",25510>(), var6)};
      var10005[2] = var30;
      var10005[1] = var29;
      var10005[0] = var22;
      int var31 = c<"ð">(var10005, (long)Constants.cl<"c",25511>(), var6);
      double var42 = var4;
      double var43 = var5 + 2;
      double var45 = var4 + var25;
      double var46 = var5 + var2 - 2;
      double var10007 = (double)Constants.cd<"c",1963>();
      double var10008 = (double)Constants.cd<"c",1964>();
      double var10009 = (double)Constants.cd<"c",1965>();
      Object[] var10012 = new Object[]{null, null, null, null, null, null, null, null, null, (double)Constants.cd<"c",1966>()};
      var10012[8] = var10009;
      var10012[7] = var10008;
      var10012[6] = var10007;
      var10012[5] = var46;
      var10012[4] = var45;
      var10012[3] = var43;
      var10012[2] = var11;
      var10012[1] = var42;
      var10012[0] = var31;
      c<"ú">(var3, var10012, (long)Constants.cl<"c",25512>(), var6);
   }

   private void _/* $VF was: 9*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 3
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 8
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast dev/krypton/3h
      // 027: astore 7
      // 029: dup
      // 02a: bipush 3
      // 02b: aaload
      // 02c: checkcast java/lang/Integer
      // 02f: invokevirtual java/lang/Integer.intValue ()I
      // 032: istore 6
      // 034: dup
      // 035: bipush 5
      // 036: aaload
      // 037: checkcast java/lang/Integer
      // 03a: invokevirtual java/lang/Integer.intValue ()I
      // 03d: istore 2
      // 03e: pop
      // 03f: getstatic dev/krypton/5M.a J
      // 042: lload 4
      // 044: lxor
      // 045: lstore 4
      // 047: lload 4
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25513 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25514 ]
      // 051: land
      // 052: lstore 9
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25515 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25516 ]
      // 05c: land
      // 05d: lstore 11
      // 05f: dup2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25517 ]
      // 063: lxor
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25518 ]
      // 067: land
      // 068: lstore 13
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25519 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25520 ]
      // 072: land
      // 073: lstore 15
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25521 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25522 ]
      // 07d: land
      // 07e: lstore 17
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25523 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25524 ]
      // 088: land
      // 089: lstore 19
      // 08b: dup2
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25525 ]
      // 08f: lxor
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25526 ]
      // 093: land
      // 094: lstore 21
      // 096: dup2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25527 ]
      // 09a: lxor
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25528 ]
      // 09e: land
      // 09f: lstore 23
      // 0a1: dup2
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25529 ]
      // 0a5: lxor
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25530 ]
      // 0a9: land
      // 0aa: lstore 25
      // 0ac: dup2
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25531 ]
      // 0b0: lxor
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25532 ]
      // 0b4: land
      // 0b5: lstore 27
      // 0b7: dup2
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25533 ]
      // 0bb: lxor
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25534 ]
      // 0bf: land
      // 0c0: lstore 29
      // 0c2: dup2
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25535 ]
      // 0c6: lxor
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25536 ]
      // 0ca: land
      // 0cb: lstore 31
      // 0cd: dup2
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25537 ]
      // 0d1: lxor
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25538 ]
      // 0d5: land
      // 0d6: lstore 33
      // 0d8: pop2
      // 0d9: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 314 ]
      // 0dc: aload 0
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25539 ]
      // 0e0: lload 4
      // 0e2: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: fmul
      // 0e8: f2i
      // 0e9: istore 36
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25540 ]
      // 0ee: lload 4
      // 0f0: invokedynamic ì (JJ)Ldev/krypton/2l; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: lload 11
      // 0f7: bipush 1
      // 0f8: anewarray 4
      // 0fb: dup_x2
      // 0fc: dup_x2
      // 0fd: pop
      // 0fe: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101: bipush 0
      // 102: swap
      // 103: aastore
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25541 ]
      // 107: lload 4
      // 109: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: i2f
      // 10f: aload 0
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25542 ]
      // 113: lload 4
      // 115: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: fmul
      // 11b: f2i
      // 11c: istore 37
      // 11e: invokestatic dev/krypton/5M.7 ()Z
      // 121: iload 37
      // 123: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2815 ]
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25543 ]
      // 129: lload 4
      // 12b: lxor
      // 12c: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ishl
      // 132: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2816 ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25544 ]
      // 138: lload 4
      // 13a: lxor
      // 13b: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ior
      // 141: lload 29
      // 143: dup2_x1
      // 144: pop2
      // 145: iload 36
      // 147: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2817 ]
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25545 ]
      // 14d: lload 4
      // 14f: lxor
      // 150: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ishl
      // 156: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2818 ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25546 ]
      // 15c: lload 4
      // 15e: lxor
      // 15f: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ior
      // 165: aload 0
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25547 ]
      // 169: lload 4
      // 16b: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: bipush 4
      // 171: anewarray 4
      // 174: dup_x1
      // 175: swap
      // 176: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 179: bipush 3
      // 17a: swap
      // 17b: aastore
      // 17c: dup_x1
      // 17d: swap
      // 17e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 181: bipush 2
      // 182: swap
      // 183: aastore
      // 184: dup_x1
      // 185: swap
      // 186: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 189: bipush 1
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x2
      // 18d: dup_x2
      // 18e: pop
      // 18f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 192: bipush 0
      // 193: swap
      // 194: aastore
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25548 ]
      // 198: lload 4
      // 19a: invokedynamic ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: istore 38
      // 1a1: istore 35
      // 1a3: lload 21
      // 1a5: bipush 1
      // 1a6: anewarray 4
      // 1a9: dup_x2
      // 1aa: dup_x2
      // 1ab: pop
      // 1ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1af: bipush 0
      // 1b0: swap
      // 1b1: aastore
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25549 ]
      // 1b5: lload 4
      // 1b7: invokedynamic ð (Ljava/lang/Object;JJ)J bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: lstore 39
      // 1be: aload 0
      // 1bf: lload 13
      // 1c1: bipush 1
      // 1c2: anewarray 4
      // 1c5: dup_x2
      // 1c6: dup_x2
      // 1c7: pop
      // 1c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1cb: bipush 0
      // 1cc: swap
      // 1cd: aastore
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25550 ]
      // 1d1: lload 4
      // 1d3: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: astore 41
      // 1da: aload 0
      // 1db: iload 35
      // 1dd: ifeq 1ff
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25551 ]
      // 1e3: lload 4
      // 1e5: invokedynamic C (Ljava/lang/Object;JJ)J bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: lload 39
      // 1ec: lcmp
      // 1ed: ifne 20d
      // 1f0: goto 1f7
      // 1f3: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f6: athrow
      // 1f7: aload 0
      // 1f8: goto 1ff
      // 1fb: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fe: athrow
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25552 ]
      // 202: lload 4
      // 204: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: iload 3
      // 20a: if_icmpeq 2e3
      // 20d: aload 7
      // 20f: lload 9
      // 211: aload 41
      // 213: bipush 2
      // 214: anewarray 4
      // 217: dup_x1
      // 218: swap
      // 219: bipush 1
      // 21a: swap
      // 21b: aastore
      // 21c: dup_x2
      // 21d: dup_x2
      // 21e: pop
      // 21f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 222: bipush 0
      // 223: swap
      // 224: aastore
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25553 ]
      // 228: lload 4
      // 22a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: dstore 42
      // 231: aload 0
      // 232: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1967 ]
      // 235: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1968 ]
      // 238: iload 3
      // 239: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2819 ]
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25554 ]
      // 23f: lload 4
      // 241: lxor
      // 242: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: isub
      // 248: i2d
      // 249: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1969 ]
      // 24c: dload 42
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25555 ]
      // 251: lload 4
      // 253: invokedynamic ð (DDJJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ddiv
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25556 ]
      // 25c: lload 4
      // 25e: invokedynamic ð (DDJJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25557 ]
      // 266: lload 4
      // 268: invokedynamic ð (DDJJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25558 ]
      // 270: lload 4
      // 272: invokedynamic V (Ljava/lang/Object;DJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: aload 0
      // 278: aload 7
      // 27a: lload 15
      // 27c: aload 41
      // 27e: iload 3
      // 27f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2820 ]
      // 282: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25559 ]
      // 285: lload 4
      // 287: lxor
      // 288: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: isub
      // 28e: i2d
      // 28f: aload 0
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25560 ]
      // 293: lload 4
      // 295: invokedynamic C (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ddiv
      // 29b: bipush 3
      // 29c: anewarray 4
      // 29f: dup_x2
      // 2a0: dup_x2
      // 2a1: pop
      // 2a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a5: bipush 2
      // 2a6: swap
      // 2a7: aastore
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
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25561 ]
      // 2b9: lload 4
      // 2bb: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25562 ]
      // 2c3: lload 4
      // 2c5: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: aload 0
      // 2cb: lload 39
      // 2cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25563 ]
      // 2d0: lload 4
      // 2d2: invokedynamic V (Ljava/lang/Object;JJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: aload 0
      // 2d8: iload 3
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25564 ]
      // 2dc: lload 4
      // 2de: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: aload 7
      // 2e5: iload 6
      // 2e7: i2d
      // 2e8: iload 2
      // 2e9: i2d
      // 2ea: lload 17
      // 2ec: dup2_x2
      // 2ed: pop2
      // 2ee: aload 0
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25565 ]
      // 2f2: lload 4
      // 2f4: invokedynamic C (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: bipush 4
      // 2fa: anewarray 4
      // 2fd: dup_x2
      // 2fe: dup_x2
      // 2ff: pop
      // 300: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 303: bipush 3
      // 304: swap
      // 305: aastore
      // 306: dup_x2
      // 307: dup_x2
      // 308: pop
      // 309: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30c: bipush 2
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x2
      // 310: dup_x2
      // 311: pop
      // 312: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 315: bipush 1
      // 316: swap
      // 317: aastore
      // 318: dup_x2
      // 319: dup_x2
      // 31a: pop
      // 31b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31e: bipush 0
      // 31f: swap
      // 320: aastore
      // 321: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25566 ]
      // 324: lload 4
      // 326: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: dstore 42
      // 32d: aload 7
      // 32f: aload 0
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25567 ]
      // 333: lload 4
      // 335: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: iload 8
      // 33c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2821 ]
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25568 ]
      // 342: lload 4
      // 344: lxor
      // 345: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: iadd
      // 34b: i2d
      // 34c: lload 31
      // 34e: dload 42
      // 350: aload 0
      // 351: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25569 ]
      // 354: lload 4
      // 356: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: iload 38
      // 35d: lload 25
      // 35f: bipush 2
      // 360: anewarray 4
      // 363: dup_x2
      // 364: dup_x2
      // 365: pop
      // 366: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 369: bipush 1
      // 36a: swap
      // 36b: aastore
      // 36c: dup_x1
      // 36d: swap
      // 36e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 371: bipush 0
      // 372: swap
      // 373: aastore
      // 374: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25570 ]
      // 377: lload 4
      // 379: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: aload 0
      // 37f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25571 ]
      // 382: lload 4
      // 384: invokedynamic C (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: bipush 6
      // 38b: anewarray 4
      // 38e: dup_x2
      // 38f: dup_x2
      // 390: pop
      // 391: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 394: bipush 5
      // 395: swap
      // 396: aastore
      // 397: dup_x1
      // 398: swap
      // 399: bipush 4
      // 39a: swap
      // 39b: aastore
      // 39c: dup_x2
      // 39d: dup_x2
      // 39e: pop
      // 39f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a2: bipush 3
      // 3a3: swap
      // 3a4: aastore
      // 3a5: dup_x2
      // 3a6: dup_x2
      // 3a7: pop
      // 3a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ab: bipush 2
      // 3ac: swap
      // 3ad: aastore
      // 3ae: dup_x2
      // 3af: dup_x2
      // 3b0: pop
      // 3b1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b4: bipush 1
      // 3b5: swap
      // 3b6: aastore
      // 3b7: dup_x1
      // 3b8: swap
      // 3b9: bipush 0
      // 3ba: swap
      // 3bb: aastore
      // 3bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25572 ]
      // 3bf: lload 4
      // 3c1: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: pop2
      // 3c7: aload 7
      // 3c9: aload 0
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25573 ]
      // 3cd: lload 4
      // 3cf: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: f2d
      // 3d5: lload 23
      // 3d7: bipush 2
      // 3d8: anewarray 4
      // 3db: dup_x2
      // 3dc: dup_x2
      // 3dd: pop
      // 3de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e1: bipush 1
      // 3e2: swap
      // 3e3: aastore
      // 3e4: dup_x2
      // 3e5: dup_x2
      // 3e6: pop
      // 3e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ea: bipush 0
      // 3eb: swap
      // 3ec: aastore
      // 3ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25574 ]
      // 3f0: lload 4
      // 3f2: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: aload 7
      // 3f9: iload 8
      // 3fb: i2d
      // 3fc: iload 3
      // 3fd: i2d
      // 3fe: bipush 2
      // 3ff: anewarray 4
      // 402: dup_x2
      // 403: dup_x2
      // 404: pop
      // 405: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 408: bipush 1
      // 409: swap
      // 40a: aastore
      // 40b: dup_x2
      // 40c: dup_x2
      // 40d: pop
      // 40e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 411: bipush 0
      // 412: swap
      // 413: aastore
      // 414: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25575 ]
      // 417: lload 4
      // 419: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: iload 6
      // 420: i2d
      // 421: iload 2
      // 422: i2d
      // 423: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1970 ]
      // 426: ddiv
      // 427: dadd
      // 428: aload 0
      // 429: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25576 ]
      // 42c: lload 4
      // 42e: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: f2d
      // 434: lload 19
      // 436: bipush 1
      // 437: anewarray 4
      // 43a: dup_x2
      // 43b: dup_x2
      // 43c: pop
      // 43d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 440: bipush 0
      // 441: swap
      // 442: aastore
      // 443: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25577 ]
      // 446: lload 4
      // 448: invokedynamic ð (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: lload 27
      // 44f: dup2_x1
      // 450: pop2
      // 451: bipush 6
      // 453: anewarray 4
      // 456: dup_x1
      // 457: swap
      // 458: bipush 5
      // 459: swap
      // 45a: aastore
      // 45b: dup_x2
      // 45c: dup_x2
      // 45d: pop
      // 45e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 461: bipush 4
      // 462: swap
      // 463: aastore
      // 464: dup_x2
      // 465: dup_x2
      // 466: pop
      // 467: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 46a: bipush 3
      // 46b: swap
      // 46c: aastore
      // 46d: dup_x2
      // 46e: dup_x2
      // 46f: pop
      // 470: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 473: bipush 2
      // 474: swap
      // 475: aastore
      // 476: dup_x2
      // 477: dup_x2
      // 478: pop
      // 479: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47c: bipush 1
      // 47d: swap
      // 47e: aastore
      // 47f: dup_x1
      // 480: swap
      // 481: bipush 0
      // 482: swap
      // 483: aastore
      // 484: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25578 ]
      // 487: lload 4
      // 489: invokedynamic ð (Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: aload 7
      // 490: lload 33
      // 492: bipush 1
      // 493: anewarray 4
      // 496: dup_x2
      // 497: dup_x2
      // 498: pop
      // 499: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 49c: bipush 0
      // 49d: swap
      // 49e: aastore
      // 49f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25579 ]
      // 4a2: lload 4
      // 4a4: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: goto 4cc
      // 4ac: astore 44
      // 4ae: aload 7
      // 4b0: lload 33
      // 4b2: bipush 1
      // 4b3: anewarray 4
      // 4b6: dup_x2
      // 4b7: dup_x2
      // 4b8: pop
      // 4b9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4bc: bipush 0
      // 4bd: swap
      // 4be: aastore
      // 4bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25580 ]
      // 4c2: lload 4
      // 4c4: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: aload 44
      // 4cb: athrow
      // 4cc: return
   }

   public void _M/* $VF was: 3M*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5M.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25581 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25582 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25583 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25584 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25585 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25586 ]
      // 031: land
      // 032: lstore 8
      // 034: pop2
      // 035: aload 0
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25587 ]
      // 039: lload 2
      // 03a: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: lload 4
      // 041: bipush 1
      // 042: anewarray 4
      // 045: dup_x2
      // 046: dup_x2
      // 047: pop
      // 048: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04b: bipush 0
      // 04c: swap
      // 04d: aastore
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25588 ]
      // 051: lload 2
      // 052: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: istore 11
      // 059: invokestatic dev/krypton/5M.7 ()Z
      // 05c: aload 0
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25589 ]
      // 060: lload 2
      // 061: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25590 ]
      // 069: lload 2
      // 06a: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: astore 12
      // 071: istore 10
      // 073: aload 12
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25591 ]
      // 078: lload 2
      // 079: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ifeq 117
      // 081: aload 12
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25592 ]
      // 086: lload 2
      // 087: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: checkcast dev/krypton/0L
      // 08f: astore 13
      // 091: iload 10
      // 093: ifeq 12b
      // 096: aload 13
      // 098: iload 10
      // 09a: lload 2
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25593 ]
      // 09e: lcmp
      // 09f: ifgt 0ea
      // 0a2: ifeq 0e8
      // 0a5: goto 0ac
      // 0a8: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ab: athrow
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25594 ]
      // 0af: lload 2
      // 0b0: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4q; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: lload 6
      // 0b7: bipush 1
      // 0b8: anewarray 4
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25595 ]
      // 0c7: lload 2
      // 0c8: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: lload 2
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25596 ]
      // 0d1: lcmp
      // 0d2: ifge 114
      // 0d5: ifeq 112
      // 0d8: goto 0df
      // 0db: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0de: athrow
      // 0df: aload 13
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e7: athrow
      // 0e8: iload 11
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25597 ]
      // 0ed: lload 2
      // 0ee: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: iload 11
      // 0f5: aload 13
      // 0f7: lload 8
      // 0f9: bipush 1
      // 0fa: anewarray 4
      // 0fd: dup_x2
      // 0fe: dup_x2
      // 0ff: pop
      // 100: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 103: bipush 0
      // 104: swap
      // 105: aastore
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25598 ]
      // 109: lload 2
      // 10a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: iadd
      // 110: istore 11
      // 112: iload 10
      // 114: ifne 073
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25599 ]
      // 11a: lload 2
      // 11b: lcmp
      // 11c: iflt 12b
      // 11f: aload 0
      // 120: iload 11
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25600 ]
      // 125: lload 2
      // 126: invokedynamic V (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: return
   }

   private void _5/* $VF was: 75*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 7
      // 00c: dup
      // 00d: bipush 4
      // 00e: aaload
      // 00f: checkcast java/lang/Float
      // 012: invokevirtual java/lang/Float.floatValue ()F
      // 015: fstore 2
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 4
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 6
      // 02c: dup
      // 02d: bipush 1
      // 02e: aaload
      // 02f: checkcast dev/krypton/3h
      // 032: astore 3
      // 033: pop
      // 034: getstatic dev/krypton/5M.a J
      // 037: lload 4
      // 039: lxor
      // 03a: lstore 4
      // 03c: lload 4
      // 03e: dup2
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25601 ]
      // 042: lxor
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25602 ]
      // 046: land
      // 047: lstore 8
      // 049: dup2
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25603 ]
      // 04d: lxor
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25604 ]
      // 051: land
      // 052: lstore 10
      // 054: dup2
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25605 ]
      // 058: lxor
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25606 ]
      // 05c: land
      // 05d: lstore 12
      // 05f: dup2
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25607 ]
      // 063: lxor
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25608 ]
      // 067: land
      // 068: lstore 14
      // 06a: dup2
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25609 ]
      // 06e: lxor
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25610 ]
      // 072: land
      // 073: lstore 16
      // 075: dup2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25611 ]
      // 079: lxor
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25612 ]
      // 07d: land
      // 07e: lstore 18
      // 080: dup2
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25613 ]
      // 084: lxor
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25614 ]
      // 088: land
      // 089: lstore 20
      // 08b: pop2
      // 08c: invokestatic dev/krypton/5M.4 ()Z
      // 08f: istore 22
      // 091: aload 0
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25615 ]
      // 095: lload 4
      // 097: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25616 ]
      // 09f: lload 4
      // 0a1: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: astore 23
      // 0a8: aload 23
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25617 ]
      // 0ad: lload 4
      // 0af: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ifeq 23e
      // 0b7: aload 23
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25618 ]
      // 0bc: lload 4
      // 0be: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: checkcast dev/krypton/0L
      // 0c6: astore 24
      // 0c8: lload 4
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25619 ]
      // 0cd: lcmp
      // 0ce: ifgt 25e
      // 0d1: iload 22
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25620 ]
      // 0d6: lload 4
      // 0d8: lcmp
      // 0d9: iflt 104
      // 0dc: ifne 25e
      // 0df: aload 24
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25621 ]
      // 0e4: lload 4
      // 0e6: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4q; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: lload 10
      // 0ed: bipush 1
      // 0ee: anewarray 4
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25622 ]
      // 0fd: lload 4
      // 0ff: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: iload 22
      // 106: ifne 160
      // 109: goto 110
      // 10c: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10f: athrow
      // 110: ifne 123
      // 113: goto 11a
      // 116: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 119: athrow
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25623 ]
      // 11d: lload 4
      // 11f: lcmp
      // 120: ifgt 0a8
      // 123: aload 0
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25624 ]
      // 127: lload 4
      // 129: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: lload 16
      // 130: bipush 1
      // 131: anewarray 4
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25625 ]
      // 140: lload 4
      // 142: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: aload 0
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25626 ]
      // 14b: lload 4
      // 14d: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: iadd
      // 153: aload 24
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25627 ]
      // 158: lload 4
      // 15a: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: iadd
      // 160: i2d
      // 161: dstore 25
      // 163: dload 25
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25628 ]
      // 168: lload 4
      // 16a: lcmp
      // 16b: ifle 1c0
      // 16e: iload 22
      // 170: ifne 1c0
      // 173: lload 14
      // 175: bipush 1
      // 176: anewarray 4
      // 179: dup_x2
      // 17a: dup_x2
      // 17b: pop
      // 17c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17f: bipush 0
      // 180: swap
      // 181: aastore
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25629 ]
      // 185: lload 4
      // 187: invokedynamic ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: i2d
      // 18d: dcmpl
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25630 ]
      // 191: lload 4
      // 193: lcmp
      // 194: iflt 0b4
      // 197: ifgt 0a8
      // 19a: goto 1a1
      // 19d: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a0: athrow
      // 1a1: dload 25
      // 1a3: aload 24
      // 1a5: lload 18
      // 1a7: bipush 1
      // 1a8: anewarray 4
      // 1ab: dup_x2
      // 1ac: dup_x2
      // 1ad: pop
      // 1ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b1: bipush 0
      // 1b2: swap
      // 1b3: aastore
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25631 ]
      // 1b7: lload 4
      // 1b9: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: i2d
      // 1bf: dadd
      // 1c0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1971 ]
      // 1c3: dcmpg
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25632 ]
      // 1c7: lload 4
      // 1c9: lcmp
      // 1ca: iflt 23b
      // 1cd: ifge 1d7
      // 1d0: goto 0a8
      // 1d3: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d6: athrow
      // 1d7: aload 24
      // 1d9: lload 20
      // 1db: bipush 1
      // 1dc: anewarray 4
      // 1df: dup_x2
      // 1e0: dup_x2
      // 1e1: pop
      // 1e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e5: bipush 0
      // 1e6: swap
      // 1e7: aastore
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25633 ]
      // 1eb: lload 4
      // 1ed: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: iload 22
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25634 ]
      // 1f7: lload 4
      // 1f9: lcmp
      // 1fa: iflt 0b4
      // 1fd: aload 24
      // 1ff: lload 8
      // 201: aload 3
      // 202: iload 6
      // 204: iload 7
      // 206: fload 2
      // 207: bipush 5
      // 208: anewarray 4
      // 20b: dup_x1
      // 20c: swap
      // 20d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 210: bipush 4
      // 211: swap
      // 212: aastore
      // 213: dup_x1
      // 214: swap
      // 215: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 218: bipush 3
      // 219: swap
      // 21a: aastore
      // 21b: dup_x1
      // 21c: swap
      // 21d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 220: bipush 2
      // 221: swap
      // 222: aastore
      // 223: dup_x1
      // 224: swap
      // 225: bipush 1
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22e: bipush 0
      // 22f: swap
      // 230: aastore
      // 231: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25635 ]
      // 234: lload 4
      // 236: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ifeq 0a8
      // 23e: aload 0
      // 23f: lload 12
      // 241: aload 3
      // 242: bipush 2
      // 243: anewarray 4
      // 246: dup_x1
      // 247: swap
      // 248: bipush 1
      // 249: swap
      // 24a: aastore
      // 24b: dup_x2
      // 24c: dup_x2
      // 24d: pop
      // 24e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 251: bipush 0
      // 252: swap
      // 253: aastore
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25636 ]
      // 257: lload 4
      // 259: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: return
   }

   private void _3/* $VF was: 13*/(Object[] var1) {
      long var2 = (Long)var1[0];
      3h var4 = (3h)var1[1];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",25637>()) & (long)Constants.cl<"c",25638>();
      long var7 = (var2 ^ (long)Constants.cl<"c",25639>()) & (long)Constants.cl<"c",25640>();
      long var9 = (var2 ^ (long)Constants.cl<"c",25641>()) & (long)Constants.cl<"c",25642>();
      long var11 = (var2 ^ (long)Constants.cl<"c",25643>()) & (long)Constants.cl<"c",25644>();
      long var13 = (var2 ^ (long)Constants.cl<"c",25645>()) & (long)Constants.cl<"c",25646>();
      long var15 = (var2 ^ (long)Constants.cl<"c",25647>()) & (long)Constants.cl<"c",25648>();
      long var17 = (var2 ^ (long)Constants.cl<"c",25649>()) & (long)Constants.cl<"c",25650>();
      long var19 = (var2 ^ (long)Constants.cl<"c",25651>()) & (long)Constants.cl<"c",25652>();
      byte var21 = 4();
      Iterator var22 = c<"ú">(c<"C">(this, (long)Constants.cl<"c",25653>(), var2), (long)Constants.cl<"c",25654>(), var2);

      label92:
      while (true) {
         int var10000 = c<"ú">(var22, (long)Constants.cl<"c",25655>(), var2);

         while (var10000 != 0) {
            0L var23 = (0L)c<"ú">(var22, (long)Constants.cl<"c",25656>(), var2);

            label87: {
               label86: {
                  try {
                     var10000 = c<"ú">(c<"C">(var23, (long)Constants.cl<"c",25657>(), var2), new Object[]{var5}, (long)Constants.cl<"c",25658>(), var2);
                     if (var21 != 0) {
                        break label87;
                     }

                     if (var10000 != 0) {
                        break label86;
                     }
                  } catch (2Q var32) {
                     throw a(var32);
                  }

                  if (var2 <= (long)Constants.cl<"c",25659>()) {
                     continue label92;
                  }
               }

               var10000 = c<"ú">(c<"C">(this, (long)Constants.cl<"c",25660>(), var2), new Object[]{var15}, (long)Constants.cl<"c",25661>(), var2)
                  + c<"C">(this, (long)Constants.cl<"c",25662>(), var2)
                  + c<"C">(var23, (long)Constants.cl<"c",25663>(), var2);
            }

            double var24 = var10000;

            label77: {
               try {
                  var35 = var24;
                  if (var2 >= (long)Constants.cl<"c",25664>() || var21 != 0) {
                     break label77;
                  }

                  double var38;
                  var10000 = (var38 = var24 - c<"ð">(new Object[]{var9}, (long)Constants.cl<"c",25665>(), var2)) == 0.0 ? 0 : (var38 < 0.0 ? -1 : 1);
                  if (var2 >= (long)Constants.cl<"c",25666>()) {
                     continue;
                  }

                  if (var10000 > 0) {
                     continue label92;
                  }
               } catch (2Q var31) {
                  throw a(var31);
               }

               var35 = var24 + c<"ú">(var23, new Object[]{var17}, (long)Constants.cl<"c",25667>(), var2);
            }

            label69: {
               label98: {
                  label67: {
                     label66: {
                        try {
                           double var39;
                           var10000 = (var39 = var35 - (double)Constants.cd<"c",1972>()) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
                           if (var21 != 0) {
                              break label67;
                           }

                           if (var10000 >= 0) {
                              break label66;
                           }
                        } catch (2Q var30) {
                           throw a(var30);
                        }

                        if (var2 < (long)Constants.cl<"c",25668>()) {
                           continue label92;
                        }
                     }

                     try {
                        var37 = var23;
                        if (var21 != 0) {
                           break label98;
                        }

                        var10000 = var23 instanceof 8b;
                     } catch (2Q var29) {
                        throw a(var29);
                     }
                  }

                  if (var10000 == 0) {
                     break label69;
                  }

                  var37 = var23;
               }

               8b var26 = (8b)var37;
               double var27 = c<"ú">(var26, new Object[]{var19}, (long)Constants.cl<"c",25669>(), var2)
                     + c<"C">(var26, (long)Constants.cl<"c",25670>(), var2)
                     + c<"ú">(var26, new Object[]{var13}, (long)Constants.cl<"c",25671>(), var2)
                  + (double)Constants.cd<"c",1973>();
               double var10002 = c<"ú">(var26, new Object[]{var11}, (long)Constants.cl<"c",25672>(), var2)
                  + c<"C">(var26, (long)Constants.cl<"c",25673>(), var2);
               Object[] var10007 = new Object[]{null, null, null, null, c<"C">(var26, (long)Constants.cl<"c",25674>(), var2)};
               var10007[3] = var27;
               var10007[2] = var7;
               var10007[1] = var10002;
               var10007[0] = var4;
               c<"ú">(this, var10007, (long)Constants.cl<"c",25675>(), var2);
            }

            var10000 = var21;
            if (var2 < (long)Constants.cl<"c",25676>()) {
               if (var21 != 0) {
                  return;
               }
               continue label92;
            }
         }

         return;
      }
   }

   private void _/* $VF was: 4*/(Object[] var1) {
      3h var2 = (3h)var1[0];
      float var9 = (Float)var1[4];
      long var5 = (Long)var1[2];
      double var7 = (Double)var1[3];
      double var3 = (Double)var1[1];
      var5 = a ^ var5;
      long var10 = (var5 ^ (long)Constants.cl<"c",25677>()) & (long)Constants.cl<"c",25678>();
      double var12 = (double)Constants.cd<"c",1974>() + (double)Constants.cd<"c",1975>() * var9;
      2l var10001 = c<"ì">((long)Constants.cl<"c",25679>(), var5);
      Object[] var10007 = new Object[]{null, null, null, null, var12 + (double)Constants.cd<"c",1976>()};
      var10007[3] = var7;
      var10007[2] = var10;
      var10007[1] = var3;
      var10007[0] = var10001;
      c<"ú">(var2, var10007, (long)Constants.cl<"c",25680>(), var5);
      var10001 = c<"ì">((long)Constants.cl<"c",25681>(), var5);
      var10007 = new Object[]{null, null, null, null, var12};
      var10007[3] = var7;
      var10007[2] = var10;
      var10007[1] = var3;
      var10007[0] = var10001;
      c<"ú">(var2, var10007, (long)Constants.cl<"c",25682>(), var5);
      var10001 = c<"ì">((long)Constants.cl<"c",25683>(), var5);
      double var10004 = var7 - var12 * (double)Constants.cd<"c",1977>();
      var10007 = new Object[]{null, null, null, null, var12 * (double)Constants.cd<"c",1978>()};
      var10007[3] = var10004;
      var10007[2] = var10;
      var10007[1] = var3;
      var10007[0] = var10001;
      c<"ú">(var2, var10007, (long)Constants.cl<"c",25684>(), var5);
   }

   public void _x/* $VF was: 3x*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      boolean var4 = 7();
      Iterator var5 = c<"ú">(
         c<"C">(c<"C">(this, (long)Constants.cl<"c",25685>(), var2), (long)Constants.cl<"c",25686>(), var2), (long)Constants.cl<"c",25687>(), var2
      );

      while (c<"ú">(var5, (long)Constants.cl<"c",25688>(), var2)) {
         5M var6 = (5M)c<"ú">(var5, (long)Constants.cl<"c",25689>(), var2);
         c<"V">(var6, (boolean)a<"m">((int)Constants.ci<"c",2822>(), (long)Constants.cl<"c",25690>() ^ var2), (long)Constants.cl<"c",25691>(), var2);
         if (!var4) {
            break;
         }
      }
   }

   public void _/* $VF was: 1*/(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_11908
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/5M.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25692 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25693 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25694 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25695 ]
      // 02d: land
      // 02e: lstore 7
      // 030: pop2
      // 031: invokestatic dev/krypton/5M.7 ()Z
      // 034: istore 9
      // 036: aload 0
      // 037: iload 9
      // 039: ifeq 057
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25696 ]
      // 03f: lload 3
      // 040: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ifeq 06f
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04e: athrow
      // 04f: aload 0
      // 050: goto 057
      // 053: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 056: athrow
      // 057: iload 9
      // 059: ifeq 075
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25697 ]
      // 05f: lload 3
      // 060: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ifne 074
      // 068: goto 06f
      // 06b: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06e: athrow
      // 06f: return
      // 070: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 073: athrow
      // 074: aload 0
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25698 ]
      // 078: lload 3
      // 079: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25699 ]
      // 081: lload 3
      // 082: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: astore 10
      // 089: aload 10
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25700 ]
      // 08e: lload 3
      // 08f: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ifeq 10d
      // 097: aload 10
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25701 ]
      // 09c: lload 3
      // 09d: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: checkcast dev/krypton/0L
      // 0a5: astore 11
      // 0a7: aload 11
      // 0a9: iload 9
      // 0ab: ifeq 0ea
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25702 ]
      // 0b1: lload 3
      // 0b2: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4q; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: lload 5
      // 0b9: bipush 1
      // 0ba: anewarray 4
      // 0bd: dup_x2
      // 0be: dup_x2
      // 0bf: pop
      // 0c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c3: bipush 0
      // 0c4: swap
      // 0c5: aastore
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25703 ]
      // 0c9: lload 3
      // 0ca: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: lload 3
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25704 ]
      // 0d3: lcmp
      // 0d4: ifge 10a
      // 0d7: ifeq 108
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: aload 11
      // 0e3: goto 0ea
      // 0e6: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e9: athrow
      // 0ea: lload 7
      // 0ec: aload 2
      // 0ed: bipush 2
      // 0ee: anewarray 4
      // 0f1: dup_x1
      // 0f2: swap
      // 0f3: bipush 1
      // 0f4: swap
      // 0f5: aastore
      // 0f6: dup_x2
      // 0f7: dup_x2
      // 0f8: pop
      // 0f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fc: bipush 0
      // 0fd: swap
      // 0fe: aastore
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25705 ]
      // 102: lload 3
      // 103: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: iload 9
      // 10a: ifne 089
      // 10d: return
   }

   public void _/* $VF was: 6*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 7
      // 00c: dup
      // 00d: bipush 1
      // 00e: aaload
      // 00f: checkcast net/minecraft/class_11909
      // 012: astore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Double
      // 019: invokevirtual java/lang/Double.doubleValue ()D
      // 01c: dstore 5
      // 01e: dup
      // 01f: bipush 0
      // 020: aaload
      // 021: checkcast java/lang/Long
      // 024: invokevirtual java/lang/Long.longValue ()J
      // 027: lstore 3
      // 028: pop
      // 029: getstatic dev/krypton/5M.a J
      // 02c: lload 3
      // 02d: lxor
      // 02e: lstore 3
      // 02f: lload 3
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25706 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25707 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25708 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25709 ]
      // 043: land
      // 044: lstore 11
      // 046: pop2
      // 047: invokestatic dev/krypton/5M.4 ()Z
      // 04a: istore 13
      // 04c: aload 0
      // 04d: iload 13
      // 04f: ifne 06b
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25710 ]
      // 055: lload 3
      // 056: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ifne 06a
      // 05e: goto 065
      // 061: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 064: athrow
      // 065: return
      // 066: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 069: athrow
      // 06a: aload 0
      // 06b: iload 13
      // 06d: ifne 08b
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25711 ]
      // 073: lload 3
      // 074: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ifeq 139
      // 07c: goto 083
      // 07f: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 082: athrow
      // 083: aload 0
      // 084: goto 08b
      // 087: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25712 ]
      // 08e: lload 3
      // 08f: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25713 ]
      // 097: lload 3
      // 098: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: astore 14
      // 09f: aload 14
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25714 ]
      // 0a4: lload 3
      // 0a5: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ifeq 139
      // 0ad: aload 14
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25715 ]
      // 0b2: lload 3
      // 0b3: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: checkcast dev/krypton/0L
      // 0bb: astore 15
      // 0bd: aload 15
      // 0bf: iload 13
      // 0c1: ifne 100
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25716 ]
      // 0c7: lload 3
      // 0c8: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4q; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: lload 9
      // 0cf: bipush 1
      // 0d0: anewarray 4
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25717 ]
      // 0df: lload 3
      // 0e0: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25718 ]
      // 0e8: lload 3
      // 0e9: lcmp
      // 0ea: iflt 136
      // 0ed: ifeq 134
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: aload 15
      // 0f9: goto 100
      // 0fc: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ff: athrow
      // 100: aload 2
      // 101: dload 5
      // 103: dload 7
      // 105: lload 11
      // 107: bipush 4
      // 108: anewarray 4
      // 10b: dup_x2
      // 10c: dup_x2
      // 10d: pop
      // 10e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 111: bipush 3
      // 112: swap
      // 113: aastore
      // 114: dup_x2
      // 115: dup_x2
      // 116: pop
      // 117: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11a: bipush 2
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 123: bipush 1
      // 124: swap
      // 125: aastore
      // 126: dup_x1
      // 127: swap
      // 128: bipush 0
      // 129: swap
      // 12a: aastore
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25719 ]
      // 12e: lload 3
      // 12f: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: iload 13
      // 136: ifeq 09f
      // 139: return
   }

   public void _/* $VF was: 0*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast net/minecraft/class_11909
      // 01c: astore 3
      // 01d: pop
      // 01e: getstatic dev/krypton/5M.a J
      // 021: lload 4
      // 023: lxor
      // 024: lstore 4
      // 026: lload 4
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25720 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25721 ]
      // 030: land
      // 031: dup2
      // 032: bipush 32
      // 034: lushr
      // 035: lstore 6
      // 037: dup2
      // 038: bipush 32
      // 03a: lshl
      // 03b: bipush 32
      // 03d: lushr
      // 03e: l2i
      // 03f: istore 8
      // 041: pop2
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25722 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25723 ]
      // 04a: land
      // 04b: lstore 9
      // 04d: dup2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25724 ]
      // 051: lxor
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25725 ]
      // 055: land
      // 056: lstore 11
      // 058: dup2
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25726 ]
      // 05c: lxor
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25727 ]
      // 060: land
      // 061: lstore 13
      // 063: dup2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25728 ]
      // 067: lxor
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25729 ]
      // 06b: land
      // 06c: lstore 15
      // 06e: dup2
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25730 ]
      // 072: lxor
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25731 ]
      // 076: land
      // 077: lstore 17
      // 079: dup2
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25732 ]
      // 07d: lxor
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25733 ]
      // 081: land
      // 082: lstore 19
      // 084: dup2
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25734 ]
      // 088: lxor
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25735 ]
      // 08c: land
      // 08d: lstore 21
      // 08f: dup2
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25736 ]
      // 093: lxor
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25737 ]
      // 097: land
      // 098: lstore 23
      // 09a: dup2
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25738 ]
      // 09e: lxor
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25739 ]
      // 0a2: land
      // 0a3: lstore 25
      // 0a5: dup2
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25740 ]
      // 0a9: lxor
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25741 ]
      // 0ad: land
      // 0ae: lstore 27
      // 0b0: dup2
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25742 ]
      // 0b4: lxor
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25743 ]
      // 0b8: land
      // 0b9: lstore 29
      // 0bb: pop2
      // 0bc: invokestatic dev/krypton/5M.4 ()Z
      // 0bf: istore 31
      // 0c1: aload 0
      // 0c2: iload 31
      // 0c4: ifne 0e1
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25744 ]
      // 0ca: lload 4
      // 0cc: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifne 0e0
      // 0d4: goto 0db
      // 0d7: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0da: athrow
      // 0db: return
      // 0dc: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: iload 31
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25745 ]
      // 0e6: lload 4
      // 0e8: lcmp
      // 0e9: iflt 5d5
      // 0ec: ifne 5d3
      // 0ef: aload 3
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25746 ]
      // 0f3: lload 4
      // 0f5: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 3
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25747 ]
      // 0fe: lload 4
      // 100: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: lload 19
      // 107: dup2_x2
      // 108: pop2
      // 109: bipush 3
      // 10a: anewarray 4
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 113: bipush 2
      // 114: swap
      // 115: aastore
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11c: bipush 1
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25748 ]
      // 12b: lload 4
      // 12d: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifeq 5d2
      // 135: goto 13c
      // 138: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13b: athrow
      // 13c: aload 0
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25749 ]
      // 140: lload 4
      // 142: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: astore 33
      // 149: aload 33
      // 14b: instanceof dev/krypton/5g
      // 14e: iload 31
      // 150: ifne 213
      // 153: ifeq 1f3
      // 156: goto 15d
      // 159: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15c: athrow
      // 15d: aload 33
      // 15f: checkcast dev/krypton/5g
      // 162: astore 32
      // 164: aload 0
      // 165: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2823 ]
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25750 ]
      // 16b: lload 4
      // 16d: lxor
      // 16e: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25751 ]
      // 176: lload 4
      // 178: invokedynamic V (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: aload 3
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25752 ]
      // 181: lload 4
      // 183: lcmp
      // 184: ifle 1a8
      // 187: iload 31
      // 189: ifne 1a8
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25753 ]
      // 18f: lload 4
      // 191: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ifeq 1b6
      // 199: goto 1a0
      // 19c: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19f: athrow
      // 1a0: aload 3
      // 1a1: goto 1a8
      // 1a4: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a7: athrow
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25754 ]
      // 1ab: lload 4
      // 1ad: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: bipush 1
      // 1b3: if_icmpne 1f2
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25755 ]
      // 1b9: lload 4
      // 1bb: invokedynamic ì (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: new dev/krypton/3B
      // 1c3: dup
      // 1c4: lload 6
      // 1c6: iload 8
      // 1c8: aload 32
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25756 ]
      // 1cd: lload 4
      // 1cf: invokedynamic ì (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25757 ]
      // 1d7: lload 4
      // 1d9: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: invokespecial dev/krypton/3B.<init> (JILdev/krypton/5g;Lnet/minecraft/class_437;)V
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25758 ]
      // 1e4: lload 4
      // 1e6: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: goto 1f2
      // 1ee: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f1: athrow
      // 1f2: return
      // 1f3: aload 3
      // 1f4: lload 4
      // 1f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25759 ]
      // 1f9: lcmp
      // 1fa: ifge 4ef
      // 1fd: iload 31
      // 1ff: ifne 4ef
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25760 ]
      // 205: lload 4
      // 207: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: goto 213
      // 20f: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 212: athrow
      // 213: ifne 4ee
      // 216: aload 0
      // 217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25761 ]
      // 21a: lload 4
      // 21c: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: lload 11
      // 223: bipush 1
      // 224: anewarray 4
      // 227: dup_x2
      // 228: dup_x2
      // 229: pop
      // 22a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22d: bipush 0
      // 22e: swap
      // 22f: aastore
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25762 ]
      // 233: lload 4
      // 235: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: i2d
      // 23b: aload 0
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25763 ]
      // 23f: lload 4
      // 241: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: lload 13
      // 248: bipush 1
      // 249: anewarray 4
      // 24c: dup_x2
      // 24d: dup_x2
      // 24e: pop
      // 24f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 252: bipush 0
      // 253: swap
      // 254: aastore
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25764 ]
      // 258: lload 4
      // 25a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: i2d
      // 260: bipush 2
      // 261: anewarray 4
      // 264: dup_x2
      // 265: dup_x2
      // 266: pop
      // 267: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26a: bipush 1
      // 26b: swap
      // 26c: aastore
      // 26d: dup_x2
      // 26e: dup_x2
      // 26f: pop
      // 270: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 273: bipush 0
      // 274: swap
      // 275: aastore
      // 276: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25765 ]
      // 279: lload 4
      // 27b: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: dstore 32
      // 282: aload 0
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25766 ]
      // 286: lload 4
      // 288: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: lload 27
      // 28f: bipush 1
      // 290: anewarray 4
      // 293: dup_x2
      // 294: dup_x2
      // 295: pop
      // 296: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 299: bipush 0
      // 29a: swap
      // 29b: aastore
      // 29c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25767 ]
      // 29f: lload 4
      // 2a1: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: aload 0
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25768 ]
      // 2aa: lload 4
      // 2ac: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: iadd
      // 2b2: i2d
      // 2b3: aload 0
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25769 ]
      // 2b7: lload 4
      // 2b9: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: lload 9
      // 2c0: bipush 1
      // 2c1: anewarray 4
      // 2c4: dup_x2
      // 2c5: dup_x2
      // 2c6: pop
      // 2c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ca: bipush 0
      // 2cb: swap
      // 2cc: aastore
      // 2cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25770 ]
      // 2d0: lload 4
      // 2d2: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: i2d
      // 2d8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1979 ]
      // 2db: ddiv
      // 2dc: dadd
      // 2dd: dstore 34
      // 2df: aload 3
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25771 ]
      // 2e3: lload 4
      // 2e5: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: aload 3
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25772 ]
      // 2ee: lload 4
      // 2f0: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: dload 32
      // 2f7: dload 34
      // 2f9: lload 29
      // 2fb: bipush 5
      // 2fc: anewarray 4
      // 2ff: dup_x2
      // 300: dup_x2
      // 301: pop
      // 302: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 305: bipush 4
      // 306: swap
      // 307: aastore
      // 308: dup_x2
      // 309: dup_x2
      // 30a: pop
      // 30b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30e: bipush 3
      // 30f: swap
      // 310: aastore
      // 311: dup_x2
      // 312: dup_x2
      // 313: pop
      // 314: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 317: bipush 2
      // 318: swap
      // 319: aastore
      // 31a: dup_x2
      // 31b: dup_x2
      // 31c: pop
      // 31d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 320: bipush 1
      // 321: swap
      // 322: aastore
      // 323: dup_x2
      // 324: dup_x2
      // 325: pop
      // 326: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 329: bipush 0
      // 32a: swap
      // 32b: aastore
      // 32c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25773 ]
      // 32f: lload 4
      // 331: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25774 ]
      // 339: lload 4
      // 33b: lcmp
      // 33c: ifle 3bf
      // 33f: iload 31
      // 341: ifne 3bf
      // 344: ifeq 37e
      // 347: goto 34e
      // 34a: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34d: athrow
      // 34e: aload 0
      // 34f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25775 ]
      // 352: lload 4
      // 354: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: lload 17
      // 35b: bipush 1
      // 35c: anewarray 4
      // 35f: dup_x2
      // 360: dup_x2
      // 361: pop
      // 362: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 365: bipush 0
      // 366: swap
      // 367: aastore
      // 368: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25776 ]
      // 36b: lload 4
      // 36d: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: iload 31
      // 374: ifeq 4eb
      // 377: goto 37e
      // 37a: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37d: athrow
      // 37e: aload 0
      // 37f: iload 31
      // 381: ifne 4c8
      // 384: goto 38b
      // 387: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38a: athrow
      // 38b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25777 ]
      // 38e: lload 4
      // 390: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: lload 21
      // 397: bipush 1
      // 398: anewarray 4
      // 39b: dup_x2
      // 39c: dup_x2
      // 39d: pop
      // 39e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3a1: bipush 0
      // 3a2: swap
      // 3a3: aastore
      // 3a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25778 ]
      // 3a7: lload 4
      // 3a9: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25779 ]
      // 3b1: lload 4
      // 3b3: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: goto 3bf
      // 3bb: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3be: athrow
      // 3bf: ifne 4c0
      // 3c2: aload 3
      // 3c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25780 ]
      // 3c6: lload 4
      // 3c8: invokedynamic ú (Ljava/lang/Object;JJ)D bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: aload 0
      // 3ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25781 ]
      // 3d1: lload 4
      // 3d3: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: lload 11
      // 3da: bipush 1
      // 3db: anewarray 4
      // 3de: dup_x2
      // 3df: dup_x2
      // 3e0: pop
      // 3e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e4: bipush 0
      // 3e5: swap
      // 3e6: aastore
      // 3e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25782 ]
      // 3ea: lload 4
      // 3ec: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: aload 0
      // 3f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25783 ]
      // 3f5: lload 4
      // 3f7: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: lload 13
      // 3fe: bipush 1
      // 3ff: anewarray 4
      // 402: dup_x2
      // 403: dup_x2
      // 404: pop
      // 405: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 408: bipush 0
      // 409: swap
      // 40a: aastore
      // 40b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25784 ]
      // 40e: lload 4
      // 410: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: iadd
      // 416: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2824 ]
      // 419: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25785 ]
      // 41c: lload 4
      // 41e: lxor
      // 41f: invokedynamic m (IJ)I bsm=dev/krypton/5M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: isub
      // 425: i2d
      // 426: dcmpl
      // 427: lload 4
      // 429: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25786 ]
      // 42c: lcmp
      // 42d: ifge 46d
      // 430: iload 31
      // 432: ifne 46d
      // 435: goto 43c
      // 438: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43b: athrow
      // 43c: ifle 4c0
      // 43f: goto 446
      // 442: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 445: athrow
      // 446: aload 0
      // 447: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25787 ]
      // 44a: lload 4
      // 44c: lcmp
      // 44d: ifle 492
      // 450: iload 31
      // 452: ifne 492
      // 455: goto 45c
      // 458: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45b: athrow
      // 45c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25788 ]
      // 45f: lload 4
      // 461: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: goto 46d
      // 469: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46c: athrow
      // 46d: ifne 491
      // 470: aload 0
      // 471: lload 23
      // 473: bipush 1
      // 474: anewarray 4
      // 477: dup_x2
      // 478: dup_x2
      // 479: pop
      // 47a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47d: bipush 0
      // 47e: swap
      // 47f: aastore
      // 480: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25789 ]
      // 483: lload 4
      // 485: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: goto 491
      // 48d: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 490: athrow
      // 491: aload 0
      // 492: aload 0
      // 493: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25790 ]
      // 496: lload 4
      // 498: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: iload 31
      // 49f: ifne 4ad
      // 4a2: ifne 4b0
      // 4a5: goto 4ac
      // 4a8: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4ab: athrow
      // 4ac: bipush 1
      // 4ad: goto 4b1
      // 4b0: bipush 0
      // 4b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25791 ]
      // 4b4: lload 4
      // 4b6: invokedynamic V (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: iload 31
      // 4bd: ifeq 4eb
      // 4c0: aload 0
      // 4c1: goto 4c8
      // 4c4: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c7: athrow
      // 4c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25792 ]
      // 4cb: lload 4
      // 4cd: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: lload 17
      // 4d4: bipush 1
      // 4d5: anewarray 4
      // 4d8: dup_x2
      // 4d9: dup_x2
      // 4da: pop
      // 4db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4de: bipush 0
      // 4df: swap
      // 4e0: aastore
      // 4e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25793 ]
      // 4e4: lload 4
      // 4e6: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4eb: goto 5d2
      // 4ee: aload 3
      // 4ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25794 ]
      // 4f2: lload 4
      // 4f4: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: iload 31
      // 4fb: lload 4
      // 4fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25795 ]
      // 500: lcmp
      // 501: ifge 508
      // 504: ifne 5e9
      // 507: bipush 1
      // 508: if_icmpne 5d2
      // 50b: goto 512
      // 50e: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 511: athrow
      // 512: aload 0
      // 513: lload 4
      // 515: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25796 ]
      // 518: lcmp
      // 519: ifgt 565
      // 51c: iload 31
      // 51e: ifne 565
      // 521: goto 528
      // 524: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 527: athrow
      // 528: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25797 ]
      // 52b: lload 4
      // 52d: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: lload 21
      // 534: bipush 1
      // 535: anewarray 4
      // 538: dup_x2
      // 539: dup_x2
      // 53a: pop
      // 53b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53e: bipush 0
      // 53f: swap
      // 540: aastore
      // 541: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25798 ]
      // 544: lload 4
      // 546: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25799 ]
      // 54e: lload 4
      // 550: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: ifeq 564
      // 558: goto 55f
      // 55b: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 55e: athrow
      // 55f: return
      // 560: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 563: athrow
      // 564: aload 0
      // 565: iload 31
      // 567: lload 4
      // 569: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25800 ]
      // 56c: lcmp
      // 56d: ifgt 5b4
      // 570: ifne 5a9
      // 573: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25801 ]
      // 576: lload 4
      // 578: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57d: ifne 5a8
      // 580: goto 587
      // 583: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 586: athrow
      // 587: aload 0
      // 588: lload 23
      // 58a: bipush 1
      // 58b: anewarray 4
      // 58e: dup_x2
      // 58f: dup_x2
      // 590: pop
      // 591: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 594: bipush 0
      // 595: swap
      // 596: aastore
      // 597: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25802 ]
      // 59a: lload 4
      // 59c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a1: goto 5a8
      // 5a4: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a7: athrow
      // 5a8: aload 0
      // 5a9: aload 0
      // 5aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25803 ]
      // 5ad: lload 4
      // 5af: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b4: iload 31
      // 5b6: ifne 5c4
      // 5b9: ifne 5c7
      // 5bc: goto 5c3
      // 5bf: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5c2: athrow
      // 5c3: bipush 1
      // 5c4: goto 5c8
      // 5c7: bipush 0
      // 5c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25804 ]
      // 5cb: lload 4
      // 5cd: invokedynamic V (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d2: aload 0
      // 5d3: iload 31
      // 5d5: ifne 5ed
      // 5d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25805 ]
      // 5db: lload 4
      // 5dd: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e2: goto 5e9
      // 5e5: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e8: athrow
      // 5e9: ifeq 696
      // 5ec: aload 0
      // 5ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25806 ]
      // 5f0: lload 4
      // 5f2: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25807 ]
      // 5fa: lload 4
      // 5fc: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 601: astore 32
      // 603: aload 32
      // 605: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25808 ]
      // 608: lload 4
      // 60a: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: ifeq 696
      // 612: aload 32
      // 614: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25809 ]
      // 617: lload 4
      // 619: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61e: checkcast dev/krypton/0L
      // 621: astore 33
      // 623: aload 33
      // 625: iload 31
      // 627: ifne 669
      // 62a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25810 ]
      // 62d: lload 4
      // 62f: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4q; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: lload 15
      // 636: bipush 1
      // 637: anewarray 4
      // 63a: dup_x2
      // 63b: dup_x2
      // 63c: pop
      // 63d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 640: bipush 0
      // 641: swap
      // 642: aastore
      // 643: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25811 ]
      // 646: lload 4
      // 648: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25812 ]
      // 650: lload 4
      // 652: lcmp
      // 653: ifle 693
      // 656: ifeq 691
      // 659: goto 660
      // 65c: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65f: athrow
      // 660: aload 33
      // 662: goto 669
      // 665: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 668: athrow
      // 669: lload 25
      // 66b: aload 3
      // 66c: iload 2
      // 66d: bipush 3
      // 66e: anewarray 4
      // 671: dup_x1
      // 672: swap
      // 673: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 676: bipush 2
      // 677: swap
      // 678: aastore
      // 679: dup_x1
      // 67a: swap
      // 67b: bipush 1
      // 67c: swap
      // 67d: aastore
      // 67e: dup_x2
      // 67f: dup_x2
      // 680: pop
      // 681: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 684: bipush 0
      // 685: swap
      // 686: aastore
      // 687: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25813 ]
      // 68a: lload 4
      // 68c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 691: iload 31
      // 693: ifeq 603
      // 696: return
   }

   public void _G/* $VF was: 3G*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5M.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25814 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25815 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25816 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25817 ]
      // 26: land
      // 27: lstore 6
      // 29: pop2
      // 2a: aload 0
      // 2b: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14769 ]
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25818 ]
      // 31: lload 2
      // 32: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: invokestatic dev/krypton/5M.7 ()Z
      // 3a: aload 0
      // 3b: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14770 ]
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25819 ]
      // 41: lload 2
      // 42: invokedynamic V (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: istore 8
      // 49: aload 0
      // 4a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 315 ]
      // 4d: iload 8
      // 4f: ifeq 92
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25820 ]
      // 55: lload 2
      // 56: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: aload 0
      // 5c: aload 0
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25821 ]
      // 60: lload 2
      // 61: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/5u; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: lload 4
      // 68: bipush 1
      // 69: anewarray 4
      // 6c: dup_x2
      // 6d: dup_x2
      // 6e: pop
      // 6f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 72: bipush 0
      // 73: swap
      // 74: aastore
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25822 ]
      // 78: lload 2
      // 79: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: ifeq 95
      // 81: goto 88
      // 84: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87: athrow
      // 88: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 316 ]
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: goto 98
      // 95: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 317 ]
      // 98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25823 ]
      // 9b: lload 2
      // 9c: invokedynamic V (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: aload 0
      // a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25824 ]
      // a5: lload 2
      // a6: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25825 ]
      // ae: lload 2
      // af: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: astore 9
      // b6: aload 9
      // b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25826 ]
      // bb: lload 2
      // bc: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: ifeq f3
      // c4: aload 9
      // c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25827 ]
      // c9: lload 2
      // ca: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: checkcast dev/krypton/0L
      // d2: astore 10
      // d4: iload 8
      // d6: aload 10
      // d8: lload 6
      // da: bipush 1
      // db: anewarray 4
      // de: dup_x2
      // df: dup_x2
      // e0: pop
      // e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // e4: bipush 0
      // e5: swap
      // e6: aastore
      // e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25828 ]
      // ea: lload 2
      // eb: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f0: ifne b6
      // f3: return
   }

   public void _/* $VF was: 2*/(Object[] param1) {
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
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_11909
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/5M.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25829 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25830 ]
      // 23: land
      // 24: lstore 5
      // 26: dup2
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25831 ]
      // 2a: lxor
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25832 ]
      // 2e: land
      // 2f: lstore 7
      // 31: pop2
      // 32: invokestatic dev/krypton/5M.7 ()Z
      // 35: istore 9
      // 37: aload 0
      // 38: iload 9
      // 3a: ifeq 56
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25833 ]
      // 40: lload 2
      // 41: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ifne 55
      // 49: goto 50
      // 4c: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: return
      // 51: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 54: athrow
      // 55: aload 0
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25834 ]
      // 59: lload 2
      // 5a: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25835 ]
      // 62: lload 2
      // 63: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: astore 10
      // 6a: aload 10
      // 6c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25836 ]
      // 6f: lload 2
      // 70: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ifeq ef
      // 78: aload 10
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25837 ]
      // 7d: lload 2
      // 7e: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: checkcast dev/krypton/0L
      // 86: astore 11
      // 88: aload 11
      // 8a: iload 9
      // 8c: ifeq cb
      // 8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25838 ]
      // 92: lload 2
      // 93: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4q; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: lload 7
      // 9a: bipush 1
      // 9b: anewarray 4
      // 9e: dup_x2
      // 9f: dup_x2
      // a0: pop
      // a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a4: bipush 0
      // a5: swap
      // a6: aastore
      // a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25839 ]
      // aa: lload 2
      // ab: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: lload 2
      // b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25840 ]
      // b4: lcmp
      // b5: ifge ec
      // b8: ifeq ea
      // bb: goto c2
      // be: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // c1: athrow
      // c2: aload 11
      // c4: goto cb
      // c7: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ca: athrow
      // cb: lload 5
      // cd: aload 4
      // cf: bipush 2
      // d0: anewarray 4
      // d3: dup_x1
      // d4: swap
      // d5: bipush 1
      // d6: swap
      // d7: aastore
      // d8: dup_x2
      // d9: dup_x2
      // da: pop
      // db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // de: bipush 0
      // df: swap
      // e0: aastore
      // e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25841 ]
      // e4: lload 2
      // e5: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ea: iload 9
      // ec: ifne 6a
      // ef: return
   }

   public boolean _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 6
      // 021: pop
      // 022: getstatic dev/krypton/5M.a J
      // 025: lload 4
      // 027: lxor
      // 028: lstore 4
      // 02a: lload 4
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25842 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25843 ]
      // 034: land
      // 035: lstore 8
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25844 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25845 ]
      // 03f: land
      // 040: lstore 10
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25846 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25847 ]
      // 04a: land
      // 04b: lstore 12
      // 04d: dup2
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25848 ]
      // 051: lxor
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25849 ]
      // 055: land
      // 056: lstore 14
      // 058: pop2
      // 059: invokestatic dev/krypton/5M.4 ()Z
      // 05c: istore 16
      // 05e: dload 2
      // 05f: aload 0
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25850 ]
      // 063: lload 4
      // 065: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: lload 10
      // 06c: bipush 1
      // 06d: anewarray 4
      // 070: dup_x2
      // 071: dup_x2
      // 072: pop
      // 073: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25851 ]
      // 07c: lload 4
      // 07e: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: i2d
      // 084: iload 16
      // 086: ifne 0fb
      // 089: dcmpl
      // 08a: ifle 1c5
      // 08d: goto 094
      // 090: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: dload 2
      // 095: aload 0
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25852 ]
      // 099: lload 4
      // 09b: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25853 ]
      // 0a3: lload 4
      // 0a5: lcmp
      // 0a6: iflt 128
      // 0a9: iload 16
      // 0ab: ifne 128
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b4: athrow
      // 0b5: lload 10
      // 0b7: bipush 1
      // 0b8: anewarray 4
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25854 ]
      // 0c7: lload 4
      // 0c9: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: aload 0
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25855 ]
      // 0d2: lload 4
      // 0d4: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: lload 12
      // 0db: bipush 1
      // 0dc: anewarray 4
      // 0df: dup_x2
      // 0e0: dup_x2
      // 0e1: pop
      // 0e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e5: bipush 0
      // 0e6: swap
      // 0e7: aastore
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25856 ]
      // 0eb: lload 4
      // 0ed: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: iadd
      // 0f3: i2d
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: dcmpg
      // 0fc: ifge 1c5
      // 0ff: dload 6
      // 101: aload 0
      // 102: lload 4
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25857 ]
      // 107: lcmp
      // 108: ifge 15c
      // 10b: iload 16
      // 10d: ifne 15c
      // 110: goto 117
      // 113: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 116: athrow
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25858 ]
      // 11a: lload 4
      // 11c: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: goto 128
      // 124: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 127: athrow
      // 128: lload 14
      // 12a: bipush 1
      // 12b: anewarray 4
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25859 ]
      // 13a: lload 4
      // 13c: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aload 0
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25860 ]
      // 145: lload 4
      // 147: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: iadd
      // 14d: i2d
      // 14e: dcmpl
      // 14f: ifle 1c5
      // 152: dload 6
      // 154: aload 0
      // 155: goto 15c
      // 158: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15b: athrow
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25861 ]
      // 15f: lload 4
      // 161: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: lload 14
      // 168: bipush 1
      // 169: anewarray 4
      // 16c: dup_x2
      // 16d: dup_x2
      // 16e: pop
      // 16f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 172: bipush 0
      // 173: swap
      // 174: aastore
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25862 ]
      // 178: lload 4
      // 17a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: aload 0
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25863 ]
      // 183: lload 4
      // 185: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: iadd
      // 18b: aload 0
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25864 ]
      // 18f: lload 4
      // 191: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/7z; bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: lload 8
      // 198: bipush 1
      // 199: anewarray 4
      // 19c: dup_x2
      // 19d: dup_x2
      // 19e: pop
      // 19f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a2: bipush 0
      // 1a3: swap
      // 1a4: aastore
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25865 ]
      // 1a8: lload 4
      // 1aa: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: iadd
      // 1b0: i2d
      // 1b1: dcmpg
      // 1b2: iload 16
      // 1b4: ifne 1c2
      // 1b7: ifge 1c5
      // 1ba: goto 1c1
      // 1bd: invokestatic dev/krypton/5M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c0: athrow
      // 1c1: bipush 1
      // 1c2: goto 1c6
      // 1c5: bipush 0
      // 1c6: ireturn
   }

   static {
      long var25 = a ^ 2888653557274L;
      long var27 = (var25 ^ 81125441351085902L) & -1277000086749062182L;
      long var29 = (var25 ^ -8873769164966411783L) & 6351545864698199551L;
      a();
      if (!7()) {
         8(true);
      }

      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var25 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var24 = var22.doFinal("áê)(uå#\u0088.\u0088N\u0000såË«}÷¬\u001d\u001cXåÒK\u0017T@^Ä8Ô".getBytes("ISO-8859-1"));
      String var40 = a(var24).intern();
      int var10001 = -1;
      b = var40;
      e = new HashMap(13);
      Cipher var11;
      var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var25 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[35];
      int var14 = 0;
      String var15 = "\u001cÛ\u0087@#ý$P©ç \u0092÷\u0089\\\u000b\u0010\u001d\u001f\u009eqm£\u0003Ñ\u0084\u0013\u0093Ý\u0090iÛÎn\u0099\u0017\u008fÉýi6H§\u000f\u008c\u0088Éx\u0014!Ï\u0086îó¾H¸J\u008bcMb,n\u000býÑâ\u0085K?n-ðop÷=Ì'*1\u0014I\tåùLFÁ|jº\u008cU\u009b|\u0087éÓk¨m®ý$\\ gFÏ¼fñ1Ë\r¹\u00ad#¨¹©æxg\u0016i\u0093Ù?\u0004\u0015O:øèÅªr\u007f\u0098åÕ÷|\u009b\u0002aç´\u0011W¬:&]Ë) v×úºä\u0088$\u0017Ã\u009d`\u00906q¸\fÉ¦ö2KUÈË_\u0081/¹\u008b\u0087Ö\u000e;òÕ\u0005â\u009a\u001a\u0096÷3\u0080\u008e\u0005î«Å±\u008dó¡Á\u0082Â\u0093Þ;ºtÅÃR¡\f1áGCS}NsÖÝ\u0081É\u0000vÉí#æ\nÞý\u0011~\u0098=Ê¥\u008d\u0011wæåEÎÝ³POÃ";
      int var16 = "\u001cÛ\u0087@#ý$P©ç \u0092÷\u0089\\\u000b\u0010\u001d\u001f\u009eqm£\u0003Ñ\u0084\u0013\u0093Ý\u0090iÛÎn\u0099\u0017\u008fÉýi6H§\u000f\u008c\u0088Éx\u0014!Ï\u0086îó¾H¸J\u008bcMb,n\u000býÑâ\u0085K?n-ðop÷=Ì'*1\u0014I\tåùLFÁ|jº\u008cU\u009b|\u0087éÓk¨m®ý$\\ gFÏ¼fñ1Ë\r¹\u00ad#¨¹©æxg\u0016i\u0093Ù?\u0004\u0015O:øèÅªr\u007f\u0098åÕ÷|\u009b\u0002aç´\u0011W¬:&]Ë) v×úºä\u0088$\u0017Ã\u009d`\u00906q¸\fÉ¦ö2KUÈË_\u0081/¹\u008b\u0087Ö\u000e;òÕ\u0005â\u009a\u001a\u0096÷3\u0080\u008e\u0005î«Å±\u008dó¡Á\u0082Â\u0093Þ;ºtÅÃR¡\f1áGCS}NsÖÝ\u0081É\u0000vÉí#æ\nÞý\u0011~\u0098=Ê¥\u008d\u0011wæåEÎÝ³POÃ"
         .length();
      byte var13 = 0;

      label51:
      while (true) {
         var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var33 = var17;
         var10001 = var14++;
         long var42 = (var18[0] & 255L) << 56
            | (var18[1] & 255L) << 48
            | (var18[2] & 255L) << 40
            | (var18[3] & 255L) << 32
            | (var18[4] & 255L) << 24
            | (var18[5] & 255L) << 16
            | (var18[6] & 255L) << 8
            | var18[7] & 255L;
         byte var46 = -1;

         while (true) {
            long var19 = var42;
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
            long var50 = (var21[0] & 255L) << 56
               | (var21[1] & 255L) << 48
               | (var21[2] & 255L) << 40
               | (var21[3] & 255L) << 32
               | (var21[4] & 255L) << 24
               | (var21[5] & 255L) << 16
               | (var21[6] & 255L) << 8
               | var21[7] & 255L;
            switch (var46) {
               case 0:
                  var33[var10001] = var50;
                  if (var13 >= var16) {
                     c = var17;
                     d = new Integer[35];
                     8j = a<"m">(15699, var25 ^ 6498396538495442632L);
                     8v = a<"m">(5419, var25 ^ 1038014014909298358L);
                     4 = a<"m">(32091, var25 ^ 7474360932997586647L);
                     0 = a<"m">(24717, var25 ^ 8455453734197609247L);
                     8m = a<"m">(4101, var25 ^ 441116733246845835L);
                     h = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0014\u0084\u0005\u0006Ô4h\u008d#myÒ¹`\r\u0006";
                     int var5 = "\u0014\u0084\u0005\u0006Ô4h\u008d#myÒ¹`\r\u0006".length();
                     byte var2 = 0;

                     do {
                        int var38 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var38, var2).getBytes("ISO-8859-1");
                        var38 = var3++;
                        long var8 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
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
                        var50 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var49 = -1;
                        var6[var38] = var50;
                     } while (var2 < var5);

                     f = var6;
                     g = new Long[2];
                     8O = new 2l(
                        a<"m">(13180, 4410127672508092659L ^ var25),
                        a<"m">(30957, 7885960026801331044L ^ var25),
                        var27,
                        a<"m">(28249, 9189785680704327116L ^ var25)
                     );
                     86 = new 2l(
                        a<"m">(21019, 4084413506487415187L ^ var25),
                        a<"m">(12301, 6935274384709653414L ^ var25),
                        var27,
                        a<"m">(12301, 6935274384709653414L ^ var25)
                     );
                     84 = new 2l(0, 0, 0, a<"m">(15780, 9138390735060770357L ^ var25), var29);
                     8r = new 2l(
                        a<"m">(30914, 1601734767211895624L ^ var25),
                        a<"m">(31726, 3282102646478755954L ^ var25),
                        a<"m">(31726, 3282102646478755954L ^ var25),
                        a<"m">(29115, 1415772152666837552L ^ var25),
                        var29
                     );
                     return;
                  }
                  break;
               default:
                  var33[var10001] = var50;
                  if (var13 < var16) {
                     continue label51;
                  }

                  var15 = "\u008b¿ÚB·,±=@\"¶©þÈõ\b";
                  var16 = "\u008b¿ÚB·,±=@\"¶©þÈõ\b".length();
                  var13 = 0;
            }

            byte var37 = var13;
            var13 += 8;
            var18 = var15.substring(var37, var13).getBytes("ISO-8859-1");
            var33 = var17;
            var10001 = var14++;
            var42 = (var18[0] & 255L) << 56
               | (var18[1] & 255L) << 48
               | (var18[2] & 255L) << 40
               | (var18[3] & 255L) << 32
               | (var18[4] & 255L) << 24
               | (var18[5] & 255L) << 16
               | (var18[6] & 255L) << 8
               | var18[7] & 255L;
            var46 = 0;
         }
      }
   }

   public static void _/* $VF was: 8*/(boolean var0) {
      85 = var0;
   }

   public static boolean _/* $VF was: 4*/() {
      return 85;
   }

   public static boolean _/* $VF was: 7*/() {
      boolean var0 = 4();
      return !var0;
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
         if ((var5 = (int)Constants.ci<"c",2825>() & var0[var4]) < 192) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",25866>()) ^ (int)Constants.ci<"c",2826>();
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
                  Cipher.getInstance((String)Constants.cs<"c",14771>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",14772>()),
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
            throw new RuntimeException((String)Constants.cs<"c",14773>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2827>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2828>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2829>()) << 8
            | var10[7] & (int)Constants.ci<"c",2830>();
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
            (String)Constants.cs<"c",14774>() + (String)Constants.cs<"c",14775>() + var1 + (String)Constants.cs<"c",14776>() + var2.toString(), var5
         );
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",25867>()) ^ (int)Constants.ci<"c",2831>();
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",14777>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",14778>()),
                  new IvParameterSpec(new byte[8])
               };
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",14779>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",25868>()) << 56
            | (var10[1] & (long)Constants.cl<"c",25869>()) << 48
            | (var10[2] & (long)Constants.cl<"c",25870>()) << 40
            | (var10[3] & (long)Constants.cl<"c",25871>()) << 32
            | (var10[4] & (long)Constants.cl<"c",25872>()) << 24
            | (var10[5] & (long)Constants.cl<"c",25873>()) << 16
            | (var10[6] & (long)Constants.cl<"c",25874>()) << 8
            | var10[7] & (long)Constants.cl<"c",25875>();
         g[var3] = var15;
      }

      return g[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",14780>() + (String)Constants.cs<"c",14781>() + var1 + (String)Constants.cs<"c",14782>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 27;
               case 1 -> 59;
               case 2 -> 57;
               case 3 -> 10;
               case 4 -> 21;
               case 5 -> 13;
               case 6 -> 12;
               case 7 -> 37;
               case 8 -> 30;
               case 9 -> 38;
               case 10 -> 24;
               case 11 -> 46;
               case 12 -> 51;
               case 13 -> 61;
               case 14 -> 25;
               case 15 -> 11;
               case 16 -> 33;
               case 17 -> 28;
               case 18 -> 44;
               case 19 -> 29;
               case 20 -> 63;
               case 21 -> 0;
               case 22 -> 26;
               case 23 -> 45;
               case 24 -> 60;
               case 25 -> 35;
               case 26 -> 40;
               case 27 -> 2;
               case 28 -> 50;
               case 29 -> 62;
               case 30 -> 20;
               case 31 -> 43;
               case 32 -> 16;
               case 33 -> 14;
               case 34 -> 23;
               case 35 -> 5;
               case 36 -> 31;
               case 37 -> 22;
               case 38 -> 42;
               case 39 -> 36;
               case 40 -> 4;
               case 41 -> 7;
               case 42 -> 49;
               case 43 -> 15;
               case 44 -> 48;
               case 45 -> 32;
               case 46 -> 9;
               case 47 -> 3;
               case 48 -> 39;
               case 49 -> 8;
               case 50 -> 19;
               case 51 -> 47;
               case 52 -> 53;
               case 53 -> 18;
               case 54 -> 55;
               case 55 -> 58;
               case 56 -> 1;
               case 57 -> 6;
               case 58 -> 34;
               case 59 -> 56;
               case 60 -> 17;
               case 61 -> 41;
               case 62 -> 54;
               default -> 52;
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

   private static void a() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",14783>();
      var10000[1] = (String)Constants.cs<"c",14784>();
      var10000[2] = (String)Constants.cs<"c",14785>();
      var10000[3] = (String)Constants.cs<"c",14786>();
      var10000[4] = boolean.class;
      j[4] = (String)Constants.cs<"c",14787>();
      var10000[5] = (String)Constants.cs<"c",14788>();
      var10000[6] = (String)Constants.cs<"c",14789>();
      var10000[7] = (String)Constants.cs<"c",14790>();
      var10000[8] = (String)Constants.cs<"c",14791>();
      var10000[9] = void.class;
      j[9] = (String)Constants.cs<"c",14792>();
      var10000[10] = (String)Constants.cs<"c",14793>();
      var10000[11] = (String)Constants.cs<"c",14794>();
      var10000[12] = (String)Constants.cs<"c",14795>();
      var10000[13] = int.class;
      j[13] = (String)Constants.cs<"c",14796>();
      var10000[14] = float.class;
      j[14] = (String)Constants.cs<"c",14797>();
      var10000[15] = (String)Constants.cs<"c",14798>();
      var10000[16] = (String)Constants.cs<"c",14799>();
      var10000[17] = (String)Constants.cs<"c",14800>();
      var10000[18] = (String)Constants.cs<"c",14801>();
      var10000[19] = (String)Constants.cs<"c",14802>();
      var10000[20] = (String)Constants.cs<"c",14803>();
      var10000[21] = (String)Constants.cs<"c",14804>();
      var10000[22] = (String)Constants.cs<"c",14805>();
      var10000[23] = (String)Constants.cs<"c",14806>();
      var10000[24] = (String)Constants.cs<"c",14807>();
      var10000[25] = long.class;
      j[25] = (String)Constants.cs<"c",14808>();
      var10000[26] = (String)Constants.cs<"c",14809>();
      var10000[27] = (String)Constants.cs<"c",14810>();
      var10000[28] = double.class;
      j[28] = (String)Constants.cs<"c",14811>();
      var10000[29] = (String)Constants.cs<"c",14812>();
      var10000[30] = (String)Constants.cs<"c",14813>();
      var10000[31] = (String)Constants.cs<"c",14814>();
      var10000[32] = (String)Constants.cs<"c",14815>();
      var10000[33] = (String)Constants.cs<"c",14816>();
      var10000[34] = (String)Constants.cs<"c",14817>();
      var10000[35] = (String)Constants.cs<"c",14818>();
      var10000[36] = (String)Constants.cs<"c",14819>();
      var10000[37] = (String)Constants.cs<"c",14820>();
      var10000[38] = (String)Constants.cs<"c",14821>();
      var10000[39] = (String)Constants.cs<"c",14822>();
      var10000[40] = (String)Constants.cs<"c",14823>();
      var10000[41] = (String)Constants.cs<"c",14824>();
      var10000[42] = (String)Constants.cs<"c",14825>();
      var10000[43] = (String)Constants.cs<"c",14826>();
      var10000[44] = (String)Constants.cs<"c",14827>();
      var10000[45] = (String)Constants.cs<"c",14828>();
      var10000[46] = (String)Constants.cs<"c",14829>();
      var10000[47] = (String)Constants.cs<"c",14830>();
      var10000[48] = (String)Constants.cs<"c",14831>();
      var10000[49] = (String)Constants.cs<"c",14832>();
      var10000[50] = (String)Constants.cs<"c",14833>();
      var10000[51] = (String)Constants.cs<"c",14834>();
      var10000[52] = (String)Constants.cs<"c",14835>();
      var10000[53] = (String)Constants.cs<"c",14836>();
      var10000[54] = (String)Constants.cs<"c",14837>();
      var10000[55] = (String)Constants.cs<"c",14838>();
      var10000[56] = (String)Constants.cs<"c",14839>();
      var10000[57] = (String)Constants.cs<"c",14840>();
      var10000[58] = (String)Constants.cs<"c",14841>();
      var10000[59] = (String)Constants.cs<"c",14842>();
      var10000[60] = (String)Constants.cs<"c",14843>();
      var10000[61] = (String)Constants.cs<"c",14844>();
      var10000[62] = (String)Constants.cs<"c",14845>();
      var10000[63] = (String)Constants.cs<"c",14846>();
      var10000[64] = (String)Constants.cs<"c",14847>();
      var10000[65] = (String)Constants.cs<"c",14848>();
      var10000[66] = (String)Constants.cs<"c",14849>();
      var10000[67] = (String)Constants.cs<"c",14850>();
      var10000[68] = (String)Constants.cs<"c",14851>();
      var10000[69] = (String)Constants.cs<"c",14852>();
      var10000[70] = (String)Constants.cs<"c",14853>();
      var10000[71] = (String)Constants.cs<"c",14854>();
      var10000[72] = (String)Constants.cs<"c",14855>();
      var10000[73] = (String)Constants.cs<"c",14856>();
      var10000[74] = (String)Constants.cs<"c",14857>();
      var10000[75] = (String)Constants.cs<"c",14858>();
      var10000[76] = (String)Constants.cs<"c",14859>();
      var10000[77] = (String)Constants.cs<"c",14860>();
      var10000[78] = (String)Constants.cs<"c",14861>();
      var10000[79] = (String)Constants.cs<"c",14862>();
      var10000[80] = (String)Constants.cs<"c",14863>();
      var10000[81] = (String)Constants.cs<"c",14864>();
      var10000[82] = (String)Constants.cs<"c",14865>();
      var10000[83] = (String)Constants.cs<"c",14866>();
      var10000[84] = (String)Constants.cs<"c",14867>();
      var10000[85] = (String)Constants.cs<"c",14868>();
      var10000[86] = (String)Constants.cs<"c",14869>();
      var10000[87] = (String)Constants.cs<"c",14870>();
      var10000[88] = (String)Constants.cs<"c",14871>();
      var10000[89] = (String)Constants.cs<"c",14872>();
      var10000[90] = (String)Constants.cs<"c",14873>();
      var10000[91] = (String)Constants.cs<"c",14874>();
      var10000[92] = (String)Constants.cs<"c",14875>();
      var10000[93] = (String)Constants.cs<"c",14876>();
      var10000[94] = (String)Constants.cs<"c",14877>();
      var10000[95] = (String)Constants.cs<"c",14878>();
      var10000[96] = (String)Constants.cs<"c",14879>();
      var10000[97] = (String)Constants.cs<"c",14880>();
      var10000[98] = (String)Constants.cs<"c",14881>();
      var10000[99] = (String)Constants.cs<"c",14882>();
      var10000[100] = (String)Constants.cs<"c",14883>();
      var10000[101] = (String)Constants.cs<"c",14884>();
      var10000[102] = (String)Constants.cs<"c",14885>();
      var10000[103] = (String)Constants.cs<"c",14886>();
      var10000[104] = (String)Constants.cs<"c",14887>();
      var10000[105] = (String)Constants.cs<"c",14888>();
      var10000[106] = (String)Constants.cs<"c",14889>();
      var10000[107] = (String)Constants.cs<"c",14890>();
      var10000[108] = (String)Constants.cs<"c",14891>();
      var10000[109] = (String)Constants.cs<"c",14892>();
      var10000[110] = (String)Constants.cs<"c",14893>();
      var10000[111] = (String)Constants.cs<"c",14894>();
      var10000[112] = (String)Constants.cs<"c",14895>();
      var10000[113] = (String)Constants.cs<"c",14896>();
      var10000[114] = (String)Constants.cs<"c",14897>();
      var10000[115] = (String)Constants.cs<"c",14898>();
      var10000[116] = (String)Constants.cs<"c",14899>();
      var10000[117] = (String)Constants.cs<"c",14900>();
      var10000[118] = (String)Constants.cs<"c",14901>();
      var10000[119] = (String)Constants.cs<"c",14902>();
      var10000[120] = (String)Constants.cs<"c",14903>();
      var10000[121] = (String)Constants.cs<"c",14904>();
      var10000[122] = (String)Constants.cs<"c",14905>();
      var10000[123] = (String)Constants.cs<"c",14906>();
      var10000[124] = (String)Constants.cs<"c",14907>();
      var10000[125] = (String)Constants.cs<"c",14908>();
      var10000[126] = (String)Constants.cs<"c",14909>();
      var10000[127] = (String)Constants.cs<"c",14910>();
      var10000[128] = (String)Constants.cs<"c",14911>();
      var10000[129] = (String)Constants.cs<"c",14912>();
      var10000[130] = (String)Constants.cs<"c",14913>();
      var10000[131] = (String)Constants.cs<"c",14914>();
      var10000[132] = (String)Constants.cs<"c",14915>();
      var10000[133] = (String)Constants.cs<"c",14916>();
      var10000[134] = (String)Constants.cs<"c",14917>();
      var10000[135] = (String)Constants.cs<"c",14918>();
      var10000[136] = (String)Constants.cs<"c",14919>();
      var10000[137] = (String)Constants.cs<"c",14920>();
      var10000[138] = (String)Constants.cs<"c",14921>();
      var10000[139] = (String)Constants.cs<"c",14922>();
      var10000[140] = (String)Constants.cs<"c",14923>();
      var10000[141] = (String)Constants.cs<"c",14924>();
      var10000[142] = (String)Constants.cs<"c",14925>();
      var10000[143] = (String)Constants.cs<"c",14926>();
      var10000[144] = (String)Constants.cs<"c",14927>();
      var10000[145] = (String)Constants.cs<"c",14928>();
      var10000[146] = (String)Constants.cs<"c",14929>();
      var10000[147] = (String)Constants.cs<"c",14930>();
      var10000[148] = (String)Constants.cs<"c",14931>();
      var10000[149] = (String)Constants.cs<"c",14932>();
      var10000[150] = (String)Constants.cs<"c",14933>();
      var10000[151] = (String)Constants.cs<"c",14934>();
      var10000[152] = (String)Constants.cs<"c",14935>();
      var10000[153] = (String)Constants.cs<"c",14936>();
      var10000[154] = (String)Constants.cs<"c",14937>();
      var10000[155] = (String)Constants.cs<"c",14938>();
      var10000[156] = (String)Constants.cs<"c",14939>();
      var10000[157] = (String)Constants.cs<"c",14940>();
      var10000[158] = (String)Constants.cs<"c",14941>();
      var10000[159] = (String)Constants.cs<"c",14942>();
      var10000[160] = (String)Constants.cs<"c",14943>();
      var10000[161] = (String)Constants.cs<"c",14944>();
      var10000[162] = (String)Constants.cs<"c",14945>();
      var10000[163] = (String)Constants.cs<"c",14946>();
      var10000[164] = (String)Constants.cs<"c",14947>();
      var10000[165] = (String)Constants.cs<"c",14948>();
      var10000[166] = (String)Constants.cs<"c",14949>();
      var10000[167] = (String)Constants.cs<"c",14950>();
      var10000[168] = (String)Constants.cs<"c",14951>();
      var10000[169] = (String)Constants.cs<"c",14952>();
      var10000[170] = (String)Constants.cs<"c",14953>();
      var10000[171] = (String)Constants.cs<"c",14954>();
      var10000[172] = (String)Constants.cs<"c",14955>();
      var10000[173] = (String)Constants.cs<"c",14956>();
      var10000[174] = (String)Constants.cs<"c",14957>();
      var10000[175] = (String)Constants.cs<"c",14958>();
      var10000[176] = (String)Constants.cs<"c",14959>();
      var10000[177] = (String)Constants.cs<"c",14960>();
      var10000[178] = (String)Constants.cs<"c",14961>();
      var10000[179] = (String)Constants.cs<"c",14962>();
      var10000[180] = (String)Constants.cs<"c",14963>();
      var10000[181] = (String)Constants.cs<"c",14964>();
      var10000[182] = (String)Constants.cs<"c",14965>();
      var10000[183] = (String)Constants.cs<"c",14966>();
      var10000[184] = (String)Constants.cs<"c",14967>();
      var10000[185] = (String)Constants.cs<"c",14968>();
      var10000[186] = (String)Constants.cs<"c",14969>();
      var10000[187] = (String)Constants.cs<"c",14970>();
      var10000[188] = (String)Constants.cs<"c",14971>();
      var10000[189] = (String)Constants.cs<"c",14972>();
      var10000[190] = (String)Constants.cs<"c",14973>();
      var10000[191] = (String)Constants.cs<"c",14974>();
      var10000[192] = (String)Constants.cs<"c",14975>();
      var10000[193] = (String)Constants.cs<"c",14976>();
      var10000[194] = (String)Constants.cs<"c",14977>();
      var10000[195] = (String)Constants.cs<"c",14978>();
      var10000[196] = (String)Constants.cs<"c",14979>();
      var10000[197] = (String)Constants.cs<"c",14980>();
      var10000[198] = (String)Constants.cs<"c",14981>();
      var10000[199] = (String)Constants.cs<"c",14982>();
      var10000[200] = (String)Constants.cs<"c",14983>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",14984>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",14985>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",25876>(), 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",14986>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",25877>(), 0L);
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
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",14987>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",14988>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",14989>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",25878>(), 0L);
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
         if (var8 != 'C' && var8 != 'V' && var8 != 236 && var8 != 221) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",14990>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",14991>()))
            .append((String)Constants.cs<"c",14992>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",14993>() + (String)Constants.cs<"c",14994>() + var1 + (String)Constants.cs<"c",14995>() + var2.toString(), var5
         );
      }
   }
}
