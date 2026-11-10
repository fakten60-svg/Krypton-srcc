package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.ResponseInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 11 {
   private static final String 7;
   private static final long 0;
   private static final long 3;
   private final HttpClient 9;
   private long 6;
   private long 8;
   private final LinkedHashMap 2;
   private CompletableFuture 4;
   private CompletableFuture 9h;
   private 0Q 5;
   private volatile 3G 1;
   private static final long a = dev.krypton.d.a(-2636456096501854033L, -6791401590435559152L, MethodHandles.lookup().lookupClass()).a(53836108769165L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;
   private static final Object[] k = new Object[165];
   private static final String[] l = new String[165];

   public _1/* $VF was: 11*/(HttpClient var1, long var2) {
      var2 = a ^ var2;
      super();
      this.2 = new LinkedHashMap(b<"n">((int)Constants.ci<"c",229>(), (long)Constants.cl<"c",1678>() ^ var2), (float)Constants.cf<"c",9>(), true);
      d<"¥">(this, d<"î">((long)Constants.cl<"c",1679>(), var2), (long)Constants.cl<"c",1680>(), var2);
      this.9 = var1;
   }

   public 3G _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return d<"r">(this, (long)Constants.cl<"c",1681>(), var2);
   }

   public synchronized void _/* $VF was: 2*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/11.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/2H.1 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: dup
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1682 ]
      // 1c: lload 2
      // 1d: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: lconst_1
      // 23: ladd
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1683 ]
      // 27: lload 2
      // 28: invokedynamic ¥ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 0
      // 2e: iload 4
      // 30: ifeq 81
      // 33: aconst_null
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1684 ]
      // 37: lload 2
      // 38: invokedynamic ¥ (Ljava/lang/Object;Ldev/krypton/0Q;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: aload 0
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1685 ]
      // 41: lload 2
      // 42: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1686 ]
      // 4a: lload 2
      // 4b: invokedynamic ¥ (Ljava/lang/Object;Ldev/krypton/3G;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: aload 0
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1687 ]
      // 54: lload 2
      // 55: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ifnull 80
      // 5d: goto 64
      // 60: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 63: athrow
      // 64: aload 0
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1688 ]
      // 68: lload 2
      // 69: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: bipush 1
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1689 ]
      // 72: lload 2
      // 73: invokedynamic K (Ljava/lang/Object;ZJJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: pop
      // 79: goto 80
      // 7c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 7f: athrow
      // 80: aload 0
      // 81: iload 4
      // 83: ifeq c1
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1690 ]
      // 89: lload 2
      // 8a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ifnull b5
      // 92: goto 99
      // 95: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 98: athrow
      // 99: aload 0
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1691 ]
      // 9d: lload 2
      // 9e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: bipush 1
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1692 ]
      // a7: lload 2
      // a8: invokedynamic K (Ljava/lang/Object;ZJJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: pop
      // ae: goto b5
      // b1: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // b4: athrow
      // b5: aload 0
      // b6: aconst_null
      // b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1693 ]
      // ba: lload 2
      // bb: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: aload 0
      // c1: aconst_null
      // c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1694 ]
      // c5: lload 2
      // c6: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: return
   }

   public synchronized void _/* $VF was: 7*/(Object[] var1) {
      String var4 = (String)var1[1];
      long var2 = (Long)var1[2];
      String var6 = (String)var1[0];
      int var5 = (Integer)var1[3];
      var2 = a ^ var2;
      long var7 = (var2 ^ (long)Constants.cl<"c",1695>()) & (long)Constants.cl<"c",1696>();
      Object[] var10007 = new Object[]{null, var6, var4, (String)Constants.cs<"c",1569>(), (double)var5};
      var10007[0] = var7;
      d<"K">(this, var10007, (long)Constants.cl<"c",1697>(), var2);
   }

   public synchronized void _/* $VF was: 9*/(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 6
      // 016: pop
      // 017: getstatic dev/krypton/11.a J
      // 01a: lload 2
      // 01b: lxor
      // 01c: lstore 2
      // 01d: lload 2
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1698 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1699 ]
      // 026: land
      // 027: lstore 9
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1700 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1701 ]
      // 031: land
      // 032: lstore 11
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1702 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1703 ]
      // 03c: land
      // 03d: lstore 13
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1704 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1705 ]
      // 047: land
      // 048: lstore 15
      // 04a: pop2
      // 04b: invokestatic dev/krypton/2H.5 ()I
      // 04e: istore 17
      // 050: new dev/krypton/0Q
      // 053: dup
      // 054: aload 1
      // 055: bipush 1
      // 056: aaload
      // 057: checkcast java/lang/String
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1706 ]
      // 05d: lload 2
      // 05e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 1
      // 064: bipush 2
      // 065: aaload
      // 066: checkcast java/lang/String
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1707 ]
      // 06c: lload 2
      // 06d: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 1
      // 073: bipush 3
      // 074: aaload
      // 075: checkcast java/lang/String
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1708 ]
      // 07b: lload 2
      // 07c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: dload 6
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1709 ]
      // 086: lload 2
      // 087: invokedynamic ô (DJJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifeq 0b6
      // 08f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 41 ]
      // 092: dload 6
      // 094: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 42 ]
      // 097: dmul
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1710 ]
      // 09b: lload 2
      // 09c: invokedynamic ô (DJJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: l2d
      // 0a2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 43 ]
      // 0a5: ddiv
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1711 ]
      // 0a9: lload 2
      // 0aa: invokedynamic ô (DDJJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: goto 0b9
      // 0b2: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0b5: athrow
      // 0b6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 44 ]
      // 0b9: invokespecial dev/krypton/0Q.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;D)V
      // 0bc: astore 18
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1712 ]
      // 0c1: lload 2
      // 0c2: invokedynamic ô (JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: lstore 19
      // 0c9: aload 18
      // 0cb: aload 0
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1713 ]
      // 0cf: lload 2
      // 0d0: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/0Q; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1714 ]
      // 0d8: lload 2
      // 0d9: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: iload 17
      // 0e0: ifne 10d
      // 0e3: ifeq 111
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0ec: athrow
      // 0ed: lload 19
      // 0ef: iload 17
      // 0f1: ifne 128
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1715 ]
      // 0ff: lload 2
      // 100: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: lcmp
      // 106: goto 10d
      // 109: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 10c: athrow
      // 10d: ifge 111
      // 110: return
      // 111: aload 0
      // 112: dup
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1716 ]
      // 116: lload 2
      // 117: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: lconst_1
      // 11d: ladd
      // 11e: dup2_x1
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1717 ]
      // 122: lload 2
      // 123: invokedynamic ¥ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: lstore 21
      // 12a: aload 0
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1718 ]
      // 12e: lload 2
      // 12f: lcmp
      // 130: ifle 19e
      // 133: iload 17
      // 135: ifne 19e
      // 138: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 230 ]
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1719 ]
      // 13e: lload 2
      // 13f: lxor
      // 140: invokedynamic s (IJ)J bsm=dev/krypton/11.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1720 ]
      // 148: lload 2
      // 149: invokedynamic ¥ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 0
      // 14f: aload 18
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1721 ]
      // 154: lload 2
      // 155: invokedynamic ¥ (Ljava/lang/Object;Ldev/krypton/0Q;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 0
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1722 ]
      // 15e: lload 2
      // 15f: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1723 ]
      // 167: lload 2
      // 168: invokedynamic ¥ (Ljava/lang/Object;Ldev/krypton/3G;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: aload 0
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1724 ]
      // 171: lload 2
      // 172: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ifnull 19d
      // 17a: goto 181
      // 17d: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 180: athrow
      // 181: aload 0
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1725 ]
      // 185: lload 2
      // 186: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: bipush 1
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1726 ]
      // 18f: lload 2
      // 190: invokedynamic K (Ljava/lang/Object;ZJJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: pop
      // 196: goto 19d
      // 199: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 19c: athrow
      // 19d: aload 0
      // 19e: iload 17
      // 1a0: ifne 1be
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1727 ]
      // 1a6: lload 2
      // 1a7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ifnull 1d2
      // 1af: goto 1b6
      // 1b2: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: goto 1be
      // 1ba: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1bd: athrow
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1728 ]
      // 1c1: lload 2
      // 1c2: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: bipush 1
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1729 ]
      // 1cb: lload 2
      // 1cc: invokedynamic K (Ljava/lang/Object;ZJJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: pop
      // 1d2: aload 18
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1730 ]
      // 1d7: lload 2
      // 1d8: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: lload 2
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1731 ]
      // 1e1: lcmp
      // 1e2: ifgt 21b
      // 1e5: iload 17
      // 1e7: ifne 21b
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1732 ]
      // 1ed: lload 2
      // 1ee: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ifne 227
      // 1f6: goto 1fd
      // 1f9: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1fc: athrow
      // 1fd: aload 18
      // 1ff: iload 17
      // 201: ifne 241
      // 204: goto 20b
      // 207: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 20a: athrow
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1733 ]
      // 20e: lload 2
      // 20f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: goto 21b
      // 217: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 21a: athrow
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1734 ]
      // 21e: lload 2
      // 21f: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ifeq 22c
      // 227: return
      // 228: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 22b: athrow
      // 22c: aload 0
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1735 ]
      // 230: lload 2
      // 231: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: aload 18
      // 238: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1736 ]
      // 23b: lload 2
      // 23c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: checkcast dev/krypton/1_
      // 244: astore 23
      // 246: aload 23
      // 248: ifnull 292
      // 24b: lload 19
      // 24d: aload 23
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1737 ]
      // 252: lload 2
      // 253: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: lcmp
      // 259: ifge 292
      // 25c: goto 263
      // 25f: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 262: athrow
      // 263: aload 0
      // 264: aload 23
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1738 ]
      // 269: lload 2
      // 26a: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1739 ]
      // 272: lload 2
      // 273: invokedynamic ¥ (Ljava/lang/Object;Ldev/krypton/3G;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: aload 0
      // 279: aload 23
      // 27b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1740 ]
      // 27e: lload 2
      // 27f: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1741 ]
      // 287: lload 2
      // 288: invokedynamic ¥ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: return
      // 28e: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 291: athrow
      // 292: new java/lang/StringBuilder
      // 295: dup
      // 296: invokespecial java/lang/StringBuilder.<init> ()V
      // 299: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 231 ]
      // 29c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1742 ]
      // 29f: lload 2
      // 2a0: lxor
      // 2a1: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1743 ]
      // 2a9: lload 2
      // 2aa: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: aload 18
      // 2b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1744 ]
      // 2b4: lload 2
      // 2b5: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: lload 13
      // 2bc: dup2_x1
      // 2bd: pop2
      // 2be: bipush 2
      // 2bf: anewarray 4
      // 2c2: dup_x1
      // 2c3: swap
      // 2c4: bipush 1
      // 2c5: swap
      // 2c6: aastore
      // 2c7: dup_x2
      // 2c8: dup_x2
      // 2c9: pop
      // 2ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2cd: bipush 0
      // 2ce: swap
      // 2cf: aastore
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1745 ]
      // 2d3: lload 2
      // 2d4: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1746 ]
      // 2dc: lload 2
      // 2dd: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 232 ]
      // 2e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1747 ]
      // 2e8: lload 2
      // 2e9: lxor
      // 2ea: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1748 ]
      // 2f2: lload 2
      // 2f3: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: aload 18
      // 2fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1749 ]
      // 2fd: lload 2
      // 2fe: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: lload 13
      // 305: dup2_x1
      // 306: pop2
      // 307: bipush 2
      // 308: anewarray 4
      // 30b: dup_x1
      // 30c: swap
      // 30d: bipush 1
      // 30e: swap
      // 30f: aastore
      // 310: dup_x2
      // 311: dup_x2
      // 312: pop
      // 313: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 316: bipush 0
      // 317: swap
      // 318: aastore
      // 319: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1750 ]
      // 31c: lload 2
      // 31d: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1751 ]
      // 325: lload 2
      // 326: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1752 ]
      // 32e: lload 2
      // 32f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 334: astore 24
      // 336: aload 18
      // 338: iload 17
      // 33a: ifne 3c1
      // 33d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1753 ]
      // 340: lload 2
      // 341: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1754 ]
      // 349: lload 2
      // 34a: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: ifne 3bf
      // 352: goto 359
      // 355: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 358: athrow
      // 359: new java/lang/StringBuilder
      // 35c: dup
      // 35d: invokespecial java/lang/StringBuilder.<init> ()V
      // 360: aload 24
      // 362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1755 ]
      // 365: lload 2
      // 366: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 233 ]
      // 36e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1756 ]
      // 371: lload 2
      // 372: lxor
      // 373: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1757 ]
      // 37b: lload 2
      // 37c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: aload 18
      // 383: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1758 ]
      // 386: lload 2
      // 387: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: lload 13
      // 38e: dup2_x1
      // 38f: pop2
      // 390: bipush 2
      // 391: anewarray 4
      // 394: dup_x1
      // 395: swap
      // 396: bipush 1
      // 397: swap
      // 398: aastore
      // 399: dup_x2
      // 39a: dup_x2
      // 39b: pop
      // 39c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39f: bipush 0
      // 3a0: swap
      // 3a1: aastore
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1759 ]
      // 3a5: lload 2
      // 3a6: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1760 ]
      // 3ae: lload 2
      // 3af: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1761 ]
      // 3b7: lload 2
      // 3b8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: astore 24
      // 3bf: aload 18
      // 3c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1762 ]
      // 3c4: lload 2
      // 3c5: invokedynamic r (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 45 ]
      // 3cd: dcmpl
      // 3ce: ifle 418
      // 3d1: new java/lang/StringBuilder
      // 3d4: dup
      // 3d5: invokespecial java/lang/StringBuilder.<init> ()V
      // 3d8: aload 24
      // 3da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1763 ]
      // 3dd: lload 2
      // 3de: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 234 ]
      // 3e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1764 ]
      // 3e9: lload 2
      // 3ea: lxor
      // 3eb: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1765 ]
      // 3f3: lload 2
      // 3f4: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: aload 18
      // 3fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1766 ]
      // 3fe: lload 2
      // 3ff: invokedynamic r (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1767 ]
      // 407: lload 2
      // 408: invokedynamic K (Ljava/lang/Object;DJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1768 ]
      // 410: lload 2
      // 411: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: astore 24
      // 418: aload 24
      // 41a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1769 ]
      // 41d: lload 2
      // 41e: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/net/URI; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1770 ]
      // 426: lload 2
      // 427: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 235 ]
      // 42f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1771 ]
      // 432: lload 2
      // 433: lxor
      // 434: invokedynamic s (IJ)J bsm=dev/krypton/11.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1772 ]
      // 43c: lload 2
      // 43d: invokedynamic ô (JJJ)Ljava/time/Duration; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 442: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1773 ]
      // 445: lload 2
      // 446: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 236 ]
      // 44e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1774 ]
      // 451: lload 2
      // 452: lxor
      // 453: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 237 ]
      // 45b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1775 ]
      // 45e: lload 2
      // 45f: lxor
      // 460: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1776 ]
      // 468: lload 2
      // 469: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 238 ]
      // 471: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1777 ]
      // 474: lload 2
      // 475: lxor
      // 476: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 239 ]
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1778 ]
      // 481: lload 2
      // 482: lxor
      // 483: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1779 ]
      // 48b: lload 2
      // 48c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 491: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1780 ]
      // 494: lload 2
      // 495: invokedynamic K (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1781 ]
      // 49d: lload 2
      // 49e: invokedynamic K (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: astore 25
      // 4a5: aload 0
      // 4a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1782 ]
      // 4a9: lload 2
      // 4aa: invokedynamic r (Ljava/lang/Object;JJ)Ljava/net/http/HttpClient; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: aload 25
      // 4b1: invokedynamic apply ()Ljava/net/http/HttpResponse$BodyHandler; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/net/http/HttpResponse$ResponseInfo;)Ljava/net/http/HttpResponse$BodySubscriber;, dev/krypton/11.2 (Ljava/net/http/HttpResponse$ResponseInfo;)Ljava/net/http/HttpResponse$BodySubscriber;, (Ljava/net/http/HttpResponse$ResponseInfo;)Ljava/net/http/HttpResponse$BodySubscriber; ]
      // 4b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1783 ]
      // 4b9: lload 2
      // 4ba: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: astore 26
      // 4c1: aload 0
      // 4c2: aload 26
      // 4c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1784 ]
      // 4c7: lload 2
      // 4c8: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cd: aload 0
      // 4ce: aload 26
      // 4d0: aload 0
      // 4d1: aload 18
      // 4d3: lload 11
      // 4d5: lload 21
      // 4d7: invokedynamic apply (Ldev/krypton/11;Ldev/krypton/0Q;JJ)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/11.3 (Ldev/krypton/0Q;JJLjava/net/http/HttpResponse;)Ljava/util/concurrent/CompletionStage;, (Ljava/net/http/HttpResponse;)Ljava/util/concurrent/CompletionStage; ]
      // 4dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1785 ]
      // 4df: lload 2
      // 4e0: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: aload 0
      // 4e6: lload 15
      // 4e8: lload 21
      // 4ea: aload 18
      // 4ec: invokedynamic accept (Ldev/krypton/11;JJLdev/krypton/0Q;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, dev/krypton/11.9 (JJLdev/krypton/0Q;Ldev/krypton/3G;)V, (Ldev/krypton/3G;)V ]
      // 4f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1786 ]
      // 4f4: lload 2
      // 4f5: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: aload 0
      // 4fb: lload 9
      // 4fd: lload 21
      // 4ff: invokedynamic apply (Ldev/krypton/11;JJ)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/11.0 (JJLjava/lang/Throwable;)Ljava/lang/Void;, (Ljava/lang/Throwable;)Ljava/lang/Void; ]
      // 504: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1787 ]
      // 507: lload 2
      // 508: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1788 ]
      // 510: lload 2
      // 511: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 516: return
   }

   private CompletableFuture _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1057)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:350)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:99)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast dev/krypton/0Q
      // 007: astore 6
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Long
      // 019: invokevirtual java/lang/Long.longValue ()J
      // 01c: lstore 4
      // 01e: pop
      // 01f: getstatic dev/krypton/11.a J
      // 022: lload 4
      // 024: lxor
      // 025: lstore 4
      // 027: lload 4
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1789 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1790 ]
      // 031: land
      // 032: dup2
      // 033: bipush 32
      // 035: lushr
      // 036: l2i
      // 037: istore 7
      // 039: dup2
      // 03a: bipush 32
      // 03c: lshl
      // 03d: bipush 48
      // 03f: lushr
      // 040: l2i
      // 041: istore 8
      // 043: dup2
      // 044: bipush 48
      // 046: lshl
      // 047: bipush 48
      // 049: lushr
      // 04a: l2i
      // 04b: istore 9
      // 04d: pop2
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1791 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1792 ]
      // 056: land
      // 057: lstore 10
      // 059: pop2
      // 05a: new java/lang/StringBuilder
      // 05d: dup
      // 05e: invokespecial java/lang/StringBuilder.<init> ()V
      // 061: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 240 ]
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1793 ]
      // 067: lload 4
      // 069: lxor
      // 06a: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1794 ]
      // 072: lload 4
      // 074: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 6
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1795 ]
      // 07e: lload 4
      // 080: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: lload 10
      // 087: dup2_x1
      // 088: pop2
      // 089: bipush 2
      // 08a: anewarray 4
      // 08d: dup_x1
      // 08e: swap
      // 08f: bipush 1
      // 090: swap
      // 091: aastore
      // 092: dup_x2
      // 093: dup_x2
      // 094: pop
      // 095: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 098: bipush 0
      // 099: swap
      // 09a: aastore
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1796 ]
      // 09e: lload 4
      // 0a0: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1797 ]
      // 0a8: lload 4
      // 0aa: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 241 ]
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1798 ]
      // 0b5: lload 4
      // 0b7: lxor
      // 0b8: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1799 ]
      // 0c0: lload 4
      // 0c2: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: aload 6
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1800 ]
      // 0cc: lload 4
      // 0ce: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: lload 10
      // 0d5: dup2_x1
      // 0d6: pop2
      // 0d7: bipush 2
      // 0d8: anewarray 4
      // 0db: dup_x1
      // 0dc: swap
      // 0dd: bipush 1
      // 0de: swap
      // 0df: aastore
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 0
      // 0e7: swap
      // 0e8: aastore
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1801 ]
      // 0ec: lload 4
      // 0ee: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1802 ]
      // 0f6: lload 4
      // 0f8: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1803 ]
      // 100: lload 4
      // 102: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: astore 13
      // 109: invokestatic dev/krypton/2H.5 ()I
      // 10c: aload 13
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1804 ]
      // 111: lload 4
      // 113: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/net/URI; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1805 ]
      // 11b: lload 4
      // 11d: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 242 ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1806 ]
      // 128: lload 4
      // 12a: lxor
      // 12b: invokedynamic s (IJ)J bsm=dev/krypton/11.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1807 ]
      // 133: lload 4
      // 135: invokedynamic ô (JJJ)Ljava/time/Duration; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1808 ]
      // 13d: lload 4
      // 13f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 243 ]
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1809 ]
      // 14a: lload 4
      // 14c: lxor
      // 14d: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 244 ]
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1810 ]
      // 158: lload 4
      // 15a: lxor
      // 15b: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1811 ]
      // 163: lload 4
      // 165: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 245 ]
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1812 ]
      // 170: lload 4
      // 172: lxor
      // 173: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 246 ]
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1813 ]
      // 17e: lload 4
      // 180: lxor
      // 181: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1814 ]
      // 189: lload 4
      // 18b: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1815 ]
      // 193: lload 4
      // 195: invokedynamic K (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1816 ]
      // 19d: lload 4
      // 19f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: astore 14
      // 1a6: istore 12
      // 1a8: aload 0
      // 1a9: dup
      // 1aa: astore 16
      // 1ac: iload 12
      // 1ae: ifne 1e4
      // 1b1: monitorenter
      // 1b2: lload 2
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1817 ]
      // 1b6: lload 4
      // 1b8: lcmp
      // 1b9: iflt 1ce
      // 1bc: aload 0
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1818 ]
      // 1c0: lload 4
      // 1c2: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: lcmp
      // 1c8: ifeq 1e3
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1819 ]
      // 1ce: lload 4
      // 1d0: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1820 ]
      // 1d8: lload 4
      // 1da: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: aload 16
      // 1e1: monitorexit
      // 1e2: areturn
      // 1e3: aload 0
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1821 ]
      // 1e7: lload 4
      // 1e9: invokedynamic r (Ljava/lang/Object;JJ)Ljava/net/http/HttpClient; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: aload 14
      // 1f0: invokedynamic apply ()Ljava/net/http/HttpResponse$BodyHandler; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/net/http/HttpResponse$ResponseInfo;)Ljava/net/http/HttpResponse$BodySubscriber;, dev/krypton/11.2 (Ljava/net/http/HttpResponse$ResponseInfo;)Ljava/net/http/HttpResponse$BodySubscriber;, (Ljava/net/http/HttpResponse$ResponseInfo;)Ljava/net/http/HttpResponse$BodySubscriber; ]
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1822 ]
      // 1f8: lload 4
      // 1fa: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: astore 15
      // 201: aload 0
      // 202: aload 15
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1823 ]
      // 207: lload 4
      // 209: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: aload 16
      // 210: monitorexit
      // 211: goto 21c
      // 214: astore 17
      // 216: aload 16
      // 218: monitorexit
      // 219: aload 17
      // 21b: athrow
      // 21c: aload 15
      // 21e: iload 7
      // 220: aload 6
      // 222: iload 8
      // 224: i2s
      // 225: iload 9
      // 227: i2c
      // 228: invokedynamic apply (ILdev/krypton/0Q;SC)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/11.2 (ILdev/krypton/0Q;SCLjava/net/http/HttpResponse;)Ldev/krypton/3G;, (Ljava/net/http/HttpResponse;)Ldev/krypton/3G; ]
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1824 ]
      // 230: lload 4
      // 232: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: areturn
   }

   static 3G _/* $VF was: 3*/(Object[] param0) {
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
      // 004: checkcast dev/krypton/0Q
      // 007: astore 1
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 2
      // 012: pop
      // 013: getstatic dev/krypton/11.a J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: lload 2
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1825 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1826 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1827 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1828 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1829 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1830 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1831 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1832 ]
      // 043: land
      // 044: lstore 11
      // 046: pop2
      // 047: invokestatic dev/krypton/2H.5 ()I
      // 04a: istore 13
      // 04c: aload 1
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1833 ]
      // 050: lload 2
      // 051: invokedynamic r (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 46 ]
      // 059: dcmpg
      // 05a: ifgt 06b
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1834 ]
      // 060: lload 2
      // 061: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: areturn
      // 067: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 06a: athrow
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1835 ]
      // 06e: lload 2
      // 06f: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: astore 14
      // 076: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 47 ]
      // 079: dstore 15
      // 07b: aload 0
      // 07c: bipush 2
      // 07d: aaload
      // 07e: checkcast com/google/gson/JsonArray
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1836 ]
      // 084: lload 2
      // 085: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: astore 17
      // 08c: aload 17
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1837 ]
      // 091: lload 2
      // 092: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ifeq 38a
      // 09a: aload 17
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1838 ]
      // 09f: lload 2
      // 0a0: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: checkcast com/google/gson/JsonElement
      // 0a8: astore 18
      // 0aa: aload 18
      // 0ac: iload 13
      // 0ae: ifne 0cd
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1839 ]
      // 0b4: lload 2
      // 0b5: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ifne 0cb
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0c3: athrow
      // 0c4: goto 08c
      // 0c7: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0ca: athrow
      // 0cb: aload 18
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1840 ]
      // 0d0: lload 2
      // 0d1: invokedynamic K (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: astore 19
      // 0d8: aload 1
      // 0d9: iload 13
      // 0db: ifne 139
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1841 ]
      // 0e1: lload 2
      // 0e2: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: lload 9
      // 0e9: dup2_x1
      // 0ea: pop2
      // 0eb: aload 19
      // 0ed: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 247 ]
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1842 ]
      // 0f3: lload 2
      // 0f4: lxor
      // 0f5: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: bipush 4
      // 0fb: anewarray 4
      // 0fe: dup_x1
      // 0ff: swap
      // 100: bipush 3
      // 101: swap
      // 102: aastore
      // 103: dup_x1
      // 104: swap
      // 105: bipush 2
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 1
      // 10b: swap
      // 10c: aastore
      // 10d: dup_x2
      // 10e: dup_x2
      // 10f: pop
      // 110: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 113: bipush 0
      // 114: swap
      // 115: aastore
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1843 ]
      // 119: lload 2
      // 11a: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: lload 2
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1844 ]
      // 123: lcmp
      // 124: ifgt 185
      // 127: ifeq 183
      // 12a: goto 131
      // 12d: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 130: athrow
      // 131: aload 1
      // 132: goto 139
      // 135: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 138: athrow
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1845 ]
      // 13c: lload 2
      // 13d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 19
      // 144: lload 11
      // 146: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 248 ]
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1846 ]
      // 14c: lload 2
      // 14d: lxor
      // 14e: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: bipush 4
      // 154: anewarray 4
      // 157: dup_x1
      // 158: swap
      // 159: bipush 3
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x2
      // 15d: dup_x2
      // 15e: pop
      // 15f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 162: bipush 2
      // 163: swap
      // 164: aastore
      // 165: dup_x1
      // 166: swap
      // 167: bipush 1
      // 168: swap
      // 169: aastore
      // 16a: dup_x1
      // 16b: swap
      // 16c: bipush 0
      // 16d: swap
      // 16e: aastore
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1847 ]
      // 172: lload 2
      // 173: lcmp
      // 174: iflt 1a6
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1848 ]
      // 17a: lload 2
      // 17b: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ifne 190
      // 183: iload 13
      // 185: lload 2
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1849 ]
      // 189: lcmp
      // 18a: ifgt 097
      // 18d: ifeq 08c
      // 190: aload 19
      // 192: lload 7
      // 194: bipush 2
      // 195: anewarray 4
      // 198: dup_x2
      // 199: dup_x2
      // 19a: pop
      // 19b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19e: bipush 1
      // 19f: swap
      // 1a0: aastore
      // 1a1: dup_x1
      // 1a2: swap
      // 1a3: bipush 0
      // 1a4: swap
      // 1a5: aastore
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1850 ]
      // 1a9: lload 2
      // 1aa: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: astore 20
      // 1b1: aload 20
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1851 ]
      // 1b6: lload 2
      // 1b7: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1852 ]
      // 1bf: lload 2
      // 1c0: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1853 ]
      // 1c8: lload 2
      // 1c9: lcmp
      // 1ca: iflt 1d2
      // 1cd: ifeq 1dd
      // 1d0: iload 13
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1854 ]
      // 1d5: lload 2
      // 1d6: lcmp
      // 1d7: ifle 097
      // 1da: ifeq 08c
      // 1dd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 48 ]
      // 1e0: dstore 21
      // 1e2: aload 19
      // 1e4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 249 ]
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1855 ]
      // 1ea: lload 2
      // 1eb: lxor
      // 1ec: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1856 ]
      // 1f4: lload 2
      // 1f5: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: iload 13
      // 1fc: ifne 2ef
      // 1ff: ifeq 2dc
      // 202: goto 209
      // 205: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 208: athrow
      // 209: aload 19
      // 20b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 250 ]
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1857 ]
      // 211: lload 2
      // 212: lxor
      // 213: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1858 ]
      // 21b: lload 2
      // 21c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1859 ]
      // 224: lload 2
      // 225: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: iload 13
      // 22c: ifne 2ef
      // 22f: goto 236
      // 232: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 235: athrow
      // 236: ifne 2dc
      // 239: goto 240
      // 23c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 23f: athrow
      // 240: aload 19
      // 242: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 251 ]
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1860 ]
      // 248: lload 2
      // 249: lxor
      // 24a: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1861 ]
      // 252: lload 2
      // 253: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1862 ]
      // 25b: lload 2
      // 25c: invokedynamic K (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: dstore 23
      // 263: dload 23
      // 265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1863 ]
      // 268: lload 2
      // 269: lcmp
      // 26a: iflt 2b4
      // 26d: iload 13
      // 26f: ifne 2b4
      // 272: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1864 ]
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1865 ]
      // 278: lload 2
      // 279: lcmp
      // 27a: ifle 2aa
      // 27d: lload 2
      // 27e: invokedynamic ô (DJJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: ifne 29a
      // 286: goto 28d
      // 289: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 28c: athrow
      // 28d: iload 13
      // 28f: lload 2
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1866 ]
      // 293: lcmp
      // 294: ifge 097
      // 297: ifeq 08c
      // 29a: dload 23
      // 29c: aload 1
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1867 ]
      // 2a0: lload 2
      // 2a1: invokedynamic r (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: dsub
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1868 ]
      // 2aa: lload 2
      // 2ab: invokedynamic ô (DJJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: dstore 21
      // 2b2: dload 21
      // 2b4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 49 ]
      // 2b7: dcmpl
      // 2b8: lload 2
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1869 ]
      // 2bc: lcmp
      // 2bd: ifge 2ef
      // 2c0: iload 13
      // 2c2: ifne 2ef
      // 2c5: ifle 2dc
      // 2c8: goto 2cf
      // 2cb: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 2ce: athrow
      // 2cf: iload 13
      // 2d1: lload 2
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1870 ]
      // 2d5: lcmp
      // 2d6: ifgt 097
      // 2d9: ifeq 08c
      // 2dc: aload 1
      // 2dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1871 ]
      // 2e0: lload 2
      // 2e1: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1872 ]
      // 2e9: lload 2
      // 2ea: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: iload 13
      // 2f1: ifne 36d
      // 2f4: ifne 35c
      // 2f7: goto 2fe
      // 2fa: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 2fd: athrow
      // 2fe: aload 1
      // 2ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1873 ]
      // 302: lload 2
      // 303: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: aload 19
      // 30a: lload 5
      // 30c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 252 ]
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1874 ]
      // 312: lload 2
      // 313: lxor
      // 314: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: bipush 4
      // 31a: anewarray 4
      // 31d: dup_x1
      // 31e: swap
      // 31f: bipush 3
      // 320: swap
      // 321: aastore
      // 322: dup_x2
      // 323: dup_x2
      // 324: pop
      // 325: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 328: bipush 2
      // 329: swap
      // 32a: aastore
      // 32b: dup_x1
      // 32c: swap
      // 32d: bipush 1
      // 32e: swap
      // 32f: aastore
      // 330: dup_x1
      // 331: swap
      // 332: bipush 0
      // 333: swap
      // 334: aastore
      // 335: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1875 ]
      // 338: lload 2
      // 339: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: iload 13
      // 340: ifne 36d
      // 343: goto 34a
      // 346: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 349: athrow
      // 34a: ifeq 35c
      // 34d: goto 354
      // 350: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 353: athrow
      // 354: dload 21
      // 356: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 50 ]
      // 359: dsub
      // 35a: dstore 21
      // 35c: dload 21
      // 35e: iload 13
      // 360: ifne 376
      // 363: dload 15
      // 365: dcmpg
      // 366: goto 36d
      // 369: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 36c: athrow
      // 36d: ifge 378
      // 370: aload 20
      // 372: astore 14
      // 374: dload 21
      // 376: dstore 15
      // 378: goto 37d
      // 37b: astore 20
      // 37d: iload 13
      // 37f: lload 2
      // 380: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1876 ]
      // 383: lcmp
      // 384: ifgt 097
      // 387: ifeq 08c
      // 38a: aload 14
      // 38c: areturn
   }

   private static 3G _/* $VF was: 1*/(Object[] param0) {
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
      // 0b: pop
      // 0c: getstatic dev/krypton/11.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/2H.1 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast com/google/gson/JsonObject
      // 1d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 253 ]
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1877 ]
      // 23: lload 2
      // 24: lxor
      // 25: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1878 ]
      // 2d: lload 2
      // 2e: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: astore 5
      // 35: aload 5
      // 37: iload 4
      // 39: ifeq 48
      // 3c: ifnull 60
      // 3f: goto 46
      // 42: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 45: athrow
      // 46: aload 5
      // 48: iload 4
      // 4a: ifeq 72
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1879 ]
      // 50: lload 2
      // 51: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ifeq 70
      // 59: goto 60
      // 5c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 5f: athrow
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1880 ]
      // 63: lload 2
      // 64: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: goto 84
      // 6c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 6f: athrow
      // 70: aload 5
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1881 ]
      // 75: lload 2
      // 76: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1882 ]
      // 7e: lload 2
      // 7f: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: areturn
   }

   static boolean _/* $VF was: 6*/(Object[] param0) {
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
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast com/google/gson/JsonObject
      // 011: astore 4
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast dev/krypton/0Q
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic dev/krypton/11.a J
      // 01e: lload 1
      // 01f: lxor
      // 020: lstore 1
      // 021: lload 1
      // 022: dup2
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1883 ]
      // 026: lxor
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1884 ]
      // 02a: land
      // 02b: lstore 5
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1885 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1886 ]
      // 035: land
      // 036: lstore 7
      // 038: pop2
      // 039: invokestatic dev/krypton/2H.5 ()I
      // 03c: istore 9
      // 03e: aload 3
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1887 ]
      // 042: lload 1
      // 043: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: lload 5
      // 04a: dup2_x1
      // 04b: pop2
      // 04c: aload 4
      // 04e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 254 ]
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1888 ]
      // 054: lload 1
      // 055: lxor
      // 056: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: bipush 4
      // 05c: anewarray 4
      // 05f: dup_x1
      // 060: swap
      // 061: bipush 3
      // 062: swap
      // 063: aastore
      // 064: dup_x1
      // 065: swap
      // 066: bipush 2
      // 067: swap
      // 068: aastore
      // 069: dup_x1
      // 06a: swap
      // 06b: bipush 1
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x2
      // 06f: dup_x2
      // 070: pop
      // 071: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 074: bipush 0
      // 075: swap
      // 076: aastore
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1889 ]
      // 07a: lload 1
      // 07b: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: iload 9
      // 082: ifne 0f5
      // 085: ifeq 0ed
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 08e: athrow
      // 08f: aload 3
      // 090: lload 1
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1890 ]
      // 094: lcmp
      // 095: ifgt 0f7
      // 098: iload 9
      // 09a: ifne 0f7
      // 09d: goto 0a4
      // 0a0: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0a3: athrow
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1891 ]
      // 0a7: lload 1
      // 0a8: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: aload 4
      // 0af: lload 7
      // 0b1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 255 ]
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1892 ]
      // 0b7: lload 1
      // 0b8: lxor
      // 0b9: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: bipush 4
      // 0bf: anewarray 4
      // 0c2: dup_x1
      // 0c3: swap
      // 0c4: bipush 3
      // 0c5: swap
      // 0c6: aastore
      // 0c7: dup_x2
      // 0c8: dup_x2
      // 0c9: pop
      // 0ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cd: bipush 2
      // 0ce: swap
      // 0cf: aastore
      // 0d0: dup_x1
      // 0d1: swap
      // 0d2: bipush 1
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: bipush 0
      // 0d8: swap
      // 0d9: aastore
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1893 ]
      // 0dd: lload 1
      // 0de: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ifne 0f6
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0ec: athrow
      // 0ed: bipush 0
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0f4: athrow
      // 0f5: ireturn
      // 0f6: aload 3
      // 0f7: iload 9
      // 0f9: ifne 17f
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1894 ]
      // 0ff: lload 1
      // 100: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1895 ]
      // 108: lload 1
      // 109: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ifne 17e
      // 111: goto 118
      // 114: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 117: athrow
      // 118: aload 3
      // 119: lload 1
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1896 ]
      // 11d: lcmp
      // 11e: ifgt 17f
      // 121: iload 9
      // 123: ifne 17f
      // 126: goto 12d
      // 129: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 12c: athrow
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1897 ]
      // 130: lload 1
      // 131: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: lload 5
      // 138: dup2_x1
      // 139: pop2
      // 13a: aload 4
      // 13c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 256 ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1898 ]
      // 142: lload 1
      // 143: lxor
      // 144: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: bipush 4
      // 14a: anewarray 4
      // 14d: dup_x1
      // 14e: swap
      // 14f: bipush 3
      // 150: swap
      // 151: aastore
      // 152: dup_x1
      // 153: swap
      // 154: bipush 2
      // 155: swap
      // 156: aastore
      // 157: dup_x1
      // 158: swap
      // 159: bipush 1
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x2
      // 15d: dup_x2
      // 15e: pop
      // 15f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 162: bipush 0
      // 163: swap
      // 164: aastore
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1899 ]
      // 168: lload 1
      // 169: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ifne 17e
      // 171: goto 178
      // 174: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 177: athrow
      // 178: bipush 0
      // 179: ireturn
      // 17a: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 17d: athrow
      // 17e: aload 3
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1900 ]
      // 182: lload 1
      // 183: invokedynamic r (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 51 ]
      // 18b: dcmpl
      // 18c: iload 9
      // 18e: ifne 281
      // 191: ifle 280
      // 194: goto 19b
      // 197: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 19a: athrow
      // 19b: aload 4
      // 19d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 257 ]
      // 1a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1901 ]
      // 1a3: lload 1
      // 1a4: lxor
      // 1a5: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1902 ]
      // 1ad: lload 1
      // 1ae: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: iload 9
      // 1b5: ifne 210
      // 1b8: goto 1bf
      // 1bb: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1be: athrow
      // 1bf: ifeq 208
      // 1c2: goto 1c9
      // 1c5: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1c8: athrow
      // 1c9: aload 4
      // 1cb: iload 9
      // 1cd: ifne 229
      // 1d0: goto 1d7
      // 1d3: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1d6: athrow
      // 1d7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 258 ]
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1903 ]
      // 1dd: lload 1
      // 1de: lxor
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1904 ]
      // 1e2: lload 1
      // 1e3: lcmp
      // 1e4: iflt 21b
      // 1e7: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1905 ]
      // 1ef: lload 1
      // 1f0: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1906 ]
      // 1f8: lload 1
      // 1f9: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ifeq 211
      // 201: goto 208
      // 204: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 207: athrow
      // 208: bipush 0
      // 209: goto 210
      // 20c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 20f: athrow
      // 210: ireturn
      // 211: aload 4
      // 213: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 259 ]
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1907 ]
      // 219: lload 1
      // 21a: lxor
      // 21b: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1908 ]
      // 223: lload 1
      // 224: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1909 ]
      // 22c: lload 1
      // 22d: invokedynamic K (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: dstore 10
      // 234: dload 10
      // 236: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1910 ]
      // 239: lload 1
      // 23a: invokedynamic ô (DJJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: iload 9
      // 241: ifne 27f
      // 244: ifeq 27e
      // 247: goto 24e
      // 24a: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 24d: athrow
      // 24e: dload 10
      // 250: aload 3
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1911 ]
      // 254: lload 1
      // 255: invokedynamic r (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: dsub
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1912 ]
      // 25e: lload 1
      // 25f: invokedynamic ô (DJJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 52 ]
      // 267: dcmpl
      // 268: iload 9
      // 26a: ifne 281
      // 26d: goto 274
      // 270: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 273: athrow
      // 274: ifle 280
      // 277: goto 27e
      // 27a: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 27d: athrow
      // 27e: bipush 0
      // 27f: ireturn
      // 280: bipush 1
      // 281: ireturn
   }

   private static boolean _/* $VF was: 5*/(Object[] param0) {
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
      // 04: checkcast java/lang/String
      // 07: astore 5
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast com/google/gson/JsonObject
      // 0f: astore 4
      // 11: dup
      // 12: bipush 3
      // 13: aaload
      // 14: checkcast java/lang/String
      // 17: astore 3
      // 18: dup
      // 19: bipush 2
      // 1a: aaload
      // 1b: checkcast java/lang/Long
      // 1e: invokevirtual java/lang/Long.longValue ()J
      // 21: lstore 1
      // 22: pop
      // 23: getstatic dev/krypton/11.a J
      // 26: lload 1
      // 27: lxor
      // 28: lstore 1
      // 29: lload 1
      // 2a: dup2
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1913 ]
      // 2e: lxor
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1914 ]
      // 32: land
      // 33: lstore 6
      // 35: pop2
      // 36: invokestatic dev/krypton/2H.5 ()I
      // 39: istore 8
      // 3b: aload 4
      // 3d: iload 8
      // 3f: ifne 69
      // 42: aload 3
      // 43: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1915 ]
      // 46: lload 1
      // 47: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ifeq fd
      // 4f: goto 56
      // 52: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 55: athrow
      // 56: aload 4
      // 58: aload 3
      // 59: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1916 ]
      // 5c: lload 1
      // 5d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: goto 69
      // 65: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 68: athrow
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1917 ]
      // 6c: lload 1
      // 6d: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1918 ]
      // 75: lload 1
      // 76: lcmp
      // 77: iflt ea
      // 7a: iload 8
      // 7c: ifne ea
      // 7f: ifne fd
      // 82: goto 89
      // 85: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 88: athrow
      // 89: aload 5
      // 8b: lload 6
      // 8d: bipush 2
      // 8e: anewarray 4
      // 91: dup_x2
      // 92: dup_x2
      // 93: pop
      // 94: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 97: bipush 1
      // 98: swap
      // 99: aastore
      // 9a: dup_x1
      // 9b: swap
      // 9c: bipush 0
      // 9d: swap
      // 9e: aastore
      // 9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1919 ]
      // a2: lload 1
      // a3: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: aload 4
      // aa: aload 3
      // ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1920 ]
      // ae: lload 1
      // af: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1921 ]
      // b7: lload 1
      // b8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: lload 6
      // bf: bipush 2
      // c0: anewarray 4
      // c3: dup_x2
      // c4: dup_x2
      // c5: pop
      // c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c9: bipush 1
      // ca: swap
      // cb: aastore
      // cc: dup_x1
      // cd: swap
      // ce: bipush 0
      // cf: swap
      // d0: aastore
      // d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1922 ]
      // d4: lload 1
      // d5: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1923 ]
      // dd: lload 1
      // de: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: goto ea
      // e6: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // e9: athrow
      // ea: iload 8
      // ec: ifne fa
      // ef: ifeq fd
      // f2: goto f9
      // f5: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // f8: athrow
      // f9: bipush 1
      // fa: goto fe
      // fd: bipush 0
      // fe: ireturn
   }

   private static boolean _/* $VF was: 1*/(Object[] param0) {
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
      // 04: checkcast java/lang/String
      // 07: astore 1
      // 08: dup
      // 09: bipush 3
      // 0a: aaload
      // 0b: checkcast java/lang/String
      // 0e: astore 5
      // 10: dup
      // 11: bipush 0
      // 12: aaload
      // 13: checkcast java/lang/Long
      // 16: invokevirtual java/lang/Long.longValue ()J
      // 19: lstore 3
      // 1a: dup
      // 1b: bipush 2
      // 1c: aaload
      // 1d: checkcast com/google/gson/JsonObject
      // 20: astore 2
      // 21: pop
      // 22: getstatic dev/krypton/11.a J
      // 25: lload 3
      // 26: lxor
      // 27: lstore 3
      // 28: lload 3
      // 29: dup2
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1924 ]
      // 2d: lxor
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1925 ]
      // 31: land
      // 32: lstore 6
      // 34: pop2
      // 35: invokestatic dev/krypton/2H.1 ()I
      // 38: istore 8
      // 3a: aload 2
      // 3b: iload 8
      // 3d: ifeq 68
      // 40: aload 5
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1926 ]
      // 45: lload 3
      // 46: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ifeq fd
      // 4e: goto 55
      // 51: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 54: athrow
      // 55: aload 2
      // 56: aload 5
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1927 ]
      // 5b: lload 3
      // 5c: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: goto 68
      // 64: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 67: athrow
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1928 ]
      // 6b: lload 3
      // 6c: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: lload 3
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1929 ]
      // 75: lcmp
      // 76: ifgt ea
      // 79: iload 8
      // 7b: ifeq ea
      // 7e: ifne fd
      // 81: goto 88
      // 84: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 87: athrow
      // 88: lload 6
      // 8a: aload 1
      // 8b: bipush 2
      // 8c: anewarray 4
      // 8f: dup_x1
      // 90: swap
      // 91: bipush 1
      // 92: swap
      // 93: aastore
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 0
      // 9b: swap
      // 9c: aastore
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1930 ]
      // a0: lload 3
      // a1: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: aload 2
      // a7: aload 5
      // a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1931 ]
      // ac: lload 3
      // ad: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1932 ]
      // b5: lload 3
      // b6: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: lload 6
      // bd: dup2_x1
      // be: pop2
      // bf: bipush 2
      // c0: anewarray 4
      // c3: dup_x1
      // c4: swap
      // c5: bipush 1
      // c6: swap
      // c7: aastore
      // c8: dup_x2
      // c9: dup_x2
      // ca: pop
      // cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ce: bipush 0
      // cf: swap
      // d0: aastore
      // d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1933 ]
      // d4: lload 3
      // d5: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1934 ]
      // dd: lload 3
      // de: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: goto ea
      // e6: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // e9: athrow
      // ea: iload 8
      // ec: ifeq fa
      // ef: ifeq fd
      // f2: goto f9
      // f5: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // f8: athrow
      // f9: bipush 1
      // fa: goto fe
      // fd: bipush 0
      // fe: ireturn
   }

   private static boolean _/* $VF was: 7*/(Object[] param0) {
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
      // 004: checkcast java/lang/String
      // 007: astore 3
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 4
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast com/google/gson/JsonObject
      // 019: astore 2
      // 01a: dup
      // 01b: bipush 3
      // 01c: aaload
      // 01d: checkcast java/lang/String
      // 020: astore 1
      // 021: pop
      // 022: getstatic dev/krypton/11.a J
      // 025: lload 4
      // 027: lxor
      // 028: lstore 4
      // 02a: lload 4
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1935 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1936 ]
      // 034: land
      // 035: lstore 6
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1937 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1938 ]
      // 03f: land
      // 040: lstore 8
      // 042: pop2
      // 043: invokestatic dev/krypton/2H.5 ()I
      // 046: istore 10
      // 048: aload 2
      // 049: aload 1
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1939 ]
      // 04d: lload 4
      // 04f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: iload 10
      // 056: ifne 0a0
      // 059: ifeq 098
      // 05c: goto 063
      // 05f: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 062: athrow
      // 063: aload 2
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1940 ]
      // 067: lload 4
      // 069: lcmp
      // 06a: iflt 0ad
      // 06d: aload 1
      // 06e: iload 10
      // 070: ifne 0a3
      // 073: goto 07a
      // 076: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 079: athrow
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1941 ]
      // 07d: lload 4
      // 07f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1942 ]
      // 087: lload 4
      // 089: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ifeq 0a1
      // 091: goto 098
      // 094: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 097: athrow
      // 098: bipush 0
      // 099: goto 0a0
      // 09c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 09f: athrow
      // 0a0: ireturn
      // 0a1: aload 2
      // 0a2: aload 1
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1943 ]
      // 0a6: lload 4
      // 0a8: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1944 ]
      // 0b0: lload 4
      // 0b2: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: astore 11
      // 0b9: aload 3
      // 0ba: lload 6
      // 0bc: bipush 2
      // 0bd: anewarray 4
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c6: bipush 1
      // 0c7: swap
      // 0c8: aastore
      // 0c9: dup_x1
      // 0ca: swap
      // 0cb: bipush 0
      // 0cc: swap
      // 0cd: aastore
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1945 ]
      // 0d1: lload 4
      // 0d3: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 11
      // 0da: lload 6
      // 0dc: bipush 2
      // 0dd: anewarray 4
      // 0e0: dup_x2
      // 0e1: dup_x2
      // 0e2: pop
      // 0e3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e6: bipush 1
      // 0e7: swap
      // 0e8: aastore
      // 0e9: dup_x1
      // 0ea: swap
      // 0eb: bipush 0
      // 0ec: swap
      // 0ed: aastore
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1946 ]
      // 0f1: lload 4
      // 0f3: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1947 ]
      // 0fb: lload 4
      // 0fd: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: iload 10
      // 104: ifne 171
      // 107: ifne 170
      // 10a: goto 111
      // 10d: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 110: athrow
      // 111: lload 8
      // 113: aload 3
      // 114: bipush 2
      // 115: anewarray 4
      // 118: dup_x1
      // 119: swap
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x2
      // 11e: dup_x2
      // 11f: pop
      // 120: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 123: bipush 0
      // 124: swap
      // 125: aastore
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1948 ]
      // 129: lload 4
      // 12b: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: lload 8
      // 132: aload 11
      // 134: bipush 2
      // 135: anewarray 4
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 1
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1949 ]
      // 149: lload 4
      // 14b: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1950 ]
      // 153: lload 4
      // 155: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: iload 10
      // 15c: ifne 171
      // 15f: goto 166
      // 162: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 165: athrow
      // 166: ifeq 174
      // 169: goto 170
      // 16c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 16f: athrow
      // 170: bipush 1
      // 171: goto 175
      // 174: bipush 0
      // 175: ireturn
   }

   private static String _/* $VF was: 6*/(Object[] var0) {
      long var2 = (Long)var0[1];
      var2 = a ^ var2;
      return d<"K">(
         d<"K">(
            d<"K">(
               d<"K">(
                  d<"ô">((String)var0[0], d<"î">((long)Constants.cl<"c",1951>(), var2), (long)Constants.cl<"c",1952>(), var2),
                  d<"î">((long)Constants.cl<"c",1953>(), var2),
                  (long)Constants.cl<"c",1954>(),
                  var2
               ),
               (char)b<"n">((int)Constants.ci<"c",260>(), (long)Constants.cl<"c",1955>() ^ var2),
               (char)b<"n">((int)Constants.ci<"c",261>(), (long)Constants.cl<"c",1956>() ^ var2),
               (long)Constants.cl<"c",1957>(),
               var2
            ),
            a<"l">((int)Constants.ci<"c",262>(), (long)Constants.cl<"c",1958>() ^ var2),
            (String)Constants.cs<"c",1570>(),
            (long)Constants.cl<"c",1959>(),
            var2
         ),
         (long)Constants.cl<"c",1960>(),
         var2
      );
   }

   private static String _/* $VF was: 2*/(Object[] var0) {
      long var2 = (Long)var0[0];
      String var1 = (String)var0[1];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",1961>()) & (long)Constants.cl<"c",1962>();
      return d<"K">(
         d<"K">(
            d<"ô">(new Object[]{var1, var4}, (long)Constants.cl<"c",1963>(), var2),
            a<"l">((int)Constants.ci<"c",263>(), (long)Constants.cl<"c",1964>() ^ var2),
            (String)Constants.cs<"c",1571>(),
            (long)Constants.cl<"c",1965>(),
            var2
         ),
         (long)Constants.cl<"c",1966>(),
         var2
      );
   }

   private static String _/* $VF was: 0*/(Object[] param0) {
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
      // 0e: checkcast java/lang/String
      // 11: astore 1
      // 12: pop
      // 13: getstatic dev/krypton/11.a J
      // 16: lload 2
      // 17: lxor
      // 18: lstore 2
      // 19: lload 2
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1967 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1968 ]
      // 22: land
      // 23: lstore 4
      // 25: pop2
      // 26: invokestatic dev/krypton/2H.5 ()I
      // 29: istore 6
      // 2b: aload 1
      // 2c: lload 4
      // 2e: bipush 2
      // 2f: anewarray 4
      // 32: dup_x2
      // 33: dup_x2
      // 34: pop
      // 35: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38: bipush 1
      // 39: swap
      // 3a: aastore
      // 3b: dup_x1
      // 3c: swap
      // 3d: bipush 0
      // 3e: swap
      // 3f: aastore
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1969 ]
      // 43: lload 2
      // 44: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 264 ]
      // 4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1970 ]
      // 4f: lload 2
      // 50: lxor
      // 51: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/11.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1971 ]
      // 59: lload 2
      // 5a: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: astore 7
      // 61: aload 7
      // 63: iload 6
      // 65: ifne 7f
      // 68: arraylength
      // 69: ifne 7d
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 72: athrow
      // 73: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 1572 ]
      // 76: goto 8a
      // 79: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 7c: athrow
      // 7d: aload 7
      // 7f: bipush 0
      // 80: aaload
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1972 ]
      // 84: lload 2
      // 85: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: areturn
   }

   private static 2Q _/* $VF was: 4*/(Object[] var0) {
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",1973>()) & (long)Constants.cl<"c",1974>();
      long var6 = d<"K">(
         (Long)d<"K">(
            d<"K">(
               d<"K">(
                  d<"K">((HttpResponse)var0[1], (long)Constants.cl<"c",1975>(), var2),
                  a<"l">((int)Constants.ci<"c",265>(), (long)Constants.cl<"c",1976>() ^ var2),
                  (long)Constants.cl<"c",1977>(),
                  var2
               ),
               11::9,
               (long)Constants.cl<"c",1978>(),
               var2
            ),
            d<"ô">(d<"î">((long)Constants.cl<"c",1979>(), var2), (long)Constants.cl<"c",1980>(), var2),
            (long)Constants.cl<"c",1981>(),
            var2
         ),
         (long)Constants.cl<"c",1982>(),
         var2
      );
      return new 2Q(var6);
   }

   private static long _/* $VF was: 6*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Throwable
      // 07: astore 3
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 1
      // 12: pop
      // 13: getstatic dev/krypton/11.a J
      // 16: lload 1
      // 17: lxor
      // 18: lstore 1
      // 19: invokestatic dev/krypton/2H.5 ()I
      // 1c: istore 4
      // 1e: aload 3
      // 1f: astore 5
      // 21: aload 5
      // 23: instanceof java/util/concurrent/CompletionException
      // 26: ifne 51
      // 29: aload 5
      // 2b: iload 4
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1983 ]
      // 30: lload 1
      // 31: lcmp
      // 32: ifle 3a
      // 35: ifne 77
      // 38: iload 4
      // 3a: ifne 96
      // 3d: goto 44
      // 40: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 43: athrow
      // 44: instanceof java/util/concurrent/ExecutionException
      // 47: ifeq 8c
      // 4a: goto 51
      // 4d: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 50: athrow
      // 51: aload 5
      // 53: lload 1
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1984 ]
      // 57: lcmp
      // 58: ifgt 96
      // 5b: iload 4
      // 5d: ifne 96
      // 60: goto 67
      // 63: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 66: athrow
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1985 ]
      // 6a: lload 1
      // 6b: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: goto 77
      // 73: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 76: athrow
      // 77: ifnull 8c
      // 7a: aload 5
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1986 ]
      // 7f: lload 1
      // 80: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: astore 5
      // 87: iload 4
      // 89: ifeq 21
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1987 ]
      // 8f: lload 1
      // 90: lcmp
      // 91: iflt 87
      // 94: aload 5
      // 96: iload 4
      // 98: ifne b1
      // 9b: instanceof dev/krypton/2Q
      // 9e: ifeq c4
      // a1: goto a8
      // a4: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // a7: athrow
      // a8: aload 5
      // aa: goto b1
      // ad: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // b0: athrow
      // b1: checkcast dev/krypton/2Q
      // b4: astore 6
      // b6: aload 6
      // b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1988 ]
      // bb: lload 1
      // bc: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: goto cd
      // c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 1989 ]
      // c7: lload 1
      // c8: invokedynamic î (JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: lreturn
   }

   private static String _/* $VF was: 5*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = a ^ var1;
      return d<"ô">((String)var0[1], d<"î">((long)Constants.cl<"c",1990>(), var1), (long)Constants.cl<"c",1991>(), var1);
   }

   private static Long _/* $VF was: 9*/(long var0, String var2) {
      var0 = a ^ var0;

      try {
         return d<"ô">(
            d<"K">(
               d<"î">((long)Constants.cl<"c",1992>(), var0),
               d<"ô">(
                  d<"ô">(var2, (long)Constants.cl<"c",1993>(), var0),
                  1,
                  b<"n">((int)Constants.ci<"c",266>(), (long)Constants.cl<"c",1994>() ^ var0),
                  (long)Constants.cl<"c",1995>(),
                  var0
               ),
               (long)Constants.cl<"c",1996>(),
               var0
            ),
            (long)Constants.cl<"c",1997>(),
            var0
         );
      } catch (NumberFormatException var4) {
         return d<"ô">(d<"î">((long)Constants.cl<"c",1998>(), var0), (long)Constants.cl<"c",1999>(), var0);
      }
   }

   private static 3G _/* $VF was: 2*/(int param0, 0Q param1, short param2, char param3, HttpResponse param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 0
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
      // 017: getstatic dev/krypton/11.a J
      // 01a: lxor
      // 01b: lstore 5
      // 01d: lload 5
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2000 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2001 ]
      // 027: land
      // 028: lstore 7
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2002 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2003 ]
      // 032: land
      // 033: lstore 9
      // 035: pop2
      // 036: invokestatic dev/krypton/2H.1 ()I
      // 039: istore 11
      // 03b: aload 4
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2004 ]
      // 040: lload 5
      // 042: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: iload 11
      // 049: ifeq 095
      // 04c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 267 ]
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2005 ]
      // 052: lload 5
      // 054: lxor
      // 055: invokedynamic n (IJ)I bsm=dev/krypton/11.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: if_icmpne 089
      // 05d: goto 064
      // 060: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 063: athrow
      // 064: lload 7
      // 066: aload 4
      // 068: bipush 2
      // 069: anewarray 4
      // 06c: dup_x1
      // 06d: swap
      // 06e: bipush 1
      // 06f: swap
      // 070: aastore
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2006 ]
      // 07d: lload 5
      // 07f: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/2Q; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 088: athrow
      // 089: aload 4
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2007 ]
      // 08e: lload 5
      // 090: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 268 ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2008 ]
      // 09b: lload 5
      // 09d: lxor
      // 09e: invokedynamic n (IJ)I bsm=dev/krypton/11.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: if_icmpeq 0bc
      // 0a6: new dev/krypton/2Q
      // 0a9: dup
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2009 ]
      // 0ad: lload 5
      // 0af: invokedynamic î (JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: invokespecial dev/krypton/2Q.<init> (J)V
      // 0b7: athrow
      // 0b8: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0bb: athrow
      // 0bc: lload 9
      // 0be: aload 1
      // 0bf: new java/lang/String
      // 0c2: dup
      // 0c3: aload 4
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2010 ]
      // 0c8: lload 5
      // 0ca: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: checkcast [B
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2011 ]
      // 0d5: lload 5
      // 0d7: invokedynamic î (JJ)Ljava/nio/charset/Charset; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2012 ]
      // 0e2: lload 5
      // 0e4: invokedynamic ô (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2013 ]
      // 0ec: lload 5
      // 0ee: invokedynamic K (Ljava/lang/Object;JJ)Lcom/google/gson/JsonArray; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: bipush 3
      // 0f4: anewarray 4
      // 0f7: dup_x1
      // 0f8: swap
      // 0f9: bipush 2
      // 0fa: swap
      // 0fb: aastore
      // 0fc: dup_x1
      // 0fd: swap
      // 0fe: bipush 1
      // 0ff: swap
      // 100: aastore
      // 101: dup_x2
      // 102: dup_x2
      // 103: pop
      // 104: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 107: bipush 0
      // 108: swap
      // 109: aastore
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2014 ]
      // 10d: lload 5
      // 10f: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: areturn
   }

   private Void _/* $VF was: 0*/(long param1, long param3, Throwable param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1064)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:565)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/11.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2015 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2016 ]
      // 0f: land
      // 10: lstore 6
      // 12: pop2
      // 13: invokestatic dev/krypton/2H.5 ()I
      // 16: istore 8
      // 18: aload 0
      // 19: dup
      // 1a: astore 9
      // 1c: iload 8
      // 1e: ifne 9c
      // 21: monitorenter
      // 22: lload 1
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2017 ]
      // 26: lcmp
      // 27: ifgt 9a
      // 2a: lload 3
      // 2b: aload 0
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2018 ]
      // 2f: lload 1
      // 30: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: lcmp
      // 36: ifeq 3e
      // 39: aconst_null
      // 3a: aload 9
      // 3c: monitorexit
      // 3d: areturn
      // 3e: aload 0
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2019 ]
      // 42: lload 1
      // 43: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2020 ]
      // 4b: lload 1
      // 4c: invokedynamic ¥ (Ljava/lang/Object;Ldev/krypton/3G;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: aload 0
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2021 ]
      // 55: lload 1
      // 56: invokedynamic ô (JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: lload 6
      // 5d: aload 5
      // 5f: bipush 2
      // 60: anewarray 4
      // 63: dup_x1
      // 64: swap
      // 65: bipush 1
      // 66: swap
      // 67: aastore
      // 68: dup_x2
      // 69: dup_x2
      // 6a: pop
      // 6b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6e: bipush 0
      // 6f: swap
      // 70: aastore
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2022 ]
      // 74: lload 1
      // 75: invokedynamic ô (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ladd
      // 7b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2023 ]
      // 7e: lload 1
      // 7f: invokedynamic ¥ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 0
      // 85: aconst_null
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2024 ]
      // 89: lload 1
      // 8a: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: aload 0
      // 90: aconst_null
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2025 ]
      // 94: lload 1
      // 95: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: aload 9
      // 9c: monitorexit
      // 9d: goto a8
      // a0: astore 10
      // a2: aload 9
      // a4: monitorexit
      // a5: aload 10
      // a7: athrow
      // a8: aconst_null
      // a9: areturn
   }

   private void _/* $VF was: 9*/(long param1, long param3, 0Q param5, 3G param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/11.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: invokestatic dev/krypton/2H.1 ()I
      // 009: istore 7
      // 00b: aload 0
      // 00c: dup
      // 00d: astore 8
      // 00f: iload 7
      // 011: ifeq 031
      // 014: monitorenter
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2026 ]
      // 018: lload 1
      // 019: lcmp
      // 01a: iflt 02f
      // 01d: lload 3
      // 01e: aload 0
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2027 ]
      // 022: lload 1
      // 023: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: lcmp
      // 029: ifeq 030
      // 02c: aload 8
      // 02e: monitorexit
      // 02f: return
      // 030: aload 0
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2028 ]
      // 034: lload 1
      // 035: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2029 ]
      // 03d: lload 1
      // 03e: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: lload 1
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2030 ]
      // 047: lcmp
      // 048: ifgt 0bb
      // 04b: iload 7
      // 04d: ifeq 0bb
      // 050: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 269 ]
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2031 ]
      // 056: lload 1
      // 057: lxor
      // 058: invokedynamic n (IJ)I bsm=dev/krypton/11.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: if_icmplt 0a7
      // 060: goto 067
      // 063: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 066: athrow
      // 067: aload 0
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2032 ]
      // 06b: lload 1
      // 06c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: aload 0
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2033 ]
      // 075: lload 1
      // 076: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2034 ]
      // 07e: lload 1
      // 07f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2035 ]
      // 087: lload 1
      // 088: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2036 ]
      // 090: lload 1
      // 091: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2037 ]
      // 099: lload 1
      // 09a: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: pop
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0a6: athrow
      // 0a7: aload 6
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2038 ]
      // 0ac: lload 1
      // 0ad: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2039 ]
      // 0b5: lload 1
      // 0b6: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ifeq 0d8
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2040 ]
      // 0c1: lload 1
      // 0c2: invokedynamic ô (JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2041 ]
      // 0ca: lload 1
      // 0cb: invokedynamic î (JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ladd
      // 0d1: goto 0e5
      // 0d4: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0d7: athrow
      // 0d8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 270 ]
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2042 ]
      // 0de: lload 1
      // 0df: lxor
      // 0e0: invokedynamic s (IJ)J bsm=dev/krypton/11.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: lstore 9
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2043 ]
      // 0ea: lload 1
      // 0eb: lcmp
      // 0ec: ifle 174
      // 0ef: aload 0
      // 0f0: iload 7
      // 0f2: ifeq 173
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2044 ]
      // 0f8: lload 1
      // 0f9: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/LinkedHashMap; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 5
      // 100: new dev/krypton/1_
      // 103: dup
      // 104: aload 6
      // 106: lload 9
      // 108: invokespecial dev/krypton/1_.<init> (Ldev/krypton/3G;J)V
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2045 ]
      // 10e: lload 1
      // 10f: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: pop
      // 115: lload 1
      // 116: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2046 ]
      // 119: lcmp
      // 11a: ifgt 171
      // 11d: aload 5
      // 11f: aload 0
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2047 ]
      // 123: lload 1
      // 124: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/0Q; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2048 ]
      // 12c: lload 1
      // 12d: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ifeq 15b
      // 135: goto 13c
      // 138: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 13b: athrow
      // 13c: aload 0
      // 13d: aload 6
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2049 ]
      // 142: lload 1
      // 143: invokedynamic ¥ (Ljava/lang/Object;Ldev/krypton/3G;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 0
      // 149: lload 9
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2050 ]
      // 14e: lload 1
      // 14f: invokedynamic ¥ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: goto 15b
      // 157: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 15a: athrow
      // 15b: aload 0
      // 15c: aconst_null
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2051 ]
      // 160: lload 1
      // 161: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: aload 0
      // 167: aconst_null
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2052 ]
      // 16b: lload 1
      // 16c: invokedynamic ¥ (Ljava/lang/Object;Ljava/util/concurrent/CompletableFuture;JJ)V bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: aload 8
      // 173: monitorexit
      // 174: goto 17f
      // 177: astore 11
      // 179: aload 8
      // 17b: monitorexit
      // 17c: aload 11
      // 17e: athrow
      // 17f: return
   }

   private CompletionStage _/* $VF was: 3*/(0Q param1, long param2, long param4, HttpResponse param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/11.a J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: lload 2
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2053 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2054 ]
      // 00f: land
      // 010: lstore 7
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2055 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2056 ]
      // 01a: land
      // 01b: lstore 9
      // 01d: dup2
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2057 ]
      // 021: lxor
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2058 ]
      // 025: land
      // 026: lstore 11
      // 028: dup2
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2059 ]
      // 02c: lxor
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2060 ]
      // 030: land
      // 031: lstore 13
      // 033: pop2
      // 034: invokestatic dev/krypton/2H.5 ()I
      // 037: istore 15
      // 039: aload 6
      // 03b: iload 15
      // 03d: ifne 08f
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2061 ]
      // 043: lload 2
      // 044: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 271 ]
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2062 ]
      // 04f: lload 2
      // 050: lxor
      // 051: invokedynamic n (IJ)I bsm=dev/krypton/11.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: if_icmpne 08d
      // 059: goto 060
      // 05c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 05f: athrow
      // 060: lload 7
      // 062: aload 6
      // 064: bipush 2
      // 065: anewarray 4
      // 068: dup_x1
      // 069: swap
      // 06a: bipush 1
      // 06b: swap
      // 06c: aastore
      // 06d: dup_x2
      // 06e: dup_x2
      // 06f: pop
      // 070: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 073: bipush 0
      // 074: swap
      // 075: aastore
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2063 ]
      // 079: lload 2
      // 07a: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/2Q; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2064 ]
      // 082: lload 2
      // 083: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: areturn
      // 089: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 08c: athrow
      // 08d: aload 6
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2065 ]
      // 092: lload 2
      // 093: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2066 ]
      // 09b: lload 2
      // 09c: lcmp
      // 09d: ifle 0ce
      // 0a0: iload 15
      // 0a2: ifne 0ce
      // 0a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 272 ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2067 ]
      // 0ab: lload 2
      // 0ac: lxor
      // 0ad: invokedynamic n (IJ)I bsm=dev/krypton/11.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: if_icmpeq 0fc
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0bb: athrow
      // 0bc: aload 6
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2068 ]
      // 0c1: lload 2
      // 0c2: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: goto 0ce
      // 0ca: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0cd: athrow
      // 0ce: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 273 ]
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2069 ]
      // 0d4: lload 2
      // 0d5: lxor
      // 0d6: invokedynamic n (IJ)I bsm=dev/krypton/11.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: if_icmpeq 0fc
      // 0de: new dev/krypton/2Q
      // 0e1: dup
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2070 ]
      // 0e5: lload 2
      // 0e6: invokedynamic î (JJ)J bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: invokespecial dev/krypton/2Q.<init> (J)V
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2071 ]
      // 0f1: lload 2
      // 0f2: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: areturn
      // 0f8: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 0fb: athrow
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2072 ]
      // 0ff: lload 2
      // 100: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: astore 16
      // 107: aload 6
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2073 ]
      // 10c: lload 2
      // 10d: invokedynamic K (Ljava/lang/Object;JJ)I bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: iload 15
      // 114: lload 2
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2074 ]
      // 118: lcmp
      // 119: ifge 12c
      // 11c: ifne 1d9
      // 11f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 274 ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2075 ]
      // 125: lload 2
      // 126: lxor
      // 127: invokedynamic n (IJ)I bsm=dev/krypton/11.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: if_icmpne 1c5
      // 12f: goto 136
      // 132: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 135: athrow
      // 136: new java/lang/String
      // 139: dup
      // 13a: aload 6
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2076 ]
      // 13f: lload 2
      // 140: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: checkcast [B
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2077 ]
      // 14b: lload 2
      // 14c: invokedynamic î (JJ)Ljava/nio/charset/Charset; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2078 ]
      // 157: lload 2
      // 158: invokedynamic ô (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2079 ]
      // 160: lload 2
      // 161: invokedynamic K (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: astore 17
      // 168: aload 1
      // 169: aload 17
      // 16b: lload 9
      // 16d: bipush 3
      // 16e: anewarray 4
      // 171: dup_x2
      // 172: dup_x2
      // 173: pop
      // 174: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 177: bipush 2
      // 178: swap
      // 179: aastore
      // 17a: dup_x1
      // 17b: swap
      // 17c: bipush 1
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x1
      // 180: swap
      // 181: bipush 0
      // 182: swap
      // 183: aastore
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2080 ]
      // 187: lload 2
      // 188: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: lload 2
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2081 ]
      // 191: lcmp
      // 192: ifge 1d9
      // 195: iload 15
      // 197: ifne 1d9
      // 19a: ifeq 1c5
      // 19d: goto 1a4
      // 1a0: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1a3: athrow
      // 1a4: aload 17
      // 1a6: lload 13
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
      // 1b7: bipush 0
      // 1b8: swap
      // 1b9: aastore
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2082 ]
      // 1bd: lload 2
      // 1be: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: astore 16
      // 1c5: aload 16
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2083 ]
      // 1ca: lload 2
      // 1cb: invokedynamic K (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2084 ]
      // 1d3: lload 2
      // 1d4: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: iload 15
      // 1db: ifne 206
      // 1de: ifne 1f8
      // 1e1: goto 1e8
      // 1e4: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1e7: athrow
      // 1e8: aload 16
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2085 ]
      // 1ed: lload 2
      // 1ee: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: areturn
      // 1f4: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 1f7: athrow
      // 1f8: aload 1
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2086 ]
      // 1fc: lload 2
      // 1fd: invokedynamic r (Ljava/lang/Object;JJ)D bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 53 ]
      // 205: dcmpg
      // 206: ifgt 220
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2087 ]
      // 20c: lload 2
      // 20d: invokedynamic î (JJ)Ldev/krypton/3G; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2088 ]
      // 215: lload 2
      // 216: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: areturn
      // 21c: invokestatic dev/krypton/11.a (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
      // 21f: athrow
      // 220: aload 0
      // 221: aload 1
      // 222: lload 4
      // 224: lload 11
      // 226: bipush 3
      // 227: anewarray 4
      // 22a: dup_x2
      // 22b: dup_x2
      // 22c: pop
      // 22d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 230: bipush 2
      // 231: swap
      // 232: aastore
      // 233: dup_x2
      // 234: dup_x2
      // 235: pop
      // 236: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 239: bipush 1
      // 23a: swap
      // 23b: aastore
      // 23c: dup_x1
      // 23d: swap
      // 23e: bipush 0
      // 23f: swap
      // 240: aastore
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 2089 ]
      // 244: lload 2
      // 245: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/11.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: areturn
   }

   private static BodySubscriber _/* $VF was: 2*/(ResponseInfo var0) {
      return new 70();
   }

   static {
      a.b804821ee8d998c32.a.init(11.class, 194);
      long var31 = a ^ 10686735398599L;
      a();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[28];
      int var27 = 0;
      String var26 = "G\u0000¤\u0006j\u0002MM·Ý¬Dø8\u00ads÷`lZ|\u0090Ü\u009f\u0018Ð&Ê^sstÂ¦ÞXh¬D§Yd09&Ùx®\u0095XFyÈ\nÂ\u0087SÊÖ6ßx\u0082fù\u0097Ô±yÔä[Utm°¨\u0096¦±ªBg7\u001a\u009f s'Á;Ù\u0093\u008f1çQ\u0080öö¸¬´\u0004×\u0091±3T~8`\u0087*\u0081§Ûü\\Ö~k\tÀpÚ\n÷ù¾L\u0096\u0016\rÙë\\\u0010\u0010ï5\u0090$úåè\u0082bsÖ\u0080ï\u0095å² û\u0094\u0097Ôcs²Ð\"g\u0088Å40T$]\u009eÜ}ß\u0000\u0005©³U\u001a\u0010\u009d=®®@úö\u008fôÕ\u0080¡©±\rQ\u0094.-À\u0000\u0089æìI\u000f${\u0097Y°ë¯¦\u0006\u0004Í×\u009f>\u008aÏ\u0007í±\u009fd\u008fS\u0000B\u008eS¶Ô8Å¯Ë\u0090\u008b\u0007À%zk\u0012m+\u0018¢0\u008aWî\u0098\u0010ÆDa\u0084¶ðW\u0095 ¢:çs\u0014\u0092Yò \u0001í]\u0011£Häâ£¶§g9JÎa\u0096\u0000Ì®BÁiÓ*sX\"y\n!ª\u0010wj¢(\u0013\u0010Ñ®Wò¿\u000bÄJ\u0011p\u0018\u0088\u009ex\u009dµ\u0092\u009a§^:\u000eÅ\u0018Ï?\u009e¯àê\u0091\u008c\u0002/®\u0018\u0095jnÇ\u0011ÚI\nÈ3\u001aÛ|×Å\f\u000bþiµ«Ã(3 ÿ$\u000f\u009ar\u009fF\bK¬åèi,\u008cÔM\u008ag\u0099\u007fÎÎV+ëZHØ.St`\u0088â\rË\u008bóÓ\u0086vü=ó\rô\u0098\u0082b¥\täA.Lu`×Ö\u008dØ\u00049I²xf\u0096yFÙ°\u008c\u001e\u001a6\u0018F\u007f¨\\>\u000fßx1J¶¡R\u0005\u008eñ°Í\u0000äAÔ\u001e5É.\u008b^í!Y Ä³+\u00922\u008cý@¼´Î\u0003ÉïÎº\u0001¿È\u0010\u007f©y2\t¿t{·\u008a»Ñ\u000e\u007fkÙ(Ê\u00adÕQÚÚÜºì\u009cÓ|ÞA\u0006¤[¨.Àº£^p\u0098Q`\u000fgn\nw\u009ebtëðrBy ²îÙ\u0018¹ã*8\u001aD\nh¨i;sëuS½ßî\u0084·«[\u0003\u001eQ£Øõ \u008d\u001d\u0012·ª{üò.!\u0006´Vh9K{\u009cý{\u009dòm\u0099B¤k\u0091E\u0001K\u0084 ×LèÜÉ3'bÑc¹>H¢ß\f\u0000l?\u0004£M+¸ú\u0016j\u0000iª\u0082% ËÖ8\u000bÀÀ\u0019»ì0ú¾víÌb¾1 uÁ}ÕÅ¦Y\u0093\u0017^\u008d\u0006\u008f\u0018\u001f5±}à¹lÇvÉ\u0012\r\u008cÅ XòRç\u0006fÙ¬$ph5ªNä\u0082\u00ad×Âcè\u0010·cß\u008b°z¸s&ðÅã;þ«£\u0004eþ\u008c\u0003á{\u0095Éï[«\föÖÃÎmËw£¸\u001f\u0001¸Ú&¼¦\r\u001dF\u0007\u0012Úó(\u007f\u000e¿}\u008e\r$õ÷èpþ0\u008föSáDNýjç-¾üÙ\u0015\u007f\u0010ä>ÀþÙÏ\u008dfü4Ý³¬Ð\u009d³s \u0018±À\u0084å\u0014%\u000f=5t\u0019\u00826dFÜI<aBSØ\u0000µH\u008f»¦¯(YÎÏ«\u0012\u0004\u0083@\u009câßÜ\u0092ù¿\u0080hL\u0013âÇÃËàICld\u0004yú\u008eÃëÒ0¨¹D¶C\u0007\u0014\u0095\u0016/¡[¾~á\u001eK°Ê\u009e\u0001¨Ë³\u0004>\u0017\u0018W/I ¿´xÑ³ÌÆÐ\u007f)\u0095\u0088 Ã`é¯K\u001f¬Ò)ê1´Ú\u008d\u000bþë\u0095Ãh×ÎÕ\u0080Ä\u009e´\u009a¬+åËÀjD*{§\u001cæ36ú\u0088Ê9\u0086éÐ\u0099&*TXÄMfW$~\u0089ø}\u0012·×\u008bÙ¦\u008e\u007fb×á¿X¯\u0013t\u0013mT\u0081««[ë'\u0005ÜÂU\u009a£KKw\u000fÂyâê\n\u00923õªo_ý.ÅqiE\u0087¶ïå\u001d\u008fs\u009e\u0095 \u008c²¾\u0006bþá¢'ñ0¹R\u008fAA®ñÅ¸ÙãëÔW`\u0080\u0018\u009d\u0012³\u0083";
      int var28 = "G\u0000¤\u0006j\u0002MM·Ý¬Dø8\u00ads÷`lZ|\u0090Ü\u009f\u0018Ð&Ê^sstÂ¦ÞXh¬D§Yd09&Ùx®\u0095XFyÈ\nÂ\u0087SÊÖ6ßx\u0082fù\u0097Ô±yÔä[Utm°¨\u0096¦±ªBg7\u001a\u009f s'Á;Ù\u0093\u008f1çQ\u0080öö¸¬´\u0004×\u0091±3T~8`\u0087*\u0081§Ûü\\Ö~k\tÀpÚ\n÷ù¾L\u0096\u0016\rÙë\\\u0010\u0010ï5\u0090$úåè\u0082bsÖ\u0080ï\u0095å² û\u0094\u0097Ôcs²Ð\"g\u0088Å40T$]\u009eÜ}ß\u0000\u0005©³U\u001a\u0010\u009d=®®@úö\u008fôÕ\u0080¡©±\rQ\u0094.-À\u0000\u0089æìI\u000f${\u0097Y°ë¯¦\u0006\u0004Í×\u009f>\u008aÏ\u0007í±\u009fd\u008fS\u0000B\u008eS¶Ô8Å¯Ë\u0090\u008b\u0007À%zk\u0012m+\u0018¢0\u008aWî\u0098\u0010ÆDa\u0084¶ðW\u0095 ¢:çs\u0014\u0092Yò \u0001í]\u0011£Häâ£¶§g9JÎa\u0096\u0000Ì®BÁiÓ*sX\"y\n!ª\u0010wj¢(\u0013\u0010Ñ®Wò¿\u000bÄJ\u0011p\u0018\u0088\u009ex\u009dµ\u0092\u009a§^:\u000eÅ\u0018Ï?\u009e¯àê\u0091\u008c\u0002/®\u0018\u0095jnÇ\u0011ÚI\nÈ3\u001aÛ|×Å\f\u000bþiµ«Ã(3 ÿ$\u000f\u009ar\u009fF\bK¬åèi,\u008cÔM\u008ag\u0099\u007fÎÎV+ëZHØ.St`\u0088â\rË\u008bóÓ\u0086vü=ó\rô\u0098\u0082b¥\täA.Lu`×Ö\u008dØ\u00049I²xf\u0096yFÙ°\u008c\u001e\u001a6\u0018F\u007f¨\\>\u000fßx1J¶¡R\u0005\u008eñ°Í\u0000äAÔ\u001e5É.\u008b^í!Y Ä³+\u00922\u008cý@¼´Î\u0003ÉïÎº\u0001¿È\u0010\u007f©y2\t¿t{·\u008a»Ñ\u000e\u007fkÙ(Ê\u00adÕQÚÚÜºì\u009cÓ|ÞA\u0006¤[¨.Àº£^p\u0098Q`\u000fgn\nw\u009ebtëðrBy ²îÙ\u0018¹ã*8\u001aD\nh¨i;sëuS½ßî\u0084·«[\u0003\u001eQ£Øõ \u008d\u001d\u0012·ª{üò.!\u0006´Vh9K{\u009cý{\u009dòm\u0099B¤k\u0091E\u0001K\u0084 ×LèÜÉ3'bÑc¹>H¢ß\f\u0000l?\u0004£M+¸ú\u0016j\u0000iª\u0082% ËÖ8\u000bÀÀ\u0019»ì0ú¾víÌb¾1 uÁ}ÕÅ¦Y\u0093\u0017^\u008d\u0006\u008f\u0018\u001f5±}à¹lÇvÉ\u0012\r\u008cÅ XòRç\u0006fÙ¬$ph5ªNä\u0082\u00ad×Âcè\u0010·cß\u008b°z¸s&ðÅã;þ«£\u0004eþ\u008c\u0003á{\u0095Éï[«\föÖÃÎmËw£¸\u001f\u0001¸Ú&¼¦\r\u001dF\u0007\u0012Úó(\u007f\u000e¿}\u008e\r$õ÷èpþ0\u008föSáDNýjç-¾üÙ\u0015\u007f\u0010ä>ÀþÙÏ\u008dfü4Ý³¬Ð\u009d³s \u0018±À\u0084å\u0014%\u000f=5t\u0019\u00826dFÜI<aBSØ\u0000µH\u008f»¦¯(YÎÏ«\u0012\u0004\u0083@\u009câßÜ\u0092ù¿\u0080hL\u0013âÇÃËàICld\u0004yú\u008eÃëÒ0¨¹D¶C\u0007\u0014\u0095\u0016/¡[¾~á\u001eK°Ê\u009e\u0001¨Ë³\u0004>\u0017\u0018W/I ¿´xÑ³ÌÆÐ\u007f)\u0095\u0088 Ã`é¯K\u001f¬Ò)ê1´Ú\u008d\u000bþë\u0095Ãh×ÎÕ\u0080Ä\u009e´\u009a¬+åËÀjD*{§\u001cæ36ú\u0088Ê9\u0086éÐ\u0099&*TXÄMfW$~\u0089ø}\u0012·×\u008bÙ¦\u008e\u007fb×á¿X¯\u0013t\u0013mT\u0081««[ë'\u0005ÜÂU\u009a£KKw\u000fÂyâê\n\u00923õªo_ý.ÅqiE\u0087¶ïå\u001d\u008fs\u009e\u0095 \u008c²¾\u0006bþá¢'ñ0¹R\u008fAA®ñÅ¸ÙãëÔW`\u0080\u0018\u009d\u0012³\u0083"
         .length();
      char var25 = 24;
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var26.substring(++var36, var36 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var53;
                  if ((var36 += var25) >= var28) {
                     b = var29;
                     c = new String[28];
                     7 = a<"l">(4447, 8168707835073168800L ^ var31);
                     g = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[10];
                     int var14 = 0;
                     String var15 = "\u009e\u0084W´Î\u001c\u0019Ëi»µ° âèÚ£ßa\u007f\u0096\u009dZlíL\u0006ÚOt\u00ad&,\n\u0092ø\u0004åsZè9½ÖN=Q6\u008b\br\u0095o1\u0097´ÂtÌÓÞ\u0086ñ©";
                     int var16 = "\u009e\u0084W´Î\u001c\u0019Ëi»µ° âèÚ£ßa\u007f\u0096\u009dZlíL\u0006ÚOt\u00ad&,\n\u0092ø\u0004åsZè9½ÖN=Q6\u008b\br\u0095o1\u0097´ÂtÌÓÞ\u0086ñ©"
                        .length();
                     byte var13 = 0;

                     label63:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var57 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var63 = -1;

                        while (true) {
                           long var19 = var57;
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
                           long var68 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var40[var10001] = var68;
                                 if (var13 >= var16) {
                                    e = var17;
                                    f = new Integer[10];
                                    j = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[6];
                                    int var3 = 0;
                                    String var4 = "«@\u0005\u0091\u008b\nb.Ì\u0003\u001cN°[ÝÏ\u009bmt\u0004¼'ßûP\u0007D¶\u009dA¬2";
                                    int var5 = "«@\u0005\u0091\u008b\nb.Ì\u0003\u001cN°[ÝÏ\u009bmt\u0004¼'ßûP\u0007D¶\u009dA¬2".length();
                                    byte var2 = 0;

                                    label47:
                                    while (true) {
                                       int var49 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var49, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var49 = var3++;
                                       long var60 = (var7[0] & 255L) << 56
                                          | (var7[1] & 255L) << 48
                                          | (var7[2] & 255L) << 40
                                          | (var7[3] & 255L) << 32
                                          | (var7[4] & 255L) << 24
                                          | (var7[5] & 255L) << 16
                                          | (var7[6] & 255L) << 8
                                          | var7[7] & 255L;
                                       byte var66 = -1;

                                       while (true) {
                                          long var8 = var60;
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
                                          var68 = (var10[0] & 255L) << 56
                                             | (var10[1] & 255L) << 48
                                             | (var10[2] & 255L) << 40
                                             | (var10[3] & 255L) << 32
                                             | (var10[4] & 255L) << 24
                                             | (var10[5] & 255L) << 16
                                             | (var10[6] & 255L) << 8
                                             | var10[7] & 255L;
                                          switch (var66) {
                                             case 0:
                                                var42[var49] = var68;
                                                if (var2 >= var5) {
                                                   h = var6;
                                                   i = new Long[6];
                                                   0 = d<"K">(
                                                      d<"î">(4211721392750473346L, var31),
                                                      c<"s">(4973, 8622618092990989058L ^ var31),
                                                      4211316265323251066L,
                                                      var31
                                                   );
                                                   3 = d<"K">(
                                                      d<"î">(4212205871994462483L, var31),
                                                      c<"s">(28147, 5556709440477330840L ^ var31),
                                                      4211316265323251066L,
                                                      var31
                                                   );
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "ï¾!\u0011cÜ\u0085ôpX\r¨àÏ#Á";
                                                var5 = "ï¾!\u0011cÜ\u0085ôpX\r¨àÏ#Á".length();
                                                var2 = 0;
                                          }

                                          byte var51 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var49 = var3++;
                                          var60 = (var7[0] & 255L) << 56
                                             | (var7[1] & 255L) << 48
                                             | (var7[2] & 255L) << 40
                                             | (var7[3] & 255L) << 32
                                             | (var7[4] & 255L) << 24
                                             | (var7[5] & 255L) << 16
                                             | (var7[6] & 255L) << 8
                                             | var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var68;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "6¤R\u0015°sØb\u0015FÂ0S¢Ø\u0011";
                                 var16 = "6¤R\u0015°sØb\u0015FÂ0S¢Ø\u0011".length();
                                 var13 = 0;
                           }

                           byte var48 = var13;
                           var13 += 8;
                           var18 = var15.substring(var48, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var57 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var36);
                  break;
               default:
                  var29[var27++] = var53;
                  if ((var36 += var25) < var28) {
                     var25 = var26.charAt(var36);
                     continue label81;
                  }

                  var26 = "éû¾4¿SJñÍ\u001bÙ@\u0019×\u0090\fÁ+S+g\u009e¾}e\u0096L\r4«\u009e\u0081 séùeWýs_¶i5 \u0007,ÔH¦ëVQ¹äã\u0010\u00833x:°´Õ\u0000";
                  var28 = "éû¾4¿SJñÍ\u001bÙ@\u0019×\u0090\fÁ+S+g\u009e¾}e\u0096L\r4«\u009e\u0081 séùeWýs_¶i5 \u0007,ÔH¦ëVQ¹äã\u0010\u00833x:°´Õ\u0000".length();
                  var25 = ' ';
                  var36 = -1;
            }

            var37 = var26.substring(++var36, var36 + var25);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static native String a(byte[] var0);

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",2090>()) ^ (int)Constants.ci<"c",275>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",1573>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",1574>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",1575>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",1576>());
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
            (String)Constants.cs<"c",1577>() + (String)Constants.cs<"c",1578>() + var1 + (String)Constants.cs<"c",1579>() + var2.toString(), var5
         );
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",2091>()) ^ (int)Constants.ci<"c",276>();
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",1580>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",1581>()),
                  new IvParameterSpec(new byte[8])
               };
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",1582>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",277>()) << 24
            | (var10[5] & (int)Constants.ci<"c",278>()) << 16
            | (var10[6] & (int)Constants.ci<"c",279>()) << 8
            | var10[7] & (int)Constants.ci<"c",280>();
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
            (String)Constants.cs<"c",1583>() + (String)Constants.cs<"c",1584>() + var1 + (String)Constants.cs<"c",1585>() + var2.toString(), var5
         );
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",2092>()) ^ (int)Constants.ci<"c",281>();
      if (i[var3] == null) {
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
         long var5 = h[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",1586>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",1587>()),
                  new IvParameterSpec(new byte[8])
               };
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",1588>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",2093>()) << 56
            | (var10[1] & (long)Constants.cl<"c",2094>()) << 48
            | (var10[2] & (long)Constants.cl<"c",2095>()) << 40
            | (var10[3] & (long)Constants.cl<"c",2096>()) << 32
            | (var10[4] & (long)Constants.cl<"c",2097>()) << 24
            | (var10[5] & (long)Constants.cl<"c",2098>()) << 16
            | (var10[6] & (long)Constants.cl<"c",2099>()) << 8
            | var10[7] & (long)Constants.cl<"c",2100>();
         i[var3] = var15;
      }

      return i[var3];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",1589>() + (String)Constants.cs<"c",1590>() + var1 + (String)Constants.cs<"c",1591>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 7;
               case 1 -> 47;
               case 2 -> 58;
               case 3 -> 24;
               case 4 -> 16;
               case 5 -> 28;
               case 6 -> 3;
               case 7 -> 25;
               case 8 -> 63;
               case 9 -> 10;
               case 10 -> 60;
               case 11 -> 31;
               case 12 -> 34;
               case 13 -> 23;
               case 14 -> 53;
               case 15 -> 59;
               case 16 -> 21;
               case 17 -> 40;
               case 18 -> 62;
               case 19 -> 44;
               case 20 -> 9;
               case 21 -> 4;
               case 22 -> 50;
               case 23 -> 52;
               case 24 -> 14;
               case 25 -> 33;
               case 26 -> 8;
               case 27 -> 1;
               case 28 -> 12;
               case 29 -> 61;
               case 30 -> 27;
               case 31 -> 20;
               case 32 -> 26;
               case 33 -> 0;
               case 34 -> 45;
               case 35 -> 11;
               case 36 -> 57;
               case 37 -> 18;
               case 38 -> 41;
               case 39 -> 46;
               case 40 -> 49;
               case 41 -> 22;
               case 42 -> 54;
               case 43 -> 35;
               case 44 -> 56;
               case 45 -> 55;
               case 46 -> 42;
               case 47 -> 51;
               case 48 -> 13;
               case 49 -> 48;
               case 50 -> 32;
               case 51 -> 17;
               case 52 -> 37;
               case 53 -> 5;
               case 54 -> 38;
               case 55 -> 43;
               case 56 -> 36;
               case 57 -> 30;
               case 58 -> 6;
               case 59 -> 15;
               case 60 -> 29;
               case 61 -> 19;
               case 62 -> 2;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",1592>();
      var10000[1] = long.class;
      l[1] = (String)Constants.cs<"c",1593>();
      var10000[2] = (String)Constants.cs<"c",1594>();
      var10000[3] = (String)Constants.cs<"c",1595>();
      var10000[4] = (String)Constants.cs<"c",1596>();
      var10000[5] = (String)Constants.cs<"c",1597>();
      var10000[6] = (String)Constants.cs<"c",1598>();
      var10000[7] = (String)Constants.cs<"c",1599>();
      var10000[8] = (String)Constants.cs<"c",1600>();
      var10000[9] = (String)Constants.cs<"c",1601>();
      var10000[10] = (String)Constants.cs<"c",1602>();
      var10000[11] = int.class;
      l[11] = (String)Constants.cs<"c",1603>();
      var10000[12] = (String)Constants.cs<"c",1604>();
      var10000[13] = (String)Constants.cs<"c",1605>();
      var10000[14] = char.class;
      l[14] = (String)Constants.cs<"c",1606>();
      var10000[15] = (String)Constants.cs<"c",1607>();
      var10000[16] = (String)Constants.cs<"c",1608>();
      var10000[17] = (String)Constants.cs<"c",1609>();
      var10000[18] = (String)Constants.cs<"c",1610>();
      var10000[19] = (String)Constants.cs<"c",1611>();
      var10000[20] = (String)Constants.cs<"c",1612>();
      var10000[21] = boolean.class;
      l[21] = (String)Constants.cs<"c",1613>();
      var10000[22] = (String)Constants.cs<"c",1614>();
      var10000[23] = (String)Constants.cs<"c",1615>();
      var10000[24] = (String)Constants.cs<"c",1616>();
      var10000[25] = (String)Constants.cs<"c",1617>();
      var10000[26] = (String)Constants.cs<"c",1618>();
      var10000[27] = void.class;
      l[27] = (String)Constants.cs<"c",1619>();
      var10000[28] = (String)Constants.cs<"c",1620>();
      var10000[29] = (String)Constants.cs<"c",1621>();
      var10000[30] = (String)Constants.cs<"c",1622>();
      var10000[31] = double.class;
      l[31] = (String)Constants.cs<"c",1623>();
      var10000[32] = (String)Constants.cs<"c",1624>();
      var10000[33] = (String)Constants.cs<"c",1625>();
      var10000[34] = (String)Constants.cs<"c",1626>();
      var10000[35] = (String)Constants.cs<"c",1627>();
      var10000[36] = (String)Constants.cs<"c",1628>();
      var10000[37] = (String)Constants.cs<"c",1629>();
      var10000[38] = (String)Constants.cs<"c",1630>();
      var10000[39] = (String)Constants.cs<"c",1631>();
      var10000[40] = (String)Constants.cs<"c",1632>();
      var10000[41] = (String)Constants.cs<"c",1633>();
      var10000[42] = (String)Constants.cs<"c",1634>();
      var10000[43] = (String)Constants.cs<"c",1635>();
      var10000[44] = (String)Constants.cs<"c",1636>();
      var10000[45] = (String)Constants.cs<"c",1637>();
      var10000[46] = (String)Constants.cs<"c",1638>();
      var10000[47] = (String)Constants.cs<"c",1639>();
      var10000[48] = (String)Constants.cs<"c",1640>();
      var10000[49] = (String)Constants.cs<"c",1641>();
      var10000[50] = (String)Constants.cs<"c",1642>();
      var10000[51] = (String)Constants.cs<"c",1643>();
      var10000[52] = (String)Constants.cs<"c",1644>();
      var10000[53] = (String)Constants.cs<"c",1645>();
      var10000[54] = (String)Constants.cs<"c",1646>();
      var10000[55] = (String)Constants.cs<"c",1647>();
      var10000[56] = (String)Constants.cs<"c",1648>();
      var10000[57] = (String)Constants.cs<"c",1649>();
      var10000[58] = (String)Constants.cs<"c",1650>();
      var10000[59] = (String)Constants.cs<"c",1651>();
      var10000[60] = (String)Constants.cs<"c",1652>();
      var10000[61] = (String)Constants.cs<"c",1653>();
      var10000[62] = (String)Constants.cs<"c",1654>();
      var10000[63] = (String)Constants.cs<"c",1655>();
      var10000[64] = (String)Constants.cs<"c",1656>();
      var10000[65] = (String)Constants.cs<"c",1657>();
      var10000[66] = (String)Constants.cs<"c",1658>();
      var10000[67] = (String)Constants.cs<"c",1659>();
      var10000[68] = (String)Constants.cs<"c",1660>();
      var10000[69] = (String)Constants.cs<"c",1661>();
      var10000[70] = (String)Constants.cs<"c",1662>();
      var10000[71] = (String)Constants.cs<"c",1663>();
      var10000[72] = (String)Constants.cs<"c",1664>();
      var10000[73] = (String)Constants.cs<"c",1665>();
      var10000[74] = (String)Constants.cs<"c",1666>();
      var10000[75] = (String)Constants.cs<"c",1667>();
      var10000[76] = (String)Constants.cs<"c",1668>();
      var10000[77] = (String)Constants.cs<"c",1669>();
      var10000[78] = (String)Constants.cs<"c",1670>();
      var10000[79] = (String)Constants.cs<"c",1671>();
      var10000[80] = (String)Constants.cs<"c",1672>();
      var10000[81] = (String)Constants.cs<"c",1673>();
      var10000[82] = (String)Constants.cs<"c",1674>();
      var10000[83] = (String)Constants.cs<"c",1675>();
      var10000[84] = (String)Constants.cs<"c",1676>();
      var10000[85] = (String)Constants.cs<"c",1677>();
      var10000[86] = (String)Constants.cs<"c",1678>();
      var10000[87] = (String)Constants.cs<"c",1679>();
      var10000[88] = (String)Constants.cs<"c",1680>();
      var10000[89] = (String)Constants.cs<"c",1681>();
      var10000[90] = (String)Constants.cs<"c",1682>();
      var10000[91] = (String)Constants.cs<"c",1683>();
      var10000[92] = (String)Constants.cs<"c",1684>();
      var10000[93] = (String)Constants.cs<"c",1685>();
      var10000[94] = (String)Constants.cs<"c",1686>();
      var10000[95] = (String)Constants.cs<"c",1687>();
      var10000[96] = (String)Constants.cs<"c",1688>();
      var10000[97] = (String)Constants.cs<"c",1689>();
      var10000[98] = (String)Constants.cs<"c",1690>();
      var10000[99] = (String)Constants.cs<"c",1691>();
      var10000[100] = (String)Constants.cs<"c",1692>();
      var10000[101] = (String)Constants.cs<"c",1693>();
      var10000[102] = (String)Constants.cs<"c",1694>();
      var10000[103] = (String)Constants.cs<"c",1695>();
      var10000[104] = (String)Constants.cs<"c",1696>();
      var10000[105] = (String)Constants.cs<"c",1697>();
      var10000[106] = (String)Constants.cs<"c",1698>();
      var10000[107] = (String)Constants.cs<"c",1699>();
      var10000[108] = (String)Constants.cs<"c",1700>();
      var10000[109] = (String)Constants.cs<"c",1701>();
      var10000[110] = (String)Constants.cs<"c",1702>();
      var10000[111] = (String)Constants.cs<"c",1703>();
      var10000[112] = (String)Constants.cs<"c",1704>();
      var10000[113] = (String)Constants.cs<"c",1705>();
      var10000[114] = (String)Constants.cs<"c",1706>();
      var10000[115] = (String)Constants.cs<"c",1707>();
      var10000[116] = (String)Constants.cs<"c",1708>();
      var10000[117] = (String)Constants.cs<"c",1709>();
      var10000[118] = (String)Constants.cs<"c",1710>();
      var10000[119] = (String)Constants.cs<"c",1711>();
      var10000[120] = (String)Constants.cs<"c",1712>();
      var10000[121] = (String)Constants.cs<"c",1713>();
      var10000[122] = (String)Constants.cs<"c",1714>();
      var10000[123] = (String)Constants.cs<"c",1715>();
      var10000[124] = (String)Constants.cs<"c",1716>();
      var10000[125] = (String)Constants.cs<"c",1717>();
      var10000[126] = (String)Constants.cs<"c",1718>();
      var10000[127] = (String)Constants.cs<"c",1719>();
      var10000[128] = (String)Constants.cs<"c",1720>();
      var10000[129] = (String)Constants.cs<"c",1721>();
      var10000[130] = (String)Constants.cs<"c",1722>();
      var10000[131] = (String)Constants.cs<"c",1723>();
      var10000[132] = (String)Constants.cs<"c",1724>();
      var10000[133] = (String)Constants.cs<"c",1725>();
      var10000[134] = (String)Constants.cs<"c",1726>();
      var10000[135] = (String)Constants.cs<"c",1727>();
      var10000[136] = (String)Constants.cs<"c",1728>();
      var10000[137] = (String)Constants.cs<"c",1729>();
      var10000[138] = (String)Constants.cs<"c",1730>();
      var10000[139] = (String)Constants.cs<"c",1731>();
      var10000[140] = (String)Constants.cs<"c",1732>();
      var10000[141] = (String)Constants.cs<"c",1733>();
      var10000[142] = (String)Constants.cs<"c",1734>();
      var10000[143] = (String)Constants.cs<"c",1735>();
      var10000[144] = (String)Constants.cs<"c",1736>();
      var10000[145] = (String)Constants.cs<"c",1737>();
      var10000[146] = (String)Constants.cs<"c",1738>();
      var10000[147] = (String)Constants.cs<"c",1739>();
      var10000[148] = (String)Constants.cs<"c",1740>();
      var10000[149] = (String)Constants.cs<"c",1741>();
      var10000[150] = (String)Constants.cs<"c",1742>();
      var10000[151] = (String)Constants.cs<"c",1743>();
      var10000[152] = (String)Constants.cs<"c",1744>();
      var10000[153] = (String)Constants.cs<"c",1745>();
      var10000[154] = (String)Constants.cs<"c",1746>();
      var10000[155] = (String)Constants.cs<"c",1747>();
      var10000[156] = (String)Constants.cs<"c",1748>();
      var10000[157] = (String)Constants.cs<"c",1749>();
      var10000[158] = (String)Constants.cs<"c",1750>();
      var10000[159] = (String)Constants.cs<"c",1751>();
      var10000[160] = (String)Constants.cs<"c",1752>();
      var10000[161] = (String)Constants.cs<"c",1753>();
      var10000[162] = (String)Constants.cs<"c",1754>();
      var10000[163] = (String)Constants.cs<"c",1755>();
      var10000[164] = (String)Constants.cs<"c",1756>();
   }

   private static native Class b(long var0, long var2);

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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",1757>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",1758>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",2101>(), 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",1759>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2102>(), 0L);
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
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",1760>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",1761>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",1762>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",2103>(), 0L);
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
         if (var8 != 'r' && var8 != 165 && var8 != 238 && var8 != 242) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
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
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",1763>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",1764>()))
            .append((String)Constants.cs<"c",1765>())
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",1766>() + (String)Constants.cs<"c",1767>() + var1 + (String)Constants.cs<"c",1768>() + var2.toString(), var5
         );
      }
   }
}
