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

public class 7X implements 4r {
   private final 4j 3;
   private final 4d 5;
   private long 0;
   private long 6;
   private long 8;
   private String 1;
   private float 7;
   private long 2;
   private static final long a = dev.krypton.d.a(7471854795558492553L, -6629080863551256411L, MethodHandles.lookup().lookupClass()).a(48363543717773L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Long[] f;
   private static final Map g;
   private static final Object[] h = new Object[43];
   private static final String[] i = new String[43];

   _X/* $VF was: 7X*/(4j var1, 4d var2, long var3) {
      var3 = a ^ var3;
      super();
      c<"C">(this, b<"a">((int)Constants.ci<"c",5191>(), (long)Constants.cl<"c",43899>() ^ var3), (long)Constants.cl<"c",43900>(), var3);
      c<"C">(this, b<"a">((int)Constants.ci<"c",5192>(), (long)Constants.cl<"c",43901>() ^ var3), (long)Constants.cl<"c",43902>(), var3);
      c<"C">(this, b<"a">((int)Constants.ci<"c",5193>(), (long)Constants.cl<"c",43903>() ^ var3), (long)Constants.cl<"c",43904>(), var3);
      c<"C">(this, (String)Constants.cs<"c",26728>(), (long)Constants.cl<"c",43905>(), var3);
      c<"C">(this, b<"a">((int)Constants.ci<"c",5194>(), (long)Constants.cl<"c",43906>() ^ var3), (long)Constants.cl<"c",43907>(), var3);
      this.3 = var1;
      this.5 = var2;
   }

   @Override
   public void _/* $VF was: 4*/(Object[] param1) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/6n
      // 011: astore 4
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43908 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43909 ]
      // 01d: land
      // 01e: lstore 5
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43910 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43911 ]
      // 028: land
      // 029: lstore 7
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43912 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43913 ]
      // 033: land
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43914 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43915 ]
      // 03e: land
      // 03f: lstore 11
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43916 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43917 ]
      // 049: land
      // 04a: lstore 13
      // 04c: pop2
      // 04d: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 050: astore 15
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43918 ]
      // 055: lload 2
      // 056: invokedynamic E (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: astore 16
      // 05d: aload 0
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43919 ]
      // 061: lload 2
      // 062: invokedynamic Ë (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: lload 7
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43920 ]
      // 06c: lload 2
      // 06d: invokedynamic å (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ifeq 096
      // 075: aload 16
      // 077: aload 15
      // 079: ifnonnull 09d
      // 07c: goto 083
      // 07f: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 082: athrow
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43921 ]
      // 086: lload 2
      // 087: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifnonnull 09b
      // 08f: goto 096
      // 092: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: return
      // 097: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09a: athrow
      // 09b: aload 16
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43922 ]
      // 0a0: lload 2
      // 0a1: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43923 ]
      // 0a9: lload 2
      // 0aa: invokedynamic å (Ljava/lang/Object;JJ)D bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43924 ]
      // 0b2: lload 2
      // 0b3: invokedynamic E (DJJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: lstore 17
      // 0ba: aload 15
      // 0bc: aload 16
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43925 ]
      // 0c1: lload 2
      // 0c2: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43926 ]
      // 0ca: lload 2
      // 0cb: invokedynamic å (Ljava/lang/Object;JJ)D bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43927 ]
      // 0d3: lload 2
      // 0d4: invokedynamic E (DJJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: lstore 19
      // 0db: aload 16
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43928 ]
      // 0e0: lload 2
      // 0e1: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43929 ]
      // 0e9: lload 2
      // 0ea: invokedynamic å (Ljava/lang/Object;JJ)D bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43930 ]
      // 0f2: lload 2
      // 0f3: invokedynamic E (DJJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: lstore 21
      // 0fa: lload 9
      // 0fc: bipush 1
      // 0fd: anewarray 4
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43931 ]
      // 10c: lload 2
      // 10d: invokedynamic E (Ljava/lang/Object;JJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: lstore 23
      // 114: ifnonnull 254
      // 117: aload 0
      // 118: lload 2
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43932 ]
      // 11c: lcmp
      // 11d: ifgt 1e8
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43933 ]
      // 123: lload 2
      // 124: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: lload 17
      // 12b: lcmp
      // 12c: ifne 1b7
      // 12f: goto 136
      // 132: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 135: athrow
      // 136: aload 0
      // 137: aload 15
      // 139: ifnonnull 255
      // 13c: goto 143
      // 13f: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 142: athrow
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43934 ]
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43935 ]
      // 149: lload 2
      // 14a: lcmp
      // 14b: ifle 1de
      // 14e: lload 2
      // 14f: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: lload 19
      // 156: lcmp
      // 157: ifne 1b7
      // 15a: goto 161
      // 15d: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 160: athrow
      // 161: aload 0
      // 162: aload 15
      // 164: ifnonnull 255
      // 167: goto 16e
      // 16a: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16d: athrow
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43936 ]
      // 171: lload 2
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43937 ]
      // 175: lcmp
      // 176: ifge 1de
      // 179: lload 2
      // 17a: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: lload 21
      // 181: lcmp
      // 182: ifne 1b7
      // 185: goto 18c
      // 188: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18b: athrow
      // 18c: aload 0
      // 18d: aload 15
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43938 ]
      // 192: lload 2
      // 193: lcmp
      // 194: iflt 264
      // 197: ifnonnull 255
      // 19a: goto 1a1
      // 19d: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a0: athrow
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43939 ]
      // 1a4: lload 2
      // 1a5: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: lload 23
      // 1ac: lcmp
      // 1ad: ifeq 2a1
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: lload 17
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43940 ]
      // 1bd: lload 2
      // 1be: invokedynamic C (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 0
      // 1c4: lload 19
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43941 ]
      // 1c9: lload 2
      // 1ca: invokedynamic C (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aload 0
      // 1d0: lload 21
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43942 ]
      // 1d5: lload 2
      // 1d6: invokedynamic C (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 0
      // 1dc: lload 23
      // 1de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43943 ]
      // 1e1: lload 2
      // 1e2: invokedynamic C (Ljava/lang/Object;JJJ)V bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: aload 0
      // 1e8: new java/lang/StringBuilder
      // 1eb: dup
      // 1ec: invokespecial java/lang/StringBuilder.<init> ()V
      // 1ef: lload 17
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43944 ]
      // 1f4: lload 2
      // 1f5: invokedynamic å (Ljava/lang/Object;JJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5195 ]
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43945 ]
      // 1ff: lload 2
      // 200: lxor
      // 201: invokedynamic r (IJ)Ljava/lang/String; bsm=dev/krypton/7X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43946 ]
      // 209: lload 2
      // 20a: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: lload 19
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43947 ]
      // 214: lload 2
      // 215: invokedynamic å (Ljava/lang/Object;JJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5196 ]
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43948 ]
      // 220: lload 2
      // 221: lxor
      // 222: invokedynamic r (IJ)Ljava/lang/String; bsm=dev/krypton/7X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43949 ]
      // 22a: lload 2
      // 22b: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: lload 21
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43950 ]
      // 235: lload 2
      // 236: invokedynamic å (Ljava/lang/Object;JJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43951 ]
      // 23e: lload 2
      // 23f: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43952 ]
      // 247: lload 2
      // 248: invokedynamic C (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: goto 254
      // 250: invokestatic dev/krypton/7X.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 253: athrow
      // 254: aload 0
      // 255: lload 5
      // 257: bipush 1
      // 258: anewarray 4
      // 25b: dup_x2
      // 25c: dup_x2
      // 25d: pop
      // 25e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 261: bipush 0
      // 262: swap
      // 263: aastore
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43953 ]
      // 267: lload 2
      // 268: invokedynamic E (Ljava/lang/Object;JJ)Ldev/krypton/0M; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 0
      // 26e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43954 ]
      // 271: lload 2
      // 272: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: lload 13
      // 279: dup2_x1
      // 27a: pop2
      // 27b: bipush 2
      // 27c: anewarray 4
      // 27f: dup_x1
      // 280: swap
      // 281: bipush 1
      // 282: swap
      // 283: aastore
      // 284: dup_x2
      // 285: dup_x2
      // 286: pop
      // 287: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28a: bipush 0
      // 28b: swap
      // 28c: aastore
      // 28d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43955 ]
      // 290: lload 2
      // 291: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: d2i
      // 297: i2f
      // 298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43956 ]
      // 29b: lload 2
      // 29c: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: aload 4
      // 2a3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5197 ]
      // 2a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43957 ]
      // 2a9: lload 2
      // 2aa: lxor
      // 2ab: invokedynamic r (IJ)Ljava/lang/String; bsm=dev/krypton/7X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: aload 0
      // 2b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43958 ]
      // 2b4: lload 2
      // 2b5: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: aload 0
      // 2bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43959 ]
      // 2be: lload 2
      // 2bf: invokedynamic Ë (Ljava/lang/Object;JJ)F bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: aload 0
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43960 ]
      // 2c8: lload 2
      // 2c9: invokedynamic Ë (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5198 ]
      // 2d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43961 ]
      // 2d4: lload 2
      // 2d5: lxor
      // 2d6: invokedynamic r (IJ)Ljava/lang/String; bsm=dev/krypton/7X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: lload 11
      // 2dd: bipush 7
      // 2df: anewarray 4
      // 2e2: dup_x2
      // 2e3: dup_x2
      // 2e4: pop
      // 2e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e8: bipush 6
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x1
      // 2ed: swap
      // 2ee: bipush 5
      // 2ef: swap
      // 2f0: aastore
      // 2f1: dup_x1
      // 2f2: swap
      // 2f3: bipush 4
      // 2f4: swap
      // 2f5: aastore
      // 2f6: dup_x1
      // 2f7: swap
      // 2f8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2fb: bipush 3
      // 2fc: swap
      // 2fd: aastore
      // 2fe: dup_x1
      // 2ff: swap
      // 300: bipush 2
      // 301: swap
      // 302: aastore
      // 303: dup_x1
      // 304: swap
      // 305: bipush 1
      // 306: swap
      // 307: aastore
      // 308: dup_x1
      // 309: swap
      // 30a: bipush 0
      // 30b: swap
      // 30c: aastore
      // 30d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 43962 ]
      // 310: lload 2
      // 311: invokedynamic E (Ljava/lang/Object;JJ)V bsm=dev/krypton/7X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: return
   }

   static {
      a();
      long var11 = a ^ 134786039483493L;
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
      String var17 = "@(j×Ù\u0006³\"ÒÔ\u0095O\u009cþsÍ\u0010\u008aý\u0018I\u0002##ÏÚ\u000eA×»\"Ò\u009c";
      int var19 = "@(j×Ù\u0006³\"ÒÔ\u0095O\u009cþsÍ\u0010\u008aý\u0018I\u0002##ÏÚ\u000eA×»\"Ò\u009c".length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0084\u0095·Du[\u0004\u0006\u001eÝc\u0006\u0089\u000eHÀ\u0093ÌV\u00ad·âu\u0081";
                     int var5 = "\u0084\u0095·Du[\u0004\u0006\u001eÝc\u0006\u0089\u000eHÀ\u0093ÌV\u00ad·âu\u0081".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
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
                        long var10004 = (var10[0] & 255L) << 56
                           | (var10[1] & 255L) << 48
                           | (var10[2] & 255L) << 40
                           | (var10[3] & 255L) << 32
                           | (var10[4] & 255L) << 24
                           | (var10[5] & 255L) << 16
                           | (var10[6] & 255L) << 8
                           | var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     e = var6;
                     f = new Long[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = " ×&°9¾Á)r['r\u001f/Îu\u0010¹ojÌÛ¶B\u0018S\u009a\n\u0094ÿ=\u009f{";
                  var19 = " ×&°9¾Á)r['r\u001f/Îu\u0010¹ojÌÛ¶B\u0018S\u009a\n\u0094ÿ=\u009f{".length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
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
         if ((var5 = (int)Constants.ci<"c",5199>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43963>()) ^ (int)Constants.ci<"c",5200>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",26729>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26730>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",26731>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",26732>());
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
            (String)Constants.cs<"c",26733>() + (String)Constants.cs<"c",26734>() + var1 + (String)Constants.cs<"c",26735>() + var2.toString(), var5
         );
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",43964>()) ^ (int)Constants.ci<"c",5201>();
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
                  Cipher.getInstance((String)Constants.cs<"c",26736>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",26737>()),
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
            throw new RuntimeException((String)Constants.cs<"c",26738>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",43965>()) << 56
            | (var10[1] & (long)Constants.cl<"c",43966>()) << 48
            | (var10[2] & (long)Constants.cl<"c",43967>()) << 40
            | (var10[3] & (long)Constants.cl<"c",43968>()) << 32
            | (var10[4] & (long)Constants.cl<"c",43969>()) << 24
            | (var10[5] & (long)Constants.cl<"c",43970>()) << 16
            | (var10[6] & (long)Constants.cl<"c",43971>()) << 8
            | var10[7] & (long)Constants.cl<"c",43972>();
         f[var3] = var15;
      }

      return f[var3];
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
            (String)Constants.cs<"c",26739>() + (String)Constants.cs<"c",26740>() + var1 + (String)Constants.cs<"c",26741>() + var2.toString(), var5
         );
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 29;
               case 2 -> 18;
               case 3 -> 46;
               case 4 -> 32;
               case 5 -> 8;
               case 6 -> 0;
               case 7 -> 45;
               case 8 -> 37;
               case 9 -> 51;
               case 10 -> 19;
               case 11 -> 12;
               case 12 -> 9;
               case 13 -> 56;
               case 14 -> 53;
               case 15 -> 22;
               case 16 -> 44;
               case 17 -> 26;
               case 18 -> 39;
               case 19 -> 7;
               case 20 -> 36;
               case 21 -> 17;
               case 22 -> 3;
               case 23 -> 60;
               case 24 -> 49;
               case 25 -> 52;
               case 26 -> 10;
               case 27 -> 27;
               case 28 -> 59;
               case 29 -> 62;
               case 30 -> 63;
               case 31 -> 55;
               case 32 -> 43;
               case 33 -> 23;
               case 34 -> 15;
               case 35 -> 54;
               case 36 -> 30;
               case 37 -> 16;
               case 38 -> 40;
               case 39 -> 6;
               case 40 -> 25;
               case 41 -> 21;
               case 42 -> 13;
               case 43 -> 33;
               case 44 -> 57;
               case 45 -> 5;
               case 46 -> 42;
               case 47 -> 28;
               case 48 -> 34;
               case 49 -> 11;
               case 50 -> 1;
               case 51 -> 35;
               case 52 -> 31;
               case 53 -> 24;
               case 54 -> 41;
               case 55 -> 50;
               case 56 -> 4;
               case 57 -> 14;
               case 58 -> 61;
               case 59 -> 58;
               case 60 -> 38;
               case 61 -> 2;
               case 62 -> 47;
               default -> 48;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = h;
      h[0] = (String)Constants.cs<"c",26742>();
      var10000[1] = (String)Constants.cs<"c",26743>();
      var10000[2] = void.class;
      i[2] = (String)Constants.cs<"c",26744>();
      var10000[3] = (String)Constants.cs<"c",26745>();
      var10000[4] = double.class;
      i[4] = (String)Constants.cs<"c",26746>();
      var10000[5] = (String)Constants.cs<"c",26747>();
      var10000[6] = (String)Constants.cs<"c",26748>();
      var10000[7] = (String)Constants.cs<"c",26749>();
      var10000[8] = (String)Constants.cs<"c",26750>();
      var10000[9] = (String)Constants.cs<"c",26751>();
      var10000[10] = long.class;
      i[10] = (String)Constants.cs<"c",26752>();
      var10000[11] = (String)Constants.cs<"c",26753>();
      var10000[12] = (String)Constants.cs<"c",26754>();
      var10000[13] = (String)Constants.cs<"c",26755>();
      var10000[14] = boolean.class;
      i[14] = (String)Constants.cs<"c",26756>();
      var10000[15] = float.class;
      i[15] = (String)Constants.cs<"c",26757>();
      var10000[16] = (String)Constants.cs<"c",26758>();
      var10000[17] = (String)Constants.cs<"c",26759>();
      var10000[18] = (String)Constants.cs<"c",26760>();
      var10000[19] = (String)Constants.cs<"c",26761>();
      var10000[20] = (String)Constants.cs<"c",26762>();
      var10000[21] = (String)Constants.cs<"c",26763>();
      var10000[22] = (String)Constants.cs<"c",26764>();
      var10000[23] = (String)Constants.cs<"c",26765>();
      var10000[24] = (String)Constants.cs<"c",26766>();
      var10000[25] = (String)Constants.cs<"c",26767>();
      var10000[26] = (String)Constants.cs<"c",26768>();
      var10000[27] = (String)Constants.cs<"c",26769>();
      var10000[28] = (String)Constants.cs<"c",26770>();
      var10000[29] = (String)Constants.cs<"c",26771>();
      var10000[30] = (String)Constants.cs<"c",26772>();
      var10000[31] = (String)Constants.cs<"c",26773>();
      var10000[32] = (String)Constants.cs<"c",26774>();
      var10000[33] = (String)Constants.cs<"c",26775>();
      var10000[34] = (String)Constants.cs<"c",26776>();
      var10000[35] = (String)Constants.cs<"c",26777>();
      var10000[36] = (String)Constants.cs<"c",26778>();
      var10000[37] = (String)Constants.cs<"c",26779>();
      var10000[38] = (String)Constants.cs<"c",26780>();
      var10000[39] = (String)Constants.cs<"c",26781>();
      var10000[40] = (String)Constants.cs<"c",26782>();
      var10000[41] = (String)Constants.cs<"c",26783>();
      var10000[42] = (String)Constants.cs<"c",26784>();
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",26785>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",26786>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",43973>(), 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",26787>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43974>(), 0L);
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
                     h[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",26788>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",26789>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",26790>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",43975>(), 0L);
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
         if (var8 != 203 && var8 != 'C' && var8 != 251 && var8 != 211) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",26791>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",26792>()))
            .append((String)Constants.cs<"c",26793>())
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
            (String)Constants.cs<"c",26794>() + (String)Constants.cs<"c",26795>() + var1 + (String)Constants.cs<"c",26796>() + var2.toString(), var5
         );
      }
   }
}
