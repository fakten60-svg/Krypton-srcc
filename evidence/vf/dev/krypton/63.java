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
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_5498;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public class 63 extends 5u {
   private static 63 84;
   public final Vector3d 6;
   public final Vector3d 8;
   private 4X 8m;
   private 4j 8p;
   public float 82;
   public float 8Q;
   public float 8A;
   public float 8D;
   private class_5498 8W;
   private double 8b;
   private boolean 8j;
   private boolean 8T;
   private boolean 8y;
   private boolean 3;
   private boolean 0;
   private boolean 2;
   private boolean 5;
   private boolean 86;
   private boolean 8u;
   private boolean 1;
   private boolean 4;
   private boolean 9;
   private static final long b = dev.krypton.d.a(-3172297988055260240L, 5578573891042892254L, MethodHandles.lookup().lookupClass()).a(185644321250192L);
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final Map i;
   private static final Object[] j = new Object[174];
   private static final String[] k = new String[174];

   public _3/* $VF was: 63*/(int var1, short var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",33705>()) & (long)Constants.cl<"c",33706>();
      super(var6);
      this.6 = new Vector3d();
      this.8 = new Vector3d();
   }

   public static 63 _/* $VF was: 8*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return c<"ù">((long)Constants.cl<"c",33707>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   private void _z/* $VF was: 6z*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",33708>()) & (long)Constants.cl<"c",33709>();
      c<"Ø">(
         c<"t">(c<"t">(c<"t">(this, (long)Constants.cl<"c",33710>(), var2), (long)Constants.cl<"c",33711>(), var2), (long)Constants.cl<"c",33712>(), var2),
         false,
         (long)Constants.cl<"c",33713>(),
         var2
      );
      c<"Ø">(
         c<"t">(c<"t">(c<"t">(this, (long)Constants.cl<"c",33714>(), var2), (long)Constants.cl<"c",33715>(), var2), (long)Constants.cl<"c",33716>(), var2),
         false,
         (long)Constants.cl<"c",33717>(),
         var2
      );
      c<"Ø">(
         c<"t">(c<"t">(c<"t">(this, (long)Constants.cl<"c",33718>(), var2), (long)Constants.cl<"c",33719>(), var2), (long)Constants.cl<"c",33720>(), var2),
         false,
         (long)Constants.cl<"c",33721>(),
         var2
      );
      c<"Ø">(
         c<"t">(c<"t">(c<"t">(this, (long)Constants.cl<"c",33722>(), var2), (long)Constants.cl<"c",33723>(), var2), (long)Constants.cl<"c",33724>(), var2),
         false,
         (long)Constants.cl<"c",33725>(),
         var2
      );
      c<"Ø">(
         c<"t">(c<"t">(c<"t">(this, (long)Constants.cl<"c",33726>(), var2), (long)Constants.cl<"c",33727>(), var2), (long)Constants.cl<"c",33728>(), var2),
         false,
         (long)Constants.cl<"c",33729>(),
         var2
      );
      Object[] var10003 = new Object[]{null, var4};
      var10003[0] = false;
      c<"H">(var10003, (long)Constants.cl<"c",33730>(), var2);
   }

   @3T
   public void _/* $VF was: 4*/(2a var1) {
      long var2 = b ^ (long)Constants.cl<"c",33731>();
      long var4 = (var2 ^ (long)Constants.cl<"c",33732>()) & (long)Constants.cl<"c",33733>();
      c<"Ø">(this, new Object[]{var4}, (long)Constants.cl<"c",33734>(), var2);
      c<"Ø">(c<"t">(this, (long)Constants.cl<"c",33735>(), var2), c<"t">(this, (long)Constants.cl<"c",33736>(), var2), (long)Constants.cl<"c",33737>(), var2);
      c<"Î">(this, c<"t">(this, (long)Constants.cl<"c",33738>(), var2), (long)Constants.cl<"c",33739>(), var2);
      c<"Î">(this, c<"t">(this, (long)Constants.cl<"c",33740>(), var2), (long)Constants.cl<"c",33741>(), var2);
   }

   @3T
   public void _/* $VF was: 7*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/63.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33742 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33743 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33744 ]
      // 011: land
      // 012: lstore 4
      // 014: pop2
      // 015: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 018: astore 6
      // 01a: aload 0
      // 01b: aload 6
      // 01d: ifnull 06a
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33745 ]
      // 023: lload 2
      // 024: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33746 ]
      // 02c: lload 2
      // 02d: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33747 ]
      // 035: lload 2
      // 036: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifeq 069
      // 03e: goto 045
      // 041: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 044: athrow
      // 045: aload 0
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33748 ]
      // 049: lload 2
      // 04a: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33749 ]
      // 052: lload 2
      // 053: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: bipush 1
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33750 ]
      // 05c: lload 2
      // 05d: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: goto 069
      // 065: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 068: athrow
      // 069: aload 0
      // 06a: aload 6
      // 06c: ifnull 0b8
      // 06f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33751 ]
      // 072: lload 2
      // 073: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_5498; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33752 ]
      // 07b: lload 2
      // 07c: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ifne 0b7
      // 084: goto 08b
      // 087: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08a: athrow
      // 08b: aload 0
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33753 ]
      // 08f: lload 2
      // 090: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33754 ]
      // 098: lload 2
      // 099: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33755 ]
      // 0a1: lload 2
      // 0a2: invokedynamic ù (JJ)Lnet/minecraft/class_5498; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33756 ]
      // 0aa: lload 2
      // 0ab: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: goto 0b7
      // 0b3: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: aload 6
      // 0ba: ifnull 0e3
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33757 ]
      // 0c0: lload 2
      // 0c1: invokedynamic t (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: lload 4
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33758 ]
      // 0cb: lload 2
      // 0cc: invokedynamic Ø (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifeq 286
      // 0d4: goto 0db
      // 0d7: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: goto 0e3
      // 0df: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e2: athrow
      // 0e3: aload 6
      // 0e5: ifnull 129
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33759 ]
      // 0eb: lload 2
      // 0ec: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifeq 128
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33760 ]
      // 0ff: lload 2
      // 100: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33761 ]
      // 108: lload 2
      // 109: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33762 ]
      // 111: lload 2
      // 112: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: bipush 1
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33763 ]
      // 11b: lload 2
      // 11c: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: goto 128
      // 124: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 127: athrow
      // 128: aload 0
      // 129: aload 6
      // 12b: ifnull 16f
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33764 ]
      // 131: lload 2
      // 132: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ifeq 16e
      // 13a: goto 141
      // 13d: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 140: athrow
      // 141: aload 0
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33765 ]
      // 145: lload 2
      // 146: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33766 ]
      // 14e: lload 2
      // 14f: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33767 ]
      // 157: lload 2
      // 158: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: bipush 1
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33768 ]
      // 161: lload 2
      // 162: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: goto 16e
      // 16a: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 16d: athrow
      // 16e: aload 0
      // 16f: aload 6
      // 171: ifnull 1b5
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33769 ]
      // 177: lload 2
      // 178: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ifeq 1b4
      // 180: goto 187
      // 183: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 186: athrow
      // 187: aload 0
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33770 ]
      // 18b: lload 2
      // 18c: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33771 ]
      // 194: lload 2
      // 195: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33772 ]
      // 19d: lload 2
      // 19e: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: bipush 1
      // 1a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33773 ]
      // 1a7: lload 2
      // 1a8: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: goto 1b4
      // 1b0: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b3: athrow
      // 1b4: aload 0
      // 1b5: aload 6
      // 1b7: ifnull 1fb
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33774 ]
      // 1bd: lload 2
      // 1be: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: ifeq 1fa
      // 1c6: goto 1cd
      // 1c9: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cc: athrow
      // 1cd: aload 0
      // 1ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33775 ]
      // 1d1: lload 2
      // 1d2: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33776 ]
      // 1da: lload 2
      // 1db: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33777 ]
      // 1e3: lload 2
      // 1e4: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: bipush 1
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33778 ]
      // 1ed: lload 2
      // 1ee: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: goto 1fa
      // 1f6: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1f9: athrow
      // 1fa: aload 0
      // 1fb: aload 6
      // 1fd: ifnull 241
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33779 ]
      // 203: lload 2
      // 204: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ifeq 240
      // 20c: goto 213
      // 20f: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 212: athrow
      // 213: aload 0
      // 214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33780 ]
      // 217: lload 2
      // 218: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33781 ]
      // 220: lload 2
      // 221: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33782 ]
      // 229: lload 2
      // 22a: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: bipush 1
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33783 ]
      // 233: lload 2
      // 234: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: goto 240
      // 23c: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 23f: athrow
      // 240: aload 0
      // 241: aload 6
      // 243: ifnull 261
      // 246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33784 ]
      // 249: lload 2
      // 24a: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ifeq 286
      // 252: goto 259
      // 255: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 258: athrow
      // 259: aload 0
      // 25a: goto 261
      // 25d: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 260: athrow
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33785 ]
      // 264: lload 2
      // 265: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33786 ]
      // 26d: lload 2
      // 26e: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33787 ]
      // 276: lload 2
      // 277: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: bipush 1
      // 27d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33788 ]
      // 280: lload 2
      // 281: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 426 ]
      // 289: aload 0
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33789 ]
      // 28d: lload 2
      // 28e: invokedynamic t (Ljava/lang/Object;JJ)F bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33790 ]
      // 296: lload 2
      // 297: invokedynamic H (FFJJ)Lnet/minecraft/class_243; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: astore 7
      // 29e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 427 ]
      // 2a1: aload 0
      // 2a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33791 ]
      // 2a5: lload 2
      // 2a6: invokedynamic t (Ljava/lang/Object;JJ)F bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 428 ]
      // 2ae: fadd
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33792 ]
      // 2b2: lload 2
      // 2b3: invokedynamic H (FFJJ)Lnet/minecraft/class_243; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: astore 8
      // 2ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2105 ]
      // 2bd: dstore 9
      // 2bf: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2106 ]
      // 2c2: dstore 11
      // 2c4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2107 ]
      // 2c7: dstore 13
      // 2c9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2108 ]
      // 2cc: dstore 15
      // 2ce: aload 0
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33793 ]
      // 2d2: lload 2
      // 2d3: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33794 ]
      // 2db: lload 2
      // 2dc: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33795 ]
      // 2e4: lload 2
      // 2e5: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33796 ]
      // 2ed: lload 2
      // 2ee: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: aload 6
      // 2f5: ifnull 308
      // 2f8: ifeq 307
      // 2fb: goto 302
      // 2fe: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 301: athrow
      // 302: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2109 ]
      // 305: dstore 15
      // 307: bipush 0
      // 308: istore 17
      // 30a: aload 0
      // 30b: aload 6
      // 30d: ifnull 363
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33797 ]
      // 313: lload 2
      // 314: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: ifeq 362
      // 31c: goto 323
      // 31f: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 322: athrow
      // 323: dload 9
      // 325: aload 7
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33798 ]
      // 32a: lload 2
      // 32b: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: dload 15
      // 332: dmul
      // 333: aload 0
      // 334: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33799 ]
      // 337: lload 2
      // 338: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: dmul
      // 33e: dadd
      // 33f: dstore 9
      // 341: dload 13
      // 343: aload 7
      // 345: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33800 ]
      // 348: lload 2
      // 349: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: dload 15
      // 350: dmul
      // 351: aload 0
      // 352: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33801 ]
      // 355: lload 2
      // 356: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: dmul
      // 35c: dadd
      // 35d: dstore 13
      // 35f: bipush 1
      // 360: istore 17
      // 362: aload 0
      // 363: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33802 ]
      // 366: lload 2
      // 367: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: aload 6
      // 36e: ifnull 3bb
      // 371: ifeq 3ba
      // 374: goto 37b
      // 377: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37a: athrow
      // 37b: dload 9
      // 37d: aload 7
      // 37f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33803 ]
      // 382: lload 2
      // 383: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: dload 15
      // 38a: dmul
      // 38b: aload 0
      // 38c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33804 ]
      // 38f: lload 2
      // 390: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 395: dmul
      // 396: dsub
      // 397: dstore 9
      // 399: dload 13
      // 39b: aload 7
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33805 ]
      // 3a0: lload 2
      // 3a1: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: dload 15
      // 3a8: dmul
      // 3a9: aload 0
      // 3aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33806 ]
      // 3ad: lload 2
      // 3ae: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: dmul
      // 3b4: dsub
      // 3b5: dstore 13
      // 3b7: bipush 1
      // 3b8: istore 17
      // 3ba: bipush 0
      // 3bb: istore 18
      // 3bd: aload 0
      // 3be: aload 6
      // 3c0: ifnull 416
      // 3c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33807 ]
      // 3c6: lload 2
      // 3c7: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: ifeq 415
      // 3cf: goto 3d6
      // 3d2: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d5: athrow
      // 3d6: dload 9
      // 3d8: aload 8
      // 3da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33808 ]
      // 3dd: lload 2
      // 3de: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: dload 15
      // 3e5: dmul
      // 3e6: aload 0
      // 3e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33809 ]
      // 3ea: lload 2
      // 3eb: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: dmul
      // 3f1: dadd
      // 3f2: dstore 9
      // 3f4: dload 13
      // 3f6: aload 8
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33810 ]
      // 3fb: lload 2
      // 3fc: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: dload 15
      // 403: dmul
      // 404: aload 0
      // 405: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33811 ]
      // 408: lload 2
      // 409: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: dmul
      // 40f: dadd
      // 410: dstore 13
      // 412: bipush 1
      // 413: istore 18
      // 415: aload 0
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33812 ]
      // 419: lload 2
      // 41a: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: aload 6
      // 421: ifnull 46f
      // 424: ifeq 46d
      // 427: goto 42e
      // 42a: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 42d: athrow
      // 42e: dload 9
      // 430: aload 8
      // 432: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33813 ]
      // 435: lload 2
      // 436: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43b: dload 15
      // 43d: dmul
      // 43e: aload 0
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33814 ]
      // 442: lload 2
      // 443: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: dmul
      // 449: dsub
      // 44a: dstore 9
      // 44c: dload 13
      // 44e: aload 8
      // 450: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33815 ]
      // 453: lload 2
      // 454: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: dload 15
      // 45b: dmul
      // 45c: aload 0
      // 45d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33816 ]
      // 460: lload 2
      // 461: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: dmul
      // 467: dsub
      // 468: dstore 13
      // 46a: bipush 1
      // 46b: istore 18
      // 46d: iload 17
      // 46f: aload 6
      // 471: ifnull 4cc
      // 474: ifeq 4b6
      // 477: goto 47e
      // 47a: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47d: athrow
      // 47e: iload 18
      // 480: aload 6
      // 482: ifnull 4cc
      // 485: goto 48c
      // 488: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 48b: athrow
      // 48c: ifeq 4b6
      // 48f: goto 496
      // 492: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 495: athrow
      // 496: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2110 ]
      // 499: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2111 ]
      // 49c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33817 ]
      // 49f: lload 2
      // 4a0: invokedynamic H (DJJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: ddiv
      // 4a6: dstore 19
      // 4a8: dload 9
      // 4aa: dload 19
      // 4ac: dmul
      // 4ad: dstore 9
      // 4af: dload 13
      // 4b1: dload 19
      // 4b3: dmul
      // 4b4: dstore 13
      // 4b6: aload 0
      // 4b7: aload 6
      // 4b9: ifnull 4e2
      // 4bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33818 ]
      // 4bf: lload 2
      // 4c0: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c5: goto 4cc
      // 4c8: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4cb: athrow
      // 4cc: ifeq 4e1
      // 4cf: dload 11
      // 4d1: dload 15
      // 4d3: aload 0
      // 4d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33819 ]
      // 4d7: lload 2
      // 4d8: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dd: dmul
      // 4de: dadd
      // 4df: dstore 11
      // 4e1: aload 0
      // 4e2: aload 6
      // 4e4: ifnull 52b
      // 4e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33820 ]
      // 4ea: lload 2
      // 4eb: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: ifeq 50c
      // 4f3: goto 4fa
      // 4f6: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f9: athrow
      // 4fa: dload 11
      // 4fc: dload 15
      // 4fe: aload 0
      // 4ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33821 ]
      // 502: lload 2
      // 503: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: dmul
      // 509: dsub
      // 50a: dstore 11
      // 50c: aload 0
      // 50d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33822 ]
      // 510: lload 2
      // 511: invokedynamic t (Ljava/lang/Object;JJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 516: aload 0
      // 517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33823 ]
      // 51a: lload 2
      // 51b: invokedynamic t (Ljava/lang/Object;JJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33824 ]
      // 523: lload 2
      // 524: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: pop
      // 52a: aload 0
      // 52b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33825 ]
      // 52e: lload 2
      // 52f: invokedynamic t (Ljava/lang/Object;JJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: aload 0
      // 535: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33826 ]
      // 538: lload 2
      // 539: invokedynamic t (Ljava/lang/Object;JJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33827 ]
      // 541: lload 2
      // 542: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: dload 9
      // 549: dadd
      // 54a: aload 0
      // 54b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33828 ]
      // 54e: lload 2
      // 54f: invokedynamic t (Ljava/lang/Object;JJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33829 ]
      // 557: lload 2
      // 558: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55d: dload 11
      // 55f: dadd
      // 560: aload 0
      // 561: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33830 ]
      // 564: lload 2
      // 565: invokedynamic t (Ljava/lang/Object;JJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33831 ]
      // 56d: lload 2
      // 56e: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: dload 13
      // 575: dadd
      // 576: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33832 ]
      // 579: lload 2
      // 57a: invokedynamic Ø (Ljava/lang/Object;DDDJJ)Lorg/joml/Vector3d; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57f: pop
      // 580: aload 6
      // 582: ifnonnull 593
      // 585: bipush 3
      // 586: anewarray 483
      // 589: invokestatic dev/krypton/0Z.7 ([Ljava/lang/String;)V
      // 58c: goto 593
      // 58f: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 592: athrow
      // 593: return
   }

   @3T
   public void _/* $VF was: 3*/(24 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/63.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33833 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33834 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33835 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33836 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33837 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: pop2
      // 020: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 023: astore 8
      // 025: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3796 ]
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33838 ]
      // 02b: lload 2
      // 02c: lxor
      // 02d: invokedynamic p (IJ)I bsm=dev/krypton/63.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: aload 8
      // 034: ifnull 067
      // 037: lload 4
      // 039: bipush 2
      // 03a: anewarray 159
      // 03d: dup_x2
      // 03e: dup_x2
      // 03f: pop
      // 040: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 043: bipush 1
      // 044: swap
      // 045: aastore
      // 046: dup_x1
      // 047: swap
      // 048: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04b: bipush 0
      // 04c: swap
      // 04d: aastore
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33839 ]
      // 051: lload 2
      // 052: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ifeq 066
      // 05a: goto 061
      // 05d: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 060: athrow
      // 061: return
      // 062: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 065: athrow
      // 066: bipush 1
      // 067: istore 9
      // 069: aload 0
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33840 ]
      // 06d: lload 2
      // 06e: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 8
      // 075: ifnull 112
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33841 ]
      // 07b: lload 2
      // 07c: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33842 ]
      // 084: lload 2
      // 085: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 1
      // 08b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33843 ]
      // 08e: lload 2
      // 08f: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33844 ]
      // 097: lload 2
      // 098: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifeq 101
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: aload 1
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33845 ]
      // 0ac: lload 2
      // 0ad: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 8
      // 0b4: ifnull 0c9
      // 0b7: goto 0be
      // 0ba: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bd: athrow
      // 0be: ifeq 0cc
      // 0c1: goto 0c8
      // 0c4: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c7: athrow
      // 0c8: bipush 1
      // 0c9: goto 0cd
      // 0cc: bipush 0
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33846 ]
      // 0d0: lload 2
      // 0d1: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 8
      // 0d8: aload 0
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33847 ]
      // 0dc: lload 2
      // 0dd: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33848 ]
      // 0e5: lload 2
      // 0e6: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33849 ]
      // 0ee: lload 2
      // 0ef: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: bipush 0
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33850 ]
      // 0f8: lload 2
      // 0f9: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ifnonnull 421
      // 101: aload 0
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33851 ]
      // 105: lload 2
      // 106: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: goto 112
      // 10e: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 111: athrow
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33852 ]
      // 115: lload 2
      // 116: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33853 ]
      // 11e: lload 2
      // 11f: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 1
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33854 ]
      // 128: lload 2
      // 129: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 8
      // 130: ifnull 1cd
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33855 ]
      // 136: lload 2
      // 137: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ifeq 1a0
      // 13f: goto 146
      // 142: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 145: athrow
      // 146: aload 0
      // 147: aload 1
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33856 ]
      // 14b: lload 2
      // 14c: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 8
      // 153: ifnull 168
      // 156: goto 15d
      // 159: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 15c: athrow
      // 15d: ifeq 16b
      // 160: goto 167
      // 163: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 166: athrow
      // 167: bipush 1
      // 168: goto 16c
      // 16b: bipush 0
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33857 ]
      // 16f: lload 2
      // 170: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: aload 8
      // 177: aload 0
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33858 ]
      // 17b: lload 2
      // 17c: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33859 ]
      // 184: lload 2
      // 185: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33860 ]
      // 18d: lload 2
      // 18e: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: bipush 0
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33861 ]
      // 197: lload 2
      // 198: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ifnonnull 421
      // 1a0: aload 0
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33862 ]
      // 1a4: lload 2
      // 1a5: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33863 ]
      // 1ad: lload 2
      // 1ae: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33864 ]
      // 1b6: lload 2
      // 1b7: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 1
      // 1bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33865 ]
      // 1c0: lload 2
      // 1c1: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: goto 1cd
      // 1c9: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1cc: athrow
      // 1cd: aload 8
      // 1cf: ifnull 278
      // 1d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33866 ]
      // 1d5: lload 2
      // 1d6: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: ifeq 23f
      // 1de: goto 1e5
      // 1e1: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e4: athrow
      // 1e5: aload 0
      // 1e6: aload 1
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33867 ]
      // 1ea: lload 2
      // 1eb: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: aload 8
      // 1f2: ifnull 207
      // 1f5: goto 1fc
      // 1f8: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1fb: athrow
      // 1fc: ifeq 20a
      // 1ff: goto 206
      // 202: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 205: athrow
      // 206: bipush 1
      // 207: goto 20b
      // 20a: bipush 0
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33868 ]
      // 20e: lload 2
      // 20f: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 8
      // 216: aload 0
      // 217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33869 ]
      // 21a: lload 2
      // 21b: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33870 ]
      // 223: lload 2
      // 224: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33871 ]
      // 22c: lload 2
      // 22d: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: bipush 0
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33872 ]
      // 236: lload 2
      // 237: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ifnonnull 421
      // 23f: aload 0
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33873 ]
      // 243: lload 2
      // 244: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: aload 8
      // 24b: ifnull 2ef
      // 24e: goto 255
      // 251: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 254: athrow
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33874 ]
      // 258: lload 2
      // 259: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33875 ]
      // 261: lload 2
      // 262: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: aload 1
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33876 ]
      // 26b: lload 2
      // 26c: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: goto 278
      // 274: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 277: athrow
      // 278: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33877 ]
      // 27b: lload 2
      // 27c: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ifeq 2de
      // 284: aload 0
      // 285: aload 1
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33878 ]
      // 289: lload 2
      // 28a: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: aload 8
      // 291: ifnull 2a6
      // 294: goto 29b
      // 297: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 29a: athrow
      // 29b: ifeq 2a9
      // 29e: goto 2a5
      // 2a1: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a4: athrow
      // 2a5: bipush 1
      // 2a6: goto 2aa
      // 2a9: bipush 0
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33879 ]
      // 2ad: lload 2
      // 2ae: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: aload 8
      // 2b5: aload 0
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33880 ]
      // 2b9: lload 2
      // 2ba: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33881 ]
      // 2c2: lload 2
      // 2c3: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33882 ]
      // 2cb: lload 2
      // 2cc: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: bipush 0
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33883 ]
      // 2d5: lload 2
      // 2d6: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: ifnonnull 421
      // 2de: aload 0
      // 2df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33884 ]
      // 2e2: lload 2
      // 2e3: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: goto 2ef
      // 2eb: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ee: athrow
      // 2ef: aload 8
      // 2f1: ifnull 38e
      // 2f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33885 ]
      // 2f7: lload 2
      // 2f8: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33886 ]
      // 300: lload 2
      // 301: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: aload 1
      // 307: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33887 ]
      // 30a: lload 2
      // 30b: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33888 ]
      // 313: lload 2
      // 314: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: ifeq 37d
      // 31c: goto 323
      // 31f: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 322: athrow
      // 323: aload 0
      // 324: aload 1
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33889 ]
      // 328: lload 2
      // 329: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: aload 8
      // 330: ifnull 345
      // 333: goto 33a
      // 336: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 339: athrow
      // 33a: ifeq 348
      // 33d: goto 344
      // 340: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 343: athrow
      // 344: bipush 1
      // 345: goto 349
      // 348: bipush 0
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33890 ]
      // 34c: lload 2
      // 34d: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: aload 8
      // 354: aload 0
      // 355: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33891 ]
      // 358: lload 2
      // 359: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33892 ]
      // 361: lload 2
      // 362: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33893 ]
      // 36a: lload 2
      // 36b: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: bipush 0
      // 371: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33894 ]
      // 374: lload 2
      // 375: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: ifnonnull 421
      // 37d: aload 0
      // 37e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33895 ]
      // 381: lload 2
      // 382: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: goto 38e
      // 38a: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38d: athrow
      // 38e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33896 ]
      // 391: lload 2
      // 392: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33897 ]
      // 39a: lload 2
      // 39b: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: aload 1
      // 3a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33898 ]
      // 3a4: lload 2
      // 3a5: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11908; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33899 ]
      // 3ad: lload 2
      // 3ae: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: aload 8
      // 3b5: ifnull 41f
      // 3b8: ifeq 417
      // 3bb: goto 3c2
      // 3be: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3c1: athrow
      // 3c2: aload 0
      // 3c3: aload 1
      // 3c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33900 ]
      // 3c7: lload 2
      // 3c8: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: aload 8
      // 3cf: ifnull 3e4
      // 3d2: goto 3d9
      // 3d5: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d8: athrow
      // 3d9: ifeq 3e7
      // 3dc: goto 3e3
      // 3df: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3e2: athrow
      // 3e3: bipush 1
      // 3e4: goto 3e8
      // 3e7: bipush 0
      // 3e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33901 ]
      // 3eb: lload 2
      // 3ec: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: aload 8
      // 3f3: bipush 0
      // 3f4: lload 6
      // 3f6: bipush 2
      // 3f7: anewarray 159
      // 3fa: dup_x2
      // 3fb: dup_x2
      // 3fc: pop
      // 3fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 400: bipush 1
      // 401: swap
      // 402: aastore
      // 403: dup_x1
      // 404: swap
      // 405: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 408: bipush 0
      // 409: swap
      // 40a: aastore
      // 40b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33902 ]
      // 40e: lload 2
      // 40f: invokedynamic H (Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: ifnonnull 421
      // 417: bipush 0
      // 418: goto 41f
      // 41b: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 41e: athrow
      // 41f: istore 9
      // 421: iload 9
      // 423: ifeq 437
      // 426: aload 1
      // 427: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33903 ]
      // 42a: lload 2
      // 42b: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 430: goto 437
      // 433: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 436: athrow
      // 437: return
   }

   @3T
   public void _/* $VF was: 3*/(25 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/63.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33904 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33905 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33906 ]
      // 011: land
      // 012: lstore 4
      // 014: pop2
      // 015: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 018: astore 6
      // 01a: bipush 1
      // 01b: istore 7
      // 01d: aload 0
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33907 ]
      // 021: lload 2
      // 022: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33908 ]
      // 02a: lload 2
      // 02b: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: aload 6
      // 032: ifnull 0cf
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33909 ]
      // 038: lload 2
      // 039: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 1
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33910 ]
      // 042: lload 2
      // 043: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33911 ]
      // 04b: lload 2
      // 04c: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ifeq 0b5
      // 054: goto 05b
      // 057: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05a: athrow
      // 05b: aload 0
      // 05c: aload 1
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33912 ]
      // 060: lload 2
      // 061: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: aload 6
      // 068: ifnull 07d
      // 06b: goto 072
      // 06e: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: ifeq 080
      // 075: goto 07c
      // 078: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07b: athrow
      // 07c: bipush 1
      // 07d: goto 081
      // 080: bipush 0
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33913 ]
      // 084: lload 2
      // 085: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 6
      // 08c: aload 0
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33914 ]
      // 090: lload 2
      // 091: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33915 ]
      // 099: lload 2
      // 09a: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33916 ]
      // 0a2: lload 2
      // 0a3: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: bipush 0
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33917 ]
      // 0ac: lload 2
      // 0ad: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ifnonnull 3d5
      // 0b5: aload 0
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33918 ]
      // 0b9: lload 2
      // 0ba: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33919 ]
      // 0c2: lload 2
      // 0c3: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33920 ]
      // 0d2: lload 2
      // 0d3: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: aload 6
      // 0da: ifnull 177
      // 0dd: aload 1
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33921 ]
      // 0e1: lload 2
      // 0e2: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33922 ]
      // 0ea: lload 2
      // 0eb: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ifeq 154
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: aload 1
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33923 ]
      // 0ff: lload 2
      // 100: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 6
      // 107: ifnull 11c
      // 10a: goto 111
      // 10d: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 110: athrow
      // 111: ifeq 11f
      // 114: goto 11b
      // 117: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11a: athrow
      // 11b: bipush 1
      // 11c: goto 120
      // 11f: bipush 0
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33924 ]
      // 123: lload 2
      // 124: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: aload 6
      // 12b: aload 0
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33925 ]
      // 12f: lload 2
      // 130: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33926 ]
      // 138: lload 2
      // 139: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33927 ]
      // 141: lload 2
      // 142: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: bipush 0
      // 148: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33928 ]
      // 14b: lload 2
      // 14c: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ifnonnull 3d5
      // 154: aload 0
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33929 ]
      // 158: lload 2
      // 159: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33930 ]
      // 161: lload 2
      // 162: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33931 ]
      // 16a: lload 2
      // 16b: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: goto 177
      // 173: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 176: athrow
      // 177: aload 1
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33932 ]
      // 17b: lload 2
      // 17c: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 6
      // 183: ifnull 22c
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33933 ]
      // 189: lload 2
      // 18a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ifeq 1f3
      // 192: goto 199
      // 195: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 198: athrow
      // 199: aload 0
      // 19a: aload 1
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33934 ]
      // 19e: lload 2
      // 19f: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: aload 6
      // 1a6: ifnull 1bb
      // 1a9: goto 1b0
      // 1ac: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1af: athrow
      // 1b0: ifeq 1be
      // 1b3: goto 1ba
      // 1b6: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b9: athrow
      // 1ba: bipush 1
      // 1bb: goto 1bf
      // 1be: bipush 0
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33935 ]
      // 1c2: lload 2
      // 1c3: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: aload 6
      // 1ca: aload 0
      // 1cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33936 ]
      // 1ce: lload 2
      // 1cf: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33937 ]
      // 1d7: lload 2
      // 1d8: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33938 ]
      // 1e0: lload 2
      // 1e1: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: bipush 0
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33939 ]
      // 1ea: lload 2
      // 1eb: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: ifnonnull 3d5
      // 1f3: aload 0
      // 1f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33940 ]
      // 1f7: lload 2
      // 1f8: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: aload 6
      // 1ff: ifnull 2a3
      // 202: goto 209
      // 205: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 208: athrow
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33941 ]
      // 20c: lload 2
      // 20d: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33942 ]
      // 215: lload 2
      // 216: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: aload 1
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33943 ]
      // 21f: lload 2
      // 220: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: goto 22c
      // 228: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22b: athrow
      // 22c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33944 ]
      // 22f: lload 2
      // 230: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ifeq 292
      // 238: aload 0
      // 239: aload 1
      // 23a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33945 ]
      // 23d: lload 2
      // 23e: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: aload 6
      // 245: ifnull 25a
      // 248: goto 24f
      // 24b: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 24e: athrow
      // 24f: ifeq 25d
      // 252: goto 259
      // 255: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 258: athrow
      // 259: bipush 1
      // 25a: goto 25e
      // 25d: bipush 0
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33946 ]
      // 261: lload 2
      // 262: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: aload 6
      // 269: aload 0
      // 26a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33947 ]
      // 26d: lload 2
      // 26e: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33948 ]
      // 276: lload 2
      // 277: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33949 ]
      // 27f: lload 2
      // 280: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: bipush 0
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33950 ]
      // 289: lload 2
      // 28a: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: ifnonnull 3d5
      // 292: aload 0
      // 293: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33951 ]
      // 296: lload 2
      // 297: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: goto 2a3
      // 29f: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2a2: athrow
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33952 ]
      // 2a6: lload 2
      // 2a7: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: aload 6
      // 2ae: ifnull 34b
      // 2b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33953 ]
      // 2b4: lload 2
      // 2b5: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: aload 1
      // 2bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33954 ]
      // 2be: lload 2
      // 2bf: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33955 ]
      // 2c7: lload 2
      // 2c8: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: ifeq 331
      // 2d0: goto 2d7
      // 2d3: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2d6: athrow
      // 2d7: aload 0
      // 2d8: aload 1
      // 2d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33956 ]
      // 2dc: lload 2
      // 2dd: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: aload 6
      // 2e4: ifnull 2f9
      // 2e7: goto 2ee
      // 2ea: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ed: athrow
      // 2ee: ifeq 2fc
      // 2f1: goto 2f8
      // 2f4: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f7: athrow
      // 2f8: bipush 1
      // 2f9: goto 2fd
      // 2fc: bipush 0
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33957 ]
      // 300: lload 2
      // 301: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: aload 6
      // 308: aload 0
      // 309: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33958 ]
      // 30c: lload 2
      // 30d: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33959 ]
      // 315: lload 2
      // 316: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33960 ]
      // 31e: lload 2
      // 31f: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: bipush 0
      // 325: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33961 ]
      // 328: lload 2
      // 329: invokedynamic Ø (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: ifnonnull 3d5
      // 331: aload 0
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33962 ]
      // 335: lload 2
      // 336: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33963 ]
      // 33e: lload 2
      // 33f: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: goto 34b
      // 347: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 34a: athrow
      // 34b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33964 ]
      // 34e: lload 2
      // 34f: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: aload 1
      // 355: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33965 ]
      // 358: lload 2
      // 359: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_11909; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33966 ]
      // 361: lload 2
      // 362: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: aload 6
      // 369: ifnull 3d3
      // 36c: ifeq 3cb
      // 36f: goto 376
      // 372: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 375: athrow
      // 376: aload 0
      // 377: aload 1
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33967 ]
      // 37b: lload 2
      // 37c: invokedynamic t (Ljava/lang/Object;JJ)I bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: aload 6
      // 383: ifnull 398
      // 386: goto 38d
      // 389: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 38c: athrow
      // 38d: ifeq 39b
      // 390: goto 397
      // 393: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 396: athrow
      // 397: bipush 1
      // 398: goto 39c
      // 39b: bipush 0
      // 39c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33968 ]
      // 39f: lload 2
      // 3a0: invokedynamic Î (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: aload 6
      // 3a7: bipush 0
      // 3a8: lload 4
      // 3aa: bipush 2
      // 3ab: anewarray 159
      // 3ae: dup_x2
      // 3af: dup_x2
      // 3b0: pop
      // 3b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b4: bipush 1
      // 3b5: swap
      // 3b6: aastore
      // 3b7: dup_x1
      // 3b8: swap
      // 3b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3bc: bipush 0
      // 3bd: swap
      // 3be: aastore
      // 3bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33969 ]
      // 3c2: lload 2
      // 3c3: invokedynamic H (Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: ifnonnull 3d5
      // 3cb: bipush 0
      // 3cc: goto 3d3
      // 3cf: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3d2: athrow
      // 3d3: istore 7
      // 3d5: iload 7
      // 3d7: ifeq 3eb
      // 3da: aload 1
      // 3db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33970 ]
      // 3de: lload 2
      // 3df: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: goto 3eb
      // 3e7: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ea: athrow
      // 3eb: return
   }

   @3T
   public void _/* $VF was: 2*/(20 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/63.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33971 ]
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 0b: astore 4
      // 0d: aload 0
      // 0e: aload 4
      // 10: ifnull 71
      // 13: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33972 ]
      // 16: lload 2
      // 17: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33973 ]
      // 1f: lload 2
      // 20: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ifnonnull 9f
      // 28: goto 2f
      // 2b: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2e: athrow
      // 2f: aload 0
      // 30: aload 4
      // 32: ifnull 89
      // 35: goto 3c
      // 38: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b: athrow
      // 3c: dup
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33974 ]
      // 40: lload 2
      // 41: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: aload 1
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33975 ]
      // 4a: lload 2
      // 4b: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2112 ]
      // 53: dmul
      // 54: aload 0
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33976 ]
      // 58: lload 2
      // 59: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: dmul
      // 5f: dadd
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33977 ]
      // 63: lload 2
      // 64: invokedynamic Î (Ljava/lang/Object;DJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 0
      // 6a: goto 71
      // 6d: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 70: athrow
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33978 ]
      // 74: lload 2
      // 75: invokedynamic t (Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2113 ]
      // 7d: dcmpg
      // 7e: ifge 95
      // 81: aload 0
      // 82: goto 89
      // 85: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 88: athrow
      // 89: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2114 ]
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33979 ]
      // 8f: lload 2
      // 90: invokedynamic Î (Ljava/lang/Object;DJJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: aload 1
      // 96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 33980 ]
      // 99: lload 2
      // 9a: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: return
   }

   public void _0/* $VF was: 10*/(Object[] var1) {
      double var6 = (Double)var1[2];
      long var4 = (Long)var1[1];
      double var2 = (Double)var1[0];
      var4 = b ^ var4;
      c<"Î">(this, c<"t">(this, (long)Constants.cl<"c",33981>(), var4), (long)Constants.cl<"c",33982>(), var4);
      c<"Î">(this, c<"t">(this, (long)Constants.cl<"c",33983>(), var4), (long)Constants.cl<"c",33984>(), var4);
      c<"Î">(this, (float)(c<"t">(this, (long)Constants.cl<"c",33985>(), var4) + var2), (long)Constants.cl<"c",33986>(), var4);
      c<"Î">(this, (float)(c<"t">(this, (long)Constants.cl<"c",33987>(), var4) + var6), (long)Constants.cl<"c",33988>(), var4);
      c<"Î">(
         this,
         c<"H">(
            c<"t">(this, (long)Constants.cl<"c",33989>(), var4),
            (float)Constants.cf<"c",429>(),
            (float)Constants.cf<"c",430>(),
            (long)Constants.cl<"c",33990>(),
            var4
         ),
         (long)Constants.cl<"c",33991>(),
         var4
      );
   }

   public double _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      float var4 = (Float)var1[1];
      var2 = b ^ var2;
      return c<"H">(
         var4,
         c<"t">(c<"t">(this, (long)Constants.cl<"c",33992>(), var2), (long)Constants.cl<"c",33993>(), var2),
         c<"t">(c<"t">(this, (long)Constants.cl<"c",33994>(), var2), (long)Constants.cl<"c",33995>(), var2),
         (long)Constants.cl<"c",33996>(),
         var2
      );
   }

   public double _/* $VF was: 0*/(Object[] var1) {
      long var3 = (Long)var1[0];
      float var2 = (Float)var1[1];
      var3 = b ^ var3;
      return c<"H">(
         var2,
         c<"t">(c<"t">(this, (long)Constants.cl<"c",33997>(), var3), (long)Constants.cl<"c",33998>(), var3),
         c<"t">(c<"t">(this, (long)Constants.cl<"c",33999>(), var3), (long)Constants.cl<"c",34000>(), var3),
         (long)Constants.cl<"c",34001>(),
         var3
      );
   }

   public double _/* $VF was: 2*/(Object[] var1) {
      float var2 = (Float)var1[0];
      long var3 = (Long)var1[1];
      var3 = b ^ var3;
      return c<"H">(
         var2,
         c<"t">(c<"t">(this, (long)Constants.cl<"c",34002>(), var3), (long)Constants.cl<"c",34003>(), var3),
         c<"t">(c<"t">(this, (long)Constants.cl<"c",34004>(), var3), (long)Constants.cl<"c",34005>(), var3),
         (long)Constants.cl<"c",34006>(),
         var3
      );
   }

   public double _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[1];
      var3 = b ^ var3;
      return c<"H">(
         (Float)var1[0],
         c<"t">(this, (long)Constants.cl<"c",34007>(), var3),
         c<"t">(this, (long)Constants.cl<"c",34008>(), var3),
         (long)Constants.cl<"c",34009>(),
         var3
      );
   }

   public double _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[1];
      var2 = b ^ var2;
      return c<"H">(
         (Float)var1[0],
         c<"t">(this, (long)Constants.cl<"c",34010>(), var2),
         c<"t">(this, (long)Constants.cl<"c",34011>(), var2),
         (long)Constants.cl<"c",34012>(),
         var2
      );
   }

   public static void _/* $VF was: 4*/(class_1297 param0, double param1, double param3, CallbackInfo param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/63.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34013 ]
      // 06: lxor
      // 07: lstore 6
      // 09: lload 6
      // 0b: dup2
      // 0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34014 ]
      // 0f: lxor
      // 10: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34015 ]
      // 13: land
      // 14: lstore 8
      // 16: dup2
      // 17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34016 ]
      // 1a: lxor
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34017 ]
      // 1e: land
      // 1f: lstore 10
      // 21: dup2
      // 22: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34018 ]
      // 25: lxor
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34019 ]
      // 29: land
      // 2a: lstore 12
      // 2c: pop2
      // 2d: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 30: astore 14
      // 32: aload 0
      // 33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34020 ]
      // 36: lload 6
      // 38: invokedynamic ù (JJ)Lnet/minecraft/class_310; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34021 ]
      // 40: lload 6
      // 42: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: if_acmpeq 4f
      // 4a: return
      // 4b: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4e: athrow
      // 4f: lload 8
      // 51: bipush 1
      // 52: anewarray 159
      // 55: dup_x2
      // 56: dup_x2
      // 57: pop
      // 58: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5b: bipush 0
      // 5c: swap
      // 5d: aastore
      // 5e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34022 ]
      // 61: lload 6
      // 63: invokedynamic H (Ljava/lang/Object;JJ)Ldev/krypton/63; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: astore 15
      // 6a: aload 14
      // 6c: ifnull d4
      // 6f: aload 15
      // 71: lload 10
      // 73: bipush 1
      // 74: anewarray 159
      // 77: dup_x2
      // 78: dup_x2
      // 79: pop
      // 7a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7d: bipush 0
      // 7e: swap
      // 7f: aastore
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34023 ]
      // 83: lload 6
      // 85: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ifeq e0
      // 8d: goto 94
      // 90: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 93: athrow
      // 94: aload 15
      // 96: dload 1
      // 97: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2115 ]
      // 9a: dmul
      // 9b: dload 3
      // 9c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2116 ]
      // 9f: dmul
      // a0: lload 12
      // a2: dup2_x2
      // a3: pop2
      // a4: bipush 3
      // a5: anewarray 159
      // a8: dup_x2
      // a9: dup_x2
      // aa: pop
      // ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // ae: bipush 2
      // af: swap
      // b0: aastore
      // b1: dup_x2
      // b2: dup_x2
      // b3: pop
      // b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // b7: bipush 1
      // b8: swap
      // b9: aastore
      // ba: dup_x2
      // bb: dup_x2
      // bc: pop
      // bd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // c0: bipush 0
      // c1: swap
      // c2: aastore
      // c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34024 ]
      // c6: lload 6
      // c8: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: goto d4
      // d0: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // d3: athrow
      // d4: aload 5
      // d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34025 ]
      // d9: lload 6
      // db: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: return
   }

   public static void _/* $VF was: 8*/(Args param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/63.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34026 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34027 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34028 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34029 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34030 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34031 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34032 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34033 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34034 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34035 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34036 ]
      // 03d: land
      // 03e: lstore 12
      // 040: pop2
      // 041: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 044: astore 14
      // 046: lload 4
      // 048: bipush 1
      // 049: anewarray 159
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34037 ]
      // 058: lload 2
      // 059: invokedynamic H (Ljava/lang/Object;JJ)Ldev/krypton/63; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: astore 15
      // 060: aload 14
      // 062: ifnull 0fe
      // 065: aload 15
      // 067: lload 6
      // 069: bipush 1
      // 06a: anewarray 159
      // 06d: dup_x2
      // 06e: dup_x2
      // 06f: pop
      // 070: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 073: bipush 0
      // 074: swap
      // 075: aastore
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34038 ]
      // 079: lload 2
      // 07a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ifeq 135
      // 082: goto 089
      // 085: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 088: athrow
      // 089: aload 0
      // 08a: bipush 0
      // 08b: aload 15
      // 08d: lload 8
      // 08f: fload 1
      // 090: bipush 2
      // 091: anewarray 159
      // 094: dup_x1
      // 095: swap
      // 096: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 099: bipush 1
      // 09a: swap
      // 09b: aastore
      // 09c: dup_x2
      // 09d: dup_x2
      // 09e: pop
      // 09f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a2: bipush 0
      // 0a3: swap
      // 0a4: aastore
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34039 ]
      // 0a8: lload 2
      // 0a9: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34040 ]
      // 0b1: lload 2
      // 0b2: invokedynamic H (DJJ)Ljava/lang/Double; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34041 ]
      // 0ba: lload 2
      // 0bb: invokedynamic Ø (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: aload 0
      // 0c1: bipush 1
      // 0c2: aload 15
      // 0c4: lload 12
      // 0c6: fload 1
      // 0c7: bipush 2
      // 0c8: anewarray 159
      // 0cb: dup_x1
      // 0cc: swap
      // 0cd: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d0: bipush 1
      // 0d1: swap
      // 0d2: aastore
      // 0d3: dup_x2
      // 0d4: dup_x2
      // 0d5: pop
      // 0d6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d9: bipush 0
      // 0da: swap
      // 0db: aastore
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34042 ]
      // 0df: lload 2
      // 0e0: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34043 ]
      // 0e8: lload 2
      // 0e9: invokedynamic H (DJJ)Ljava/lang/Double; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34044 ]
      // 0f1: lload 2
      // 0f2: invokedynamic Ø (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: bipush 2
      // 100: aload 15
      // 102: fload 1
      // 103: lload 10
      // 105: bipush 2
      // 106: anewarray 159
      // 109: dup_x2
      // 10a: dup_x2
      // 10b: pop
      // 10c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10f: bipush 1
      // 110: swap
      // 111: aastore
      // 112: dup_x1
      // 113: swap
      // 114: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 117: bipush 0
      // 118: swap
      // 119: aastore
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34045 ]
      // 11d: lload 2
      // 11e: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34046 ]
      // 126: lload 2
      // 127: invokedynamic H (DJJ)Ljava/lang/Double; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34047 ]
      // 12f: lload 2
      // 130: invokedynamic Ø (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: return
   }

   public static void _/* $VF was: 1*/(Args param0, float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/63.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34048 ]
      // 06: lxor
      // 07: lstore 2
      // 08: lload 2
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34049 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34050 ]
      // 11: land
      // 12: lstore 4
      // 14: dup2
      // 15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34051 ]
      // 18: lxor
      // 19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34052 ]
      // 1c: land
      // 1d: lstore 6
      // 1f: dup2
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34053 ]
      // 23: lxor
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34054 ]
      // 27: land
      // 28: lstore 8
      // 2a: dup2
      // 2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34055 ]
      // 2e: lxor
      // 2f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34056 ]
      // 32: land
      // 33: lstore 10
      // 35: pop2
      // 36: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 39: astore 12
      // 3b: lload 4
      // 3d: bipush 1
      // 3e: anewarray 159
      // 41: dup_x2
      // 42: dup_x2
      // 43: pop
      // 44: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47: bipush 0
      // 48: swap
      // 49: aastore
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34057 ]
      // 4d: lload 2
      // 4e: invokedynamic H (Ljava/lang/Object;JJ)Ldev/krypton/63; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: astore 13
      // 55: aload 12
      // 57: ifnull bd
      // 5a: aload 13
      // 5c: lload 6
      // 5e: bipush 1
      // 5f: anewarray 159
      // 62: dup_x2
      // 63: dup_x2
      // 64: pop
      // 65: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 68: bipush 0
      // 69: swap
      // 6a: aastore
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34058 ]
      // 6e: lload 2
      // 6f: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ifeq f5
      // 77: goto 7e
      // 7a: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 7d: athrow
      // 7e: aload 0
      // 7f: bipush 0
      // 80: aload 13
      // 82: fload 1
      // 83: lload 10
      // 85: bipush 2
      // 86: anewarray 159
      // 89: dup_x2
      // 8a: dup_x2
      // 8b: pop
      // 8c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 8f: bipush 1
      // 90: swap
      // 91: aastore
      // 92: dup_x1
      // 93: swap
      // 94: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 97: bipush 0
      // 98: swap
      // 99: aastore
      // 9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34059 ]
      // 9d: lload 2
      // 9e: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: d2f
      // a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34060 ]
      // a7: lload 2
      // a8: invokedynamic H (FJJ)Ljava/lang/Float; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34061 ]
      // b0: lload 2
      // b1: invokedynamic Ø (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6: goto bd
      // b9: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // bc: athrow
      // bd: aload 0
      // be: bipush 1
      // bf: aload 13
      // c1: fload 1
      // c2: lload 8
      // c4: bipush 2
      // c5: anewarray 159
      // c8: dup_x2
      // c9: dup_x2
      // ca: pop
      // cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ce: bipush 1
      // cf: swap
      // d0: aastore
      // d1: dup_x1
      // d2: swap
      // d3: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d6: bipush 0
      // d7: swap
      // d8: aastore
      // d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34062 ]
      // dc: lload 2
      // dd: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: d2f
      // e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34063 ]
      // e6: lload 2
      // e7: invokedynamic H (FJJ)Ljava/lang/Float; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34064 ]
      // ef: lload 2
      // f0: invokedynamic Ø (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5: return
   }

   public static boolean _/* $VF was: 0*/(CallbackInfoReturnable param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/63.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34065 ]
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34066 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34067 ]
      // 11: land
      // 12: lstore 3
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34068 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34069 ]
      // 1b: land
      // 1c: lstore 5
      // 1e: pop2
      // 1f: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 22: astore 7
      // 24: lload 3
      // 25: bipush 1
      // 26: anewarray 159
      // 29: dup_x2
      // 2a: dup_x2
      // 2b: pop
      // 2c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f: bipush 0
      // 30: swap
      // 31: aastore
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34070 ]
      // 35: lload 1
      // 36: invokedynamic H (Ljava/lang/Object;JJ)Ldev/krypton/63; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: astore 8
      // 3d: aload 8
      // 3f: lload 5
      // 41: bipush 1
      // 42: anewarray 159
      // 45: dup_x2
      // 46: dup_x2
      // 47: pop
      // 48: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b: bipush 0
      // 4c: swap
      // 4d: aastore
      // 4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34071 ]
      // 51: lload 1
      // 52: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 7
      // 59: ifnull 83
      // 5c: ifeq 82
      // 5f: goto 66
      // 62: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65: athrow
      // 66: aload 0
      // 67: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 431 ]
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34072 ]
      // 6d: lload 1
      // 6e: invokedynamic H (FJJ)Ljava/lang/Float; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34073 ]
      // 76: lload 1
      // 77: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: bipush 1
      // 7d: ireturn
      // 7e: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 81: athrow
      // 82: bipush 0
      // 83: ireturn
   }

   public static boolean _/* $VF was: 2*/(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/63.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34074 ]
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34075 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34076 ]
      // 11: land
      // 12: lstore 3
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34077 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34078 ]
      // 1b: land
      // 1c: lstore 5
      // 1e: pop2
      // 1f: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 22: astore 7
      // 24: lload 3
      // 25: bipush 1
      // 26: anewarray 159
      // 29: dup_x2
      // 2a: dup_x2
      // 2b: pop
      // 2c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f: bipush 0
      // 30: swap
      // 31: aastore
      // 32: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34079 ]
      // 35: lload 1
      // 36: invokedynamic H (Ljava/lang/Object;JJ)Ldev/krypton/63; bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: lload 5
      // 3d: bipush 1
      // 3e: anewarray 159
      // 41: dup_x2
      // 42: dup_x2
      // 43: pop
      // 44: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 47: bipush 0
      // 48: swap
      // 49: aastore
      // 4a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34080 ]
      // 4d: lload 1
      // 4e: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/63.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 7
      // 55: ifnull 7a
      // 58: ifne 79
      // 5b: goto 62
      // 5e: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 61: athrow
      // 62: iload 0
      // 63: aload 7
      // 65: ifnull 7a
      // 68: goto 6f
      // 6b: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6e: athrow
      // 6f: ifeq 7d
      // 72: goto 79
      // 75: invokestatic dev/krypton/63.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 78: athrow
      // 79: bipush 1
      // 7a: goto 7e
      // 7d: bipush 0
      // 7e: ireturn
   }

   public static class_4076 _/* $VF was: 0*/(class_4076 var0, class_310 var1) {
      long var2 = b ^ (long)Constants.cl<"c",34081>();
      long var4 = (var2 ^ (long)Constants.cl<"c",34082>()) & (long)Constants.cl<"c",34083>();
      long var6 = (var2 ^ (long)Constants.cl<"c",34084>()) & (long)Constants.cl<"c",34085>();
      long var8 = (var2 ^ (long)Constants.cl<"c",34086>()) & (long)Constants.cl<"c",34087>();
      long var10 = (var2 ^ (long)Constants.cl<"c",34088>()) & (long)Constants.cl<"c",34089>();
      long var12 = (var2 ^ (long)Constants.cl<"c",34090>()) & (long)Constants.cl<"c",34091>();
      63 var14 = c<"H">(new Object[]{var4}, (long)Constants.cl<"c",34092>(), var2);

      try {
         if (!c<"Ø">(var14, new Object[]{var6}, (long)Constants.cl<"c",34093>(), var2)) {
            return var0;
         }
      } catch (2Q var16) {
         throw a(var16);
      }

      float var15 = c<"Ø">(c<"Ø">(var1, (long)Constants.cl<"c",34094>(), var2), true, (long)Constants.cl<"c",34095>(), var2);
      Object[] var10004 = new Object[]{null, var15};
      var10004[0] = var8;
      int var10000 = c<"H">(
         c<"H">(c<"Ø">(var14, var10004, (long)Constants.cl<"c",34096>(), var2), (long)Constants.cl<"c",34097>(), var2), (long)Constants.cl<"c",34098>(), var2
      );
      Object[] var10005 = new Object[]{null, var15};
      var10005[0] = var12;
      int var10001 = c<"H">(
         c<"H">(c<"Ø">(var14, var10005, (long)Constants.cl<"c",34099>(), var2), (long)Constants.cl<"c",34100>(), var2), (long)Constants.cl<"c",34101>(), var2
      );
      Object[] var10006 = new Object[]{null, var10};
      var10006[0] = var15;
      return c<"H">(
         var10000,
         var10001,
         c<"H">(
            c<"H">(c<"Ø">(var14, var10006, (long)Constants.cl<"c",34102>(), var2), (long)Constants.cl<"c",34103>(), var2),
            (long)Constants.cl<"c",34104>(),
            var2
         ),
         (long)Constants.cl<"c",34105>(),
         var2
      );
   }

   static {
      a.b804821ee8d998c32.a.init(63.class, 88);
      b();
      long var11 = b ^ 115440286189703L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("Tzmr¥L:HªgÕÔD°¼\u0090eÖk\u0014Ø\u0010TqFó¯\u000fAü\u0000)".getBytes("ISO-8859-1"));
      String var22 = a(var15).intern();
      int var10001 = -1;
      c = var22;
      i = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[4];
      int var3 = 0;
      String var4 = "öe\u0003\u0080#\u001aêâÃY\u0012U\"Ü*w";
      int var5 = "öe\u0003\u0080#\u001aêâÃY\u0012U\"Ü*w".length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var18 = var6;
         var10001 = var3++;
         long var24 = (var7[0] & 255L) << 56
            | (var7[1] & 255L) << 48
            | (var7[2] & 255L) << 40
            | (var7[3] & 255L) << 32
            | (var7[4] & 255L) << 24
            | (var7[5] & 255L) << 16
            | (var7[6] & 255L) << 8
            | var7[7] & 255L;
         byte var27 = -1;

         while (true) {
            long var8 = var24;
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
            long var29 = (var10[0] & 255L) << 56
               | (var10[1] & 255L) << 48
               | (var10[2] & 255L) << 40
               | (var10[3] & 255L) << 32
               | (var10[4] & 255L) << 24
               | (var10[5] & 255L) << 16
               | (var10[6] & 255L) << 8
               | var10[7] & 255L;
            switch (var27) {
               case 0:
                  var18[var10001] = var29;
                  if (var2 >= var5) {
                     d = var6;
                     e = new Integer[4];
                     return;
                  }
                  break;
               default:
                  var18[var10001] = var29;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "\u009fQK\u0086Û×X\u001d\u0095¤ïm\u001a\u0010{å";
                  var5 = "\u009fQK\u0086Û×X\u001d\u0095¤ïm\u001a\u0010{å".length();
                  var2 = 0;
            }

            byte var21 = var2;
            var2 += 8;
            var7 = var4.substring(var21, var2).getBytes("ISO-8859-1");
            var18 = var6;
            var10001 = var3++;
            var24 = (var7[0] & 255L) << 56
               | (var7[1] & 255L) << 48
               | (var7[2] & 255L) << 40
               | (var7[3] & 255L) << 32
               | (var7[4] & 255L) << 24
               | (var7[5] & 255L) << 16
               | (var7[6] & 255L) << 8
               | var7[7] & 255L;
            var27 = 0;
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
         if ((var5 = (int)Constants.ci<"c",3797>() & var0[var4]) < 192) {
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34106>()) ^ (int)Constants.ci<"c",3798>();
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
                  Cipher.getInstance((String)Constants.cs<"c",19845>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",19846>()),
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
            throw new RuntimeException((String)Constants.cs<"c",19847>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3799>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3800>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3801>()) << 8
            | var10[7] & (int)Constants.ci<"c",3802>();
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
            (String)Constants.cs<"c",19848>() + (String)Constants.cs<"c",19849>() + var1 + (String)Constants.cs<"c",19850>() + var2.toString(), var5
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
               case 0 -> 56;
               case 1 -> 4;
               case 2 -> 20;
               case 3 -> 16;
               case 4 -> 54;
               case 5 -> 26;
               case 6 -> 43;
               case 7 -> 47;
               case 8 -> 6;
               case 9 -> 30;
               case 10 -> 62;
               case 11 -> 34;
               case 12 -> 41;
               case 13 -> 3;
               case 14 -> 36;
               case 15 -> 40;
               case 16 -> 7;
               case 17 -> 50;
               case 18 -> 0;
               case 19 -> 11;
               case 20 -> 27;
               case 21 -> 28;
               case 22 -> 21;
               case 23 -> 19;
               case 24 -> 14;
               case 25 -> 29;
               case 26 -> 10;
               case 27 -> 2;
               case 28 -> 33;
               case 29 -> 1;
               case 30 -> 9;
               case 31 -> 22;
               case 32 -> 60;
               case 33 -> 59;
               case 34 -> 13;
               case 35 -> 42;
               case 36 -> 31;
               case 37 -> 18;
               case 38 -> 51;
               case 39 -> 39;
               case 40 -> 44;
               case 41 -> 45;
               case 42 -> 37;
               case 43 -> 17;
               case 44 -> 32;
               case 45 -> 57;
               case 46 -> 5;
               case 47 -> 58;
               case 48 -> 48;
               case 49 -> 52;
               case 50 -> 24;
               case 51 -> 25;
               case 52 -> 38;
               case 53 -> 55;
               case 54 -> 49;
               case 55 -> 63;
               case 56 -> 35;
               case 57 -> 46;
               case 58 -> 53;
               case 59 -> 23;
               case 60 -> 15;
               case 61 -> 8;
               case 62 -> 12;
               default -> 61;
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
      j[0] = (String)Constants.cs<"c",19851>();
      var10000[1] = (String)Constants.cs<"c",19852>();
      var10000[2] = (String)Constants.cs<"c",19853>();
      var10000[3] = (String)Constants.cs<"c",19854>();
      var10000[4] = (String)Constants.cs<"c",19855>();
      var10000[5] = boolean.class;
      k[5] = (String)Constants.cs<"c",19856>();
      var10000[6] = (String)Constants.cs<"c",19857>();
      var10000[7] = (String)Constants.cs<"c",19858>();
      var10000[8] = (String)Constants.cs<"c",19859>();
      var10000[9] = void.class;
      k[9] = (String)Constants.cs<"c",19860>();
      var10000[10] = int.class;
      k[10] = (String)Constants.cs<"c",19861>();
      var10000[11] = (String)Constants.cs<"c",19862>();
      var10000[12] = (String)Constants.cs<"c",19863>();
      var10000[13] = (String)Constants.cs<"c",19864>();
      var10000[14] = (String)Constants.cs<"c",19865>();
      var10000[15] = double.class;
      k[15] = (String)Constants.cs<"c",19866>();
      var10000[16] = (String)Constants.cs<"c",19867>();
      var10000[17] = (String)Constants.cs<"c",19868>();
      var10000[18] = (String)Constants.cs<"c",19869>();
      var10000[19] = (String)Constants.cs<"c",19870>();
      var10000[20] = (String)Constants.cs<"c",19871>();
      var10000[21] = (String)Constants.cs<"c",19872>();
      var10000[22] = (String)Constants.cs<"c",19873>();
      var10000[23] = (String)Constants.cs<"c",19874>();
      var10000[24] = (String)Constants.cs<"c",19875>();
      var10000[25] = (String)Constants.cs<"c",19876>();
      var10000[26] = (String)Constants.cs<"c",19877>();
      var10000[27] = (String)Constants.cs<"c",19878>();
      var10000[28] = (String)Constants.cs<"c",19879>();
      var10000[29] = (String)Constants.cs<"c",19880>();
      var10000[30] = (String)Constants.cs<"c",19881>();
      var10000[31] = (String)Constants.cs<"c",19882>();
      var10000[32] = (String)Constants.cs<"c",19883>();
      var10000[33] = (String)Constants.cs<"c",19884>();
      var10000[34] = (String)Constants.cs<"c",19885>();
      var10000[35] = float.class;
      k[35] = (String)Constants.cs<"c",19886>();
      var10000[36] = (String)Constants.cs<"c",19887>();
      var10000[37] = (String)Constants.cs<"c",19888>();
      var10000[38] = (String)Constants.cs<"c",19889>();
      var10000[39] = (String)Constants.cs<"c",19890>();
      var10000[40] = (String)Constants.cs<"c",19891>();
      var10000[41] = (String)Constants.cs<"c",19892>();
      var10000[42] = (String)Constants.cs<"c",19893>();
      var10000[43] = long.class;
      k[43] = (String)Constants.cs<"c",19894>();
      var10000[44] = (String)Constants.cs<"c",19895>();
      var10000[45] = (String)Constants.cs<"c",19896>();
      var10000[46] = (String)Constants.cs<"c",19897>();
      var10000[47] = (String)Constants.cs<"c",19898>();
      var10000[48] = (String)Constants.cs<"c",19899>();
      var10000[49] = (String)Constants.cs<"c",19900>();
      var10000[50] = (String)Constants.cs<"c",19901>();
      var10000[51] = (String)Constants.cs<"c",19902>();
      var10000[52] = (String)Constants.cs<"c",19903>();
      var10000[53] = (String)Constants.cs<"c",19904>();
      var10000[54] = (String)Constants.cs<"c",19905>();
      var10000[55] = (String)Constants.cs<"c",19906>();
      var10000[56] = (String)Constants.cs<"c",19907>();
      var10000[57] = (String)Constants.cs<"c",19908>();
      var10000[58] = (String)Constants.cs<"c",19909>();
      var10000[59] = (String)Constants.cs<"c",19910>();
      var10000[60] = (String)Constants.cs<"c",19911>();
      var10000[61] = (String)Constants.cs<"c",19912>();
      var10000[62] = (String)Constants.cs<"c",19913>();
      var10000[63] = (String)Constants.cs<"c",19914>();
      var10000[64] = (String)Constants.cs<"c",19915>();
      var10000[65] = (String)Constants.cs<"c",19916>();
      var10000[66] = (String)Constants.cs<"c",19917>();
      var10000[67] = (String)Constants.cs<"c",19918>();
      var10000[68] = (String)Constants.cs<"c",19919>();
      var10000[69] = (String)Constants.cs<"c",19920>();
      var10000[70] = (String)Constants.cs<"c",19921>();
      var10000[71] = (String)Constants.cs<"c",19922>();
      var10000[72] = (String)Constants.cs<"c",19923>();
      var10000[73] = (String)Constants.cs<"c",19924>();
      var10000[74] = (String)Constants.cs<"c",19925>();
      var10000[75] = (String)Constants.cs<"c",19926>();
      var10000[76] = (String)Constants.cs<"c",19927>();
      var10000[77] = (String)Constants.cs<"c",19928>();
      var10000[78] = (String)Constants.cs<"c",19929>();
      var10000[79] = (String)Constants.cs<"c",19930>();
      var10000[80] = (String)Constants.cs<"c",19931>();
      var10000[81] = (String)Constants.cs<"c",19932>();
      var10000[82] = (String)Constants.cs<"c",19933>();
      var10000[83] = (String)Constants.cs<"c",19934>();
      var10000[84] = (String)Constants.cs<"c",19935>();
      var10000[85] = (String)Constants.cs<"c",19936>();
      var10000[86] = (String)Constants.cs<"c",19937>();
      var10000[87] = (String)Constants.cs<"c",19938>();
      var10000[88] = (String)Constants.cs<"c",19939>();
      var10000[89] = (String)Constants.cs<"c",19940>();
      var10000[90] = (String)Constants.cs<"c",19941>();
      var10000[91] = (String)Constants.cs<"c",19942>();
      var10000[92] = (String)Constants.cs<"c",19943>();
      var10000[93] = (String)Constants.cs<"c",19944>();
      var10000[94] = (String)Constants.cs<"c",19945>();
      var10000[95] = (String)Constants.cs<"c",19946>();
      var10000[96] = (String)Constants.cs<"c",19947>();
      var10000[97] = (String)Constants.cs<"c",19948>();
      var10000[98] = (String)Constants.cs<"c",19949>();
      var10000[99] = (String)Constants.cs<"c",19950>();
      var10000[100] = (String)Constants.cs<"c",19951>();
      var10000[101] = (String)Constants.cs<"c",19952>();
      var10000[102] = (String)Constants.cs<"c",19953>();
      var10000[103] = (String)Constants.cs<"c",19954>();
      var10000[104] = (String)Constants.cs<"c",19955>();
      var10000[105] = (String)Constants.cs<"c",19956>();
      var10000[106] = (String)Constants.cs<"c",19957>();
      var10000[107] = (String)Constants.cs<"c",19958>();
      var10000[108] = (String)Constants.cs<"c",19959>();
      var10000[109] = (String)Constants.cs<"c",19960>();
      var10000[110] = (String)Constants.cs<"c",19961>();
      var10000[111] = (String)Constants.cs<"c",19962>();
      var10000[112] = (String)Constants.cs<"c",19963>();
      var10000[113] = (String)Constants.cs<"c",19964>();
      var10000[114] = (String)Constants.cs<"c",19965>();
      var10000[115] = (String)Constants.cs<"c",19966>();
      var10000[116] = (String)Constants.cs<"c",19967>();
      var10000[117] = (String)Constants.cs<"c",19968>();
      var10000[118] = (String)Constants.cs<"c",19969>();
      var10000[119] = (String)Constants.cs<"c",19970>();
      var10000[120] = (String)Constants.cs<"c",19971>();
      var10000[121] = (String)Constants.cs<"c",19972>();
      var10000[122] = (String)Constants.cs<"c",19973>();
      var10000[123] = (String)Constants.cs<"c",19974>();
      var10000[124] = (String)Constants.cs<"c",19975>();
      var10000[125] = (String)Constants.cs<"c",19976>();
      var10000[126] = (String)Constants.cs<"c",19977>();
      var10000[127] = (String)Constants.cs<"c",19978>();
      var10000[128] = (String)Constants.cs<"c",19979>();
      var10000[129] = (String)Constants.cs<"c",19980>();
      var10000[130] = (String)Constants.cs<"c",19981>();
      var10000[131] = (String)Constants.cs<"c",19982>();
      var10000[132] = (String)Constants.cs<"c",19983>();
      var10000[133] = (String)Constants.cs<"c",19984>();
      var10000[134] = (String)Constants.cs<"c",19985>();
      var10000[135] = (String)Constants.cs<"c",19986>();
      var10000[136] = (String)Constants.cs<"c",19987>();
      var10000[137] = (String)Constants.cs<"c",19988>();
      var10000[138] = (String)Constants.cs<"c",19989>();
      var10000[139] = (String)Constants.cs<"c",19990>();
      var10000[140] = (String)Constants.cs<"c",19991>();
      var10000[141] = (String)Constants.cs<"c",19992>();
      var10000[142] = (String)Constants.cs<"c",19993>();
      var10000[143] = (String)Constants.cs<"c",19994>();
      var10000[144] = (String)Constants.cs<"c",19995>();
      var10000[145] = (String)Constants.cs<"c",19996>();
      var10000[146] = (String)Constants.cs<"c",19997>();
      var10000[147] = (String)Constants.cs<"c",19998>();
      var10000[148] = (String)Constants.cs<"c",19999>();
      var10000[149] = (String)Constants.cs<"c",20000>();
      var10000[150] = (String)Constants.cs<"c",20001>();
      var10000[151] = (String)Constants.cs<"c",20002>();
      var10000[152] = (String)Constants.cs<"c",20003>();
      var10000[153] = (String)Constants.cs<"c",20004>();
      var10000[154] = (String)Constants.cs<"c",20005>();
      var10000[155] = (String)Constants.cs<"c",20006>();
      var10000[156] = (String)Constants.cs<"c",20007>();
      var10000[157] = (String)Constants.cs<"c",20008>();
      var10000[158] = (String)Constants.cs<"c",20009>();
      var10000[159] = (String)Constants.cs<"c",20010>();
      var10000[160] = (String)Constants.cs<"c",20011>();
      var10000[161] = (String)Constants.cs<"c",20012>();
      var10000[162] = (String)Constants.cs<"c",20013>();
      var10000[163] = (String)Constants.cs<"c",20014>();
      var10000[164] = (String)Constants.cs<"c",20015>();
      var10000[165] = (String)Constants.cs<"c",20016>();
      var10000[166] = (String)Constants.cs<"c",20017>();
      var10000[167] = (String)Constants.cs<"c",20018>();
      var10000[168] = (String)Constants.cs<"c",20019>();
      var10000[169] = (String)Constants.cs<"c",20020>();
      var10000[170] = (String)Constants.cs<"c",20021>();
      var10000[171] = (String)Constants.cs<"c",20022>();
      var10000[172] = (String)Constants.cs<"c",20023>();
      var10000[173] = (String)Constants.cs<"c",20024>();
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

            if (var12.getName().equals((String)Constants.cs<"c",20025>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",20026>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",34107>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20027>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34108>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",20028>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",20029>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",20030>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34109>(), 0L);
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
         if (var8 != 't' && var8 != 206 && var8 != 249 && var8 != 214) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 206) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",20031>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",20032>()))
            .append((String)Constants.cs<"c",20033>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
            (String)Constants.cs<"c",20034>() + (String)Constants.cs<"c",20035>() + var1 + (String)Constants.cs<"c",20036>() + var2.toString(), var5
         );
      }
   }
}
