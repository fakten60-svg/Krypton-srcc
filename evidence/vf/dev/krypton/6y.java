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
import net.minecraft.class_10055;

public class 6y extends 5u {
   private static 6y 2;
   private static boolean 7;
   private static String 1;
   private static String 8;
   private 49 0;
   private 4j 4;
   private static final long b = dev.krypton.d.a(8959632688209745776L, -2298594563773920990L, MethodHandles.lookup().lookupClass()).a(41647020158408L);
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final Map i;
   private static final Object[] j = new Object[45];
   private static final String[] k = new String[45];

   public _y/* $VF was: 6y*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",42842>()) & (long)Constants.cl<"c",42843>();
      super(var3);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   public String _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",42844>()) & (long)Constants.cl<"c",42845>();
      return c<"µ">(c<"V">(this, (long)Constants.cl<"c",42846>(), var2), new Object[]{var4}, (long)Constants.cl<"c",42847>(), var2);
   }

   public boolean _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",42848>()) & (long)Constants.cl<"c",42849>();
      return c<"µ">(c<"V">(this, (long)Constants.cl<"c",42850>(), var2), var4, (long)Constants.cl<"c",42851>(), var2);
   }

   public static String _/* $VF was: 0*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 1
      // 12: pop
      // 13: getstatic dev/krypton/6y.b J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 1c: astore 4
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42852 ]
      // 21: lload 2
      // 22: invokedynamic Ú (JJ)Z bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: ifeq 69
      // 2a: aload 1
      // 2b: aload 4
      // 2d: ifnull 71
      // 30: goto 37
      // 33: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36: athrow
      // 37: ifnull 69
      // 3a: goto 41
      // 3d: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40: athrow
      // 41: aload 1
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42853 ]
      // 45: lload 2
      // 46: lcmp
      // 47: iflt 73
      // 4a: aload 4
      // 4c: ifnull 73
      // 4f: goto 56
      // 52: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 55: athrow
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42854 ]
      // 59: lload 2
      // 5a: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ifeq 72
      // 62: goto 69
      // 65: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 68: athrow
      // 69: aload 1
      // 6a: goto 71
      // 6d: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70: athrow
      // 71: areturn
      // 72: aload 1
      // 73: aload 4
      // 75: ifnull be
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42855 ]
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42856 ]
      // 7e: lload 2
      // 7f: lcmp
      // 80: iflt a6
      // 83: lload 2
      // 84: invokedynamic Ú (JJ)Ljava/lang/String; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42857 ]
      // 8c: lload 2
      // 8d: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ifge a2
      // 95: goto 9c
      // 98: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9b: athrow
      // 9c: aload 1
      // 9d: areturn
      // 9e: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a1: athrow
      // a2: aload 1
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42858 ]
      // a6: lload 2
      // a7: invokedynamic Ú (JJ)Ljava/lang/String; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42859 ]
      // af: lload 2
      // b0: invokedynamic Ú (JJ)Ljava/lang/String; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42860 ]
      // b8: lload 2
      // b9: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: areturn
   }

   public static void _y/* $VF was: 6y*/(Object[] param0) {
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
      // 00a: lstore 1
      // 00b: pop
      // 00c: getstatic dev/krypton/6y.b J
      // 00f: lload 1
      // 010: lxor
      // 011: lstore 1
      // 012: lload 1
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42861 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42862 ]
      // 01b: land
      // 01c: lstore 3
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42863 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42864 ]
      // 025: land
      // 026: lstore 5
      // 028: pop2
      // 029: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 02c: astore 7
      // 02e: bipush 0
      // 02f: aload 7
      // 031: ifnull 077
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42865 ]
      // 037: lload 1
      // 038: invokedynamic Î (ZJJ)V bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42866 ]
      // 040: lload 1
      // 041: invokedynamic Ú (JJ)Ldev/krypton/6y; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifnull 07a
      // 049: goto 050
      // 04c: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04f: athrow
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42867 ]
      // 053: lload 1
      // 054: invokedynamic Ú (JJ)Ldev/krypton/6y; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: lload 3
      // 05a: bipush 1
      // 05b: anewarray 73
      // 05e: dup_x2
      // 05f: dup_x2
      // 060: pop
      // 061: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 064: bipush 0
      // 065: swap
      // 066: aastore
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42868 ]
      // 06a: lload 1
      // 06b: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: goto 077
      // 073: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 076: athrow
      // 077: ifne 07b
      // 07a: return
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42869 ]
      // 07e: lload 1
      // 07f: invokedynamic Ú (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42870 ]
      // 087: lload 1
      // 088: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_320; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42871 ]
      // 090: lload 1
      // 091: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: astore 8
      // 098: aload 8
      // 09a: lload 1
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42872 ]
      // 09e: lcmp
      // 09f: ifgt 0b3
      // 0a2: aload 7
      // 0a4: ifnull 0b3
      // 0a7: ifnull 0d3
      // 0aa: goto 0b1
      // 0ad: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b0: athrow
      // 0b1: aload 8
      // 0b3: aload 7
      // 0b5: ifnull 104
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42873 ]
      // 0bb: lload 1
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42874 ]
      // 0bf: lcmp
      // 0c0: ifge 0dd
      // 0c3: lload 1
      // 0c4: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ifeq 0d8
      // 0cc: goto 0d3
      // 0cf: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d2: athrow
      // 0d3: return
      // 0d4: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: aload 8
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42875 ]
      // 0dd: lload 1
      // 0de: invokedynamic Î (Ljava/lang/String;JJ)V bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42876 ]
      // 0e6: lload 1
      // 0e7: invokedynamic Ú (JJ)Ldev/krypton/6y; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: lload 5
      // 0ee: bipush 1
      // 0ef: anewarray 73
      // 0f2: dup_x2
      // 0f3: dup_x2
      // 0f4: pop
      // 0f5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42877 ]
      // 0fe: lload 1
      // 0ff: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42878 ]
      // 107: lload 1
      // 108: invokedynamic Î (Ljava/lang/String;JJ)V bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5085 ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42879 ]
      // 112: lload 1
      // 113: lxor
      // 114: invokedynamic e (IJ)I bsm=dev/krypton/6y.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42880 ]
      // 11c: lload 1
      // 11d: invokedynamic Î (ZJJ)V bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: return
   }

   public static void _/* $VF was: 2*/(class_10055 param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6y.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42881 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42882 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42883 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42884 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42885 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: pop2
      // 20: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 23: astore 8
      // 25: iload 1
      // 26: ifeq 2e
      // 29: return
      // 2a: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d: athrow
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42886 ]
      // 31: lload 2
      // 32: invokedynamic Ú (JJ)Ldev/krypton/6y; bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 9
      // 39: aload 9
      // 3b: aload 8
      // 3d: ifnull 4c
      // 40: ifnull b4
      // 43: goto 4a
      // 46: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 49: athrow
      // 4a: aload 9
      // 4c: aload 8
      // 4e: ifnull 7c
      // 51: lload 4
      // 53: bipush 1
      // 54: anewarray 73
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: bipush 0
      // 5e: swap
      // 5f: aastore
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42887 ]
      // 63: lload 2
      // 64: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifeq b4
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72: athrow
      // 73: aload 9
      // 75: goto 7c
      // 78: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7b: athrow
      // 7c: lload 6
      // 7e: bipush 1
      // 7f: anewarray 73
      // 82: dup_x2
      // 83: dup_x2
      // 84: pop
      // 85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 88: bipush 0
      // 89: swap
      // 8a: aastore
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42888 ]
      // 8e: lload 2
      // 8f: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: ifeq b4
      // 97: aload 0
      // 98: aconst_null
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42889 ]
      // 9c: lload 2
      // 9d: invokedynamic S (Ljava/lang/Object;Lnet/minecraft/class_2561;JJ)V bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: aload 0
      // a3: aconst_null
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 42890 ]
      // a7: lload 2
      // a8: invokedynamic S (Ljava/lang/Object;Lnet/minecraft/class_2561;JJ)V bsm=dev/krypton/6y.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: goto b4
      // b0: invokestatic dev/krypton/6y.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b3: athrow
      // b4: return
   }

   static {
      a.b804821ee8d998c32.a.init(6y.class, 55);
      long var14 = b ^ 35182507958433L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("½\u0088&½ü\u0092²3".getBytes("ISO-8859-1"));
      String var22 = a(var13).intern();
      int var10001 = -1;
      c = var22;
      i = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "rRf\u008c\u009d\u0087ò\u001aI[Ë\u007fÓ\u0012iÝ";
      int var5 = "rRf\u008c\u009d\u0087ò\u001aI[Ë\u007fÓ\u0012iÝ".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     e = new Integer[4];
                     c<"Î">("", -2054387338261290186L, var14);
                     c<"Î">("", -2054019751060933000L, var14);
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u0090|\u000bÃ¦/\u0091\u0010\r#Öuä¼%\u007f";
                  var5 = "\u0090|\u000bÃ¦/\u0091\u0010\r#Öuä¼%\u007f".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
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
         if ((var5 = (int)Constants.ci<"c",5086>() & var0[var4]) < 192) {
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",42891>()) ^ (int)Constants.ci<"c",5087>();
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",25737>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",25738>()),
                  new IvParameterSpec(new byte[8])
               };
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",25739>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5088>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5089>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5090>()) << 8
            | var10[7] & (int)Constants.ci<"c",5091>();
         e[var3] = var15;
      }

      return e[var3];
   }

   private static native int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",25740>() + (String)Constants.cs<"c",25741>() + var1 + (String)Constants.cs<"c",25742>() + var2.toString(), var5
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
               case 0 -> 41;
               case 1 -> 5;
               case 2 -> 49;
               case 3 -> 16;
               case 4 -> 37;
               case 5 -> 45;
               case 6 -> 27;
               case 7 -> 24;
               case 8 -> 20;
               case 9 -> 8;
               case 10 -> 2;
               case 11 -> 21;
               case 12 -> 18;
               case 13 -> 23;
               case 14 -> 0;
               case 15 -> 17;
               case 16 -> 19;
               case 17 -> 9;
               case 18 -> 57;
               case 19 -> 52;
               case 20 -> 60;
               case 21 -> 25;
               case 22 -> 42;
               case 23 -> 43;
               case 24 -> 22;
               case 25 -> 59;
               case 26 -> 55;
               case 27 -> 39;
               case 28 -> 32;
               case 29 -> 29;
               case 30 -> 36;
               case 31 -> 30;
               case 32 -> 4;
               case 33 -> 50;
               case 34 -> 62;
               case 35 -> 3;
               case 36 -> 28;
               case 37 -> 34;
               case 38 -> 38;
               case 39 -> 35;
               case 40 -> 54;
               case 41 -> 7;
               case 42 -> 51;
               case 43 -> 61;
               case 44 -> 12;
               case 45 -> 58;
               case 46 -> 47;
               case 47 -> 44;
               case 48 -> 14;
               case 49 -> 63;
               case 50 -> 53;
               case 51 -> 6;
               case 52 -> 56;
               case 53 -> 40;
               case 54 -> 31;
               case 55 -> 33;
               case 56 -> 13;
               case 57 -> 26;
               case 58 -> 10;
               case 59 -> 11;
               case 60 -> 15;
               case 61 -> 1;
               case 62 -> 48;
               default -> 46;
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
      j[0] = (String)Constants.cs<"c",25743>();
      var10000[1] = (String)Constants.cs<"c",25744>();
      var10000[2] = boolean.class;
      k[2] = (String)Constants.cs<"c",25745>();
      var10000[3] = (String)Constants.cs<"c",25746>();
      var10000[4] = int.class;
      k[4] = (String)Constants.cs<"c",25747>();
      var10000[5] = (String)Constants.cs<"c",25748>();
      var10000[6] = (String)Constants.cs<"c",25749>();
      var10000[7] = (String)Constants.cs<"c",25750>();
      var10000[8] = (String)Constants.cs<"c",25751>();
      var10000[9] = (String)Constants.cs<"c",25752>();
      var10000[10] = (String)Constants.cs<"c",25753>();
      var10000[11] = (String)Constants.cs<"c",25754>();
      var10000[12] = (String)Constants.cs<"c",25755>();
      var10000[13] = (String)Constants.cs<"c",25756>();
      var10000[14] = (String)Constants.cs<"c",25757>();
      var10000[15] = void.class;
      k[15] = (String)Constants.cs<"c",25758>();
      var10000[16] = (String)Constants.cs<"c",25759>();
      var10000[17] = (String)Constants.cs<"c",25760>();
      var10000[18] = (String)Constants.cs<"c",25761>();
      var10000[19] = (String)Constants.cs<"c",25762>();
      var10000[20] = (String)Constants.cs<"c",25763>();
      var10000[21] = long.class;
      k[21] = (String)Constants.cs<"c",25764>();
      var10000[22] = (String)Constants.cs<"c",25765>();
      var10000[23] = (String)Constants.cs<"c",25766>();
      var10000[24] = (String)Constants.cs<"c",25767>();
      var10000[25] = (String)Constants.cs<"c",25768>();
      var10000[26] = (String)Constants.cs<"c",25769>();
      var10000[27] = (String)Constants.cs<"c",25770>();
      var10000[28] = (String)Constants.cs<"c",25771>();
      var10000[29] = (String)Constants.cs<"c",25772>();
      var10000[30] = (String)Constants.cs<"c",25773>();
      var10000[31] = (String)Constants.cs<"c",25774>();
      var10000[32] = (String)Constants.cs<"c",25775>();
      var10000[33] = (String)Constants.cs<"c",25776>();
      var10000[34] = (String)Constants.cs<"c",25777>();
      var10000[35] = (String)Constants.cs<"c",25778>();
      var10000[36] = (String)Constants.cs<"c",25779>();
      var10000[37] = (String)Constants.cs<"c",25780>();
      var10000[38] = (String)Constants.cs<"c",25781>();
      var10000[39] = (String)Constants.cs<"c",25782>();
      var10000[40] = (String)Constants.cs<"c",25783>();
      var10000[41] = (String)Constants.cs<"c",25784>();
      var10000[42] = (String)Constants.cs<"c",25785>();
      var10000[43] = (String)Constants.cs<"c",25786>();
      var10000[44] = (String)Constants.cs<"c",25787>();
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

            if (var12.getName().equals((String)Constants.cs<"c",25788>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",25789>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",42892>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25790>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42893>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",25791>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",25792>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",25793>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",42894>(), 0L);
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
         if (var8 != 'V' && var8 != 'S' && var8 != 218 && var8 != 206) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",25794>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",25795>()))
            .append((String)Constants.cs<"c",25796>())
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
            (String)Constants.cs<"c",25797>() + (String)Constants.cs<"c",25798>() + var1 + (String)Constants.cs<"c",25799>() + var2.toString(), var5
         );
      }
   }
}
