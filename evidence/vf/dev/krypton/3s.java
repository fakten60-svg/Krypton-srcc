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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_332;

public class 3S extends 3M {
   private static final int 9j;
   private final 4D 0;
   private final List 4;
   private final 3_ 9h;
   private 7t 7;
   private String 1;
   private double 9R;
   private double 9X;
   private double 9S;
   private long 91;
   private boolean 2;
   private double 9E;
   private 1C 3h;
   private static final long a = d.a(6306494359268286205L, -830634101095722310L, MethodHandles.lookup().lookupClass()).a(237666253638717L);
   private static final String[] b;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] n;
   private static final Map o;
   private static final Object[] p = new Object[167];
   private static final String[] t = new String[167];

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Irreducible bytecode was duplicated to produce valid code
   private _S/* $VF was: 3S*/(byte var1, int var2, int var3, 4D var4) {
      long var5 = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long var7 = (var5 ^ (long)Constants.cl<"c",13380>()) & (long)Constants.cl<"c",13381>();
      long var9 = (var5 ^ (long)Constants.cl<"c",13382>()) & (long)Constants.cl<"c",13383>();
      long var11 = (var5 ^ (long)Constants.cl<"c",13384>()) & (long)Constants.cl<"c",13385>();
      long var13 = (var5 ^ (long)Constants.cl<"c",13386>()) & (long)Constants.cl<"c",13387>();
      long var15 = (var5 ^ (long)Constants.cl<"c",13388>()) & (long)Constants.cl<"c",13389>();
      long var10001 = (var5 ^ (long)Constants.cl<"c",13390>()) & (long)Constants.cl<"c",13391>();
      int var17 = (int)(var10001 >>> 48);
      int var18 = (int)(var10001 << 16 >>> 48);
      int var19 = (int)(var10001 << 32 >>> 32);
      super(var7, var4.0(new Object[]{var11}));
      this.4 = new ArrayList();
      String[] var10000 = 38.9();
      this.9h = new 3_(
         (String)Constants.cs<"c",7973>(), (short)var17, (char)var18, d<"l">((int)Constants.ci<"c",1585>(), (long)Constants.cl<"c",13392>() ^ var5), var19
      );
      f<"å">(this, (String)Constants.cs<"c",7974>(), (long)Constants.cl<"c",13393>(), var5);
      this.0 = var4;
      String[] var20 = var10000;
      Iterator var21 = f<"f">(f<"f">(var4, new Object[]{var13}, (long)Constants.cl<"c",13394>(), var5), (long)Constants.cl<"c",13395>(), var5);

      label40:
      while (f<"f">(var21, (long)Constants.cl<"c",13396>(), var5)) {
         String var22 = (String)f<"f">(var21, (long)Constants.cl<"c",13397>(), var5);
         if (var3 <= 0) {
            try {
               if (var20 != null) {
                  continue;
               }
            } catch (2Q var25) {
               throw a(var25);
            }

            if (var2 >= 0) {
               break;
            }
         }

         do {
            try {
               if (var20 == null) {
                  return;
               }

               f<"f">(f<"ë">(this, (long)Constants.cl<"c",13398>(), var5), new 7t(var15, var22), (long)Constants.cl<"c",13399>(), var5);
            } catch (2Q var24) {
               throw a(var24);
            }

            try {
               if (var20 != null) {
                  continue label40;
               }
            } catch (2Q var23) {
               throw a(var23);
            }
         } while (var2 < 0);
         break;
      }

      f<"f">(
         this,
         new Object[]{b<"n">((int)Constants.ci<"c",1586>(), (long)Constants.cl<"c",13400>() ^ var5), f<"ë">(this, (long)Constants.cl<"c",13401>(), var5), var9},
         (long)Constants.cl<"c",13402>(),
         var5
      );
   }

   @Override
   public void method_25394(class_332 param1, int param2, int param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/3S.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13403 ]
      // 06: lxor
      // 07: lstore 5
      // 09: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0c: astore 7
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13404 ]
      // 11: lload 5
      // 13: invokedynamic O (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13405 ]
      // 1b: lload 5
      // 1d: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 7
      // 24: ifnull 59
      // 27: aload 0
      // 28: if_acmpne 7f
      // 2b: goto 32
      // 2e: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 31: athrow
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13406 ]
      // 35: lload 5
      // 37: invokedynamic O (JJ)Ldev/krypton/2E; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: aload 7
      // 3e: ifnull 66
      // 41: goto 48
      // 44: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13407 ]
      // 4b: lload 5
      // 4d: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: goto 59
      // 55: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 58: athrow
      // 59: ifnull 7f
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13408 ]
      // 5f: lload 5
      // 61: invokedynamic O (JJ)Ldev/krypton/2E; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13409 ]
      // 69: lload 5
      // 6b: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: aload 1
      // 71: bipush 0
      // 72: bipush 0
      // 73: fload 4
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13410 ]
      // 78: lload 5
      // 7a: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: return
   }

   public void method_25419() {
      long var1 = a ^ (long)Constants.cl<"c",13411>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",13412>()) & (long)Constants.cl<"c",13413>();
      int var3 = (int)(var10001 >>> 48);
      long var4 = var10001 << 16 >>> 16;
      f<"f">(this, (short)var3, var4, (long)Constants.cl<"c",13414>(), var1);
   }

   @Override
   protected double _/* $VF was: 6*/(Object[] var1) {
      return (double)Constants.cd<"c",1282>();
   }

   @Override
   protected double _q/* $VF was: 6q*/(Object[] param1) {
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
      // 0c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0f: astore 4
      // 11: aload 0
      // 12: aload 4
      // 14: ifnull 36
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13415 ]
      // 1a: lload 2
      // 1b: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1283 ]
      // 23: dcmpl
      // 24: ifle 42
      // 27: goto 2e
      // 2a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d: athrow
      // 2e: aload 0
      // 2f: goto 36
      // 32: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35: athrow
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13416 ]
      // 39: lload 2
      // 3a: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: goto 45
      // 42: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1284 ]
      // 45: dreturn
   }

   @Override
   protected void _E/* $VF was: 3E*/(Object[] param1) {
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
      // 0e: checkcast java/lang/String
      // 11: astore 4
      // 13: pop
      // 14: lload 2
      // 15: dup2
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13417 ]
      // 19: lxor
      // 1a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13418 ]
      // 1d: land
      // 1e: lstore 5
      // 20: dup2
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13419 ]
      // 24: lxor
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13420 ]
      // 28: land
      // 29: lstore 7
      // 2b: pop2
      // 2c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 2f: astore 9
      // 31: aload 0
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13421 ]
      // 35: lload 2
      // 36: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/7t; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ifnull 71
      // 3e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1587 ]
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13422 ]
      // 44: lload 2
      // 45: lxor
      // 46: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 4
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13423 ]
      // 50: lload 2
      // 51: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ifne 71
      // 59: goto 60
      // 5c: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f: athrow
      // 60: aload 0
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13424 ]
      // 64: lload 2
      // 65: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/7t; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: goto 72
      // 6d: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70: athrow
      // 71: aconst_null
      // 72: astore 10
      // 74: aload 0
      // 75: aload 9
      // 77: lload 2
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13425 ]
      // 7b: lcmp
      // 7c: ifge c5
      // 7f: ifnull af
      // 82: lload 5
      // 84: aload 4
      // 86: bipush 2
      // 87: anewarray 87
      // 8a: dup_x1
      // 8b: swap
      // 8c: bipush 1
      // 8d: swap
      // 8e: aastore
      // 8f: dup_x2
      // 90: dup_x2
      // 91: pop
      // 92: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 95: bipush 0
      // 96: swap
      // 97: aastore
      // 98: invokespecial dev/krypton/3M.3E ([Ljava/lang/Object;)V
      // 9b: aload 10
      // 9d: ifnull ce
      // a0: goto a7
      // a3: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a6: athrow
      // a7: aload 0
      // a8: goto af
      // ab: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ae: athrow
      // af: aload 10
      // b1: lload 7
      // b3: bipush 2
      // b4: anewarray 87
      // b7: dup_x2
      // b8: dup_x2
      // b9: pop
      // ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bd: bipush 1
      // be: swap
      // bf: aastore
      // c0: dup_x1
      // c1: swap
      // c2: bipush 0
      // c3: swap
      // c4: aastore
      // c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13426 ]
      // c8: lload 2
      // c9: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: return
   }

   @Override
   protected void _u/* $VF was: 2u*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",13427>()) & (long)Constants.cl<"c",13428>();
      double var10001 = f<"ë">(this, (long)Constants.cl<"c",13429>(), var2);
      double var10002 = f<"ë">(this, (long)Constants.cl<"c",13430>(), var2);
      Object[] var10006 = new Object[]{null, null, null, (double)Constants.cd<"c",1285>()};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10001;
      f<"å">(this, f<"j">(var10006, (long)Constants.cl<"c",13431>(), var2), (long)Constants.cl<"c",13432>(), var2);
   }

   @Override
   protected void _x/* $VF was: 8x*/(Object[] param1) {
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
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast dev/krypton/3h
      // 011: astore 4
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13433 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13434 ]
      // 01d: land
      // 01e: lstore 5
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13435 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13436 ]
      // 028: land
      // 029: lstore 7
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13437 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13438 ]
      // 033: land
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13439 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13440 ]
      // 03e: land
      // 03f: lstore 11
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13441 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13442 ]
      // 049: land
      // 04a: lstore 13
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13443 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13444 ]
      // 054: land
      // 055: lstore 15
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13445 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13446 ]
      // 05f: land
      // 060: lstore 17
      // 062: dup2
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13447 ]
      // 066: lxor
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13448 ]
      // 06a: land
      // 06b: dup2
      // 06c: bipush 32
      // 06e: lushr
      // 06f: l2i
      // 070: istore 19
      // 072: dup2
      // 073: bipush 32
      // 075: lshl
      // 076: bipush 48
      // 078: lushr
      // 079: l2i
      // 07a: istore 20
      // 07c: dup2
      // 07d: bipush 48
      // 07f: lshl
      // 080: bipush 48
      // 082: lushr
      // 083: l2i
      // 084: istore 21
      // 086: pop2
      // 087: dup2
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13449 ]
      // 08b: lxor
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13450 ]
      // 08f: land
      // 090: lstore 22
      // 092: dup2
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13451 ]
      // 096: lxor
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13452 ]
      // 09a: land
      // 09b: lstore 24
      // 09d: dup2
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13453 ]
      // 0a1: lxor
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13454 ]
      // 0a5: land
      // 0a6: lstore 26
      // 0a8: dup2
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13455 ]
      // 0ac: lxor
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13456 ]
      // 0b0: land
      // 0b1: lstore 28
      // 0b3: dup2
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13457 ]
      // 0b7: lxor
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13458 ]
      // 0bb: land
      // 0bc: dup2
      // 0bd: bipush 48
      // 0bf: lushr
      // 0c0: l2i
      // 0c1: istore 30
      // 0c3: dup2
      // 0c4: bipush 16
      // 0c6: lshl
      // 0c7: bipush 16
      // 0c9: lushr
      // 0ca: lstore 31
      // 0cc: pop2
      // 0cd: dup2
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13459 ]
      // 0d1: lxor
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13460 ]
      // 0d5: land
      // 0d6: lstore 33
      // 0d8: dup2
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13461 ]
      // 0dc: lxor
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13462 ]
      // 0e0: land
      // 0e1: lstore 35
      // 0e3: dup2
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13463 ]
      // 0e7: lxor
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13464 ]
      // 0eb: land
      // 0ec: dup2
      // 0ed: bipush 32
      // 0ef: lushr
      // 0f0: l2i
      // 0f1: istore 37
      // 0f3: dup2
      // 0f4: bipush 32
      // 0f6: lshl
      // 0f7: bipush 56
      // 0f9: lushr
      // 0fa: l2i
      // 0fb: istore 38
      // 0fd: dup2
      // 0fe: bipush 40
      // 100: lshl
      // 101: bipush 40
      // 103: lushr
      // 104: l2i
      // 105: istore 39
      // 107: pop2
      // 108: pop2
      // 109: aload 0
      // 10a: aload 4
      // 10c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1588 ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13465 ]
      // 112: lload 2
      // 113: lxor
      // 114: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1589 ]
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13466 ]
      // 11f: lload 2
      // 120: lxor
      // 121: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 0
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13467 ]
      // 12a: lload 2
      // 12b: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13468 ]
      // 133: lload 2
      // 134: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1286 ]
      // 13c: dadd
      // 13d: aload 0
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13469 ]
      // 141: lload 2
      // 142: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13470 ]
      // 14a: lload 2
      // 14b: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1287 ]
      // 153: dadd
      // 154: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1288 ]
      // 157: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1289 ]
      // 15a: bipush 0
      // 15b: bipush 0
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13471 ]
      // 15f: lload 2
      // 160: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aload 0
      // 166: iload 19
      // 168: iload 20
      // 16a: i2c
      // 16b: iload 21
      // 16d: i2s
      // 16e: invokedynamic run (Ldev/krypton/3S;ICS)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3S.0 (ICS)V, ()V ]
      // 173: lload 11
      // 175: dup2_x1
      // 176: pop2
      // 177: bipush 12
      // 179: anewarray 87
      // 17c: dup_x1
      // 17d: swap
      // 17e: bipush 11
      // 180: swap
      // 181: aastore
      // 182: dup_x2
      // 183: dup_x2
      // 184: pop
      // 185: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 188: bipush 10
      // 18a: swap
      // 18b: aastore
      // 18c: dup_x1
      // 18d: swap
      // 18e: bipush 9
      // 190: swap
      // 191: aastore
      // 192: dup_x1
      // 193: swap
      // 194: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 197: bipush 8
      // 199: swap
      // 19a: aastore
      // 19b: dup_x1
      // 19c: swap
      // 19d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1a0: bipush 7
      // 1a2: swap
      // 1a3: aastore
      // 1a4: dup_x2
      // 1a5: dup_x2
      // 1a6: pop
      // 1a7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1aa: bipush 6
      // 1ac: swap
      // 1ad: aastore
      // 1ae: dup_x2
      // 1af: dup_x2
      // 1b0: pop
      // 1b1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1b4: bipush 5
      // 1b5: swap
      // 1b6: aastore
      // 1b7: dup_x2
      // 1b8: dup_x2
      // 1b9: pop
      // 1ba: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1bd: bipush 4
      // 1be: swap
      // 1bf: aastore
      // 1c0: dup_x2
      // 1c1: dup_x2
      // 1c2: pop
      // 1c3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c6: bipush 3
      // 1c7: swap
      // 1c8: aastore
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: bipush 2
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x1
      // 1cf: swap
      // 1d0: bipush 1
      // 1d1: swap
      // 1d2: aastore
      // 1d3: dup_x1
      // 1d4: swap
      // 1d5: bipush 0
      // 1d6: swap
      // 1d7: aastore
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13472 ]
      // 1db: lload 2
      // 1dc: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: pop2
      // 1e2: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 1e5: aload 0
      // 1e6: aload 4
      // 1e8: aload 0
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13473 ]
      // 1ec: lload 2
      // 1ed: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: lload 7
      // 1f4: bipush 1
      // 1f5: anewarray 87
      // 1f8: dup_x2
      // 1f9: dup_x2
      // 1fa: pop
      // 1fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fe: bipush 0
      // 1ff: swap
      // 200: aastore
      // 201: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13474 ]
      // 204: lload 2
      // 205: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: lload 5
      // 20c: dup2_x1
      // 20d: pop2
      // 20e: new dev/krypton/1C
      // 211: dup
      // 212: aload 0
      // 213: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13475 ]
      // 216: lload 2
      // 217: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13476 ]
      // 21f: lload 2
      // 220: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1290 ]
      // 228: dadd
      // 229: aload 0
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13477 ]
      // 22d: lload 2
      // 22e: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13478 ]
      // 236: lload 2
      // 237: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1291 ]
      // 23f: dadd
      // 240: aload 0
      // 241: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13479 ]
      // 244: lload 2
      // 245: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13480 ]
      // 24d: lload 2
      // 24e: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1292 ]
      // 256: dsub
      // 257: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1293 ]
      // 25a: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 25d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1294 ]
      // 260: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13481 ]
      // 263: lload 2
      // 264: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: bipush 1
      // 26a: bipush 7
      // 26c: anewarray 87
      // 26f: dup_x1
      // 270: swap
      // 271: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 274: bipush 6
      // 276: swap
      // 277: aastore
      // 278: dup_x1
      // 279: swap
      // 27a: bipush 5
      // 27b: swap
      // 27c: aastore
      // 27d: dup_x2
      // 27e: dup_x2
      // 27f: pop
      // 280: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 283: bipush 4
      // 284: swap
      // 285: aastore
      // 286: dup_x1
      // 287: swap
      // 288: bipush 3
      // 289: swap
      // 28a: aastore
      // 28b: dup_x1
      // 28c: swap
      // 28d: bipush 2
      // 28e: swap
      // 28f: aastore
      // 290: dup_x2
      // 291: dup_x2
      // 292: pop
      // 293: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 296: bipush 1
      // 297: swap
      // 298: aastore
      // 299: dup_x1
      // 29a: swap
      // 29b: bipush 0
      // 29c: swap
      // 29d: aastore
      // 29e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13482 ]
      // 2a1: lload 2
      // 2a2: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: astore 46
      // 2a9: aload 0
      // 2aa: aload 4
      // 2ac: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1590 ]
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13483 ]
      // 2b2: lload 2
      // 2b3: lxor
      // 2b4: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1591 ]
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13484 ]
      // 2bf: lload 2
      // 2c0: lxor
      // 2c1: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: aload 0
      // 2c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13485 ]
      // 2ca: lload 2
      // 2cb: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13486 ]
      // 2d3: lload 2
      // 2d4: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1295 ]
      // 2dc: dsub
      // 2dd: aload 0
      // 2de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13487 ]
      // 2e1: lload 2
      // 2e2: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13488 ]
      // 2ea: lload 2
      // 2eb: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1296 ]
      // 2f3: dadd
      // 2f4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1297 ]
      // 2f7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1298 ]
      // 2fa: bipush 1
      // 2fb: bipush 1
      // 2fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13489 ]
      // 2ff: lload 2
      // 300: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: aload 0
      // 306: iload 30
      // 308: i2s
      // 309: lload 31
      // 30b: invokedynamic run (Ldev/krypton/3S;SJ)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3S.9 (SJ)V, ()V ]
      // 310: lload 11
      // 312: dup2_x1
      // 313: pop2
      // 314: bipush 12
      // 316: anewarray 87
      // 319: dup_x1
      // 31a: swap
      // 31b: bipush 11
      // 31d: swap
      // 31e: aastore
      // 31f: dup_x2
      // 320: dup_x2
      // 321: pop
      // 322: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 325: bipush 10
      // 327: swap
      // 328: aastore
      // 329: dup_x1
      // 32a: swap
      // 32b: bipush 9
      // 32d: swap
      // 32e: aastore
      // 32f: dup_x1
      // 330: swap
      // 331: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 334: bipush 8
      // 336: swap
      // 337: aastore
      // 338: dup_x1
      // 339: swap
      // 33a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 33d: bipush 7
      // 33f: swap
      // 340: aastore
      // 341: dup_x2
      // 342: dup_x2
      // 343: pop
      // 344: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 347: bipush 6
      // 349: swap
      // 34a: aastore
      // 34b: dup_x2
      // 34c: dup_x2
      // 34d: pop
      // 34e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 351: bipush 5
      // 352: swap
      // 353: aastore
      // 354: dup_x2
      // 355: dup_x2
      // 356: pop
      // 357: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 35a: bipush 4
      // 35b: swap
      // 35c: aastore
      // 35d: dup_x2
      // 35e: dup_x2
      // 35f: pop
      // 360: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 363: bipush 3
      // 364: swap
      // 365: aastore
      // 366: dup_x1
      // 367: swap
      // 368: bipush 2
      // 369: swap
      // 36a: aastore
      // 36b: dup_x1
      // 36c: swap
      // 36d: bipush 1
      // 36e: swap
      // 36f: aastore
      // 370: dup_x1
      // 371: swap
      // 372: bipush 0
      // 373: swap
      // 374: aastore
      // 375: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13490 ]
      // 378: lload 2
      // 379: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: pop2
      // 37f: aload 0
      // 380: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13491 ]
      // 383: lload 2
      // 384: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13492 ]
      // 38c: lload 2
      // 38d: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1299 ]
      // 395: dadd
      // 396: dstore 47
      // 398: aload 0
      // 399: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13493 ]
      // 39c: lload 2
      // 39d: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13494 ]
      // 3a5: lload 2
      // 3a6: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1300 ]
      // 3ae: dsub
      // 3af: dstore 49
      // 3b1: aload 0
      // 3b2: new dev/krypton/1C
      // 3b5: dup
      // 3b6: aload 0
      // 3b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13495 ]
      // 3ba: lload 2
      // 3bb: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13496 ]
      // 3c3: lload 2
      // 3c4: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: aload 0
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13497 ]
      // 3cd: lload 2
      // 3ce: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13498 ]
      // 3d6: lload 2
      // 3d7: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1301 ]
      // 3df: dadd
      // 3e0: aload 0
      // 3e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13499 ]
      // 3e4: lload 2
      // 3e5: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13500 ]
      // 3ed: lload 2
      // 3ee: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: aload 0
      // 3f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13501 ]
      // 3f7: lload 2
      // 3f8: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13502 ]
      // 400: lload 2
      // 401: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1302 ]
      // 409: dsub
      // 40a: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13503 ]
      // 410: lload 2
      // 411: invokedynamic å (Ljava/lang/Object;Ldev/krypton/1C;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: aload 0
      // 417: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13504 ]
      // 41a: lload 2
      // 41b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 420: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13505 ]
      // 423: lload 2
      // 424: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: istore 51
      // 42b: aload 0
      // 42c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13506 ]
      // 42f: lload 2
      // 430: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: lload 26
      // 437: bipush 1
      // 438: anewarray 87
      // 43b: dup_x2
      // 43c: dup_x2
      // 43d: pop
      // 43e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 441: bipush 0
      // 442: swap
      // 443: aastore
      // 444: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13507 ]
      // 447: lload 2
      // 448: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: astore 52
      // 44f: aload 52
      // 451: aload 46
      // 453: ifnull 495
      // 456: ifnull 481
      // 459: goto 460
      // 45c: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45f: athrow
      // 460: aload 52
      // 462: aload 46
      // 464: ifnull 495
      // 467: goto 46e
      // 46a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 46d: athrow
      // 46e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13508 ]
      // 471: lload 2
      // 472: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: ifeq 498
      // 47a: goto 481
      // 47d: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 480: athrow
      // 481: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1592 ]
      // 484: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13509 ]
      // 487: lload 2
      // 488: lxor
      // 489: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48e: goto 495
      // 491: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 494: athrow
      // 495: goto 49a
      // 498: aload 52
      // 49a: astore 53
      // 49c: aload 0
      // 49d: aload 4
      // 49f: aload 53
      // 4a1: dload 49
      // 4a3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1303 ]
      // 4a6: dsub
      // 4a7: lload 22
      // 4a9: dup2_x2
      // 4aa: pop2
      // 4ab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1304 ]
      // 4ae: bipush 5
      // 4af: anewarray 87
      // 4b2: dup_x2
      // 4b3: dup_x2
      // 4b4: pop
      // 4b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b8: bipush 4
      // 4b9: swap
      // 4ba: aastore
      // 4bb: dup_x2
      // 4bc: dup_x2
      // 4bd: pop
      // 4be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4c1: bipush 3
      // 4c2: swap
      // 4c3: aastore
      // 4c4: dup_x2
      // 4c5: dup_x2
      // 4c6: pop
      // 4c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ca: bipush 2
      // 4cb: swap
      // 4cc: aastore
      // 4cd: dup_x1
      // 4ce: swap
      // 4cf: bipush 1
      // 4d0: swap
      // 4d1: aastore
      // 4d2: dup_x1
      // 4d3: swap
      // 4d4: bipush 0
      // 4d5: swap
      // 4d6: aastore
      // 4d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13510 ]
      // 4da: lload 2
      // 4db: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13511 ]
      // 4e3: lload 2
      // 4e4: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1593 ]
      // 4ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13512 ]
      // 4ef: lload 2
      // 4f0: lxor
      // 4f1: invokedynamic l (IJ)I bsm=dev/krypton/3S.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f6: imul
      // 4f7: i2d
      // 4f8: dstore 54
      // 4fa: aload 0
      // 4fb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1305 ]
      // 4fe: iload 51
      // 500: bipush 1
      // 501: iadd
      // 502: i2d
      // 503: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1306 ]
      // 506: dmul
      // 507: dadd
      // 508: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1307 ]
      // 50b: dadd
      // 50c: dload 54
      // 50e: dadd
      // 50f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1308 ]
      // 512: dadd
      // 513: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13513 ]
      // 516: lload 2
      // 517: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51c: aload 0
      // 51d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13514 ]
      // 520: lload 2
      // 521: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 526: aload 46
      // 528: ifnull 5c7
      // 52b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1309 ]
      // 52e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13515 ]
      // 531: lload 2
      // 532: lcmp
      // 533: iflt 5be
      // 536: dcmpl
      // 537: ifne 59d
      // 53a: goto 541
      // 53d: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 540: athrow
      // 541: aload 0
      // 542: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1310 ]
      // 545: aload 0
      // 546: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13516 ]
      // 549: lload 2
      // 54a: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54f: dadd
      // 550: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1311 ]
      // 553: dadd
      // 554: lload 13
      // 556: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1312 ]
      // 559: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1313 ]
      // 55c: bipush 4
      // 55d: anewarray 87
      // 560: dup_x2
      // 561: dup_x2
      // 562: pop
      // 563: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 566: bipush 3
      // 567: swap
      // 568: aastore
      // 569: dup_x2
      // 56a: dup_x2
      // 56b: pop
      // 56c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 56f: bipush 2
      // 570: swap
      // 571: aastore
      // 572: dup_x2
      // 573: dup_x2
      // 574: pop
      // 575: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 578: bipush 1
      // 579: swap
      // 57a: aastore
      // 57b: dup_x2
      // 57c: dup_x2
      // 57d: pop
      // 57e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 581: bipush 0
      // 582: swap
      // 583: aastore
      // 584: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13517 ]
      // 587: lload 2
      // 588: invokedynamic j (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13518 ]
      // 590: lload 2
      // 591: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 596: goto 59d
      // 599: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59c: athrow
      // 59d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1314 ]
      // 5a0: aload 0
      // 5a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13519 ]
      // 5a4: lload 2
      // 5a5: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5aa: aload 0
      // 5ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13520 ]
      // 5ae: lload 2
      // 5af: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13521 ]
      // 5b7: lload 2
      // 5b8: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: dsub
      // 5be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13522 ]
      // 5c1: lload 2
      // 5c2: invokedynamic j (DDJJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c7: dstore 56
      // 5c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13523 ]
      // 5cc: lload 2
      // 5cd: lcmp
      // 5ce: iflt 740
      // 5d1: aload 46
      // 5d3: ifnull 740
      // 5d6: aload 0
      // 5d7: lload 2
      // 5d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13524 ]
      // 5db: lcmp
      // 5dc: ifgt 669
      // 5df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13525 ]
      // 5e2: lload 2
      // 5e3: invokedynamic ë (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: ifeq 61c
      // 5eb: goto 5f2
      // 5ee: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f1: athrow
      // 5f2: aload 0
      // 5f3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1594 ]
      // 5f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13526 ]
      // 5f9: lload 2
      // 5fa: lxor
      // 5fb: invokedynamic l (IJ)I bsm=dev/krypton/3S.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 600: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13527 ]
      // 603: lload 2
      // 604: invokedynamic å (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: aload 0
      // 60a: dload 56
      // 60c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13528 ]
      // 60f: lload 2
      // 610: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 615: goto 61c
      // 618: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 61b: athrow
      // 61c: aload 0
      // 61d: aload 0
      // 61e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13529 ]
      // 621: lload 2
      // 622: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: lload 13
      // 629: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1315 ]
      // 62c: dload 56
      // 62e: bipush 4
      // 62f: anewarray 87
      // 632: dup_x2
      // 633: dup_x2
      // 634: pop
      // 635: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 638: bipush 3
      // 639: swap
      // 63a: aastore
      // 63b: dup_x2
      // 63c: dup_x2
      // 63d: pop
      // 63e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 641: bipush 2
      // 642: swap
      // 643: aastore
      // 644: dup_x2
      // 645: dup_x2
      // 646: pop
      // 647: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 64a: bipush 1
      // 64b: swap
      // 64c: aastore
      // 64d: dup_x2
      // 64e: dup_x2
      // 64f: pop
      // 650: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 653: bipush 0
      // 654: swap
      // 655: aastore
      // 656: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13530 ]
      // 659: lload 2
      // 65a: invokedynamic j (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13531 ]
      // 662: lload 2
      // 663: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 668: aload 0
      // 669: aload 0
      // 66a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13532 ]
      // 66d: lload 2
      // 66e: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 673: lload 13
      // 675: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1316 ]
      // 678: dload 56
      // 67a: bipush 4
      // 67b: anewarray 87
      // 67e: dup_x2
      // 67f: dup_x2
      // 680: pop
      // 681: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 684: bipush 3
      // 685: swap
      // 686: aastore
      // 687: dup_x2
      // 688: dup_x2
      // 689: pop
      // 68a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 68d: bipush 2
      // 68e: swap
      // 68f: aastore
      // 690: dup_x2
      // 691: dup_x2
      // 692: pop
      // 693: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 696: bipush 1
      // 697: swap
      // 698: aastore
      // 699: dup_x2
      // 69a: dup_x2
      // 69b: pop
      // 69c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 69f: bipush 0
      // 6a0: swap
      // 6a1: aastore
      // 6a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13533 ]
      // 6a5: lload 2
      // 6a6: invokedynamic j (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13534 ]
      // 6ae: lload 2
      // 6af: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b4: aload 4
      // 6b6: aload 0
      // 6b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13535 ]
      // 6ba: lload 2
      // 6bb: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13536 ]
      // 6c3: lload 2
      // 6c4: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c9: aload 0
      // 6ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13537 ]
      // 6cd: lload 2
      // 6ce: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13538 ]
      // 6d6: lload 2
      // 6d7: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dc: aload 0
      // 6dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13539 ]
      // 6e0: lload 2
      // 6e1: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13540 ]
      // 6e9: lload 2
      // 6ea: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ef: aload 0
      // 6f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13541 ]
      // 6f3: lload 2
      // 6f4: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13542 ]
      // 6fc: lload 2
      // 6fd: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 702: lload 15
      // 704: dup2_x2
      // 705: pop2
      // 706: bipush 5
      // 707: anewarray 87
      // 70a: dup_x2
      // 70b: dup_x2
      // 70c: pop
      // 70d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 710: bipush 4
      // 711: swap
      // 712: aastore
      // 713: dup_x2
      // 714: dup_x2
      // 715: pop
      // 716: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 719: bipush 3
      // 71a: swap
      // 71b: aastore
      // 71c: dup_x2
      // 71d: dup_x2
      // 71e: pop
      // 71f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 722: bipush 2
      // 723: swap
      // 724: aastore
      // 725: dup_x2
      // 726: dup_x2
      // 727: pop
      // 728: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 72b: bipush 1
      // 72c: swap
      // 72d: aastore
      // 72e: dup_x2
      // 72f: dup_x2
      // 730: pop
      // 731: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 734: bipush 0
      // 735: swap
      // 736: aastore
      // 737: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13543 ]
      // 73a: lload 2
      // 73b: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 740: aload 0
      // 741: aload 4
      // 743: iload 51
      // 745: lload 2
      // 746: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13544 ]
      // 749: lcmp
      // 74a: ifgt 754
      // 74d: bipush 1
      // 74e: if_icmpne 765
      // 751: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1595 ]
      // 754: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13545 ]
      // 757: lload 2
      // 758: lxor
      // 759: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75e: goto 796
      // 761: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 764: athrow
      // 765: new java/lang/StringBuilder
      // 768: dup
      // 769: invokespecial java/lang/StringBuilder.<init> ()V
      // 76c: iload 51
      // 76e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13546 ]
      // 771: lload 2
      // 772: invokedynamic f (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 777: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1596 ]
      // 77a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13547 ]
      // 77d: lload 2
      // 77e: lxor
      // 77f: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 784: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13548 ]
      // 787: lload 2
      // 788: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13549 ]
      // 790: lload 2
      // 791: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 796: dload 47
      // 798: aload 0
      // 799: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13550 ]
      // 79c: lload 2
      // 79d: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13551 ]
      // 7a5: lload 2
      // 7a6: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1317 ]
      // 7ae: dadd
      // 7af: aload 0
      // 7b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13552 ]
      // 7b3: lload 2
      // 7b4: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b9: dsub
      // 7ba: dstore 40
      // 7bc: dstore 42
      // 7be: astore 44
      // 7c0: astore 45
      // 7c2: lload 28
      // 7c4: aload 45
      // 7c6: aload 44
      // 7c8: dload 42
      // 7ca: dload 40
      // 7cc: bipush 5
      // 7cd: anewarray 87
      // 7d0: dup_x2
      // 7d1: dup_x2
      // 7d2: pop
      // 7d3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7d6: bipush 4
      // 7d7: swap
      // 7d8: aastore
      // 7d9: dup_x2
      // 7da: dup_x2
      // 7db: pop
      // 7dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7df: bipush 3
      // 7e0: swap
      // 7e1: aastore
      // 7e2: dup_x1
      // 7e3: swap
      // 7e4: bipush 2
      // 7e5: swap
      // 7e6: aastore
      // 7e7: dup_x1
      // 7e8: swap
      // 7e9: bipush 1
      // 7ea: swap
      // 7eb: aastore
      // 7ec: dup_x2
      // 7ed: dup_x2
      // 7ee: pop
      // 7ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f2: bipush 0
      // 7f3: swap
      // 7f4: aastore
      // 7f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13553 ]
      // 7f8: lload 2
      // 7f9: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fe: dstore 58
      // 800: new dev/krypton/1C
      // 803: dup
      // 804: dload 47
      // 806: dload 58
      // 808: dload 49
      // 80a: iload 51
      // 80c: bipush 1
      // 80d: iadd
      // 80e: i2d
      // 80f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1318 ]
      // 812: dmul
      // 813: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 816: astore 60
      // 818: aload 0
      // 819: lload 24
      // 81b: aload 4
      // 81d: aload 60
      // 81f: bipush 3
      // 820: anewarray 87
      // 823: dup_x1
      // 824: swap
      // 825: bipush 2
      // 826: swap
      // 827: aastore
      // 828: dup_x1
      // 829: swap
      // 82a: bipush 1
      // 82b: swap
      // 82c: aastore
      // 82d: dup_x2
      // 82e: dup_x2
      // 82f: pop
      // 830: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 833: bipush 0
      // 834: swap
      // 835: aastore
      // 836: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13554 ]
      // 839: lload 2
      // 83a: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83f: bipush 0
      // 840: istore 61
      // 842: iload 61
      // 844: iload 51
      // 846: if_icmpge 8e8
      // 849: aload 0
      // 84a: aload 46
      // 84c: lload 2
      // 84d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13555 ]
      // 850: lcmp
      // 851: ifge 970
      // 854: ifnull 91a
      // 857: aload 4
      // 859: aload 60
      // 85b: iload 61
      // 85d: iload 51
      // 85f: bipush 1
      // 860: iadd
      // 861: aload 0
      // 862: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13556 ]
      // 865: lload 2
      // 866: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86b: iload 61
      // 86d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13557 ]
      // 870: lload 2
      // 871: invokedynamic f (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 876: iload 37
      // 878: swap
      // 879: iload 38
      // 87b: i2b
      // 87c: swap
      // 87d: iload 39
      // 87f: swap
      // 880: checkcast dev/krypton/7t
      // 883: bipush 8
      // 885: anewarray 87
      // 888: dup_x1
      // 889: swap
      // 88a: bipush 7
      // 88c: swap
      // 88d: aastore
      // 88e: dup_x1
      // 88f: swap
      // 890: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 893: bipush 6
      // 895: swap
      // 896: aastore
      // 897: dup_x1
      // 898: swap
      // 899: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 89c: bipush 5
      // 89d: swap
      // 89e: aastore
      // 89f: dup_x1
      // 8a0: swap
      // 8a1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8a4: bipush 4
      // 8a5: swap
      // 8a6: aastore
      // 8a7: dup_x1
      // 8a8: swap
      // 8a9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8ac: bipush 3
      // 8ad: swap
      // 8ae: aastore
      // 8af: dup_x1
      // 8b0: swap
      // 8b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8b4: bipush 2
      // 8b5: swap
      // 8b6: aastore
      // 8b7: dup_x1
      // 8b8: swap
      // 8b9: bipush 1
      // 8ba: swap
      // 8bb: aastore
      // 8bc: dup_x1
      // 8bd: swap
      // 8be: bipush 0
      // 8bf: swap
      // 8c0: aastore
      // 8c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13558 ]
      // 8c4: lload 2
      // 8c5: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ca: aload 46
      // 8cc: iinc 61 1
      // 8cf: ifnonnull 842
      // 8d2: lload 2
      // 8d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13559 ]
      // 8d6: lcmp
      // 8d7: ifgt 994
      // 8da: goto 8e1
      // 8dd: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e0: athrow
      // 8e1: bipush 4
      // 8e2: anewarray 187
      // 8e5: invokestatic dev/krypton/0Z.7 ([Ljava/lang/String;)V
      // 8e8: aload 0
      // 8e9: aload 4
      // 8eb: aload 60
      // 8ed: lload 9
      // 8ef: iload 51
      // 8f1: bipush 4
      // 8f2: anewarray 87
      // 8f5: dup_x1
      // 8f6: swap
      // 8f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8fa: bipush 3
      // 8fb: swap
      // 8fc: aastore
      // 8fd: dup_x2
      // 8fe: dup_x2
      // 8ff: pop
      // 900: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 903: bipush 2
      // 904: swap
      // 905: aastore
      // 906: dup_x1
      // 907: swap
      // 908: bipush 1
      // 909: swap
      // 90a: aastore
      // 90b: dup_x1
      // 90c: swap
      // 90d: bipush 0
      // 90e: swap
      // 90f: aastore
      // 910: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13560 ]
      // 913: lload 2
      // 914: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 919: aload 0
      // 91a: aload 4
      // 91c: aload 53
      // 91e: dload 47
      // 920: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1319 ]
      // 923: dadd
      // 924: lload 33
      // 926: dup2_x2
      // 927: pop2
      // 928: aload 60
      // 92a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13561 ]
      // 92d: lload 2
      // 92e: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 933: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1320 ]
      // 936: dadd
      // 937: dload 49
      // 939: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1321 ]
      // 93c: dsub
      // 93d: bipush 6
      // 93f: anewarray 87
      // 942: dup_x2
      // 943: dup_x2
      // 944: pop
      // 945: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 948: bipush 5
      // 949: swap
      // 94a: aastore
      // 94b: dup_x2
      // 94c: dup_x2
      // 94d: pop
      // 94e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 951: bipush 4
      // 952: swap
      // 953: aastore
      // 954: dup_x2
      // 955: dup_x2
      // 956: pop
      // 957: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 95a: bipush 3
      // 95b: swap
      // 95c: aastore
      // 95d: dup_x2
      // 95e: dup_x2
      // 95f: pop
      // 960: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 963: bipush 2
      // 964: swap
      // 965: aastore
      // 966: dup_x1
      // 967: swap
      // 968: bipush 1
      // 969: swap
      // 96a: aastore
      // 96b: dup_x1
      // 96c: swap
      // 96d: bipush 0
      // 96e: swap
      // 96f: aastore
      // 970: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13562 ]
      // 973: lload 2
      // 974: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 979: pop2
      // 97a: aload 4
      // 97c: lload 17
      // 97e: bipush 1
      // 97f: anewarray 87
      // 982: dup_x2
      // 983: dup_x2
      // 984: pop
      // 985: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 988: bipush 0
      // 989: swap
      // 98a: aastore
      // 98b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13563 ]
      // 98e: lload 2
      // 98f: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 994: goto 9b6
      // 997: astore 62
      // 999: aload 4
      // 99b: lload 17
      // 99d: bipush 1
      // 99e: anewarray 87
      // 9a1: dup_x2
      // 9a2: dup_x2
      // 9a3: pop
      // 9a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9a7: bipush 0
      // 9a8: swap
      // 9a9: aastore
      // 9aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13564 ]
      // 9ad: lload 2
      // 9ae: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b3: aload 62
      // 9b5: athrow
      // 9b6: aload 0
      // 9b7: lload 35
      // 9b9: aload 4
      // 9bb: aload 0
      // 9bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13565 ]
      // 9bf: lload 2
      // 9c0: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c5: aload 0
      // 9c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13566 ]
      // 9c9: lload 2
      // 9ca: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9cf: dload 56
      // 9d1: aload 0
      // 9d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13567 ]
      // 9d5: lload 2
      // 9d6: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9db: aload 0
      // 9dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13568 ]
      // 9df: lload 2
      // 9e0: invokedynamic ë (Ljava/lang/Object;JJ)J bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e5: bipush 7
      // 9e7: anewarray 87
      // 9ea: dup_x2
      // 9eb: dup_x2
      // 9ec: pop
      // 9ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9f0: bipush 6
      // 9f2: swap
      // 9f3: aastore
      // 9f4: dup_x2
      // 9f5: dup_x2
      // 9f6: pop
      // 9f7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 9fa: bipush 5
      // 9fb: swap
      // 9fc: aastore
      // 9fd: dup_x2
      // 9fe: dup_x2
      // 9ff: pop
      // a00: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a03: bipush 4
      // a04: swap
      // a05: aastore
      // a06: dup_x2
      // a07: dup_x2
      // a08: pop
      // a09: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a0c: bipush 3
      // a0d: swap
      // a0e: aastore
      // a0f: dup_x1
      // a10: swap
      // a11: bipush 2
      // a12: swap
      // a13: aastore
      // a14: dup_x1
      // a15: swap
      // a16: bipush 1
      // a17: swap
      // a18: aastore
      // a19: dup_x2
      // a1a: dup_x2
      // a1b: pop
      // a1c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a1f: bipush 0
      // a20: swap
      // a21: aastore
      // a22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13569 ]
      // a25: lload 2
      // a26: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2b: return
   }

   private void _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3h
      // 007: astore 4
      // 009: dup
      // 00a: bipush 5
      // 00b: aaload
      // 00c: checkcast java/lang/Integer
      // 00f: invokevirtual java/lang/Integer.intValue ()I
      // 012: istore 5
      // 014: dup
      // 015: bipush 7
      // 017: aaload
      // 018: checkcast dev/krypton/7t
      // 01b: astore 9
      // 01d: dup
      // 01e: bipush 4
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 8
      // 028: dup
      // 029: bipush 1
      // 02a: aaload
      // 02b: checkcast dev/krypton/1C
      // 02e: astore 6
      // 030: dup
      // 031: bipush 6
      // 033: aaload
      // 034: checkcast java/lang/Integer
      // 037: invokevirtual java/lang/Integer.intValue ()I
      // 03a: istore 3
      // 03b: dup
      // 03c: bipush 3
      // 03d: aaload
      // 03e: checkcast java/lang/Integer
      // 041: invokevirtual java/lang/Integer.intValue ()I
      // 044: istore 2
      // 045: dup
      // 046: bipush 2
      // 047: aaload
      // 048: checkcast java/lang/Integer
      // 04b: invokevirtual java/lang/Integer.intValue ()I
      // 04e: istore 7
      // 050: pop
      // 051: iload 8
      // 053: i2l
      // 054: bipush 32
      // 056: lshl
      // 057: iload 5
      // 059: i2l
      // 05a: bipush 56
      // 05c: lshl
      // 05d: bipush 32
      // 05f: lushr
      // 060: lor
      // 061: iload 3
      // 062: i2l
      // 063: bipush 40
      // 065: lshl
      // 066: bipush 40
      // 068: lushr
      // 069: lor
      // 06a: getstatic dev/krypton/3S.a J
      // 06d: lxor
      // 06e: lstore 10
      // 070: lload 10
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13570 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13571 ]
      // 07a: land
      // 07b: dup2
      // 07c: bipush 8
      // 07e: lushr
      // 07f: lstore 12
      // 081: dup2
      // 082: bipush 56
      // 084: lshl
      // 085: bipush 56
      // 087: lushr
      // 088: l2i
      // 089: istore 14
      // 08b: pop2
      // 08c: dup2
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13572 ]
      // 090: lxor
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13573 ]
      // 094: land
      // 095: lstore 15
      // 097: dup2
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13574 ]
      // 09b: lxor
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13575 ]
      // 09f: land
      // 0a0: lstore 17
      // 0a2: dup2
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13576 ]
      // 0a6: lxor
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13577 ]
      // 0aa: land
      // 0ab: lstore 19
      // 0ad: dup2
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13578 ]
      // 0b1: lxor
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13579 ]
      // 0b5: land
      // 0b6: lstore 21
      // 0b8: dup2
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13580 ]
      // 0bc: lxor
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13581 ]
      // 0c0: land
      // 0c1: lstore 23
      // 0c3: dup2
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13582 ]
      // 0c7: lxor
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13583 ]
      // 0cb: land
      // 0cc: lstore 25
      // 0ce: dup2
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13584 ]
      // 0d2: lxor
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13585 ]
      // 0d6: land
      // 0d7: lstore 27
      // 0d9: dup2
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13586 ]
      // 0dd: lxor
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13587 ]
      // 0e1: land
      // 0e2: lstore 29
      // 0e4: dup2
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13588 ]
      // 0e8: lxor
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13589 ]
      // 0ec: land
      // 0ed: lstore 31
      // 0ef: dup2
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13590 ]
      // 0f3: lxor
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13591 ]
      // 0f7: land
      // 0f8: lstore 33
      // 0fa: dup2
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13592 ]
      // 0fe: lxor
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13593 ]
      // 102: land
      // 103: lstore 35
      // 105: dup2
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13594 ]
      // 109: lxor
      // 10a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13595 ]
      // 10d: land
      // 10e: lstore 37
      // 110: pop2
      // 111: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 114: astore 42
      // 116: aload 0
      // 117: aload 6
      // 119: lload 33
      // 11b: iload 7
      // 11d: bipush 3
      // 11e: anewarray 87
      // 121: dup_x1
      // 122: swap
      // 123: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 126: bipush 2
      // 127: swap
      // 128: aastore
      // 129: dup_x2
      // 12a: dup_x2
      // 12b: pop
      // 12c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12f: bipush 1
      // 130: swap
      // 131: aastore
      // 132: dup_x1
      // 133: swap
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13596 ]
      // 13a: lload 10
      // 13c: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: astore 43
      // 143: aload 43
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13597 ]
      // 148: lload 10
      // 14a: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: aload 0
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13598 ]
      // 153: lload 10
      // 155: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 42
      // 15c: ifnull 19e
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13599 ]
      // 162: lload 10
      // 164: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: dcmpg
      // 16a: iflt 1ac
      // 16d: goto 174
      // 170: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 173: athrow
      // 174: aload 43
      // 176: aload 42
      // 178: ifnull 1b3
      // 17b: goto 182
      // 17e: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 181: athrow
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13600 ]
      // 185: lload 10
      // 187: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: aload 0
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13601 ]
      // 190: lload 10
      // 192: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: goto 19e
      // 19a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19d: athrow
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13602 ]
      // 1a1: lload 10
      // 1a3: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: dcmpl
      // 1a9: ifle 1b1
      // 1ac: return
      // 1ad: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b0: athrow
      // 1b1: aload 43
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13603 ]
      // 1b6: lload 10
      // 1b8: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1322 ]
      // 1c0: dadd
      // 1c1: dstore 44
      // 1c3: aload 42
      // 1c5: iload 5
      // 1c7: ifle 2a0
      // 1ca: ifnull 29e
      // 1cd: aload 0
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13604 ]
      // 1d1: lload 10
      // 1d3: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/7t; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: aload 9
      // 1da: if_acmpne 2a3
      // 1dd: goto 1e4
      // 1e0: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e3: athrow
      // 1e4: aload 0
      // 1e5: lload 15
      // 1e7: aload 4
      // 1e9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1597 ]
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13605 ]
      // 1ef: lload 10
      // 1f1: lxor
      // 1f2: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: aload 0
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13606 ]
      // 1fb: lload 10
      // 1fd: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: new dev/krypton/1C
      // 205: dup
      // 206: dload 44
      // 208: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1323 ]
      // 20b: dsub
      // 20c: aload 43
      // 20e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13607 ]
      // 211: lload 10
      // 213: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: aload 43
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13608 ]
      // 21d: lload 10
      // 21f: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: dload 44
      // 226: dsub
      // 227: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1324 ]
      // 22a: dadd
      // 22b: aload 43
      // 22d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13609 ]
      // 230: lload 10
      // 232: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 23a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1325 ]
      // 23d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1598 ]
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13610 ]
      // 243: lload 10
      // 245: lxor
      // 246: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: aload 0
      // 24c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13611 ]
      // 24f: lload 10
      // 251: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: bipush 8
      // 258: anewarray 87
      // 25b: dup_x1
      // 25c: swap
      // 25d: bipush 7
      // 25f: swap
      // 260: aastore
      // 261: dup_x1
      // 262: swap
      // 263: bipush 6
      // 265: swap
      // 266: aastore
      // 267: dup_x2
      // 268: dup_x2
      // 269: pop
      // 26a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 26d: bipush 5
      // 26e: swap
      // 26f: aastore
      // 270: dup_x1
      // 271: swap
      // 272: bipush 4
      // 273: swap
      // 274: aastore
      // 275: dup_x1
      // 276: swap
      // 277: bipush 3
      // 278: swap
      // 279: aastore
      // 27a: dup_x1
      // 27b: swap
      // 27c: bipush 2
      // 27d: swap
      // 27e: aastore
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
      // 28d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13612 ]
      // 290: lload 10
      // 292: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: goto 29e
      // 29a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29d: athrow
      // 29e: aload 42
      // 2a0: ifnonnull 53b
      // 2a3: new dev/krypton/1C
      // 2a6: dup
      // 2a7: dload 44
      // 2a9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1326 ]
      // 2ac: dsub
      // 2ad: aload 43
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13613 ]
      // 2b2: lload 10
      // 2b4: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: aload 43
      // 2bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13614 ]
      // 2be: lload 10
      // 2c0: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: dload 44
      // 2c7: dsub
      // 2c8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1327 ]
      // 2cb: dadd
      // 2cc: aload 43
      // 2ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13615 ]
      // 2d1: lload 10
      // 2d3: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 2db: astore 46
      // 2dd: aload 42
      // 2df: ifnull 498
      // 2e2: aload 0
      // 2e3: aload 46
      // 2e5: aload 0
      // 2e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13616 ]
      // 2e9: lload 10
      // 2eb: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: lload 19
      // 2f2: dup2_x1
      // 2f3: pop2
      // 2f4: bipush 0
      // 2f5: bipush 4
      // 2f6: anewarray 87
      // 2f9: dup_x1
      // 2fa: swap
      // 2fb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2fe: bipush 3
      // 2ff: swap
      // 300: aastore
      // 301: dup_x1
      // 302: swap
      // 303: bipush 2
      // 304: swap
      // 305: aastore
      // 306: dup_x2
      // 307: dup_x2
      // 308: pop
      // 309: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30c: bipush 1
      // 30d: swap
      // 30e: aastore
      // 30f: dup_x1
      // 310: swap
      // 311: bipush 0
      // 312: swap
      // 313: aastore
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13617 ]
      // 317: iload 3
      // 318: ifle 491
      // 31b: lload 10
      // 31d: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: ifeq 38e
      // 325: goto 32c
      // 328: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 32b: athrow
      // 32c: aload 0
      // 32d: aload 4
      // 32f: aload 43
      // 331: iload 7
      // 333: aload 42
      // 335: ifnull 34a
      // 338: goto 33f
      // 33b: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 33e: athrow
      // 33f: ifne 34d
      // 342: goto 349
      // 345: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 348: athrow
      // 349: bipush 1
      // 34a: goto 34e
      // 34d: bipush 0
      // 34e: bipush 0
      // 34f: istore 39
      // 351: istore 40
      // 353: astore 41
      // 355: lload 21
      // 357: aload 41
      // 359: iload 40
      // 35b: iload 39
      // 35d: bipush 5
      // 35e: anewarray 87
      // 361: dup_x1
      // 362: swap
      // 363: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 366: bipush 4
      // 367: swap
      // 368: aastore
      // 369: dup_x1
      // 36a: swap
      // 36b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 36e: bipush 3
      // 36f: swap
      // 370: aastore
      // 371: dup_x1
      // 372: swap
      // 373: bipush 2
      // 374: swap
      // 375: aastore
      // 376: dup_x2
      // 377: dup_x2
      // 378: pop
      // 379: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37c: bipush 1
      // 37d: swap
      // 37e: aastore
      // 37f: dup_x1
      // 380: swap
      // 381: bipush 0
      // 382: swap
      // 383: aastore
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13618 ]
      // 387: lload 10
      // 389: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: aload 0
      // 38f: aload 4
      // 391: aload 0
      // 392: aload 4
      // 394: aload 9
      // 396: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13619 ]
      // 399: lload 10
      // 39b: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: aload 43
      // 3a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13620 ]
      // 3a5: lload 10
      // 3a7: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: dload 44
      // 3ae: dsub
      // 3af: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1328 ]
      // 3b2: dsub
      // 3b3: lload 17
      // 3b5: dup2_x2
      // 3b6: pop2
      // 3b7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1329 ]
      // 3ba: bipush 5
      // 3bb: anewarray 87
      // 3be: dup_x2
      // 3bf: dup_x2
      // 3c0: pop
      // 3c1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c4: bipush 4
      // 3c5: swap
      // 3c6: aastore
      // 3c7: dup_x2
      // 3c8: dup_x2
      // 3c9: pop
      // 3ca: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3cd: bipush 3
      // 3ce: swap
      // 3cf: aastore
      // 3d0: dup_x2
      // 3d1: dup_x2
      // 3d2: pop
      // 3d3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d6: bipush 2
      // 3d7: swap
      // 3d8: aastore
      // 3d9: dup_x1
      // 3da: swap
      // 3db: bipush 1
      // 3dc: swap
      // 3dd: aastore
      // 3de: dup_x1
      // 3df: swap
      // 3e0: bipush 0
      // 3e1: swap
      // 3e2: aastore
      // 3e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13621 ]
      // 3e6: lload 10
      // 3e8: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ed: dload 44
      // 3ef: aload 0
      // 3f0: lload 27
      // 3f2: aload 4
      // 3f4: aload 43
      // 3f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13622 ]
      // 3f9: lload 10
      // 3fb: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: aload 43
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13623 ]
      // 405: lload 10
      // 407: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1330 ]
      // 40f: bipush 5
      // 410: anewarray 87
      // 413: dup_x2
      // 414: dup_x2
      // 415: pop
      // 416: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 419: bipush 4
      // 41a: swap
      // 41b: aastore
      // 41c: dup_x2
      // 41d: dup_x2
      // 41e: pop
      // 41f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 422: bipush 3
      // 423: swap
      // 424: aastore
      // 425: dup_x2
      // 426: dup_x2
      // 427: pop
      // 428: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 42b: bipush 2
      // 42c: swap
      // 42d: aastore
      // 42e: dup_x1
      // 42f: swap
      // 430: bipush 1
      // 431: swap
      // 432: aastore
      // 433: dup_x2
      // 434: dup_x2
      // 435: pop
      // 436: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 439: bipush 0
      // 43a: swap
      // 43b: aastore
      // 43c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13624 ]
      // 43f: lload 10
      // 441: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1331 ]
      // 449: lload 31
      // 44b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13625 ]
      // 44e: lload 10
      // 450: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: bipush 7
      // 457: anewarray 87
      // 45a: dup_x1
      // 45b: swap
      // 45c: bipush 6
      // 45e: swap
      // 45f: aastore
      // 460: dup_x2
      // 461: dup_x2
      // 462: pop
      // 463: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 466: bipush 5
      // 467: swap
      // 468: aastore
      // 469: dup_x2
      // 46a: dup_x2
      // 46b: pop
      // 46c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 46f: bipush 4
      // 470: swap
      // 471: aastore
      // 472: dup_x2
      // 473: dup_x2
      // 474: pop
      // 475: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 478: bipush 3
      // 479: swap
      // 47a: aastore
      // 47b: dup_x2
      // 47c: dup_x2
      // 47d: pop
      // 47e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 481: bipush 2
      // 482: swap
      // 483: aastore
      // 484: dup_x1
      // 485: swap
      // 486: bipush 1
      // 487: swap
      // 488: aastore
      // 489: dup_x1
      // 48a: swap
      // 48b: bipush 0
      // 48c: swap
      // 48d: aastore
      // 48e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13626 ]
      // 491: lload 10
      // 493: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 498: aload 0
      // 499: aload 4
      // 49b: new java/lang/StringBuilder
      // 49e: dup
      // 49f: invokespecial java/lang/StringBuilder.<init> ()V
      // 4a2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1599 ]
      // 4a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13627 ]
      // 4a8: lload 10
      // 4aa: lxor
      // 4ab: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13628 ]
      // 4b3: lload 10
      // 4b5: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: iload 7
      // 4bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13629 ]
      // 4bf: lload 10
      // 4c1: invokedynamic f (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13630 ]
      // 4c9: lload 10
      // 4cb: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d0: lload 35
      // 4d2: aload 46
      // 4d4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1332 ]
      // 4d7: aload 0
      // 4d8: lload 12
      // 4da: aload 9
      // 4dc: iload 14
      // 4de: i2b
      // 4df: invokedynamic run (Ldev/krypton/3S;JLdev/krypton/7t;B)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3S.5 (JLdev/krypton/7t;B)V, ()V ]
      // 4e4: aconst_null
      // 4e5: aload 0
      // 4e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13631 ]
      // 4e9: lload 10
      // 4eb: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: bipush 0
      // 4f1: bipush 9
      // 4f3: anewarray 87
      // 4f6: dup_x1
      // 4f7: swap
      // 4f8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4fb: bipush 8
      // 4fd: swap
      // 4fe: aastore
      // 4ff: dup_x1
      // 500: swap
      // 501: bipush 7
      // 503: swap
      // 504: aastore
      // 505: dup_x1
      // 506: swap
      // 507: bipush 6
      // 509: swap
      // 50a: aastore
      // 50b: dup_x1
      // 50c: swap
      // 50d: bipush 5
      // 50e: swap
      // 50f: aastore
      // 510: dup_x2
      // 511: dup_x2
      // 512: pop
      // 513: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 516: bipush 4
      // 517: swap
      // 518: aastore
      // 519: dup_x1
      // 51a: swap
      // 51b: bipush 3
      // 51c: swap
      // 51d: aastore
      // 51e: dup_x2
      // 51f: dup_x2
      // 520: pop
      // 521: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 524: bipush 2
      // 525: swap
      // 526: aastore
      // 527: dup_x1
      // 528: swap
      // 529: bipush 1
      // 52a: swap
      // 52b: aastore
      // 52c: dup_x1
      // 52d: swap
      // 52e: bipush 0
      // 52f: swap
      // 530: aastore
      // 531: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13632 ]
      // 534: lload 10
      // 536: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53b: new dev/krypton/1C
      // 53e: dup
      // 53f: aload 43
      // 541: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13633 ]
      // 544: lload 10
      // 546: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1333 ]
      // 54e: dadd
      // 54f: aload 43
      // 551: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13634 ]
      // 554: lload 10
      // 556: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55b: aload 43
      // 55d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13635 ]
      // 560: lload 10
      // 562: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 567: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1334 ]
      // 56a: dsub
      // 56b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1335 ]
      // 56e: ddiv
      // 56f: dadd
      // 570: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1336 ]
      // 573: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1337 ]
      // 576: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 579: astore 46
      // 57b: aload 46
      // 57d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13636 ]
      // 580: lload 10
      // 582: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 587: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1338 ]
      // 58a: dadd
      // 58b: dstore 47
      // 58d: aload 46
      // 58f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13637 ]
      // 592: lload 10
      // 594: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 599: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1339 ]
      // 59c: dadd
      // 59d: dstore 49
      // 59f: aload 4
      // 5a1: aload 0
      // 5a2: aload 46
      // 5a4: aload 0
      // 5a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13638 ]
      // 5a8: lload 10
      // 5aa: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5af: lload 19
      // 5b1: dup2_x1
      // 5b2: pop2
      // 5b3: bipush 0
      // 5b4: bipush 4
      // 5b5: anewarray 87
      // 5b8: dup_x1
      // 5b9: swap
      // 5ba: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5bd: bipush 3
      // 5be: swap
      // 5bf: aastore
      // 5c0: dup_x1
      // 5c1: swap
      // 5c2: bipush 2
      // 5c3: swap
      // 5c4: aastore
      // 5c5: dup_x2
      // 5c6: dup_x2
      // 5c7: pop
      // 5c8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5cb: bipush 1
      // 5cc: swap
      // 5cd: aastore
      // 5ce: dup_x1
      // 5cf: swap
      // 5d0: bipush 0
      // 5d1: swap
      // 5d2: aastore
      // 5d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13639 ]
      // 5d6: lload 10
      // 5d8: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5dd: ifeq 5f1
      // 5e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13640 ]
      // 5e3: lload 10
      // 5e5: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ea: goto 5fb
      // 5ed: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5f0: athrow
      // 5f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13641 ]
      // 5f4: lload 10
      // 5f6: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: dload 47
      // 5fd: lload 23
      // 5ff: dload 49
      // 601: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1340 ]
      // 604: bipush 5
      // 605: anewarray 87
      // 608: dup_x2
      // 609: dup_x2
      // 60a: pop
      // 60b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 60e: bipush 4
      // 60f: swap
      // 610: aastore
      // 611: dup_x2
      // 612: dup_x2
      // 613: pop
      // 614: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 617: bipush 3
      // 618: swap
      // 619: aastore
      // 61a: dup_x2
      // 61b: dup_x2
      // 61c: pop
      // 61d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 620: bipush 2
      // 621: swap
      // 622: aastore
      // 623: dup_x2
      // 624: dup_x2
      // 625: pop
      // 626: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 629: bipush 1
      // 62a: swap
      // 62b: aastore
      // 62c: dup_x1
      // 62d: swap
      // 62e: bipush 0
      // 62f: swap
      // 630: aastore
      // 631: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13642 ]
      // 634: lload 10
      // 636: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63b: aload 4
      // 63d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13643 ]
      // 640: lload 10
      // 642: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 647: dload 47
      // 649: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1341 ]
      // 64c: dsub
      // 64d: dload 49
      // 64f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1342 ]
      // 652: dsub
      // 653: dload 47
      // 655: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1343 ]
      // 658: dadd
      // 659: dload 49
      // 65b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1344 ]
      // 65e: dadd
      // 65f: lload 29
      // 661: dup2_x2
      // 662: pop2
      // 663: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1345 ]
      // 666: bipush 7
      // 668: anewarray 87
      // 66b: dup_x2
      // 66c: dup_x2
      // 66d: pop
      // 66e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 671: bipush 6
      // 673: swap
      // 674: aastore
      // 675: dup_x2
      // 676: dup_x2
      // 677: pop
      // 678: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 67b: bipush 5
      // 67c: swap
      // 67d: aastore
      // 67e: dup_x2
      // 67f: dup_x2
      // 680: pop
      // 681: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 684: bipush 4
      // 685: swap
      // 686: aastore
      // 687: dup_x2
      // 688: dup_x2
      // 689: pop
      // 68a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 68d: bipush 3
      // 68e: swap
      // 68f: aastore
      // 690: dup_x2
      // 691: dup_x2
      // 692: pop
      // 693: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 696: bipush 2
      // 697: swap
      // 698: aastore
      // 699: dup_x2
      // 69a: dup_x2
      // 69b: pop
      // 69c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 69f: bipush 1
      // 6a0: swap
      // 6a1: aastore
      // 6a2: dup_x1
      // 6a3: swap
      // 6a4: bipush 0
      // 6a5: swap
      // 6a6: aastore
      // 6a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13644 ]
      // 6aa: lload 10
      // 6ac: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b1: aload 0
      // 6b2: aload 42
      // 6b4: iload 8
      // 6b6: iflt 79b
      // 6b9: ifnull 772
      // 6bc: aload 4
      // 6be: new java/lang/StringBuilder
      // 6c1: dup
      // 6c2: invokespecial java/lang/StringBuilder.<init> ()V
      // 6c5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1600 ]
      // 6c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13645 ]
      // 6cb: lload 10
      // 6cd: lxor
      // 6ce: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13646 ]
      // 6d6: lload 10
      // 6d8: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dd: iload 7
      // 6df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13647 ]
      // 6e2: lload 10
      // 6e4: invokedynamic f (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13648 ]
      // 6ec: lload 10
      // 6ee: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f3: lload 35
      // 6f5: aload 46
      // 6f7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1346 ]
      // 6fa: aload 0
      // 6fb: aload 9
      // 6fd: lload 25
      // 6ff: invokedynamic run (Ldev/krypton/3S;Ldev/krypton/7t;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3S.0 (Ldev/krypton/7t;J)V, ()V ]
      // 704: aconst_null
      // 705: aload 0
      // 706: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13649 ]
      // 709: lload 10
      // 70b: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 710: bipush 0
      // 711: bipush 9
      // 713: anewarray 87
      // 716: dup_x1
      // 717: swap
      // 718: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 71b: bipush 8
      // 71d: swap
      // 71e: aastore
      // 71f: dup_x1
      // 720: swap
      // 721: bipush 7
      // 723: swap
      // 724: aastore
      // 725: dup_x1
      // 726: swap
      // 727: bipush 6
      // 729: swap
      // 72a: aastore
      // 72b: dup_x1
      // 72c: swap
      // 72d: bipush 5
      // 72e: swap
      // 72f: aastore
      // 730: dup_x2
      // 731: dup_x2
      // 732: pop
      // 733: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 736: bipush 4
      // 737: swap
      // 738: aastore
      // 739: dup_x1
      // 73a: swap
      // 73b: bipush 3
      // 73c: swap
      // 73d: aastore
      // 73e: dup_x2
      // 73f: dup_x2
      // 740: pop
      // 741: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 744: bipush 2
      // 745: swap
      // 746: aastore
      // 747: dup_x1
      // 748: swap
      // 749: bipush 1
      // 74a: swap
      // 74b: aastore
      // 74c: dup_x1
      // 74d: swap
      // 74e: bipush 0
      // 74f: swap
      // 750: aastore
      // 751: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13650 ]
      // 754: lload 10
      // 756: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75b: iload 7
      // 75d: iload 2
      // 75e: bipush 1
      // 75f: isub
      // 760: if_icmpge 7a5
      // 763: goto 76a
      // 766: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 769: athrow
      // 76a: aload 0
      // 76b: goto 772
      // 76e: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 771: athrow
      // 772: aload 4
      // 774: aload 43
      // 776: lload 37
      // 778: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1347 ]
      // 77b: bipush 4
      // 77c: anewarray 87
      // 77f: dup_x2
      // 780: dup_x2
      // 781: pop
      // 782: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 785: bipush 3
      // 786: swap
      // 787: aastore
      // 788: dup_x2
      // 789: dup_x2
      // 78a: pop
      // 78b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78e: bipush 2
      // 78f: swap
      // 790: aastore
      // 791: dup_x1
      // 792: swap
      // 793: bipush 1
      // 794: swap
      // 795: aastore
      // 796: dup_x1
      // 797: swap
      // 798: bipush 0
      // 799: swap
      // 79a: aastore
      // 79b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13651 ]
      // 79e: lload 10
      // 7a0: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a5: return
   }

   private void _/* $VF was: 0*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3h
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast dev/krypton/1C
      // 00f: astore 2
      // 010: dup
      // 011: bipush 3
      // 012: aaload
      // 013: checkcast java/lang/Integer
      // 016: invokevirtual java/lang/Integer.intValue ()I
      // 019: istore 3
      // 01a: dup
      // 01b: bipush 2
      // 01c: aaload
      // 01d: checkcast java/lang/Long
      // 020: invokevirtual java/lang/Long.longValue ()J
      // 023: lstore 5
      // 025: pop
      // 026: getstatic dev/krypton/3S.a J
      // 029: lload 5
      // 02b: lxor
      // 02c: lstore 5
      // 02e: lload 5
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13652 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13653 ]
      // 038: land
      // 039: lstore 7
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13654 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13655 ]
      // 043: land
      // 044: lstore 9
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13656 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13657 ]
      // 04e: land
      // 04f: lstore 11
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13658 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13659 ]
      // 059: land
      // 05a: lstore 13
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13660 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13661 ]
      // 064: land
      // 065: lstore 15
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13662 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13663 ]
      // 06f: land
      // 070: lstore 17
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13664 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13665 ]
      // 07a: land
      // 07b: lstore 19
      // 07d: dup2
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13666 ]
      // 081: lxor
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13667 ]
      // 085: land
      // 086: lstore 21
      // 088: dup2
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13668 ]
      // 08c: lxor
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13669 ]
      // 090: land
      // 091: lstore 23
      // 093: pop2
      // 094: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 097: astore 28
      // 099: aload 0
      // 09a: aload 2
      // 09b: lload 21
      // 09d: iload 3
      // 09e: bipush 3
      // 09f: anewarray 87
      // 0a2: dup_x1
      // 0a3: swap
      // 0a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a7: bipush 2
      // 0a8: swap
      // 0a9: aastore
      // 0aa: dup_x2
      // 0ab: dup_x2
      // 0ac: pop
      // 0ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b0: bipush 1
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: bipush 0
      // 0b6: swap
      // 0b7: aastore
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13670 ]
      // 0bb: lload 5
      // 0bd: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: astore 29
      // 0c4: aload 29
      // 0c6: aload 28
      // 0c8: ifnull 0fe
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13671 ]
      // 0ce: lload 5
      // 0d0: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 0
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13672 ]
      // 0d9: lload 5
      // 0db: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13673 ]
      // 0e3: lload 5
      // 0e5: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: dcmpg
      // 0eb: iflt 136
      // 0ee: goto 0f5
      // 0f1: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f4: athrow
      // 0f5: aload 29
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13674 ]
      // 101: lload 5
      // 103: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 0
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13675 ]
      // 10c: lload 5
      // 10e: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13676 ]
      // 116: lload 5
      // 118: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: dcmpl
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13677 ]
      // 121: lload 5
      // 123: lcmp
      // 124: iflt 14c
      // 127: aload 28
      // 129: ifnull 14c
      // 12c: ifle 137
      // 12f: goto 136
      // 132: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 135: athrow
      // 136: return
      // 137: aload 0
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13678 ]
      // 13b: lload 5
      // 13d: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13679 ]
      // 145: lload 5
      // 147: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: aload 28
      // 14e: ifnull 171
      // 151: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1601 ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13680 ]
      // 157: lload 5
      // 159: lxor
      // 15a: invokedynamic l (IJ)I bsm=dev/krypton/3S.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: if_icmpge 174
      // 162: goto 169
      // 165: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: bipush 1
      // 16a: goto 171
      // 16d: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 170: athrow
      // 171: goto 175
      // 174: bipush 0
      // 175: istore 30
      // 177: iload 30
      // 179: aload 28
      // 17b: ifnull 1e0
      // 17e: ifeq 23d
      // 181: goto 188
      // 184: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 187: athrow
      // 188: aload 0
      // 189: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13681 ]
      // 18c: lload 5
      // 18e: lcmp
      // 18f: iflt 1e4
      // 192: aload 28
      // 194: ifnull 1e4
      // 197: goto 19e
      // 19a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19d: athrow
      // 19e: aload 29
      // 1a0: aload 0
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13682 ]
      // 1a4: lload 5
      // 1a6: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: lload 15
      // 1ad: dup2_x1
      // 1ae: pop2
      // 1af: bipush 0
      // 1b0: bipush 4
      // 1b1: anewarray 87
      // 1b4: dup_x1
      // 1b5: swap
      // 1b6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b9: bipush 3
      // 1ba: swap
      // 1bb: aastore
      // 1bc: dup_x1
      // 1bd: swap
      // 1be: bipush 2
      // 1bf: swap
      // 1c0: aastore
      // 1c1: dup_x2
      // 1c2: dup_x2
      // 1c3: pop
      // 1c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1c7: bipush 1
      // 1c8: swap
      // 1c9: aastore
      // 1ca: dup_x1
      // 1cb: swap
      // 1cc: bipush 0
      // 1cd: swap
      // 1ce: aastore
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13683 ]
      // 1d2: lload 5
      // 1d4: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: goto 1e0
      // 1dc: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1df: athrow
      // 1e0: ifeq 23d
      // 1e3: aload 0
      // 1e4: aload 4
      // 1e6: aload 29
      // 1e8: iload 3
      // 1e9: aload 28
      // 1eb: ifnull 1f9
      // 1ee: ifne 1fc
      // 1f1: goto 1f8
      // 1f4: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f7: athrow
      // 1f8: bipush 1
      // 1f9: goto 1fd
      // 1fc: bipush 0
      // 1fd: bipush 1
      // 1fe: istore 25
      // 200: istore 26
      // 202: astore 27
      // 204: lload 17
      // 206: aload 27
      // 208: iload 26
      // 20a: iload 25
      // 20c: bipush 5
      // 20d: anewarray 87
      // 210: dup_x1
      // 211: swap
      // 212: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 215: bipush 4
      // 216: swap
      // 217: aastore
      // 218: dup_x1
      // 219: swap
      // 21a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21d: bipush 3
      // 21e: swap
      // 21f: aastore
      // 220: dup_x1
      // 221: swap
      // 222: bipush 2
      // 223: swap
      // 224: aastore
      // 225: dup_x2
      // 226: dup_x2
      // 227: pop
      // 228: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22b: bipush 1
      // 22c: swap
      // 22d: aastore
      // 22e: dup_x1
      // 22f: swap
      // 230: bipush 0
      // 231: swap
      // 232: aastore
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13684 ]
      // 236: lload 5
      // 238: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: aload 29
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13685 ]
      // 242: lload 5
      // 244: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1348 ]
      // 24c: dadd
      // 24d: dstore 31
      // 24f: aload 29
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13686 ]
      // 254: lload 5
      // 256: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: aload 29
      // 25d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13687 ]
      // 260: lload 5
      // 262: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1349 ]
      // 26a: ddiv
      // 26b: dadd
      // 26c: dstore 33
      // 26e: aload 4
      // 270: iload 30
      // 272: ifeq 286
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13688 ]
      // 278: lload 5
      // 27a: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: goto 290
      // 282: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 285: athrow
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13689 ]
      // 289: lload 5
      // 28b: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: dload 31
      // 292: lload 19
      // 294: dload 33
      // 296: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1350 ]
      // 299: bipush 5
      // 29a: anewarray 87
      // 29d: dup_x2
      // 29e: dup_x2
      // 29f: pop
      // 2a0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a3: bipush 4
      // 2a4: swap
      // 2a5: aastore
      // 2a6: dup_x2
      // 2a7: dup_x2
      // 2a8: pop
      // 2a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ac: bipush 3
      // 2ad: swap
      // 2ae: aastore
      // 2af: dup_x2
      // 2b0: dup_x2
      // 2b1: pop
      // 2b2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b5: bipush 2
      // 2b6: swap
      // 2b7: aastore
      // 2b8: dup_x2
      // 2b9: dup_x2
      // 2ba: pop
      // 2bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2be: bipush 1
      // 2bf: swap
      // 2c0: aastore
      // 2c1: dup_x1
      // 2c2: swap
      // 2c3: bipush 0
      // 2c4: swap
      // 2c5: aastore
      // 2c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13690 ]
      // 2c9: lload 5
      // 2cb: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: aload 4
      // 2d2: lload 11
      // 2d4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1602 ]
      // 2d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13691 ]
      // 2da: lload 5
      // 2dc: lxor
      // 2dd: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: dload 31
      // 2e4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1351 ]
      // 2e7: dsub
      // 2e8: dload 33
      // 2ea: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1352 ]
      // 2ed: dsub
      // 2ee: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1353 ]
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13692 ]
      // 2f4: lload 5
      // 2f6: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: bipush 6
      // 2fd: anewarray 87
      // 300: dup_x1
      // 301: swap
      // 302: bipush 5
      // 303: swap
      // 304: aastore
      // 305: dup_x2
      // 306: dup_x2
      // 307: pop
      // 308: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 30b: bipush 4
      // 30c: swap
      // 30d: aastore
      // 30e: dup_x2
      // 30f: dup_x2
      // 310: pop
      // 311: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 314: bipush 3
      // 315: swap
      // 316: aastore
      // 317: dup_x2
      // 318: dup_x2
      // 319: pop
      // 31a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31d: bipush 2
      // 31e: swap
      // 31f: aastore
      // 320: dup_x1
      // 321: swap
      // 322: bipush 1
      // 323: swap
      // 324: aastore
      // 325: dup_x2
      // 326: dup_x2
      // 327: pop
      // 328: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32b: bipush 0
      // 32c: swap
      // 32d: aastore
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13693 ]
      // 331: lload 5
      // 333: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: aload 0
      // 339: aload 4
      // 33b: iload 30
      // 33d: lload 5
      // 33f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13694 ]
      // 342: lcmp
      // 343: ifgt 361
      // 346: ifeq 35e
      // 349: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1603 ]
      // 34c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13695 ]
      // 34f: lload 5
      // 351: lxor
      // 352: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: goto 36c
      // 35a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35d: athrow
      // 35e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1604 ]
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13696 ]
      // 364: lload 5
      // 366: lxor
      // 367: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: aload 29
      // 36e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13697 ]
      // 371: lload 5
      // 373: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1354 ]
      // 37b: dadd
      // 37c: aload 0
      // 37d: lload 9
      // 37f: aload 4
      // 381: aload 29
      // 383: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13698 ]
      // 386: lload 5
      // 388: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: aload 29
      // 38f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13699 ]
      // 392: lload 5
      // 394: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1355 ]
      // 39c: bipush 5
      // 39d: anewarray 87
      // 3a0: dup_x2
      // 3a1: dup_x2
      // 3a2: pop
      // 3a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a6: bipush 4
      // 3a7: swap
      // 3a8: aastore
      // 3a9: dup_x2
      // 3aa: dup_x2
      // 3ab: pop
      // 3ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3af: bipush 3
      // 3b0: swap
      // 3b1: aastore
      // 3b2: dup_x2
      // 3b3: dup_x2
      // 3b4: pop
      // 3b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b8: bipush 2
      // 3b9: swap
      // 3ba: aastore
      // 3bb: dup_x1
      // 3bc: swap
      // 3bd: bipush 1
      // 3be: swap
      // 3bf: aastore
      // 3c0: dup_x2
      // 3c1: dup_x2
      // 3c2: pop
      // 3c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c6: bipush 0
      // 3c7: swap
      // 3c8: aastore
      // 3c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13700 ]
      // 3cc: lload 5
      // 3ce: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1356 ]
      // 3d6: iload 30
      // 3d8: ifeq 3ec
      // 3db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13701 ]
      // 3de: lload 5
      // 3e0: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: goto 3f6
      // 3e8: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3eb: athrow
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13702 ]
      // 3ef: lload 5
      // 3f1: invokedynamic O (JJ)Ldev/krypton/2l; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f6: lload 13
      // 3f8: dup2_x1
      // 3f9: pop2
      // 3fa: bipush 7
      // 3fc: anewarray 87
      // 3ff: dup_x1
      // 400: swap
      // 401: bipush 6
      // 403: swap
      // 404: aastore
      // 405: dup_x2
      // 406: dup_x2
      // 407: pop
      // 408: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 40b: bipush 5
      // 40c: swap
      // 40d: aastore
      // 40e: dup_x2
      // 40f: dup_x2
      // 410: pop
      // 411: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 414: bipush 4
      // 415: swap
      // 416: aastore
      // 417: dup_x2
      // 418: dup_x2
      // 419: pop
      // 41a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41d: bipush 3
      // 41e: swap
      // 41f: aastore
      // 420: dup_x2
      // 421: dup_x2
      // 422: pop
      // 423: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 426: bipush 2
      // 427: swap
      // 428: aastore
      // 429: lload 5
      // 42b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13703 ]
      // 42e: lcmp
      // 42f: ifge 4ae
      // 432: dup_x1
      // 433: swap
      // 434: bipush 1
      // 435: swap
      // 436: aastore
      // 437: dup_x1
      // 438: swap
      // 439: bipush 0
      // 43a: swap
      // 43b: aastore
      // 43c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13704 ]
      // 43f: lload 5
      // 441: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: iload 30
      // 448: ifeq 4c9
      // 44b: aload 0
      // 44c: aload 4
      // 44e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1605 ]
      // 451: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13705 ]
      // 454: lload 5
      // 456: lxor
      // 457: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: lload 23
      // 45e: aload 29
      // 460: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1357 ]
      // 463: aload 0
      // 464: lload 7
      // 466: invokedynamic run (Ldev/krypton/3S;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3S.1 (J)V, ()V ]
      // 46b: aconst_null
      // 46c: aload 0
      // 46d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13706 ]
      // 470: lload 5
      // 472: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: bipush 0
      // 478: bipush 9
      // 47a: anewarray 87
      // 47d: dup_x1
      // 47e: swap
      // 47f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 482: bipush 8
      // 484: swap
      // 485: aastore
      // 486: dup_x1
      // 487: swap
      // 488: bipush 7
      // 48a: swap
      // 48b: aastore
      // 48c: dup_x1
      // 48d: swap
      // 48e: bipush 6
      // 490: swap
      // 491: aastore
      // 492: dup_x1
      // 493: swap
      // 494: bipush 5
      // 495: swap
      // 496: aastore
      // 497: dup_x2
      // 498: dup_x2
      // 499: pop
      // 49a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 49d: bipush 4
      // 49e: swap
      // 49f: aastore
      // 4a0: dup_x1
      // 4a1: swap
      // 4a2: bipush 3
      // 4a3: swap
      // 4a4: aastore
      // 4a5: dup_x2
      // 4a6: dup_x2
      // 4a7: pop
      // 4a8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ab: bipush 2
      // 4ac: swap
      // 4ad: aastore
      // 4ae: dup_x1
      // 4af: swap
      // 4b0: bipush 1
      // 4b1: swap
      // 4b2: aastore
      // 4b3: dup_x1
      // 4b4: swap
      // 4b5: bipush 0
      // 4b6: swap
      // 4b7: aastore
      // 4b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13707 ]
      // 4bb: lload 5
      // 4bd: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: goto 4c9
      // 4c5: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4c8: athrow
      // 4c9: return
   }

   private void _/* $VF was: 1*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/7t
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/3S.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13708 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13709 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13710 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13711 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13712 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13713 ]
      // 038: land
      // 039: lstore 9
      // 03b: pop2
      // 03c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 03f: astore 11
      // 041: aload 0
      // 042: aload 11
      // 044: ifnull 063
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13714 ]
      // 04a: lload 3
      // 04b: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/7t; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 2
      // 051: if_acmpeq 095
      // 054: goto 05b
      // 057: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05a: athrow
      // 05b: aload 0
      // 05c: goto 063
      // 05f: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 062: athrow
      // 063: aload 11
      // 065: lload 3
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13715 ]
      // 069: lcmp
      // 06a: ifge 130
      // 06d: ifnull 10f
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13716 ]
      // 073: lload 3
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13717 ]
      // 077: lcmp
      // 078: ifgt 0f0
      // 07b: lload 3
      // 07c: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 2
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13718 ]
      // 085: lload 3
      // 086: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ifne 09a
      // 08e: goto 095
      // 091: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 094: athrow
      // 095: return
      // 096: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 2
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13719 ]
      // 09f: lload 3
      // 0a0: invokedynamic å (Ljava/lang/Object;Ldev/krypton/7t;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: aload 0
      // 0a6: aload 2
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13720 ]
      // 0aa: lload 3
      // 0ab: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13721 ]
      // 0b3: lload 3
      // 0b4: invokedynamic å (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 0
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13722 ]
      // 0bd: lload 3
      // 0be: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 2
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13723 ]
      // 0c7: lload 3
      // 0c8: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: lload 5
      // 0cf: dup2_x1
      // 0d0: pop2
      // 0d1: bipush 2
      // 0d2: anewarray 87
      // 0d5: dup_x1
      // 0d6: swap
      // 0d7: bipush 1
      // 0d8: swap
      // 0d9: aastore
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13724 ]
      // 0e6: lload 3
      // 0e7: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aload 0
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13725 ]
      // 0f0: lload 3
      // 0f1: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: lload 7
      // 0f8: bipush 1
      // 0f9: anewarray 87
      // 0fc: dup_x2
      // 0fd: dup_x2
      // 0fe: pop
      // 0ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 102: bipush 0
      // 103: swap
      // 104: aastore
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13726 ]
      // 108: lload 3
      // 109: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 0
      // 10f: lload 9
      // 111: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1606 ]
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13727 ]
      // 117: lload 3
      // 118: lxor
      // 119: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: bipush 2
      // 11f: anewarray 87
      // 122: dup_x1
      // 123: swap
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
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13728 ]
      // 133: lload 3
      // 134: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: return
   }

   private void _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/7t
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/3S.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13729 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13730 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13731 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13732 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13733 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13734 ]
      // 039: land
      // 03a: lstore 9
      // 03c: pop2
      // 03d: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 040: astore 11
      // 042: aload 0
      // 043: aload 11
      // 045: ifnull 0ac
      // 048: aconst_null
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13735 ]
      // 04c: lload 2
      // 04d: invokedynamic å (Ljava/lang/Object;Ldev/krypton/7t;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: aload 4
      // 054: aload 0
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13736 ]
      // 058: lload 2
      // 059: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: lload 7
      // 060: bipush 1
      // 061: anewarray 87
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13737 ]
      // 070: lload 2
      // 071: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13738 ]
      // 079: lload 2
      // 07a: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13739 ]
      // 082: lload 2
      // 083: invokedynamic å (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 4
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13740 ]
      // 08d: lload 2
      // 08e: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13741 ]
      // 096: lload 2
      // 097: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ifne 0ab
      // 09f: goto 0a6
      // 0a2: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a5: athrow
      // 0a6: return
      // 0a7: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13742 ]
      // 0af: lload 2
      // 0b0: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 4
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13743 ]
      // 0ba: lload 2
      // 0bb: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: istore 12
      // 0c2: aload 0
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13744 ]
      // 0c6: lload 2
      // 0c7: lload 2
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13745 ]
      // 0cb: lcmp
      // 0cc: ifge 0ea
      // 0cf: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: aload 4
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13746 ]
      // 0d9: lload 2
      // 0da: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 11
      // 0e1: ifnull 10b
      // 0e4: pop
      // 0e5: aload 0
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13747 ]
      // 0e9: lload 2
      // 0ea: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13748 ]
      // 0f2: lload 2
      // 0f3: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ifne 10e
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 101: athrow
      // 102: iload 12
      // 104: goto 10b
      // 107: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10a: athrow
      // 10b: ifge 10f
      // 10e: return
      // 10f: aload 0
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13749 ]
      // 113: lload 2
      // 114: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: astore 13
      // 11b: aload 0
      // 11c: bipush 47
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13750 ]
      // 121: lload 2
      // 122: lxor
      // 123: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: lload 9
      // 12a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1607 ]
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13751 ]
      // 130: lload 2
      // 131: lxor
      // 132: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: aload 0
      // 138: aload 4
      // 13a: aload 13
      // 13c: lload 5
      // 13e: iload 12
      // 140: invokedynamic run (Ldev/krypton/3S;Ldev/krypton/7t;Ljava/lang/String;JI)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3S.1 (Ldev/krypton/7t;Ljava/lang/String;JI)V, ()V ]
      // 145: bipush 4
      // 146: anewarray 87
      // 149: dup_x1
      // 14a: swap
      // 14b: bipush 3
      // 14c: swap
      // 14d: aastore
      // 14e: dup_x1
      // 14f: swap
      // 150: bipush 2
      // 151: swap
      // 152: aastore
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: bipush 1
      // 15a: swap
      // 15b: aastore
      // 15c: dup_x1
      // 15d: swap
      // 15e: bipush 0
      // 15f: swap
      // 160: aastore
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13752 ]
      // 164: lload 2
      // 165: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: return
   }

   private void _/* $VF was: 1*/(long var1) {
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",13753>()) & (long)Constants.cl<"c",13754>();
      long var5 = (var1 ^ (long)Constants.cl<"c",13755>()) & (long)Constants.cl<"c",13756>();

      try {
         if (f<"f">(f<"ë">(this, (long)Constants.cl<"c",13757>(), var1), (long)Constants.cl<"c",13758>(), var1)
            >= d<"l">((int)Constants.ci<"c",1608>(), (long)Constants.cl<"c",13759>() ^ var1)) {
            return;
         }
      } catch (2Q var8) {
         throw a(var8);
      }

      7t var7 = new 7t(var3, (String)Constants.cs<"c",7975>());
      f<"f">(f<"ë">(this, (long)Constants.cl<"c",13760>(), var1), var7, (long)Constants.cl<"c",13761>(), var1);
      f<"f">(this, new Object[]{var7, var5}, (long)Constants.cl<"c",13762>(), var1);
      f<"å">(this, (boolean)d<"l">((int)Constants.ci<"c",1609>(), (long)Constants.cl<"c",13763>() ^ var1), (long)Constants.cl<"c",13764>(), var1);
   }

   private void _/* $VF was: 6*/(Object[] param1) {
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
      // 00e: checkcast dev/krypton/7t
      // 011: astore 4
      // 013: pop
      // 014: getstatic dev/krypton/3S.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13765 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13766 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13767 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13768 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13769 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13770 ]
      // 039: land
      // 03a: lstore 9
      // 03c: pop2
      // 03d: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 040: astore 11
      // 042: aload 0
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13771 ]
      // 046: lload 2
      // 047: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 4
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13772 ]
      // 051: lload 2
      // 052: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: istore 12
      // 059: iload 12
      // 05b: ifge 063
      // 05e: return
      // 05f: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 062: athrow
      // 063: aload 0
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13773 ]
      // 067: lload 2
      // 068: lcmp
      // 069: iflt 0ce
      // 06c: aload 11
      // 06e: ifnull 0ce
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13774 ]
      // 074: lload 2
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13775 ]
      // 078: lcmp
      // 079: ifgt 0bd
      // 07c: lload 2
      // 07d: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/7t; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 4
      // 084: if_acmpne 0b9
      // 087: goto 08e
      // 08a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08d: athrow
      // 08e: aload 0
      // 08f: aconst_null
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13776 ]
      // 093: lload 2
      // 094: invokedynamic å (Ljava/lang/Object;Ldev/krypton/7t;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: aload 0
      // 09a: lload 7
      // 09c: aconst_null
      // 09d: bipush 2
      // 09e: anewarray 87
      // 0a1: dup_x1
      // 0a2: swap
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
      // 0af: invokespecial dev/krypton/3M.3E ([Ljava/lang/Object;)V
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13777 ]
      // 0bd: lload 2
      // 0be: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: iload 12
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13778 ]
      // 0c8: lload 2
      // 0c9: invokedynamic f (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: pop
      // 0cf: aload 4
      // 0d1: aload 11
      // 0d3: ifnull 0f9
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13779 ]
      // 0d9: lload 2
      // 0da: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13780 ]
      // 0e2: lload 2
      // 0e3: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ifeq 0f7
      // 0eb: goto 0f2
      // 0ee: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f1: athrow
      // 0f2: return
      // 0f3: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: aload 4
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13781 ]
      // 0fc: lload 2
      // 0fd: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: astore 13
      // 104: aload 0
      // 105: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1610 ]
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13782 ]
      // 10b: lload 2
      // 10c: lxor
      // 10d: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: lload 9
      // 114: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1611 ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13783 ]
      // 11a: lload 2
      // 11b: lxor
      // 11c: invokedynamic n (IJ)Ljava/lang/String; bsm=dev/krypton/3S.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 0
      // 122: aload 4
      // 124: aload 13
      // 126: lload 5
      // 128: iload 12
      // 12a: invokedynamic run (Ldev/krypton/3S;Ldev/krypton/7t;Ljava/lang/String;JI)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/3S.1 (Ldev/krypton/7t;Ljava/lang/String;JI)V, ()V ]
      // 12f: bipush 4
      // 130: anewarray 87
      // 133: dup_x1
      // 134: swap
      // 135: bipush 3
      // 136: swap
      // 137: aastore
      // 138: dup_x1
      // 139: swap
      // 13a: bipush 2
      // 13b: swap
      // 13c: aastore
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 1
      // 144: swap
      // 145: aastore
      // 146: dup_x1
      // 147: swap
      // 148: bipush 0
      // 149: swap
      // 14a: aastore
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13784 ]
      // 14e: lload 2
      // 14f: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: return
   }

   private void _/* $VF was: 3*/(Object[] param1) {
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
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast dev/krypton/7t
      // 11: astore 6
      // 13: pop
      // 14: getstatic dev/krypton/3S.a J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 1d: astore 7
      // 1f: aload 0
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13785 ]
      // 23: lload 2
      // 24: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: aload 7
      // 2b: ifnull 6b
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13786 ]
      // 31: lload 2
      // 32: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1612 ]
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13787 ]
      // 3d: lload 2
      // 3e: lxor
      // 3f: invokedynamic l (IJ)I bsm=dev/krypton/3S.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: if_icmpge 79
      // 47: goto 4e
      // 4a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d: athrow
      // 4e: aload 0
      // 4f: aload 7
      // 51: ifnull 90
      // 54: goto 5b
      // 57: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5a: athrow
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13788 ]
      // 5e: lload 2
      // 5f: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: goto 6b
      // 67: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6a: athrow
      // 6b: aload 6
      // 6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13789 ]
      // 70: lload 2
      // 71: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: ifeq 7e
      // 79: return
      // 7a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d: athrow
      // 7e: aload 6
      // 80: aload 1
      // 81: bipush 2
      // 82: aaload
      // 83: checkcast java/lang/String
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13790 ]
      // 89: lload 2
      // 8a: invokedynamic å (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: aload 0
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13791 ]
      // 93: lload 2
      // 94: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: aload 1
      // 9a: bipush 3
      // 9b: aaload
      // 9c: checkcast java/lang/Integer
      // 9f: invokevirtual java/lang/Integer.intValue ()I
      // a2: aload 0
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13792 ]
      // a6: lload 2
      // a7: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13793 ]
      // af: lload 2
      // b0: invokedynamic f (Ljava/lang/Object;JJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13794 ]
      // b8: lload 2
      // b9: invokedynamic j (IIJJ)I bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: aload 6
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13795 ]
      // c3: lload 2
      // c4: invokedynamic f (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: return
   }

   private void _/* $VF was: 9*/(short param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: iload 1
      // 001: i2l
      // 002: bipush 48
      // 004: lshl
      // 005: lload 2
      // 006: bipush 16
      // 008: lshl
      // 009: bipush 16
      // 00b: lushr
      // 00c: lor
      // 00d: getstatic dev/krypton/3S.a J
      // 010: lxor
      // 011: lstore 4
      // 013: lload 4
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13796 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13797 ]
      // 01d: land
      // 01e: lstore 6
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13798 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13799 ]
      // 028: land
      // 029: lstore 8
      // 02b: pop2
      // 02c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 02f: astore 10
      // 031: aload 0
      // 032: aload 10
      // 034: ifnull 053
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13800 ]
      // 03a: lload 4
      // 03c: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/7t; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ifnull 072
      // 044: goto 04b
      // 047: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 04a: athrow
      // 04b: aload 0
      // 04c: goto 053
      // 04f: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 052: athrow
      // 053: lload 6
      // 055: aconst_null
      // 056: bipush 2
      // 057: anewarray 87
      // 05a: dup_x1
      // 05b: swap
      // 05c: bipush 1
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x2
      // 060: dup_x2
      // 061: pop
      // 062: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 065: bipush 0
      // 066: swap
      // 067: aastore
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13801 ]
      // 06b: lload 4
      // 06d: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: new java/util/ArrayList
      // 075: dup
      // 076: invokespecial java/util/ArrayList.<init> ()V
      // 079: astore 11
      // 07b: aload 0
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13802 ]
      // 07f: lload 4
      // 081: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13803 ]
      // 089: lload 4
      // 08b: invokedynamic f (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: astore 12
      // 092: aload 12
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13804 ]
      // 097: lload 4
      // 099: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ifeq 112
      // 0a1: aload 12
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13805 ]
      // 0a6: lload 4
      // 0a8: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: checkcast dev/krypton/7t
      // 0b0: astore 13
      // 0b2: aload 10
      // 0b4: ifnull 169
      // 0b7: aload 13
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13806 ]
      // 0bc: lload 4
      // 0be: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13807 ]
      // 0c6: lload 4
      // 0c8: invokedynamic f (Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 10
      // 0cf: ifnull 10c
      // 0d2: goto 0d9
      // 0d5: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d8: athrow
      // 0d9: ifne 10d
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e2: athrow
      // 0e3: aload 11
      // 0e5: aload 13
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13808 ]
      // 0ea: lload 4
      // 0ec: invokedynamic ë (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13809 ]
      // 0f4: lload 4
      // 0f6: invokedynamic f (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13810 ]
      // 0fe: lload 4
      // 100: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: goto 10c
      // 108: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10b: athrow
      // 10c: pop
      // 10d: aload 10
      // 10f: ifnonnull 092
      // 112: aload 0
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13811 ]
      // 116: lload 4
      // 118: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: iload 1
      // 11e: iflt 0ad
      // 121: lload 8
      // 123: aload 11
      // 125: bipush 2
      // 126: anewarray 87
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 1
      // 12c: swap
      // 12d: aastore
      // 12e: dup_x2
      // 12f: dup_x2
      // 130: pop
      // 131: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 134: bipush 0
      // 135: swap
      // 136: aastore
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13812 ]
      // 13a: lload 4
      // 13c: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13813 ]
      // 144: lload 4
      // 146: invokedynamic O (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13814 ]
      // 14e: lload 4
      // 150: invokedynamic O (JJ)Ldev/krypton/2E; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13815 ]
      // 158: lload 4
      // 15a: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13816 ]
      // 162: lload 4
      // 164: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: return
   }

   private void _/* $VF was: 0*/(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      f<"f">(
         f<"O">((long)Constants.cl<"c",13817>(), var4),
         f<"ë">(f<"O">((long)Constants.cl<"c",13818>(), var4), (long)Constants.cl<"c",13819>(), var4),
         (long)Constants.cl<"c",13820>(),
         var4
      );
   }

   @Override
   protected boolean _/* $VF was: 4*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: dup
      // 02: bipush 3
      // 03: aaload
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 8
      // 0c: dup
      // 0d: bipush 1
      // 0e: aaload
      // 0f: checkcast java/lang/Long
      // 12: invokevirtual java/lang/Long.longValue ()J
      // 15: lstore 4
      // 17: pop
      // 18: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 1b: astore 10
      // 1d: aload 0
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13821 ]
      // 21: lload 4
      // 23: lcmp
      // 24: iflt 48
      // 27: aload 10
      // 29: ifnull 48
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13822 ]
      // 2f: lload 4
      // 31: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ifnull 7d
      // 39: goto 40
      // 3c: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3f: athrow
      // 40: aload 0
      // 41: goto 48
      // 44: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47: athrow
      // 48: aload 10
      // 4a: ifnull a2
      // 4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13823 ]
      // 50: lload 4
      // 52: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 1
      // 58: bipush 0
      // 59: aaload
      // 5a: checkcast java/lang/Double
      // 5d: invokevirtual java/lang/Double.doubleValue ()D
      // 60: aload 1
      // 61: bipush 2
      // 62: aaload
      // 63: checkcast java/lang/Double
      // 66: invokevirtual java/lang/Double.doubleValue ()D
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13824 ]
      // 6c: lload 4
      // 6e: invokedynamic f (Ljava/lang/Object;DDJJ)Z bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ifne 83
      // 76: goto 7d
      // 79: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c: athrow
      // 7d: bipush 0
      // 7e: ireturn
      // 7f: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 82: athrow
      // 83: aload 0
      // 84: dup
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13825 ]
      // 88: lload 4
      // 8a: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: dload 8
      // 91: dneg
      // 92: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1358 ]
      // 95: dmul
      // 96: dadd
      // 97: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13826 ]
      // 9a: lload 4
      // 9c: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: aload 0
      // a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13827 ]
      // a5: lload 4
      // a7: invokedynamic j (JJ)J bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13828 ]
      // af: lload 4
      // b1: invokedynamic å (Ljava/lang/Object;JJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: bipush 1
      // b7: ireturn
   }

   @Override
   protected void _7/* $VF was: 07*/(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: pop
      // 00c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 00f: astore 5
      // 011: aload 0
      // 012: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13829 ]
      // 015: lload 3
      // 016: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b: aload 5
      // 01d: ifnull 03a
      // 020: ifnonnull 02b
      // 023: goto 02a
      // 026: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 029: athrow
      // 02a: return
      // 02b: aload 1
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast dev/krypton/0w
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13830 ]
      // 034: lload 3
      // 035: invokedynamic f (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 6
      // 03c: aload 6
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13831 ]
      // 041: lload 3
      // 042: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: lload 3
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13832 ]
      // 04b: lcmp
      // 04c: ifgt 0c8
      // 04f: aload 5
      // 051: ifnull 0c8
      // 054: aload 0
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13833 ]
      // 058: lload 3
      // 059: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13834 ]
      // 061: lload 3
      // 062: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: dcmpg
      // 068: ifge 0b6
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: aload 0
      // 073: dup
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13835 ]
      // 077: lload 3
      // 078: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: aload 0
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13836 ]
      // 081: lload 3
      // 082: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13837 ]
      // 08a: lload 3
      // 08b: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: aload 6
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13838 ]
      // 095: lload 3
      // 096: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: dsub
      // 09c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1359 ]
      // 09f: dadd
      // 0a0: dsub
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13839 ]
      // 0a4: lload 3
      // 0a5: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: aload 5
      // 0ac: ifnonnull 11e
      // 0af: goto 0b6
      // 0b2: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b5: athrow
      // 0b6: aload 6
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13840 ]
      // 0bb: lload 3
      // 0bc: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13841 ]
      // 0cc: lload 3
      // 0cd: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13842 ]
      // 0d5: lload 3
      // 0d6: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: dcmpl
      // 0dc: ifle 11e
      // 0df: aload 0
      // 0e0: dup
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13843 ]
      // 0e4: lload 3
      // 0e5: invokedynamic ë (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 6
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13844 ]
      // 0ef: lload 3
      // 0f0: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 0
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13845 ]
      // 0f9: lload 3
      // 0fa: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13846 ]
      // 102: lload 3
      // 103: invokedynamic f (Ljava/lang/Object;JJ)D bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: dsub
      // 109: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1360 ]
      // 10c: dadd
      // 10d: dadd
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13847 ]
      // 111: lload 3
      // 112: invokedynamic å (Ljava/lang/Object;DJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: return
   }

   @Override
   protected boolean _/* $VF was: 5*/(Object[] param1) {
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
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13848 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13849 ]
      // 15: land
      // 16: lstore 4
      // 18: pop2
      // 19: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 1c: astore 6
      // 1e: aload 0
      // 1f: aload 6
      // 21: ifnull 3e
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13850 ]
      // 27: lload 2
      // 28: invokedynamic ë (Ljava/lang/Object;JJ)Ldev/krypton/7t; bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ifnonnull 3d
      // 30: goto 37
      // 33: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 36: athrow
      // 37: bipush 0
      // 38: ireturn
      // 39: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c: athrow
      // 3d: aload 0
      // 3e: lload 4
      // 40: aconst_null
      // 41: bipush 2
      // 42: anewarray 87
      // 45: dup_x1
      // 46: swap
      // 47: bipush 1
      // 48: swap
      // 49: aastore
      // 4a: dup_x2
      // 4b: dup_x2
      // 4c: pop
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: bipush 0
      // 51: swap
      // 52: aastore
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13851 ]
      // 56: lload 2
      // 57: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: bipush 1
      // 5d: ireturn
   }

   @Override
   protected boolean _/* $VF was: 0*/(Object[] param1) {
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
      // 0a: istore 5
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Boolean
      // 12: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 15: istore 4
      // 17: dup
      // 18: bipush 2
      // 19: aaload
      // 1a: checkcast java/lang/Long
      // 1d: invokevirtual java/lang/Long.longValue ()J
      // 20: lstore 2
      // 21: pop
      // 22: lload 2
      // 23: dup2
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13852 ]
      // 27: lxor
      // 28: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13853 ]
      // 2b: land
      // 2c: lstore 6
      // 2e: pop2
      // 2f: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 32: astore 8
      // 34: iload 4
      // 36: aload 8
      // 38: ifnull 7d
      // 3b: ifeq 7c
      // 3e: goto 45
      // 41: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 44: athrow
      // 45: iload 5
      // 47: aload 8
      // 49: ifnull 7d
      // 4c: goto 53
      // 4f: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 52: athrow
      // 53: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1613 ]
      // 56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13854 ]
      // 59: lload 2
      // 5a: lxor
      // 5b: invokedynamic l (IJ)I bsm=dev/krypton/3S.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: if_icmpne 7c
      // 63: goto 6a
      // 66: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: aload 0
      // 6b: lload 6
      // 6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 13855 ]
      // 70: lload 2
      // 71: invokedynamic f (Ljava/lang/Object;JJJ)V bsm=dev/krypton/3S.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: bipush 1
      // 77: ireturn
      // 78: invokestatic dev/krypton/3S.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7b: athrow
      // 7c: bipush 0
      // 7d: ireturn
   }

   private void _/* $VF was: 1*/(7t var1, String var2, long var3, int var5) {
      var3 = a ^ var3;
      long var6 = (var3 ^ (long)Constants.cl<"c",13856>()) & (long)Constants.cl<"c",13857>();
      Object[] var10006 = new Object[]{null, null, var2, var5};
      var10006[1] = var6;
      var10006[0] = var1;
      f<"f">(this, var10006, (long)Constants.cl<"c",13858>(), var3);
   }

   private void _/* $VF was: 0*/(7t var1, long var2) {
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",13859>()) & (long)Constants.cl<"c",13860>();
      f<"f">(this, new Object[]{var1, var4}, (long)Constants.cl<"c",13861>(), var2);
   }

   private void _/* $VF was: 5*/(long var1, 7t var3, byte var4) {
      long var5 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var7 = (var5 ^ (long)Constants.cl<"c",13862>()) & (long)Constants.cl<"c",13863>();
      f<"f">(this, new Object[]{var3, var7}, (long)Constants.cl<"c",13864>(), var5);
   }

   static {
      c();
      long var11 = a ^ 5520943496458L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[20];
      int var18 = 0;
      String var17 = "4ÀÏÆþ\u008d=²ì\u001c\u009f'¥:±\u0096¹\tÈùå_w-¢\u0087^¬\u0010ëÄò\u0010&\u0087 båÍ¾×UT?\u0011JPý2 ^¾\u001c;þ´¸»ÎÛ9Jß\u0087¬\u0083mª\u001f\u0097\u008b£ÙÕ¸J,\u0092Lï\u0013\u0002 ,\u001f¬\u0082p\u00030jÛn\u0014îA_Ur#æ\u001cæ\u0081¼r\u0097\u009b3Þ\bXß\bY\u0010VÁÍ#®Ô=¯H/9Ð8\u0010ã±\u0010\u0004u\u0092Ï\u0014ý´\u0093B^º²\u0094\u0098\u0086§P\u0000\u0014JÝI\u0084\u001edËZãqAÒg\u0081ÆGÙ\u0019] \u009båþkVÙ¬\u0083D§\u001fôØ¥2c£°É(æÑ\u0091ïëÐ:\u0086\u0010TJ\u008d-ÆÁ\u0011o9üö¹\u0011\u00172É¡üßN4Ê þ7$¥«Á\u0010¢\u0085ªÍ^sÙ\u0088\u0011\rðÈñYg\u0007\u0010e±fÇ8äÉ\"\u009aÖ\u0019\u009bªhL\u008b\u0010Ð\u0083Ñ¯e¿\u0085\u008c:\u00853JC¼\u008aù ýµ§wM|»Lê¡1å3\u0093´ÿ¶Á~ú;sF\u001c\u001dª\u0085\u0093Ï\u0082{Î\u0010· \u001eéKÃ^¦ÏcÏ\u00930Rß¾\u0010Î·é\u008dEî@©\"\u008cs¦ëRbð\u0010sïoFZ\u007f=ÞVzÏ\u0086-¬\u0006Ø\u0010j®\\\t\u009eØÖ;¯á #\u001d\u00adõC\u0010»¥\u00ad\u0097\u0005Ë\u0012ôXÍk6ÏYnò\u0018ú8º\u0017¬\u0006\u0000<\f\u009f\u0085ä'÷Þ{¦\u00ad\u001a6\u008aÉ\u0087\u001a\u0010ÂÎß\u0019Stw\u0004SÐ\u0013Î\u009a3¥+";
      int var19 = "4ÀÏÆþ\u008d=²ì\u001c\u009f'¥:±\u0096¹\tÈùå_w-¢\u0087^¬\u0010ëÄò\u0010&\u0087 båÍ¾×UT?\u0011JPý2 ^¾\u001c;þ´¸»ÎÛ9Jß\u0087¬\u0083mª\u001f\u0097\u008b£ÙÕ¸J,\u0092Lï\u0013\u0002 ,\u001f¬\u0082p\u00030jÛn\u0014îA_Ur#æ\u001cæ\u0081¼r\u0097\u009b3Þ\bXß\bY\u0010VÁÍ#®Ô=¯H/9Ð8\u0010ã±\u0010\u0004u\u0092Ï\u0014ý´\u0093B^º²\u0094\u0098\u0086§P\u0000\u0014JÝI\u0084\u001edËZãqAÒg\u0081ÆGÙ\u0019] \u009båþkVÙ¬\u0083D§\u001fôØ¥2c£°É(æÑ\u0091ïëÐ:\u0086\u0010TJ\u008d-ÆÁ\u0011o9üö¹\u0011\u00172É¡üßN4Ê þ7$¥«Á\u0010¢\u0085ªÍ^sÙ\u0088\u0011\rðÈñYg\u0007\u0010e±fÇ8äÉ\"\u009aÖ\u0019\u009bªhL\u008b\u0010Ð\u0083Ñ¯e¿\u0085\u008c:\u00853JC¼\u008aù ýµ§wM|»Lê¡1å3\u0093´ÿ¶Á~ú;sF\u001c\u001dª\u0085\u0093Ï\u0082{Î\u0010· \u001eéKÃ^¦ÏcÏ\u00930Rß¾\u0010Î·é\u008dEî@©\"\u008cs¦ëRbð\u0010sïoFZ\u007f=ÞVzÏ\u0086-¬\u0006Ø\u0010j®\\\t\u009eØÖ;¯á #\u001d\u00adõC\u0010»¥\u00ad\u0097\u0005Ë\u0012ôXÍk6ÏYnò\u0018ú8º\u0017¬\u0006\u0000<\f\u009f\u0085ä'÷Þ{¦\u00ad\u001a6\u008aÉ\u0087\u001a\u0010ÂÎß\u0019Stw\u0004SÐ\u0013Î\u009a3¥+"
         .length();
      char var16 = ' ';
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
                     b = var20;
                     h = new String[20];
                     o = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "\u009e¾\u0091ðÝª©óDQ\u001d6b\u0087¨ÍñA\u009fÖ®\u008dØÈk\u0010,\u0082²:£ÇÿÊÙBhE>l\u0084üëâïL*$";
                     int var5 = "\u009e¾\u0091ðÝª©óDQ\u001d6b\u0087¨ÍñA\u009fÖ®\u008dØÈk\u0010,\u0082²:£ÇÿÊÙBhE>l\u0084üëâïL*$".length();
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
                                    j = var6;
                                    n = new Integer[8];
                                    9j = d<"l">(4698, var11 ^ 4153879937852509572L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0083íîÈøVW)\u0093P\u0093¡\u0089^¿Â";
                                 var5 = "\u0083íîÈøVW)\u0093P\u0093¡\u0089^¿Â".length();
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

                  var17 = "nÿ#á\u0083~GZÒT\u008f\r½Dx}ÆºOÀ\u001asH|Â=S½\u000b:½ô\u0010Ç8{4ã4\n¬J¸,ßa\rà\f";
                  var19 = "nÿ#á\u0083~GZÒT\u008f\r½Dx}ÆºOÀ\u001asH|Â=S½\u000b:½ô\u0010Ç8{4ã4\n¬J¸,ßa\rà\f".length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",1614>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",13865>()) ^ (int)Constants.ci<"c",1615>();
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",7976>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",7977>()),
                  new IvParameterSpec(new byte[8])
               };
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",7978>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",7979>());
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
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
            (String)Constants.cs<"c",7980>() + (String)Constants.cs<"c",7981>() + var1 + (String)Constants.cs<"c",7982>() + var2.toString(), var5
         );
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",13866>()) ^ (int)Constants.ci<"c",1616>();
      if (n[var3] == null) {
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
         long var5 = j[var3];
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
         Object[] var9 = (Object[])o.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",7983>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",7984>()),
                  new IvParameterSpec(new byte[8])
               };
               o.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",7985>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",1617>()) << 24
            | (var10[5] & (int)Constants.ci<"c",1618>()) << 16
            | (var10[6] & (int)Constants.ci<"c",1619>()) << 8
            | var10[7] & (int)Constants.ci<"c",1620>();
         n[var3] = var15;
      }

      return n[var3];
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
            (String)Constants.cs<"c",7986>() + (String)Constants.cs<"c",7987>() + var1 + (String)Constants.cs<"c",7988>() + var2.toString(), var5
         );
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 36;
               case 1 -> 29;
               case 2 -> 16;
               case 3 -> 28;
               case 4 -> 26;
               case 5 -> 3;
               case 6 -> 52;
               case 7 -> 37;
               case 8 -> 38;
               case 9 -> 0;
               case 10 -> 11;
               case 11 -> 7;
               case 12 -> 42;
               case 13 -> 17;
               case 14 -> 32;
               case 15 -> 12;
               case 16 -> 53;
               case 17 -> 9;
               case 18 -> 48;
               case 19 -> 34;
               case 20 -> 60;
               case 21 -> 63;
               case 22 -> 23;
               case 23 -> 49;
               case 24 -> 30;
               case 25 -> 41;
               case 26 -> 54;
               case 27 -> 14;
               case 28 -> 59;
               case 29 -> 4;
               case 30 -> 33;
               case 31 -> 56;
               case 32 -> 22;
               case 33 -> 24;
               case 34 -> 39;
               case 35 -> 15;
               case 36 -> 45;
               case 37 -> 19;
               case 38 -> 1;
               case 39 -> 31;
               case 40 -> 5;
               case 41 -> 61;
               case 42 -> 27;
               case 43 -> 18;
               case 44 -> 25;
               case 45 -> 47;
               case 46 -> 10;
               case 47 -> 58;
               case 48 -> 44;
               case 49 -> 57;
               case 50 -> 13;
               case 51 -> 55;
               case 52 -> 21;
               case 53 -> 43;
               case 54 -> 2;
               case 55 -> 62;
               case 56 -> 6;
               case 57 -> 50;
               case 58 -> 35;
               case 59 -> 51;
               case 60 -> 40;
               case 61 -> 8;
               case 62 -> 20;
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

            t[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      Object[] var10000 = p;
      p[0] = (String)Constants.cs<"c",7989>();
      var10000[1] = (String)Constants.cs<"c",7990>();
      var10000[2] = boolean.class;
      t[2] = (String)Constants.cs<"c",7991>();
      var10000[3] = (String)Constants.cs<"c",7992>();
      var10000[4] = void.class;
      t[4] = (String)Constants.cs<"c",7993>();
      var10000[5] = (String)Constants.cs<"c",7994>();
      var10000[6] = int.class;
      t[6] = (String)Constants.cs<"c",7995>();
      var10000[7] = short.class;
      t[7] = (String)Constants.cs<"c",7996>();
      var10000[8] = long.class;
      t[8] = (String)Constants.cs<"c",7997>();
      var10000[9] = (String)Constants.cs<"c",7998>();
      var10000[10] = (String)Constants.cs<"c",7999>();
      var10000[11] = (String)Constants.cs<"c",8000>();
      var10000[12] = (String)Constants.cs<"c",8001>();
      var10000[13] = (String)Constants.cs<"c",8002>();
      var10000[14] = (String)Constants.cs<"c",8003>();
      var10000[15] = (String)Constants.cs<"c",8004>();
      var10000[16] = (String)Constants.cs<"c",8005>();
      var10000[17] = (String)Constants.cs<"c",8006>();
      var10000[18] = (String)Constants.cs<"c",8007>();
      var10000[19] = (String)Constants.cs<"c",8008>();
      var10000[20] = double.class;
      t[20] = (String)Constants.cs<"c",8009>();
      var10000[21] = (String)Constants.cs<"c",8010>();
      var10000[22] = (String)Constants.cs<"c",8011>();
      var10000[23] = (String)Constants.cs<"c",8012>();
      var10000[24] = (String)Constants.cs<"c",8013>();
      var10000[25] = (String)Constants.cs<"c",8014>();
      var10000[26] = float.class;
      t[26] = (String)Constants.cs<"c",8015>();
      var10000[27] = (String)Constants.cs<"c",8016>();
      var10000[28] = (String)Constants.cs<"c",8017>();
      var10000[29] = (String)Constants.cs<"c",8018>();
      var10000[30] = (String)Constants.cs<"c",8019>();
      var10000[31] = (String)Constants.cs<"c",8020>();
      var10000[32] = (String)Constants.cs<"c",8021>();
      var10000[33] = (String)Constants.cs<"c",8022>();
      var10000[34] = (String)Constants.cs<"c",8023>();
      var10000[35] = (String)Constants.cs<"c",8024>();
      var10000[36] = (String)Constants.cs<"c",8025>();
      var10000[37] = (String)Constants.cs<"c",8026>();
      var10000[38] = (String)Constants.cs<"c",8027>();
      var10000[39] = (String)Constants.cs<"c",8028>();
      var10000[40] = (String)Constants.cs<"c",8029>();
      var10000[41] = (String)Constants.cs<"c",8030>();
      var10000[42] = (String)Constants.cs<"c",8031>();
      var10000[43] = (String)Constants.cs<"c",8032>();
      var10000[44] = (String)Constants.cs<"c",8033>();
      var10000[45] = (String)Constants.cs<"c",8034>();
      var10000[46] = (String)Constants.cs<"c",8035>();
      var10000[47] = (String)Constants.cs<"c",8036>();
      var10000[48] = (String)Constants.cs<"c",8037>();
      var10000[49] = (String)Constants.cs<"c",8038>();
      var10000[50] = (String)Constants.cs<"c",8039>();
      var10000[51] = (String)Constants.cs<"c",8040>();
      var10000[52] = (String)Constants.cs<"c",8041>();
      var10000[53] = (String)Constants.cs<"c",8042>();
      var10000[54] = (String)Constants.cs<"c",8043>();
      var10000[55] = (String)Constants.cs<"c",8044>();
      var10000[56] = (String)Constants.cs<"c",8045>();
      var10000[57] = (String)Constants.cs<"c",8046>();
      var10000[58] = (String)Constants.cs<"c",8047>();
      var10000[59] = (String)Constants.cs<"c",8048>();
      var10000[60] = (String)Constants.cs<"c",8049>();
      var10000[61] = (String)Constants.cs<"c",8050>();
      var10000[62] = (String)Constants.cs<"c",8051>();
      var10000[63] = (String)Constants.cs<"c",8052>();
      var10000[64] = (String)Constants.cs<"c",8053>();
      var10000[65] = (String)Constants.cs<"c",8054>();
      var10000[66] = (String)Constants.cs<"c",8055>();
      var10000[67] = (String)Constants.cs<"c",8056>();
      var10000[68] = (String)Constants.cs<"c",8057>();
      var10000[69] = (String)Constants.cs<"c",8058>();
      var10000[70] = (String)Constants.cs<"c",8059>();
      var10000[71] = (String)Constants.cs<"c",8060>();
      var10000[72] = (String)Constants.cs<"c",8061>();
      var10000[73] = (String)Constants.cs<"c",8062>();
      var10000[74] = (String)Constants.cs<"c",8063>();
      var10000[75] = (String)Constants.cs<"c",8064>();
      var10000[76] = (String)Constants.cs<"c",8065>();
      var10000[77] = (String)Constants.cs<"c",8066>();
      var10000[78] = (String)Constants.cs<"c",8067>();
      var10000[79] = (String)Constants.cs<"c",8068>();
      var10000[80] = (String)Constants.cs<"c",8069>();
      var10000[81] = (String)Constants.cs<"c",8070>();
      var10000[82] = (String)Constants.cs<"c",8071>();
      var10000[83] = (String)Constants.cs<"c",8072>();
      var10000[84] = (String)Constants.cs<"c",8073>();
      var10000[85] = (String)Constants.cs<"c",8074>();
      var10000[86] = (String)Constants.cs<"c",8075>();
      var10000[87] = (String)Constants.cs<"c",8076>();
      var10000[88] = (String)Constants.cs<"c",8077>();
      var10000[89] = (String)Constants.cs<"c",8078>();
      var10000[90] = (String)Constants.cs<"c",8079>();
      var10000[91] = (String)Constants.cs<"c",8080>();
      var10000[92] = (String)Constants.cs<"c",8081>();
      var10000[93] = (String)Constants.cs<"c",8082>();
      var10000[94] = (String)Constants.cs<"c",8083>();
      var10000[95] = (String)Constants.cs<"c",8084>();
      var10000[96] = (String)Constants.cs<"c",8085>();
      var10000[97] = (String)Constants.cs<"c",8086>();
      var10000[98] = (String)Constants.cs<"c",8087>();
      var10000[99] = (String)Constants.cs<"c",8088>();
      var10000[100] = (String)Constants.cs<"c",8089>();
      var10000[101] = (String)Constants.cs<"c",8090>();
      var10000[102] = (String)Constants.cs<"c",8091>();
      var10000[103] = (String)Constants.cs<"c",8092>();
      var10000[104] = (String)Constants.cs<"c",8093>();
      var10000[105] = (String)Constants.cs<"c",8094>();
      var10000[106] = (String)Constants.cs<"c",8095>();
      var10000[107] = (String)Constants.cs<"c",8096>();
      var10000[108] = (String)Constants.cs<"c",8097>();
      var10000[109] = (String)Constants.cs<"c",8098>();
      var10000[110] = (String)Constants.cs<"c",8099>();
      var10000[111] = (String)Constants.cs<"c",8100>();
      var10000[112] = (String)Constants.cs<"c",8101>();
      var10000[113] = (String)Constants.cs<"c",8102>();
      var10000[114] = (String)Constants.cs<"c",8103>();
      var10000[115] = (String)Constants.cs<"c",8104>();
      var10000[116] = (String)Constants.cs<"c",8105>();
      var10000[117] = (String)Constants.cs<"c",8106>();
      var10000[118] = (String)Constants.cs<"c",8107>();
      var10000[119] = (String)Constants.cs<"c",8108>();
      var10000[120] = (String)Constants.cs<"c",8109>();
      var10000[121] = (String)Constants.cs<"c",8110>();
      var10000[122] = (String)Constants.cs<"c",8111>();
      var10000[123] = (String)Constants.cs<"c",8112>();
      var10000[124] = (String)Constants.cs<"c",8113>();
      var10000[125] = (String)Constants.cs<"c",8114>();
      var10000[126] = (String)Constants.cs<"c",8115>();
      var10000[127] = (String)Constants.cs<"c",8116>();
      var10000[128] = (String)Constants.cs<"c",8117>();
      var10000[129] = (String)Constants.cs<"c",8118>();
      var10000[130] = (String)Constants.cs<"c",8119>();
      var10000[131] = (String)Constants.cs<"c",8120>();
      var10000[132] = (String)Constants.cs<"c",8121>();
      var10000[133] = (String)Constants.cs<"c",8122>();
      var10000[134] = (String)Constants.cs<"c",8123>();
      var10000[135] = (String)Constants.cs<"c",8124>();
      var10000[136] = (String)Constants.cs<"c",8125>();
      var10000[137] = (String)Constants.cs<"c",8126>();
      var10000[138] = (String)Constants.cs<"c",8127>();
      var10000[139] = (String)Constants.cs<"c",8128>();
      var10000[140] = (String)Constants.cs<"c",8129>();
      var10000[141] = (String)Constants.cs<"c",8130>();
      var10000[142] = (String)Constants.cs<"c",8131>();
      var10000[143] = (String)Constants.cs<"c",8132>();
      var10000[144] = (String)Constants.cs<"c",8133>();
      var10000[145] = (String)Constants.cs<"c",8134>();
      var10000[146] = (String)Constants.cs<"c",8135>();
      var10000[147] = (String)Constants.cs<"c",8136>();
      var10000[148] = (String)Constants.cs<"c",8137>();
      var10000[149] = (String)Constants.cs<"c",8138>();
      var10000[150] = (String)Constants.cs<"c",8139>();
      var10000[151] = (String)Constants.cs<"c",8140>();
      var10000[152] = (String)Constants.cs<"c",8141>();
      var10000[153] = (String)Constants.cs<"c",8142>();
      var10000[154] = (String)Constants.cs<"c",8143>();
      var10000[155] = (String)Constants.cs<"c",8144>();
      var10000[156] = (String)Constants.cs<"c",8145>();
      var10000[157] = (String)Constants.cs<"c",8146>();
      var10000[158] = (String)Constants.cs<"c",8147>();
      var10000[159] = (String)Constants.cs<"c",8148>();
      var10000[160] = (String)Constants.cs<"c",8149>();
      var10000[161] = (String)Constants.cs<"c",8150>();
      var10000[162] = (String)Constants.cs<"c",8151>();
      var10000[163] = (String)Constants.cs<"c",8152>();
      var10000[164] = (String)Constants.cs<"c",8153>();
      var10000[165] = (String)Constants.cs<"c",8154>();
      var10000[166] = (String)Constants.cs<"c",8155>();
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4]);
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",8156>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",8157>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = j((long)Constants.cl<"c",13867>(), 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",8158>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",13868>(), 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     p[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",8159>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",8160>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",8161>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",13869>(), 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 235 && var8 != 229 && var8 != 'O' && var8 != 'N') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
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
            .append((String)Constants.cs<"c",8162>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",8163>()))
            .append((String)Constants.cs<"c",8164>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",8165>() + (String)Constants.cs<"c",8166>() + var1 + (String)Constants.cs<"c",8167>() + var2.toString(), var5
         );
      }
   }
}
