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
import net.minecraft.class_10055;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_12080;

public class 68 extends 5u {
   private static 68 1;
   private 49 3;
   private 4j 8;
   private 4j 4;
   private class_8685 9;
   private String 0;
   private static final long b = dev.krypton.d.a(-1726338771048057167L, 3028918107564580071L, MethodHandles.lookup().lookupClass()).a(206751946999735L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[121];
   private static final String[] p = new String[121];

   public _8/* $VF was: 68*/(int var1, char var2, char var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long var6 = (var4 ^ (long)Constants.cl<"c",34628>()) & (long)Constants.cl<"c",34629>();
      super(var6);
      e<"ç">(this, null, (long)Constants.cl<"c",34630>(), var4);
      e<"ç">(this, (String)Constants.cs<"c",20516>(), (long)Constants.cl<"c",34631>(), var4);
   }

   public static 68 _/* $VF was: 1*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return e<"¢">((long)Constants.cl<"c",34632>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   private static class_1011 _/* $VF was: 7*/(Object[] param0) {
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
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 1
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_1011
      // 011: astore 3
      // 012: pop
      // 013: getstatic dev/krypton/68.b J
      // 016: lload 1
      // 017: lxor
      // 018: lstore 1
      // 019: lload 1
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34633 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34634 ]
      // 022: land
      // 023: lstore 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34635 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34636 ]
      // 02d: land
      // 02e: lstore 6
      // 030: pop2
      // 031: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 034: astore 8
      // 036: aload 3
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34637 ]
      // 03a: lload 1
      // 03b: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: istore 9
      // 042: aload 8
      // 044: aload 3
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34638 ]
      // 048: lload 1
      // 049: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: istore 10
      // 050: ifnull 0cc
      // 053: iload 10
      // 055: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3846 ]
      // 057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34639 ]
      // 05a: lload 1
      // 05b: lxor
      // 05c: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: if_icmpne 0bb
      // 064: goto 06b
      // 067: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06a: athrow
      // 06b: iload 9
      // 06d: aload 8
      // 06f: ifnull 131
      // 072: goto 079
      // 075: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 078: athrow
      // 079: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3847 ]
      // 07b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34640 ]
      // 07e: lload 1
      // 07f: lxor
      // 080: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: if_icmpeq 12f
      // 088: goto 08f
      // 08b: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08e: athrow
      // 08f: iload 9
      // 091: lload 1
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34641 ]
      // 095: lcmp
      // 096: ifge 131
      // 099: aload 8
      // 09b: ifnull 131
      // 09e: goto 0a5
      // 0a1: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a4: athrow
      // 0a5: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3848 ]
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34642 ]
      // 0aa: lload 1
      // 0ab: lxor
      // 0ac: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: if_icmpeq 12f
      // 0b4: goto 0bb
      // 0b7: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ba: athrow
      // 0bb: aload 3
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34643 ]
      // 0bf: lload 1
      // 0c0: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: goto 0cc
      // 0c8: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0cb: athrow
      // 0cc: new java/lang/IllegalStateException
      // 0cf: dup
      // 0d0: new java/lang/StringBuilder
      // 0d3: dup
      // 0d4: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d7: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3849 ]
      // 0d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34644 ]
      // 0dc: lload 1
      // 0dd: lxor
      // 0de: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34645 ]
      // 0e6: lload 1
      // 0e7: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: iload 10
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34646 ]
      // 0f1: lload 1
      // 0f2: invokedynamic Ú (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3850 ]
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34647 ]
      // 0fc: lload 1
      // 0fd: lxor
      // 0fe: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34648 ]
      // 106: lload 1
      // 107: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: iload 9
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34649 ]
      // 111: lload 1
      // 112: invokedynamic Ú (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 20517 ]
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34650 ]
      // 11c: lload 1
      // 11d: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34651 ]
      // 125: lload 1
      // 126: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 12e: athrow
      // 12f: iload 9
      // 131: aload 8
      // 133: ifnull 154
      // 136: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3851 ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34652 ]
      // 13b: lload 1
      // 13c: lxor
      // 13d: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: if_icmpne 157
      // 145: goto 14c
      // 148: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14b: athrow
      // 14c: bipush 1
      // 14d: goto 154
      // 150: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 153: athrow
      // 154: goto 158
      // 157: bipush 0
      // 158: istore 11
      // 15a: lload 1
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34653 ]
      // 15e: lcmp
      // 15f: ifge 592
      // 162: aload 8
      // 164: ifnull 592
      // 167: iload 11
      // 169: ifeq 523
      // 16c: goto 173
      // 16f: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 172: athrow
      // 173: new net/minecraft/class_1011
      // 176: dup
      // 177: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3852 ]
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34654 ]
      // 17c: lload 1
      // 17d: lxor
      // 17e: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3853 ]
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34655 ]
      // 188: lload 1
      // 189: lxor
      // 18a: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: bipush 1
      // 190: invokespecial net/minecraft/class_1011.<init> (IIZ)V
      // 193: astore 12
      // 195: aload 12
      // 197: aload 3
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34656 ]
      // 19b: lload 1
      // 19c: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: aload 3
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34657 ]
      // 1a5: lload 1
      // 1a6: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: aload 12
      // 1ad: astore 3
      // 1ae: aload 3
      // 1af: bipush 0
      // 1b0: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3854 ]
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34658 ]
      // 1b5: lload 1
      // 1b6: lxor
      // 1b7: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3855 ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34659 ]
      // 1c1: lload 1
      // 1c2: lxor
      // 1c3: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3856 ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34660 ]
      // 1cd: lload 1
      // 1ce: lxor
      // 1cf: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: bipush 0
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34661 ]
      // 1d8: lload 1
      // 1d9: invokedynamic Ú (Ljava/lang/Object;IIIIIJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: aload 3
      // 1df: bipush 4
      // 1e0: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3857 ]
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34662 ]
      // 1e5: lload 1
      // 1e6: lxor
      // 1e7: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3858 ]
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34663 ]
      // 1f1: lload 1
      // 1f2: lxor
      // 1f3: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3859 ]
      // 1fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34664 ]
      // 1fd: lload 1
      // 1fe: lxor
      // 1ff: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: bipush 4
      // 205: bipush 4
      // 206: bipush 1
      // 207: bipush 0
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34665 ]
      // 20b: lload 1
      // 20c: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: aload 3
      // 212: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3860 ]
      // 215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34666 ]
      // 218: lload 1
      // 219: lxor
      // 21a: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3861 ]
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34667 ]
      // 225: lload 1
      // 226: lxor
      // 227: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3862 ]
      // 22f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34668 ]
      // 232: lload 1
      // 233: lxor
      // 234: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3863 ]
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34669 ]
      // 23f: lload 1
      // 240: lxor
      // 241: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: bipush 4
      // 247: bipush 4
      // 248: bipush 1
      // 249: bipush 0
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34670 ]
      // 24d: lload 1
      // 24e: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 3
      // 254: bipush 0
      // 255: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3864 ]
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34671 ]
      // 25b: lload 1
      // 25c: lxor
      // 25d: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3865 ]
      // 265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34672 ]
      // 268: lload 1
      // 269: lxor
      // 26a: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3866 ]
      // 272: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34673 ]
      // 275: lload 1
      // 276: lxor
      // 277: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: bipush 4
      // 27d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3867 ]
      // 280: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34674 ]
      // 283: lload 1
      // 284: lxor
      // 285: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: bipush 1
      // 28b: bipush 0
      // 28c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34675 ]
      // 28f: lload 1
      // 290: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: aload 3
      // 296: bipush 4
      // 297: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3868 ]
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34676 ]
      // 29d: lload 1
      // 29e: lxor
      // 29f: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3869 ]
      // 2a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34677 ]
      // 2aa: lload 1
      // 2ab: lxor
      // 2ac: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3870 ]
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34678 ]
      // 2b7: lload 1
      // 2b8: lxor
      // 2b9: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: bipush 4
      // 2bf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3871 ]
      // 2c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34679 ]
      // 2c5: lload 1
      // 2c6: lxor
      // 2c7: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: bipush 1
      // 2cd: bipush 0
      // 2ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34680 ]
      // 2d1: lload 1
      // 2d2: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: aload 3
      // 2d8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3872 ]
      // 2db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34681 ]
      // 2de: lload 1
      // 2df: lxor
      // 2e0: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3873 ]
      // 2e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34682 ]
      // 2eb: lload 1
      // 2ec: lxor
      // 2ed: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3874 ]
      // 2f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34683 ]
      // 2f8: lload 1
      // 2f9: lxor
      // 2fa: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3875 ]
      // 302: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34684 ]
      // 305: lload 1
      // 306: lxor
      // 307: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: bipush 4
      // 30d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3876 ]
      // 310: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34685 ]
      // 313: lload 1
      // 314: lxor
      // 315: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: bipush 1
      // 31b: bipush 0
      // 31c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34686 ]
      // 31f: lload 1
      // 320: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: aload 3
      // 326: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3877 ]
      // 329: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34687 ]
      // 32c: lload 1
      // 32d: lxor
      // 32e: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3878 ]
      // 336: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34688 ]
      // 339: lload 1
      // 33a: lxor
      // 33b: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3879 ]
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34689 ]
      // 346: lload 1
      // 347: lxor
      // 348: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3880 ]
      // 350: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34690 ]
      // 353: lload 1
      // 354: lxor
      // 355: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: bipush 4
      // 35b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3881 ]
      // 35e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34691 ]
      // 361: lload 1
      // 362: lxor
      // 363: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 368: bipush 1
      // 369: bipush 0
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34692 ]
      // 36d: lload 1
      // 36e: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: aload 3
      // 374: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3882 ]
      // 377: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34693 ]
      // 37a: lload 1
      // 37b: lxor
      // 37c: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3883 ]
      // 384: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34694 ]
      // 387: lload 1
      // 388: lxor
      // 389: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3884 ]
      // 391: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34695 ]
      // 394: lload 1
      // 395: lxor
      // 396: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3885 ]
      // 39e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34696 ]
      // 3a1: lload 1
      // 3a2: lxor
      // 3a3: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: bipush 4
      // 3a9: bipush 4
      // 3aa: bipush 1
      // 3ab: bipush 0
      // 3ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34697 ]
      // 3af: lload 1
      // 3b0: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: aload 3
      // 3b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3886 ]
      // 3b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34698 ]
      // 3bc: lload 1
      // 3bd: lxor
      // 3be: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3887 ]
      // 3c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34699 ]
      // 3c9: lload 1
      // 3ca: lxor
      // 3cb: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3888 ]
      // 3d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34700 ]
      // 3d6: lload 1
      // 3d7: lxor
      // 3d8: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3889 ]
      // 3e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34701 ]
      // 3e3: lload 1
      // 3e4: lxor
      // 3e5: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: bipush 4
      // 3eb: bipush 4
      // 3ec: bipush 1
      // 3ed: bipush 0
      // 3ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34702 ]
      // 3f1: lload 1
      // 3f2: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: aload 3
      // 3f8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3890 ]
      // 3fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34703 ]
      // 3fe: lload 1
      // 3ff: lxor
      // 400: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3891 ]
      // 408: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34704 ]
      // 40b: lload 1
      // 40c: lxor
      // 40d: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: bipush 0
      // 413: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3892 ]
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34705 ]
      // 419: lload 1
      // 41a: lxor
      // 41b: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 420: bipush 4
      // 421: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3893 ]
      // 424: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34706 ]
      // 427: lload 1
      // 428: lxor
      // 429: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: bipush 1
      // 42f: bipush 0
      // 430: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34707 ]
      // 433: lload 1
      // 434: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: aload 3
      // 43a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3894 ]
      // 43d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34708 ]
      // 440: lload 1
      // 441: lxor
      // 442: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3895 ]
      // 44a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34709 ]
      // 44d: lload 1
      // 44e: lxor
      // 44f: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 454: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3896 ]
      // 457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34710 ]
      // 45a: lload 1
      // 45b: lxor
      // 45c: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3897 ]
      // 464: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34711 ]
      // 467: lload 1
      // 468: lxor
      // 469: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: bipush 4
      // 46f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3898 ]
      // 472: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34712 ]
      // 475: lload 1
      // 476: lxor
      // 477: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47c: bipush 1
      // 47d: bipush 0
      // 47e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34713 ]
      // 481: lload 1
      // 482: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 487: aload 3
      // 488: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3899 ]
      // 48b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34714 ]
      // 48e: lload 1
      // 48f: lxor
      // 490: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 495: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3900 ]
      // 498: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34715 ]
      // 49b: lload 1
      // 49c: lxor
      // 49d: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3901 ]
      // 4a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34716 ]
      // 4a8: lload 1
      // 4a9: lxor
      // 4aa: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3902 ]
      // 4b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34717 ]
      // 4b5: lload 1
      // 4b6: lxor
      // 4b7: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: bipush 4
      // 4bd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3903 ]
      // 4c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34718 ]
      // 4c3: lload 1
      // 4c4: lxor
      // 4c5: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: bipush 1
      // 4cb: bipush 0
      // 4cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34719 ]
      // 4cf: lload 1
      // 4d0: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: aload 3
      // 4d6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3904 ]
      // 4d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34720 ]
      // 4dc: lload 1
      // 4dd: lxor
      // 4de: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3905 ]
      // 4e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34721 ]
      // 4e9: lload 1
      // 4ea: lxor
      // 4eb: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3906 ]
      // 4f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34722 ]
      // 4f6: lload 1
      // 4f7: lxor
      // 4f8: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3907 ]
      // 500: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34723 ]
      // 503: lload 1
      // 504: lxor
      // 505: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: bipush 4
      // 50b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3908 ]
      // 50e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34724 ]
      // 511: lload 1
      // 512: lxor
      // 513: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: bipush 1
      // 519: bipush 0
      // 51a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34725 ]
      // 51d: lload 1
      // 51e: invokedynamic Ú (Ljava/lang/Object;IIIIIIZZJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 523: aload 3
      // 524: bipush 0
      // 525: bipush 0
      // 526: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3909 ]
      // 529: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34726 ]
      // 52c: lload 1
      // 52d: lxor
      // 52e: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 533: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3910 ]
      // 536: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34727 ]
      // 539: lload 1
      // 53a: lxor
      // 53b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34728 ]
      // 53e: lload 1
      // 53f: lcmp
      // 540: ifle 6a3
      // 543: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: aload 8
      // 54a: ifnull 6a1
      // 54d: lload 4
      // 54f: bipush 6
      // 551: anewarray 491
      // 554: dup_x2
      // 555: dup_x2
      // 556: pop
      // 557: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 55a: bipush 5
      // 55b: swap
      // 55c: aastore
      // 55d: dup_x1
      // 55e: swap
      // 55f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 562: bipush 4
      // 563: swap
      // 564: aastore
      // 565: dup_x1
      // 566: swap
      // 567: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 56a: bipush 3
      // 56b: swap
      // 56c: aastore
      // 56d: dup_x1
      // 56e: swap
      // 56f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 572: bipush 2
      // 573: swap
      // 574: aastore
      // 575: dup_x1
      // 576: swap
      // 577: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 57a: bipush 1
      // 57b: swap
      // 57c: aastore
      // 57d: dup_x1
      // 57e: swap
      // 57f: bipush 0
      // 580: swap
      // 581: aastore
      // 582: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34729 ]
      // 585: lload 1
      // 586: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: goto 592
      // 58e: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 591: athrow
      // 592: iload 11
      // 594: ifeq 605
      // 597: aload 3
      // 598: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3911 ]
      // 59b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34730 ]
      // 59e: lload 1
      // 59f: lxor
      // 5a0: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: bipush 0
      // 5a6: lload 6
      // 5a8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3912 ]
      // 5ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34731 ]
      // 5ae: lload 1
      // 5af: lxor
      // 5b0: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3913 ]
      // 5b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34732 ]
      // 5bb: lload 1
      // 5bc: lxor
      // 5bd: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c2: bipush 6
      // 5c4: anewarray 491
      // 5c7: dup_x1
      // 5c8: swap
      // 5c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5cc: bipush 5
      // 5cd: swap
      // 5ce: aastore
      // 5cf: dup_x1
      // 5d0: swap
      // 5d1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5d4: bipush 4
      // 5d5: swap
      // 5d6: aastore
      // 5d7: dup_x2
      // 5d8: dup_x2
      // 5d9: pop
      // 5da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5dd: bipush 3
      // 5de: swap
      // 5df: aastore
      // 5e0: dup_x1
      // 5e1: swap
      // 5e2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5e5: bipush 2
      // 5e6: swap
      // 5e7: aastore
      // 5e8: dup_x1
      // 5e9: swap
      // 5ea: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5ed: bipush 1
      // 5ee: swap
      // 5ef: aastore
      // 5f0: dup_x1
      // 5f1: swap
      // 5f2: bipush 0
      // 5f3: swap
      // 5f4: aastore
      // 5f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34733 ]
      // 5f8: lload 1
      // 5f9: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: goto 605
      // 601: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 604: athrow
      // 605: aload 3
      // 606: bipush 0
      // 607: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3914 ]
      // 60a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34734 ]
      // 60d: lload 1
      // 60e: lxor
      // 60f: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 614: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3915 ]
      // 617: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34735 ]
      // 61a: lload 1
      // 61b: lxor
      // 61c: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 621: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3916 ]
      // 624: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34736 ]
      // 627: lload 1
      // 628: lxor
      // 629: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62e: lload 4
      // 630: bipush 6
      // 632: anewarray 491
      // 635: dup_x2
      // 636: dup_x2
      // 637: pop
      // 638: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 63b: bipush 5
      // 63c: swap
      // 63d: aastore
      // 63e: dup_x1
      // 63f: swap
      // 640: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 643: bipush 4
      // 644: swap
      // 645: aastore
      // 646: dup_x1
      // 647: swap
      // 648: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 64b: bipush 3
      // 64c: swap
      // 64d: aastore
      // 64e: dup_x1
      // 64f: swap
      // 650: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 653: bipush 2
      // 654: swap
      // 655: aastore
      // 656: dup_x1
      // 657: swap
      // 658: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 65b: bipush 1
      // 65c: swap
      // 65d: aastore
      // 65e: dup_x1
      // 65f: swap
      // 660: bipush 0
      // 661: swap
      // 662: aastore
      // 663: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34737 ]
      // 666: lload 1
      // 667: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66c: aload 3
      // 66d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3917 ]
      // 670: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34738 ]
      // 673: lload 1
      // 674: lxor
      // 675: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3918 ]
      // 67d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34739 ]
      // 680: lload 1
      // 681: lxor
      // 682: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 687: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3919 ]
      // 68a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34740 ]
      // 68d: lload 1
      // 68e: lxor
      // 68f: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 694: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3920 ]
      // 697: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34741 ]
      // 69a: lload 1
      // 69b: lxor
      // 69c: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a1: lload 4
      // 6a3: bipush 6
      // 6a5: anewarray 491
      // 6a8: dup_x2
      // 6a9: dup_x2
      // 6aa: pop
      // 6ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6ae: bipush 5
      // 6af: swap
      // 6b0: aastore
      // 6b1: dup_x1
      // 6b2: swap
      // 6b3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6b6: bipush 4
      // 6b7: swap
      // 6b8: aastore
      // 6b9: dup_x1
      // 6ba: swap
      // 6bb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6be: bipush 3
      // 6bf: swap
      // 6c0: aastore
      // 6c1: dup_x1
      // 6c2: swap
      // 6c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6c6: bipush 2
      // 6c7: swap
      // 6c8: aastore
      // 6c9: dup_x1
      // 6ca: swap
      // 6cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 6ce: bipush 1
      // 6cf: swap
      // 6d0: aastore
      // 6d1: dup_x1
      // 6d2: swap
      // 6d3: bipush 0
      // 6d4: swap
      // 6d5: aastore
      // 6d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34742 ]
      // 6d9: lload 1
      // 6da: invokedynamic Ï (Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6df: aload 3
      // 6e0: areturn
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void _8/* $VF was: 28*/(Object[] var0) {
      int var6 = (Integer)var0[1];
      int var1 = (Integer)var0[2];
      long var3 = (Long)var0[5];
      int var5 = (Integer)var0[4];
      class_1011 var7 = (class_1011)var0[0];
      int var2 = (Integer)var0[3];
      var3 = b ^ var3;
      0Z[] var8 = dev.krypton.1.6();
      int var9 = var6;

      while (var9 < var2) {
         int var10 = var1;

         0Z[] var10000;
         label44: {
            label43:
            while (true) {
               if (var10 < var5) {
                  try {
                     e<"Ú">(
                        var7,
                        var9,
                        var10,
                        e<"Ú">(var7, var9, var10, (long)Constants.cl<"c",34743>(), var3)
                           | c<"f">((int)Constants.ci<"c",3921>(), (long)Constants.cl<"c",34744>() ^ var3),
                        (long)Constants.cl<"c",34745>(),
                        var3
                     );
                  } catch (IllegalStateException var11) {
                     throw a(var11);
                  }

                  do {
                     try {
                        var10000 = var8;
                        if ((long)Constants.cl<"c",34746>() <= var3) {
                           break label44;
                        }

                        if (var8 == null) {
                           break label43;
                        }

                        var10++;
                        if (var8 != null) {
                           continue label43;
                        }
                     } catch (IllegalStateException var12) {
                        throw a(var12);
                     }
                  } while ((long)Constants.cl<"c",34747>() < var3);
               }

               var9++;
               break;
            }

            var10000 = var8;
         }

         if (var10000 == null) {
            break;
         }
      }
   }

   private static void _x/* $VF was: 2x*/(Object[] param0) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 1
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast net/minecraft/class_1011
      // 011: astore 7
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 2
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Long
      // 023: invokevirtual java/lang/Long.longValue ()J
      // 026: lstore 3
      // 027: dup
      // 028: bipush 5
      // 029: aaload
      // 02a: checkcast java/lang/Integer
      // 02d: invokevirtual java/lang/Integer.intValue ()I
      // 030: istore 6
      // 032: dup
      // 033: bipush 4
      // 034: aaload
      // 035: checkcast java/lang/Integer
      // 038: invokevirtual java/lang/Integer.intValue ()I
      // 03b: istore 5
      // 03d: pop
      // 03e: getstatic dev/krypton/68.b J
      // 041: lload 3
      // 042: lxor
      // 043: lstore 3
      // 044: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 047: astore 8
      // 049: iload 2
      // 04a: istore 9
      // 04c: iload 9
      // 04e: iload 5
      // 050: if_icmpge 0df
      // 053: iload 1
      // 054: aload 8
      // 056: ifnull 0e8
      // 059: istore 10
      // 05b: iload 10
      // 05d: iload 6
      // 05f: if_icmpge 0cf
      // 062: aload 7
      // 064: iload 9
      // 066: iload 10
      // 068: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34748 ]
      // 06b: lload 3
      // 06c: invokedynamic Ú (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3922 ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34749 ]
      // 077: lload 3
      // 078: lxor
      // 079: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: iushr
      // 07f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3923 ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34750 ]
      // 085: lload 3
      // 086: lxor
      // 087: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 8
      // 08e: ifnull 050
      // 091: iand
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34751 ]
      // 095: lload 3
      // 096: lcmp
      // 097: iflt 054
      // 09a: istore 11
      // 09c: aload 8
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34752 ]
      // 0a1: lload 3
      // 0a2: lcmp
      // 0a3: iflt 0cc
      // 0a6: ifnull 0ca
      // 0a9: iload 11
      // 0ab: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3924 ]
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34753 ]
      // 0b1: lload 3
      // 0b2: lxor
      // 0b3: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: if_icmpge 0c7
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c1: athrow
      // 0c2: return
      // 0c3: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c6: athrow
      // 0c7: iinc 10 1
      // 0ca: aload 8
      // 0cc: ifnonnull 05b
      // 0cf: lload 3
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34754 ]
      // 0d3: lcmp
      // 0d4: ifgt 0e7
      // 0d7: iinc 9 1
      // 0da: aload 8
      // 0dc: ifnonnull 04c
      // 0df: lload 3
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34755 ]
      // 0e3: lcmp
      // 0e4: ifgt 0ea
      // 0e7: iload 2
      // 0e8: istore 9
      // 0ea: iload 9
      // 0ec: iload 5
      // 0ee: if_icmpge 153
      // 0f1: iload 1
      // 0f2: istore 10
      // 0f4: iload 10
      // 0f6: iload 6
      // 0f8: if_icmpge 14b
      // 0fb: aload 7
      // 0fd: iload 9
      // 0ff: iload 10
      // 101: aload 7
      // 103: iload 9
      // 105: iload 10
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34756 ]
      // 10a: lload 3
      // 10b: invokedynamic Ú (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3925 ]
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34757 ]
      // 116: lload 3
      // 117: lxor
      // 118: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: iand
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34758 ]
      // 121: lload 3
      // 122: invokedynamic Ú (Ljava/lang/Object;IIIJJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: aload 8
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34759 ]
      // 12c: lload 3
      // 12d: lcmp
      // 12e: ifle 150
      // 131: ifnull 14e
      // 134: iinc 10 1
      // 137: aload 8
      // 139: ifnonnull 0f4
      // 13c: lload 3
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34760 ]
      // 140: lcmp
      // 141: ifgt 127
      // 144: goto 14b
      // 147: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14a: athrow
      // 14b: iinc 9 1
      // 14e: aload 8
      // 150: ifnonnull 0ea
      // 153: return
   }

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   private void _k/* $VF was: 4k*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/68.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34761 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34762 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34763 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34764 ]
      // 26: land
      // 27: lstore 6
      // 29: pop2
      // 2a: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 2d: astore 8
      // 2f: aload 0
      // 30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34765 ]
      // 33: lload 2
      // 34: invokedynamic ¥ (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: lload 4
      // 3b: bipush 1
      // 3c: anewarray 491
      // 3f: dup_x2
      // 40: dup_x2
      // 41: pop
      // 42: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 45: bipush 0
      // 46: swap
      // 47: aastore
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34766 ]
      // 4b: lload 2
      // 4c: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: astore 9
      // 53: aload 9
      // 55: aload 8
      // 57: ifnull 66
      // 5a: ifnull 7e
      // 5d: goto 64
      // 60: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 63: athrow
      // 64: aload 9
      // 66: aload 8
      // 68: ifnull 85
      // 6b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34767 ]
      // 6e: lload 2
      // 6f: invokedynamic Ú (Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ifeq 83
      // 77: goto 7e
      // 7a: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7d: athrow
      // 7e: return
      // 7f: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 82: athrow
      // 83: aload 9
      // 85: aload 0
      // 86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34768 ]
      // 89: lload 2
      // 8a: invokedynamic ¥ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34769 ]
      // 92: lload 2
      // 93: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98: ifeq c0
      // 9b: aload 0
      // 9c: aload 8
      // 9e: ifnull d8
      // a1: goto a8
      // a4: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // a7: athrow
      // a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34770 ]
      // ab: lload 2
      // ac: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: ifnull c0
      // b4: goto bb
      // b7: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // ba: athrow
      // bb: return
      // bc: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // bf: athrow
      // c0: aload 0
      // c1: aload 9
      // c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34771 ]
      // c6: lload 2
      // c7: invokedynamic ç (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc: aload 0
      // cd: aconst_null
      // ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34772 ]
      // d1: lload 2
      // d2: invokedynamic ç (Ljava/lang/Object;Lnet/minecraft/class_8685;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: aload 0
      // d8: aload 9
      // da: lload 6
      // dc: invokedynamic run (Ldev/krypton/68;Ljava/lang/String;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/68.4 (Ljava/lang/String;J)V, ()V ]
      // e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34773 ]
      // e4: lload 2
      // e5: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/util/concurrent/CompletableFuture; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ea: pop
      // eb: return
   }

   public class_8685 _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",34774>()) & (long)Constants.cl<"c",34775>();
      long var6 = (var2 ^ (long)Constants.cl<"c",34776>()) & (long)Constants.cl<"c",34777>();
      String var8 = e<"Ú">(e<"¥">(this, (long)Constants.cl<"c",34778>(), var2), new Object[]{var4}, (long)Constants.cl<"c",34779>(), var2);

      try {
         if (!e<"Ú">(var8, e<"¥">(this, (long)Constants.cl<"c",34780>(), var2), (long)Constants.cl<"c",34781>(), var2)) {
            e<"Ú">(this, new Object[]{var6}, (long)Constants.cl<"c",34782>(), var2);
         }
      } catch (IllegalStateException var9) {
         throw a(var9);
      }

      return e<"¥">(this, (long)Constants.cl<"c",34783>(), var2);
   }

   public boolean _/* $VF was: 6*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",34784>()) & (long)Constants.cl<"c",34785>();
      return e<"Ú">(e<"¥">(this, (long)Constants.cl<"c",34786>(), var2), var4, (long)Constants.cl<"c",34787>(), var2);
   }

   public boolean _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = (var2 ^ (long)Constants.cl<"c",34788>()) & (long)Constants.cl<"c",34789>();
      return e<"Ú">(e<"¥">(this, (long)Constants.cl<"c",34790>(), var2), var4, (long)Constants.cl<"c",34791>(), var2);
   }

   public static void _/* $VF was: 2*/(class_10055 param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/68.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34792 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34793 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34794 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34795 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34796 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34797 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34798 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34799 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34800 ]
      // 032: land
      // 033: lstore 10
      // 035: dup2
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34801 ]
      // 039: lxor
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34802 ]
      // 03d: land
      // 03e: lstore 12
      // 040: pop2
      // 041: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 044: astore 14
      // 046: lload 8
      // 048: bipush 1
      // 049: anewarray 491
      // 04c: dup_x2
      // 04d: dup_x2
      // 04e: pop
      // 04f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 052: bipush 0
      // 053: swap
      // 054: aastore
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34803 ]
      // 058: lload 2
      // 059: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/68; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: astore 15
      // 060: aload 15
      // 062: aload 14
      // 064: ifnull 073
      // 067: ifnull 09a
      // 06a: goto 071
      // 06d: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 070: athrow
      // 071: aload 15
      // 073: lload 4
      // 075: bipush 1
      // 076: anewarray 491
      // 079: dup_x2
      // 07a: dup_x2
      // 07b: pop
      // 07c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 07f: bipush 0
      // 080: swap
      // 081: aastore
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34804 ]
      // 085: lload 2
      // 086: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 14
      // 08d: ifnull 09c
      // 090: ifne 09b
      // 093: goto 09a
      // 096: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 099: athrow
      // 09a: return
      // 09b: iload 1
      // 09c: aload 14
      // 09e: ifnull 148
      // 0a1: ifne 11b
      // 0a4: goto 0ab
      // 0a7: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0aa: athrow
      // 0ab: aload 15
      // 0ad: aload 14
      // 0af: ifnull 0e4
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b8: athrow
      // 0b9: lload 6
      // 0bb: bipush 1
      // 0bc: anewarray 491
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 0
      // 0c6: swap
      // 0c7: aastore
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34805 ]
      // 0cb: lload 2
      // 0cc: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifeq 17f
      // 0d4: goto 0db
      // 0d7: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0da: athrow
      // 0db: aload 15
      // 0dd: goto 0e4
      // 0e0: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e3: athrow
      // 0e4: lload 10
      // 0e6: bipush 1
      // 0e7: anewarray 491
      // 0ea: dup_x2
      // 0eb: dup_x2
      // 0ec: pop
      // 0ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f0: bipush 0
      // 0f1: swap
      // 0f2: aastore
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34806 ]
      // 0f6: lload 2
      // 0f7: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: astore 16
      // 0fe: aload 16
      // 100: ifnull 116
      // 103: aload 0
      // 104: aload 16
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34807 ]
      // 109: lload 2
      // 10a: invokedynamic ç (Ljava/lang/Object;Lnet/minecraft/class_8685;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: goto 116
      // 112: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 115: athrow
      // 116: aload 14
      // 118: ifnonnull 17f
      // 11b: aload 15
      // 11d: aload 14
      // 11f: ifnull 14d
      // 122: goto 129
      // 125: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 128: athrow
      // 129: lload 12
      // 12b: bipush 1
      // 12c: anewarray 491
      // 12f: dup_x2
      // 130: dup_x2
      // 131: pop
      // 132: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 135: bipush 0
      // 136: swap
      // 137: aastore
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34808 ]
      // 13b: lload 2
      // 13c: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: goto 148
      // 144: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 147: athrow
      // 148: ifeq 17f
      // 14b: aload 15
      // 14d: lload 10
      // 14f: bipush 1
      // 150: anewarray 491
      // 153: dup_x2
      // 154: dup_x2
      // 155: pop
      // 156: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 159: bipush 0
      // 15a: swap
      // 15b: aastore
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34809 ]
      // 15f: lload 2
      // 160: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: astore 16
      // 167: aload 16
      // 169: ifnull 17f
      // 16c: aload 0
      // 16d: aload 16
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34810 ]
      // 172: lload 2
      // 173: invokedynamic ç (Ljava/lang/Object;Lnet/minecraft/class_8685;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: goto 17f
      // 17b: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17e: athrow
      // 17f: return
   }

   public static class_2960 _/* $VF was: 9*/(class_2960 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/68.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34811 ]
      // 006: lxor
      // 007: lstore 1
      // 008: lload 1
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34812 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34813 ]
      // 011: land
      // 012: lstore 3
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34814 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34815 ]
      // 01b: land
      // 01c: lstore 5
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34816 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34817 ]
      // 026: land
      // 027: lstore 7
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34818 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34819 ]
      // 031: land
      // 032: lstore 9
      // 034: pop2
      // 035: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 038: astore 11
      // 03a: lload 5
      // 03c: bipush 1
      // 03d: anewarray 491
      // 040: dup_x2
      // 041: dup_x2
      // 042: pop
      // 043: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 046: bipush 0
      // 047: swap
      // 048: aastore
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34820 ]
      // 04c: lload 1
      // 04d: invokedynamic Ï (Ljava/lang/Object;JJ)Ldev/krypton/68; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 12
      // 054: aload 12
      // 056: aload 11
      // 058: ifnull 067
      // 05b: ifnull 106
      // 05e: goto 065
      // 061: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 064: athrow
      // 065: aload 12
      // 067: aload 11
      // 069: ifnull 096
      // 06c: lload 3
      // 06d: bipush 1
      // 06e: anewarray 491
      // 071: dup_x2
      // 072: dup_x2
      // 073: pop
      // 074: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 077: bipush 0
      // 078: swap
      // 079: aastore
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34821 ]
      // 07d: lload 1
      // 07e: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ifeq 106
      // 086: goto 08d
      // 089: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08c: athrow
      // 08d: aload 12
      // 08f: goto 096
      // 092: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 095: athrow
      // 096: aload 11
      // 098: ifnull 0c6
      // 09b: lload 9
      // 09d: bipush 1
      // 09e: anewarray 491
      // 0a1: dup_x2
      // 0a2: dup_x2
      // 0a3: pop
      // 0a4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a7: bipush 0
      // 0a8: swap
      // 0a9: aastore
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34822 ]
      // 0ad: lload 1
      // 0ae: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ifeq 106
      // 0b6: goto 0bd
      // 0b9: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0bc: athrow
      // 0bd: aload 12
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c5: athrow
      // 0c6: lload 7
      // 0c8: bipush 1
      // 0c9: anewarray 491
      // 0cc: dup_x2
      // 0cd: dup_x2
      // 0ce: pop
      // 0cf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d2: bipush 0
      // 0d3: swap
      // 0d4: aastore
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34823 ]
      // 0d8: lload 1
      // 0d9: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: astore 13
      // 0e0: aload 13
      // 0e2: aload 11
      // 0e4: ifnull 0f3
      // 0e7: ifnull 106
      // 0ea: goto 0f1
      // 0ed: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f0: athrow
      // 0f1: aload 13
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34824 ]
      // 0f6: lload 1
      // 0f7: invokedynamic Ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34825 ]
      // 0ff: lload 1
      // 100: invokedynamic Ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: areturn
      // 106: aload 0
      // 107: areturn
   }

   private void _/* $VF was: 4*/(String param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/68.b J
      // 003: lload 2
      // 004: lxor
      // 005: lstore 2
      // 006: lload 2
      // 007: dup2
      // 008: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34826 ]
      // 00b: lxor
      // 00c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34827 ]
      // 00f: land
      // 010: lstore 4
      // 012: dup2
      // 013: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34828 ]
      // 016: lxor
      // 017: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34829 ]
      // 01a: land
      // 01b: lstore 6
      // 01d: pop2
      // 01e: invokestatic dev/krypton/1.6 ()[Ldev/krypton/0Z;
      // 021: astore 8
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34830 ]
      // 026: lload 2
      // 027: invokedynamic Ï (JJ)Ljava/net/http/HttpClient; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: astore 9
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34831 ]
      // 031: lload 2
      // 032: invokedynamic Ï (JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: new java/lang/StringBuilder
      // 03a: dup
      // 03b: invokespecial java/lang/StringBuilder.<init> ()V
      // 03e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3926 ]
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34832 ]
      // 044: lload 2
      // 045: lxor
      // 046: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34833 ]
      // 04e: lload 2
      // 04f: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: aload 1
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34834 ]
      // 058: lload 2
      // 059: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34835 ]
      // 061: lload 2
      // 062: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34836 ]
      // 06a: lload 2
      // 06b: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/net/URI; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34837 ]
      // 073: lload 2
      // 074: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34838 ]
      // 07c: lload 2
      // 07d: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34839 ]
      // 085: lload 2
      // 086: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: astore 10
      // 08d: aload 9
      // 08f: aload 10
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34840 ]
      // 094: lload 2
      // 095: invokedynamic Ï (JJ)Ljava/net/http/HttpResponse$BodyHandler; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34841 ]
      // 09d: lload 2
      // 09e: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpResponse; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: astore 11
      // 0a5: aload 11
      // 0a7: aload 8
      // 0a9: ifnull 0e0
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34842 ]
      // 0af: lload 2
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34843 ]
      // 0b3: lcmp
      // 0b4: ifgt 0da
      // 0b7: lload 2
      // 0b8: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3927 ]
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34844 ]
      // 0c3: lload 2
      // 0c4: lxor
      // 0c5: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: if_icmpeq 0d5
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d3: athrow
      // 0d4: return
      // 0d5: aload 11
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34845 ]
      // 0da: lload 2
      // 0db: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: checkcast java/lang/String
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34846 ]
      // 0e6: lload 2
      // 0e7: invokedynamic Ï (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34847 ]
      // 0ef: lload 2
      // 0f0: invokedynamic Ú (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: astore 12
      // 0f7: aload 12
      // 0f9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3928 ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34848 ]
      // 0ff: lload 2
      // 100: lxor
      // 101: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34849 ]
      // 109: lload 2
      // 10a: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34850 ]
      // 112: lload 2
      // 113: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: astore 13
      // 11a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34851 ]
      // 11d: lload 2
      // 11e: invokedynamic Ï (JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: new java/lang/StringBuilder
      // 126: dup
      // 127: invokespecial java/lang/StringBuilder.<init> ()V
      // 12a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3929 ]
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34852 ]
      // 130: lload 2
      // 131: lxor
      // 132: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34853 ]
      // 13a: lload 2
      // 13b: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 13
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34854 ]
      // 145: lload 2
      // 146: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34855 ]
      // 14e: lload 2
      // 14f: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34856 ]
      // 157: lload 2
      // 158: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/net/URI; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34857 ]
      // 160: lload 2
      // 161: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34858 ]
      // 169: lload 2
      // 16a: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34859 ]
      // 172: lload 2
      // 173: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: astore 14
      // 17a: aload 9
      // 17c: aload 14
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34860 ]
      // 181: lload 2
      // 182: invokedynamic Ï (JJ)Ljava/net/http/HttpResponse$BodyHandler; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34861 ]
      // 18a: lload 2
      // 18b: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpResponse; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: astore 15
      // 192: aload 15
      // 194: aload 8
      // 196: ifnull 1cd
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34862 ]
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34863 ]
      // 19f: lload 2
      // 1a0: lcmp
      // 1a1: iflt 1c7
      // 1a4: lload 2
      // 1a5: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3930 ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34864 ]
      // 1b0: lload 2
      // 1b1: lxor
      // 1b2: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: if_icmpeq 1c2
      // 1ba: goto 1c1
      // 1bd: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c0: athrow
      // 1c1: return
      // 1c2: aload 15
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34865 ]
      // 1c7: lload 2
      // 1c8: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: checkcast java/lang/String
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34866 ]
      // 1d3: lload 2
      // 1d4: invokedynamic Ï (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34867 ]
      // 1dc: lload 2
      // 1dd: invokedynamic Ú (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: astore 16
      // 1e4: aload 16
      // 1e6: aload 8
      // 1e8: ifnull 20e
      // 1eb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3931 ]
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34868 ]
      // 1f1: lload 2
      // 1f2: lxor
      // 1f3: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34869 ]
      // 1fb: lload 2
      // 1fc: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ifne 20c
      // 204: goto 20b
      // 207: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 20a: athrow
      // 20b: return
      // 20c: aload 16
      // 20e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3932 ]
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34870 ]
      // 214: lload 2
      // 215: lxor
      // 216: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34871 ]
      // 21e: lload 2
      // 21f: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonArray; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: astore 17
      // 226: aconst_null
      // 227: astore 18
      // 229: bipush 0
      // 22a: istore 19
      // 22c: iload 19
      // 22e: aload 17
      // 230: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34872 ]
      // 233: lload 2
      // 234: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: if_icmpge 2e2
      // 23c: aload 17
      // 23e: iload 19
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34873 ]
      // 243: lload 2
      // 244: invokedynamic Ú (Ljava/lang/Object;IJJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34874 ]
      // 24c: lload 2
      // 24d: invokedynamic Ú (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: astore 20
      // 254: lload 2
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34875 ]
      // 258: lcmp
      // 259: ifge 5e0
      // 25c: aload 8
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34876 ]
      // 261: lload 2
      // 262: lcmp
      // 263: ifle 26b
      // 266: ifnull 5e0
      // 269: aload 8
      // 26b: ifnull 2df
      // 26e: goto 275
      // 271: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 274: athrow
      // 275: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3933 ]
      // 278: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34877 ]
      // 27b: lload 2
      // 27c: lxor
      // 27d: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: aload 20
      // 284: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3934 ]
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34878 ]
      // 28a: lload 2
      // 28b: lxor
      // 28c: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34879 ]
      // 294: lload 2
      // 295: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34880 ]
      // 29d: lload 2
      // 29e: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34881 ]
      // 2a6: lload 2
      // 2a7: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: ifeq 2dc
      // 2af: goto 2b6
      // 2b2: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2b5: athrow
      // 2b6: aload 20
      // 2b8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3935 ]
      // 2bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34882 ]
      // 2be: lload 2
      // 2bf: lxor
      // 2c0: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34883 ]
      // 2c8: lload 2
      // 2c9: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34884 ]
      // 2d1: lload 2
      // 2d2: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: astore 18
      // 2d9: goto 2e2
      // 2dc: iinc 19 1
      // 2df: goto 22c
      // 2e2: aload 18
      // 2e4: aload 8
      // 2e6: ifnull 30f
      // 2e9: ifnonnull 2f4
      // 2ec: goto 2f3
      // 2ef: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2f2: athrow
      // 2f3: return
      // 2f4: new java/lang/String
      // 2f7: dup
      // 2f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34885 ]
      // 2fb: lload 2
      // 2fc: invokedynamic Ï (JJ)Ljava/util/Base64$Decoder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: aload 18
      // 303: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34886 ]
      // 306: lload 2
      // 307: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)[B bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: invokespecial java/lang/String.<init> ([B)V
      // 30f: astore 19
      // 311: aload 19
      // 313: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34887 ]
      // 316: lload 2
      // 317: invokedynamic Ï (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34888 ]
      // 31f: lload 2
      // 320: invokedynamic Ú (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: astore 20
      // 327: aload 20
      // 329: aload 8
      // 32b: ifnull 36f
      // 32e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3936 ]
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34889 ]
      // 334: lload 2
      // 335: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34890 ]
      // 338: lcmp
      // 339: ifge 361
      // 33c: lload 2
      // 33d: lxor
      // 33e: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34891 ]
      // 346: lload 2
      // 347: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: ifne 357
      // 34f: goto 356
      // 352: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 355: athrow
      // 356: return
      // 357: aload 20
      // 359: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3937 ]
      // 35c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34892 ]
      // 35f: lload 2
      // 360: lxor
      // 361: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34893 ]
      // 369: lload 2
      // 36a: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: astore 21
      // 371: aload 21
      // 373: aload 8
      // 375: ifnull 3b9
      // 378: sipush 237
      // 37b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34894 ]
      // 37e: lload 2
      // 37f: lxor
      // 380: lload 2
      // 381: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34895 ]
      // 384: lcmp
      // 385: ifge 3ab
      // 388: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34896 ]
      // 390: lload 2
      // 391: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ifne 3a1
      // 399: goto 3a0
      // 39c: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 39f: athrow
      // 3a0: return
      // 3a1: aload 21
      // 3a3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3938 ]
      // 3a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34897 ]
      // 3a9: lload 2
      // 3aa: lxor
      // 3ab: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34898 ]
      // 3b3: lload 2
      // 3b4: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: astore 22
      // 3bb: aload 22
      // 3bd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3939 ]
      // 3c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34899 ]
      // 3c3: lload 2
      // 3c4: lxor
      // 3c5: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34900 ]
      // 3cd: lload 2
      // 3ce: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34901 ]
      // 3d6: lload 2
      // 3d7: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: astore 23
      // 3de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34902 ]
      // 3e1: lload 2
      // 3e2: invokedynamic ¢ (JJ)Lnet/minecraft/class_7920; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: astore 24
      // 3e9: aload 22
      // 3eb: aload 8
      // 3ed: ifnull 42f
      // 3f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3940 ]
      // 3f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34903 ]
      // 3f6: lload 2
      // 3f7: lxor
      // 3f8: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34904 ]
      // 400: lload 2
      // 401: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: ifeq 4a4
      // 409: goto 410
      // 40c: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 40f: athrow
      // 410: aload 22
      // 412: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3941 ]
      // 415: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34905 ]
      // 418: lload 2
      // 419: lxor
      // 41a: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34906 ]
      // 422: lload 2
      // 423: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: goto 42f
      // 42b: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 42e: athrow
      // 42f: astore 25
      // 431: aload 25
      // 433: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3942 ]
      // 436: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34907 ]
      // 439: lload 2
      // 43a: lxor
      // 43b: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34908 ]
      // 443: lload 2
      // 444: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 449: aload 8
      // 44b: ifnull 496
      // 44e: ifeq 4a4
      // 451: goto 458
      // 454: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 457: athrow
      // 458: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3943 ]
      // 45b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34909 ]
      // 45e: lload 2
      // 45f: lxor
      // 460: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: aload 25
      // 467: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3944 ]
      // 46a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34910 ]
      // 46d: lload 2
      // 46e: lxor
      // 46f: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34911 ]
      // 477: lload 2
      // 478: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34912 ]
      // 480: lload 2
      // 481: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34913 ]
      // 489: lload 2
      // 48a: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: goto 496
      // 492: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 495: athrow
      // 496: ifeq 4a4
      // 499: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34914 ]
      // 49c: lload 2
      // 49d: invokedynamic ¢ (JJ)Lnet/minecraft/class_7920; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: astore 24
      // 4a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34915 ]
      // 4a7: lload 2
      // 4a8: invokedynamic Ï (JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ad: aload 23
      // 4af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34916 ]
      // 4b2: lload 2
      // 4b3: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/net/URI; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34917 ]
      // 4bb: lload 2
      // 4bc: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34918 ]
      // 4c4: lload 2
      // 4c5: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest$Builder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34919 ]
      // 4cd: lload 2
      // 4ce: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/net/http/HttpRequest; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d3: astore 25
      // 4d5: aload 9
      // 4d7: aload 25
      // 4d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34920 ]
      // 4dc: lload 2
      // 4dd: invokedynamic Ï (JJ)Ljava/net/http/HttpResponse$BodyHandler; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34921 ]
      // 4e5: lload 2
      // 4e6: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/net/http/HttpResponse; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4eb: astore 26
      // 4ed: aload 26
      // 4ef: aload 8
      // 4f1: ifnull 528
      // 4f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34922 ]
      // 4f7: lload 2
      // 4f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34923 ]
      // 4fb: lcmp
      // 4fc: ifgt 522
      // 4ff: lload 2
      // 500: invokedynamic Ú (Ljava/lang/Object;JJ)I bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3945 ]
      // 508: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34924 ]
      // 50b: lload 2
      // 50c: lxor
      // 50d: invokedynamic f (IJ)I bsm=dev/krypton/68.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 512: if_icmpeq 51d
      // 515: goto 51c
      // 518: invokestatic dev/krypton/68.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 51b: athrow
      // 51c: return
      // 51d: aload 26
      // 51f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34925 ]
      // 522: lload 2
      // 523: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 528: checkcast java/io/InputStream
      // 52b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34926 ]
      // 52e: lload 2
      // 52f: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1011; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: astore 27
      // 536: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3946 ]
      // 539: lload 6
      // 53b: aload 27
      // 53d: bipush 2
      // 53e: anewarray 491
      // 541: dup_x1
      // 542: swap
      // 543: bipush 1
      // 544: swap
      // 545: aastore
      // 546: dup_x2
      // 547: dup_x2
      // 548: pop
      // 549: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 54c: bipush 0
      // 54d: swap
      // 54e: aastore
      // 54f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34927 ]
      // 552: lload 2
      // 553: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1011; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: astore 28
      // 55a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34928 ]
      // 55d: lload 2
      // 55e: lxor
      // 55f: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: new java/lang/StringBuilder
      // 567: dup
      // 568: invokespecial java/lang/StringBuilder.<init> ()V
      // 56b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3947 ]
      // 56e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34929 ]
      // 571: lload 2
      // 572: lxor
      // 573: invokedynamic m (IJ)Ljava/lang/String; bsm=dev/krypton/68.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34930 ]
      // 57b: lload 2
      // 57c: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: aload 1
      // 582: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34931 ]
      // 585: lload 2
      // 586: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34932 ]
      // 58e: lload 2
      // 58f: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 594: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34933 ]
      // 597: lload 2
      // 598: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34934 ]
      // 5a0: lload 2
      // 5a1: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a6: astore 29
      // 5a8: aload 24
      // 5aa: astore 30
      // 5ac: aload 0
      // 5ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34935 ]
      // 5b0: lload 2
      // 5b1: invokedynamic ¥ (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: aload 0
      // 5b7: aload 29
      // 5b9: aload 1
      // 5ba: aload 28
      // 5bc: aload 23
      // 5be: lload 4
      // 5c0: aload 30
      // 5c2: invokedynamic run (Ldev/krypton/68;Lnet/minecraft/class_2960;Ljava/lang/String;Lnet/minecraft/class_1011;Ljava/lang/String;JLnet/minecraft/class_7920;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/68.8 (Lnet/minecraft/class_2960;Ljava/lang/String;Lnet/minecraft/class_1011;Ljava/lang/String;JLnet/minecraft/class_7920;)V, ()V ]
      // 5c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34936 ]
      // 5ca: lload 2
      // 5cb: invokedynamic Ú (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d0: goto 5e0
      // 5d3: astore 9
      // 5d5: aload 9
      // 5d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 34937 ]
      // 5da: lload 2
      // 5db: invokedynamic Ú (Ljava/lang/Object;JJ)V bsm=dev/krypton/68.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e0: return
   }

   private void _/* $VF was: 8*/(class_2960 var1, String var2, class_1011 var3, String var4, long var5, class_7920 var7) {
      var5 = b ^ var5;
      long var10001 = (var5 ^ (long)Constants.cl<"c",34938>()) & (long)Constants.cl<"c",34939>();
      int var8 = (int)(var10001 >>> 56);
      long var9 = var10001 << 8 >>> 8;
      e<"Ú">(
         e<"Ú">(e<"¥">(this, (long)Constants.cl<"c",34940>(), var5), (long)Constants.cl<"c",34941>(), var5),
         var1,
         new class_1043(68::1, var3),
         (long)Constants.cl<"c",34942>(),
         var5
      );
      e<"ç">(this, e<"Ï">(new class_12080(var1, var4), null, null, var7, (long)Constants.cl<"c",34943>(), var5), (long)Constants.cl<"c",34944>(), var5);
   }

   private static String _/* $VF was: 1*/(byte var0, String var1, long var2) {
      long var4 = ((long)var0 << 56 | var2 << 8 >>> 8) ^ b;
      return e<"Ú">(
         e<"Ú">(
            e<"Ú">(new StringBuilder(), a<"m">((int)Constants.ci<"c",3948>(), (long)Constants.cl<"c",34945>() ^ var4), (long)Constants.cl<"c",34946>(), var4),
            e<"Ú">(var1, (long)Constants.cl<"c",34947>(), var4),
            (long)Constants.cl<"c",34948>(),
            var4
         ),
         (long)Constants.cl<"c",34949>(),
         var4
      );
   }

   static {
      a.b804821ee8d998c32.a.init(68.class, 183);
      b();
      long var11 = b ^ 13928253207019L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[23];
      int var18 = 0;
      String var17 = "\u0011\u008c\u0082\u008f\u00ad\u00ad\f\u0010µwå\u0094¾½Òù\u0018¦\u0006ì|z ¢+GþCÍ\u001f;ÎN\u0087Í\u00adäéÅ\u009c\u0013\u0010p¢\u009dºpá\\Ä=¶5sC\u000e\u0016\u0090\u0010\u001cvÀÀ&\u0094ì@i\u009aO (\u000e{Ô\u0010%ÆÌ+\u001cU{úH\u0081DMf©8â\u0010ÎsôID>ÈÉ\u0011ó²^èJc$8Æ\u0001\u008clõ\fó\u007fù\u008cê\u0096ÁÓ«/ä\u0088y\u000e ÅwÙh`g ï×¿\nØr\u0017d \u0098\u0006ü³\u0011\u009c\u0097\u0011ÆMãÂà\u0094³\u0006\u0014Ðå\u0010@YðZð§\u009dXÙ\u0013\r\t\u008dH¬è\u0010\r\u00adöú ¦Újn\u0083Ê\u009dµ&ºæXa\u0085\u0005Ç\u008c=\u0010à¥\u001b\n'¦4æ\u001a\u0096\u0004\u001c#tCà\u0018ü\u0016+\u0011\u0085v~\u0086\u00ad\u0003\f%KùJCúfÁ\u0094·ÒÚËm/Y?W¹£Ïì¼tÅ\u000eÐäîq6'\u009a\u0089\u001b\u000bÂ m\u001dÝ¬fh×l.s\u001e8T\u0000\u0000\u0018ºû4\u000et\to.K\u0019R¦Sc6¢y\u0089\u008f .í©é\u0010´\u0086$âÙ²(\u009e\u001bp\u0018±£\u009b¥µ ëÁæÌÇ\u0082Ö\u0099\u0006¶\u0087Bx¯Í1\u0004½ÍO\u008fYåi\u0013´dU\u0092¶\u0089\u0014\u0010< V^ë^úÙ v}Ü\u001c\u0083\u0091÷h\u0012ÚH¡p\u0001\u0003\u0089\u009co\u0012¼9\u00ad\u0095¤ò#^NÙ\u0086\u0086Ü00\u0019\b=Ç¤æ¶X:óó\u00adý»Ã\nzÊ\u000eàçý;nþØí2Ê\u0018&Fó{\u0098ÖG\u0088ù\u001a»\u008c-\u0083à¬Y§X¥~\f\u0089¹./x\u00041Á³\u0098ö\u0018\u0018#\u0007\u009cz7[²\u0090a°ÖÛ8 \u00adnã@ÛëÓ/tkÇÂeút\by<\u009bÈà¼\u001cÇº}f\u009f¤*K§\u0018Õ¹@«\u001eËè \u0097½~\u0093þ\u0015ÌëÛ\u0003\u0085Ãú#¾D\u0010±\u0012Ã[¹\u0000;~î\u0097¼Á½ØD~\u0010Tæ¦ÆÕ\nçRu=[=~í¢\u0099 à\u0016ár\u009c\u008bT¶¦O\u00adv:XcÖ4KYqú\u0087PØ\u0098n\u008bB«\u000b\u001eð\u0010à\u0098Æ$^\u0010\u008ct´\u0087r%\u009c\u007f¡]";
      int var19 = "\u0011\u008c\u0082\u008f\u00ad\u00ad\f\u0010µwå\u0094¾½Òù\u0018¦\u0006ì|z ¢+GþCÍ\u001f;ÎN\u0087Í\u00adäéÅ\u009c\u0013\u0010p¢\u009dºpá\\Ä=¶5sC\u000e\u0016\u0090\u0010\u001cvÀÀ&\u0094ì@i\u009aO (\u000e{Ô\u0010%ÆÌ+\u001cU{úH\u0081DMf©8â\u0010ÎsôID>ÈÉ\u0011ó²^èJc$8Æ\u0001\u008clõ\fó\u007fù\u008cê\u0096ÁÓ«/ä\u0088y\u000e ÅwÙh`g ï×¿\nØr\u0017d \u0098\u0006ü³\u0011\u009c\u0097\u0011ÆMãÂà\u0094³\u0006\u0014Ðå\u0010@YðZð§\u009dXÙ\u0013\r\t\u008dH¬è\u0010\r\u00adöú ¦Újn\u0083Ê\u009dµ&ºæXa\u0085\u0005Ç\u008c=\u0010à¥\u001b\n'¦4æ\u001a\u0096\u0004\u001c#tCà\u0018ü\u0016+\u0011\u0085v~\u0086\u00ad\u0003\f%KùJCúfÁ\u0094·ÒÚËm/Y?W¹£Ïì¼tÅ\u000eÐäîq6'\u009a\u0089\u001b\u000bÂ m\u001dÝ¬fh×l.s\u001e8T\u0000\u0000\u0018ºû4\u000et\to.K\u0019R¦Sc6¢y\u0089\u008f .í©é\u0010´\u0086$âÙ²(\u009e\u001bp\u0018±£\u009b¥µ ëÁæÌÇ\u0082Ö\u0099\u0006¶\u0087Bx¯Í1\u0004½ÍO\u008fYåi\u0013´dU\u0092¶\u0089\u0014\u0010< V^ë^úÙ v}Ü\u001c\u0083\u0091÷h\u0012ÚH¡p\u0001\u0003\u0089\u009co\u0012¼9\u00ad\u0095¤ò#^NÙ\u0086\u0086Ü00\u0019\b=Ç¤æ¶X:óó\u00adý»Ã\nzÊ\u000eàçý;nþØí2Ê\u0018&Fó{\u0098ÖG\u0088ù\u001a»\u008c-\u0083à¬Y§X¥~\f\u0089¹./x\u00041Á³\u0098ö\u0018\u0018#\u0007\u009cz7[²\u0090a°ÖÛ8 \u00adnã@ÛëÓ/tkÇÂeút\by<\u009bÈà¼\u001cÇº}f\u009f¤*K§\u0018Õ¹@«\u001eËè \u0097½~\u0093þ\u0015ÌëÛ\u0003\u0085Ãú#¾D\u0010±\u0012Ã[¹\u0000;~î\u0097¼Á½ØD~\u0010Tæ¦ÆÕ\nçRu=[=~í¢\u0099 à\u0016ár\u009c\u008bT¶¦O\u00adv:XcÖ4KYqú\u0087PØ\u0098n\u008bB«\u000b\u001eð\u0010à\u0098Æ$^\u0010\u008ct´\u0087r%\u009c\u007f¡]"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new String[23];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[33];
                     int var3 = 0;
                     String var4 = "±\"R\u0004¤]ñß\u0092\u0002zcø\u0088\u0001\u008b\u009f|¨_\u0090nëä\u009e\u0096»\u0019w¡>\f¬õØ,\u0007Ü&\u0001ðÇ\u0088¼©ôù[í\b°\u008b\u009e\u000b\u00ad\u000f\u0082&¶x\u0002\u009d§\u009dÜ \u0016\u0014\u0013]\u008cï\u00adÍÞ\u0003h:«\fÍÚª¾\u0006\u0003)K>ÿ'àY8\u0003\u0081\u0096¹Ú'[¸\u0007Õ\nÕ\u0086\u0000¤Sè^Ø'.\u009d÷O³¿¦.göÿxw~\b\u008b\u0010o\u008f\u0013U\"\u001as\u0083Ú\u0001¡¤\u0013üíF##Ò\u0017¢§ý]¤³\u008aP\u0085ÏÀG¾\u0081\u0013ÀÁ\u0003Ø\u0088\u0080Ä÷Ç¦½q®\u000b,Qñ\u0080ª>\u0096ÌÝ;ÿ<ö\u0010[Kð\u00839\u008dp½Üwép½4\u008fC¤@\u009bF\u0086_ê\u0019\u0091w`¼D\\X\u001fccö¢P\u0099ô6Î÷äjR¯Í\u0094\u0099ì°\u0081£¶";
                     int var5 = "±\"R\u0004¤]ñß\u0092\u0002zcø\u0088\u0001\u008b\u009f|¨_\u0090nëä\u009e\u0096»\u0019w¡>\f¬õØ,\u0007Ü&\u0001ðÇ\u0088¼©ôù[í\b°\u008b\u009e\u000b\u00ad\u000f\u0082&¶x\u0002\u009d§\u009dÜ \u0016\u0014\u0013]\u008cï\u00adÍÞ\u0003h:«\fÍÚª¾\u0006\u0003)K>ÿ'àY8\u0003\u0081\u0096¹Ú'[¸\u0007Õ\nÕ\u0086\u0000¤Sè^Ø'.\u009d÷O³¿¦.göÿxw~\b\u008b\u0010o\u008f\u0013U\"\u001as\u0083Ú\u0001¡¤\u0013üíF##Ò\u0017¢§ý]¤³\u008aP\u0085ÏÀG¾\u0081\u0013ÀÁ\u0003Ø\u0088\u0080Ä÷Ç¦½q®\u000b,Qñ\u0080ª>\u0096ÌÝ;ÿ<ö\u0010[Kð\u00839\u008dp½Üwép½4\u008fC¤@\u009bF\u0086_ê\u0019\u0091w`¼D\\X\u001fccö¢P\u0099ô6Î÷äjR¯Í\u0094\u0099ì°\u0081£¶"
                        .length();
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
                                    i = var6;
                                    j = new Integer[33];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "D´\u0084éãüõ¸ÃÃ\u000bN9\u0092Ña";
                                 var5 = "D´\u0084éãüõ¸ÃÃ\u000bN9\u0092Ña".length();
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

                  var17 = "\u009a\u001bÞãî«æ(\u0014U\u0090 ÊýúBî_\u0007t\u0017\u0012fnØ\u009cîû\u0095@¸+ ù0\u008fåV^¶(Ìï\u0089¨i\u009a&2¤-éÝ\u0001-f\u009e\u0093Uá0\u008b.Q,";
                  var19 = "\u009a\u001bÞãî«æ(\u0014U\u0090 ÊýúBî_\u0007t\u0017\u0012fnØ\u009cîû\u0095@¸+ ù0\u008fåV^¶(Ìï\u0089¨i\u009a&2¤-éÝ\u0001-f\u009e\u0093Uá0\u008b.Q,"
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
         if ((var5 = (int)Constants.ci<"c",3949>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34950>()) ^ (int)Constants.ci<"c",3950>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",20518>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",20519>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",20520>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",20521>());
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
            (String)Constants.cs<"c",20522>() + (String)Constants.cs<"c",20523>() + var1 + (String)Constants.cs<"c",20524>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",34951>()) ^ 230;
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
                  Cipher.getInstance((String)Constants.cs<"c",20525>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",20526>()),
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
            throw new RuntimeException((String)Constants.cs<"c",20527>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3951>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3952>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3953>()) << 8
            | var10[7] & (int)Constants.ci<"c",3954>();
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
            (String)Constants.cs<"c",20528>() + (String)Constants.cs<"c",20529>() + var1 + (String)Constants.cs<"c",20530>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 0;
               case 1 -> 19;
               case 2 -> 9;
               case 3 -> 45;
               case 4 -> 31;
               case 5 -> 16;
               case 6 -> 23;
               case 7 -> 7;
               case 8 -> 34;
               case 9 -> 11;
               case 10 -> 51;
               case 11 -> 26;
               case 12 -> 8;
               case 13 -> 44;
               case 14 -> 30;
               case 15 -> 61;
               case 16 -> 25;
               case 17 -> 46;
               case 18 -> 5;
               case 19 -> 47;
               case 20 -> 13;
               case 21 -> 10;
               case 22 -> 3;
               case 23 -> 52;
               case 24 -> 41;
               case 25 -> 2;
               case 26 -> 27;
               case 27 -> 42;
               case 28 -> 15;
               case 29 -> 37;
               case 30 -> 12;
               case 31 -> 49;
               case 32 -> 56;
               case 33 -> 36;
               case 34 -> 59;
               case 35 -> 38;
               case 36 -> 28;
               case 37 -> 6;
               case 38 -> 33;
               case 39 -> 32;
               case 40 -> 54;
               case 41 -> 14;
               case 42 -> 17;
               case 43 -> 35;
               case 44 -> 60;
               case 45 -> 40;
               case 46 -> 53;
               case 47 -> 24;
               case 48 -> 21;
               case 49 -> 22;
               case 50 -> 48;
               case 51 -> 50;
               case 52 -> 57;
               case 53 -> 58;
               case 54 -> 55;
               case 55 -> 62;
               case 56 -> 43;
               case 57 -> 18;
               case 58 -> 4;
               case 59 -> 29;
               case 60 -> 1;
               case 61 -> 20;
               case 62 -> 39;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = o;
      o[0] = (String)Constants.cs<"c",20531>();
      var10000[1] = (String)Constants.cs<"c",20532>();
      var10000[2] = boolean.class;
      p[2] = (String)Constants.cs<"c",20533>();
      var10000[3] = (String)Constants.cs<"c",20534>();
      var10000[4] = (String)Constants.cs<"c",20535>();
      var10000[5] = (String)Constants.cs<"c",20536>();
      var10000[6] = (String)Constants.cs<"c",20537>();
      var10000[7] = (String)Constants.cs<"c",20538>();
      var10000[8] = (String)Constants.cs<"c",20539>();
      var10000[9] = (String)Constants.cs<"c",20540>();
      var10000[10] = (String)Constants.cs<"c",20541>();
      var10000[11] = long.class;
      p[11] = (String)Constants.cs<"c",20542>();
      var10000[12] = (String)Constants.cs<"c",20543>();
      var10000[13] = (String)Constants.cs<"c",20544>();
      var10000[14] = int.class;
      p[14] = (String)Constants.cs<"c",20545>();
      var10000[15] = void.class;
      p[15] = (String)Constants.cs<"c",20546>();
      var10000[16] = (String)Constants.cs<"c",20547>();
      var10000[17] = (String)Constants.cs<"c",20548>();
      var10000[18] = (String)Constants.cs<"c",20549>();
      var10000[19] = (String)Constants.cs<"c",20550>();
      var10000[20] = (String)Constants.cs<"c",20551>();
      var10000[21] = (String)Constants.cs<"c",20552>();
      var10000[22] = (String)Constants.cs<"c",20553>();
      var10000[23] = (String)Constants.cs<"c",20554>();
      var10000[24] = (String)Constants.cs<"c",20555>();
      var10000[25] = (String)Constants.cs<"c",20556>();
      var10000[26] = (String)Constants.cs<"c",20557>();
      var10000[27] = (String)Constants.cs<"c",20558>();
      var10000[28] = (String)Constants.cs<"c",20559>();
      var10000[29] = (String)Constants.cs<"c",20560>();
      var10000[30] = (String)Constants.cs<"c",20561>();
      var10000[31] = (String)Constants.cs<"c",20562>();
      var10000[32] = (String)Constants.cs<"c",20563>();
      var10000[33] = (String)Constants.cs<"c",20564>();
      var10000[34] = (String)Constants.cs<"c",20565>();
      var10000[35] = (String)Constants.cs<"c",20566>();
      var10000[36] = (String)Constants.cs<"c",20567>();
      var10000[37] = (String)Constants.cs<"c",20568>();
      var10000[38] = (String)Constants.cs<"c",20569>();
      var10000[39] = (String)Constants.cs<"c",20570>();
      var10000[40] = (String)Constants.cs<"c",20571>();
      var10000[41] = (String)Constants.cs<"c",20572>();
      var10000[42] = (String)Constants.cs<"c",20573>();
      var10000[43] = (String)Constants.cs<"c",20574>();
      var10000[44] = (String)Constants.cs<"c",20575>();
      var10000[45] = (String)Constants.cs<"c",20576>();
      var10000[46] = (String)Constants.cs<"c",20577>();
      var10000[47] = (String)Constants.cs<"c",20578>();
      var10000[48] = (String)Constants.cs<"c",20579>();
      var10000[49] = (String)Constants.cs<"c",20580>();
      var10000[50] = (String)Constants.cs<"c",20581>();
      var10000[51] = (String)Constants.cs<"c",20582>();
      var10000[52] = (String)Constants.cs<"c",20583>();
      var10000[53] = (String)Constants.cs<"c",20584>();
      var10000[54] = (String)Constants.cs<"c",20585>();
      var10000[55] = (String)Constants.cs<"c",20586>();
      var10000[56] = (String)Constants.cs<"c",20587>();
      var10000[57] = (String)Constants.cs<"c",20588>();
      var10000[58] = (String)Constants.cs<"c",20589>();
      var10000[59] = (String)Constants.cs<"c",20590>();
      var10000[60] = (String)Constants.cs<"c",20591>();
      var10000[61] = (String)Constants.cs<"c",20592>();
      var10000[62] = (String)Constants.cs<"c",20593>();
      var10000[63] = (String)Constants.cs<"c",20594>();
      var10000[64] = (String)Constants.cs<"c",20595>();
      var10000[65] = (String)Constants.cs<"c",20596>();
      var10000[66] = (String)Constants.cs<"c",20597>();
      var10000[67] = (String)Constants.cs<"c",20598>();
      var10000[68] = (String)Constants.cs<"c",20599>();
      var10000[69] = (String)Constants.cs<"c",20600>();
      var10000[70] = (String)Constants.cs<"c",20601>();
      var10000[71] = (String)Constants.cs<"c",20602>();
      var10000[72] = (String)Constants.cs<"c",20603>();
      var10000[73] = (String)Constants.cs<"c",20604>();
      var10000[74] = (String)Constants.cs<"c",20605>();
      var10000[75] = (String)Constants.cs<"c",20606>();
      var10000[76] = (String)Constants.cs<"c",20607>();
      var10000[77] = (String)Constants.cs<"c",20608>();
      var10000[78] = (String)Constants.cs<"c",20609>();
      var10000[79] = (String)Constants.cs<"c",20610>();
      var10000[80] = (String)Constants.cs<"c",20611>();
      var10000[81] = (String)Constants.cs<"c",20612>();
      var10000[82] = (String)Constants.cs<"c",20613>();
      var10000[83] = (String)Constants.cs<"c",20614>();
      var10000[84] = (String)Constants.cs<"c",20615>();
      var10000[85] = (String)Constants.cs<"c",20616>();
      var10000[86] = (String)Constants.cs<"c",20617>();
      var10000[87] = (String)Constants.cs<"c",20618>();
      var10000[88] = (String)Constants.cs<"c",20619>();
      var10000[89] = (String)Constants.cs<"c",20620>();
      var10000[90] = (String)Constants.cs<"c",20621>();
      var10000[91] = (String)Constants.cs<"c",20622>();
      var10000[92] = (String)Constants.cs<"c",20623>();
      var10000[93] = (String)Constants.cs<"c",20624>();
      var10000[94] = (String)Constants.cs<"c",20625>();
      var10000[95] = (String)Constants.cs<"c",20626>();
      var10000[96] = (String)Constants.cs<"c",20627>();
      var10000[97] = (String)Constants.cs<"c",20628>();
      var10000[98] = (String)Constants.cs<"c",20629>();
      var10000[99] = (String)Constants.cs<"c",20630>();
      var10000[100] = (String)Constants.cs<"c",20631>();
      var10000[101] = (String)Constants.cs<"c",20632>();
      var10000[102] = (String)Constants.cs<"c",20633>();
      var10000[103] = (String)Constants.cs<"c",20634>();
      var10000[104] = (String)Constants.cs<"c",20635>();
      var10000[105] = (String)Constants.cs<"c",20636>();
      var10000[106] = (String)Constants.cs<"c",20637>();
      var10000[107] = (String)Constants.cs<"c",20638>();
      var10000[108] = (String)Constants.cs<"c",20639>();
      var10000[109] = (String)Constants.cs<"c",20640>();
      var10000[110] = (String)Constants.cs<"c",20641>();
      var10000[111] = (String)Constants.cs<"c",20642>();
      var10000[112] = (String)Constants.cs<"c",20643>();
      var10000[113] = (String)Constants.cs<"c",20644>();
      var10000[114] = (String)Constants.cs<"c",20645>();
      var10000[115] = (String)Constants.cs<"c",20646>();
      var10000[116] = (String)Constants.cs<"c",20647>();
      var10000[117] = (String)Constants.cs<"c",20648>();
      var10000[118] = (String)Constants.cs<"c",20649>();
      var10000[119] = (String)Constants.cs<"c",20650>();
      var10000[120] = (String)Constants.cs<"c",20651>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",20652>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",20653>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",34952>(), 0L);
            }
         }
      }
   }

   private static native Method c(Class var0, String var1, Class var2, int var3, Class[] var4);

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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",20654>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34953>(), 0L);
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
                     o[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",20655>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",20656>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",20657>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",34954>(), 0L);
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
         if (var8 != 165 && var8 != 231 && var8 != 162 && var8 != 'R') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 207) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 165) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",20658>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",20659>()))
            .append((String)Constants.cs<"c",20660>())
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",20661>() + (String)Constants.cs<"c",20662>() + var1 + (String)Constants.cs<"c",20663>() + var2.toString(), var5
         );
      }
   }
}
