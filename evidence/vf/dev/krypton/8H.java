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
import net.minecraft.class_11909;

public class 8H extends 0L {
   private static final 2l 89;
   private static final 2l 0d;
   private static final float 7 = 4.0F;
   private static final float 0_ = 2.0F;
   private static final float 2 = 8.0F;
   private final 4Y 85;
   public double 8W;
   public double 3;
   private boolean 1;
   private boolean 8f;
   private double 4;
   private double 5;
   private double 8u;
   private double 0;
   private String 0O;
   private static final long a = dev.krypton.d.a(424520330621689707L, -7790767544414775005L, MethodHandles.lookup().lookupClass()).a(135741350798652L);
   private static final String d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Map j;
   private static final Object[] k = new Object[106];
   private static final String[] l = new String[106];

   public _H/* $VF was: 8H*/(long var1, 5M var3, 4q var4, int var5) {
      var1 = a ^ var1;
      long var6 = (var1 ^ (long)Constants.cl<"c",45611>()) & (long)Constants.cl<"c",45612>();
      long var8 = (var1 ^ (long)Constants.cl<"c",45613>()) & (long)Constants.cl<"c",45614>();
      long var10 = (var1 ^ (long)Constants.cl<"c",45615>()) & (long)Constants.cl<"c",45616>();
      super(var3, var4, var6, var5);
      c<"G">(this, (double)Constants.cd<"c",2576>(), (long)Constants.cl<"c",45617>(), var1);
      c<"G">(this, (double)Constants.cd<"c",2577>(), (long)Constants.cl<"c",45618>(), var1);
      c<"G">(this, (String)Constants.cs<"c",28002>(), (long)Constants.cl<"c",45619>(), var1);
      this.85 = (4Y)var4;
      c<"G">(this, c<"À">(this, new Object[]{var10}, (long)Constants.cl<"c",45620>(), var1), (long)Constants.cl<"c",45621>(), var1);
      c<"G">(
         this,
         c<"À">(this, new Object[]{var10}, (long)Constants.cl<"c",45622>(), var1) + c<"À">(this, new Object[]{var8}, (long)Constants.cl<"c",45623>(), var1),
         (long)Constants.cl<"c",45624>(),
         var1
      );
   }

