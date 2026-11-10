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
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2791;

public class 6Z {
   public static final int 0;
   private final class_1937 1;
   private class_2791 9;
   private static final long a = dev.krypton.d.a(3263400561584212677L, 5943160853270018483L, MethodHandles.lookup().lookupClass()).a(184809778766321L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[61];
   private static final String[] f = new String[61];

   public _Z/* $VF was: 6Z*/(class_1937 var1) {
      this.1 = var1;
   }

   public class_2680 _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 5
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 6
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 3
      // 02b: pop
      // 02c: getstatic dev/krypton/6Z.a J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 035: astore 7
      // 037: aload 0
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36362 ]
      // 03b: lload 3
      // 03c: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: iload 5
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36363 ]
      // 046: lload 3
      // 047: invokedynamic $ (Ljava/lang/Object;IJJ)Z bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 7
      // 04e: ifnull 076
      // 051: ifeq 072
      // 054: goto 05b
      // 057: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05a: athrow
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36364 ]
      // 05e: lload 3
      // 05f: invokedynamic Í (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36365 ]
      // 067: lload 3
      // 068: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: areturn
      // 06e: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 071: athrow
      // 072: iload 6
      // 074: bipush 4
      // 075: ishr
      // 076: istore 8
      // 078: iload 2
      // 079: bipush 4
      // 07a: ishr
      // 07b: istore 9
      // 07d: aload 0
      // 07e: aload 7
      // 080: ifnull 11f
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36366 ]
      // 086: lload 3
      // 087: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifnull 117
      // 08f: goto 096
      // 092: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: aload 0
      // 097: aload 7
      // 099: ifnull 11f
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36367 ]
      // 0a6: lload 3
      // 0a7: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36368 ]
      // 0af: lload 3
      // 0b0: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36369 ]
      // 0b8: lload 3
      // 0b9: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: iload 8
      // 0c0: if_icmpne 117
      // 0c3: goto 0ca
      // 0c6: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c9: athrow
      // 0ca: aload 0
      // 0cb: aload 7
      // 0cd: ifnull 11f
      // 0d0: goto 0d7
      // 0d3: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d6: athrow
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36370 ]
      // 0da: lload 3
      // 0db: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36371 ]
      // 0e3: lload 3
      // 0e4: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36372 ]
      // 0ec: lload 3
      // 0ed: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: iload 9
      // 0f4: if_icmpne 117
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36373 ]
      // 102: lload 3
      // 103: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: astore 10
      // 10a: lload 3
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36374 ]
      // 10e: lcmp
      // 10f: ifge 141
      // 112: aload 7
      // 114: ifnonnull 141
      // 117: aload 0
      // 118: goto 11f
      // 11b: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11e: athrow
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36375 ]
      // 122: lload 3
      // 123: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: iload 8
      // 12a: iload 9
      // 12c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36376 ]
      // 12f: lload 3
      // 130: invokedynamic Í (JJ)Lnet/minecraft/class_2806; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: bipush 0
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36377 ]
      // 139: lload 3
      // 13a: invokedynamic $ (Ljava/lang/Object;IILjava/lang/Object;ZJJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: astore 10
      // 141: aload 10
      // 143: aload 7
      // 145: ifnull 16b
      // 148: ifnonnull 169
      // 14b: goto 152
      // 14e: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 151: athrow
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36378 ]
      // 155: lload 3
      // 156: invokedynamic Í (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36379 ]
      // 15e: lload 3
      // 15f: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: areturn
      // 165: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 168: athrow
      // 169: aload 10
      // 16b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36380 ]
      // 16e: lload 3
      // 16f: invokedynamic $ (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 10
      // 176: iload 5
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36381 ]
      // 17b: lload 3
      // 17c: invokedynamic $ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aaload
      // 182: astore 11
      // 184: aload 7
      // 186: ifnull 1b8
      // 189: aload 11
      // 18b: ifnonnull 1ac
      // 18e: goto 195
      // 191: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 194: athrow
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36382 ]
      // 198: lload 3
      // 199: invokedynamic Í (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36383 ]
      // 1a1: lload 3
      // 1a2: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: areturn
      // 1a8: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ab: athrow
      // 1ac: aload 0
      // 1ad: aload 10
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36384 ]
      // 1b2: lload 3
      // 1b3: invokedynamic ö (Ljava/lang/Object;Lnet/minecraft/class_2791;JJ)V bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: aload 11
      // 1ba: iload 6
      // 1bc: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4189 ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36385 ]
      // 1c1: lload 3
      // 1c2: lxor
      // 1c3: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: iand
      // 1c9: iload 5
      // 1cb: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4190 ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36386 ]
      // 1d0: lload 3
      // 1d1: lxor
      // 1d2: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: iand
      // 1d8: iload 2
      // 1d9: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4191 ]
      // 1db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36387 ]
      // 1de: lload 3
      // 1df: lxor
      // 1e0: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: iand
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36388 ]
      // 1e9: lload 3
      // 1ea: invokedynamic $ (Ljava/lang/Object;IIIJJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: areturn
   }

   public class_2680 _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[0];
      class_2338 var2 = (class_2338)var1[1];
      var3 = a ^ var3;
      long var5 = (var3 ^ (long)Constants.cl<"c",36389>()) & (long)Constants.cl<"c",36390>();
      int var10001 = b<"$">(var2, (long)Constants.cl<"c",36391>(), var3);
      int var10002 = b<"$">(var2, (long)Constants.cl<"c",36392>(), var3);
      Object[] var10006 = new Object[]{null, null, null, b<"$">(var2, (long)Constants.cl<"c",36393>(), var3)};
      var10006[2] = var5;
      var10006[1] = var10002;
      var10006[0] = var10001;
      return b<"$">(this, var10006, (long)Constants.cl<"c",36394>(), var3);
   }

   public int _/* $VF was: 6*/(Object[] param1) {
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
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 4
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 5
      // 021: dup
      // 022: bipush 1
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 6
      // 02c: pop
      // 02d: getstatic dev/krypton/6Z.a J
      // 030: lload 2
      // 031: lxor
      // 032: lstore 2
      // 033: lload 2
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36395 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36396 ]
      // 03c: land
      // 03d: lstore 7
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36397 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36398 ]
      // 047: land
      // 048: lstore 9
      // 04a: pop2
      // 04b: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 04e: astore 11
      // 050: aload 0
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36399 ]
      // 054: lload 2
      // 055: invokedynamic Í (JJ)Lnet/minecraft/class_1944; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: iload 4
      // 05c: lload 7
      // 05e: iload 6
      // 060: iload 5
      // 062: bipush 5
      // 063: anewarray 4
      // 066: dup_x1
      // 067: swap
      // 068: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06b: bipush 4
      // 06c: swap
      // 06d: aastore
      // 06e: dup_x1
      // 06f: swap
      // 070: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 073: bipush 3
      // 074: swap
      // 075: aastore
      // 076: dup_x2
      // 077: dup_x2
      // 078: pop
      // 079: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07c: bipush 2
      // 07d: swap
      // 07e: aastore
      // 07f: dup_x1
      // 080: swap
      // 081: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 084: bipush 1
      // 085: swap
      // 086: aastore
      // 087: dup_x1
      // 088: swap
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36400 ]
      // 08f: lload 2
      // 090: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: aload 0
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36401 ]
      // 099: lload 2
      // 09a: invokedynamic Í (JJ)Lnet/minecraft/class_1944; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: iload 4
      // 0a1: lload 7
      // 0a3: iload 6
      // 0a5: iload 5
      // 0a7: bipush 5
      // 0a8: anewarray 4
      // 0ab: dup_x1
      // 0ac: swap
      // 0ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b0: bipush 4
      // 0b1: swap
      // 0b2: aastore
      // 0b3: dup_x1
      // 0b4: swap
      // 0b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b8: bipush 3
      // 0b9: swap
      // 0ba: aastore
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 2
      // 0c2: swap
      // 0c3: aastore
      // 0c4: dup_x1
      // 0c5: swap
      // 0c6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c9: bipush 1
      // 0ca: swap
      // 0cb: aastore
      // 0cc: dup_x1
      // 0cd: swap
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36402 ]
      // 0d4: lload 2
      // 0d5: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36403 ]
      // 0dd: lload 2
      // 0de: invokedynamic è (IIJJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: istore 12
      // 0e5: iload 12
      // 0e7: aload 11
      // 0e9: ifnull 139
      // 0ec: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4192 ]
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36404 ]
      // 0f1: lload 2
      // 0f2: lxor
      // 0f3: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: if_icmplt 109
      // 0fb: goto 102
      // 0fe: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 101: athrow
      // 102: iload 12
      // 104: ireturn
      // 105: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 108: athrow
      // 109: aload 0
      // 10a: lload 2
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36405 ]
      // 10e: lcmp
      // 10f: ifgt 144
      // 112: aload 11
      // 114: ifnull 144
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36406 ]
      // 11a: lload 2
      // 11b: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36407 ]
      // 123: lload 2
      // 124: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2874; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36408 ]
      // 12c: lload 2
      // 12d: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: goto 139
      // 135: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 138: athrow
      // 139: ifne 143
      // 13c: iload 12
      // 13e: ireturn
      // 13f: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 142: athrow
      // 143: aload 0
      // 144: iload 4
      // 146: iload 6
      // 148: iload 5
      // 14a: lload 9
      // 14c: bipush 4
      // 14d: anewarray 4
      // 150: dup_x2
      // 151: dup_x2
      // 152: pop
      // 153: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 156: bipush 3
      // 157: swap
      // 158: aastore
      // 159: dup_x1
      // 15a: swap
      // 15b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 15e: bipush 2
      // 15f: swap
      // 160: aastore
      // 161: dup_x1
      // 162: swap
      // 163: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 166: bipush 1
      // 167: swap
      // 168: aastore
      // 169: dup_x1
      // 16a: swap
      // 16b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16e: bipush 0
      // 16f: swap
      // 170: aastore
      // 171: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36409 ]
      // 174: lload 2
      // 175: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 11
      // 17c: ifnull 196
      // 17f: ifeq 199
      // 182: goto 189
      // 185: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 188: athrow
      // 189: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4193 ]
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36410 ]
      // 18f: lload 2
      // 190: lxor
      // 191: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: goto 19b
      // 199: iload 12
      // 19b: ireturn
   }

   private int _/* $VF was: 1*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 2
      // 00b: dup
      // 00c: bipush 4
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 7
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 6
      // 021: dup
      // 022: bipush 2
      // 023: aaload
      // 024: checkcast java/lang/Long
      // 027: invokevirtual java/lang/Long.longValue ()J
      // 02a: lstore 3
      // 02b: pop
      // 02c: getstatic dev/krypton/6Z.a J
      // 02f: lload 3
      // 030: lxor
      // 031: lstore 3
      // 032: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 035: astore 8
      // 037: aload 0
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36411 ]
      // 03b: lload 3
      // 03c: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36412 ]
      // 044: lload 3
      // 045: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_3568; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: aload 1
      // 04b: bipush 0
      // 04c: aaload
      // 04d: checkcast net/minecraft/class_1944
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36413 ]
      // 053: lload 3
      // 054: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3562; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: astore 10
      // 05b: aload 10
      // 05d: instanceof net/minecraft/class_3558
      // 060: aload 8
      // 062: ifnull 083
      // 065: ifeq 07b
      // 068: goto 06f
      // 06b: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06e: athrow
      // 06f: aload 10
      // 071: checkcast net/minecraft/class_3558
      // 074: astore 9
      // 076: aload 8
      // 078: ifnonnull 084
      // 07b: bipush 0
      // 07c: goto 083
      // 07f: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 082: athrow
      // 083: ireturn
      // 084: aload 9
      // 086: checkcast dev/krypton/0C
      // 089: invokeinterface dev/krypton/0C.getLightStorage ()Lnet/minecraft/class_3560; 1
      // 08e: astore 10
      // 090: aload 10
      // 092: checkcast dev/krypton/15
      // 095: invokeinterface dev/krypton/15.getStorage ()Lnet/minecraft/class_3556; 1
      // 09a: astore 11
      // 09c: aload 11
      // 09e: checkcast dev/krypton/4R
      // 0a1: invokeinterface dev/krypton/4R.getArrays ()Lit/unimi/dsi/fastutil/longs/Long2ObjectOpenHashMap; 1
      // 0a6: iload 6
      // 0a8: bipush 4
      // 0a9: ishr
      // 0aa: iload 2
      // 0ab: bipush 4
      // 0ac: ishr
      // 0ad: iload 7
      // 0af: bipush 4
      // 0b0: ishr
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36414 ]
      // 0b4: lload 3
      // 0b5: invokedynamic è (IIIJJ)J bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36415 ]
      // 0bd: lload 3
      // 0be: invokedynamic $ (Ljava/lang/Object;JJJ)Ljava/lang/Object; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: checkcast net/minecraft/class_2804
      // 0c6: astore 12
      // 0c8: aload 12
      // 0ca: lload 3
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36416 ]
      // 0ce: lcmp
      // 0cf: ifgt 0e3
      // 0d2: aload 8
      // 0d4: ifnull 0e3
      // 0d7: ifnull 0fb
      // 0da: goto 0e1
      // 0dd: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0e0: athrow
      // 0e1: aload 12
      // 0e3: aload 8
      // 0e5: ifnull 103
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36417 ]
      // 0eb: lload 3
      // 0ec: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ifeq 101
      // 0f4: goto 0fb
      // 0f7: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fa: athrow
      // 0fb: bipush 0
      // 0fc: ireturn
      // 0fd: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 100: athrow
      // 101: aload 12
      // 103: iload 6
      // 105: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4194 ]
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36418 ]
      // 10b: lload 3
      // 10c: lxor
      // 10d: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: iand
      // 113: iload 2
      // 114: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4195 ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36419 ]
      // 11a: lload 3
      // 11b: lxor
      // 11c: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: iand
      // 122: iload 7
      // 124: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4196 ]
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36420 ]
      // 12a: lload 3
      // 12b: lxor
      // 12c: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: iand
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36421 ]
      // 135: lload 3
      // 136: invokedynamic $ (Ljava/lang/Object;IIIJJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ireturn
   }

   public boolean _/* $VF was: 3*/(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 6
      // 017: dup
      // 018: bipush 1
      // 019: aaload
      // 01a: checkcast java/lang/Integer
      // 01d: invokevirtual java/lang/Integer.intValue ()I
      // 020: istore 2
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 3
      // 02b: pop
      // 02c: getstatic dev/krypton/6Z.a J
      // 02f: lload 4
      // 031: lxor
      // 032: lstore 4
      // 034: lload 4
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36422 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36423 ]
      // 03e: land
      // 03f: lstore 7
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36424 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36425 ]
      // 049: land
      // 04a: lstore 9
      // 04c: pop2
      // 04d: aload 0
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36426 ]
      // 051: lload 4
      // 053: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36427 ]
      // 05b: lload 4
      // 05d: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: istore 12
      // 064: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 067: iload 2
      // 068: bipush 1
      // 069: iadd
      // 06a: istore 13
      // 06c: astore 11
      // 06e: iload 13
      // 070: iload 12
      // 072: if_icmpgt 152
      // 075: aload 0
      // 076: iload 3
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36428 ]
      // 07a: lload 4
      // 07c: lcmp
      // 07d: ifle 0fa
      // 080: aload 11
      // 082: ifnull 0fa
      // 085: iload 13
      // 087: lload 7
      // 089: iload 6
      // 08b: bipush 4
      // 08c: anewarray 4
      // 08f: dup_x1
      // 090: swap
      // 091: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 094: bipush 3
      // 095: swap
      // 096: aastore
      // 097: dup_x2
      // 098: dup_x2
      // 099: pop
      // 09a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09d: bipush 2
      // 09e: swap
      // 09f: aastore
      // 0a0: dup_x1
      // 0a1: swap
      // 0a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a5: bipush 1
      // 0a6: swap
      // 0a7: aastore
      // 0a8: dup_x1
      // 0a9: swap
      // 0aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36429 ]
      // 0b3: lload 4
      // 0b5: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 11
      // 0bc: ifnull 15c
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c5: athrow
      // 0c6: ifeq 0f1
      // 0c9: goto 0d0
      // 0cc: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cf: athrow
      // 0d0: iload 13
      // 0d2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4197 ]
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36430 ]
      // 0d8: lload 4
      // 0da: lxor
      // 0db: invokedynamic o (IJ)I bsm=dev/krypton/6Z.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ior
      // 0e1: istore 13
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36431 ]
      // 0e6: lload 4
      // 0e8: lcmp
      // 0e9: iflt 14d
      // 0ec: aload 11
      // 0ee: ifnonnull 14a
      // 0f1: aload 0
      // 0f2: iload 3
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f9: athrow
      // 0fa: iload 13
      // 0fc: lload 9
      // 0fe: iload 6
      // 100: bipush 4
      // 101: anewarray 4
      // 104: dup_x1
      // 105: swap
      // 106: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 109: bipush 3
      // 10a: swap
      // 10b: aastore
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 2
      // 113: swap
      // 114: aastore
      // 115: dup_x1
      // 116: swap
      // 117: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11a: bipush 1
      // 11b: swap
      // 11c: aastore
      // 11d: dup_x1
      // 11e: swap
      // 11f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 122: bipush 0
      // 123: swap
      // 124: aastore
      // 125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36432 ]
      // 128: lload 4
      // 12a: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36433 ]
      // 132: lload 4
      // 134: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: aload 11
      // 13b: ifnull 149
      // 13e: ifeq 14a
      // 141: goto 148
      // 144: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 147: athrow
      // 148: bipush 0
      // 149: ireturn
      // 14a: iinc 13 1
      // 14d: aload 11
      // 14f: ifnonnull 06e
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36434 ]
      // 155: lload 4
      // 157: lcmp
      // 158: iflt 14d
      // 15b: bipush 1
      // 15c: ireturn
   }

   public boolean _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 3
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 3
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 5
      // 021: dup
      // 022: bipush 0
      // 023: aaload
      // 024: checkcast java/lang/Integer
      // 027: invokevirtual java/lang/Integer.intValue ()I
      // 02a: istore 2
      // 02b: pop
      // 02c: getstatic dev/krypton/6Z.a J
      // 02f: lload 5
      // 031: lxor
      // 032: lstore 5
      // 034: invokestatic dev/krypton/39.3 ()[Ljava/lang/String;
      // 037: astore 7
      // 039: aload 0
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36435 ]
      // 03d: lload 5
      // 03f: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: iload 4
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36436 ]
      // 049: lload 5
      // 04b: invokedynamic $ (Ljava/lang/Object;IJJ)Z bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 7
      // 052: ifnull 068
      // 055: ifeq 065
      // 058: goto 05f
      // 05b: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05e: athrow
      // 05f: bipush 1
      // 060: ireturn
      // 061: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 064: athrow
      // 065: iload 2
      // 066: bipush 4
      // 067: ishr
      // 068: istore 8
      // 06a: iload 3
      // 06b: bipush 4
      // 06c: ishr
      // 06d: istore 9
      // 06f: aload 0
      // 070: aload 7
      // 072: ifnull 11a
      // 075: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36437 ]
      // 078: lload 5
      // 07a: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ifnull 112
      // 082: goto 089
      // 085: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 088: athrow
      // 089: aload 0
      // 08a: aload 7
      // 08c: ifnull 11a
      // 08f: goto 096
      // 092: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 095: athrow
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36438 ]
      // 099: lload 5
      // 09b: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36439 ]
      // 0a3: lload 5
      // 0a5: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36440 ]
      // 0ad: lload 5
      // 0af: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: iload 8
      // 0b6: if_icmpne 112
      // 0b9: goto 0c0
      // 0bc: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: aload 7
      // 0c3: ifnull 11a
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0cc: athrow
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36441 ]
      // 0d0: lload 5
      // 0d2: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36442 ]
      // 0da: lload 5
      // 0dc: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1923; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36443 ]
      // 0e4: lload 5
      // 0e6: invokedynamic a (Ljava/lang/Object;JJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: iload 9
      // 0ed: if_icmpne 112
      // 0f0: goto 0f7
      // 0f3: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36444 ]
      // 0fb: lload 5
      // 0fd: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: astore 10
      // 104: lload 5
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36445 ]
      // 109: lcmp
      // 10a: ifge 13f
      // 10d: aload 7
      // 10f: ifnonnull 13f
      // 112: aload 0
      // 113: goto 11a
      // 116: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 119: athrow
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36446 ]
      // 11d: lload 5
      // 11f: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: iload 8
      // 126: iload 9
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36447 ]
      // 12b: lload 5
      // 12d: invokedynamic Í (JJ)Lnet/minecraft/class_2806; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: bipush 0
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36448 ]
      // 136: lload 5
      // 138: invokedynamic $ (Ljava/lang/Object;IILjava/lang/Object;ZJJ)Lnet/minecraft/class_2791; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: astore 10
      // 13f: aload 10
      // 141: aload 7
      // 143: ifnull 165
      // 146: ifnonnull 156
      // 149: goto 150
      // 14c: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 14f: athrow
      // 150: bipush 1
      // 151: ireturn
      // 152: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 155: athrow
      // 156: aload 0
      // 157: aload 10
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36449 ]
      // 15c: lload 5
      // 15e: invokedynamic ö (Ljava/lang/Object;Lnet/minecraft/class_2791;JJ)V bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 10
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36450 ]
      // 168: lload 5
      // 16a: invokedynamic $ (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2826; bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: aload 10
      // 171: iload 4
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36451 ]
      // 176: lload 5
      // 178: invokedynamic $ (Ljava/lang/Object;IJJ)I bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: aaload
      // 17e: astore 11
      // 180: aload 11
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36452 ]
      // 185: lload 5
      // 187: lcmp
      // 188: ifle 19c
      // 18b: aload 7
      // 18d: ifnull 19c
      // 190: ifnull 1b5
      // 193: goto 19a
      // 196: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 199: athrow
      // 19a: aload 11
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 36453 ]
      // 19f: lload 5
      // 1a1: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6Z.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 7
      // 1a8: ifnull 1b6
      // 1ab: ifeq 1b9
      // 1ae: goto 1b5
      // 1b1: invokestatic dev/krypton/6Z.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1b4: athrow
      // 1b5: bipush 1
      // 1b6: goto 1ba
      // 1b9: bipush 0
      // 1ba: ireturn
   }

   static {
      a.b804821ee8d998c32.a.init(6Z.class, 84);
      a();
      long var0 = a ^ 85424907497358L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = ":\u007fK\u0090VX\u0011án\f\u0014÷á\u000f8µ|^¬\u0005\u009a\u007f'\u009c";
      int var7 = ":\u007fK\u0090VX\u0011án\f\u0014÷á\u000f8µ|^¬\u0005\u009a\u007f'\u009c".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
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
         long var10004 = (var12[0] & 255L) << 56
            | (var12[1] & 255L) << 48
            | (var12[2] & 255L) << 40
            | (var12[3] & 255L) << 32
            | (var12[4] & 255L) << 24
            | (var12[5] & 255L) << 16
            | (var12[6] & 255L) << 8
            | var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      b = var8;
      c = new Integer[3];
      0 = a<"o">(10503, var0 ^ 929806902947943150L);
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",36454>()) ^ (int)Constants.ci<"c",4198>();
      if (c[var3] == null) {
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
         long var5 = b[var3];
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
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",21850>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",21851>()),
                  new IvParameterSpec(new byte[8])
               };
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",21852>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4199>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4200>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4201>()) << 8
            | var10[7] & (int)Constants.ci<"c",4202>();
         c[var3] = var15;
      }

      return c[var3];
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
            (String)Constants.cs<"c",21853>() + (String)Constants.cs<"c",21854>() + var1 + (String)Constants.cs<"c",21855>() + var2.toString(), var5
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
               case 0 -> 32;
               case 1 -> 21;
               case 2 -> 25;
               case 3 -> 37;
               case 4 -> 7;
               case 5 -> 9;
               case 6 -> 46;
               case 7 -> 54;
               case 8 -> 47;
               case 9 -> 40;
               case 10 -> 14;
               case 11 -> 19;
               case 12 -> 10;
               case 13 -> 41;
               case 14 -> 36;
               case 15 -> 52;
               case 16 -> 3;
               case 17 -> 42;
               case 18 -> 53;
               case 19 -> 0;
               case 20 -> 1;
               case 21 -> 8;
               case 22 -> 27;
               case 23 -> 34;
               case 24 -> 55;
               case 25 -> 18;
               case 26 -> 30;
               case 27 -> 45;
               case 28 -> 29;
               case 29 -> 44;
               case 30 -> 4;
               case 31 -> 59;
               case 32 -> 51;
               case 33 -> 6;
               case 34 -> 38;
               case 35 -> 63;
               case 36 -> 24;
               case 37 -> 13;
               case 38 -> 43;
               case 39 -> 57;
               case 40 -> 11;
               case 41 -> 33;
               case 42 -> 31;
               case 43 -> 12;
               case 44 -> 48;
               case 45 -> 35;
               case 46 -> 20;
               case 47 -> 22;
               case 48 -> 16;
               case 49 -> 26;
               case 50 -> 58;
               case 51 -> 56;
               case 52 -> 5;
               case 53 -> 61;
               case 54 -> 60;
               case 55 -> 28;
               case 56 -> 62;
               case 57 -> 50;
               case 58 -> 23;
               case 59 -> 49;
               case 60 -> 2;
               case 61 -> 15;
               case 62 -> 17;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      Object[] var10000 = e;
      e[0] = (String)Constants.cs<"c",21856>();
      var10000[1] = int.class;
      f[1] = (String)Constants.cs<"c",21857>();
      var10000[2] = long.class;
      f[2] = (String)Constants.cs<"c",21858>();
      var10000[3] = (String)Constants.cs<"c",21859>();
      var10000[4] = (String)Constants.cs<"c",21860>();
      var10000[5] = (String)Constants.cs<"c",21861>();
      var10000[6] = (String)Constants.cs<"c",21862>();
      var10000[7] = (String)Constants.cs<"c",21863>();
      var10000[8] = (String)Constants.cs<"c",21864>();
      var10000[9] = (String)Constants.cs<"c",21865>();
      var10000[10] = boolean.class;
      f[10] = (String)Constants.cs<"c",21866>();
      var10000[11] = (String)Constants.cs<"c",21867>();
      var10000[12] = (String)Constants.cs<"c",21868>();
      var10000[13] = (String)Constants.cs<"c",21869>();
      var10000[14] = (String)Constants.cs<"c",21870>();
      var10000[15] = (String)Constants.cs<"c",21871>();
      var10000[16] = (String)Constants.cs<"c",21872>();
      var10000[17] = (String)Constants.cs<"c",21873>();
      var10000[18] = (String)Constants.cs<"c",21874>();
      var10000[19] = (String)Constants.cs<"c",21875>();
      var10000[20] = (String)Constants.cs<"c",21876>();
      var10000[21] = (String)Constants.cs<"c",21877>();
      var10000[22] = (String)Constants.cs<"c",21878>();
      var10000[23] = (String)Constants.cs<"c",21879>();
      var10000[24] = (String)Constants.cs<"c",21880>();
      var10000[25] = (String)Constants.cs<"c",21881>();
      var10000[26] = (String)Constants.cs<"c",21882>();
      var10000[27] = (String)Constants.cs<"c",21883>();
      var10000[28] = (String)Constants.cs<"c",21884>();
      var10000[29] = (String)Constants.cs<"c",21885>();
      var10000[30] = (String)Constants.cs<"c",21886>();
      var10000[31] = (String)Constants.cs<"c",21887>();
      var10000[32] = (String)Constants.cs<"c",21888>();
      var10000[33] = (String)Constants.cs<"c",21889>();
      var10000[34] = (String)Constants.cs<"c",21890>();
      var10000[35] = (String)Constants.cs<"c",21891>();
      var10000[36] = (String)Constants.cs<"c",21892>();
      var10000[37] = (String)Constants.cs<"c",21893>();
      var10000[38] = (String)Constants.cs<"c",21894>();
      var10000[39] = (String)Constants.cs<"c",21895>();
      var10000[40] = (String)Constants.cs<"c",21896>();
      var10000[41] = (String)Constants.cs<"c",21897>();
      var10000[42] = (String)Constants.cs<"c",21898>();
      var10000[43] = (String)Constants.cs<"c",21899>();
      var10000[44] = (String)Constants.cs<"c",21900>();
      var10000[45] = (String)Constants.cs<"c",21901>();
      var10000[46] = (String)Constants.cs<"c",21902>();
      var10000[47] = (String)Constants.cs<"c",21903>();
      var10000[48] = (String)Constants.cs<"c",21904>();
      var10000[49] = (String)Constants.cs<"c",21905>();
      var10000[50] = (String)Constants.cs<"c",21906>();
      var10000[51] = (String)Constants.cs<"c",21907>();
      var10000[52] = (String)Constants.cs<"c",21908>();
      var10000[53] = (String)Constants.cs<"c",21909>();
      var10000[54] = (String)Constants.cs<"c",21910>();
      var10000[55] = (String)Constants.cs<"c",21911>();
      var10000[56] = (String)Constants.cs<"c",21912>();
      var10000[57] = (String)Constants.cs<"c",21913>();
      var10000[58] = (String)Constants.cs<"c",21914>();
      var10000[59] = (String)Constants.cs<"c",21915>();
      var10000[60] = (String)Constants.cs<"c",21916>();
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

   private static native Field b(Class var0, String var1, Class var2);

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

            if (var12.getName().equals((String)Constants.cs<"c",21917>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",21918>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b((long)Constants.cl<"c",36455>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",21919>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",36456>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",21920>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",21921>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",21922>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b((long)Constants.cl<"c",36457>(), 0L);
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
         if (var8 != 'a' && var8 != 246 && var8 != 205 && var8 != 'e') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 232) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",21923>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",21924>()))
            .append((String)Constants.cs<"c",21925>())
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
            (String)Constants.cs<"c",21926>() + (String)Constants.cs<"c",21927>() + var1 + (String)Constants.cs<"c",21928>() + var2.toString(), var5
         );
      }
   }
}
