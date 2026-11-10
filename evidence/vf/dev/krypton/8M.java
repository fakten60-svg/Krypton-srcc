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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 8M extends 0L {
   private final 4j 5;
   private double 4;
   private List 3;
   private long 0;
   private int 7;
   private double 8;
   private static final long a = dev.krypton.d.a(7885277584508689277L, -3048010541690938061L, MethodHandles.lookup().lookupClass()).a(234735531334672L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final long j;
   private static final Object[] k = new Object[79];
   private static final String[] l = new String[79];

   public _M/* $VF was: 8M*/(5M var1, 4q var2, int var3, long var4) {
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",45970>()) & (long)Constants.cl<"c",45971>();
      long var8 = (var4 ^ (long)Constants.cl<"c",45972>()) & (long)Constants.cl<"c",45973>();
      super(var1, var2, var6, var3);
      c<"ù">(this, c<"Å">((long)Constants.cl<"c",45974>(), var4), (long)Constants.cl<"c",45975>(), var4);
      c<"ù">(this, j, (long)Constants.cl<"c",45976>(), var4);
      this.5 = (4j)var2;
      c<"ù">(
         this,
         c<"M">(c<"p">(this, (long)Constants.cl<"c",45977>(), var4), var8, (long)Constants.cl<"c",45978>(), var4)
            ? (double)Constants.cd<"c",2609>()
            : (double)Constants.cd<"c",2610>(),
         (long)Constants.cl<"c",45979>(),
         var4
      );
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/3h
      // 011: astore 2
      // 012: pop
      // 013: lload 3
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45980 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45981 ]
      // 01c: land
      // 01d: lstore 5
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45982 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45983 ]
      // 027: land
      // 028: lstore 7
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45984 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45985 ]
      // 032: land
      // 033: lstore 9
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45986 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45987 ]
      // 03d: land
      // 03e: lstore 11
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45988 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45989 ]
      // 048: land
      // 049: lstore 13
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45990 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45991 ]
      // 053: land
      // 054: lstore 15
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45992 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45993 ]
      // 05e: land
      // 05f: lstore 17
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45994 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45995 ]
      // 069: land
      // 06a: lstore 19
      // 06c: dup2
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45996 ]
      // 070: lxor
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45997 ]
      // 074: land
      // 075: lstore 21
      // 077: dup2
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45998 ]
      // 07b: lxor
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45999 ]
      // 07f: land
      // 080: lstore 23
      // 082: dup2
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46000 ]
      // 086: lxor
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46001 ]
      // 08a: land
      // 08b: lstore 25
      // 08d: dup2
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46002 ]
      // 091: lxor
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46003 ]
      // 095: land
      // 096: lstore 27
      // 098: dup2
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46004 ]
      // 09c: lxor
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46005 ]
      // 0a0: land
      // 0a1: lstore 29
      // 0a3: dup2
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46006 ]
      // 0a7: lxor
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46007 ]
      // 0ab: land
      // 0ac: lstore 31
      // 0ae: dup2
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46008 ]
      // 0b2: lxor
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46009 ]
      // 0b6: land
      // 0b7: lstore 33
      // 0b9: pop2
      // 0ba: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0bd: astore 35
      // 0bf: aload 0
      // 0c0: aload 0
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46010 ]
      // 0c4: lload 3
      // 0c5: invokedynamic p (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: aload 0
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46011 ]
      // 0ce: lload 3
      // 0cf: invokedynamic p (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: lload 13
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46012 ]
      // 0d9: lload 3
      // 0da: invokedynamic M (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ifeq 0ec
      // 0e2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2611 ]
      // 0e5: goto 0ef
      // 0e8: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0eb: athrow
      // 0ec: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2612 ]
      // 0ef: lload 27
      // 0f1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2613 ]
      // 0f4: bipush 4
      // 0f5: anewarray 212
      // 0f8: dup_x2
      // 0f9: dup_x2
      // 0fa: pop
      // 0fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0fe: bipush 3
      // 0ff: swap
      // 100: aastore
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 2
      // 108: swap
      // 109: aastore
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 110: bipush 1
      // 111: swap
      // 112: aastore
      // 113: dup_x2
      // 114: dup_x2
      // 115: pop
      // 116: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 119: bipush 0
      // 11a: swap
      // 11b: aastore
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46013 ]
      // 11f: lload 3
      // 120: invokedynamic Å (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46014 ]
      // 128: lload 3
      // 129: invokedynamic ù (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 35
      // 130: lload 29
      // 132: bipush 1
      // 133: anewarray 212
      // 136: dup_x2
      // 137: dup_x2
      // 138: pop
      // 139: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13c: bipush 0
      // 13d: swap
      // 13e: aastore
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46015 ]
      // 142: lload 3
      // 143: invokedynamic Å (Ljava/lang/Object;JJ)J bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: lstore 36
      // 14a: lload 19
      // 14c: bipush 1
      // 14d: anewarray 212
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46016 ]
      // 15c: lload 3
      // 15d: invokedynamic Å (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: dstore 38
      // 164: ifnull 2c4
      // 167: aload 0
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46017 ]
      // 16b: lload 3
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46018 ]
      // 16f: lcmp
      // 170: ifgt 291
      // 173: lload 3
      // 174: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46019 ]
      // 17c: lload 3
      // 17d: invokedynamic M (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ifne 21b
      // 185: goto 18c
      // 188: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18b: athrow
      // 18c: aload 0
      // 18d: aload 35
      // 18f: ifnull 2c5
      // 192: goto 199
      // 195: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 198: athrow
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46020 ]
      // 19c: lload 3
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46021 ]
      // 1a0: lcmp
      // 1a1: ifge 291
      // 1a4: lload 3
      // 1a5: invokedynamic p (Ljava/lang/Object;JJ)J bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: lload 36
      // 1ac: lcmp
      // 1ad: ifne 21b
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: aload 35
      // 1ba: ifnull 2c5
      // 1bd: goto 1c4
      // 1c0: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c3: athrow
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46022 ]
      // 1c7: lload 3
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46023 ]
      // 1cb: lcmp
      // 1cc: ifge 291
      // 1cf: lload 3
      // 1d0: invokedynamic p (Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: aload 0
      // 1d6: lload 21
      // 1d8: bipush 1
      // 1d9: anewarray 212
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e2: bipush 0
      // 1e3: swap
      // 1e4: aastore
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46024 ]
      // 1e8: lload 3
      // 1e9: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: if_icmpne 21b
      // 1f1: goto 1f8
      // 1f4: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f7: athrow
      // 1f8: aload 0
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46025 ]
      // 1fc: lload 3
      // 1fd: invokedynamic p (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: dload 38
      // 204: dcmpl
      // 205: aload 35
      // 207: ifnull 2ed
      // 20a: goto 211
      // 20d: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 210: athrow
      // 211: ifeq 2d0
      // 214: goto 21b
      // 217: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 21a: athrow
      // 21b: aload 0
      // 21c: aload 0
      // 21d: lload 11
      // 21f: bipush 1
      // 220: anewarray 212
      // 223: dup_x2
      // 224: dup_x2
      // 225: pop
      // 226: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 229: bipush 0
      // 22a: swap
      // 22b: aastore
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46026 ]
      // 22f: lload 3
      // 230: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: aload 0
      // 236: lload 21
      // 238: bipush 1
      // 239: anewarray 212
      // 23c: dup_x2
      // 23d: dup_x2
      // 23e: pop
      // 23f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 242: bipush 0
      // 243: swap
      // 244: aastore
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46027 ]
      // 248: lload 3
      // 249: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5418 ]
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46028 ]
      // 254: lload 3
      // 255: lxor
      // 256: invokedynamic y (IJ)I bsm=dev/krypton/8M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: isub
      // 25c: i2d
      // 25d: lload 17
      // 25f: dup2_x2
      // 260: pop2
      // 261: bipush 3
      // 262: anewarray 212
      // 265: dup_x2
      // 266: dup_x2
      // 267: pop
      // 268: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26b: bipush 2
      // 26c: swap
      // 26d: aastore
      // 26e: dup_x2
      // 26f: dup_x2
      // 270: pop
      // 271: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 274: bipush 1
      // 275: swap
      // 276: aastore
      // 277: dup_x1
      // 278: swap
      // 279: bipush 0
      // 27a: swap
      // 27b: aastore
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46029 ]
      // 27f: lload 3
      // 280: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46030 ]
      // 288: lload 3
      // 289: invokedynamic ù (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: aload 0
      // 28f: lload 36
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46031 ]
      // 294: lload 3
      // 295: invokedynamic ù (Ljava/lang/Object;JJJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: aload 0
      // 29b: aload 0
      // 29c: lload 21
      // 29e: bipush 1
      // 29f: anewarray 212
      // 2a2: dup_x2
      // 2a3: dup_x2
      // 2a4: pop
      // 2a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a8: bipush 0
      // 2a9: swap
      // 2aa: aastore
      // 2ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46032 ]
      // 2ae: lload 3
      // 2af: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46033 ]
      // 2b7: lload 3
      // 2b8: invokedynamic ù (Ljava/lang/Object;IJJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: goto 2c4
      // 2c0: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c3: athrow
      // 2c4: aload 0
      // 2c5: dload 38
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46034 ]
      // 2ca: lload 3
      // 2cb: invokedynamic ù (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: bipush 2
      // 2d1: aload 0
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46035 ]
      // 2d5: lload 3
      // 2d6: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46036 ]
      // 2de: lload 3
      // 2df: invokedynamic M (Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46037 ]
      // 2e7: lload 3
      // 2e8: invokedynamic Å (IIJJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: istore 40
      // 2ef: aload 2
      // 2f0: lload 7
      // 2f2: bipush 1
      // 2f3: anewarray 212
      // 2f6: dup_x2
      // 2f7: dup_x2
      // 2f8: pop
      // 2f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2fc: bipush 0
      // 2fd: swap
      // 2fe: aastore
      // 2ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46038 ]
      // 302: lload 3
      // 303: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2614 ]
      // 30b: dadd
      // 30c: dstore 41
      // 30e: aload 2
      // 30f: aload 0
      // 310: lload 23
      // 312: bipush 1
      // 313: anewarray 212
      // 316: dup_x2
      // 317: dup_x2
      // 318: pop
      // 319: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 31c: bipush 0
      // 31d: swap
      // 31e: aastore
      // 31f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46039 ]
      // 322: lload 3
      // 323: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: i2d
      // 329: aload 0
      // 32a: lload 31
      // 32c: bipush 1
      // 32d: anewarray 212
      // 330: dup_x2
      // 331: dup_x2
      // 332: pop
      // 333: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 336: bipush 0
      // 337: swap
      // 338: aastore
      // 339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46040 ]
      // 33c: lload 3
      // 33d: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: i2d
      // 343: lload 5
      // 345: dup2_x2
      // 346: pop2
      // 347: bipush 3
      // 348: anewarray 212
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 351: bipush 2
      // 352: swap
      // 353: aastore
      // 354: dup_x2
      // 355: dup_x2
      // 356: pop
      // 357: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35a: bipush 1
      // 35b: swap
      // 35c: aastore
      // 35d: dup_x2
      // 35e: dup_x2
      // 35f: pop
      // 360: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 363: bipush 0
      // 364: swap
      // 365: aastore
      // 366: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46041 ]
      // 369: lload 3
      // 36a: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: iload 40
      // 371: bipush 1
      // 372: isub
      // 373: i2d
      // 374: dload 41
      // 376: dmul
      // 377: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2615 ]
      // 37a: ddiv
      // 37b: dsub
      // 37c: dstore 43
      // 37e: bipush 0
      // 37f: istore 45
      // 381: iload 45
      // 383: iload 40
      // 385: if_icmpge 434
      // 388: aload 2
      // 389: aload 0
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46042 ]
      // 38d: lload 3
      // 38e: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: iload 45
      // 395: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46043 ]
      // 398: lload 3
      // 399: invokedynamic M (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39e: checkcast java/lang/String
      // 3a1: aload 0
      // 3a2: lload 15
      // 3a4: bipush 1
      // 3a5: anewarray 212
      // 3a8: dup_x2
      // 3a9: dup_x2
      // 3aa: pop
      // 3ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ae: bipush 0
      // 3af: swap
      // 3b0: aastore
      // 3b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46044 ]
      // 3b4: lload 3
      // 3b5: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5419 ]
      // 3bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46045 ]
      // 3c0: lload 3
      // 3c1: lxor
      // 3c2: invokedynamic y (IJ)I bsm=dev/krypton/8M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: iadd
      // 3c8: i2d
      // 3c9: dload 43
      // 3cb: iload 45
      // 3cd: i2d
      // 3ce: dload 41
      // 3d0: dmul
      // 3d1: dadd
      // 3d2: lload 9
      // 3d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46046 ]
      // 3d7: lload 3
      // 3d8: invokedynamic e (JJ)Ldev/krypton/2l; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: bipush 5
      // 3de: anewarray 212
      // 3e1: dup_x1
      // 3e2: swap
      // 3e3: bipush 4
      // 3e4: swap
      // 3e5: aastore
      // 3e6: dup_x2
      // 3e7: dup_x2
      // 3e8: pop
      // 3e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ec: bipush 3
      // 3ed: swap
      // 3ee: aastore
      // 3ef: dup_x2
      // 3f0: dup_x2
      // 3f1: pop
      // 3f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3f5: bipush 2
      // 3f6: swap
      // 3f7: aastore
      // 3f8: dup_x2
      // 3f9: dup_x2
      // 3fa: pop
      // 3fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3fe: bipush 1
      // 3ff: swap
      // 400: aastore
      // 401: dup_x1
      // 402: swap
      // 403: bipush 0
      // 404: swap
      // 405: aastore
      // 406: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46047 ]
      // 409: lload 3
      // 40a: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: pop2
      // 410: lload 3
      // 411: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46048 ]
      // 414: lcmp
      // 415: ifgt 420
      // 418: aload 35
      // 41a: ifnull 523
      // 41d: iinc 45 1
      // 420: aload 35
      // 422: ifnonnull 381
      // 425: lload 3
      // 426: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46049 ]
      // 429: lcmp
      // 42a: ifge 410
      // 42d: goto 434
      // 430: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 433: athrow
      // 434: aload 2
      // 435: aload 0
      // 436: lload 15
      // 438: bipush 1
      // 439: anewarray 212
      // 43c: dup_x2
      // 43d: dup_x2
      // 43e: pop
      // 43f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 442: bipush 0
      // 443: swap
      // 444: aastore
      // 445: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46050 ]
      // 448: lload 3
      // 449: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: i2d
      // 44f: aload 0
      // 450: lload 21
      // 452: bipush 1
      // 453: anewarray 212
      // 456: dup_x2
      // 457: dup_x2
      // 458: pop
      // 459: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45c: bipush 0
      // 45d: swap
      // 45e: aastore
      // 45f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46051 ]
      // 462: lload 3
      // 463: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: i2d
      // 469: bipush 2
      // 46a: anewarray 212
      // 46d: dup_x2
      // 46e: dup_x2
      // 46f: pop
      // 470: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 473: bipush 1
      // 474: swap
      // 475: aastore
      // 476: dup_x2
      // 477: dup_x2
      // 478: pop
      // 479: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 47c: bipush 0
      // 47d: swap
      // 47e: aastore
      // 47f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46052 ]
      // 482: lload 3
      // 483: invokedynamic Å (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: aload 0
      // 489: lload 23
      // 48b: bipush 1
      // 48c: anewarray 212
      // 48f: dup_x2
      // 490: dup_x2
      // 491: pop
      // 492: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 495: bipush 0
      // 496: swap
      // 497: aastore
      // 498: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46053 ]
      // 49b: lload 3
      // 49c: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: i2d
      // 4a2: aload 0
      // 4a3: lload 31
      // 4a5: bipush 1
      // 4a6: anewarray 212
      // 4a9: dup_x2
      // 4aa: dup_x2
      // 4ab: pop
      // 4ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4af: bipush 0
      // 4b0: swap
      // 4b1: aastore
      // 4b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46054 ]
      // 4b5: lload 3
      // 4b6: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: i2d
      // 4bc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2616 ]
      // 4bf: ddiv
      // 4c0: dadd
      // 4c1: aload 0
      // 4c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46055 ]
      // 4c5: lload 3
      // 4c6: invokedynamic p (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: lload 25
      // 4cd: bipush 1
      // 4ce: anewarray 212
      // 4d1: dup_x2
      // 4d2: dup_x2
      // 4d3: pop
      // 4d4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4d7: bipush 0
      // 4d8: swap
      // 4d9: aastore
      // 4da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46056 ]
      // 4dd: lload 3
      // 4de: invokedynamic Å (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: lload 33
      // 4e5: dup2_x1
      // 4e6: pop2
      // 4e7: bipush 6
      // 4e9: anewarray 212
      // 4ec: dup_x1
      // 4ed: swap
      // 4ee: bipush 5
      // 4ef: swap
      // 4f0: aastore
      // 4f1: dup_x2
      // 4f2: dup_x2
      // 4f3: pop
      // 4f4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f7: bipush 4
      // 4f8: swap
      // 4f9: aastore
      // 4fa: dup_x2
      // 4fb: dup_x2
      // 4fc: pop
      // 4fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 500: bipush 3
      // 501: swap
      // 502: aastore
      // 503: dup_x2
      // 504: dup_x2
      // 505: pop
      // 506: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 509: bipush 2
      // 50a: swap
      // 50b: aastore
      // 50c: dup_x2
      // 50d: dup_x2
      // 50e: pop
      // 50f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 512: bipush 1
      // 513: swap
      // 514: aastore
      // 515: dup_x1
      // 516: swap
      // 517: bipush 0
      // 518: swap
      // 519: aastore
      // 51a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46057 ]
      // 51d: lload 3
      // 51e: invokedynamic Å (Ljava/lang/Object;JJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 523: return
   }

   @Override
   public void _L/* $VF was: 6L*/(Object[] param1) {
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
      // 0c: lload 2
      // 0d: dup2
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46058 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46059 ]
      // 15: land
      // 16: dup2
      // 17: bipush 16
      // 19: lushr
      // 1a: lstore 5
      // 1c: dup2
      // 1d: bipush 48
      // 1f: lshl
      // 20: bipush 48
      // 22: lushr
      // 23: l2i
      // 24: istore 7
      // 26: pop2
      // 27: pop2
      // 28: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 2b: astore 8
      // 2d: aload 0
      // 2e: aload 8
      // 30: ifnull 4e
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46060 ]
      // 36: lload 2
      // 37: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifeq d1
      // 3f: goto 46
      // 42: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45: athrow
      // 46: aload 0
      // 47: goto 4e
      // 4a: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d: athrow
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46061 ]
      // 51: lload 2
      // 52: invokedynamic p (Ljava/lang/Object;JJ)Ldev/krypton/5M; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46062 ]
      // 5a: lload 2
      // 5b: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: lload 2
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46063 ]
      // 64: lcmp
      // 65: ifgt 8d
      // 68: aload 8
      // 6a: ifnull 8d
      // 6d: ifeq d1
      // 70: goto 77
      // 73: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 76: athrow
      // 77: aload 1
      // 78: bipush 1
      // 79: aaload
      // 7a: checkcast net/minecraft/class_11908
      // 7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46064 ]
      // 80: lload 2
      // 81: invokedynamic M (Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: goto 8d
      // 89: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c: athrow
      // 8d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5420 ]
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46065 ]
      // 93: lload 2
      // 94: lxor
      // 95: invokedynamic y (IJ)I bsm=dev/krypton/8M.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: if_icmpne d1
      // 9d: aload 0
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46066 ]
      // a1: lload 2
      // a2: invokedynamic p (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: lload 5
      // a9: iload 7
      // ab: i2s
      // ac: bipush 2
      // ad: anewarray 212
      // b0: dup_x1
      // b1: swap
      // b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b5: bipush 1
      // b6: swap
      // b7: aastore
      // b8: dup_x2
      // b9: dup_x2
      // ba: pop
      // bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // be: bipush 0
      // bf: swap
      // c0: aastore
      // c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46067 ]
      // c4: lload 2
      // c5: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca: goto d1
      // cd: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d0: athrow
      // d1: return
   }

   @Override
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
      // 04: checkcast net/minecraft/class_11909
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: lload 3
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46068 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46069 ]
      // 1c: land
      // 1d: lstore 5
      // 1f: dup2
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46070 ]
      // 23: lxor
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46071 ]
      // 27: land
      // 28: lstore 7
      // 2a: pop2
      // 2b: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 2e: astore 9
      // 30: aload 0
      // 31: aload 2
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46072 ]
      // 35: lload 3
      // 36: invokedynamic M (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: lload 5
      // 3d: dup2_x2
      // 3e: pop2
      // 3f: aload 2
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46073 ]
      // 43: lload 3
      // 44: invokedynamic M (Ljava/lang/Object;JJ)D bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: bipush 3
      // 4a: anewarray 212
      // 4d: dup_x2
      // 4e: dup_x2
      // 4f: pop
      // 50: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 53: bipush 2
      // 54: swap
      // 55: aastore
      // 56: dup_x2
      // 57: dup_x2
      // 58: pop
      // 59: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5c: bipush 1
      // 5d: swap
      // 5e: aastore
      // 5f: dup_x2
      // 60: dup_x2
      // 61: pop
      // 62: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65: bipush 0
      // 66: swap
      // 67: aastore
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46074 ]
      // 6b: lload 3
      // 6c: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aload 9
      // 73: ifnull 91
      // 76: ifeq bd
      // 79: goto 80
      // 7c: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f: athrow
      // 80: aload 2
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46075 ]
      // 84: lload 3
      // 85: invokedynamic M (Ljava/lang/Object;JJ)I bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: goto 91
      // 8d: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 90: athrow
      // 91: ifne bd
      // 94: aload 0
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46076 ]
      // 98: lload 3
      // 99: invokedynamic p (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: lload 7
      // a0: bipush 1
      // a1: anewarray 212
      // a4: dup_x2
      // a5: dup_x2
      // a6: pop
      // a7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aa: bipush 0
      // ab: swap
      // ac: aastore
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 46077 ]
      // b0: lload 3
      // b1: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8M.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: goto bd
      // b9: invokestatic dev/krypton/8M.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bc: athrow
      // bd: return
   }

   @Override
   public void _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",46078>()) & (long)Constants.cl<"c",46079>();
      long var6 = (var2 ^ (long)Constants.cl<"c",46080>()) & (long)Constants.cl<"c",46081>();

      8M var10000;
      double var10001;
      label17: {
         try {
            super.8(new Object[]{var6});
            var10000 = this;
            if (c<"M">(c<"p">(this, (long)Constants.cl<"c",46082>(), var2), var4, (long)Constants.cl<"c",46083>(), var2)) {
               var10001 = (double)Constants.cd<"c",2617>();
               break label17;
            }
         } catch (2Q var8) {
            throw a(var8);
         }

         var10001 = (double)Constants.cd<"c",2618>();
      }

      c<"ù">(var10000, var10001, (long)Constants.cl<"c",46084>(), var2);
   }

   static {
      b();
      long var5 = a ^ 40101165105890L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[3];
      int var10 = 0;
      String var11 = "{Å·¤Úþ\u009d\u0090\u0094YA\u009fÛ¶`\fµÁ4£\u0014k«\u000b";
      int var12 = "{Å·¤Úþ\u009d\u0090\u0094YA\u009fÛ¶`\fµÁ4£\u0014k«\u000b".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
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
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      d = var13;
      e = new Integer[3];
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 8633196730637394188L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      j = var22;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",46085>()) ^ (int)Constants.ci<"c",5421>();
      if (e[var3] == null) {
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
         long var5 = d[var3];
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
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",28127>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28128>()),
                  new IvParameterSpec(new byte[8])
               };
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",28129>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5422>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5423>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5424>()) << 8
            | var10[7] & (int)Constants.ci<"c",5425>();
         e[var3] = var15;
      }

      return e[var3];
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
            (String)Constants.cs<"c",28130>() + (String)Constants.cs<"c",28131>() + var1 + (String)Constants.cs<"c",28132>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 60;
               case 1 -> 51;
               case 2 -> 25;
               case 3 -> 0;
               case 4 -> 40;
               case 5 -> 43;
               case 6 -> 7;
               case 7 -> 33;
               case 8 -> 30;
               case 9 -> 32;
               case 10 -> 58;
               case 11 -> 61;
               case 12 -> 39;
               case 13 -> 17;
               case 14 -> 52;
               case 15 -> 1;
               case 16 -> 2;
               case 17 -> 50;
               case 18 -> 8;
               case 19 -> 38;
               case 20 -> 34;
               case 21 -> 54;
               case 22 -> 9;
               case 23 -> 29;
               case 24 -> 16;
               case 25 -> 63;
               case 26 -> 24;
               case 27 -> 26;
               case 28 -> 49;
               case 29 -> 47;
               case 30 -> 6;
               case 31 -> 14;
               case 32 -> 48;
               case 33 -> 57;
               case 34 -> 56;
               case 35 -> 46;
               case 36 -> 45;
               case 37 -> 28;
               case 38 -> 18;
               case 39 -> 12;
               case 40 -> 11;
               case 41 -> 53;
               case 42 -> 4;
               case 43 -> 55;
               case 44 -> 23;
               case 45 -> 62;
               case 46 -> 42;
               case 47 -> 59;
               case 48 -> 13;
               case 49 -> 35;
               case 50 -> 3;
               case 51 -> 5;
               case 52 -> 21;
               case 53 -> 22;
               case 54 -> 44;
               case 55 -> 37;
               case 56 -> 36;
               case 57 -> 20;
               case 58 -> 31;
               case 59 -> 15;
               case 60 -> 41;
               case 61 -> 10;
               case 62 -> 19;
               default -> 27;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",28133>();
      var10000[1] = double.class;
      l[1] = (String)Constants.cs<"c",28134>();
      var10000[2] = (String)Constants.cs<"c",28135>();
      var10000[3] = (String)Constants.cs<"c",28136>();
      var10000[4] = (String)Constants.cs<"c",28137>();
      var10000[5] = (String)Constants.cs<"c",28138>();
      var10000[6] = (String)Constants.cs<"c",28139>();
      var10000[7] = (String)Constants.cs<"c",28140>();
      var10000[8] = (String)Constants.cs<"c",28141>();
      var10000[9] = int.class;
      l[9] = (String)Constants.cs<"c",28142>();
      var10000[10] = (String)Constants.cs<"c",28143>();
      var10000[11] = (String)Constants.cs<"c",28144>();
      var10000[12] = (String)Constants.cs<"c",28145>();
      var10000[13] = (String)Constants.cs<"c",28146>();
      var10000[14] = (String)Constants.cs<"c",28147>();
      var10000[15] = (String)Constants.cs<"c",28148>();
      var10000[16] = (String)Constants.cs<"c",28149>();
      var10000[17] = (String)Constants.cs<"c",28150>();
      var10000[18] = (String)Constants.cs<"c",28151>();
      var10000[19] = (String)Constants.cs<"c",28152>();
      var10000[20] = (String)Constants.cs<"c",28153>();
      var10000[21] = (String)Constants.cs<"c",28154>();
      var10000[22] = boolean.class;
      l[22] = (String)Constants.cs<"c",28155>();
      var10000[23] = (String)Constants.cs<"c",28156>();
      var10000[24] = (String)Constants.cs<"c",28157>();
      var10000[25] = (String)Constants.cs<"c",28158>();
      var10000[26] = (String)Constants.cs<"c",28159>();
      var10000[27] = long.class;
      l[27] = (String)Constants.cs<"c",28160>();
      var10000[28] = (String)Constants.cs<"c",28161>();
      var10000[29] = void.class;
      l[29] = (String)Constants.cs<"c",28162>();
      var10000[30] = (String)Constants.cs<"c",28163>();
      var10000[31] = (String)Constants.cs<"c",28164>();
      var10000[32] = (String)Constants.cs<"c",28165>();
      var10000[33] = (String)Constants.cs<"c",28166>();
      var10000[34] = (String)Constants.cs<"c",28167>();
      var10000[35] = (String)Constants.cs<"c",28168>();
      var10000[36] = (String)Constants.cs<"c",28169>();
      var10000[37] = (String)Constants.cs<"c",28170>();
      var10000[38] = (String)Constants.cs<"c",28171>();
      var10000[39] = (String)Constants.cs<"c",28172>();
      var10000[40] = (String)Constants.cs<"c",28173>();
      var10000[41] = (String)Constants.cs<"c",28174>();
      var10000[42] = (String)Constants.cs<"c",28175>();
      var10000[43] = (String)Constants.cs<"c",28176>();
      var10000[44] = (String)Constants.cs<"c",28177>();
      var10000[45] = (String)Constants.cs<"c",28178>();
      var10000[46] = (String)Constants.cs<"c",28179>();
      var10000[47] = (String)Constants.cs<"c",28180>();
      var10000[48] = (String)Constants.cs<"c",28181>();
      var10000[49] = (String)Constants.cs<"c",28182>();
      var10000[50] = (String)Constants.cs<"c",28183>();
      var10000[51] = (String)Constants.cs<"c",28184>();
      var10000[52] = (String)Constants.cs<"c",28185>();
      var10000[53] = (String)Constants.cs<"c",28186>();
      var10000[54] = (String)Constants.cs<"c",28187>();
      var10000[55] = (String)Constants.cs<"c",28188>();
      var10000[56] = (String)Constants.cs<"c",28189>();
      var10000[57] = (String)Constants.cs<"c",28190>();
      var10000[58] = (String)Constants.cs<"c",28191>();
      var10000[59] = (String)Constants.cs<"c",28192>();
      var10000[60] = (String)Constants.cs<"c",28193>();
      var10000[61] = (String)Constants.cs<"c",28194>();
      var10000[62] = (String)Constants.cs<"c",28195>();
      var10000[63] = (String)Constants.cs<"c",28196>();
      var10000[64] = (String)Constants.cs<"c",28197>();
      var10000[65] = (String)Constants.cs<"c",28198>();
      var10000[66] = (String)Constants.cs<"c",28199>();
      var10000[67] = (String)Constants.cs<"c",28200>();
      var10000[68] = (String)Constants.cs<"c",28201>();
      var10000[69] = (String)Constants.cs<"c",28202>();
      var10000[70] = (String)Constants.cs<"c",28203>();
      var10000[71] = (String)Constants.cs<"c",28204>();
      var10000[72] = (String)Constants.cs<"c",28205>();
      var10000[73] = (String)Constants.cs<"c",28206>();
      var10000[74] = (String)Constants.cs<"c",28207>();
      var10000[75] = (String)Constants.cs<"c",28208>();
      var10000[76] = (String)Constants.cs<"c",28209>();
      var10000[77] = (String)Constants.cs<"c",28210>();
      var10000[78] = (String)Constants.cs<"c",28211>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",28212>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",28213>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",46086>(), 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",28214>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46087>(), 0L);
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
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",28215>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",28216>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",28217>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",46088>(), 0L);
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
         if (var8 != 'p' && var8 != 249 && var8 != 'e' && var8 != 209) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 197) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",28218>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",28219>()))
            .append((String)Constants.cs<"c",28220>())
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
            (String)Constants.cs<"c",28221>() + (String)Constants.cs<"c",28222>() + var1 + (String)Constants.cs<"c",28223>() + var2.toString(), var5
         );
      }
   }
}