   @Override
   protected void _/* $VF was: 7*/(Object[] param1) {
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
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast dev/krypton/3h
      // 011: astore 4
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45625 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45626 ]
      // 01d: land
      // 01e: lstore 5
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45627 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45628 ]
      // 028: land
      // 029: lstore 7
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45629 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45630 ]
      // 033: land
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45631 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45632 ]
      // 03e: land
      // 03f: lstore 11
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45633 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45634 ]
      // 049: land
      // 04a: lstore 13
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45635 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45636 ]
      // 054: land
      // 055: lstore 15
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45637 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45638 ]
      // 05f: land
      // 060: lstore 17
      // 062: dup2
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45639 ]
      // 066: lxor
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45640 ]
      // 06a: land
      // 06b: lstore 19
      // 06d: dup2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45641 ]
      // 071: lxor
      // 072: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45642 ]
      // 075: land
      // 076: lstore 21
      // 078: dup2
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45643 ]
      // 07c: lxor
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45644 ]
      // 080: land
      // 081: lstore 23
      // 083: dup2
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45645 ]
      // 087: lxor
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45646 ]
      // 08b: land
      // 08c: lstore 25
      // 08e: dup2
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45647 ]
      // 092: lxor
      // 093: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45648 ]
      // 096: land
      // 097: lstore 27
      // 099: dup2
      // 09a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45649 ]
      // 09d: lxor
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45650 ]
      // 0a1: land
      // 0a2: lstore 29
      // 0a4: dup2
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45651 ]
      // 0a8: lxor
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45652 ]
      // 0ac: land
      // 0ad: lstore 31
      // 0af: dup2
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45653 ]
      // 0b3: lxor
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45654 ]
      // 0b7: land
      // 0b8: lstore 33
      // 0ba: dup2
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45655 ]
      // 0be: lxor
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45656 ]
      // 0c2: land
      // 0c3: lstore 35
      // 0c5: dup2
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45657 ]
      // 0c9: lxor
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45658 ]
      // 0cd: land
      // 0ce: lstore 37
      // 0d0: dup2
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45659 ]
      // 0d4: lxor
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45660 ]
      // 0d8: land
      // 0d9: lstore 39
      // 0db: dup2
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45661 ]
      // 0df: lxor
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45662 ]
      // 0e3: land
      // 0e4: lstore 41
      // 0e6: pop2
      // 0e7: aload 0
      // 0e8: aload 0
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45663 ]
      // 0ec: lload 2
      // 0ed: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: lload 31
      // 0f4: bipush 1
      // 0f5: anewarray 113
      // 0f8: dup_x2
      // 0f9: dup_x2
      // 0fa: pop
      // 0fb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fe: bipush 0
      // 0ff: swap
      // 100: aastore
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45664 ]
      // 104: lload 2
      // 105: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: aload 0
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45665 ]
      // 10e: lload 2
      // 10f: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: lload 19
      // 116: bipush 1
      // 117: anewarray 113
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 120: bipush 0
      // 121: swap
      // 122: aastore
      // 123: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45666 ]
      // 126: lload 2
      // 127: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: dsub
      // 12d: aload 0
      // 12e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45667 ]
      // 131: lload 2
      // 132: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: lload 39
      // 139: bipush 1
      // 13a: anewarray 113
      // 13d: dup_x2
      // 13e: dup_x2
      // 13f: pop
      // 140: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 143: bipush 0
      // 144: swap
      // 145: aastore
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45668 ]
      // 149: lload 2
      // 14a: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: aload 0
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45669 ]
      // 153: lload 2
      // 154: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: lload 19
      // 15b: bipush 1
      // 15c: anewarray 113
      // 15f: dup_x2
      // 160: dup_x2
      // 161: pop
      // 162: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 165: bipush 0
      // 166: swap
      // 167: aastore
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45670 ]
      // 16b: lload 2
      // 16c: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: dsub
      // 172: ddiv
      // 173: aload 0
      // 174: lload 25
      // 176: bipush 1
      // 177: anewarray 113
      // 17a: dup_x2
      // 17b: dup_x2
      // 17c: pop
      // 17d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 180: bipush 0
      // 181: swap
      // 182: aastore
      // 183: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45671 ]
      // 186: lload 2
      // 187: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5390 ]
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45672 ]
      // 191: lload 2
      // 192: lxor
      // 193: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: isub
      // 199: i2d
      // 19a: dmul
      // 19b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2578 ]
      // 19e: dadd
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45673 ]
      // 1a2: lload 2
      // 1a3: invokedynamic G (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 0
      // 1a9: aload 0
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45674 ]
      // 1ad: lload 2
      // 1ae: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: lload 11
      // 1b5: bipush 1
      // 1b6: anewarray 113
      // 1b9: dup_x2
      // 1ba: dup_x2
      // 1bb: pop
      // 1bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bf: bipush 0
      // 1c0: swap
      // 1c1: aastore
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45675 ]
      // 1c5: lload 2
      // 1c6: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: aload 0
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45676 ]
      // 1cf: lload 2
      // 1d0: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: lload 19
      // 1d7: bipush 1
      // 1d8: anewarray 113
      // 1db: dup_x2
      // 1dc: dup_x2
      // 1dd: pop
      // 1de: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e1: bipush 0
      // 1e2: swap
      // 1e3: aastore
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45677 ]
      // 1e7: lload 2
      // 1e8: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: dsub
      // 1ee: aload 0
      // 1ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45678 ]
      // 1f2: lload 2
      // 1f3: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: lload 39
      // 1fa: bipush 1
      // 1fb: anewarray 113
      // 1fe: dup_x2
      // 1ff: dup_x2
      // 200: pop
      // 201: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 204: bipush 0
      // 205: swap
      // 206: aastore
      // 207: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45679 ]
      // 20a: lload 2
      // 20b: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: aload 0
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45680 ]
      // 214: lload 2
      // 215: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: lload 19
      // 21c: bipush 1
      // 21d: anewarray 113
      // 220: dup_x2
      // 221: dup_x2
      // 222: pop
      // 223: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 226: bipush 0
      // 227: swap
      // 228: aastore
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45681 ]
      // 22c: lload 2
      // 22d: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: dsub
      // 233: ddiv
      // 234: aload 0
      // 235: lload 25
      // 237: bipush 1
      // 238: anewarray 113
      // 23b: dup_x2
      // 23c: dup_x2
      // 23d: pop
      // 23e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 241: bipush 0
      // 242: swap
      // 243: aastore
      // 244: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45682 ]
      // 247: lload 2
      // 248: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5391 ]
      // 250: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45683 ]
      // 253: lload 2
      // 254: lxor
      // 255: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: isub
      // 25b: i2d
      // 25c: dmul
      // 25d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2579 ]
      // 260: dadd
      // 261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45684 ]
      // 264: lload 2
      // 265: invokedynamic G (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: aload 0
      // 26b: aload 0
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45685 ]
      // 26f: lload 2
      // 270: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45686 ]
      // 278: lload 2
      // 279: invokedynamic G (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: aload 0
      // 27f: aload 0
      // 280: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45687 ]
      // 283: lload 2
      // 284: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45688 ]
      // 28c: lload 2
      // 28d: invokedynamic G (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: aload 0
      // 293: lload 23
      // 295: bipush 1
      // 296: anewarray 113
      // 299: dup_x2
      // 29a: dup_x2
      // 29b: pop
      // 29c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 29f: bipush 0
      // 2a0: swap
      // 2a1: aastore
      // 2a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45689 ]
      // 2a5: lload 2
      // 2a6: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: aload 0
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45690 ]
      // 2af: lload 2
      // 2b0: invokedynamic h (Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: iadd
      // 2b6: aload 0
      // 2b7: lload 37
      // 2b9: bipush 1
      // 2ba: anewarray 113
      // 2bd: dup_x2
      // 2be: dup_x2
      // 2bf: pop
      // 2c0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2c3: bipush 0
      // 2c4: swap
      // 2c5: aastore
      // 2c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45691 ]
      // 2c9: lload 2
      // 2ca: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: iadd
      // 2d0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5392 ]
      // 2d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45692 ]
      // 2d6: lload 2
      // 2d7: lxor
      // 2d8: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: iadd
      // 2de: istore 44
      // 2e0: aload 0
      // 2e1: lload 17
      // 2e3: bipush 1
      // 2e4: anewarray 113
      // 2e7: dup_x2
      // 2e8: dup_x2
      // 2e9: pop
      // 2ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ed: bipush 0
      // 2ee: swap
      // 2ef: aastore
      // 2f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45693 ]
      // 2f3: lload 2
      // 2f4: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5393 ]
      // 2fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45694 ]
      // 2ff: lload 2
      // 300: lxor
      // 301: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: iadd
      // 307: istore 45
      // 309: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 30c: aload 0
      // 30d: lload 25
      // 30f: bipush 1
      // 310: anewarray 113
      // 313: dup_x2
      // 314: dup_x2
      // 315: pop
      // 316: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 319: bipush 0
      // 31a: swap
      // 31b: aastore
      // 31c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45695 ]
      // 31f: lload 2
      // 320: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5394 ]
      // 328: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45696 ]
      // 32b: lload 2
      // 32c: lxor
      // 32d: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: isub
      // 333: istore 46
      // 335: aload 4
      // 337: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45697 ]
      // 33a: lload 2
      // 33b: invokedynamic ã (JJ)Ldev/krypton/2l; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 340: iload 45
      // 342: i2d
      // 343: iload 44
      // 345: i2d
      // 346: iload 45
      // 348: iload 46
      // 34a: iadd
      // 34b: i2d
      // 34c: iload 44
      // 34e: i2f
      // 34f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 856 ]
      // 352: fadd
      // 353: f2d
      // 354: lload 33
      // 356: dup2_x2
      // 357: pop2
      // 358: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2580 ]
      // 35b: bipush 7
      // 35d: anewarray 113
      // 360: dup_x2
      // 361: dup_x2
      // 362: pop
      // 363: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 366: bipush 6
      // 368: swap
      // 369: aastore
      // 36a: dup_x2
      // 36b: dup_x2
      // 36c: pop
      // 36d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 370: bipush 5
      // 371: swap
      // 372: aastore
      // 373: dup_x2
      // 374: dup_x2
      // 375: pop
      // 376: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 379: bipush 4
      // 37a: swap
      // 37b: aastore
      // 37c: dup_x2
      // 37d: dup_x2
      // 37e: pop
      // 37f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 382: bipush 3
      // 383: swap
      // 384: aastore
      // 385: dup_x2
      // 386: dup_x2
      // 387: pop
      // 388: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 38b: bipush 2
      // 38c: swap
      // 38d: aastore
      // 38e: dup_x2
      // 38f: dup_x2
      // 390: pop
      // 391: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 394: bipush 1
      // 395: swap
      // 396: aastore
      // 397: dup_x1
      // 398: swap
      // 399: bipush 0
      // 39a: swap
      // 39b: aastore
      // 39c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45698 ]
      // 39f: lload 2
      // 3a0: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: astore 43
      // 3a7: aload 0
      // 3a8: aload 43
      // 3aa: ifnull 45f
      // 3ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45699 ]
      // 3b0: lload 2
      // 3b1: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: aload 0
      // 3b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45700 ]
      // 3ba: lload 2
      // 3bb: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: dcmpl
      // 3c1: ifle 45e
      // 3c4: goto 3cb
      // 3c7: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3ca: athrow
      // 3cb: aload 4
      // 3cd: aload 0
      // 3ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45701 ]
      // 3d1: lload 2
      // 3d2: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: iload 45
      // 3d9: i2d
      // 3da: aload 0
      // 3db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45702 ]
      // 3de: lload 2
      // 3df: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: dadd
      // 3e5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2581 ]
      // 3e8: dsub
      // 3e9: iload 44
      // 3eb: i2d
      // 3ec: iload 45
      // 3ee: i2d
      // 3ef: aload 0
      // 3f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45703 ]
      // 3f3: lload 2
      // 3f4: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: dadd
      // 3fa: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2582 ]
      // 3fd: dsub
      // 3fe: iload 44
      // 400: i2f
      // 401: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 857 ]
      // 404: fadd
      // 405: f2d
      // 406: lload 33
      // 408: dup2_x2
      // 409: pop2
      // 40a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2583 ]
      // 40d: bipush 7
      // 40f: anewarray 113
      // 412: dup_x2
      // 413: dup_x2
      // 414: pop
      // 415: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 418: bipush 6
      // 41a: swap
      // 41b: aastore
      // 41c: dup_x2
      // 41d: dup_x2
      // 41e: pop
      // 41f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 422: bipush 5
      // 423: swap
      // 424: aastore
      // 425: dup_x2
      // 426: dup_x2
      // 427: pop
      // 428: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 42b: bipush 4
      // 42c: swap
      // 42d: aastore
      // 42e: dup_x2
      // 42f: dup_x2
      // 430: pop
      // 431: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 434: bipush 3
      // 435: swap
      // 436: aastore
      // 437: dup_x2
      // 438: dup_x2
      // 439: pop
      // 43a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 43d: bipush 2
      // 43e: swap
      // 43f: aastore
      // 440: dup_x2
      // 441: dup_x2
      // 442: pop
      // 443: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 446: bipush 1
      // 447: swap
      // 448: aastore
      // 449: dup_x1
      // 44a: swap
      // 44b: bipush 0
      // 44c: swap
      // 44d: aastore
      // 44e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45704 ]
      // 451: lload 2
      // 452: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: goto 45e
      // 45a: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 45d: athrow
      // 45e: aload 0
      // 45f: lload 35
      // 461: bipush 1
      // 462: anewarray 113
      // 465: dup_x2
      // 466: dup_x2
      // 467: pop
      // 468: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 46b: bipush 0
      // 46c: swap
      // 46d: aastore
      // 46e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45705 ]
      // 471: lload 2
      // 472: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: astore 47
      // 479: lload 2
      // 47a: aload 4
      // 47c: aload 0
      // 47d: lload 27
      // 47f: bipush 1
      // 480: anewarray 113
      // 483: dup_x2
      // 484: dup_x2
      // 485: pop
      // 486: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 489: bipush 0
      // 48a: swap
      // 48b: aastore
      // 48c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45706 ]
      // 48f: lload 2
      // 490: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 495: i2d
      // 496: lload 5
      // 498: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2584 ]
      // 49b: bipush 3
      // 49c: anewarray 113
      // 49f: dup_x2
      // 4a0: dup_x2
      // 4a1: pop
      // 4a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4a5: bipush 2
      // 4a6: swap
      // 4a7: aastore
      // 4a8: dup_x2
      // 4a9: dup_x2
      // 4aa: pop
      // 4ab: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4ae: bipush 1
      // 4af: swap
      // 4b0: aastore
      // 4b1: dup_x2
      // 4b2: dup_x2
      // 4b3: pop
      // 4b4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4b7: bipush 0
      // 4b8: swap
      // 4b9: aastore
      // 4ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45707 ]
      // 4bd: lload 2
      // 4be: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c3: dstore 48
      // 4c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45708 ]
      // 4c8: aload 4
      // 4ca: lload 13
      // 4cc: aload 47
      // 4ce: bipush 2
      // 4cf: anewarray 113
      // 4d2: dup_x1
      // 4d3: swap
      // 4d4: bipush 1
      // 4d5: swap
      // 4d6: aastore
      // 4d7: dup_x2
      // 4d8: dup_x2
      // 4d9: pop
      // 4da: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4dd: bipush 0
      // 4de: swap
      // 4df: aastore
      // 4e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45709 ]
      // 4e3: lload 2
      // 4e4: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: dstore 50
      // 4eb: lcmp
      // 4ec: aload 0
      // 4ed: lload 17
      // 4ef: bipush 1
      // 4f0: anewarray 113
      // 4f3: dup_x2
      // 4f4: dup_x2
      // 4f5: pop
      // 4f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4f9: bipush 0
      // 4fa: swap
      // 4fb: aastore
      // 4fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45710 ]
      // 4ff: lload 2
      // 500: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: aload 0
      // 506: lload 25
      // 508: bipush 1
      // 509: anewarray 113
      // 50c: dup_x2
      // 50d: dup_x2
      // 50e: pop
      // 50f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 512: bipush 0
      // 513: swap
      // 514: aastore
      // 515: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45711 ]
      // 518: lload 2
      // 519: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51e: iadd
      // 51f: i2d
      // 520: dload 50
      // 522: dsub
      // 523: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2585 ]
      // 526: dsub
      // 527: d2i
      // 528: istore 52
      // 52a: aload 4
      // 52c: aload 4
      // 52e: aload 0
      // 52f: lload 15
      // 531: bipush 1
      // 532: anewarray 113
      // 535: dup_x2
      // 536: dup_x2
      // 537: pop
      // 538: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 53b: bipush 0
      // 53c: swap
      // 53d: aastore
      // 53e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45712 ]
      // 541: lload 2
      // 542: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: lload 21
      // 549: dup2_x1
      // 54a: pop2
      // 54b: aload 0
      // 54c: lload 25
      // 54e: bipush 1
      // 54f: anewarray 113
      // 552: dup_x2
      // 553: dup_x2
      // 554: pop
      // 555: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 558: bipush 0
      // 559: swap
      // 55a: aastore
      // 55b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45713 ]
      // 55e: lload 2
      // 55f: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5395 ]
      // 567: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45714 ]
      // 56a: lload 2
      // 56b: lxor
      // 56c: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: isub
      // 572: i2d
      // 573: bipush 3
      // 574: anewarray 113
      // 577: dup_x2
      // 578: dup_x2
      // 579: pop
      // 57a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 57d: bipush 2
      // 57e: swap
      // 57f: aastore
      // 580: dup_x1
      // 581: swap
      // 582: bipush 1
      // 583: swap
      // 584: aastore
      // 585: dup_x2
      // 586: dup_x2
      // 587: pop
      // 588: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 58b: bipush 0
      // 58c: swap
      // 58d: aastore
      // 58e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45715 ]
      // 591: lload 2
      // 592: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 597: aload 0
      // 598: lload 17
      // 59a: bipush 1
      // 59b: anewarray 113
      // 59e: dup_x2
      // 59f: dup_x2
      // 5a0: pop
      // 5a1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a4: bipush 0
      // 5a5: swap
      // 5a6: aastore
      // 5a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45716 ]
      // 5aa: lload 2
      // 5ab: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5396 ]
      // 5b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45717 ]
      // 5b6: lload 2
      // 5b7: lxor
      // 5b8: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: iadd
      // 5be: i2d
      // 5bf: aload 4
      // 5c1: aload 0
      // 5c2: lload 27
      // 5c4: bipush 1
      // 5c5: anewarray 113
      // 5c8: dup_x2
      // 5c9: dup_x2
      // 5ca: pop
      // 5cb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ce: bipush 0
      // 5cf: swap
      // 5d0: aastore
      // 5d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45718 ]
      // 5d4: lload 2
      // 5d5: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5da: i2d
      // 5db: lload 5
      // 5dd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2586 ]
      // 5e0: bipush 3
      // 5e1: anewarray 113
      // 5e4: dup_x2
      // 5e5: dup_x2
      // 5e6: pop
      // 5e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5ea: bipush 2
      // 5eb: swap
      // 5ec: aastore
      // 5ed: dup_x2
      // 5ee: dup_x2
      // 5ef: pop
      // 5f0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5f3: bipush 1
      // 5f4: swap
      // 5f5: aastore
      // 5f6: dup_x2
      // 5f7: dup_x2
      // 5f8: pop
      // 5f9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5fc: bipush 0
      // 5fd: swap
      // 5fe: aastore
      // 5ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45719 ]
      // 602: lload 2
      // 603: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 608: lload 7
      // 60a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45720 ]
      // 60d: lload 2
      // 60e: invokedynamic ã (JJ)Ldev/krypton/2l; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 613: bipush 5
      // 614: anewarray 113
      // 617: dup_x1
      // 618: swap
      // 619: bipush 4
      // 61a: swap
      // 61b: aastore
      // 61c: dup_x2
      // 61d: dup_x2
      // 61e: pop
      // 61f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 622: bipush 3
      // 623: swap
      // 624: aastore
      // 625: dup_x2
      // 626: dup_x2
      // 627: pop
      // 628: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 62b: bipush 2
      // 62c: swap
      // 62d: aastore
      // 62e: dup_x2
      // 62f: dup_x2
      // 630: pop
      // 631: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 634: bipush 1
      // 635: swap
      // 636: aastore
      // 637: dup_x1
      // 638: swap
      // 639: bipush 0
      // 63a: swap
      // 63b: aastore
      // 63c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45721 ]
      // 63f: lload 2
      // 640: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 645: pop2
      // 646: aload 4
      // 648: aload 47
      // 64a: aload 0
      // 64b: lload 17
      // 64d: bipush 1
      // 64e: anewarray 113
      // 651: dup_x2
      // 652: dup_x2
      // 653: pop
      // 654: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 657: bipush 0
      // 658: swap
      // 659: aastore
      // 65a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45722 ]
      // 65d: lload 2
      // 65e: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 663: aload 0
      // 664: lload 25
      // 666: bipush 1
      // 667: anewarray 113
      // 66a: dup_x2
      // 66b: dup_x2
      // 66c: pop
      // 66d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 670: bipush 0
      // 671: swap
      // 672: aastore
      // 673: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45723 ]
      // 676: lload 2
      // 677: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67c: iadd
      // 67d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5397 ]
      // 680: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45724 ]
      // 683: lload 2
      // 684: lxor
      // 685: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68a: isub
      // 68b: i2d
      // 68c: aload 4
      // 68e: aload 47
      // 690: lload 9
      // 692: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2587 ]
      // 695: bipush 3
      // 696: anewarray 113
      // 699: dup_x2
      // 69a: dup_x2
      // 69b: pop
      // 69c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 69f: bipush 2
      // 6a0: swap
      // 6a1: aastore
      // 6a2: dup_x2
      // 6a3: dup_x2
      // 6a4: pop
      // 6a5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6a8: bipush 1
      // 6a9: swap
      // 6aa: aastore
      // 6ab: dup_x1
      // 6ac: swap
      // 6ad: bipush 0
      // 6ae: swap
      // 6af: aastore
      // 6b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45725 ]
      // 6b3: lload 2
      // 6b4: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b9: dsub
      // 6ba: aload 4
      // 6bc: aload 0
      // 6bd: lload 27
      // 6bf: bipush 1
      // 6c0: anewarray 113
      // 6c3: dup_x2
      // 6c4: dup_x2
      // 6c5: pop
      // 6c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c9: bipush 0
      // 6ca: swap
      // 6cb: aastore
      // 6cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45726 ]
      // 6cf: lload 2
      // 6d0: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5398 ]
      // 6d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45727 ]
      // 6db: lload 2
      // 6dc: lxor
      // 6dd: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e2: iadd
      // 6e3: i2d
      // 6e4: lload 29
      // 6e6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2588 ]
      // 6e9: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2589 ]
      // 6ec: bipush 4
      // 6ed: anewarray 113
      // 6f0: dup_x2
      // 6f1: dup_x2
      // 6f2: pop
      // 6f3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6f6: bipush 3
      // 6f7: swap
      // 6f8: aastore
      // 6f9: dup_x2
      // 6fa: dup_x2
      // 6fb: pop
      // 6fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6ff: bipush 2
      // 700: swap
      // 701: aastore
      // 702: dup_x2
      // 703: dup_x2
      // 704: pop
      // 705: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 708: bipush 1
      // 709: swap
      // 70a: aastore
      // 70b: dup_x2
      // 70c: dup_x2
      // 70d: pop
      // 70e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 711: bipush 0
      // 712: swap
      // 713: aastore
      // 714: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45728 ]
      // 717: lload 2
      // 718: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71d: lload 41
      // 71f: dup2_x2
      // 720: pop2
      // 721: aload 0
      // 722: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45729 ]
      // 725: lload 2
      // 726: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2590 ]
      // 72e: bipush 6
      // 730: anewarray 113
      // 733: dup_x2
      // 734: dup_x2
      // 735: pop
      // 736: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 739: bipush 5
      // 73a: swap
      // 73b: aastore
      // 73c: dup_x1
      // 73d: swap
      // 73e: bipush 4
      // 73f: swap
      // 740: aastore
      // 741: dup_x2
      // 742: dup_x2
      // 743: pop
      // 744: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 747: bipush 3
      // 748: swap
      // 749: aastore
      // 74a: dup_x2
      // 74b: dup_x2
      // 74c: pop
      // 74d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 750: bipush 2
      // 751: swap
      // 752: aastore
      // 753: dup_x2
      // 754: dup_x2
      // 755: pop
      // 756: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 759: bipush 1
      // 75a: swap
      // 75b: aastore
      // 75c: dup_x1
      // 75d: swap
      // 75e: bipush 0
      // 75f: swap
      // 760: aastore
      // 761: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45730 ]
      // 764: lload 2
      // 765: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76a: pop2
      // 76b: iload 44
      // 76d: i2f
      // 76e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 858 ]
      // 771: fadd
      // 772: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 859 ]
      // 775: fsub
      // 776: fstore 53
      // 778: ifgt 8b4
      // 77b: aload 4
      // 77d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45731 ]
      // 780: lload 2
      // 781: invokedynamic ã (JJ)Ldev/krypton/2l; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 786: iload 45
      // 788: i2d
      // 789: aload 0
      // 78a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45732 ]
      // 78d: lload 2
      // 78e: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 793: dadd
      // 794: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2591 ]
      // 797: dsub
      // 798: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2592 ]
      // 79b: dsub
      // 79c: d2f
      // 79d: f2d
      // 79e: fload 53
      // 7a0: f2d
      // 7a1: iload 45
      // 7a3: i2d
      // 7a4: aload 0
      // 7a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45733 ]
      // 7a8: lload 2
      // 7a9: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ae: dadd
      // 7af: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2593 ]
      // 7b2: dsub
      // 7b3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2594 ]
      // 7b6: dadd
      // 7b7: d2f
      // 7b8: f2d
      // 7b9: fload 53
      // 7bb: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 860 ]
      // 7be: fadd
      // 7bf: f2d
      // 7c0: lload 33
      // 7c2: dup2_x2
      // 7c3: pop2
      // 7c4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2595 ]
      // 7c7: bipush 7
      // 7c9: anewarray 113
      // 7cc: dup_x2
      // 7cd: dup_x2
      // 7ce: pop
      // 7cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7d2: bipush 6
      // 7d4: swap
      // 7d5: aastore
      // 7d6: dup_x2
      // 7d7: dup_x2
      // 7d8: pop
      // 7d9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7dc: bipush 5
      // 7dd: swap
      // 7de: aastore
      // 7df: dup_x2
      // 7e0: dup_x2
      // 7e1: pop
      // 7e2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 7e5: bipush 4
      // 7e6: swap
      // 7e7: aastore
      // 7e8: dup_x2
      // 7e9: dup_x2
      // 7ea: pop
      // 7eb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7ee: bipush 3
      // 7ef: swap
      // 7f0: aastore
      // 7f1: dup_x2
      // 7f2: dup_x2
      // 7f3: pop
      // 7f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 7f7: bipush 2
      // 7f8: swap
      // 7f9: aastore
      // 7fa: dup_x2
      // 7fb: dup_x2
      // 7fc: pop
      // 7fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 800: bipush 1
      // 801: swap
      // 802: aastore
      // 803: dup_x1
      // 804: swap
      // 805: bipush 0
      // 806: swap
      // 807: aastore
      // 808: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45734 ]
      // 80b: lload 2
      // 80c: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 811: aload 4
      // 813: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45735 ]
      // 816: lload 2
      // 817: invokedynamic ã (JJ)Ldev/krypton/2l; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81c: iload 45
      // 81e: i2d
      // 81f: aload 0
      // 820: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45736 ]
      // 823: lload 2
      // 824: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 829: dadd
      // 82a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2596 ]
      // 82d: dsub
      // 82e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2597 ]
      // 831: dsub
      // 832: d2f
      // 833: f2d
      // 834: fload 53
      // 836: f2d
      // 837: iload 45
      // 839: i2d
      // 83a: aload 0
      // 83b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45737 ]
      // 83e: lload 2
      // 83f: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 844: dadd
      // 845: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2598 ]
      // 848: dsub
      // 849: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2599 ]
      // 84c: dadd
      // 84d: d2f
      // 84e: f2d
      // 84f: fload 53
      // 851: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 861 ]
      // 854: fadd
      // 855: f2d
      // 856: lload 33
      // 858: dup2_x2
      // 859: pop2
      // 85a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2600 ]
      // 85d: bipush 7
      // 85f: anewarray 113
      // 862: dup_x2
      // 863: dup_x2
      // 864: pop
      // 865: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 868: bipush 6
      // 86a: swap
      // 86b: aastore
      // 86c: dup_x2
      // 86d: dup_x2
      // 86e: pop
      // 86f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 872: bipush 5
      // 873: swap
      // 874: aastore
      // 875: dup_x2
      // 876: dup_x2
      // 877: pop
      // 878: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 87b: bipush 4
      // 87c: swap
      // 87d: aastore
      // 87e: dup_x2
      // 87f: dup_x2
      // 880: pop
      // 881: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 884: bipush 3
      // 885: swap
      // 886: aastore
      // 887: dup_x2
      // 888: dup_x2
      // 889: pop
      // 88a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 88d: bipush 2
      // 88e: swap
      // 88f: aastore
      // 890: dup_x2
      // 891: dup_x2
      // 892: pop
      // 893: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 896: bipush 1
      // 897: swap
      // 898: aastore
      // 899: dup_x1
      // 89a: swap
      // 89b: bipush 0
      // 89c: swap
      // 89d: aastore
      // 89e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45738 ]
      // 8a1: lload 2
      // 8a2: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a7: invokestatic dev/krypton/0Z.5 ()[Ljava/lang/String;
      // 8aa: ifnonnull 8bb
      // 8ad: bipush 4
      // 8ae: anewarray 514
      // 8b1: invokestatic dev/krypton/38.1 ([Ljava/lang/String;)V
      // 8b4: goto 8bb
      // 8b7: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 8ba: athrow
      // 8bb: return
   }

   private String _/* $VF was: 2*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/8H.a J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45739 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45740 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45741 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45742 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45743 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45744 ]
      // 031: land
      // 032: lstore 8
      // 034: pop2
      // 035: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 038: astore 10
      // 03a: aload 0
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45745 ]
      // 03e: lload 2
      // 03f: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: lload 8
      // 046: bipush 1
      // 047: anewarray 113
      // 04a: dup_x2
      // 04b: dup_x2
      // 04c: pop
      // 04d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 050: bipush 0
      // 051: swap
      // 052: aastore
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45746 ]
      // 056: lload 2
      // 057: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: dstore 11
      // 05e: aload 10
      // 060: aload 0
      // 061: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45747 ]
      // 064: lload 2
      // 065: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: lload 6
      // 06c: bipush 1
      // 06d: anewarray 113
      // 070: dup_x2
      // 071: dup_x2
      // 072: pop
      // 073: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45748 ]
      // 07c: lload 2
      // 07d: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: dstore 13
      // 084: ifnull 0d4
      // 087: dload 11
      // 089: aload 0
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45749 ]
      // 08d: lload 2
      // 08e: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: dcmpl
      // 094: ifne 0b5
      // 097: goto 09e
      // 09a: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 09d: athrow
      // 09e: dload 13
      // 0a0: aload 0
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45750 ]
      // 0a4: lload 2
      // 0a5: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: dcmpl
      // 0ab: ifeq 187
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: dload 11
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45751 ]
      // 0bb: lload 2
      // 0bc: invokedynamic G (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: aload 0
      // 0c2: dload 13
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45752 ]
      // 0c7: lload 2
      // 0c8: invokedynamic G (Ljava/lang/Object;DJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: dload 11
      // 0d7: dload 13
      // 0d9: dcmpl
      // 0da: ifne 108
      // 0dd: aload 0
      // 0de: lload 4
      // 0e0: dload 11
      // 0e2: bipush 2
      // 0e3: anewarray 113
      // 0e6: dup_x2
      // 0e7: dup_x2
      // 0e8: pop
      // 0e9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ec: bipush 1
      // 0ed: swap
      // 0ee: aastore
      // 0ef: dup_x2
      // 0f0: dup_x2
      // 0f1: pop
      // 0f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0f5: bipush 0
      // 0f6: swap
      // 0f7: aastore
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45753 ]
      // 0fb: lload 2
      // 0fc: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: goto 17e
      // 104: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 107: athrow
      // 108: new java/lang/StringBuilder
      // 10b: dup
      // 10c: invokespecial java/lang/StringBuilder.<init> ()V
      // 10f: aload 0
      // 110: lload 4
      // 112: dload 11
      // 114: bipush 2
      // 115: anewarray 113
      // 118: dup_x2
      // 119: dup_x2
      // 11a: pop
      // 11b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11e: bipush 1
      // 11f: swap
      // 120: aastore
      // 121: dup_x2
      // 122: dup_x2
      // 123: pop
      // 124: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 127: bipush 0
      // 128: swap
      // 129: aastore
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45754 ]
      // 12d: lload 2
      // 12e: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45755 ]
      // 136: lload 2
      // 137: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: getstatic dev/krypton/8H.d Ljava/lang/String;
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45756 ]
      // 142: lload 2
      // 143: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 0
      // 149: lload 4
      // 14b: dload 13
      // 14d: bipush 2
      // 14e: anewarray 113
      // 151: dup_x2
      // 152: dup_x2
      // 153: pop
      // 154: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 157: bipush 1
      // 158: swap
      // 159: aastore
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: pop
      // 15d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 160: bipush 0
      // 161: swap
      // 162: aastore
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45757 ]
      // 166: lload 2
      // 167: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45758 ]
      // 16f: lload 2
      // 170: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45759 ]
      // 178: lload 2
      // 179: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45760 ]
      // 181: lload 2
      // 182: invokedynamic G (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: aload 0
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45761 ]
      // 18b: lload 2
      // 18c: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: areturn
   }

   private String _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",45762>()) & (long)Constants.cl<"c",45763>();
      long var8 = (var2 ^ (long)Constants.cl<"c",45764>()) & (long)Constants.cl<"c",45765>();
      double var10001 = c<"À">(c<"h">(this, (long)Constants.cl<"c",45766>(), var2), new Object[]{var6}, (long)Constants.cl<"c",45767>(), var2);
      Object[] var10004 = new Object[]{null, null, var8};
      var10004[1] = var10001;
      var10004[0] = var4;
      return c<"É">(var10004, (long)Constants.cl<"c",45768>(), var2);
   }

   @Override
   public void _/* $VF was: 2*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast net/minecraft/class_11909
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Boolean
      // 00e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 011: istore 3
      // 012: dup
      // 013: bipush 0
      // 014: aaload
      // 015: checkcast java/lang/Long
      // 018: invokevirtual java/lang/Long.longValue ()J
      // 01b: lstore 4
      // 01d: pop
      // 01e: lload 4
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45769 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45770 ]
      // 028: land
      // 029: lstore 6
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45771 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45772 ]
      // 033: land
      // 034: lstore 8
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45773 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45774 ]
      // 03e: land
      // 03f: lstore 10
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45775 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45776 ]
      // 049: land
      // 04a: lstore 12
      // 04c: dup2
      // 04d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45777 ]
      // 050: lxor
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45778 ]
      // 054: land
      // 055: lstore 14
      // 057: dup2
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45779 ]
      // 05b: lxor
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45780 ]
      // 05f: land
      // 060: lstore 16
      // 062: dup2
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45781 ]
      // 066: lxor
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45782 ]
      // 06a: land
      // 06b: lstore 18
      // 06d: pop2
      // 06e: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 071: astore 20
      // 073: aload 2
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45783 ]
      // 077: lload 4
      // 079: invokedynamic À (Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: aload 20
      // 080: ifnull 0ed
      // 083: ifne 4cb
      // 086: goto 08d
      // 089: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08c: athrow
      // 08d: aload 0
      // 08e: aload 20
      // 090: lload 4
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45784 ]
      // 095: lcmp
      // 096: ifgt 4ea
      // 099: ifnull 4cc
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: aload 2
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45785 ]
      // 0a7: lload 4
      // 0a9: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: lload 6
      // 0b0: dup2_x2
      // 0b1: pop2
      // 0b2: aload 2
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45786 ]
      // 0b6: lload 4
      // 0b8: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: bipush 3
      // 0be: anewarray 113
      // 0c1: dup_x2
      // 0c2: dup_x2
      // 0c3: pop
      // 0c4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c7: bipush 2
      // 0c8: swap
      // 0c9: aastore
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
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
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45787 ]
      // 0df: lload 4
      // 0e1: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: goto 0ed
      // 0e9: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ec: athrow
      // 0ed: ifeq 4cb
      // 0f0: aload 0
      // 0f1: aload 2
      // 0f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45788 ]
      // 0f5: lload 4
      // 0f7: lcmp
      // 0f8: ifle 1af
      // 0fb: aload 20
      // 0fd: ifnull 1af
      // 100: goto 107
      // 103: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 106: athrow
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45789 ]
      // 10a: lload 4
      // 10c: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: aload 2
      // 112: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45790 ]
      // 115: lload 4
      // 117: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: lload 18
      // 11e: bipush 3
      // 11f: anewarray 113
      // 122: dup_x2
      // 123: dup_x2
      // 124: pop
      // 125: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 128: bipush 2
      // 129: swap
      // 12a: aastore
      // 12b: dup_x2
      // 12c: dup_x2
      // 12d: pop
      // 12e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 131: bipush 1
      // 132: swap
      // 133: aastore
      // 134: dup_x2
      // 135: dup_x2
      // 136: pop
      // 137: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 13a: bipush 0
      // 13b: swap
      // 13c: aastore
      // 13d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45791 ]
      // 140: lload 4
      // 142: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ifeq 1a6
      // 14a: goto 151
      // 14d: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 150: athrow
      // 151: aload 0
      // 152: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5399 ]
      // 155: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45792 ]
      // 158: lload 4
      // 15a: lxor
      // 15b: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45793 ]
      // 163: lload 4
      // 165: invokedynamic G (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 20
      // 16c: aload 0
      // 16d: aload 2
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45794 ]
      // 171: lload 4
      // 173: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: lload 14
      // 17a: dup2_x2
      // 17b: pop2
      // 17c: bipush 2
      // 17d: anewarray 113
      // 180: dup_x2
      // 181: dup_x2
      // 182: pop
      // 183: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 186: bipush 1
      // 187: swap
      // 188: aastore
      // 189: dup_x2
      // 18a: dup_x2
      // 18b: pop
      // 18c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 18f: bipush 0
      // 190: swap
      // 191: aastore
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45795 ]
      // 195: lload 4
      // 197: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: ifnonnull 4cb
      // 19f: goto 1a6
      // 1a2: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1a5: athrow
      // 1a6: aload 0
      // 1a7: aload 2
      // 1a8: goto 1af
      // 1ab: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1ae: athrow
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45796 ]
      // 1b2: lload 4
      // 1b4: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: aload 2
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45797 ]
      // 1bd: lload 4
      // 1bf: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: lload 16
      // 1c6: dup2_x2
      // 1c7: pop2
      // 1c8: bipush 3
      // 1c9: anewarray 113
      // 1cc: dup_x2
      // 1cd: dup_x2
      // 1ce: pop
      // 1cf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d2: bipush 2
      // 1d3: swap
      // 1d4: aastore
      // 1d5: dup_x2
      // 1d6: dup_x2
      // 1d7: pop
      // 1d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1db: bipush 1
      // 1dc: swap
      // 1dd: aastore
      // 1de: dup_x2
      // 1df: dup_x2
      // 1e0: pop
      // 1e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e4: bipush 0
      // 1e5: swap
      // 1e6: aastore
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45798 ]
      // 1ea: lload 4
      // 1ec: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45799 ]
      // 1f4: lload 4
      // 1f6: lcmp
      // 1f7: iflt 2ad
      // 1fa: aload 20
      // 1fc: ifnull 2ad
      // 1ff: ifeq 25e
      // 202: goto 209
      // 205: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 208: athrow
      // 209: aload 0
      // 20a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5400 ]
      // 20d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45800 ]
      // 210: lload 4
      // 212: lxor
      // 213: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45801 ]
      // 21b: lload 4
      // 21d: invokedynamic G (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: aload 20
      // 224: aload 0
      // 225: aload 2
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45802 ]
      // 229: lload 4
      // 22b: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: lload 8
      // 232: dup2_x2
      // 233: pop2
      // 234: bipush 2
      // 235: anewarray 113
      // 238: dup_x2
      // 239: dup_x2
      // 23a: pop
      // 23b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 23e: bipush 1
      // 23f: swap
      // 240: aastore
      // 241: dup_x2
      // 242: dup_x2
      // 243: pop
      // 244: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 247: bipush 0
      // 248: swap
      // 249: aastore
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45803 ]
      // 24d: lload 4
      // 24f: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ifnonnull 4cb
      // 257: goto 25e
      // 25a: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 25d: athrow
      // 25e: aload 2
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45804 ]
      // 262: lload 4
      // 264: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: aload 0
      // 26a: lload 4
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45805 ]
      // 26f: lcmp
      // 270: ifge 318
      // 273: aload 20
      // 275: ifnull 318
      // 278: goto 27f
      // 27b: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27e: athrow
      // 27f: lload 10
      // 281: bipush 1
      // 282: anewarray 113
      // 285: dup_x2
      // 286: dup_x2
      // 287: pop
      // 288: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 28b: bipush 0
      // 28c: swap
      // 28d: aastore
      // 28e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45806 ]
      // 291: lload 4
      // 293: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: i2d
      // 299: aload 0
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45807 ]
      // 29d: lload 4
      // 29f: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: dadd
      // 2a5: dcmpg
      // 2a6: goto 2ad
      // 2a9: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2ac: athrow
      // 2ad: ifge 305
      // 2b0: aload 0
      // 2b1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5401 ]
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45808 ]
      // 2b7: lload 4
      // 2b9: lxor
      // 2ba: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45809 ]
      // 2c2: lload 4
      // 2c4: invokedynamic G (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: aload 20
      // 2cb: aload 0
      // 2cc: aload 2
      // 2cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45810 ]
      // 2d0: lload 4
      // 2d2: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: lload 14
      // 2d9: dup2_x2
      // 2da: pop2
      // 2db: bipush 2
      // 2dc: anewarray 113
      // 2df: dup_x2
      // 2e0: dup_x2
      // 2e1: pop
      // 2e2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2e5: bipush 1
      // 2e6: swap
      // 2e7: aastore
      // 2e8: dup_x2
      // 2e9: dup_x2
      // 2ea: pop
      // 2eb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ee: bipush 0
      // 2ef: swap
      // 2f0: aastore
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45811 ]
      // 2f4: lload 4
      // 2f6: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: ifnonnull 4cb
      // 2fe: goto 305
      // 301: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 304: athrow
      // 305: aload 2
      // 306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45812 ]
      // 309: lload 4
      // 30b: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: aload 0
      // 311: goto 318
      // 314: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 317: athrow
      // 318: lload 10
      // 31a: bipush 1
      // 31b: anewarray 113
      // 31e: dup_x2
      // 31f: dup_x2
      // 320: pop
      // 321: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 324: bipush 0
      // 325: swap
      // 326: aastore
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45813 ]
      // 32a: lload 4
      // 32c: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: i2d
      // 332: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45814 ]
      // 335: lload 4
      // 337: lcmp
      // 338: iflt 422
      // 33b: aload 0
      // 33c: aload 20
      // 33e: ifnull 40b
      // 341: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45815 ]
      // 344: lload 4
      // 346: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45816 ]
      // 349: lcmp
      // 34a: ifge 3df
      // 34d: lload 4
      // 34f: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: dadd
      // 355: dcmpl
      // 356: ifle 3b5
      // 359: goto 360
      // 35c: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35f: athrow
      // 360: aload 0
      // 361: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5402 ]
      // 364: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45817 ]
      // 367: lload 4
      // 369: lxor
      // 36a: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45818 ]
      // 372: lload 4
      // 374: invokedynamic G (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: aload 20
      // 37b: aload 0
      // 37c: aload 2
      // 37d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45819 ]
      // 380: lload 4
      // 382: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: lload 8
      // 389: dup2_x2
      // 38a: pop2
      // 38b: bipush 2
      // 38c: anewarray 113
      // 38f: dup_x2
      // 390: dup_x2
      // 391: pop
      // 392: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 395: bipush 1
      // 396: swap
      // 397: aastore
      // 398: dup_x2
      // 399: dup_x2
      // 39a: pop
      // 39b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 39e: bipush 0
      // 39f: swap
      // 3a0: aastore
      // 3a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45820 ]
      // 3a4: lload 4
      // 3a6: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: ifnonnull 4cb
      // 3ae: goto 3b5
      // 3b1: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b4: athrow
      // 3b5: aload 2
      // 3b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45821 ]
      // 3b9: lload 4
      // 3bb: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: aload 0
      // 3c1: lload 10
      // 3c3: bipush 1
      // 3c4: anewarray 113
      // 3c7: dup_x2
      // 3c8: dup_x2
      // 3c9: pop
      // 3ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3cd: bipush 0
      // 3ce: swap
      // 3cf: aastore
      // 3d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45822 ]
      // 3d3: lload 4
      // 3d5: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: i2d
      // 3db: aload 0
      // 3dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45823 ]
      // 3df: lload 4
      // 3e1: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: dadd
      // 3e7: dsub
      // 3e8: aload 0
      // 3e9: lload 10
      // 3eb: bipush 1
      // 3ec: anewarray 113
      // 3ef: dup_x2
      // 3f0: dup_x2
      // 3f1: pop
      // 3f2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f5: bipush 0
      // 3f6: swap
      // 3f7: aastore
      // 3f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45824 ]
      // 3fb: lload 4
      // 3fd: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: i2d
      // 403: aload 0
      // 404: goto 40b
      // 407: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 40a: athrow
      // 40b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45825 ]
      // 40e: lload 4
      // 410: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: dadd
      // 416: aload 2
      // 417: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45826 ]
      // 41a: lload 4
      // 41c: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: dsub
      // 422: dcmpg
      // 423: ifge 47b
      // 426: aload 0
      // 427: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5403 ]
      // 42a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45827 ]
      // 42d: lload 4
      // 42f: lxor
      // 430: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45828 ]
      // 438: lload 4
      // 43a: invokedynamic G (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: aload 20
      // 441: aload 0
      // 442: aload 2
      // 443: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45829 ]
      // 446: lload 4
      // 448: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: lload 14
      // 44f: dup2_x2
      // 450: pop2
      // 451: bipush 2
      // 452: anewarray 113
      // 455: dup_x2
      // 456: dup_x2
      // 457: pop
      // 458: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 45b: bipush 1
      // 45c: swap
      // 45d: aastore
      // 45e: dup_x2
      // 45f: dup_x2
      // 460: pop
      // 461: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 464: bipush 0
      // 465: swap
      // 466: aastore
      // 467: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45830 ]
      // 46a: lload 4
      // 46c: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 471: ifnonnull 4cb
      // 474: goto 47b
      // 477: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 47a: athrow
      // 47b: aload 0
      // 47c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5404 ]
      // 47f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45831 ]
      // 482: lload 4
      // 484: lxor
      // 485: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45832 ]
      // 48d: lload 4
      // 48f: invokedynamic G (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: aload 0
      // 495: aload 2
      // 496: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45833 ]
      // 499: lload 4
      // 49b: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a0: lload 8
      // 4a2: dup2_x2
      // 4a3: pop2
      // 4a4: bipush 2
      // 4a5: anewarray 113
      // 4a8: dup_x2
      // 4a9: dup_x2
      // 4aa: pop
      // 4ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4ae: bipush 1
      // 4af: swap
      // 4b0: aastore
      // 4b1: dup_x2
      // 4b2: dup_x2
      // 4b3: pop
      // 4b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4b7: bipush 0
      // 4b8: swap
      // 4b9: aastore
      // 4ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45834 ]
      // 4bd: lload 4
      // 4bf: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: goto 4cb
      // 4c7: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4ca: athrow
      // 4cb: aload 0
      // 4cc: lload 12
      // 4ce: aload 2
      // 4cf: iload 3
      // 4d0: bipush 3
      // 4d1: anewarray 113
      // 4d4: dup_x1
      // 4d5: swap
      // 4d6: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4d9: bipush 2
      // 4da: swap
      // 4db: aastore
      // 4dc: dup_x1
      // 4dd: swap
      // 4de: bipush 1
      // 4df: swap
      // 4e0: aastore
      // 4e1: dup_x2
      // 4e2: dup_x2
      // 4e3: pop
      // 4e4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4e7: bipush 0
      // 4e8: swap
      // 4e9: aastore
      // 4ea: invokespecial dev/krypton/0L.2 ([Ljava/lang/Object;)V
      // 4ed: return
   }

   @Override
   public void _L/* $VF was: 6L*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_11908
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: lload 2
      // 015: dup2
      // 016: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45835 ]
      // 019: lxor
      // 01a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45836 ]
      // 01d: land
      // 01e: lstore 5
      // 020: dup2
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45837 ]
      // 024: lxor
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45838 ]
      // 028: land
      // 029: lstore 7
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45839 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45840 ]
      // 033: land
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45841 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45842 ]
      // 03e: land
      // 03f: lstore 11
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45843 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45844 ]
      // 049: land
      // 04a: lstore 13
      // 04c: pop2
      // 04d: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 050: astore 15
      // 052: aload 0
      // 053: aload 15
      // 055: ifnull 12f
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45845 ]
      // 05b: lload 2
      // 05c: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ifeq 12e
      // 064: goto 06b
      // 067: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06a: athrow
      // 06b: aload 4
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45846 ]
      // 070: lload 2
      // 071: invokedynamic À (Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 5405 ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45847 ]
      // 07c: lload 2
      // 07d: lxor
      // 07e: invokedynamic u (IJ)I bsm=dev/krypton/8H.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: if_icmpne 12e
      // 086: goto 08d
      // 089: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 08c: athrow
      // 08d: aload 0
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45848 ]
      // 091: lload 2
      // 092: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: aload 0
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45849 ]
      // 09b: lload 2
      // 09c: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: lload 9
      // 0a3: bipush 1
      // 0a4: anewarray 113
      // 0a7: dup_x2
      // 0a8: dup_x2
      // 0a9: pop
      // 0aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ad: bipush 0
      // 0ae: swap
      // 0af: aastore
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45850 ]
      // 0b3: lload 2
      // 0b4: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: lload 5
      // 0bb: bipush 2
      // 0bc: anewarray 113
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 1
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x2
      // 0c9: dup_x2
      // 0ca: pop
      // 0cb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ce: bipush 0
      // 0cf: swap
      // 0d0: aastore
      // 0d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45851 ]
      // 0d4: lload 2
      // 0d5: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 0
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45852 ]
      // 0de: lload 2
      // 0df: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: aload 0
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45853 ]
      // 0e8: lload 2
      // 0e9: invokedynamic h (Ljava/lang/Object;JJ)Ldev/krypton/4Y; bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: lload 11
      // 0f0: bipush 1
      // 0f1: anewarray 113
      // 0f4: dup_x2
      // 0f5: dup_x2
      // 0f6: pop
      // 0f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0fa: bipush 0
      // 0fb: swap
      // 0fc: aastore
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45854 ]
      // 100: lload 2
      // 101: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: lload 7
      // 108: bipush 2
      // 109: anewarray 113
      // 10c: dup_x2
      // 10d: dup_x2
      // 10e: pop
      // 10f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 112: bipush 1
      // 113: swap
      // 114: aastore
      // 115: dup_x2
      // 116: dup_x2
      // 117: pop
      // 118: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11b: bipush 0
      // 11c: swap
      // 11d: aastore
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45855 ]
      // 121: lload 2
      // 122: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: goto 12e
      // 12a: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: aload 0
      // 12f: lload 13
      // 131: aload 4
      // 133: bipush 2
      // 134: anewarray 113
      // 137: dup_x1
      // 138: swap
      // 139: bipush 1
      // 13a: swap
      // 13b: aastore
      // 13c: dup_x2
      // 13d: dup_x2
      // 13e: pop
      // 13f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 142: bipush 0
      // 143: swap
      // 144: aastore
      // 145: invokespecial dev/krypton/0L.6L ([Ljava/lang/Object;)V
      // 148: return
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
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 2
      // 00b: dup
      // 00c: bipush 1
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 4
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 6
      // 021: pop
      // 022: getstatic dev/krypton/8H.a J
      // 025: lload 6
      // 027: lxor
      // 028: lstore 6
      // 02a: lload 6
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45856 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45857 ]
      // 034: land
      // 035: lstore 8
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45858 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45859 ]
      // 03f: land
      // 040: lstore 10
      // 042: pop2
      // 043: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 046: astore 12
      // 048: aload 0
      // 049: lload 8
      // 04b: dload 2
      // 04c: dload 4
      // 04e: bipush 3
      // 04f: anewarray 113
      // 052: dup_x2
      // 053: dup_x2
      // 054: pop
      // 055: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 058: bipush 2
      // 059: swap
      // 05a: aastore
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 061: bipush 1
      // 062: swap
      // 063: aastore
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45860 ]
      // 070: lload 6
      // 072: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: aload 12
      // 079: ifnull 0cf
      // 07c: ifeq 119
      // 07f: goto 086
      // 082: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 085: athrow
      // 086: dload 2
      // 087: aload 0
      // 088: lload 10
      // 08a: bipush 1
      // 08b: anewarray 113
      // 08e: dup_x2
      // 08f: dup_x2
      // 090: pop
      // 091: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 094: bipush 0
      // 095: swap
      // 096: aastore
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45861 ]
      // 09a: lload 6
      // 09c: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: i2d
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45862 ]
      // 0a5: lload 6
      // 0a7: lcmp
      // 0a8: iflt 105
      // 0ab: aload 0
      // 0ac: aload 12
      // 0ae: ifnull 0f6
      // 0b1: goto 0b8
      // 0b4: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b7: athrow
      // 0b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45863 ]
      // 0bb: lload 6
      // 0bd: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: dadd
      // 0c3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2601 ]
      // 0c6: dsub
      // 0c7: dcmpl
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: ifle 119
      // 0d2: dload 2
      // 0d3: aload 0
      // 0d4: lload 10
      // 0d6: bipush 1
      // 0d7: anewarray 113
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45864 ]
      // 0e6: lload 6
      // 0e8: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: i2d
      // 0ee: aload 0
      // 0ef: goto 0f6
      // 0f2: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f5: athrow
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45865 ]
      // 0f9: lload 6
      // 0fb: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: dadd
      // 101: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2602 ]
      // 104: dadd
      // 105: dcmpg
      // 106: aload 12
      // 108: ifnull 116
      // 10b: ifge 119
      // 10e: goto 115
      // 111: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: bipush 1
      // 116: goto 11a
      // 119: bipush 0
      // 11a: ireturn
   }

   public boolean _/* $VF was: 4*/(Object[] param1) {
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
      // 016: dup
      // 017: bipush 2
      // 018: aaload
      // 019: checkcast java/lang/Double
      // 01c: invokevirtual java/lang/Double.doubleValue ()D
      // 01f: dstore 6
      // 021: pop
      // 022: getstatic dev/krypton/8H.a J
      // 025: lload 4
      // 027: lxor
      // 028: lstore 4
      // 02a: lload 4
      // 02c: dup2
      // 02d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45866 ]
      // 030: lxor
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45867 ]
      // 034: land
      // 035: lstore 8
      // 037: dup2
      // 038: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45868 ]
      // 03b: lxor
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45869 ]
      // 03f: land
      // 040: lstore 10
      // 042: pop2
      // 043: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 046: astore 12
      // 048: aload 0
      // 049: lload 8
      // 04b: dload 2
      // 04c: dload 6
      // 04e: bipush 3
      // 04f: anewarray 113
      // 052: dup_x2
      // 053: dup_x2
      // 054: pop
      // 055: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 058: bipush 2
      // 059: swap
      // 05a: aastore
      // 05b: dup_x2
      // 05c: dup_x2
      // 05d: pop
      // 05e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 061: bipush 1
      // 062: swap
      // 063: aastore
      // 064: dup_x2
      // 065: dup_x2
      // 066: pop
      // 067: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06a: bipush 0
      // 06b: swap
      // 06c: aastore
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45870 ]
      // 070: lload 4
      // 072: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: aload 12
      // 079: ifnull 0cf
      // 07c: ifeq 119
      // 07f: goto 086
      // 082: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 085: athrow
      // 086: dload 2
      // 087: aload 0
      // 088: lload 10
      // 08a: bipush 1
      // 08b: anewarray 113
      // 08e: dup_x2
      // 08f: dup_x2
      // 090: pop
      // 091: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 094: bipush 0
      // 095: swap
      // 096: aastore
      // 097: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45871 ]
      // 09a: lload 4
      // 09c: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: i2d
      // 0a2: lload 4
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45872 ]
      // 0a7: lcmp
      // 0a8: ifgt 105
      // 0ab: aload 0
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45873 ]
      // 0af: lload 4
      // 0b1: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: dadd
      // 0b7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2603 ]
      // 0ba: aload 12
      // 0bc: ifnull 104
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c5: athrow
      // 0c6: dsub
      // 0c7: dcmpl
      // 0c8: goto 0cf
      // 0cb: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ce: athrow
      // 0cf: ifle 119
      // 0d2: dload 2
      // 0d3: aload 0
      // 0d4: lload 10
      // 0d6: bipush 1
      // 0d7: anewarray 113
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e0: bipush 0
      // 0e1: swap
      // 0e2: aastore
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45874 ]
      // 0e6: lload 4
      // 0e8: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: i2d
      // 0ee: aload 0
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45875 ]
      // 0f2: lload 4
      // 0f4: invokedynamic h (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: dadd
      // 0fa: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2604 ]
      // 0fd: goto 104
      // 100: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 103: athrow
      // 104: dadd
      // 105: dcmpg
      // 106: aload 12
      // 108: ifnull 116
      // 10b: ifge 119
      // 10e: goto 115
      // 111: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 114: athrow
      // 115: bipush 1
      // 116: goto 11a
      // 119: bipush 0
      // 11a: ireturn
   }

   @Override
   public void _/* $VF was: 4*/(Object[] var1) {
      long var2 = (Long)var1[0];
      class_11909 var4 = (class_11909)var1[1];
      long var5 = (var2 ^ (long)Constants.cl<"c",45876>()) & (long)Constants.cl<"c",45877>();

      try {
         if (c<"À">(var4, (long)Constants.cl<"c",45878>(), var2) == 0) {
            c<"G">(this, (boolean)a<"u">((int)Constants.ci<"c",5406>(), (long)Constants.cl<"c",45879>() ^ var2), (long)Constants.cl<"c",45880>(), var2);
            c<"G">(this, (boolean)a<"u">((int)Constants.ci<"c",5407>(), (long)Constants.cl<"c",45881>() ^ var2), (long)Constants.cl<"c",45882>(), var2);
         }
      } catch (2Q var7) {
         throw a(var7);
      }

      super.4(new Object[]{var5, var4});
   }

   @Override
   public void _/* $VF was: 6*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_11909
      // 007: astore 2
      // 008: dup
      // 009: bipush 1
      // 00a: aaload
      // 00b: checkcast java/lang/Double
      // 00e: invokevirtual java/lang/Double.doubleValue ()D
      // 011: dstore 3
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Double
      // 018: invokevirtual java/lang/Double.doubleValue ()D
      // 01b: dstore 5
      // 01d: dup
      // 01e: bipush 3
      // 01f: aaload
      // 020: checkcast java/lang/Long
      // 023: invokevirtual java/lang/Long.longValue ()J
      // 026: lstore 7
      // 028: pop
      // 029: lload 7
      // 02b: dup2
      // 02c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45883 ]
      // 02f: lxor
      // 030: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45884 ]
      // 033: land
      // 034: lstore 9
      // 036: dup2
      // 037: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45885 ]
      // 03a: lxor
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45886 ]
      // 03e: land
      // 03f: lstore 11
      // 041: dup2
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45887 ]
      // 045: lxor
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45888 ]
      // 049: land
      // 04a: lstore 13
      // 04c: pop2
      // 04d: invokestatic dev/krypton/38.9 ()[Ljava/lang/String;
      // 050: astore 15
      // 052: aload 0
      // 053: aload 15
      // 055: ifnull 0a4
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45889 ]
      // 05b: lload 7
      // 05d: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ifeq 0a3
      // 065: goto 06c
      // 068: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 06b: athrow
      // 06c: aload 0
      // 06d: aload 2
      // 06e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45890 ]
      // 071: lload 7
      // 073: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: lload 13
      // 07a: dup2_x2
      // 07b: pop2
      // 07c: bipush 2
      // 07d: anewarray 113
      // 080: dup_x2
      // 081: dup_x2
      // 082: pop
      // 083: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 086: bipush 1
      // 087: swap
      // 088: aastore
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45891 ]
      // 095: lload 7
      // 097: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: goto 0a3
      // 09f: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a2: athrow
      // 0a3: aload 0
      // 0a4: aload 15
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45892 ]
      // 0a9: lload 7
      // 0ab: lcmp
      // 0ac: iflt 128
      // 0af: ifnull 0fe
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45893 ]
      // 0b5: lload 7
      // 0b7: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ifeq 0fd
      // 0bf: goto 0c6
      // 0c2: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: aload 2
      // 0c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45894 ]
      // 0cb: lload 7
      // 0cd: invokedynamic À (Ljava/lang/Object;JJ)D bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: lload 9
      // 0d4: dup2_x2
      // 0d5: pop2
      // 0d6: bipush 2
      // 0d7: anewarray 113
      // 0da: dup_x2
      // 0db: dup_x2
      // 0dc: pop
      // 0dd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e0: bipush 1
      // 0e1: swap
      // 0e2: aastore
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 45895 ]
      // 0ef: lload 7
      // 0f1: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/8H.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: goto 0fd
      // 0f9: invokestatic dev/krypton/8H.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fc: athrow
      // 0fd: aload 0
      // 0fe: aload 2
      // 0ff: dload 3
      // 100: dload 5
      // 102: lload 11
      // 104: bipush 4
      // 105: anewarray 113
      // 108: dup_x2
      // 109: dup_x2
      // 10a: pop
      // 10b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 10e: bipush 3
      // 10f: swap
      // 110: aastore
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 117: bipush 2
      // 118: swap
      // 119: aastore
      // 11a: dup_x2
      // 11b: dup_x2
      // 11c: pop
      // 11d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 120: bipush 1
      // 121: swap
      // 122: aastore
      // 123: dup_x1
      // 124: swap
      // 125: bipush 0
      // 126: swap
      // 127: aastore
      // 128: invokespecial dev/krypton/0L.6 ([Ljava/lang/Object;)V
      // 12b: return
   }

   private void _7/* $VF was: 37*/(Object[] var1) {
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",45896>()) & (long)Constants.cl<"c",45897>();
      long var8 = (var2 ^ (long)Constants.cl<"c",45898>()) & (long)Constants.cl<"c",45899>();
      long var10 = (var2 ^ (long)Constants.cl<"c",45900>()) & (long)Constants.cl<"c",45901>();
      long var12 = (var2 ^ (long)Constants.cl<"c",45902>()) & (long)Constants.cl<"c",45903>();
      long var14 = (var2 ^ (long)Constants.cl<"c",45904>()) & (long)Constants.cl<"c",45905>();
      long var16 = (var2 ^ (long)Constants.cl<"c",45906>()) & (long)Constants.cl<"c",45907>();
      long var18 = (var2 ^ (long)Constants.cl<"c",45908>()) & (long)Constants.cl<"c",45909>();
      long var20 = (var2 ^ (long)Constants.cl<"c",45910>()) & (long)Constants.cl<"c",45911>();
      double var22 = var4
         - (
            c<"À">(this, new Object[]{var12}, (long)Constants.cl<"c",45912>(), var2)
               + a<"u">((int)Constants.ci<"c",5408>(), (long)Constants.cl<"c",45913>() ^ var2)
         );
      double var24 = c<"É">(
         var22
            / (
               c<"À">(this, new Object[]{var6}, (long)Constants.cl<"c",45914>(), var2)
                  - a<"u">((int)Constants.ci<"c",5409>(), (long)Constants.cl<"c",45915>() ^ var2)
            ),
         (double)Constants.cd<"c",2605>(),
         (double)Constants.cd<"c",2606>(),
         (long)Constants.cl<"c",45916>(),
         var2
      );
      double var10001 = var24
            * (
               c<"À">(c<"h">(this, (long)Constants.cl<"c",45917>(), var2), new Object[]{var16}, (long)Constants.cl<"c",45918>(), var2)
                  - c<"À">(c<"h">(this, (long)Constants.cl<"c",45919>(), var2), new Object[]{var18}, (long)Constants.cl<"c",45920>(), var2)
            )
         + c<"À">(c<"h">(this, (long)Constants.cl<"c",45921>(), var2), new Object[]{var18}, (long)Constants.cl<"c",45922>(), var2);
      Object[] var10004 = new Object[]{
         null, null, c<"À">(c<"h">(this, (long)Constants.cl<"c",45923>(), var2), new Object[]{var14}, (long)Constants.cl<"c",45924>(), var2)
      };
      var10004[1] = var10001;
      var10004[0] = var20;
      double var26 = c<"É">(var10004, (long)Constants.cl<"c",45925>(), var2);
      4Y var10000 = c<"h">(this, (long)Constants.cl<"c",45926>(), var2);
      var10001 = c<"É">(
         var26,
         c<"À">(c<"h">(this, (long)Constants.cl<"c",45927>(), var2), new Object[]{var8}, (long)Constants.cl<"c",45928>(), var2),
         (long)Constants.cl<"c",45929>(),
         var2
      );
      var10004 = new Object[]{null, var10};
      var10004[0] = var10001;
      c<"À">(var10000, var10004, (long)Constants.cl<"c",45930>(), var2);
   }

   private void _r/* $VF was: 3r*/(Object[] var1) {
      double var4 = (Double)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",45931>()) & (long)Constants.cl<"c",45932>();
      long var8 = (var2 ^ (long)Constants.cl<"c",45933>()) & (long)Constants.cl<"c",45934>();
      long var10 = (var2 ^ (long)Constants.cl<"c",45935>()) & (long)Constants.cl<"c",45936>();
      long var12 = (var2 ^ (long)Constants.cl<"c",45937>()) & (long)Constants.cl<"c",45938>();
      long var14 = (var2 ^ (long)Constants.cl<"c",45939>()) & (long)Constants.cl<"c",45940>();
      long var16 = (var2 ^ (long)Constants.cl<"c",45941>()) & (long)Constants.cl<"c",45942>();
      long var18 = (var2 ^ (long)Constants.cl<"c",45943>()) & (long)Constants.cl<"c",45944>();
      long var20 = (var2 ^ (long)Constants.cl<"c",45945>()) & (long)Constants.cl<"c",45946>();
      double var22 = var4
         - (
            c<"À">(this, new Object[]{var12}, (long)Constants.cl<"c",45947>(), var2)
               + a<"u">((int)Constants.ci<"c",5410>(), (long)Constants.cl<"c",45948>() ^ var2)
         );
      double var24 = c<"É">(
         var22
            / (
               c<"À">(this, new Object[]{var8}, (long)Constants.cl<"c",45949>(), var2)
                  - a<"u">((int)Constants.ci<"c",5411>(), (long)Constants.cl<"c",45950>() ^ var2)
            ),
         (double)Constants.cd<"c",2607>(),
         (double)Constants.cd<"c",2608>(),
         (long)Constants.cl<"c",45951>(),
         var2
      );
      double var10001 = var24
            * (
               c<"À">(c<"h">(this, (long)Constants.cl<"c",45952>(), var2), new Object[]{var16}, (long)Constants.cl<"c",45953>(), var2)
                  - c<"À">(c<"h">(this, (long)Constants.cl<"c",45954>(), var2), new Object[]{var18}, (long)Constants.cl<"c",45955>(), var2)
            )
         + c<"À">(c<"h">(this, (long)Constants.cl<"c",45956>(), var2), new Object[]{var18}, (long)Constants.cl<"c",45957>(), var2);
      Object[] var10004 = new Object[]{
         null, null, c<"À">(c<"h">(this, (long)Constants.cl<"c",45958>(), var2), new Object[]{var14}, (long)Constants.cl<"c",45959>(), var2)
      };
      var10004[1] = var10001;
      var10004[0] = var20;
      double var26 = c<"É">(var10004, (long)Constants.cl<"c",45960>(), var2);
      4Y var10000 = c<"h">(this, (long)Constants.cl<"c",45961>(), var2);
      var10001 = c<"É">(
         var26,
         c<"À">(c<"h">(this, (long)Constants.cl<"c",45962>(), var2), new Object[]{var10}, (long)Constants.cl<"c",45963>(), var2),
         (long)Constants.cl<"c",45964>(),
         var2
      );
      var10004 = new Object[]{null, var6};
      var10004[0] = var10001;
      c<"À">(var10000, var10004, (long)Constants.cl<"c",45965>(), var2);
   }

   static {
      long var14 = a ^ 105285242200013L;
      long var16 = (var14 ^ 594611492132050759L) & -918778395257110534L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var14 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("¢8\r7®;ý\u008c".getBytes("ISO-8859-1"));
      String var24 = b(var13).intern();
      int var10001 = -1;
      d = var24;
      j = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[16];
      int var3 = 0;
      String var4 = "ai\u0085\u0006\u0010Å\u008a~\rç|ñ\r4v\u001b¸G\u009détÌ±[@^¤ëý\\\u0000ù¸¤].\u0005\u0010\\\u0014_5 \u0000ªTì(\u0099ªó\u001fæû\u009dë\u009a\u0002:A\u0013o1tÂ\u008eË¦Â\u000b\u0007\u0090\u0016\u009c,¾ñ\u0015ë\u008d\u001a\u008cìes Ä§®c2ág¢·MÖ\u008cr(9\u0087ª{:\u0005Ö\u0006\u001cÖn ";
      int var5 = "ai\u0085\u0006\u0010Å\u008a~\rç|ñ\r4v\u001b¸G\u009détÌ±[@^¤ëý\\\u0000ù¸¤].\u0005\u0010\\\u0014_5 \u0000ªTì(\u0099ªó\u001fæû\u009dë\u009a\u0002:A\u0013o1tÂ\u008eË¦Â\u000b\u0007\u0090\u0016\u009c,¾ñ\u0015ë\u008d\u001a\u008cìes Ä§®c2ág¢·MÖ\u008cr(9\u0087ª{:\u0005Ö\u0006\u001cÖn "
         .length();
      byte var2 = 0;

      label29:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var20 = var6;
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
                  var20[var10001] = var31;
                  if (var2 >= var5) {
                     e = var6;
                     f = new Integer[16];
                     89 = new 2l(
                        a<"u">(19062, 5494533023618005560L ^ var14),
                        a<"u">(20805, 6373054079251865856L ^ var14),
                        var16,
                        a<"u">(31609, 8125604603193740080L ^ var14)
                     );
                     0d = new 2l(
                        a<"u">(15112, 3805878294426520392L ^ var14),
                        a<"u">(31565, 2470379947352705801L ^ var14),
                        var16,
                        a<"u">(31565, 2470379947352705801L ^ var14)
                     );
                     return;
                  }
                  break;
               default:
                  var20[var10001] = var31;
                  if (var2 < var5) {
                     continue label29;
                  }

                  var4 = "Å\u0083oÀ[Vl^ÄkÈ\u0083,2h?";
                  var5 = "Å\u0083oÀ[Vl^ÄkÈ\u0083,2h?".length();
                  var2 = 0;
            }

            byte var23 = var2;
            var2 += 8;
            var7 = var4.substring(var23, var2).getBytes("ISO-8859-1");
            var20 = var6;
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

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",5412>() & var0[var4]) < 192) {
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
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",45966>()) ^ (int)Constants.ci<"c",5413>();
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",28003>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",28004>()),
                  new IvParameterSpec(new byte[8])
               };
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",28005>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",5414>()) << 24
            | (var10[5] & (int)Constants.ci<"c",5415>()) << 16
            | (var10[6] & (int)Constants.ci<"c",5416>()) << 8
            | var10[7] & (int)Constants.ci<"c",5417>();
         f[var3] = var15;
      }

      return f[var3];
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
            (String)Constants.cs<"c",28006>() + (String)Constants.cs<"c",28007>() + var1 + (String)Constants.cs<"c",28008>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 14;
               case 2 -> 45;
               case 3 -> 24;
               case 4 -> 9;
               case 5 -> 35;
               case 6 -> 26;
               case 7 -> 56;
               case 8 -> 22;
               case 9 -> 29;
               case 10 -> 17;
               case 11 -> 48;
               case 12 -> 50;
               case 13 -> 38;
               case 14 -> 60;
               case 15 -> 41;
               case 16 -> 18;
               case 17 -> 19;
               case 18 -> 40;
               case 19 -> 54;
               case 20 -> 28;
               case 21 -> 36;
               case 22 -> 31;
               case 23 -> 3;
               case 24 -> 11;
               case 25 -> 62;
               case 26 -> 8;
               case 27 -> 30;
               case 28 -> 46;
               case 29 -> 16;
               case 30 -> 0;
               case 31 -> 52;
               case 32 -> 1;
               case 33 -> 4;
               case 34 -> 32;
               case 35 -> 59;
               case 36 -> 63;
               case 37 -> 20;
               case 38 -> 21;
               case 39 -> 57;
               case 40 -> 13;
               case 41 -> 53;
               case 42 -> 27;
               case 43 -> 7;
               case 44 -> 6;
               case 45 -> 23;
               case 46 -> 55;
               case 47 -> 44;
               case 48 -> 39;
               case 49 -> 37;
               case 50 -> 42;
               case 51 -> 58;
               case 52 -> 12;
               case 53 -> 2;
               case 54 -> 49;
               case 55 -> 15;
               case 56 -> 43;
               case 57 -> 34;
               case 58 -> 25;
               case 59 -> 51;
               case 60 -> 61;
               case 61 -> 5;
               case 62 -> 47;
               default -> 33;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = k;
      k[0] = (String)Constants.cs<"c",28009>();
      var10000[1] = (String)Constants.cs<"c",28010>();
      var10000[2] = double.class;
      l[2] = (String)Constants.cs<"c",28011>();
      var10000[3] = (String)Constants.cs<"c",28012>();
      var10000[4] = (String)Constants.cs<"c",28013>();
      var10000[5] = (String)Constants.cs<"c",28014>();
      var10000[6] = (String)Constants.cs<"c",28015>();
      var10000[7] = (String)Constants.cs<"c",28016>();
      var10000[8] = (String)Constants.cs<"c",28017>();
      var10000[9] = (String)Constants.cs<"c",28018>();
      var10000[10] = (String)Constants.cs<"c",28019>();
      var10000[11] = int.class;
      l[11] = (String)Constants.cs<"c",28020>();
      var10000[12] = (String)Constants.cs<"c",28021>();
      var10000[13] = (String)Constants.cs<"c",28022>();
      var10000[14] = (String)Constants.cs<"c",28023>();
      var10000[15] = (String)Constants.cs<"c",28024>();
      var10000[16] = void.class;
      l[16] = (String)Constants.cs<"c",28025>();
      var10000[17] = (String)Constants.cs<"c",28026>();
      var10000[18] = boolean.class;
      l[18] = (String)Constants.cs<"c",28027>();
      var10000[19] = (String)Constants.cs<"c",28028>();
      var10000[20] = (String)Constants.cs<"c",28029>();
      var10000[21] = (String)Constants.cs<"c",28030>();
      var10000[22] = (String)Constants.cs<"c",28031>();
      var10000[23] = (String)Constants.cs<"c",28032>();
      var10000[24] = (String)Constants.cs<"c",28033>();
      var10000[25] = (String)Constants.cs<"c",28034>();
      var10000[26] = (String)Constants.cs<"c",28035>();
      var10000[27] = (String)Constants.cs<"c",28036>();
      var10000[28] = (String)Constants.cs<"c",28037>();
      var10000[29] = (String)Constants.cs<"c",28038>();
      var10000[30] = (String)Constants.cs<"c",28039>();
      var10000[31] = (String)Constants.cs<"c",28040>();
      var10000[32] = (String)Constants.cs<"c",28041>();
      var10000[33] = (String)Constants.cs<"c",28042>();
      var10000[34] = (String)Constants.cs<"c",28043>();
      var10000[35] = (String)Constants.cs<"c",28044>();
      var10000[36] = (String)Constants.cs<"c",28045>();
      var10000[37] = (String)Constants.cs<"c",28046>();
      var10000[38] = (String)Constants.cs<"c",28047>();
      var10000[39] = (String)Constants.cs<"c",28048>();
      var10000[40] = (String)Constants.cs<"c",28049>();
      var10000[41] = (String)Constants.cs<"c",28050>();
      var10000[42] = (String)Constants.cs<"c",28051>();
      var10000[43] = (String)Constants.cs<"c",28052>();
      var10000[44] = (String)Constants.cs<"c",28053>();
      var10000[45] = (String)Constants.cs<"c",28054>();
      var10000[46] = (String)Constants.cs<"c",28055>();
      var10000[47] = (String)Constants.cs<"c",28056>();
      var10000[48] = (String)Constants.cs<"c",28057>();
      var10000[49] = (String)Constants.cs<"c",28058>();
      var10000[50] = (String)Constants.cs<"c",28059>();
      var10000[51] = (String)Constants.cs<"c",28060>();
      var10000[52] = (String)Constants.cs<"c",28061>();
      var10000[53] = (String)Constants.cs<"c",28062>();
      var10000[54] = (String)Constants.cs<"c",28063>();
      var10000[55] = (String)Constants.cs<"c",28064>();
      var10000[56] = (String)Constants.cs<"c",28065>();
      var10000[57] = (String)Constants.cs<"c",28066>();
      var10000[58] = (String)Constants.cs<"c",28067>();
      var10000[59] = (String)Constants.cs<"c",28068>();
      var10000[60] = (String)Constants.cs<"c",28069>();
      var10000[61] = (String)Constants.cs<"c",28070>();
      var10000[62] = (String)Constants.cs<"c",28071>();
      var10000[63] = (String)Constants.cs<"c",28072>();
      var10000[64] = (String)Constants.cs<"c",28073>();
      var10000[65] = (String)Constants.cs<"c",28074>();
      var10000[66] = (String)Constants.cs<"c",28075>();
      var10000[67] = (String)Constants.cs<"c",28076>();
      var10000[68] = (String)Constants.cs<"c",28077>();
      var10000[69] = (String)Constants.cs<"c",28078>();
      var10000[70] = (String)Constants.cs<"c",28079>();
      var10000[71] = (String)Constants.cs<"c",28080>();
      var10000[72] = (String)Constants.cs<"c",28081>();
      var10000[73] = (String)Constants.cs<"c",28082>();
      var10000[74] = (String)Constants.cs<"c",28083>();
      var10000[75] = (String)Constants.cs<"c",28084>();
      var10000[76] = (String)Constants.cs<"c",28085>();
      var10000[77] = (String)Constants.cs<"c",28086>();
      var10000[78] = (String)Constants.cs<"c",28087>();
      var10000[79] = (String)Constants.cs<"c",28088>();
      var10000[80] = (String)Constants.cs<"c",28089>();
      var10000[81] = (String)Constants.cs<"c",28090>();
      var10000[82] = (String)Constants.cs<"c",28091>();
      var10000[83] = (String)Constants.cs<"c",28092>();
      var10000[84] = (String)Constants.cs<"c",28093>();
      var10000[85] = (String)Constants.cs<"c",28094>();
      var10000[86] = (String)Constants.cs<"c",28095>();
      var10000[87] = (String)Constants.cs<"c",28096>();
      var10000[88] = (String)Constants.cs<"c",28097>();
      var10000[89] = (String)Constants.cs<"c",28098>();
      var10000[90] = (String)Constants.cs<"c",28099>();
      var10000[91] = (String)Constants.cs<"c",28100>();
      var10000[92] = (String)Constants.cs<"c",28101>();
      var10000[93] = (String)Constants.cs<"c",28102>();
      var10000[94] = (String)Constants.cs<"c",28103>();
      var10000[95] = (String)Constants.cs<"c",28104>();
      var10000[96] = (String)Constants.cs<"c",28105>();
      var10000[97] = (String)Constants.cs<"c",28106>();
      var10000[98] = (String)Constants.cs<"c",28107>();
      var10000[99] = (String)Constants.cs<"c",28108>();
      var10000[100] = (String)Constants.cs<"c",28109>();
      var10000[101] = (String)Constants.cs<"c",28110>();
      var10000[102] = (String)Constants.cs<"c",28111>();
      var10000[103] = (String)Constants.cs<"c",28112>();
      var10000[104] = (String)Constants.cs<"c",28113>();
      var10000[105] = (String)Constants.cs<"c",28114>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",28115>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",28116>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",45967>(), 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",28117>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45968>(), 0L);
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
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",28118>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",28119>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",28120>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",45969>(), 0L);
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
         if (var8 != 'h' && var8 != 'G' && var8 != 227 && var8 != 'V') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 201) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",28121>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",28122>()))
            .append((String)Constants.cs<"c",28123>())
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
            (String)Constants.cs<"c",28124>() + (String)Constants.cs<"c",28125>() + var1 + (String)Constants.cs<"c",28126>() + var2.toString(), var5
         );
      }
   }
}
