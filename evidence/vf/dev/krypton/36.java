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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class 36 extends 3M {
   private static final double 33 = 78.0;
   private static final double 9y = 96.0;
   private static final double 9u = 6.0;
   private static final double 6C = 56.0;
   private static final double 9l = 14.0;
   private static final double 9f = 11.0;
   private static final double 3T = 54.0;
   private static final double 9x = 12.0;
   private static final 2l 9Q;
   private static final 2l 9V;
   private final 43 7;
   private final 7J 6t;
   private final String 9W;
   private final List 6h;
   private final 3_ 9h;
   private final Set 3;
   private final Map 9L;
   private final Map 9T;
   private final Consumer 6V;
   private final Consumer 6Q;
   private final Consumer 6E;
   private final Object 8;
   private final 4P 0;
   private final Runnable[] 4;
   private final List 96;
   private final 2l 9n;
   private final 2l 92;
   private List 61;
   private Object 63;
   private boolean 2;
   private boolean 3M;
   private boolean 9k;
   private boolean 9g;
   private int 9;
   private int 6;
   private int 6Z;
   private int 6M;
   private String[] 1;
   private double 9S;
   private double 9J;
   private double 98;
   private double 9z;
   private double 9Y;
   private double 9R;
   private double 9p;
   private double 9E;
   private double 9N;
   private long 9K;
   private long 91;
   private 1C 3h;
   private class_437 6F;
   private static final long a = d.a(-493503816023444197L, 773259790540682805L, MethodHandles.lookup().lookupClass()).a(182478065638164L);
   private static final String[] b;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] n;
   private static final Map o;
   private static final long[] p;
   private static final Long[] t;
   private static final Map u;
   private static final Object[] v = new Object[297];
   private static final String[] A = new String[297];

   public static 36 _/* $VF was: 5*/(Object[] var0) {
      4x var3 = (4x)var0[0];
      long var1 = (Long)var0[1];
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",8621>()) & (long)Constants.cl<"c",8622>();
      long var6 = (var1 ^ (long)Constants.cl<"c",8623>()) & (long)Constants.cl<"c",8624>();
      long var8 = (var1 ^ (long)Constants.cl<"c",8625>()) & (long)Constants.cl<"c",8626>();
      long var10 = (var1 ^ (long)Constants.cl<"c",8627>()) & (long)Constants.cl<"c",8628>();
      long var12 = (var1 ^ (long)Constants.cl<"c",8629>()) & (long)Constants.cl<"c",8630>();
      43 var10003 = i<"s">((long)Constants.cl<"c",8631>(), var1);
      7J var10004 = i<"Æ">(var3, new Object[]{var6}, (long)Constants.cl<"c",8632>(), var1);
      String var10005 = i<"Æ">(var3, new Object[]{var4}, (long)Constants.cl<"c",8633>(), var1);
      i<"Ì">(var3, (long)Constants.cl<"c",8634>(), var1);
      36 var14 = new 36(var10, var10003, var10004, var10005, var3::1, null, null, null, null);
      i<"Æ">(
         i<"ü">(var14, (long)Constants.cl<"c",8635>(), var1),
         i<"Æ">(var3, new Object[]{var8}, (long)Constants.cl<"c",8636>(), var1),
         (long)Constants.cl<"c",8637>(),
         var1
      );
      return var14;
   }

   public static 36 _/* $VF was: 3*/(Object[] var0) {
      4P var1 = (4P)var0[1];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",8638>()) & (long)Constants.cl<"c",8639>();
      long var6 = (var2 ^ (long)Constants.cl<"c",8640>()) & (long)Constants.cl<"c",8641>();
      long var8 = (var2 ^ (long)Constants.cl<"c",8642>()) & (long)Constants.cl<"c",8643>();
      long var10001 = (var2 ^ (long)Constants.cl<"c",8644>()) & (long)Constants.cl<"c",8645>();
      int var10 = (int)(var10001 >>> 48);
      int var11 = (int)(var10001 << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = (var2 ^ (long)Constants.cl<"c",8646>()) & (long)Constants.cl<"c",8647>();
      43 var10003 = i<"s">((long)Constants.cl<"c",8648>(), var2);
      7J var10004 = i<"Æ">(var1, new Object[]{var13}, (long)Constants.cl<"c",8649>(), var2);
      String var10005 = i<"Æ">(var1, new Object[]{var4}, (long)Constants.cl<"c",8650>(), var2);
      i<"Ì">(var1, (long)Constants.cl<"c",8651>(), var2);
      36 var15 = new 36(var6, var10003, var10004, var10005, null, var1::5, null, null, var1);
      i<"Æ">(
         i<"ü">(var15, (long)Constants.cl<"c",8652>(), var2),
         i<"Æ">(var1, new Object[]{var8}, (long)Constants.cl<"c",8653>(), var2),
         (long)Constants.cl<"c",8654>(),
         var2
      );
      return var15;
   }

   public static 36 _/* $VF was: 7*/(Object[] var0) {
      Consumer var6 = (Consumer)var0[5];
      Object var4 = var0[2];
      long var1 = (Long)var0[4];
      7J var5 = (7J)var0[1];
      String var3 = (String)var0[0];
      Object var7 = var0[3];
      var1 = a ^ var1;
      long var8 = (var1 ^ (long)Constants.cl<"c",8655>()) & (long)Constants.cl<"c",8656>();
      return i<"Ì">(new Object[]{var8, var3, var5, var4, var7, var6, null}, (long)Constants.cl<"c",8657>(), var1);
   }

   public static 36 _/* $VF was: 1*/(Object[] var0) {
      Object var1 = var0[3];
      long var2 = (Long)var0[0];
      var2 = a ^ var2;
      long var9 = (var2 ^ (long)Constants.cl<"c",8658>()) & (long)Constants.cl<"c",8659>();
      36 var11 = new 36(var9, i<"s">((long)Constants.cl<"c",8660>(), var2), (7J)var0[2], (String)var0[1], null, null, (Consumer)var0[5], var0[4], null);

      36 var10000;
      boolean var10001;
      label17: {
         try {
            i<"Ê">(var11, var1, (long)Constants.cl<"c",8661>(), var2);
            var10000 = var11;
            if (var1 != null) {
               var10001 = true;
               break label17;
            }
         } catch (MatchException var12) {
            throw a(var12);
         }

         var10001 = false;
      }

      i<"Ê">(var10000, var10001, (long)Constants.cl<"c",8662>(), var2);
      i<"Ê">(var11, (class_437)var0[6], (long)Constants.cl<"c",8663>(), var2);
      return var11;
   }

   private _6/* $VF was: 36*/(long var1, 43 var3, 7J var4, String var5, Consumer var6, Consumer var7, Consumer var8, Object var9, 4P var10) {
      var1 = a ^ var1;
      long var11 = (var1 ^ (long)Constants.cl<"c",8664>()) & (long)Constants.cl<"c",8665>();
      long var13 = (var1 ^ (long)Constants.cl<"c",8666>()) & (long)Constants.cl<"c",8667>();
      long var15 = (var1 ^ (long)Constants.cl<"c",8668>()) & (long)Constants.cl<"c",8669>();
      long var17 = (var1 ^ (long)Constants.cl<"c",8670>()) & (long)Constants.cl<"c",8671>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",8672>()) & (long)Constants.cl<"c",8673>();
      int var19 = (int)(var10001 >>> 48);
      int var20 = (int)(var10001 << 16 >>> 48);
      int var21 = (int)(var10001 << 32 >>> 32);
      var10001 = (var1 ^ (long)Constants.cl<"c",8674>()) & (long)Constants.cl<"c",8675>();
      int var22 = (int)(var10001 >>> 32);
      int var23 = (int)(var10001 << 32 >>> 48);
      int var24 = (int)(var10001 << 48 >>> 48);
      var10001 = (var1 ^ (long)Constants.cl<"c",8676>()) & (long)Constants.cl<"c",8677>();
      int var25 = (int)(var10001 >>> 32);
      int var26 = (int)(var10001 << 32 >>> 48);
      int var27 = (int)(var10001 << 48 >>> 48);
      var10001 = (var1 ^ (long)Constants.cl<"c",8678>()) & (long)Constants.cl<"c",8679>();
      int var28 = (int)(var10001 >>> 48);
      int var29 = (int)(var10001 << 16 >>> 48);
      int var30 = (int)(var10001 << 32 >>> 32);
      long var31 = (var1 ^ (long)Constants.cl<"c",8680>()) & (long)Constants.cl<"c",8681>();
      long var33 = (var1 ^ (long)Constants.cl<"c",8682>()) & (long)Constants.cl<"c",8683>();
      super(var11, var5);
      this.6h = new ArrayList();
      this.9h = new 3_(
         (String)Constants.cs<"c",5996>(), (short)var28, (char)var29, d<"e">((int)Constants.ci<"c",976>(), (long)Constants.cl<"c",8684>() ^ var1), var30
      );
      this.3 = new HashSet();
      this.9L = new HashMap();
      this.9T = new HashMap();
      this.4 = new Runnable[]{this::7, this::6};
      this.96 = new ArrayList();
      String[] var10000 = 38.9();
      this.9n = new 2l((short)var19, (char)var20, var21);
      this.92 = new 2l((short)var19, (char)var20, var21);
      i<"Ê">(this, (boolean)d<"e">((int)Constants.ci<"c",977>(), (long)Constants.cl<"c",8685>() ^ var1), (long)Constants.cl<"c",8686>(), var1);
      i<"Ê">(this, (boolean)d<"e">((int)Constants.ci<"c",978>(), (long)Constants.cl<"c",8687>() ^ var1), (long)Constants.cl<"c",8688>(), var1);
      i<"Ê">(this, d<"e">((int)Constants.ci<"c",979>(), (long)Constants.cl<"c",8689>() ^ var1), (long)Constants.cl<"c",8690>(), var1);
      i<"Ê">(this, d<"e">((int)Constants.ci<"c",980>(), (long)Constants.cl<"c",8691>() ^ var1), (long)Constants.cl<"c",8692>(), var1);
      i<"Ê">(
         this,
         new String[]{
            b<"d">((int)Constants.ci<"c",981>(), (long)Constants.cl<"c",8693>() ^ var1),
            b<"d">((int)Constants.ci<"c",982>(), (long)Constants.cl<"c",8694>() ^ var1)
         },
         (long)Constants.cl<"c",8695>(),
         var1
      );
      i<"Ê">(this, (double)Constants.cd<"c",627>(), (long)Constants.cl<"c",8696>(), var1);
      i<"Ê">(this, f<"n">((int)Constants.ci<"c",983>(), (long)Constants.cl<"c",8697>() ^ var1), (long)Constants.cl<"c",8698>(), var1);
      this.7 = var3;
      String[] var35 = var10000;
      this.6t = var4;
      this.9W = var5;
      this.6V = var6;
      this.6Q = var7;
      this.6E = var8;
      this.8 = var9;
      this.0 = var10;
      Iterator var36 = i<"Æ">(i<"Æ">(var4, new Object[]{var33}, (long)Constants.cl<"c",8699>(), var1), (long)Constants.cl<"c",8700>(), var1);

      label31:
      while (true) {
         if (i<"Æ">(var36, (long)Constants.cl<"c",8701>(), var1)) {
            Object var37 = i<"Æ">(var36, (long)Constants.cl<"c",8702>(), var1);
            if ((long)Constants.cl<"c",8703>() < var1) {
               return;
            }

            do {
               try {
                  var40 = this;
                  if (var35 == null) {
                     break label31;
                  }

                  i<"Æ">(
                     i<"ü">(this, (long)Constants.cl<"c",8704>(), var1),
                     new 0A(var25, this, var37, i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8705>(), var1), (long)Constants.cl<"c",8706>(), var1), var26, var27),
                     (long)Constants.cl<"c",8707>(),
                     var1
                  );
                  if (var35 != null) {
                     continue label31;
                  }
               } catch (MatchException var38) {
                  throw a(var38);
               }
            } while (var1 > (long)Constants.cl<"c",8708>());
         }

         i<"Ê">(this, i<"ü">(this, (long)Constants.cl<"c",8709>(), var1), (long)Constants.cl<"c",8710>(), var1);
         i<"Æ">(
            this,
            new Object[]{
               b<"d">((int)Constants.ci<"c",984>(), (long)Constants.cl<"c",8711>() ^ var1), i<"ü">(this, (long)Constants.cl<"c",8712>(), var1), var15
            },
            (long)Constants.cl<"c",8713>(),
            var1
         );
         var40 = this;
         break;
      }

      i<"Æ">(i<"ü">(var40, (long)Constants.cl<"c",8714>(), var1), new Object[]{this::9, var31}, (long)Constants.cl<"c",8715>(), var1);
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
      // 00: getstatic dev/krypton/36.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8716 ]
      // 06: lxor
      // 07: lstore 5
      // 09: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0c: astore 7
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8717 ]
      // 11: lload 5
      // 13: invokedynamic s (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8718 ]
      // 1b: lload 5
      // 1d: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 7
      // 24: ifnull 59
      // 27: aload 0
      // 28: if_acmpne ac
      // 2b: goto 32
      // 2e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31: athrow
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8719 ]
      // 35: lload 5
      // 37: invokedynamic s (JJ)Ldev/krypton/2E; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: aload 7
      // 3e: ifnull 66
      // 41: goto 48
      // 44: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 47: athrow
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8720 ]
      // 4b: lload 5
      // 4d: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: goto 59
      // 55: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 58: athrow
      // 59: ifnull ac
      // 5c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8721 ]
      // 5f: lload 5
      // 61: invokedynamic s (JJ)Ldev/krypton/2E; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: aload 7
      // 68: ifnull 93
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8722 ]
      // 6e: lload 5
      // 70: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: instanceof net/minecraft/class_408
      // 78: ifne ac
      // 7b: goto 82
      // 7e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 81: athrow
      // 82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8723 ]
      // 85: lload 5
      // 87: invokedynamic s (JJ)Ldev/krypton/2E; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: goto 93
      // 8f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 92: athrow
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8724 ]
      // 96: lload 5
      // 98: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: aload 1
      // 9e: bipush 0
      // 9f: bipush 0
      // a0: fload 4
      // a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8725 ]
      // a5: lload 5
      // a7: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;IIFJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: return
   }

   public void method_25419() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/36.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8726 ]
      // 06: lxor
      // 07: lstore 1
      // 08: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0b: astore 3
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8727 ]
      // 0f: lload 1
      // 10: invokedynamic s (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: aload 3
      // 17: ifnull 3e
      // 1a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8728 ]
      // 1d: lload 1
      // 1e: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifnull 41
      // 26: goto 2d
      // 29: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c: athrow
      // 2d: aload 0
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8729 ]
      // 31: lload 1
      // 32: invokedynamic ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: goto 3e
      // 3a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3d: athrow
      // 3e: goto 53
      // 41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8730 ]
      // 44: lload 1
      // 45: invokedynamic s (JJ)Ldev/krypton/2E; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8731 ]
      // 4d: lload 1
      // 4e: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/56; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8732 ]
      // 56: lload 1
      // 57: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: return
   }

   @Override
   protected double _/* $VF was: 6*/(Object[] var1) {
      return (double)Constants.cd<"c",628>();
   }

   @Override
   protected double _q/* $VF was: 6q*/(Object[] var1) {
      return (double)Constants.cd<"c",629>();
   }

   @Override
   protected 3_ _/* $VF was: 1*/(Object[] var1) {
      long var2 = (Long)var1[0];
      return i<"ü">(this, (long)Constants.cl<"c",8733>(), var2);
   }

   @Override
   protected void _u/* $VF was: 2u*/(Object[] param1) {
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
      // 00c: lload 2
      // 00d: dup2
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8734 ]
      // 011: lxor
      // 012: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8735 ]
      // 015: land
      // 016: lstore 4
      // 018: pop2
      // 019: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 01c: astore 6
      // 01e: aload 0
      // 01f: aload 0
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8736 ]
      // 023: lload 2
      // 024: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: i2d
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8737 ]
      // 02d: lload 2
      // 02e: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: aload 0
      // 034: aload 6
      // 036: ifnull 0c4
      // 039: aload 0
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8738 ]
      // 03d: lload 2
      // 03e: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: aload 0
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8739 ]
      // 047: lload 2
      // 048: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: lload 4
      // 04f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 630 ]
      // 052: bipush 4
      // 053: anewarray 166
      // 056: dup_x2
      // 057: dup_x2
      // 058: pop
      // 059: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 05c: bipush 3
      // 05d: swap
      // 05e: aastore
      // 05f: dup_x2
      // 060: dup_x2
      // 061: pop
      // 062: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 065: bipush 2
      // 066: swap
      // 067: aastore
      // 068: dup_x2
      // 069: dup_x2
      // 06a: pop
      // 06b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06e: bipush 1
      // 06f: swap
      // 070: aastore
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8740 ]
      // 07d: lload 2
      // 07e: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8741 ]
      // 086: lload 2
      // 087: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 0
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8742 ]
      // 090: lload 2
      // 091: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8743 ]
      // 099: lload 2
      // 09a: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: if_acmpne 0c3
      // 0a2: goto 0a9
      // 0a5: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a8: athrow
      // 0a9: aload 0
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8744 ]
      // 0ad: lload 2
      // 0ae: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8745 ]
      // 0b6: lload 2
      // 0b7: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: goto 0d6
      // 0bf: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c2: athrow
      // 0c3: aload 0
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8746 ]
      // 0c7: lload 2
      // 0c8: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8747 ]
      // 0d0: lload 2
      // 0d1: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: istore 7
      // 0d8: lload 2
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8748 ]
      // 0dc: lcmp
      // 0dd: ifgt 10e
      // 0e0: aload 6
      // 0e2: ifnull 10e
      // 0e5: iload 7
      // 0e7: aload 0
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8749 ]
      // 0eb: lload 2
      // 0ec: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: if_icmpeq 1a4
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: iload 7
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8750 ]
      // 101: lload 2
      // 102: invokedynamic Ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: goto 10e
      // 10a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10d: athrow
      // 10e: aload 0
      // 10f: bipush 2
      // 110: anewarray 286
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8751 ]
      // 116: lload 2
      // 117: lcmp
      // 118: iflt 130
      // 11b: dup
      // 11c: bipush 0
      // 11d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 985 ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8752 ]
      // 123: lload 2
      // 124: lxor
      // 125: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: aload 6
      // 12c: ifnull 18a
      // 12f: aastore
      // 130: dup
      // 131: bipush 1
      // 132: iload 7
      // 134: lload 2
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8753 ]
      // 138: lcmp
      // 139: ifge 190
      // 13c: ifle 18d
      // 13f: goto 146
      // 142: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 145: athrow
      // 146: new java/lang/StringBuilder
      // 149: dup
      // 14a: invokespecial java/lang/StringBuilder.<init> ()V
      // 14d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 986 ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8754 ]
      // 153: lload 2
      // 154: lxor
      // 155: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8755 ]
      // 15d: lload 2
      // 15e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: iload 7
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8756 ]
      // 168: lload 2
      // 169: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 5997 ]
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8757 ]
      // 174: lload 2
      // 175: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8758 ]
      // 17d: lload 2
      // 17e: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: goto 18a
      // 186: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 189: athrow
      // 18a: goto 19a
      // 18d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 987 ]
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8759 ]
      // 193: lload 2
      // 194: lxor
      // 195: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: aastore
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8760 ]
      // 19e: lload 2
      // 19f: invokedynamic Ê (Ljava/lang/Object;[Ljava/lang/String;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: return
   }

   @Override
   protected void _x/* $VF was: 8x*/(Object[] var1) {
      3h var4 = (3h)var1[1];
      long var2 = (Long)var1[0];
      long var5 = (var2 ^ (long)Constants.cl<"c",8761>()) & (long)Constants.cl<"c",8762>();
      long var7 = (var2 ^ (long)Constants.cl<"c",8763>()) & (long)Constants.cl<"c",8764>();
      long var9 = (var2 ^ (long)Constants.cl<"c",8765>()) & (long)Constants.cl<"c",8766>();
      long var11 = (var2 ^ (long)Constants.cl<"c",8767>()) & (long)Constants.cl<"c",8768>();
      long var13 = (var2 ^ (long)Constants.cl<"c",8769>()) & (long)Constants.cl<"c",8770>();
      long var15 = (var2 ^ (long)Constants.cl<"c",8771>()) & (long)Constants.cl<"c",8772>();
      long var17 = (var2 ^ (long)Constants.cl<"c",8773>()) & (long)Constants.cl<"c",8774>();
      String var10002 = b<"d">((int)Constants.ci<"c",988>(), (long)Constants.cl<"c",8775>() ^ var2);
      String var10003 = b<"d">((int)Constants.ci<"c",989>(), (long)Constants.cl<"c",8776>() ^ var2);
      double var10004 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8777>(), var2), (long)Constants.cl<"c",8778>(), var2) + (double)Constants.cd<"c",631>();
      double var10005 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8779>(), var2), (long)Constants.cl<"c",8780>(), var2) + (double)Constants.cd<"c",632>();
      double var10006 = (double)Constants.cd<"c",633>();
      double var10007 = (double)Constants.cd<"c",634>();
      Object[] var10014 = new Object[]{
         null, null, null, null, null, null, null, null, null, i<"s">((long)Constants.cl<"c",8781>(), var2), var15, this::method_25419
      };
      var10014[8] = false;
      var10014[7] = false;
      var10014[6] = var10007;
      var10014[5] = var10006;
      var10014[4] = var10005;
      var10014[3] = var10004;
      var10014[2] = var10003;
      var10014[1] = var10002;
      var10014[0] = var4;
      i<"Æ">(this, var10014, (long)Constants.cl<"c",8782>(), var2);
      var10003 = i<"ü">(this, (long)Constants.cl<"c",8783>(), var2);
      1C var47 = new 1C(
         i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8784>(), var2), (long)Constants.cl<"c",8785>(), var2) + (double)Constants.cd<"c",635>(),
         i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8786>(), var2), (long)Constants.cl<"c",8787>(), var2) + (double)Constants.cd<"c",636>(),
         i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8788>(), var2), (long)Constants.cl<"c",8789>(), var2) - (double)Constants.cd<"c",637>(),
         (double)Constants.cd<"c",638>()
      );
      var10005 = (double)Constants.cd<"c",639>();
      Object[] var10009 = new Object[]{null, null, null, null, null, i<"s">((long)Constants.cl<"c",8790>(), var2), true};
      var10009[4] = var10005;
      var10009[3] = var47;
      var10009[2] = var10003;
      var10009[1] = var7;
      var10009[0] = var4;
      i<"Æ">(this, var10009, (long)Constants.cl<"c",8791>(), var2);
      var10002 = b<"d">((int)Constants.ci<"c",990>(), (long)Constants.cl<"c",8792>() ^ var2);
      var10003 = b<"d">((int)Constants.ci<"c",991>(), (long)Constants.cl<"c",8793>() ^ var2);
      var10004 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8794>(), var2), (long)Constants.cl<"c",8795>(), var2) - (double)Constants.cd<"c",640>();
      var10005 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8796>(), var2), (long)Constants.cl<"c",8797>(), var2) + (double)Constants.cd<"c",641>();
      var10006 = (double)Constants.cd<"c",642>();
      var10007 = (double)Constants.cd<"c",643>();
      var10014 = new Object[]{null, null, null, null, null, null, null, null, null, i<"s">((long)Constants.cl<"c",8798>(), var2), var15, this::3};
      var10014[8] = true;
      var10014[7] = true;
      var10014[6] = var10007;
      var10014[5] = var10006;
      var10014[4] = var10005;
      var10014[3] = var10004;
      var10014[2] = var10003;
      var10014[1] = var10002;
      var10014[0] = var4;
      i<"Æ">(this, var10014, (long)Constants.cl<"c",8799>(), var2);
      double var22 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8800>(), var2), (long)Constants.cl<"c",8801>(), var2) + (double)Constants.cd<"c",644>();
      double var24 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8802>(), var2), (long)Constants.cl<"c",8803>(), var2) - (double)Constants.cd<"c",645>();
      double var26 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8804>(), var2), (long)Constants.cl<"c",8805>(), var2) + (double)Constants.cd<"c",646>();

      boolean var10000;
      label47: {
         try {
            if (i<"ü">(this, (long)Constants.cl<"c",8806>(), var2) != i<"s">((long)Constants.cl<"c",8807>(), var2)) {
               var10000 = true;
               break label47;
            }
         } catch (MatchException var35) {
            throw a(var35);
         }

         var10000 = false;
      }

      boolean var28 = var10000;

      3h var10001;
      double var10008;
      label39: {
         try {
            var36 = this;
            var10001 = var4;
            var10002 = b<"d">((int)Constants.ci<"c",992>(), (long)Constants.cl<"c",8808>() ^ var2);
            var44 = i<"ü">(this, (long)Constants.cl<"c",8809>(), var2);
            var49 = new 1C;
            var53 = var49;
            var10006 = var22;
            var10007 = var26;
            if (var28) {
               var10008 = var24 - (double)Constants.cd<"c",647>();
               break label39;
            }
         } catch (MatchException var34) {
            throw a(var34);
         }

         var10008 = var24;
      }

      var53./* $VF: Unable to resugar constructor */<init>(var10006, var10007, var10008, (double)Constants.cd<"c",648>());
      String var19 = b<"d">((int)Constants.ci<"c",993>(), (long)Constants.cl<"c",8810>() ^ var2);
      1C var20 = var49;
      3_ var21 = var44;

      try {
         label30: {
            Object[] var60 = new Object[]{null, var10002, var9, var21, var20, var19};
            Object[] var45 = var60;
            3h var40 = var10001;
            Object[] var37 = var60;
            if ((long)Constants.cl<"c",8811>() >= var2) {
               var60[0] = var10001;
               i<"Æ">(var36, var60, (long)Constants.cl<"c",8812>(), var2);
               if (!var28) {
                  break label30;
               }

               var36 = this;
               var10002 = b<"d">((int)Constants.ci<"c",994>(), (long)Constants.cl<"c",8813>() ^ var2);
               1C var46 = new 1C(
                  var22 + var24 - (double)Constants.cd<"c",649>(),
                  var26 + (double)Constants.cd<"c",650>(),
                  (double)Constants.cd<"c",651>(),
                  (double)Constants.cd<"c",652>()
               );
               String[] var50 = i<"ü">(this, (long)Constants.cl<"c",8814>(), var2);
               int var54 = i<"ü">(this, (long)Constants.cl<"c",8815>(), var2);
               Object[] var10011 = new Object[]{
                  null, null, null, null, null, null, null, i<"ü">(this, (long)Constants.cl<"c",8817>(), var2), (double)Constants.cd<"c",653>()
               };
               var10011[6] = i<"ü">(this, (long)Constants.cl<"c",8816>(), var2);
               var10011[5] = var13;
               var10011[4] = var54;
               var10011[3] = var50;
               var10011[2] = var46;
               var10011[1] = var10002;
               var45 = var10011;
               var40 = var4;
               var37 = var10011;
            }

            var45[0] = var40;
            i<"Æ">(var36, var37, (long)Constants.cl<"c",8818>(), var2);
         }
      } catch (MatchException var33) {
         throw a(var33);
      }

      double var29 = var26 + (double)Constants.cd<"c",654>();
      double var31 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",8819>(), var2), (long)Constants.cl<"c",8820>(), var2) - (double)Constants.cd<"c",655>();
      i<"Ê">(
         this,
         new 1C(
            var22 - (double)Constants.cd<"c",656>(),
            var29,
            var24 + (double)Constants.cd<"c",657>(),
            i<"Ì">((double)Constants.cd<"c",658>(), var31 - var29, (long)Constants.cl<"c",8821>(), var2)
         ),
         (long)Constants.cl<"c",8822>(),
         var2
      );
      i<"Æ">(this, new Object[]{var4, var11}, (long)Constants.cl<"c",8823>(), var2);
      Object[] var55 = new Object[]{null, null, var31};
      var55[1] = var17;
      var55[0] = var4;
      i<"Æ">(this, var55, (long)Constants.cl<"c",8824>(), var2);
   }

   private void _/* $VF was: 1*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/36.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8825 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8826 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8827 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8828 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8829 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8830 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8831 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8832 ]
      // 044: land
      // 045: lstore 11
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8833 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8834 ]
      // 04f: land
      // 050: lstore 13
      // 052: dup2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8835 ]
      // 056: lxor
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8836 ]
      // 05a: land
      // 05b: lstore 15
      // 05d: dup2
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8837 ]
      // 061: lxor
      // 062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8838 ]
      // 065: land
      // 066: lstore 17
      // 068: dup2
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8839 ]
      // 06c: lxor
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8840 ]
      // 070: land
      // 071: lstore 19
      // 073: pop2
      // 074: aload 0
      // 075: lload 11
      // 077: bipush 1
      // 078: anewarray 166
      // 07b: dup_x2
      // 07c: dup_x2
      // 07d: pop
      // 07e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 081: bipush 0
      // 082: swap
      // 083: aastore
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8841 ]
      // 087: lload 2
      // 088: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: astore 26
      // 08f: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 092: aload 0
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8842 ]
      // 096: lload 2
      // 097: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8843 ]
      // 09f: lload 2
      // 0a0: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 659 ]
      // 0a8: dsub
      // 0a9: dstore 27
      // 0ab: astore 25
      // 0ad: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 660 ]
      // 0b0: dstore 29
      // 0b2: aload 0
      // 0b3: bipush 1
      // 0b4: dload 27
      // 0b6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 661 ]
      // 0b9: dadd
      // 0ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 662 ]
      // 0bd: ddiv
      // 0be: d2i
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8844 ]
      // 0c2: lload 2
      // 0c3: invokedynamic Ì (IIJJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8845 ]
      // 0cb: lload 2
      // 0cc: invokedynamic Ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: dload 27
      // 0d3: aload 0
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8846 ]
      // 0d7: lload 2
      // 0d8: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: bipush 1
      // 0de: isub
      // 0df: i2d
      // 0e0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 663 ]
      // 0e3: dmul
      // 0e4: dsub
      // 0e5: aload 0
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8847 ]
      // 0e9: lload 2
      // 0ea: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: i2d
      // 0f0: ddiv
      // 0f1: dstore 31
      // 0f3: aload 0
      // 0f4: aload 26
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8848 ]
      // 0f9: lload 2
      // 0fa: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aload 0
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8849 ]
      // 103: lload 2
      // 104: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: iadd
      // 10a: bipush 1
      // 10b: isub
      // 10c: aload 0
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8850 ]
      // 110: lload 2
      // 111: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: idiv
      // 117: i2d
      // 118: dload 29
      // 11a: dmul
      // 11b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 664 ]
      // 11e: aload 25
      // 120: ifnull 2c2
      // 123: dsub
      // 124: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 665 ]
      // 127: dadd
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8851 ]
      // 12b: lload 2
      // 12c: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 0
      // 132: lload 2
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8852 ]
      // 136: lcmp
      // 137: ifgt 24d
      // 13a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 666 ]
      // 13d: aload 0
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8853 ]
      // 141: lload 2
      // 142: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: aload 0
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8854 ]
      // 14b: lload 2
      // 14c: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8855 ]
      // 154: lload 2
      // 155: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: dsub
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8856 ]
      // 15e: lload 2
      // 15f: invokedynamic Ì (DDJJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8857 ]
      // 167: lload 2
      // 168: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: aload 0
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8858 ]
      // 171: lload 2
      // 172: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ifeq 244
      // 17a: goto 181
      // 17d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 180: athrow
      // 181: aload 0
      // 182: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 995 ]
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8859 ]
      // 188: lload 2
      // 189: lxor
      // 18a: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8860 ]
      // 192: lload 2
      // 193: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: aload 0
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8861 ]
      // 19c: lload 2
      // 19d: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8862 ]
      // 1a5: lload 2
      // 1a6: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: dload 29
      // 1ad: ddiv
      // 1ae: d2i
      // 1af: istore 33
      // 1b1: bipush 0
      // 1b2: istore 34
      // 1b4: iload 34
      // 1b6: aload 26
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8863 ]
      // 1bb: lload 2
      // 1bc: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: if_icmpge 244
      // 1c4: aload 26
      // 1c6: lload 2
      // 1c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8864 ]
      // 1ca: lcmp
      // 1cb: ifge 312
      // 1ce: aload 25
      // 1d0: ifnull 312
      // 1d3: iload 34
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8865 ]
      // 1d8: lload 2
      // 1d9: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: checkcast dev/krypton/0A
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8866 ]
      // 1e4: lload 2
      // 1e5: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: aload 0
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8867 ]
      // 1ee: lload 2
      // 1ef: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: if_acmpne 23c
      // 1f7: goto 1fe
      // 1fa: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fd: athrow
      // 1fe: aload 0
      // 1ff: aload 0
      // 200: bipush 0
      // 201: iload 34
      // 203: aload 0
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8868 ]
      // 207: lload 2
      // 208: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: idiv
      // 20e: iload 33
      // 210: bipush 1
      // 211: isub
      // 212: bipush 2
      // 213: idiv
      // 214: isub
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8869 ]
      // 218: lload 2
      // 219: invokedynamic Ì (IIJJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: i2d
      // 21f: dload 29
      // 221: dmul
      // 222: dup2_x1
      // 223: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8870 ]
      // 226: lload 2
      // 227: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8871 ]
      // 22f: lload 2
      // 230: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: goto 23c
      // 238: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 23b: athrow
      // 23c: iinc 34 1
      // 23f: aload 25
      // 241: ifnonnull 1b4
      // 244: aload 0
      // 245: lload 2
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8872 ]
      // 249: lcmp
      // 24a: ifgt 344
      // 24d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8873 ]
      // 250: lload 2
      // 251: lcmp
      // 252: ifle 2ae
      // 255: aload 25
      // 257: ifnull 3f8
      // 25a: aload 0
      // 25b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8874 ]
      // 25e: lload 2
      // 25f: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: lload 13
      // 266: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 667 ]
      // 269: aload 0
      // 26a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8875 ]
      // 26d: lload 2
      // 26e: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: bipush 4
      // 274: anewarray 166
      // 277: dup_x2
      // 278: dup_x2
      // 279: pop
      // 27a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 27d: bipush 3
      // 27e: swap
      // 27f: aastore
      // 280: dup_x2
      // 281: dup_x2
      // 282: pop
      // 283: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 286: bipush 2
      // 287: swap
      // 288: aastore
      // 289: dup_x2
      // 28a: dup_x2
      // 28b: pop
      // 28c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28f: bipush 1
      // 290: swap
      // 291: aastore
      // 292: dup_x2
      // 293: dup_x2
      // 294: pop
      // 295: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 298: bipush 0
      // 299: swap
      // 29a: aastore
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8876 ]
      // 29e: lload 2
      // 29f: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8877 ]
      // 2a7: lload 2
      // 2a8: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: aload 0
      // 2ae: aload 0
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8878 ]
      // 2b2: lload 2
      // 2b3: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 668 ]
      // 2bb: goto 2c2
      // 2be: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c1: athrow
      // 2c2: aload 0
      // 2c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8879 ]
      // 2c6: lload 2
      // 2c7: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: dstore 21
      // 2ce: dstore 23
      // 2d0: lload 13
      // 2d2: dload 23
      // 2d4: dload 21
      // 2d6: bipush 4
      // 2d7: anewarray 166
      // 2da: dup_x2
      // 2db: dup_x2
      // 2dc: pop
      // 2dd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e0: bipush 3
      // 2e1: swap
      // 2e2: aastore
      // 2e3: dup_x2
      // 2e4: dup_x2
      // 2e5: pop
      // 2e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e9: bipush 2
      // 2ea: swap
      // 2eb: aastore
      // 2ec: dup_x2
      // 2ed: dup_x2
      // 2ee: pop
      // 2ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f2: bipush 1
      // 2f3: swap
      // 2f4: aastore
      // 2f5: dup_x2
      // 2f6: dup_x2
      // 2f7: pop
      // 2f8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2fb: bipush 0
      // 2fc: swap
      // 2fd: aastore
      // 2fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8880 ]
      // 301: lload 2
      // 302: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8881 ]
      // 30a: lload 2
      // 30b: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: aload 26
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8882 ]
      // 315: lload 2
      // 316: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: ifeq 343
      // 31e: aload 0
      // 31f: lload 9
      // 321: aload 4
      // 323: bipush 2
      // 324: anewarray 166
      // 327: dup_x1
      // 328: swap
      // 329: bipush 1
      // 32a: swap
      // 32b: aastore
      // 32c: dup_x2
      // 32d: dup_x2
      // 32e: pop
      // 32f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 332: bipush 0
      // 333: swap
      // 334: aastore
      // 335: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8883 ]
      // 338: lload 2
      // 339: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: return
      // 33f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 342: athrow
      // 343: aload 0
      // 344: dload 31
      // 346: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 669 ]
      // 349: dsub
      // 34a: lload 7
      // 34c: bipush 2
      // 34d: anewarray 166
      // 350: dup_x2
      // 351: dup_x2
      // 352: pop
      // 353: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 356: bipush 1
      // 357: swap
      // 358: aastore
      // 359: dup_x2
      // 35a: dup_x2
      // 35b: pop
      // 35c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 35f: bipush 0
      // 360: swap
      // 361: aastore
      // 362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8884 ]
      // 365: lload 2
      // 366: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: aload 4
      // 36d: aload 0
      // 36e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8885 ]
      // 371: lload 2
      // 372: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8886 ]
      // 37a: lload 2
      // 37b: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: aload 0
      // 381: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8887 ]
      // 384: lload 2
      // 385: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8888 ]
      // 38d: lload 2
      // 38e: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: aload 0
      // 394: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8889 ]
      // 397: lload 2
      // 398: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8890 ]
      // 3a0: lload 2
      // 3a1: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: aload 0
      // 3a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8891 ]
      // 3aa: lload 2
      // 3ab: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8892 ]
      // 3b3: lload 2
      // 3b4: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: lload 15
      // 3bb: dup2_x2
      // 3bc: pop2
      // 3bd: bipush 5
      // 3be: anewarray 166
      // 3c1: dup_x2
      // 3c2: dup_x2
      // 3c3: pop
      // 3c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3c7: bipush 4
      // 3c8: swap
      // 3c9: aastore
      // 3ca: dup_x2
      // 3cb: dup_x2
      // 3cc: pop
      // 3cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3d0: bipush 3
      // 3d1: swap
      // 3d2: aastore
      // 3d3: dup_x2
      // 3d4: dup_x2
      // 3d5: pop
      // 3d6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3d9: bipush 2
      // 3da: swap
      // 3db: aastore
      // 3dc: dup_x2
      // 3dd: dup_x2
      // 3de: pop
      // 3df: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3e2: bipush 1
      // 3e3: swap
      // 3e4: aastore
      // 3e5: dup_x2
      // 3e6: dup_x2
      // 3e7: pop
      // 3e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3eb: bipush 0
      // 3ec: swap
      // 3ed: aastore
      // 3ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8893 ]
      // 3f1: lload 2
      // 3f2: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: aload 0
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8894 ]
      // 3fb: lload 2
      // 3fc: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: dload 29
      // 403: ddiv
      // 404: d2i
      // 405: aload 0
      // 406: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8895 ]
      // 409: lload 2
      // 40a: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: imul
      // 410: istore 33
      // 412: aload 26
      // 414: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8896 ]
      // 417: lload 2
      // 418: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: aload 0
      // 41e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8897 ]
      // 421: lload 2
      // 422: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: aload 0
      // 428: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8898 ]
      // 42b: lload 2
      // 42c: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8899 ]
      // 434: lload 2
      // 435: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: dadd
      // 43b: dload 29
      // 43d: ddiv
      // 43e: d2i
      // 43f: bipush 1
      // 440: iadd
      // 441: aload 0
      // 442: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8900 ]
      // 445: lload 2
      // 446: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: imul
      // 44c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8901 ]
      // 44f: lload 2
      // 450: invokedynamic Ì (IIJJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 455: istore 34
      // 457: iload 33
      // 459: istore 35
      // 45b: iload 35
      // 45d: iload 34
      // 45f: if_icmpge 537
      // 462: aload 0
      // 463: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8902 ]
      // 466: lload 2
      // 467: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8903 ]
      // 46f: lload 2
      // 470: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 670 ]
      // 478: dadd
      // 479: iload 35
      // 47b: aload 0
      // 47c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8904 ]
      // 47f: lload 2
      // 480: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 485: irem
      // 486: i2d
      // 487: dload 31
      // 489: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 671 ]
      // 48c: dadd
      // 48d: dmul
      // 48e: dadd
      // 48f: dstore 36
      // 491: aload 25
      // 493: aload 0
      // 494: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8905 ]
      // 497: lload 2
      // 498: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8906 ]
      // 4a0: lload 2
      // 4a1: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 672 ]
      // 4a9: dadd
      // 4aa: iload 35
      // 4ac: aload 0
      // 4ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8907 ]
      // 4b0: lload 2
      // 4b1: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: idiv
      // 4b7: i2d
      // 4b8: dload 29
      // 4ba: dmul
      // 4bb: dadd
      // 4bc: aload 0
      // 4bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8908 ]
      // 4c0: lload 2
      // 4c1: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: dsub
      // 4c7: dstore 38
      // 4c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8909 ]
      // 4cc: lload 2
      // 4cd: lcmp
      // 4ce: iflt 525
      // 4d1: ifnull 551
      // 4d4: aload 0
      // 4d5: aload 4
      // 4d7: aload 26
      // 4d9: iload 35
      // 4db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8910 ]
      // 4de: lload 2
      // 4df: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e4: lload 5
      // 4e6: dup2_x1
      // 4e7: pop2
      // 4e8: checkcast dev/krypton/0A
      // 4eb: new dev/krypton/1C
      // 4ee: dup
      // 4ef: dload 36
      // 4f1: dload 38
      // 4f3: dload 31
      // 4f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 673 ]
      // 4f8: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 4fb: bipush 4
      // 4fc: anewarray 166
      // 4ff: dup_x1
      // 500: swap
      // 501: bipush 3
      // 502: swap
      // 503: aastore
      // 504: dup_x1
      // 505: swap
      // 506: bipush 2
      // 507: swap
      // 508: aastore
      // 509: dup_x2
      // 50a: dup_x2
      // 50b: pop
      // 50c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50f: bipush 1
      // 510: swap
      // 511: aastore
      // 512: dup_x1
      // 513: swap
      // 514: bipush 0
      // 515: swap
      // 516: aastore
      // 517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8911 ]
      // 51a: lload 2
      // 51b: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: aload 25
      // 522: iinc 35 1
      // 525: ifnonnull 45b
      // 528: lload 2
      // 529: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8912 ]
      // 52c: lcmp
      // 52d: ifge 491
      // 530: goto 537
      // 533: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 536: athrow
      // 537: aload 4
      // 539: lload 19
      // 53b: bipush 1
      // 53c: anewarray 166
      // 53f: dup_x2
      // 540: dup_x2
      // 541: pop
      // 542: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 545: bipush 0
      // 546: swap
      // 547: aastore
      // 548: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8913 ]
      // 54b: lload 2
      // 54c: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 551: goto 573
      // 554: astore 40
      // 556: aload 4
      // 558: lload 19
      // 55a: bipush 1
      // 55b: anewarray 166
      // 55e: dup_x2
      // 55f: dup_x2
      // 560: pop
      // 561: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 564: bipush 0
      // 565: swap
      // 566: aastore
      // 567: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8914 ]
      // 56a: lload 2
      // 56b: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: aload 40
      // 572: athrow
      // 573: aload 0
      // 574: lload 17
      // 576: aload 4
      // 578: bipush 2
      // 579: anewarray 166
      // 57c: dup_x1
      // 57d: swap
      // 57e: bipush 1
      // 57f: swap
      // 580: aastore
      // 581: dup_x2
      // 582: dup_x2
      // 583: pop
      // 584: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 587: bipush 0
      // 588: swap
      // 589: aastore
      // 58a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8915 ]
      // 58d: lload 2
      // 58e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 593: return
   }

   private void _/* $VF was: 8*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast dev/krypton/3h
      // 007: astore 5
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 3
      // 015: aaload
      // 016: checkcast dev/krypton/1C
      // 019: astore 6
      // 01b: dup
      // 01c: bipush 2
      // 01d: aaload
      // 01e: checkcast dev/krypton/0A
      // 021: astore 4
      // 023: pop
      // 024: getstatic dev/krypton/36.a J
      // 027: lload 2
      // 028: lxor
      // 029: lstore 2
      // 02a: lload 2
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8916 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8917 ]
      // 033: land
      // 034: lstore 7
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8918 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8919 ]
      // 03e: land
      // 03f: lstore 9
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8920 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8921 ]
      // 049: land
      // 04a: lstore 11
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8922 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8923 ]
      // 054: land
      // 055: lstore 13
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8924 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8925 ]
      // 05f: land
      // 060: lstore 15
      // 062: dup2
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8926 ]
      // 066: lxor
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8927 ]
      // 06a: land
      // 06b: lstore 17
      // 06d: dup2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8928 ]
      // 071: lxor
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8929 ]
      // 075: land
      // 076: lstore 19
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8930 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8931 ]
      // 080: land
      // 081: lstore 21
      // 083: dup2
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8932 ]
      // 087: lxor
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8933 ]
      // 08b: land
      // 08c: lstore 23
      // 08e: dup2
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8934 ]
      // 092: lxor
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8935 ]
      // 096: land
      // 097: lstore 25
      // 099: dup2
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8936 ]
      // 09d: lxor
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8937 ]
      // 0a1: land
      // 0a2: lstore 27
      // 0a4: dup2
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8938 ]
      // 0a8: lxor
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8939 ]
      // 0ac: land
      // 0ad: lstore 29
      // 0af: dup2
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8940 ]
      // 0b3: lxor
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8941 ]
      // 0b7: land
      // 0b8: lstore 31
      // 0ba: dup2
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8942 ]
      // 0be: lxor
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8943 ]
      // 0c2: land
      // 0c3: lstore 33
      // 0c5: pop2
      // 0c6: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 0c9: astore 42
      // 0cb: aload 0
      // 0cc: aload 4
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8944 ]
      // 0d1: lload 2
      // 0d2: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: lload 25
      // 0d9: dup2_x1
      // 0da: pop2
      // 0db: bipush 2
      // 0dc: anewarray 166
      // 0df: dup_x1
      // 0e0: swap
      // 0e1: bipush 1
      // 0e2: swap
      // 0e3: aastore
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ea: bipush 0
      // 0eb: swap
      // 0ec: aastore
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8945 ]
      // 0f0: lload 2
      // 0f1: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: istore 43
      // 0f8: aload 0
      // 0f9: aload 42
      // 0fb: ifnull 149
      // 0fe: aload 6
      // 100: aload 0
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8946 ]
      // 104: lload 2
      // 105: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: lload 19
      // 10c: dup2_x1
      // 10d: pop2
      // 10e: bipush 0
      // 10f: bipush 4
      // 110: anewarray 166
      // 113: dup_x1
      // 114: swap
      // 115: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 118: bipush 3
      // 119: swap
      // 11a: aastore
      // 11b: dup_x1
      // 11c: swap
      // 11d: bipush 2
      // 11e: swap
      // 11f: aastore
      // 120: dup_x2
      // 121: dup_x2
      // 122: pop
      // 123: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 126: bipush 1
      // 127: swap
      // 128: aastore
      // 129: dup_x1
      // 12a: swap
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8947 ]
      // 131: lload 2
      // 132: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ifeq 19c
      // 13a: goto 141
      // 13d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 140: athrow
      // 141: aload 0
      // 142: goto 149
      // 145: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: aload 0
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8948 ]
      // 14d: lload 2
      // 14e: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: lload 13
      // 155: dup2_x2
      // 156: pop2
      // 157: aload 0
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8949 ]
      // 15b: lload 2
      // 15c: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: bipush 3
      // 162: anewarray 166
      // 165: dup_x2
      // 166: dup_x2
      // 167: pop
      // 168: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16b: bipush 2
      // 16c: swap
      // 16d: aastore
      // 16e: dup_x2
      // 16f: dup_x2
      // 170: pop
      // 171: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 174: bipush 1
      // 175: swap
      // 176: aastore
      // 177: dup_x2
      // 178: dup_x2
      // 179: pop
      // 17a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17d: bipush 0
      // 17e: swap
      // 17f: aastore
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8950 ]
      // 183: lload 2
      // 184: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 42
      // 18b: ifnull 199
      // 18e: ifne 19c
      // 191: goto 198
      // 194: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 197: athrow
      // 198: bipush 1
      // 199: goto 19d
      // 19c: bipush 0
      // 19d: istore 44
      // 19f: new dev/krypton/1C
      // 1a2: dup
      // 1a3: aload 6
      // 1a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8951 ]
      // 1a8: lload 2
      // 1a9: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 6
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8952 ]
      // 1b3: lload 2
      // 1b4: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 674 ]
      // 1bc: dsub
      // 1bd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 675 ]
      // 1c0: ddiv
      // 1c1: dadd
      // 1c2: aload 6
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8953 ]
      // 1c7: lload 2
      // 1c8: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 676 ]
      // 1d0: dadd
      // 1d1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 677 ]
      // 1d4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 678 ]
      // 1d7: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 1da: astore 45
      // 1dc: iload 44
      // 1de: ifeq 1f1
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8954 ]
      // 1e4: lload 2
      // 1e5: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: goto 1fa
      // 1ed: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f0: athrow
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8955 ]
      // 1f4: lload 2
      // 1f5: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: astore 46
      // 1fc: iload 43
      // 1fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8956 ]
      // 201: lload 2
      // 202: lcmp
      // 203: ifle 321
      // 206: aload 42
      // 208: ifnull 321
      // 20b: ifeq 318
      // 20e: goto 215
      // 211: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 214: athrow
      // 215: aload 0
      // 216: aload 42
      // 218: ifnull 263
      // 21b: goto 222
      // 21e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 221: athrow
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8957 ]
      // 225: lload 2
      // 226: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8958 ]
      // 22e: lload 2
      // 22f: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: if_acmpne 318
      // 237: goto 23e
      // 23a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 23d: athrow
      // 23e: aload 0
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8959 ]
      // 242: lload 2
      // 243: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: aload 4
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8960 ]
      // 24d: lload 2
      // 24e: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8961 ]
      // 256: lload 2
      // 257: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: goto 263
      // 25f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 262: athrow
      // 263: checkcast dev/krypton/2l
      // 266: astore 47
      // 268: aload 0
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8962 ]
      // 26c: lload 2
      // 26d: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aload 47
      // 274: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8963 ]
      // 277: lload 2
      // 278: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: aload 47
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8964 ]
      // 282: lload 2
      // 283: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: aload 47
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8965 ]
      // 28d: lload 2
      // 28e: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: iload 44
      // 295: aload 42
      // 297: ifnull 2b1
      // 29a: ifeq 2b4
      // 29d: goto 2a4
      // 2a0: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2a3: athrow
      // 2a4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 996 ]
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8966 ]
      // 2aa: lload 2
      // 2ab: lxor
      // 2ac: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: goto 2c1
      // 2b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 997 ]
      // 2b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8967 ]
      // 2ba: lload 2
      // 2bb: lxor
      // 2bc: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: istore 35
      // 2c3: istore 36
      // 2c5: istore 37
      // 2c7: istore 38
      // 2c9: lload 9
      // 2cb: iload 38
      // 2cd: iload 37
      // 2cf: iload 36
      // 2d1: iload 35
      // 2d3: bipush 5
      // 2d4: anewarray 166
      // 2d7: dup_x1
      // 2d8: swap
      // 2d9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2dc: bipush 4
      // 2dd: swap
      // 2de: aastore
      // 2df: dup_x1
      // 2e0: swap
      // 2e1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2e4: bipush 3
      // 2e5: swap
      // 2e6: aastore
      // 2e7: dup_x1
      // 2e8: swap
      // 2e9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2ec: bipush 2
      // 2ed: swap
      // 2ee: aastore
      // 2ef: dup_x1
      // 2f0: swap
      // 2f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 2f4: bipush 1
      // 2f5: swap
      // 2f6: aastore
      // 2f7: dup_x2
      // 2f8: dup_x2
      // 2f9: pop
      // 2fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2fd: bipush 0
      // 2fe: swap
      // 2ff: aastore
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8968 ]
      // 303: lload 2
      // 304: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: astore 46
      // 30b: lload 2
      // 30c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8969 ]
      // 30f: lcmp
      // 310: ifgt 4ee
      // 313: aload 42
      // 315: ifnonnull 343
      // 318: iload 43
      // 31a: goto 321
      // 31d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 320: athrow
      // 321: aload 42
      // 323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8970 ]
      // 326: lload 2
      // 327: lcmp
      // 328: iflt 4fb
      // 32b: ifnull 4f9
      // 32e: ifeq 343
      // 331: goto 338
      // 334: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 337: athrow
      // 338: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8971 ]
      // 33b: lload 2
      // 33c: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: astore 46
      // 343: aload 5
      // 345: aload 46
      // 347: aload 45
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8972 ]
      // 34c: lload 2
      // 34d: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: aload 45
      // 354: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8973 ]
      // 357: lload 2
      // 358: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: aload 45
      // 35f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8974 ]
      // 362: lload 2
      // 363: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: aload 45
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8975 ]
      // 36d: lload 2
      // 36e: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: lload 27
      // 375: dup2_x2
      // 376: pop2
      // 377: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 679 ]
      // 37a: bipush 7
      // 37c: anewarray 166
      // 37f: dup_x2
      // 380: dup_x2
      // 381: pop
      // 382: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 385: bipush 6
      // 387: swap
      // 388: aastore
      // 389: dup_x2
      // 38a: dup_x2
      // 38b: pop
      // 38c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 38f: bipush 5
      // 390: swap
      // 391: aastore
      // 392: dup_x2
      // 393: dup_x2
      // 394: pop
      // 395: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 398: bipush 4
      // 399: swap
      // 39a: aastore
      // 39b: dup_x2
      // 39c: dup_x2
      // 39d: pop
      // 39e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a1: bipush 3
      // 3a2: swap
      // 3a3: aastore
      // 3a4: dup_x2
      // 3a5: dup_x2
      // 3a6: pop
      // 3a7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3aa: bipush 2
      // 3ab: swap
      // 3ac: aastore
      // 3ad: dup_x2
      // 3ae: dup_x2
      // 3af: pop
      // 3b0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b3: bipush 1
      // 3b4: swap
      // 3b5: aastore
      // 3b6: dup_x1
      // 3b7: swap
      // 3b8: bipush 0
      // 3b9: swap
      // 3ba: aastore
      // 3bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8976 ]
      // 3be: lload 2
      // 3bf: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: aload 0
      // 3c5: aload 5
      // 3c7: aload 4
      // 3c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8977 ]
      // 3cc: lload 2
      // 3cd: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: lload 33
      // 3d4: aload 6
      // 3d6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 680 ]
      // 3d9: aload 0
      // 3da: lload 21
      // 3dc: aload 4
      // 3de: invokedynamic run (Ldev/krypton/36;JLdev/krypton/0A;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/36.5 (JLdev/krypton/0A;)V, ()V ]
      // 3e3: aconst_null
      // 3e4: aload 0
      // 3e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8978 ]
      // 3e8: lload 2
      // 3e9: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: bipush 0
      // 3ef: bipush 9
      // 3f1: anewarray 166
      // 3f4: dup_x1
      // 3f5: swap
      // 3f6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f9: bipush 8
      // 3fb: swap
      // 3fc: aastore
      // 3fd: dup_x1
      // 3fe: swap
      // 3ff: bipush 7
      // 401: swap
      // 402: aastore
      // 403: dup_x1
      // 404: swap
      // 405: bipush 6
      // 407: swap
      // 408: aastore
      // 409: dup_x1
      // 40a: swap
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
      // 417: dup_x1
      // 418: swap
      // 419: bipush 3
      // 41a: swap
      // 41b: aastore
      // 41c: dup_x2
      // 41d: dup_x2
      // 41e: pop
      // 41f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 422: bipush 2
      // 423: swap
      // 424: aastore
      // 425: dup_x1
      // 426: swap
      // 427: bipush 1
      // 428: swap
      // 429: aastore
      // 42a: dup_x1
      // 42b: swap
      // 42c: bipush 0
      // 42d: swap
      // 42e: aastore
      // 42f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8979 ]
      // 432: lload 2
      // 433: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 438: aload 5
      // 43a: aload 0
      // 43b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8980 ]
      // 43e: lload 2
      // 43f: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/7J; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: aload 4
      // 446: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8981 ]
      // 449: lload 2
      // 44a: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: lload 15
      // 451: dup2_x1
      // 452: pop2
      // 453: bipush 2
      // 454: anewarray 166
      // 457: dup_x1
      // 458: swap
      // 459: bipush 1
      // 45a: swap
      // 45b: aastore
      // 45c: dup_x2
      // 45d: dup_x2
      // 45e: pop
      // 45f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 462: bipush 0
      // 463: swap
      // 464: aastore
      // 465: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8982 ]
      // 468: lload 2
      // 469: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: aload 45
      // 470: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8983 ]
      // 473: lload 2
      // 474: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 681 ]
      // 47c: dadd
      // 47d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8984 ]
      // 480: lload 2
      // 481: invokedynamic Ì (DJJ)J bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: l2i
      // 487: aload 45
      // 489: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8985 ]
      // 48c: lload 2
      // 48d: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 492: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 682 ]
      // 495: dadd
      // 496: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8986 ]
      // 499: lload 2
      // 49a: invokedynamic Ì (DJJ)J bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49f: l2i
      // 4a0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 998 ]
      // 4a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8987 ]
      // 4a6: lload 2
      // 4a7: lxor
      // 4a8: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ad: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 170 ]
      // 4b0: lload 31
      // 4b2: bipush 6
      // 4b4: anewarray 166
      // 4b7: dup_x2
      // 4b8: dup_x2
      // 4b9: pop
      // 4ba: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4bd: bipush 5
      // 4be: swap
      // 4bf: aastore
      // 4c0: dup_x1
      // 4c1: swap
      // 4c2: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4c5: bipush 4
      // 4c6: swap
      // 4c7: aastore
      // 4c8: dup_x1
      // 4c9: swap
      // 4ca: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4cd: bipush 3
      // 4ce: swap
      // 4cf: aastore
      // 4d0: dup_x1
      // 4d1: swap
      // 4d2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4d5: bipush 2
      // 4d6: swap
      // 4d7: aastore
      // 4d8: dup_x1
      // 4d9: swap
      // 4da: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 4dd: bipush 1
      // 4de: swap
      // 4df: aastore
      // 4e0: dup_x1
      // 4e1: swap
      // 4e2: bipush 0
      // 4e3: swap
      // 4e4: aastore
      // 4e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8988 ]
      // 4e8: lload 2
      // 4e9: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: aload 4
      // 4f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8989 ]
      // 4f3: lload 2
      // 4f4: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: aload 42
      // 4fb: ifnull 542
      // 4fe: aload 0
      // 4ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8990 ]
      // 502: lload 2
      // 503: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: if_icmpeq 540
      // 50b: goto 512
      // 50e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 511: athrow
      // 512: aload 0
      // 513: aload 5
      // 515: aload 4
      // 517: lload 11
      // 519: bipush 3
      // 51a: anewarray 166
      // 51d: dup_x2
      // 51e: dup_x2
      // 51f: pop
      // 520: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 523: bipush 2
      // 524: swap
      // 525: aastore
      // 526: dup_x1
      // 527: swap
      // 528: bipush 1
      // 529: swap
      // 52a: aastore
      // 52b: dup_x1
      // 52c: swap
      // 52d: bipush 0
      // 52e: swap
      // 52f: aastore
      // 530: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8991 ]
      // 533: lload 2
      // 534: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: goto 540
      // 53c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53f: athrow
      // 540: iload 43
      // 542: ifeq 555
      // 545: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8992 ]
      // 548: lload 2
      // 549: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: goto 55e
      // 551: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 554: athrow
      // 555: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8993 ]
      // 558: lload 2
      // 559: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55e: astore 47
      // 560: aload 45
      // 562: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8994 ]
      // 565: lload 2
      // 566: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 683 ]
      // 56e: dadd
      // 56f: dstore 48
      // 571: aload 0
      // 572: aload 5
      // 574: aload 42
      // 576: lload 2
      // 577: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8995 ]
      // 57a: lcmp
      // 57b: ifge 686
      // 57e: ifnull 61c
      // 581: aload 4
      // 583: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8996 ]
      // 586: lload 2
      // 587: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: lload 7
      // 58e: dup2_x1
      // 58f: pop2
      // 590: new dev/krypton/1C
      // 593: dup
      // 594: aload 6
      // 596: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8997 ]
      // 599: lload 2
      // 59a: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59f: dload 48
      // 5a1: aload 6
      // 5a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8998 ]
      // 5a6: lload 2
      // 5a7: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ac: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 684 ]
      // 5af: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 5b2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 685 ]
      // 5b5: aload 47
      // 5b7: bipush 0
      // 5b8: bipush 7
      // 5ba: anewarray 166
      // 5bd: dup_x1
      // 5be: swap
      // 5bf: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5c2: bipush 6
      // 5c4: swap
      // 5c5: aastore
      // 5c6: dup_x1
      // 5c7: swap
      // 5c8: bipush 5
      // 5c9: swap
      // 5ca: aastore
      // 5cb: dup_x2
      // 5cc: dup_x2
      // 5cd: pop
      // 5ce: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d1: bipush 4
      // 5d2: swap
      // 5d3: aastore
      // 5d4: dup_x1
      // 5d5: swap
      // 5d6: bipush 3
      // 5d7: swap
      // 5d8: aastore
      // 5d9: dup_x1
      // 5da: swap
      // 5db: bipush 2
      // 5dc: swap
      // 5dd: aastore
      // 5de: dup_x2
      // 5df: dup_x2
      // 5e0: pop
      // 5e1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5e4: bipush 1
      // 5e5: swap
      // 5e6: aastore
      // 5e7: dup_x1
      // 5e8: swap
      // 5e9: bipush 0
      // 5ea: swap
      // 5eb: aastore
      // 5ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 8999 ]
      // 5ef: lload 2
      // 5f0: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: lload 2
      // 5f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9000 ]
      // 5f9: lcmp
      // 5fa: ifge 694
      // 5fd: aload 4
      // 5ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9001 ]
      // 602: lload 2
      // 603: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: ifnull 694
      // 60b: goto 612
      // 60e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 611: athrow
      // 612: aload 0
      // 613: aload 5
      // 615: goto 61c
      // 618: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 61b: athrow
      // 61c: aload 4
      // 61e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9002 ]
      // 621: lload 2
      // 622: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: lload 7
      // 629: dup2_x1
      // 62a: pop2
      // 62b: new dev/krypton/1C
      // 62e: dup
      // 62f: aload 6
      // 631: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9003 ]
      // 634: lload 2
      // 635: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63a: dload 48
      // 63c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 686 ]
      // 63f: dadd
      // 640: aload 6
      // 642: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9004 ]
      // 645: lload 2
      // 646: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 687 ]
      // 64e: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 651: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 688 ]
      // 654: aload 47
      // 656: bipush 0
      // 657: bipush 7
      // 659: anewarray 166
      // 65c: dup_x1
      // 65d: swap
      // 65e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 661: bipush 6
      // 663: swap
      // 664: aastore
      // 665: dup_x1
      // 666: swap
      // 667: bipush 5
      // 668: swap
      // 669: aastore
      // 66a: dup_x2
      // 66b: dup_x2
      // 66c: pop
      // 66d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 670: bipush 4
      // 671: swap
      // 672: aastore
      // 673: dup_x1
      // 674: swap
      // 675: bipush 3
      // 676: swap
      // 677: aastore
      // 678: dup_x1
      // 679: swap
      // 67a: bipush 2
      // 67b: swap
      // 67c: aastore
      // 67d: dup_x2
      // 67e: dup_x2
      // 67f: pop
      // 680: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 683: bipush 1
      // 684: swap
      // 685: aastore
      // 686: dup_x1
      // 687: swap
      // 688: bipush 0
      // 689: swap
      // 68a: aastore
      // 68b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9005 ]
      // 68e: lload 2
      // 68f: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 694: iload 43
      // 696: ifne 69e
      // 699: return
      // 69a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 69d: athrow
      // 69e: aload 45
      // 6a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9006 ]
      // 6a3: lload 2
      // 6a4: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 689 ]
      // 6ac: dsub
      // 6ad: dstore 50
      // 6af: aload 45
      // 6b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9007 ]
      // 6b4: lload 2
      // 6b5: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 690 ]
      // 6bd: dadd
      // 6be: dstore 52
      // 6c0: aload 5
      // 6c2: aload 42
      // 6c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9008 ]
      // 6c7: lload 2
      // 6c8: lcmp
      // 6c9: iflt 96f
      // 6cc: ifnull 915
      // 6cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9009 ]
      // 6d2: lload 2
      // 6d3: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: dload 50
      // 6da: lload 23
      // 6dc: dload 52
      // 6de: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 691 ]
      // 6e1: bipush 5
      // 6e2: anewarray 166
      // 6e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9010 ]
      // 6e8: lload 2
      // 6e9: lcmp
      // 6ea: ifle 8da
      // 6ed: dup_x2
      // 6ee: dup_x2
      // 6ef: pop
      // 6f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6f3: bipush 4
      // 6f4: swap
      // 6f5: aastore
      // 6f6: dup_x2
      // 6f7: dup_x2
      // 6f8: pop
      // 6f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6fc: bipush 3
      // 6fd: swap
      // 6fe: aastore
      // 6ff: dup_x2
      // 700: dup_x2
      // 701: pop
      // 702: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 705: bipush 2
      // 706: swap
      // 707: aastore
      // 708: dup_x2
      // 709: dup_x2
      // 70a: pop
      // 70b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 70e: bipush 1
      // 70f: swap
      // 710: aastore
      // 711: dup_x1
      // 712: swap
      // 713: bipush 0
      // 714: swap
      // 715: aastore
      // 716: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9011 ]
      // 719: lload 2
      // 71a: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71f: aload 0
      // 720: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9012 ]
      // 723: lload 2
      // 724: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 729: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9013 ]
      // 72c: lload 2
      // 72d: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 732: if_acmpne 8c2
      // 735: goto 73c
      // 738: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 73b: athrow
      // 73c: aload 0
      // 73d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9014 ]
      // 740: lload 2
      // 741: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 746: aload 4
      // 748: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9015 ]
      // 74b: lload 2
      // 74c: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 751: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9016 ]
      // 754: lload 2
      // 755: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75a: checkcast dev/krypton/2l
      // 75d: astore 54
      // 75f: lload 2
      // 760: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9017 ]
      // 763: lcmp
      // 764: ifge 90c
      // 767: aload 42
      // 769: aload 5
      // 76b: aload 0
      // 76c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9018 ]
      // 76f: lload 2
      // 770: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 775: aload 54
      // 777: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9019 ]
      // 77a: lload 2
      // 77b: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 780: lload 9
      // 782: dup2_x1
      // 783: pop2
      // 784: aload 54
      // 786: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9020 ]
      // 789: lload 2
      // 78a: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78f: aload 54
      // 791: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9021 ]
      // 794: lload 2
      // 795: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 999 ]
      // 79d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9022 ]
      // 7a0: lload 2
      // 7a1: lxor
      // 7a2: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a7: bipush 5
      // 7a8: anewarray 166
      // 7ab: dup_x1
      // 7ac: swap
      // 7ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b0: bipush 4
      // 7b1: swap
      // 7b2: aastore
      // 7b3: dup_x1
      // 7b4: swap
      // 7b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7b8: bipush 3
      // 7b9: swap
      // 7ba: aastore
      // 7bb: dup_x1
      // 7bc: swap
      // 7bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7c0: bipush 2
      // 7c1: swap
      // 7c2: aastore
      // 7c3: dup_x1
      // 7c4: swap
      // 7c5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7c8: bipush 1
      // 7c9: swap
      // 7ca: aastore
      // 7cb: dup_x2
      // 7cc: dup_x2
      // 7cd: pop
      // 7ce: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7d1: bipush 0
      // 7d2: swap
      // 7d3: aastore
      // 7d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9023 ]
      // 7d7: lload 2
      // 7d8: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7dd: dload 50
      // 7df: lload 23
      // 7e1: dload 52
      // 7e3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 692 ]
      // 7e6: bipush 5
      // 7e7: anewarray 166
      // 7ea: dup_x2
      // 7eb: dup_x2
      // 7ec: pop
      // 7ed: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7f0: bipush 4
      // 7f1: swap
      // 7f2: aastore
      // 7f3: dup_x2
      // 7f4: dup_x2
      // 7f5: pop
      // 7f6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7f9: bipush 3
      // 7fa: swap
      // 7fb: aastore
      // 7fc: dup_x2
      // 7fd: dup_x2
      // 7fe: pop
      // 7ff: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 802: bipush 2
      // 803: swap
      // 804: aastore
      // 805: dup_x2
      // 806: dup_x2
      // 807: pop
      // 808: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 80b: bipush 1
      // 80c: swap
      // 80d: aastore
      // 80e: dup_x1
      // 80f: swap
      // 810: bipush 0
      // 811: swap
      // 812: aastore
      // 813: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9024 ]
      // 816: lload 2
      // 817: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81c: aload 0
      // 81d: aload 5
      // 81f: aload 4
      // 821: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9025 ]
      // 824: lload 2
      // 825: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82a: new dev/krypton/1C
      // 82d: dup
      // 82e: dload 50
      // 830: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 693 ]
      // 833: dsub
      // 834: dload 52
      // 836: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 694 ]
      // 839: dsub
      // 83a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 695 ]
      // 83d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 696 ]
      // 840: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 843: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 697 ]
      // 846: aload 0
      // 847: lload 29
      // 849: aload 4
      // 84b: invokedynamic run (Ldev/krypton/36;JLdev/krypton/0A;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/36.0 (JLdev/krypton/0A;)V, ()V ]
      // 850: aconst_null
      // 851: aload 0
      // 852: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9026 ]
      // 855: lload 2
      // 856: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85b: bipush 0
      // 85c: istore 35
      // 85e: astore 36
      // 860: astore 37
      // 862: astore 38
      // 864: dstore 39
      // 866: astore 41
      // 868: lload 33
      // 86a: aload 41
      // 86c: dload 39
      // 86e: aload 38
      // 870: aload 37
      // 872: aload 36
      // 874: iload 35
      // 876: bipush 9
      // 878: anewarray 166
      // 87b: dup_x1
      // 87c: swap
      // 87d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 880: bipush 8
      // 882: swap
      // 883: aastore
      // 884: dup_x1
      // 885: swap
      // 886: bipush 7
      // 888: swap
      // 889: aastore
      // 88a: dup_x1
      // 88b: swap
      // 88c: bipush 6
      // 88e: swap
      // 88f: aastore
      // 890: dup_x1
      // 891: swap
      // 892: bipush 5
      // 893: swap
      // 894: aastore
      // 895: dup_x2
      // 896: dup_x2
      // 897: pop
      // 898: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 89b: bipush 4
      // 89c: swap
      // 89d: aastore
      // 89e: dup_x1
      // 89f: swap
      // 8a0: bipush 3
      // 8a1: swap
      // 8a2: aastore
      // 8a3: dup_x2
      // 8a4: dup_x2
      // 8a5: pop
      // 8a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8a9: bipush 2
      // 8aa: swap
      // 8ab: aastore
      // 8ac: dup_x1
      // 8ad: swap
      // 8ae: bipush 1
      // 8af: swap
      // 8b0: aastore
      // 8b1: dup_x1
      // 8b2: swap
      // 8b3: bipush 0
      // 8b4: swap
      // 8b5: aastore
      // 8b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9027 ]
      // 8b9: lload 2
      // 8ba: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bf: ifnonnull 978
      // 8c2: aload 5
      // 8c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9028 ]
      // 8c7: lload 2
      // 8c8: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8cd: dload 50
      // 8cf: lload 23
      // 8d1: dload 52
      // 8d3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 698 ]
      // 8d6: bipush 5
      // 8d7: anewarray 166
      // 8da: dup_x2
      // 8db: dup_x2
      // 8dc: pop
      // 8dd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8e0: bipush 4
      // 8e1: swap
      // 8e2: aastore
      // 8e3: dup_x2
      // 8e4: dup_x2
      // 8e5: pop
      // 8e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8e9: bipush 3
      // 8ea: swap
      // 8eb: aastore
      // 8ec: dup_x2
      // 8ed: dup_x2
      // 8ee: pop
      // 8ef: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8f2: bipush 2
      // 8f3: swap
      // 8f4: aastore
      // 8f5: dup_x2
      // 8f6: dup_x2
      // 8f7: pop
      // 8f8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8fb: bipush 1
      // 8fc: swap
      // 8fd: aastore
      // 8fe: dup_x1
      // 8ff: swap
      // 900: bipush 0
      // 901: swap
      // 902: aastore
      // 903: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9029 ]
      // 906: lload 2
      // 907: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90c: aload 5
      // 90e: goto 915
      // 911: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 914: athrow
      // 915: lload 17
      // 917: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1000 ]
      // 91a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9030 ]
      // 91d: lload 2
      // 91e: lxor
      // 91f: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 924: dload 50
      // 926: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 699 ]
      // 929: dsub
      // 92a: dload 52
      // 92c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 700 ]
      // 92f: dsub
      // 930: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 701 ]
      // 933: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9031 ]
      // 936: lload 2
      // 937: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93c: bipush 6
      // 93e: anewarray 166
      // 941: dup_x1
      // 942: swap
      // 943: bipush 5
      // 944: swap
      // 945: aastore
      // 946: dup_x2
      // 947: dup_x2
      // 948: pop
      // 949: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 94c: bipush 4
      // 94d: swap
      // 94e: aastore
      // 94f: dup_x2
      // 950: dup_x2
      // 951: pop
      // 952: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 955: bipush 3
      // 956: swap
      // 957: aastore
      // 958: dup_x2
      // 959: dup_x2
      // 95a: pop
      // 95b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 95e: bipush 2
      // 95f: swap
      // 960: aastore
      // 961: dup_x1
      // 962: swap
      // 963: bipush 1
      // 964: swap
      // 965: aastore
      // 966: dup_x2
      // 967: dup_x2
      // 968: pop
      // 969: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96c: bipush 0
      // 96d: swap
      // 96e: aastore
      // 96f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9032 ]
      // 972: lload 2
      // 973: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 978: return
   }

   private void _4/* $VF was: 74*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast dev/krypton/3h
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/36.a J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9033 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9034 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9035 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9036 ]
      // 02e: land
      // 02f: lstore 7
      // 031: pop2
      // 032: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 035: astore 9
      // 037: aload 0
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9037 ]
      // 03b: lload 2
      // 03c: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: lload 7
      // 043: bipush 1
      // 044: anewarray 166
      // 047: dup_x2
      // 048: dup_x2
      // 049: pop
      // 04a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04d: bipush 0
      // 04e: swap
      // 04f: aastore
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9038 ]
      // 053: lload 2
      // 054: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9039 ]
      // 05c: lload 2
      // 05d: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: astore 10
      // 064: aload 10
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9040 ]
      // 069: lload 2
      // 06a: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: aload 9
      // 071: ifnull 148
      // 074: ifne 123
      // 077: goto 07e
      // 07a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07d: athrow
      // 07e: aload 0
      // 07f: aload 4
      // 081: aload 0
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9041 ]
      // 085: lload 2
      // 086: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: lload 5
      // 08d: dup2_x1
      // 08e: pop2
      // 08f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1001 ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9042 ]
      // 095: lload 2
      // 096: lxor
      // 097: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: new java/lang/StringBuilder
      // 09f: dup
      // 0a0: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1002 ]
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9043 ]
      // 0a9: lload 2
      // 0aa: lxor
      // 0ab: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9044 ]
      // 0b3: lload 2
      // 0b4: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 10
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9045 ]
      // 0be: lload 2
      // 0bf: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 5998 ]
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9046 ]
      // 0ca: lload 2
      // 0cb: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9047 ]
      // 0d3: lload 2
      // 0d4: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1003 ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9048 ]
      // 0df: lload 2
      // 0e0: lxor
      // 0e1: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: bipush 6
      // 0e8: anewarray 166
      // 0eb: dup_x1
      // 0ec: swap
      // 0ed: bipush 5
      // 0ee: swap
      // 0ef: aastore
      // 0f0: dup_x1
      // 0f1: swap
      // 0f2: bipush 4
      // 0f3: swap
      // 0f4: aastore
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 3
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x1
      // 0fb: swap
      // 0fc: bipush 2
      // 0fd: swap
      // 0fe: aastore
      // 0ff: dup_x2
      // 100: dup_x2
      // 101: pop
      // 102: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 105: bipush 1
      // 106: swap
      // 107: aastore
      // 108: dup_x1
      // 109: swap
      // 10a: bipush 0
      // 10b: swap
      // 10c: aastore
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9049 ]
      // 110: lload 2
      // 111: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: pop2
      // 117: aload 9
      // 119: ifnonnull 225
      // 11c: goto 123
      // 11f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 122: athrow
      // 123: aload 0
      // 124: aload 9
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9050 ]
      // 129: lload 2
      // 12a: lcmp
      // 12b: ifle 21b
      // 12e: ifnull 1c9
      // 131: goto 138
      // 134: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 137: athrow
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9051 ]
      // 13b: lload 2
      // 13c: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: goto 148
      // 144: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 147: athrow
      // 148: bipush 1
      // 149: if_icmpne 1c1
      // 14c: aload 0
      // 14d: aload 4
      // 14f: aload 0
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9052 ]
      // 153: lload 2
      // 154: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: lload 5
      // 15b: dup2_x1
      // 15c: pop2
      // 15d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1004 ]
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9053 ]
      // 163: lload 2
      // 164: lxor
      // 165: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1005 ]
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9054 ]
      // 170: lload 2
      // 171: lxor
      // 172: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1006 ]
      // 17a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9055 ]
      // 17d: lload 2
      // 17e: lxor
      // 17f: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: bipush 6
      // 186: anewarray 166
      // 189: dup_x1
      // 18a: swap
      // 18b: bipush 5
      // 18c: swap
      // 18d: aastore
      // 18e: dup_x1
      // 18f: swap
      // 190: bipush 4
      // 191: swap
      // 192: aastore
      // 193: dup_x1
      // 194: swap
      // 195: bipush 3
      // 196: swap
      // 197: aastore
      // 198: dup_x1
      // 199: swap
      // 19a: bipush 2
      // 19b: swap
      // 19c: aastore
      // 19d: dup_x2
      // 19e: dup_x2
      // 19f: pop
      // 1a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1a3: bipush 1
      // 1a4: swap
      // 1a5: aastore
      // 1a6: dup_x1
      // 1a7: swap
      // 1a8: bipush 0
      // 1a9: swap
      // 1aa: aastore
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9056 ]
      // 1ae: lload 2
      // 1af: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: pop2
      // 1b5: aload 9
      // 1b7: ifnonnull 225
      // 1ba: goto 1c1
      // 1bd: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c0: athrow
      // 1c1: aload 0
      // 1c2: goto 1c9
      // 1c5: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: aload 4
      // 1cb: aload 0
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9057 ]
      // 1cf: lload 2
      // 1d0: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: lload 5
      // 1d7: dup2_x1
      // 1d8: pop2
      // 1d9: aconst_null
      // 1da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1007 ]
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9058 ]
      // 1e0: lload 2
      // 1e1: lxor
      // 1e2: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1008 ]
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9059 ]
      // 1ed: lload 2
      // 1ee: lxor
      // 1ef: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: bipush 6
      // 1f6: anewarray 166
      // 1f9: dup_x1
      // 1fa: swap
      // 1fb: bipush 5
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x1
      // 1ff: swap
      // 200: bipush 4
      // 201: swap
      // 202: aastore
      // 203: dup_x1
      // 204: swap
      // 205: bipush 3
      // 206: swap
      // 207: aastore
      // 208: dup_x1
      // 209: swap
      // 20a: bipush 2
      // 20b: swap
      // 20c: aastore
      // 20d: dup_x2
      // 20e: dup_x2
      // 20f: pop
      // 210: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 213: bipush 1
      // 214: swap
      // 215: aastore
      // 216: dup_x1
      // 217: swap
      // 218: bipush 0
      // 219: swap
      // 21a: aastore
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9060 ]
      // 21e: lload 2
      // 21f: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: pop2
      // 225: return
   }

   private void _/* $VF was: 3*/(Object[] param1) {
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
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast dev/krypton/3h
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/36.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9061 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9062 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9063 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9064 ]
      // 02d: land
      // 02e: dup2
      // 02f: bipush 56
      // 031: lushr
      // 032: l2i
      // 033: istore 7
      // 035: dup2
      // 036: bipush 8
      // 038: lshl
      // 039: bipush 8
      // 03b: lushr
      // 03c: lstore 8
      // 03e: pop2
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9065 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9066 ]
      // 047: land
      // 048: lstore 10
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9067 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9068 ]
      // 052: land
      // 053: lstore 12
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9069 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9070 ]
      // 05d: land
      // 05e: lstore 14
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9071 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9072 ]
      // 068: land
      // 069: lstore 16
      // 06b: dup2
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9073 ]
      // 06f: lxor
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9074 ]
      // 073: land
      // 074: lstore 18
      // 076: pop2
      // 077: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 07a: astore 20
      // 07c: aload 0
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9075 ]
      // 080: lload 3
      // 081: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: aload 20
      // 088: ifnull 0a8
      // 08b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 702 ]
      // 08e: dcmpg
      // 08f: ifgt 09e
      // 092: goto 099
      // 095: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 098: athrow
      // 099: return
      // 09a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09d: athrow
      // 09e: aload 0
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9076 ]
      // 0a2: lload 3
      // 0a3: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 703 ]
      // 0ab: dcmpl
      // 0ac: aload 20
      // 0ae: ifnull 14a
      // 0b1: ifge 149
      // 0b4: goto 0bb
      // 0b7: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9077 ]
      // 0bf: lload 3
      // 0c0: lcmp
      // 0c1: ifle 0fa
      // 0c4: aload 20
      // 0c6: ifnull 0fa
      // 0c9: goto 0d0
      // 0cc: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cf: athrow
      // 0d0: lload 12
      // 0d2: bipush 1
      // 0d3: anewarray 166
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dc: bipush 0
      // 0dd: swap
      // 0de: aastore
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9078 ]
      // 0e2: lload 3
      // 0e3: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ifne 14d
      // 0eb: goto 0f2
      // 0ee: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f1: athrow
      // 0f2: aload 0
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9079 ]
      // 0fe: lload 3
      // 0ff: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: lload 10
      // 106: dup2_x2
      // 107: pop2
      // 108: aload 0
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9080 ]
      // 10c: lload 3
      // 10d: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: bipush 3
      // 113: anewarray 166
      // 116: dup_x2
      // 117: dup_x2
      // 118: pop
      // 119: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11c: bipush 2
      // 11d: swap
      // 11e: aastore
      // 11f: dup_x2
      // 120: dup_x2
      // 121: pop
      // 122: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 125: bipush 1
      // 126: swap
      // 127: aastore
      // 128: dup_x2
      // 129: dup_x2
      // 12a: pop
      // 12b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12e: bipush 0
      // 12f: swap
      // 130: aastore
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9081 ]
      // 134: lload 3
      // 135: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 20
      // 13c: ifnull 14a
      // 13f: ifeq 14d
      // 142: goto 149
      // 145: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: bipush 1
      // 14a: goto 14e
      // 14d: bipush 0
      // 14e: istore 21
      // 150: aload 0
      // 151: aload 0
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9082 ]
      // 155: lload 3
      // 156: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: iload 21
      // 15d: ifeq 16a
      // 160: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 704 ]
      // 163: goto 16d
      // 166: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 169: athrow
      // 16a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 705 ]
      // 16d: lload 14
      // 16f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 706 ]
      // 172: bipush 4
      // 173: anewarray 166
      // 176: dup_x2
      // 177: dup_x2
      // 178: pop
      // 179: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 17c: bipush 3
      // 17d: swap
      // 17e: aastore
      // 17f: dup_x2
      // 180: dup_x2
      // 181: pop
      // 182: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 185: bipush 2
      // 186: swap
      // 187: aastore
      // 188: dup_x2
      // 189: dup_x2
      // 18a: pop
      // 18b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 18e: bipush 1
      // 18f: swap
      // 190: aastore
      // 191: dup_x2
      // 192: dup_x2
      // 193: pop
      // 194: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 197: bipush 0
      // 198: swap
      // 199: aastore
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9083 ]
      // 19d: lload 3
      // 19e: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9084 ]
      // 1a6: lload 3
      // 1a7: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: aload 0
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9085 ]
      // 1b0: lload 3
      // 1b1: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 707 ]
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9086 ]
      // 1bc: lload 3
      // 1bd: invokedynamic Ì (JJ)J bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: aload 0
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9087 ]
      // 1c6: lload 3
      // 1c7: invokedynamic ü (Ljava/lang/Object;JJ)J bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: lsub
      // 1cd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1009 ]
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9088 ]
      // 1d3: lload 3
      // 1d4: lxor
      // 1d5: invokedynamic n (IJ)J bsm=dev/krypton/36.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: lsub
      // 1db: l2d
      // 1dc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 708 ]
      // 1df: ddiv
      // 1e0: lload 18
      // 1e2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 709 ]
      // 1e5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 710 ]
      // 1e8: bipush 4
      // 1e9: anewarray 166
      // 1ec: dup_x2
      // 1ed: dup_x2
      // 1ee: pop
      // 1ef: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1f2: bipush 3
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x2
      // 1f6: dup_x2
      // 1f7: pop
      // 1f8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1fb: bipush 2
      // 1fc: swap
      // 1fd: aastore
      // 1fe: dup_x2
      // 1ff: dup_x2
      // 200: pop
      // 201: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 204: bipush 1
      // 205: swap
      // 206: aastore
      // 207: dup_x2
      // 208: dup_x2
      // 209: pop
      // 20a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 20d: bipush 0
      // 20e: swap
      // 20f: aastore
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9089 ]
      // 213: lload 3
      // 214: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: dsub
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9090 ]
      // 21d: lload 3
      // 21e: invokedynamic Ì (DDJJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: dstore 22
      // 225: dload 22
      // 227: aload 20
      // 229: ifnull 263
      // 22c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 711 ]
      // 22f: dcmpg
      // 230: ifgt 23f
      // 233: goto 23a
      // 236: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 239: athrow
      // 23a: return
      // 23b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 23e: athrow
      // 23f: aload 0
      // 240: iload 7
      // 242: i2b
      // 243: lload 8
      // 245: bipush 2
      // 246: anewarray 166
      // 249: dup_x2
      // 24a: dup_x2
      // 24b: pop
      // 24c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 24f: bipush 1
      // 250: swap
      // 251: aastore
      // 252: dup_x1
      // 253: swap
      // 254: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 257: bipush 0
      // 258: swap
      // 259: aastore
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9091 ]
      // 25d: lload 3
      // 25e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: dstore 24
      // 265: aload 0
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9092 ]
      // 269: lload 3
      // 26a: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9093 ]
      // 272: lload 3
      // 273: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: aload 0
      // 279: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9094 ]
      // 27c: lload 3
      // 27d: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: aload 0
      // 283: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9095 ]
      // 286: lload 3
      // 287: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: ddiv
      // 28d: aload 0
      // 28e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9096 ]
      // 291: lload 3
      // 292: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9097 ]
      // 29a: lload 3
      // 29b: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a0: dload 24
      // 2a2: dsub
      // 2a3: dmul
      // 2a4: dadd
      // 2a5: dstore 26
      // 2a7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 712 ]
      // 2aa: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 713 ]
      // 2ad: aload 0
      // 2ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9098 ]
      // 2b1: lload 3
      // 2b2: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: dmul
      // 2b8: dadd
      // 2b9: dstore 28
      // 2bb: aload 0
      // 2bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9099 ]
      // 2bf: lload 3
      // 2c0: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9100 ]
      // 2c8: lload 3
      // 2c9: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 714 ]
      // 2d1: dsub
      // 2d2: dstore 30
      // 2d4: aload 0
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9101 ]
      // 2d8: lload 3
      // 2d9: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: lload 5
      // 2e0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1010 ]
      // 2e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9102 ]
      // 2e6: lload 3
      // 2e7: lxor
      // 2e8: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1011 ]
      // 2f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9103 ]
      // 2f3: lload 3
      // 2f4: lxor
      // 2f5: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1012 ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9104 ]
      // 300: lload 3
      // 301: lxor
      // 302: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 715 ]
      // 30a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 716 ]
      // 30d: aload 0
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9105 ]
      // 311: lload 3
      // 312: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: dmul
      // 318: dadd
      // 319: dload 22
      // 31b: dmul
      // 31c: d2i
      // 31d: bipush 5
      // 31e: anewarray 166
      // 321: dup_x1
      // 322: swap
      // 323: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 326: bipush 4
      // 327: swap
      // 328: aastore
      // 329: dup_x1
      // 32a: swap
      // 32b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 32e: bipush 3
      // 32f: swap
      // 330: aastore
      // 331: dup_x1
      // 332: swap
      // 333: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 336: bipush 2
      // 337: swap
      // 338: aastore
      // 339: dup_x1
      // 33a: swap
      // 33b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 33e: bipush 1
      // 33f: swap
      // 340: aastore
      // 341: dup_x2
      // 342: dup_x2
      // 343: pop
      // 344: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 347: bipush 0
      // 348: swap
      // 349: aastore
      // 34a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9106 ]
      // 34d: lload 3
      // 34e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: pop
      // 354: aload 2
      // 355: aload 0
      // 356: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9107 ]
      // 359: lload 3
      // 35a: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: dload 30
      // 361: dload 28
      // 363: dsub
      // 364: dload 26
      // 366: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 717 ]
      // 369: dadd
      // 36a: dload 30
      // 36c: dload 26
      // 36e: dload 24
      // 370: dadd
      // 371: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 718 ]
      // 374: dsub
      // 375: lload 16
      // 377: dup2_x2
      // 378: pop2
      // 379: dload 28
      // 37b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 719 ]
      // 37e: ddiv
      // 37f: bipush 7
      // 381: anewarray 166
      // 384: dup_x2
      // 385: dup_x2
      // 386: pop
      // 387: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 38a: bipush 6
      // 38c: swap
      // 38d: aastore
      // 38e: dup_x2
      // 38f: dup_x2
      // 390: pop
      // 391: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 394: bipush 5
      // 395: swap
      // 396: aastore
      // 397: dup_x2
      // 398: dup_x2
      // 399: pop
      // 39a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39d: bipush 4
      // 39e: swap
      // 39f: aastore
      // 3a0: dup_x2
      // 3a1: dup_x2
      // 3a2: pop
      // 3a3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a6: bipush 3
      // 3a7: swap
      // 3a8: aastore
      // 3a9: dup_x2
      // 3aa: dup_x2
      // 3ab: pop
      // 3ac: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3af: bipush 2
      // 3b0: swap
      // 3b1: aastore
      // 3b2: dup_x2
      // 3b3: dup_x2
      // 3b4: pop
      // 3b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b8: bipush 1
      // 3b9: swap
      // 3ba: aastore
      // 3bb: dup_x1
      // 3bc: swap
      // 3bd: bipush 0
      // 3be: swap
      // 3bf: aastore
      // 3c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9108 ]
      // 3c3: lload 3
      // 3c4: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: return
   }

   private void _/* $VF was: 4*/(Object[] param1) {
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
      // 00b: dup
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 5
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast dev/krypton/3h
      // 01c: astore 2
      // 01d: pop
      // 01e: getstatic dev/krypton/36.a J
      // 021: lload 3
      // 022: lxor
      // 023: lstore 3
      // 024: lload 3
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9109 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9110 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9111 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9112 ]
      // 038: land
      // 039: lstore 9
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9113 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9114 ]
      // 043: land
      // 044: lstore 11
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9115 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9116 ]
      // 04e: land
      // 04f: lstore 13
      // 051: dup2
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9117 ]
      // 055: lxor
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9118 ]
      // 059: land
      // 05a: lstore 15
      // 05c: dup2
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9119 ]
      // 060: lxor
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9120 ]
      // 064: land
      // 065: lstore 17
      // 067: dup2
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9121 ]
      // 06b: lxor
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9122 ]
      // 06f: land
      // 070: lstore 19
      // 072: dup2
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9123 ]
      // 076: lxor
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9124 ]
      // 07a: land
      // 07b: lstore 21
      // 07d: dup2
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9125 ]
      // 081: lxor
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9126 ]
      // 085: land
      // 086: lstore 23
      // 088: pop2
      // 089: aload 2
      // 08a: aload 0
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9127 ]
      // 08e: lload 3
      // 08f: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9128 ]
      // 097: lload 3
      // 098: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: dload 5
      // 09f: aload 0
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9129 ]
      // 0a3: lload 3
      // 0a4: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9130 ]
      // 0ac: lload 3
      // 0ad: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: dload 5
      // 0b4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 720 ]
      // 0b7: dadd
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9131 ]
      // 0bb: lload 3
      // 0bc: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: lload 11
      // 0c3: bipush 6
      // 0c5: anewarray 166
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ce: bipush 5
      // 0cf: swap
      // 0d0: aastore
      // 0d1: dup_x1
      // 0d2: swap
      // 0d3: bipush 4
      // 0d4: swap
      // 0d5: aastore
      // 0d6: dup_x2
      // 0d7: dup_x2
      // 0d8: pop
      // 0d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0dc: bipush 3
      // 0dd: swap
      // 0de: aastore
      // 0df: dup_x2
      // 0e0: dup_x2
      // 0e1: pop
      // 0e2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e5: bipush 2
      // 0e6: swap
      // 0e7: aastore
      // 0e8: dup_x2
      // 0e9: dup_x2
      // 0ea: pop
      // 0eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ee: bipush 1
      // 0ef: swap
      // 0f0: aastore
      // 0f1: dup_x2
      // 0f2: dup_x2
      // 0f3: pop
      // 0f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f7: bipush 0
      // 0f8: swap
      // 0f9: aastore
      // 0fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9132 ]
      // 0fd: lload 3
      // 0fe: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 106: dload 5
      // 108: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 721 ]
      // 10b: dadd
      // 10c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 722 ]
      // 10f: dadd
      // 110: dstore 26
      // 112: astore 25
      // 114: aload 0
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9133 ]
      // 118: lload 3
      // 119: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9134 ]
      // 121: lload 3
      // 122: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: if_acmpne 132
      // 12a: bipush 1
      // 12b: goto 133
      // 12e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 131: athrow
      // 132: bipush 0
      // 133: istore 28
      // 135: iload 28
      // 137: lload 3
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9135 ]
      // 13b: lcmp
      // 13c: ifge 182
      // 13f: aload 25
      // 141: ifnull 182
      // 144: ifeq 178
      // 147: goto 14e
      // 14a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14d: athrow
      // 14e: aload 0
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9136 ]
      // 152: lload 3
      // 153: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aload 0
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9137 ]
      // 15c: lload 3
      // 15d: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: if_acmpeq 174
      // 165: goto 16c
      // 168: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16b: athrow
      // 16c: bipush 1
      // 16d: goto 196
      // 170: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 173: athrow
      // 174: bipush 0
      // 175: goto 196
      // 178: aload 0
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9138 ]
      // 17c: lload 3
      // 17d: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 25
      // 184: ifnull 192
      // 187: ifle 195
      // 18a: goto 191
      // 18d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 190: athrow
      // 191: bipush 1
      // 192: goto 196
      // 195: bipush 0
      // 196: istore 29
      // 198: aload 0
      // 199: aload 2
      // 19a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1013 ]
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9139 ]
      // 1a0: lload 3
      // 1a1: lxor
      // 1a2: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: iload 28
      // 1a9: lload 3
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9140 ]
      // 1ad: lcmp
      // 1ae: ifgt 1cb
      // 1b1: ifeq 1c8
      // 1b4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1014 ]
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9141 ]
      // 1ba: lload 3
      // 1bb: lxor
      // 1bc: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: goto 1d5
      // 1c4: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c7: athrow
      // 1c8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1015 ]
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9142 ]
      // 1ce: lload 3
      // 1cf: lxor
      // 1d0: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: aload 0
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9143 ]
      // 1d9: lload 3
      // 1da: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9144 ]
      // 1e2: lload 3
      // 1e3: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 723 ]
      // 1eb: dadd
      // 1ec: dload 26
      // 1ee: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 724 ]
      // 1f1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 725 ]
      // 1f4: bipush 0
      // 1f5: bipush 0
      // 1f6: iload 29
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9145 ]
      // 1fb: lload 3
      // 1fc: lcmp
      // 1fd: iflt 221
      // 200: aload 25
      // 202: ifnull 221
      // 205: ifne 21f
      // 208: goto 20f
      // 20b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 20e: athrow
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9146 ]
      // 212: lload 3
      // 213: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: goto 23d
      // 21b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21e: athrow
      // 21f: iload 28
      // 221: ifeq 234
      // 224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9147 ]
      // 227: lload 3
      // 228: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: goto 23d
      // 230: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 233: athrow
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9148 ]
      // 237: lload 3
      // 238: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: iload 29
      // 23f: ifeq 251
      // 242: aload 0
      // 243: lload 13
      // 245: invokedynamic run (Ldev/krypton/36;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/36.5 (J)V, ()V ]
      // 24a: goto 252
      // 24d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 250: athrow
      // 251: aconst_null
      // 252: lload 21
      // 254: dup2_x1
      // 255: pop2
      // 256: bipush 12
      // 258: anewarray 166
      // 25b: dup_x1
      // 25c: swap
      // 25d: bipush 11
      // 25f: swap
      // 260: aastore
      // 261: dup_x2
      // 262: dup_x2
      // 263: pop
      // 264: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 267: bipush 10
      // 269: swap
      // 26a: aastore
      // 26b: dup_x1
      // 26c: swap
      // 26d: bipush 9
      // 26f: swap
      // 270: aastore
      // 271: dup_x1
      // 272: swap
      // 273: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 276: bipush 8
      // 278: swap
      // 279: aastore
      // 27a: dup_x1
      // 27b: swap
      // 27c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27f: bipush 7
      // 281: swap
      // 282: aastore
      // 283: dup_x2
      // 284: dup_x2
      // 285: pop
      // 286: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 289: bipush 6
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x2
      // 28e: dup_x2
      // 28f: pop
      // 290: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 293: bipush 5
      // 294: swap
      // 295: aastore
      // 296: dup_x2
      // 297: dup_x2
      // 298: pop
      // 299: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29c: bipush 4
      // 29d: swap
      // 29e: aastore
      // 29f: dup_x2
      // 2a0: dup_x2
      // 2a1: pop
      // 2a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a5: bipush 3
      // 2a6: swap
      // 2a7: aastore
      // 2a8: dup_x1
      // 2a9: swap
      // 2aa: bipush 2
      // 2ab: swap
      // 2ac: aastore
      // 2ad: dup_x1
      // 2ae: swap
      // 2af: bipush 1
      // 2b0: swap
      // 2b1: aastore
      // 2b2: dup_x1
      // 2b3: swap
      // 2b4: bipush 0
      // 2b5: swap
      // 2b6: aastore
      // 2b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9149 ]
      // 2ba: lload 3
      // 2bb: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c0: dstore 30
      // 2c2: iload 28
      // 2c4: aload 25
      // 2c6: ifnull 2f3
      // 2c9: ifne 3e0
      // 2cc: goto 2d3
      // 2cf: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d2: athrow
      // 2d3: aload 0
      // 2d4: lload 7
      // 2d6: bipush 1
      // 2d7: anewarray 166
      // 2da: dup_x2
      // 2db: dup_x2
      // 2dc: pop
      // 2dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2e0: bipush 0
      // 2e1: swap
      // 2e2: aastore
      // 2e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9150 ]
      // 2e6: lload 3
      // 2e7: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: goto 2f3
      // 2ef: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f2: athrow
      // 2f3: istore 32
      // 2f5: dload 30
      // 2f7: aload 0
      // 2f8: aload 2
      // 2f9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1016 ]
      // 2fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9151 ]
      // 2ff: lload 3
      // 300: lxor
      // 301: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1017 ]
      // 309: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9152 ]
      // 30c: lload 3
      // 30d: lxor
      // 30e: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: aload 0
      // 314: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9153 ]
      // 317: lload 3
      // 318: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9154 ]
      // 320: lload 3
      // 321: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 726 ]
      // 329: dsub
      // 32a: dload 26
      // 32c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 727 ]
      // 32f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 728 ]
      // 332: bipush 0
      // 333: bipush 1
      // 334: iload 32
      // 336: ifeq 349
      // 339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9155 ]
      // 33c: lload 3
      // 33d: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 342: goto 352
      // 345: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 348: athrow
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9156 ]
      // 34c: lload 3
      // 34d: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: iload 32
      // 354: ifeq 366
      // 357: aload 0
      // 358: lload 19
      // 35a: invokedynamic run (Ldev/krypton/36;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/36.0 (J)V, ()V ]
      // 35f: goto 367
      // 362: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 365: athrow
      // 366: aconst_null
      // 367: lload 21
      // 369: dup2_x1
      // 36a: pop2
      // 36b: bipush 12
      // 36d: anewarray 166
      // 370: dup_x1
      // 371: swap
      // 372: bipush 11
      // 374: swap
      // 375: aastore
      // 376: dup_x2
      // 377: dup_x2
      // 378: pop
      // 379: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 37c: bipush 10
      // 37e: swap
      // 37f: aastore
      // 380: dup_x1
      // 381: swap
      // 382: bipush 9
      // 384: swap
      // 385: aastore
      // 386: dup_x1
      // 387: swap
      // 388: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 38b: bipush 8
      // 38d: swap
      // 38e: aastore
      // 38f: dup_x1
      // 390: swap
      // 391: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 394: bipush 7
      // 396: swap
      // 397: aastore
      // 398: dup_x2
      // 399: dup_x2
      // 39a: pop
      // 39b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39e: bipush 6
      // 3a0: swap
      // 3a1: aastore
      // 3a2: dup_x2
      // 3a3: dup_x2
      // 3a4: pop
      // 3a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3a8: bipush 5
      // 3a9: swap
      // 3aa: aastore
      // 3ab: dup_x2
      // 3ac: dup_x2
      // 3ad: pop
      // 3ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3b1: bipush 4
      // 3b2: swap
      // 3b3: aastore
      // 3b4: dup_x2
      // 3b5: dup_x2
      // 3b6: pop
      // 3b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ba: bipush 3
      // 3bb: swap
      // 3bc: aastore
      // 3bd: dup_x1
      // 3be: swap
      // 3bf: bipush 2
      // 3c0: swap
      // 3c1: aastore
      // 3c2: dup_x1
      // 3c3: swap
      // 3c4: bipush 1
      // 3c5: swap
      // 3c6: aastore
      // 3c7: dup_x1
      // 3c8: swap
      // 3c9: bipush 0
      // 3ca: swap
      // 3cb: aastore
      // 3cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9157 ]
      // 3cf: lload 3
      // 3d0: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9158 ]
      // 3d8: lload 3
      // 3d9: invokedynamic Ì (DDJJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3de: dstore 30
      // 3e0: aconst_null
      // 3e1: astore 33
      // 3e3: iload 28
      // 3e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9159 ]
      // 3e8: lload 3
      // 3e9: lcmp
      // 3ea: iflt 478
      // 3ed: aload 25
      // 3ef: ifnull 478
      // 3f2: ifeq 467
      // 3f5: goto 3fc
      // 3f8: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3fb: athrow
      // 3fc: aload 0
      // 3fd: aload 25
      // 3ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9160 ]
      // 402: lload 3
      // 403: lcmp
      // 404: ifle 457
      // 407: ifnull 439
      // 40a: goto 411
      // 40d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 410: athrow
      // 411: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9161 ]
      // 414: lload 3
      // 415: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: ifnonnull 438
      // 41d: goto 424
      // 420: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 423: athrow
      // 424: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1018 ]
      // 427: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9162 ]
      // 42a: lload 3
      // 42b: lxor
      // 42c: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: goto 460
      // 434: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 437: athrow
      // 438: aload 0
      // 439: aload 0
      // 43a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9163 ]
      // 43d: lload 3
      // 43e: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: lload 15
      // 445: bipush 2
      // 446: anewarray 166
      // 449: dup_x2
      // 44a: dup_x2
      // 44b: pop
      // 44c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44f: bipush 1
      // 450: swap
      // 451: aastore
      // 452: dup_x1
      // 453: swap
      // 454: bipush 0
      // 455: swap
      // 456: aastore
      // 457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9164 ]
      // 45a: lload 3
      // 45b: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 460: astore 32
      // 462: aload 25
      // 464: ifnonnull 4ef
      // 467: aload 0
      // 468: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9165 ]
      // 46b: lload 3
      // 46c: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 471: goto 478
      // 474: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 477: athrow
      // 478: ifne 48f
      // 47b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1019 ]
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9166 ]
      // 481: lload 3
      // 482: lxor
      // 483: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: goto 4c8
      // 48b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 48e: athrow
      // 48f: new java/lang/StringBuilder
      // 492: dup
      // 493: invokespecial java/lang/StringBuilder.<init> ()V
      // 496: aload 0
      // 497: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9167 ]
      // 49a: lload 3
      // 49b: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9168 ]
      // 4a3: lload 3
      // 4a4: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1020 ]
      // 4ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9169 ]
      // 4af: lload 3
      // 4b0: lxor
      // 4b1: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9170 ]
      // 4b9: lload 3
      // 4ba: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9171 ]
      // 4c2: lload 3
      // 4c3: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c8: astore 32
      // 4ca: aload 0
      // 4cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9172 ]
      // 4ce: lload 3
      // 4cf: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9173 ]
      // 4d7: lload 3
      // 4d8: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dd: if_acmpne 4ef
      // 4e0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1021 ]
      // 4e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9174 ]
      // 4e6: lload 3
      // 4e7: lxor
      // 4e8: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: astore 33
      // 4ef: aload 33
      // 4f1: lload 3
      // 4f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9175 ]
      // 4f5: lcmp
      // 4f6: ifgt 545
      // 4f9: aload 25
      // 4fb: ifnull 545
      // 4fe: ifnonnull 5d1
      // 501: goto 508
      // 504: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 507: athrow
      // 508: aload 0
      // 509: aload 25
      // 50b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9176 ]
      // 50e: lload 3
      // 50f: lcmp
      // 510: iflt 568
      // 513: ifnull 559
      // 516: goto 51d
      // 519: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 51c: athrow
      // 51d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9177 ]
      // 520: lload 3
      // 521: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 526: lload 17
      // 528: bipush 1
      // 529: anewarray 166
      // 52c: dup_x2
      // 52d: dup_x2
      // 52e: pop
      // 52f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 532: bipush 0
      // 533: swap
      // 534: aastore
      // 535: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9178 ]
      // 538: lload 3
      // 539: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: goto 545
      // 541: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 544: athrow
      // 545: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9179 ]
      // 548: lload 3
      // 549: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: ifne 5d1
      // 551: aload 0
      // 552: goto 559
      // 555: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 558: athrow
      // 559: lload 23
      // 55b: bipush 1
      // 55c: anewarray 166
      // 55f: dup_x2
      // 560: dup_x2
      // 561: pop
      // 562: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 565: bipush 0
      // 566: swap
      // 567: aastore
      // 568: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9180 ]
      // 56b: lload 3
      // 56c: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9181 ]
      // 574: lload 3
      // 575: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57a: istore 34
      // 57c: iload 34
      // 57e: lload 3
      // 57f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9182 ]
      // 582: lcmp
      // 583: ifgt 58d
      // 586: bipush 1
      // 587: if_icmpne 59e
      // 58a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1022 ]
      // 58d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9183 ]
      // 590: lload 3
      // 591: lxor
      // 592: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 597: goto 5cf
      // 59a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 59d: athrow
      // 59e: new java/lang/StringBuilder
      // 5a1: dup
      // 5a2: invokespecial java/lang/StringBuilder.<init> ()V
      // 5a5: iload 34
      // 5a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9184 ]
      // 5aa: lload 3
      // 5ab: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1023 ]
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9185 ]
      // 5b6: lload 3
      // 5b7: lxor
      // 5b8: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9186 ]
      // 5c0: lload 3
      // 5c1: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9187 ]
      // 5c9: lload 3
      // 5ca: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: astore 33
      // 5d1: new dev/krypton/1C
      // 5d4: dup
      // 5d5: aload 0
      // 5d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9188 ]
      // 5d9: lload 3
      // 5da: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9189 ]
      // 5e2: lload 3
      // 5e3: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 729 ]
      // 5eb: dadd
      // 5ec: dload 30
      // 5ee: dadd
      // 5ef: dload 5
      // 5f1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 730 ]
      // 5f4: dadd
      // 5f5: aload 0
      // 5f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9190 ]
      // 5f9: lload 3
      // 5fa: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9191 ]
      // 602: lload 3
      // 603: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 731 ]
      // 60b: dsub
      // 60c: dload 30
      // 60e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 732 ]
      // 611: dmul
      // 612: dsub
      // 613: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 733 ]
      // 616: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 619: astore 34
      // 61b: aload 25
      // 61d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9192 ]
      // 620: lload 3
      // 621: lcmp
      // 622: ifle 68f
      // 625: ifnull 68d
      // 628: aload 33
      // 62a: ifnonnull 692
      // 62d: goto 634
      // 630: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 633: athrow
      // 634: aload 0
      // 635: aload 2
      // 636: lload 9
      // 638: aload 32
      // 63a: aload 34
      // 63c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 734 ]
      // 63f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9193 ]
      // 642: lload 3
      // 643: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 648: bipush 0
      // 649: bipush 7
      // 64b: anewarray 166
      // 64e: dup_x1
      // 64f: swap
      // 650: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 653: bipush 6
      // 655: swap
      // 656: aastore
      // 657: dup_x1
      // 658: swap
      // 659: bipush 5
      // 65a: swap
      // 65b: aastore
      // 65c: dup_x2
      // 65d: dup_x2
      // 65e: pop
      // 65f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 662: bipush 4
      // 663: swap
      // 664: aastore
      // 665: dup_x1
      // 666: swap
      // 667: bipush 3
      // 668: swap
      // 669: aastore
      // 66a: dup_x1
      // 66b: swap
      // 66c: bipush 2
      // 66d: swap
      // 66e: aastore
      // 66f: dup_x2
      // 670: dup_x2
      // 671: pop
      // 672: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 675: bipush 1
      // 676: swap
      // 677: aastore
      // 678: dup_x1
      // 679: swap
      // 67a: bipush 0
      // 67b: swap
      // 67c: aastore
      // 67d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9194 ]
      // 680: lload 3
      // 681: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 686: goto 68d
      // 689: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 68c: athrow
      // 68d: aload 25
      // 68f: ifnonnull 79b
      // 692: aload 34
      // 694: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9195 ]
      // 697: lload 3
      // 698: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69d: aload 34
      // 69f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9196 ]
      // 6a2: lload 3
      // 6a3: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a8: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 735 ]
      // 6ab: ddiv
      // 6ac: dadd
      // 6ad: dstore 35
      // 6af: aload 0
      // 6b0: aload 2
      // 6b1: lload 9
      // 6b3: aload 32
      // 6b5: new dev/krypton/1C
      // 6b8: dup
      // 6b9: aload 34
      // 6bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9197 ]
      // 6be: lload 3
      // 6bf: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c4: dload 35
      // 6c6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 736 ]
      // 6c9: dsub
      // 6ca: aload 34
      // 6cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9198 ]
      // 6cf: lload 3
      // 6d0: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 737 ]
      // 6d8: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 6db: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 738 ]
      // 6de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9199 ]
      // 6e1: lload 3
      // 6e2: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e7: bipush 0
      // 6e8: bipush 7
      // 6ea: anewarray 166
      // 6ed: dup_x1
      // 6ee: swap
      // 6ef: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6f2: bipush 6
      // 6f4: swap
      // 6f5: aastore
      // 6f6: dup_x1
      // 6f7: swap
      // 6f8: bipush 5
      // 6f9: swap
      // 6fa: aastore
      // 6fb: dup_x2
      // 6fc: dup_x2
      // 6fd: pop
      // 6fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 701: bipush 4
      // 702: swap
      // 703: aastore
      // 704: dup_x1
      // 705: swap
      // 706: bipush 3
      // 707: swap
      // 708: aastore
      // 709: dup_x1
      // 70a: swap
      // 70b: bipush 2
      // 70c: swap
      // 70d: aastore
      // 70e: dup_x2
      // 70f: dup_x2
      // 710: pop
      // 711: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 714: bipush 1
      // 715: swap
      // 716: aastore
      // 717: dup_x1
      // 718: swap
      // 719: bipush 0
      // 71a: swap
      // 71b: aastore
      // 71c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9200 ]
      // 71f: lload 3
      // 720: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 725: aload 0
      // 726: aload 2
      // 727: lload 9
      // 729: aload 33
      // 72b: new dev/krypton/1C
      // 72e: dup
      // 72f: aload 34
      // 731: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9201 ]
      // 734: lload 3
      // 735: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73a: dload 35
      // 73c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 739 ]
      // 73f: dadd
      // 740: aload 34
      // 742: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9202 ]
      // 745: lload 3
      // 746: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 740 ]
      // 74e: invokespecial dev/krypton/1C.<init> (DDDD)V
      // 751: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 741 ]
      // 754: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9203 ]
      // 757: lload 3
      // 758: invokedynamic s (JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75d: bipush 0
      // 75e: bipush 7
      // 760: anewarray 166
      // 763: dup_x1
      // 764: swap
      // 765: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 768: bipush 6
      // 76a: swap
      // 76b: aastore
      // 76c: dup_x1
      // 76d: swap
      // 76e: bipush 5
      // 76f: swap
      // 770: aastore
      // 771: dup_x2
      // 772: dup_x2
      // 773: pop
      // 774: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 777: bipush 4
      // 778: swap
      // 779: aastore
      // 77a: dup_x1
      // 77b: swap
      // 77c: bipush 3
      // 77d: swap
      // 77e: aastore
      // 77f: dup_x1
      // 780: swap
      // 781: bipush 2
      // 782: swap
      // 783: aastore
      // 784: dup_x2
      // 785: dup_x2
      // 786: pop
      // 787: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 78a: bipush 1
      // 78b: swap
      // 78c: aastore
      // 78d: dup_x1
      // 78e: swap
      // 78f: bipush 0
      // 790: swap
      // 791: aastore
      // 792: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9204 ]
      // 795: lload 3
      // 796: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79b: return
   }

   private double _4/* $VF was: 14*/(Object[] var1) {
      long var2 = (Long)var1[1];
      int var4 = (Integer)var1[0];
      long var5 = ((long)var4 << 56 | var2 << 8 >>> 8) ^ a;
      return i<"Ì">(
         (double)Constants.cd<"c",742>(),
         i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9205>(), var5), (long)Constants.cl<"c",9206>(), var5)
            * i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9207>(), var5), (long)Constants.cl<"c",9208>(), var5)
            / i<"ü">(this, (long)Constants.cl<"c",9209>(), var5),
         (long)Constants.cl<"c",9210>(),
         var5
      );
   }

   private boolean _G/* $VF was: 1G*/(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 2
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 6
      // 021: pop
      // 022: getstatic dev/krypton/36.a J
      // 025: lload 2
      // 026: lxor
      // 027: lstore 2
      // 028: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 02b: astore 8
      // 02d: aload 0
      // 02e: aload 8
      // 030: ifnull 052
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9211 ]
      // 036: lload 2
      // 037: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 743 ]
      // 03f: dcmpl
      // 040: ifle 12e
      // 043: goto 04a
      // 046: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 049: athrow
      // 04a: aload 0
      // 04b: goto 052
      // 04e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 051: athrow
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9212 ]
      // 055: lload 2
      // 056: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ifnull 12e
      // 05e: dload 4
      // 060: aload 0
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9213 ]
      // 064: lload 2
      // 065: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9214 ]
      // 06d: lload 2
      // 06e: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9215 ]
      // 076: lload 2
      // 077: lcmp
      // 078: ifle 0c6
      // 07b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 744 ]
      // 07e: dsub
      // 07f: aload 8
      // 081: ifnull 0c6
      // 084: goto 08b
      // 087: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08a: athrow
      // 08b: dcmpl
      // 08c: iflt 12e
      // 08f: goto 096
      // 092: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 095: athrow
      // 096: dload 4
      // 098: aload 0
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9216 ]
      // 09c: lload 2
      // 09d: lcmp
      // 09e: iflt 0e8
      // 0a1: aload 8
      // 0a3: ifnull 0e8
      // 0a6: goto 0ad
      // 0a9: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ac: athrow
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9217 ]
      // 0b0: lload 2
      // 0b1: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9218 ]
      // 0b9: lload 2
      // 0ba: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c5: athrow
      // 0c6: dcmpg
      // 0c7: ifge 12e
      // 0ca: dload 6
      // 0cc: lload 2
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9219 ]
      // 0d0: lcmp
      // 0d1: ifgt 107
      // 0d4: aload 8
      // 0d6: ifnull 107
      // 0d9: goto 0e0
      // 0dc: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0df: athrow
      // 0e0: aload 0
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e7: athrow
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9220 ]
      // 0eb: lload 2
      // 0ec: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9221 ]
      // 0f4: lload 2
      // 0f5: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: dcmpl
      // 0fb: iflt 12e
      // 0fe: dload 6
      // 100: goto 107
      // 103: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 106: athrow
      // 107: aload 0
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9222 ]
      // 10b: lload 2
      // 10c: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9223 ]
      // 114: lload 2
      // 115: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: dcmpg
      // 11b: aload 8
      // 11d: ifnull 12b
      // 120: ifge 12e
      // 123: goto 12a
      // 126: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 129: athrow
      // 12a: bipush 1
      // 12b: goto 12f
      // 12e: bipush 0
      // 12f: ireturn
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Long
      // 011: invokevirtual java/lang/Long.longValue ()J
      // 014: lstore 4
      // 016: pop
      // 017: getstatic dev/krypton/36.a J
      // 01a: lload 4
      // 01c: lxor
      // 01d: lstore 4
      // 01f: lload 4
      // 021: dup2
      // 022: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9224 ]
      // 025: lxor
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9225 ]
      // 029: land
      // 02a: lstore 6
      // 02c: pop2
      // 02d: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 030: astore 8
      // 032: lload 6
      // 034: bipush 1
      // 035: anewarray 166
      // 038: dup_x2
      // 039: dup_x2
      // 03a: pop
      // 03b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03e: bipush 0
      // 03f: swap
      // 040: aastore
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9226 ]
      // 044: lload 4
      // 046: invokedynamic Ì (Ljava/lang/Object;JJ)J bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: lstore 9
      // 04d: aload 8
      // 04f: ifnull 0ed
      // 052: dload 2
      // 053: aload 0
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9227 ]
      // 057: lload 4
      // 059: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: dcmpl
      // 05f: ifne 0b7
      // 062: goto 069
      // 065: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 068: athrow
      // 069: aload 0
      // 06a: aload 8
      // 06c: ifnull 0ee
      // 06f: goto 076
      // 072: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 075: athrow
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9228 ]
      // 079: lload 4
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9229 ]
      // 07e: lcmp
      // 07f: ifgt 0dc
      // 082: lload 4
      // 084: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: aload 0
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9230 ]
      // 08d: lload 4
      // 08f: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: dcmpl
      // 095: ifne 0b7
      // 098: goto 09f
      // 09b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: lload 9
      // 0a1: aload 0
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9231 ]
      // 0a5: lload 4
      // 0a7: invokedynamic ü (Ljava/lang/Object;JJ)J bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: lcmp
      // 0ad: ifeq 105
      // 0b0: goto 0b7
      // 0b3: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: dload 2
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9232 ]
      // 0bc: lload 4
      // 0be: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 0
      // 0c4: aload 0
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9233 ]
      // 0c8: lload 4
      // 0ca: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9234 ]
      // 0d2: lload 4
      // 0d4: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: aload 0
      // 0da: lload 9
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9235 ]
      // 0df: lload 4
      // 0e1: invokedynamic Ê (Ljava/lang/Object;JJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ec: athrow
      // 0ed: aload 0
      // 0ee: dup
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9236 ]
      // 0f2: lload 4
      // 0f4: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: bipush 1
      // 0fa: iadd
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9237 ]
      // 0fe: lload 4
      // 100: invokedynamic Ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: return
   }

   private void _8/* $VF was: 28*/(Object[] param1) {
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
      // 00a: bipush 2
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast dev/krypton/0A
      // 019: astore 5
      // 01b: pop
      // 01c: getstatic dev/krypton/36.a J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9238 ]
      // 027: lxor
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9239 ]
      // 02b: land
      // 02c: lstore 6
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9240 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9241 ]
      // 036: land
      // 037: lstore 8
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9242 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9243 ]
      // 041: land
      // 042: lstore 10
      // 044: pop2
      // 045: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 048: astore 12
      // 04a: aload 0
      // 04b: aload 4
      // 04d: aload 5
      // 04f: lload 8
      // 051: bipush 1
      // 052: anewarray 166
      // 055: dup_x2
      // 056: dup_x2
      // 057: pop
      // 058: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05b: bipush 0
      // 05c: swap
      // 05d: aastore
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9244 ]
      // 061: lload 2
      // 062: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 0
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9245 ]
      // 06b: lload 2
      // 06c: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: lload 6
      // 073: dup2_x2
      // 074: pop2
      // 075: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 745 ]
      // 078: bipush 5
      // 079: anewarray 166
      // 07c: dup_x2
      // 07d: dup_x2
      // 07e: pop
      // 07f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 082: bipush 4
      // 083: swap
      // 084: aastore
      // 085: dup_x2
      // 086: dup_x2
      // 087: pop
      // 088: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08b: bipush 3
      // 08c: swap
      // 08d: aastore
      // 08e: dup_x2
      // 08f: dup_x2
      // 090: pop
      // 091: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 094: bipush 2
      // 095: swap
      // 096: aastore
      // 097: dup_x1
      // 098: swap
      // 099: bipush 1
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x1
      // 09d: swap
      // 09e: bipush 0
      // 09f: swap
      // 0a0: aastore
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9246 ]
      // 0a4: lload 2
      // 0a5: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: astore 13
      // 0ac: aload 5
      // 0ae: aload 13
      // 0b0: aload 12
      // 0b2: ifnull 0de
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9247 ]
      // 0b8: lload 2
      // 0b9: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifeq 0d2
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c7: athrow
      // 0c8: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 5999 ]
      // 0cb: goto 0e1
      // 0ce: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d1: athrow
      // 0d2: aload 13
      // 0d4: bipush 0
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9248 ]
      // 0d8: lload 2
      // 0d9: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: checkcast java/lang/String
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9249 ]
      // 0e4: lload 2
      // 0e5: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 13
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9250 ]
      // 0ef: lload 2
      // 0f0: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: lload 2
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9251 ]
      // 0f9: lcmp
      // 0fa: ifgt 13f
      // 0fd: aload 12
      // 0ff: ifnull 13f
      // 102: bipush 2
      // 103: if_icmpge 12d
      // 106: goto 10d
      // 109: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10c: athrow
      // 10d: aload 5
      // 10f: lload 2
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9252 ]
      // 113: lcmp
      // 114: ifgt 250
      // 117: aconst_null
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9253 ]
      // 11b: lload 2
      // 11c: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 12
      // 123: ifnonnull 24e
      // 126: goto 12d
      // 129: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12c: athrow
      // 12d: aload 13
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9254 ]
      // 132: lload 2
      // 133: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13e: athrow
      // 13f: bipush 2
      // 140: if_icmpne 171
      // 143: aload 5
      // 145: lload 2
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9255 ]
      // 149: lcmp
      // 14a: ifge 250
      // 14d: aload 13
      // 14f: bipush 1
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9256 ]
      // 153: lload 2
      // 154: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: checkcast java/lang/String
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9257 ]
      // 15f: lload 2
      // 160: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aload 12
      // 167: ifnonnull 24e
      // 16a: goto 171
      // 16d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 170: athrow
      // 171: new java/lang/StringBuilder
      // 174: dup
      // 175: aload 13
      // 177: bipush 1
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9258 ]
      // 17b: lload 2
      // 17c: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: checkcast java/lang/String
      // 184: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 187: astore 14
      // 189: bipush 2
      // 18a: istore 15
      // 18c: iload 15
      // 18e: aload 13
      // 190: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9259 ]
      // 193: lload 2
      // 194: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: if_icmpge 1f2
      // 19c: aload 14
      // 19e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1024 ]
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9260 ]
      // 1a4: lload 2
      // 1a5: lxor
      // 1a6: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9261 ]
      // 1ae: lload 2
      // 1af: invokedynamic Æ (Ljava/lang/Object;CJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: aload 13
      // 1b6: iload 15
      // 1b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9262 ]
      // 1bb: lload 2
      // 1bc: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: checkcast java/lang/String
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9263 ]
      // 1c7: lload 2
      // 1c8: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: pop
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9264 ]
      // 1d1: lload 2
      // 1d2: lcmp
      // 1d3: ifle 1de
      // 1d6: aload 12
      // 1d8: ifnull 263
      // 1db: iinc 15 1
      // 1de: aload 12
      // 1e0: ifnonnull 18c
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9265 ]
      // 1e6: lload 2
      // 1e7: lcmp
      // 1e8: iflt 1ce
      // 1eb: goto 1f2
      // 1ee: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f1: athrow
      // 1f2: aload 5
      // 1f4: aload 0
      // 1f5: aload 4
      // 1f7: aload 14
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9266 ]
      // 1fc: lload 2
      // 1fd: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: aload 0
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9267 ]
      // 206: lload 2
      // 207: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: lload 10
      // 20e: dup2_x2
      // 20f: pop2
      // 210: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 746 ]
      // 213: bipush 5
      // 214: anewarray 166
      // 217: dup_x2
      // 218: dup_x2
      // 219: pop
      // 21a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21d: bipush 4
      // 21e: swap
      // 21f: aastore
      // 220: dup_x2
      // 221: dup_x2
      // 222: pop
      // 223: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 226: bipush 3
      // 227: swap
      // 228: aastore
      // 229: dup_x2
      // 22a: dup_x2
      // 22b: pop
      // 22c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 22f: bipush 2
      // 230: swap
      // 231: aastore
      // 232: dup_x1
      // 233: swap
      // 234: bipush 1
      // 235: swap
      // 236: aastore
      // 237: dup_x1
      // 238: swap
      // 239: bipush 0
      // 23a: swap
      // 23b: aastore
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9268 ]
      // 23f: lload 2
      // 240: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9269 ]
      // 248: lload 2
      // 249: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: aload 5
      // 250: aload 0
      // 251: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9270 ]
      // 254: lload 2
      // 255: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9271 ]
      // 25d: lload 2
      // 25e: invokedynamic Ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: return
   }

   private List _/* $VF was: 0*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/36.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9272 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9273 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 022: astore 6
      // 024: aload 0
      // 025: aload 6
      // 027: ifnull 04d
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9274 ]
      // 02d: lload 2
      // 02e: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ifne 04c
      // 036: goto 03d
      // 039: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03c: athrow
      // 03d: aload 0
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9275 ]
      // 041: lload 2
      // 042: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: areturn
      // 048: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04b: athrow
      // 04c: aload 0
      // 04d: aload 6
      // 04f: ifnull 133
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9276 ]
      // 055: lload 2
      // 056: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ifeq 132
      // 05e: goto 065
      // 061: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 064: athrow
      // 065: aload 0
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9277 ]
      // 069: lload 2
      // 06a: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9278 ]
      // 072: lload 2
      // 073: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 0
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9279 ]
      // 07c: lload 2
      // 07d: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9280 ]
      // 085: lload 2
      // 086: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: astore 7
      // 08d: aload 7
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9281 ]
      // 092: lload 2
      // 093: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ifeq 113
      // 09b: aload 7
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9282 ]
      // 0a0: lload 2
      // 0a1: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: checkcast dev/krypton/0A
      // 0a9: astore 8
      // 0ab: aload 6
      // 0ad: ifnull 132
      // 0b0: aload 0
      // 0b1: aload 6
      // 0b3: ifnull 0f9
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bc: athrow
      // 0bd: aload 8
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9283 ]
      // 0c2: lload 2
      // 0c3: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: lload 4
      // 0ca: dup2_x1
      // 0cb: pop2
      // 0cc: bipush 2
      // 0cd: anewarray 166
      // 0d0: dup_x1
      // 0d1: swap
      // 0d2: bipush 1
      // 0d3: swap
      // 0d4: aastore
      // 0d5: dup_x2
      // 0d6: dup_x2
      // 0d7: pop
      // 0d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0db: bipush 0
      // 0dc: swap
      // 0dd: aastore
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9284 ]
      // 0e1: lload 2
      // 0e2: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ifeq 10e
      // 0ea: goto 0f1
      // 0ed: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: goto 0f9
      // 0f5: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f8: athrow
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9285 ]
      // 0fc: lload 2
      // 0fd: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 8
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9286 ]
      // 107: lload 2
      // 108: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: pop
      // 10e: aload 6
      // 110: ifnonnull 08d
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9287 ]
      // 116: lload 2
      // 117: lcmp
      // 118: ifle 132
      // 11b: aload 0
      // 11c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1025 ]
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9288 ]
      // 122: lload 2
      // 123: lxor
      // 124: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9289 ]
      // 12c: lload 2
      // 12d: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 0
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9290 ]
      // 136: lload 2
      // 137: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: areturn
   }

   private boolean _b/* $VF was: 2b*/(Object[] param1) {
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
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: astore 2
      // 0f: pop
      // 10: getstatic dev/krypton/36.a J
      // 13: lload 3
      // 14: lxor
      // 15: lstore 3
      // 16: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 19: astore 5
      // 1b: aload 0
      // 1c: aload 5
      // 1e: ifnull 8d
      // 21: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9291 ]
      // 24: lload 3
      // 25: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9292 ]
      // 2d: lload 3
      // 2e: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: tableswitch 29 0 2 43 66 89
      // 4c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4f: athrow
      // 50: new java/lang/MatchException
      // 53: dup
      // 54: aconst_null
      // 55: aconst_null
      // 56: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 59: athrow
      // 5a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5d: athrow
      // 5e: aload 0
      // 5f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9293 ]
      // 62: lload 3
      // 63: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 2
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9294 ]
      // 6c: lload 3
      // 6d: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: goto a3
      // 75: aload 0
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9295 ]
      // 79: lload 3
      // 7a: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: aload 2
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9296 ]
      // 83: lload 3
      // 84: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: goto a3
      // 8c: aload 2
      // 8d: aload 0
      // 8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9297 ]
      // 91: lload 3
      // 92: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: if_acmpne a2
      // 9a: bipush 1
      // 9b: goto a3
      // 9e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a1: athrow
      // a2: bipush 0
      // a3: ireturn
   }

   private boolean _4/* $VF was: 74*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/36.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9298 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9299 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: pop2
      // 01f: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 022: astore 6
      // 024: aload 0
      // 025: aload 6
      // 027: ifnull 134
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9300 ]
      // 02d: lload 2
      // 02e: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ifeq 133
      // 036: goto 03d
      // 039: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03c: athrow
      // 03d: aload 0
      // 03e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1026 ]
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9301 ]
      // 044: lload 2
      // 045: lxor
      // 046: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9302 ]
      // 04e: lload 2
      // 04f: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: aload 0
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9303 ]
      // 058: lload 2
      // 059: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9304 ]
      // 061: lload 2
      // 062: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: astore 7
      // 069: aload 7
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9305 ]
      // 06e: lload 2
      // 06f: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifeq 11c
      // 077: aload 7
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9306 ]
      // 07c: lload 2
      // 07d: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: checkcast dev/krypton/0A
      // 085: astore 8
      // 087: aload 6
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9307 ]
      // 08c: lload 2
      // 08d: lcmp
      // 08e: iflt 096
      // 091: ifnull 133
      // 094: aload 6
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9308 ]
      // 099: lload 2
      // 09a: lcmp
      // 09b: iflt 0fd
      // 09e: ifnull 0fb
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: aload 8
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9309 ]
      // 0ae: lload 2
      // 0af: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: lload 4
      // 0b6: dup2_x1
      // 0b7: pop2
      // 0b8: bipush 2
      // 0b9: anewarray 166
      // 0bc: dup_x1
      // 0bd: swap
      // 0be: bipush 1
      // 0bf: swap
      // 0c0: aastore
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c7: bipush 0
      // 0c8: swap
      // 0c9: aastore
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9310 ]
      // 0cd: lload 2
      // 0ce: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ifne 108
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1027 ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9311 ]
      // 0e4: lload 2
      // 0e5: lxor
      // 0e6: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9312 ]
      // 0ee: lload 2
      // 0ef: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fa: athrow
      // 0fb: aload 6
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9313 ]
      // 100: lload 2
      // 101: lcmp
      // 102: ifle 10a
      // 105: ifnonnull 11c
      // 108: aload 6
      // 10a: ifnonnull 069
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9314 ]
      // 110: lload 2
      // 111: lcmp
      // 112: iflt 087
      // 115: goto 11c
      // 118: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11b: athrow
      // 11c: aload 0
      // 11d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1028 ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9315 ]
      // 123: lload 2
      // 124: lxor
      // 125: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9316 ]
      // 12d: lload 2
      // 12e: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 0
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9317 ]
      // 137: lload 2
      // 138: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ireturn
   }

   private String _/* $VF was: 7*/(Object[] param1) {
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
      // 04: astore 2
      // 05: dup
      // 06: bipush 1
      // 07: aaload
      // 08: checkcast java/lang/Long
      // 0b: invokevirtual java/lang/Long.longValue ()J
      // 0e: lstore 3
      // 0f: pop
      // 10: getstatic dev/krypton/36.a J
      // 13: lload 3
      // 14: lxor
      // 15: lstore 3
      // 16: lload 3
      // 17: dup2
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9318 ]
      // 1b: lxor
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9319 ]
      // 1f: land
      // 20: lstore 5
      // 22: dup2
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9320 ]
      // 26: lxor
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9321 ]
      // 2a: land
      // 2b: lstore 7
      // 2d: pop2
      // 2e: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 31: astore 9
      // 33: aload 0
      // 34: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9322 ]
      // 37: lload 3
      // 38: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9323 ]
      // 40: lload 3
      // 41: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: astore 10
      // 48: aload 10
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9324 ]
      // 4d: lload 3
      // 4e: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ifeq b0
      // 56: aload 10
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9325 ]
      // 5b: lload 3
      // 5c: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: checkcast dev/krypton/0A
      // 64: astore 11
      // 66: aload 11
      // 68: aload 9
      // 6a: lload 3
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9326 ]
      // 6e: lcmp
      // 6f: ifge a1
      // 72: ifnull 92
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9327 ]
      // 78: lload 3
      // 79: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: aload 2
      // 7f: if_acmpne ab
      // 82: goto 89
      // 85: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88: athrow
      // 89: aload 11
      // 8b: goto 92
      // 8e: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 91: athrow
      // 92: lload 5
      // 94: bipush 1
      // 95: anewarray 166
      // 98: dup_x2
      // 99: dup_x2
      // 9a: pop
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: bipush 0
      // 9f: swap
      // a0: aastore
      // a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9328 ]
      // a4: lload 3
      // a5: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: areturn
      // ab: aload 9
      // ad: ifnonnull 48
      // b0: aload 0
      // b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9329 ]
      // b4: lload 3
      // b5: lcmp
      // b6: ifle 61
      // b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9330 ]
      // bc: lload 3
      // bd: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/7J; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2: aload 2
      // c3: lload 7
      // c5: bipush 2
      // c6: anewarray 166
      // c9: dup_x2
      // ca: dup_x2
      // cb: pop
      // cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // cf: bipush 1
      // d0: swap
      // d1: aastore
      // d2: dup_x1
      // d3: swap
      // d4: bipush 0
      // d5: swap
      // d6: aastore
      // d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9331 ]
      // da: lload 3
      // db: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: areturn
   }

   private void _/* $VF was: 9*/(Object[] param1) {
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
      // 16: getstatic dev/krypton/36.a J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 1f: astore 5
      // 21: aload 0
      // 22: aload 5
      // 24: ifnull 64
      // 27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9332 ]
      // 2a: lload 3
      // 2b: invokedynamic ü (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: iload 2
      // 31: if_icmpne 40
      // 34: goto 3b
      // 37: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: return
      // 3c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3f: athrow
      // 40: aload 0
      // 41: iload 2
      // 42: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9333 ]
      // 45: lload 3
      // 46: invokedynamic Ê (Ljava/lang/Object;IJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 0
      // 4c: aload 0
      // 4d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 747 ]
      // 50: dup2_x1
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9334 ]
      // 54: lload 3
      // 55: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9335 ]
      // 5d: lload 3
      // 5e: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 0
      // 64: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1029 ]
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9336 ]
      // 6a: lload 3
      // 6b: lxor
      // 6c: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9337 ]
      // 74: lload 3
      // 75: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: return
   }

   private void _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast dev/krypton/0A
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: pop
      // 013: getstatic dev/krypton/36.a J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9338 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9339 ]
      // 022: land
      // 023: lstore 5
      // 025: pop2
      // 026: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 029: astore 7
      // 02b: aload 2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9340 ]
      // 02f: lload 3
      // 030: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: astore 8
      // 037: aload 7
      // 039: ifnull 1b5
      // 03c: aload 0
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9341 ]
      // 040: lload 3
      // 041: lcmp
      // 042: iflt 075
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9342 ]
      // 048: lload 3
      // 049: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9343 ]
      // 051: lload 3
      // 052: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: tableswitch 327 0 2 29 130 106
      // 070: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 073: athrow
      // 074: aload 0
      // 075: aload 7
      // 077: ifnull 19f
      // 07a: goto 081
      // 07d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 080: athrow
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9344 ]
      // 084: lload 3
      // 085: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 8
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9345 ]
      // 08f: lload 3
      // 090: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ifne 19e
      // 098: goto 09f
      // 09b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9346 ]
      // 0a3: lload 3
      // 0a4: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 8
      // 0ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9347 ]
      // 0ae: lload 3
      // 0af: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: pop
      // 0b5: aload 7
      // 0b7: ifnonnull 19e
      // 0ba: goto 0c1
      // 0bd: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: aload 8
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9348 ]
      // 0c7: lload 3
      // 0c8: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 7
      // 0cf: ifnonnull 19e
      // 0d2: goto 0d9
      // 0d5: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9349 ]
      // 0dd: lload 3
      // 0de: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 8
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9350 ]
      // 0e8: lload 3
      // 0e9: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: checkcast dev/krypton/2l
      // 0f1: astore 9
      // 0f3: aload 9
      // 0f5: aload 7
      // 0f7: ifnull 147
      // 0fa: ifnull 128
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 103: athrow
      // 104: aload 0
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9351 ]
      // 108: lload 3
      // 109: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 8
      // 110: aload 9
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9352 ]
      // 115: lload 3
      // 116: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: pop
      // 11c: aload 7
      // 11e: ifnonnull 19e
      // 121: goto 128
      // 124: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 127: athrow
      // 128: aload 0
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9353 ]
      // 12c: lload 3
      // 12d: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 8
      // 134: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9354 ]
      // 137: lload 3
      // 138: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: checkcast dev/krypton/2l
      // 140: goto 147
      // 143: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 146: athrow
      // 147: astore 10
      // 149: aload 0
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9355 ]
      // 14d: lload 3
      // 14e: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: aload 8
      // 155: aload 10
      // 157: aload 7
      // 159: ifnull 168
      // 15c: ifnull 16b
      // 15f: goto 166
      // 162: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 165: athrow
      // 166: aload 10
      // 168: goto 194
      // 16b: aload 0
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9356 ]
      // 16f: lload 3
      // 170: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: lload 5
      // 177: aload 8
      // 179: bipush 2
      // 17a: anewarray 166
      // 17d: dup_x1
      // 17e: swap
      // 17f: bipush 1
      // 180: swap
      // 181: aastore
      // 182: dup_x2
      // 183: dup_x2
      // 184: pop
      // 185: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 188: bipush 0
      // 189: swap
      // 18a: aastore
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9357 ]
      // 18e: lload 3
      // 18f: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9358 ]
      // 197: lload 3
      // 198: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: pop
      // 19e: aload 0
      // 19f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1030 ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9359 ]
      // 1a5: lload 3
      // 1a6: lxor
      // 1a7: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9360 ]
      // 1af: lload 3
      // 1b0: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: return
   }

   private void _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      0A var4 = (0A)var1[1];
      var2 = a ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",9361>()) & (long)Constants.cl<"c",9362>();
      long var7 = (var2 ^ (long)Constants.cl<"c",9363>()) & (long)Constants.cl<"c",9364>();
      long var9 = (var2 ^ (long)Constants.cl<"c",9365>()) & (long)Constants.cl<"c",9366>();
      long var11 = (var2 ^ (long)Constants.cl<"c",9367>()) & (long)Constants.cl<"c",9368>();
      String[] var13 = 38.9();
      Object var14 = i<"ü">(var4, (long)Constants.cl<"c",9369>(), var2);
      String[] var10000 = var13;
      2l var15 = (2l)i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9370>(), var2), var14, (long)Constants.cl<"c",9371>(), var2);

      label20: {
         try {
            if (var10000 == null) {
               return;
            }

            if (var15 != null) {
               break label20;
            }
         } catch (MatchException var16) {
            throw a(var16);
         }

         var15 = (2l)i<"Æ">(
            i<"ü">(this, (long)Constants.cl<"c",9372>(), var2),
            var14,
            i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9373>(), var2), new Object[]{var5, var14}, (long)Constants.cl<"c",9374>(), var2),
            (long)Constants.cl<"c",9375>(),
            var2
         );
      }

      i<"Æ">(
         i<"s">((long)Constants.cl<"c",9376>(), var2),
         new 3Q(i<"Æ">(var4, new Object[]{var11}, (long)Constants.cl<"c",9377>(), var2), var15, var9, this::9, this),
         (long)Constants.cl<"c",9378>(),
         var2
      );
   }

   private void _/* $VF was: 5*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/36.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 09: astore 3
      // 0a: aload 0
      // 0b: aload 3
      // 0c: ifnull bd
      // 0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9379 ]
      // 12: lload 1
      // 13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9380 ]
      // 16: lcmp
      // 17: ifge 4c
      // 1a: lload 1
      // 1b: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9381 ]
      // 23: lload 1
      // 24: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: tableswitch 147 0 2 31 61 120
      // 44: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 47: athrow
      // 48: aload 0
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9382 ]
      // 4c: lload 1
      // 4d: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9383 ]
      // 55: lload 1
      // 56: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: aload 3
      // 5c: ifnonnull bc
      // 5f: goto 66
      // 62: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 65: athrow
      // 66: aload 0
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9384 ]
      // 6a: lload 1
      // 6b: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: aload 0
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9385 ]
      // 74: lload 1
      // 75: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9386 ]
      // 7d: lload 1
      // 7e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: aload 3
      // 84: aload 0
      // 85: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9387 ]
      // 88: lload 1
      // 89: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9388 ]
      // 91: lload 1
      // 92: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ifnonnull bc
      // 9a: goto a1
      // 9d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a0: athrow
      // a1: aload 0
      // a2: aload 0
      // a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9389 ]
      // a6: lload 1
      // a7: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9390 ]
      // af: lload 1
      // b0: invokedynamic Ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: goto bc
      // b8: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bb: athrow
      // bc: aload 0
      // bd: aload 0
      // be: bipush 1
      // bf: dup_x1
      // c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9391 ]
      // c3: lload 1
      // c4: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9392 ]
      // cc: lload 1
      // cd: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: return
   }

   private void _/* $VF was: 0*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/36.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9393 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9394 ]
      // 00f: land
      // 010: lstore 3
      // 011: pop2
      // 012: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 015: astore 5
      // 017: aload 0
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9395 ]
      // 01b: lload 1
      // 01c: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9396 ]
      // 024: lload 1
      // 025: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 6
      // 02c: aload 6
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9397 ]
      // 031: lload 1
      // 032: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ifeq 17e
      // 03a: aload 6
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9398 ]
      // 03f: lload 1
      // 040: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: checkcast dev/krypton/0A
      // 048: astore 7
      // 04a: aload 5
      // 04c: ifnull 19c
      // 04f: aload 0
      // 050: lload 1
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9399 ]
      // 054: lcmp
      // 055: ifge 0bb
      // 058: aload 5
      // 05a: ifnull 0bb
      // 05d: goto 064
      // 060: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9400 ]
      // 067: lload 1
      // 068: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9401 ]
      // 070: lload 1
      // 071: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: if_acmpne 0b3
      // 079: goto 080
      // 07c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07f: athrow
      // 080: aload 0
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9402 ]
      // 084: lload 1
      // 085: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 7
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9403 ]
      // 08f: lload 1
      // 090: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9404 ]
      // 098: lload 1
      // 099: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: pop
      // 09f: aload 5
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9405 ]
      // 0a4: lload 1
      // 0a5: lcmp
      // 0a6: ifle 17b
      // 0a9: ifnonnull 179
      // 0ac: goto 0b3
      // 0af: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: goto 0bb
      // 0b7: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ba: athrow
      // 0bb: aload 5
      // 0bd: ifnull 10c
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9406 ]
      // 0c3: lload 1
      // 0c4: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 7
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9407 ]
      // 0ce: lload 1
      // 0cf: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9408 ]
      // 0d7: lload 1
      // 0d8: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ifne 179
      // 0e0: goto 0e7
      // 0e3: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e6: athrow
      // 0e7: aload 0
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9409 ]
      // 0eb: lload 1
      // 0ec: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 7
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9410 ]
      // 0f6: lload 1
      // 0f7: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9411 ]
      // 0ff: lload 1
      // 100: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: goto 10c
      // 108: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10b: athrow
      // 10c: checkcast dev/krypton/2l
      // 10f: astore 8
      // 111: aload 0
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9412 ]
      // 115: lload 1
      // 116: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: aload 7
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9413 ]
      // 120: lload 1
      // 121: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 8
      // 128: aload 5
      // 12a: ifnull 139
      // 12d: ifnull 13c
      // 130: goto 137
      // 133: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 136: athrow
      // 137: aload 8
      // 139: goto 16f
      // 13c: aload 0
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9414 ]
      // 140: lload 1
      // 141: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/4P; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 7
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9415 ]
      // 14b: lload 1
      // 14c: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: lload 3
      // 152: dup2_x1
      // 153: pop2
      // 154: bipush 2
      // 155: anewarray 166
      // 158: dup_x1
      // 159: swap
      // 15a: bipush 1
      // 15b: swap
      // 15c: aastore
      // 15d: dup_x2
      // 15e: dup_x2
      // 15f: pop
      // 160: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 163: bipush 0
      // 164: swap
      // 165: aastore
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9416 ]
      // 169: lload 1
      // 16a: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9417 ]
      // 172: lload 1
      // 173: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: pop
      // 179: aload 5
      // 17b: ifnonnull 02c
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9418 ]
      // 181: lload 1
      // 182: lcmp
      // 183: iflt 19c
      // 186: aload 0
      // 187: aload 0
      // 188: bipush 1
      // 189: dup_x1
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9419 ]
      // 18d: lload 1
      // 18e: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9420 ]
      // 196: lload 1
      // 197: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: return
   }

   private void _/* $VF was: 3*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/36.a J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 09: astore 3
      // 0a: aload 0
      // 0b: aload 3
      // 0c: ifnull ea
      // 0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9421 ]
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9422 ]
      // 15: lload 1
      // 16: lcmp
      // 17: iflt 4c
      // 1a: lload 1
      // 1b: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9423 ]
      // 23: lload 1
      // 24: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: tableswitch 192 0 2 31 78 125
      // 44: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 47: athrow
      // 48: aload 0
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9424 ]
      // 4c: lload 1
      // 4d: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/function/Consumer; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: new java/util/HashSet
      // 55: dup
      // 56: aload 0
      // 57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9425 ]
      // 5a: lload 1
      // 5b: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: invokespecial java/util/HashSet.<init> (Ljava/util/Collection;)V
      // 63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9426 ]
      // 66: lload 1
      // 67: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c: aload 3
      // 6d: ifnonnull e9
      // 70: goto 77
      // 73: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 76: athrow
      // 77: aload 0
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9427 ]
      // 7b: lload 1
      // 7c: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/function/Consumer; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: new java/util/HashMap
      // 84: dup
      // 85: aload 0
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9428 ]
      // 89: lload 1
      // 8a: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: invokespecial java/util/HashMap.<init> (Ljava/util/Map;)V
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9429 ]
      // 95: lload 1
      // 96: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: aload 3
      // 9c: ifnonnull e9
      // 9f: goto a6
      // a2: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a5: athrow
      // a6: aload 0
      // a7: aload 3
      // a8: ifnull ea
      // ab: goto b2
      // ae: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b1: athrow
      // b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9430 ]
      // b5: lload 1
      // b6: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ifnull e9
      // be: goto c5
      // c1: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // c4: athrow
      // c5: aload 0
      // c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9431 ]
      // c9: lload 1
      // ca: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/function/Consumer; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: aload 0
      // d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9432 ]
      // d3: lload 1
      // d4: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9433 ]
      // dc: lload 1
      // dd: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: goto e9
      // e5: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e8: athrow
      // e9: aload 0
      // ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9434 ]
      // ed: lload 1
      // ee: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f3: return
   }

   private void _/* $VF was: 9*/(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/36.a J
      // 003: lload 1
      // 004: lxor
      // 005: lstore 1
      // 006: lload 1
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9435 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9436 ]
      // 00f: land
      // 010: lstore 3
      // 011: dup2
      // 012: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9437 ]
      // 015: lxor
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9438 ]
      // 019: land
      // 01a: lstore 5
      // 01c: pop2
      // 01d: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 020: astore 7
      // 022: aload 0
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9439 ]
      // 026: lload 1
      // 027: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: lload 3
      // 02d: bipush 1
      // 02e: anewarray 166
      // 031: dup_x2
      // 032: dup_x2
      // 033: pop
      // 034: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 037: bipush 0
      // 038: swap
      // 039: aastore
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9440 ]
      // 03d: lload 1
      // 03e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9441 ]
      // 046: lload 1
      // 047: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9442 ]
      // 04f: lload 1
      // 050: invokedynamic s (JJ)Ljava/util/Locale; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9443 ]
      // 058: lload 1
      // 059: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: astore 8
      // 060: aload 7
      // 062: ifnull 095
      // 065: aload 8
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9444 ]
      // 06a: lload 1
      // 06b: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ifeq 09a
      // 073: goto 07a
      // 076: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: aload 0
      // 07b: aload 0
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9445 ]
      // 07f: lload 1
      // 080: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9446 ]
      // 088: lload 1
      // 089: invokedynamic Ê (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: goto 095
      // 091: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: aload 7
      // 097: ifnonnull 156
      // 09a: new java/util/ArrayList
      // 09d: dup
      // 09e: invokespecial java/util/ArrayList.<init> ()V
      // 0a1: astore 9
      // 0a3: aload 0
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9447 ]
      // 0a7: lload 1
      // 0a8: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9448 ]
      // 0b0: lload 1
      // 0b1: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: astore 10
      // 0b8: aload 10
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9449 ]
      // 0bd: lload 1
      // 0be: invokedynamic Æ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ifeq 142
      // 0c6: aload 10
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9450 ]
      // 0cb: lload 1
      // 0cc: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: checkcast dev/krypton/0A
      // 0d4: astore 11
      // 0d6: aload 7
      // 0d8: ifnull 184
      // 0db: aload 11
      // 0dd: lload 5
      // 0df: bipush 1
      // 0e0: anewarray 166
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9451 ]
      // 0ef: lload 1
      // 0f0: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9452 ]
      // 0f8: lload 1
      // 0f9: invokedynamic s (JJ)Ljava/util/Locale; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9453 ]
      // 101: lload 1
      // 102: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 8
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9454 ]
      // 10c: lload 1
      // 10d: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 7
      // 114: ifnull 13c
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11d: athrow
      // 11e: ifeq 13d
      // 121: goto 128
      // 124: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 127: athrow
      // 128: aload 9
      // 12a: aload 11
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9455 ]
      // 12f: lload 1
      // 130: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: goto 13c
      // 138: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13b: athrow
      // 13c: pop
      // 13d: aload 7
      // 13f: ifnonnull 0b8
      // 142: lload 1
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9456 ]
      // 146: lcmp
      // 147: ifge 184
      // 14a: aload 0
      // 14b: aload 9
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9457 ]
      // 150: lload 1
      // 151: invokedynamic Ê (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: aload 0
      // 157: aload 0
      // 158: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 748 ]
      // 15b: dup2_x1
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9458 ]
      // 15f: lload 1
      // 160: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9459 ]
      // 168: lload 1
      // 169: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 0
      // 16f: aload 0
      // 170: bipush 1
      // 171: dup_x1
      // 172: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9460 ]
      // 175: lload 1
      // 176: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9461 ]
      // 17e: lload 1
      // 17f: invokedynamic Ê (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: return
   }

   private void _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",9462>()) & (long)Constants.cl<"c",9463>();
      double var10001 = i<"ü">(this, (long)Constants.cl<"c",9464>(), var2) + var4;
      double var10003 = (double)Constants.cd<"c",749>();
      Object[] var10006 = new Object[]{null, null, null, i<"ü">(this, (long)Constants.cl<"c",9465>(), var2)};
      var10006[2] = var10003;
      var10006[1] = var6;
      var10006[0] = var10001;
      i<"Ê">(this, i<"Ì">(var10006, (long)Constants.cl<"c",9466>(), var2), (long)Constants.cl<"c",9467>(), var2);
      i<"Ê">(this, i<"Ì">((long)Constants.cl<"c",9468>(), var2), (long)Constants.cl<"c",9469>(), var2);
   }

   private void _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      var2 = a ^ var2;
      long var10001 = (var2 ^ (long)Constants.cl<"c",9470>()) & (long)Constants.cl<"c",9471>();
      int var6 = (int)(var10001 >>> 56);
      long var7 = var10001 << 8 >>> 8;
      long var9 = (var2 ^ (long)Constants.cl<"c",9472>()) & (long)Constants.cl<"c",9473>();
      double var10000 = (double)Constants.cd<"c",750>();
      double var14 = i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9474>(), var2), (long)Constants.cl<"c",9475>(), var2);
      byte var10003 = (byte)var6;
      Object[] var10006 = new Object[]{null, var7};
      var10006[0] = Integer.valueOf(var10003);
      double var11 = i<"Ì">(var10000, var14 - i<"Æ">(this, var10006, (long)Constants.cl<"c",9476>(), var2), (long)Constants.cl<"c",9477>(), var2);
      double var10002 = (
            var4
               - i<"ü">(this, (long)Constants.cl<"c",9478>(), var2)
               - i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9479>(), var2), (long)Constants.cl<"c",9480>(), var2)
         )
         / var11
         * i<"ü">(this, (long)Constants.cl<"c",9481>(), var2);
      double var10004 = (double)Constants.cd<"c",751>();
      Object[] var10007 = new Object[]{null, null, null, i<"ü">(this, (long)Constants.cl<"c",9482>(), var2)};
      var10007[2] = var10004;
      var10007[1] = var9;
      var10007[0] = var10002;
      double var15 = i<"Ì">(var10007, (long)Constants.cl<"c",9483>(), var2);
      i<"Ê">(this, var15, (long)Constants.cl<"c",9484>(), var2);
      i<"Ê">(this, var15, (long)Constants.cl<"c",9485>(), var2);
      i<"Ê">(this, i<"Ì">((long)Constants.cl<"c",9486>(), var2), (long)Constants.cl<"c",9487>(), var2);
   }

   private 0A _/* $VF was: 1*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/36.a J
      // 0f: lload 3
      // 10: lxor
      // 11: lstore 3
      // 12: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 15: astore 5
      // 17: aload 1
      // 18: bipush 0
      // 19: aaload
      // 1a: checkcast dev/krypton/0w
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9488 ]
      // 20: lload 3
      // 21: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: astore 6
      // 28: aload 6
      // 2a: aload 5
      // 2c: ifnull c4
      // 2f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1031 ]
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9489 ]
      // 35: lload 3
      // 36: lxor
      // 37: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9490 ]
      // 3f: lload 3
      // 40: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ifne 83
      // 48: goto 4f
      // 4b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4e: athrow
      // 4f: aload 6
      // 51: aload 5
      // 53: ifnull c4
      // 56: goto 5d
      // 59: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5c: athrow
      // 5d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1032 ]
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9491 ]
      // 63: lload 3
      // 64: lxor
      // 65: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9492 ]
      // 6d: lload 3
      // 6e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ifne 83
      // 76: goto 7d
      // 79: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7c: athrow
      // 7d: aconst_null
      // 7e: areturn
      // 7f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 82: athrow
      // 83: aload 0
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9493 ]
      // 87: lload 3
      // 88: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: aload 6
      // 8f: aload 6
      // 91: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1033 ]
      // 94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9494 ]
      // 97: lload 3
      // 98: lxor
      // 99: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9495 ]
      // a1: lload 3
      // a2: invokedynamic Æ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: bipush 1
      // a8: iadd
      // a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9496 ]
      // ac: lload 3
      // ad: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9497 ]
      // b5: lload 3
      // b6: invokedynamic Ì (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9498 ]
      // be: lload 3
      // bf: invokedynamic Æ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: checkcast dev/krypton/0A
      // c7: areturn
   }

   @Override
   protected boolean _/* $VF was: 7*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 3
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 4
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast dev/krypton/0w
      // 01c: astore 9
      // 01e: dup
      // 01f: bipush 5
      // 020: aaload
      // 021: checkcast java/lang/Double
      // 024: invokevirtual java/lang/Double.doubleValue ()D
      // 027: dstore 6
      // 029: dup
      // 02a: bipush 1
      // 02b: aaload
      // 02c: checkcast java/lang/Integer
      // 02f: invokevirtual java/lang/Integer.intValue ()I
      // 032: istore 8
      // 034: pop
      // 035: lload 2
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9499 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9500 ]
      // 03e: land
      // 03f: lstore 10
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9501 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9502 ]
      // 049: land
      // 04a: lstore 12
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9503 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9504 ]
      // 054: land
      // 055: dup2
      // 056: bipush 56
      // 058: lushr
      // 059: l2i
      // 05a: istore 14
      // 05c: dup2
      // 05d: bipush 8
      // 05f: lshl
      // 060: bipush 8
      // 062: lushr
      // 063: lstore 15
      // 065: pop2
      // 066: dup2
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9505 ]
      // 06a: lxor
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9506 ]
      // 06e: land
      // 06f: lstore 17
      // 071: dup2
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9507 ]
      // 075: lxor
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9508 ]
      // 079: land
      // 07a: lstore 19
      // 07c: pop2
      // 07d: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 080: astore 21
      // 082: iload 8
      // 084: aload 21
      // 086: ifnull 0dd
      // 089: ifne 1bc
      // 08c: goto 093
      // 08f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 092: athrow
      // 093: aload 0
      // 094: aload 21
      // 096: lload 2
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9509 ]
      // 09a: lcmp
      // 09b: ifge 0fb
      // 09e: ifnull 0e1
      // 0a1: goto 0a8
      // 0a4: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a7: athrow
      // 0a8: lload 17
      // 0aa: dload 4
      // 0ac: dload 6
      // 0ae: bipush 3
      // 0af: anewarray 166
      // 0b2: dup_x2
      // 0b3: dup_x2
      // 0b4: pop
      // 0b5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b8: bipush 2
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c1: bipush 1
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x2
      // 0c5: dup_x2
      // 0c6: pop
      // 0c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ca: bipush 0
      // 0cb: swap
      // 0cc: aastore
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9510 ]
      // 0d0: lload 2
      // 0d1: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: goto 0dd
      // 0d9: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0dc: athrow
      // 0dd: ifeq 1bc
      // 0e0: aload 0
      // 0e1: iload 14
      // 0e3: i2b
      // 0e4: lload 15
      // 0e6: bipush 2
      // 0e7: anewarray 166
      // 0ea: dup_x2
      // 0eb: dup_x2
      // 0ec: pop
      // 0ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f0: bipush 1
      // 0f1: swap
      // 0f2: aastore
      // 0f3: dup_x1
      // 0f4: swap
      // 0f5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f8: bipush 0
      // 0f9: swap
      // 0fa: aastore
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9511 ]
      // 0fe: lload 2
      // 0ff: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: dstore 22
      // 106: aload 0
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9512 ]
      // 10a: lload 2
      // 10b: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9513 ]
      // 113: lload 2
      // 114: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 0
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9514 ]
      // 11d: lload 2
      // 11e: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 0
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9515 ]
      // 127: lload 2
      // 128: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ddiv
      // 12e: aload 0
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9516 ]
      // 132: lload 2
      // 133: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9517 ]
      // 13b: lload 2
      // 13c: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: dload 22
      // 143: dsub
      // 144: dmul
      // 145: dadd
      // 146: dstore 24
      // 148: aload 0
      // 149: dload 6
      // 14b: aload 21
      // 14d: ifnull 189
      // 150: dload 24
      // 152: dcmpl
      // 153: iflt 187
      // 156: goto 15d
      // 159: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15c: athrow
      // 15d: dload 6
      // 15f: dload 24
      // 161: aload 21
      // 163: ifnull 18c
      // 166: goto 16d
      // 169: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16c: athrow
      // 16d: dload 22
      // 16f: dadd
      // 170: dcmpg
      // 171: ifge 187
      // 174: goto 17b
      // 177: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17a: athrow
      // 17b: dload 6
      // 17d: dload 24
      // 17f: dsub
      // 180: goto 18d
      // 183: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 186: athrow
      // 187: dload 22
      // 189: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 752 ]
      // 18c: ddiv
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9518 ]
      // 190: lload 2
      // 191: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: aload 0
      // 197: lload 19
      // 199: dload 6
      // 19b: bipush 2
      // 19c: anewarray 166
      // 19f: dup_x2
      // 1a0: dup_x2
      // 1a1: pop
      // 1a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a5: bipush 1
      // 1a6: swap
      // 1a7: aastore
      // 1a8: dup_x2
      // 1a9: dup_x2
      // 1aa: pop
      // 1ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1ae: bipush 0
      // 1af: swap
      // 1b0: aastore
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9519 ]
      // 1b4: lload 2
      // 1b5: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: bipush 1
      // 1bb: ireturn
      // 1bc: aload 9
      // 1be: ifnonnull 1c9
      // 1c1: aconst_null
      // 1c2: goto 1e9
      // 1c5: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: aload 0
      // 1ca: aload 9
      // 1cc: lload 10
      // 1ce: bipush 2
      // 1cf: anewarray 166
      // 1d2: dup_x2
      // 1d3: dup_x2
      // 1d4: pop
      // 1d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d8: bipush 1
      // 1d9: swap
      // 1da: aastore
      // 1db: dup_x1
      // 1dc: swap
      // 1dd: bipush 0
      // 1de: swap
      // 1df: aastore
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9520 ]
      // 1e3: lload 2
      // 1e4: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/0A; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: astore 22
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9521 ]
      // 1ee: lload 2
      // 1ef: lcmp
      // 1f0: iflt 1fe
      // 1f3: aload 22
      // 1f5: ifnonnull 1fe
      // 1f8: bipush 0
      // 1f9: ireturn
      // 1fa: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fd: athrow
      // 1fe: iload 8
      // 200: aload 21
      // 202: ifnull 26b
      // 205: bipush 1
      // 206: if_icmpne 26a
      // 209: goto 210
      // 20c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 20f: athrow
      // 210: aload 0
      // 211: aload 21
      // 213: lload 2
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9522 ]
      // 217: lcmp
      // 218: ifge 25f
      // 21b: ifnull 249
      // 21e: goto 225
      // 221: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 224: athrow
      // 225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9523 ]
      // 228: lload 2
      // 229: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9524 ]
      // 231: lload 2
      // 232: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: if_acmpne 26a
      // 23a: goto 241
      // 23d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 240: athrow
      // 241: aload 0
      // 242: goto 249
      // 245: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 248: athrow
      // 249: lload 12
      // 24b: aload 22
      // 24d: bipush 2
      // 24e: anewarray 166
      // 251: dup_x1
      // 252: swap
      // 253: bipush 1
      // 254: swap
      // 255: aastore
      // 256: dup_x2
      // 257: dup_x2
      // 258: pop
      // 259: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25c: bipush 0
      // 25d: swap
      // 25e: aastore
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9525 ]
      // 262: lload 2
      // 263: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: bipush 1
      // 269: ireturn
      // 26a: bipush 0
      // 26b: ireturn
   }

   public boolean method_25403(class_11909 param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/36.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9526 ]
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9527 ]
      // 0f: lxor
      // 10: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9528 ]
      // 13: land
      // 14: lstore 8
      // 16: pop2
      // 17: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 1a: astore 10
      // 1c: aload 0
      // 1d: aload 10
      // 1f: ifnull 48
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9529 ]
      // 25: lload 6
      // 27: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 753 ]
      // 2f: dcmpg
      // 30: ifge 47
      // 33: goto 3a
      // 36: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 39: athrow
      // 3a: aload 0
      // 3b: aload 1
      // 3c: dload 2
      // 3d: dload 4
      // 3f: invokespecial dev/krypton/3M.method_25403 (Lnet/minecraft/class_11909;DD)Z
      // 42: ireturn
      // 43: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 46: athrow
      // 47: aload 0
      // 48: aload 1
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9530 ]
      // 4c: lload 6
      // 4e: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9531 ]
      // 56: lload 6
      // 58: invokedynamic s (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9532 ]
      // 60: lload 6
      // 62: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9533 ]
      // 6a: lload 6
      // 6c: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: i2d
      // 72: dmul
      // 73: aload 0
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9534 ]
      // 77: lload 6
      // 79: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: ddiv
      // 7f: lload 8
      // 81: dup2_x2
      // 82: pop2
      // 83: bipush 2
      // 84: anewarray 166
      // 87: dup_x2
      // 88: dup_x2
      // 89: pop
      // 8a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 8d: bipush 1
      // 8e: swap
      // 8f: aastore
      // 90: dup_x2
      // 91: dup_x2
      // 92: pop
      // 93: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 96: bipush 0
      // 97: swap
      // 98: aastore
      // 99: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9535 ]
      // 9c: lload 6
      // 9e: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: bipush 1
      // a4: ireturn
   }

   public boolean method_25406(class_11909 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/36.a J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9536 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9537 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9538 ]
      // 11: land
      // 12: lstore 4
      // 14: pop2
      // 15: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 18: astore 6
      // 1a: aload 0
      // 1b: aload 6
      // 1d: ifnull 42
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9539 ]
      // 23: lload 2
      // 24: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 754 ]
      // 2c: dcmpg
      // 2d: ifge 41
      // 30: goto 37
      // 33: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 36: athrow
      // 37: aload 0
      // 38: aload 1
      // 39: invokespecial dev/krypton/3M.method_25406 (Lnet/minecraft/class_11909;)Z
      // 3c: ireturn
      // 3d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: aload 0
      // 42: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 755 ]
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9540 ]
      // 48: lload 2
      // 49: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 756 ]
      // 51: dstore 7
      // 53: aload 0
      // 54: aload 0
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9541 ]
      // 58: lload 2
      // 59: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: dload 7
      // 60: ddiv
      // 61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9542 ]
      // 64: lload 2
      // 65: invokedynamic Ì (DJJ)J bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: l2d
      // 6b: dload 7
      // 6d: dmul
      // 6e: lload 4
      // 70: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 757 ]
      // 73: aload 0
      // 74: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9543 ]
      // 77: lload 2
      // 78: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: bipush 4
      // 7e: anewarray 166
      // 81: dup_x2
      // 82: dup_x2
      // 83: pop
      // 84: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 87: bipush 3
      // 88: swap
      // 89: aastore
      // 8a: dup_x2
      // 8b: dup_x2
      // 8c: pop
      // 8d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 90: bipush 2
      // 91: swap
      // 92: aastore
      // 93: dup_x2
      // 94: dup_x2
      // 95: pop
      // 96: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 99: bipush 1
      // 9a: swap
      // 9b: aastore
      // 9c: dup_x2
      // 9d: dup_x2
      // 9e: pop
      // 9f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a2: bipush 0
      // a3: swap
      // a4: aastore
      // a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9544 ]
      // a8: lload 2
      // a9: invokedynamic Ì (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9545 ]
      // b1: lload 2
      // b2: invokedynamic Ê (Ljava/lang/Object;DJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: bipush 1
      // b8: ireturn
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
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 4
      // 0c: dup
      // 0d: bipush 3
      // 0e: aaload
      // 0f: checkcast java/lang/Double
      // 12: invokevirtual java/lang/Double.doubleValue ()D
      // 15: dstore 8
      // 17: pop
      // 18: lload 4
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9546 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9547 ]
      // 22: land
      // 23: lstore 10
      // 25: pop2
      // 26: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 29: astore 12
      // 2b: aload 0
      // 2c: aload 12
      // 2e: ifnull 4d
      // 31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9548 ]
      // 34: lload 4
      // 36: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: ifnull 8b
      // 3e: goto 45
      // 41: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 44: athrow
      // 45: aload 0
      // 46: goto 4d
      // 49: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4c: athrow
      // 4d: aload 12
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9549 ]
      // 52: lload 4
      // 54: lcmp
      // 55: ifle b3
      // 58: ifnull 92
      // 5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9550 ]
      // 5e: lload 4
      // 60: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: aload 1
      // 66: bipush 0
      // 67: aaload
      // 68: checkcast java/lang/Double
      // 6b: invokevirtual java/lang/Double.doubleValue ()D
      // 6e: aload 1
      // 6f: bipush 2
      // 70: aaload
      // 71: checkcast java/lang/Double
      // 74: invokevirtual java/lang/Double.doubleValue ()D
      // 77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9551 ]
      // 7a: lload 4
      // 7c: invokedynamic Æ (Ljava/lang/Object;DDJJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ifne 91
      // 84: goto 8b
      // 87: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8a: athrow
      // 8b: bipush 0
      // 8c: ireturn
      // 8d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 90: athrow
      // 91: aload 0
      // 92: dload 8
      // 94: dneg
      // 95: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 758 ]
      // 98: dmul
      // 99: lload 10
      // 9b: dup2_x2
      // 9c: pop2
      // 9d: bipush 2
      // 9e: anewarray 166
      // a1: dup_x2
      // a2: dup_x2
      // a3: pop
      // a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // a7: bipush 1
      // a8: swap
      // a9: aastore
      // aa: dup_x2
      // ab: dup_x2
      // ac: pop
      // ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b0: bipush 0
      // b1: swap
      // b2: aastore
      // b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9552 ]
      // b6: lload 4
      // b8: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: bipush 1
      // be: ireturn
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/0w
      // 011: astore 4
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9553 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9554 ]
      // 01d: land
      // 01e: lstore 5
      // 020: pop2
      // 021: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 024: astore 7
      // 026: aload 0
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9555 ]
      // 02a: lload 2
      // 02b: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ifnull 06a
      // 033: aload 4
      // 035: aload 7
      // 037: ifnull 071
      // 03a: goto 041
      // 03d: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9556 ]
      // 044: lload 2
      // 045: invokedynamic Æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1034 ]
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9557 ]
      // 050: lload 2
      // 051: lxor
      // 052: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9558 ]
      // 05a: lload 2
      // 05b: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ifne 06f
      // 063: goto 06a
      // 066: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 069: athrow
      // 06a: return
      // 06b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06e: athrow
      // 06f: aload 4
      // 071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9559 ]
      // 074: lload 2
      // 075: invokedynamic Æ (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: astore 8
      // 07c: aload 8
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9560 ]
      // 081: lload 2
      // 082: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9561 ]
      // 08a: lload 2
      // 08b: lcmp
      // 08c: iflt 117
      // 08f: aload 7
      // 091: ifnull 117
      // 094: aload 0
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9562 ]
      // 098: lload 2
      // 099: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9563 ]
      // 0a1: lload 2
      // 0a2: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: dcmpg
      // 0a8: ifge 105
      // 0ab: goto 0b2
      // 0ae: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: aload 8
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9564 ]
      // 0b8: lload 2
      // 0b9: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 0
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9565 ]
      // 0c2: lload 2
      // 0c3: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9566 ]
      // 0cb: lload 2
      // 0cc: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: dsub
      // 0d2: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 759 ]
      // 0d5: dsub
      // 0d6: lload 5
      // 0d8: dup2_x2
      // 0d9: pop2
      // 0da: bipush 2
      // 0db: anewarray 166
      // 0de: dup_x2
      // 0df: dup_x2
      // 0e0: pop
      // 0e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e4: bipush 1
      // 0e5: swap
      // 0e6: aastore
      // 0e7: dup_x2
      // 0e8: dup_x2
      // 0e9: pop
      // 0ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ed: bipush 0
      // 0ee: swap
      // 0ef: aastore
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9567 ]
      // 0f3: lload 2
      // 0f4: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 7
      // 0fb: ifnonnull 17c
      // 0fe: goto 105
      // 101: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 104: athrow
      // 105: aload 8
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9568 ]
      // 10a: lload 2
      // 10b: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: goto 117
      // 113: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 116: athrow
      // 117: aload 0
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9569 ]
      // 11b: lload 2
      // 11c: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9570 ]
      // 124: lload 2
      // 125: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: dcmpl
      // 12b: ifle 17c
      // 12e: aload 0
      // 12f: aload 8
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9571 ]
      // 134: lload 2
      // 135: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 0
      // 13b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9572 ]
      // 13e: lload 2
      // 13f: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9573 ]
      // 147: lload 2
      // 148: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: dsub
      // 14e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 760 ]
      // 151: dadd
      // 152: lload 5
      // 154: dup2_x2
      // 155: pop2
      // 156: bipush 2
      // 157: anewarray 166
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 160: bipush 1
      // 161: swap
      // 162: aastore
      // 163: dup_x2
      // 164: dup_x2
      // 165: pop
      // 166: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 169: bipush 0
      // 16a: swap
      // 16b: aastore
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9574 ]
      // 16f: lload 2
      // 170: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: goto 17c
      // 178: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17b: athrow
      // 17c: return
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
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9575 ]
      // 11: lxor
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9576 ]
      // 15: land
      // 16: lstore 4
      // 18: dup2
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9577 ]
      // 1c: lxor
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9578 ]
      // 20: land
      // 21: lstore 6
      // 23: pop2
      // 24: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 27: astore 8
      // 29: aload 0
      // 2a: aload 8
      // 2c: ifnull 61
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9579 ]
      // 32: lload 2
      // 33: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: lload 4
      // 3a: bipush 1
      // 3b: anewarray 166
      // 3e: dup_x2
      // 3f: dup_x2
      // 40: pop
      // 41: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 44: bipush 0
      // 45: swap
      // 46: aastore
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9580 ]
      // 4a: lload 2
      // 4b: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifne 60
      // 53: goto 5a
      // 56: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 59: athrow
      // 5a: bipush 0
      // 5b: ireturn
      // 5c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5f: athrow
      // 60: aload 0
      // 61: lload 6
      // 63: aconst_null
      // 64: bipush 2
      // 65: anewarray 166
      // 68: dup_x1
      // 69: swap
      // 6a: bipush 1
      // 6b: swap
      // 6c: aastore
      // 6d: dup_x2
      // 6e: dup_x2
      // 6f: pop
      // 70: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 73: bipush 0
      // 74: swap
      // 75: aastore
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9581 ]
      // 79: lload 2
      // 7a: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: bipush 1
      // 80: ireturn
   }

   @Override
   protected boolean _/* $VF was: 0*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 2
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 2
      // 015: dup
      // 016: bipush 3
      // 017: aaload
      // 018: checkcast java/lang/Boolean
      // 01b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 01e: istore 5
      // 020: pop
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9582 ]
      // 026: lxor
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9583 ]
      // 02a: land
      // 02b: lstore 6
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9584 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9585 ]
      // 035: land
      // 036: lstore 8
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9586 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9587 ]
      // 040: land
      // 041: lstore 10
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9588 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9589 ]
      // 04b: land
      // 04c: lstore 12
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9590 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9591 ]
      // 056: land
      // 057: lstore 14
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9592 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9593 ]
      // 061: land
      // 062: lstore 16
      // 064: pop2
      // 065: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 068: astore 18
      // 06a: iload 5
      // 06c: aload 18
      // 06e: ifnull 11c
      // 071: ifeq 0fa
      // 074: goto 07b
      // 077: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07a: athrow
      // 07b: iload 2
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9594 ]
      // 07f: lload 3
      // 080: lcmp
      // 081: iflt 11c
      // 084: aload 18
      // 086: ifnull 11c
      // 089: goto 090
      // 08c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08f: athrow
      // 090: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1035 ]
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9595 ]
      // 096: lload 3
      // 097: lxor
      // 098: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: if_icmpne 0fa
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: lload 14
      // 0aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1036 ]
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9596 ]
      // 0b0: lload 3
      // 0b1: lxor
      // 0b2: invokedynamic d (IJ)Ljava/lang/String; bsm=dev/krypton/36.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: bipush 2
      // 0b8: anewarray 166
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
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9597 ]
      // 0cc: lload 3
      // 0cd: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: aload 0
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9598 ]
      // 0d6: lload 3
      // 0d7: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: lload 12
      // 0de: bipush 1
      // 0df: anewarray 166
      // 0e2: dup_x2
      // 0e3: dup_x2
      // 0e4: pop
      // 0e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e8: bipush 0
      // 0e9: swap
      // 0ea: aastore
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9599 ]
      // 0ee: lload 3
      // 0ef: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: bipush 1
      // 0f5: ireturn
      // 0f6: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9600 ]
      // 0fe: lload 3
      // 0ff: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/3_; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: lload 8
      // 106: bipush 1
      // 107: anewarray 166
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9601 ]
      // 116: lload 3
      // 117: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 18
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9602 ]
      // 121: lload 3
      // 122: lcmp
      // 123: iflt 13d
      // 126: ifnull 13b
      // 129: ifeq 139
      // 12c: goto 133
      // 12f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 132: athrow
      // 133: bipush 0
      // 134: ireturn
      // 135: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 138: athrow
      // 139: iload 5
      // 13b: aload 18
      // 13d: ifnull 1b5
      // 140: ifeq 1b4
      // 143: goto 14a
      // 146: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 149: athrow
      // 14a: iload 2
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9603 ]
      // 14e: lload 3
      // 14f: lcmp
      // 150: ifle 1b5
      // 153: aload 18
      // 155: ifnull 1b5
      // 158: goto 15f
      // 15b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15e: athrow
      // 15f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1037 ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9604 ]
      // 165: lload 3
      // 166: lxor
      // 167: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: if_icmpne 1b4
      // 16f: goto 176
      // 172: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 175: athrow
      // 176: aload 0
      // 177: aload 18
      // 179: ifnull 1a7
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 182: athrow
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9605 ]
      // 186: lload 3
      // 187: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9606 ]
      // 18f: lload 3
      // 190: invokedynamic s (JJ)Ldev/krypton/43; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: if_acmpeq 1b4
      // 198: goto 19f
      // 19b: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 19e: athrow
      // 19f: aload 0
      // 1a0: goto 1a7
      // 1a3: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a6: athrow
      // 1a7: lload 16
      // 1a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9607 ]
      // 1ac: lload 3
      // 1ad: invokedynamic Æ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: bipush 1
      // 1b3: ireturn
      // 1b4: iload 2
      // 1b5: aload 18
      // 1b7: ifnull 21a
      // 1ba: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1038 ]
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9608 ]
      // 1c0: lload 3
      // 1c1: lxor
      // 1c2: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: if_icmpeq 1fd
      // 1ca: goto 1d1
      // 1cd: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d0: athrow
      // 1d1: iload 2
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9609 ]
      // 1d5: lload 3
      // 1d6: lcmp
      // 1d7: iflt 21a
      // 1da: aload 18
      // 1dc: ifnull 21a
      // 1df: goto 1e6
      // 1e2: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e5: athrow
      // 1e6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 1039 ]
      // 1e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9610 ]
      // 1ec: lload 3
      // 1ed: lxor
      // 1ee: invokedynamic e (IJ)I bsm=dev/krypton/36.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: if_icmpne 252
      // 1f6: goto 1fd
      // 1f9: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fc: athrow
      // 1fd: aload 0
      // 1fe: aload 18
      // 200: ifnull 245
      // 203: goto 20a
      // 206: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 209: athrow
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9611 ]
      // 20d: lload 3
      // 20e: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: goto 21a
      // 216: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 219: athrow
      // 21a: ifeq 23d
      // 21d: aload 0
      // 21e: aload 18
      // 220: ifnull 245
      // 223: goto 22a
      // 226: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 229: athrow
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9612 ]
      // 22d: lload 3
      // 22e: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ifnonnull 252
      // 236: goto 23d
      // 239: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 23c: athrow
      // 23d: aload 0
      // 23e: goto 245
      // 241: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 244: athrow
      // 245: lload 6
      // 247: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9613 ]
      // 24a: lload 3
      // 24b: invokedynamic Æ (Ljava/lang/Object;JJJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: bipush 1
      // 251: ireturn
      // 252: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 761 ]
      // 255: dstore 19
      // 257: aload 0
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9614 ]
      // 25b: lload 3
      // 25c: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: ifnonnull 26e
      // 264: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 762 ]
      // 267: goto 295
      // 26a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 26d: athrow
      // 26e: bipush 1
      // 26f: aload 0
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9615 ]
      // 273: lload 3
      // 274: invokedynamic ü (Ljava/lang/Object;JJ)Ldev/krypton/1C; bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9616 ]
      // 27c: lload 3
      // 27d: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: dload 19
      // 284: ddiv
      // 285: d2i
      // 286: bipush 1
      // 287: isub
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9617 ]
      // 28b: lload 3
      // 28c: invokedynamic Ì (IIJJ)I bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: i2d
      // 292: dload 19
      // 294: dmul
      // 295: dstore 21
      // 297: iload 2
      // 298: aload 18
      // 29a: ifnull 3a0
      // 29d: tableswitch 251 266 269 83 35 134 193
      // 2bc: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2bf: athrow
      // 2c0: aload 0
      // 2c1: lload 10
      // 2c3: dload 21
      // 2c5: bipush 2
      // 2c6: anewarray 166
      // 2c9: dup_x2
      // 2ca: dup_x2
      // 2cb: pop
      // 2cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2cf: bipush 1
      // 2d0: swap
      // 2d1: aastore
      // 2d2: dup_x2
      // 2d3: dup_x2
      // 2d4: pop
      // 2d5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2d8: bipush 0
      // 2d9: swap
      // 2da: aastore
      // 2db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9618 ]
      // 2de: lload 3
      // 2df: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: aload 18
      // 2e6: ifnonnull 3a1
      // 2e9: goto 2f0
      // 2ec: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ef: athrow
      // 2f0: aload 0
      // 2f1: dload 21
      // 2f3: dneg
      // 2f4: lload 10
      // 2f6: dup2_x2
      // 2f7: pop2
      // 2f8: bipush 2
      // 2f9: anewarray 166
      // 2fc: dup_x2
      // 2fd: dup_x2
      // 2fe: pop
      // 2ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 302: bipush 1
      // 303: swap
      // 304: aastore
      // 305: dup_x2
      // 306: dup_x2
      // 307: pop
      // 308: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30b: bipush 0
      // 30c: swap
      // 30d: aastore
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9619 ]
      // 311: lload 3
      // 312: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: aload 18
      // 319: ifnonnull 3a1
      // 31c: goto 323
      // 31f: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 322: athrow
      // 323: aload 0
      // 324: aload 0
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9620 ]
      // 328: lload 3
      // 329: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: dneg
      // 32f: lload 10
      // 331: dup2_x2
      // 332: pop2
      // 333: bipush 2
      // 334: anewarray 166
      // 337: dup_x2
      // 338: dup_x2
      // 339: pop
      // 33a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 33d: bipush 1
      // 33e: swap
      // 33f: aastore
      // 340: dup_x2
      // 341: dup_x2
      // 342: pop
      // 343: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 346: bipush 0
      // 347: swap
      // 348: aastore
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9621 ]
      // 34c: lload 3
      // 34d: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: aload 18
      // 354: ifnonnull 3a1
      // 357: goto 35e
      // 35a: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 35d: athrow
      // 35e: aload 0
      // 35f: aload 0
      // 360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9622 ]
      // 363: lload 3
      // 364: invokedynamic ü (Ljava/lang/Object;JJ)D bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 369: lload 10
      // 36b: dup2_x2
      // 36c: pop2
      // 36d: bipush 2
      // 36e: anewarray 166
      // 371: dup_x2
      // 372: dup_x2
      // 373: pop
      // 374: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 377: bipush 1
      // 378: swap
      // 379: aastore
      // 37a: dup_x2
      // 37b: dup_x2
      // 37c: pop
      // 37d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 380: bipush 0
      // 381: swap
      // 382: aastore
      // 383: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 9623 ]
      // 386: lload 3
      // 387: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/36.i (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: aload 18
      // 38e: ifnonnull 3a1
      // 391: goto 398
      // 394: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 397: athrow
      // 398: bipush 0
      // 399: goto 3a0
      // 39c: invokestatic dev/krypton/36.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 39f: athrow
      // 3a0: ireturn
      // 3a1: bipush 1
      // 3a2: ireturn
   }

   private void _/* $VF was: 9*/(long var1, Object var3, 2l var4) {
      var1 = a ^ var1;
      i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9624>(), var1), var3, var4, (long)Constants.cl<"c",9625>(), var1);
      i<"Æ">(i<"ü">(this, (long)Constants.cl<"c",9626>(), var1), var3, (long)Constants.cl<"c",9627>(), var1);
      i<"Ê">(this, (boolean)d<"e">((int)Constants.ci<"c",1040>(), (long)Constants.cl<"c",9628>() ^ var1), (long)Constants.cl<"c",9629>(), var1);
   }

   private void _/* $VF was: 0*/(long var1, 0A var3) {
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",9630>()) & (long)Constants.cl<"c",9631>();
      i<"Æ">(this, new Object[]{var4, var3}, (long)Constants.cl<"c",9632>(), var1);
   }

   private void _/* $VF was: 5*/(long var1, 0A var3) {
      var1 = a ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",9633>()) & (long)Constants.cl<"c",9634>();
      i<"Æ">(this, new Object[]{var4, var3}, (long)Constants.cl<"c",9635>(), var1);
   }

   private void _/* $VF was: 6*/(int var1, short var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long var6 = (var4 ^ (long)Constants.cl<"c",9636>()) & (long)Constants.cl<"c",9637>();
      Object[] var10004 = new Object[]{null, 1};
      var10004[0] = var6;
      i<"Æ">(this, var10004, (long)Constants.cl<"c",9638>(), var4);
   }

   private void _/* $VF was: 7*/(long var1) {
      var1 = a ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",9639>()) & (long)Constants.cl<"c",9640>();
      Object[] var10004 = new Object[]{null, 0};
      var10004[0] = var3;
      i<"Æ">(this, var10004, (long)Constants.cl<"c",9641>(), var1);
   }

   static {
      long var31 = a ^ 127494759914303L;
      long var33 = (var31 ^ -4557597761794793195L) & 1953768047264488442L;
      long var35 = (var31 ^ -8002326550373265497L) & 5335847775158008317L;
      c();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[36];
      int var27 = 0;
      String var26 = "kòiÊË®w<QY\u0099\u0094ék\u0015]\u0018Ù\fÄüÜ\u0013\u0014½q)\b>¥1\u000eÞÍëÅ\u0013ú@\u0087ª\u0018jdÄÍ£(i\u009eI{l;LpûS\u008b:íwDsï:\u0010\u0098\u0014$è¡^\u0010ëþT*\u008bú.}c\u0010\u001dp@\u009d8¸\u008a\u009b\u008f,ÿéqÛÉk G4\u001b/U\u008d\u001fïB\u001bø¦\u00adoÁñ`ZiÐþë\u0097é\u0091ß\"}\"ôèf(\u00813À\u0094\u00ad tlÊ÷\u0004{vØë\u001d¦R¿\u0091\u0097¥ë_\u0014\u0094\u0096´à5Î\u0002þ,\u001e\u008eâ³'\u0083\u0010§¿K\u001bµ[!\u001aî?\u0087\u007f¾\u0011 r\u0010£W \u0081üE®\u008bÍ9\u0011mÚ>\u001cÏ\u0010-\u0007?&\u00800-¡\u000fÜ\u0002\u00ad ,Ê¤(\u009f\u00922+\u0099çºÇÄN\u009c»ý\u00adNç\u008bvxJkÜòl5¡-!eçpQz Hñ×T)U\u0010ü÷\u0096ºNZ²çX\u0015TÐâ<¬¾\u0010uï\u001fW1*GÊÅ@y]\u009b\u0017h[\u0018\u0086P\u0091µ\u0093\u0088¯B²[u\u0090\u001fùåã\u0000`©½Iº\u0083®0ïmaÑ <é ~\u0012âõ\u0088\u0097é\u0014\u0004ª»\u0083:\r,©\u0099 Ê\u008dË¬ :\u0096´\u00875H\u0099Ë\u009ebÐý³Úvq=\u0010}\u0085¿öd\u00050øñÔ3\u001fc?\u0099\u0080\u0010\n ÿûI«\u0014c\u009eá¢H\u0097\u0004RÇ ¿dí\u0089@\u008e\u0010\u0083üY\t\u008f\u009c\u0080ÓüÂA ¯¿\u009ehå§p\u0016¼\u0081÷®Ä@x\u0085ù s;1³B`¡\u0005\u0083Lª\f¢Ö¬¢\u000b?>\u0019ÈEë\r^§O\u009fÈ}¼/ë\u0092¬\u0002f©ÒM\u008a\u0017`^\u0087{õ\u0001©¸Y\u001c\u000f!\u0011P;\u001c\u001d9\u0010wjq\u001cÒ.P¬mñ£Àz\u009eàb \u000fÆ´\u00130\u000eÅ¬\u0019åM\u00ad\u008f$À¤8LA\u0082\u001b¿OHÖ\"Q\u0017'iE\u0087 ý\u007f(°¯\u0010]ïÛ=°´\u001f\u008fÛ\u0099\u0016Þ»\u0092Í\u0013_6kq\u008apªt\u001c\u0005PQixX1\u0082ºÆ©7\u0095ý\fÈ\\¹àÞøÌ\u0091õ$Í\u0002/ùz½ÊE\u0018o`Á¾{4Ø\u0012\u0014ò Å½,d)'\u000f\u0010\u001dÓÛÒ*\u0083Õ\u0004ñ\u00ad7l\u0083\u001am»Ôµ\u0007l[\u0011ÑAÛÒ|{ð\u0010\u00139æ$\u0089\u0010áõ[ð9D1~4ß k\u0003\u001eÐ\u0082u¦ÚbX®\u009c\u0099\u0087ON\u0012ÎyD\u0010°³òÝ'vì\u0007Æ\u001cï\u00109ç¬«3ë\u0094ãÅÁé4÷ú;úP]Hlz õ\u0019c'BÆgÃÂ\u007fGÏhÕ^\u0089iÅBñsHEt9IéBª|3¼¨\u0015\u001cÎ;R\u000fz¼>àkÀJ\u0096Ü\f8Èåü=Ê\u0015\u008d\u0015qìÐ;\u0092à}êÿw? É\u0095¥#\u0003\u0018\u0093Ä\u001eÎß1rÆ\u0094\u0016\n«³Y\u001fãa¶oZ-\u001dð\u0082 \u009a\u0017¶ÀAÖ\r\u000f\u0095®fÈÀ\u009aEBohP\n2L6K6\u0085W^×\u008c\u0098ê \u0012ÄêÞ\u008c.\u00ad|}u\u008cºQLo\u0013ù¥\u0095û\u009foÔ´\u0084\r\u0094oÔE»\u0084\u0018üYßê°\u001dA\u008eKócÇ}\nj\u008eW`_W»§©ó(«Y sÝR^L1\u001c$S`A(I èöµVÛ2\u008e·\u0085SæÈß\u008e\u0090\b}ÍRFÇ\u0084\u000b\u0010,À\u008aI\u0015þÝÑ;î*ö\u0005\u0093#ô\u0010ÊCæ\u0085QÚü\u0007Ü\\}å\u0083Kù\u0005";
      int var28 = "kòiÊË®w<QY\u0099\u0094ék\u0015]\u0018Ù\fÄüÜ\u0013\u0014½q)\b>¥1\u000eÞÍëÅ\u0013ú@\u0087ª\u0018jdÄÍ£(i\u009eI{l;LpûS\u008b:íwDsï:\u0010\u0098\u0014$è¡^\u0010ëþT*\u008bú.}c\u0010\u001dp@\u009d8¸\u008a\u009b\u008f,ÿéqÛÉk G4\u001b/U\u008d\u001fïB\u001bø¦\u00adoÁñ`ZiÐþë\u0097é\u0091ß\"}\"ôèf(\u00813À\u0094\u00ad tlÊ÷\u0004{vØë\u001d¦R¿\u0091\u0097¥ë_\u0014\u0094\u0096´à5Î\u0002þ,\u001e\u008eâ³'\u0083\u0010§¿K\u001bµ[!\u001aî?\u0087\u007f¾\u0011 r\u0010£W \u0081üE®\u008bÍ9\u0011mÚ>\u001cÏ\u0010-\u0007?&\u00800-¡\u000fÜ\u0002\u00ad ,Ê¤(\u009f\u00922+\u0099çºÇÄN\u009c»ý\u00adNç\u008bvxJkÜòl5¡-!eçpQz Hñ×T)U\u0010ü÷\u0096ºNZ²çX\u0015TÐâ<¬¾\u0010uï\u001fW1*GÊÅ@y]\u009b\u0017h[\u0018\u0086P\u0091µ\u0093\u0088¯B²[u\u0090\u001fùåã\u0000`©½Iº\u0083®0ïmaÑ <é ~\u0012âõ\u0088\u0097é\u0014\u0004ª»\u0083:\r,©\u0099 Ê\u008dË¬ :\u0096´\u00875H\u0099Ë\u009ebÐý³Úvq=\u0010}\u0085¿öd\u00050øñÔ3\u001fc?\u0099\u0080\u0010\n ÿûI«\u0014c\u009eá¢H\u0097\u0004RÇ ¿dí\u0089@\u008e\u0010\u0083üY\t\u008f\u009c\u0080ÓüÂA ¯¿\u009ehå§p\u0016¼\u0081÷®Ä@x\u0085ù s;1³B`¡\u0005\u0083Lª\f¢Ö¬¢\u000b?>\u0019ÈEë\r^§O\u009fÈ}¼/ë\u0092¬\u0002f©ÒM\u008a\u0017`^\u0087{õ\u0001©¸Y\u001c\u000f!\u0011P;\u001c\u001d9\u0010wjq\u001cÒ.P¬mñ£Àz\u009eàb \u000fÆ´\u00130\u000eÅ¬\u0019åM\u00ad\u008f$À¤8LA\u0082\u001b¿OHÖ\"Q\u0017'iE\u0087 ý\u007f(°¯\u0010]ïÛ=°´\u001f\u008fÛ\u0099\u0016Þ»\u0092Í\u0013_6kq\u008apªt\u001c\u0005PQixX1\u0082ºÆ©7\u0095ý\fÈ\\¹àÞøÌ\u0091õ$Í\u0002/ùz½ÊE\u0018o`Á¾{4Ø\u0012\u0014ò Å½,d)'\u000f\u0010\u001dÓÛÒ*\u0083Õ\u0004ñ\u00ad7l\u0083\u001am»Ôµ\u0007l[\u0011ÑAÛÒ|{ð\u0010\u00139æ$\u0089\u0010áõ[ð9D1~4ß k\u0003\u001eÐ\u0082u¦ÚbX®\u009c\u0099\u0087ON\u0012ÎyD\u0010°³òÝ'vì\u0007Æ\u001cï\u00109ç¬«3ë\u0094ãÅÁé4÷ú;úP]Hlz õ\u0019c'BÆgÃÂ\u007fGÏhÕ^\u0089iÅBñsHEt9IéBª|3¼¨\u0015\u001cÎ;R\u000fz¼>àkÀJ\u0096Ü\f8Èåü=Ê\u0015\u008d\u0015qìÐ;\u0092à}êÿw? É\u0095¥#\u0003\u0018\u0093Ä\u001eÎß1rÆ\u0094\u0016\n«³Y\u001fãa¶oZ-\u001dð\u0082 \u009a\u0017¶ÀAÖ\r\u000f\u0095®fÈÀ\u009aEBohP\n2L6K6\u0085W^×\u008c\u0098ê \u0012ÄêÞ\u008c.\u00ad|}u\u008cºQLo\u0013ù¥\u0095û\u009foÔ´\u0084\r\u0094oÔE»\u0084\u0018üYßê°\u001dA\u008eKócÇ}\nj\u008eW`_W»§©ó(«Y sÝR^L1\u001c$S`A(I èöµVÛ2\u008e·\u0085SæÈß\u008e\u0090\b}ÍRFÇ\u0084\u000b\u0010,À\u008aI\u0015þÝÑ;î*ö\u0005\u0093#ô\u0010ÊCæ\u0085QÚü\u0007Ü\\}å\u0083Kù\u0005"
         .length();
      char var25 = 16;
      int var39 = -1;

      label72:
      while (true) {
         String var40 = var26.substring(++var39, var39 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var40.getBytes("ISO-8859-1"));
            String var54 = b(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var54;
                  if ((var39 += var25) >= var28) {
                     b = var29;
                     h = new String[36];
                     o = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[20];
                     int var14 = 0;
                     String var15 = ".\u0099Ê\u009b3A'ý\u0095 kyØ\u0016\u009a:Wnò«p;P©9?5ïáw\u0088Ûå¹\u0002/\u0090ï÷Aý\u008b\u0016á\u0000ÏKMáý7-3\u0019S\u0016²\u0086¢Ç|NW\u0011\u0091Xdè×¬º\u0012\u008d}Æ\u0000Däß\u0097¬\u0000\u009cnúm\f\u0001ÞÂ\u00adFU\u0007Ñ0\u0086` \f\u009d\u0001\u0018CTÕàuOÐsÔ\u0087~öF\u0019rë½ÍÇ:qe¹&µó\nÍñÍ\u008c\u0088EÇäÏðr\u0085c.";
                     int var16 = ".\u0099Ê\u009b3A'ý\u0095 kyØ\u0016\u009a:Wnò«p;P©9?5ïáw\u0088Ûå¹\u0002/\u0090ï÷Aý\u008b\u0016á\u0000ÏKMáý7-3\u0019S\u0016²\u0086¢Ç|NW\u0011\u0091Xdè×¬º\u0012\u008d}Æ\u0000Däß\u0097¬\u0000\u009cnúm\f\u0001ÞÂ\u00adFU\u0007Ñ0\u0086` \f\u009d\u0001\u0018CTÕàuOÐsÔ\u0087~öF\u0019rë½ÍÇ:qe¹&µó\nÍñÍ\u008c\u0088EÇäÏðr\u0085c."
                        .length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var43 = var17;
                        var10001 = var14++;
                        long var58 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var62 = -1;

                        while (true) {
                           long var19 = var58;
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
                           long var66 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var62) {
                              case 0:
                                 var43[var10001] = var66;
                                 if (var13 >= var16) {
                                    j = var17;
                                    n = new Integer[20];
                                    u = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "VýiÏL2ø\u0007\u0016¹]ÛÃ\u009eºË";
                                    int var5 = "VýiÏL2ø\u0007\u0016¹]ÛÃ\u009eºË".length();
                                    byte var2 = 0;

                                    do {
                                       int var51 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var51, var2).getBytes("ISO-8859-1");
                                       var51 = var3++;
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
                                       var66 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var65 = -1;
                                       var6[var51] = var66;
                                    } while (var2 < var5);

                                    p = var6;
                                    t = new Long[2];
                                    9Q = new 2l(
                                       d<"e">(16662, 5156528072591652335L ^ var31),
                                       d<"e">(19750, 3696684745022323158L ^ var31),
                                       d<"e">(6213, 2940650721781410999L ^ var31),
                                       d<"e">(7659, 451004819391244575L ^ var31),
                                       var35
                                    );
                                    9V = new 2l(
                                       d<"e">(6213, 2940650721781410999L ^ var31),
                                       d<"e">(6213, 2940650721781410999L ^ var31),
                                       var33,
                                       d<"e">(6213, 2940650721781410999L ^ var31)
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var43[var10001] = var66;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "\u0082°Þb\u0095\u0083.\u009c\u0095å\f|ñÖ\u00ad\u00ad";
                                 var16 = "\u0082°Þb\u0095\u0083.\u009c\u0095å\f|ñÖ\u00ad\u00ad".length();
                                 var13 = 0;
                           }

                           byte var50 = var13;
                           var13 += 8;
                           var18 = var15.substring(var50, var13).getBytes("ISO-8859-1");
                           var43 = var17;
                           var10001 = var14++;
                           var58 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var62 = 0;
                        }
                     }
                  }

                  var25 = var26.charAt(var39);
                  break;
               default:
                  var29[var27++] = var54;
                  if ((var39 += var25) < var28) {
                     var25 = var26.charAt(var39);
                     continue label72;
                  }

                  var26 = "4SãÅÆo¡S`6\u009fR\u0002b]r\u0010:,a¡\u00867{>¿\u008f\u009føÊôÛÆ";
                  var28 = "4SãÅÆo¡S`6\u009fR\u0002b]r\u0010:,a¡\u00867{>¿\u008f\u009føÊôÛÆ".length();
                  var25 = 16;
                  var39 = -1;
            }

            var40 = var26.substring(++var39, var39 + var25);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",1041>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",9642>()) ^ (int)Constants.ci<"c",1042>();
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",6000>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",6001>()),
                  new IvParameterSpec(new byte[8])
               };
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",6002>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes((String)Constants.cs<"c",6003>());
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
            (String)Constants.cs<"c",6004>() + (String)Constants.cs<"c",6005>() + var1 + (String)Constants.cs<"c",6006>() + var2.toString(), var5
         );
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",9643>()) ^ (int)Constants.ci<"c",1043>();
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
                  Cipher.getInstance((String)Constants.cs<"c",6007>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",6008>()),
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
            throw new RuntimeException((String)Constants.cs<"c",6009>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",1044>()) << 24
            | (var10[5] & (int)Constants.ci<"c",1045>()) << 16
            | (var10[6] & (int)Constants.ci<"c",1046>()) << 8
            | var10[7] & (int)Constants.ci<"c",1047>();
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
            (String)Constants.cs<"c",6010>() + (String)Constants.cs<"c",6011>() + var1 + (String)Constants.cs<"c",6012>() + var2.toString(), var5
         );
      }
   }

   private static long f(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",9644>()) ^ (int)Constants.ci<"c",1048>();
      if (t[var3] == null) {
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
         long var5 = p[var3];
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
         Object[] var9 = (Object[])u.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",6013>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",6014>()),
                  new IvParameterSpec(new byte[8])
               };
               u.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",6015>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",9645>()) << 56
            | (var10[1] & (long)Constants.cl<"c",9646>()) << 48
            | (var10[2] & (long)Constants.cl<"c",9647>()) << 40
            | (var10[3] & (long)Constants.cl<"c",9648>()) << 32
            | (var10[4] & (long)Constants.cl<"c",9649>()) << 24
            | (var10[5] & (long)Constants.cl<"c",9650>()) << 16
            | (var10[6] & (long)Constants.cl<"c",9651>()) << 8
            | var10[7] & (long)Constants.cl<"c",9652>();
         t[var3] = var15;
      }

      return t[var3];
   }

   private static long f(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = f(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",6016>() + (String)Constants.cs<"c",6017>() + var1 + (String)Constants.cs<"c",6018>() + var2.toString(), var5
         );
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (A[var4] != null) {
         return var4;
      } else {
         Object var5 = v[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 9;
               case 2 -> 25;
               case 3 -> 11;
               case 4 -> 56;
               case 5 -> 15;
               case 6 -> 10;
               case 7 -> 62;
               case 8 -> 57;
               case 9 -> 3;
               case 10 -> 55;
               case 11 -> 35;
               case 12 -> 1;
               case 13 -> 32;
               case 14 -> 39;
               case 15 -> 37;
               case 16 -> 51;
               case 17 -> 20;
               case 18 -> 61;
               case 19 -> 6;
               case 20 -> 34;
               case 21 -> 46;
               case 22 -> 30;
               case 23 -> 28;
               case 24 -> 50;
               case 25 -> 22;
               case 26 -> 27;
               case 27 -> 53;
               case 28 -> 60;
               case 29 -> 26;
               case 30 -> 31;
               case 31 -> 14;
               case 32 -> 2;
               case 33 -> 59;
               case 34 -> 58;
               case 35 -> 4;
               case 36 -> 19;
               case 37 -> 42;
               case 38 -> 48;
               case 39 -> 54;
               case 40 -> 13;
               case 41 -> 49;
               case 42 -> 0;
               case 43 -> 18;
               case 44 -> 44;
               case 45 -> 12;
               case 46 -> 38;
               case 47 -> 23;
               case 48 -> 40;
               case 49 -> 16;
               case 50 -> 63;
               case 51 -> 41;
               case 52 -> 8;
               case 53 -> 52;
               case 54 -> 5;
               case 55 -> 7;
               case 56 -> 36;
               case 57 -> 47;
               case 58 -> 33;
               case 59 -> 17;
               case 60 -> 45;
               case 61 -> 43;
               case 62 -> 24;
               default -> 29;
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

            A[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      Object[] var10000 = v;
      v[0] = (String)Constants.cs<"c",6019>();
      var10000[1] = (String)Constants.cs<"c",6020>();
      var10000[2] = (String)Constants.cs<"c",6021>();
      var10000[3] = (String)Constants.cs<"c",6022>();
      var10000[4] = (String)Constants.cs<"c",6023>();
      var10000[5] = boolean.class;
      A[5] = (String)Constants.cs<"c",6024>();
      var10000[6] = (String)Constants.cs<"c",6025>();
      var10000[7] = (String)Constants.cs<"c",6026>();
      var10000[8] = int.class;
      A[8] = (String)Constants.cs<"c",6027>();
      var10000[9] = (String)Constants.cs<"c",6028>();
      var10000[10] = (String)Constants.cs<"c",6029>();
      var10000[11] = (String)Constants.cs<"c",6030>();
      var10000[12] = (String)Constants.cs<"c",6031>();
      var10000[13] = (String)Constants.cs<"c",6032>();
      var10000[14] = void.class;
      A[14] = (String)Constants.cs<"c",6033>();
      var10000[15] = (String)Constants.cs<"c",6034>();
      var10000[16] = (String)Constants.cs<"c",6035>();
      var10000[17] = double.class;
      A[17] = (String)Constants.cs<"c",6036>();
      var10000[18] = (String)Constants.cs<"c",6037>();
      var10000[19] = (String)Constants.cs<"c",6038>();
      var10000[20] = (String)Constants.cs<"c",6039>();
      var10000[21] = (String)Constants.cs<"c",6040>();
      var10000[22] = (String)Constants.cs<"c",6041>();
      var10000[23] = long.class;
      A[23] = (String)Constants.cs<"c",6042>();
      var10000[24] = (String)Constants.cs<"c",6043>();
      var10000[25] = (String)Constants.cs<"c",6044>();
      var10000[26] = (String)Constants.cs<"c",6045>();
      var10000[27] = (String)Constants.cs<"c",6046>();
      var10000[28] = (String)Constants.cs<"c",6047>();
      var10000[29] = (String)Constants.cs<"c",6048>();
      var10000[30] = (String)Constants.cs<"c",6049>();
      var10000[31] = (String)Constants.cs<"c",6050>();
      var10000[32] = (String)Constants.cs<"c",6051>();
      var10000[33] = (String)Constants.cs<"c",6052>();
      var10000[34] = (String)Constants.cs<"c",6053>();
      var10000[35] = (String)Constants.cs<"c",6054>();
      var10000[36] = (String)Constants.cs<"c",6055>();
      var10000[37] = (String)Constants.cs<"c",6056>();
      var10000[38] = (String)Constants.cs<"c",6057>();
      var10000[39] = (String)Constants.cs<"c",6058>();
      var10000[40] = (String)Constants.cs<"c",6059>();
      var10000[41] = (String)Constants.cs<"c",6060>();
      var10000[42] = (String)Constants.cs<"c",6061>();
      var10000[43] = (String)Constants.cs<"c",6062>();
      var10000[44] = (String)Constants.cs<"c",6063>();
      var10000[45] = (String)Constants.cs<"c",6064>();
      var10000[46] = (String)Constants.cs<"c",6065>();
      var10000[47] = float.class;
      A[47] = (String)Constants.cs<"c",6066>();
      var10000[48] = (String)Constants.cs<"c",6067>();
      var10000[49] = (String)Constants.cs<"c",6068>();
      var10000[50] = (String)Constants.cs<"c",6069>();
      var10000[51] = (String)Constants.cs<"c",6070>();
      var10000[52] = (String)Constants.cs<"c",6071>();
      var10000[53] = (String)Constants.cs<"c",6072>();
      var10000[54] = (String)Constants.cs<"c",6073>();
      var10000[55] = (String)Constants.cs<"c",6074>();
      var10000[56] = (String)Constants.cs<"c",6075>();
      var10000[57] = (String)Constants.cs<"c",6076>();
      var10000[58] = (String)Constants.cs<"c",6077>();
      var10000[59] = (String)Constants.cs<"c",6078>();
      var10000[60] = char.class;
      A[60] = (String)Constants.cs<"c",6079>();
      var10000[61] = (String)Constants.cs<"c",6080>();
      var10000[62] = (String)Constants.cs<"c",6081>();
      var10000[63] = (String)Constants.cs<"c",6082>();
      var10000[64] = (String)Constants.cs<"c",6083>();
      var10000[65] = (String)Constants.cs<"c",6084>();
      var10000[66] = (String)Constants.cs<"c",6085>();
      var10000[67] = (String)Constants.cs<"c",6086>();
      var10000[68] = (String)Constants.cs<"c",6087>();
      var10000[69] = (String)Constants.cs<"c",6088>();
      var10000[70] = (String)Constants.cs<"c",6089>();
      var10000[71] = (String)Constants.cs<"c",6090>();
      var10000[72] = (String)Constants.cs<"c",6091>();
      var10000[73] = (String)Constants.cs<"c",6092>();
      var10000[74] = (String)Constants.cs<"c",6093>();
      var10000[75] = (String)Constants.cs<"c",6094>();
      var10000[76] = (String)Constants.cs<"c",6095>();
      var10000[77] = (String)Constants.cs<"c",6096>();
      var10000[78] = (String)Constants.cs<"c",6097>();
      var10000[79] = (String)Constants.cs<"c",6098>();
      var10000[80] = (String)Constants.cs<"c",6099>();
      var10000[81] = (String)Constants.cs<"c",6100>();
      var10000[82] = (String)Constants.cs<"c",6101>();
      var10000[83] = (String)Constants.cs<"c",6102>();
      var10000[84] = (String)Constants.cs<"c",6103>();
      var10000[85] = (String)Constants.cs<"c",6104>();
      var10000[86] = (String)Constants.cs<"c",6105>();
      var10000[87] = (String)Constants.cs<"c",6106>();
      var10000[88] = (String)Constants.cs<"c",6107>();
      var10000[89] = (String)Constants.cs<"c",6108>();
      var10000[90] = (String)Constants.cs<"c",6109>();
      var10000[91] = (String)Constants.cs<"c",6110>();
      var10000[92] = (String)Constants.cs<"c",6111>();
      var10000[93] = (String)Constants.cs<"c",6112>();
      var10000[94] = (String)Constants.cs<"c",6113>();
      var10000[95] = (String)Constants.cs<"c",6114>();
      var10000[96] = (String)Constants.cs<"c",6115>();
      var10000[97] = (String)Constants.cs<"c",6116>();
      var10000[98] = (String)Constants.cs<"c",6117>();
      var10000[99] = (String)Constants.cs<"c",6118>();
      var10000[100] = (String)Constants.cs<"c",6119>();
      var10000[101] = (String)Constants.cs<"c",6120>();
      var10000[102] = (String)Constants.cs<"c",6121>();
      var10000[103] = (String)Constants.cs<"c",6122>();
      var10000[104] = (String)Constants.cs<"c",6123>();
      var10000[105] = (String)Constants.cs<"c",6124>();
      var10000[106] = (String)Constants.cs<"c",6125>();
      var10000[107] = (String)Constants.cs<"c",6126>();
      var10000[108] = (String)Constants.cs<"c",6127>();
      var10000[109] = (String)Constants.cs<"c",6128>();
      var10000[110] = (String)Constants.cs<"c",6129>();
      var10000[111] = (String)Constants.cs<"c",6130>();
      var10000[112] = (String)Constants.cs<"c",6131>();
      var10000[113] = (String)Constants.cs<"c",6132>();
      var10000[114] = (String)Constants.cs<"c",6133>();
      var10000[115] = (String)Constants.cs<"c",6134>();
      var10000[116] = (String)Constants.cs<"c",6135>();
      var10000[117] = (String)Constants.cs<"c",6136>();
      var10000[118] = (String)Constants.cs<"c",6137>();
      var10000[119] = (String)Constants.cs<"c",6138>();
      var10000[120] = (String)Constants.cs<"c",6139>();
      var10000[121] = (String)Constants.cs<"c",6140>();
      var10000[122] = (String)Constants.cs<"c",6141>();
      var10000[123] = (String)Constants.cs<"c",6142>();
      var10000[124] = (String)Constants.cs<"c",6143>();
      var10000[125] = (String)Constants.cs<"c",6144>();
      var10000[126] = (String)Constants.cs<"c",6145>();
      var10000[127] = (String)Constants.cs<"c",6146>();
      var10000[128] = (String)Constants.cs<"c",6147>();
      var10000[129] = (String)Constants.cs<"c",6148>();
      var10000[130] = (String)Constants.cs<"c",6149>();
      var10000[131] = (String)Constants.cs<"c",6150>();
      var10000[132] = (String)Constants.cs<"c",6151>();
      var10000[133] = (String)Constants.cs<"c",6152>();
      var10000[134] = (String)Constants.cs<"c",6153>();
      var10000[135] = (String)Constants.cs<"c",6154>();
      var10000[136] = (String)Constants.cs<"c",6155>();
      var10000[137] = (String)Constants.cs<"c",6156>();
      var10000[138] = (String)Constants.cs<"c",6157>();
      var10000[139] = (String)Constants.cs<"c",6158>();
      var10000[140] = (String)Constants.cs<"c",6159>();
      var10000[141] = (String)Constants.cs<"c",6160>();
      var10000[142] = (String)Constants.cs<"c",6161>();
      var10000[143] = (String)Constants.cs<"c",6162>();
      var10000[144] = (String)Constants.cs<"c",6163>();
      var10000[145] = (String)Constants.cs<"c",6164>();
      var10000[146] = (String)Constants.cs<"c",6165>();
      var10000[147] = (String)Constants.cs<"c",6166>();
      var10000[148] = (String)Constants.cs<"c",6167>();
      var10000[149] = (String)Constants.cs<"c",6168>();
      var10000[150] = (String)Constants.cs<"c",6169>();
      var10000[151] = (String)Constants.cs<"c",6170>();
      var10000[152] = (String)Constants.cs<"c",6171>();
      var10000[153] = (String)Constants.cs<"c",6172>();
      var10000[154] = (String)Constants.cs<"c",6173>();
      var10000[155] = (String)Constants.cs<"c",6174>();
      var10000[156] = (String)Constants.cs<"c",6175>();
      var10000[157] = (String)Constants.cs<"c",6176>();
      var10000[158] = (String)Constants.cs<"c",6177>();
      var10000[159] = (String)Constants.cs<"c",6178>();
      var10000[160] = (String)Constants.cs<"c",6179>();
      var10000[161] = (String)Constants.cs<"c",6180>();
      var10000[162] = (String)Constants.cs<"c",6181>();
      var10000[163] = (String)Constants.cs<"c",6182>();
      var10000[164] = (String)Constants.cs<"c",6183>();
      var10000[165] = (String)Constants.cs<"c",6184>();
      var10000[166] = (String)Constants.cs<"c",6185>();
      var10000[167] = (String)Constants.cs<"c",6186>();
      var10000[168] = (String)Constants.cs<"c",6187>();
      var10000[169] = (String)Constants.cs<"c",6188>();
      var10000[170] = (String)Constants.cs<"c",6189>();
      var10000[171] = (String)Constants.cs<"c",6190>();
      var10000[172] = (String)Constants.cs<"c",6191>();
      var10000[173] = (String)Constants.cs<"c",6192>();
      var10000[174] = (String)Constants.cs<"c",6193>();
      var10000[175] = (String)Constants.cs<"c",6194>();
      var10000[176] = (String)Constants.cs<"c",6195>();
      var10000[177] = (String)Constants.cs<"c",6196>();
      var10000[178] = (String)Constants.cs<"c",6197>();
      var10000[179] = (String)Constants.cs<"c",6198>();
      var10000[180] = (String)Constants.cs<"c",6199>();
      var10000[181] = (String)Constants.cs<"c",6200>();
      var10000[182] = (String)Constants.cs<"c",6201>();
      var10000[183] = (String)Constants.cs<"c",6202>();
      var10000[184] = (String)Constants.cs<"c",6203>();
      var10000[185] = (String)Constants.cs<"c",6204>();
      var10000[186] = (String)Constants.cs<"c",6205>();
      var10000[187] = (String)Constants.cs<"c",6206>();
      var10000[188] = (String)Constants.cs<"c",6207>();
      var10000[189] = (String)Constants.cs<"c",6208>();
      var10000[190] = (String)Constants.cs<"c",6209>();
      var10000[191] = (String)Constants.cs<"c",6210>();
      var10000[192] = (String)Constants.cs<"c",6211>();
      var10000[193] = (String)Constants.cs<"c",6212>();
      var10000[194] = (String)Constants.cs<"c",6213>();
      var10000[195] = (String)Constants.cs<"c",6214>();
      var10000[196] = (String)Constants.cs<"c",6215>();
      var10000[197] = (String)Constants.cs<"c",6216>();
      var10000[198] = (String)Constants.cs<"c",6217>();
      var10000[199] = (String)Constants.cs<"c",6218>();
      var10000[200] = (String)Constants.cs<"c",6219>();
      var10000[201] = (String)Constants.cs<"c",6220>();
      var10000[202] = (String)Constants.cs<"c",6221>();
      var10000[203] = (String)Constants.cs<"c",6222>();
      var10000[204] = (String)Constants.cs<"c",6223>();
      var10000[205] = (String)Constants.cs<"c",6224>();
      var10000[206] = (String)Constants.cs<"c",6225>();
      var10000[207] = (String)Constants.cs<"c",6226>();
      var10000[208] = (String)Constants.cs<"c",6227>();
      var10000[209] = (String)Constants.cs<"c",6228>();
      var10000[210] = (String)Constants.cs<"c",6229>();
      var10000[211] = (String)Constants.cs<"c",6230>();
      var10000[212] = (String)Constants.cs<"c",6231>();
      var10000[213] = (String)Constants.cs<"c",6232>();
      var10000[214] = (String)Constants.cs<"c",6233>();
      var10000[215] = (String)Constants.cs<"c",6234>();
      var10000[216] = (String)Constants.cs<"c",6235>();
      var10000[217] = (String)Constants.cs<"c",6236>();
      var10000[218] = (String)Constants.cs<"c",6237>();
      var10000[219] = (String)Constants.cs<"c",6238>();
      var10000[220] = (String)Constants.cs<"c",6239>();
      var10000[221] = (String)Constants.cs<"c",6240>();
      var10000[222] = (String)Constants.cs<"c",6241>();
      var10000[223] = (String)Constants.cs<"c",6242>();
      var10000[224] = (String)Constants.cs<"c",6243>();
      var10000[225] = (String)Constants.cs<"c",6244>();
      var10000[226] = (String)Constants.cs<"c",6245>();
      var10000[227] = (String)Constants.cs<"c",6246>();
      var10000[228] = (String)Constants.cs<"c",6247>();
      var10000[229] = (String)Constants.cs<"c",6248>();
      var10000[230] = (String)Constants.cs<"c",6249>();
      var10000[231] = (String)Constants.cs<"c",6250>();
      var10000[232] = (String)Constants.cs<"c",6251>();
      var10000[233] = (String)Constants.cs<"c",6252>();
      var10000[234] = (String)Constants.cs<"c",6253>();
      var10000[235] = (String)Constants.cs<"c",6254>();
      var10000[236] = (String)Constants.cs<"c",6255>();
      var10000[237] = (String)Constants.cs<"c",6256>();
      var10000[238] = (String)Constants.cs<"c",6257>();
      var10000[239] = (String)Constants.cs<"c",6258>();
      var10000[240] = (String)Constants.cs<"c",6259>();
      var10000[241] = (String)Constants.cs<"c",6260>();
      var10000[242] = (String)Constants.cs<"c",6261>();
      var10000[243] = (String)Constants.cs<"c",6262>();
      var10000[244] = (String)Constants.cs<"c",6263>();
      var10000[245] = (String)Constants.cs<"c",6264>();
      var10000[246] = (String)Constants.cs<"c",6265>();
      var10000[247] = (String)Constants.cs<"c",6266>();
      var10000[248] = (String)Constants.cs<"c",6267>();
      var10000[249] = (String)Constants.cs<"c",6268>();
      var10000[250] = (String)Constants.cs<"c",6269>();
      var10000[251] = (String)Constants.cs<"c",6270>();
      var10000[252] = (String)Constants.cs<"c",6271>();
      var10000[253] = (String)Constants.cs<"c",6272>();
      var10000[254] = (String)Constants.cs<"c",6273>();
      var10000[(int)Constants.ci<"c",1049>()] = (String)Constants.cs<"c",6274>();
      var10000[(int)Constants.ci<"c",1050>()] = (String)Constants.cs<"c",6275>();
      var10000[(int)Constants.ci<"c",1051>()] = (String)Constants.cs<"c",6276>();
      var10000[(int)Constants.ci<"c",1052>()] = (String)Constants.cs<"c",6277>();
      var10000[(int)Constants.ci<"c",1053>()] = (String)Constants.cs<"c",6278>();
      var10000[(int)Constants.ci<"c",1054>()] = (String)Constants.cs<"c",6279>();
      var10000[(int)Constants.ci<"c",1055>()] = (String)Constants.cs<"c",6280>();
      var10000[(int)Constants.ci<"c",1056>()] = (String)Constants.cs<"c",6281>();
      var10000[(int)Constants.ci<"c",1057>()] = (String)Constants.cs<"c",6282>();
      var10000[(int)Constants.ci<"c",1058>()] = (String)Constants.cs<"c",6283>();
      var10000[(int)Constants.ci<"c",1059>()] = (String)Constants.cs<"c",6284>();
      var10000[(int)Constants.ci<"c",1060>()] = (String)Constants.cs<"c",6285>();
      var10000[(int)Constants.ci<"c",1061>()] = (String)Constants.cs<"c",6286>();
      var10000[(int)Constants.ci<"c",1062>()] = (String)Constants.cs<"c",6287>();
      var10000[(int)Constants.ci<"c",1063>()] = (String)Constants.cs<"c",6288>();
      var10000[(int)Constants.ci<"c",1064>()] = (String)Constants.cs<"c",6289>();
      var10000[(int)Constants.ci<"c",1065>()] = (String)Constants.cs<"c",6290>();
      var10000[(int)Constants.ci<"c",1066>()] = (String)Constants.cs<"c",6291>();
      var10000[(int)Constants.ci<"c",1067>()] = (String)Constants.cs<"c",6292>();
      var10000[(int)Constants.ci<"c",1068>()] = (String)Constants.cs<"c",6293>();
      var10000[(int)Constants.ci<"c",1069>()] = (String)Constants.cs<"c",6294>();
      var10000[(int)Constants.ci<"c",1070>()] = (String)Constants.cs<"c",6295>();
      var10000[(int)Constants.ci<"c",1071>()] = (String)Constants.cs<"c",6296>();
      var10000[(int)Constants.ci<"c",1072>()] = (String)Constants.cs<"c",6297>();
      var10000[(int)Constants.ci<"c",1073>()] = (String)Constants.cs<"c",6298>();
      var10000[(int)Constants.ci<"c",1074>()] = (String)Constants.cs<"c",6299>();
      var10000[(int)Constants.ci<"c",1075>()] = (String)Constants.cs<"c",6300>();
      var10000[(int)Constants.ci<"c",1076>()] = (String)Constants.cs<"c",6301>();
      var10000[(int)Constants.ci<"c",1077>()] = (String)Constants.cs<"c",6302>();
      var10000[(int)Constants.ci<"c",1078>()] = (String)Constants.cs<"c",6303>();
      var10000[(int)Constants.ci<"c",1079>()] = (String)Constants.cs<"c",6304>();
      var10000[(int)Constants.ci<"c",1080>()] = (String)Constants.cs<"c",6305>();
      var10000[(int)Constants.ci<"c",1081>()] = (String)Constants.cs<"c",6306>();
      var10000[(int)Constants.ci<"c",1082>()] = (String)Constants.cs<"c",6307>();
      var10000[(int)Constants.ci<"c",1083>()] = (String)Constants.cs<"c",6308>();
      var10000[(int)Constants.ci<"c",1084>()] = (String)Constants.cs<"c",6309>();
      var10000[(int)Constants.ci<"c",1085>()] = (String)Constants.cs<"c",6310>();
      var10000[(int)Constants.ci<"c",1086>()] = (String)Constants.cs<"c",6311>();
      var10000[(int)Constants.ci<"c",1087>()] = (String)Constants.cs<"c",6312>();
      var10000[(int)Constants.ci<"c",1088>()] = (String)Constants.cs<"c",6313>();
      var10000[(int)Constants.ci<"c",1089>()] = (String)Constants.cs<"c",6314>();
      var10000[(int)Constants.ci<"c",1090>()] = (String)Constants.cs<"c",6315>();
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(A[var4]);
            v[var4] = var5;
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = A[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               v[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     v[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",6316>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",6317>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = j((long)Constants.cl<"c",9653>(), 0L);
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = A[var4];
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
               v[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",6318>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",9654>(), 0L);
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
                     v[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",6319>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",6320>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",6321>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j((long)Constants.cl<"c",9655>(), 0L);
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
         if (var8 != 252 && var8 != 202 && var8 != 's' && var8 != 'v') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 204) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",6322>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",6323>()))
            .append((String)Constants.cs<"c",6324>())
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

   private static CallSite i(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",6325>() + (String)Constants.cs<"c",6326>() + var1 + (String)Constants.cs<"c",6327>() + var2.toString(), var5
         );
      }
   }
}
