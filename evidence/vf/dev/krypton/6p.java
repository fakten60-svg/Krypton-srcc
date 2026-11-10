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
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public class 6p extends 5u {
   private static 6p 7R;
   public 4e 8;
   public 4X 7t;
   public 4e 7s;
   public 4j 7Z;
   4j 3;
   4X 7o;
   4j 7M;
   4j 7h;
   public float 6;
   public float 0;
   private float 1;
   private float 5;
   private float 9;
   private float 4;
   static final boolean 2;
   private static final long b = dev.krypton.d.a(4288651855369174392L, -6270947517786101185L, MethodHandles.lookup().lookupClass()).a(118251614815128L);
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final Map i;
   private static final Object[] j = new Object[122];
   private static final String[] k = new String[122];

   public _p/* $VF was: 6p*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",41294>()) & (long)Constants.cl<"c",41295>();
      super(var3);
   }

   public static 6p _/* $VF was: 1*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return c<"i">((long)Constants.cl<"c",41296>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public boolean _/* $VF was: 4*/(Object[] var1) {
      return false;
   }

   @Override
   public boolean _/* $VF was: 2*/(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (var2 ^ (long)Constants.cl<"c",41297>()) & (long)Constants.cl<"c",41298>();
      return c<"C">(c<"Ó">(this, (long)Constants.cl<"c",41299>(), var2), var4, (long)Constants.cl<"c",41300>(), var2);
   }

   @3T
   public void _/* $VF was: 3*/(1t var1) {
      long var2 = b ^ (long)Constants.cl<"c",41301>();
      long var4 = (var2 ^ (long)Constants.cl<"c",41302>()) & (long)Constants.cl<"c",41303>();
      Object[] var10004 = new Object[]{null, false};
      var10004[0] = var4;
      c<"C">(this, var10004, (long)Constants.cl<"c",41304>(), var2);
   }

   public static double _/* $VF was: 0*/(Object[] var0) {
      double var4 = (Double)var0[1];
      long var2 = (Long)var0[0];
      float var1 = (Float)var0[4];
      double var7 = (Double)var0[3];
      int var6 = (Integer)var0[2];
      long var9 = (var2 << 16 | (long)var6 << 48 >>> 48) ^ b;
      double var11 = (double)Constants.cd<"c",2395>();
      double var13 = (double)Constants.cd<"c",2396>();
      double var15 = (double)Constants.cd<"c",2397>()
         - c<"ð">((double)Constants.cd<"c",2398>() - var1, (double)Constants.cd<"c",2399>(), (long)Constants.cl<"c",41305>(), var9);
      return var4
         + c<"ð">(var7 - var4, (long)Constants.cl<"c",41306>(), var9)
            * (
               (double)Constants.cd<"c",2400>()
                  + var13 * c<"ð">(var15 - (double)Constants.cd<"c",2401>(), (double)Constants.cd<"c",2402>(), (long)Constants.cl<"c",41307>(), var9)
                  + var11 * c<"ð">(var15 - (double)Constants.cd<"c",2403>(), (double)Constants.cd<"c",2404>(), (long)Constants.cl<"c",41308>(), var9)
            );
   }

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 5*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6p.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41309 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41310 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41311 ]
      // 11: land
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 18: astore 6
      // 1a: aload 0
      // 1b: aload 6
      // 1d: ifnonnull 44
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41312 ]
      // 23: lload 2
      // 24: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: lload 4
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41313 ]
      // 2e: lload 2
      // 2f: invokedynamic C (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ifne 43
      // 37: goto 3e
      // 3a: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d: athrow
      // 3e: return
      // 3f: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 42: athrow
      // 43: aload 0
      // 44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41314 ]
      // 47: lload 2
      // 48: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: aload 6
      // 4f: ifnonnull 80
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41315 ]
      // 55: lload 2
      // 56: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ifnonnull 6a
      // 5e: goto 65
      // 61: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64: athrow
      // 65: return
      // 66: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 69: athrow
      // 6a: aload 0
      // 6b: aload 6
      // 6d: ifnonnull 9d
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41316 ]
      // 73: lload 2
      // 74: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: goto 80
      // 7c: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7f: athrow
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41317 ]
      // 83: lload 2
      // 84: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41318 ]
      // 8c: lload 2
      // 8d: invokedynamic C (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ifeq b9
      // 95: aload 0
      // 96: goto 9d
      // 99: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9c: athrow
      // 9d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41319 ]
      // a0: lload 2
      // a1: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41320 ]
      // a9: lload 2
      // aa: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: bipush 1
      // b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41321 ]
      // b3: lload 2
      // b4: invokedynamic À (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: return
   }

   private void _/* $VF was: 2*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6p.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: lload 1
      // 07: dup2
      // 08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41322 ]
      // 0b: lxor
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41323 ]
      // 0f: land
      // 10: lstore 3
      // 11: dup2
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41324 ]
      // 15: lxor
      // 16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41325 ]
      // 19: land
      // 1a: lstore 5
      // 1c: dup2
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41326 ]
      // 20: lxor
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41327 ]
      // 24: land
      // 25: lstore 7
      // 27: pop2
      // 28: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2b: astore 9
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41328 ]
      // 30: lload 1
      // 31: invokedynamic i (JJ)Ldev/krypton/8c; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 0
      // 37: aload 9
      // 39: ifnonnull 65
      // 3c: lload 3
      // 3d: bipush 1
      // 3e: anewarray 109
      // 41: dup_x2
      // 42: dup_x2
      // 43: pop
      // 44: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47: bipush 0
      // 48: swap
      // 49: aastore
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41329 ]
      // 4d: lload 1
      // 4e: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ifeq 8c
      // 56: goto 5d
      // 59: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5c: athrow
      // 5d: aload 0
      // 5e: goto 65
      // 61: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 64: athrow
      // 65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41330 ]
      // 68: lload 1
      // 69: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: lload 5
      // 70: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41331 ]
      // 73: lload 1
      // 74: invokedynamic C (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: aload 9
      // 7b: ifnonnull 89
      // 7e: ifeq 8c
      // 81: goto 88
      // 84: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87: athrow
      // 88: bipush 1
      // 89: goto 8d
      // 8c: bipush 0
      // 8d: lload 7
      // 8f: dup2_x2
      // 90: pop2
      // 91: bipush 3
      // 92: anewarray 109
      // 95: dup_x1
      // 96: swap
      // 97: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9a: bipush 2
      // 9b: swap
      // 9c: aastore
      // 9d: dup_x1
      // 9e: swap
      // 9f: bipush 1
      // a0: swap
      // a1: aastore
      // a2: dup_x2
      // a3: dup_x2
      // a4: pop
      // a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a8: bipush 0
      // a9: swap
      // aa: aastore
      // ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41332 ]
      // ae: lload 1
      // af: invokedynamic ð (Ljava/lang/Object;JJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: return
   }

   @3T
   public void _/* $VF was: 6*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6p.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41333 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41334 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41335 ]
      // 011: land
      // 012: dup2
      // 013: bipush 16
      // 015: lushr
      // 016: lstore 4
      // 018: dup2
      // 019: bipush 48
      // 01b: lshl
      // 01c: bipush 48
      // 01e: lushr
      // 01f: l2i
      // 020: istore 6
      // 022: pop2
      // 023: dup2
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41336 ]
      // 027: lxor
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41337 ]
      // 02b: land
      // 02c: lstore 7
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41338 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41339 ]
      // 036: land
      // 037: lstore 9
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41340 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41341 ]
      // 041: land
      // 042: lstore 11
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41342 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41343 ]
      // 04c: land
      // 04d: lstore 13
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41344 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41345 ]
      // 057: land
      // 058: lstore 15
      // 05a: dup2
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41346 ]
      // 05e: lxor
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41347 ]
      // 062: land
      // 063: lstore 17
      // 065: pop2
      // 066: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 069: astore 19
      // 06b: aload 0
      // 06c: aload 19
      // 06e: ifnonnull de6
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41348 ]
      // 074: lload 2
      // 075: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: lload 9
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41349 ]
      // 07f: lload 2
      // 080: invokedynamic C (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ifeq d7c
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08e: athrow
      // 08f: aload 0
      // 090: aload 19
      // 092: ifnonnull de6
      // 095: goto 09c
      // 098: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41350 ]
      // 09f: lload 2
      // 0a0: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: lload 13
      // 0a7: bipush 1
      // 0a8: anewarray 109
      // 0ab: dup_x2
      // 0ac: dup_x2
      // 0ad: pop
      // 0ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b1: bipush 0
      // 0b2: swap
      // 0b3: aastore
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41351 ]
      // 0b7: lload 2
      // 0b8: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 765 ]
      // 0c0: fmul
      // 0c1: fstore 20
      // 0c3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 766 ]
      // 0c6: fstore 21
      // 0c8: aload 0
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41352 ]
      // 0cc: lload 2
      // 0cd: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: lload 17
      // 0d4: bipush 1
      // 0d5: anewarray 109
      // 0d8: dup_x2
      // 0d9: dup_x2
      // 0da: pop
      // 0db: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0de: bipush 0
      // 0df: swap
      // 0e0: aastore
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41353 ]
      // 0e4: lload 2
      // 0e5: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: checkcast dev/krypton/10
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41354 ]
      // 0f0: lload 2
      // 0f1: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: lookupswitch 3206 2 0 26 1 1472
      // 110: aload 0
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41355 ]
      // 114: lload 2
      // 115: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: lload 9
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41356 ]
      // 11f: lload 2
      // 120: invokedynamic C (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 19
      // 127: ifnonnull 2ef
      // 12a: goto 131
      // 12d: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 130: athrow
      // 131: ifeq 2af
      // 134: goto 13b
      // 137: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 13a: athrow
      // 13b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4974 ]
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41357 ]
      // 141: lload 2
      // 142: lxor
      // 143: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 19
      // 14a: ifnonnull 1d5
      // 14d: goto 154
      // 150: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 153: athrow
      // 154: lload 7
      // 156: bipush 2
      // 157: anewarray 109
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 160: bipush 1
      // 161: swap
      // 162: aastore
      // 163: dup_x1
      // 164: swap
      // 165: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 168: bipush 0
      // 169: swap
      // 16a: aastore
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41358 ]
      // 16e: lload 2
      // 16f: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ifeq 19c
      // 177: goto 17e
      // 17a: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17d: athrow
      // 17e: aload 0
      // 17f: dup
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41359 ]
      // 183: lload 2
      // 184: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: fload 20
      // 18b: fsub
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41360 ]
      // 18f: lload 2
      // 190: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: goto 19c
      // 198: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 19b: athrow
      // 19c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4975 ]
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41361 ]
      // 1a2: lload 2
      // 1a3: lxor
      // 1a4: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: aload 19
      // 1ab: ifnonnull 22f
      // 1ae: lload 7
      // 1b0: bipush 2
      // 1b1: anewarray 109
      // 1b4: dup_x2
      // 1b5: dup_x2
      // 1b6: pop
      // 1b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ba: bipush 1
      // 1bb: swap
      // 1bc: aastore
      // 1bd: dup_x1
      // 1be: swap
      // 1bf: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1c2: bipush 0
      // 1c3: swap
      // 1c4: aastore
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41362 ]
      // 1c8: lload 2
      // 1c9: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: goto 1d5
      // 1d1: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d4: athrow
      // 1d5: ifeq 1f6
      // 1d8: aload 0
      // 1d9: dup
      // 1da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41363 ]
      // 1dd: lload 2
      // 1de: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: fload 20
      // 1e5: fadd
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41364 ]
      // 1e9: lload 2
      // 1ea: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: goto 1f6
      // 1f2: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f5: athrow
      // 1f6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4976 ]
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41365 ]
      // 1fc: lload 2
      // 1fd: lxor
      // 1fe: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: aload 19
      // 205: ifnonnull 289
      // 208: lload 7
      // 20a: bipush 2
      // 20b: anewarray 109
      // 20e: dup_x2
      // 20f: dup_x2
      // 210: pop
      // 211: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 214: bipush 1
      // 215: swap
      // 216: aastore
      // 217: dup_x1
      // 218: swap
      // 219: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21c: bipush 0
      // 21d: swap
      // 21e: aastore
      // 21f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41366 ]
      // 222: lload 2
      // 223: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: goto 22f
      // 22b: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22e: athrow
      // 22f: ifeq 250
      // 232: aload 0
      // 233: dup
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41367 ]
      // 237: lload 2
      // 238: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: fload 20
      // 23f: fsub
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41368 ]
      // 243: lload 2
      // 244: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: goto 250
      // 24c: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24f: athrow
      // 250: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4977 ]
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41369 ]
      // 256: lload 2
      // 257: lxor
      // 258: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 19
      // 25f: ifnonnull 458
      // 262: lload 7
      // 264: bipush 2
      // 265: anewarray 109
      // 268: dup_x2
      // 269: dup_x2
      // 26a: pop
      // 26b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 26e: bipush 1
      // 26f: swap
      // 270: aastore
      // 271: dup_x1
      // 272: swap
      // 273: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 276: bipush 0
      // 277: swap
      // 278: aastore
      // 279: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41370 ]
      // 27c: lload 2
      // 27d: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: goto 289
      // 285: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 288: athrow
      // 289: ifeq 41e
      // 28c: aload 0
      // 28d: dup
      // 28e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41371 ]
      // 291: lload 2
      // 292: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: fload 20
      // 299: fadd
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41372 ]
      // 29d: lload 2
      // 29e: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: aload 19
      // 2a5: ifnull 41e
      // 2a8: goto 2af
      // 2ab: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ae: athrow
      // 2af: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4978 ]
      // 2b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41373 ]
      // 2b5: lload 2
      // 2b6: lxor
      // 2b7: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: aload 19
      // 2be: ifnonnull 349
      // 2c1: goto 2c8
      // 2c4: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c7: athrow
      // 2c8: lload 7
      // 2ca: bipush 2
      // 2cb: anewarray 109
      // 2ce: dup_x2
      // 2cf: dup_x2
      // 2d0: pop
      // 2d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d4: bipush 1
      // 2d5: swap
      // 2d6: aastore
      // 2d7: dup_x1
      // 2d8: swap
      // 2d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2dc: bipush 0
      // 2dd: swap
      // 2de: aastore
      // 2df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41374 ]
      // 2e2: lload 2
      // 2e3: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: goto 2ef
      // 2eb: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ee: athrow
      // 2ef: ifeq 310
      // 2f2: aload 0
      // 2f3: dup
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41375 ]
      // 2f7: lload 2
      // 2f8: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: fload 20
      // 2ff: fadd
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41376 ]
      // 303: lload 2
      // 304: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: goto 310
      // 30c: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 30f: athrow
      // 310: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4979 ]
      // 313: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41377 ]
      // 316: lload 2
      // 317: lxor
      // 318: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: aload 19
      // 31f: ifnonnull 3a3
      // 322: lload 7
      // 324: bipush 2
      // 325: anewarray 109
      // 328: dup_x2
      // 329: dup_x2
      // 32a: pop
      // 32b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32e: bipush 1
      // 32f: swap
      // 330: aastore
      // 331: dup_x1
      // 332: swap
      // 333: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 336: bipush 0
      // 337: swap
      // 338: aastore
      // 339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41378 ]
      // 33c: lload 2
      // 33d: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: goto 349
      // 345: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 348: athrow
      // 349: ifeq 36a
      // 34c: aload 0
      // 34d: dup
      // 34e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41379 ]
      // 351: lload 2
      // 352: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: fload 20
      // 359: fsub
      // 35a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41380 ]
      // 35d: lload 2
      // 35e: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: goto 36a
      // 366: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 369: athrow
      // 36a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4980 ]
      // 36d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41381 ]
      // 370: lload 2
      // 371: lxor
      // 372: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: aload 19
      // 379: ifnonnull 3fd
      // 37c: lload 7
      // 37e: bipush 2
      // 37f: anewarray 109
      // 382: dup_x2
      // 383: dup_x2
      // 384: pop
      // 385: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 388: bipush 1
      // 389: swap
      // 38a: aastore
      // 38b: dup_x1
      // 38c: swap
      // 38d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 390: bipush 0
      // 391: swap
      // 392: aastore
      // 393: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41382 ]
      // 396: lload 2
      // 397: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: goto 3a3
      // 39f: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3a2: athrow
      // 3a3: ifeq 3c4
      // 3a6: aload 0
      // 3a7: dup
      // 3a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41383 ]
      // 3ab: lload 2
      // 3ac: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: fload 20
      // 3b3: fadd
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41384 ]
      // 3b7: lload 2
      // 3b8: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: goto 3c4
      // 3c0: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c3: athrow
      // 3c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4981 ]
      // 3c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41385 ]
      // 3ca: lload 2
      // 3cb: lxor
      // 3cc: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: aload 19
      // 3d3: ifnonnull 458
      // 3d6: lload 7
      // 3d8: bipush 2
      // 3d9: anewarray 109
      // 3dc: dup_x2
      // 3dd: dup_x2
      // 3de: pop
      // 3df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3e2: bipush 1
      // 3e3: swap
      // 3e4: aastore
      // 3e5: dup_x1
      // 3e6: swap
      // 3e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3ea: bipush 0
      // 3eb: swap
      // 3ec: aastore
      // 3ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41386 ]
      // 3f0: lload 2
      // 3f1: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f6: goto 3fd
      // 3f9: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3fc: athrow
      // 3fd: ifeq 41e
      // 400: aload 0
      // 401: dup
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41387 ]
      // 405: lload 2
      // 406: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: fload 20
      // 40d: fsub
      // 40e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41388 ]
      // 411: lload 2
      // 412: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: goto 41e
      // 41a: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41d: athrow
      // 41e: aload 0
      // 41f: aload 19
      // 421: ifnonnull 4cd
      // 424: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41389 ]
      // 427: lload 2
      // 428: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: lload 17
      // 42f: bipush 1
      // 430: anewarray 109
      // 433: dup_x2
      // 434: dup_x2
      // 435: pop
      // 436: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 439: bipush 0
      // 43a: swap
      // 43b: aastore
      // 43c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41390 ]
      // 43f: lload 2
      // 440: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: checkcast dev/krypton/1V
      // 448: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41391 ]
      // 44b: lload 2
      // 44c: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: goto 458
      // 454: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 457: athrow
      // 458: tableswitch 601 0 2 28 202 394
      // 474: aload 0
      // 475: aload 0
      // 476: fload 21
      // 478: aload 0
      // 479: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41392 ]
      // 47c: lload 2
      // 47d: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: aload 0
      // 483: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41393 ]
      // 486: lload 2
      // 487: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48c: lload 11
      // 48e: bipush 4
      // 48f: anewarray 109
      // 492: dup_x2
      // 493: dup_x2
      // 494: pop
      // 495: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 498: bipush 3
      // 499: swap
      // 49a: aastore
      // 49b: dup_x1
      // 49c: swap
      // 49d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4a0: bipush 2
      // 4a1: swap
      // 4a2: aastore
      // 4a3: dup_x1
      // 4a4: swap
      // 4a5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4a8: bipush 1
      // 4a9: swap
      // 4aa: aastore
      // 4ab: dup_x1
      // 4ac: swap
      // 4ad: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b0: bipush 0
      // 4b1: swap
      // 4b2: aastore
      // 4b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41394 ]
      // 4b6: lload 2
      // 4b7: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41395 ]
      // 4bf: lload 2
      // 4c0: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c5: aload 0
      // 4c6: goto 4cd
      // 4c9: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4cc: athrow
      // 4cd: aload 0
      // 4ce: fload 21
      // 4d0: aload 0
      // 4d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41396 ]
      // 4d4: lload 2
      // 4d5: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4da: aload 0
      // 4db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41397 ]
      // 4de: lload 2
      // 4df: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e4: lload 11
      // 4e6: bipush 4
      // 4e7: anewarray 109
      // 4ea: dup_x2
      // 4eb: dup_x2
      // 4ec: pop
      // 4ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f0: bipush 3
      // 4f1: swap
      // 4f2: aastore
      // 4f3: dup_x1
      // 4f4: swap
      // 4f5: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4f8: bipush 2
      // 4f9: swap
      // 4fa: aastore
      // 4fb: dup_x1
      // 4fc: swap
      // 4fd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 500: bipush 1
      // 501: swap
      // 502: aastore
      // 503: dup_x1
      // 504: swap
      // 505: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 508: bipush 0
      // 509: swap
      // 50a: aastore
      // 50b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41398 ]
      // 50e: lload 2
      // 50f: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 514: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41399 ]
      // 517: lload 2
      // 518: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51d: aload 19
      // 51f: ifnull 6b1
      // 522: aload 0
      // 523: aload 0
      // 524: fload 21
      // 526: f2d
      // 527: lload 15
      // 529: dup2_x2
      // 52a: pop2
      // 52b: aload 0
      // 52c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41400 ]
      // 52f: lload 2
      // 530: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 535: f2d
      // 536: aload 0
      // 537: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41401 ]
      // 53a: lload 2
      // 53b: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: f2d
      // 541: bipush 4
      // 542: anewarray 109
      // 545: dup_x2
      // 546: dup_x2
      // 547: pop
      // 548: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 54b: bipush 3
      // 54c: swap
      // 54d: aastore
      // 54e: dup_x2
      // 54f: dup_x2
      // 550: pop
      // 551: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 554: bipush 2
      // 555: swap
      // 556: aastore
      // 557: dup_x2
      // 558: dup_x2
      // 559: pop
      // 55a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 55d: bipush 1
      // 55e: swap
      // 55f: aastore
      // 560: dup_x2
      // 561: dup_x2
      // 562: pop
      // 563: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 566: bipush 0
      // 567: swap
      // 568: aastore
      // 569: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41402 ]
      // 56c: lload 2
      // 56d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 572: d2f
      // 573: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41403 ]
      // 576: lload 2
      // 577: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57c: aload 19
      // 57e: aload 0
      // 57f: aload 0
      // 580: fload 21
      // 582: f2d
      // 583: lload 15
      // 585: dup2_x2
      // 586: pop2
      // 587: aload 0
      // 588: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41404 ]
      // 58b: lload 2
      // 58c: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 591: f2d
      // 592: aload 0
      // 593: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41405 ]
      // 596: lload 2
      // 597: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59c: f2d
      // 59d: bipush 4
      // 59e: anewarray 109
      // 5a1: dup_x2
      // 5a2: dup_x2
      // 5a3: pop
      // 5a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5a7: bipush 3
      // 5a8: swap
      // 5a9: aastore
      // 5aa: dup_x2
      // 5ab: dup_x2
      // 5ac: pop
      // 5ad: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b0: bipush 2
      // 5b1: swap
      // 5b2: aastore
      // 5b3: dup_x2
      // 5b4: dup_x2
      // 5b5: pop
      // 5b6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5b9: bipush 1
      // 5ba: swap
      // 5bb: aastore
      // 5bc: dup_x2
      // 5bd: dup_x2
      // 5be: pop
      // 5bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5c2: bipush 0
      // 5c3: swap
      // 5c4: aastore
      // 5c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41406 ]
      // 5c8: lload 2
      // 5c9: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ce: d2f
      // 5cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41407 ]
      // 5d2: lload 2
      // 5d3: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d8: ifnull 6b1
      // 5db: goto 5e2
      // 5de: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e1: athrow
      // 5e2: aload 0
      // 5e3: aload 0
      // 5e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41408 ]
      // 5e7: lload 2
      // 5e8: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: f2d
      // 5ee: lload 4
      // 5f0: dup2_x2
      // 5f1: pop2
      // 5f2: aload 0
      // 5f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41409 ]
      // 5f6: lload 2
      // 5f7: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fc: f2d
      // 5fd: iload 6
      // 5ff: i2s
      // 600: dup_x2
      // 601: pop
      // 602: fload 21
      // 604: bipush 5
      // 605: anewarray 109
      // 608: dup_x1
      // 609: swap
      // 60a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 60d: bipush 4
      // 60e: swap
      // 60f: aastore
      // 610: dup_x2
      // 611: dup_x2
      // 612: pop
      // 613: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 616: bipush 3
      // 617: swap
      // 618: aastore
      // 619: dup_x1
      // 61a: swap
      // 61b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 61e: bipush 2
      // 61f: swap
      // 620: aastore
      // 621: dup_x2
      // 622: dup_x2
      // 623: pop
      // 624: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 627: bipush 1
      // 628: swap
      // 629: aastore
      // 62a: dup_x2
      // 62b: dup_x2
      // 62c: pop
      // 62d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 630: bipush 0
      // 631: swap
      // 632: aastore
      // 633: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41410 ]
      // 636: lload 2
      // 637: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63c: d2f
      // 63d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41411 ]
      // 640: lload 2
      // 641: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 646: aload 0
      // 647: aload 0
      // 648: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41412 ]
      // 64b: lload 2
      // 64c: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 651: f2d
      // 652: lload 4
      // 654: dup2_x2
      // 655: pop2
      // 656: aload 0
      // 657: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41413 ]
      // 65a: lload 2
      // 65b: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 660: f2d
      // 661: iload 6
      // 663: i2s
      // 664: dup_x2
      // 665: pop
      // 666: fload 21
      // 668: bipush 5
      // 669: anewarray 109
      // 66c: dup_x1
      // 66d: swap
      // 66e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 671: bipush 4
      // 672: swap
      // 673: aastore
      // 674: dup_x2
      // 675: dup_x2
      // 676: pop
      // 677: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 67a: bipush 3
      // 67b: swap
      // 67c: aastore
      // 67d: dup_x1
      // 67e: swap
      // 67f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 682: bipush 2
      // 683: swap
      // 684: aastore
      // 685: dup_x2
      // 686: dup_x2
      // 687: pop
      // 688: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 68b: bipush 1
      // 68c: swap
      // 68d: aastore
      // 68e: dup_x2
      // 68f: dup_x2
      // 690: pop
      // 691: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 694: bipush 0
      // 695: swap
      // 696: aastore
      // 697: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41414 ]
      // 69a: lload 2
      // 69b: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a0: d2f
      // 6a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41415 ]
      // 6a4: lload 2
      // 6a5: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6aa: goto 6b1
      // 6ad: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6b0: athrow
      // 6b1: aload 19
      // 6b3: ifnull d7c
      // 6b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41416 ]
      // 6b9: lload 2
      // 6ba: invokedynamic i (JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bf: aload 19
      // 6c1: ifnonnull 71f
      // 6c4: goto 6cb
      // 6c7: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6ca: athrow
      // 6cb: ifne 70a
      // 6ce: goto 6d5
      // 6d1: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d4: athrow
      // 6d5: aload 0
      // 6d6: aload 19
      // 6d8: ifnonnull 70b
      // 6db: goto 6e2
      // 6de: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e1: athrow
      // 6e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41417 ]
      // 6e5: lload 2
      // 6e6: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41418 ]
      // 6ee: lload 2
      // 6ef: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f4: ifnonnull 70a
      // 6f7: goto 6fe
      // 6fa: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6fd: athrow
      // 6fe: new java/lang/AssertionError
      // 701: dup
      // 702: invokespecial java/lang/AssertionError.<init> ()V
      // 705: athrow
      // 706: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 709: athrow
      // 70a: aload 0
      // 70b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41419 ]
      // 70e: lload 2
      // 70f: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 714: lload 9
      // 716: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41420 ]
      // 719: lload 2
      // 71a: invokedynamic C (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71f: aload 19
      // 721: ifnonnull 8e2
      // 724: ifeq 8a2
      // 727: goto 72e
      // 72a: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72d: athrow
      // 72e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4982 ]
      // 731: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41421 ]
      // 734: lload 2
      // 735: lxor
      // 736: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73b: aload 19
      // 73d: ifnonnull 7c8
      // 740: goto 747
      // 743: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 746: athrow
      // 747: lload 7
      // 749: bipush 2
      // 74a: anewarray 109
      // 74d: dup_x2
      // 74e: dup_x2
      // 74f: pop
      // 750: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 753: bipush 1
      // 754: swap
      // 755: aastore
      // 756: dup_x1
      // 757: swap
      // 758: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 75b: bipush 0
      // 75c: swap
      // 75d: aastore
      // 75e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41422 ]
      // 761: lload 2
      // 762: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 767: ifeq 78f
      // 76a: goto 771
      // 76d: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 770: athrow
      // 771: aload 0
      // 772: dup
      // 773: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41423 ]
      // 776: lload 2
      // 777: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77c: fload 20
      // 77e: fsub
      // 77f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41424 ]
      // 782: lload 2
      // 783: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 788: goto 78f
      // 78b: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78e: athrow
      // 78f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4983 ]
      // 792: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41425 ]
      // 795: lload 2
      // 796: lxor
      // 797: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79c: aload 19
      // 79e: ifnonnull 822
      // 7a1: lload 7
      // 7a3: bipush 2
      // 7a4: anewarray 109
      // 7a7: dup_x2
      // 7a8: dup_x2
      // 7a9: pop
      // 7aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7ad: bipush 1
      // 7ae: swap
      // 7af: aastore
      // 7b0: dup_x1
      // 7b1: swap
      // 7b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b5: bipush 0
      // 7b6: swap
      // 7b7: aastore
      // 7b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41426 ]
      // 7bb: lload 2
      // 7bc: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c1: goto 7c8
      // 7c4: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7c7: athrow
      // 7c8: ifeq 7e9
      // 7cb: aload 0
      // 7cc: dup
      // 7cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41427 ]
      // 7d0: lload 2
      // 7d1: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d6: fload 20
      // 7d8: fadd
      // 7d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41428 ]
      // 7dc: lload 2
      // 7dd: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e2: goto 7e9
      // 7e5: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7e8: athrow
      // 7e9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4984 ]
      // 7ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41429 ]
      // 7ef: lload 2
      // 7f0: lxor
      // 7f1: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f6: aload 19
      // 7f8: ifnonnull 87c
      // 7fb: lload 7
      // 7fd: bipush 2
      // 7fe: anewarray 109
      // 801: dup_x2
      // 802: dup_x2
      // 803: pop
      // 804: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 807: bipush 1
      // 808: swap
      // 809: aastore
      // 80a: dup_x1
      // 80b: swap
      // 80c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 80f: bipush 0
      // 810: swap
      // 811: aastore
      // 812: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41430 ]
      // 815: lload 2
      // 816: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81b: goto 822
      // 81e: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 821: athrow
      // 822: ifeq 843
      // 825: aload 0
      // 826: dup
      // 827: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41431 ]
      // 82a: lload 2
      // 82b: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 830: fload 20
      // 832: fsub
      // 833: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41432 ]
      // 836: lload 2
      // 837: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83c: goto 843
      // 83f: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 842: athrow
      // 843: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4985 ]
      // 846: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41433 ]
      // 849: lload 2
      // 84a: lxor
      // 84b: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 850: aload 19
      // 852: ifnonnull a4b
      // 855: lload 7
      // 857: bipush 2
      // 858: anewarray 109
      // 85b: dup_x2
      // 85c: dup_x2
      // 85d: pop
      // 85e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 861: bipush 1
      // 862: swap
      // 863: aastore
      // 864: dup_x1
      // 865: swap
      // 866: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 869: bipush 0
      // 86a: swap
      // 86b: aastore
      // 86c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41434 ]
      // 86f: lload 2
      // 870: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 875: goto 87c
      // 878: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 87b: athrow
      // 87c: ifeq a11
      // 87f: aload 0
      // 880: dup
      // 881: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41435 ]
      // 884: lload 2
      // 885: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88a: fload 20
      // 88c: fadd
      // 88d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41436 ]
      // 890: lload 2
      // 891: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 896: aload 19
      // 898: ifnull a11
      // 89b: goto 8a2
      // 89e: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8a1: athrow
      // 8a2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4986 ]
      // 8a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41437 ]
      // 8a8: lload 2
      // 8a9: lxor
      // 8aa: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8af: aload 19
      // 8b1: ifnonnull 93c
      // 8b4: goto 8bb
      // 8b7: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8ba: athrow
      // 8bb: lload 7
      // 8bd: bipush 2
      // 8be: anewarray 109
      // 8c1: dup_x2
      // 8c2: dup_x2
      // 8c3: pop
      // 8c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8c7: bipush 1
      // 8c8: swap
      // 8c9: aastore
      // 8ca: dup_x1
      // 8cb: swap
      // 8cc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 8cf: bipush 0
      // 8d0: swap
      // 8d1: aastore
      // 8d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41438 ]
      // 8d5: lload 2
      // 8d6: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8db: goto 8e2
      // 8de: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8e1: athrow
      // 8e2: ifeq 903
      // 8e5: aload 0
      // 8e6: dup
      // 8e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41439 ]
      // 8ea: lload 2
      // 8eb: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f0: fload 20
      // 8f2: fadd
      // 8f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41440 ]
      // 8f6: lload 2
      // 8f7: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fc: goto 903
      // 8ff: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 902: athrow
      // 903: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4987 ]
      // 906: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41441 ]
      // 909: lload 2
      // 90a: lxor
      // 90b: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 910: aload 19
      // 912: ifnonnull 996
      // 915: lload 7
      // 917: bipush 2
      // 918: anewarray 109
      // 91b: dup_x2
      // 91c: dup_x2
      // 91d: pop
      // 91e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 921: bipush 1
      // 922: swap
      // 923: aastore
      // 924: dup_x1
      // 925: swap
      // 926: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 929: bipush 0
      // 92a: swap
      // 92b: aastore
      // 92c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41442 ]
      // 92f: lload 2
      // 930: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 935: goto 93c
      // 938: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 93b: athrow
      // 93c: ifeq 95d
      // 93f: aload 0
      // 940: dup
      // 941: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41443 ]
      // 944: lload 2
      // 945: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94a: fload 20
      // 94c: fsub
      // 94d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41444 ]
      // 950: lload 2
      // 951: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 956: goto 95d
      // 959: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 95c: athrow
      // 95d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4988 ]
      // 960: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41445 ]
      // 963: lload 2
      // 964: lxor
      // 965: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96a: aload 19
      // 96c: ifnonnull 9f0
      // 96f: lload 7
      // 971: bipush 2
      // 972: anewarray 109
      // 975: dup_x2
      // 976: dup_x2
      // 977: pop
      // 978: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 97b: bipush 1
      // 97c: swap
      // 97d: aastore
      // 97e: dup_x1
      // 97f: swap
      // 980: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 983: bipush 0
      // 984: swap
      // 985: aastore
      // 986: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41446 ]
      // 989: lload 2
      // 98a: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98f: goto 996
      // 992: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 995: athrow
      // 996: ifeq 9b7
      // 999: aload 0
      // 99a: dup
      // 99b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41447 ]
      // 99e: lload 2
      // 99f: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a4: fload 20
      // 9a6: fadd
      // 9a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41448 ]
      // 9aa: lload 2
      // 9ab: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b0: goto 9b7
      // 9b3: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9b6: athrow
      // 9b7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4989 ]
      // 9ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41449 ]
      // 9bd: lload 2
      // 9be: lxor
      // 9bf: invokedynamic h (IJ)I bsm=dev/krypton/6p.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c4: aload 19
      // 9c6: ifnonnull a4b
      // 9c9: lload 7
      // 9cb: bipush 2
      // 9cc: anewarray 109
      // 9cf: dup_x2
      // 9d0: dup_x2
      // 9d1: pop
      // 9d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9d5: bipush 1
      // 9d6: swap
      // 9d7: aastore
      // 9d8: dup_x1
      // 9d9: swap
      // 9da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 9dd: bipush 0
      // 9de: swap
      // 9df: aastore
      // 9e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41450 ]
      // 9e3: lload 2
      // 9e4: invokedynamic ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e9: goto 9f0
      // 9ec: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 9ef: athrow
      // 9f0: ifeq a11
      // 9f3: aload 0
      // 9f4: dup
      // 9f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41451 ]
      // 9f8: lload 2
      // 9f9: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fe: fload 20
      // a00: fsub
      // a01: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41452 ]
      // a04: lload 2
      // a05: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0a: goto a11
      // a0d: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a10: athrow
      // a11: aload 0
      // a12: aload 19
      // a14: ifnonnull de6
      // a17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41453 ]
      // a1a: lload 2
      // a1b: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a20: lload 17
      // a22: bipush 1
      // a23: anewarray 109
      // a26: dup_x2
      // a27: dup_x2
      // a28: pop
      // a29: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a2c: bipush 0
      // a2d: swap
      // a2e: aastore
      // a2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41454 ]
      // a32: lload 2
      // a33: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a38: checkcast dev/krypton/1V
      // a3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41455 ]
      // a3e: lload 2
      // a3f: invokedynamic C (Ljava/lang/Object;JJ)I bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a44: goto a4b
      // a47: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // a4a: athrow
      // a4b: tableswitch 817 0 2 25 272 537
      // a64: aload 0
      // a65: fload 21
      // a67: aload 0
      // a68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41456 ]
      // a6b: lload 2
      // a6c: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41457 ]
      // a74: lload 2
      // a75: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41458 ]
      // a7d: lload 2
      // a7e: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a83: aload 0
      // a84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41459 ]
      // a87: lload 2
      // a88: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8d: lload 11
      // a8f: bipush 4
      // a90: anewarray 109
      // a93: dup_x2
      // a94: dup_x2
      // a95: pop
      // a96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // a99: bipush 3
      // a9a: swap
      // a9b: aastore
      // a9c: dup_x1
      // a9d: swap
      // a9e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // aa1: bipush 2
      // aa2: swap
      // aa3: aastore
      // aa4: dup_x1
      // aa5: swap
      // aa6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // aa9: bipush 1
      // aaa: swap
      // aab: aastore
      // aac: dup_x1
      // aad: swap
      // aae: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ab1: bipush 0
      // ab2: swap
      // ab3: aastore
      // ab4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41460 ]
      // ab7: lload 2
      // ab8: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // abd: fstore 22
      // abf: aload 19
      // ac1: aload 0
      // ac2: fload 21
      // ac4: aload 0
      // ac5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41461 ]
      // ac8: lload 2
      // ac9: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ace: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41462 ]
      // ad1: lload 2
      // ad2: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41463 ]
      // ada: lload 2
      // adb: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae0: aload 0
      // ae1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41464 ]
      // ae4: lload 2
      // ae5: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aea: lload 11
      // aec: bipush 4
      // aed: anewarray 109
      // af0: dup_x2
      // af1: dup_x2
      // af2: pop
      // af3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // af6: bipush 3
      // af7: swap
      // af8: aastore
      // af9: dup_x1
      // afa: swap
      // afb: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // afe: bipush 2
      // aff: swap
      // b00: aastore
      // b01: dup_x1
      // b02: swap
      // b03: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b06: bipush 1
      // b07: swap
      // b08: aastore
      // b09: dup_x1
      // b0a: swap
      // b0b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // b0e: bipush 0
      // b0f: swap
      // b10: aastore
      // b11: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41465 ]
      // b14: lload 2
      // b15: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1a: fstore 23
      // b1c: aload 0
      // b1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41466 ]
      // b20: lload 2
      // b21: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41467 ]
      // b29: lload 2
      // b2a: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2f: fload 22
      // b31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41468 ]
      // b34: lload 2
      // b35: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3a: aload 0
      // b3b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41469 ]
      // b3e: lload 2
      // b3f: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41470 ]
      // b47: lload 2
      // b48: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4d: fload 23
      // b4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41471 ]
      // b52: lload 2
      // b53: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b58: ifnull d7c
      // b5b: aload 0
      // b5c: fload 21
      // b5e: f2d
      // b5f: lload 15
      // b61: dup2_x2
      // b62: pop2
      // b63: aload 0
      // b64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41472 ]
      // b67: lload 2
      // b68: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41473 ]
      // b70: lload 2
      // b71: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41474 ]
      // b79: lload 2
      // b7a: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7f: f2d
      // b80: aload 0
      // b81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41475 ]
      // b84: lload 2
      // b85: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8a: f2d
      // b8b: bipush 4
      // b8c: anewarray 109
      // b8f: dup_x2
      // b90: dup_x2
      // b91: pop
      // b92: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b95: bipush 3
      // b96: swap
      // b97: aastore
      // b98: dup_x2
      // b99: dup_x2
      // b9a: pop
      // b9b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // b9e: bipush 2
      // b9f: swap
      // ba0: aastore
      // ba1: dup_x2
      // ba2: dup_x2
      // ba3: pop
      // ba4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ba7: bipush 1
      // ba8: swap
      // ba9: aastore
      // baa: dup_x2
      // bab: dup_x2
      // bac: pop
      // bad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // bb0: bipush 0
      // bb1: swap
      // bb2: aastore
      // bb3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41476 ]
      // bb6: lload 2
      // bb7: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bbc: d2f
      // bbd: fstore 22
      // bbf: aload 19
      // bc1: aload 0
      // bc2: fload 21
      // bc4: f2d
      // bc5: lload 15
      // bc7: dup2_x2
      // bc8: pop2
      // bc9: aload 0
      // bca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41477 ]
      // bcd: lload 2
      // bce: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41478 ]
      // bd6: lload 2
      // bd7: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41479 ]
      // bdf: lload 2
      // be0: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be5: f2d
      // be6: aload 0
      // be7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41480 ]
      // bea: lload 2
      // beb: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf0: f2d
      // bf1: bipush 4
      // bf2: anewarray 109
      // bf5: dup_x2
      // bf6: dup_x2
      // bf7: pop
      // bf8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // bfb: bipush 3
      // bfc: swap
      // bfd: aastore
      // bfe: dup_x2
      // bff: dup_x2
      // c00: pop
      // c01: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c04: bipush 2
      // c05: swap
      // c06: aastore
      // c07: dup_x2
      // c08: dup_x2
      // c09: pop
      // c0a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c0d: bipush 1
      // c0e: swap
      // c0f: aastore
      // c10: dup_x2
      // c11: dup_x2
      // c12: pop
      // c13: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c16: bipush 0
      // c17: swap
      // c18: aastore
      // c19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41481 ]
      // c1c: lload 2
      // c1d: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c22: d2f
      // c23: fstore 23
      // c25: aload 0
      // c26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41482 ]
      // c29: lload 2
      // c2a: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41483 ]
      // c32: lload 2
      // c33: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c38: fload 22
      // c3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41484 ]
      // c3d: lload 2
      // c3e: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c43: aload 0
      // c44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41485 ]
      // c47: lload 2
      // c48: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41486 ]
      // c50: lload 2
      // c51: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c56: fload 23
      // c58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41487 ]
      // c5b: lload 2
      // c5c: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c61: ifnull d7c
      // c64: aload 0
      // c65: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41488 ]
      // c68: lload 2
      // c69: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41489 ]
      // c71: lload 2
      // c72: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41490 ]
      // c7a: lload 2
      // c7b: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c80: f2d
      // c81: lload 4
      // c83: dup2_x2
      // c84: pop2
      // c85: aload 0
      // c86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41491 ]
      // c89: lload 2
      // c8a: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8f: f2d
      // c90: iload 6
      // c92: i2s
      // c93: dup_x2
      // c94: pop
      // c95: fload 21
      // c97: bipush 5
      // c98: anewarray 109
      // c9b: dup_x1
      // c9c: swap
      // c9d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // ca0: bipush 4
      // ca1: swap
      // ca2: aastore
      // ca3: dup_x2
      // ca4: dup_x2
      // ca5: pop
      // ca6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ca9: bipush 3
      // caa: swap
      // cab: aastore
      // cac: dup_x1
      // cad: swap
      // cae: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // cb1: bipush 2
      // cb2: swap
      // cb3: aastore
      // cb4: dup_x2
      // cb5: dup_x2
      // cb6: pop
      // cb7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // cba: bipush 1
      // cbb: swap
      // cbc: aastore
      // cbd: dup_x2
      // cbe: dup_x2
      // cbf: pop
      // cc0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cc3: bipush 0
      // cc4: swap
      // cc5: aastore
      // cc6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41492 ]
      // cc9: lload 2
      // cca: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ccf: d2f
      // cd0: fstore 22
      // cd2: aload 0
      // cd3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41493 ]
      // cd6: lload 2
      // cd7: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cdc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41494 ]
      // cdf: lload 2
      // ce0: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41495 ]
      // ce8: lload 2
      // ce9: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cee: f2d
      // cef: lload 4
      // cf1: dup2_x2
      // cf2: pop2
      // cf3: aload 0
      // cf4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41496 ]
      // cf7: lload 2
      // cf8: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfd: f2d
      // cfe: iload 6
      // d00: i2s
      // d01: dup_x2
      // d02: pop
      // d03: fload 21
      // d05: bipush 5
      // d06: anewarray 109
      // d09: dup_x1
      // d0a: swap
      // d0b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d0e: bipush 4
      // d0f: swap
      // d10: aastore
      // d11: dup_x2
      // d12: dup_x2
      // d13: pop
      // d14: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // d17: bipush 3
      // d18: swap
      // d19: aastore
      // d1a: dup_x1
      // d1b: swap
      // d1c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // d1f: bipush 2
      // d20: swap
      // d21: aastore
      // d22: dup_x2
      // d23: dup_x2
      // d24: pop
      // d25: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // d28: bipush 1
      // d29: swap
      // d2a: aastore
      // d2b: dup_x2
      // d2c: dup_x2
      // d2d: pop
      // d2e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // d31: bipush 0
      // d32: swap
      // d33: aastore
      // d34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41497 ]
      // d37: lload 2
      // d38: invokedynamic ð (Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3d: d2f
      // d3e: fstore 23
      // d40: aload 0
      // d41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41498 ]
      // d44: lload 2
      // d45: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41499 ]
      // d4d: lload 2
      // d4e: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d53: fload 22
      // d55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41500 ]
      // d58: lload 2
      // d59: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5e: aload 0
      // d5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41501 ]
      // d62: lload 2
      // d63: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41502 ]
      // d6b: lload 2
      // d6c: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d71: fload 23
      // d73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41503 ]
      // d76: lload 2
      // d77: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7c: aload 0
      // d7d: aload 0
      // d7e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41504 ]
      // d81: lload 2
      // d82: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d87: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 767 ]
      // d8a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 768 ]
      // d8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41505 ]
      // d90: lload 2
      // d91: invokedynamic ð (FFFJJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41506 ]
      // d99: lload 2
      // d9a: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9f: aload 0
      // da0: aload 0
      // da1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41507 ]
      // da4: lload 2
      // da5: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // daa: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 769 ]
      // dad: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 770 ]
      // db0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41508 ]
      // db3: lload 2
      // db4: invokedynamic ð (FFFJJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41509 ]
      // dbc: lload 2
      // dbd: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc2: aload 0
      // dc3: aload 0
      // dc4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41510 ]
      // dc7: lload 2
      // dc8: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dcd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 771 ]
      // dd0: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 772 ]
      // dd3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41511 ]
      // dd6: lload 2
      // dd7: invokedynamic ð (FFFJJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ddc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41512 ]
      // ddf: lload 2
      // de0: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // de5: aload 0
      // de6: aload 19
      // de8: ifnonnull e0f
      // deb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41513 ]
      // dee: lload 2
      // def: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41514 ]
      // df7: lload 2
      // df8: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dfd: ifnull e55
      // e00: goto e07
      // e03: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e06: athrow
      // e07: aload 0
      // e08: goto e0f
      // e0b: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // e0e: athrow
      // e0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41515 ]
      // e12: lload 2
      // e13: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41516 ]
      // e1b: lload 2
      // e1c: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e21: aload 0
      // e22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41517 ]
      // e25: lload 2
      // e26: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41518 ]
      // e2e: lload 2
      // e2f: invokedynamic Ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41519 ]
      // e37: lload 2
      // e38: invokedynamic C (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 773 ]
      // e40: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 774 ]
      // e43: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41520 ]
      // e46: lload 2
      // e47: invokedynamic ð (FFFJJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41521 ]
      // e4f: lload 2
      // e50: invokedynamic C (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e55: return
   }

   public float _/* $VF was: 9*/(Object[] var1) {
      float var6 = (Float)var1[0];
      float var2 = (Float)var1[1];
      float var3 = (Float)var1[2];
      long var4 = (Long)var1[3];
      var4 = b ^ var4;
      return var2 + c<"ð">(var3 - var2, (long)Constants.cl<"c",41522>(), var4) * var6;
   }

   public double _/* $VF was: 3*/(Object[] var1) {
      double var8 = (Double)var1[3];
      double var4 = (Double)var1[1];
      double var6 = (Double)var1[2];
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      var4 = c<"ð">(
         (double)Constants.cd<"c",2405>(),
         c<"ð">((double)Constants.cd<"c",2406>(), var4, (long)Constants.cl<"c",41523>(), var2),
         (long)Constants.cl<"c",41524>(),
         var2
      );
      double var10 = var4 * var4 * ((double)Constants.cd<"c",2407>() - (double)Constants.cd<"c",2408>() * var4);
      return var6 + c<"ð">(var8 - var6, (long)Constants.cl<"c",41525>(), var2) * var10;
   }

   public static void _/* $VF was: 7*/(Args param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6p.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41526 ]
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41527 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41528 ]
      // 11: land
      // 12: lstore 3
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41529 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41530 ]
      // 1b: land
      // 1c: lstore 5
      // 1e: pop2
      // 1f: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 22: astore 7
      // 24: lload 3
      // 25: bipush 1
      // 26: anewarray 109
      // 29: dup_x2
      // 2a: dup_x2
      // 2b: pop
      // 2c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f: bipush 0
      // 30: swap
      // 31: aastore
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41531 ]
      // 35: lload 1
      // 36: invokedynamic ð (Ljava/lang/Object;JJ)Ldev/krypton/6p; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: astore 8
      // 3d: aload 7
      // 3f: ifnonnull 8c
      // 42: aload 8
      // 44: lload 5
      // 46: bipush 1
      // 47: anewarray 109
      // 4a: dup_x2
      // 4b: dup_x2
      // 4c: pop
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: bipush 0
      // 51: swap
      // 52: aastore
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41532 ]
      // 56: lload 1
      // 57: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ifeq ab
      // 5f: goto 66
      // 62: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65: athrow
      // 66: aload 0
      // 67: bipush 0
      // 68: aload 8
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41533 ]
      // 6d: lload 1
      // 6e: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41534 ]
      // 76: lload 1
      // 77: invokedynamic ð (FJJ)Ljava/lang/Float; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41535 ]
      // 7f: lload 1
      // 80: invokedynamic C (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: goto 8c
      // 88: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8b: athrow
      // 8c: aload 0
      // 8d: bipush 1
      // 8e: aload 8
      // 90: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41536 ]
      // 93: lload 1
      // 94: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41537 ]
      // 9c: lload 1
      // 9d: invokedynamic ð (FJJ)Ljava/lang/Float; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41538 ]
      // a5: lload 1
      // a6: invokedynamic C (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: return
   }

   public static void _/* $VF was: 7*/(float param0, CallbackInfoReturnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6p.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41539 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41540 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41541 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41542 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41543 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: dup2
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41544 ]
      // 23: lxor
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41545 ]
      // 27: land
      // 28: lstore 8
      // 2a: pop2
      // 2b: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 2e: astore 10
      // 30: lload 4
      // 32: bipush 1
      // 33: anewarray 109
      // 36: dup_x2
      // 37: dup_x2
      // 38: pop
      // 39: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c: bipush 0
      // 3d: swap
      // 3e: aastore
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41546 ]
      // 42: lload 2
      // 43: invokedynamic ð (Ljava/lang/Object;JJ)Ldev/krypton/6p; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: astore 11
      // 4a: aload 11
      // 4c: aload 10
      // 4e: ifnonnull 7c
      // 51: lload 6
      // 53: bipush 1
      // 54: anewarray 109
      // 57: dup_x2
      // 58: dup_x2
      // 59: pop
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: bipush 0
      // 5e: swap
      // 5f: aastore
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41547 ]
      // 63: lload 2
      // 64: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifeq ae
      // 6c: goto 73
      // 6f: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 72: athrow
      // 73: aload 11
      // 75: goto 7c
      // 78: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7b: athrow
      // 7c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41548 ]
      // 7f: lload 2
      // 80: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: lload 8
      // 87: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41549 ]
      // 8a: lload 2
      // 8b: invokedynamic C (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: ifeq ae
      // 93: aload 1
      // 94: fload 0
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41550 ]
      // 98: lload 2
      // 99: invokedynamic ð (FJJ)Ljava/lang/Float; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41551 ]
      // a1: lload 2
      // a2: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: goto ae
      // aa: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // ad: athrow
      // ae: return
   }

   public static void _/* $VF was: 9*/(class_746 param0, double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/6p.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41552 ]
      // 006: lxor
      // 007: lstore 5
      // 009: lload 5
      // 00b: dup2
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41553 ]
      // 00f: lxor
      // 010: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41554 ]
      // 013: land
      // 014: lstore 7
      // 016: dup2
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41555 ]
      // 01a: lxor
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41556 ]
      // 01e: land
      // 01f: lstore 9
      // 021: dup2
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41557 ]
      // 025: lxor
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41558 ]
      // 029: land
      // 02a: lstore 11
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41559 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41560 ]
      // 034: land
      // 035: lstore 13
      // 037: pop2
      // 038: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 03b: astore 15
      // 03d: lload 9
      // 03f: bipush 1
      // 040: anewarray 109
      // 043: dup_x2
      // 044: dup_x2
      // 045: pop
      // 046: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 049: bipush 0
      // 04a: swap
      // 04b: aastore
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41561 ]
      // 04f: lload 5
      // 051: invokedynamic ð (Ljava/lang/Object;JJ)Ldev/krypton/6p; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: astore 16
      // 058: aload 16
      // 05a: aload 15
      // 05c: ifnonnull 06b
      // 05f: ifnull 1f5
      // 062: goto 069
      // 065: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 068: athrow
      // 069: aload 16
      // 06b: aload 15
      // 06d: ifnonnull 09c
      // 070: lload 11
      // 072: bipush 1
      // 073: anewarray 109
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 0
      // 07d: swap
      // 07e: aastore
      // 07f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41562 ]
      // 082: lload 5
      // 084: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ifeq 1f5
      // 08c: goto 093
      // 08f: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 092: athrow
      // 093: aload 16
      // 095: goto 09c
      // 098: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09b: athrow
      // 09c: aload 15
      // 09e: ifnonnull 17a
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41563 ]
      // 0a4: lload 5
      // 0a6: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: lload 7
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41564 ]
      // 0b0: lload 5
      // 0b2: invokedynamic i (JJ)Ldev/krypton/10; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: bipush 2
      // 0b8: anewarray 109
      // 0bb: dup_x1
      // 0bc: swap
      // 0bd: bipush 1
      // 0be: swap
      // 0bf: aastore
      // 0c0: dup_x2
      // 0c1: dup_x2
      // 0c2: pop
      // 0c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c6: bipush 0
      // 0c7: swap
      // 0c8: aastore
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41565 ]
      // 0cc: lload 5
      // 0ce: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ifeq 1dc
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0dc: athrow
      // 0dd: aload 16
      // 0df: dup
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41566 ]
      // 0e3: lload 5
      // 0e5: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: dload 1
      // 0eb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2409 ]
      // 0ee: aload 16
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41567 ]
      // 0f3: lload 5
      // 0f5: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: lload 13
      // 0fc: bipush 1
      // 0fd: anewarray 109
      // 100: dup_x2
      // 101: dup_x2
      // 102: pop
      // 103: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 106: bipush 0
      // 107: swap
      // 108: aastore
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41568 ]
      // 10c: lload 5
      // 10e: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: ddiv
      // 114: ddiv
      // 115: d2f
      // 116: fadd
      // 117: aload 15
      // 119: ifnonnull 1aa
      // 11c: goto 123
      // 11f: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 122: athrow
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41569 ]
      // 126: lload 5
      // 128: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: aload 16
      // 12f: dup
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41570 ]
      // 133: lload 5
      // 135: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: dload 3
      // 13b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2410 ]
      // 13e: aload 16
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41571 ]
      // 143: lload 5
      // 145: invokedynamic Ó (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: lload 13
      // 14c: bipush 1
      // 14d: anewarray 109
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 0
      // 157: swap
      // 158: aastore
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41572 ]
      // 15c: lload 5
      // 15e: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ddiv
      // 164: ddiv
      // 165: d2f
      // 166: fadd
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41573 ]
      // 16a: lload 5
      // 16c: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: aload 16
      // 173: goto 17a
      // 176: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 179: athrow
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41574 ]
      // 17d: lload 5
      // 17f: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41575 ]
      // 187: lload 5
      // 189: invokedynamic ð (FJJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 775 ]
      // 191: fcmpl
      // 192: ifle 209
      // 195: aload 16
      // 197: aload 16
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41576 ]
      // 19c: lload 5
      // 19e: invokedynamic Ó (Ljava/lang/Object;JJ)F bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: goto 1aa
      // 1a6: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a9: athrow
      // 1aa: aload 15
      // 1ac: ifnonnull 1c7
      // 1af: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 776 ]
      // 1b2: fcmpl
      // 1b3: ifle 1ca
      // 1b6: goto 1bd
      // 1b9: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1bc: athrow
      // 1bd: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 777 ]
      // 1c0: goto 1c7
      // 1c3: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1c6: athrow
      // 1c7: goto 1cd
      // 1ca: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 778 ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41577 ]
      // 1d0: lload 5
      // 1d2: invokedynamic À (Ljava/lang/Object;FJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: aload 15
      // 1d9: ifnull 209
      // 1dc: aload 0
      // 1dd: dload 1
      // 1de: dload 3
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41578 ]
      // 1e2: lload 5
      // 1e4: invokedynamic C (Ljava/lang/Object;DDJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: aload 15
      // 1eb: ifnull 209
      // 1ee: goto 1f5
      // 1f1: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f4: athrow
      // 1f5: aload 0
      // 1f6: dload 1
      // 1f7: dload 3
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 41579 ]
      // 1fb: lload 5
      // 1fd: invokedynamic C (Ljava/lang/Object;DDJJ)V bsm=dev/krypton/6p.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: goto 209
      // 205: invokestatic dev/krypton/6p.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 208: athrow
      // 209: return
   }

   static {
      a.b804821ee8d998c32.a.init(6p.class, 111);
      long var14 = b ^ 98756849385203L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("¶ñ\u000e\u0018\u0092\r¹\u0001ÖT\nu\u0084½\u0083\u0089¶b\u0084P|0^ù>³£ÃèÕ¤\u0081".getBytes("ISO-8859-1"));
      String var24 = a(var13).intern();
      int var10001 = -1;
      c = var24;
      i = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[20];
      int var3 = 0;
      String var4 = "!:d`\u001d\u0015Ãø\u008a\u009f\u0089ò\u0003\u0094;>\u008fw8\u0001l¯Vô}´*ÇÒLe\u0010\u0095 I¯ëkú\u0005ïèKÓ\u0011¡sÖ:\u0015¹\u0014\u0094Ã¡\f¨\u0014:°\u0013ç\u007fÒâ<ú\u008c÷V$UßÐ\u0088#\u001c\u0080\u001c©1\u001e'q\u0004\u001f\u001b´\u001fÌ\u001d\u0000\u0094vÁ¹ L\u0098/¥÷\u000eu\u000f\u00ad\u0093¼cñh²Oµ5}ö|¶6nUòÀdØ¹\u008f:éø<Ô>\rõØ\\\u00899¦ê\u0080â";
      int var5 = "!:d`\u001d\u0015Ãø\u008a\u009f\u0089ò\u0003\u0094;>\u008fw8\u0001l¯Vô}´*ÇÒLe\u0010\u0095 I¯ëkú\u0005ïèKÓ\u0011¡sÖ:\u0015¹\u0014\u0094Ã¡\f¨\u0014:°\u0013ç\u007fÒâ<ú\u008c÷V$UßÐ\u0088#\u001c\u0080\u001c©1\u001e'q\u0004\u001f\u001b´\u001fÌ\u001d\u0000\u0094vÁ¹ L\u0098/¥÷\u000eu\u000f\u00ad\u0093¼cñh²Oµ5}ö|¶6nUòÀdØ¹\u008f:éø<Ô>\rõØ\\\u00899¦ê\u0080â"
         .length();
      byte var2 = 0;

      label44:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var19 = var6;
         var10001 = var3++;
         long var26 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var29 = -1;

         while (true) {
            long var8 = var26;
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
            long var31 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var29) {
               case 0:
                  var19[var10001] = var31;
                  if (var2 >= var5) {
                     d = var6;
                     e = new Integer[20];

                     label33: {
                        try {
                           if (!c<"C">(6p.class, 2353159440518161903L, var14)) {
                              var20 = true;
                              break label33;
                           }
                        } catch (2Q var16) {
                           throw a(var16);
                        }

                        var20 = false;
                     }

                     2 = var20;
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var31;
                  if (var2 < var5) {
                     continue label44;
                  }

                  var4 = "\u000bqziÒ\u007fÌ^nÒàe\u001aòî\u000b";
                  var5 = "\u000bqziÒ\u007fÌ^nÒàe\u001aòî\u000b".length();
                  var2 = 0;
            }

            byte var23 = var2;
            var2 += 8;
            var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
            var19 = var6;
            var10001 = var3++;
            var26 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var29 = 0;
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
         if ((var5 = (int)Constants.ci<"c",4990>() & var0[var4]) < 192) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",41580>()) ^ (int)Constants.ci<"c",4991>();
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",24758>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",24759>()),
                  new IvParameterSpec(new byte[8])
               };
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",24760>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4992>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4993>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4994>()) << 8
            | var10[7] & (int)Constants.ci<"c",4995>();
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
            (String)Constants.cs<"c",24761>() + (String)Constants.cs<"c",24762>() + var1 + (String)Constants.cs<"c",24763>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 40;
               case 1 -> 19;
               case 2 -> 48;
               case 3 -> 21;
               case 4 -> 49;
               case 5 -> 11;
               case 6 -> 45;
               case 7 -> 4;
               case 8 -> 14;
               case 9 -> 51;
               case 10 -> 53;
               case 11 -> 23;
               case 12 -> 10;
               case 13 -> 6;
               case 14 -> 59;
               case 15 -> 2;
               case 16 -> 29;
               case 17 -> 44;
               case 18 -> 27;
               case 19 -> 47;
               case 20 -> 58;
               case 21 -> 37;
               case 22 -> 17;
               case 23 -> 26;
               case 24 -> 57;
               case 25 -> 25;
               case 26 -> 54;
               case 27 -> 18;
               case 28 -> 42;
               case 29 -> 5;
               case 30 -> 62;
               case 31 -> 12;
               case 32 -> 52;
               case 33 -> 24;
               case 34 -> 55;
               case 35 -> 34;
               case 36 -> 35;
               case 37 -> 46;
               case 38 -> 31;
               case 39 -> 56;
               case 40 -> 43;
               case 41 -> 13;
               case 42 -> 33;
               case 43 -> 9;
               case 44 -> 7;
               case 45 -> 1;
               case 46 -> 15;
               case 47 -> 16;
               case 48 -> 20;
               case 49 -> 61;
               case 50 -> 36;
               case 51 -> 22;
               case 52 -> 0;
               case 53 -> 3;
               case 54 -> 38;
               case 55 -> 41;
               case 56 -> 60;
               case 57 -> 28;
               case 58 -> 39;
               case 59 -> 50;
               case 60 -> 30;
               case 61 -> 32;
               case 62 -> 8;
               default -> 63;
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

   private static void b() {
      Object[] var10000 = j;
      j[0] = (String)Constants.cs<"c",24764>();
      var10000[1] = double.class;
      k[1] = (String)Constants.cs<"c",24765>();
      var10000[2] = (String)Constants.cs<"c",24766>();
      var10000[3] = (String)Constants.cs<"c",24767>();
      var10000[4] = (String)Constants.cs<"c",24768>();
      var10000[5] = (String)Constants.cs<"c",24769>();
      var10000[6] = boolean.class;
      k[6] = (String)Constants.cs<"c",24770>();
      var10000[7] = (String)Constants.cs<"c",24771>();
      var10000[8] = long.class;
      k[8] = (String)Constants.cs<"c",24772>();
      var10000[9] = (String)Constants.cs<"c",24773>();
      var10000[10] = (String)Constants.cs<"c",24774>();
      var10000[11] = (String)Constants.cs<"c",24775>();
      var10000[12] = (String)Constants.cs<"c",24776>();
      var10000[13] = void.class;
      k[13] = (String)Constants.cs<"c",24777>();
      var10000[14] = (String)Constants.cs<"c",24778>();
      var10000[15] = (String)Constants.cs<"c",24779>();
      var10000[16] = (String)Constants.cs<"c",24780>();
      var10000[17] = (String)Constants.cs<"c",24781>();
      var10000[18] = (String)Constants.cs<"c",24782>();
      var10000[19] = (String)Constants.cs<"c",24783>();
      var10000[20] = (String)Constants.cs<"c",24784>();
      var10000[21] = float.class;
      k[21] = (String)Constants.cs<"c",24785>();
      var10000[22] = (String)Constants.cs<"c",24786>();
      var10000[23] = (String)Constants.cs<"c",24787>();
      var10000[24] = (String)Constants.cs<"c",24788>();
      var10000[25] = (String)Constants.cs<"c",24789>();
      var10000[26] = (String)Constants.cs<"c",24790>();
      var10000[27] = int.class;
      k[27] = (String)Constants.cs<"c",24791>();
      var10000[28] = (String)Constants.cs<"c",24792>();
      var10000[29] = (String)Constants.cs<"c",24793>();
      var10000[30] = (String)Constants.cs<"c",24794>();
      var10000[31] = (String)Constants.cs<"c",24795>();
      var10000[32] = (String)Constants.cs<"c",24796>();
      var10000[33] = (String)Constants.cs<"c",24797>();
      var10000[34] = (String)Constants.cs<"c",24798>();
      var10000[35] = (String)Constants.cs<"c",24799>();
      var10000[36] = (String)Constants.cs<"c",24800>();
      var10000[37] = (String)Constants.cs<"c",24801>();
      var10000[38] = (String)Constants.cs<"c",24802>();
      var10000[39] = (String)Constants.cs<"c",24803>();
      var10000[40] = (String)Constants.cs<"c",24804>();
      var10000[41] = (String)Constants.cs<"c",24805>();
      var10000[42] = (String)Constants.cs<"c",24806>();
      var10000[43] = (String)Constants.cs<"c",24807>();
      var10000[44] = (String)Constants.cs<"c",24808>();
      var10000[45] = (String)Constants.cs<"c",24809>();
      var10000[46] = (String)Constants.cs<"c",24810>();
      var10000[47] = (String)Constants.cs<"c",24811>();
      var10000[48] = (String)Constants.cs<"c",24812>();
      var10000[49] = (String)Constants.cs<"c",24813>();
      var10000[50] = (String)Constants.cs<"c",24814>();
      var10000[51] = (String)Constants.cs<"c",24815>();
      var10000[52] = (String)Constants.cs<"c",24816>();
      var10000[53] = (String)Constants.cs<"c",24817>();
      var10000[54] = (String)Constants.cs<"c",24818>();
      var10000[55] = (String)Constants.cs<"c",24819>();
      var10000[56] = (String)Constants.cs<"c",24820>();
      var10000[57] = (String)Constants.cs<"c",24821>();
      var10000[58] = (String)Constants.cs<"c",24822>();
      var10000[59] = (String)Constants.cs<"c",24823>();
      var10000[60] = (String)Constants.cs<"c",24824>();
      var10000[61] = (String)Constants.cs<"c",24825>();
      var10000[62] = (String)Constants.cs<"c",24826>();
      var10000[63] = (String)Constants.cs<"c",24827>();
      var10000[64] = (String)Constants.cs<"c",24828>();
      var10000[65] = (String)Constants.cs<"c",24829>();
      var10000[66] = (String)Constants.cs<"c",24830>();
      var10000[67] = (String)Constants.cs<"c",24831>();
      var10000[68] = (String)Constants.cs<"c",24832>();
      var10000[69] = (String)Constants.cs<"c",24833>();
      var10000[70] = (String)Constants.cs<"c",24834>();
      var10000[71] = (String)Constants.cs<"c",24835>();
      var10000[72] = (String)Constants.cs<"c",24836>();
      var10000[73] = (String)Constants.cs<"c",24837>();
      var10000[74] = (String)Constants.cs<"c",24838>();
      var10000[75] = (String)Constants.cs<"c",24839>();
      var10000[76] = (String)Constants.cs<"c",24840>();
      var10000[77] = (String)Constants.cs<"c",24841>();
      var10000[78] = (String)Constants.cs<"c",24842>();
      var10000[79] = (String)Constants.cs<"c",24843>();
      var10000[80] = (String)Constants.cs<"c",24844>();
      var10000[81] = (String)Constants.cs<"c",24845>();
      var10000[82] = (String)Constants.cs<"c",24846>();
      var10000[83] = (String)Constants.cs<"c",24847>();
      var10000[84] = (String)Constants.cs<"c",24848>();
      var10000[85] = (String)Constants.cs<"c",24849>();
      var10000[86] = (String)Constants.cs<"c",24850>();
      var10000[87] = (String)Constants.cs<"c",24851>();
      var10000[88] = (String)Constants.cs<"c",24852>();
      var10000[89] = (String)Constants.cs<"c",24853>();
      var10000[90] = (String)Constants.cs<"c",24854>();
      var10000[91] = (String)Constants.cs<"c",24855>();
      var10000[92] = (String)Constants.cs<"c",24856>();
      var10000[93] = (String)Constants.cs<"c",24857>();
      var10000[94] = (String)Constants.cs<"c",24858>();
      var10000[95] = (String)Constants.cs<"c",24859>();
      var10000[96] = (String)Constants.cs<"c",24860>();
      var10000[97] = (String)Constants.cs<"c",24861>();
      var10000[98] = (String)Constants.cs<"c",24862>();
      var10000[99] = (String)Constants.cs<"c",24863>();
      var10000[100] = (String)Constants.cs<"c",24864>();
      var10000[101] = (String)Constants.cs<"c",24865>();
      var10000[102] = (String)Constants.cs<"c",24866>();
      var10000[103] = (String)Constants.cs<"c",24867>();
      var10000[104] = (String)Constants.cs<"c",24868>();
      var10000[105] = (String)Constants.cs<"c",24869>();
      var10000[106] = (String)Constants.cs<"c",24870>();
      var10000[107] = (String)Constants.cs<"c",24871>();
      var10000[108] = (String)Constants.cs<"c",24872>();
      var10000[109] = (String)Constants.cs<"c",24873>();
      var10000[110] = (String)Constants.cs<"c",24874>();
      var10000[111] = (String)Constants.cs<"c",24875>();
      var10000[112] = (String)Constants.cs<"c",24876>();
      var10000[113] = (String)Constants.cs<"c",24877>();
      var10000[114] = (String)Constants.cs<"c",24878>();
      var10000[115] = (String)Constants.cs<"c",24879>();
      var10000[116] = (String)Constants.cs<"c",24880>();
      var10000[117] = (String)Constants.cs<"c",24881>();
      var10000[118] = (String)Constants.cs<"c",24882>();
      var10000[119] = (String)Constants.cs<"c",24883>();
      var10000[120] = (String)Constants.cs<"c",24884>();
      var10000[121] = (String)Constants.cs<"c",24885>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",24886>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",24887>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",41581>(), 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",24888>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",41582>(), 0L);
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
                     j[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",24889>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",24890>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",24891>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",41583>(), 0L);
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
         if (var8 != 211 && var8 != 192 && var8 != 'i' && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 240) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 192) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",24892>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",24893>()))
            .append((String)Constants.cs<"c",24894>())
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",24895>() + (String)Constants.cs<"c",24896>() + var1 + (String)Constants.cs<"c",24897>() + var2.toString(), var5
         );
      }
   }
}
