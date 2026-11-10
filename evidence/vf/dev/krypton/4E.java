package dev.krypton;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class 4e extends 4q {
   private final List 7;
   private final Set 9;
   private final int 3;
   public int 4;
   private static final long a = dev.krypton.d.a(1293436080709868950L, 6645711515424669605L, MethodHandles.lookup().lookupClass()).a(93720637592921L);
   private static final long b;
   private static final Object[] g = new Object[53];
   private static final String[] h = new String[53];

   public _e/* $VF was: 4e*/(byte var1, int var2, Enum var3, int var4, Class var5, int var6) {
      long var7 = ((long)var1 << 56 | (long)var4 << 32 >>> 8 | (long)var6 << 40 >>> 40) ^ a;
      long var9 = (var7 ^ (long)Constants.cl<"c",20432>()) & (long)Constants.cl<"c",20433>();
      super(var2, var9);
      this.9 = new HashSet();
      Enum[] var11 = (Enum[])b<"Y">(var5, (long)Constants.cl<"c",20434>(), var7);
      this.7 = b<"þ">(var11, (long)Constants.cl<"c",20435>(), var7);
      b<"$">(
         this, b<"Y">(b<"s">(this, (long)Constants.cl<"c",20436>(), var7), var3, (long)Constants.cl<"c",20437>(), var7), (long)Constants.cl<"c",20438>(), var7
      );
      this.3 = b<"s">(this, (long)Constants.cl<"c",20439>(), var7);
   }

   public Enum _/* $VF was: 6*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/4e.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/1Q.5 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 73
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20440 ]
      // 20: lload 2
      // 21: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iflt 6b
      // 29: goto 30
      // 2c: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f: athrow
      // 30: aload 0
      // 31: iload 4
      // 33: ifeq a3
      // 36: goto 3d
      // 39: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c: athrow
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20441 ]
      // 40: lload 2
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20442 ]
      // 44: lcmp
      // 45: ifgt 8a
      // 48: lload 2
      // 49: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: aload 0
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20443 ]
      // 52: lload 2
      // 53: invokedynamic s (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20444 ]
      // 5b: lload 2
      // 5c: invokedynamic Y (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: if_icmplt 86
      // 64: goto 6b
      // 67: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a: athrow
      // 6b: aload 0
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72: athrow
      // 73: aload 0
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20445 ]
      // 77: lload 2
      // 78: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20446 ]
      // 80: lload 2
      // 81: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: aload 0
      // 87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20447 ]
      // 8a: lload 2
      // 8b: invokedynamic s (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: aload 0
      // 91: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20448 ]
      // 94: lload 2
      // 95: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20449 ]
      // 9d: lload 2
      // 9e: invokedynamic Y (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: checkcast java/lang/Enum
      // a6: areturn
   }

   public void _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",20450>()) & (long)Constants.cl<"c",20451>();
      Object[] var10004 = new Object[]{null, b<"Y">(b<"s">(this, (long)Constants.cl<"c",20452>(), var2), var1[1], (long)Constants.cl<"c",20453>(), var2)};
      var10004[0] = var5;
      b<"Y">(this, var10004, (long)Constants.cl<"c",20454>(), var2);
   }

   public int _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"s">(this, (long)Constants.cl<"c",20455>(), var2);
   }

   public void _M/* $VF was: 5M*/(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic dev/krypton/4e.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: lload 3
      // 1d: dup2
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20456 ]
      // 21: lxor
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20457 ]
      // 25: land
      // 26: lstore 5
      // 28: pop2
      // 29: invokestatic dev/krypton/1Q.3 ()I
      // 2c: istore 7
      // 2e: aload 0
      // 2f: iload 2
      // 30: iload 7
      // 32: ifne 40
      // 35: iflt 75
      // 38: goto 3f
      // 3b: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e: athrow
      // 3f: iload 2
      // 40: iload 7
      // 42: lload 3
      // 43: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20458 ]
      // 46: lcmp
      // 47: ifgt 60
      // 4a: ifne 72
      // 4d: aload 0
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20459 ]
      // 51: lload 3
      // 52: invokedynamic s (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20460 ]
      // 5a: lload 3
      // 5b: invokedynamic Y (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: if_icmpge 75
      // 63: goto 6a
      // 66: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: iload 2
      // 6b: goto 72
      // 6e: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 71: athrow
      // 72: goto 7f
      // 75: aload 0
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20461 ]
      // 79: lload 3
      // 7a: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20462 ]
      // 82: lload 3
      // 83: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88: aload 0
      // 89: lload 5
      // 8b: bipush 1
      // 8c: anewarray 139
      // 8f: dup_x2
      // 90: dup_x2
      // 91: pop
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: bipush 0
      // 96: swap
      // 97: aastore
      // 98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20463 ]
      // 9b: lload 3
      // 9c: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: return
   }

   public int _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"s">(this, (long)Constants.cl<"c",20464>(), var2);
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
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/4e.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20465 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20466 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/1Q.5 ()I
      // 22: istore 6
      // 24: aload 0
      // 25: iload 6
      // 27: ifeq 84
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20467 ]
      // 2d: lload 2
      // 2e: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 0
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20468 ]
      // 37: lload 2
      // 38: invokedynamic s (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20469 ]
      // 40: lload 2
      // 41: invokedynamic Y (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: bipush 1
      // 47: isub
      // 48: if_icmpge 7c
      // 4b: goto 52
      // 4e: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 51: athrow
      // 52: aload 0
      // 53: lload 2
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20470 ]
      // 57: lcmp
      // 58: ifgt 92
      // 5b: dup
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20471 ]
      // 5f: lload 2
      // 60: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: bipush 1
      // 66: iadd
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20472 ]
      // 6a: lload 2
      // 6b: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: iload 6
      // 72: ifne 91
      // 75: goto 7c
      // 78: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7b: athrow
      // 7c: aload 0
      // 7d: goto 84
      // 80: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 83: athrow
      // 84: getstatic dev/krypton/4e.b J
      // 87: l2i
      // 88: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20473 ]
      // 8b: lload 2
      // 8c: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: aload 0
      // 92: lload 4
      // 94: bipush 1
      // 95: anewarray 139
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20474 ]
      // a4: lload 2
      // a5: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: return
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
      // 02: bipush 0
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 2
      // 0b: pop
      // 0c: getstatic dev/krypton/4e.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20475 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20476 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/1Q.3 ()I
      // 22: istore 6
      // 24: aload 0
      // 25: iload 6
      // 27: ifne 6f
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20477 ]
      // 2d: lload 2
      // 2e: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: ifle 67
      // 36: goto 3d
      // 39: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c: athrow
      // 3d: aload 0
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20478 ]
      // 41: lload 2
      // 42: lcmp
      // 43: ifle 8e
      // 46: dup
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20479 ]
      // 4a: lload 2
      // 4b: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: bipush 1
      // 51: isub
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20480 ]
      // 55: lload 2
      // 56: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: iload 6
      // 5d: ifeq 8d
      // 60: goto 67
      // 63: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 66: athrow
      // 67: aload 0
      // 68: goto 6f
      // 6b: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e: athrow
      // 6f: aload 0
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20481 ]
      // 73: lload 2
      // 74: invokedynamic s (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20482 ]
      // 7c: lload 2
      // 7d: invokedynamic Y (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: bipush 1
      // 83: isub
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20483 ]
      // 87: lload 2
      // 88: invokedynamic $ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: aload 0
      // 8e: lload 4
      // 90: bipush 1
      // 91: anewarray 139
      // 94: dup_x2
      // 95: dup_x2
      // 96: pop
      // 97: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a: bipush 0
      // 9b: swap
      // 9c: aastore
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20484 ]
      // a0: lload 2
      // a1: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: return
   }

   public boolean _/* $VF was: 5*/(Object[] param1) {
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
      // 0e: checkcast java/lang/Enum
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/4e.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic dev/krypton/1Q.3 ()I
      // 1d: istore 5
      // 1f: aload 4
      // 21: ifnull 5a
      // 24: aload 0
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20485 ]
      // 28: lload 2
      // 29: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: iload 5
      // 30: ifne 57
      // 33: goto 3a
      // 36: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 39: athrow
      // 3a: aload 4
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20486 ]
      // 3f: lload 2
      // 40: invokedynamic Y (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: if_icmpne 5a
      // 48: goto 4f
      // 4b: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e: athrow
      // 4f: bipush 1
      // 50: goto 57
      // 53: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 56: athrow
      // 57: goto 5b
      // 5a: bipush 0
      // 5b: ireturn
   }

   @Override
   public boolean _/* $VF was: 1*/(Object[] param1) {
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
      // 0c: invokestatic dev/krypton/1Q.5 ()I
      // 0f: istore 4
      // 11: aload 0
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20487 ]
      // 15: lload 2
      // 16: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: iload 4
      // 1d: lload 2
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20488 ]
      // 21: lcmp
      // 22: ifgt 32
      // 25: ifeq 44
      // 28: aload 0
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20489 ]
      // 2c: lload 2
      // 2d: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: if_icmpne 47
      // 35: goto 3c
      // 38: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b: athrow
      // 3c: bipush 1
      // 3d: goto 44
      // 40: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 43: athrow
      // 44: goto 48
      // 47: bipush 0
      // 48: ireturn
   }

   public List _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return b<"s">(this, (long)Constants.cl<"c",20490>(), var2);
   }

   @Override
   public native void _/* $VF was: 3*/(Object[] var1);

   @Override
   public native void _/* $VF was: 9*/(Object[] var1);

   @Override
   public void _/* $VF was: 0*/(Object[] var1) {
      long var3 = (Long)var1[0];
      int var2 = (Integer)var1[1];
      long var5 = var3 << 16 | (long)var2 << 48 >>> 48;
      long var7 = (var5 ^ (long)Constants.cl<"c",20491>()) & (long)Constants.cl<"c",20492>();
      Object[] var10004 = new Object[]{null, b<"s">(this, (long)Constants.cl<"c",20493>(), var5)};
      var10004[0] = var7;
      b<"Y">(this, var10004, (long)Constants.cl<"c",20494>(), var5);
   }

   public 4e _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = a ^ var3;
      b<"Y">(
         b<"s">(this, (long)Constants.cl<"c",20495>(), var3),
         b<"þ">(
            b<"Y">(b<"s">(this, (long)Constants.cl<"c",20496>(), var3), var1[0], (long)Constants.cl<"c",20497>(), var3), (long)Constants.cl<"c",20498>(), var3
         ),
         (long)Constants.cl<"c",20499>(),
         var3
      );
      return this;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public CompletableFuture _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",20500>()) & (long)Constants.cl<"c",20501>();
      long var6 = (var2 ^ (long)Constants.cl<"c",20502>()) & (long)Constants.cl<"c",20503>();
      long var8 = (var2 ^ (long)Constants.cl<"c",20504>()) & (long)Constants.cl<"c",20505>();
      long var10 = (var2 ^ (long)Constants.cl<"c",20506>()) & (long)Constants.cl<"c",20507>();
      CompletableFuture var13 = super.9(new Object[]{var8});
      int var10000 = 1Q.5();
      Iterator var14 = b<"Y">(b<"s">(this, (long)Constants.cl<"c",20508>(), var2), (long)Constants.cl<"c",20509>(), var2);
      int var12 = var10000;

      label40:
      while (b<"Y">(var14, (long)Constants.cl<"c",20510>(), var2)) {
         int var15 = b<"Y">((Integer)b<"Y">(var14, (long)Constants.cl<"c",20511>(), var2), (long)Constants.cl<"c",20512>(), var2);
         if (var2 >= (long)Constants.cl<"c",20513>()) {
            try {
               if (var12 != 0) {
                  continue;
               }
            } catch (2Q var18) {
               throw a(var18);
            }

            if ((long)Constants.cl<"c",20517>() >= var2) {
               break;
            }
         }

         do {
            try {
               byte var10001 = b<"Y">(this, new Object[]{var4}, (long)Constants.cl<"c",20514>(), var2);
               byte var10002 = b<"Y">(this, new Object[]{var6}, (long)Constants.cl<"c",20515>(), var2);
               Object[] var10005 = new Object[]{null, null, null, var15};
               var10005[2] = Integer.valueOf(var10002);
               var10005[1] = Integer.valueOf(var10001);
               var10005[0] = var10;
               CompletableFuture var19 = b<"þ">(var10005, (long)Constants.cl<"c",20516>(), var2);
               if (var12 == 0) {
                  return var19;
               }
            } catch (2Q var17) {
               throw a(var17);
            }

            try {
               if (var12 != 0) {
                  continue label40;
               }
            } catch (2Q var16) {
               throw a(var16);
            }
         } while ((long)Constants.cl<"c",20517>() < var2);
         break;
      }

      return var13;
   }

   @Override
   public String _/* $VF was: 2*/(Object[] param1) {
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
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20518 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20519 ]
      // 15: land
      // 16: lstore 4
      // 18: dup2
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20520 ]
      // 1c: lxor
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20521 ]
      // 20: land
      // 21: lstore 6
      // 23: pop2
      // 24: invokestatic dev/krypton/1Q.5 ()I
      // 27: istore 8
      // 29: aload 0
      // 2a: iload 8
      // 2c: ifeq b5
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20522 ]
      // 32: lload 2
      // 33: invokedynamic s (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: aload 0
      // 39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20523 ]
      // 3c: lload 2
      // 3d: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20524 ]
      // 45: lload 2
      // 46: invokedynamic þ (IJJ)Ljava/lang/Integer; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20525 ]
      // 4e: lload 2
      // 4f: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ifeq b4
      // 57: goto 5e
      // 5a: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5d: athrow
      // 5e: aload 0
      // 5f: aload 0
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20526 ]
      // 63: lload 2
      // 64: invokedynamic s (Ljava/lang/Object;JJ)I bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: lload 6
      // 6b: bipush 2
      // 6c: anewarray 139
      // 6f: dup_x2
      // 70: dup_x2
      // 71: pop
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: bipush 1
      // 76: swap
      // 77: aastore
      // 78: dup_x1
      // 79: swap
      // 7a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20527 ]
      // 83: lload 2
      // 84: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: iload 8
      // 8b: ifeq c7
      // 8e: goto 95
      // 91: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 94: athrow
      // 95: astore 9
      // 97: aload 9
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20528 ]
      // 9c: lload 2
      // 9d: lcmp
      // 9e: iflt af
      // a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20529 ]
      // a4: lload 2
      // a5: invokedynamic Y (Ljava/lang/Object;JJ)Z bsm=dev/krypton/4e.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: ifne b4
      // ad: aload 9
      // af: areturn
      // b0: invokestatic dev/krypton/4e.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // b3: athrow
      // b4: aload 0
      // b5: lload 4
      // b7: bipush 1
      // b8: anewarray 139
      // bb: dup_x2
      // bc: dup_x2
      // bd: pop
      // be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c1: bipush 0
      // c2: swap
      // c3: aastore
      // c4: invokespecial dev/krypton/4q.2 ([Ljava/lang/Object;)Ljava/lang/String;
      // c7: areturn
   }

   static {
      a.b804821ee8d998c32.a.init(4e.class, 16);
      b();
      long var0 = a ^ 61964179057020L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 4806780442777699421L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)(var4 >>> 56),
            (byte)(var4 >>> 48),
            (byte)(var4 >>> 40),
            (byte)(var4 >>> 32),
            (byte)(var4 >>> 24),
            (byte)(var4 >>> 16),
            (byte)(var4 >>> 8),
            (byte)var4
         }
      );
      long var7 = (var6[0] & 255L) << 56
         | (var6[1] & 255L) << 48
         | (var6[2] & 255L) << 40
         | (var6[3] & 255L) << 32
         | (var6[4] & 255L) << 24
         | (var6[5] & 255L) << 16
         | (var6[6] & 255L) << 8
         | var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 40;
               case 2 -> 9;
               case 3 -> 47;
               case 4 -> 43;
               case 5 -> 29;
               case 6 -> 24;
               case 7 -> 36;
               case 8 -> 13;
               case 9 -> 56;
               case 10 -> 58;
               case 11 -> 52;
               case 12 -> 49;
               case 13 -> 10;
               case 14 -> 7;
               case 15 -> 21;
               case 16 -> 61;
               case 17 -> 62;
               case 18 -> 35;
               case 19 -> 38;
               case 20 -> 11;
               case 21 -> 41;
               case 22 -> 59;
               case 23 -> 17;
               case 24 -> 27;
               case 25 -> 50;
               case 26 -> 33;
               case 27 -> 16;
               case 28 -> 45;
               case 29 -> 55;
               case 30 -> 4;
               case 31 -> 6;
               case 32 -> 15;
               case 33 -> 63;
               case 34 -> 2;
               case 35 -> 14;
               case 36 -> 46;
               case 37 -> 57;
               case 38 -> 18;
               case 39 -> 34;
               case 40 -> 23;
               case 41 -> 0;
               case 42 -> 8;
               case 43 -> 25;
               case 44 -> 26;
               case 45 -> 32;
               case 46 -> 22;
               case 47 -> 54;
               case 48 -> 19;
               case 49 -> 42;
               case 50 -> 51;
               case 51 -> 39;
               case 52 -> 48;
               case 53 -> 53;
               case 54 -> 44;
               case 55 -> 20;
               case 56 -> 5;
               case 57 -> 1;
               case 58 -> 37;
               case 59 -> 60;
               case 60 -> 28;
               case 61 -> 30;
               case 62 -> 12;
               default -> 3;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = g;
      g[0] = (String)Constants.cs<"c",11606>();
      var10000[1] = int.class;
      h[1] = (String)Constants.cs<"c",11607>();
      var10000[2] = (String)Constants.cs<"c",11608>();
      var10000[3] = void.class;
      h[3] = (String)Constants.cs<"c",11609>();
      var10000[4] = (String)Constants.cs<"c",11610>();
      var10000[5] = (String)Constants.cs<"c",11611>();
      var10000[6] = (String)Constants.cs<"c",11612>();
      var10000[7] = (String)Constants.cs<"c",11613>();
      var10000[8] = (String)Constants.cs<"c",11614>();
      var10000[9] = (String)Constants.cs<"c",11615>();
      var10000[10] = (String)Constants.cs<"c",11616>();
      var10000[11] = (String)Constants.cs<"c",11617>();
      var10000[12] = (String)Constants.cs<"c",11618>();
      var10000[13] = boolean.class;
      h[13] = (String)Constants.cs<"c",11619>();
      var10000[14] = (String)Constants.cs<"c",11620>();
      var10000[15] = (String)Constants.cs<"c",11621>();
      var10000[16] = (String)Constants.cs<"c",11622>();
      var10000[17] = (String)Constants.cs<"c",11623>();
      var10000[18] = byte.class;
      h[18] = (String)Constants.cs<"c",11624>();
      var10000[19] = (String)Constants.cs<"c",11625>();
      var10000[20] = (String)Constants.cs<"c",11626>();
      var10000[21] = (String)Constants.cs<"c",11627>();
      var10000[22] = (String)Constants.cs<"c",11628>();
      var10000[23] = (String)Constants.cs<"c",11629>();
      var10000[24] = (String)Constants.cs<"c",11630>();
      var10000[25] = (String)Constants.cs<"c",11631>();
      var10000[26] = (String)Constants.cs<"c",11632>();
      var10000[27] = (String)Constants.cs<"c",11633>();
      var10000[28] = (String)Constants.cs<"c",11634>();
      var10000[29] = (String)Constants.cs<"c",11635>();
      var10000[30] = (String)Constants.cs<"c",11636>();
      var10000[31] = (String)Constants.cs<"c",11637>();
      var10000[32] = (String)Constants.cs<"c",11638>();
      var10000[33] = (String)Constants.cs<"c",11639>();
      var10000[34] = (String)Constants.cs<"c",11640>();
      var10000[35] = (String)Constants.cs<"c",11641>();
      var10000[36] = (String)Constants.cs<"c",11642>();
      var10000[37] = (String)Constants.cs<"c",11643>();
      var10000[38] = (String)Constants.cs<"c",11644>();
      var10000[39] = (String)Constants.cs<"c",11645>();
      var10000[40] = (String)Constants.cs<"c",11646>();
      var10000[41] = (String)Constants.cs<"c",11647>();
      var10000[42] = (String)Constants.cs<"c",11648>();
      var10000[43] = (String)Constants.cs<"c",11649>();
      var10000[44] = (String)Constants.cs<"c",11650>();
      var10000[45] = (String)Constants.cs<"c",11651>();
      var10000[46] = (String)Constants.cs<"c",11652>();
      var10000[47] = (String)Constants.cs<"c",11653>();
      var10000[48] = (String)Constants.cs<"c",11654>();
      var10000[49] = (String)Constants.cs<"c",11655>();
      var10000[50] = (String)Constants.cs<"c",11656>();
      var10000[51] = (String)Constants.cs<"c",11657>();
      var10000[52] = (String)Constants.cs<"c",11658>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",11659>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",11660>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",20530>(), 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",11661>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20531>(), 0L);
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
                     g[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",11662>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",11663>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",11664>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20532>(), 0L);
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
         if (var8 != 's' && var8 != '$' && var8 != 243 && var8 != 194) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 254) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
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
            .append((String)Constants.cs<"c",11665>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",11666>()))
            .append((String)Constants.cs<"c",11667>())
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",11668>() + (String)Constants.cs<"c",11669>() + var1 + (String)Constants.cs<"c",11670>() + var2.toString(), var5
         );
      }
   }
}
