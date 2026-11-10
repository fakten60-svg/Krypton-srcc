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
import net.minecraft.class_11908;

public class 7Z extends 7z {
   private static final int 0;
   private final 3_ 9;
   private float 6k;
   private static final long b = dev.krypton.d.a(-2096939950794246123L, -7232286609290670560L, MethodHandles.lookup().lookupClass()).a(132019111158700L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final Object[] q = new Object[110];
   private static final String[] r = new String[110];

   public _Z/* $VF was: 7Z*/(int var1, int var2, long var3, int var5, 56 var6) {
      var3 = b ^ var3;
      long var10001 = (var3 ^ (long)Constants.cl<"c",43987>()) & (long)Constants.cl<"c",43988>();
      int var7 = (int)(var10001 >>> 32);
      int var8 = (int)(var10001 << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = (var3 ^ (long)Constants.cl<"c",43989>()) & (long)Constants.cl<"c",43990>();
      long var12 = (var3 ^ (long)Constants.cl<"c",43991>()) & (long)Constants.cl<"c",43992>();
      var10001 = (var3 ^ (long)Constants.cl<"c",43993>()) & (long)Constants.cl<"c",43994>();
      int var14 = (int)(var10001 >>> 48);
      int var15 = (int)(var10001 << 16 >>> 48);
      int var16 = (int)(var10001 << 32 >>> 32);
      long var17 = (var3 ^ (long)Constants.cl<"c",43995>()) & (long)Constants.cl<"c",43996>();
      super(var1, var2, var5, var12, var6);
      this.9 = new 3_(
         (String)Constants.cs<"c",26822>(), (short)var14, (char)var15, d<"m">((int)Constants.ci<"c",5203>(), (long)Constants.cl<"c",43997>() ^ var3), var16
      );
      f<"Þ">(this, (float)Constants.cf<"c",810>(), (long)Constants.cl<"c",43998>(), var3);
      f<"ò">(f<"Ï">(this, (long)Constants.cl<"c",43999>(), var3), new Object[]{this::7, var17}, (long)Constants.cl<"c",44000>(), var3);
      f<"ò">(this, new Object[]{var10}, (long)Constants.cl<"c",44001>(), var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   protected void _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",44002>()) & (long)Constants.cl<"c",44003>();
      long var6 = (var2 ^ (long)Constants.cl<"c",44004>()) & (long)Constants.cl<"c",44005>();
      long var8 = (var2 ^ (long)Constants.cl<"c",44006>()) & (long)Constants.cl<"c",44007>();
      long var10 = (var2 ^ (long)Constants.cl<"c",44008>()) & (long)Constants.cl<"c",44009>();
      int var13 = f<"ó">((long)Constants.cl<"c",44010>(), var2)[0] + f<"ó">((long)Constants.cl<"c",44011>(), var2)[1];
      0Z[] var10000 = 5S.5();
      List var14 = f<"ò">(
         f<"ò">(f<"ó">((long)Constants.cl<"c",44012>(), var2), new Object[]{var4}, (long)Constants.cl<"c",44013>(), var2),
         new Object[]{var8},
         (long)Constants.cl<"c",44014>(),
         var2
      );
      0Z[] var12 = var10000;
      Iterator var15 = f<"ò">(var14, (long)Constants.cl<"c",44015>(), var2);

      while (true) {
         if (f<"ò">(var15, (long)Constants.cl<"c",44016>(), var2)) {
            5u var16 = (5u)f<"ò">(var15, (long)Constants.cl<"c",44017>(), var2);
            5M var17 = new 5M(var10, this, var16, var13);
            byte var19 = f<"ò">(f<"Ï">(this, (long)Constants.cl<"c",44018>(), var2), var17, (long)Constants.cl<"c",44019>(), var2);
            if ((long)Constants.cl<"c",44020>() >= var2) {
               var20 = var13;
               if (var12 != null) {
                  break;
               }

               var13 += f<"ó">((long)Constants.cl<"c",44021>(), var2)[0];
               if (var12 == null) {
                  continue;
               }
            } else {
               var13 = var19;
               if (var12 == null) {
                  continue;
               }
            }
         }

         if ((long)Constants.cl<"c",44022>() < var2) {
            return;
         }

         var15 = f<"ò">(f<"Ï">(this, (long)Constants.cl<"c",44023>(), var2), (long)Constants.cl<"c",44024>(), var2);
         var20 = f<"ò">(var15, (long)Constants.cl<"c",44025>(), var2);
         break;
      }

      while (var20 != 0) {
         5M var18 = (5M)f<"ò">(var15, (long)Constants.cl<"c",44026>(), var2);
         Object[] var10005 = new Object[]{null, false};
         var10005[0] = var6;
         f<"ò">(var18, var10005, (long)Constants.cl<"c",44027>(), var2);
         if (var12 != null) {
            break;
         }

         var20 = f<"ò">(var15, (long)Constants.cl<"c",44025>(), var2);
      }
   }

   @Override
   protected void _F/* $VF was: 6F*/(Object[] var1) {
      3h var4 = (3h)var1[0];
      long var2 = (Long)var1[3];
      long var5 = (var2 ^ (long)Constants.cl<"c",44028>()) & (long)Constants.cl<"c",44029>();
      long var7 = (var2 ^ (long)Constants.cl<"c",44030>()) & (long)Constants.cl<"c",44031>();
      String var10003 = b<"q">((int)Constants.ci<"c",5204>(), (long)Constants.cl<"c",44032>() ^ var2);
      String var10004 = b<"q">((int)Constants.ci<"c",5205>(), (long)Constants.cl<"c",44033>() ^ var2);
      int var10005 = d<"m">((int)Constants.ci<"c",5206>(), (long)Constants.cl<"c",44034>() ^ var2);
      Object[] var10009 = new Object[]{null, null, 1};
      var10009[1] = var5;
      var10009[0] = var10005;
      f<"ò">(this, new Object[]{var4, var7, var10003, var10004, f<"ç">(var10009, (long)Constants.cl<"c",44035>(), var2)}, (long)Constants.cl<"c",44036>(), var2);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void _/* $VF was: 6*/(Object[] var1) {
      3h var6 = (3h)var1[1];
      int var5 = (Integer)var1[2];
      long var3 = (Long)var1[0];
      int var7 = (Integer)var1[3];
      float var2 = (Float)var1[4];
      long var8 = (var3 ^ (long)Constants.cl<"c",44037>()) & (long)Constants.cl<"c",44038>();
      long var10 = (var3 ^ (long)Constants.cl<"c",44039>()) & (long)Constants.cl<"c",44040>();
      0Z[] var16 = 5S.5();
      7Z var10000 = this;
      3h var10001 = var6;
      int var10002 = var5;
      if (var16 == null) {
         float var12 = var2;
         int var13 = var7;
         int var14 = var5;
         3h var15 = var6;
         if ((long)Constants.cl<"c",44041>() >= var3) {
            try {
               Object[] var10007 = new Object[]{null, null, null, null, var12};
               var10007[3] = var13;
               var10007[2] = var14;
               var10007[1] = var15;
               var10007[0] = var10;
               var10000.6(var10007);
               if (!f<"Ï">(this, (long)Constants.cl<"c",44042>(), var3)) {
                  return;
               }

               var10000 = this;
            } catch (2Q var18) {
               throw b(var18);
            }
         }

         try {
            var10001 = var6;
            var10002 = var5;
         } catch (2Q var17) {
            throw b(var17);
         }
      }

      int var19 = var10002;
      3h var20 = var10001;
      Object[] var21 = new Object[]{null, null, null, null, var2};
      var21[3] = var7;
      var21[2] = var19;
      var21[1] = var20;
      var21[0] = var8;
      f<"ò">(var10000, var21, (long)Constants.cl<"c",44043>(), var3);
   }

   private void _o/* $VF was: 6o*/(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 6
      // 017: dup
      // 018: bipush 3
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 2
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast dev/krypton/3h
      // 027: astore 3
      // 028: pop
      // 029: getstatic dev/krypton/7Z.b J
      // 02c: lload 4
      // 02e: lxor
      // 02f: lstore 4
      // 031: lload 4
      // 033: dup2
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44044 ]
      // 037: lxor
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44045 ]
      // 03b: land
      // 03c: dup2
      // 03d: bipush 56
      // 03f: lushr
      // 040: l2i
      // 041: istore 7
      // 043: dup2
      // 044: bipush 8
      // 046: lshl
      // 047: bipush 32
      // 049: lushr
      // 04a: l2i
      // 04b: istore 8
      // 04d: dup2
      // 04e: bipush 40
      // 050: lshl
      // 051: bipush 40
      // 053: lushr
      // 054: l2i
      // 055: istore 9
      // 057: pop2
      // 058: dup2
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44046 ]
      // 05c: lxor
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44047 ]
      // 060: land
      // 061: lstore 10
      // 063: dup2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44048 ]
      // 067: lxor
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44049 ]
      // 06b: land
      // 06c: lstore 12
      // 06e: dup2
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44050 ]
      // 072: lxor
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44051 ]
      // 076: land
      // 077: lstore 14
      // 079: dup2
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44052 ]
      // 07d: lxor
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44053 ]
      // 081: land
      // 082: lstore 16
      // 084: dup2
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44054 ]
      // 088: lxor
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44055 ]
      // 08c: land
      // 08d: lstore 18
      // 08f: dup2
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44056 ]
      // 093: lxor
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44057 ]
      // 097: land
      // 098: lstore 20
      // 09a: dup2
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44058 ]
      // 09e: lxor
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44059 ]
      // 0a2: land
      // 0a3: lstore 22
      // 0a5: dup2
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44060 ]
      // 0a9: lxor
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44061 ]
      // 0ad: land
      // 0ae: lstore 24
      // 0b0: dup2
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44062 ]
      // 0b4: lxor
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44063 ]
      // 0b8: land
      // 0b9: dup2
      // 0ba: bipush 48
      // 0bc: lushr
      // 0bd: l2i
      // 0be: istore 26
      // 0c0: dup2
      // 0c1: bipush 16
      // 0c3: lshl
      // 0c4: bipush 16
      // 0c6: lushr
      // 0c7: lstore 27
      // 0c9: pop2
      // 0ca: dup2
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44064 ]
      // 0ce: lxor
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44065 ]
      // 0d2: land
      // 0d3: lstore 29
      // 0d5: dup2
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44066 ]
      // 0d9: lxor
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44067 ]
      // 0dd: land
      // 0de: lstore 31
      // 0e0: dup2
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44068 ]
      // 0e4: lxor
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44069 ]
      // 0e8: land
      // 0e9: lstore 33
      // 0eb: dup2
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44070 ]
      // 0ef: lxor
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44071 ]
      // 0f3: land
      // 0f4: lstore 35
      // 0f6: dup2
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44072 ]
      // 0fa: lxor
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44073 ]
      // 0fe: land
      // 0ff: lstore 37
      // 101: dup2
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44074 ]
      // 105: lxor
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44075 ]
      // 109: land
      // 10a: lstore 39
      // 10c: dup2
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44076 ]
      // 110: lxor
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44077 ]
      // 114: land
      // 115: lstore 41
      // 117: pop2
      // 118: aload 0
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44078 ]
      // 11c: lload 4
      // 11e: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44079 ]
      // 126: lload 4
      // 128: invokedynamic ó (JJ)[I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: bipush 0
      // 12e: iaload
      // 12f: iadd
      // 130: istore 61
      // 132: invokestatic dev/krypton/5S.5 ()[Ldev/krypton/0Z;
      // 135: aload 0
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44080 ]
      // 139: lload 4
      // 13b: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: lload 24
      // 142: bipush 1
      // 143: anewarray 141
      // 146: dup_x2
      // 147: dup_x2
      // 148: pop
      // 149: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 14c: bipush 0
      // 14d: swap
      // 14e: aastore
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44081 ]
      // 152: lload 4
      // 154: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: istore 62
      // 15b: astore 60
      // 15d: aload 0
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44082 ]
      // 161: lload 4
      // 163: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 16
      // 16a: bipush 1
      // 16b: anewarray 141
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 174: bipush 0
      // 175: swap
      // 176: aastore
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44083 ]
      // 17a: lload 4
      // 17c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: astore 63
      // 183: iload 62
      // 185: ifeq 192
      // 188: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 811 ]
      // 18b: goto 195
      // 18e: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 191: athrow
      // 192: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 812 ]
      // 195: fstore 64
      // 197: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5207 ]
      // 19a: aload 0
      // 19b: aload 0
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44084 ]
      // 19f: lload 4
      // 1a1: invokedynamic Ï (Ljava/lang/Object;JJ)F bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: f2d
      // 1a7: fload 64
      // 1a9: f2d
      // 1aa: lload 35
      // 1ac: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2516 ]
      // 1af: bipush 4
      // 1b0: anewarray 141
      // 1b3: dup_x2
      // 1b4: dup_x2
      // 1b5: pop
      // 1b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b9: bipush 3
      // 1ba: swap
      // 1bb: aastore
      // 1bc: dup_x2
      // 1bd: dup_x2
      // 1be: pop
      // 1bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c2: bipush 2
      // 1c3: swap
      // 1c4: aastore
      // 1c5: dup_x2
      // 1c6: dup_x2
      // 1c7: pop
      // 1c8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1cb: bipush 1
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d4: bipush 0
      // 1d5: swap
      // 1d6: aastore
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44085 ]
      // 1da: lload 4
      // 1dc: invokedynamic ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: d2f
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44086 ]
      // 1e5: lload 4
      // 1e7: invokedynamic Þ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44087 ]
      // 1ef: lload 4
      // 1f1: lxor
      // 1f2: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: lload 22
      // 1f9: bipush 1
      // 1fa: bipush 3
      // 1fb: anewarray 141
      // 1fe: dup_x1
      // 1ff: swap
      // 200: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 203: bipush 2
      // 204: swap
      // 205: aastore
      // 206: dup_x2
      // 207: dup_x2
      // 208: pop
      // 209: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 20c: bipush 1
      // 20d: swap
      // 20e: aastore
      // 20f: dup_x1
      // 210: swap
      // 211: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 214: bipush 0
      // 215: swap
      // 216: aastore
      // 217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44088 ]
      // 21a: lload 4
      // 21c: invokedynamic ç (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: astore 65
      // 223: aload 0
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44089 ]
      // 227: lload 4
      // 229: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: istore 66
      // 230: iload 61
      // 232: bipush 4
      // 233: iadd
      // 234: istore 67
      // 236: aload 0
      // 237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44090 ]
      // 23a: lload 4
      // 23c: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: aload 0
      // 242: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44091 ]
      // 245: lload 4
      // 247: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: iadd
      // 24d: istore 68
      // 24f: iload 61
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44092 ]
      // 254: lload 4
      // 256: invokedynamic ó (JJ)[I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: bipush 1
      // 25c: iaload
      // 25d: iadd
      // 25e: bipush 4
      // 25f: isub
      // 260: istore 69
      // 262: iload 62
      // 264: ifeq 2af
      // 267: new dev/krypton/2l
      // 26a: dup
      // 26b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5208 ]
      // 26e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44093 ]
      // 271: lload 4
      // 273: lxor
      // 274: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5209 ]
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44094 ]
      // 27f: lload 4
      // 281: lxor
      // 282: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5210 ]
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44095 ]
      // 28d: lload 4
      // 28f: lxor
      // 290: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5211 ]
      // 298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44096 ]
      // 29b: lload 4
      // 29d: lxor
      // 29e: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: lload 39
      // 2a5: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 2a8: goto 2ef
      // 2ab: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ae: athrow
      // 2af: new dev/krypton/2l
      // 2b2: dup
      // 2b3: bipush 14
      // 2b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44097 ]
      // 2b8: lload 4
      // 2ba: lxor
      // 2bb: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5212 ]
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44098 ]
      // 2c6: lload 4
      // 2c8: lxor
      // 2c9: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5213 ]
      // 2d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44099 ]
      // 2d4: lload 4
      // 2d6: lxor
      // 2d7: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5214 ]
      // 2df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44100 ]
      // 2e2: lload 4
      // 2e4: lxor
      // 2e5: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: lload 39
      // 2ec: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 2ef: astore 70
      // 2f1: iload 62
      // 2f3: ifeq 384
      // 2f6: new dev/krypton/2l
      // 2f9: dup
      // 2fa: aload 65
      // 2fc: iload 26
      // 2fe: i2s
      // 2ff: lload 27
      // 301: bipush 2
      // 302: anewarray 141
      // 305: dup_x2
      // 306: dup_x2
      // 307: pop
      // 308: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30b: bipush 1
      // 30c: swap
      // 30d: aastore
      // 30e: dup_x1
      // 30f: swap
      // 310: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 313: bipush 0
      // 314: swap
      // 315: aastore
      // 316: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44101 ]
      // 319: lload 4
      // 31b: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: aload 65
      // 322: iload 7
      // 324: i2b
      // 325: iload 8
      // 327: iload 9
      // 329: bipush 3
      // 32a: anewarray 141
      // 32d: dup_x1
      // 32e: swap
      // 32f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 332: bipush 2
      // 333: swap
      // 334: aastore
      // 335: dup_x1
      // 336: swap
      // 337: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 33a: bipush 1
      // 33b: swap
      // 33c: aastore
      // 33d: dup_x1
      // 33e: swap
      // 33f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 342: bipush 0
      // 343: swap
      // 344: aastore
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44102 ]
      // 348: lload 4
      // 34a: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: aload 65
      // 351: lload 14
      // 353: bipush 1
      // 354: anewarray 141
      // 357: dup_x2
      // 358: dup_x2
      // 359: pop
      // 35a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35d: bipush 0
      // 35e: swap
      // 35f: aastore
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44103 ]
      // 363: lload 4
      // 365: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5215 ]
      // 36d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44104 ]
      // 370: lload 4
      // 372: lxor
      // 373: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: lload 39
      // 37a: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 37d: goto 3c5
      // 380: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 383: athrow
      // 384: new dev/krypton/2l
      // 387: dup
      // 388: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5216 ]
      // 38b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44105 ]
      // 38e: lload 4
      // 390: lxor
      // 391: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5217 ]
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44106 ]
      // 39c: lload 4
      // 39e: lxor
      // 39f: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5218 ]
      // 3a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44107 ]
      // 3aa: lload 4
      // 3ac: lxor
      // 3ad: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5219 ]
      // 3b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44108 ]
      // 3b8: lload 4
      // 3ba: lxor
      // 3bb: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: lload 39
      // 3c2: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 3c5: astore 71
      // 3c7: iload 62
      // 3c9: ifeq 45a
      // 3cc: new dev/krypton/2l
      // 3cf: dup
      // 3d0: aload 65
      // 3d2: iload 26
      // 3d4: i2s
      // 3d5: lload 27
      // 3d7: bipush 2
      // 3d8: anewarray 141
      // 3db: dup_x2
      // 3dc: dup_x2
      // 3dd: pop
      // 3de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e1: bipush 1
      // 3e2: swap
      // 3e3: aastore
      // 3e4: dup_x1
      // 3e5: swap
      // 3e6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e9: bipush 0
      // 3ea: swap
      // 3eb: aastore
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44109 ]
      // 3ef: lload 4
      // 3f1: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f6: aload 65
      // 3f8: iload 7
      // 3fa: i2b
      // 3fb: iload 8
      // 3fd: iload 9
      // 3ff: bipush 3
      // 400: anewarray 141
      // 403: dup_x1
      // 404: swap
      // 405: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 408: bipush 2
      // 409: swap
      // 40a: aastore
      // 40b: dup_x1
      // 40c: swap
      // 40d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 410: bipush 1
      // 411: swap
      // 412: aastore
      // 413: dup_x1
      // 414: swap
      // 415: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 418: bipush 0
      // 419: swap
      // 41a: aastore
      // 41b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44110 ]
      // 41e: lload 4
      // 420: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: aload 65
      // 427: lload 14
      // 429: bipush 1
      // 42a: anewarray 141
      // 42d: dup_x2
      // 42e: dup_x2
      // 42f: pop
      // 430: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 433: bipush 0
      // 434: swap
      // 435: aastore
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44111 ]
      // 439: lload 4
      // 43b: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5220 ]
      // 443: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44112 ]
      // 446: lload 4
      // 448: lxor
      // 449: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: lload 39
      // 450: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 453: goto 49b
      // 456: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 459: athrow
      // 45a: new dev/krypton/2l
      // 45d: dup
      // 45e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5221 ]
      // 461: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44113 ]
      // 464: lload 4
      // 466: lxor
      // 467: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5222 ]
      // 46f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44114 ]
      // 472: lload 4
      // 474: lxor
      // 475: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5223 ]
      // 47d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44115 ]
      // 480: lload 4
      // 482: lxor
      // 483: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5224 ]
      // 48b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44116 ]
      // 48e: lload 4
      // 490: lxor
      // 491: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: lload 39
      // 498: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 49b: astore 72
      // 49d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5225 ]
      // 4a0: aload 3
      // 4a1: aload 70
      // 4a3: iload 66
      // 4a5: bipush 4
      // 4a6: iadd
      // 4a7: i2d
      // 4a8: iload 67
      // 4aa: i2d
      // 4ab: lload 29
      // 4ad: dup2_x2
      // 4ae: pop2
      // 4af: iload 68
      // 4b1: bipush 4
      // 4b2: isub
      // 4b3: i2d
      // 4b4: iload 69
      // 4b6: i2d
      // 4b7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2517 ]
      // 4ba: bipush 7
      // 4bc: anewarray 141
      // 4bf: dup_x2
      // 4c0: dup_x2
      // 4c1: pop
      // 4c2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c5: bipush 6
      // 4c7: swap
      // 4c8: aastore
      // 4c9: dup_x2
      // 4ca: dup_x2
      // 4cb: pop
      // 4cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4cf: bipush 5
      // 4d0: swap
      // 4d1: aastore
      // 4d2: dup_x2
      // 4d3: dup_x2
      // 4d4: pop
      // 4d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4d8: bipush 4
      // 4d9: swap
      // 4da: aastore
      // 4db: dup_x2
      // 4dc: dup_x2
      // 4dd: pop
      // 4de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4e1: bipush 3
      // 4e2: swap
      // 4e3: aastore
      // 4e4: dup_x2
      // 4e5: dup_x2
      // 4e6: pop
      // 4e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ea: bipush 2
      // 4eb: swap
      // 4ec: aastore
      // 4ed: dup_x2
      // 4ee: dup_x2
      // 4ef: pop
      // 4f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4f3: bipush 1
      // 4f4: swap
      // 4f5: aastore
      // 4f6: dup_x1
      // 4f7: swap
      // 4f8: bipush 0
      // 4f9: swap
      // 4fa: aastore
      // 4fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44117 ]
      // 4fe: lload 4
      // 500: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44118 ]
      // 508: lload 4
      // 50a: lxor
      // 50b: aload 3
      // 50c: aload 71
      // 50e: iload 66
      // 510: bipush 4
      // 511: iadd
      // 512: i2d
      // 513: iload 67
      // 515: i2d
      // 516: iload 68
      // 518: bipush 4
      // 519: isub
      // 51a: i2d
      // 51b: iload 69
      // 51d: i2d
      // 51e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2518 ]
      // 521: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2519 ]
      // 524: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2520 ]
      // 527: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2521 ]
      // 52a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2522 ]
      // 52d: lload 33
      // 52f: bipush 11
      // 531: anewarray 141
      // 534: dup_x2
      // 535: dup_x2
      // 536: pop
      // 537: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53a: bipush 10
      // 53c: swap
      // 53d: aastore
      // 53e: dup_x2
      // 53f: dup_x2
      // 540: pop
      // 541: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 544: bipush 9
      // 546: swap
      // 547: aastore
      // 548: dup_x2
      // 549: dup_x2
      // 54a: pop
      // 54b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54e: bipush 8
      // 550: swap
      // 551: aastore
      // 552: dup_x2
      // 553: dup_x2
      // 554: pop
      // 555: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 558: bipush 7
      // 55a: swap
      // 55b: aastore
      // 55c: dup_x2
      // 55d: dup_x2
      // 55e: pop
      // 55f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 562: bipush 6
      // 564: swap
      // 565: aastore
      // 566: dup_x2
      // 567: dup_x2
      // 568: pop
      // 569: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 56c: bipush 5
      // 56d: swap
      // 56e: aastore
      // 56f: dup_x2
      // 570: dup_x2
      // 571: pop
      // 572: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 575: bipush 4
      // 576: swap
      // 577: aastore
      // 578: dup_x2
      // 579: dup_x2
      // 57a: pop
      // 57b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 57e: bipush 3
      // 57f: swap
      // 580: aastore
      // 581: dup_x2
      // 582: dup_x2
      // 583: pop
      // 584: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 587: bipush 2
      // 588: swap
      // 589: aastore
      // 58a: dup_x2
      // 58b: dup_x2
      // 58c: pop
      // 58d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 590: bipush 1
      // 591: swap
      // 592: aastore
      // 593: dup_x1
      // 594: swap
      // 595: bipush 0
      // 596: swap
      // 597: aastore
      // 598: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44119 ]
      // 59b: lload 4
      // 59d: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a7: istore 73
      // 5a9: iload 66
      // 5ab: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5226 ]
      // 5ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44120 ]
      // 5b1: lload 4
      // 5b3: lxor
      // 5b4: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b9: iadd
      // 5ba: istore 74
      // 5bc: iload 67
      // 5be: iload 69
      // 5c0: iload 67
      // 5c2: isub
      // 5c3: bipush 2
      // 5c4: idiv
      // 5c5: iadd
      // 5c6: iload 73
      // 5c8: bipush 2
      // 5c9: idiv
      // 5ca: isub
      // 5cb: istore 75
      // 5cd: iload 62
      // 5cf: ifeq 660
      // 5d2: new dev/krypton/2l
      // 5d5: dup
      // 5d6: aload 65
      // 5d8: iload 26
      // 5da: i2s
      // 5db: lload 27
      // 5dd: bipush 2
      // 5de: anewarray 141
      // 5e1: dup_x2
      // 5e2: dup_x2
      // 5e3: pop
      // 5e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e7: bipush 1
      // 5e8: swap
      // 5e9: aastore
      // 5ea: dup_x1
      // 5eb: swap
      // 5ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5ef: bipush 0
      // 5f0: swap
      // 5f1: aastore
      // 5f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44121 ]
      // 5f5: lload 4
      // 5f7: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fc: aload 65
      // 5fe: iload 7
      // 600: i2b
      // 601: iload 8
      // 603: iload 9
      // 605: bipush 3
      // 606: anewarray 141
      // 609: dup_x1
      // 60a: swap
      // 60b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 60e: bipush 2
      // 60f: swap
      // 610: aastore
      // 611: dup_x1
      // 612: swap
      // 613: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 616: bipush 1
      // 617: swap
      // 618: aastore
      // 619: dup_x1
      // 61a: swap
      // 61b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 61e: bipush 0
      // 61f: swap
      // 620: aastore
      // 621: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44122 ]
      // 624: lload 4
      // 626: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62b: aload 65
      // 62d: lload 14
      // 62f: bipush 1
      // 630: anewarray 141
      // 633: dup_x2
      // 634: dup_x2
      // 635: pop
      // 636: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 639: bipush 0
      // 63a: swap
      // 63b: aastore
      // 63c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44123 ]
      // 63f: lload 4
      // 641: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 646: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5227 ]
      // 649: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44124 ]
      // 64c: lload 4
      // 64e: lxor
      // 64f: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 654: lload 39
      // 656: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 659: goto 6a1
      // 65c: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65f: athrow
      // 660: new dev/krypton/2l
      // 663: dup
      // 664: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5228 ]
      // 667: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44125 ]
      // 66a: lload 4
      // 66c: lxor
      // 66d: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 672: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5229 ]
      // 675: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44126 ]
      // 678: lload 4
      // 67a: lxor
      // 67b: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5230 ]
      // 683: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44127 ]
      // 686: lload 4
      // 688: lxor
      // 689: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5231 ]
      // 691: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44128 ]
      // 694: lload 4
      // 696: lxor
      // 697: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69c: lload 39
      // 69e: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 6a1: astore 76
      // 6a3: aload 3
      // 6a4: lload 18
      // 6a6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5232 ]
      // 6a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44129 ]
      // 6ac: lload 4
      // 6ae: lxor
      // 6af: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/7Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b4: iload 74
      // 6b6: i2d
      // 6b7: iload 75
      // 6b9: i2d
      // 6ba: iload 73
      // 6bc: i2d
      // 6bd: aload 76
      // 6bf: bipush 6
      // 6c1: anewarray 141
      // 6c4: dup_x1
      // 6c5: swap
      // 6c6: bipush 5
      // 6c7: swap
      // 6c8: aastore
      // 6c9: dup_x2
      // 6ca: dup_x2
      // 6cb: pop
      // 6cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6cf: bipush 4
      // 6d0: swap
      // 6d1: aastore
      // 6d2: dup_x2
      // 6d3: dup_x2
      // 6d4: pop
      // 6d5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6d8: bipush 3
      // 6d9: swap
      // 6da: aastore
      // 6db: dup_x2
      // 6dc: dup_x2
      // 6dd: pop
      // 6de: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6e1: bipush 2
      // 6e2: swap
      // 6e3: aastore
      // 6e4: dup_x1
      // 6e5: swap
      // 6e6: bipush 1
      // 6e7: swap
      // 6e8: aastore
      // 6e9: dup_x2
      // 6ea: dup_x2
      // 6eb: pop
      // 6ec: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ef: bipush 0
      // 6f0: swap
      // 6f1: aastore
      // 6f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44130 ]
      // 6f5: lload 4
      // 6f7: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fc: iload 74
      // 6fe: iload 73
      // 700: iadd
      // 701: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5233 ]
      // 704: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44131 ]
      // 707: lload 4
      // 709: lxor
      // 70a: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70f: iadd
      // 710: istore 77
      // 712: iload 67
      // 714: iload 69
      // 716: iload 67
      // 718: isub
      // 719: bipush 2
      // 71a: idiv
      // 71b: iadd
      // 71c: aload 3
      // 71d: lload 12
      // 71f: bipush 1
      // 720: anewarray 141
      // 723: dup_x2
      // 724: dup_x2
      // 725: pop
      // 726: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 729: bipush 0
      // 72a: swap
      // 72b: aastore
      // 72c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44132 ]
      // 72f: lload 4
      // 731: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 736: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2523 ]
      // 739: ddiv
      // 73a: d2i
      // 73b: isub
      // 73c: istore 78
      // 73e: aload 0
      // 73f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44133 ]
      // 742: lload 4
      // 744: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 749: iload 62
      // 74b: lload 4
      // 74d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44134 ]
      // 750: lcmp
      // 751: ifgt 764
      // 754: ifeq 761
      // 757: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26823 ]
      // 75a: goto 76f
      // 75d: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 760: athrow
      // 761: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5234 ]
      // 764: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44135 ]
      // 767: lload 4
      // 769: lxor
      // 76a: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/7Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76f: lload 41
      // 771: dup2_x1
      // 772: pop2
      // 773: bipush 2
      // 774: anewarray 141
      // 777: dup_x1
      // 778: swap
      // 779: bipush 1
      // 77a: swap
      // 77b: aastore
      // 77c: dup_x2
      // 77d: dup_x2
      // 77e: pop
      // 77f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 782: bipush 0
      // 783: swap
      // 784: aastore
      // 785: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44136 ]
      // 788: lload 4
      // 78a: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78f: aload 0
      // 790: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44137 ]
      // 793: lload 4
      // 795: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: lload 31
      // 79c: aload 3
      // 79d: iload 77
      // 79f: i2d
      // 7a0: iload 78
      // 7a2: i2d
      // 7a3: iload 68
      // 7a5: iload 77
      // 7a7: isub
      // 7a8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5235 ]
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44138 ]
      // 7ae: lload 4
      // 7b0: lxor
      // 7b1: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b6: isub
      // 7b7: i2d
      // 7b8: bipush 5
      // 7b9: anewarray 141
      // 7bc: dup_x2
      // 7bd: dup_x2
      // 7be: pop
      // 7bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7c2: bipush 4
      // 7c3: swap
      // 7c4: aastore
      // 7c5: dup_x2
      // 7c6: dup_x2
      // 7c7: pop
      // 7c8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7cb: bipush 3
      // 7cc: swap
      // 7cd: aastore
      // 7ce: dup_x2
      // 7cf: dup_x2
      // 7d0: pop
      // 7d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7d4: bipush 2
      // 7d5: swap
      // 7d6: aastore
      // 7d7: dup_x1
      // 7d8: swap
      // 7d9: bipush 1
      // 7da: swap
      // 7db: aastore
      // 7dc: dup_x2
      // 7dd: dup_x2
      // 7de: pop
      // 7df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e2: bipush 0
      // 7e3: swap
      // 7e4: aastore
      // 7e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44139 ]
      // 7e8: lload 4
      // 7ea: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ef: aload 63
      // 7f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44140 ]
      // 7f4: lload 4
      // 7f6: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fb: aload 60
      // 7fd: ifnonnull 818
      // 800: ifne b31
      // 803: goto 80a
      // 806: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 809: athrow
      // 80a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5236 ]
      // 80d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44141 ]
      // 810: lload 4
      // 812: lxor
      // 813: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 818: istore 79
      // 81a: iload 68
      // 81c: iload 79
      // 81e: isub
      // 81f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5237 ]
      // 822: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44142 ]
      // 825: lload 4
      // 827: lxor
      // 828: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82d: isub
      // 82e: istore 80
      // 830: iload 67
      // 832: iload 69
      // 834: iload 67
      // 836: isub
      // 837: bipush 2
      // 838: idiv
      // 839: iadd
      // 83a: iload 79
      // 83c: bipush 2
      // 83d: idiv
      // 83e: isub
      // 83f: istore 81
      // 841: iload 6
      // 843: lload 4
      // 845: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44143 ]
      // 848: lcmp
      // 849: ifgt 866
      // 84c: aload 60
      // 84e: ifnonnull 866
      // 851: iload 80
      // 853: if_icmplt 8c5
      // 856: goto 85d
      // 859: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 85c: athrow
      // 85d: iload 6
      // 85f: goto 866
      // 862: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 865: athrow
      // 866: iload 80
      // 868: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44144 ]
      // 86b: lload 4
      // 86d: lcmp
      // 86e: ifle 879
      // 871: aload 60
      // 873: ifnonnull 8a2
      // 876: iload 79
      // 878: iadd
      // 879: if_icmpgt 8c5
      // 87c: goto 883
      // 87f: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 882: athrow
      // 883: iload 2
      // 884: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44145 ]
      // 887: lload 4
      // 889: lcmp
      // 88a: ifle 8a6
      // 88d: aload 60
      // 88f: ifnonnull 8a6
      // 892: goto 899
      // 895: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 898: athrow
      // 899: iload 81
      // 89b: goto 8a2
      // 89e: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8a1: athrow
      // 8a2: if_icmplt 8c5
      // 8a5: iload 2
      // 8a6: aload 60
      // 8a8: ifnonnull 8c2
      // 8ab: iload 81
      // 8ad: iload 79
      // 8af: iadd
      // 8b0: if_icmpgt 8c5
      // 8b3: goto 8ba
      // 8b6: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8b9: athrow
      // 8ba: bipush 1
      // 8bb: goto 8c2
      // 8be: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8c1: athrow
      // 8c2: goto 8c6
      // 8c5: bipush 0
      // 8c6: istore 82
      // 8c8: iload 82
      // 8ca: lload 4
      // 8cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44146 ]
      // 8cf: lcmp
      // 8d0: ifge 9db
      // 8d3: aload 60
      // 8d5: ifnonnull 9db
      // 8d8: ifeq 9d9
      // 8db: goto 8e2
      // 8de: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e1: athrow
      // 8e2: aload 3
      // 8e3: new dev/krypton/2l
      // 8e6: dup
      // 8e7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5238 ]
      // 8ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44147 ]
      // 8ed: lload 4
      // 8ef: lxor
      // 8f0: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5239 ]
      // 8f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44148 ]
      // 8fb: lload 4
      // 8fd: lxor
      // 8fe: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 903: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5240 ]
      // 906: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44149 ]
      // 909: lload 4
      // 90b: lxor
      // 90c: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 911: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5241 ]
      // 914: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44150 ]
      // 917: lload 4
      // 919: lxor
      // 91a: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91f: lload 39
      // 921: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 924: iload 80
      // 926: bipush 2
      // 927: isub
      // 928: i2d
      // 929: iload 81
      // 92b: bipush 2
      // 92c: isub
      // 92d: i2d
      // 92e: iload 80
      // 930: iload 79
      // 932: iadd
      // 933: bipush 2
      // 934: iadd
      // 935: i2d
      // 936: iload 81
      // 938: iload 79
      // 93a: iadd
      // 93b: bipush 2
      // 93c: iadd
      // 93d: i2d
      // 93e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2524 ]
      // 941: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2525 ]
      // 944: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2526 ]
      // 947: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2527 ]
      // 94a: dstore 43
      // 94c: dstore 45
      // 94e: dstore 47
      // 950: dstore 49
      // 952: dstore 51
      // 954: dstore 53
      // 956: dstore 55
      // 958: dstore 57
      // 95a: astore 59
      // 95c: lload 10
      // 95e: aload 59
      // 960: dload 57
      // 962: dload 55
      // 964: dload 53
      // 966: dload 51
      // 968: dload 49
      // 96a: dload 47
      // 96c: dload 45
      // 96e: dload 43
      // 970: bipush 10
      // 972: anewarray 141
      // 975: dup_x2
      // 976: dup_x2
      // 977: pop
      // 978: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 97b: bipush 9
      // 97d: swap
      // 97e: aastore
      // 97f: dup_x2
      // 980: dup_x2
      // 981: pop
      // 982: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 985: bipush 8
      // 987: swap
      // 988: aastore
      // 989: dup_x2
      // 98a: dup_x2
      // 98b: pop
      // 98c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 98f: bipush 7
      // 991: swap
      // 992: aastore
      // 993: dup_x2
      // 994: dup_x2
      // 995: pop
      // 996: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 999: bipush 6
      // 99b: swap
      // 99c: aastore
      // 99d: dup_x2
      // 99e: dup_x2
      // 99f: pop
      // 9a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9a3: bipush 5
      // 9a4: swap
      // 9a5: aastore
      // 9a6: dup_x2
      // 9a7: dup_x2
      // 9a8: pop
      // 9a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9ac: bipush 4
      // 9ad: swap
      // 9ae: aastore
      // 9af: dup_x2
      // 9b0: dup_x2
      // 9b1: pop
      // 9b2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9b5: bipush 3
      // 9b6: swap
      // 9b7: aastore
      // 9b8: dup_x2
      // 9b9: dup_x2
      // 9ba: pop
      // 9bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9be: bipush 2
      // 9bf: swap
      // 9c0: aastore
      // 9c1: dup_x1
      // 9c2: swap
      // 9c3: bipush 1
      // 9c4: swap
      // 9c5: aastore
      // 9c6: dup_x2
      // 9c7: dup_x2
      // 9c8: pop
      // 9c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9cc: bipush 0
      // 9cd: swap
      // 9ce: aastore
      // 9cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44151 ]
      // 9d2: lload 4
      // 9d4: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d9: iload 82
      // 9db: ifeq a18
      // 9de: new dev/krypton/2l
      // 9e1: dup
      // 9e2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5242 ]
      // 9e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44152 ]
      // 9e8: lload 4
      // 9ea: lxor
      // 9eb: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5243 ]
      // 9f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44153 ]
      // 9f6: lload 4
      // 9f8: lxor
      // 9f9: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fe: lload 37
      // a00: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5244 ]
      // a03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44154 ]
      // a06: lload 4
      // a08: lxor
      // a09: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0e: invokespecial dev/krypton/2l.<init> (IIJI)V
      // a11: goto a59
      // a14: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a17: athrow
      // a18: new dev/krypton/2l
      // a1b: dup
      // a1c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5245 ]
      // a1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44155 ]
      // a22: lload 4
      // a24: lxor
      // a25: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5246 ]
      // a2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44156 ]
      // a30: lload 4
      // a32: lxor
      // a33: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a38: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5247 ]
      // a3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44157 ]
      // a3e: lload 4
      // a40: lxor
      // a41: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a46: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5248 ]
      // a49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44158 ]
      // a4c: lload 4
      // a4e: lxor
      // a4f: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a54: lload 39
      // a56: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // a59: astore 83
      // a5b: iload 80
      // a5d: i2d
      // a5e: iload 79
      // a60: i2d
      // a61: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2528 ]
      // a64: ddiv
      // a65: dadd
      // a66: dstore 84
      // a68: iload 81
      // a6a: i2d
      // a6b: iload 79
      // a6d: i2d
      // a6e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2529 ]
      // a71: ddiv
      // a72: dadd
      // a73: dstore 86
      // a75: aload 3
      // a76: dload 84
      // a78: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2530 ]
      // a7b: dsub
      // a7c: dload 86
      // a7e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2531 ]
      // a81: dsub
      // a82: dload 84
      // a84: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2532 ]
      // a87: dadd
      // a88: dload 86
      // a8a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2533 ]
      // a8d: dadd
      // a8e: lload 20
      // a90: aload 83
      // a92: bipush 6
      // a94: anewarray 141
      // a97: dup_x1
      // a98: swap
      // a99: bipush 5
      // a9a: swap
      // a9b: aastore
      // a9c: dup_x2
      // a9d: dup_x2
      // a9e: pop
      // a9f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aa2: bipush 4
      // aa3: swap
      // aa4: aastore
      // aa5: dup_x2
      // aa6: dup_x2
      // aa7: pop
      // aa8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // aab: bipush 3
      // aac: swap
      // aad: aastore
      // aae: dup_x2
      // aaf: dup_x2
      // ab0: pop
      // ab1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ab4: bipush 2
      // ab5: swap
      // ab6: aastore
      // ab7: dup_x2
      // ab8: dup_x2
      // ab9: pop
      // aba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // abd: bipush 1
      // abe: swap
      // abf: aastore
      // ac0: dup_x2
      // ac1: dup_x2
      // ac2: pop
      // ac3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ac6: bipush 0
      // ac7: swap
      // ac8: aastore
      // ac9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44159 ]
      // acc: lload 4
      // ace: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad3: aload 3
      // ad4: dload 84
      // ad6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2534 ]
      // ad9: dsub
      // ada: dload 86
      // adc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2535 ]
      // adf: dadd
      // ae0: dload 84
      // ae2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2536 ]
      // ae5: dadd
      // ae6: dload 86
      // ae8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2537 ]
      // aeb: dsub
      // aec: lload 20
      // aee: aload 83
      // af0: bipush 6
      // af2: anewarray 141
      // af5: dup_x1
      // af6: swap
      // af7: bipush 5
      // af8: swap
      // af9: aastore
      // afa: dup_x2
      // afb: dup_x2
      // afc: pop
      // afd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b00: bipush 4
      // b01: swap
      // b02: aastore
      // b03: dup_x2
      // b04: dup_x2
      // b05: pop
      // b06: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b09: bipush 3
      // b0a: swap
      // b0b: aastore
      // b0c: dup_x2
      // b0d: dup_x2
      // b0e: pop
      // b0f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b12: bipush 2
      // b13: swap
      // b14: aastore
      // b15: dup_x2
      // b16: dup_x2
      // b17: pop
      // b18: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b1b: bipush 1
      // b1c: swap
      // b1d: aastore
      // b1e: dup_x2
      // b1f: dup_x2
      // b20: pop
      // b21: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b24: bipush 0
      // b25: swap
      // b26: aastore
      // b27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44160 ]
      // b2a: lload 4
      // b2c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b31: return
   }

   @Override
   public 2l _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      long var5 = (var2 ^ (long)Constants.cl<"c",44161>()) & (long)Constants.cl<"c",44162>();
      int var10000 = d<"m">((int)Constants.ci<"c",5249>(), (long)Constants.cl<"c",44163>() ^ var2);
      Object[] var10004 = new Object[]{null, null, var4};
      var10004[1] = var5;
      var10004[0] = var10000;
      return f<"ç">(var10004, (long)Constants.cl<"c",44164>(), var2);
   }

   @Override
   public int _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return f<"ó">((long)Constants.cl<"c",44165>(), var2)[0];
   }

   @Override
   protected int _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return f<"ó">((long)Constants.cl<"c",44166>(), var2)[0] + f<"ó">((long)Constants.cl<"c",44167>(), var2)[1];
   }

   private void _/* $VF was: 7*/(int param1, char param2, short param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 32
      // 004: lshl
      // 005: iload 2
      // 006: i2l
      // 007: bipush 48
      // 009: lshl
      // 00a: bipush 32
      // 00c: lushr
      // 00d: lor
      // 00e: iload 3
      // 00f: i2l
      // 010: bipush 48
      // 012: lshl
      // 013: bipush 48
      // 015: lushr
      // 016: lor
      // 017: getstatic dev/krypton/7Z.b J
      // 01a: lxor
      // 01b: lstore 4
      // 01d: lload 4
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44168 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44169 ]
      // 027: land
      // 028: lstore 6
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44170 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44171 ]
      // 032: land
      // 033: lstore 8
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44172 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44173 ]
      // 03d: land
      // 03e: lstore 10
      // 040: pop2
      // 041: invokestatic dev/krypton/5S.5 ()[Ldev/krypton/0Z;
      // 044: astore 12
      // 046: aload 0
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44174 ]
      // 04a: lload 4
      // 04c: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: lload 10
      // 053: bipush 1
      // 054: anewarray 141
      // 057: dup_x2
      // 058: dup_x2
      // 059: pop
      // 05a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05d: bipush 0
      // 05e: swap
      // 05f: aastore
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44175 ]
      // 063: lload 4
      // 065: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44176 ]
      // 06d: lload 4
      // 06f: invokedynamic ó (JJ)Ljava/util/Locale; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44177 ]
      // 077: lload 4
      // 079: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26824 ]
      // 081: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26825 ]
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44178 ]
      // 087: lload 4
      // 089: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: astore 13
      // 090: aload 13
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44179 ]
      // 095: lload 4
      // 097: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 12
      // 09e: ifnonnull 10d
      // 0a1: ifeq 10c
      // 0a4: goto 0ab
      // 0a7: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44180 ]
      // 0af: lload 4
      // 0b1: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44181 ]
      // 0b9: lload 4
      // 0bb: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: astore 14
      // 0c2: aload 14
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44182 ]
      // 0c7: lload 4
      // 0c9: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ifeq 10b
      // 0d1: aload 14
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44183 ]
      // 0d6: lload 4
      // 0d8: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: checkcast dev/krypton/5M
      // 0e0: astore 15
      // 0e2: aload 12
      // 0e4: aload 15
      // 0e6: lload 6
      // 0e8: bipush 0
      // 0e9: bipush 2
      // 0ea: anewarray 141
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f2: bipush 1
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x2
      // 0f6: dup_x2
      // 0f7: pop
      // 0f8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fb: bipush 0
      // 0fc: swap
      // 0fd: aastore
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44184 ]
      // 101: lload 4
      // 103: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ifnull 0c2
      // 10b: return
      // 10c: bipush 0
      // 10d: istore 14
      // 10f: aload 0
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44185 ]
      // 113: lload 4
      // 115: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44186 ]
      // 11d: lload 4
      // 11f: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: astore 15
      // 126: aload 15
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44187 ]
      // 12b: lload 4
      // 12d: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifeq 227
      // 135: aload 15
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44188 ]
      // 13a: lload 4
      // 13c: invokedynamic ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: checkcast dev/krypton/5M
      // 144: astore 16
      // 146: aload 12
      // 148: iload 3
      // 149: ifle 196
      // 14c: ifnonnull 194
      // 14f: iload 14
      // 151: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5250 ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44189 ]
      // 157: lload 4
      // 159: lxor
      // 15a: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: if_icmplt 199
      // 162: goto 169
      // 165: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: aload 16
      // 16b: lload 6
      // 16d: bipush 0
      // 16e: bipush 2
      // 16f: anewarray 141
      // 172: dup_x1
      // 173: swap
      // 174: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 177: bipush 1
      // 178: swap
      // 179: aastore
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44190 ]
      // 186: lload 4
      // 188: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: goto 194
      // 190: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 193: athrow
      // 194: aload 12
      // 196: ifnull 126
      // 199: aload 16
      // 19b: lload 8
      // 19d: bipush 1
      // 19e: anewarray 141
      // 1a1: dup_x2
      // 1a2: dup_x2
      // 1a3: pop
      // 1a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a7: bipush 0
      // 1a8: swap
      // 1a9: aastore
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44191 ]
      // 1ad: lload 4
      // 1af: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44192 ]
      // 1b7: lload 4
      // 1b9: invokedynamic ó (JJ)Ljava/util/Locale; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44193 ]
      // 1c1: lload 4
      // 1c3: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26826 ]
      // 1cb: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 26827 ]
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44194 ]
      // 1d1: lload 4
      // 1d3: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: astore 17
      // 1da: iload 2
      // 1db: aload 17
      // 1dd: aload 13
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44195 ]
      // 1e2: lload 4
      // 1e4: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: istore 18
      // 1eb: ifle 21b
      // 1ee: aload 16
      // 1f0: lload 6
      // 1f2: iload 18
      // 1f4: bipush 2
      // 1f5: anewarray 141
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1fd: bipush 1
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x2
      // 201: dup_x2
      // 202: pop
      // 203: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 206: bipush 0
      // 207: swap
      // 208: aastore
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44196 ]
      // 20c: lload 4
      // 20e: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: iload 18
      // 215: ifeq 222
      // 218: iinc 14 1
      // 21b: goto 222
      // 21e: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 221: athrow
      // 222: aload 12
      // 224: ifnull 126
      // 227: iload 1
      // 228: ifle 126
      // 22b: return
   }

   public boolean _/* $VF was: 9*/(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_11908
      // 11: astore 2
      // 12: pop
      // 13: getstatic dev/krypton/7Z.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44197 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44198 ]
      // 22: land
      // 23: lstore 5
      // 25: dup2
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44199 ]
      // 29: lxor
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44200 ]
      // 2d: land
      // 2e: lstore 7
      // 30: pop2
      // 31: invokestatic dev/krypton/5S.5 ()[Ldev/krypton/0Z;
      // 34: astore 9
      // 36: aload 0
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44201 ]
      // 3a: lload 3
      // 3b: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: aload 9
      // 42: ifnonnull bc
      // 45: ifeq b4
      // 48: goto 4f
      // 4b: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e: athrow
      // 4f: aload 0
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44202 ]
      // 53: lload 3
      // 54: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: lload 5
      // 5b: bipush 1
      // 5c: anewarray 141
      // 5f: dup_x2
      // 60: dup_x2
      // 61: pop
      // 62: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 65: bipush 0
      // 66: swap
      // 67: aastore
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44203 ]
      // 6b: lload 3
      // 6c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aload 9
      // 73: ifnonnull bc
      // 76: goto 7d
      // 79: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: ifeq b4
      // 80: goto 87
      // 83: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 86: athrow
      // 87: aload 2
      // 88: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44204 ]
      // 8b: lload 3
      // 8c: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: aload 9
      // 93: ifnonnull e7
      // 96: goto 9d
      // 99: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9c: athrow
      // 9d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5251 ]
      // a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44205 ]
      // a3: lload 3
      // a4: lxor
      // a5: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: if_icmpne bd
      // ad: goto b4
      // b0: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b3: athrow
      // b4: bipush 0
      // b5: goto bc
      // b8: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bb: athrow
      // bc: ireturn
      // bd: aload 0
      // be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44206 ]
      // c1: lload 3
      // c2: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: lload 7
      // c9: aload 2
      // ca: bipush 2
      // cb: anewarray 141
      // ce: dup_x1
      // cf: swap
      // d0: bipush 1
      // d1: swap
      // d2: aastore
      // d3: dup_x2
      // d4: dup_x2
      // d5: pop
      // d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d9: bipush 0
      // da: swap
      // db: aastore
      // dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44207 ]
      // df: lload 3
      // e0: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: pop
      // e6: bipush 1
      // e7: ireturn
   }

   @Override
   public void _e/* $VF was: 6e*/(Object[] var1) {
      long var2 = (Long)var1[1];
      class_11908 var4 = (class_11908)var1[0];
      long var5 = (var2 ^ (long)Constants.cl<"c",44208>()) & (long)Constants.cl<"c",44209>();
      super.6e(new Object[]{var4, var5});
   }

   public void _q/* $VF was: 9q*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00e: checkcast net/minecraft/class_11905
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/7Z.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44210 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44211 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44212 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44213 ]
      // 02d: land
      // 02e: dup2
      // 02f: bipush 32
      // 031: lushr
      // 032: l2i
      // 033: istore 7
      // 035: dup2
      // 036: bipush 32
      // 038: lshl
      // 039: bipush 32
      // 03b: lushr
      // 03c: l2i
      // 03d: istore 8
      // 03f: pop2
      // 040: pop2
      // 041: invokestatic dev/krypton/5S.5 ()[Ldev/krypton/0Z;
      // 044: astore 9
      // 046: aload 0
      // 047: aload 9
      // 049: ifnonnull 067
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44214 ]
      // 04f: lload 3
      // 050: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ifeq 17c
      // 058: goto 05f
      // 05b: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05e: athrow
      // 05f: aload 0
      // 060: goto 067
      // 063: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 066: athrow
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44215 ]
      // 06a: lload 3
      // 06b: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: lload 5
      // 072: bipush 1
      // 073: anewarray 141
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44216 ]
      // 082: lload 3
      // 083: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 9
      // 08a: ifnonnull 0a8
      // 08d: ifeq 17c
      // 090: goto 097
      // 093: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 096: athrow
      // 097: aload 2
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44217 ]
      // 09b: lload 3
      // 09c: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a7: athrow
      // 0a8: istore 10
      // 0aa: iload 10
      // 0ac: lload 3
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44218 ]
      // 0b0: lcmp
      // 0b1: ifgt 0c2
      // 0b4: aload 9
      // 0b6: ifnonnull 17b
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44219 ]
      // 0bc: lload 3
      // 0bd: invokedynamic ç (IJJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44220 ]
      // 0c5: lload 3
      // 0c6: lcmp
      // 0c7: ifle 174
      // 0ca: ifne 143
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: iload 10
      // 0d6: aload 9
      // 0d8: ifnonnull 17b
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e1: athrow
      // 0e2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5252 ]
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44221 ]
      // 0e8: lload 3
      // 0e9: lxor
      // 0ea: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: if_icmpeq 143
      // 0f2: goto 0f9
      // 0f5: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f8: athrow
      // 0f9: iload 10
      // 0fb: aload 9
      // 0fd: ifnonnull 17b
      // 100: goto 107
      // 103: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 106: athrow
      // 107: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5253 ]
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44222 ]
      // 10d: lload 3
      // 10e: lxor
      // 10f: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: if_icmpeq 143
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: iload 10
      // 120: aload 9
      // 122: ifnonnull 17b
      // 125: goto 12c
      // 128: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12b: athrow
      // 12c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5254 ]
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44223 ]
      // 132: lload 3
      // 133: lxor
      // 134: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: if_icmpne 17c
      // 13c: goto 143
      // 13f: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 142: athrow
      // 143: aload 0
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44224 ]
      // 147: lload 3
      // 148: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 2
      // 14e: iload 7
      // 150: iload 8
      // 152: bipush 3
      // 153: anewarray 141
      // 156: dup_x1
      // 157: swap
      // 158: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15b: bipush 2
      // 15c: swap
      // 15d: aastore
      // 15e: dup_x1
      // 15f: swap
      // 160: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 163: bipush 1
      // 164: swap
      // 165: aastore
      // 166: dup_x1
      // 167: swap
      // 168: bipush 0
      // 169: swap
      // 16a: aastore
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44225 ]
      // 16e: lload 3
      // 16f: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: goto 17b
      // 177: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17a: athrow
      // 17b: pop
      // 17c: return
   }

   @Override
   public void _/* $VF was: 5*/(Object[] param1) {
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
      // 004: checkcast java/lang/Boolean
      // 007: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast net/minecraft/class_11909
      // 01c: astore 2
      // 01d: pop
      // 01e: lload 3
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44226 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44227 ]
      // 027: land
      // 028: lstore 6
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44228 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44229 ]
      // 032: land
      // 033: lstore 8
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44230 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44231 ]
      // 03d: land
      // 03e: lstore 10
      // 040: dup2
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44232 ]
      // 044: lxor
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44233 ]
      // 048: land
      // 049: lstore 12
      // 04b: dup2
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44234 ]
      // 04f: lxor
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44235 ]
      // 053: land
      // 054: lstore 14
      // 056: dup2
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44236 ]
      // 05a: lxor
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44237 ]
      // 05e: land
      // 05f: lstore 16
      // 061: dup2
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44238 ]
      // 065: lxor
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44239 ]
      // 069: land
      // 06a: lstore 18
      // 06c: pop2
      // 06d: invokestatic dev/krypton/5S.5 ()[Ldev/krypton/0Z;
      // 070: astore 20
      // 072: aload 0
      // 073: aload 20
      // 075: ifnonnull 0f3
      // 078: aload 2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44240 ]
      // 07c: lload 3
      // 07d: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: lload 16
      // 084: dup2_x2
      // 085: pop2
      // 086: aload 2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44241 ]
      // 08a: lload 3
      // 08b: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: bipush 3
      // 091: anewarray 141
      // 094: dup_x2
      // 095: dup_x2
      // 096: pop
      // 097: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09a: bipush 2
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x2
      // 09e: dup_x2
      // 09f: pop
      // 0a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a3: bipush 1
      // 0a4: swap
      // 0a5: aastore
      // 0a6: dup_x2
      // 0a7: dup_x2
      // 0a8: pop
      // 0a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ac: bipush 0
      // 0ad: swap
      // 0ae: aastore
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44242 ]
      // 0b2: lload 3
      // 0b3: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ifne 0f2
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44243 ]
      // 0c6: lload 3
      // 0c7: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: bipush 0
      // 0cd: lload 10
      // 0cf: bipush 2
      // 0d0: anewarray 141
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 1
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x1
      // 0dd: swap
      // 0de: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e1: bipush 0
      // 0e2: swap
      // 0e3: aastore
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44244 ]
      // 0e7: lload 3
      // 0e8: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: return
      // 0ee: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: aload 20
      // 0f5: ifnonnull 3a3
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44245 ]
      // 0fb: lload 3
      // 0fc: invokedynamic Ï (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ifeq 39b
      // 104: goto 10b
      // 107: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10a: athrow
      // 10b: aload 0
      // 10c: aload 20
      // 10e: ifnonnull 3a3
      // 111: goto 118
      // 114: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 117: athrow
      // 118: aload 2
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44246 ]
      // 11c: lload 3
      // 11d: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: aload 2
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44247 ]
      // 126: lload 3
      // 127: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: lload 6
      // 12e: bipush 3
      // 12f: anewarray 141
      // 132: dup_x2
      // 133: dup_x2
      // 134: pop
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: bipush 2
      // 139: swap
      // 13a: aastore
      // 13b: dup_x2
      // 13c: dup_x2
      // 13d: pop
      // 13e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 141: bipush 1
      // 142: swap
      // 143: aastore
      // 144: dup_x2
      // 145: dup_x2
      // 146: pop
      // 147: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 14a: bipush 0
      // 14b: swap
      // 14c: aastore
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44248 ]
      // 150: lload 3
      // 151: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ifeq 39b
      // 159: goto 160
      // 15c: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15f: athrow
      // 160: aload 0
      // 161: aload 20
      // 163: lload 3
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44249 ]
      // 167: lcmp
      // 168: ifgt 3ed
      // 16b: ifnonnull 3ce
      // 16e: goto 175
      // 171: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 174: athrow
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44250 ]
      // 178: lload 3
      // 179: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: bipush 1
      // 17f: lload 10
      // 181: bipush 2
      // 182: anewarray 141
      // 185: dup_x2
      // 186: dup_x2
      // 187: pop
      // 188: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18b: bipush 1
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x1
      // 18f: swap
      // 190: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 193: bipush 0
      // 194: swap
      // 195: aastore
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44251 ]
      // 199: lload 3
      // 19a: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 0
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44252 ]
      // 1a3: lload 3
      // 1a4: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 2
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44253 ]
      // 1ad: lload 3
      // 1ae: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: aload 2
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44254 ]
      // 1b7: lload 3
      // 1b8: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: lload 8
      // 1bf: bipush 3
      // 1c0: anewarray 141
      // 1c3: dup_x2
      // 1c4: dup_x2
      // 1c5: pop
      // 1c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c9: bipush 2
      // 1ca: swap
      // 1cb: aastore
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d2: bipush 1
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1db: bipush 0
      // 1dc: swap
      // 1dd: aastore
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44255 ]
      // 1e1: lload 3
      // 1e2: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: pop
      // 1e8: aload 0
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44256 ]
      // 1ec: lload 3
      // 1ed: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: bipush 1
      // 1f3: lload 10
      // 1f5: bipush 2
      // 1f6: anewarray 141
      // 1f9: dup_x2
      // 1fa: dup_x2
      // 1fb: pop
      // 1fc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ff: bipush 1
      // 200: swap
      // 201: aastore
      // 202: dup_x1
      // 203: swap
      // 204: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 207: bipush 0
      // 208: swap
      // 209: aastore
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44257 ]
      // 20d: lload 3
      // 20e: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: aload 0
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44258 ]
      // 217: lload 3
      // 218: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: lload 12
      // 21f: bipush 1
      // 220: anewarray 141
      // 223: dup_x2
      // 224: dup_x2
      // 225: pop
      // 226: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 229: bipush 0
      // 22a: swap
      // 22b: aastore
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44259 ]
      // 22f: lload 3
      // 230: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44260 ]
      // 238: lload 3
      // 239: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: ifne 3cd
      // 241: goto 248
      // 244: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 247: athrow
      // 248: aload 0
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44261 ]
      // 24c: lload 3
      // 24d: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: aload 0
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44262 ]
      // 256: lload 3
      // 257: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: iadd
      // 25d: istore 21
      // 25f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5255 ]
      // 262: aload 0
      // 263: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44263 ]
      // 266: lload 3
      // 267: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44264 ]
      // 26f: lload 3
      // 270: invokedynamic ó (JJ)[I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: bipush 0
      // 276: iaload
      // 277: iadd
      // 278: bipush 4
      // 279: iadd
      // 27a: istore 22
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44265 ]
      // 27f: lload 3
      // 280: lxor
      // 281: aload 0
      // 282: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44266 ]
      // 285: lload 3
      // 286: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44267 ]
      // 28e: lload 3
      // 28f: invokedynamic ó (JJ)[I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: bipush 0
      // 295: iaload
      // 296: iadd
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44268 ]
      // 29a: lload 3
      // 29b: invokedynamic ó (JJ)[I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: bipush 1
      // 2a1: iaload
      // 2a2: iadd
      // 2a3: bipush 4
      // 2a4: isub
      // 2a5: istore 23
      // 2a7: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: istore 24
      // 2ae: iload 21
      // 2b0: iload 24
      // 2b2: isub
      // 2b3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5256 ]
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44269 ]
      // 2b9: lload 3
      // 2ba: lxor
      // 2bb: invokedynamic m (IJ)I bsm=dev/krypton/7Z.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: isub
      // 2c1: istore 25
      // 2c3: iload 22
      // 2c5: iload 23
      // 2c7: iload 22
      // 2c9: isub
      // 2ca: bipush 2
      // 2cb: idiv
      // 2cc: iadd
      // 2cd: iload 24
      // 2cf: bipush 2
      // 2d0: idiv
      // 2d1: isub
      // 2d2: istore 26
      // 2d4: aload 2
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44270 ]
      // 2d8: lload 3
      // 2d9: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: iload 25
      // 2e0: i2d
      // 2e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44271 ]
      // 2e4: lload 3
      // 2e5: lcmp
      // 2e6: ifle 324
      // 2e9: aload 20
      // 2eb: ifnonnull 324
      // 2ee: dcmpl
      // 2ef: iflt 396
      // 2f2: goto 2f9
      // 2f5: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f8: athrow
      // 2f9: aload 2
      // 2fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44272 ]
      // 2fd: lload 3
      // 2fe: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: iload 25
      // 305: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44273 ]
      // 308: lload 3
      // 309: lcmp
      // 30a: ifle 34f
      // 30d: aload 20
      // 30f: ifnonnull 34f
      // 312: goto 319
      // 315: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 318: athrow
      // 319: iload 24
      // 31b: iadd
      // 31c: i2d
      // 31d: goto 324
      // 320: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 323: athrow
      // 324: dcmpg
      // 325: ifgt 396
      // 328: aload 2
      // 329: lload 3
      // 32a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44274 ]
      // 32d: lcmp
      // 32e: ifge 35c
      // 331: aload 20
      // 333: ifnonnull 35c
      // 336: goto 33d
      // 339: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33c: athrow
      // 33d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44275 ]
      // 340: lload 3
      // 341: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: iload 26
      // 348: goto 34f
      // 34b: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34e: athrow
      // 34f: i2d
      // 350: dcmpl
      // 351: iflt 396
      // 354: aload 2
      // 355: goto 35c
      // 358: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35b: athrow
      // 35c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44276 ]
      // 35f: lload 3
      // 360: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: iload 26
      // 367: iload 24
      // 369: iadd
      // 36a: i2d
      // 36b: dcmpg
      // 36c: ifgt 396
      // 36f: aload 0
      // 370: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44277 ]
      // 373: lload 3
      // 374: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: lload 18
      // 37b: bipush 1
      // 37c: anewarray 141
      // 37f: dup_x2
      // 380: dup_x2
      // 381: pop
      // 382: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 385: bipush 0
      // 386: swap
      // 387: aastore
      // 388: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44278 ]
      // 38b: lload 3
      // 38c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: return
      // 392: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 395: athrow
      // 396: aload 20
      // 398: ifnull 3cd
      // 39b: aload 0
      // 39c: goto 3a3
      // 39f: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a2: athrow
      // 3a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44279 ]
      // 3a6: lload 3
      // 3a7: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: bipush 0
      // 3ad: lload 10
      // 3af: bipush 2
      // 3b0: anewarray 141
      // 3b3: dup_x2
      // 3b4: dup_x2
      // 3b5: pop
      // 3b6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b9: bipush 1
      // 3ba: swap
      // 3bb: aastore
      // 3bc: dup_x1
      // 3bd: swap
      // 3be: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3c1: bipush 0
      // 3c2: swap
      // 3c3: aastore
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44280 ]
      // 3c7: lload 3
      // 3c8: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: aload 0
      // 3ce: aload 2
      // 3cf: iload 5
      // 3d1: lload 14
      // 3d3: bipush 3
      // 3d4: anewarray 141
      // 3d7: dup_x2
      // 3d8: dup_x2
      // 3d9: pop
      // 3da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3dd: bipush 2
      // 3de: swap
      // 3df: aastore
      // 3e0: dup_x1
      // 3e1: swap
      // 3e2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3e5: bipush 1
      // 3e6: swap
      // 3e7: aastore
      // 3e8: dup_x1
      // 3e9: swap
      // 3ea: bipush 0
      // 3eb: swap
      // 3ec: aastore
      // 3ed: invokespecial dev/krypton/7z.5 ([Ljava/lang/Object;)V
      // 3f0: return
   }

   @Override
   public void _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",44281>()) & (long)Constants.cl<"c",44282>();
      long var6 = (var2 ^ (long)Constants.cl<"c",44283>()) & (long)Constants.cl<"c",44284>();
      super.2(new Object[]{var6});
      3_ var10000 = f<"Ï">(this, (long)Constants.cl<"c",44285>(), var2);
      Object[] var10004 = new Object[]{null, var4};
      var10004[0] = true;
      f<"ò">(var10000, var10004, (long)Constants.cl<"c",44286>(), var2);
   }

   private boolean _/* $VF was: 8*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 4
      // 0c: dup
      // 0d: bipush 2
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 6
      // 17: dup
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast java/lang/Double
      // 1d: invokevirtual java/lang/Double.doubleValue ()D
      // 20: dstore 2
      // 21: pop
      // 22: getstatic dev/krypton/7Z.b J
      // 25: lload 6
      // 27: lxor
      // 28: lstore 6
      // 2a: invokestatic dev/krypton/5S.5 ()[Ldev/krypton/0Z;
      // 2d: astore 8
      // 2f: aload 0
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44287 ]
      // 33: lload 6
      // 35: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44288 ]
      // 3d: lload 6
      // 3f: invokedynamic ó (JJ)[I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: bipush 0
      // 45: iaload
      // 46: iadd
      // 47: istore 9
      // 49: dload 2
      // 4a: aload 0
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44289 ]
      // 4e: lload 6
      // 50: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: i2d
      // 56: aload 8
      // 58: ifnonnull 86
      // 5b: dcmpl
      // 5c: ifle e8
      // 5f: goto 66
      // 62: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65: athrow
      // 66: dload 2
      // 67: aload 0
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44290 ]
      // 6b: lload 6
      // 6d: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: aload 0
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44291 ]
      // 76: lload 6
      // 78: invokedynamic Ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: iadd
      // 7e: i2d
      // 7f: goto 86
      // 82: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 85: athrow
      // 86: aload 8
      // 88: lload 6
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44292 ]
      // 8d: lcmp
      // 8e: ifgt ad
      // 91: ifnonnull ab
      // 94: dcmpg
      // 95: ifge e8
      // 98: goto 9f
      // 9b: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9e: athrow
      // 9f: dload 4
      // a1: iload 9
      // a3: i2d
      // a4: goto ab
      // a7: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // aa: athrow
      // ab: aload 8
      // ad: ifnonnull d4
      // b0: dcmpl
      // b1: ifle e8
      // b4: goto bb
      // b7: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ba: athrow
      // bb: dload 4
      // bd: iload 9
      // bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 44293 ]
      // c2: lload 6
      // c4: invokedynamic ó (JJ)[I bsm=dev/krypton/7Z.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: bipush 1
      // ca: iaload
      // cb: iadd
      // cc: i2d
      // cd: goto d4
      // d0: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d3: athrow
      // d4: dcmpg
      // d5: aload 8
      // d7: ifnonnull e5
      // da: ifge e8
      // dd: goto e4
      // e0: invokestatic dev/krypton/7Z.b (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e3: athrow
      // e4: bipush 1
      // e5: goto e9
      // e8: bipush 0
      // e9: ireturn
   }

   static {
      b();
      long var11 = b ^ 19643050158865L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "M\u0097uÄøis\u0005©áµKx!°ß\u0010OéëE¹||×zÍêß\u0003\u0003ãó";
      int var19 = "M\u0097uÄøis\u0005©áµKx!°ß\u0010OéëE¹||×zÍêß\u0003\u0003ãó".length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     f = var20;
                     g = new String[4];
                     n = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[37];
                     int var3 = 0;
                     String var4 = "ç½\u0007¤·=;ê§Íø\u0001\u0080Âa¹×\u0090á\u0084W¿Âp×làÐ\u0084ª½ó¶ê\u001cyîw\u0011¦Z\u0006\u009cÄê´§Dqâgïà»\u00156Ö\f¢wl\u008bVy\t|µ\u0016Ì-Ó\u0081×ºÈ²\u008eý\u0094¹40ÖÀÌXù\u008dú\fÙ9²\f\u007f\u008a\u000f\u008clH\u0017¬÷J\u0019Ç¤B;?zÊ#\"\u001bÏñ3e\u0080\u0014³\u0096o|5½×9Ç\u0091>Z\u0001æûð1ô\u0016ø\u0087æª¶ë²Ög\u0010\u0093=ìÖðÌ\u0014\u000f\u0096h\u009b\r\u0015£\u001eRó\u0000¦Ìc\u0014kC\u0006îN\u0086Ü\u008f\u0014ggÏ'W\u001eT\u007f\u008c\n\u0098ÁþðÀ\u001c_rËÉµIr¦7K»\u001a\u0005åöõy)\u0087\u0010\u009c_ø6\u0014ù\f)\u0089ü\u000f!*ÂG±mÆ\u009d)ô\u00066\u0007\u0004µ:¢¥à!þ?\u0092Ml\u000fnÇÌs~ÝÔPQáÜ\u0082\u00adÝ8\u000b+¾K®°5\u008eì\u0086\u008d";
                     int var5 = "ç½\u0007¤·=;ê§Íø\u0001\u0080Âa¹×\u0090á\u0084W¿Âp×làÐ\u0084ª½ó¶ê\u001cyîw\u0011¦Z\u0006\u009cÄê´§Dqâgïà»\u00156Ö\f¢wl\u008bVy\t|µ\u0016Ì-Ó\u0081×ºÈ²\u008eý\u0094¹40ÖÀÌXù\u008dú\fÙ9²\f\u007f\u008a\u000f\u008clH\u0017¬÷J\u0019Ç¤B;?zÊ#\"\u001bÏñ3e\u0080\u0014³\u0096o|5½×9Ç\u0091>Z\u0001æûð1ô\u0016ø\u0087æª¶ë²Ög\u0010\u0093=ìÖðÌ\u0014\u000f\u0096h\u009b\r\u0015£\u001eRó\u0000¦Ìc\u0014kC\u0006îN\u0086Ü\u008f\u0014ggÏ'W\u001eT\u007f\u008c\n\u0098ÁþðÀ\u001c_rËÉµIr¦7K»\u001a\u0005åöõy)\u0087\u0010\u009c_ø6\u0014ù\f)\u0089ü\u000f!*ÂG±mÆ\u009d)ô\u00066\u0007\u0004µ:¢¥à!þ?\u0092Ml\u000fnÇÌs~ÝÔPQáÜ\u0082\u00adÝ8\u000b+¾K®°5\u008eì\u0086\u008d"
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
                                    l = var6;
                                    m = new Integer[37];
                                    0 = d<"m">(229, var11 ^ 3335569030953424603L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "îI±ª¹ÿ\u0092@\u0096©ÿ}\u0097Ó§Ê";
                                 var5 = "îI±ª¹ÿ\u0092@\u0096©ÿ}\u0097Ó§Ê".length();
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

                  var17 = "åp×lß2B\u0010¬q$\u0095Yý.\u001b\u001fFR|ï\u0087<\u001eE\u008dk¦M\u0090¯&¦ÌÎ#\u007fpEM0Äù´\u0011Lñ\u0097\u001eû \u008b%/D\u0097÷ßJ\u008e\u0083}Î¡\u009d :\u000e&#¡ÀC=\u0091Øryi\u001a\u009a\u001bÇ\u0082bùìY\t";
                  var19 = "åp×lß2B\u0010¬q$\u0095Yý.\u001b\u001fFR|ï\u0087<\u001eE\u008dk¦M\u0090¯&¦ÌÎ#\u007fpEM0Äù´\u0011Lñ\u0097\u001eû \u008b%/D\u0097÷ßJ\u008e\u0083}Î¡\u009d :\u000e&#¡ÀC=\u0091Øryi\u001a\u009a\u001bÇ\u0082bùìY\t"
                     .length();
                  var16 = '(';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static 2Q b(2Q var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5257>() & var0[var4]) < 192) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",44294>()) ^ (int)Constants.ci<"c",5258>();
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26828>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26829>()),
                  new IvParameterSpec(new byte[8])
               };
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",26830>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes((String)Constants.cs<"c",26831>());
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
            (String)Constants.cs<"c",26832>() + (String)Constants.cs<"c",26833>() + var1 + (String)Constants.cs<"c",26834>() + var2.toString(), var5
         );
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",44295>()) ^ (int)Constants.ci<"c",5259>();
      if (m[var3] == null) {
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
         long var5 = l[var3];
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
         Object[] var9 = (Object[])n.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26835>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26836>()),
                  new IvParameterSpec(new byte[8])
               };
               n.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",26837>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5260>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5261>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5262>()) << 8
            | var10[7] & (int)Constants.ci<"c",5263>();
         m[var3] = var15;
      }

      return m[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",26838>() + (String)Constants.cs<"c",26839>() + var1 + (String)Constants.cs<"c",26840>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 58;
               case 1 -> 7;
               case 2 -> 50;
               case 3 -> 47;
               case 4 -> 6;
               case 5 -> 3;
               case 6 -> 1;
               case 7 -> 33;
               case 8 -> 53;
               case 9 -> 16;
               case 10 -> 15;
               case 11 -> 8;
               case 12 -> 42;
               case 13 -> 63;
               case 14 -> 21;
               case 15 -> 10;
               case 16 -> 55;
               case 17 -> 29;
               case 18 -> 17;
               case 19 -> 30;
               case 20 -> 14;
               case 21 -> 45;
               case 22 -> 13;
               case 23 -> 38;
               case 24 -> 12;
               case 25 -> 11;
               case 26 -> 56;
               case 27 -> 31;
               case 28 -> 62;
               case 29 -> 44;
               case 30 -> 20;
               case 31 -> 0;
               case 32 -> 48;
               case 33 -> 59;
               case 34 -> 18;
               case 35 -> 35;
               case 36 -> 26;
               case 37 -> 41;
               case 38 -> 40;
               case 39 -> 19;
               case 40 -> 23;
               case 41 -> 2;
               case 42 -> 43;
               case 43 -> 4;
               case 44 -> 57;
               case 45 -> 46;
               case 46 -> 54;
               case 47 -> 51;
               case 48 -> 32;
               case 49 -> 36;
               case 50 -> 34;
               case 51 -> 52;
               case 52 -> 61;
               case 53 -> 25;
               case 54 -> 27;
               case 55 -> 5;
               case 56 -> 49;
               case 57 -> 60;
               case 58 -> 24;
               case 59 -> 9;
               case 60 -> 22;
               case 61 -> 39;
               case 62 -> 28;
               default -> 37;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = q;
      q[0] = (String)Constants.cs<"c",26841>();
      var10000[1] = (String)Constants.cs<"c",26842>();
      var10000[2] = (String)Constants.cs<"c",26843>();
      var10000[3] = (String)Constants.cs<"c",26844>();
      var10000[4] = (String)Constants.cs<"c",26845>();
      var10000[5] = (String)Constants.cs<"c",26846>();
      var10000[6] = (String)Constants.cs<"c",26847>();
      var10000[7] = (String)Constants.cs<"c",26848>();
      var10000[8] = boolean.class;
      r[8] = (String)Constants.cs<"c",26849>();
      var10000[9] = (String)Constants.cs<"c",26850>();
      var10000[10] = (String)Constants.cs<"c",26851>();
      var10000[11] = (String)Constants.cs<"c",26852>();
      var10000[12] = (String)Constants.cs<"c",26853>();
      var10000[13] = void.class;
      r[13] = (String)Constants.cs<"c",26854>();
      var10000[14] = (String)Constants.cs<"c",26855>();
      var10000[15] = float.class;
      r[15] = (String)Constants.cs<"c",26856>();
      var10000[16] = (String)Constants.cs<"c",26857>();
      var10000[17] = (String)Constants.cs<"c",26858>();
      var10000[18] = (String)Constants.cs<"c",26859>();
      var10000[19] = (String)Constants.cs<"c",26860>();
      var10000[20] = int.class;
      r[20] = (String)Constants.cs<"c",26861>();
      var10000[21] = (String)Constants.cs<"c",26862>();
      var10000[22] = (String)Constants.cs<"c",26863>();
      var10000[23] = (String)Constants.cs<"c",26864>();
      var10000[24] = (String)Constants.cs<"c",26865>();
      var10000[25] = (String)Constants.cs<"c",26866>();
      var10000[26] = (String)Constants.cs<"c",26867>();
      var10000[27] = (String)Constants.cs<"c",26868>();
      var10000[28] = (String)Constants.cs<"c",26869>();
      var10000[29] = (String)Constants.cs<"c",26870>();
      var10000[30] = (String)Constants.cs<"c",26871>();
      var10000[31] = (String)Constants.cs<"c",26872>();
      var10000[32] = (String)Constants.cs<"c",26873>();
      var10000[33] = (String)Constants.cs<"c",26874>();
      var10000[34] = (String)Constants.cs<"c",26875>();
      var10000[35] = (String)Constants.cs<"c",26876>();
      var10000[36] = (String)Constants.cs<"c",26877>();
      var10000[37] = double.class;
      r[37] = (String)Constants.cs<"c",26878>();
      var10000[38] = (String)Constants.cs<"c",26879>();
      var10000[39] = (String)Constants.cs<"c",26880>();
      var10000[40] = (String)Constants.cs<"c",26881>();
      var10000[41] = (String)Constants.cs<"c",26882>();
      var10000[42] = (String)Constants.cs<"c",26883>();
      var10000[43] = (String)Constants.cs<"c",26884>();
      var10000[44] = (String)Constants.cs<"c",26885>();
      var10000[45] = (String)Constants.cs<"c",26886>();
      var10000[46] = (String)Constants.cs<"c",26887>();
      var10000[47] = (String)Constants.cs<"c",26888>();
      var10000[48] = (String)Constants.cs<"c",26889>();
      var10000[49] = (String)Constants.cs<"c",26890>();
      var10000[50] = (String)Constants.cs<"c",26891>();
      var10000[51] = (String)Constants.cs<"c",26892>();
      var10000[52] = (String)Constants.cs<"c",26893>();
      var10000[53] = (String)Constants.cs<"c",26894>();
      var10000[54] = (String)Constants.cs<"c",26895>();
      var10000[55] = (String)Constants.cs<"c",26896>();
      var10000[56] = (String)Constants.cs<"c",26897>();
      var10000[57] = (String)Constants.cs<"c",26898>();
      var10000[58] = (String)Constants.cs<"c",26899>();
      var10000[59] = (String)Constants.cs<"c",26900>();
      var10000[60] = (String)Constants.cs<"c",26901>();
      var10000[61] = (String)Constants.cs<"c",26902>();
      var10000[62] = (String)Constants.cs<"c",26903>();
      var10000[63] = (String)Constants.cs<"c",26904>();
      var10000[64] = (String)Constants.cs<"c",26905>();
      var10000[65] = (String)Constants.cs<"c",26906>();
      var10000[66] = (String)Constants.cs<"c",26907>();
      var10000[67] = (String)Constants.cs<"c",26908>();
      var10000[68] = (String)Constants.cs<"c",26909>();
      var10000[69] = (String)Constants.cs<"c",26910>();
      var10000[70] = (String)Constants.cs<"c",26911>();
      var10000[71] = (String)Constants.cs<"c",26912>();
      var10000[72] = (String)Constants.cs<"c",26913>();
      var10000[73] = (String)Constants.cs<"c",26914>();
      var10000[74] = (String)Constants.cs<"c",26915>();
      var10000[75] = (String)Constants.cs<"c",26916>();
      var10000[76] = (String)Constants.cs<"c",26917>();
      var10000[77] = (String)Constants.cs<"c",26918>();
      var10000[78] = (String)Constants.cs<"c",26919>();
      var10000[79] = (String)Constants.cs<"c",26920>();
      var10000[80] = (String)Constants.cs<"c",26921>();
      var10000[81] = (String)Constants.cs<"c",26922>();
      var10000[82] = (String)Constants.cs<"c",26923>();
      var10000[83] = (String)Constants.cs<"c",26924>();
      var10000[84] = (String)Constants.cs<"c",26925>();
      var10000[85] = (String)Constants.cs<"c",26926>();
      var10000[86] = (String)Constants.cs<"c",26927>();
      var10000[87] = (String)Constants.cs<"c",26928>();
      var10000[88] = (String)Constants.cs<"c",26929>();
      var10000[89] = (String)Constants.cs<"c",26930>();
      var10000[90] = (String)Constants.cs<"c",26931>();
      var10000[91] = (String)Constants.cs<"c",26932>();
      var10000[92] = (String)Constants.cs<"c",26933>();
      var10000[93] = (String)Constants.cs<"c",26934>();
      var10000[94] = (String)Constants.cs<"c",26935>();
      var10000[95] = (String)Constants.cs<"c",26936>();
      var10000[96] = (String)Constants.cs<"c",26937>();
      var10000[97] = (String)Constants.cs<"c",26938>();
      var10000[98] = (String)Constants.cs<"c",26939>();
      var10000[99] = (String)Constants.cs<"c",26940>();
      var10000[100] = (String)Constants.cs<"c",26941>();
      var10000[101] = (String)Constants.cs<"c",26942>();
      var10000[102] = (String)Constants.cs<"c",26943>();
      var10000[103] = (String)Constants.cs<"c",26944>();
      var10000[104] = (String)Constants.cs<"c",26945>();
      var10000[105] = (String)Constants.cs<"c",26946>();
      var10000[106] = (String)Constants.cs<"c",26947>();
      var10000[107] = (String)Constants.cs<"c",26948>();
      var10000[108] = (String)Constants.cs<"c",26949>();
      var10000[109] = (String)Constants.cs<"c",26950>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",26951>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26952>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",44296>(), 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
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
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",26953>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",44297>(), 0L);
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
                     q[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",26954>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26955>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26956>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",44298>(), 0L);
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
         if (var8 != 207 && var8 != 222 && var8 != 243 && var8 != 246) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 231) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26957>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26958>()))
            .append((String)Constants.cs<"c",26959>())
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",26960>() + (String)Constants.cs<"c",26961>() + var1 + (String)Constants.cs<"c",26962>() + var2.toString(), var5
         );
      }
   }
}
