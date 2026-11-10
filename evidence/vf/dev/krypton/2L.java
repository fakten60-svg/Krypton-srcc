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
import net.minecraft.class_124;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class 2l {
   public static final 2l 9;
   public static final 2l 7q;
   public static final 2l 4;
   public static final 2l 7P;
   public static final 2l 7t;
   public static final 2l 7C;
   public static final 2l 3;
   public static final 2l 7y;
   public static final 2l 7;
   public static final 2l 1;
   public static final 2l 7k;
   public static final 2l 7w;
   public static final 2l 5;
   public int 6;
   public int 0;
   public int 7e;
   public int 8;
   private static int 2;
   private static final long a = dev.krypton.d.a(-8283598086885766387L, 8810054425848916551L, MethodHandles.lookup().lookupClass()).a(147322084344700L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[63];
   private static final String[] f = new String[63];

   public _l/* $VF was: 2l*/(short var1, char var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long var6 = (var4 ^ (long)Constants.cl<"c",5943>()) & (long)Constants.cl<"c",5944>();
      this(
         a<"g">((int)Constants.ci<"c",792>(), (long)Constants.cl<"c",5945>() ^ var4),
         a<"g">((int)Constants.ci<"c",793>(), (long)Constants.cl<"c",5946>() ^ var4),
         a<"g">((int)Constants.ci<"c",794>(), (long)Constants.cl<"c",5947>() ^ var4),
         a<"g">((int)Constants.ci<"c",795>(), (long)Constants.cl<"c",5948>() ^ var4),
         var6
      );
   }

   public _l/* $VF was: 2l*/(int var1, int var2, long var3, int var5) {
      var3 = a ^ var3;
      long var10001 = (var3 ^ (long)Constants.cl<"c",5949>()) & (long)Constants.cl<"c",5950>();
      int var6 = (int)(var10001 >>> 48);
      int var7 = (int)(var10001 << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      super();
      b<"a">(this, var1, (long)Constants.cl<"c",5951>(), var3);
      b<"a">(this, var2, (long)Constants.cl<"c",5952>(), var3);
      b<"a">(this, var5, (long)Constants.cl<"c",5953>(), var3);
      b<"a">(this, a<"g">((int)Constants.ci<"c",796>(), (long)Constants.cl<"c",5954>() ^ var3), (long)Constants.cl<"c",5955>(), var3);
      char var10 = (char)var6;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var8)};
      var10005[1] = var7;
      var10005[0] = Integer.valueOf(var10);
      b<"h">(this, var10005, (long)Constants.cl<"c",5956>(), var3);
   }

   public _l/* $VF was: 2l*/(int var1, int var2, int var3, int var4, long var5) {
      var5 = a ^ var5;
      long var10001 = (var5 ^ (long)Constants.cl<"c",5957>()) & (long)Constants.cl<"c",5958>();
      int var7 = (int)(var10001 >>> 48);
      int var8 = (int)(var10001 << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      super();
      b<"a">(this, var1, (long)Constants.cl<"c",5959>(), var5);
      b<"a">(this, var2, (long)Constants.cl<"c",5960>(), var5);
      b<"a">(this, var3, (long)Constants.cl<"c",5961>(), var5);
      b<"a">(this, var4, (long)Constants.cl<"c",5962>(), var5);
      char var11 = (char)var7;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var9)};
      var10005[1] = var8;
      var10005[0] = Integer.valueOf(var11);
      b<"h">(this, var10005, (long)Constants.cl<"c",5963>(), var5);
   }

   public _l/* $VF was: 2l*/(long var1, float var3, float var4, float var5, float var6) {
      var1 = a ^ var1;
      long var10001 = (var1 ^ (long)Constants.cl<"c",5964>()) & (long)Constants.cl<"c",5965>();
      int var7 = (int)(var10001 >>> 48);
      int var8 = (int)(var10001 << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      super();
      b<"a">(this, (int)(var3 * (float)Constants.cf<"c",100>()), (long)Constants.cl<"c",5966>(), var1);
      b<"a">(this, (int)(var4 * (float)Constants.cf<"c",101>()), (long)Constants.cl<"c",5967>(), var1);
      b<"a">(this, (int)(var5 * (float)Constants.cf<"c",102>()), (long)Constants.cl<"c",5968>(), var1);
      b<"a">(this, (int)(var6 * (float)Constants.cf<"c",103>()), (long)Constants.cl<"c",5969>(), var1);
      char var11 = (char)var7;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var9)};
      var10005[1] = var8;
      var10005[0] = Integer.valueOf(var11);
      b<"h">(this, var10005, (long)Constants.cl<"c",5970>(), var1);
   }

   public _l/* $VF was: 2l*/(int var1, long var2) {
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",5971>()) & (long)Constants.cl<"c",5972>();
      long var10001 = (var2 ^ (long)Constants.cl<"c",5973>()) & (long)Constants.cl<"c",5974>();
      int var6 = (int)(var10001 >>> 48);
      int var7 = (int)(var10001 << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = (var2 ^ (long)Constants.cl<"c",5975>()) & (long)Constants.cl<"c",5976>();
      long var11 = (var2 ^ (long)Constants.cl<"c",5977>()) & (long)Constants.cl<"c",5978>();
      super();
      short var10002 = (short)var6;
      Object[] var10006 = new Object[]{null, null, null, var8};
      var10006[2] = var7;
      var10006[1] = Integer.valueOf(var10002);
      var10006[0] = var1;
      b<"a">(this, b<"Ñ">(var10006, (long)Constants.cl<"c",5979>(), var2), (long)Constants.cl<"c",5980>(), var2);
      Object[] var10004 = new Object[]{null, var1};
      var10004[0] = var9;
      b<"a">(this, b<"Ñ">(var10004, (long)Constants.cl<"c",5981>(), var2), (long)Constants.cl<"c",5982>(), var2);
      var10004 = new Object[]{null, var1};
      var10004[0] = var4;
      b<"a">(this, b<"Ñ">(var10004, (long)Constants.cl<"c",5983>(), var2), (long)Constants.cl<"c",5984>(), var2);
      var10004 = new Object[]{null, var11};
      var10004[0] = var1;
      b<"a">(this, b<"Ñ">(var10004, (long)Constants.cl<"c",5985>(), var2), (long)Constants.cl<"c",5986>(), var2);
   }

   public _l/* $VF was: 2l*/(2l var1, long var2) {
      var2 = a ^ var2;
      super();
      b<"a">(this, b<"r">(var1, (long)Constants.cl<"c",5987>(), var2), (long)Constants.cl<"c",5988>(), var2);
      b<"a">(this, b<"r">(var1, (long)Constants.cl<"c",5989>(), var2), (long)Constants.cl<"c",5990>(), var2);
      b<"a">(this, b<"r">(var1, (long)Constants.cl<"c",5991>(), var2), (long)Constants.cl<"c",5992>(), var2);
      b<"a">(this, b<"r">(var1, (long)Constants.cl<"c",5993>(), var2), (long)Constants.cl<"c",5994>(), var2);
   }

   public _l/* $VF was: 2l*/(class_124 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/2l.a J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: lload 2
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 5995 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 5996 ]
      // 00f: land
      // 010: lstore 4
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 5997 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 5998 ]
      // 01a: land
      // 01b: dup2
      // 01c: bipush 48
      // 01e: lushr
      // 01f: l2i
      // 020: istore 6
      // 022: dup2
      // 023: bipush 16
      // 025: lshl
      // 026: bipush 32
      // 028: lushr
      // 029: l2i
      // 02a: istore 7
      // 02c: dup2
      // 02d: bipush 48
      // 02f: lshl
      // 030: bipush 48
      // 032: lushr
      // 033: l2i
      // 034: istore 8
      // 036: pop2
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 5999 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6000 ]
      // 03f: land
      // 040: lstore 9
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6001 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6002 ]
      // 04a: land
      // 04b: lstore 11
      // 04d: pop2
      // 04e: invokestatic dev/krypton/2l.7 ()I
      // 051: istore 13
      // 053: aload 0
      // 054: invokespecial java/lang/Object.<init> ()V
      // 057: iload 13
      // 059: ifne 1d5
      // 05c: aload 1
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6003 ]
      // 060: lload 2
      // 061: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6004 ]
      // 069: lload 2
      // 06a: lcmp
      // 06b: ifle 17f
      // 06e: ifeq 189
      // 071: aload 0
      // 072: aload 1
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6005 ]
      // 076: lload 2
      // 077: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Integer; bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6006 ]
      // 07f: lload 2
      // 080: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: iload 6
      // 087: i2s
      // 088: iload 7
      // 08a: iload 8
      // 08c: bipush 4
      // 08d: anewarray 4
      // 090: dup_x1
      // 091: swap
      // 092: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 095: bipush 3
      // 096: swap
      // 097: aastore
      // 098: dup_x1
      // 099: swap
      // 09a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09d: bipush 2
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a5: bipush 1
      // 0a6: swap
      // 0a7: aastore
      // 0a8: dup_x1
      // 0a9: swap
      // 0aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6007 ]
      // 0b3: lload 2
      // 0b4: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6008 ]
      // 0bc: lload 2
      // 0bd: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: iload 13
      // 0c4: aload 0
      // 0c5: aload 1
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6009 ]
      // 0c9: lload 2
      // 0ca: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Integer; bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6010 ]
      // 0d2: lload 2
      // 0d3: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: lload 9
      // 0da: dup2_x1
      // 0db: pop2
      // 0dc: bipush 2
      // 0dd: anewarray 4
      // 0e0: dup_x1
      // 0e1: swap
      // 0e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e5: bipush 1
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ee: bipush 0
      // 0ef: swap
      // 0f0: aastore
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6011 ]
      // 0f4: lload 2
      // 0f5: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6012 ]
      // 0fd: lload 2
      // 0fe: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 0
      // 104: aload 1
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6013 ]
      // 108: lload 2
      // 109: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Integer; bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6014 ]
      // 111: lload 2
      // 112: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: lload 4
      // 119: dup2_x1
      // 11a: pop2
      // 11b: bipush 2
      // 11c: anewarray 4
      // 11f: dup_x1
      // 120: swap
      // 121: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 124: bipush 1
      // 125: swap
      // 126: aastore
      // 127: dup_x2
      // 128: dup_x2
      // 129: pop
      // 12a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12d: bipush 0
      // 12e: swap
      // 12f: aastore
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6015 ]
      // 133: lload 2
      // 134: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6016 ]
      // 13c: lload 2
      // 13d: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 0
      // 143: aload 1
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6017 ]
      // 147: lload 2
      // 148: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Integer; bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6018 ]
      // 150: lload 2
      // 151: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: lload 11
      // 158: bipush 2
      // 159: anewarray 4
      // 15c: dup_x2
      // 15d: dup_x2
      // 15e: pop
      // 15f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 162: bipush 1
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16a: bipush 0
      // 16b: swap
      // 16c: aastore
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6019 ]
      // 170: lload 2
      // 171: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6020 ]
      // 179: lload 2
      // 17a: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ifeq 1ec
      // 182: goto 189
      // 185: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 188: athrow
      // 189: aload 0
      // 18a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 797 ]
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6021 ]
      // 190: lload 2
      // 191: lxor
      // 192: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6022 ]
      // 19a: lload 2
      // 19b: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: aload 0
      // 1a1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 798 ]
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6023 ]
      // 1a7: lload 2
      // 1a8: lxor
      // 1a9: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6024 ]
      // 1b1: lload 2
      // 1b2: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: aload 0
      // 1b8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 799 ]
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6025 ]
      // 1be: lload 2
      // 1bf: lxor
      // 1c0: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6026 ]
      // 1c8: lload 2
      // 1c9: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: goto 1d5
      // 1d1: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1d4: athrow
      // 1d5: aload 0
      // 1d6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 800 ]
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6027 ]
      // 1dc: lload 2
      // 1dd: lxor
      // 1de: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6028 ]
      // 1e6: lload 2
      // 1e7: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: return
   }

   public _l/* $VF was: 2l*/(long var1, class_5251 var3) {
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",6029>()) & (long)Constants.cl<"c",6030>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",6031>()) & (long)Constants.cl<"c",6032>();
      int var6 = (int)(var10001 >>> 48);
      int var7 = (int)(var10001 << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = (var1 ^ (long)Constants.cl<"c",6033>()) & (long)Constants.cl<"c",6034>();
      long var11 = (var1 ^ (long)Constants.cl<"c",6035>()) & (long)Constants.cl<"c",6036>();
      super();
      int var14 = b<"h">(var3, (long)Constants.cl<"c",6037>(), var1);
      short var10002 = (short)var6;
      Object[] var10006 = new Object[]{null, null, null, var8};
      var10006[2] = var7;
      var10006[1] = Integer.valueOf(var10002);
      var10006[0] = var14;
      b<"a">(this, b<"Ñ">(var10006, (long)Constants.cl<"c",6038>(), var1), (long)Constants.cl<"c",6039>(), var1);
      Object[] var10004 = new Object[]{null, b<"h">(var3, (long)Constants.cl<"c",6040>(), var1)};
      var10004[0] = var9;
      b<"a">(this, b<"Ñ">(var10004, (long)Constants.cl<"c",6041>(), var1), (long)Constants.cl<"c",6042>(), var1);
      var10004 = new Object[]{null, b<"h">(var3, (long)Constants.cl<"c",6043>(), var1)};
      var10004[0] = var4;
      b<"a">(this, b<"Ñ">(var10004, (long)Constants.cl<"c",6044>(), var1), (long)Constants.cl<"c",6045>(), var1);
      int var15 = b<"h">(var3, (long)Constants.cl<"c",6046>(), var1);
      var10004 = new Object[]{null, var11};
      var10004[0] = var15;
      b<"a">(this, b<"Ñ">(var10004, (long)Constants.cl<"c",6047>(), var1), (long)Constants.cl<"c",6048>(), var1);
   }

   public _l/* $VF was: 2l*/(class_2583 param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/2l.a J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: lload 2
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6049 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6050 ]
      // 00f: land
      // 010: lstore 4
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6051 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6052 ]
      // 01a: land
      // 01b: dup2
      // 01c: bipush 48
      // 01e: lushr
      // 01f: l2i
      // 020: istore 6
      // 022: dup2
      // 023: bipush 16
      // 025: lshl
      // 026: bipush 32
      // 028: lushr
      // 029: l2i
      // 02a: istore 7
      // 02c: dup2
      // 02d: bipush 48
      // 02f: lshl
      // 030: bipush 48
      // 032: lushr
      // 033: l2i
      // 034: istore 8
      // 036: pop2
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6053 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6054 ]
      // 03f: land
      // 040: lstore 9
      // 042: dup2
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6055 ]
      // 046: lxor
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6056 ]
      // 04a: land
      // 04b: lstore 11
      // 04d: pop2
      // 04e: invokestatic dev/krypton/2l.7 ()I
      // 051: istore 13
      // 053: aload 0
      // 054: invokespecial java/lang/Object.<init> ()V
      // 057: iload 13
      // 059: aload 1
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6057 ]
      // 05d: lload 2
      // 05e: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_5251; bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: astore 14
      // 065: ifne 19a
      // 068: aload 14
      // 06a: ifnonnull 0dc
      // 06d: goto 074
      // 070: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 073: athrow
      // 074: aload 0
      // 075: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 801 ]
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6058 ]
      // 07b: lload 2
      // 07c: lxor
      // 07d: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6059 ]
      // 085: lload 2
      // 086: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: iload 13
      // 08d: aload 0
      // 08e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 802 ]
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6060 ]
      // 094: lload 2
      // 095: lxor
      // 096: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6061 ]
      // 09e: lload 2
      // 09f: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: aload 0
      // 0a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 803 ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6062 ]
      // 0ab: lload 2
      // 0ac: lxor
      // 0ad: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6063 ]
      // 0b5: lload 2
      // 0b6: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 0
      // 0bc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 804 ]
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6064 ]
      // 0c2: lload 2
      // 0c3: lxor
      // 0c4: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6065 ]
      // 0cc: lload 2
      // 0cd: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ifeq 1cf
      // 0d5: goto 0dc
      // 0d8: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: aload 14
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6066 ]
      // 0e2: lload 2
      // 0e3: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: iload 6
      // 0ea: i2s
      // 0eb: iload 7
      // 0ed: iload 8
      // 0ef: bipush 4
      // 0f0: anewarray 4
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f8: bipush 3
      // 0f9: swap
      // 0fa: aastore
      // 0fb: dup_x1
      // 0fc: swap
      // 0fd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 100: bipush 2
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 108: bipush 1
      // 109: swap
      // 10a: aastore
      // 10b: dup_x1
      // 10c: swap
      // 10d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6067 ]
      // 116: lload 2
      // 117: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6068 ]
      // 11f: lload 2
      // 120: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 0
      // 126: aload 14
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6069 ]
      // 12b: lload 2
      // 12c: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: lload 9
      // 133: dup2_x1
      // 134: pop2
      // 135: bipush 2
      // 136: anewarray 4
      // 139: dup_x1
      // 13a: swap
      // 13b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13e: bipush 1
      // 13f: swap
      // 140: aastore
      // 141: dup_x2
      // 142: dup_x2
      // 143: pop
      // 144: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 147: bipush 0
      // 148: swap
      // 149: aastore
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6070 ]
      // 14d: lload 2
      // 14e: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6071 ]
      // 156: lload 2
      // 157: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 0
      // 15d: aload 14
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6072 ]
      // 162: lload 2
      // 163: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 4
      // 16a: dup2_x1
      // 16b: pop2
      // 16c: bipush 2
      // 16d: anewarray 4
      // 170: dup_x1
      // 171: swap
      // 172: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 175: bipush 1
      // 176: swap
      // 177: aastore
      // 178: dup_x2
      // 179: dup_x2
      // 17a: pop
      // 17b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17e: bipush 0
      // 17f: swap
      // 180: aastore
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6073 ]
      // 184: lload 2
      // 185: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6074 ]
      // 18d: lload 2
      // 18e: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: goto 19a
      // 196: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 199: athrow
      // 19a: aload 0
      // 19b: aload 14
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6075 ]
      // 1a0: lload 2
      // 1a1: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: lload 11
      // 1a8: bipush 2
      // 1a9: anewarray 4
      // 1ac: dup_x2
      // 1ad: dup_x2
      // 1ae: pop
      // 1af: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b2: bipush 1
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x1
      // 1b6: swap
      // 1b7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ba: bipush 0
      // 1bb: swap
      // 1bc: aastore
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6076 ]
      // 1c0: lload 2
      // 1c1: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6077 ]
      // 1c9: lload 2
      // 1ca: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: return
   }

   public static int _/* $VF was: 6*/(Object[] var0) {
      int var1 = (Integer)var0[2];
      long var3 = (Long)var0[1];
      int var2 = (Integer)var0[3];
      int var5 = (Integer)var0[4];
      int var6 = (Integer)var0[0];
      var3 = a ^ var3;
      return (var6 << a<"g">((int)Constants.ci<"c",805>(), (long)Constants.cl<"c",6078>() ^ var3))
         + (var1 << a<"g">((int)Constants.ci<"c",806>(), (long)Constants.cl<"c",6079>() ^ var3))
         + var2
         + (var5 << a<"g">((int)Constants.ci<"c",807>(), (long)Constants.cl<"c",6080>() ^ var3));
   }

   public static int _/* $VF was: 7*/(Object[] var0) {
      int var2 = (Integer)var0[2];
      int var1 = (Integer)var0[1];
      int var4 = (Integer)var0[3];
      int var3 = (Integer)var0[0];
      long var5 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      return var3 >> a<"g">((int)Constants.ci<"c",808>(), (long)Constants.cl<"c",6081>() ^ var5)
         & a<"g">((int)Constants.ci<"c",809>(), (long)Constants.cl<"c",6082>() ^ var5);
   }

   public static int _/* $VF was: 3*/(Object[] var0) {
      int var3 = (Integer)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return var3 >> a<"g">((int)Constants.ci<"c",810>(), (long)Constants.cl<"c",6083>() ^ var1)
         & a<"g">((int)Constants.ci<"c",811>(), (long)Constants.cl<"c",6084>() ^ var1);
   }

   public static int _/* $VF was: 4*/(Object[] var0) {
      int var3 = (Integer)var0[1];
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return var3 & a<"g">((int)Constants.ci<"c",812>(), (long)Constants.cl<"c",6085>() ^ var1);
   }

   public static int _/* $VF was: 2*/(Object[] var0) {
      int var3 = (Integer)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      return var3 >> a<"g">((int)Constants.ci<"c",813>(), (long)Constants.cl<"c",6086>() ^ var1)
         & a<"g">((int)Constants.ci<"c",814>(), (long)Constants.cl<"c",6087>() ^ var1);
   }

   public static 2l _/* $VF was: 5*/(Object[] var0) {
      double var5 = (Double)var0[2];
      double var7 = (Double)var0[3];
      long var3 = (Long)var0[1];
      double var1 = (Double)var0[0];
      var3 = a ^ var3;
      long var9 = (var3 ^ (long)Constants.cl<"c",6088>()) & (long)Constants.cl<"c",6089>();
      long var11 = (var3 ^ (long)Constants.cl<"c",6090>()) & (long)Constants.cl<"c",6091>();
      int var13 = 7();

      label107: {
         double var10000;
         label102: {
            try {
               var10000 = var5;
               if (var13 != 0) {
                  break label102;
               }

               if (var5 <= (double)Constants.cd<"c",251>()) {
                  break label107;
               }
            } catch (NumberFormatException var32) {
               throw a(var32);
            }

            var10000 = var1;
         }

         double var14 = var10000;

         label92: {
            double var10001;
            label91: {
               label90: {
                  try {
                     var10000 = var14;
                     if (var13 != 0) {
                        break label92;
                     }

                     var10001 = (double)Constants.cd<"c",252>();
                     if ((long)Constants.cl<"c",6096>() < var3) {
                        break label91;
                     }

                     if (!(var14 >= var10001)) {
                        break label90;
                     }
                  } catch (NumberFormatException var31) {
                     throw a(var31);
                  }

                  var14 = (double)Constants.cd<"c",253>();
               }

               var10000 = var14;
               var10001 = (double)Constants.cd<"c",254>();
            }

            var14 = var10000 / var10001;
            var10000 = var14;
         }

         double var25;
         double var27;
         double var29;
         label79: {
            double var16;
            double var18;
            label78: {
               label109: {
                  label76: {
                     double var20;
                     label75: {
                        double var37;
                        label110: {
                           label73: {
                              label111: {
                                 label112: {
                                    int var24 = (int)var10000;
                                    double var22 = var14 - var24;
                                    var16 = var7 * ((double)Constants.cd<"c",255>() - var5);
                                    var18 = var7 * ((double)Constants.cd<"c",256>() - var5 * var22);
                                    var20 = var7 * ((double)Constants.cd<"c",257>() - var5 * ((double)Constants.cd<"c",258>() - var22));
                                    switch (var24) {
                                       case 0:
                                          var25 = var7;
                                          if (var3 >= (long)Constants.cl<"c",6097>()) {
                                             break;
                                          }

                                          var27 = var20;
                                          var29 = var16;
                                          if (var13 == 0) {
                                             break label79;
                                          }
                                       case 1:
                                          var25 = var18;
                                          break;
                                       case 2:
                                          break label112;
                                       case 3:
                                          break label73;
                                       case 4:
                                          break label75;
                                       case 5:
                                       default:
                                          break label109;
                                    }

                                    var35 = var13;
                                    var27 = var7;
                                    if (var3 >= (long)Constants.cl<"c",6098>()) {
                                       break label111;
                                    }

                                    var29 = var16;
                                    if (var13 == 0) {
                                       break label79;
                                    }
                                 }

                                 var25 = var16;
                                 var35 = var13;
                                 var37 = var7;
                                 if ((long)Constants.cl<"c",6099>() < var3) {
                                    break label110;
                                 }

                                 var27 = var7;
                              }

                              var29 = var20;
                              if (var35 == 0) {
                                 break label79;
                              }
                           }

                           var10000 = var16;
                           if ((long)Constants.cl<"c",6100>() <= var3) {
                              break label76;
                           }

                           var25 = var16;
                           var35 = var13;
                           var37 = var18;
                        }

                        var27 = var37;
                        var29 = var7;
                        if (var35 == 0) {
                           break label79;
                        }
                     }

                     var10000 = var20;
                  }

                  if ((long)Constants.cl<"c",6101>() <= var3) {
                     break label78;
                  }

                  var25 = var10000;
                  var27 = var16;
                  var29 = var7;
                  if (var13 == 0) {
                     break label79;
                  }
               }

               var10000 = var7;
            }

            var25 = var10000;
            var27 = var16;
            var29 = var18;
         }

         Object[] var40 = new Object[]{null, var25};
         var40[0] = var9;
         int var38 = b<"Ñ">(var40, (long)Constants.cl<"c",6102>(), var3);
         Object[] var41 = new Object[]{null, var27};
         var41[0] = var9;
         int var39 = b<"Ñ">(var41, (long)Constants.cl<"c",6103>(), var3);
         Object[] var42 = new Object[]{null, var29};
         var42[0] = var9;
         return new 2l(
            var38,
            var39,
            b<"Ñ">(var42, (long)Constants.cl<"c",6104>(), var3),
            a<"g">((int)Constants.ci<"c",816>(), (long)Constants.cl<"c",6105>() ^ var3),
            var11
         );
      }

      Object[] var10005 = new Object[]{null, var7};
      var10005[0] = var9;
      int var10002 = b<"Ñ">(var10005, (long)Constants.cl<"c",6092>(), var3);
      Object[] var10006 = new Object[]{null, var7};
      var10006[0] = var9;
      int var10003 = b<"Ñ">(var10006, (long)Constants.cl<"c",6093>(), var3);
      Object[] var10007 = new Object[]{null, var7};
      var10007[0] = var9;
      return new 2l(
         var10002,
         var10003,
         b<"Ñ">(var10007, (long)Constants.cl<"c",6094>(), var3),
         a<"g">((int)Constants.ci<"c",815>(), (long)Constants.cl<"c",6095>() ^ var3),
         var11
      );
   }

   private static int _/* $VF was: 9*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return (int)b<"Ñ">(
         b<"Ñ">(
               (double)Constants.cd<"c",259>(),
               b<"Ñ">((double)Constants.cd<"c",260>(), (Double)var0[1], (long)Constants.cl<"c",6106>(), var1),
               (long)Constants.cl<"c",6107>(),
               var1
            )
            * (double)Constants.cd<"c",261>(),
         (long)Constants.cl<"c",6108>(),
         var1
      );
   }

   public static float[] _/* $VF was: 3*/(Object[] var0) {
      float[] var6 = (float[])var0[4];
      int var2 = (Integer)var0[0];
      long var3 = (Long)var0[3];
      int var5 = (Integer)var0[2];
      int var1 = (Integer)var0[1];
      var3 = a ^ var3;
      if (var6 == null) {
         var6 = new float[3];
      }

      int var7;
      int var8;
      float var9;
      float var10;
      label57: {
         label56: {
            var7 = b<"Ñ">(var2, b<"Ñ">(var1, var5, (long)Constants.cl<"c",6109>(), var3), (long)Constants.cl<"c",6110>(), var3);
            var8 = b<"Ñ">(var2, b<"Ñ">(var1, var5, (long)Constants.cl<"c",6111>(), var3), (long)Constants.cl<"c",6112>(), var3);
            var9 = var7 / (float)Constants.cf<"c",104>();
            int var10000 = var7;
            if ((long)Constants.cl<"c",6113>() > var3) {
               if (var7 == 0) {
                  break label56;
               }

               var10000 = var7 - var8;
            }

            var10 = (float)var10000 / var7;
            if ((long)Constants.cl<"c",6114>() > var3) {
               break label57;
            }
         }

         var10 = (float)Constants.cf<"c",105>();
      }

      float var11;
      label61: {
         float var17 = var10;
         if ((long)Constants.cl<"c",6115>() >= var3) {
            if (var10 == (float)Constants.cf<"c",106>()) {
               var11 = (float)Constants.cf<"c",107>();
               if ((long)Constants.cl<"c",6116>() >= var3) {
                  break label61;
               }
            }

            var17 = (float)(var7 - var2) / (var7 - var8);
         }

         label62: {
            float var12 = var17;
            float var13 = (float)(var7 - var1) / (var7 - var8);
            float var14 = (float)(var7 - var5) / (var7 - var8);
            int var18 = var2;
            if ((long)Constants.cl<"c",6117>() >= var3) {
               if (var2 == var7) {
                  var11 = var14 - var13;
                  if (var3 <= (long)Constants.cl<"c",6118>()) {
                     break label62;
                  }
               }

               var18 = var1;
            }

            if (var18 == var7) {
               var11 = (float)Constants.cf<"c",108>() + var12 - var14;
               if ((long)Constants.cl<"c",6119>() >= var3) {
                  break label62;
               }
            }

            var11 = (float)Constants.cf<"c",109>() + var13 - var12;
         }

         var11 /= (float)Constants.cf<"c",110>();
         if (var3 > (long)Constants.cl<"c",6120>()) {
            return var6;
         }

         if (var11 < (float)Constants.cf<"c",111>()) {
            var11 += (float)Constants.cf<"c",112>();
         }
      }

      var6[0] = var11;
      var6[1] = var10;
      var6[2] = var9;
      return var6;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static int _/* $VF was: 0*/(Object[] var0) {
      long var3 = (Long)var0[3];
      float var1 = (Float)var0[2];
      float var5 = (Float)var0[0];
      float var2 = (Float)var0[1];
      var3 = a ^ var3;
      int var7 = 0;
      int var10000 = 7();
      int var8 = 0;
      int var9 = 0;
      int var6 = var10000;

      label104: {
         float var10001;
         label103: {
            label113: {
               try {
                  var21 = var2;
                  if (var6 != 0) {
                     break label104;
                  }

                  var10001 = (float)Constants.cf<"c",113>();
                  if (var3 > (long)Constants.cl<"c",6121>()) {
                     break label103;
                  }

                  if (var2 != var10001) {
                     break label113;
                  }
               } catch (NumberFormatException var19) {
                  throw a(var19);
               }

               var10000 = (int)(var1 * (float)Constants.cf<"c",114>() + (float)Constants.cf<"c",115>());
               if ((long)Constants.cl<"c",6122>() < var3) {
                  return var10000 | var9;
               }

               var9 = var10000;
               var8 = var10000;
               var7 = var10000;

               try {
                  if (var6 == 0) {
                     return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
                        | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
                        | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
                        | var9;
                  }
               } catch (NumberFormatException var18) {
                  throw a(var18);
               }
            }

            try {
               var21 = var5 - (float)b<"Ñ">(var5, (long)Constants.cl<"c",6123>(), var3);
               var10001 = (float)Constants.cf<"c",116>();
            } catch (NumberFormatException var16) {
               throw a(var16);
            }
         }

         try {
            var21 *= var10001;
         } catch (NumberFormatException var15) {
            throw a(var15);
         }
      }

      float var10 = var21;
      float var11 = var10 - (float)b<"Ñ">(var10, (long)Constants.cl<"c",6124>(), var3);
      float var12 = var1 * ((float)Constants.cf<"c",117>() - var2);
      float var13 = var1 * ((float)Constants.cf<"c",118>() - var2 * var11);
      float var14 = var1 * ((float)Constants.cf<"c",119>() - var2 * ((float)Constants.cf<"c",120>() - var11));

      label115: {
         label116: {
            label117: {
               label118: {
                  label119: {
                     try {
                        var10000 = (int)var10;
                        if (var6 != 0) {
                           return var10000;
                        }

                        switch (var10000) {
                           case 0:
                              break;
                           case 1:
                              break label119;
                           case 2:
                              break label118;
                           case 3:
                              break label117;
                           case 4:
                              break label116;
                           case 5:
                              break label115;
                           default:
                              return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
                                 | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
                                 | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
                                 | var9;
                        }
                     } catch (NumberFormatException var17) {
                        throw a(var17);
                     }

                     var7 = (int)(var1 * (float)Constants.cf<"c",121>() + (float)Constants.cf<"c",122>());
                     if (var3 >= (long)Constants.cl<"c",6125>()) {
                        return var6 | var9;
                     }

                     var8 = (int)(var14 * (float)Constants.cf<"c",123>() + (float)Constants.cf<"c",124>());
                     var9 = (int)(var12 * (float)Constants.cf<"c",125>() + (float)Constants.cf<"c",126>());
                     if (var6 == 0) {
                        return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
                           | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
                           | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
                           | var9;
                     }
                  }

                  var7 = (int)(var13 * (float)Constants.cf<"c",127>() + (float)Constants.cf<"c",128>());
                  var8 = (int)(var1 * (float)Constants.cf<"c",129>() + (float)Constants.cf<"c",130>());
                  int var24 = (int)(var12 * (float)Constants.cf<"c",131>() + (float)Constants.cf<"c",132>());
                  if ((long)Constants.cl<"c",6126>() <= var3) {
                     return var6 | var24;
                  }

                  var9 = var24;
                  if (var6 == 0) {
                     return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
                        | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
                        | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
                        | var9;
                  }
               }

               var7 = (int)(var12 * (float)Constants.cf<"c",133>() + (float)Constants.cf<"c",134>());
               var8 = (int)(var1 * (float)Constants.cf<"c",135>() + (float)Constants.cf<"c",136>());
               int var25 = (int)(var14 * (float)Constants.cf<"c",137>() + (float)Constants.cf<"c",138>());
               if ((long)Constants.cl<"c",6127>() <= var3) {
                  return var6 | var25;
               }

               var9 = var25;
               if (var6 == 0) {
                  return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
                     | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
                     | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
                     | var9;
               }
            }

            var7 = (int)(var12 * (float)Constants.cf<"c",139>() + (float)Constants.cf<"c",140>());
            var8 = (int)(var13 * (float)Constants.cf<"c",141>() + (float)Constants.cf<"c",142>());
            int var26 = (int)(var1 * (float)Constants.cf<"c",143>() + (float)Constants.cf<"c",144>());
            if ((long)Constants.cl<"c",6128>() <= var3) {
               return var6 | var26;
            }

            var9 = var26;
            if (var6 == 0) {
               return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
                  | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
                  | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
                  | var9;
            }
         }

         var7 = (int)(var14 * (float)Constants.cf<"c",145>() + (float)Constants.cf<"c",146>());
         var8 = (int)(var12 * (float)Constants.cf<"c",147>() + (float)Constants.cf<"c",148>());
         int var27 = (int)(var1 * (float)Constants.cf<"c",149>() + (float)Constants.cf<"c",150>());
         if ((long)Constants.cl<"c",6129>() < var3) {
            return var6 | var27;
         }

         var9 = var27;
         if (var6 == 0) {
            return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
               | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
               | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
               | var9;
         }
      }

      var7 = (int)(var1 * (float)Constants.cf<"c",151>() + (float)Constants.cf<"c",152>());
      var8 = (int)(var12 * (float)Constants.cf<"c",153>() + (float)Constants.cf<"c",154>());
      var9 = (int)(var13 * (float)Constants.cf<"c",155>() + (float)Constants.cf<"c",156>());
      return a<"g">((int)Constants.ci<"c",817>(), (long)Constants.cl<"c",6130>() ^ var3)
         | var7 << a<"g">((int)Constants.ci<"c",818>(), (long)Constants.cl<"c",6131>() ^ var3)
         | var8 << a<"g">((int)Constants.ci<"c",819>(), (long)Constants.cl<"c",6132>() ^ var3)
         | var9;
   }

   public static 2l _/* $VF was: 2*/(Object[] var0) {
      float var2 = (Float)var0[2];
      float var5 = (Float)var0[0];
      float var1 = (Float)var0[1];
      long var3 = (Long)var0[3];
      var3 = a ^ var3;
      long var6 = (var3 ^ (long)Constants.cl<"c",6133>()) & (long)Constants.cl<"c",6134>();
      long var8 = (var3 ^ (long)Constants.cl<"c",6135>()) & (long)Constants.cl<"c",6136>();
      Object[] var10005 = new Object[]{null, null, null, var6};
      var10005[2] = var2;
      var10005[1] = var1;
      var10005[0] = var5;
      int var10 = b<"Ñ">(var10005, (long)Constants.cl<"c",6137>(), var3);
      return new 2l(
         var10 >> a<"g">((int)Constants.ci<"c",820>(), (long)Constants.cl<"c",6138>() ^ var3)
            & a<"g">((int)Constants.ci<"c",821>(), (long)Constants.cl<"c",6139>() ^ var3),
         var10 >> a<"g">((int)Constants.ci<"c",822>(), (long)Constants.cl<"c",6140>() ^ var3)
            & a<"g">((int)Constants.ci<"c",823>(), (long)Constants.cl<"c",6141>() ^ var3),
         var10 & a<"g">((int)Constants.ci<"c",824>(), (long)Constants.cl<"c",6142>() ^ var3),
         a<"g">((int)Constants.ci<"c",825>(), (long)Constants.cl<"c",6143>() ^ var3),
         var8
      );
   }

   public 2l _/* $VF was: 6*/(Object[] var1) {
      long var6 = (Long)var1[0];
      var6 = a ^ var6;
      long var10001 = (var6 ^ (long)Constants.cl<"c",6144>()) & (long)Constants.cl<"c",6145>();
      int var8 = (int)(var10001 >>> 48);
      int var9 = (int)(var10001 << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      b<"a">(this, (Integer)var1[1], (long)Constants.cl<"c",6146>(), var6);
      b<"a">(this, (Integer)var1[2], (long)Constants.cl<"c",6147>(), var6);
      b<"a">(this, (Integer)var1[3], (long)Constants.cl<"c",6148>(), var6);
      b<"a">(this, (Integer)var1[4], (long)Constants.cl<"c",6149>(), var6);
      char var12 = (char)var8;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var10)};
      var10005[1] = var9;
      var10005[0] = Integer.valueOf(var12);
      b<"h">(this, var10005, (long)Constants.cl<"c",6150>(), var6);
      return this;
   }

   public 2l _/* $VF was: 3*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      long var10001 = (var3 ^ (long)Constants.cl<"c",6151>()) & (long)Constants.cl<"c",6152>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      b<"a">(this, (Integer)var1[1], (long)Constants.cl<"c",6153>(), var3);
      char var9 = (char)var5;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var7)};
      var10005[1] = var6;
      var10005[0] = Integer.valueOf(var9);
      b<"h">(this, var10005, (long)Constants.cl<"c",6154>(), var3);
      return this;
   }

   public 2l _P/* $VF was: 3P*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = a ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",6155>()) & (long)Constants.cl<"c",6156>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      b<"a">(this, (Integer)var1[0], (long)Constants.cl<"c",6157>(), var2);
      char var9 = (char)var5;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var7)};
      var10005[1] = var6;
      var10005[0] = Integer.valueOf(var9);
      b<"h">(this, var10005, (long)Constants.cl<"c",6158>(), var2);
      return this;
   }

   public 2l _Q/* $VF was: 3Q*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      long var10001 = (var3 ^ (long)Constants.cl<"c",6159>()) & (long)Constants.cl<"c",6160>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      b<"a">(this, (Integer)var1[0], (long)Constants.cl<"c",6161>(), var3);
      char var9 = (char)var5;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var7)};
      var10005[1] = var6;
      var10005[0] = Integer.valueOf(var9);
      b<"h">(this, var10005, (long)Constants.cl<"c",6162>(), var3);
      return this;
   }

   public 2l _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",6163>()) & (long)Constants.cl<"c",6164>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      b<"a">(this, (Integer)var1[1], (long)Constants.cl<"c",6165>(), var2);
      char var9 = (char)var5;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var7)};
      var10005[1] = var6;
      var10005[0] = Integer.valueOf(var9);
      b<"h">(this, var10005, (long)Constants.cl<"c",6166>(), var2);
      return this;
   }

   public 2l _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[1];
      int var4 = (Integer)var1[0];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",6167>()) & (long)Constants.cl<"c",6168>();
      long var7 = (var2 ^ (long)Constants.cl<"c",6169>()) & (long)Constants.cl<"c",6170>();
      long var10001 = (var2 ^ (long)Constants.cl<"c",6171>()) & (long)Constants.cl<"c",6172>();
      int var9 = (int)(var10001 >>> 48);
      int var10 = (int)(var10001 << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);
      long var12 = (var2 ^ (long)Constants.cl<"c",6173>()) & (long)Constants.cl<"c",6174>();
      long var14 = (var2 ^ (long)Constants.cl<"c",6175>()) & (long)Constants.cl<"c",6176>();
      int var10002 = (short)var9;
      Object[] var10006 = new Object[]{null, null, null, var11};
      var10006[2] = var10;
      var10006[1] = var10002;
      var10006[0] = var4;
      var10002 = b<"Ñ">(var10006, (long)Constants.cl<"c",6177>(), var2);
      var10006 = new Object[]{null, var4};
      var10006[0] = var12;
      int var10003 = b<"Ñ">(var10006, (long)Constants.cl<"c",6178>(), var2);
      Object[] var10007 = new Object[]{null, var4};
      var10007[0] = var7;
      int var10004 = b<"Ñ">(var10007, (long)Constants.cl<"c",6179>(), var2);
      Object[] var10008 = new Object[]{null, var14};
      var10008[0] = var4;
      var10007 = new Object[]{null, null, null, null, b<"Ñ">(var10008, (long)Constants.cl<"c",6180>(), var2)};
      var10007[3] = var10004;
      var10007[2] = var10003;
      var10007[1] = var10002;
      var10007[0] = var5;
      return b<"h">(this, var10007, (long)Constants.cl<"c",6181>(), var2);
   }

   public 2l _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[1];
      2l var4 = (2l)var1[0];
      var2 = a ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",6182>()) & (long)Constants.cl<"c",6183>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      b<"a">(this, b<"r">(var4, (long)Constants.cl<"c",6184>(), var2), (long)Constants.cl<"c",6185>(), var2);
      b<"a">(this, b<"r">(var4, (long)Constants.cl<"c",6186>(), var2), (long)Constants.cl<"c",6187>(), var2);
      b<"a">(this, b<"r">(var4, (long)Constants.cl<"c",6188>(), var2), (long)Constants.cl<"c",6189>(), var2);
      b<"a">(this, b<"r">(var4, (long)Constants.cl<"c",6190>(), var2), (long)Constants.cl<"c",6191>(), var2);
      char var9 = (char)var5;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var7)};
      var10005[1] = var6;
      var10005[0] = Integer.valueOf(var9);
      b<"h">(this, var10005, (long)Constants.cl<"c",6192>(), var2);
      return this;
   }

   public boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/2l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/2l.7 ()I
      // 015: istore 5
      // 017: aload 1
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/lang/String
      // 01d: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 4921 ]
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6193 ]
      // 023: lload 2
      // 024: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: astore 6
      // 02b: aload 6
      // 02d: iload 5
      // 02f: ifne 068
      // 032: arraylength
      // 033: bipush 3
      // 034: if_icmpeq 066
      // 037: goto 03e
      // 03a: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 03d: athrow
      // 03e: aload 6
      // 040: iload 5
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6194 ]
      // 045: lload 2
      // 046: lcmp
      // 047: ifle 069
      // 04a: ifne 068
      // 04d: goto 054
      // 050: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 053: athrow
      // 054: arraylength
      // 055: bipush 4
      // 056: if_icmpeq 066
      // 059: goto 060
      // 05c: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 05f: athrow
      // 060: bipush 0
      // 061: ireturn
      // 062: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 065: athrow
      // 066: aload 6
      // 068: bipush 0
      // 069: aaload
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6195 ]
      // 06d: lload 2
      // 06e: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: istore 7
      // 075: aload 6
      // 077: bipush 1
      // 078: aaload
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6196 ]
      // 07c: lload 2
      // 07d: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: istore 8
      // 084: aload 6
      // 086: bipush 2
      // 087: aaload
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6197 ]
      // 08b: lload 2
      // 08c: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: istore 9
      // 093: aload 6
      // 095: iload 5
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6198 ]
      // 09a: lload 2
      // 09b: lcmp
      // 09c: iflt 0b8
      // 09f: ifne 0b7
      // 0a2: arraylength
      // 0a3: bipush 4
      // 0a4: if_icmpne 0c5
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ad: athrow
      // 0ae: aload 6
      // 0b0: goto 0b7
      // 0b3: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0b6: athrow
      // 0b7: bipush 3
      // 0b8: aaload
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6199 ]
      // 0bc: lload 2
      // 0bd: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: goto 0cf
      // 0c5: aload 0
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6200 ]
      // 0c9: lload 2
      // 0ca: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: istore 10
      // 0d1: aload 0
      // 0d2: iload 7
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6201 ]
      // 0d7: lload 2
      // 0d8: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: aload 0
      // 0de: iload 8
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6202 ]
      // 0e3: lload 2
      // 0e4: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: aload 0
      // 0ea: iload 9
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6203 ]
      // 0ef: lload 2
      // 0f0: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 0
      // 0f6: iload 10
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6204 ]
      // 0fb: lload 2
      // 0fc: invokedynamic a (Ljava/lang/Object;IJJ)V bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: bipush 1
      // 102: ireturn
      // 103: astore 7
      // 105: bipush 0
      // 106: ireturn
   }

   public 2l _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",6205>()) & (long)Constants.cl<"c",6206>();
      return new 2l(
         b<"r">(this, (long)Constants.cl<"c",6207>(), var2),
         b<"r">(this, (long)Constants.cl<"c",6208>(), var2),
         b<"r">(this, (long)Constants.cl<"c",6209>(), var2),
         b<"r">(this, (long)Constants.cl<"c",6210>(), var2),
         var4
      );
   }

   public class_5251 _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",6211>()) & (long)Constants.cl<"c",6212>();
      return b<"Ñ">(b<"h">(this, new Object[]{var4}, (long)Constants.cl<"c",6213>(), var2), (long)Constants.cl<"c",6214>(), var2);
   }

   public class_2583 _/* $VF was: 0*/(Object[] var1) {
      int var2 = (Integer)var1[0];
      long var3 = (Long)var1[1];
      long var5 = ((long)var2 << 56 | var3 << 8 >>> 8) ^ a;
      long var7 = (var5 ^ (long)Constants.cl<"c",6215>()) & (long)Constants.cl<"c",6216>();
      return b<"h">(
         b<"O">((long)Constants.cl<"c",6217>(), var5),
         b<"h">(this, new Object[]{var7}, (long)Constants.cl<"c",6218>(), var5),
         (long)Constants.cl<"c",6219>(),
         var5
      );
   }

   public class_2583 _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",6220>()) & (long)Constants.cl<"c",6221>();
      return b<"h">((class_2583)var1[1], b<"h">(this, new Object[]{var5}, (long)Constants.cl<"c",6222>(), var2), (long)Constants.cl<"c",6223>(), var2);
   }

   public int _/* $VF was: 5*/(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      long var5 = ((long)var4 << 48 | var2 << 16 >>> 16) ^ a;
      return b<"r">(this, (long)Constants.cl<"c",6224>(), var5);
   }

   public int _a/* $VF was: 9a*/(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var3 = (Integer)var1[1];
      int var2 = (Integer)var1[0];
      long var5 = ((long)var2 << 56 | (long)var3 << 32 >>> 8 | (long)var4 << 40 >>> 40) ^ a;
      return b<"r">(this, (long)Constants.cl<"c",6225>(), var5);
   }

   public int _5/* $VF was: 95*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"r">(this, (long)Constants.cl<"c",6226>(), var2);
   }

   public int _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"r">(this, (long)Constants.cl<"c",6227>(), var2);
   }

   public int _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",6228>()) & (long)Constants.cl<"c",6229>();
      return b<"h">(this, new Object[]{var4}, (long)Constants.cl<"c",6230>(), var2);
   }

   public 2l _Q/* $VF was: 4Q*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/2l.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6231 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6232 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: bipush 3
      // 020: istore 7
      // 022: aload 0
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6233 ]
      // 026: lload 2
      // 027: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: istore 8
      // 02e: invokestatic dev/krypton/2l.9 ()I
      // 031: aload 0
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6234 ]
      // 035: lload 2
      // 036: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: istore 9
      // 03d: istore 6
      // 03f: aload 0
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6235 ]
      // 043: lload 2
      // 044: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: istore 10
      // 04b: iload 8
      // 04d: iload 6
      // 04f: ifeq 0b4
      // 052: ifne 0b2
      // 055: goto 05c
      // 058: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 05b: athrow
      // 05c: iload 9
      // 05e: iload 6
      // 060: ifeq 0b4
      // 063: goto 06a
      // 066: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 069: athrow
      // 06a: ifne 0b2
      // 06d: goto 074
      // 070: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 073: athrow
      // 074: iload 10
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6236 ]
      // 079: lload 2
      // 07a: lcmp
      // 07b: iflt 0b4
      // 07e: iload 6
      // 080: ifeq 0b4
      // 083: goto 08a
      // 086: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 089: athrow
      // 08a: ifne 0b2
      // 08d: goto 094
      // 090: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 093: athrow
      // 094: new dev/krypton/2l
      // 097: dup
      // 098: iload 7
      // 09a: iload 7
      // 09c: iload 7
      // 09e: aload 0
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6237 ]
      // 0a2: lload 2
      // 0a3: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: lload 4
      // 0aa: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 0ad: areturn
      // 0ae: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0b1: athrow
      // 0b2: iload 8
      // 0b4: iload 6
      // 0b6: ifeq 0eb
      // 0b9: ifle 0e9
      // 0bc: goto 0c3
      // 0bf: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0c2: athrow
      // 0c3: iload 8
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6238 ]
      // 0c8: lload 2
      // 0c9: lcmp
      // 0ca: iflt 0eb
      // 0cd: iload 6
      // 0cf: ifeq 0eb
      // 0d2: goto 0d9
      // 0d5: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0d8: athrow
      // 0d9: iload 7
      // 0db: if_icmpge 0e9
      // 0de: goto 0e5
      // 0e1: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0e4: athrow
      // 0e5: iload 7
      // 0e7: istore 8
      // 0e9: iload 9
      // 0eb: iload 6
      // 0ed: ifeq 122
      // 0f0: ifle 120
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0f9: athrow
      // 0fa: iload 9
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6239 ]
      // 0ff: lload 2
      // 100: lcmp
      // 101: ifle 122
      // 104: iload 6
      // 106: ifeq 122
      // 109: goto 110
      // 10c: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 10f: athrow
      // 110: iload 7
      // 112: if_icmpge 120
      // 115: goto 11c
      // 118: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 11b: athrow
      // 11c: iload 7
      // 11e: istore 9
      // 120: iload 10
      // 122: iload 6
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6240 ]
      // 127: lload 2
      // 128: lcmp
      // 129: ifle 13d
      // 12c: ifeq 13b
      // 12f: ifle 15f
      // 132: goto 139
      // 135: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 138: athrow
      // 139: iload 10
      // 13b: iload 6
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6241 ]
      // 140: lload 2
      // 141: lcmp
      // 142: ifle 14a
      // 145: ifeq 15d
      // 148: iload 7
      // 14a: if_icmpge 15f
      // 14d: goto 154
      // 150: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 153: athrow
      // 154: iload 7
      // 156: goto 15d
      // 159: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 15c: athrow
      // 15d: istore 10
      // 15f: new dev/krypton/2l
      // 162: dup
      // 163: iload 8
      // 165: i2d
      // 166: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 262 ]
      // 169: ddiv
      // 16a: d2i
      // 16b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 826 ]
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6242 ]
      // 171: lload 2
      // 172: lxor
      // 173: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6243 ]
      // 17b: lload 2
      // 17c: invokedynamic Ñ (IIJJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: iload 9
      // 183: i2d
      // 184: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 263 ]
      // 187: ddiv
      // 188: d2i
      // 189: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 827 ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6244 ]
      // 18f: lload 2
      // 190: lxor
      // 191: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6245 ]
      // 199: lload 2
      // 19a: invokedynamic Ñ (IIJJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: iload 10
      // 1a1: i2d
      // 1a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 264 ]
      // 1a5: ddiv
      // 1a6: d2i
      // 1a7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 828 ]
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6246 ]
      // 1ad: lload 2
      // 1ae: lxor
      // 1af: invokedynamic g (IJ)I bsm=dev/krypton/2l.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6247 ]
      // 1b7: lload 2
      // 1b8: invokedynamic Ñ (IIJJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: aload 0
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6248 ]
      // 1c1: lload 2
      // 1c2: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: lload 4
      // 1c9: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 1cc: areturn
   }

   public 2l _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",6249>()) & (long)Constants.cl<"c",6250>();
      return new 2l(
         b<"Ñ">((int)(b<"r">(this, (long)Constants.cl<"c",6251>(), var2) * (double)Constants.cd<"c",265>()), 0, (long)Constants.cl<"c",6252>(), var2),
         b<"Ñ">((int)(b<"r">(this, (long)Constants.cl<"c",6253>(), var2) * (double)Constants.cd<"c",266>()), 0, (long)Constants.cl<"c",6254>(), var2),
         b<"Ñ">((int)(b<"r">(this, (long)Constants.cl<"c",6255>(), var2) * (double)Constants.cd<"c",267>()), 0, (long)Constants.cl<"c",6256>(), var2),
         b<"r">(this, (long)Constants.cl<"c",6257>(), var2),
         var4
      );
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void _/* $VF was: 8*/(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var3 = (Integer)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = ((long)var3 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;

      2l var10000;
      long var10001;
      label133: {
         label132: {
            try {
               if (b<"r">(this, (long)Constants.cl<"c",6258>(), var5) < 0) {
                  b<"a">(this, a<"g">((int)Constants.ci<"c",829>(), (long)Constants.cl<"c",6259>() ^ var5), (long)Constants.cl<"c",6260>(), var5);
                  break label132;
               }
            } catch (NumberFormatException var21) {
               throw a(var21);
            }

            try {
               var10000 = this;
               var10001 = (long)Constants.cl<"c",6261>();
               if (var4 >= 0) {
                  break label133;
               }

               if (b<"r">(this, var10001, var5) > a<"g">((int)Constants.ci<"c",830>(), (long)Constants.cl<"c",6262>() ^ var5)) {
                  b<"a">(this, a<"g">((int)Constants.ci<"c",831>(), (long)Constants.cl<"c",6263>() ^ var5), (long)Constants.cl<"c",6264>(), var5);
               }
            } catch (NumberFormatException var20) {
               throw a(var20);
            }
         }

         try {
            var10000 = this;
            var10001 = (long)Constants.cl<"c",6265>();
         } catch (NumberFormatException var11) {
            throw a(var11);
         }
      }

      label121: {
         label120: {
            label137: {
               long var10002;
               label118: {
                  label117: {
                     label116: {
                        try {
                           if (var2 <= 0) {
                              break label116;
                           }

                           if (b<"r">(var10000, var10001, var5) < 0) {
                              b<"a">(this, a<"g">((int)Constants.ci<"c",832>(), (long)Constants.cl<"c",6266>() ^ var5), (long)Constants.cl<"c",6267>(), var5);
                              break label117;
                           }
                        } catch (NumberFormatException var19) {
                           throw a(var19);
                        }

                        try {
                           var10000 = this;
                           var10001 = (long)Constants.cl<"c",6268>();
                        } catch (NumberFormatException var10) {
                           throw a(var10);
                        }
                     }

                     try {
                        var10002 = var5;
                        if (var3 < 0) {
                           break label118;
                        }

                        if (b<"r">(var10000, var10001, var5) > a<"g">((int)Constants.ci<"c",833>(), (long)Constants.cl<"c",6269>() ^ var5)) {
                           b<"a">(this, a<"g">((int)Constants.ci<"c",834>(), (long)Constants.cl<"c",6270>() ^ var5), (long)Constants.cl<"c",6271>(), var5);
                        }
                     } catch (NumberFormatException var18) {
                        throw a(var18);
                     }
                  }

                  try {
                     var10000 = this;
                     var10001 = (long)Constants.cl<"c",6272>();
                     if (var4 > 0) {
                        break label137;
                     }

                     var10002 = var5;
                  } catch (NumberFormatException var16) {
                     throw a(var16);
                  }
               }

               try {
                  if (b<"r">(var10000, var10001, var10002) < 0) {
                     b<"a">(this, a<"g">((int)Constants.ci<"c",835>(), (long)Constants.cl<"c",6273>() ^ var5), (long)Constants.cl<"c",6274>(), var5);
                     break label120;
                  }
               } catch (NumberFormatException var17) {
                  throw a(var17);
               }

               try {
                  var10000 = this;
                  if (var2 < 0) {
                     break label121;
                  }

                  var10001 = (long)Constants.cl<"c",6275>();
               } catch (NumberFormatException var15) {
                  throw a(var15);
               }
            }

            try {
               if (b<"r">(var10000, var10001, var5) > a<"g">((int)Constants.ci<"c",836>(), (long)Constants.cl<"c",6276>() ^ var5)) {
                  b<"a">(this, a<"g">((int)Constants.ci<"c",837>(), (long)Constants.cl<"c",6277>() ^ var5), (long)Constants.cl<"c",6278>(), var5);
               }
            } catch (NumberFormatException var9) {
               throw a(var9);
            }
         }

         try {
            var10000 = this;
         } catch (NumberFormatException var8) {
            throw a(var8);
         }
      }

      label86: {
         label85: {
            try {
               var10001 = (long)Constants.cl<"c",6279>();
               if (var4 > 0) {
                  break label85;
               }

               if (b<"r">(var10000, var10001, var5) < 0) {
                  b<"a">(this, a<"g">((int)Constants.ci<"c",838>(), (long)Constants.cl<"c",6280>() ^ var5), (long)Constants.cl<"c",6281>(), var5);
                  return;
               }
            } catch (NumberFormatException var14) {
               throw a(var14);
            }

            try {
               var10000 = this;
               if (var4 >= 0) {
                  break label86;
               }

               var10001 = (long)Constants.cl<"c",6282>();
            } catch (NumberFormatException var13) {
               throw a(var13);
            }
         }

         try {
            if (b<"r">(var10000, var10001, var5) <= a<"g">((int)Constants.ci<"c",839>(), (long)Constants.cl<"c",6283>() ^ var5)) {
               return;
            }

            var10000 = this;
         } catch (NumberFormatException var12) {
            throw a(var12);
         }
      }

      try {
         b<"a">(var10000, a<"g">((int)Constants.ci<"c",840>(), (long)Constants.cl<"c",6284>() ^ var5), (long)Constants.cl<"c",6285>(), var5);
      } catch (NumberFormatException var7) {
         throw a(var7);
      }
   }

   public class_243 _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return new class_243(
         b<"r">(this, (long)Constants.cl<"c",6286>(), var2) / (double)Constants.cd<"c",268>(),
         b<"r">(this, (long)Constants.cl<"c",6287>(), var2) / (double)Constants.cd<"c",269>(),
         b<"r">(this, (long)Constants.cl<"c",6288>(), var2) / (double)Constants.cd<"c",270>()
      );
   }

   public Vector3f _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return new Vector3f(
         b<"r">(this, (long)Constants.cl<"c",6289>(), var2) / (float)Constants.cf<"c",157>(),
         b<"r">(this, (long)Constants.cl<"c",6290>(), var2) / (float)Constants.cf<"c",158>(),
         b<"r">(this, (long)Constants.cl<"c",6291>(), var2) / (float)Constants.cf<"c",159>()
      );
   }

   public Vector4f _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return new Vector4f(
         b<"r">(this, (long)Constants.cl<"c",6292>(), var2) / (float)Constants.cf<"c",160>(),
         b<"r">(this, (long)Constants.cl<"c",6293>(), var2) / (float)Constants.cf<"c",161>(),
         b<"r">(this, (long)Constants.cl<"c",6294>(), var2) / (float)Constants.cf<"c",162>(),
         b<"r">(this, (long)Constants.cl<"c",6295>(), var2) / (float)Constants.cf<"c",163>()
      );
   }

   public int _v/* $VF was: 9v*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",6296>()) & (long)Constants.cl<"c",6297>();
      int var10000 = b<"r">(this, (long)Constants.cl<"c",6298>(), var2);
      int var10002 = b<"r">(this, (long)Constants.cl<"c",6299>(), var2);
      Object[] var10006 = new Object[]{null, null, null, null, b<"r">(this, (long)Constants.cl<"c",6301>(), var2)};
      var10006[3] = b<"r">(this, (long)Constants.cl<"c",6300>(), var2);
      var10006[2] = var10002;
      var10006[1] = var4;
      var10006[0] = var10000;
      return b<"Ñ">(var10006, (long)Constants.cl<"c",6302>(), var2);
   }

   public class_2487 _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      class_2487 var4 = new class_2487();
      b<"h">(var4, (String)Constants.cs<"c",4922>(), b<"r">(this, (long)Constants.cl<"c",6303>(), var2), (long)Constants.cl<"c",6304>(), var2);
      b<"h">(var4, (String)Constants.cs<"c",4923>(), b<"r">(this, (long)Constants.cl<"c",6305>(), var2), (long)Constants.cl<"c",6306>(), var2);
      b<"h">(var4, (String)Constants.cs<"c",4924>(), b<"r">(this, (long)Constants.cl<"c",6307>(), var2), (long)Constants.cl<"c",6308>(), var2);
      b<"h">(var4, (String)Constants.cs<"c",4925>(), b<"r">(this, (long)Constants.cl<"c",6309>(), var2), (long)Constants.cl<"c",6310>(), var2);
      return var4;
   }

   public 2l _/* $VF was: 9*/(Object[] var1) {
      class_2487 var4 = (class_2487)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",6311>()) & (long)Constants.cl<"c",6312>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 32);
      int var7 = (int)(var10001 << 48 >>> 48);
      b<"a">(this, b<"h">(var4, (String)Constants.cs<"c",4926>(), 0, (long)Constants.cl<"c",6313>(), var2), (long)Constants.cl<"c",6314>(), var2);
      b<"a">(this, b<"h">(var4, (String)Constants.cs<"c",4927>(), 0, (long)Constants.cl<"c",6315>(), var2), (long)Constants.cl<"c",6316>(), var2);
      b<"a">(this, b<"h">(var4, (String)Constants.cs<"c",4928>(), 0, (long)Constants.cl<"c",6317>(), var2), (long)Constants.cl<"c",6318>(), var2);
      b<"a">(this, b<"h">(var4, (String)Constants.cs<"c",4929>(), 0, (long)Constants.cl<"c",6319>(), var2), (long)Constants.cl<"c",6320>(), var2);
      char var9 = (char)var5;
      Object[] var10005 = new Object[]{null, null, Integer.valueOf((short)var7)};
      var10005[1] = var6;
      var10005[0] = Integer.valueOf(var9);
      b<"h">(this, var10005, (long)Constants.cl<"c",6321>(), var2);
      return this;
   }

   @Override
   public String toString() {
      long var1 = a ^ (long)Constants.cl<"c",6322>();
      return b<"h">(
         b<"h">(
            b<"h">(
               b<"h">(
                  b<"h">(
                     b<"h">(
                        b<"h">(
                           b<"h">(new StringBuilder(), b<"r">(this, (long)Constants.cl<"c",6323>(), var1), (long)Constants.cl<"c",6324>(), var1),
                           (String)Constants.cs<"c",4930>(),
                           (long)Constants.cl<"c",6325>(),
                           var1
                        ),
                        b<"r">(this, (long)Constants.cl<"c",6326>(), var1),
                        (long)Constants.cl<"c",6327>(),
                        var1
                     ),
                     (String)Constants.cs<"c",4931>(),
                     (long)Constants.cl<"c",6328>(),
                     var1
                  ),
                  b<"r">(this, (long)Constants.cl<"c",6329>(), var1),
                  (long)Constants.cl<"c",6330>(),
                  var1
               ),
               (String)Constants.cs<"c",4932>(),
               (long)Constants.cl<"c",6331>(),
               var1
            ),
            b<"r">(this, (long)Constants.cl<"c",6332>(), var1),
            (long)Constants.cl<"c",6333>(),
            var1
         ),
         (long)Constants.cl<"c",6334>(),
         var1
      );
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/2l.a J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6335 ]
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic dev/krypton/2l.7 ()I
      // 00b: istore 4
      // 00d: aload 0
      // 00e: iload 4
      // 010: ifne 025
      // 013: aload 1
      // 014: if_acmpne 024
      // 017: goto 01e
      // 01a: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 01d: athrow
      // 01e: bipush 1
      // 01f: ireturn
      // 020: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 023: athrow
      // 024: aload 1
      // 025: ifnull 046
      // 028: aload 0
      // 029: iload 4
      // 02b: ifne 050
      // 02e: goto 035
      // 031: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 034: athrow
      // 035: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 038: aload 1
      // 039: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 03c: if_acmpeq 04c
      // 03f: goto 046
      // 042: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 045: athrow
      // 046: bipush 0
      // 047: ireturn
      // 048: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 04b: athrow
      // 04c: aload 1
      // 04d: checkcast dev/krypton/2l
      // 050: astore 5
      // 052: aload 0
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6336 ]
      // 056: lload 2
      // 057: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: aload 5
      // 05e: iload 4
      // 060: ifne 089
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6337 ]
      // 066: lload 2
      // 067: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: if_icmpne 102
      // 06f: goto 076
      // 072: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 075: athrow
      // 076: aload 0
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6338 ]
      // 07a: lload 2
      // 07b: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 5
      // 082: goto 089
      // 085: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 088: athrow
      // 089: iload 4
      // 08b: ifne 0b4
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6339 ]
      // 091: lload 2
      // 092: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: if_icmpne 102
      // 09a: goto 0a1
      // 09d: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6340 ]
      // 0a5: lload 2
      // 0a6: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 5
      // 0ad: goto 0b4
      // 0b0: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0b3: athrow
      // 0b4: iload 4
      // 0b6: ifne 0eb
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6341 ]
      // 0bc: lload 2
      // 0bd: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: if_icmpne 102
      // 0c5: goto 0cc
      // 0c8: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6342 ]
      // 0d0: lload 2
      // 0d1: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: iload 4
      // 0d8: ifne 0ff
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0e1: athrow
      // 0e2: aload 5
      // 0e4: goto 0eb
      // 0e7: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ea: athrow
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 6343 ]
      // 0ee: lload 2
      // 0ef: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/2l.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: if_icmpne 102
      // 0f7: bipush 1
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/2l.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0fe: athrow
      // 0ff: goto 103
      // 102: bipush 0
      // 103: ireturn
   }

   @Override
   public int hashCode() {
      long var1 = a ^ (long)Constants.cl<"c",6344>();
      int var3 = b<"r">(this, (long)Constants.cl<"c",6345>(), var1);
      var3 = a<"g">((int)Constants.ci<"c",841>(), (long)Constants.cl<"c",6346>() ^ var1) * var3 + b<"r">(this, (long)Constants.cl<"c",6347>(), var1);
      var3 = a<"g">((int)Constants.ci<"c",842>(), (long)Constants.cl<"c",6348>() ^ var1) * var3 + b<"r">(this, (long)Constants.cl<"c",6349>(), var1);
      return a<"g">((int)Constants.ci<"c",843>(), (long)Constants.cl<"c",6350>() ^ var1) * var3 + b<"r">(this, (long)Constants.cl<"c",6351>(), var1);
   }

   static {
      long var11 = a ^ 55375114099956L;
      long var13 = (var11 ^ 1731653937192649675L) & 6967507581463386111L;
      a();
      7(0);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[22];
      int var3 = 0;
      String var4 = "r\u008c^\u0097SZ\u0091²y\u0004\u0091£h¿e\u000b{Eà¹\u008d²æ¯\u001b½:¼*SÝÎ¦Ç\u001dº¥ê³ó\u0004Gacü\u009eW¾\tzNT\u0096\u0081Éæ»òò¸3\t\u0093y°\u0080qØßHY\u0005Æ\u009bÖ\u001aaz8æî\u0098\u0089«GÓ_?±/kk1ä:\u001bÀV\u0092õxKêö²»&Ð~Ù\u007fóFÓ÷dò'¥\u009a\u008f@ì\u000f\u0088\u0002Ç\u0014\u008b\fÙÒ©\u0010ª-6¿õ »zûq\u0015ÃøëØ\r`\u0088àÝTAdGòz";
      int var5 = "r\u008c^\u0097SZ\u0091²y\u0004\u0091£h¿e\u000b{Eà¹\u008d²æ¯\u001b½:¼*SÝÎ¦Ç\u001dº¥ê³ó\u0004Gacü\u009eW¾\tzNT\u0096\u0081Éæ»òò¸3\t\u0093y°\u0080qØßHY\u0005Æ\u009bÖ\u001aaz8æî\u0098\u0089«GÓ_?±/kk1ä:\u001bÀV\u0092õxKêö²»&Ð~Ù\u007fóFÓ÷dò'¥\u009a\u008f@ì\u000f\u0088\u0002Ç\u0014\u008b\fÙÒ©\u0010ª-6¿õ »zûq\u0015ÃøëØ\r`\u0088àÝTAdGòz"
         .length();
      byte var2 = 0;

      label23:
      while (true) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var16 = var6;
         var10001 = var3++;
         long var19 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var21 = -1;

         while (true) {
            long var8 = var19;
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
            long var23 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var21) {
               case 0:
                  var16[var10001] = var23;
                  if (var2 >= var5) {
                     b = var6;
                     c = new Integer[22];
                     9 = new 2l(
                        a<"g">(19621, 3152820082981582545L ^ var11),
                        a<"g">(19621, 3152820082981582545L ^ var11),
                        var13,
                        a<"g">(19621, 3152820082981582545L ^ var11)
                     );
                     7q = new 2l(
                        a<"g">(32444, 6913428268798543056L ^ var11),
                        a<"g">(31529, 2607269837557989723L ^ var11),
                        var13,
                        a<"g">(31529, 2607269837557989723L ^ var11)
                     );
                     4 = new 2l(
                        a<"g">(1551, 5071120074172693625L ^ var11),
                        a<"g">(20825, 4992203804484905778L ^ var11),
                        var13,
                        a<"g">(20825, 4992203804484905778L ^ var11)
                     );
                     7P = new 2l(
                        a<"g">(7648, 8104512442801121169L ^ var11),
                        a<"g">(2348, 4164540175880745823L ^ var11),
                        var13,
                        a<"g">(2348, 4164540175880745823L ^ var11)
                     );
                     7t = new 2l(0, 0, var13, 0);
                     7C = new 2l(a<"g">(19621, 3152820082981582545L ^ var11), 0, var13, 0);
                     3 = new 2l(
                        a<"g">(19621, 3152820082981582545L ^ var11),
                        a<"g">(27659, 8346308980266505830L ^ var11),
                        var13,
                        a<"g">(24931, 6706434508929407775L ^ var11)
                     );
                     7y = new 2l(a<"g">(19621, 3152820082981582545L ^ var11), a<"g">(19462, 2768495918552626812L ^ var11), var13, 0);
                     7 = new 2l(a<"g">(19621, 3152820082981582545L ^ var11), a<"g">(19621, 3152820082981582545L ^ var11), var13, 0);
                     1 = new 2l(0, a<"g">(19621, 3152820082981582545L ^ var11), var13, 0);
                     7k = new 2l(a<"g">(19621, 3152820082981582545L ^ var11), 0, var13, a<"g">(19621, 3152820082981582545L ^ var11));
                     7w = new 2l(0, a<"g">(19621, 3152820082981582545L ^ var11), var13, a<"g">(19621, 3152820082981582545L ^ var11));
                     5 = new 2l(0, 0, var13, a<"g">(19621, 3152820082981582545L ^ var11));
                     return;
                  }
                  break;
               default:
                  var16[var10001] = var23;
                  if (var2 < var5) {
                     continue label23;
                  }

                  var4 = "n%\u0011\u0089rªWPdÇ/>¸\u000fi\u001c";
                  var5 = "n%\u0011\u0089rªWPdÇ/>¸\u000fi\u001c".length();
                  var2 = 0;
            }

            byte var18 = var2;
            var2 += 8;
            var7 = var4.substring(var18, var2).getBytes("ISO-8859-1");
            var16 = var6;
            var10001 = var3++;
            var19 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var21 = 0;
         }
      }
   }

   public static void _/* $VF was: 7*/(int var0) {
      2 = var0;
   }

   public static int _/* $VF was: 7*/() {
      return 2;
   }

   public static int _/* $VF was: 9*/() {
      int var0 = 7();
      return var0 == 0 ? 106 : 0;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",6352>()) ^ (int)Constants.ci<"c",844>();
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
                  Cipher.getInstance((String)Constants.cs<"c",4933>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",4934>()),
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
            throw new RuntimeException((String)Constants.cs<"c",4935>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",845>()) << 24
            | (var10[5] & (int)Constants.ci<"c",846>()) << 16
            | (var10[6] & (int)Constants.ci<"c",847>()) << 8
            | var10[7] & (int)Constants.ci<"c",848>();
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
            (String)Constants.cs<"c",4936>() + (String)Constants.cs<"c",4937>() + var1 + (String)Constants.cs<"c",4938>() + var2.toString(), var5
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
               case 0 -> 11;
               case 1 -> 3;
               case 2 -> 22;
               case 3 -> 37;
               case 4 -> 30;
               case 5 -> 58;
               case 6 -> 7;
               case 7 -> 4;
               case 8 -> 15;
               case 9 -> 59;
               case 10 -> 10;
               case 11 -> 52;
               case 12 -> 49;
               case 13 -> 19;
               case 14 -> 43;
               case 15 -> 29;
               case 16 -> 50;
               case 17 -> 0;
               case 18 -> 27;
               case 19 -> 13;
               case 20 -> 62;
               case 21 -> 8;
               case 22 -> 1;
               case 23 -> 51;
               case 24 -> 41;
               case 25 -> 24;
               case 26 -> 39;
               case 27 -> 33;
               case 28 -> 21;
               case 29 -> 32;
               case 30 -> 5;
               case 31 -> 63;
               case 32 -> 26;
               case 33 -> 36;
               case 34 -> 55;
               case 35 -> 61;
               case 36 -> 38;
               case 37 -> 46;
               case 38 -> 31;
               case 39 -> 60;
               case 40 -> 44;
               case 41 -> 6;
               case 42 -> 48;
               case 43 -> 56;
               case 44 -> 14;
               case 45 -> 20;
               case 46 -> 18;
               case 47 -> 17;
               case 48 -> 57;
               case 49 -> 54;
               case 50 -> 9;
               case 51 -> 23;
               case 52 -> 47;
               case 53 -> 45;
               case 54 -> 16;
               case 55 -> 12;
               case 56 -> 40;
               case 57 -> 2;
               case 58 -> 53;
               case 59 -> 42;
               case 60 -> 35;
               case 61 -> 28;
               case 62 -> 34;
               default -> 25;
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
      e[0] = (String)Constants.cs<"c",4939>();
      var10000[1] = (String)Constants.cs<"c",4940>();
      var10000[2] = int.class;
      f[2] = (String)Constants.cs<"c",4941>();
      var10000[3] = (String)Constants.cs<"c",4942>();
      var10000[4] = (String)Constants.cs<"c",4943>();
      var10000[5] = (String)Constants.cs<"c",4944>();
      var10000[6] = boolean.class;
      f[6] = (String)Constants.cs<"c",4945>();
      var10000[7] = (String)Constants.cs<"c",4946>();
      var10000[8] = (String)Constants.cs<"c",4947>();
      var10000[9] = (String)Constants.cs<"c",4948>();
      var10000[10] = void.class;
      f[10] = (String)Constants.cs<"c",4949>();
      var10000[11] = (String)Constants.cs<"c",4950>();
      var10000[12] = (String)Constants.cs<"c",4951>();
      var10000[13] = (String)Constants.cs<"c",4952>();
      var10000[14] = (String)Constants.cs<"c",4953>();
      var10000[15] = (String)Constants.cs<"c",4954>();
      var10000[16] = (String)Constants.cs<"c",4955>();
      var10000[17] = (String)Constants.cs<"c",4956>();
      var10000[18] = (String)Constants.cs<"c",4957>();
      var10000[19] = (String)Constants.cs<"c",4958>();
      var10000[20] = double.class;
      f[20] = (String)Constants.cs<"c",4959>();
      var10000[21] = long.class;
      f[21] = (String)Constants.cs<"c",4960>();
      var10000[22] = (String)Constants.cs<"c",4961>();
      var10000[23] = (String)Constants.cs<"c",4962>();
      var10000[24] = (String)Constants.cs<"c",4963>();
      var10000[25] = (String)Constants.cs<"c",4964>();
      var10000[26] = (String)Constants.cs<"c",4965>();
      var10000[27] = (String)Constants.cs<"c",4966>();
      var10000[28] = (String)Constants.cs<"c",4967>();
      var10000[29] = (String)Constants.cs<"c",4968>();
      var10000[30] = (String)Constants.cs<"c",4969>();
      var10000[31] = (String)Constants.cs<"c",4970>();
      var10000[32] = (String)Constants.cs<"c",4971>();
      var10000[33] = (String)Constants.cs<"c",4972>();
      var10000[34] = (String)Constants.cs<"c",4973>();
      var10000[35] = (String)Constants.cs<"c",4974>();
      var10000[36] = (String)Constants.cs<"c",4975>();
      var10000[37] = (String)Constants.cs<"c",4976>();
      var10000[38] = (String)Constants.cs<"c",4977>();
      var10000[39] = (String)Constants.cs<"c",4978>();
      var10000[40] = (String)Constants.cs<"c",4979>();
      var10000[41] = (String)Constants.cs<"c",4980>();
      var10000[42] = (String)Constants.cs<"c",4981>();
      var10000[43] = (String)Constants.cs<"c",4982>();
      var10000[44] = (String)Constants.cs<"c",4983>();
      var10000[45] = (String)Constants.cs<"c",4984>();
      var10000[46] = (String)Constants.cs<"c",4985>();
      var10000[47] = (String)Constants.cs<"c",4986>();
      var10000[48] = (String)Constants.cs<"c",4987>();
      var10000[49] = (String)Constants.cs<"c",4988>();
      var10000[50] = (String)Constants.cs<"c",4989>();
      var10000[51] = (String)Constants.cs<"c",4990>();
      var10000[52] = (String)Constants.cs<"c",4991>();
      var10000[53] = (String)Constants.cs<"c",4992>();
      var10000[54] = (String)Constants.cs<"c",4993>();
      var10000[55] = (String)Constants.cs<"c",4994>();
      var10000[56] = (String)Constants.cs<"c",4995>();
      var10000[57] = (String)Constants.cs<"c",4996>();
      var10000[58] = (String)Constants.cs<"c",4997>();
      var10000[59] = (String)Constants.cs<"c",4998>();
      var10000[60] = (String)Constants.cs<"c",4999>();
      var10000[61] = (String)Constants.cs<"c",5000>();
      var10000[62] = (String)Constants.cs<"c",5001>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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

            if (var12.getName().equals((String)Constants.cs<"c",5002>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",5003>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",6353>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5004>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6354>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",5005>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",5006>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",5007>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",6355>(), 0L);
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
         if (var8 != 'r' && var8 != 'a' && var8 != 'O' && var8 != 'Y') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 209) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",5008>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",5009>()))
            .append((String)Constants.cs<"c",5010>())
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
            (String)Constants.cs<"c",5011>() + (String)Constants.cs<"c",5012>() + var1 + (String)Constants.cs<"c",5013>() + var2.toString(), var5
         );
      }
   }
}
