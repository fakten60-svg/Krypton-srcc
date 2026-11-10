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
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2818;

public class 62 extends 5u {
   private 4T 0U;
   private static final long 01;
   private static final long 00;
   private 4z 0O;
   private 4d 2;
   private final Set 6;
   private final Queue 1;
   private final Map 9;
   private final 2l 0S;
   private final 2l 3;
   private final 2l 4;
   private final 2l 04;
   private final 2l 03;
   private ExecutorService 0z;
   private boolean 8;
   private long 5;
   private String 8q;
   private String 8C;
   private class_1799 0A;
   private String 0g;
   private String 8_;
   private int 0n;
   private int 0Q;
   private int 85;
   private String 0;
   private String 0K;
   private static final long b = dev.krypton.d.a(271458523470831939L, 6819113361268439170L, MethodHandles.lookup().lookupClass()).a(40555704921581L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long[] o;
   private static final Long[] p;
   private static final Map q;
   private static final Object[] t = new Object[222];
   private static final String[] u = new String[222];

   public _2/* $VF was: 62*/(long var1) {
      var1 = b ^ var1;
      long var10001 = (var1 ^ (long)Constants.cl<"c",33357>()) & (long)Constants.cl<"c",33358>();
      int var3 = (int)(var10001 >>> 48);
      int var4 = (int)(var10001 << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      long var6 = (var1 ^ (long)Constants.cl<"c",33359>()) & (long)Constants.cl<"c",33360>();
      super(var6);
      this.6 = g<"f">((long)Constants.cl<"c",33361>(), var1);
      this.1 = new ConcurrentLinkedQueue();
      this.9 = new ConcurrentHashMap();
      this.0S = new 2l((short)var3, (char)var4, var5);
      this.3 = new 2l((short)var3, (char)var4, var5);
      this.4 = new 2l((short)var3, (char)var4, var5);
      this.04 = new 2l((short)var3, (char)var4, var5);
      this.03 = new 2l((short)var3, (char)var4, var5);
      g<"ê">(this, (boolean)c<"n">((int)Constants.ci<"c",3741>(), (long)Constants.cl<"c",33362>() ^ var1), (long)Constants.cl<"c",33363>(), var1);
      g<"ê">(this, e<"j">((int)Constants.ci<"c",3742>(), (long)Constants.cl<"c",33364>() ^ var1), (long)Constants.cl<"c",33365>(), var1);
      g<"ê">(this, (String)Constants.cs<"c",19588>(), (long)Constants.cl<"c",33366>(), var1);
      g<"ê">(this, (String)Constants.cs<"c",19589>(), (long)Constants.cl<"c",33367>(), var1);
      g<"ê">(this, g<"h">((long)Constants.cl<"c",33368>(), var1), (long)Constants.cl<"c",33369>(), var1);
      g<"ê">(this, c<"n">((int)Constants.ci<"c",3743>(), (long)Constants.cl<"c",33370>() ^ var1), (long)Constants.cl<"c",33371>(), var1);
      g<"ê">(this, (String)Constants.cs<"c",19590>(), (long)Constants.cl<"c",33372>(), var1);
      g<"ê">(this, (String)Constants.cs<"c",19591>(), (long)Constants.cl<"c",33373>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 0*/(1E param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/62.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33374 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33375 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33376 ]
      // 11: land
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 18: astore 6
      // 1a: aload 0
      // 1b: aload 6
      // 1d: ifnonnull 42
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33377 ]
      // 23: lload 2
      // 24: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33378 ]
      // 2c: lload 2
      // 2d: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: ifnonnull 41
      // 35: goto 3c
      // 38: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3b: athrow
      // 3c: return
      // 3d: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 40: athrow
      // 41: aload 0
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33379 ]
      // 45: lload 2
      // 46: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33380 ]
      // 4e: lload 2
      // 4f: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: aload 1
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33381 ]
      // 58: lload 2
      // 59: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_2672; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33382 ]
      // 61: lload 2
      // 62: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 1
      // 68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33383 ]
      // 6b: lload 2
      // 6c: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_2672; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33384 ]
      // 74: lload 2
      // 75: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33385 ]
      // 7d: lload 2
      // 7e: invokedynamic Ä (Ljava/lang/Object;IIJJ)Lnet/minecraft/class_2818; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: astore 7
      // 85: aload 0
      // 86: aload 7
      // 88: lload 4
      // 8a: bipush 2
      // 8b: anewarray 269
      // 8e: dup_x2
      // 8f: dup_x2
      // 90: pop
      // 91: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 94: bipush 1
      // 95: swap
      // 96: aastore
      // 97: dup_x1
      // 98: swap
      // 99: bipush 0
      // 9a: swap
      // 9b: aastore
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33386 ]
      // 9f: lload 2
      // a0: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: return
   }

   @3T
   public void _/* $VF was: 9*/(2K param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/62.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33387 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33388 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33389 ]
      // 11: land
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 18: astore 6
      // 1a: aload 0
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33390 ]
      // 1e: lload 2
      // 1f: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4z; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: lload 4
      // 26: bipush 1
      // 27: anewarray 269
      // 2a: dup_x2
      // 2b: dup_x2
      // 2c: pop
      // 2d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30: bipush 0
      // 31: swap
      // 32: aastore
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33391 ]
      // 36: lload 2
      // 37: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: astore 7
      // 3e: aload 7
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33392 ]
      // 43: lload 2
      // 44: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ifeq 51
      // 4c: return
      // 4d: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 50: athrow
      // 51: aload 1
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33393 ]
      // 55: lload 2
      // 56: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33394 ]
      // 5e: lload 2
      // 5f: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: astore 8
      // 66: aload 7
      // 68: aload 8
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33395 ]
      // 6d: lload 2
      // 6e: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ifeq cc
      // 76: aload 1
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33396 ]
      // 7a: lload 2
      // 7b: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33397 ]
      // 83: lload 2
      // 84: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: astore 9
      // 8b: aload 0
      // 8c: aload 6
      // 8e: ifnonnull b7
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33398 ]
      // 94: lload 2
      // 95: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: aload 9
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33399 ]
      // 9f: lload 2
      // a0: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: ifeq cc
      // a8: goto af
      // ab: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // ae: athrow
      // af: aload 0
      // b0: goto b7
      // b3: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // b6: athrow
      // b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33400 ]
      // ba: lload 2
      // bb: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: aload 9
      // c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33401 ]
      // c5: lload 2
      // c6: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: pop
      // cc: return
   }

   @3T
   public void _/* $VF was: 5*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/62.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33402 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33403 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33404 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33405 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33406 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 023: astore 8
      // 025: aload 0
      // 026: aload 8
      // 028: ifnonnull 04f
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33407 ]
      // 02e: lload 2
      // 02f: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33408 ]
      // 037: lload 2
      // 038: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ifnull 070
      // 040: goto 047
      // 043: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 046: athrow
      // 047: aload 0
      // 048: goto 04f
      // 04b: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04e: athrow
      // 04f: aload 8
      // 051: ifnonnull 076
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33409 ]
      // 057: lload 2
      // 058: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33410 ]
      // 060: lload 2
      // 061: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ifnonnull 075
      // 069: goto 070
      // 06c: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06f: athrow
      // 070: return
      // 071: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 074: athrow
      // 075: aload 0
      // 076: aload 8
      // 078: ifnonnull 0f5
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33411 ]
      // 07e: lload 2
      // 07f: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ifeq 0e2
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08d: athrow
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33412 ]
      // 091: lload 2
      // 092: invokedynamic f (JJ)J bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: aload 0
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33413 ]
      // 09b: lload 2
      // 09c: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: lsub
      // 0a2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3744 ]
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33414 ]
      // 0a8: lload 2
      // 0a9: lxor
      // 0aa: invokedynamic j (IJ)J bsm=dev/krypton/62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: lcmp
      // 0b0: ifle 0dd
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3745 ]
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33415 ]
      // 0c1: lload 2
      // 0c2: lxor
      // 0c3: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33416 ]
      // 0cb: lload 2
      // 0cc: invokedynamic ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: aload 8
      // 0d3: ifnull 0e2
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0dc: athrow
      // 0dd: return
      // 0de: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33417 ]
      // 0e6: lload 2
      // 0e7: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33418 ]
      // 0ef: lload 2
      // 0f0: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: checkcast net/minecraft/class_2338
      // 0f8: dup
      // 0f9: astore 9
      // 0fb: ifnull 1f9
      // 0fe: aload 0
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33419 ]
      // 102: lload 2
      // 103: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33420 ]
      // 10b: lload 2
      // 10c: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 9
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33421 ]
      // 116: lload 2
      // 117: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33422 ]
      // 11f: lload 2
      // 120: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: astore 10
      // 127: aload 0
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33423 ]
      // 12b: lload 2
      // 12c: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4z; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 8
      // 133: ifnonnull 195
      // 136: lload 4
      // 138: bipush 1
      // 139: anewarray 269
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33424 ]
      // 148: lload 2
      // 149: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 10
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33425 ]
      // 153: lload 2
      // 154: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ifne 16a
      // 15c: goto 163
      // 15f: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 162: athrow
      // 163: goto 0e2
      // 166: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 169: athrow
      // 16a: aload 0
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33426 ]
      // 16e: lload 2
      // 16f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 10
      // 176: bipush 0
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33427 ]
      // 17a: lload 2
      // 17b: invokedynamic f (IJJ)Ljava/lang/Integer; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: aload 8
      // 182: ifnonnull 1c2
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33428 ]
      // 188: lload 2
      // 189: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: goto 195
      // 191: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 194: athrow
      // 195: checkcast java/lang/Integer
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33429 ]
      // 19b: lload 2
      // 19c: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: bipush 3
      // 1a2: if_icmplt 1ac
      // 1a5: goto 0e2
      // 1a8: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ab: athrow
      // 1ac: aload 0
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33430 ]
      // 1b0: lload 2
      // 1b1: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: aload 10
      // 1b8: bipush 1
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33431 ]
      // 1bc: lload 2
      // 1bd: invokedynamic f (IJJ)Ljava/lang/Integer; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: invokedynamic apply ()Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Integer.sum (II)I, (Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/Integer; ]
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33432 ]
      // 1ca: lload 2
      // 1cb: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: pop
      // 1d1: aload 0
      // 1d2: aload 9
      // 1d4: aload 10
      // 1d6: lload 6
      // 1d8: bipush 3
      // 1d9: anewarray 269
      // 1dc: dup_x2
      // 1dd: dup_x2
      // 1de: pop
      // 1df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e2: bipush 2
      // 1e3: swap
      // 1e4: aastore
      // 1e5: dup_x1
      // 1e6: swap
      // 1e7: bipush 1
      // 1e8: swap
      // 1e9: aastore
      // 1ea: dup_x1
      // 1eb: swap
      // 1ec: bipush 0
      // 1ed: swap
      // 1ee: aastore
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33433 ]
      // 1f2: lload 2
      // 1f3: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: return
      // 1f9: return
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void _N/* $VF was: 8N*/(Object[] var1) {
      long var2 = (Long)var1[2];
      class_2248 var4 = (class_2248)var1[1];
      class_2338 var5 = (class_2338)var1[0];
      var2 = b ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",33434>()) & (long)Constants.cl<"c",33435>();
      0Z[] var8 = 7G.1();

      String var9;
      label36: {
         class_2248 var10000;
         label35: {
            label41: {
               try {
                  var10000 = var4;
                  if (var8 != null) {
                     break label35;
                  }

                  if (var4 != g<"h">((long)Constants.cl<"c",33436>(), var2)) {
                     break label41;
                  }
               } catch (2Q var12) {
                  throw a(var12);
               }

               var9 = g<"Ä">(this, new Object[]{var6, var5}, (long)Constants.cl<"c",33437>(), var2);
               if (var2 > (long)Constants.cl<"c",33438>()) {
                  return;
               }

               try {
                  if (var8 == null) {
                     break label36;
                  }
               } catch (2Q var11) {
                  throw a(var11);
               }
            }

            try {
               var10000 = var4;
            } catch (2Q var10) {
               throw a(var10);
            }
         }

         var9 = g<"Ä">(g<"Ä">(var10000, (long)Constants.cl<"c",33439>(), var2), (long)Constants.cl<"c",33440>(), var2);
      }

      g<"ê">(this, var9, (long)Constants.cl<"c",33441>(), var2);
      g<"ê">(
         this,
         g<"Ä">(
            g<"Ä">(
               g<"Ä">(
                  g<"Ä">(
                     g<"Ä">(
                        g<"Ä">(
                           g<"Ä">(
                              new StringBuilder(),
                              a<"h">((int)Constants.ci<"c",3746>(), (long)Constants.cl<"c",33442>() ^ var2),
                              (long)Constants.cl<"c",33443>(),
                              var2
                           ),
                           g<"Ä">(var5, (long)Constants.cl<"c",33444>(), var2),
                           (long)Constants.cl<"c",33445>(),
                           var2
                        ),
                        a<"h">((int)Constants.ci<"c",3747>(), (long)Constants.cl<"c",33446>() ^ var2),
                        (long)Constants.cl<"c",33447>(),
                        var2
                     ),
                     g<"Ä">(var5, (long)Constants.cl<"c",33448>(), var2),
                     (long)Constants.cl<"c",33449>(),
                     var2
                  ),
                  a<"h">((int)Constants.ci<"c",3748>(), (long)Constants.cl<"c",33450>() ^ var2),
                  (long)Constants.cl<"c",33451>(),
                  var2
               ),
               g<"Ä">(var5, (long)Constants.cl<"c",33452>(), var2),
               (long)Constants.cl<"c",33453>(),
               var2
            ),
            (long)Constants.cl<"c",33454>(),
            var2
         ),
         (long)Constants.cl<"c",33455>(),
         var2
      );
      g<"ê">(this, new class_1799(g<"Ä">(var4, (long)Constants.cl<"c",33456>(), var2)), (long)Constants.cl<"c",33457>(), var2);
      g<"ê">(this, (boolean)c<"n">((int)Constants.ci<"c",3749>(), (long)Constants.cl<"c",33458>() ^ var2), (long)Constants.cl<"c",33459>(), var2);
      g<"ê">(this, g<"f">((long)Constants.cl<"c",33460>(), var2), (long)Constants.cl<"c",33461>(), var2);
      g<"Ä">(
         g<"r">(g<"r">(this, (long)Constants.cl<"c",33462>(), var2), (long)Constants.cl<"c",33463>(), var2),
         g<"h">((long)Constants.cl<"c",33464>(), var2),
         (float)Constants.cf<"c",412>(),
         (float)Constants.cf<"c",413>(),
         (long)Constants.cl<"c",33465>(),
         var2
      );
   }

   @3T
   public void _/* $VF was: 4*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/62.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33466 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33467 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33468 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33469 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33470 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33471 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33472 ]
      // 027: land
      // 028: dup2
      // 029: bipush 16
      // 02b: lushr
      // 02c: lstore 8
      // 02e: dup2
      // 02f: bipush 48
      // 031: lshl
      // 032: bipush 48
      // 034: lushr
      // 035: l2i
      // 036: istore 10
      // 038: pop2
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33473 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33474 ]
      // 041: land
      // 042: lstore 11
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33475 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33476 ]
      // 04c: land
      // 04d: lstore 13
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33477 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33478 ]
      // 057: land
      // 058: lstore 15
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33479 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33480 ]
      // 062: land
      // 063: lstore 17
      // 065: dup2
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33481 ]
      // 069: lxor
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33482 ]
      // 06d: land
      // 06e: lstore 19
      // 070: dup2
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33483 ]
      // 074: lxor
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33484 ]
      // 078: land
      // 079: lstore 21
      // 07b: dup2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33485 ]
      // 07f: lxor
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33486 ]
      // 083: land
      // 084: lstore 23
      // 086: dup2
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33487 ]
      // 08a: lxor
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33488 ]
      // 08e: land
      // 08f: lstore 25
      // 091: dup2
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33489 ]
      // 095: lxor
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33490 ]
      // 099: land
      // 09a: lstore 27
      // 09c: dup2
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33491 ]
      // 0a0: lxor
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33492 ]
      // 0a4: land
      // 0a5: lstore 29
      // 0a7: dup2
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33493 ]
      // 0ab: lxor
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33494 ]
      // 0af: land
      // 0b0: lstore 31
      // 0b2: pop2
      // 0b3: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0b6: astore 33
      // 0b8: aload 0
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33495 ]
      // 0bc: lload 2
      // 0bd: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ifne 0ca
      // 0c5: return
      // 0c6: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c9: athrow
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33496 ]
      // 0cd: lload 2
      // 0ce: invokedynamic f (JJ)J bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 0
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33497 ]
      // 0d7: lload 2
      // 0d8: invokedynamic r (Ljava/lang/Object;JJ)J bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: lsub
      // 0de: lstore 34
      // 0e0: lload 34
      // 0e2: aload 33
      // 0e4: ifnonnull 11d
      // 0e7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3750 ]
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33498 ]
      // 0ed: lload 2
      // 0ee: lxor
      // 0ef: invokedynamic j (IJ)J bsm=dev/krypton/62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: lcmp
      // 0f5: ifle 11b
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fe: athrow
      // 0ff: aload 0
      // 100: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3751 ]
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33499 ]
      // 106: lload 2
      // 107: lxor
      // 108: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33500 ]
      // 110: lload 2
      // 111: invokedynamic ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: return
      // 117: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11a: athrow
      // 11b: lload 34
      // 11d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3752 ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33501 ]
      // 123: lload 2
      // 124: lxor
      // 125: invokedynamic j (IJ)J bsm=dev/krypton/62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: aload 33
      // 12c: ifnonnull 15e
      // 12f: lcmp
      // 130: ifge 148
      // 133: goto 13a
      // 136: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 139: athrow
      // 13a: lload 34
      // 13c: l2f
      // 13d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 414 ]
      // 140: fdiv
      // 141: fstore 36
      // 143: aload 33
      // 145: ifnull 187
      // 148: lload 34
      // 14a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3753 ]
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33502 ]
      // 150: lload 2
      // 151: lxor
      // 152: invokedynamic j (IJ)J bsm=dev/krypton/62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: goto 15e
      // 15a: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15d: athrow
      // 15e: lcmp
      // 15f: ifle 182
      // 162: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 415 ]
      // 165: lload 34
      // 167: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3754 ]
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33503 ]
      // 16d: lload 2
      // 16e: lxor
      // 16f: invokedynamic j (IJ)J bsm=dev/krypton/62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: lsub
      // 175: l2f
      // 176: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 416 ]
      // 179: fdiv
      // 17a: fsub
      // 17b: fstore 36
      // 17d: aload 33
      // 17f: ifnull 187
      // 182: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 417 ]
      // 185: fstore 36
      // 187: fload 36
      // 189: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 418 ]
      // 18c: fcmpg
      // 18d: ifgt 195
      // 190: return
      // 191: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 194: athrow
      // 195: aload 1
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33504 ]
      // 199: lload 2
      // 19a: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: astore 37
      // 1a1: aload 33
      // 1a3: aload 0
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33505 ]
      // 1a7: lload 2
      // 1a8: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33506 ]
      // 1b0: lload 2
      // 1b1: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33507 ]
      // 1b9: lload 2
      // 1ba: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: istore 38
      // 1c1: ifnonnull 355
      // 1c4: aload 0
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33508 ]
      // 1c8: lload 2
      // 1c9: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: aload 0
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33509 ]
      // 1d2: lload 2
      // 1d3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: if_acmpne 22e
      // 1db: goto 1e2
      // 1de: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e1: athrow
      // 1e2: aload 0
      // 1e3: aload 33
      // 1e5: ifnonnull 356
      // 1e8: goto 1ef
      // 1eb: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ee: athrow
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33510 ]
      // 1f2: lload 2
      // 1f3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: aload 0
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33511 ]
      // 1fc: lload 2
      // 1fd: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: if_acmpne 22e
      // 205: goto 20c
      // 208: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 20b: athrow
      // 20c: aload 0
      // 20d: aload 33
      // 20f: ifnonnull 39e
      // 212: goto 219
      // 215: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 218: athrow
      // 219: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33512 ]
      // 21c: lload 2
      // 21d: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: iload 38
      // 224: if_icmpeq 39d
      // 227: goto 22e
      // 22a: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 22d: athrow
      // 22e: aload 0
      // 22f: aload 0
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33513 ]
      // 233: lload 2
      // 234: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33514 ]
      // 23c: lload 2
      // 23d: invokedynamic ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: aload 0
      // 243: aload 0
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33515 ]
      // 247: lload 2
      // 248: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33516 ]
      // 250: lload 2
      // 251: invokedynamic ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: aload 0
      // 257: iload 38
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33517 ]
      // 25c: lload 2
      // 25d: invokedynamic ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: aload 0
      // 263: aload 0
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33518 ]
      // 267: lload 2
      // 268: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33519 ]
      // 270: lload 2
      // 271: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: aload 0
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33520 ]
      // 27a: lload 2
      // 27b: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33521 ]
      // 283: lload 2
      // 284: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: aload 0
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33522 ]
      // 28d: lload 2
      // 28e: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33523 ]
      // 296: lload 2
      // 297: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: aload 0
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33524 ]
      // 2a0: lload 2
      // 2a1: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33525 ]
      // 2a9: lload 2
      // 2aa: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33526 ]
      // 2b2: lload 2
      // 2b3: invokedynamic f (IIJJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33527 ]
      // 2bb: lload 2
      // 2bc: invokedynamic ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: aload 0
      // 2c2: iload 38
      // 2c4: bipush 4
      // 2c5: isub
      // 2c6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3755 ]
      // 2c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33528 ]
      // 2cc: lload 2
      // 2cd: lxor
      // 2ce: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aload 0
      // 2d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33529 ]
      // 2d7: lload 2
      // 2d8: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3756 ]
      // 2e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33530 ]
      // 2e3: lload 2
      // 2e4: lxor
      // 2e5: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: iadd
      // 2eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33531 ]
      // 2ee: lload 2
      // 2ef: invokedynamic f (IIJJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33532 ]
      // 2f7: lload 2
      // 2f8: invokedynamic f (IIJJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33533 ]
      // 300: lload 2
      // 301: invokedynamic ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: aload 0
      // 307: aload 0
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33534 ]
      // 30b: lload 2
      // 30c: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33535 ]
      // 314: lload 2
      // 315: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: aload 0
      // 31b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33536 ]
      // 31e: lload 2
      // 31f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: aload 0
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33537 ]
      // 328: lload 2
      // 329: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3757 ]
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33538 ]
      // 334: lload 2
      // 335: lxor
      // 336: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: isub
      // 33c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33539 ]
      // 33f: lload 2
      // 340: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33540 ]
      // 348: lload 2
      // 349: invokedynamic ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: goto 355
      // 351: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 354: athrow
      // 355: aload 0
      // 356: aload 0
      // 357: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33541 ]
      // 35a: lload 2
      // 35b: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33542 ]
      // 363: lload 2
      // 364: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: aload 0
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33543 ]
      // 36d: lload 2
      // 36e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: aload 0
      // 374: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33544 ]
      // 377: lload 2
      // 378: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3758 ]
      // 380: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33545 ]
      // 383: lload 2
      // 384: lxor
      // 385: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: isub
      // 38b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33546 ]
      // 38e: lload 2
      // 38f: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33547 ]
      // 397: lload 2
      // 398: invokedynamic ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: aload 0
      // 39e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33548 ]
      // 3a1: lload 2
      // 3a2: invokedynamic r (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: istore 39
      // 3a9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3759 ]
      // 3ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33549 ]
      // 3af: lload 2
      // 3b0: lxor
      // 3b1: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: istore 40
      // 3b8: aload 0
      // 3b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33550 ]
      // 3bc: lload 2
      // 3bd: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33551 ]
      // 3c5: lload 2
      // 3c6: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33552 ]
      // 3ce: lload 2
      // 3cf: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: istore 41
      // 3d6: aload 0
      // 3d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33553 ]
      // 3da: lload 2
      // 3db: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: lload 15
      // 3e2: bipush 1
      // 3e3: anewarray 269
      // 3e6: dup_x2
      // 3e7: dup_x2
      // 3e8: pop
      // 3e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ec: bipush 0
      // 3ed: swap
      // 3ee: aastore
      // 3ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33554 ]
      // 3f2: lload 2
      // 3f3: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: aload 33
      // 3fa: ifnonnull 449
      // 3fd: ifeq 444
      // 400: goto 407
      // 403: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 406: athrow
      // 407: aload 0
      // 408: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33555 ]
      // 40b: lload 2
      // 40c: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: lload 25
      // 413: iload 39
      // 415: iload 38
      // 417: bipush 3
      // 418: anewarray 269
      // 41b: dup_x1
      // 41c: swap
      // 41d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 420: bipush 2
      // 421: swap
      // 422: aastore
      // 423: dup_x1
      // 424: swap
      // 425: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 428: bipush 1
      // 429: swap
      // 42a: aastore
      // 42b: dup_x2
      // 42c: dup_x2
      // 42d: pop
      // 42e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 431: bipush 0
      // 432: swap
      // 433: aastore
      // 434: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33556 ]
      // 437: lload 2
      // 438: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: goto 44b
      // 440: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 443: athrow
      // 444: iload 38
      // 446: iload 39
      // 448: isub
      // 449: bipush 2
      // 44a: idiv
      // 44b: istore 42
      // 44d: aload 0
      // 44e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33557 ]
      // 451: lload 2
      // 452: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: aload 33
      // 459: ifnonnull 48f
      // 45c: lload 15
      // 45e: bipush 1
      // 45f: anewarray 269
      // 462: dup_x2
      // 463: dup_x2
      // 464: pop
      // 465: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 468: bipush 0
      // 469: swap
      // 46a: aastore
      // 46b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33558 ]
      // 46e: lload 2
      // 46f: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: ifeq 4be
      // 477: goto 47e
      // 47a: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 47d: athrow
      // 47e: aload 0
      // 47f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33559 ]
      // 482: lload 2
      // 483: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: goto 48f
      // 48b: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 48e: athrow
      // 48f: lload 21
      // 491: iload 40
      // 493: iload 41
      // 495: bipush 3
      // 496: anewarray 269
      // 499: dup_x1
      // 49a: swap
      // 49b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 49e: bipush 2
      // 49f: swap
      // 4a0: aastore
      // 4a1: dup_x1
      // 4a2: swap
      // 4a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4a6: bipush 1
      // 4a7: swap
      // 4a8: aastore
      // 4a9: dup_x2
      // 4aa: dup_x2
      // 4ab: pop
      // 4ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4af: bipush 0
      // 4b0: swap
      // 4b1: aastore
      // 4b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33560 ]
      // 4b5: lload 2
      // 4b6: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: goto 4cb
      // 4be: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3760 ]
      // 4c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33561 ]
      // 4c4: lload 2
      // 4c5: lxor
      // 4c6: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: istore 43
      // 4cd: aload 33
      // 4cf: bipush 0
      // 4d0: iload 42
      // 4d2: iload 38
      // 4d4: iload 39
      // 4d6: isub
      // 4d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33562 ]
      // 4da: lload 2
      // 4db: invokedynamic f (IIJJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33563 ]
      // 4e3: lload 2
      // 4e4: invokedynamic f (IIJJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: istore 42
      // 4eb: bipush 0
      // 4ec: iload 43
      // 4ee: iload 41
      // 4f0: iload 40
      // 4f2: isub
      // 4f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33564 ]
      // 4f6: lload 2
      // 4f7: invokedynamic f (IIJJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33565 ]
      // 4ff: lload 2
      // 500: invokedynamic f (IIJJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: istore 43
      // 507: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3761 ]
      // 50a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33566 ]
      // 50d: lload 2
      // 50e: lxor
      // 50f: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/62.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: iload 42
      // 516: lload 19
      // 518: iload 43
      // 51a: iload 39
      // 51c: iload 40
      // 51e: bipush 6
      // 520: anewarray 269
      // 523: dup_x1
      // 524: swap
      // 525: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 528: bipush 5
      // 529: swap
      // 52a: aastore
      // 52b: dup_x1
      // 52c: swap
      // 52d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 530: bipush 4
      // 531: swap
      // 532: aastore
      // 533: dup_x1
      // 534: swap
      // 535: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 538: bipush 3
      // 539: swap
      // 53a: aastore
      // 53b: dup_x2
      // 53c: dup_x2
      // 53d: pop
      // 53e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 541: bipush 2
      // 542: swap
      // 543: aastore
      // 544: dup_x1
      // 545: swap
      // 546: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 549: bipush 1
      // 54a: swap
      // 54b: aastore
      // 54c: dup_x1
      // 54d: swap
      // 54e: bipush 0
      // 54f: swap
      // 550: aastore
      // 551: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33567 ]
      // 554: lload 2
      // 555: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: fload 36
      // 55c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 419 ]
      // 55f: fmul
      // 560: f2i
      // 561: istore 44
      // 563: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33568 ]
      // 566: lload 2
      // 567: invokedynamic h (JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56c: istore 45
      // 56e: lload 31
      // 570: bipush 1
      // 571: anewarray 269
      // 574: dup_x2
      // 575: dup_x2
      // 576: pop
      // 577: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 57a: bipush 0
      // 57b: swap
      // 57c: aastore
      // 57d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33569 ]
      // 580: lload 2
      // 581: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 586: aload 0
      // 587: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33570 ]
      // 58a: lload 2
      // 58b: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 590: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33571 ]
      // 593: lload 2
      // 594: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 599: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33572 ]
      // 59c: lload 2
      // 59d: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: i2d
      // 5a3: dstore 46
      // 5a5: aload 0
      // 5a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33573 ]
      // 5a9: lload 2
      // 5aa: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5af: lload 17
      // 5b1: bipush 1
      // 5b2: anewarray 269
      // 5b5: dup_x2
      // 5b6: dup_x2
      // 5b7: pop
      // 5b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5bb: bipush 0
      // 5bc: swap
      // 5bd: aastore
      // 5be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33574 ]
      // 5c1: lload 2
      // 5c2: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c7: astore 48
      // 5c9: iload 42
      // 5cb: i2d
      // 5cc: dload 46
      // 5ce: dmul
      // 5cf: lload 27
      // 5d1: dup2_x2
      // 5d2: pop2
      // 5d3: iload 43
      // 5d5: i2d
      // 5d6: dload 46
      // 5d8: dmul
      // 5d9: iload 42
      // 5db: iload 39
      // 5dd: iadd
      // 5de: i2d
      // 5df: dload 46
      // 5e1: dmul
      // 5e2: iload 43
      // 5e4: iload 40
      // 5e6: iadd
      // 5e7: i2d
      // 5e8: dload 46
      // 5ea: dmul
      // 5eb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2103 ]
      // 5ee: dload 46
      // 5f0: dmul
      // 5f1: lload 23
      // 5f3: bipush 1
      // 5f4: anewarray 269
      // 5f7: dup_x2
      // 5f8: dup_x2
      // 5f9: pop
      // 5fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5fd: bipush 0
      // 5fe: swap
      // 5ff: aastore
      // 600: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33575 ]
      // 603: lload 2
      // 604: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: fload 36
      // 60b: f2d
      // 60c: bipush 8
      // 60e: anewarray 269
      // 611: dup_x2
      // 612: dup_x2
      // 613: pop
      // 614: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 617: bipush 7
      // 619: swap
      // 61a: aastore
      // 61b: dup_x1
      // 61c: swap
      // 61d: bipush 6
      // 61f: swap
      // 620: aastore
      // 621: dup_x2
      // 622: dup_x2
      // 623: pop
      // 624: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 627: bipush 5
      // 628: swap
      // 629: aastore
      // 62a: dup_x2
      // 62b: dup_x2
      // 62c: pop
      // 62d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 630: bipush 4
      // 631: swap
      // 632: aastore
      // 633: dup_x2
      // 634: dup_x2
      // 635: pop
      // 636: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 639: bipush 3
      // 63a: swap
      // 63b: aastore
      // 63c: dup_x2
      // 63d: dup_x2
      // 63e: pop
      // 63f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 642: bipush 2
      // 643: swap
      // 644: aastore
      // 645: dup_x2
      // 646: dup_x2
      // 647: pop
      // 648: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 64b: bipush 1
      // 64c: swap
      // 64d: aastore
      // 64e: dup_x2
      // 64f: dup_x2
      // 650: pop
      // 651: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 654: bipush 0
      // 655: swap
      // 656: aastore
      // 657: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33576 ]
      // 65a: lload 2
      // 65b: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 660: aload 0
      // 661: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33577 ]
      // 664: lload 2
      // 665: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66a: aload 48
      // 66c: lload 11
      // 66e: bipush 2
      // 66f: anewarray 269
      // 672: dup_x2
      // 673: dup_x2
      // 674: pop
      // 675: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 678: bipush 1
      // 679: swap
      // 67a: aastore
      // 67b: dup_x1
      // 67c: swap
      // 67d: bipush 0
      // 67e: swap
      // 67f: aastore
      // 680: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33578 ]
      // 683: lload 2
      // 684: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 689: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 420 ]
      // 68c: fload 36
      // 68e: fmul
      // 68f: f2i
      // 690: lload 13
      // 692: dup2_x1
      // 693: pop2
      // 694: bipush 2
      // 695: anewarray 269
      // 698: dup_x1
      // 699: swap
      // 69a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 69d: bipush 1
      // 69e: swap
      // 69f: aastore
      // 6a0: dup_x2
      // 6a1: dup_x2
      // 6a2: pop
      // 6a3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a6: bipush 0
      // 6a7: swap
      // 6a8: aastore
      // 6a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33579 ]
      // 6ac: lload 2
      // 6ad: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b2: iload 42
      // 6b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3762 ]
      // 6b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33580 ]
      // 6ba: lload 2
      // 6bb: lxor
      // 6bc: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c1: iadd
      // 6c2: i2d
      // 6c3: dload 46
      // 6c5: dmul
      // 6c6: iload 43
      // 6c8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3763 ]
      // 6cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33581 ]
      // 6ce: lload 2
      // 6cf: lxor
      // 6d0: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d5: iadd
      // 6d6: i2d
      // 6d7: dload 46
      // 6d9: dmul
      // 6da: lload 8
      // 6dc: dup2_x2
      // 6dd: pop2
      // 6de: iload 42
      // 6e0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3764 ]
      // 6e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33582 ]
      // 6e6: lload 2
      // 6e7: lxor
      // 6e8: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ed: iadd
      // 6ee: i2d
      // 6ef: dload 46
      // 6f1: dmul
      // 6f2: iload 43
      // 6f4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3765 ]
      // 6f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33583 ]
      // 6fa: lload 2
      // 6fb: lxor
      // 6fc: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 701: iadd
      // 702: i2d
      // 703: dload 46
      // 705: dmul
      // 706: iload 10
      // 708: i2s
      // 709: dup_x2
      // 70a: pop
      // 70b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2104 ]
      // 70e: dload 46
      // 710: dmul
      // 711: bipush 8
      // 713: anewarray 269
      // 716: dup_x2
      // 717: dup_x2
      // 718: pop
      // 719: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 71c: bipush 7
      // 71e: swap
      // 71f: aastore
      // 720: dup_x2
      // 721: dup_x2
      // 722: pop
      // 723: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 726: bipush 6
      // 728: swap
      // 729: aastore
      // 72a: dup_x1
      // 72b: swap
      // 72c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 72f: bipush 5
      // 730: swap
      // 731: aastore
      // 732: dup_x2
      // 733: dup_x2
      // 734: pop
      // 735: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 738: bipush 4
      // 739: swap
      // 73a: aastore
      // 73b: dup_x2
      // 73c: dup_x2
      // 73d: pop
      // 73e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 741: bipush 3
      // 742: swap
      // 743: aastore
      // 744: dup_x2
      // 745: dup_x2
      // 746: pop
      // 747: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 74a: bipush 2
      // 74b: swap
      // 74c: aastore
      // 74d: dup_x2
      // 74e: dup_x2
      // 74f: pop
      // 750: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 753: bipush 1
      // 754: swap
      // 755: aastore
      // 756: dup_x1
      // 757: swap
      // 758: bipush 0
      // 759: swap
      // 75a: aastore
      // 75b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33584 ]
      // 75e: lload 2
      // 75f: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 764: lload 29
      // 766: bipush 1
      // 767: anewarray 269
      // 76a: dup_x2
      // 76b: dup_x2
      // 76c: pop
      // 76d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 770: bipush 0
      // 771: swap
      // 772: aastore
      // 773: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33585 ]
      // 776: lload 2
      // 777: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3766 ]
      // 77f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33586 ]
      // 782: lload 2
      // 783: lxor
      // 784: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 789: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33587 ]
      // 78c: lload 2
      // 78d: invokedynamic S (ZJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 792: iload 42
      // 794: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3767 ]
      // 797: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33588 ]
      // 79a: lload 2
      // 79b: lxor
      // 79c: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a1: iadd
      // 7a2: istore 49
      // 7a4: iload 43
      // 7a6: iload 40
      // 7a8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3768 ]
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33589 ]
      // 7ae: lload 2
      // 7af: lxor
      // 7b0: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b5: isub
      // 7b6: bipush 2
      // 7b7: idiv
      // 7b8: iadd
      // 7b9: bipush 4
      // 7ba: isub
      // 7bb: istore 50
      // 7bd: aload 37
      // 7bf: aload 0
      // 7c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33590 ]
      // 7c3: lload 2
      // 7c4: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c9: iload 49
      // 7cb: iload 50
      // 7cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33591 ]
      // 7d0: lload 2
      // 7d1: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d6: iload 49
      // 7d8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3769 ]
      // 7db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33592 ]
      // 7de: lload 2
      // 7df: lxor
      // 7e0: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e5: iadd
      // 7e6: istore 51
      // 7e8: aload 0
      // 7e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33593 ]
      // 7ec: lload 2
      // 7ed: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f2: lload 4
      // 7f4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3770 ]
      // 7f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33594 ]
      // 7fa: lload 2
      // 7fb: lxor
      // 7fc: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 801: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3771 ]
      // 804: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33595 ]
      // 807: lload 2
      // 808: lxor
      // 809: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3772 ]
      // 811: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33596 ]
      // 814: lload 2
      // 815: lxor
      // 816: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81b: iload 44
      // 81d: bipush 5
      // 81e: anewarray 269
      // 821: dup_x1
      // 822: swap
      // 823: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 826: bipush 4
      // 827: swap
      // 828: aastore
      // 829: dup_x1
      // 82a: swap
      // 82b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 82e: bipush 3
      // 82f: swap
      // 830: aastore
      // 831: dup_x1
      // 832: swap
      // 833: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 836: bipush 2
      // 837: swap
      // 838: aastore
      // 839: dup_x1
      // 83a: swap
      // 83b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 83e: bipush 1
      // 83f: swap
      // 840: aastore
      // 841: dup_x2
      // 842: dup_x2
      // 843: pop
      // 844: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 847: bipush 0
      // 848: swap
      // 849: aastore
      // 84a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33597 ]
      // 84d: lload 2
      // 84e: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 853: lload 6
      // 855: bipush 1
      // 856: anewarray 269
      // 859: dup_x2
      // 85a: dup_x2
      // 85b: pop
      // 85c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 85f: bipush 0
      // 860: swap
      // 861: aastore
      // 862: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33598 ]
      // 865: lload 2
      // 866: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86b: istore 52
      // 86d: aload 37
      // 86f: aload 0
      // 870: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33599 ]
      // 873: lload 2
      // 874: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 879: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33600 ]
      // 87c: lload 2
      // 87d: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 882: aload 0
      // 883: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33601 ]
      // 886: lload 2
      // 887: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88c: iload 51
      // 88e: iload 43
      // 890: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3773 ]
      // 893: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33602 ]
      // 896: lload 2
      // 897: lxor
      // 898: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89d: iadd
      // 89e: iload 52
      // 8a0: bipush 0
      // 8a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33603 ]
      // 8a4: lload 2
      // 8a5: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIZJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8aa: aload 0
      // 8ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33604 ]
      // 8ae: lload 2
      // 8af: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b4: lload 4
      // 8b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3774 ]
      // 8b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33605 ]
      // 8bc: lload 2
      // 8bd: lxor
      // 8be: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3775 ]
      // 8c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33606 ]
      // 8c9: lload 2
      // 8ca: lxor
      // 8cb: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3776 ]
      // 8d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33607 ]
      // 8d6: lload 2
      // 8d7: lxor
      // 8d8: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8dd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 421 ]
      // 8e0: fload 36
      // 8e2: fmul
      // 8e3: f2i
      // 8e4: bipush 5
      // 8e5: anewarray 269
      // 8e8: dup_x1
      // 8e9: swap
      // 8ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8ed: bipush 4
      // 8ee: swap
      // 8ef: aastore
      // 8f0: dup_x1
      // 8f1: swap
      // 8f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8f5: bipush 3
      // 8f6: swap
      // 8f7: aastore
      // 8f8: dup_x1
      // 8f9: swap
      // 8fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8fd: bipush 2
      // 8fe: swap
      // 8ff: aastore
      // 900: dup_x1
      // 901: swap
      // 902: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 905: bipush 1
      // 906: swap
      // 907: aastore
      // 908: dup_x2
      // 909: dup_x2
      // 90a: pop
      // 90b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 90e: bipush 0
      // 90f: swap
      // 910: aastore
      // 911: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33608 ]
      // 914: lload 2
      // 915: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91a: lload 6
      // 91c: bipush 1
      // 91d: anewarray 269
      // 920: dup_x2
      // 921: dup_x2
      // 922: pop
      // 923: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 926: bipush 0
      // 927: swap
      // 928: aastore
      // 929: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33609 ]
      // 92c: lload 2
      // 92d: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 932: istore 53
      // 934: aload 37
      // 936: aload 0
      // 937: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33610 ]
      // 93a: lload 2
      // 93b: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 940: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33611 ]
      // 943: lload 2
      // 944: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 949: aload 0
      // 94a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33612 ]
      // 94d: lload 2
      // 94e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 953: iload 51
      // 955: iload 43
      // 957: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3777 ]
      // 95a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33613 ]
      // 95d: lload 2
      // 95e: lxor
      // 95f: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 964: iadd
      // 965: iload 53
      // 967: bipush 0
      // 968: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33614 ]
      // 96b: lload 2
      // 96c: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIZJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 971: lload 31
      // 973: bipush 1
      // 974: anewarray 269
      // 977: dup_x2
      // 978: dup_x2
      // 979: pop
      // 97a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 97d: bipush 0
      // 97e: swap
      // 97f: aastore
      // 980: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33615 ]
      // 983: lload 2
      // 984: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 989: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3778 ]
      // 98c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33616 ]
      // 98f: lload 2
      // 990: lxor
      // 991: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 996: istore 54
      // 998: bipush 2
      // 999: istore 55
      // 99b: iload 43
      // 99d: iload 40
      // 99f: iadd
      // 9a0: iload 54
      // 9a2: isub
      // 9a3: iload 55
      // 9a5: isub
      // 9a6: istore 56
      // 9a8: iload 42
      // 9aa: iload 54
      // 9ac: iadd
      // 9ad: istore 57
      // 9af: iload 42
      // 9b1: iload 39
      // 9b3: iadd
      // 9b4: iload 54
      // 9b6: isub
      // 9b7: istore 58
      // 9b9: aload 0
      // 9ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33617 ]
      // 9bd: lload 2
      // 9be: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c3: lload 4
      // 9c5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3779 ]
      // 9c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33618 ]
      // 9cb: lload 2
      // 9cc: lxor
      // 9cd: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3780 ]
      // 9d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33619 ]
      // 9d8: lload 2
      // 9d9: lxor
      // 9da: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3781 ]
      // 9e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33620 ]
      // 9e5: lload 2
      // 9e6: lxor
      // 9e7: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ec: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 422 ]
      // 9ef: fload 36
      // 9f1: fmul
      // 9f2: f2i
      // 9f3: bipush 5
      // 9f4: anewarray 269
      // 9f7: dup_x1
      // 9f8: swap
      // 9f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9fc: bipush 4
      // 9fd: swap
      // 9fe: aastore
      // 9ff: dup_x1
      // a00: swap
      // a01: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a04: bipush 3
      // a05: swap
      // a06: aastore
      // a07: dup_x1
      // a08: swap
      // a09: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a0c: bipush 2
      // a0d: swap
      // a0e: aastore
      // a0f: dup_x1
      // a10: swap
      // a11: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a14: bipush 1
      // a15: swap
      // a16: aastore
      // a17: dup_x2
      // a18: dup_x2
      // a19: pop
      // a1a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a1d: bipush 0
      // a1e: swap
      // a1f: aastore
      // a20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33621 ]
      // a23: lload 2
      // a24: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a29: iload 57
      // a2b: i2d
      // a2c: dload 46
      // a2e: dmul
      // a2f: iload 56
      // a31: i2d
      // a32: dload 46
      // a34: dmul
      // a35: lload 8
      // a37: dup2_x2
      // a38: pop2
      // a39: iload 58
      // a3b: i2d
      // a3c: dload 46
      // a3e: dmul
      // a3f: iload 56
      // a41: iload 55
      // a43: iadd
      // a44: i2d
      // a45: dload 46
      // a47: dmul
      // a48: iload 10
      // a4a: i2s
      // a4b: dup_x2
      // a4c: pop
      // a4d: dload 46
      // a4f: bipush 8
      // a51: anewarray 269
      // a54: dup_x2
      // a55: dup_x2
      // a56: pop
      // a57: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a5a: bipush 7
      // a5c: swap
      // a5d: aastore
      // a5e: dup_x2
      // a5f: dup_x2
      // a60: pop
      // a61: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a64: bipush 6
      // a66: swap
      // a67: aastore
      // a68: dup_x1
      // a69: swap
      // a6a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // a6d: bipush 5
      // a6e: swap
      // a6f: aastore
      // a70: dup_x2
      // a71: dup_x2
      // a72: pop
      // a73: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a76: bipush 4
      // a77: swap
      // a78: aastore
      // a79: dup_x2
      // a7a: dup_x2
      // a7b: pop
      // a7c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a7f: bipush 3
      // a80: swap
      // a81: aastore
      // a82: dup_x2
      // a83: dup_x2
      // a84: pop
      // a85: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a88: bipush 2
      // a89: swap
      // a8a: aastore
      // a8b: dup_x2
      // a8c: dup_x2
      // a8d: pop
      // a8e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a91: bipush 1
      // a92: swap
      // a93: aastore
      // a94: dup_x1
      // a95: swap
      // a96: bipush 0
      // a97: swap
      // a98: aastore
      // a99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33622 ]
      // a9c: lload 2
      // a9d: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa2: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 423 ]
      // aa5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 424 ]
      // aa8: lload 34
      // aaa: l2f
      // aab: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 425 ]
      // aae: fdiv
      // aaf: fsub
      // ab0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33623 ]
      // ab3: lload 2
      // ab4: invokedynamic f (FFJJ)F bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab9: fstore 59
      // abb: iload 58
      // abd: iload 57
      // abf: isub
      // ac0: i2f
      // ac1: fload 59
      // ac3: fmul
      // ac4: f2i
      // ac5: istore 60
      // ac7: ifnonnull bc7
      // aca: iload 60
      // acc: ifle ba4
      // acf: goto ad6
      // ad2: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // ad5: athrow
      // ad6: aload 0
      // ad7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33624 ]
      // ada: lload 2
      // adb: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae0: aload 48
      // ae2: lload 11
      // ae4: bipush 2
      // ae5: anewarray 269
      // ae8: dup_x2
      // ae9: dup_x2
      // aea: pop
      // aeb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // aee: bipush 1
      // aef: swap
      // af0: aastore
      // af1: dup_x1
      // af2: swap
      // af3: bipush 0
      // af4: swap
      // af5: aastore
      // af6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33625 ]
      // af9: lload 2
      // afa: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aff: lload 13
      // b01: iload 44
      // b03: bipush 2
      // b04: anewarray 269
      // b07: dup_x1
      // b08: swap
      // b09: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b0c: bipush 1
      // b0d: swap
      // b0e: aastore
      // b0f: dup_x2
      // b10: dup_x2
      // b11: pop
      // b12: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b15: bipush 0
      // b16: swap
      // b17: aastore
      // b18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33626 ]
      // b1b: lload 2
      // b1c: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b21: iload 57
      // b23: i2d
      // b24: dload 46
      // b26: dmul
      // b27: iload 56
      // b29: i2d
      // b2a: dload 46
      // b2c: dmul
      // b2d: lload 8
      // b2f: dup2_x2
      // b30: pop2
      // b31: iload 57
      // b33: iload 60
      // b35: iadd
      // b36: i2d
      // b37: dload 46
      // b39: dmul
      // b3a: iload 56
      // b3c: iload 55
      // b3e: iadd
      // b3f: i2d
      // b40: dload 46
      // b42: dmul
      // b43: iload 10
      // b45: i2s
      // b46: dup_x2
      // b47: pop
      // b48: dload 46
      // b4a: bipush 8
      // b4c: anewarray 269
      // b4f: dup_x2
      // b50: dup_x2
      // b51: pop
      // b52: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b55: bipush 7
      // b57: swap
      // b58: aastore
      // b59: dup_x2
      // b5a: dup_x2
      // b5b: pop
      // b5c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b5f: bipush 6
      // b61: swap
      // b62: aastore
      // b63: dup_x1
      // b64: swap
      // b65: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // b68: bipush 5
      // b69: swap
      // b6a: aastore
      // b6b: dup_x2
      // b6c: dup_x2
      // b6d: pop
      // b6e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b71: bipush 4
      // b72: swap
      // b73: aastore
      // b74: dup_x2
      // b75: dup_x2
      // b76: pop
      // b77: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b7a: bipush 3
      // b7b: swap
      // b7c: aastore
      // b7d: dup_x2
      // b7e: dup_x2
      // b7f: pop
      // b80: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b83: bipush 2
      // b84: swap
      // b85: aastore
      // b86: dup_x2
      // b87: dup_x2
      // b88: pop
      // b89: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b8c: bipush 1
      // b8d: swap
      // b8e: aastore
      // b8f: dup_x1
      // b90: swap
      // b91: bipush 0
      // b92: swap
      // b93: aastore
      // b94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33627 ]
      // b97: lload 2
      // b98: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9d: goto ba4
      // ba0: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // ba3: athrow
      // ba4: lload 29
      // ba6: bipush 1
      // ba7: anewarray 269
      // baa: dup_x2
      // bab: dup_x2
      // bac: pop
      // bad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bb0: bipush 0
      // bb1: swap
      // bb2: aastore
      // bb3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33628 ]
      // bb6: lload 2
      // bb7: invokedynamic f (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bbc: iload 45
      // bbe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33629 ]
      // bc1: lload 2
      // bc2: invokedynamic S (ZJJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc7: return
   }

   private String _/* $VF was: 2*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/62.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33630 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33631 ]
      // 01b: land
      // 01c: lstore 5
      // 01e: pop2
      // 01f: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 022: astore 7
      // 024: aload 0
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33632 ]
      // 028: lload 2
      // 029: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33633 ]
      // 031: lload 2
      // 032: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 1
      // 038: bipush 1
      // 039: aaload
      // 03a: checkcast net/minecraft/class_2338
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33634 ]
      // 040: lload 2
      // 041: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: astore 8
      // 048: aload 8
      // 04a: aload 7
      // 04c: ifnonnull 065
      // 04f: instanceof net/minecraft/class_2636
      // 052: ifeq 13b
      // 055: goto 05c
      // 058: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05b: athrow
      // 05c: aload 8
      // 05e: goto 065
      // 061: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 064: athrow
      // 065: checkcast net/minecraft/class_2636
      // 068: astore 9
      // 06a: aload 9
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33635 ]
      // 06f: lload 2
      // 070: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1917; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: astore 10
      // 077: aload 10
      // 079: checkcast dev/krypton/6D
      // 07c: invokeinterface dev/krypton/6D.getSpawnEntry ()Lnet/minecraft/class_1952; 1
      // 081: astore 11
      // 083: aload 11
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33636 ]
      // 088: lload 2
      // 089: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2487; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: astore 12
      // 090: aload 12
      // 092: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3782 ]
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33637 ]
      // 098: lload 2
      // 099: lxor
      // 09a: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/62.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33638 ]
      // 0a2: lload 2
      // 0a3: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: astore 13
      // 0aa: aload 13
      // 0ac: aload 7
      // 0ae: ifnonnull 0d6
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33639 ]
      // 0b4: lload 2
      // 0b5: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ifeq 13b
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c3: athrow
      // 0c4: aload 13
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33640 ]
      // 0c9: lload 2
      // 0ca: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: goto 0d6
      // 0d2: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d5: athrow
      // 0d6: checkcast java/lang/String
      // 0d9: lload 5
      // 0db: dup2_x1
      // 0dc: pop2
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33641 ]
      // 0e0: lload 2
      // 0e1: invokedynamic f (JLjava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: astore 14
      // 0e8: aload 14
      // 0ea: aload 7
      // 0ec: ifnonnull 13a
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33642 ]
      // 0f2: lload 2
      // 0f3: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ifne 13b
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 101: athrow
      // 102: new java/lang/StringBuilder
      // 105: dup
      // 106: invokespecial java/lang/StringBuilder.<init> ()V
      // 109: aload 14
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33643 ]
      // 10e: lload 2
      // 10f: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3783 ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33644 ]
      // 11a: lload 2
      // 11b: lxor
      // 11c: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/62.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33645 ]
      // 124: lload 2
      // 125: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33646 ]
      // 12d: lload 2
      // 12e: invokedynamic Ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: goto 13a
      // 136: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 139: athrow
      // 13a: areturn
      // 13b: goto 140
      // 13e: astore 8
      // 140: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3784 ]
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33647 ]
      // 146: lload 2
      // 147: lxor
      // 148: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/62.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: areturn
   }

   private void _i/* $VF was: 8i*/(Object[] param1) {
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
      // 04: checkcast net/minecraft/class_2818
      // 07: astore 4
      // 09: dup
      // 0a: bipush 1
      // 0b: aaload
      // 0c: checkcast java/lang/Long
      // 0f: invokevirtual java/lang/Long.longValue ()J
      // 12: lstore 2
      // 13: pop
      // 14: getstatic dev/krypton/62.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33648 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33649 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2a: astore 7
      // 2c: aload 0
      // 2d: aload 7
      // 2f: ifnonnull 4d
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33650 ]
      // 35: lload 2
      // 36: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/ExecutorService; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ifnull 6e
      // 3e: goto 45
      // 41: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 44: athrow
      // 45: aload 0
      // 46: goto 4d
      // 49: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4c: athrow
      // 4d: aload 7
      // 4f: ifnonnull 74
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33651 ]
      // 55: lload 2
      // 56: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/ExecutorService; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33652 ]
      // 5e: lload 2
      // 5f: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ifeq 73
      // 67: goto 6e
      // 6a: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6d: athrow
      // 6e: return
      // 6f: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 72: athrow
      // 73: aload 0
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33653 ]
      // 77: lload 2
      // 78: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/concurrent/ExecutorService; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: aload 0
      // 7e: lload 5
      // 80: aload 4
      // 82: invokedynamic run (Ldev/krypton/62;JLnet/minecraft/class_2818;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/62.8y (JLnet/minecraft/class_2818;)V, ()V ]
      // 87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33654 ]
      // 8a: lload 2
      // 8b: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/concurrent/Future; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: pop
      // 91: return
   }

   private void _y/* $VF was: 8y*/(long param1, class_2818 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/62.b J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33655 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33656 ]
      // 00f: land
      // 010: lstore 4
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33657 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33658 ]
      // 01a: land
      // 01b: lstore 6
      // 01d: pop2
      // 01e: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 021: astore 8
      // 023: aload 0
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33659 ]
      // 027: lload 1
      // 028: invokedynamic r (Ljava/lang/Object;JJ)Ldev/krypton/4z; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: lload 6
      // 02f: bipush 1
      // 030: anewarray 269
      // 033: dup_x2
      // 034: dup_x2
      // 035: pop
      // 036: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 039: bipush 0
      // 03a: swap
      // 03b: aastore
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33660 ]
      // 03f: lload 1
      // 040: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 9
      // 047: aload 9
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33661 ]
      // 04c: lload 1
      // 04d: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: aload 8
      // 054: ifnonnull 081
      // 057: ifne 084
      // 05a: goto 061
      // 05d: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 060: athrow
      // 061: aload 0
      // 062: lload 4
      // 064: bipush 1
      // 065: anewarray 269
      // 068: dup_x2
      // 069: dup_x2
      // 06a: pop
      // 06b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06e: bipush 0
      // 06f: swap
      // 070: aastore
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33662 ]
      // 074: lload 1
      // 075: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: goto 081
      // 07d: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 080: athrow
      // 081: ifne 085
      // 084: return
      // 085: aload 3
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33663 ]
      // 089: lload 1
      // 08a: invokedynamic Ä (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: astore 10
      // 091: aload 3
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33664 ]
      // 095: lload 1
      // 096: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: istore 11
      // 09d: aload 3
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33665 ]
      // 0a1: lload 1
      // 0a2: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33666 ]
      // 0aa: lload 1
      // 0ab: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: istore 12
      // 0b2: aload 3
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33667 ]
      // 0b6: lload 1
      // 0b7: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33668 ]
      // 0bf: lload 1
      // 0c0: invokedynamic Ä (Ljava/lang/Object;JJ)I bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: istore 13
      // 0c7: bipush 0
      // 0c8: istore 14
      // 0ca: iload 14
      // 0cc: aload 10
      // 0ce: arraylength
      // 0cf: if_icmpge 244
      // 0d2: aload 10
      // 0d4: iload 14
      // 0d6: aaload
      // 0d7: astore 15
      // 0d9: aload 8
      // 0db: lload 1
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33669 ]
      // 0df: lcmp
      // 0e0: ifgt 241
      // 0e3: ifnonnull 23f
      // 0e6: aload 15
      // 0e8: goto 0ef
      // 0eb: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ee: athrow
      // 0ef: ifnull 234
      // 0f2: aload 15
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33670 ]
      // 0f7: lload 1
      // 0f8: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: aload 8
      // 0ff: ifnonnull 11b
      // 102: ifeq 114
      // 105: goto 10c
      // 108: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 10b: athrow
      // 10c: lload 1
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33671 ]
      // 110: lcmp
      // 111: ifle 234
      // 114: iload 11
      // 116: iload 14
      // 118: iadd
      // 119: bipush 4
      // 11a: ishl
      // 11b: istore 16
      // 11d: bipush 0
      // 11e: istore 17
      // 120: iload 17
      // 122: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3785 ]
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33672 ]
      // 128: lload 1
      // 129: lxor
      // 12a: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: if_icmpge 234
      // 132: bipush 0
      // 133: aload 8
      // 135: ifnonnull 0cc
      // 138: istore 18
      // 13a: iload 18
      // 13c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3786 ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33673 ]
      // 142: lload 1
      // 143: lxor
      // 144: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: if_icmpge 224
      // 14c: bipush 0
      // 14d: aload 8
      // 14f: ifnonnull 122
      // 152: istore 19
      // 154: iload 19
      // 156: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3787 ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33674 ]
      // 15c: lload 1
      // 15d: lxor
      // 15e: invokedynamic n (IJ)I bsm=dev/krypton/62.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: if_icmpge 214
      // 166: aload 15
      // 168: aload 8
      // 16a: ifnonnull 0ef
      // 16d: iload 17
      // 16f: iload 18
      // 171: iload 19
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33675 ]
      // 176: lload 1
      // 177: invokedynamic Ä (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2680; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: astore 20
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33676 ]
      // 181: lload 1
      // 182: lcmp
      // 183: ifle 11d
      // 186: aload 8
      // 188: ifnonnull 20f
      // 18b: aload 9
      // 18d: aload 20
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33677 ]
      // 192: lload 1
      // 193: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33678 ]
      // 19b: lload 1
      // 19c: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ifeq 20c
      // 1a4: goto 1ab
      // 1a7: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1aa: athrow
      // 1ab: new net/minecraft/class_2338
      // 1ae: dup
      // 1af: iload 12
      // 1b1: iload 17
      // 1b3: iadd
      // 1b4: iload 16
      // 1b6: iload 18
      // 1b8: iadd
      // 1b9: iload 13
      // 1bb: iload 19
      // 1bd: iadd
      // 1be: invokespecial net/minecraft/class_2338.<init> (III)V
      // 1c1: astore 21
      // 1c3: aload 8
      // 1c5: lload 1
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33679 ]
      // 1c9: lcmp
      // 1ca: ifge 211
      // 1cd: ifnonnull 20f
      // 1d0: aload 0
      // 1d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33680 ]
      // 1d4: lload 1
      // 1d5: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 21
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33681 ]
      // 1df: lload 1
      // 1e0: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ifeq 20c
      // 1e8: goto 1ef
      // 1eb: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ee: athrow
      // 1ef: aload 0
      // 1f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33682 ]
      // 1f3: lload 1
      // 1f4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aload 21
      // 1fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33683 ]
      // 1fe: lload 1
      // 1ff: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: pop
      // 205: goto 20c
      // 208: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 20b: athrow
      // 20c: iinc 19 1
      // 20f: aload 8
      // 211: ifnull 154
      // 214: iinc 18 1
      // 217: lload 1
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33684 ]
      // 21b: lcmp
      // 21c: ifgt 23c
      // 21f: aload 8
      // 221: ifnull 13a
      // 224: lload 1
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33685 ]
      // 228: lcmp
      // 229: ifgt 23c
      // 22c: iinc 17 1
      // 22f: aload 8
      // 231: ifnull 120
      // 234: lload 1
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33686 ]
      // 238: lcmp
      // 239: ifge 244
      // 23c: iinc 14 1
      // 23f: aload 8
      // 241: ifnull 0ca
      // 244: return
   }

   private void _/* $VF was: 8*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/62.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33687 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33688 ]
      // 0f: land
      // 10: lstore 3
      // 11: pop2
      // 12: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 15: astore 5
      // 17: aload 0
      // 18: aload 5
      // 1a: ifnonnull 46
      // 1d: lload 3
      // 1e: bipush 1
      // 1f: anewarray 269
      // 22: dup_x2
      // 23: dup_x2
      // 24: pop
      // 25: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28: bipush 0
      // 29: swap
      // 2a: aastore
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33689 ]
      // 2e: lload 1
      // 2f: invokedynamic Ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ifeq 4f
      // 37: goto 3e
      // 3a: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 46
      // 42: invokestatic dev/krypton/62.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 45: athrow
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33690 ]
      // 49: lload 1
      // 4a: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=dev/krypton/62.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: return
   }

   static {
      a.b804821ee8d998c32.a.init(62.class, 203);
      b();
      long var22 = b ^ 48428056290617L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[8];
      int var29 = 0;
      String var28 = "b\u00966\u0081\u0015«²Ö\u0002øÒ1]©TÅ _\u00144Ü.³<\u0010Xçù\u0083ñ§\u0016\u0080%î¾dSW^-\u0010&ûÝwârXç\u0087ÎZl£Bú\u0092\u0010\u008bÑ\u00028'Ý\u0018$/\u009b½³ý|\u008aw }Ù¬þ;J-\u0014$V\u0089ú}\n)\u008ec\b\u0012 AÙ-\u0006Gíå7h<¾\u0095\u0018ü-î\u008b\u0098Á\u0098Æ\u0002\u0082\u009e;%ü¶ Ç\u0010Ý®\u0001äÃ\u0004";
      int var30 = "b\u00966\u0081\u0015«²Ö\u0002øÒ1]©TÅ _\u00144Ü.³<\u0010Xçù\u0083ñ§\u0016\u0080%î¾dSW^-\u0010&ûÝwârXç\u0087ÎZl£Bú\u0092\u0010\u008bÑ\u00028'Ý\u0018$/\u009b½³ý|\u008aw }Ù¬þ;J-\u0014$V\u0089ú}\n)\u008ec\b\u0012 AÙ-\u0006Gíå7h<¾\u0095\u0018ü-î\u008b\u0098Á\u0098Æ\u0002\u0082\u009e;%ü¶ Ç\u0010Ý®\u0001äÃ\u0004"
         .length();
      char var27 = 24;
      int var36 = -1;

      label81:
      while (true) {
         String var37 = var28.substring(++var36, var36 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = a(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var53;
                  if ((var36 += var27) >= var30) {
                     c = var31;
                     d = new String[8];
                     k = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[35];
                     int var14 = 0;
                     String var15 = "\u000e\u0092z+ø~ZÎ\u0003\u0089âYX\"Äë\u00adm\u0010à@ÝÅ¸Fãj\u0089z%÷y\u009d\u0090\u00adç\u001a¤(\u0096ç)á\u007fìAP\u0089h\u009eó\u0087\u001f¬y²Ò\u0092à±D\u009b\u0004Ä\u008cpî;[\u0090\u000fv¿\u0098æ6(Þ\u000f\u0087d-\u0007Kï\u0097\u0099Ü\u001aNs2\u0087»µ\u0096\fÃñY%ù\u0003ri}\u0017®2\u0082Õ<Y¦â\u0019\u0091µy96\u001aH\u0087ó\u0082Ä£#AhÕ\u001bÉ/·F3»?´\u000e«\u0084ßÜ$f(\u0011\u0018\u0085Ö=LjÌj\u008aæðÚC\u008fÕÂ$ò`\u0085ÌµÏ½\r@SÛÑ\u008d9\fnçEH\u0080î\fîÉÜ\u0098LrïWå½-^\u0013ñ½1#Ô\u0094\u0001¸1¨/º}ÕÃAÓÿ\u007fáº\u0011R½\u009fß\u001e\b\u009e¼ø¹I´\"V\u008f\u0002Wc\\o\u0099ç\u0002:d\u000e\u000e¶¥Ø\u0083Z-\u000e-\bQ\u001d×Ê";
                     int var16 = "\u000e\u0092z+ø~ZÎ\u0003\u0089âYX\"Äë\u00adm\u0010à@ÝÅ¸Fãj\u0089z%÷y\u009d\u0090\u00adç\u001a¤(\u0096ç)á\u007fìAP\u0089h\u009eó\u0087\u001f¬y²Ò\u0092à±D\u009b\u0004Ä\u008cpî;[\u0090\u000fv¿\u0098æ6(Þ\u000f\u0087d-\u0007Kï\u0097\u0099Ü\u001aNs2\u0087»µ\u0096\fÃñY%ù\u0003ri}\u0017®2\u0082Õ<Y¦â\u0019\u0091µy96\u001aH\u0087ó\u0082Ä£#AhÕ\u001bÉ/·F3»?´\u000e«\u0084ßÜ$f(\u0011\u0018\u0085Ö=LjÌj\u008aæðÚC\u008fÕÂ$ò`\u0085ÌµÏ½\r@SÛÑ\u008d9\fnçEH\u0080î\fîÉÜ\u0098LrïWå½-^\u0013ñ½1#Ô\u0094\u0001¸1¨/º}ÕÃAÓÿ\u007fáº\u0011R½\u009fß\u001e\b\u009e¼ø¹I´\"V\u008f\u0002Wc\\o\u0099ç\u0002:d\u000e\u000e¶¥Ø\u0083Z-\u000e-\bQ\u001d×Ê"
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
                                    i = var17;
                                    j = new Integer[35];
                                    q = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[8];
                                    int var3 = 0;
                                    String var4 = "k\u0013\u008e o4\u008dßtÜÀM=5áxÿpË¢Þ\rLÝ\u001eí\u008cSñ´¾\u001c87\u0095B\u0011\u0005\u007f¬hB\u0007ùøøìS";
                                    int var5 = "k\u0013\u008e o4\u008dßtÜÀM=5áxÿpË¢Þ\rLÝ\u001eí\u008cSñ´¾\u001c87\u0095B\u0011\u0005\u007f¬hB\u0007ùøøìS"
                                       .length();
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
                                                   o = var6;
                                                   p = new Long[8];
                                                   00 = e<"j">(32360, var22 ^ 2392030531737183367L);
                                                   01 = e<"j">(19604, var22 ^ 5945844549151839871L);
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var49] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "ß<\u0098àõ\u001b@Ú¤ÍbÖá\u000fç\\";
                                                var5 = "ß<\u0098àõ\u001b@Ú¤ÍbÖá\u000fç\\".length();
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

                                 var15 = "\t¡u«Guá¦~GØ\u007fí\u0090t\u000f";
                                 var16 = "\t¡u«Guá¦~GØ\u007fí\u0090t\u000f".length();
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

                  var27 = var28.charAt(var36);
                  break;
               default:
                  var31[var29++] = var53;
                  if ((var36 += var27) < var30) {
                     var27 = var28.charAt(var36);
                     continue label81;
                  }

                  var28 = "\u008b6H\u0081:IZcÞq\u0086ßÅq\u0016\u0006\u0010a-ºý5!&Ø\u0081ãì,ä>fª";
                  var30 = "\u008b6H\u0081:IZcÞq\u0086ßÅq\u0016\u0006\u0010a-ºý5!&Ø\u0081ãì,ä>fª".length();
                  var27 = 16;
                  var36 = -1;
            }

            var37 = var28.substring(++var36, var36 + var27);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",3788>() & var0[var4]) < 192) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",33691>()) ^ (int)Constants.ci<"c",3789>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",19592>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",19593>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",19594>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",19595>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
            (String)Constants.cs<"c",19596>() + (String)Constants.cs<"c",19597>() + var1 + (String)Constants.cs<"c",19598>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",33692>()) ^ (int)Constants.ci<"c",3790>();
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",19599>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",19600>()),
                  new IvParameterSpec(new byte[8])
               };
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",19601>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3791>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3792>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3793>()) << 8
            | var10[7] & (int)Constants.ci<"c",3794>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
            (String)Constants.cs<"c",19602>() + (String)Constants.cs<"c",19603>() + var1 + (String)Constants.cs<"c",19604>() + var2.toString(), var5
         );
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",33693>()) ^ (int)Constants.ci<"c",3795>();
      if (p[var3] == null) {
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
         long var5 = o[var3];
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
         Object[] var9 = (Object[])q.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",19605>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",19606>()),
                  new IvParameterSpec(new byte[8])
               };
               q.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",19607>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",33694>()) << 56
            | (var10[1] & (long)Constants.cl<"c",33695>()) << 48
            | (var10[2] & (long)Constants.cl<"c",33696>()) << 40
            | (var10[3] & (long)Constants.cl<"c",33697>()) << 32
            | (var10[4] & (long)Constants.cl<"c",33698>()) << 24
            | (var10[5] & (long)Constants.cl<"c",33699>()) << 16
            | (var10[6] & (long)Constants.cl<"c",33700>()) << 8
            | var10[7] & (long)Constants.cl<"c",33701>();
         p[var3] = var15;
      }

      return p[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",19608>() + (String)Constants.cs<"c",19609>() + var1 + (String)Constants.cs<"c",19610>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = t[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 17;
               case 2 -> 24;
               case 3 -> 6;
               case 4 -> 18;
               case 5 -> 3;
               case 6 -> 40;
               case 7 -> 28;
               case 8 -> 57;
               case 9 -> 61;
               case 10 -> 12;
               case 11 -> 49;
               case 12 -> 13;
               case 13 -> 62;
               case 14 -> 11;
               case 15 -> 10;
               case 16 -> 47;
               case 17 -> 56;
               case 18 -> 59;
               case 19 -> 52;
               case 20 -> 54;
               case 21 -> 51;
               case 22 -> 53;
               case 23 -> 48;
               case 24 -> 58;
               case 25 -> 35;
               case 26 -> 46;
               case 27 -> 15;
               case 28 -> 41;
               case 29 -> 29;
               case 30 -> 55;
               case 31 -> 42;
               case 32 -> 30;
               case 33 -> 33;
               case 34 -> 8;
               case 35 -> 5;
               case 36 -> 31;
               case 37 -> 16;
               case 38 -> 37;
               case 39 -> 38;
               case 40 -> 21;
               case 41 -> 22;
               case 42 -> 1;
               case 43 -> 43;
               case 44 -> 32;
               case 45 -> 7;
               case 46 -> 36;
               case 47 -> 19;
               case 48 -> 44;
               case 49 -> 20;
               case 50 -> 39;
               case 51 -> 14;
               case 52 -> 4;
               case 53 -> 26;
               case 54 -> 63;
               case 55 -> 60;
               case 56 -> 25;
               case 57 -> 0;
               case 58 -> 23;
               case 59 -> 27;
               case 60 -> 9;
               case 61 -> 45;
               case 62 -> 34;
               default -> 2;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = t;
      t[0] = (String)Constants.cs<"c",19611>();
      var10000[1] = (String)Constants.cs<"c",19612>();
      var10000[2] = (String)Constants.cs<"c",19613>();
      var10000[3] = (String)Constants.cs<"c",19614>();
      var10000[4] = float.class;
      u[4] = (String)Constants.cs<"c",19615>();
      var10000[5] = (String)Constants.cs<"c",19616>();
      var10000[6] = (String)Constants.cs<"c",19617>();
      var10000[7] = int.class;
      u[7] = (String)Constants.cs<"c",19618>();
      var10000[8] = boolean.class;
      u[8] = (String)Constants.cs<"c",19619>();
      var10000[9] = void.class;
      u[9] = (String)Constants.cs<"c",19620>();
      var10000[10] = (String)Constants.cs<"c",19621>();
      var10000[11] = (String)Constants.cs<"c",19622>();
      var10000[12] = (String)Constants.cs<"c",19623>();
      var10000[13] = (String)Constants.cs<"c",19624>();
      var10000[14] = (String)Constants.cs<"c",19625>();
      var10000[15] = (String)Constants.cs<"c",19626>();
      var10000[16] = (String)Constants.cs<"c",19627>();
      var10000[17] = (String)Constants.cs<"c",19628>();
      var10000[18] = (String)Constants.cs<"c",19629>();
      var10000[19] = (String)Constants.cs<"c",19630>();
      var10000[20] = (String)Constants.cs<"c",19631>();
      var10000[21] = (String)Constants.cs<"c",19632>();
      var10000[22] = (String)Constants.cs<"c",19633>();
      var10000[23] = (String)Constants.cs<"c",19634>();
      var10000[24] = (String)Constants.cs<"c",19635>();
      var10000[25] = (String)Constants.cs<"c",19636>();
      var10000[26] = (String)Constants.cs<"c",19637>();
      var10000[27] = (String)Constants.cs<"c",19638>();
      var10000[28] = (String)Constants.cs<"c",19639>();
      var10000[29] = long.class;
      u[29] = (String)Constants.cs<"c",19640>();
      var10000[30] = (String)Constants.cs<"c",19641>();
      var10000[31] = (String)Constants.cs<"c",19642>();
      var10000[32] = (String)Constants.cs<"c",19643>();
      var10000[33] = (String)Constants.cs<"c",19644>();
      var10000[34] = (String)Constants.cs<"c",19645>();
      var10000[35] = (String)Constants.cs<"c",19646>();
      var10000[36] = (String)Constants.cs<"c",19647>();
      var10000[37] = (String)Constants.cs<"c",19648>();
      var10000[38] = (String)Constants.cs<"c",19649>();
      var10000[39] = (String)Constants.cs<"c",19650>();
      var10000[40] = (String)Constants.cs<"c",19651>();
      var10000[41] = (String)Constants.cs<"c",19652>();
      var10000[42] = (String)Constants.cs<"c",19653>();
      var10000[43] = (String)Constants.cs<"c",19654>();
      var10000[44] = (String)Constants.cs<"c",19655>();
      var10000[45] = (String)Constants.cs<"c",19656>();
      var10000[46] = (String)Constants.cs<"c",19657>();
      var10000[47] = (String)Constants.cs<"c",19658>();
      var10000[48] = (String)Constants.cs<"c",19659>();
      var10000[49] = (String)Constants.cs<"c",19660>();
      var10000[50] = (String)Constants.cs<"c",19661>();
      var10000[51] = (String)Constants.cs<"c",19662>();
      var10000[52] = (String)Constants.cs<"c",19663>();
      var10000[53] = (String)Constants.cs<"c",19664>();
      var10000[54] = (String)Constants.cs<"c",19665>();
      var10000[55] = (String)Constants.cs<"c",19666>();
      var10000[56] = (String)Constants.cs<"c",19667>();
      var10000[57] = (String)Constants.cs<"c",19668>();
      var10000[58] = (String)Constants.cs<"c",19669>();
      var10000[59] = (String)Constants.cs<"c",19670>();
      var10000[60] = (String)Constants.cs<"c",19671>();
      var10000[61] = (String)Constants.cs<"c",19672>();
      var10000[62] = (String)Constants.cs<"c",19673>();
      var10000[63] = (String)Constants.cs<"c",19674>();
      var10000[64] = (String)Constants.cs<"c",19675>();
      var10000[65] = (String)Constants.cs<"c",19676>();
      var10000[66] = (String)Constants.cs<"c",19677>();
      var10000[67] = (String)Constants.cs<"c",19678>();
      var10000[68] = (String)Constants.cs<"c",19679>();
      var10000[69] = (String)Constants.cs<"c",19680>();
      var10000[70] = (String)Constants.cs<"c",19681>();
      var10000[71] = (String)Constants.cs<"c",19682>();
      var10000[72] = (String)Constants.cs<"c",19683>();
      var10000[73] = (String)Constants.cs<"c",19684>();
      var10000[74] = (String)Constants.cs<"c",19685>();
      var10000[75] = (String)Constants.cs<"c",19686>();
      var10000[76] = (String)Constants.cs<"c",19687>();
      var10000[77] = (String)Constants.cs<"c",19688>();
      var10000[78] = (String)Constants.cs<"c",19689>();
      var10000[79] = (String)Constants.cs<"c",19690>();
      var10000[80] = (String)Constants.cs<"c",19691>();
      var10000[81] = (String)Constants.cs<"c",19692>();
      var10000[82] = (String)Constants.cs<"c",19693>();
      var10000[83] = (String)Constants.cs<"c",19694>();
      var10000[84] = (String)Constants.cs<"c",19695>();
      var10000[85] = (String)Constants.cs<"c",19696>();
      var10000[86] = (String)Constants.cs<"c",19697>();
      var10000[87] = (String)Constants.cs<"c",19698>();
      var10000[88] = (String)Constants.cs<"c",19699>();
      var10000[89] = (String)Constants.cs<"c",19700>();
      var10000[90] = (String)Constants.cs<"c",19701>();
      var10000[91] = (String)Constants.cs<"c",19702>();
      var10000[92] = (String)Constants.cs<"c",19703>();
      var10000[93] = (String)Constants.cs<"c",19704>();
      var10000[94] = (String)Constants.cs<"c",19705>();
      var10000[95] = (String)Constants.cs<"c",19706>();
      var10000[96] = (String)Constants.cs<"c",19707>();
      var10000[97] = (String)Constants.cs<"c",19708>();
      var10000[98] = (String)Constants.cs<"c",19709>();
      var10000[99] = (String)Constants.cs<"c",19710>();
      var10000[100] = (String)Constants.cs<"c",19711>();
      var10000[101] = (String)Constants.cs<"c",19712>();
      var10000[102] = (String)Constants.cs<"c",19713>();
      var10000[103] = (String)Constants.cs<"c",19714>();
      var10000[104] = (String)Constants.cs<"c",19715>();
      var10000[105] = (String)Constants.cs<"c",19716>();
      var10000[106] = (String)Constants.cs<"c",19717>();
      var10000[107] = (String)Constants.cs<"c",19718>();
      var10000[108] = (String)Constants.cs<"c",19719>();
      var10000[109] = (String)Constants.cs<"c",19720>();
      var10000[110] = (String)Constants.cs<"c",19721>();
      var10000[111] = (String)Constants.cs<"c",19722>();
      var10000[112] = (String)Constants.cs<"c",19723>();
      var10000[113] = (String)Constants.cs<"c",19724>();
      var10000[114] = (String)Constants.cs<"c",19725>();
      var10000[115] = (String)Constants.cs<"c",19726>();
      var10000[116] = (String)Constants.cs<"c",19727>();
      var10000[117] = (String)Constants.cs<"c",19728>();
      var10000[118] = (String)Constants.cs<"c",19729>();
      var10000[119] = (String)Constants.cs<"c",19730>();
      var10000[120] = (String)Constants.cs<"c",19731>();
      var10000[121] = (String)Constants.cs<"c",19732>();
      var10000[122] = (String)Constants.cs<"c",19733>();
      var10000[123] = (String)Constants.cs<"c",19734>();
      var10000[124] = (String)Constants.cs<"c",19735>();
      var10000[125] = (String)Constants.cs<"c",19736>();
      var10000[126] = (String)Constants.cs<"c",19737>();
      var10000[127] = (String)Constants.cs<"c",19738>();
      var10000[128] = (String)Constants.cs<"c",19739>();
      var10000[129] = (String)Constants.cs<"c",19740>();
      var10000[130] = (String)Constants.cs<"c",19741>();
      var10000[131] = (String)Constants.cs<"c",19742>();
      var10000[132] = (String)Constants.cs<"c",19743>();
      var10000[133] = (String)Constants.cs<"c",19744>();
      var10000[134] = (String)Constants.cs<"c",19745>();
      var10000[135] = (String)Constants.cs<"c",19746>();
      var10000[136] = (String)Constants.cs<"c",19747>();
      var10000[137] = (String)Constants.cs<"c",19748>();
      var10000[138] = (String)Constants.cs<"c",19749>();
      var10000[139] = (String)Constants.cs<"c",19750>();
      var10000[140] = (String)Constants.cs<"c",19751>();
      var10000[141] = (String)Constants.cs<"c",19752>();
      var10000[142] = (String)Constants.cs<"c",19753>();
      var10000[143] = (String)Constants.cs<"c",19754>();
      var10000[144] = (String)Constants.cs<"c",19755>();
      var10000[145] = (String)Constants.cs<"c",19756>();
      var10000[146] = (String)Constants.cs<"c",19757>();
      var10000[147] = (String)Constants.cs<"c",19758>();
      var10000[148] = (String)Constants.cs<"c",19759>();
      var10000[149] = (String)Constants.cs<"c",19760>();
      var10000[150] = (String)Constants.cs<"c",19761>();
      var10000[151] = (String)Constants.cs<"c",19762>();
      var10000[152] = (String)Constants.cs<"c",19763>();
      var10000[153] = (String)Constants.cs<"c",19764>();
      var10000[154] = (String)Constants.cs<"c",19765>();
      var10000[155] = (String)Constants.cs<"c",19766>();
      var10000[156] = (String)Constants.cs<"c",19767>();
      var10000[157] = (String)Constants.cs<"c",19768>();
      var10000[158] = (String)Constants.cs<"c",19769>();
      var10000[159] = (String)Constants.cs<"c",19770>();
      var10000[160] = (String)Constants.cs<"c",19771>();
      var10000[161] = (String)Constants.cs<"c",19772>();
      var10000[162] = (String)Constants.cs<"c",19773>();
      var10000[163] = (String)Constants.cs<"c",19774>();
      var10000[164] = (String)Constants.cs<"c",19775>();
      var10000[165] = (String)Constants.cs<"c",19776>();
      var10000[166] = (String)Constants.cs<"c",19777>();
      var10000[167] = (String)Constants.cs<"c",19778>();
      var10000[168] = (String)Constants.cs<"c",19779>();
      var10000[169] = (String)Constants.cs<"c",19780>();
      var10000[170] = (String)Constants.cs<"c",19781>();
      var10000[171] = (String)Constants.cs<"c",19782>();
      var10000[172] = (String)Constants.cs<"c",19783>();
      var10000[173] = (String)Constants.cs<"c",19784>();
      var10000[174] = (String)Constants.cs<"c",19785>();
      var10000[175] = (String)Constants.cs<"c",19786>();
      var10000[176] = (String)Constants.cs<"c",19787>();
      var10000[177] = (String)Constants.cs<"c",19788>();
      var10000[178] = (String)Constants.cs<"c",19789>();
      var10000[179] = (String)Constants.cs<"c",19790>();
      var10000[180] = (String)Constants.cs<"c",19791>();
      var10000[181] = (String)Constants.cs<"c",19792>();
      var10000[182] = (String)Constants.cs<"c",19793>();
      var10000[183] = (String)Constants.cs<"c",19794>();
      var10000[184] = (String)Constants.cs<"c",19795>();
      var10000[185] = (String)Constants.cs<"c",19796>();
      var10000[186] = (String)Constants.cs<"c",19797>();
      var10000[187] = (String)Constants.cs<"c",19798>();
      var10000[188] = (String)Constants.cs<"c",19799>();
      var10000[189] = (String)Constants.cs<"c",19800>();
      var10000[190] = (String)Constants.cs<"c",19801>();
      var10000[191] = (String)Constants.cs<"c",19802>();
      var10000[192] = (String)Constants.cs<"c",19803>();
      var10000[193] = (String)Constants.cs<"c",19804>();
      var10000[194] = (String)Constants.cs<"c",19805>();
      var10000[195] = (String)Constants.cs<"c",19806>();
      var10000[196] = (String)Constants.cs<"c",19807>();
      var10000[197] = (String)Constants.cs<"c",19808>();
      var10000[198] = (String)Constants.cs<"c",19809>();
      var10000[199] = (String)Constants.cs<"c",19810>();
      var10000[200] = (String)Constants.cs<"c",19811>();
      var10000[201] = (String)Constants.cs<"c",19812>();
      var10000[202] = (String)Constants.cs<"c",19813>();
      var10000[203] = (String)Constants.cs<"c",19814>();
      var10000[204] = (String)Constants.cs<"c",19815>();
      var10000[205] = (String)Constants.cs<"c",19816>();
      var10000[206] = (String)Constants.cs<"c",19817>();
      var10000[207] = (String)Constants.cs<"c",19818>();
      var10000[208] = (String)Constants.cs<"c",19819>();
      var10000[209] = (String)Constants.cs<"c",19820>();
      var10000[210] = (String)Constants.cs<"c",19821>();
      var10000[211] = (String)Constants.cs<"c",19822>();
      var10000[212] = (String)Constants.cs<"c",19823>();
      var10000[213] = (String)Constants.cs<"c",19824>();
      var10000[214] = (String)Constants.cs<"c",19825>();
      var10000[215] = (String)Constants.cs<"c",19826>();
      var10000[216] = (String)Constants.cs<"c",19827>();
      var10000[217] = (String)Constants.cs<"c",19828>();
      var10000[218] = (String)Constants.cs<"c",19829>();
      var10000[219] = (String)Constants.cs<"c",19830>();
      var10000[220] = (String)Constants.cs<"c",19831>();
      var10000[221] = (String)Constants.cs<"c",19832>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            t[var4] = var5;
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     t[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",19833>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",19834>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",33702>(), 0L);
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",19835>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",33703>(), 0L);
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
                     t[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",19836>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",19837>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",19838>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",33704>(), 0L);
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
         if (var8 != 'r' && var8 != 234 && var8 != 'h' && var8 != 'S') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",19839>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",19840>()))
            .append((String)Constants.cs<"c",19841>())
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",19842>() + (String)Constants.cs<"c",19843>() + var1 + (String)Constants.cs<"c",19844>() + var2.toString(), var5
         );
      }
   }
}
