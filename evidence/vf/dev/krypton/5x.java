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
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_742;

public class 5X extends 5u {
   private 4e 9;
   private 49 6;
   private 4j 89;
   private 9q 0;
   private class_1657 5;
   private class_243 8P;
   private class_243 8;
   private int 85;
   private float 3;
   private float 80;
   private float 4;
   private boolean 2;
   private 5p 1;
   private static final long b = dev.krypton.d.a(-8033222476623185348L, -4955504686394074894L, MethodHandles.lookup().lookupClass()).a(144928019893356L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[198];
   private static final String[] j = new String[198];

   public _X/* $VF was: 5X*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",27748>()) & (long)Constants.cl<"c",27749>();
      super(var3);
      c<"y">(this, c<"¢">((long)Constants.cl<"c",27750>(), var1), (long)Constants.cl<"c",27751>(), var1);
      c<"y">(this, null, (long)Constants.cl<"c",27752>(), var1);
      c<"y">(this, null, (long)Constants.cl<"c",27753>(), var1);
      c<"y">(this, c<"¢">((long)Constants.cl<"c",27754>(), var1), (long)Constants.cl<"c",27755>(), var1);
      c<"y">(this, a<"r">((int)Constants.ci<"c",3044>(), (long)Constants.cl<"c",27756>() ^ var1), (long)Constants.cl<"c",27757>(), var1);
      c<"y">(this, (float)Constants.cf<"c",332>(), (long)Constants.cl<"c",27758>(), var1);
      c<"y">(this, (float)Constants.cf<"c",333>(), (long)Constants.cl<"c",27759>(), var1);
      c<"y">(this, (float)Constants.cf<"c",334>(), (long)Constants.cl<"c",27760>(), var1);
      c<"y">(this, (boolean)a<"r">((int)Constants.ci<"c",3045>(), (long)Constants.cl<"c",27761>() ^ var1), (long)Constants.cl<"c",27762>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 9*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5X.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27763 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27764 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27765 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27766 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27767 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27768 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27769 ]
      // 027: land
      // 028: dup2
      // 029: bipush 48
      // 02b: lushr
      // 02c: l2i
      // 02d: istore 8
      // 02f: dup2
      // 030: bipush 16
      // 032: lshl
      // 033: bipush 48
      // 035: lushr
      // 036: l2i
      // 037: istore 9
      // 039: dup2
      // 03a: bipush 32
      // 03c: lshl
      // 03d: bipush 32
      // 03f: lushr
      // 040: l2i
      // 041: istore 10
      // 043: pop2
      // 044: pop2
      // 045: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 048: astore 11
      // 04a: aload 0
      // 04b: aload 11
      // 04d: ifnull 074
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27770 ]
      // 053: lload 2
      // 054: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27771 ]
      // 05c: lload 2
      // 05d: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ifnull 095
      // 065: goto 06c
      // 068: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06b: athrow
      // 06c: aload 0
      // 06d: goto 074
      // 070: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 073: athrow
      // 074: aload 11
      // 076: ifnull 09b
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27772 ]
      // 07c: lload 2
      // 07d: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27773 ]
      // 085: lload 2
      // 086: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ifnonnull 09a
      // 08e: goto 095
      // 091: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: return
      // 096: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 099: athrow
      // 09a: aload 0
      // 09b: aload 11
      // 09d: ifnull 0e4
      // 0a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27774 ]
      // 0a3: lload 2
      // 0a4: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27775 ]
      // 0ac: lload 2
      // 0ad: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ifnull 0c1
      // 0b5: goto 0bc
      // 0b8: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bb: athrow
      // 0bc: return
      // 0bd: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c0: athrow
      // 0c1: aload 0
      // 0c2: dup
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27776 ]
      // 0c6: lload 2
      // 0c7: invokedynamic Ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: bipush 1
      // 0cd: iadd
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27777 ]
      // 0d1: lload 2
      // 0d2: invokedynamic y (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 11
      // 0d9: ifnull 130
      // 0dc: aload 0
      // 0dd: goto 0e4
      // 0e0: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e3: athrow
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27778 ]
      // 0e7: lload 2
      // 0e8: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/9q; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27779 ]
      // 0f0: lload 2
      // 0f1: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: tableswitch 153 0 2 26 63 100
      // 110: aload 0
      // 111: lload 6
      // 113: bipush 1
      // 114: anewarray 225
      // 117: dup_x2
      // 118: dup_x2
      // 119: pop
      // 11a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11d: bipush 0
      // 11e: swap
      // 11f: aastore
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27780 ]
      // 123: lload 2
      // 124: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: goto 130
      // 12c: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12f: athrow
      // 130: aload 11
      // 132: ifnonnull 18f
      // 135: aload 0
      // 136: lload 4
      // 138: bipush 1
      // 139: anewarray 225
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27781 ]
      // 148: lload 2
      // 149: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 11
      // 150: ifnonnull 18f
      // 153: goto 15a
      // 156: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 159: athrow
      // 15a: aload 0
      // 15b: iload 8
      // 15d: i2c
      // 15e: iload 9
      // 160: i2c
      // 161: iload 10
      // 163: bipush 3
      // 164: anewarray 225
      // 167: dup_x1
      // 168: swap
      // 169: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 16c: bipush 2
      // 16d: swap
      // 16e: aastore
      // 16f: dup_x1
      // 170: swap
      // 171: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 174: bipush 1
      // 175: swap
      // 176: aastore
      // 177: dup_x1
      // 178: swap
      // 179: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17c: bipush 0
      // 17d: swap
      // 17e: aastore
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27782 ]
      // 182: lload 2
      // 183: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: goto 18f
      // 18b: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18e: athrow
      // 18f: return
   }

   @3T
   public void _/* $VF was: 0*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5X.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27783 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27784 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27785 ]
      // 011: land
      // 012: lstore 4
      // 014: pop2
      // 015: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 018: astore 6
      // 01a: aload 0
      // 01b: aload 6
      // 01d: ifnull 044
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27786 ]
      // 023: lload 2
      // 024: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27787 ]
      // 02c: lload 2
      // 02d: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ifnull 065
      // 035: goto 03c
      // 038: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03b: athrow
      // 03c: aload 0
      // 03d: goto 044
      // 040: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 043: athrow
      // 044: aload 6
      // 046: ifnull 06b
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27788 ]
      // 04c: lload 2
      // 04d: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27789 ]
      // 055: lload 2
      // 056: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ifnonnull 06a
      // 05e: goto 065
      // 061: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 064: athrow
      // 065: return
      // 066: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 069: athrow
      // 06a: aload 0
      // 06b: aload 6
      // 06d: ifnull 108
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27790 ]
      // 073: lload 2
      // 074: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ifne 088
      // 07c: goto 083
      // 07f: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 082: athrow
      // 083: return
      // 084: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 087: athrow
      // 088: aload 0
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27791 ]
      // 08c: lload 2
      // 08d: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27792 ]
      // 095: lload 2
      // 096: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 0
      // 09c: aload 0
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27793 ]
      // 0a0: lload 2
      // 0a1: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 0
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27794 ]
      // 0aa: lload 2
      // 0ab: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27795 ]
      // 0b3: lload 2
      // 0b4: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27796 ]
      // 0bc: lload 2
      // 0bd: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 0
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27797 ]
      // 0c6: lload 2
      // 0c7: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: lload 4
      // 0ce: dup2_x1
      // 0cf: pop2
      // 0d0: bipush 4
      // 0d1: anewarray 225
      // 0d4: dup_x1
      // 0d5: swap
      // 0d6: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0d9: bipush 3
      // 0da: swap
      // 0db: aastore
      // 0dc: dup_x2
      // 0dd: dup_x2
      // 0de: pop
      // 0df: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e2: bipush 2
      // 0e3: swap
      // 0e4: aastore
      // 0e5: dup_x1
      // 0e6: swap
      // 0e7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ea: bipush 1
      // 0eb: swap
      // 0ec: aastore
      // 0ed: dup_x1
      // 0ee: swap
      // 0ef: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f2: bipush 0
      // 0f3: swap
      // 0f4: aastore
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27798 ]
      // 0f8: lload 2
      // 0f9: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27799 ]
      // 101: lload 2
      // 102: invokedynamic £ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 0
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27800 ]
      // 10b: lload 2
      // 10c: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27801 ]
      // 114: lload 2
      // 115: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: aload 0
      // 11b: aload 0
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27802 ]
      // 11f: lload 2
      // 120: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: aload 0
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27803 ]
      // 129: lload 2
      // 12a: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27804 ]
      // 132: lload 2
      // 133: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27805 ]
      // 13b: lload 2
      // 13c: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aload 0
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27806 ]
      // 145: lload 2
      // 146: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: lload 4
      // 14d: dup2_x1
      // 14e: pop2
      // 14f: bipush 4
      // 150: anewarray 225
      // 153: dup_x1
      // 154: swap
      // 155: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 158: bipush 3
      // 159: swap
      // 15a: aastore
      // 15b: dup_x2
      // 15c: dup_x2
      // 15d: pop
      // 15e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 161: bipush 2
      // 162: swap
      // 163: aastore
      // 164: dup_x1
      // 165: swap
      // 166: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 169: bipush 1
      // 16a: swap
      // 16b: aastore
      // 16c: dup_x1
      // 16d: swap
      // 16e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 171: bipush 0
      // 172: swap
      // 173: aastore
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27807 ]
      // 177: lload 2
      // 178: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27808 ]
      // 180: lload 2
      // 181: invokedynamic £ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: return
   }

   private void _p/* $VF was: 1p*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5X.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27809 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27810 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27811 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27812 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 02d: astore 8
      // 02f: aload 0
      // 030: aload 8
      // 032: ifnull 077
      // 035: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3046 ]
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27813 ]
      // 03b: lload 2
      // 03c: lxor
      // 03d: invokedynamic r (IJ)I bsm=dev/krypton/5X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27814 ]
      // 045: lload 2
      // 046: invokedynamic y (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: aload 0
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27815 ]
      // 04f: lload 2
      // 050: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27816 ]
      // 058: lload 2
      // 059: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27817 ]
      // 061: lload 2
      // 062: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ifeq 076
      // 06a: goto 071
      // 06d: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 070: athrow
      // 071: return
      // 072: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 075: athrow
      // 076: aload 0
      // 077: aload 8
      // 079: ifnull 0de
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27818 ]
      // 07f: lload 2
      // 080: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27819 ]
      // 088: lload 2
      // 089: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27820 ]
      // 091: lload 2
      // 092: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ifne 0a6
      // 09a: goto 0a1
      // 09d: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a0: athrow
      // 0a1: return
      // 0a2: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: aload 8
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27821 ]
      // 0ac: lload 2
      // 0ad: lcmp
      // 0ae: ifle 10f
      // 0b1: ifnull 0f2
      // 0b4: aload 0
      // 0b5: lload 6
      // 0b7: bipush 1
      // 0b8: anewarray 225
      // 0bb: dup_x2
      // 0bc: dup_x2
      // 0bd: pop
      // 0be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1: bipush 0
      // 0c2: swap
      // 0c3: aastore
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27822 ]
      // 0c7: lload 2
      // 0c8: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27823 ]
      // 0d0: lload 2
      // 0d1: invokedynamic y (Ljava/lang/Object;Lnet/minecraft/class_1657;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: aload 0
      // 0d7: goto 0de
      // 0da: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0dd: athrow
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27824 ]
      // 0e1: lload 2
      // 0e2: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ifnull 118
      // 0ea: aload 0
      // 0eb: goto 0f2
      // 0ee: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f1: athrow
      // 0f2: lload 4
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27825 ]
      // 0f7: lload 2
      // 0f8: invokedynamic ¢ (JJ)Ldev/krypton/9q; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: bipush 2
      // 0fe: anewarray 225
      // 101: dup_x1
      // 102: swap
      // 103: bipush 1
      // 104: swap
      // 105: aastore
      // 106: dup_x2
      // 107: dup_x2
      // 108: pop
      // 109: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10c: bipush 0
      // 10d: swap
      // 10e: aastore
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27826 ]
      // 112: lload 2
      // 113: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: return
   }

   private void _v/* $VF was: 1v*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5X.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27827 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27828 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27829 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27830 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27831 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27832 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27833 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27834 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27835 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27836 ]
      // 047: land
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27837 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27838 ]
      // 052: land
      // 053: lstore 14
      // 055: dup2
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27839 ]
      // 059: lxor
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27840 ]
      // 05d: land
      // 05e: lstore 16
      // 060: dup2
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27841 ]
      // 064: lxor
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27842 ]
      // 068: land
      // 069: lstore 18
      // 06b: pop2
      // 06c: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 06f: astore 20
      // 071: aload 0
      // 072: aload 20
      // 074: ifnull 0bb
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27843 ]
      // 07a: lload 2
      // 07b: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27844 ]
      // 083: lload 2
      // 084: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27845 ]
      // 08c: lload 2
      // 08d: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ifeq 0ba
      // 095: goto 09c
      // 098: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09b: athrow
      // 09c: aload 0
      // 09d: lload 8
      // 09f: bipush 1
      // 0a0: anewarray 225
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 0
      // 0aa: swap
      // 0ab: aastore
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27846 ]
      // 0af: lload 2
      // 0b0: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: return
      // 0b6: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: aload 20
      // 0bd: ifnull 149
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27847 ]
      // 0c3: lload 2
      // 0c4: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27848 ]
      // 0cc: lload 2
      // 0cd: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27849 ]
      // 0d5: lload 2
      // 0d6: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ifne 111
      // 0de: goto 0e5
      // 0e1: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e4: athrow
      // 0e5: aload 0
      // 0e6: lload 4
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27850 ]
      // 0eb: lload 2
      // 0ec: invokedynamic ¢ (JJ)Ldev/krypton/9q; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: bipush 2
      // 0f2: anewarray 225
      // 0f5: dup_x1
      // 0f6: swap
      // 0f7: bipush 1
      // 0f8: swap
      // 0f9: aastore
      // 0fa: dup_x2
      // 0fb: dup_x2
      // 0fc: pop
      // 0fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 100: bipush 0
      // 101: swap
      // 102: aastore
      // 103: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27851 ]
      // 106: lload 2
      // 107: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: return
      // 10d: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 110: athrow
      // 111: aload 0
      // 112: lload 2
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27852 ]
      // 116: lcmp
      // 117: ifge 142
      // 11a: aload 20
      // 11c: ifnull 1a3
      // 11f: aload 0
      // 120: lload 18
      // 122: bipush 1
      // 123: anewarray 225
      // 126: dup_x2
      // 127: dup_x2
      // 128: pop
      // 129: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c: bipush 0
      // 12d: swap
      // 12e: aastore
      // 12f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27853 ]
      // 132: lload 2
      // 133: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27854 ]
      // 13b: lload 2
      // 13c: invokedynamic y (Ljava/lang/Object;Lnet/minecraft/class_1657;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: aload 0
      // 142: goto 149
      // 145: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27855 ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27856 ]
      // 14f: lload 2
      // 150: lcmp
      // 151: iflt 18c
      // 154: lload 2
      // 155: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ifnonnull 189
      // 15d: aload 0
      // 15e: lload 4
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27857 ]
      // 163: lload 2
      // 164: invokedynamic ¢ (JJ)Ldev/krypton/9q; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: bipush 2
      // 16a: anewarray 225
      // 16d: dup_x1
      // 16e: swap
      // 16f: bipush 1
      // 170: swap
      // 171: aastore
      // 172: dup_x2
      // 173: dup_x2
      // 174: pop
      // 175: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 178: bipush 0
      // 179: swap
      // 17a: aastore
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27858 ]
      // 17e: lload 2
      // 17f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: return
      // 185: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 188: athrow
      // 189: aload 0
      // 18a: lload 12
      // 18c: bipush 1
      // 18d: anewarray 225
      // 190: dup_x2
      // 191: dup_x2
      // 192: pop
      // 193: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 196: bipush 0
      // 197: swap
      // 198: aastore
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27859 ]
      // 19c: lload 2
      // 19d: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: aload 0
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27860 ]
      // 1a6: lload 2
      // 1a7: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27861 ]
      // 1af: lload 2
      // 1b0: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27862 ]
      // 1b8: lload 2
      // 1b9: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: astore 21
      // 1c0: aload 0
      // 1c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27863 ]
      // 1c4: lload 2
      // 1c5: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27864 ]
      // 1cd: lload 2
      // 1ce: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: astore 22
      // 1d5: aload 0
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27865 ]
      // 1d9: lload 2
      // 1da: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27866 ]
      // 1e2: lload 2
      // 1e3: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27867 ]
      // 1eb: lload 2
      // 1ec: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: astore 23
      // 1f3: aload 21
      // 1f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27868 ]
      // 1f8: lload 2
      // 1f9: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: aload 22
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27869 ]
      // 203: lload 2
      // 204: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: dsub
      // 20a: dstore 24
      // 20c: aload 0
      // 20d: aload 21
      // 20f: aload 22
      // 211: lload 14
      // 213: bipush 3
      // 214: anewarray 225
      // 217: dup_x2
      // 218: dup_x2
      // 219: pop
      // 21a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 21d: bipush 2
      // 21e: swap
      // 21f: aastore
      // 220: dup_x1
      // 221: swap
      // 222: bipush 1
      // 223: swap
      // 224: aastore
      // 225: dup_x1
      // 226: swap
      // 227: bipush 0
      // 228: swap
      // 229: aastore
      // 22a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27870 ]
      // 22d: lload 2
      // 22e: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: dstore 26
      // 235: aload 23
      // 237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27871 ]
      // 23a: lload 2
      // 23b: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: dstore 28
      // 242: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1992 ]
      // 245: dload 24
      // 247: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1993 ]
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27872 ]
      // 24d: lload 2
      // 24e: invokedynamic â (DDJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: dmul
      // 254: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1994 ]
      // 257: ddiv
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27873 ]
      // 25b: lload 2
      // 25c: invokedynamic â (DJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: dstore 30
      // 263: new net/minecraft/class_243
      // 266: dup
      // 267: aload 21
      // 269: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27874 ]
      // 26c: lload 2
      // 26d: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aload 23
      // 274: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27875 ]
      // 277: lload 2
      // 278: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: dload 30
      // 27f: dmul
      // 280: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1995 ]
      // 283: dmul
      // 284: dadd
      // 285: aload 22
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27876 ]
      // 28a: lload 2
      // 28b: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: aload 21
      // 292: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27877 ]
      // 295: lload 2
      // 296: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: aload 23
      // 29d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27878 ]
      // 2a0: lload 2
      // 2a1: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: dload 30
      // 2a8: dmul
      // 2a9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1996 ]
      // 2ac: dmul
      // 2ad: dadd
      // 2ae: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 2b1: astore 32
      // 2b3: aload 22
      // 2b5: aload 0
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27879 ]
      // 2b9: lload 2
      // 2ba: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27880 ]
      // 2c2: lload 2
      // 2c3: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: dload 30
      // 2ca: dmul
      // 2cb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1997 ]
      // 2ce: aload 0
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27881 ]
      // 2d2: lload 2
      // 2d3: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27882 ]
      // 2db: lload 2
      // 2dc: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: dload 30
      // 2e3: dmul
      // 2e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27883 ]
      // 2e7: lload 2
      // 2e8: invokedynamic £ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: astore 33
      // 2ef: aload 0
      // 2f0: aload 32
      // 2f2: aload 33
      // 2f4: lload 14
      // 2f6: bipush 3
      // 2f7: anewarray 225
      // 2fa: dup_x2
      // 2fb: dup_x2
      // 2fc: pop
      // 2fd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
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
      // 30d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27884 ]
      // 310: lload 2
      // 311: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: dstore 34
      // 318: aload 0
      // 319: lconst_0
      // 31a: lload 6
      // 31c: bipush 2
      // 31d: anewarray 225
      // 320: dup_x2
      // 321: dup_x2
      // 322: pop
      // 323: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 326: bipush 1
      // 327: swap
      // 328: aastore
      // 329: dup_x2
      // 32a: dup_x2
      // 32b: pop
      // 32c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 32f: bipush 0
      // 330: swap
      // 331: aastore
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27885 ]
      // 335: lload 2
      // 336: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: l2d
      // 33c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1998 ]
      // 33f: ddiv
      // 340: dstore 36
      // 342: dload 24
      // 344: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27886 ]
      // 347: lload 2
      // 348: lcmp
      // 349: iflt 368
      // 34c: aload 20
      // 34e: ifnull 368
      // 351: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1999 ]
      // 354: dcmpl
      // 355: ifle 37f
      // 358: goto 35f
      // 35b: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 35e: athrow
      // 35f: dload 24
      // 361: goto 368
      // 364: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 367: athrow
      // 368: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2000 ]
      // 36b: dcmpg
      // 36c: aload 20
      // 36e: ifnull 37c
      // 371: ifge 37f
      // 374: goto 37b
      // 377: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 37a: athrow
      // 37b: bipush 1
      // 37c: goto 380
      // 37f: bipush 0
      // 380: istore 38
      // 382: dload 34
      // 384: dload 36
      // 386: dcmpg
      // 387: aload 20
      // 389: ifnull 397
      // 38c: ifge 39a
      // 38f: goto 396
      // 392: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 395: athrow
      // 396: bipush 1
      // 397: goto 39b
      // 39a: bipush 0
      // 39b: istore 39
      // 39d: iload 39
      // 39f: aload 20
      // 3a1: ifnull 433
      // 3a4: ifeq 42d
      // 3a7: goto 3ae
      // 3aa: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3ad: athrow
      // 3ae: iload 38
      // 3b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27887 ]
      // 3b3: lload 2
      // 3b4: lcmp
      // 3b5: ifle 433
      // 3b8: aload 20
      // 3ba: ifnull 433
      // 3bd: goto 3c4
      // 3c0: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c3: athrow
      // 3c4: ifeq 42d
      // 3c7: goto 3ce
      // 3ca: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3cd: athrow
      // 3ce: aload 0
      // 3cf: lload 10
      // 3d1: bipush 1
      // 3d2: anewarray 225
      // 3d5: dup_x2
      // 3d6: dup_x2
      // 3d7: pop
      // 3d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3db: bipush 0
      // 3dc: swap
      // 3dd: aastore
      // 3de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27888 ]
      // 3e1: lload 2
      // 3e2: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: aload 0
      // 3e8: lload 16
      // 3ea: bipush 1
      // 3eb: anewarray 225
      // 3ee: dup_x2
      // 3ef: dup_x2
      // 3f0: pop
      // 3f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f4: bipush 0
      // 3f5: swap
      // 3f6: aastore
      // 3f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27889 ]
      // 3fa: lload 2
      // 3fb: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: pop
      // 401: aload 0
      // 402: lload 4
      // 404: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27890 ]
      // 407: lload 2
      // 408: invokedynamic ¢ (JJ)Ldev/krypton/9q; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: bipush 2
      // 40e: anewarray 225
      // 411: dup_x1
      // 412: swap
      // 413: bipush 1
      // 414: swap
      // 415: aastore
      // 416: dup_x2
      // 417: dup_x2
      // 418: pop
      // 419: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 41c: bipush 0
      // 41d: swap
      // 41e: aastore
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27891 ]
      // 422: lload 2
      // 423: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: return
      // 429: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 42c: athrow
      // 42d: dload 26
      // 42f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2001 ]
      // 432: dcmpl
      // 433: aload 20
      // 435: ifnull 483
      // 438: ifgt 482
      // 43b: goto 442
      // 43e: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 441: athrow
      // 442: dload 26
      // 444: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27892 ]
      // 447: lload 2
      // 448: lcmp
      // 449: ifle 46f
      // 44c: aload 20
      // 44e: ifnull 46f
      // 451: goto 458
      // 454: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 457: athrow
      // 458: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2002 ]
      // 45b: dcmpl
      // 45c: ifle 486
      // 45f: goto 466
      // 462: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 465: athrow
      // 466: dload 28
      // 468: goto 46f
      // 46b: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 46e: athrow
      // 46f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2003 ]
      // 472: dcmpg
      // 473: aload 20
      // 475: ifnull 483
      // 478: ifge 486
      // 47b: goto 482
      // 47e: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 481: athrow
      // 482: bipush 1
      // 483: goto 487
      // 486: bipush 0
      // 487: istore 40
      // 489: iload 40
      // 48b: lload 2
      // 48c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27893 ]
      // 48f: lcmp
      // 490: ifgt 4bb
      // 493: aload 20
      // 495: ifnull 4bb
      // 498: ifeq 627
      // 49b: goto 4a2
      // 49e: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4a1: athrow
      // 4a2: dload 28
      // 4a4: aload 20
      // 4a6: ifnull 4ca
      // 4a9: goto 4b0
      // 4ac: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4af: athrow
      // 4b0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2004 ]
      // 4b3: dcmpl
      // 4b4: goto 4bb
      // 4b7: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4ba: athrow
      // 4bb: ifle 4cd
      // 4be: dload 26
      // 4c0: dload 28
      // 4c2: ddiv
      // 4c3: goto 4ca
      // 4c6: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4c9: athrow
      // 4ca: goto 4d0
      // 4cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2005 ]
      // 4d0: dstore 43
      // 4d2: dload 43
      // 4d4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2006 ]
      // 4d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27894 ]
      // 4da: lload 2
      // 4db: invokedynamic â (DDJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: dstore 43
      // 4e2: aload 22
      // 4e4: aload 0
      // 4e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27895 ]
      // 4e8: lload 2
      // 4e9: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27896 ]
      // 4f1: lload 2
      // 4f2: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f7: dload 43
      // 4f9: dmul
      // 4fa: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2007 ]
      // 4fd: aload 0
      // 4fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27897 ]
      // 501: lload 2
      // 502: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27898 ]
      // 50a: lload 2
      // 50b: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 510: dload 43
      // 512: dmul
      // 513: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27899 ]
      // 516: lload 2
      // 517: invokedynamic £ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51c: astore 45
      // 51e: aload 45
      // 520: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27900 ]
      // 523: lload 2
      // 524: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: aload 21
      // 52b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27901 ]
      // 52e: lload 2
      // 52f: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 534: dsub
      // 535: dstore 46
      // 537: aload 45
      // 539: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27902 ]
      // 53c: lload 2
      // 53d: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 542: aload 21
      // 544: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27903 ]
      // 547: lload 2
      // 548: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54d: dsub
      // 54e: dstore 48
      // 550: dload 48
      // 552: dload 46
      // 554: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27904 ]
      // 557: lload 2
      // 558: invokedynamic â (DDJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27905 ]
      // 560: lload 2
      // 561: invokedynamic â (DJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 566: d2f
      // 567: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 335 ]
      // 56a: fsub
      // 56b: fstore 41
      // 56d: aload 0
      // 56e: aload 21
      // 570: aload 45
      // 572: lload 14
      // 574: bipush 3
      // 575: anewarray 225
      // 578: dup_x2
      // 579: dup_x2
      // 57a: pop
      // 57b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 57e: bipush 2
      // 57f: swap
      // 580: aastore
      // 581: dup_x1
      // 582: swap
      // 583: bipush 1
      // 584: swap
      // 585: aastore
      // 586: dup_x1
      // 587: swap
      // 588: bipush 0
      // 589: swap
      // 58a: aastore
      // 58b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27906 ]
      // 58e: lload 2
      // 58f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 594: dstore 50
      // 596: dload 50
      // 598: lload 2
      // 599: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27907 ]
      // 59c: lcmp
      // 59d: ifge 5ce
      // 5a0: aload 20
      // 5a2: ifnull 5ce
      // 5a5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2008 ]
      // 5a8: dcmpl
      // 5a9: ifle 5c5
      // 5ac: goto 5b3
      // 5af: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5b2: athrow
      // 5b3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 336 ]
      // 5b6: fstore 42
      // 5b8: aload 20
      // 5ba: lload 2
      // 5bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27908 ]
      // 5be: lcmp
      // 5bf: ifge 61c
      // 5c2: ifnonnull 61a
      // 5c5: dload 50
      // 5c7: goto 5ce
      // 5ca: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5cd: athrow
      // 5ce: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2009 ]
      // 5d1: aload 20
      // 5d3: ifnull 5ff
      // 5d6: dcmpl
      // 5d7: ifle 5f3
      // 5da: goto 5e1
      // 5dd: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5e0: athrow
      // 5e1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 337 ]
      // 5e4: fstore 42
      // 5e6: aload 20
      // 5e8: lload 2
      // 5e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27909 ]
      // 5ec: lcmp
      // 5ed: ifge 61c
      // 5f0: ifnonnull 61a
      // 5f3: dload 50
      // 5f5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2010 ]
      // 5f8: goto 5ff
      // 5fb: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5fe: athrow
      // 5ff: dcmpl
      // 600: ifle 615
      // 603: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 338 ]
      // 606: fstore 42
      // 608: aload 20
      // 60a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27910 ]
      // 60d: lload 2
      // 60e: lcmp
      // 60f: ifle 61c
      // 612: ifnonnull 61a
      // 615: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 339 ]
      // 618: fstore 42
      // 61a: aload 20
      // 61c: lload 2
      // 61d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27911 ]
      // 620: lcmp
      // 621: ifge 772
      // 624: ifnonnull 738
      // 627: aload 33
      // 629: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27912 ]
      // 62c: lload 2
      // 62d: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 632: aload 32
      // 634: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27913 ]
      // 637: lload 2
      // 638: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63d: dsub
      // 63e: dstore 43
      // 640: aload 33
      // 642: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27914 ]
      // 645: lload 2
      // 646: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64b: aload 32
      // 64d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27915 ]
      // 650: lload 2
      // 651: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 656: dsub
      // 657: dstore 45
      // 659: dload 45
      // 65b: dload 43
      // 65d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27916 ]
      // 660: lload 2
      // 661: invokedynamic â (DDJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 666: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27917 ]
      // 669: lload 2
      // 66a: invokedynamic â (DJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66f: d2f
      // 670: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 340 ]
      // 673: fsub
      // 674: fstore 41
      // 676: dload 28
      // 678: lload 2
      // 679: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27918 ]
      // 67c: lcmp
      // 67d: ifgt 6ae
      // 680: aload 20
      // 682: ifnull 6ae
      // 685: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2011 ]
      // 688: dcmpl
      // 689: ifle 6a5
      // 68c: goto 693
      // 68f: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 692: athrow
      // 693: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 341 ]
      // 696: fstore 42
      // 698: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27919 ]
      // 69b: lload 2
      // 69c: lcmp
      // 69d: iflt 6fa
      // 6a0: aload 20
      // 6a2: ifnonnull 6fa
      // 6a5: dload 28
      // 6a7: goto 6ae
      // 6aa: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6ad: athrow
      // 6ae: aload 20
      // 6b0: ifnull 6dc
      // 6b3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2012 ]
      // 6b6: dcmpl
      // 6b7: ifle 6d3
      // 6ba: goto 6c1
      // 6bd: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6c0: athrow
      // 6c1: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 342 ]
      // 6c4: fstore 42
      // 6c6: lload 2
      // 6c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27920 ]
      // 6ca: lcmp
      // 6cb: ifge 6fa
      // 6ce: aload 20
      // 6d0: ifnonnull 6fa
      // 6d3: dload 28
      // 6d5: goto 6dc
      // 6d8: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6db: athrow
      // 6dc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2013 ]
      // 6df: dcmpl
      // 6e0: ifle 6f5
      // 6e3: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 343 ]
      // 6e6: fstore 42
      // 6e8: lload 2
      // 6e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27921 ]
      // 6ec: lcmp
      // 6ed: ifgt 6fa
      // 6f0: aload 20
      // 6f2: ifnonnull 6fa
      // 6f5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 344 ]
      // 6f8: fstore 42
      // 6fa: dload 34
      // 6fc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2014 ]
      // 6ff: dcmpl
      // 700: aload 20
      // 702: ifnull 7a9
      // 705: ifle 738
      // 708: goto 70f
      // 70b: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 70e: athrow
      // 70f: dload 28
      // 711: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2015 ]
      // 714: dcmpg
      // 715: lload 2
      // 716: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27922 ]
      // 719: lcmp
      // 71a: ifgt 7a9
      // 71d: aload 20
      // 71f: ifnull 7a9
      // 722: goto 729
      // 725: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 728: athrow
      // 729: ifge 738
      // 72c: goto 733
      // 72f: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 732: athrow
      // 733: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 345 ]
      // 736: fstore 42
      // 738: aload 0
      // 739: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27923 ]
      // 73c: lload 2
      // 73d: lcmp
      // 73e: iflt 7da
      // 741: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2016 ]
      // 744: dload 28
      // 746: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2017 ]
      // 749: dmul
      // 74a: dadd
      // 74b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2018 ]
      // 74e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2019 ]
      // 751: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27924 ]
      // 754: lload 2
      // 755: invokedynamic â (DDDJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75a: d2f
      // 75b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27925 ]
      // 75e: lload 2
      // 75f: invokedynamic y (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 764: aload 20
      // 766: aload 0
      // 767: fload 41
      // 769: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27926 ]
      // 76c: lload 2
      // 76d: invokedynamic y (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 772: ifnull 7d9
      // 775: aload 0
      // 776: fload 42
      // 778: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27927 ]
      // 77b: lload 2
      // 77c: invokedynamic y (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 781: aload 0
      // 782: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3047 ]
      // 785: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27928 ]
      // 788: lload 2
      // 789: lxor
      // 78a: invokedynamic r (IJ)I bsm=dev/krypton/5X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27929 ]
      // 792: lload 2
      // 793: invokedynamic y (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 798: aload 0
      // 799: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27930 ]
      // 79c: lload 2
      // 79d: invokedynamic Ç (Ljava/lang/Object;JJ)I bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a2: goto 7a9
      // 7a5: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7a8: athrow
      // 7a9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3048 ]
      // 7ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27931 ]
      // 7af: lload 2
      // 7b0: lxor
      // 7b1: invokedynamic r (IJ)I bsm=dev/krypton/5X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b6: if_icmple 800
      // 7b9: aload 0
      // 7ba: lload 10
      // 7bc: bipush 1
      // 7bd: anewarray 225
      // 7c0: dup_x2
      // 7c1: dup_x2
      // 7c2: pop
      // 7c3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c6: bipush 0
      // 7c7: swap
      // 7c8: aastore
      // 7c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27932 ]
      // 7cc: lload 2
      // 7cd: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d2: goto 7d9
      // 7d5: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7d8: athrow
      // 7d9: aload 0
      // 7da: lload 4
      // 7dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27933 ]
      // 7df: lload 2
      // 7e0: invokedynamic ¢ (JJ)Ldev/krypton/9q; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e5: bipush 2
      // 7e6: anewarray 225
      // 7e9: dup_x1
      // 7ea: swap
      // 7eb: bipush 1
      // 7ec: swap
      // 7ed: aastore
      // 7ee: dup_x2
      // 7ef: dup_x2
      // 7f0: pop
      // 7f1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7f4: bipush 0
      // 7f5: swap
      // 7f6: aastore
      // 7f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27934 ]
      // 7fa: lload 2
      // 7fb: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 800: return
   }

   private void _d/* $VF was: 1d*/(Object[] param1) {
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
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 2
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast java/lang/Integer
      // 01c: invokevirtual java/lang/Integer.intValue ()I
      // 01f: istore 3
      // 020: pop
      // 021: iload 4
      // 023: i2l
      // 024: bipush 48
      // 026: lshl
      // 027: iload 3
      // 028: i2l
      // 029: bipush 48
      // 02b: lshl
      // 02c: bipush 16
      // 02e: lushr
      // 02f: lor
      // 030: iload 2
      // 031: i2l
      // 032: bipush 32
      // 034: lshl
      // 035: bipush 32
      // 037: lushr
      // 038: lor
      // 039: getstatic dev/krypton/5X.b J
      // 03c: lxor
      // 03d: lstore 5
      // 03f: lload 5
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27935 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27936 ]
      // 049: land
      // 04a: lstore 7
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27937 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27938 ]
      // 054: land
      // 055: lstore 9
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27939 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27940 ]
      // 05f: land
      // 060: lstore 11
      // 062: dup2
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27941 ]
      // 066: lxor
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27942 ]
      // 06a: land
      // 06b: lstore 13
      // 06d: dup2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27943 ]
      // 071: lxor
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27944 ]
      // 075: land
      // 076: lstore 15
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27945 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27946 ]
      // 080: land
      // 081: lstore 17
      // 083: pop2
      // 084: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 087: astore 19
      // 089: aload 0
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27947 ]
      // 08d: lload 5
      // 08f: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27948 ]
      // 097: lload 5
      // 099: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: aload 19
      // 0a0: ifnull 14d
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27949 ]
      // 0a6: lload 5
      // 0a8: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ifeq 0d8
      // 0b0: goto 0b7
      // 0b3: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: lload 9
      // 0ba: bipush 1
      // 0bb: anewarray 225
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27950 ]
      // 0ca: lload 5
      // 0cc: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: goto 0d8
      // 0d4: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: iload 3
      // 0da: iflt 13c
      // 0dd: aload 0
      // 0de: lload 17
      // 0e0: bipush 1
      // 0e1: anewarray 225
      // 0e4: dup_x2
      // 0e5: dup_x2
      // 0e6: pop
      // 0e7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ea: bipush 0
      // 0eb: swap
      // 0ec: aastore
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27951 ]
      // 0f0: lload 5
      // 0f2: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27952 ]
      // 0fa: lload 5
      // 0fc: invokedynamic y (Ljava/lang/Object;Lnet/minecraft/class_1657;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: aload 19
      // 103: aload 0
      // 104: lload 15
      // 106: bipush 1
      // 107: anewarray 225
      // 10a: dup_x2
      // 10b: dup_x2
      // 10c: pop
      // 10d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 110: bipush 0
      // 111: swap
      // 112: aastore
      // 113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27953 ]
      // 116: lload 5
      // 118: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: pop
      // 11e: aload 0
      // 11f: lload 13
      // 121: bipush 1
      // 122: anewarray 225
      // 125: dup_x2
      // 126: dup_x2
      // 127: pop
      // 128: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12b: bipush 0
      // 12c: swap
      // 12d: aastore
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27954 ]
      // 131: lload 5
      // 133: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ifnull 31c
      // 13b: aload 0
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27955 ]
      // 13f: lload 5
      // 141: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: goto 14d
      // 149: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14c: athrow
      // 14d: ifnull 2fd
      // 150: aload 0
      // 151: aload 19
      // 153: ifnull 31d
      // 156: goto 15d
      // 159: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15c: athrow
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27956 ]
      // 160: lload 5
      // 162: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27957 ]
      // 16a: lload 5
      // 16c: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ifne 2fd
      // 174: goto 17b
      // 177: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17a: athrow
      // 17b: aload 0
      // 17c: iload 4
      // 17e: iflt 31d
      // 181: aload 19
      // 183: ifnull 31d
      // 186: goto 18d
      // 189: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18c: athrow
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27958 ]
      // 190: lload 5
      // 192: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27959 ]
      // 19a: lload 5
      // 19c: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ifne 2fd
      // 1a4: goto 1ab
      // 1a7: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1aa: athrow
      // 1ab: aload 0
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27960 ]
      // 1af: lload 5
      // 1b1: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27961 ]
      // 1b9: lload 5
      // 1bb: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27962 ]
      // 1c3: lload 5
      // 1c5: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: astore 20
      // 1cc: aload 0
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27963 ]
      // 1d0: lload 5
      // 1d2: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27964 ]
      // 1da: lload 5
      // 1dc: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: astore 21
      // 1e3: aload 0
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27965 ]
      // 1e7: lload 5
      // 1e9: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27966 ]
      // 1f1: lload 5
      // 1f3: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27967 ]
      // 1fb: lload 5
      // 1fd: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: astore 22
      // 204: aload 20
      // 206: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27968 ]
      // 209: lload 5
      // 20b: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: aload 21
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27969 ]
      // 215: lload 5
      // 217: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: dsub
      // 21d: dstore 23
      // 21f: aload 22
      // 221: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27970 ]
      // 224: lload 5
      // 226: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27971 ]
      // 22e: lload 5
      // 230: invokedynamic â (DJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: dstore 25
      // 237: dload 25
      // 239: aload 19
      // 23b: ifnull 25a
      // 23e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2020 ]
      // 241: iload 2
      // 242: iflt 259
      // 245: dcmpg
      // 246: ifge 255
      // 249: goto 250
      // 24c: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 24f: athrow
      // 250: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2021 ]
      // 253: dstore 25
      // 255: dload 23
      // 257: dload 25
      // 259: ddiv
      // 25a: dstore 27
      // 25c: dload 27
      // 25e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2022 ]
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27972 ]
      // 264: lload 5
      // 266: invokedynamic â (DDJJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: dstore 27
      // 26d: aload 21
      // 26f: aload 0
      // 270: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27973 ]
      // 273: lload 5
      // 275: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27974 ]
      // 27d: lload 5
      // 27f: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: dload 27
      // 286: dmul
      // 287: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2023 ]
      // 28a: aload 0
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27975 ]
      // 28e: lload 5
      // 290: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27976 ]
      // 298: lload 5
      // 29a: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: dload 27
      // 2a1: dmul
      // 2a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27977 ]
      // 2a5: lload 5
      // 2a7: invokedynamic £ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: astore 29
      // 2ae: aload 29
      // 2b0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2024 ]
      // 2b3: aload 0
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27978 ]
      // 2b7: lload 5
      // 2b9: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27979 ]
      // 2c1: lload 5
      // 2c3: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 346 ]
      // 2cb: fdiv
      // 2cc: f2d
      // 2cd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2025 ]
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27980 ]
      // 2d3: lload 5
      // 2d5: invokedynamic £ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: astore 30
      // 2dc: aload 0
      // 2dd: lload 7
      // 2df: aload 30
      // 2e1: bipush 2
      // 2e2: anewarray 225
      // 2e5: dup_x1
      // 2e6: swap
      // 2e7: bipush 1
      // 2e8: swap
      // 2e9: aastore
      // 2ea: dup_x2
      // 2eb: dup_x2
      // 2ec: pop
      // 2ed: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2f0: bipush 0
      // 2f1: swap
      // 2f2: aastore
      // 2f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27981 ]
      // 2f6: lload 5
      // 2f8: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27982 ]
      // 300: lload 5
      // 302: invokedynamic ¢ (JJ)Lnet/minecraft/class_3675$class_307; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: bipush 0
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27983 ]
      // 30b: lload 5
      // 30d: invokedynamic £ (Ljava/lang/Object;IJJ)Lnet/minecraft/class_3675$class_306; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27984 ]
      // 315: lload 5
      // 317: invokedynamic â (Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: aload 0
      // 31d: aload 19
      // 31f: iload 2
      // 320: ifle 365
      // 323: ifnull 356
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27985 ]
      // 329: lload 5
      // 32b: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27986 ]
      // 333: lload 5
      // 335: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27987 ]
      // 33d: lload 5
      // 33f: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: ifeq 36f
      // 347: goto 34e
      // 34a: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 34d: athrow
      // 34e: aload 0
      // 34f: goto 356
      // 352: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 355: athrow
      // 356: lload 11
      // 358: bipush 1
      // 359: anewarray 225
      // 35c: dup_x2
      // 35d: dup_x2
      // 35e: pop
      // 35f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 362: bipush 0
      // 363: swap
      // 364: aastore
      // 365: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 27988 ]
      // 368: lload 5
      // 36a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: return
   }

   private void _6/* $VF was: 26*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      class_243 var5 = c<"£">(
         (class_243)var1[1],
         c<"£">(c<"Ç">(c<"Ç">(this, (long)Constants.cl<"c",27989>(), var2), (long)Constants.cl<"c",27990>(), var2), (long)Constants.cl<"c",27991>(), var2),
         (long)Constants.cl<"c",27992>(),
         var2
      );
      double var6 = c<"â">(
         c<"Ç">(var5, (long)Constants.cl<"c",27993>(), var2) * c<"Ç">(var5, (long)Constants.cl<"c",27994>(), var2)
            + c<"Ç">(var5, (long)Constants.cl<"c",27995>(), var2) * c<"Ç">(var5, (long)Constants.cl<"c",27996>(), var2),
         (long)Constants.cl<"c",27997>(),
         var2
      );
      double var8 = c<"£">(var5, (long)Constants.cl<"c",27998>(), var2);
      float var10 = (float)c<"â">(
            c<"â">(
               c<"Ç">(var5, (long)Constants.cl<"c",27999>(), var2), c<"Ç">(var5, (long)Constants.cl<"c",28000>(), var2), (long)Constants.cl<"c",28001>(), var2
            ),
            (long)Constants.cl<"c",28002>(),
            var2
         )
         - (float)Constants.cf<"c",347>();
      float var11 = (float)(
         -c<"â">(
            c<"â">(c<"Ç">(var5, (long)Constants.cl<"c",28003>(), var2), var6, (long)Constants.cl<"c",28004>(), var2), (long)Constants.cl<"c",28005>(), var2
         )
      );
      var11 = c<"â">(var11, (float)Constants.cf<"c",348>(), (float)Constants.cf<"c",349>(), (long)Constants.cl<"c",28006>(), var2);

      5X var10000;
      float var10001;
      label17: {
         try {
            var10000 = this;
            if (var8 < (double)Constants.cd<"c",2026>()) {
               var10001 = (float)Constants.cf<"c",350>();
               break label17;
            }
         } catch (MatchException var12) {
            throw a(var12);
         }

         var10001 = (float)Constants.cf<"c",351>();
      }

      c<"y">(var10000, var10001, (long)Constants.cl<"c",28007>(), var2);
      c<"y">(this, var10, (long)Constants.cl<"c",28008>(), var2);
      c<"y">(this, var11, (long)Constants.cl<"c",28009>(), var2);
      c<"y">(this, (boolean)a<"r">((int)Constants.ci<"c",3049>(), (long)Constants.cl<"c",28010>() ^ var2), (long)Constants.cl<"c",28011>(), var2);
   }

   private float _/* $VF was: 7*/(Object[] var1) {
      float var5 = (Float)var1[3];
      float var4 = (Float)var1[0];
      float var6 = (Float)var1[1];
      long var2 = (Long)var1[2];
      var2 = b ^ var2;
      return var6 + c<"â">(var5 - var6, (long)Constants.cl<"c",28012>(), var2) * var4;
   }

   private void _L/* $VF was: 1L*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5X.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28013 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28014 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28015 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28016 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 02d: astore 8
      // 02f: aload 0
      // 030: aload 8
      // 032: ifnull 05d
      // 035: lload 6
      // 037: bipush 1
      // 038: anewarray 225
      // 03b: dup_x2
      // 03c: dup_x2
      // 03d: pop
      // 03e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 041: bipush 0
      // 042: swap
      // 043: aastore
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28017 ]
      // 047: lload 2
      // 048: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ifne 05c
      // 050: goto 057
      // 053: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 056: athrow
      // 057: return
      // 058: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05b: athrow
      // 05c: aload 0
      // 05d: lload 4
      // 05f: bipush 1
      // 060: anewarray 225
      // 063: dup_x2
      // 064: dup_x2
      // 065: pop
      // 066: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 069: bipush 0
      // 06a: swap
      // 06b: aastore
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28018 ]
      // 06f: lload 2
      // 070: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: istore 9
      // 077: iload 9
      // 079: aload 8
      // 07b: ifnull 0b5
      // 07e: bipush -1
      // 07f: if_icmpeq 13e
      // 082: goto 089
      // 085: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 088: athrow
      // 089: aload 0
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28019 ]
      // 08d: lload 2
      // 08e: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28020 ]
      // 096: lload 2
      // 097: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28021 ]
      // 09f: lload 2
      // 0a0: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28022 ]
      // 0a8: lload 2
      // 0a9: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b4: athrow
      // 0b5: istore 10
      // 0b7: aload 0
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28023 ]
      // 0bb: lload 2
      // 0bc: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28024 ]
      // 0c4: lload 2
      // 0c5: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28025 ]
      // 0cd: lload 2
      // 0ce: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: iload 9
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28026 ]
      // 0d8: lload 2
      // 0d9: invokedynamic £ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 0
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28027 ]
      // 0e2: lload 2
      // 0e3: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28028 ]
      // 0eb: lload 2
      // 0ec: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 0
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28029 ]
      // 0f5: lload 2
      // 0f6: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28030 ]
      // 0fe: lload 2
      // 0ff: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28031 ]
      // 107: lload 2
      // 108: invokedynamic ¢ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28032 ]
      // 110: lload 2
      // 111: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: pop
      // 117: aload 0
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28033 ]
      // 11b: lload 2
      // 11c: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28034 ]
      // 124: lload 2
      // 125: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28035 ]
      // 12d: lload 2
      // 12e: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: iload 10
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28036 ]
      // 138: lload 2
      // 139: invokedynamic £ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: return
   }

   private int _/* $VF was: 6*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5X.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28037 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28038 ]
      // 1b: land
      // 1c: dup2
      // 1d: bipush 32
      // 1f: lushr
      // 20: l2i
      // 21: istore 4
      // 23: dup2
      // 24: bipush 32
      // 26: lshl
      // 27: bipush 48
      // 29: lushr
      // 2a: l2i
      // 2b: istore 5
      // 2d: dup2
      // 2e: bipush 48
      // 30: lshl
      // 31: bipush 48
      // 33: lushr
      // 34: l2i
      // 35: istore 6
      // 37: pop2
      // 38: pop2
      // 39: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 3c: astore 7
      // 3e: bipush 0
      // 3f: istore 8
      // 41: iload 8
      // 43: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3050 ]
      // 46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28039 ]
      // 49: lload 2
      // 4a: lxor
      // 4b: invokedynamic r (IJ)I bsm=dev/krypton/5X.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: if_icmpge cd
      // 53: aload 0
      // 54: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28040 ]
      // 57: lload 2
      // 58: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28041 ]
      // 60: lload 2
      // 61: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28042 ]
      // 69: lload 2
      // 6a: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: iload 8
      // 71: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28043 ]
      // 74: lload 2
      // 75: invokedynamic £ (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: astore 9
      // 7c: aload 7
      // 7e: lload 2
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28044 ]
      // 82: lcmp
      // 83: ifge ca
      // 86: ifnull c8
      // 89: aload 9
      // 8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28045 ]
      // 8e: lload 2
      // 8f: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: iload 4
      // 96: swap
      // 97: iload 5
      // 99: i2s
      // 9a: swap
      // 9b: iload 6
      // 9d: i2c
      // 9e: swap
      // 9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28046 ]
      // a2: lload 2
      // a3: invokedynamic â (ISCLjava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: aload 7
      // aa: ifnull ce
      // ad: goto b4
      // b0: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b3: athrow
      // b4: ifeq c5
      // b7: goto be
      // ba: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // bd: athrow
      // be: iload 8
      // c0: ireturn
      // c1: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // c4: athrow
      // c5: iinc 8 1
      // c8: aload 7
      // ca: ifnonnull 41
      // cd: bipush -1
      // ce: ireturn
   }

   private boolean _/* $VF was: 8*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return c<"£">(
         c<"£">(
            c<"Ç">(c<"Ç">(this, (long)Constants.cl<"c",28047>(), var2), (long)Constants.cl<"c",28048>(), var2),
            c<"¢">((long)Constants.cl<"c",28049>(), var2),
            (long)Constants.cl<"c",28050>(),
            var2
         ),
         c<"¢">((long)Constants.cl<"c",28051>(), var2),
         (long)Constants.cl<"c",28052>(),
         var2
      );
   }

   private boolean _/* $VF was: 6*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5X.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: lload 2
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28053 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28054 ]
      // 1b: land
      // 1c: lstore 4
      // 1e: pop2
      // 1f: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 22: astore 6
      // 24: aload 0
      // 25: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28055 ]
      // 28: lload 2
      // 29: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28056 ]
      // 31: lload 2
      // 32: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28057 ]
      // 3a: lload 2
      // 3b: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28058 ]
      // 43: lload 2
      // 44: invokedynamic ¢ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28059 ]
      // 4c: lload 2
      // 4d: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: aload 6
      // 54: ifnull 8d
      // 57: ifeq 67
      // 5a: goto 61
      // 5d: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 60: athrow
      // 61: bipush 1
      // 62: ireturn
      // 63: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 66: athrow
      // 67: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28060 ]
      // 6a: lload 2
      // 6b: invokedynamic ¢ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: lload 4
      // 72: bipush 2
      // 73: anewarray 225
      // 76: dup_x2
      // 77: dup_x2
      // 78: pop
      // 79: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7c: bipush 1
      // 7d: swap
      // 7e: aastore
      // 7f: dup_x1
      // 80: swap
      // 81: bipush 0
      // 82: swap
      // 83: aastore
      // 84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28061 ]
      // 87: lload 2
      // 88: invokedynamic â (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ireturn
   }

   private void _0/* $VF was: 10*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/5X.b J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 15: astore 4
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 36
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28062 ]
      // 20: lload 2
      // 21: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifnonnull 35
      // 29: goto 30
      // 2c: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f: athrow
      // 30: return
      // 31: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 34: athrow
      // 35: aload 0
      // 36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28063 ]
      // 39: lload 2
      // 3a: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28064 ]
      // 42: lload 2
      // 43: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: astore 5
      // 4a: aload 4
      // 4c: ifnull 9d
      // 4f: aload 0
      // 50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28065 ]
      // 53: lload 2
      // 54: lcmp
      // 55: ifle 92
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28066 ]
      // 5b: lload 2
      // 5c: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: ifnull 91
      // 64: goto 6b
      // 67: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6a: athrow
      // 6b: aload 0
      // 6c: aload 5
      // 6e: aload 0
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28067 ]
      // 72: lload 2
      // 73: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28068 ]
      // 7b: lload 2
      // 7c: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28069 ]
      // 84: lload 2
      // 85: invokedynamic y (Ljava/lang/Object;Lnet/minecraft/class_243;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: goto 91
      // 8d: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 90: athrow
      // 91: aload 0
      // 92: aload 5
      // 94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28070 ]
      // 97: lload 2
      // 98: invokedynamic y (Ljava/lang/Object;Lnet/minecraft/class_243;JJ)V bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: return
   }

   private double _/* $VF was: 9*/(Object[] var1) {
      long var3 = (Long)var1[2];
      class_243 var2 = (class_243)var1[0];
      class_243 var5 = (class_243)var1[1];
      var3 = b ^ var3;
      double var6 = c<"Ç">(var2, (long)Constants.cl<"c",28071>(), var3) - c<"Ç">(var5, (long)Constants.cl<"c",28072>(), var3);
      double var8 = c<"Ç">(var2, (long)Constants.cl<"c",28073>(), var3) - c<"Ç">(var5, (long)Constants.cl<"c",28074>(), var3);
      return c<"â">(var6 * var6 + var8 * var8, (long)Constants.cl<"c",28075>(), var3);
   }

   private class_1657 _/* $VF was: 0*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5X.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28076 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28077 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28078 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28079 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28080 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28081 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28082 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28083 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28084 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28085 ]
      // 047: land
      // 048: lstore 12
      // 04a: dup2
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28086 ]
      // 04e: lxor
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28087 ]
      // 052: land
      // 053: lstore 14
      // 055: pop2
      // 056: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 059: astore 16
      // 05b: aload 0
      // 05c: aload 16
      // 05e: ifnull 129
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28088 ]
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28089 ]
      // 067: lload 2
      // 068: lcmp
      // 069: ifle 0c4
      // 06c: lload 2
      // 06d: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: lload 4
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28090 ]
      // 077: lload 2
      // 078: invokedynamic ¢ (JJ)Ldev/krypton/9J; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: bipush 2
      // 07e: anewarray 225
      // 081: dup_x1
      // 082: swap
      // 083: bipush 1
      // 084: swap
      // 085: aastore
      // 086: dup_x2
      // 087: dup_x2
      // 088: pop
      // 089: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08c: bipush 0
      // 08d: swap
      // 08e: aastore
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28091 ]
      // 092: lload 2
      // 093: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ifeq 0c0
      // 09b: goto 0a2
      // 09e: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: lload 14
      // 0a5: bipush 1
      // 0a6: anewarray 225
      // 0a9: dup_x2
      // 0aa: dup_x2
      // 0ab: pop
      // 0ac: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0af: bipush 0
      // 0b0: swap
      // 0b1: aastore
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28092 ]
      // 0b5: lload 2
      // 0b6: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: areturn
      // 0bc: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28093 ]
      // 0c4: lload 2
      // 0c5: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28094 ]
      // 0cd: lload 2
      // 0ce: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28095 ]
      // 0d6: lload 2
      // 0d7: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28096 ]
      // 0df: lload 2
      // 0e0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 0
      // 0e6: lload 8
      // 0e8: invokedynamic test (Ldev/krypton/5X;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5X.3 (JLnet/minecraft/class_742;)Z, (Lnet/minecraft/class_742;)Z ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28097 ]
      // 0f0: lload 2
      // 0f1: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: lload 10
      // 0f8: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5X.1 (JLnet/minecraft/class_742;)Z, (Lnet/minecraft/class_742;)Z ]
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28098 ]
      // 100: lload 2
      // 101: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 0
      // 107: lload 6
      // 109: invokedynamic test (Ldev/krypton/5X;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5X.7 (JLnet/minecraft/class_742;)Z, (Lnet/minecraft/class_742;)Z ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28099 ]
      // 111: lload 2
      // 112: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28100 ]
      // 11a: lload 2
      // 11b: invokedynamic â (JJ)Ljava/util/stream/Collector; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28101 ]
      // 123: lload 2
      // 124: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: checkcast java/util/List
      // 12c: astore 17
      // 12e: aload 17
      // 130: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28102 ]
      // 133: lload 2
      // 134: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: lload 2
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28103 ]
      // 13d: lcmp
      // 13e: ifgt 184
      // 141: aload 16
      // 143: ifnull 184
      // 146: ifeq 156
      // 149: goto 150
      // 14c: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14f: athrow
      // 150: aconst_null
      // 151: areturn
      // 152: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 155: athrow
      // 156: aload 0
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28104 ]
      // 15a: lload 2
      // 15b: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: lload 12
      // 162: bipush 1
      // 163: anewarray 225
      // 166: dup_x2
      // 167: dup_x2
      // 168: pop
      // 169: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 16c: bipush 0
      // 16d: swap
      // 16e: aastore
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28105 ]
      // 172: lload 2
      // 173: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Enum; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: checkcast dev/krypton/9J
      // 17b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28106 ]
      // 17e: lload 2
      // 17f: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: lookupswitch 28 2 0 42 1 122
      // 1a0: new java/lang/MatchException
      // 1a3: dup
      // 1a4: aconst_null
      // 1a5: aconst_null
      // 1a6: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1a9: athrow
      // 1aa: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ad: athrow
      // 1ae: aload 17
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28107 ]
      // 1b3: lload 2
      // 1b4: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: aload 0
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28108 ]
      // 1bd: lload 2
      // 1be: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28109 ]
      // 1c6: lload 2
      // 1c7: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: dup
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28110 ]
      // 1d0: lload 2
      // 1d1: invokedynamic â (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: pop
      // 1d7: invokedynamic applyAsDouble (Lnet/minecraft/class_746;)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F, (Lnet/minecraft/class_1657;)D ]
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28111 ]
      // 1df: lload 2
      // 1e0: invokedynamic â (Ljava/lang/Object;JJ)Ljava/util/Comparator; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28112 ]
      // 1e8: lload 2
      // 1e9: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: aconst_null
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28113 ]
      // 1f2: lload 2
      // 1f3: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: checkcast net/minecraft/class_1657
      // 1fb: goto 1ff
      // 1fe: aconst_null
      // 1ff: areturn
   }

   private class_1657 _/* $VF was: 5*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5X.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28114 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28115 ]
      // 01b: land
      // 01c: dup2
      // 01d: bipush 48
      // 01f: lushr
      // 020: l2i
      // 021: istore 4
      // 023: dup2
      // 024: bipush 16
      // 026: lshl
      // 027: bipush 16
      // 029: lushr
      // 02a: lstore 5
      // 02c: pop2
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28116 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28117 ]
      // 035: land
      // 036: lstore 7
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28118 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28119 ]
      // 040: land
      // 041: lstore 9
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28120 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28121 ]
      // 04b: land
      // 04c: lstore 11
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28122 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28123 ]
      // 056: land
      // 057: lstore 13
      // 059: pop2
      // 05a: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 05d: astore 15
      // 05f: aload 0
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28124 ]
      // 063: lload 2
      // 064: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: lload 11
      // 06b: bipush 1
      // 06c: anewarray 225
      // 06f: dup_x2
      // 070: dup_x2
      // 071: pop
      // 072: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075: bipush 0
      // 076: swap
      // 077: aastore
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28125 ]
      // 07b: lload 2
      // 07c: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: astore 16
      // 083: aload 16
      // 085: aload 15
      // 087: ifnull 096
      // 08a: ifnull 0ae
      // 08d: goto 094
      // 090: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 093: athrow
      // 094: aload 16
      // 096: aload 15
      // 098: ifnull 133
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28126 ]
      // 09e: lload 2
      // 09f: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifeq 0b4
      // 0a7: goto 0ae
      // 0aa: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ad: athrow
      // 0ae: aconst_null
      // 0af: areturn
      // 0b0: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28127 ]
      // 0b8: lload 2
      // 0b9: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28128 ]
      // 0c1: lload 2
      // 0c2: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28129 ]
      // 0ca: lload 2
      // 0cb: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28130 ]
      // 0d3: lload 2
      // 0d4: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: aload 0
      // 0da: lload 9
      // 0dc: invokedynamic test (Ldev/krypton/5X;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5X.3 (JLnet/minecraft/class_742;)Z, (Lnet/minecraft/class_742;)Z ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28131 ]
      // 0e4: lload 2
      // 0e5: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: lload 13
      // 0ec: invokedynamic test (J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5X.1 (JLnet/minecraft/class_742;)Z, (Lnet/minecraft/class_742;)Z ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28132 ]
      // 0f4: lload 2
      // 0f5: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: iload 4
      // 0fc: i2c
      // 0fd: aload 16
      // 0ff: lload 5
      // 101: invokedynamic test (CLjava/lang/String;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5X.3 (CLjava/lang/String;JLnet/minecraft/class_742;)Z, (Lnet/minecraft/class_742;)Z ]
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28133 ]
      // 109: lload 2
      // 10a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 0
      // 110: lload 7
      // 112: invokedynamic test (Ldev/krypton/5X;J)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, dev/krypton/5X.7 (JLnet/minecraft/class_742;)Z, (Lnet/minecraft/class_742;)Z ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28134 ]
      // 11a: lload 2
      // 11b: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28135 ]
      // 123: lload 2
      // 124: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: aconst_null
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28136 ]
      // 12d: lload 2
      // 12e: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: checkcast net/minecraft/class_1657
      // 136: areturn
   }

   private void _N/* $VF was: 2N*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = b ^ var3;
      c<"y">(this, (9q)var1[1], (long)Constants.cl<"c",28137>(), var3);
      c<"y">(this, a<"r">((int)Constants.ci<"c",3051>(), (long)Constants.cl<"c",28138>() ^ var3), (long)Constants.cl<"c",28139>(), var3);
   }

   private void _1/* $VF was: 11*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      c<"y">(this, c<"¢">((long)Constants.cl<"c",28140>(), var2), (long)Constants.cl<"c",28141>(), var2);
      c<"y">(this, null, (long)Constants.cl<"c",28142>(), var2);
      c<"y">(this, null, (long)Constants.cl<"c",28143>(), var2);
      c<"y">(this, c<"¢">((long)Constants.cl<"c",28144>(), var2), (long)Constants.cl<"c",28145>(), var2);
      c<"y">(this, a<"r">((int)Constants.ci<"c",3052>(), (long)Constants.cl<"c",28146>() ^ var2), (long)Constants.cl<"c",28147>(), var2);
      c<"y">(this, (boolean)a<"r">((int)Constants.ci<"c",3053>(), (long)Constants.cl<"c",28148>() ^ var2), (long)Constants.cl<"c",28149>(), var2);
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 04: checkcast net/minecraft/class_1657
      // 07: astore 2
      // 08: dup
      // 09: bipush 0
      // 0a: aaload
      // 0b: checkcast java/lang/Long
      // 0e: invokevirtual java/lang/Long.longValue ()J
      // 11: lstore 3
      // 12: pop
      // 13: getstatic dev/krypton/5X.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: lload 3
      // 1a: dup2
      // 1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28150 ]
      // 1e: lxor
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28151 ]
      // 22: land
      // 23: lstore 5
      // 25: dup2
      // 26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28152 ]
      // 29: lxor
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28153 ]
      // 2d: land
      // 2e: lstore 7
      // 30: pop2
      // 31: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 34: astore 9
      // 36: aload 0
      // 37: aload 9
      // 39: ifnull 61
      // 3c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28154 ]
      // 3f: lload 3
      // 40: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: lload 5
      // 47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28155 ]
      // 4a: lload 3
      // 4b: invokedynamic £ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: ifne 60
      // 53: goto 5a
      // 56: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 59: athrow
      // 5a: bipush 0
      // 5b: ireturn
      // 5c: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5f: athrow
      // 60: aload 0
      // 61: aload 9
      // 63: ifnull 81
      // 66: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28156 ]
      // 69: lload 3
      // 6a: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ifnull da
      // 72: goto 79
      // 75: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 78: athrow
      // 79: aload 0
      // 7a: goto 81
      // 7d: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 80: athrow
      // 81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28157 ]
      // 84: lload 3
      // 85: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28158 ]
      // 8d: lload 3
      // 8e: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: lload 5
      // 95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28159 ]
      // 98: lload 3
      // 99: invokedynamic £ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: aload 9
      // a0: ifnull db
      // a3: ifeq da
      // a6: goto ad
      // a9: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ac: athrow
      // ad: aload 0
      // ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28160 ]
      // b1: lload 3
      // b2: invokedynamic Ç (Ljava/lang/Object;JJ)Ldev/krypton/5p; bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7: aload 2
      // b8: lload 7
      // ba: bipush 2
      // bb: anewarray 225
      // be: dup_x2
      // bf: dup_x2
      // c0: pop
      // c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // c4: bipush 1
      // c5: swap
      // c6: aastore
      // c7: dup_x1
      // c8: swap
      // c9: bipush 0
      // ca: swap
      // cb: aastore
      // cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28161 ]
      // cf: lload 3
      // d0: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: ireturn
      // d6: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d9: athrow
      // da: bipush 0
      // db: ireturn
   }

   private static boolean _/* $VF was: 3*/(char var0, String var1, long var2, class_742 var4) {
      long var5 = ((long)var0 << 48 | var2 << 16 >>> 16) ^ b;
      return c<"£">(
         c<"£">(c<"£">(var4, (long)Constants.cl<"c",28162>(), var5), (long)Constants.cl<"c",28163>(), var5), var1, (long)Constants.cl<"c",28164>(), var5
      );
   }

   private boolean _/* $VF was: 7*/(long var1, class_742 var3) {
      var1 = b ^ var1;
      long var4 = (var1 ^ (long)Constants.cl<"c",28165>()) & (long)Constants.cl<"c",28166>();
      0Z[] var6 = 9J.5();

      try {
         boolean var10000 = c<"£">(this, new Object[]{var4, var3}, (long)Constants.cl<"c",28167>(), var1);
         if (var6 == null) {
            return var10000;
         }

         if (!var10000) {
            return true;
         }
      } catch (MatchException var7) {
         throw a(var7);
      }

      return false;
   }

   private static boolean _/* $VF was: 1*/(long param0, class_742 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5X.b J
      // 03: lload 0
      // 04: lxor
      // 05: lstore 0
      // 06: invokestatic dev/krypton/9J.5 ()[Ldev/krypton/0Z;
      // 09: astore 3
      // 0a: aload 2
      // 0b: aload 3
      // 0c: ifnull 2a
      // 0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28168 ]
      // 12: lload 0
      // 13: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: ifne 45
      // 1b: goto 22
      // 1e: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21: athrow
      // 22: aload 2
      // 23: goto 2a
      // 26: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 29: athrow
      // 2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28169 ]
      // 2d: lload 0
      // 2e: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5X.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: aload 3
      // 34: ifnull 42
      // 37: ifne 45
      // 3a: goto 41
      // 3d: invokestatic dev/krypton/5X.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40: athrow
      // 41: bipush 1
      // 42: goto 46
      // 45: bipush 0
      // 46: ireturn
   }

   private boolean _/* $VF was: 3*/(long var1, class_742 var3) {
      var1 = b ^ var1;

      try {
         if (var3 != c<"Ç">(c<"Ç">(this, (long)Constants.cl<"c",28170>(), var1), (long)Constants.cl<"c",28171>(), var1)) {
            return true;
         }
      } catch (MatchException var4) {
         throw a(var4);
      }

      return false;
   }

   static {
      a.b804821ee8d998c32.a.init(5X.class, 99);
      b();
      long var0 = b ^ 34838498435910L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[10];
      int var5 = 0;
      String var6 = "«ZÇ!@X|xaI(ª#\u008d°¢<Dª\u009e|?>Î\u009b\u0005)\u0000/¤ªññ¥ôÚ@ÿ\u0097}\u001bCÍ$¦à\u008f>\u008e}Ù<}\u0092¢Ø\u009e§¾21\u0082#\u0089";
      int var7 = "«ZÇ!@X|xaI(ª#\u008d°¢<Dª\u009e|?>Î\u009b\u0005)\u0000/¤ªññ¥ôÚ@ÿ\u0097}\u001bCÍ$¦à\u008f>\u008e}Ù<}\u0092¢Ø\u009e§¾21\u0082#\u0089".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = (var9[0] & 255L) << 56
            | (var9[1] & 255L) << 48
            | (var9[2] & 255L) << 40
            | (var9[3] & 255L) << 32
            | (var9[4] & 255L) << 24
            | (var9[5] & 255L) << 16
            | (var9[6] & 255L) << 8
            | var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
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
            long var21 = (var12[0] & 255L) << 56
               | (var12[1] & 255L) << 48
               | (var12[2] & 255L) << 40
               | (var12[3] & 255L) << 32
               | (var12[4] & 255L) << 24
               | (var12[5] & 255L) << 16
               | (var12[6] & 255L) << 8
               | var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     c = var8;
                     d = new Integer[10];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "\u008d¼t\u0003ØS\u0002I7¢\u008fæÿÖJ¯";
                  var7 = "\u008d¼t\u0003ØS\u0002I7¢\u008fæÿÖJ¯".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = (var9[0] & 255L) << 56
               | (var9[1] & 255L) << 48
               | (var9[2] & 255L) << 40
               | (var9[3] & 255L) << 32
               | (var9[4] & 255L) << 24
               | (var9[5] & 255L) << 16
               | (var9[6] & 255L) << 8
               | var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",28172>()) ^ (int)Constants.ci<"c",3054>();
      if (d[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",16098>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",16099>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",16100>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3055>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3056>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3057>()) << 8
            | var10[7] & (int)Constants.ci<"c",3058>();
         d[var3] = var15;
      }

      return d[var3];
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
            (String)Constants.cs<"c",16101>() + (String)Constants.cs<"c",16102>() + var1 + (String)Constants.cs<"c",16103>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 8;
               case 2 -> 57;
               case 3 -> 40;
               case 4 -> 26;
               case 5 -> 43;
               case 6 -> 27;
               case 7 -> 17;
               case 8 -> 47;
               case 9 -> 50;
               case 10 -> 20;
               case 11 -> 56;
               case 12 -> 59;
               case 13 -> 54;
               case 14 -> 15;
               case 15 -> 12;
               case 16 -> 53;
               case 17 -> 33;
               case 18 -> 45;
               case 19 -> 29;
               case 20 -> 48;
               case 21 -> 31;
               case 22 -> 28;
               case 23 -> 24;
               case 24 -> 1;
               case 25 -> 22;
               case 26 -> 37;
               case 27 -> 0;
               case 28 -> 11;
               case 29 -> 46;
               case 30 -> 58;
               case 31 -> 14;
               case 32 -> 25;
               case 33 -> 38;
               case 34 -> 35;
               case 35 -> 34;
               case 36 -> 61;
               case 37 -> 7;
               case 38 -> 2;
               case 39 -> 44;
               case 40 -> 52;
               case 41 -> 41;
               case 42 -> 63;
               case 43 -> 18;
               case 44 -> 30;
               case 45 -> 10;
               case 46 -> 32;
               case 47 -> 42;
               case 48 -> 36;
               case 49 -> 16;
               case 50 -> 62;
               case 51 -> 5;
               case 52 -> 23;
               case 53 -> 60;
               case 54 -> 3;
               case 55 -> 55;
               case 56 -> 21;
               case 57 -> 4;
               case 58 -> 51;
               case 59 -> 39;
               case 60 -> 9;
               case 61 -> 13;
               case 62 -> 19;
               default -> 49;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = i;
      i[0] = (String)Constants.cs<"c",16104>();
      var10000[1] = (String)Constants.cs<"c",16105>();
      var10000[2] = (String)Constants.cs<"c",16106>();
      var10000[3] = (String)Constants.cs<"c",16107>();
      var10000[4] = (String)Constants.cs<"c",16108>();
      var10000[5] = int.class;
      j[5] = (String)Constants.cs<"c",16109>();
      var10000[6] = short.class;
      j[6] = (String)Constants.cs<"c",16110>();
      var10000[7] = char.class;
      j[7] = (String)Constants.cs<"c",16111>();
      var10000[8] = (String)Constants.cs<"c",16112>();
      var10000[9] = boolean.class;
      j[9] = (String)Constants.cs<"c",16113>();
      var10000[10] = (String)Constants.cs<"c",16114>();
      var10000[11] = (String)Constants.cs<"c",16115>();
      var10000[12] = (String)Constants.cs<"c",16116>();
      var10000[13] = (String)Constants.cs<"c",16117>();
      var10000[14] = void.class;
      j[14] = (String)Constants.cs<"c",16118>();
      var10000[15] = (String)Constants.cs<"c",16119>();
      var10000[16] = (String)Constants.cs<"c",16120>();
      var10000[17] = (String)Constants.cs<"c",16121>();
      var10000[18] = (String)Constants.cs<"c",16122>();
      var10000[19] = (String)Constants.cs<"c",16123>();
      var10000[20] = (String)Constants.cs<"c",16124>();
      var10000[21] = (String)Constants.cs<"c",16125>();
      var10000[22] = (String)Constants.cs<"c",16126>();
      var10000[23] = (String)Constants.cs<"c",16127>();
      var10000[24] = float.class;
      j[24] = (String)Constants.cs<"c",16128>();
      var10000[25] = (String)Constants.cs<"c",16129>();
      var10000[26] = (String)Constants.cs<"c",16130>();
      var10000[27] = (String)Constants.cs<"c",16131>();
      var10000[28] = (String)Constants.cs<"c",16132>();
      var10000[29] = (String)Constants.cs<"c",16133>();
      var10000[30] = (String)Constants.cs<"c",16134>();
      var10000[31] = (String)Constants.cs<"c",16135>();
      var10000[32] = (String)Constants.cs<"c",16136>();
      var10000[33] = (String)Constants.cs<"c",16137>();
      var10000[34] = (String)Constants.cs<"c",16138>();
      var10000[35] = (String)Constants.cs<"c",16139>();
      var10000[36] = (String)Constants.cs<"c",16140>();
      var10000[37] = (String)Constants.cs<"c",16141>();
      var10000[38] = (String)Constants.cs<"c",16142>();
      var10000[39] = (String)Constants.cs<"c",16143>();
      var10000[40] = (String)Constants.cs<"c",16144>();
      var10000[41] = (String)Constants.cs<"c",16145>();
      var10000[42] = (String)Constants.cs<"c",16146>();
      var10000[43] = (String)Constants.cs<"c",16147>();
      var10000[44] = (String)Constants.cs<"c",16148>();
      var10000[45] = (String)Constants.cs<"c",16149>();
      var10000[46] = (String)Constants.cs<"c",16150>();
      var10000[47] = (String)Constants.cs<"c",16151>();
      var10000[48] = (String)Constants.cs<"c",16152>();
      var10000[49] = (String)Constants.cs<"c",16153>();
      var10000[50] = double.class;
      j[50] = (String)Constants.cs<"c",16154>();
      var10000[51] = (String)Constants.cs<"c",16155>();
      var10000[52] = (String)Constants.cs<"c",16156>();
      var10000[53] = (String)Constants.cs<"c",16157>();
      var10000[54] = (String)Constants.cs<"c",16158>();
      var10000[55] = (String)Constants.cs<"c",16159>();
      var10000[56] = (String)Constants.cs<"c",16160>();
      var10000[57] = (String)Constants.cs<"c",16161>();
      var10000[58] = (String)Constants.cs<"c",16162>();
      var10000[59] = (String)Constants.cs<"c",16163>();
      var10000[60] = (String)Constants.cs<"c",16164>();
      var10000[61] = (String)Constants.cs<"c",16165>();
      var10000[62] = (String)Constants.cs<"c",16166>();
      var10000[63] = (String)Constants.cs<"c",16167>();
      var10000[64] = (String)Constants.cs<"c",16168>();
      var10000[65] = (String)Constants.cs<"c",16169>();
      var10000[66] = (String)Constants.cs<"c",16170>();
      var10000[67] = (String)Constants.cs<"c",16171>();
      var10000[68] = (String)Constants.cs<"c",16172>();
      var10000[69] = (String)Constants.cs<"c",16173>();
      var10000[70] = (String)Constants.cs<"c",16174>();
      var10000[71] = (String)Constants.cs<"c",16175>();
      var10000[72] = (String)Constants.cs<"c",16176>();
      var10000[73] = long.class;
      j[73] = (String)Constants.cs<"c",16177>();
      var10000[74] = (String)Constants.cs<"c",16178>();
      var10000[75] = (String)Constants.cs<"c",16179>();
      var10000[76] = (String)Constants.cs<"c",16180>();
      var10000[77] = (String)Constants.cs<"c",16181>();
      var10000[78] = (String)Constants.cs<"c",16182>();
      var10000[79] = (String)Constants.cs<"c",16183>();
      var10000[80] = (String)Constants.cs<"c",16184>();
      var10000[81] = (String)Constants.cs<"c",16185>();
      var10000[82] = (String)Constants.cs<"c",16186>();
      var10000[83] = (String)Constants.cs<"c",16187>();
      var10000[84] = (String)Constants.cs<"c",16188>();
      var10000[85] = (String)Constants.cs<"c",16189>();
      var10000[86] = (String)Constants.cs<"c",16190>();
      var10000[87] = (String)Constants.cs<"c",16191>();
      var10000[88] = (String)Constants.cs<"c",16192>();
      var10000[89] = (String)Constants.cs<"c",16193>();
      var10000[90] = (String)Constants.cs<"c",16194>();
      var10000[91] = (String)Constants.cs<"c",16195>();
      var10000[92] = (String)Constants.cs<"c",16196>();
      var10000[93] = (String)Constants.cs<"c",16197>();
      var10000[94] = (String)Constants.cs<"c",16198>();
      var10000[95] = (String)Constants.cs<"c",16199>();
      var10000[96] = (String)Constants.cs<"c",16200>();
      var10000[97] = (String)Constants.cs<"c",16201>();
      var10000[98] = (String)Constants.cs<"c",16202>();
      var10000[99] = (String)Constants.cs<"c",16203>();
      var10000[100] = (String)Constants.cs<"c",16204>();
      var10000[101] = (String)Constants.cs<"c",16205>();
      var10000[102] = (String)Constants.cs<"c",16206>();
      var10000[103] = (String)Constants.cs<"c",16207>();
      var10000[104] = (String)Constants.cs<"c",16208>();
      var10000[105] = (String)Constants.cs<"c",16209>();
      var10000[106] = (String)Constants.cs<"c",16210>();
      var10000[107] = (String)Constants.cs<"c",16211>();
      var10000[108] = (String)Constants.cs<"c",16212>();
      var10000[109] = (String)Constants.cs<"c",16213>();
      var10000[110] = (String)Constants.cs<"c",16214>();
      var10000[111] = (String)Constants.cs<"c",16215>();
      var10000[112] = (String)Constants.cs<"c",16216>();
      var10000[113] = (String)Constants.cs<"c",16217>();
      var10000[114] = (String)Constants.cs<"c",16218>();
      var10000[115] = (String)Constants.cs<"c",16219>();
      var10000[116] = (String)Constants.cs<"c",16220>();
      var10000[117] = (String)Constants.cs<"c",16221>();
      var10000[118] = (String)Constants.cs<"c",16222>();
      var10000[119] = (String)Constants.cs<"c",16223>();
      var10000[120] = (String)Constants.cs<"c",16224>();
      var10000[121] = (String)Constants.cs<"c",16225>();
      var10000[122] = (String)Constants.cs<"c",16226>();
      var10000[123] = (String)Constants.cs<"c",16227>();
      var10000[124] = (String)Constants.cs<"c",16228>();
      var10000[125] = (String)Constants.cs<"c",16229>();
      var10000[126] = (String)Constants.cs<"c",16230>();
      var10000[127] = (String)Constants.cs<"c",16231>();
      var10000[128] = (String)Constants.cs<"c",16232>();
      var10000[129] = (String)Constants.cs<"c",16233>();
      var10000[130] = (String)Constants.cs<"c",16234>();
      var10000[131] = (String)Constants.cs<"c",16235>();
      var10000[132] = (String)Constants.cs<"c",16236>();
      var10000[133] = (String)Constants.cs<"c",16237>();
      var10000[134] = (String)Constants.cs<"c",16238>();
      var10000[135] = (String)Constants.cs<"c",16239>();
      var10000[136] = (String)Constants.cs<"c",16240>();
      var10000[137] = (String)Constants.cs<"c",16241>();
      var10000[138] = (String)Constants.cs<"c",16242>();
      var10000[139] = (String)Constants.cs<"c",16243>();
      var10000[140] = (String)Constants.cs<"c",16244>();
      var10000[141] = (String)Constants.cs<"c",16245>();
      var10000[142] = (String)Constants.cs<"c",16246>();
      var10000[143] = (String)Constants.cs<"c",16247>();
      var10000[144] = (String)Constants.cs<"c",16248>();
      var10000[145] = (String)Constants.cs<"c",16249>();
      var10000[146] = (String)Constants.cs<"c",16250>();
      var10000[147] = (String)Constants.cs<"c",16251>();
      var10000[148] = (String)Constants.cs<"c",16252>();
      var10000[149] = (String)Constants.cs<"c",16253>();
      var10000[150] = (String)Constants.cs<"c",16254>();
      var10000[151] = (String)Constants.cs<"c",16255>();
      var10000[152] = (String)Constants.cs<"c",16256>();
      var10000[153] = (String)Constants.cs<"c",16257>();
      var10000[154] = (String)Constants.cs<"c",16258>();
      var10000[155] = (String)Constants.cs<"c",16259>();
      var10000[156] = (String)Constants.cs<"c",16260>();
      var10000[157] = (String)Constants.cs<"c",16261>();
      var10000[158] = (String)Constants.cs<"c",16262>();
      var10000[159] = (String)Constants.cs<"c",16263>();
      var10000[160] = (String)Constants.cs<"c",16264>();
      var10000[161] = (String)Constants.cs<"c",16265>();
      var10000[162] = (String)Constants.cs<"c",16266>();
      var10000[163] = (String)Constants.cs<"c",16267>();
      var10000[164] = (String)Constants.cs<"c",16268>();
      var10000[165] = (String)Constants.cs<"c",16269>();
      var10000[166] = (String)Constants.cs<"c",16270>();
      var10000[167] = (String)Constants.cs<"c",16271>();
      var10000[168] = (String)Constants.cs<"c",16272>();
      var10000[169] = (String)Constants.cs<"c",16273>();
      var10000[170] = (String)Constants.cs<"c",16274>();
      var10000[171] = (String)Constants.cs<"c",16275>();
      var10000[172] = (String)Constants.cs<"c",16276>();
      var10000[173] = (String)Constants.cs<"c",16277>();
      var10000[174] = (String)Constants.cs<"c",16278>();
      var10000[175] = (String)Constants.cs<"c",16279>();
      var10000[176] = (String)Constants.cs<"c",16280>();
      var10000[177] = (String)Constants.cs<"c",16281>();
      var10000[178] = (String)Constants.cs<"c",16282>();
      var10000[179] = (String)Constants.cs<"c",16283>();
      var10000[180] = (String)Constants.cs<"c",16284>();
      var10000[181] = (String)Constants.cs<"c",16285>();
      var10000[182] = (String)Constants.cs<"c",16286>();
      var10000[183] = (String)Constants.cs<"c",16287>();
      var10000[184] = (String)Constants.cs<"c",16288>();
      var10000[185] = (String)Constants.cs<"c",16289>();
      var10000[186] = (String)Constants.cs<"c",16290>();
      var10000[187] = (String)Constants.cs<"c",16291>();
      var10000[188] = (String)Constants.cs<"c",16292>();
      var10000[189] = (String)Constants.cs<"c",16293>();
      var10000[190] = (String)Constants.cs<"c",16294>();
      var10000[191] = (String)Constants.cs<"c",16295>();
      var10000[192] = (String)Constants.cs<"c",16296>();
      var10000[193] = (String)Constants.cs<"c",16297>();
      var10000[194] = (String)Constants.cs<"c",16298>();
      var10000[195] = (String)Constants.cs<"c",16299>();
      var10000[196] = (String)Constants.cs<"c",16300>();
      var10000[197] = (String)Constants.cs<"c",16301>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static native Field c(Class var0, String var1, Class var2);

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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",16302>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",16303>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",28173>(), 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",16304>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",28174>(), 0L);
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
                     i[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",16305>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",16306>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",16307>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",28175>(), 0L);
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
         if (var8 != 199 && var8 != 'y' && var8 != 162 && var8 != 'u') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 226) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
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
            .append((String)Constants.cs<"c",16308>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",16309>()))
            .append((String)Constants.cs<"c",16310>())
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
            (String)Constants.cs<"c",16311>() + (String)Constants.cs<"c",16312>() + var1 + (String)Constants.cs<"c",16313>() + var2.toString(), var5
         );
      }
   }
}
