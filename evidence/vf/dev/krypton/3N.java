package dev.krypton;

import com.google.gson.JsonObject;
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

public class 3N {
   private String 9;
   private String 4;
   private 4f 2;
   private 9k 8;
   private List 1;
   private static boolean 0;
   private static final long a = dev.krypton.d.a(2826242540231794475L, -2911500692539166949L, MethodHandles.lookup().lookupClass()).a(122395906566213L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[43];
   private static final String[] f = new String[43];

   public void _/* $VF was: 5*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = a ^ var3;
      b<"ç">(this, (String)var1[1], (long)Constants.cl<"c",13032>(), var3);
   }

   public void _/* $VF was: 1*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      b<"ç">(this, (String)var1[0], (long)Constants.cl<"c",13033>(), var3);
   }

   public void _/* $VF was: 7*/(Object[] param1) {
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
      // 0b: pop
      // 0c: getstatic dev/krypton/3N.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: invokestatic dev/krypton/3N.6 ()Z
      // 15: istore 6
      // 17: aload 0
      // 18: iload 6
      // 1a: ifeq 6a
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13034 ]
      // 20: lload 3
      // 21: lload 3
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13035 ]
      // 25: lcmp
      // 26: ifge 55
      // 29: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ifnonnull 50
      // 31: goto 38
      // 34: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: aload 0
      // 39: new dev/krypton/4f
      // 3c: dup
      // 3d: invokespecial dev/krypton/4f.<init> ()V
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13036 ]
      // 43: lload 3
      // 44: invokedynamic ç (Ljava/lang/Object;Ldev/krypton/4f;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 50
      // 4c: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: aload 0
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13037 ]
      // 54: lload 3
      // 55: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: aload 1
      // 5b: bipush 0
      // 5c: aaload
      // 5d: checkcast java/lang/String
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13038 ]
      // 63: lload 3
      // 64: invokedynamic ç (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 0
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13039 ]
      // 6d: lload 3
      // 6e: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: aload 1
      // 74: bipush 2
      // 75: aaload
      // 76: checkcast java/lang/String
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13040 ]
      // 7c: lload 3
      // 7d: invokedynamic ç (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: return
   }

   public void _/* $VF was: 9*/(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: pop
      // 0d: getstatic dev/krypton/3N.a J
      // 10: lload 4
      // 12: lxor
      // 13: lstore 4
      // 15: invokestatic dev/krypton/3N.6 ()Z
      // 18: istore 6
      // 1a: aload 0
      // 1b: iload 6
      // 1d: ifeq 72
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13041 ]
      // 23: lload 4
      // 25: lload 4
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13042 ]
      // 2a: lcmp
      // 2b: ifgt 5c
      // 2e: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ifnonnull 56
      // 36: goto 3d
      // 39: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c: athrow
      // 3d: aload 0
      // 3e: new dev/krypton/4f
      // 41: dup
      // 42: invokespecial dev/krypton/4f.<init> ()V
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13043 ]
      // 48: lload 4
      // 4a: invokedynamic ç (Ljava/lang/Object;Ldev/krypton/4f;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: goto 56
      // 52: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 55: athrow
      // 56: aload 0
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13044 ]
      // 5a: lload 4
      // 5c: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 1
      // 62: bipush 1
      // 63: aaload
      // 64: checkcast java/lang/String
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13045 ]
      // 6a: lload 4
      // 6c: invokedynamic ç (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aload 0
      // 72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13046 ]
      // 75: lload 4
      // 77: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 1
      // 7d: bipush 2
      // 7e: aaload
      // 7f: checkcast java/lang/String
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13047 ]
      // 85: lload 4
      // 87: invokedynamic ç (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: return
   }

   public void _/* $VF was: 3*/(Object[] param1) {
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
      // 0a: lstore 4
      // 0c: pop
      // 0d: getstatic dev/krypton/3N.a J
      // 10: lload 4
      // 12: lxor
      // 13: lstore 4
      // 15: invokestatic dev/krypton/3N.9 ()Z
      // 18: istore 6
      // 1a: aload 0
      // 1b: iload 6
      // 1d: ifne 4e
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13048 ]
      // 23: lload 4
      // 25: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ifnonnull 4d
      // 2d: goto 34
      // 30: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33: athrow
      // 34: aload 0
      // 35: new dev/krypton/9k
      // 38: dup
      // 39: invokespecial dev/krypton/9k.<init> ()V
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13049 ]
      // 3f: lload 4
      // 41: invokedynamic ç (Ljava/lang/Object;Ldev/krypton/9k;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: goto 4d
      // 49: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13050 ]
      // 51: lload 4
      // 53: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 1
      // 59: bipush 0
      // 5a: aaload
      // 5b: checkcast java/lang/Long
      // 5e: invokevirtual java/lang/Long.longValue ()J
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13051 ]
      // 64: lload 4
      // 66: invokedynamic Ò (JJJ)Ljava/lang/Long; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13052 ]
      // 6e: lload 4
      // 70: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Long;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: return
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
      // 0a: lstore 4
      // 0c: pop
      // 0d: getstatic dev/krypton/3N.a J
      // 10: lload 4
      // 12: lxor
      // 13: lstore 4
      // 15: invokestatic dev/krypton/3N.9 ()Z
      // 18: istore 6
      // 1a: aload 0
      // 1b: iload 6
      // 1d: ifne 4e
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13053 ]
      // 23: lload 4
      // 25: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ifnonnull 4d
      // 2d: goto 34
      // 30: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33: athrow
      // 34: aload 0
      // 35: new dev/krypton/9k
      // 38: dup
      // 39: invokespecial dev/krypton/9k.<init> ()V
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13054 ]
      // 3f: lload 4
      // 41: invokedynamic ç (Ljava/lang/Object;Ldev/krypton/9k;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: goto 4d
      // 49: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13055 ]
      // 51: lload 4
      // 53: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 1
      // 59: bipush 0
      // 5a: aaload
      // 5b: checkcast java/lang/Long
      // 5e: invokevirtual java/lang/Long.longValue ()J
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13056 ]
      // 64: lload 4
      // 66: invokedynamic Ò (JJJ)Ljava/lang/Long; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13057 ]
      // 6e: lload 4
      // 70: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Long;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: return
   }

   public void _/* $VF was: 6*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 2
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: pop
      // 0d: getstatic dev/krypton/3N.a J
      // 10: lload 4
      // 12: lxor
      // 13: lstore 4
      // 15: lload 4
      // 17: dup2
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13058 ]
      // 1b: lxor
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13059 ]
      // 1f: land
      // 20: lstore 6
      // 22: pop2
      // 23: invokestatic dev/krypton/3N.6 ()Z
      // 26: istore 8
      // 28: aload 0
      // 29: iload 8
      // 2b: ifeq 5c
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13060 ]
      // 31: lload 4
      // 33: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ifnonnull 5b
      // 3b: goto 42
      // 3e: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41: athrow
      // 42: aload 0
      // 43: new java/util/ArrayList
      // 46: dup
      // 47: invokespecial java/util/ArrayList.<init> ()V
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13061 ]
      // 4d: lload 4
      // 4f: invokedynamic ç (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: goto 5b
      // 57: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a: athrow
      // 5b: aload 0
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13062 ]
      // 5f: lload 4
      // 61: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: iload 8
      // 68: ifeq 92
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13063 ]
      // 6e: lload 4
      // 70: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: bipush 2
      // 76: if_icmpge b2
      // 79: goto 80
      // 7c: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f: athrow
      // 80: aload 0
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13064 ]
      // 84: lload 4
      // 86: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 91: athrow
      // 92: new dev/krypton/7U
      // 95: dup
      // 96: lload 6
      // 98: aload 1
      // 99: bipush 0
      // 9a: aaload
      // 9b: checkcast java/lang/String
      // 9e: aload 1
      // 9f: bipush 1
      // a0: aaload
      // a1: checkcast java/lang/String
      // a4: invokespecial dev/krypton/7U.<init> (JLjava/lang/String;Ljava/lang/String;)V
      // a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13065 ]
      // aa: lload 4
      // ac: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: pop
      // b2: return
   }

   public void _/* $VF was: 8*/(Object[] param1) {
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
      // 0c: bipush 2
      // 0d: aaload
      // 0e: checkcast java/lang/String
      // 11: astore 4
      // 13: dup
      // 14: bipush 0
      // 15: aaload
      // 16: checkcast java/lang/String
      // 19: astore 5
      // 1b: pop
      // 1c: getstatic dev/krypton/3N.a J
      // 1f: lload 2
      // 20: lxor
      // 21: lstore 2
      // 22: lload 2
      // 23: dup2
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13066 ]
      // 27: lxor
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13067 ]
      // 2b: land
      // 2c: lstore 6
      // 2e: pop2
      // 2f: invokestatic dev/krypton/3N.6 ()Z
      // 32: istore 8
      // 34: aload 0
      // 35: iload 8
      // 37: ifeq 66
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13068 ]
      // 3d: lload 2
      // 3e: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifnonnull 65
      // 46: goto 4d
      // 49: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c: athrow
      // 4d: aload 0
      // 4e: new java/util/ArrayList
      // 51: dup
      // 52: invokespecial java/util/ArrayList.<init> ()V
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13069 ]
      // 58: lload 2
      // 59: invokedynamic ç (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: goto 65
      // 61: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64: athrow
      // 65: aload 0
      // 66: iload 8
      // 68: ifeq e4
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13070 ]
      // 6e: lload 2
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13071 ]
      // 72: lcmp
      // 73: ifge c0
      // 76: lload 2
      // 77: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13072 ]
      // 7f: lload 2
      // 80: invokedynamic N (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ifeq bc
      // 88: goto 8f
      // 8b: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e: athrow
      // 8f: aload 0
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13073 ]
      // 93: lload 2
      // 94: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: new dev/krypton/7U
      // 9c: dup
      // 9d: lload 6
      // 9f: aload 5
      // a1: aload 4
      // a3: invokespecial dev/krypton/7U.<init> (JLjava/lang/String;Ljava/lang/String;)V
      // a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13074 ]
      // a9: lload 2
      // aa: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: pop
      // b0: iload 8
      // b2: ifne e5
      // b5: goto bc
      // b8: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bb: athrow
      // bc: aload 0
      // bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13075 ]
      // c0: lload 2
      // c1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6: bipush 0
      // c7: new dev/krypton/7U
      // ca: dup
      // cb: lload 6
      // cd: aload 5
      // cf: aload 4
      // d1: invokespecial dev/krypton/7U.<init> (JLjava/lang/String;Ljava/lang/String;)V
      // d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13076 ]
      // d7: lload 2
      // d8: invokedynamic N (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd: goto e4
      // e0: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e3: athrow
      // e4: pop
      // e5: return
   }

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
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/String
      // 012: astore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/String
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic dev/krypton/3N.a J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13077 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13078 ]
      // 02d: land
      // 02e: lstore 6
      // 030: pop2
      // 031: invokestatic dev/krypton/3N.9 ()Z
      // 034: istore 8
      // 036: aload 0
      // 037: iload 8
      // 039: ifne 06a
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13079 ]
      // 03f: lload 4
      // 041: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifnonnull 069
      // 049: goto 050
      // 04c: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04f: athrow
      // 050: aload 0
      // 051: new java/util/ArrayList
      // 054: dup
      // 055: invokespecial java/util/ArrayList.<init> ()V
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13080 ]
      // 05b: lload 4
      // 05d: invokedynamic ç (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: goto 069
      // 065: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 068: athrow
      // 069: aload 0
      // 06a: iload 8
      // 06c: ifne 0f5
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13081 ]
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13082 ]
      // 075: lload 4
      // 077: lcmp
      // 078: iflt 0d1
      // 07b: lload 4
      // 07d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13083 ]
      // 085: lload 4
      // 087: invokedynamic N (Ljava/lang/Object;JJ)I bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: bipush 2
      // 08d: if_icmpge 0cd
      // 090: goto 097
      // 093: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 096: athrow
      // 097: aload 0
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13084 ]
      // 09b: lload 4
      // 09d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: new dev/krypton/7U
      // 0a5: dup
      // 0a6: lload 6
      // 0a8: aload 3
      // 0a9: aload 2
      // 0aa: invokespecial dev/krypton/7U.<init> (JLjava/lang/String;Ljava/lang/String;)V
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13085 ]
      // 0b0: lload 4
      // 0b2: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: pop
      // 0b8: lload 4
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13086 ]
      // 0bd: lcmp
      // 0be: ifge 0f6
      // 0c1: iload 8
      // 0c3: ifeq 0f6
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13087 ]
      // 0d1: lload 4
      // 0d3: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: bipush 1
      // 0d9: new dev/krypton/7U
      // 0dc: dup
      // 0dd: lload 6
      // 0df: aload 3
      // 0e0: aload 2
      // 0e1: invokespecial dev/krypton/7U.<init> (JLjava/lang/String;Ljava/lang/String;)V
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13088 ]
      // 0e7: lload 4
      // 0e9: invokedynamic N (Ljava/lang/Object;ILjava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: pop
      // 0f6: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 0f9: ifnonnull 114
      // 0fc: iload 8
      // 0fe: ifeq 110
      // 101: goto 108
      // 104: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 107: athrow
      // 108: bipush 0
      // 109: goto 111
      // 10c: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10f: athrow
      // 110: bipush 1
      // 111: invokestatic dev/krypton/3N.0 (Z)V
      // 114: return
   }

   public void _/* $VF was: 0*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/3N.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/3N.6 ()Z
      // 15: istore 4
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 38
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13089 ]
      // 20: lload 2
      // 21: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifnull 4a
      // 29: goto 30
      // 2c: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f: athrow
      // 30: aload 0
      // 31: goto 38
      // 34: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13090 ]
      // 3b: lload 2
      // 3c: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13091 ]
      // 44: lload 2
      // 45: invokedynamic N (Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: return
   }

   public JsonObject _/* $VF was: 0*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/3N.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/3N.6 ()Z
      // 015: istore 4
      // 017: new com/google/gson/JsonObject
      // 01a: dup
      // 01b: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01e: astore 5
      // 020: aload 0
      // 021: iload 4
      // 023: ifeq 063
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13092 ]
      // 029: lload 2
      // 02a: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ifnull 062
      // 032: goto 039
      // 035: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 038: athrow
      // 039: aload 5
      // 03b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1536 ]
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13093 ]
      // 041: lload 2
      // 042: lxor
      // 043: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: aload 0
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13094 ]
      // 04c: lload 2
      // 04d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13095 ]
      // 055: lload 2
      // 056: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: goto 062
      // 05e: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 061: athrow
      // 062: aload 0
      // 063: iload 4
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13096 ]
      // 068: lload 2
      // 069: lcmp
      // 06a: ifle 0af
      // 06d: ifeq 0ad
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13097 ]
      // 073: lload 2
      // 074: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ifnull 0ac
      // 07c: goto 083
      // 07f: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 082: athrow
      // 083: aload 5
      // 085: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1537 ]
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13098 ]
      // 08b: lload 2
      // 08c: lxor
      // 08d: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: aload 0
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13099 ]
      // 096: lload 2
      // 097: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13100 ]
      // 09f: lload 2
      // 0a0: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: goto 0ac
      // 0a8: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: iload 4
      // 0af: lload 2
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13101 ]
      // 0b3: lcmp
      // 0b4: ifgt 247
      // 0b7: ifeq 245
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13102 ]
      // 0bd: lload 2
      // 0be: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifnull 244
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: new com/google/gson/JsonObject
      // 0d0: dup
      // 0d1: invokespecial com/google/gson/JsonObject.<init> ()V
      // 0d4: astore 6
      // 0d6: aload 0
      // 0d7: lload 2
      // 0d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13103 ]
      // 0db: lcmp
      // 0dc: ifge 133
      // 0df: iload 4
      // 0e1: ifeq 133
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13104 ]
      // 0e7: lload 2
      // 0e8: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13105 ]
      // 0f0: lload 2
      // 0f1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ifnull 132
      // 0f9: goto 100
      // 0fc: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ff: athrow
      // 100: aload 6
      // 102: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1538 ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13106 ]
      // 108: lload 2
      // 109: lxor
      // 10a: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13107 ]
      // 113: lload 2
      // 114: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13108 ]
      // 11c: lload 2
      // 11d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13109 ]
      // 125: lload 2
      // 126: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 131: athrow
      // 132: aload 0
      // 133: iload 4
      // 135: lload 2
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13110 ]
      // 139: lcmp
      // 13a: ifge 191
      // 13d: ifeq 18f
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13111 ]
      // 143: lload 2
      // 144: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13112 ]
      // 14c: lload 2
      // 14d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: ifnull 18e
      // 155: goto 15c
      // 158: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15b: athrow
      // 15c: aload 6
      // 15e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1539 ]
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13113 ]
      // 164: lload 2
      // 165: lxor
      // 166: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aload 0
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13114 ]
      // 16f: lload 2
      // 170: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13115 ]
      // 178: lload 2
      // 179: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13116 ]
      // 181: lload 2
      // 182: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 18d: athrow
      // 18e: aload 0
      // 18f: iload 4
      // 191: ifeq 1e3
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13117 ]
      // 197: lload 2
      // 198: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13118 ]
      // 1a0: lload 2
      // 1a1: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ifnull 1e2
      // 1a9: goto 1b0
      // 1ac: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1af: athrow
      // 1b0: aload 6
      // 1b2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1540 ]
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13119 ]
      // 1b8: lload 2
      // 1b9: lxor
      // 1ba: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: aload 0
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13120 ]
      // 1c3: lload 2
      // 1c4: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13121 ]
      // 1cc: lload 2
      // 1cd: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13122 ]
      // 1d5: lload 2
      // 1d6: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: goto 1e2
      // 1de: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e1: athrow
      // 1e2: aload 0
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13123 ]
      // 1e6: lload 2
      // 1e7: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13124 ]
      // 1ef: lload 2
      // 1f0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ifnull 22a
      // 1f8: aload 6
      // 1fa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1541 ]
      // 1fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13125 ]
      // 200: lload 2
      // 201: lxor
      // 202: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: aload 0
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13126 ]
      // 20b: lload 2
      // 20c: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/4f; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13127 ]
      // 214: lload 2
      // 215: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13128 ]
      // 21d: lload 2
      // 21e: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: goto 22a
      // 226: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 229: athrow
      // 22a: aload 5
      // 22c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1542 ]
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13129 ]
      // 232: lload 2
      // 233: lxor
      // 234: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: aload 6
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13130 ]
      // 23e: lload 2
      // 23f: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 0
      // 245: iload 4
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13131 ]
      // 24a: lload 2
      // 24b: lcmp
      // 24c: iflt 32f
      // 24f: ifeq 32d
      // 252: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13132 ]
      // 255: lload 2
      // 256: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ifnull 32c
      // 25e: goto 265
      // 261: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 264: athrow
      // 265: new com/google/gson/JsonObject
      // 268: dup
      // 269: invokespecial com/google/gson/JsonObject.<init> ()V
      // 26c: astore 6
      // 26e: aload 0
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13133 ]
      // 272: lload 2
      // 273: lcmp
      // 274: iflt 2cb
      // 277: iload 4
      // 279: ifeq 2cb
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13134 ]
      // 27f: lload 2
      // 280: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13135 ]
      // 288: lload 2
      // 289: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Long; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: ifnull 2ca
      // 291: goto 298
      // 294: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 297: athrow
      // 298: aload 6
      // 29a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1543 ]
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13136 ]
      // 2a0: lload 2
      // 2a1: lxor
      // 2a2: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: aload 0
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13137 ]
      // 2ab: lload 2
      // 2ac: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13138 ]
      // 2b4: lload 2
      // 2b5: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Long; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13139 ]
      // 2bd: lload 2
      // 2be: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: goto 2ca
      // 2c6: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c9: athrow
      // 2ca: aload 0
      // 2cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13140 ]
      // 2ce: lload 2
      // 2cf: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13141 ]
      // 2d7: lload 2
      // 2d8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Long; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: ifnull 312
      // 2e0: aload 6
      // 2e2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1544 ]
      // 2e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13142 ]
      // 2e8: lload 2
      // 2e9: lxor
      // 2ea: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: aload 0
      // 2f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13143 ]
      // 2f3: lload 2
      // 2f4: invokedynamic $ (Ljava/lang/Object;JJ)Ldev/krypton/9k; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13144 ]
      // 2fc: lload 2
      // 2fd: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Long; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13145 ]
      // 305: lload 2
      // 306: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: goto 312
      // 30e: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 311: athrow
      // 312: aload 5
      // 314: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1545 ]
      // 317: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13146 ]
      // 31a: lload 2
      // 31b: lxor
      // 31c: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: aload 6
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13147 ]
      // 326: lload 2
      // 327: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: aload 0
      // 32d: iload 4
      // 32f: ifeq 34d
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13148 ]
      // 335: lload 2
      // 336: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: ifnull 43c
      // 33e: goto 345
      // 341: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 344: athrow
      // 345: aload 0
      // 346: goto 34d
      // 349: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34c: athrow
      // 34d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13149 ]
      // 350: lload 2
      // 351: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13150 ]
      // 359: lload 2
      // 35a: invokedynamic N (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: ifne 43c
      // 362: new com/google/gson/JsonArray
      // 365: dup
      // 366: invokespecial com/google/gson/JsonArray.<init> ()V
      // 369: astore 6
      // 36b: aload 0
      // 36c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13151 ]
      // 36f: lload 2
      // 370: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13152 ]
      // 378: lload 2
      // 379: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: astore 7
      // 380: aload 7
      // 382: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13153 ]
      // 385: lload 2
      // 386: invokedynamic N (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: ifeq 422
      // 38e: aload 7
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13154 ]
      // 393: lload 2
      // 394: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: checkcast dev/krypton/7U
      // 39c: astore 8
      // 39e: iload 4
      // 3a0: new com/google/gson/JsonObject
      // 3a3: dup
      // 3a4: invokespecial com/google/gson/JsonObject.<init> ()V
      // 3a7: astore 9
      // 3a9: lload 2
      // 3aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13155 ]
      // 3ad: lcmp
      // 3ae: ifge 409
      // 3b1: ifeq 43c
      // 3b4: aload 9
      // 3b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1546 ]
      // 3b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13156 ]
      // 3bc: lload 2
      // 3bd: lxor
      // 3be: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: aload 8
      // 3c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13157 ]
      // 3c8: lload 2
      // 3c9: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13158 ]
      // 3d1: lload 2
      // 3d2: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: iload 4
      // 3d9: aload 9
      // 3db: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1547 ]
      // 3de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13159 ]
      // 3e1: lload 2
      // 3e2: lxor
      // 3e3: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: aload 8
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13160 ]
      // 3ed: lload 2
      // 3ee: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13161 ]
      // 3f6: lload 2
      // 3f7: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: aload 6
      // 3fe: aload 9
      // 400: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13162 ]
      // 403: lload 2
      // 404: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: ifne 380
      // 40c: lload 2
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13163 ]
      // 410: lcmp
      // 411: ifge 39e
      // 414: goto 41b
      // 417: invokestatic dev/krypton/3N.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41a: athrow
      // 41b: bipush 1
      // 41c: anewarray 50
      // 41f: invokestatic dev/krypton/0Z.7 ([Ljava/lang/String;)V
      // 422: aload 5
      // 424: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1548 ]
      // 427: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13164 ]
      // 42a: lload 2
      // 42b: lxor
      // 42c: invokedynamic l (IJ)Ljava/lang/String; bsm=dev/krypton/3N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: aload 6
      // 433: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13165 ]
      // 436: lload 2
      // 437: invokedynamic N (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3N.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43c: aload 5
      // 43e: invokestatic dev/krypton/Ik.presence (Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;
      // 441: areturn
   }

   public static void _/* $VF was: 0*/(boolean var0) {
      0 = var0;
   }

   public static boolean _/* $VF was: 6*/() {
      return 0;
   }

   public static boolean _/* $VF was: 9*/() {
      boolean var0 = 6();
      return !var0;
   }

   static {
      a();
      0(true);
      long var0 = a ^ 120529830912322L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[13];
      int var7 = 0;
      String var6 = "]Ì¯\u0017t$ÒÑó\u008fÁ+¯Ö\u008d\u0080ÁJ\u0015?Ð5Õ\u001bâ\u0010\u009eCj(«\u0088\u0010åw»QEz\u0098Á\u0098¡:{¬³úZ\u0010êF[+5îüÖø{ÒAÌÖ¡\u0086\u0018\u0001Õ\u0019Â\u00952ÁÙVÞ÷U;\u0094;\\Õ\u0091\u00172«\u0095\u000f\u0015 G\u009bç3[^É6\u008f¯¡³¡\u009aß\u0086¯uØ\u0080Nµ£[2Å²j¡¬\u007fÔ\u0010÷¯^MÓÙíÂ\u008e¥\u0006läÖÒ\\\u0010\tBÊÒÂÚ\u0015®)\u0016¯\u008aàôg\u00ad\u0010X\u0099P0ÿow\u0099ÿ^Û\u0003x½zÔ\u0010ÿh\u009b\u009fJ0s©Ú¶eØ$kg\u000f\u0010=ìÃ-Ün\u009dÒ£\u0094[#XÁ>F\u0010\r«X#ø?\u00076D8Ad\u0093ÐDi";
      int var8 = "]Ì¯\u0017t$ÒÑó\u008fÁ+¯Ö\u008d\u0080ÁJ\u0015?Ð5Õ\u001bâ\u0010\u009eCj(«\u0088\u0010åw»QEz\u0098Á\u0098¡:{¬³úZ\u0010êF[+5îüÖø{ÒAÌÖ¡\u0086\u0018\u0001Õ\u0019Â\u00952ÁÙVÞ÷U;\u0094;\\Õ\u0091\u00172«\u0095\u000f\u0015 G\u009bç3[^É6\u008f¯¡³¡\u009aß\u0086¯uØ\u0080Nµ£[2Å²j¡¬\u007fÔ\u0010÷¯^MÓÙíÂ\u008e¥\u0006läÖÒ\\\u0010\tBÊÒÂÚ\u0015®)\u0016¯\u008aàôg\u00ad\u0010X\u0099P0ÿow\u0099ÿ^Û\u0003x½zÔ\u0010ÿh\u009b\u009fJ0s©Ú¶eØ$kg\u000f\u0010=ìÃ-Ün\u009dÒ£\u0094[#XÁ>F\u0010\r«X#ø?\u00076D8Ad\u0093ÐDi"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[13];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "½¦ÙÅJ¤\u001b\u0002«º\u0080{Ô\u001cøal\u0080Ñ\u0083xi\u008dpø\u009e\u0082\u0081ùñ4¶\u0018CPD2F¤\u0010\u009a4U\u001a¾£\u0018?\u0006\u0090jèÍ\u0005Ñ@>";
                  var8 = "½¦ÙÅJ¤\u001b\u0002«º\u0080{Ô\u001cøal\u0080Ñ\u0083xi\u008dpø\u009e\u0082\u0081ùñ4¶\u0018CPD2F¤\u0010\u009a4U\u001a¾£\u0018?\u0006\u0090jèÍ\u0005Ñ@>"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
         if ((var5 = (int)Constants.ci<"c",1549>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",13166>()) ^ (int)Constants.ci<"c",1550>();
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",7720>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",7721>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",7722>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",7723>());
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
            (String)Constants.cs<"c",7724>() + (String)Constants.cs<"c",7725>() + var1 + (String)Constants.cs<"c",7726>() + var2.toString(), var5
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
               case 0 -> 56;
               case 1 -> 23;
               case 2 -> 40;
               case 3 -> 24;
               case 4 -> 43;
               case 5 -> 13;
               case 6 -> 10;
               case 7 -> 53;
               case 8 -> 51;
               case 9 -> 55;
               case 10 -> 4;
               case 11 -> 9;
               case 12 -> 0;
               case 13 -> 42;
               case 14 -> 63;
               case 15 -> 32;
               case 16 -> 7;
               case 17 -> 58;
               case 18 -> 62;
               case 19 -> 3;
               case 20 -> 33;
               case 21 -> 52;
               case 22 -> 61;
               case 23 -> 39;
               case 24 -> 29;
               case 25 -> 44;
               case 26 -> 57;
               case 27 -> 17;
               case 28 -> 48;
               case 29 -> 22;
               case 30 -> 30;
               case 31 -> 47;
               case 32 -> 8;
               case 33 -> 34;
               case 34 -> 16;
               case 35 -> 41;
               case 36 -> 26;
               case 37 -> 2;
               case 38 -> 15;
               case 39 -> 11;
               case 40 -> 60;
               case 41 -> 28;
               case 42 -> 14;
               case 43 -> 12;
               case 44 -> 45;
               case 45 -> 5;
               case 46 -> 27;
               case 47 -> 50;
               case 48 -> 6;
               case 49 -> 21;
               case 50 -> 18;
               case 51 -> 20;
               case 52 -> 36;
               case 53 -> 37;
               case 54 -> 19;
               case 55 -> 54;
               case 56 -> 49;
               case 57 -> 46;
               case 58 -> 59;
               case 59 -> 31;
               case 60 -> 1;
               case 61 -> 35;
               case 62 -> 38;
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
      e[0] = (String)Constants.cs<"c",7727>();
      var10000[1] = int.class;
      f[1] = (String)Constants.cs<"c",7728>();
      var10000[2] = (String)Constants.cs<"c",7729>();
      var10000[3] = boolean.class;
      f[3] = (String)Constants.cs<"c",7730>();
      var10000[4] = (String)Constants.cs<"c",7731>();
      var10000[5] = (String)Constants.cs<"c",7732>();
      var10000[6] = (String)Constants.cs<"c",7733>();
      var10000[7] = (String)Constants.cs<"c",7734>();
      var10000[8] = (String)Constants.cs<"c",7735>();
      var10000[9] = void.class;
      f[9] = (String)Constants.cs<"c",7736>();
      var10000[10] = (String)Constants.cs<"c",7737>();
      var10000[11] = (String)Constants.cs<"c",7738>();
      var10000[12] = (String)Constants.cs<"c",7739>();
      var10000[13] = (String)Constants.cs<"c",7740>();
      var10000[14] = (String)Constants.cs<"c",7741>();
      var10000[15] = (String)Constants.cs<"c",7742>();
      var10000[16] = long.class;
      f[16] = (String)Constants.cs<"c",7743>();
      var10000[17] = (String)Constants.cs<"c",7744>();
      var10000[18] = (String)Constants.cs<"c",7745>();
      var10000[19] = (String)Constants.cs<"c",7746>();
      var10000[20] = (String)Constants.cs<"c",7747>();
      var10000[21] = (String)Constants.cs<"c",7748>();
      var10000[22] = (String)Constants.cs<"c",7749>();
      var10000[23] = (String)Constants.cs<"c",7750>();
      var10000[24] = (String)Constants.cs<"c",7751>();
      var10000[25] = (String)Constants.cs<"c",7752>();
      var10000[26] = (String)Constants.cs<"c",7753>();
      var10000[27] = (String)Constants.cs<"c",7754>();
      var10000[28] = (String)Constants.cs<"c",7755>();
      var10000[29] = (String)Constants.cs<"c",7756>();
      var10000[30] = (String)Constants.cs<"c",7757>();
      var10000[31] = (String)Constants.cs<"c",7758>();
      var10000[32] = (String)Constants.cs<"c",7759>();
      var10000[33] = (String)Constants.cs<"c",7760>();
      var10000[34] = (String)Constants.cs<"c",7761>();
      var10000[35] = (String)Constants.cs<"c",7762>();
      var10000[36] = (String)Constants.cs<"c",7763>();
      var10000[37] = (String)Constants.cs<"c",7764>();
      var10000[38] = (String)Constants.cs<"c",7765>();
      var10000[39] = (String)Constants.cs<"c",7766>();
      var10000[40] = (String)Constants.cs<"c",7767>();
      var10000[41] = (String)Constants.cs<"c",7768>();
      var10000[42] = (String)Constants.cs<"c",7769>();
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

            if (var12.getName().equals((String)Constants.cs<"c",7770>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",7771>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",13167>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",7772>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",13168>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",7773>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",7774>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",7775>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",13169>(), 0L);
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
         if (var8 != '$' && var8 != 231 && var8 != (int)Constants.ci<"c",1551>() && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 210) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == (int)Constants.ci<"c",1552>()) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",7776>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",7777>()))
            .append((String)Constants.cs<"c",7778>())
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
            (String)Constants.cs<"c",7779>() + (String)Constants.cs<"c",7780>() + var1 + (String)Constants.cs<"c",7781>() + var2.toString(), var5
         );
      }
   }
}
