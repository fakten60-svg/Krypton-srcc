package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public abstract class 4q {
   private final byte 4;
   private final List 7;
   private byte 8;
   private Supplier 0;
   private boolean 1;
   private byte[][] 0V;
   private String 5;
   private String 6;
   private byte[][] 3;
   private String 9;
   public static final ConcurrentHashMap 2;
   public static final ConcurrentHashMap 00;
   private static final long c = dev.krypton.d.a(8996349323691755914L, 2188869757321406249L, MethodHandles.lookup().lookupClass()).a(187173809932456L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[66];
   private static final String[] k = new String[66];

   public _q/* $VF was: 4q*/(int var1, long var2) {
      var2 = c ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",21100>()) & (long)Constants.cl<"c",21101>();
      int var4 = (int)(var10001 >>> 32);
      int var5 = (int)(var10001 << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      super();
      this.7 = new ArrayList();
      c<"s">(this, 4q::8, (long)Constants.cl<"c",21102>(), var2);
      c<"s">(this, (boolean)a<"f">((int)Constants.ci<"c",2322>(), (long)Constants.cl<"c",21103>() ^ var2), (long)Constants.cl<"c",21104>(), var2);
      c<"s">(this, (String)Constants.cs<"c",12212>(), (long)Constants.cl<"c",21105>(), var2);
      c<"s">(this, (String)Constants.cs<"c",12213>(), (long)Constants.cl<"c",21106>(), var2);
      c<"s">(this, (String)Constants.cs<"c",12214>(), (long)Constants.cl<"c",21107>(), var2);
      this.4 = (byte)var1;
   }

   public abstract boolean _/* $VF was: 1*/(Object[] var1);

   public abstract void _/* $VF was: 3*/(Object[] var1);

   public abstract void _/* $VF was: 9*/(Object[] var1);

   public abstract void _/* $VF was: 0*/(Object[] var1);

   public byte _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      return c<"K">(this, (long)Constants.cl<"c",21108>(), var2);
   }

   public byte _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      return c<"K">(this, (long)Constants.cl<"c",21109>(), var2);
   }

   public void _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = c ^ var3;
      c<"s">(this, (byte)(Integer)var1[1], (long)Constants.cl<"c",21110>(), var3);
      c<"s">(this, null, (long)Constants.cl<"c",21111>(), var3);
      c<"s">(this, null, (long)Constants.cl<"c",21112>(), var3);
   }

   public CompletableFuture _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",21113>()) & (long)Constants.cl<"c",21114>();
      Object[] var10004 = new Object[]{null, null, Integer.valueOf(c<"K">(this, (long)Constants.cl<"c",21116>(), var2))};
      var10004[1] = Integer.valueOf(c<"K">(this, (long)Constants.cl<"c",21115>(), var2));
      var10004[0] = var4;
      return c<"x">(var10004, (long)Constants.cl<"c",21117>(), var2);
   }

   public String _/* $VF was: 0*/(Object[] var1) {
      return Ii.text(this, false);
   }

   public String _/* $VF was: 2*/(Object[] var1) {
      return Ii.text(this, true);
   }

   public static void _/* $VF was: 1*/(Object[] var0) {
      int var4 = (Integer)var0[1];
      int var2 = (Integer)var0[6];
      long var6 = (Long)var0[2];
      int var8 = (Integer)var0[0];
      byte[] var5 = (byte[])var0[3];
      byte[] var1 = (byte[])var0[5];
      byte[] var3 = (byte[])var0[4];
      var6 = c ^ var6;
      long var9 = (var6 ^ (long)Constants.cl<"c",21126>()) & (long)Constants.cl<"c",21127>();
      int var12 = (var8 & a<"f">((int)Constants.ci<"c",2323>(), (long)Constants.cl<"c",21128>() ^ var6))
            << a<"f">((int)Constants.ci<"c",2324>(), (long)Constants.cl<"c",21129>() ^ var6)
         | var4 & a<"f">((int)Constants.ci<"c",2325>(), (long)Constants.cl<"c",21130>() ^ var6);
      int var10000 = 1Q.3();
      byte[] var13 = new byte[]{
         (byte)(var8 & a<"f">((int)Constants.ci<"c",2326>(), (long)Constants.cl<"c",21131>() ^ var6)),
         (byte)(var4 & a<"f">((int)Constants.ci<"c",2327>(), (long)Constants.cl<"c",21132>() ^ var6))
      };
      byte[] var14 = new byte[]{
         (byte)(var2 >>> a<"f">((int)Constants.ci<"c",2328>(), (long)Constants.cl<"c",21133>() ^ var6)),
         (byte)(var2 >>> a<"f">((int)Constants.ci<"c",2329>(), (long)Constants.cl<"c",21134>() ^ var6)),
         (byte)(var2 >>> a<"f">((int)Constants.ci<"c",2330>(), (long)Constants.cl<"c",21135>() ^ var6)),
         (byte)var2
      };
      int var11 = var10000;
      byte[][] var19 = new byte[a<"f">((int)Constants.ci<"c",2331>(), (long)Constants.cl<"c",21136>() ^ var6)][];
      var19[0] = var5;
      var19[1] = var3;
      var19[2] = var1;
      var19[3] = var13;
      var19[4] = var14;
      var19[5] = c<"x">(new Object[]{var9}, (long)Constants.cl<"c",21137>(), var6);
      byte[][] var15 = var19;

      try {
         c<"ò">(
            (CompletableFuture)c<"ò">(
               c<"W">((long)Constants.cl<"c",21138>(), var6),
               c<"x">(var12, (long)Constants.cl<"c",21139>(), var6),
               4q::3,
               (long)Constants.cl<"c",21140>(),
               var6
            ),
            var15,
            (long)Constants.cl<"c",21141>(),
            var6
         );
         if (0Z.5() == null) {
            1Q.6(++var11);
         }
      } catch (2Q var16) {
         throw a(var16);
      }
   }

   public static void _/* $VF was: 4*/(Object[] var0) {
      long var6 = (Long)var0[4];
      int var3 = (Integer)var0[6];
      byte[] var1 = (byte[])var0[5];
      int var4 = (Integer)var0[2];
      byte[] var8 = (byte[])var0[3];
      int var5 = (Integer)var0[1];
      int var2 = (Integer)var0[0];
      var6 = c ^ var6;
      long var9 = (var6 ^ (long)Constants.cl<"c",21142>()) & (long)Constants.cl<"c",21143>();
      int var12 = (var2 & a<"f">((int)Constants.ci<"c",2332>(), (long)Constants.cl<"c",21144>() ^ var6))
            << a<"f">((int)Constants.ci<"c",2333>(), (long)Constants.cl<"c",21145>() ^ var6)
         | (var5 & a<"f">((int)Constants.ci<"c",2334>(), (long)Constants.cl<"c",21146>() ^ var6))
            << a<"f">((int)Constants.ci<"c",2335>(), (long)Constants.cl<"c",21147>() ^ var6)
         | var4 & a<"f">((int)Constants.ci<"c",2336>(), (long)Constants.cl<"c",21148>() ^ var6);
      int var10000 = 1Q.5();
      byte[] var13 = new byte[]{
         (byte)(var2 & a<"f">((int)Constants.ci<"c",2337>(), (long)Constants.cl<"c",21149>() ^ var6)),
         (byte)(var5 & a<"f">((int)Constants.ci<"c",2338>(), (long)Constants.cl<"c",21150>() ^ var6)),
         (byte)(var4 & a<"f">((int)Constants.ci<"c",2339>(), (long)Constants.cl<"c",21151>() ^ var6))
      };
      byte[] var14 = new byte[]{
         (byte)(var3 >>> a<"f">((int)Constants.ci<"c",2340>(), (long)Constants.cl<"c",21152>() ^ var6)),
         (byte)(var3 >>> a<"f">((int)Constants.ci<"c",2341>(), (long)Constants.cl<"c",21153>() ^ var6)),
         (byte)(var3 >>> a<"f">((int)Constants.ci<"c",2342>(), (long)Constants.cl<"c",21154>() ^ var6)),
         (byte)var3
      };
      byte[][] var15 = new byte[][]{var8, var1, var13, var14, c<"x">(new Object[]{var9}, (long)Constants.cl<"c",21155>(), var6)};
      int var11 = var10000;

      try {
         c<"ò">(
            (CompletableFuture)c<"ò">(
               c<"W">((long)Constants.cl<"c",21156>(), var6),
               c<"x">(var12, (long)Constants.cl<"c",21157>(), var6),
               4q::3,
               (long)Constants.cl<"c",21158>(),
               var6
            ),
            var15,
            (long)Constants.cl<"c",21159>(),
            var6
         );
         if (var11 == 0) {
            0Z.7(new String[5]);
         }
      } catch (2Q var16) {
         throw a(var16);
      }
   }

   static CompletableFuture _/* $VF was: 3*/(Object[] var0) {
      int var3 = (Integer)var0[2];
      long var1 = (Long)var0[0];
      int var4 = (Integer)var0[1];
      var1 = c ^ var1;
      long var5 = (var1 ^ (long)Constants.cl<"c",21160>()) & (long)Constants.cl<"c",21161>();
      int var7 = (var4 & a<"f">((int)Constants.ci<"c",2343>(), (long)Constants.cl<"c",21162>() ^ var1))
            << a<"f">((int)Constants.ci<"c",2344>(), (long)Constants.cl<"c",21163>() ^ var1)
         | var3 & a<"f">((int)Constants.ci<"c",2345>(), (long)Constants.cl<"c",21164>() ^ var1);
      return (CompletableFuture)c<"ò">(
         c<"W">((long)Constants.cl<"c",21165>(), var1), c<"x">(var7, (long)Constants.cl<"c",21166>(), var1), 4q::2, (long)Constants.cl<"c",21167>(), var1
      );
   }

   static CompletableFuture _/* $VF was: 0*/(Object[] var0) {
      long var2 = (Long)var0[0];
      int var1 = (Integer)var0[2];
      int var4 = (Integer)var0[3];
      int var5 = (Integer)var0[1];
      var2 = c ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",21168>()) & (long)Constants.cl<"c",21169>();
      int var8 = (var5 & a<"f">((int)Constants.ci<"c",2346>(), (long)Constants.cl<"c",21170>() ^ var2))
            << a<"f">((int)Constants.ci<"c",2347>(), (long)Constants.cl<"c",21171>() ^ var2)
         | (var1 & a<"f">((int)Constants.ci<"c",2348>(), (long)Constants.cl<"c",21172>() ^ var2))
            << a<"f">((int)Constants.ci<"c",2349>(), (long)Constants.cl<"c",21173>() ^ var2)
         | var4 & a<"f">((int)Constants.ci<"c",2350>(), (long)Constants.cl<"c",21174>() ^ var2);
      return (CompletableFuture)c<"ò">(
         c<"W">((long)Constants.cl<"c",21175>(), var2), c<"x">(var8, (long)Constants.cl<"c",21176>(), var2), 4q::4, (long)Constants.cl<"c",21177>(), var2
      );
   }

   private static int _/* $VF was: 2*/(Object[] var0) {
      byte[] var3 = (byte[])var0[0];
      long var1 = (Long)var0[1];
      var1 = c ^ var1;
      return (var3[0] & a<"f">((int)Constants.ci<"c",2351>(), (long)Constants.cl<"c",21178>() ^ var1))
            << a<"f">((int)Constants.ci<"c",2352>(), (long)Constants.cl<"c",21179>() ^ var1)
         | (var3[1] & a<"f">((int)Constants.ci<"c",2353>(), (long)Constants.cl<"c",21180>() ^ var1))
            << a<"f">((int)Constants.ci<"c",2354>(), (long)Constants.cl<"c",21181>() ^ var1)
         | (var3[2] & a<"f">((int)Constants.ci<"c",2355>(), (long)Constants.cl<"c",21182>() ^ var1))
            << a<"f">((int)Constants.ci<"c",2356>(), (long)Constants.cl<"c",21183>() ^ var1)
         | var3[3] & a<"f">((int)Constants.ci<"c",2357>(), (long)Constants.cl<"c",21184>() ^ var1);
   }

   private boolean _/* $VF was: 8*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/4q.c J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21185 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21186 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21187 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21188 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21189 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21190 ]
      // 031: land
      // 032: lstore 8
      // 034: pop2
      // 035: aload 0
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21191 ]
      // 039: lload 2
      // 03a: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2358 ]
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21192 ]
      // 045: lload 2
      // 046: lxor
      // 047: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: iand
      // 04d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2359 ]
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21193 ]
      // 053: lload 2
      // 054: lxor
      // 055: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ishl
      // 05b: aload 0
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21194 ]
      // 05f: lload 2
      // 060: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2360 ]
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21195 ]
      // 06b: lload 2
      // 06c: lxor
      // 06d: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: iand
      // 073: ior
      // 074: istore 11
      // 076: invokestatic dev/krypton/1Q.5 ()I
      // 079: aload 0
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21196 ]
      // 07d: lload 2
      // 07e: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: lload 4
      // 085: dup2_x1
      // 086: pop2
      // 087: aload 0
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21197 ]
      // 08b: lload 2
      // 08c: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: bipush 3
      // 092: anewarray 4
      // 095: dup_x1
      // 096: swap
      // 097: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09a: bipush 2
      // 09b: swap
      // 09c: aastore
      // 09d: dup_x1
      // 09e: swap
      // 09f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a2: bipush 1
      // 0a3: swap
      // 0a4: aastore
      // 0a5: dup_x2
      // 0a6: dup_x2
      // 0a7: pop
      // 0a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ab: bipush 0
      // 0ac: swap
      // 0ad: aastore
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21198 ]
      // 0b1: lload 2
      // 0b2: invokedynamic x (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: astore 12
      // 0b9: istore 10
      // 0bb: aload 12
      // 0bd: aconst_null
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21199 ]
      // 0c1: lload 2
      // 0c2: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: checkcast [[B
      // 0ca: astore 13
      // 0cc: aload 13
      // 0ce: ifnonnull 119
      // 0d1: aload 12
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21200 ]
      // 0d6: lload 2
      // 0d7: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: iload 10
      // 0de: ifeq 118
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e7: athrow
      // 0e8: ifeq 119
      // 0eb: goto 0f2
      // 0ee: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f1: athrow
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21201 ]
      // 0f5: lload 2
      // 0f6: invokedynamic W (JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: iload 11
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21202 ]
      // 100: lload 2
      // 101: invokedynamic x (IJJ)Ljava/lang/Integer; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 12
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21203 ]
      // 10b: lload 2
      // 10c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: goto 118
      // 114: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 117: athrow
      // 118: pop
      // 119: goto 140
      // 11c: astore 14
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21204 ]
      // 121: lload 2
      // 122: invokedynamic W (JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: iload 11
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21205 ]
      // 12c: lload 2
      // 12d: invokedynamic x (IJJ)Ljava/lang/Integer; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 12
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21206 ]
      // 137: lload 2
      // 138: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: pop
      // 13e: bipush 0
      // 13f: ireturn
      // 140: aload 13
      // 142: lload 2
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21207 ]
      // 146: lcmp
      // 147: ifge 161
      // 14a: iload 10
      // 14c: ifeq 161
      // 14f: ifnonnull 15f
      // 152: goto 159
      // 155: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 158: athrow
      // 159: bipush 0
      // 15a: ireturn
      // 15b: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 15e: athrow
      // 15f: aload 13
      // 161: iload 10
      // 163: lload 2
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21208 ]
      // 167: lcmp
      // 168: ifge 18b
      // 16b: ifeq 18a
      // 16e: aload 0
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21209 ]
      // 172: lload 2
      // 173: invokedynamic K (Ljava/lang/Object;JJ)[[B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: if_acmpne 188
      // 17b: goto 182
      // 17e: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 181: athrow
      // 182: bipush 1
      // 183: ireturn
      // 184: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 187: athrow
      // 188: aload 13
      // 18a: bipush 4
      // 18b: aaload
      // 18c: lload 8
      // 18e: bipush 2
      // 18f: anewarray 4
      // 192: dup_x2
      // 193: dup_x2
      // 194: pop
      // 195: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 198: bipush 1
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: bipush 0
      // 19e: swap
      // 19f: aastore
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21210 ]
      // 1a3: lload 2
      // 1a4: invokedynamic x (Ljava/lang/Object;JJ)I bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: istore 14
      // 1ab: iload 14
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21211 ]
      // 1b0: lload 2
      // 1b1: lcmp
      // 1b2: ifle 1cf
      // 1b5: iload 10
      // 1b7: ifeq 2c2
      // 1ba: bipush 1
      // 1bb: anewarray 4
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c3: bipush 0
      // 1c4: swap
      // 1c5: aastore
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21212 ]
      // 1c9: lload 2
      // 1ca: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ifne 1ff
      // 1d2: goto 1d9
      // 1d5: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d8: athrow
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21213 ]
      // 1dc: lload 2
      // 1dd: invokedynamic W (JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: iload 11
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21214 ]
      // 1e7: lload 2
      // 1e8: invokedynamic x (IJJ)Ljava/lang/Integer; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: aload 12
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21215 ]
      // 1f2: lload 2
      // 1f3: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: pop
      // 1f9: bipush 0
      // 1fa: ireturn
      // 1fb: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1fe: athrow
      // 1ff: aload 0
      // 200: aload 13
      // 202: bipush 5
      // 203: aaload
      // 204: aload 13
      // 206: bipush 0
      // 207: aaload
      // 208: aload 13
      // 20a: bipush 3
      // 20b: aaload
      // 20c: bipush 0
      // 20d: aload 13
      // 20f: bipush 1
      // 210: aaload
      // 211: lload 6
      // 213: iload 14
      // 215: bipush 7
      // 217: anewarray 4
      // 21a: dup_x1
      // 21b: swap
      // 21c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21f: bipush 6
      // 221: swap
      // 222: aastore
      // 223: dup_x2
      // 224: dup_x2
      // 225: pop
      // 226: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 229: bipush 5
      // 22a: swap
      // 22b: aastore
      // 22c: dup_x1
      // 22d: swap
      // 22e: bipush 4
      // 22f: swap
      // 230: aastore
      // 231: dup_x1
      // 232: swap
      // 233: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 236: bipush 3
      // 237: swap
      // 238: aastore
      // 239: dup_x1
      // 23a: swap
      // 23b: bipush 2
      // 23c: swap
      // 23d: aastore
      // 23e: dup_x1
      // 23f: swap
      // 240: bipush 1
      // 241: swap
      // 242: aastore
      // 243: dup_x1
      // 244: swap
      // 245: bipush 0
      // 246: swap
      // 247: aastore
      // 248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21216 ]
      // 24b: lload 2
      // 24c: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21217 ]
      // 254: lload 2
      // 255: invokedynamic s (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: aload 0
      // 25b: aload 13
      // 25d: bipush 5
      // 25e: aaload
      // 25f: aload 13
      // 261: bipush 0
      // 262: aaload
      // 263: aload 13
      // 265: bipush 3
      // 266: aaload
      // 267: bipush 1
      // 268: aload 13
      // 26a: bipush 2
      // 26b: aaload
      // 26c: lload 6
      // 26e: iload 14
      // 270: bipush 7
      // 272: anewarray 4
      // 275: dup_x1
      // 276: swap
      // 277: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 27a: bipush 6
      // 27c: swap
      // 27d: aastore
      // 27e: dup_x2
      // 27f: dup_x2
      // 280: pop
      // 281: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 284: bipush 5
      // 285: swap
      // 286: aastore
      // 287: dup_x1
      // 288: swap
      // 289: bipush 4
      // 28a: swap
      // 28b: aastore
      // 28c: dup_x1
      // 28d: swap
      // 28e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 291: bipush 3
      // 292: swap
      // 293: aastore
      // 294: dup_x1
      // 295: swap
      // 296: bipush 2
      // 297: swap
      // 298: aastore
      // 299: dup_x1
      // 29a: swap
      // 29b: bipush 1
      // 29c: swap
      // 29d: aastore
      // 29e: dup_x1
      // 29f: swap
      // 2a0: bipush 0
      // 2a1: swap
      // 2a2: aastore
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21218 ]
      // 2a6: lload 2
      // 2a7: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21219 ]
      // 2af: lload 2
      // 2b0: invokedynamic s (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: aload 0
      // 2b6: aload 13
      // 2b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21220 ]
      // 2bb: lload 2
      // 2bc: invokedynamic s (Ljava/lang/Object;[[BJJ)V bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: bipush 1
      // 2c2: ireturn
   }

   String _/* $VF was: 4*/(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: pop
      // 017: getstatic dev/krypton/4q.c J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21221 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21222 ]
      // 026: land
      // 027: lstore 5
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21223 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21224 ]
      // 031: land
      // 032: lstore 7
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21225 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21226 ]
      // 03c: land
      // 03d: lstore 9
      // 03f: pop2
      // 040: aload 0
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21227 ]
      // 044: lload 2
      // 045: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2361 ]
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21228 ]
      // 050: lload 2
      // 051: lxor
      // 052: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: iand
      // 058: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2362 ]
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21229 ]
      // 05e: lload 2
      // 05f: lxor
      // 060: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ishl
      // 066: aload 0
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21230 ]
      // 06a: lload 2
      // 06b: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2363 ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21231 ]
      // 076: lload 2
      // 077: lxor
      // 078: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: iand
      // 07e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2364 ]
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21232 ]
      // 084: lload 2
      // 085: lxor
      // 086: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ishl
      // 08c: ior
      // 08d: iload 4
      // 08f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2365 ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21233 ]
      // 095: lload 2
      // 096: lxor
      // 097: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: iand
      // 09d: ior
      // 09e: istore 12
      // 0a0: invokestatic dev/krypton/1Q.5 ()I
      // 0a3: aload 0
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21234 ]
      // 0a7: lload 2
      // 0a8: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: lload 7
      // 0af: dup2_x1
      // 0b0: pop2
      // 0b1: aload 0
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21235 ]
      // 0b5: lload 2
      // 0b6: invokedynamic K (Ljava/lang/Object;JJ)B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: iload 4
      // 0bd: bipush 4
      // 0be: anewarray 4
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c6: bipush 3
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ce: bipush 2
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d6: bipush 1
      // 0d7: swap
      // 0d8: aastore
      // 0d9: dup_x2
      // 0da: dup_x2
      // 0db: pop
      // 0dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0df: bipush 0
      // 0e0: swap
      // 0e1: aastore
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21236 ]
      // 0e5: lload 2
      // 0e6: invokedynamic x (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: astore 13
      // 0ed: istore 11
      // 0ef: aload 13
      // 0f1: aconst_null
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21237 ]
      // 0f5: lload 2
      // 0f6: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: checkcast [[B
      // 0fe: astore 14
      // 100: aload 14
      // 102: ifnonnull 14d
      // 105: aload 13
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21238 ]
      // 10a: lload 2
      // 10b: invokedynamic ò (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: iload 11
      // 112: ifeq 14c
      // 115: goto 11c
      // 118: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11b: athrow
      // 11c: ifeq 14d
      // 11f: goto 126
      // 122: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 125: athrow
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21239 ]
      // 129: lload 2
      // 12a: invokedynamic W (JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: iload 12
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21240 ]
      // 134: lload 2
      // 135: invokedynamic x (IJJ)Ljava/lang/Integer; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 13
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21241 ]
      // 13f: lload 2
      // 140: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: goto 14c
      // 148: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 14b: athrow
      // 14c: pop
      // 14d: goto 176
      // 150: astore 15
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21242 ]
      // 155: lload 2
      // 156: invokedynamic W (JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: iload 12
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21243 ]
      // 160: lload 2
      // 161: invokedynamic x (IJJ)Ljava/lang/Integer; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 13
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21244 ]
      // 16b: lload 2
      // 16c: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: pop
      // 172: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 12217 ]
      // 175: areturn
      // 176: aload 14
      // 178: lload 2
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21245 ]
      // 17c: lcmp
      // 17d: ifge 199
      // 180: iload 11
      // 182: ifeq 199
      // 185: ifnonnull 197
      // 188: goto 18f
      // 18b: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18e: athrow
      // 18f: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 12218 ]
      // 192: areturn
      // 193: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 196: athrow
      // 197: aload 14
      // 199: iload 11
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21246 ]
      // 19e: lload 2
      // 19f: lcmp
      // 1a0: ifle 1cc
      // 1a3: ifeq 1cb
      // 1a6: aload 0
      // 1a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21247 ]
      // 1aa: lload 2
      // 1ab: invokedynamic K (Ljava/lang/Object;JJ)[[B bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: if_acmpne 1c9
      // 1b3: goto 1ba
      // 1b6: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b9: athrow
      // 1ba: aload 0
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21248 ]
      // 1be: lload 2
      // 1bf: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: areturn
      // 1c5: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c8: athrow
      // 1c9: aload 14
      // 1cb: bipush 3
      // 1cc: aaload
      // 1cd: lload 9
      // 1cf: bipush 2
      // 1d0: anewarray 4
      // 1d3: dup_x2
      // 1d4: dup_x2
      // 1d5: pop
      // 1d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d9: bipush 1
      // 1da: swap
      // 1db: aastore
      // 1dc: dup_x1
      // 1dd: swap
      // 1de: bipush 0
      // 1df: swap
      // 1e0: aastore
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21249 ]
      // 1e4: lload 2
      // 1e5: invokedynamic x (Ljava/lang/Object;JJ)I bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: istore 15
      // 1ec: iload 11
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21250 ]
      // 1f1: lload 2
      // 1f2: lcmp
      // 1f3: ifle 210
      // 1f6: ifeq 2a9
      // 1f9: iload 15
      // 1fb: bipush 1
      // 1fc: anewarray 4
      // 1ff: dup_x1
      // 200: swap
      // 201: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 204: bipush 0
      // 205: swap
      // 206: aastore
      // 207: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21251 ]
      // 20a: lload 2
      // 20b: invokedynamic x (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: ifne 242
      // 213: goto 21a
      // 216: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 219: athrow
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21252 ]
      // 21d: lload 2
      // 21e: invokedynamic W (JJ)Ljava/util/concurrent/ConcurrentHashMap; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: iload 12
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21253 ]
      // 228: lload 2
      // 229: invokedynamic x (IJJ)Ljava/lang/Integer; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: aload 13
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21254 ]
      // 233: lload 2
      // 234: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: pop
      // 23a: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 12219 ]
      // 23d: areturn
      // 23e: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 241: athrow
      // 242: aload 0
      // 243: aload 14
      // 245: bipush 4
      // 246: aaload
      // 247: aload 14
      // 249: bipush 0
      // 24a: aaload
      // 24b: aload 14
      // 24d: bipush 2
      // 24e: aaload
      // 24f: bipush 1
      // 250: aload 14
      // 252: bipush 1
      // 253: aaload
      // 254: lload 5
      // 256: iload 15
      // 258: bipush 7
      // 25a: anewarray 4
      // 25d: dup_x1
      // 25e: swap
      // 25f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 262: bipush 6
      // 264: swap
      // 265: aastore
      // 266: dup_x2
      // 267: dup_x2
      // 268: pop
      // 269: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26c: bipush 5
      // 26d: swap
      // 26e: aastore
      // 26f: dup_x1
      // 270: swap
      // 271: bipush 4
      // 272: swap
      // 273: aastore
      // 274: dup_x1
      // 275: swap
      // 276: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 279: bipush 3
      // 27a: swap
      // 27b: aastore
      // 27c: dup_x1
      // 27d: swap
      // 27e: bipush 2
      // 27f: swap
      // 280: aastore
      // 281: dup_x1
      // 282: swap
      // 283: bipush 1
      // 284: swap
      // 285: aastore
      // 286: dup_x1
      // 287: swap
      // 288: bipush 0
      // 289: swap
      // 28a: aastore
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21255 ]
      // 28e: lload 2
      // 28f: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21256 ]
      // 297: lload 2
      // 298: invokedynamic s (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: aload 0
      // 29e: aload 14
      // 2a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21257 ]
      // 2a3: lload 2
      // 2a4: invokedynamic s (Ljava/lang/Object;[[BJJ)V bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: aload 0
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21258 ]
      // 2ad: lload 2
      // 2ae: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: areturn
   }

   public boolean _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      return c<"ò">(
         (Boolean)c<"ò">(c<"K">(this, (long)Constants.cl<"c",21259>(), var2), (long)Constants.cl<"c",21260>(), var2), (long)Constants.cl<"c",21261>(), var2
      );
   }

   public 4q _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = c ^ var2;
      c<"s">(this, (Supplier)var1[0], (long)Constants.cl<"c",21262>(), var2);
      return this;
   }

   public boolean _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      return c<"K">(this, (long)Constants.cl<"c",21263>(), var2);
   }

   public 4q _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      c<"s">(this, (boolean)a<"f">((int)Constants.ci<"c",2366>(), (long)Constants.cl<"c",21264>() ^ var2), (long)Constants.cl<"c",21265>(), var2);
      return this;
   }

   public 4q _/* $VF was: 6*/(Runnable var1) {
      long var2 = c ^ (long)Constants.cl<"c",21266>();
      c<"ò">(c<"K">(this, (long)Constants.cl<"c",21267>(), var2), var1, (long)Constants.cl<"c",21268>(), var2);
      return this;
   }

   protected void _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      int var4 = 1Q.3();
      Iterator var5 = c<"ò">(c<"K">(this, (long)Constants.cl<"c",21269>(), var2), (long)Constants.cl<"c",21270>(), var2);

      while (c<"ò">(var5, (long)Constants.cl<"c",21271>(), var2)) {
         Runnable var6 = (Runnable)c<"ò">(var5, (long)Constants.cl<"c",21272>(), var2);
         c<"ò">(var6, (long)Constants.cl<"c",21273>(), var2);
         if (var4 != 0) {
            break;
         }
      }
   }

   private static CompletableFuture _/* $VF was: 4*/(byte param0, long param1, byte param3, int param4, Integer param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/4q.c J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21274 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21275 ]
      // 0f: land
      // 10: lstore 6
      // 12: pop2
      // 13: invokestatic dev/krypton/1Q.5 ()I
      // 16: istore 8
      // 18: new java/util/concurrent/CompletableFuture
      // 1b: dup
      // 1c: invokespecial java/util/concurrent/CompletableFuture.<init> ()V
      // 1f: astore 9
      // 21: iload 8
      // 23: ifeq 60
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21276 ]
      // 29: lload 1
      // 2a: invokedynamic W (JJ)L9e; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifnull 4c
      // 32: goto 39
      // 35: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 38: athrow
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21277 ]
      // 3c: lload 1
      // 3d: invokedynamic W (JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ifnonnull 6d
      // 45: goto 4c
      // 48: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4b: athrow
      // 4c: aload 9
      // 4e: aconst_null
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21278 ]
      // 52: lload 1
      // 53: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: pop
      // 59: goto 60
      // 5c: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5f: athrow
      // 60: iload 8
      // 62: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21279 ]
      // 65: lload 1
      // 66: lcmp
      // 67: ifle 7a
      // 6a: ifne cf
      // 6d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2367 ]
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21280 ]
      // 73: lload 1
      // 74: lxor
      // 75: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: lload 6
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21281 ]
      // 7f: lload 1
      // 80: invokedynamic W (JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: bipush 3
      // 86: newarray 10
      // 88: dup
      // 89: bipush 0
      // 8a: iload 0
      // 8b: iastore
      // 8c: dup
      // 8d: bipush 1
      // 8e: iload 3
      // 8f: iastore
      // 90: dup
      // 91: bipush 2
      // 92: iload 4
      // 94: iastore
      // 95: bipush 4
      // 96: anewarray 4
      // 99: dup_x1
      // 9a: swap
      // 9b: bipush 3
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x1
      // 9f: swap
      // a0: bipush 2
      // a1: swap
      // a2: aastore
      // a3: dup_x2
      // a4: dup_x2
      // a5: pop
      // a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a9: bipush 1
      // aa: swap
      // ab: aastore
      // ac: dup_x1
      // ad: swap
      // ae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b1: bipush 0
      // b2: swap
      // b3: aastore
      // b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21282 ]
      // b7: lload 1
      // b8: invokedynamic x (Ljava/lang/Object;JJ)V bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: goto cf
      // c0: astore 10
      // c2: aload 9
      // c4: aconst_null
      // c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21283 ]
      // c8: lload 1
      // c9: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: pop
      // cf: aload 9
      // d1: areturn
   }

   private static CompletableFuture _/* $VF was: 2*/(long param0, byte param2, byte param3, Integer param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/4q.c J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: lload 0
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21284 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21285 ]
      // 0f: land
      // 10: lstore 5
      // 12: pop2
      // 13: invokestatic dev/krypton/1Q.3 ()I
      // 16: istore 7
      // 18: new java/util/concurrent/CompletableFuture
      // 1b: dup
      // 1c: invokespecial java/util/concurrent/CompletableFuture.<init> ()V
      // 1f: astore 8
      // 21: iload 7
      // 23: ifne 60
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21286 ]
      // 29: lload 0
      // 2a: invokedynamic W (JJ)L9e; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: ifnull 4c
      // 32: goto 39
      // 35: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 38: athrow
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21287 ]
      // 3c: lload 0
      // 3d: invokedynamic W (JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ifnonnull 6d
      // 45: goto 4c
      // 48: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4b: athrow
      // 4c: aload 8
      // 4e: aconst_null
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21288 ]
      // 52: lload 0
      // 53: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: pop
      // 59: goto 60
      // 5c: invokestatic dev/krypton/4q.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5f: athrow
      // 60: iload 7
      // 62: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21289 ]
      // 65: lload 0
      // 66: lcmp
      // 67: iflt 7a
      // 6a: ifeq ca
      // 6d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2368 ]
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21290 ]
      // 73: lload 0
      // 74: lxor
      // 75: invokedynamic f (IJ)I bsm=dev/krypton/4q.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: lload 5
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21291 ]
      // 7f: lload 0
      // 80: invokedynamic W (JJ)Ljava/lang/String; bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: bipush 2
      // 86: newarray 10
      // 88: dup
      // 89: bipush 0
      // 8a: iload 2
      // 8b: iastore
      // 8c: dup
      // 8d: bipush 1
      // 8e: iload 3
      // 8f: iastore
      // 90: bipush 4
      // 91: anewarray 4
      // 94: dup_x1
      // 95: swap
      // 96: bipush 3
      // 97: swap
      // 98: aastore
      // 99: dup_x1
      // 9a: swap
      // 9b: bipush 2
      // 9c: swap
      // 9d: aastore
      // 9e: dup_x2
      // 9f: dup_x2
      // a0: pop
      // a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a4: bipush 1
      // a5: swap
      // a6: aastore
      // a7: dup_x1
      // a8: swap
      // a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ac: bipush 0
      // ad: swap
      // ae: aastore
      // af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21292 ]
      // b2: lload 0
      // b3: invokedynamic x (Ljava/lang/Object;JJ)V bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8: goto ca
      // bb: astore 9
      // bd: aload 8
      // bf: aconst_null
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 21293 ]
      // c3: lload 0
      // c4: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4q.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: pop
      // ca: aload 8
      // cc: areturn
   }

   private static CompletableFuture _/* $VF was: 3*/(Integer var0) {
      return new CompletableFuture();
   }

   private static Boolean _/* $VF was: 8*/(int var0, char var1, char var2) {
      long var3 = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ c;
      return c<"x">(true, (long)Constants.cl<"c",21294>(), var3);
   }

   static {
      a();
      long var0 = c ^ 81968409096299L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[13];
      int var5 = 0;
      String var6 = "áQ´#àK®øú\n4µóº\u008bïgÁ\u0012©\u009a\"RY\u008cË\u0012IPÍÞ\u0089\u008f¤eMVÍ-\u0010ºê Ñ\u0084\u000e\u0081¿Ôd~ît\u008bþJ\u0086\u001dqêx\u0096Cócõ\u009b|Õ{úåý\u0087FµØß9{\u0092µñ;\u000bâf§";
      int var7 = "áQ´#àK®øú\n4µóº\u008bïgÁ\u0012©\u009a\"RY\u008cË\u0012IPÍÞ\u0089\u008f¤eMVÍ-\u0010ºê Ñ\u0084\u000e\u0081¿Ôd~ît\u008bþJ\u0086\u001dqêx\u0096Cócõ\u009b|Õ{úåý\u0087FµØß9{\u0092µñ;\u000bâf§"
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
                     d = var8;
                     e = new Integer[13];
                     2 = new ConcurrentHashMap();
                     00 = new ConcurrentHashMap();
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "b6\u009e©[\u001d\\[º©ne´\u0015\u00ad\u0019";
                  var7 = "b6\u009e©[\u001d\\[º©ne´\u0015\u00ad\u0019".length();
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

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",21295>()) ^ (int)Constants.ci<"c",2369>();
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
                  Cipher.getInstance((String)Constants.cs<"c",12220>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",12221>()),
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
            throw new RuntimeException((String)Constants.cs<"c",12222>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2370>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2371>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2372>()) << 8
            | var10[7] & (int)Constants.ci<"c",2373>();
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
            (String)Constants.cs<"c",12223>() + (String)Constants.cs<"c",12224>() + var1 + (String)Constants.cs<"c",12225>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 10;
               case 1 -> 45;
               case 2 -> 46;
               case 3 -> 19;
               case 4 -> 54;
               case 5 -> 18;
               case 6 -> 37;
               case 7 -> 51;
               case 8 -> 3;
               case 9 -> 40;
               case 10 -> 31;
               case 11 -> 57;
               case 12 -> 28;
               case 13 -> 4;
               case 14 -> 21;
               case 15 -> 36;
               case 16 -> 42;
               case 17 -> 17;
               case 18 -> 7;
               case 19 -> 12;
               case 20 -> 6;
               case 21 -> 1;
               case 22 -> 44;
               case 23 -> 39;
               case 24 -> 41;
               case 25 -> 26;
               case 26 -> 22;
               case 27 -> 60;
               case 28 -> 53;
               case 29 -> 59;
               case 30 -> 38;
               case 31 -> 9;
               case 32 -> 61;
               case 33 -> 33;
               case 34 -> 35;
               case 35 -> 48;
               case 36 -> 30;
               case 37 -> 13;
               case 38 -> 5;
               case 39 -> 34;
               case 40 -> 49;
               case 41 -> 50;
               case 42 -> 58;
               case 43 -> 56;
               case 44 -> 0;
               case 45 -> 23;
               case 46 -> 43;
               case 47 -> 32;
               case 48 -> 16;
               case 49 -> 55;
               case 50 -> 62;
               case 51 -> 24;
               case 52 -> 27;
               case 53 -> 8;
               case 54 -> 47;
               case 55 -> 52;
               case 56 -> 63;
               case 57 -> 2;
               case 58 -> 29;
               case 59 -> 20;
               case 60 -> 15;
               case 61 -> 14;
               case 62 -> 25;
               default -> 11;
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

   private static void a() {
      Object[] var10000 = j;
      j[0] = (String)Constants.cs<"c",12226>();
      var10000[1] = (String)Constants.cs<"c",12227>();
      var10000[2] = boolean.class;
      k[2] = (String)Constants.cs<"c",12228>();
      var10000[3] = (String)Constants.cs<"c",12229>();
      var10000[4] = byte.class;
      k[4] = (String)Constants.cs<"c",12230>();
      var10000[5] = (String)Constants.cs<"c",12231>();
      var10000[6] = (String)Constants.cs<"c",12232>();
      var10000[7] = (String)Constants.cs<"c",12233>();
      var10000[8] = (String)Constants.cs<"c",12234>();
      var10000[9] = void.class;
      k[9] = (String)Constants.cs<"c",12235>();
      var10000[10] = (String)Constants.cs<"c",12236>();
      var10000[11] = (String)Constants.cs<"c",12237>();
      var10000[12] = (String)Constants.cs<"c",12238>();
      var10000[13] = (String)Constants.cs<"c",12239>();
      var10000[14] = (String)Constants.cs<"c",12240>();
      var10000[15] = (String)Constants.cs<"c",12241>();
      var10000[16] = (String)Constants.cs<"c",12242>();
      var10000[17] = (String)Constants.cs<"c",12243>();
      var10000[18] = (String)Constants.cs<"c",12244>();
      var10000[19] = int.class;
      k[19] = (String)Constants.cs<"c",12245>();
      var10000[20] = (String)Constants.cs<"c",12246>();
      var10000[21] = (String)Constants.cs<"c",12247>();
      var10000[22] = (String)Constants.cs<"c",12248>();
      var10000[23] = (String)Constants.cs<"c",12249>();
      var10000[24] = (String)Constants.cs<"c",12250>();
      var10000[25] = (String)Constants.cs<"c",12251>();
      var10000[26] = (String)Constants.cs<"c",12252>();
      var10000[27] = (String)Constants.cs<"c",12253>();
      var10000[28] = (String)Constants.cs<"c",12254>();
      var10000[29] = (String)Constants.cs<"c",12255>();
      var10000[30] = (String)Constants.cs<"c",12256>();
      var10000[31] = (String)Constants.cs<"c",12257>();
      var10000[32] = (String)Constants.cs<"c",12258>();
      var10000[33] = (String)Constants.cs<"c",12259>();
      var10000[34] = (String)Constants.cs<"c",12260>();
      var10000[35] = (String)Constants.cs<"c",12261>();
      var10000[36] = (String)Constants.cs<"c",12262>();
      var10000[37] = (String)Constants.cs<"c",12263>();
      var10000[38] = (String)Constants.cs<"c",12264>();
      var10000[39] = (String)Constants.cs<"c",12265>();
      var10000[40] = (String)Constants.cs<"c",12266>();
      var10000[41] = (String)Constants.cs<"c",12267>();
      var10000[42] = (String)Constants.cs<"c",12268>();
      var10000[43] = (String)Constants.cs<"c",12269>();
      var10000[44] = (String)Constants.cs<"c",12270>();
      var10000[45] = (String)Constants.cs<"c",12271>();
      var10000[46] = (String)Constants.cs<"c",12272>();
      var10000[47] = (String)Constants.cs<"c",12273>();
      var10000[48] = (String)Constants.cs<"c",12274>();
      var10000[49] = (String)Constants.cs<"c",12275>();
      var10000[50] = (String)Constants.cs<"c",12276>();
      var10000[51] = (String)Constants.cs<"c",12277>();
      var10000[52] = (String)Constants.cs<"c",12278>();
      var10000[53] = (String)Constants.cs<"c",12279>();
      var10000[54] = (String)Constants.cs<"c",12280>();
      var10000[55] = (String)Constants.cs<"c",12281>();
      var10000[56] = (String)Constants.cs<"c",12282>();
      var10000[57] = (String)Constants.cs<"c",12283>();
      var10000[58] = (String)Constants.cs<"c",12284>();
      var10000[59] = (String)Constants.cs<"c",12285>();
      var10000[60] = (String)Constants.cs<"c",12286>();
      var10000[61] = (String)Constants.cs<"c",12287>();
      var10000[62] = (String)Constants.cs<"c",12288>();
      var10000[63] = (String)Constants.cs<"c",12289>();
      var10000[64] = (String)Constants.cs<"c",12290>();
      var10000[65] = (String)Constants.cs<"c",12291>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",12292>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",12293>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",21296>(), 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",12294>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21297>(), 0L);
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
                     j[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",12295>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",12296>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",12297>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",21298>(), 0L);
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
         if (var8 != 'K' && var8 != 's' && var8 != 'W' && var8 != 212) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",12298>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",12299>()))
            .append((String)Constants.cs<"c",12300>())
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
            (String)Constants.cs<"c",12301>() + (String)Constants.cs<"c",12302>() + var1 + (String)Constants.cs<"c",12303>() + var2.toString(), var5
         );
      }
   }
}
