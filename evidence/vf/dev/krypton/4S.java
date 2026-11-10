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

public class 4s {
   private 4e 9;
   private int 4;
   private int 8;
   private int 2;
   private int 7;
   private int 1;
   private int 6;
   private static final int 5;
   private static final int 0;
   private final 2l 3;
   private static final long a = dev.krypton.d.a(1812899415397345487L, -2420065141956746353L, MethodHandles.lookup().lookupClass()).a(229497602931971L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[70];
   private static final String[] f = new String[70];

   public _s/* $VF was: 4s*/(long var1) {
      var1 = a ^ var1;
      long var10001 = (var1 ^ (long)Constants.cl<"c",21299>()) & (long)Constants.cl<"c",21300>();
      int var3 = (int)(var10001 >>> 48);
      int var4 = (int)(var10001 << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      super();
      this.3 = new 2l((short)var3, (char)var4, var5);
   }

   public boolean _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;

      try {
         if (b<"î">(this, (long)Constants.cl<"c",21301>(), var2) != null) {
            return true;
         }
      } catch (2Q var4) {
         throw a(var4);
      }

      return false;
   }

   public void _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      b<"ä">(this, null, (long)Constants.cl<"c",21302>(), var2);
   }

   public void _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[1];
      4e var6 = (4e)var1[0];
      var2 = a ^ var2;
      long var8 = (var2 ^ (long)Constants.cl<"c",21303>()) & (long)Constants.cl<"c",21304>();
      long var10 = (var2 ^ (long)Constants.cl<"c",21305>()) & (long)Constants.cl<"c",21306>();
      long var12 = (var2 ^ (long)Constants.cl<"c",21307>()) & (long)Constants.cl<"c",21308>();
      long var14 = (var2 ^ (long)Constants.cl<"c",21309>()) & (long)Constants.cl<"c",21310>();
      b<"ä">(this, var6, (long)Constants.cl<"c",21311>(), var2);
      b<"ä">(
         this,
         b<"ø">(
            b<"ø">(a<"d">((int)Constants.ci<"c",2374>(), (long)Constants.cl<"c",21312>() ^ var2), (Integer)var1[4], (long)Constants.cl<"c",21313>(), var2),
            b<"ø">(
               a<"d">((int)Constants.ci<"c",2375>(), (long)Constants.cl<"c",21314>() ^ var2),
               b<"ø">(new Object[]{var12}, (long)Constants.cl<"c",21315>(), var2)
                  - a<"d">((int)Constants.ci<"c",2376>(), (long)Constants.cl<"c",21316>() ^ var2),
               (long)Constants.cl<"c",21317>(),
               var2
            ),
            (long)Constants.cl<"c",21318>(),
            var2
         ),
         (long)Constants.cl<"c",21319>(),
         var2
      );
      b<"ä">(
         this,
         b<"ø">(
            1,
            b<"ø">(
               b<"f">(b<"f">(var6, new Object[]{var14}, (long)Constants.cl<"c",21320>(), var2), (long)Constants.cl<"c",21321>(), var2),
               (
                     b<"ø">(new Object[]{var8}, (long)Constants.cl<"c",21322>(), var2)
                        - a<"d">((int)Constants.ci<"c",2377>(), (long)Constants.cl<"c",21323>() ^ var2)
                  )
                  / a<"d">((int)Constants.ci<"c",2378>(), (long)Constants.cl<"c",21324>() ^ var2),
               (long)Constants.cl<"c",21325>(),
               var2
            ),
            (long)Constants.cl<"c",21326>(),
            var2
         ),
         (long)Constants.cl<"c",21327>(),
         var2
      );
      b<"ä">(
         this,
         b<"ø">(
            a<"d">((int)Constants.ci<"c",2379>(), (long)Constants.cl<"c",21328>() ^ var2),
            b<"ø">(
               (Integer)var1[2],
               b<"ø">(new Object[]{var12}, (long)Constants.cl<"c",21329>(), var2)
                  - b<"î">(this, (long)Constants.cl<"c",21330>(), var2)
                  - a<"d">((int)Constants.ci<"c",2380>(), (long)Constants.cl<"c",21331>() ^ var2),
               (long)Constants.cl<"c",21332>(),
               var2
            ),
            (long)Constants.cl<"c",21333>(),
            var2
         ),
         (long)Constants.cl<"c",21334>(),
         var2
      );
      b<"ä">(
         this,
         b<"ø">(
            a<"d">((int)Constants.ci<"c",2381>(), (long)Constants.cl<"c",21335>() ^ var2),
            b<"ø">(
               (Integer)var1[3],
               b<"ø">(new Object[]{var8}, (long)Constants.cl<"c",21336>(), var2)
                  - b<"î">(this, (long)Constants.cl<"c",21337>(), var2) * a<"d">((int)Constants.ci<"c",2382>(), (long)Constants.cl<"c",21338>() ^ var2)
                  - a<"d">((int)Constants.ci<"c",2383>(), (long)Constants.cl<"c",21339>() ^ var2)
                  - a<"d">((int)Constants.ci<"c",2384>(), (long)Constants.cl<"c",21340>() ^ var2),
               (long)Constants.cl<"c",21341>(),
               var2
            ),
            (long)Constants.cl<"c",21342>(),
            var2
         ),
         (long)Constants.cl<"c",21343>(),
         var2
      );
      b<"ä">(this, b<"f">(var6, new Object[]{var10}, (long)Constants.cl<"c",21344>(), var2), (long)Constants.cl<"c",21345>(), var2);
      b<"ä">(
         this,
         b<"ø">(
            0,
            b<"î">(this, (long)Constants.cl<"c",21346>(), var2) - b<"î">(this, (long)Constants.cl<"c",21347>(), var2) + 1,
            (long)Constants.cl<"c",21348>(),
            var2
         ),
         (long)Constants.cl<"c",21349>(),
         var2
      );
   }

   public void _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 6
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast dev/krypton/3h
      // 012: astore 5
      // 014: dup
      // 015: bipush 3
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: dup
      // 01f: bipush 2
      // 020: aaload
      // 021: checkcast java/lang/Integer
      // 024: invokevirtual java/lang/Integer.intValue ()I
      // 027: istore 4
      // 029: pop
      // 02a: getstatic dev/krypton/4s.a J
      // 02d: lload 2
      // 02e: lxor
      // 02f: lstore 2
      // 030: lload 2
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21350 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21351 ]
      // 039: land
      // 03a: lstore 7
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21352 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21353 ]
      // 044: land
      // 045: lstore 9
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21354 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21355 ]
      // 04f: land
      // 050: lstore 11
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21356 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21357 ]
      // 05a: land
      // 05b: lstore 13
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21358 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21359 ]
      // 065: land
      // 066: lstore 15
      // 068: dup2
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21360 ]
      // 06c: lxor
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21361 ]
      // 070: land
      // 071: lstore 17
      // 073: dup2
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21362 ]
      // 077: lxor
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21363 ]
      // 07b: land
      // 07c: lstore 19
      // 07e: dup2
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21364 ]
      // 082: lxor
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21365 ]
      // 086: land
      // 087: lstore 21
      // 089: dup2
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21366 ]
      // 08d: lxor
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21367 ]
      // 091: land
      // 092: lstore 23
      // 094: dup2
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21368 ]
      // 098: lxor
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21369 ]
      // 09c: land
      // 09d: dup2
      // 09e: bipush 8
      // 0a0: lushr
      // 0a1: lstore 25
      // 0a3: dup2
      // 0a4: bipush 56
      // 0a6: lshl
      // 0a7: bipush 56
      // 0a9: lushr
      // 0aa: l2i
      // 0ab: istore 27
      // 0ad: pop2
      // 0ae: dup2
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21370 ]
      // 0b2: lxor
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21371 ]
      // 0b6: land
      // 0b7: lstore 28
      // 0b9: dup2
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21372 ]
      // 0bd: lxor
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21373 ]
      // 0c1: land
      // 0c2: lstore 30
      // 0c4: dup2
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21374 ]
      // 0c8: lxor
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21375 ]
      // 0cc: land
      // 0cd: lstore 32
      // 0cf: dup2
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21376 ]
      // 0d3: lxor
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21377 ]
      // 0d7: land
      // 0d8: lstore 34
      // 0da: pop2
      // 0db: invokestatic dev/krypton/1Z.0 ()I
      // 0de: istore 36
      // 0e0: aload 0
      // 0e1: lload 17
      // 0e3: bipush 1
      // 0e4: anewarray 4
      // 0e7: dup_x2
      // 0e8: dup_x2
      // 0e9: pop
      // 0ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ed: bipush 0
      // 0ee: swap
      // 0ef: aastore
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21378 ]
      // 0f3: lload 2
      // 0f4: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: iload 36
      // 0fb: ifne 121
      // 0fe: ifne 109
      // 101: goto 108
      // 104: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 107: athrow
      // 108: return
      // 109: lload 32
      // 10b: bipush 1
      // 10c: anewarray 4
      // 10f: dup_x2
      // 110: dup_x2
      // 111: pop
      // 112: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 115: bipush 0
      // 116: swap
      // 117: aastore
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21379 ]
      // 11b: lload 2
      // 11c: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ifeq 14e
      // 124: lload 25
      // 126: iload 27
      // 128: i2b
      // 129: bipush 2
      // 12a: anewarray 4
      // 12d: dup_x1
      // 12e: swap
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: bipush 1
      // 133: swap
      // 134: aastore
      // 135: dup_x2
      // 136: dup_x2
      // 137: pop
      // 138: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 13b: bipush 0
      // 13c: swap
      // 13d: aastore
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21380 ]
      // 141: lload 2
      // 142: invokedynamic ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: goto 18c
      // 14a: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14d: athrow
      // 14e: aload 0
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21381 ]
      // 152: lload 2
      // 153: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: lload 28
      // 15a: dup2_x1
      // 15b: pop2
      // 15c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2385 ]
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21382 ]
      // 162: lload 2
      // 163: lxor
      // 164: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: bipush 3
      // 16a: anewarray 4
      // 16d: dup_x1
      // 16e: swap
      // 16f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 172: bipush 2
      // 173: swap
      // 174: aastore
      // 175: dup_x1
      // 176: swap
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
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21383 ]
      // 186: lload 2
      // 187: invokedynamic ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: astore 37
      // 18e: aload 5
      // 190: aload 0
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21384 ]
      // 194: lload 2
      // 195: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: i2d
      // 19b: aload 0
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21385 ]
      // 19f: lload 2
      // 1a0: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: i2d
      // 1a6: aload 0
      // 1a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21386 ]
      // 1aa: lload 2
      // 1ab: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: aload 0
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21387 ]
      // 1b4: lload 2
      // 1b5: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: iadd
      // 1bb: i2d
      // 1bc: aload 0
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21388 ]
      // 1c0: lload 2
      // 1c1: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: aload 0
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21389 ]
      // 1ca: lload 2
      // 1cb: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2386 ]
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21390 ]
      // 1d6: lload 2
      // 1d7: lxor
      // 1d8: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: imul
      // 1de: iadd
      // 1df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2387 ]
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21391 ]
      // 1e5: lload 2
      // 1e6: lxor
      // 1e7: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: iadd
      // 1ed: i2d
      // 1ee: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1901 ]
      // 1f1: lload 21
      // 1f3: aload 37
      // 1f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1902 ]
      // 1f8: bipush 8
      // 1fa: anewarray 4
      // 1fd: dup_x2
      // 1fe: dup_x2
      // 1ff: pop
      // 200: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 203: bipush 7
      // 205: swap
      // 206: aastore
      // 207: dup_x1
      // 208: swap
      // 209: bipush 6
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x2
      // 20e: dup_x2
      // 20f: pop
      // 210: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 213: bipush 5
      // 214: swap
      // 215: aastore
      // 216: dup_x2
      // 217: dup_x2
      // 218: pop
      // 219: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21c: bipush 4
      // 21d: swap
      // 21e: aastore
      // 21f: dup_x2
      // 220: dup_x2
      // 221: pop
      // 222: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 225: bipush 3
      // 226: swap
      // 227: aastore
      // 228: dup_x2
      // 229: dup_x2
      // 22a: pop
      // 22b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 22e: bipush 2
      // 22f: swap
      // 230: aastore
      // 231: dup_x2
      // 232: dup_x2
      // 233: pop
      // 234: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 237: bipush 1
      // 238: swap
      // 239: aastore
      // 23a: dup_x2
      // 23b: dup_x2
      // 23c: pop
      // 23d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 240: bipush 0
      // 241: swap
      // 242: aastore
      // 243: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21392 ]
      // 246: lload 2
      // 247: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: aload 0
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21393 ]
      // 250: lload 2
      // 251: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: istore 38
      // 258: iload 38
      // 25a: aload 0
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21394 ]
      // 25e: lload 2
      // 25f: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: aload 0
      // 265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21395 ]
      // 268: lload 2
      // 269: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: iadd
      // 26f: aload 0
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21396 ]
      // 273: lload 2
      // 274: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: lload 13
      // 27b: bipush 1
      // 27c: anewarray 4
      // 27f: dup_x2
      // 280: dup_x2
      // 281: pop
      // 282: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 285: bipush 0
      // 286: swap
      // 287: aastore
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21397 ]
      // 28b: lload 2
      // 28c: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21398 ]
      // 294: lload 2
      // 295: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21399 ]
      // 29d: lload 2
      // 29e: invokedynamic ø (IIJJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: if_icmpge 646
      // 2a6: aload 0
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21400 ]
      // 2aa: lload 2
      // 2ab: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2388 ]
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21401 ]
      // 2b6: lload 2
      // 2b7: lxor
      // 2b8: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: iadd
      // 2be: iload 38
      // 2c0: aload 0
      // 2c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21402 ]
      // 2c4: lload 2
      // 2c5: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: isub
      // 2cb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2389 ]
      // 2ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21403 ]
      // 2d1: lload 2
      // 2d2: lxor
      // 2d3: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: imul
      // 2d9: iadd
      // 2da: istore 39
      // 2dc: iload 6
      // 2de: aload 0
      // 2df: lload 2
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21404 ]
      // 2e3: lcmp
      // 2e4: ifge 31d
      // 2e7: iload 36
      // 2e9: ifne 31d
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21405 ]
      // 2ef: lload 2
      // 2f0: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: if_icmplt 391
      // 2f8: goto 2ff
      // 2fb: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2fe: athrow
      // 2ff: iload 6
      // 301: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21406 ]
      // 304: lload 2
      // 305: lcmp
      // 306: iflt 33d
      // 309: iload 36
      // 30b: ifne 33d
      // 30e: goto 315
      // 311: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 314: athrow
      // 315: aload 0
      // 316: goto 31d
      // 319: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31c: athrow
      // 31d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21407 ]
      // 320: lload 2
      // 321: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: aload 0
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21408 ]
      // 32a: lload 2
      // 32b: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: iadd
      // 331: if_icmpge 391
      // 334: iload 4
      // 336: goto 33d
      // 339: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33c: athrow
      // 33d: iload 36
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21409 ]
      // 342: lload 2
      // 343: lcmp
      // 344: ifle 361
      // 347: ifne 35f
      // 34a: iload 39
      // 34c: if_icmplt 391
      // 34f: goto 356
      // 352: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 355: athrow
      // 356: iload 4
      // 358: goto 35f
      // 35b: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35e: athrow
      // 35f: iload 36
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21410 ]
      // 364: lload 2
      // 365: lcmp
      // 366: iflt 37c
      // 369: ifne 38e
      // 36c: iload 39
      // 36e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2390 ]
      // 371: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21411 ]
      // 374: lload 2
      // 375: lxor
      // 376: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: iadd
      // 37c: if_icmpge 391
      // 37f: goto 386
      // 382: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 385: athrow
      // 386: bipush 1
      // 387: goto 38e
      // 38a: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38d: athrow
      // 38e: goto 392
      // 391: bipush 0
      // 392: istore 40
      // 394: iload 40
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21412 ]
      // 399: lload 2
      // 39a: lcmp
      // 39b: ifle 3af
      // 39e: iload 36
      // 3a0: ifne 3af
      // 3a3: ifne 3d0
      // 3a6: goto 3ad
      // 3a9: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ac: athrow
      // 3ad: iload 38
      // 3af: aload 0
      // 3b0: lload 2
      // 3b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21413 ]
      // 3b4: lcmp
      // 3b5: ifgt 493
      // 3b8: iload 36
      // 3ba: ifne 493
      // 3bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21414 ]
      // 3c0: lload 2
      // 3c1: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: if_icmpne 490
      // 3c9: goto 3d0
      // 3cc: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3cf: athrow
      // 3d0: aload 5
      // 3d2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2391 ]
      // 3d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21415 ]
      // 3d8: lload 2
      // 3d9: lxor
      // 3da: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: lload 34
      // 3e1: bipush 2
      // 3e2: anewarray 4
      // 3e5: dup_x2
      // 3e6: dup_x2
      // 3e7: pop
      // 3e8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3eb: bipush 1
      // 3ec: swap
      // 3ed: aastore
      // 3ee: dup_x1
      // 3ef: swap
      // 3f0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f3: bipush 0
      // 3f4: swap
      // 3f5: aastore
      // 3f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21416 ]
      // 3f9: lload 2
      // 3fa: invokedynamic ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: aload 0
      // 400: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21417 ]
      // 403: lload 2
      // 404: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: bipush 4
      // 40a: iadd
      // 40b: i2d
      // 40c: iload 39
      // 40e: i2d
      // 40f: lload 19
      // 411: dup2_x2
      // 412: pop2
      // 413: aload 0
      // 414: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21418 ]
      // 417: lload 2
      // 418: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: aload 0
      // 41e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21419 ]
      // 421: lload 2
      // 422: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: iadd
      // 428: bipush 4
      // 429: isub
      // 42a: i2d
      // 42b: iload 39
      // 42d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2392 ]
      // 430: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21420 ]
      // 433: lload 2
      // 434: lxor
      // 435: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: iadd
      // 43b: i2d
      // 43c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1903 ]
      // 43f: bipush 7
      // 441: anewarray 4
      // 444: dup_x2
      // 445: dup_x2
      // 446: pop
      // 447: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 44a: bipush 6
      // 44c: swap
      // 44d: aastore
      // 44e: dup_x2
      // 44f: dup_x2
      // 450: pop
      // 451: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 454: bipush 5
      // 455: swap
      // 456: aastore
      // 457: dup_x2
      // 458: dup_x2
      // 459: pop
      // 45a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 45d: bipush 4
      // 45e: swap
      // 45f: aastore
      // 460: dup_x2
      // 461: dup_x2
      // 462: pop
      // 463: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 466: bipush 3
      // 467: swap
      // 468: aastore
      // 469: dup_x2
      // 46a: dup_x2
      // 46b: pop
      // 46c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46f: bipush 2
      // 470: swap
      // 471: aastore
      // 472: dup_x2
      // 473: dup_x2
      // 474: pop
      // 475: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 478: bipush 1
      // 479: swap
      // 47a: aastore
      // 47b: dup_x1
      // 47c: swap
      // 47d: bipush 0
      // 47e: swap
      // 47f: aastore
      // 480: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21421 ]
      // 483: lload 2
      // 484: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 489: goto 490
      // 48c: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48f: athrow
      // 490: iload 38
      // 492: aload 0
      // 493: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21422 ]
      // 496: lload 2
      // 497: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: lload 30
      // 49e: bipush 1
      // 49f: anewarray 4
      // 4a2: dup_x2
      // 4a3: dup_x2
      // 4a4: pop
      // 4a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a8: bipush 0
      // 4a9: swap
      // 4aa: aastore
      // 4ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21423 ]
      // 4ae: lload 2
      // 4af: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b4: if_icmpne 533
      // 4b7: aload 5
      // 4b9: lload 23
      // 4bb: bipush 1
      // 4bc: anewarray 4
      // 4bf: dup_x2
      // 4c0: dup_x2
      // 4c1: pop
      // 4c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c5: bipush 0
      // 4c6: swap
      // 4c7: aastore
      // 4c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21424 ]
      // 4cb: lload 2
      // 4cc: invokedynamic ø (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: aload 0
      // 4d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21425 ]
      // 4d5: lload 2
      // 4d6: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2393 ]
      // 4de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21426 ]
      // 4e1: lload 2
      // 4e2: lxor
      // 4e3: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: iadd
      // 4e9: i2d
      // 4ea: iload 39
      // 4ec: i2d
      // 4ed: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1904 ]
      // 4f0: dadd
      // 4f1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1905 ]
      // 4f4: lload 11
      // 4f6: bipush 5
      // 4f7: anewarray 4
      // 4fa: dup_x2
      // 4fb: dup_x2
      // 4fc: pop
      // 4fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 500: bipush 4
      // 501: swap
      // 502: aastore
      // 503: dup_x2
      // 504: dup_x2
      // 505: pop
      // 506: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 509: bipush 3
      // 50a: swap
      // 50b: aastore
      // 50c: dup_x2
      // 50d: dup_x2
      // 50e: pop
      // 50f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 512: bipush 2
      // 513: swap
      // 514: aastore
      // 515: dup_x2
      // 516: dup_x2
      // 517: pop
      // 518: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 51b: bipush 1
      // 51c: swap
      // 51d: aastore
      // 51e: dup_x1
      // 51f: swap
      // 520: bipush 0
      // 521: swap
      // 522: aastore
      // 523: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21427 ]
      // 526: lload 2
      // 527: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52c: goto 533
      // 52f: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 532: athrow
      // 533: aload 5
      // 535: aload 0
      // 536: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21428 ]
      // 539: lload 2
      // 53a: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53f: lload 13
      // 541: bipush 1
      // 542: anewarray 4
      // 545: dup_x2
      // 546: dup_x2
      // 547: pop
      // 548: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54b: bipush 0
      // 54c: swap
      // 54d: aastore
      // 54e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21429 ]
      // 551: lload 2
      // 552: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 557: iload 38
      // 559: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21430 ]
      // 55c: lload 2
      // 55d: invokedynamic f (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 562: checkcast java/lang/Enum
      // 565: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21431 ]
      // 568: lload 2
      // 569: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56e: lload 15
      // 570: dup2_x1
      // 571: pop2
      // 572: aload 0
      // 573: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21432 ]
      // 576: lload 2
      // 577: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2394 ]
      // 57f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21433 ]
      // 582: lload 2
      // 583: lxor
      // 584: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: isub
      // 58a: i2d
      // 58b: bipush 3
      // 58c: anewarray 4
      // 58f: dup_x2
      // 590: dup_x2
      // 591: pop
      // 592: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 595: bipush 2
      // 596: swap
      // 597: aastore
      // 598: dup_x1
      // 599: swap
      // 59a: bipush 1
      // 59b: swap
      // 59c: aastore
      // 59d: dup_x2
      // 59e: dup_x2
      // 59f: pop
      // 5a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a3: bipush 0
      // 5a4: swap
      // 5a5: aastore
      // 5a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21434 ]
      // 5a9: lload 2
      // 5aa: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5af: astore 41
      // 5b1: iload 36
      // 5b3: aload 5
      // 5b5: aload 41
      // 5b7: aload 0
      // 5b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21435 ]
      // 5bb: lload 2
      // 5bc: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2395 ]
      // 5c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21436 ]
      // 5c7: lload 2
      // 5c8: lxor
      // 5c9: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ce: iadd
      // 5cf: i2d
      // 5d0: aload 5
      // 5d2: iload 39
      // 5d4: i2d
      // 5d5: lload 7
      // 5d7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1906 ]
      // 5da: bipush 3
      // 5db: anewarray 4
      // 5de: dup_x2
      // 5df: dup_x2
      // 5e0: pop
      // 5e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5e4: bipush 2
      // 5e5: swap
      // 5e6: aastore
      // 5e7: dup_x2
      // 5e8: dup_x2
      // 5e9: pop
      // 5ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ed: bipush 1
      // 5ee: swap
      // 5ef: aastore
      // 5f0: dup_x2
      // 5f1: dup_x2
      // 5f2: pop
      // 5f3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5f6: bipush 0
      // 5f7: swap
      // 5f8: aastore
      // 5f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21437 ]
      // 5fc: lload 2
      // 5fd: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 602: lload 9
      // 604: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21438 ]
      // 607: lload 2
      // 608: invokedynamic R (JJ)Ldev/krypton/2l; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60d: bipush 5
      // 60e: anewarray 4
      // 611: dup_x1
      // 612: swap
      // 613: bipush 4
      // 614: swap
      // 615: aastore
      // 616: dup_x2
      // 617: dup_x2
      // 618: pop
      // 619: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 61c: bipush 3
      // 61d: swap
      // 61e: aastore
      // 61f: dup_x2
      // 620: dup_x2
      // 621: pop
      // 622: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 625: bipush 2
      // 626: swap
      // 627: aastore
      // 628: dup_x2
      // 629: dup_x2
      // 62a: pop
      // 62b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 62e: bipush 1
      // 62f: swap
      // 630: aastore
      // 631: dup_x1
      // 632: swap
      // 633: bipush 0
      // 634: swap
      // 635: aastore
      // 636: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21439 ]
      // 639: lload 2
      // 63a: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: pop2
      // 640: iinc 38 1
      // 643: ifeq 258
      // 646: return
   }

   public boolean _/* $VF was: 8*/(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 3
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 6
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 5
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 4
      // 02c: pop
      // 02d: getstatic dev/krypton/4s.a J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: lload 2
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21440 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21441 ]
      // 03c: land
      // 03d: lstore 7
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21442 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21443 ]
      // 047: land
      // 048: lstore 9
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21444 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21445 ]
      // 052: land
      // 053: lstore 11
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21446 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21447 ]
      // 05d: land
      // 05e: lstore 13
      // 060: pop2
      // 061: invokestatic dev/krypton/1Z.5 ()I
      // 064: istore 15
      // 066: aload 0
      // 067: lload 9
      // 069: bipush 1
      // 06a: anewarray 4
      // 06d: dup_x2
      // 06e: dup_x2
      // 06f: pop
      // 070: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 073: bipush 0
      // 074: swap
      // 075: aastore
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21448 ]
      // 079: lload 2
      // 07a: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: iload 15
      // 081: ifeq 096
      // 084: ifne 094
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08d: athrow
      // 08e: bipush 0
      // 08f: ireturn
      // 090: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 093: athrow
      // 094: iload 6
      // 096: iload 15
      // 098: ifeq 234
      // 09b: ifne 21a
      // 09e: goto 0a5
      // 0a1: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a4: athrow
      // 0a5: iload 5
      // 0a7: iload 15
      // 0a9: ifeq 234
      // 0ac: goto 0b3
      // 0af: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21449 ]
      // 0b7: lload 2
      // 0b8: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: if_icmplt 21a
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c6: athrow
      // 0c7: iload 5
      // 0c9: iload 15
      // 0cb: ifeq 234
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21450 ]
      // 0d9: lload 2
      // 0da: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 0
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21451 ]
      // 0e3: lload 2
      // 0e4: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: iadd
      // 0ea: if_icmpge 21a
      // 0ed: goto 0f4
      // 0f0: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f3: athrow
      // 0f4: iload 4
      // 0f6: iload 15
      // 0f8: ifeq 234
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 101: athrow
      // 102: aload 0
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21452 ]
      // 106: lload 2
      // 107: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2396 ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21453 ]
      // 112: lload 2
      // 113: lxor
      // 114: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: iadd
      // 11a: if_icmplt 21a
      // 11d: goto 124
      // 120: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 123: athrow
      // 124: iload 4
      // 126: iload 15
      // 128: ifeq 234
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 131: athrow
      // 132: aload 0
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21454 ]
      // 136: lload 2
      // 137: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2397 ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21455 ]
      // 142: lload 2
      // 143: lxor
      // 144: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: iadd
      // 14a: aload 0
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21456 ]
      // 14e: lload 2
      // 14f: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2398 ]
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21457 ]
      // 15a: lload 2
      // 15b: lxor
      // 15c: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: imul
      // 162: iadd
      // 163: if_icmpge 21a
      // 166: goto 16d
      // 169: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16c: athrow
      // 16d: aload 0
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21458 ]
      // 171: lload 2
      // 172: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: iload 4
      // 179: aload 0
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21459 ]
      // 17d: lload 2
      // 17e: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: isub
      // 184: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2399 ]
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21460 ]
      // 18a: lload 2
      // 18b: lxor
      // 18c: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: isub
      // 192: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2400 ]
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21461 ]
      // 198: lload 2
      // 199: lxor
      // 19a: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: idiv
      // 1a0: iadd
      // 1a1: istore 16
      // 1a3: iload 15
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21462 ]
      // 1a8: lload 2
      // 1a9: lcmp
      // 1aa: iflt 1b2
      // 1ad: ifeq 233
      // 1b0: iload 16
      // 1b2: aload 0
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21463 ]
      // 1b6: lload 2
      // 1b7: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: lload 11
      // 1be: bipush 1
      // 1bf: anewarray 4
      // 1c2: dup_x2
      // 1c3: dup_x2
      // 1c4: pop
      // 1c5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c8: bipush 0
      // 1c9: swap
      // 1ca: aastore
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21464 ]
      // 1ce: lload 2
      // 1cf: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21465 ]
      // 1d7: lload 2
      // 1d8: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: if_icmpge 21a
      // 1e0: goto 1e7
      // 1e3: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e6: athrow
      // 1e7: aload 0
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21466 ]
      // 1eb: lload 2
      // 1ec: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: lload 7
      // 1f3: iload 16
      // 1f5: bipush 2
      // 1f6: anewarray 4
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fe: bipush 1
      // 1ff: swap
      // 200: aastore
      // 201: dup_x2
      // 202: dup_x2
      // 203: pop
      // 204: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 207: bipush 0
      // 208: swap
      // 209: aastore
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21467 ]
      // 20d: lload 2
      // 20e: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: goto 21a
      // 216: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 219: athrow
      // 21a: aload 0
      // 21b: lload 13
      // 21d: bipush 1
      // 21e: anewarray 4
      // 221: dup_x2
      // 222: dup_x2
      // 223: pop
      // 224: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 227: bipush 0
      // 228: swap
      // 229: aastore
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21468 ]
      // 22d: lload 2
      // 22e: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: bipush 1
      // 234: ireturn
   }

   public boolean _/* $VF was: 4*/(Object[] param1) {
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
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Double
      // 11: invokevirtual java/lang/Double.doubleValue ()D
      // 14: dstore 4
      // 16: pop
      // 17: getstatic dev/krypton/4s.a J
      // 1a: lload 2
      // 1b: lxor
      // 1c: lstore 2
      // 1d: lload 2
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21469 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21470 ]
      // 26: land
      // 27: lstore 6
      // 29: dup2
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21471 ]
      // 2d: lxor
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21472 ]
      // 31: land
      // 32: lstore 8
      // 34: pop2
      // 35: invokestatic dev/krypton/1Z.0 ()I
      // 38: istore 10
      // 3a: aload 0
      // 3b: iload 10
      // 3d: ifne 69
      // 40: lload 6
      // 42: bipush 1
      // 43: anewarray 4
      // 46: dup_x2
      // 47: dup_x2
      // 48: pop
      // 49: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4c: bipush 0
      // 4d: swap
      // 4e: aastore
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21473 ]
      // 52: lload 2
      // 53: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ifne 68
      // 5b: goto 62
      // 5e: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 61: athrow
      // 62: bipush 0
      // 63: ireturn
      // 64: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 67: athrow
      // 68: aload 0
      // 69: bipush 0
      // 6a: aload 0
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21474 ]
      // 6e: lload 2
      // 6f: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: lload 8
      // 76: bipush 1
      // 77: anewarray 4
      // 7a: dup_x2
      // 7b: dup_x2
      // 7c: pop
      // 7d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 80: bipush 0
      // 81: swap
      // 82: aastore
      // 83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21475 ]
      // 86: lload 2
      // 87: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21476 ]
      // 8f: lload 2
      // 90: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: aload 0
      // 96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21477 ]
      // 99: lload 2
      // 9a: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: isub
      // a0: aload 0
      // a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21478 ]
      // a4: lload 2
      // a5: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: dload 4
      // ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21479 ]
      // af: lload 2
      // b0: invokedynamic ø (DJJ)D bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: d2i
      // b6: isub
      // b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21480 ]
      // ba: lload 2
      // bb: invokedynamic ø (IIJJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21481 ]
      // c3: lload 2
      // c4: invokedynamic ø (IIJJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21482 ]
      // cc: lload 2
      // cd: invokedynamic ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: bipush 1
      // d3: ireturn
   }

   public boolean _/* $VF was: 0*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/4s.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21483 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21484 ]
      // 01b: land
      // 01c: lstore 5
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21485 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21486 ]
      // 026: land
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21487 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21488 ]
      // 031: land
      // 032: lstore 9
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21489 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21490 ]
      // 03c: land
      // 03d: lstore 11
      // 03f: pop2
      // 040: invokestatic dev/krypton/1Z.0 ()I
      // 043: istore 13
      // 045: aload 0
      // 046: lload 7
      // 048: bipush 1
      // 049: anewarray 4
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21491 ]
      // 058: lload 2
      // 059: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: iload 13
      // 060: ifne 082
      // 063: ifne 073
      // 066: goto 06d
      // 069: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06c: athrow
      // 06d: bipush 0
      // 06e: ireturn
      // 06f: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 072: athrow
      // 073: aload 1
      // 074: bipush 1
      // 075: aaload
      // 076: checkcast net/minecraft/class_11908
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21492 ]
      // 07c: lload 2
      // 07d: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: istore 14
      // 084: iload 14
      // 086: lload 2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21493 ]
      // 08a: lcmp
      // 08b: ifgt 0d8
      // 08e: iload 13
      // 090: ifne 0d8
      // 093: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2401 ]
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21494 ]
      // 099: lload 2
      // 09a: lxor
      // 09b: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: if_icmpne 0cf
      // 0a3: goto 0aa
      // 0a6: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: lload 11
      // 0ad: bipush 1
      // 0ae: anewarray 4
      // 0b1: dup_x2
      // 0b2: dup_x2
      // 0b3: pop
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: bipush 0
      // 0b8: swap
      // 0b9: aastore
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21495 ]
      // 0bd: lload 2
      // 0be: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: iload 13
      // 0c5: ifeq 2cf
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: iload 14
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d7: athrow
      // 0d8: iload 13
      // 0da: lload 2
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21496 ]
      // 0de: lcmp
      // 0df: ifge 162
      // 0e2: ifne 160
      // 0e5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2402 ]
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21497 ]
      // 0eb: lload 2
      // 0ec: lxor
      // 0ed: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: if_icmpne 157
      // 0f5: goto 0fc
      // 0f8: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fb: athrow
      // 0fc: aload 0
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21498 ]
      // 100: lload 2
      // 101: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 0
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21499 ]
      // 10a: lload 2
      // 10b: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: lload 5
      // 112: dup2_x1
      // 113: pop2
      // 114: bipush 2
      // 115: anewarray 4
      // 118: dup_x1
      // 119: swap
      // 11a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11d: bipush 1
      // 11e: swap
      // 11f: aastore
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 0
      // 127: swap
      // 128: aastore
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21500 ]
      // 12c: lload 2
      // 12d: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: iload 13
      // 134: aload 0
      // 135: lload 11
      // 137: bipush 1
      // 138: anewarray 4
      // 13b: dup_x2
      // 13c: dup_x2
      // 13d: pop
      // 13e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 141: bipush 0
      // 142: swap
      // 143: aastore
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21501 ]
      // 147: lload 2
      // 148: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ifeq 2cf
      // 150: goto 157
      // 153: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 156: athrow
      // 157: iload 14
      // 159: goto 160
      // 15c: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15f: athrow
      // 160: iload 13
      // 162: lload 2
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21502 ]
      // 166: lcmp
      // 167: ifge 18f
      // 16a: ifne 18d
      // 16d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2403 ]
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21503 ]
      // 173: lload 2
      // 174: lxor
      // 175: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: if_icmpeq 1b1
      // 17d: goto 184
      // 180: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 183: athrow
      // 184: iload 14
      // 186: goto 18d
      // 189: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18c: athrow
      // 18d: iload 13
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21504 ]
      // 192: lload 2
      // 193: lcmp
      // 194: ifle 1a7
      // 197: ifne 2d0
      // 19a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2404 ]
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21505 ]
      // 1a0: lload 2
      // 1a1: lxor
      // 1a2: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: if_icmpne 2cf
      // 1aa: goto 1b1
      // 1ad: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b0: athrow
      // 1b1: aload 0
      // 1b2: aload 0
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21506 ]
      // 1b6: lload 2
      // 1b7: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: iload 14
      // 1be: iload 13
      // 1c0: ifne 1e9
      // 1c3: goto 1ca
      // 1c6: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c9: athrow
      // 1ca: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2405 ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21507 ]
      // 1d0: lload 2
      // 1d1: lxor
      // 1d2: invokedynamic d (IJ)I bsm=dev/krypton/4s.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: if_icmpne 1ec
      // 1da: goto 1e1
      // 1dd: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e0: athrow
      // 1e1: bipush -1
      // 1e2: goto 1e9
      // 1e5: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e8: athrow
      // 1e9: goto 1ed
      // 1ec: bipush 1
      // 1ed: iadd
      // 1ee: aload 0
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21508 ]
      // 1f2: lload 2
      // 1f3: invokedynamic î (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: lload 9
      // 1fa: bipush 1
      // 1fb: anewarray 4
      // 1fe: dup_x2
      // 1ff: dup_x2
      // 200: pop
      // 201: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 204: bipush 0
      // 205: swap
      // 206: aastore
      // 207: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21509 ]
      // 20a: lload 2
      // 20b: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21510 ]
      // 213: lload 2
      // 214: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21511 ]
      // 21c: lload 2
      // 21d: invokedynamic ø (IIJJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21512 ]
      // 225: lload 2
      // 226: invokedynamic ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: aload 0
      // 22c: lload 2
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21513 ]
      // 230: lcmp
      // 231: ifge 272
      // 234: iload 13
      // 236: ifne 272
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21514 ]
      // 23c: lload 2
      // 23d: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: aload 0
      // 243: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21515 ]
      // 246: lload 2
      // 247: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: if_icmpge 271
      // 24f: goto 256
      // 252: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 255: athrow
      // 256: aload 0
      // 257: aload 0
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21516 ]
      // 25b: lload 2
      // 25c: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21517 ]
      // 264: lload 2
      // 265: invokedynamic ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: goto 271
      // 26d: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 270: athrow
      // 271: aload 0
      // 272: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21518 ]
      // 275: lload 2
      // 276: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: iload 13
      // 27d: lload 2
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21519 ]
      // 281: lcmp
      // 282: ifgt 29d
      // 285: ifne 2d0
      // 288: aload 0
      // 289: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21520 ]
      // 28c: lload 2
      // 28d: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: aload 0
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21521 ]
      // 296: lload 2
      // 297: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: iadd
      // 29d: if_icmplt 2cf
      // 2a0: goto 2a7
      // 2a3: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a6: athrow
      // 2a7: aload 0
      // 2a8: aload 0
      // 2a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21522 ]
      // 2ac: lload 2
      // 2ad: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: aload 0
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21523 ]
      // 2b6: lload 2
      // 2b7: invokedynamic î (Ljava/lang/Object;JJ)I bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: isub
      // 2bd: bipush 1
      // 2be: iadd
      // 2bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21524 ]
      // 2c2: lload 2
      // 2c3: invokedynamic ä (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4s.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: goto 2cf
      // 2cb: invokestatic dev/krypton/4s.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ce: athrow
      // 2cf: bipush 1
      // 2d0: ireturn
   }

   static {
      a();
      long var0 = a ^ 105537125656649L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[24];
      int var5 = 0;
      String var6 = "\u001d\u008eM\u0082ü\u008a¢nd\u00051$:;³îêFC¦9sü¥\u0018\u0094¬\u008d=¶\u0087¸ÆÌ².ú/¦:\u0090\u00861åö~*\u000e±\u0095H}p\u00ado ië?Ï¹\u000e\u009d\u009d\u0089P\u0091æãA9á\rÉ\u0011éÉ+Î\u0018xÕ\u0095\u00000í\u001f#k¦ùd\u0010]Nl¸Ç|Ô\u0087¹ºÅ\u001fýÁ\u0004e6ú\u0090\bÇ\fÈ\u0003±c\u001dØó\u0016Q1ÊÌù\büÍµmïD¤¤\u001eEC;Å\u009eÿJu×®iÒ\u0086ñ\u008btR39{Eþû\u0002\u0086\u0018Äþ\u0098¯\u0080pÿKß4w\u001f";
      int var7 = "\u001d\u008eM\u0082ü\u008a¢nd\u00051$:;³îêFC¦9sü¥\u0018\u0094¬\u008d=¶\u0087¸ÆÌ².ú/¦:\u0090\u00861åö~*\u000e±\u0095H}p\u00ado ië?Ï¹\u000e\u009d\u009d\u0089P\u0091æãA9á\rÉ\u0011éÉ+Î\u0018xÕ\u0095\u00000í\u001f#k¦ùd\u0010]Nl¸Ç|Ô\u0087¹ºÅ\u001fýÁ\u0004e6ú\u0090\bÇ\fÈ\u0003±c\u001dØó\u0016Q1ÊÌù\büÍµmïD¤¤\u001eEC;Å\u009eÿJu×®iÒ\u0086ñ\u008btR39{Eþû\u0002\u0086\u0018Äþ\u0098¯\u0080pÿKß4w\u001f"
         .length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)(var10 >>> 56),
                  (byte)(var10 >>> 48),
                  (byte)(var10 >>> 40),
                  (byte)(var10 >>> 32),
                  (byte)(var10 >>> 24),
                  (byte)(var10 >>> 16),
                  (byte)(var10 >>> 8),
                  (byte)var10
               }
            );
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new Integer[24];
                     5 = a<"d">(27491, var0 ^ 6380200327313509784L);
                     0 = a<"d">(9759, var0 ^ 580271419582710015L);
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "«õXGÝÚ7+â\u0092[m7O¬ä";
                  var7 = "«õXGÝÚ7+â\u0092[m7O¬ä".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",21525>()) ^ (int)Constants.ci<"c",2406>();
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
                  Cipher.getInstance((String)Constants.cs<"c",12304>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12305>()),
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
            throw new RuntimeException((String)Constants.cs<"c",12306>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2407>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2408>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2409>()) << 8
            | var10[7] & (int)Constants.ci<"c",2410>();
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
            (String)Constants.cs<"c",12307>() + (String)Constants.cs<"c",12308>() + var1 + (String)Constants.cs<"c",12309>() + var2.toString(), var5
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
               case 0 -> 47;
               case 1 -> 36;
               case 2 -> 41;
               case 3 -> 39;
               case 4 -> 19;
               case 5 -> 8;
               case 6 -> 35;
               case 7 -> 2;
               case 8 -> 52;
               case 9 -> 21;
               case 10 -> 0;
               case 11 -> 34;
               case 12 -> 58;
               case 13 -> 26;
               case 14 -> 59;
               case 15 -> 44;
               case 16 -> 43;
               case 17 -> 48;
               case 18 -> 45;
               case 19 -> 28;
               case 20 -> 4;
               case 21 -> 30;
               case 22 -> 18;
               case 23 -> 46;
               case 24 -> 6;
               case 25 -> 17;
               case 26 -> 16;
               case 27 -> 61;
               case 28 -> 62;
               case 29 -> 7;
               case 30 -> 40;
               case 31 -> 51;
               case 32 -> 15;
               case 33 -> 24;
               case 34 -> 14;
               case 35 -> 42;
               case 36 -> 20;
               case 37 -> 9;
               case 38 -> 33;
               case 39 -> 3;
               case 40 -> 49;
               case 41 -> 63;
               case 42 -> 60;
               case 43 -> 1;
               case 44 -> 37;
               case 45 -> 57;
               case 46 -> 23;
               case 47 -> 55;
               case 48 -> 25;
               case 49 -> 50;
               case 50 -> 11;
               case 51 -> 29;
               case 52 -> 56;
               case 53 -> 12;
               case 54 -> 10;
               case 55 -> 13;
               case 56 -> 54;
               case 57 -> 31;
               case 58 -> 27;
               case 59 -> 38;
               case 60 -> 32;
               case 61 -> 22;
               case 62 -> 5;
               default -> 53;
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
      e[0] = (String)Constants.cs<"c",12310>();
      var10000[1] = int.class;
      f[1] = (String)Constants.cs<"c",12311>();
      var10000[2] = (String)Constants.cs<"c",12312>();
      var10000[3] = (String)Constants.cs<"c",12313>();
      var10000[4] = void.class;
      f[4] = (String)Constants.cs<"c",12314>();
      var10000[5] = (String)Constants.cs<"c",12315>();
      var10000[6] = (String)Constants.cs<"c",12316>();
      var10000[7] = (String)Constants.cs<"c",12317>();
      var10000[8] = (String)Constants.cs<"c",12318>();
      var10000[9] = (String)Constants.cs<"c",12319>();
      var10000[10] = (String)Constants.cs<"c",12320>();
      var10000[11] = (String)Constants.cs<"c",12321>();
      var10000[12] = (String)Constants.cs<"c",12322>();
      var10000[13] = (String)Constants.cs<"c",12323>();
      var10000[14] = (String)Constants.cs<"c",12324>();
      var10000[15] = (String)Constants.cs<"c",12325>();
      var10000[16] = double.class;
      f[16] = (String)Constants.cs<"c",12326>();
      var10000[17] = (String)Constants.cs<"c",12327>();
      var10000[18] = (String)Constants.cs<"c",12328>();
      var10000[19] = boolean.class;
      f[19] = (String)Constants.cs<"c",12329>();
      var10000[20] = (String)Constants.cs<"c",12330>();
      var10000[21] = (String)Constants.cs<"c",12331>();
      var10000[22] = (String)Constants.cs<"c",12332>();
      var10000[23] = (String)Constants.cs<"c",12333>();
      var10000[24] = (String)Constants.cs<"c",12334>();
      var10000[25] = (String)Constants.cs<"c",12335>();
      var10000[26] = (String)Constants.cs<"c",12336>();
      var10000[27] = (String)Constants.cs<"c",12337>();
      var10000[28] = (String)Constants.cs<"c",12338>();
      var10000[29] = (String)Constants.cs<"c",12339>();
      var10000[30] = (String)Constants.cs<"c",12340>();
      var10000[31] = (String)Constants.cs<"c",12341>();
      var10000[32] = (String)Constants.cs<"c",12342>();
      var10000[33] = (String)Constants.cs<"c",12343>();
      var10000[34] = (String)Constants.cs<"c",12344>();
      var10000[35] = (String)Constants.cs<"c",12345>();
      var10000[36] = (String)Constants.cs<"c",12346>();
      var10000[37] = (String)Constants.cs<"c",12347>();
      var10000[38] = (String)Constants.cs<"c",12348>();
      var10000[39] = (String)Constants.cs<"c",12349>();
      var10000[40] = (String)Constants.cs<"c",12350>();
      var10000[41] = (String)Constants.cs<"c",12351>();
      var10000[42] = (String)Constants.cs<"c",12352>();
      var10000[43] = (String)Constants.cs<"c",12353>();
      var10000[44] = (String)Constants.cs<"c",12354>();
      var10000[45] = (String)Constants.cs<"c",12355>();
      var10000[46] = (String)Constants.cs<"c",12356>();
      var10000[47] = (String)Constants.cs<"c",12357>();
      var10000[48] = (String)Constants.cs<"c",12358>();
      var10000[49] = (String)Constants.cs<"c",12359>();
      var10000[50] = (String)Constants.cs<"c",12360>();
      var10000[51] = (String)Constants.cs<"c",12361>();
      var10000[52] = (String)Constants.cs<"c",12362>();
      var10000[53] = (String)Constants.cs<"c",12363>();
      var10000[54] = (String)Constants.cs<"c",12364>();
      var10000[55] = (String)Constants.cs<"c",12365>();
      var10000[56] = (String)Constants.cs<"c",12366>();
      var10000[57] = (String)Constants.cs<"c",12367>();
      var10000[58] = (String)Constants.cs<"c",12368>();
      var10000[59] = (String)Constants.cs<"c",12369>();
      var10000[60] = (String)Constants.cs<"c",12370>();
      var10000[61] = (String)Constants.cs<"c",12371>();
      var10000[62] = (String)Constants.cs<"c",12372>();
      var10000[63] = (String)Constants.cs<"c",12373>();
      var10000[64] = (String)Constants.cs<"c",12374>();
      var10000[65] = (String)Constants.cs<"c",12375>();
      var10000[66] = (String)Constants.cs<"c",12376>();
      var10000[67] = (String)Constants.cs<"c",12377>();
      var10000[68] = (String)Constants.cs<"c",12378>();
      var10000[69] = (String)Constants.cs<"c",12379>();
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

            if (var12.getName().equals((String)Constants.cs<"c",12380>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12381>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",21526>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12382>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21527>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",12383>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12384>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12385>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21528>(), 0L);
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
         if (var8 != 238 && var8 != 228 && var8 != 'R' && var8 != 'J') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 248) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12386>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12387>()))
            .append((String)Constants.cs<"c",12388>())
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
            (String)Constants.cs<"c",12389>() + (String)Constants.cs<"c",12390>() + var1 + (String)Constants.cs<"c",12391>() + var2.toString(), var5
         );
      }
   }
}
