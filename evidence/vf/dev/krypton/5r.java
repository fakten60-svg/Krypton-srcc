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
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.PatternSyntaxException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class 5R extends 5u {
   private static 5R 1e;
   private static final String 9;
   private static final String 0;
   private static final String 8;
   private static final String 7;
   private 4e 5;
   private 49 3;
   private 49 2;
   private 49 1;
   private 49 6;
   private 49 1o;
   private final 4D 4;
   private static final long b = dev.krypton.d.a(7103530859614797783L, 6935962539375819964L, MethodHandles.lookup().lookupClass()).a(39857528663863L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] o = new Object[106];
   private static final String[] p = new String[106];

   public _R/* $VF was: 5R*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",26768>()) & (long)Constants.cl<"c",26769>();
      long var5 = (var1 ^ (long)Constants.cl<"c",26770>()) & (long)Constants.cl<"c",26771>();
      super(var5);
      this.4 = new 4D(
         var3,
         c<"v">((int)Constants.ci<"c",2970>(), (long)Constants.cl<"c",26772>() ^ var1),
         new String[]{
            a<"h">((int)Constants.ci<"c",2971>(), (long)Constants.cl<"c",26773>() ^ var1),
            a<"h">((int)Constants.ci<"c",2972>(), (long)Constants.cl<"c",26774>() ^ var1),
            a<"h">((int)Constants.ci<"c",2973>(), (long)Constants.cl<"c",26775>() ^ var1),
            a<"h">((int)Constants.ci<"c",2974>(), (long)Constants.cl<"c",26776>() ^ var1),
            a<"h">((int)Constants.ci<"c",2975>(), (long)Constants.cl<"c",26777>() ^ var1)
         }
      );
   }

   public static 5R _/* $VF was: 7*/(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return e<"t">((long)Constants.cl<"c",26778>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   public class_2561 _/* $VF was: 4*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_2561
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/5R.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26779 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26780 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26781 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26782 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26783 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26784 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26785 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26786 ]
      // 044: land
      // 045: lstore 11
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26787 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26788 ]
      // 04f: land
      // 050: lstore 13
      // 052: pop2
      // 053: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 056: astore 15
      // 058: aload 4
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26789 ]
      // 05d: lload 2
      // 05e: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: astore 16
      // 065: aload 0
      // 066: aload 15
      // 068: ifnonnull 2b5
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26790 ]
      // 06e: lload 2
      // 06f: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: lload 5
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26791 ]
      // 079: lload 2
      // 07a: invokedynamic t (JJ)Ldev/krypton/7o; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: bipush 2
      // 080: anewarray 186
      // 083: dup_x1
      // 084: swap
      // 085: bipush 1
      // 086: swap
      // 087: aastore
      // 088: dup_x2
      // 089: dup_x2
      // 08a: pop
      // 08b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08e: bipush 0
      // 08f: swap
      // 090: aastore
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26792 ]
      // 094: lload 2
      // 095: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ifeq 2b4
      // 09d: goto 0a4
      // 0a0: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 0a3: athrow
      // 0a4: bipush 5
      // 0a5: anewarray 197
      // 0a8: dup
      // 0a9: bipush 0
      // 0aa: bipush 2
      // 0ab: anewarray 88
      // 0ae: dup
      // 0af: bipush 0
      // 0b0: aload 0
      // 0b1: lload 13
      // 0b3: ldc c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 15472 ]
      // 0b5: bipush 2
      // 0b6: anewarray 186
      // 0b9: dup_x1
      // 0ba: swap
      // 0bb: bipush 1
      // 0bc: swap
      // 0bd: aastore
      // 0be: dup_x2
      // 0bf: dup_x2
      // 0c0: pop
      // 0c1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c4: bipush 0
      // 0c5: swap
      // 0c6: aastore
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26793 ]
      // 0ca: lload 2
      // 0cb: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aastore
      // 0d1: dup
      // 0d2: bipush 1
      // 0d3: aload 0
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26794 ]
      // 0d7: lload 2
      // 0d8: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: lload 11
      // 0df: bipush 1
      // 0e0: anewarray 186
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e9: bipush 0
      // 0ea: swap
      // 0eb: aastore
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26795 ]
      // 0ef: lload 2
      // 0f0: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aastore
      // 0f6: aastore
      // 0f7: dup
      // 0f8: bipush 1
      // 0f9: bipush 2
      // 0fa: anewarray 88
      // 0fd: dup
      // 0fe: bipush 0
      // 0ff: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2976 ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26796 ]
      // 104: lload 2
      // 105: lxor
      // 106: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/5R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: aastore
      // 10c: dup
      // 10d: bipush 1
      // 10e: aload 0
      // 10f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26797 ]
      // 112: lload 2
      // 113: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: lload 11
      // 11a: bipush 1
      // 11b: anewarray 186
      // 11e: dup_x2
      // 11f: dup_x2
      // 120: pop
      // 121: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 124: bipush 0
      // 125: swap
      // 126: aastore
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26798 ]
      // 12a: lload 2
      // 12b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aastore
      // 131: aastore
      // 132: dup
      // 133: bipush 2
      // 134: bipush 2
      // 135: anewarray 88
      // 138: dup
      // 139: bipush 0
      // 13a: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2977 ]
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26799 ]
      // 13f: lload 2
      // 140: lxor
      // 141: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/5R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aastore
      // 147: dup
      // 148: bipush 1
      // 149: aload 0
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26800 ]
      // 14d: lload 2
      // 14e: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: lload 11
      // 155: bipush 1
      // 156: anewarray 186
      // 159: dup_x2
      // 15a: dup_x2
      // 15b: pop
      // 15c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 15f: bipush 0
      // 160: swap
      // 161: aastore
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26801 ]
      // 165: lload 2
      // 166: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: aastore
      // 16c: aastore
      // 16d: dup
      // 16e: bipush 3
      // 16f: bipush 2
      // 170: anewarray 88
      // 173: dup
      // 174: bipush 0
      // 175: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2978 ]
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26802 ]
      // 17a: lload 2
      // 17b: lxor
      // 17c: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/5R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aastore
      // 182: dup
      // 183: bipush 1
      // 184: aload 0
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26803 ]
      // 188: lload 2
      // 189: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: lload 11
      // 190: bipush 1
      // 191: anewarray 186
      // 194: dup_x2
      // 195: dup_x2
      // 196: pop
      // 197: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 19a: bipush 0
      // 19b: swap
      // 19c: aastore
      // 19d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26804 ]
      // 1a0: lload 2
      // 1a1: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aastore
      // 1a7: aastore
      // 1a8: dup
      // 1a9: bipush 4
      // 1aa: bipush 2
      // 1ab: anewarray 88
      // 1ae: dup
      // 1af: bipush 0
      // 1b0: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2979 ]
      // 1b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26805 ]
      // 1b5: lload 2
      // 1b6: lxor
      // 1b7: invokedynamic h (IJ)Ljava/lang/String; bsm=dev/krypton/5R.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aastore
      // 1bd: dup
      // 1be: bipush 1
      // 1bf: aload 0
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26806 ]
      // 1c3: lload 2
      // 1c4: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: lload 11
      // 1cb: bipush 1
      // 1cc: anewarray 186
      // 1cf: dup_x2
      // 1d0: dup_x2
      // 1d1: pop
      // 1d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d5: bipush 0
      // 1d6: swap
      // 1d7: aastore
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26807 ]
      // 1db: lload 2
      // 1dc: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: aastore
      // 1e2: aastore
      // 1e3: astore 17
      // 1e5: aload 17
      // 1e7: astore 18
      // 1e9: aload 18
      // 1eb: arraylength
      // 1ec: istore 19
      // 1ee: bipush 0
      // 1ef: istore 20
      // 1f1: iload 20
      // 1f3: iload 19
      // 1f5: if_icmpge 2b1
      // 1f8: aload 18
      // 1fa: iload 20
      // 1fc: aaload
      // 1fd: astore 21
      // 1ff: aload 15
      // 201: aload 21
      // 203: bipush 0
      // 204: aaload
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26808 ]
      // 208: lload 2
      // 209: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/regex/Pattern; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: aload 16
      // 210: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26809 ]
      // 213: lload 2
      // 214: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/regex/Matcher; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: astore 22
      // 21b: lload 2
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26810 ]
      // 21f: lcmp
      // 220: ifgt 2ae
      // 223: ifnonnull 2ac
      // 226: aload 22
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26811 ]
      // 22b: lload 2
      // 22c: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ifeq 2a9
      // 234: goto 23b
      // 237: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 23a: athrow
      // 23b: aload 22
      // 23d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26812 ]
      // 240: lload 2
      // 241: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: bipush 1
      // 247: if_icmplt 2a9
      // 24a: goto 251
      // 24d: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 250: athrow
      // 251: aload 0
      // 252: aload 4
      // 254: aload 22
      // 256: bipush 1
      // 257: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26813 ]
      // 25a: lload 2
      // 25b: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: lload 7
      // 262: dup2_x1
      // 263: pop2
      // 264: aload 22
      // 266: bipush 1
      // 267: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26814 ]
      // 26a: lload 2
      // 26b: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 21
      // 272: bipush 1
      // 273: aaload
      // 274: bipush 5
      // 275: anewarray 186
      // 278: dup_x1
      // 279: swap
      // 27a: bipush 4
      // 27b: swap
      // 27c: aastore
      // 27d: dup_x1
      // 27e: swap
      // 27f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 282: bipush 3
      // 283: swap
      // 284: aastore
      // 285: dup_x1
      // 286: swap
      // 287: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28a: bipush 2
      // 28b: swap
      // 28c: aastore
      // 28d: dup_x2
      // 28e: dup_x2
      // 28f: pop
      // 290: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 293: bipush 1
      // 294: swap
      // 295: aastore
      // 296: dup_x1
      // 297: swap
      // 298: bipush 0
      // 299: swap
      // 29a: aastore
      // 29b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26815 ]
      // 29e: lload 2
      // 29f: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: areturn
      // 2a5: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 2a8: athrow
      // 2a9: iinc 20 1
      // 2ac: aload 15
      // 2ae: ifnull 1f1
      // 2b1: aload 4
      // 2b3: areturn
      // 2b4: aload 0
      // 2b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26816 ]
      // 2b8: lload 2
      // 2b9: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: lload 9
      // 2c0: bipush 1
      // 2c1: anewarray 186
      // 2c4: dup_x2
      // 2c5: dup_x2
      // 2c6: pop
      // 2c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2ca: bipush 0
      // 2cb: swap
      // 2cc: aastore
      // 2cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26817 ]
      // 2d0: lload 2
      // 2d1: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26818 ]
      // 2d9: lload 2
      // 2da: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: astore 17
      // 2e1: aload 17
      // 2e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26819 ]
      // 2e6: lload 2
      // 2e7: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ifeq 412
      // 2ef: aload 17
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26820 ]
      // 2f4: lload 2
      // 2f5: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: checkcast java/lang/String
      // 2fd: astore 18
      // 2ff: aload 18
      // 301: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2980 ]
      // 304: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26821 ]
      // 307: lload 2
      // 308: lxor
      // 309: invokedynamic v (IJ)I bsm=dev/krypton/5R.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26822 ]
      // 311: lload 2
      // 312: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: istore 19
      // 319: iload 19
      // 31b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26823 ]
      // 31e: lload 2
      // 31f: lcmp
      // 320: iflt 334
      // 323: aload 15
      // 325: ifnonnull 334
      // 328: ifle 2e1
      // 32b: goto 332
      // 32e: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 331: athrow
      // 332: iload 19
      // 334: aload 18
      // 336: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26824 ]
      // 339: lload 2
      // 33a: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: bipush 1
      // 340: isub
      // 341: if_icmplt 34b
      // 344: goto 2e1
      // 347: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 34a: athrow
      // 34b: aload 18
      // 34d: bipush 0
      // 34e: iload 19
      // 350: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26825 ]
      // 353: lload 2
      // 354: invokedynamic Á (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: astore 20
      // 35b: aload 18
      // 35d: iload 19
      // 35f: bipush 1
      // 360: iadd
      // 361: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26826 ]
      // 364: lload 2
      // 365: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: astore 21
      // 36c: aload 20
      // 36e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26827 ]
      // 371: lload 2
      // 372: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/regex/Pattern; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: aload 16
      // 379: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26828 ]
      // 37c: lload 2
      // 37d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/regex/Matcher; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: astore 22
      // 384: aload 22
      // 386: aload 15
      // 388: ifnonnull 3a7
      // 38b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26829 ]
      // 38e: lload 2
      // 38f: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: ifeq 3b4
      // 397: goto 39e
      // 39a: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 39d: athrow
      // 39e: aload 22
      // 3a0: goto 3a7
      // 3a3: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 3a6: athrow
      // 3a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26830 ]
      // 3aa: lload 2
      // 3ab: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: bipush 1
      // 3b1: if_icmpge 3b9
      // 3b4: aload 15
      // 3b6: ifnull 2e1
      // 3b9: aload 0
      // 3ba: aload 4
      // 3bc: aload 22
      // 3be: bipush 1
      // 3bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26831 ]
      // 3c2: lload 2
      // 3c3: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: lload 7
      // 3ca: dup2_x1
      // 3cb: pop2
      // 3cc: aload 22
      // 3ce: bipush 1
      // 3cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26832 ]
      // 3d2: lload 2
      // 3d3: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: aload 21
      // 3da: bipush 5
      // 3db: anewarray 186
      // 3de: dup_x1
      // 3df: swap
      // 3e0: bipush 4
      // 3e1: swap
      // 3e2: aastore
      // 3e3: dup_x1
      // 3e4: swap
      // 3e5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e8: bipush 3
      // 3e9: swap
      // 3ea: aastore
      // 3eb: dup_x1
      // 3ec: swap
      // 3ed: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3f0: bipush 2
      // 3f1: swap
      // 3f2: aastore
      // 3f3: dup_x2
      // 3f4: dup_x2
      // 3f5: pop
      // 3f6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3f9: bipush 1
      // 3fa: swap
      // 3fb: aastore
      // 3fc: dup_x1
      // 3fd: swap
      // 3fe: bipush 0
      // 3ff: swap
      // 400: aastore
      // 401: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26833 ]
      // 404: lload 2
      // 405: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: areturn
      // 40b: astore 22
      // 40d: aload 15
      // 40f: ifnull 2e1
      // 412: aload 4
      // 414: areturn
   }

   public String _/* $VF was: 6*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5R.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26834 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26835 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26836 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26837 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26838 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26839 ]
      // 031: land
      // 032: lstore 8
      // 034: pop2
      // 035: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 038: astore 10
      // 03a: aload 0
      // 03b: aload 10
      // 03d: ifnonnull 0a1
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26840 ]
      // 043: lload 2
      // 044: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: lload 4
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26841 ]
      // 04e: lload 2
      // 04f: invokedynamic t (JJ)Ldev/krypton/7o; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: bipush 2
      // 055: anewarray 186
      // 058: dup_x1
      // 059: swap
      // 05a: bipush 1
      // 05b: swap
      // 05c: aastore
      // 05d: dup_x2
      // 05e: dup_x2
      // 05f: pop
      // 060: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 063: bipush 0
      // 064: swap
      // 065: aastore
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26842 ]
      // 069: lload 2
      // 06a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifeq 0a0
      // 072: goto 079
      // 075: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 078: athrow
      // 079: aload 0
      // 07a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26843 ]
      // 07d: lload 2
      // 07e: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: lload 8
      // 085: bipush 1
      // 086: anewarray 186
      // 089: dup_x2
      // 08a: dup_x2
      // 08b: pop
      // 08c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08f: bipush 0
      // 090: swap
      // 091: aastore
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26844 ]
      // 095: lload 2
      // 096: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: areturn
      // 09c: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26845 ]
      // 0a4: lload 2
      // 0a5: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: lload 6
      // 0ac: bipush 1
      // 0ad: anewarray 186
      // 0b0: dup_x2
      // 0b1: dup_x2
      // 0b2: pop
      // 0b3: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b6: bipush 0
      // 0b7: swap
      // 0b8: aastore
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26846 ]
      // 0bc: lload 2
      // 0bd: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26847 ]
      // 0c5: lload 2
      // 0c6: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 11
      // 0cd: aload 11
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26848 ]
      // 0d2: lload 2
      // 0d3: invokedynamic Á (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ifeq 187
      // 0db: aload 11
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26849 ]
      // 0e0: lload 2
      // 0e1: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: checkcast java/lang/String
      // 0e9: lload 2
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26850 ]
      // 0ed: lcmp
      // 0ee: ifge 18a
      // 0f1: aload 10
      // 0f3: ifnonnull 18a
      // 0f6: goto 0fd
      // 0f9: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 0fc: athrow
      // 0fd: astore 12
      // 0ff: aload 12
      // 101: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2981 ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26851 ]
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic v (IJ)I bsm=dev/krypton/5R.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26852 ]
      // 111: lload 2
      // 112: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: istore 13
      // 119: iload 13
      // 11b: lload 2
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26853 ]
      // 11f: lcmp
      // 120: ifgt 168
      // 123: aload 10
      // 125: ifnonnull 168
      // 128: ifgt 13a
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 131: athrow
      // 132: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26854 ]
      // 135: lload 2
      // 136: lcmp
      // 137: ifge 0cd
      // 13a: aload 12
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26855 ]
      // 13f: lload 2
      // 140: lcmp
      // 141: iflt 181
      // 144: bipush 0
      // 145: aload 10
      // 147: ifnonnull 178
      // 14a: iload 13
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26856 ]
      // 14f: lload 2
      // 150: invokedynamic Á (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 15473 ]
      // 158: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26857 ]
      // 15b: lload 2
      // 15c: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: goto 168
      // 164: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 167: athrow
      // 168: ifeq 182
      // 16b: aload 12
      // 16d: iload 13
      // 16f: bipush 1
      // 170: iadd
      // 171: goto 178
      // 174: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 177: athrow
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26858 ]
      // 17b: lload 2
      // 17c: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: areturn
      // 182: aload 10
      // 184: ifnull 0cd
      // 187: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 15474 ]
      // 18a: areturn
   }

   public void _9/* $VF was: 99*/(Object[] param1) {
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
      // 00e: checkcast java/lang/String
      // 011: astore 4
      // 013: pop
      // 014: getstatic dev/krypton/5R.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26859 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26860 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26861 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26862 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26863 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26864 ]
      // 039: land
      // 03a: lstore 9
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26865 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26866 ]
      // 044: land
      // 045: lstore 11
      // 047: pop2
      // 048: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 04b: astore 13
      // 04d: aload 0
      // 04e: aload 13
      // 050: ifnonnull 0bb
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26867 ]
      // 056: lload 2
      // 057: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4e; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: lload 5
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26868 ]
      // 061: lload 2
      // 062: invokedynamic t (JJ)Ldev/krypton/7o; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: bipush 2
      // 068: anewarray 186
      // 06b: dup_x1
      // 06c: swap
      // 06d: bipush 1
      // 06e: swap
      // 06f: aastore
      // 070: dup_x2
      // 071: dup_x2
      // 072: pop
      // 073: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 076: bipush 0
      // 077: swap
      // 078: aastore
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26869 ]
      // 07c: lload 2
      // 07d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ifeq 0ba
      // 085: goto 08c
      // 088: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 08b: athrow
      // 08c: aload 0
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26870 ]
      // 090: lload 2
      // 091: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/49; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: lload 11
      // 098: aload 4
      // 09a: bipush 2
      // 09b: anewarray 186
      // 09e: dup_x1
      // 09f: swap
      // 0a0: bipush 1
      // 0a1: swap
      // 0a2: aastore
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 0
      // 0aa: swap
      // 0ab: aastore
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26871 ]
      // 0af: lload 2
      // 0b0: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: return
      // 0b6: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26872 ]
      // 0be: lload 2
      // 0bf: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: lload 7
      // 0c6: bipush 1
      // 0c7: anewarray 186
      // 0ca: dup_x2
      // 0cb: dup_x2
      // 0cc: pop
      // 0cd: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d0: bipush 0
      // 0d1: swap
      // 0d2: aastore
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26873 ]
      // 0d6: lload 2
      // 0d7: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: astore 14
      // 0de: bipush 0
      // 0df: istore 15
      // 0e1: iload 15
      // 0e3: aload 14
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26874 ]
      // 0e8: lload 2
      // 0e9: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: if_icmpge 1e5
      // 0f1: aload 14
      // 0f3: iload 15
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26875 ]
      // 0f8: lload 2
      // 0f9: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: checkcast java/lang/String
      // 101: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2982 ]
      // 104: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26876 ]
      // 107: lload 2
      // 108: lxor
      // 109: invokedynamic v (IJ)I bsm=dev/krypton/5R.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26877 ]
      // 111: lload 2
      // 112: invokedynamic Á (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: istore 16
      // 119: iload 16
      // 11b: lload 2
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26878 ]
      // 11f: lcmp
      // 120: ifgt 162
      // 123: aload 13
      // 125: ifnonnull 162
      // 128: ifgt 13a
      // 12b: goto 132
      // 12e: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 131: athrow
      // 132: lload 2
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26879 ]
      // 136: lcmp
      // 137: ifle 1dd
      // 13a: aload 14
      // 13c: iload 15
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26880 ]
      // 141: lload 2
      // 142: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: checkcast java/lang/String
      // 14a: bipush 0
      // 14b: iload 16
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26881 ]
      // 150: lload 2
      // 151: invokedynamic Á (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 15475 ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26882 ]
      // 15c: lload 2
      // 15d: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ifeq 1dd
      // 165: aload 0
      // 166: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26883 ]
      // 169: lload 2
      // 16a: invokedynamic I (Ljava/lang/Object;JJ)Ldev/krypton/4D; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: iload 15
      // 171: new java/lang/StringBuilder
      // 174: dup
      // 175: invokespecial java/lang/StringBuilder.<init> ()V
      // 178: aload 14
      // 17a: iload 15
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26884 ]
      // 17f: lload 2
      // 180: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: checkcast java/lang/String
      // 188: bipush 0
      // 189: iload 16
      // 18b: bipush 1
      // 18c: iadd
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26885 ]
      // 190: lload 2
      // 191: invokedynamic Á (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26886 ]
      // 199: lload 2
      // 19a: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 4
      // 1a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26887 ]
      // 1a4: lload 2
      // 1a5: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26888 ]
      // 1ad: lload 2
      // 1ae: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: lload 9
      // 1b5: bipush 3
      // 1b6: anewarray 186
      // 1b9: dup_x2
      // 1ba: dup_x2
      // 1bb: pop
      // 1bc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bf: bipush 2
      // 1c0: swap
      // 1c1: aastore
      // 1c2: dup_x1
      // 1c3: swap
      // 1c4: bipush 1
      // 1c5: swap
      // 1c6: aastore
      // 1c7: dup_x1
      // 1c8: swap
      // 1c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1cc: bipush 0
      // 1cd: swap
      // 1ce: aastore
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26889 ]
      // 1d2: lload 2
      // 1d3: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: return
      // 1d9: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 1dc: athrow
      // 1dd: iinc 15 1
      // 1e0: aload 13
      // 1e2: ifnull 0e1
      // 1e5: return
   }

   private class_5250 _/* $VF was: 2*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_2561
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 2
      // 015: aaload
      // 016: checkcast java/lang/Integer
      // 019: invokevirtual java/lang/Integer.intValue ()I
      // 01c: istore 6
      // 01e: pop
      // 01f: getstatic dev/krypton/5R.b J
      // 022: lload 2
      // 023: lxor
      // 024: lstore 2
      // 025: lload 2
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26890 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26891 ]
      // 02e: land
      // 02f: lstore 8
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26892 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26893 ]
      // 039: land
      // 03a: lstore 10
      // 03c: pop2
      // 03d: new java/util/ArrayList
      // 040: dup
      // 041: invokespecial java/util/ArrayList.<init> ()V
      // 044: astore 13
      // 046: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 049: aload 4
      // 04b: lload 8
      // 04d: aload 13
      // 04f: invokedynamic accept (JLjava/util/List;)Lnet/minecraft/class_5348$class_5246; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Lnet/minecraft/class_2583;Ljava/lang/String;)Ljava/util/Optional;, dev/krypton/5R.5 (JLjava/util/List;Lnet/minecraft/class_2583;Ljava/lang/String;)Ljava/util/Optional;, (Lnet/minecraft/class_2583;Ljava/lang/String;)Ljava/util/Optional; ]
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26894 ]
      // 057: lload 2
      // 058: invokedynamic t (JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26895 ]
      // 060: lload 2
      // 061: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: pop
      // 067: astore 12
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26896 ]
      // 06c: lload 2
      // 06d: invokedynamic í (JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 4
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26897 ]
      // 077: lload 2
      // 078: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26898 ]
      // 080: lload 2
      // 081: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: astore 14
      // 088: aload 0
      // 089: aload 12
      // 08b: ifnonnull 106
      // 08e: aload 14
      // 090: aload 13
      // 092: lload 10
      // 094: bipush 0
      // 095: iload 6
      // 097: aload 13
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26899 ]
      // 09c: lload 2
      // 09d: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26900 ]
      // 0a5: lload 2
      // 0a6: invokedynamic í (IIJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: bipush 5
      // 0ac: anewarray 186
      // 0af: dup_x1
      // 0b0: swap
      // 0b1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b4: bipush 4
      // 0b5: swap
      // 0b6: aastore
      // 0b7: dup_x1
      // 0b8: swap
      // 0b9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0bc: bipush 3
      // 0bd: swap
      // 0be: aastore
      // 0bf: dup_x2
      // 0c0: dup_x2
      // 0c1: pop
      // 0c2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c5: bipush 2
      // 0c6: swap
      // 0c7: aastore
      // 0c8: dup_x1
      // 0c9: swap
      // 0ca: bipush 1
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x1
      // 0ce: swap
      // 0cf: bipush 0
      // 0d0: swap
      // 0d1: aastore
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26901 ]
      // 0d5: lload 2
      // 0d6: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: iload 6
      // 0dd: aload 13
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26902 ]
      // 0e2: lload 2
      // 0e3: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: if_icmpge 115
      // 0eb: goto 0f2
      // 0ee: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 0f1: athrow
      // 0f2: aload 13
      // 0f4: iload 6
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26903 ]
      // 0f9: lload 2
      // 0fa: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: goto 106
      // 102: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 105: athrow
      // 106: checkcast dev/krypton/1y
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26904 ]
      // 10c: lload 2
      // 10d: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: goto 11e
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26905 ]
      // 118: lload 2
      // 119: invokedynamic t (JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: astore 15
      // 120: aload 14
      // 122: aload 1
      // 123: bipush 4
      // 124: aaload
      // 125: checkcast java/lang/String
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26906 ]
      // 12b: lload 2
      // 12c: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 15
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26907 ]
      // 136: lload 2
      // 137: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26908 ]
      // 13f: lload 2
      // 140: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: pop
      // 146: aload 0
      // 147: aload 14
      // 149: aload 13
      // 14b: aload 1
      // 14c: bipush 3
      // 14d: aaload
      // 14e: checkcast java/lang/Integer
      // 151: invokevirtual java/lang/Integer.intValue ()I
      // 154: aload 13
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26909 ]
      // 159: lload 2
      // 15a: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26910 ]
      // 162: lload 2
      // 163: invokedynamic í (IIJJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: lload 10
      // 16a: dup2_x1
      // 16b: pop2
      // 16c: aload 13
      // 16e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26911 ]
      // 171: lload 2
      // 172: invokedynamic Á (Ljava/lang/Object;JJ)I bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: bipush 5
      // 178: anewarray 186
      // 17b: dup_x1
      // 17c: swap
      // 17d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 180: bipush 4
      // 181: swap
      // 182: aastore
      // 183: dup_x1
      // 184: swap
      // 185: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 188: bipush 3
      // 189: swap
      // 18a: aastore
      // 18b: dup_x2
      // 18c: dup_x2
      // 18d: pop
      // 18e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 191: bipush 2
      // 192: swap
      // 193: aastore
      // 194: dup_x1
      // 195: swap
      // 196: bipush 1
      // 197: swap
      // 198: aastore
      // 199: dup_x1
      // 19a: swap
      // 19b: bipush 0
      // 19c: swap
      // 19d: aastore
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26912 ]
      // 1a1: lload 2
      // 1a2: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aload 14
      // 1a9: areturn
   }

   private void _K/* $VF was: 5K*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Integer
      // 007: invokevirtual java/lang/Integer.intValue ()I
      // 00a: istore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Long
      // 012: invokevirtual java/lang/Long.longValue ()J
      // 015: lstore 3
      // 016: dup
      // 017: bipush 0
      // 018: aaload
      // 019: checkcast net/minecraft/class_5250
      // 01c: astore 7
      // 01e: dup
      // 01f: bipush 1
      // 020: aaload
      // 021: checkcast java/util/List
      // 024: astore 6
      // 026: dup
      // 027: bipush 3
      // 028: aaload
      // 029: checkcast java/lang/Integer
      // 02c: invokevirtual java/lang/Integer.intValue ()I
      // 02f: istore 2
      // 030: pop
      // 031: getstatic dev/krypton/5R.b J
      // 034: lload 3
      // 035: lxor
      // 036: lstore 3
      // 037: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 03a: astore 8
      // 03c: iload 2
      // 03d: iload 5
      // 03f: if_icmplt 047
      // 042: return
      // 043: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 046: athrow
      // 047: new java/lang/StringBuilder
      // 04a: dup
      // 04b: invokespecial java/lang/StringBuilder.<init> ()V
      // 04e: astore 9
      // 050: aload 6
      // 052: iload 2
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26913 ]
      // 056: lload 3
      // 057: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: checkcast dev/krypton/1y
      // 05f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26914 ]
      // 062: lload 3
      // 063: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 10
      // 06a: iload 2
      // 06b: istore 11
      // 06d: iload 11
      // 06f: iload 5
      // 071: if_icmpge 127
      // 074: aload 6
      // 076: iload 11
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26915 ]
      // 07b: lload 3
      // 07c: invokedynamic Á (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: checkcast dev/krypton/1y
      // 084: astore 12
      // 086: aload 8
      // 088: lload 3
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26916 ]
      // 08c: lcmp
      // 08d: ifgt 095
      // 090: ifnonnull 15a
      // 093: aload 8
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26917 ]
      // 098: lload 3
      // 099: lcmp
      // 09a: iflt 124
      // 09d: ifnonnull 122
      // 0a0: goto 0a7
      // 0a3: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 0a6: athrow
      // 0a7: aload 12
      // 0a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26918 ]
      // 0ac: lload 3
      // 0ad: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 10
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26919 ]
      // 0b7: lload 3
      // 0b8: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ifne 108
      // 0c0: goto 0c7
      // 0c3: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 0c6: athrow
      // 0c7: aload 7
      // 0c9: aload 9
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26920 ]
      // 0ce: lload 3
      // 0cf: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26921 ]
      // 0d7: lload 3
      // 0d8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: aload 10
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26922 ]
      // 0e2: lload 3
      // 0e3: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26923 ]
      // 0eb: lload 3
      // 0ec: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: pop
      // 0f2: new java/lang/StringBuilder
      // 0f5: dup
      // 0f6: invokespecial java/lang/StringBuilder.<init> ()V
      // 0f9: astore 9
      // 0fb: aload 12
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26924 ]
      // 100: lload 3
      // 101: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: astore 10
      // 108: aload 9
      // 10a: aload 12
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26925 ]
      // 10f: lload 3
      // 110: invokedynamic Á (Ljava/lang/Object;JJ)C bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26926 ]
      // 118: lload 3
      // 119: invokedynamic Á (Ljava/lang/Object;CJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: pop
      // 11f: iinc 11 1
      // 122: aload 8
      // 124: ifnull 06d
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26927 ]
      // 12a: lload 3
      // 12b: lcmp
      // 12c: iflt 15a
      // 12f: aload 7
      // 131: aload 9
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26928 ]
      // 136: lload 3
      // 137: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26929 ]
      // 13f: lload 3
      // 140: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 10
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26930 ]
      // 14a: lload 3
      // 14b: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26931 ]
      // 153: lload 3
      // 154: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: pop
      // 15a: return
   }

   public static void _/* $VF was: 4*/(CallbackInfoReturnable param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5R.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26932 ]
      // 06: lxor
      // 07: lstore 1
      // 08: lload 1
      // 09: dup2
      // 0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26933 ]
      // 0d: lxor
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26934 ]
      // 11: land
      // 12: lstore 3
      // 13: dup2
      // 14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26935 ]
      // 17: lxor
      // 18: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26936 ]
      // 1b: land
      // 1c: lstore 5
      // 1e: dup2
      // 1f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26937 ]
      // 22: lxor
      // 23: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26938 ]
      // 26: land
      // 27: lstore 7
      // 29: pop2
      // 2a: invokestatic dev/krypton/0U.0 ()[Ljava/lang/String;
      // 2d: astore 9
      // 2f: lload 5
      // 31: bipush 1
      // 32: anewarray 186
      // 35: dup_x2
      // 36: dup_x2
      // 37: pop
      // 38: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b: bipush 0
      // 3c: swap
      // 3d: aastore
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26939 ]
      // 41: lload 1
      // 42: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/5R; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: astore 10
      // 49: aload 10
      // 4b: aload 9
      // 4d: ifnonnull 5c
      // 50: ifnull d8
      // 53: goto 5a
      // 56: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 59: athrow
      // 5a: aload 10
      // 5c: aload 9
      // 5e: ifnonnull 93
      // 61: lload 3
      // 62: bipush 1
      // 63: anewarray 186
      // 66: dup_x2
      // 67: dup_x2
      // 68: pop
      // 69: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 6c: bipush 0
      // 6d: swap
      // 6e: aastore
      // 6f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26940 ]
      // 72: lload 1
      // 73: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ifeq d8
      // 7b: goto 82
      // 7e: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 81: athrow
      // 82: aload 0
      // 83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26941 ]
      // 86: lload 1
      // 87: invokedynamic Á (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: goto 93
      // 8f: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // 92: athrow
      // 93: checkcast net/minecraft/class_5250
      // 96: astore 11
      // 98: aload 10
      // 9a: lload 7
      // 9c: aload 11
      // 9e: bipush 2
      // 9f: anewarray 186
      // a2: dup_x1
      // a3: swap
      // a4: bipush 1
      // a5: swap
      // a6: aastore
      // a7: dup_x2
      // a8: dup_x2
      // a9: pop
      // aa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // ad: bipush 0
      // ae: swap
      // af: aastore
      // b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26942 ]
      // b3: lload 1
      // b4: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: astore 12
      // bb: aload 12
      // bd: aload 11
      // bf: if_acmpeq d8
      // c2: aload 0
      // c3: aload 12
      // c5: checkcast net/minecraft/class_5250
      // c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26943 ]
      // cb: lload 1
      // cc: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5R.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1: goto d8
      // d4: invokestatic dev/krypton/5R.a (Ljava/util/regex/PatternSyntaxException;)Ljava/util/regex/PatternSyntaxException;
      // d7: athrow
      // d8: return
   }

   private static Optional _/* $VF was: 5*/(long var0, List var2, class_2583 var3, String var4) {
      var0 = b ^ var0;
      char[] var6 = e<"Á">(var4, (long)Constants.cl<"c",26944>(), var0);
      String[] var10000 = 0U.0();
      int var7 = var6.length;
      int var8 = 0;
      String[] var5 = var10000;

      while (var8 < var7) {
         char var9 = var6[var8];
         e<"Á">(var2, new 1y(var9, var3), (long)Constants.cl<"c",26945>(), var0);
         var8++;
         if (var5 != null) {
            break;
         }
      }

      return e<"í">((long)Constants.cl<"c",26946>(), var0);
   }

   private Boolean _/* $VF was: 7*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",26947>()) & (long)Constants.cl<"c",26948>();
      return e<"í">(
         e<"Á">(
            e<"I">(this, (long)Constants.cl<"c",26949>(), var1),
            new Object[]{var3, e<"t">((long)Constants.cl<"c",26950>(), var1)},
            (long)Constants.cl<"c",26951>(),
            var1
         ),
         (long)Constants.cl<"c",26952>(),
         var1
      );
   }

   private Boolean _/* $VF was: 8*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",26953>()) & (long)Constants.cl<"c",26954>();
      return e<"í">(
         e<"Á">(
            e<"I">(this, (long)Constants.cl<"c",26955>(), var1),
            new Object[]{var3, e<"t">((long)Constants.cl<"c",26956>(), var1)},
            (long)Constants.cl<"c",26957>(),
            var1
         ),
         (long)Constants.cl<"c",26958>(),
         var1
      );
   }

   static {
      a.b804821ee8d998c32.a.init(5R.class, 91);
      b();
      long var11 = b ^ 91624050379137L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[18];
      int var18 = 0;
      String var17 = "íUm\u000b\u009c\u0004#\u009c\u0002\u009fß\u000beÊ\u0010Ü\u0016#Ú\u009b\u0012@\u000bè [Ïj3ÎÝEc\u009f»\u0093\t\u0090\u0003üÐP¤r\u0011ê®¬7\u0017õ¨µçU|¯\u0018Ljà&Ïp\u0089¾B³ÓT\u0082*wf2ú\u0084\u009e\u0099¼(Y\u0018ºo\u009b°\u0082\u008dêN\u00885/Iø\r^7\u0004ëÍg2\u0088Y\u007f õ}èÜ\u0015á{\u0084£v\u0010\u0086ºs\u001a¨±*ü^u[ZÅ;?G\u00803Û\u0010õ\u0018£ä*:¥Q\r\u0096²§ö¡\u001a\u0014\u009ehþò\u0094\u000f%{£a «ærÂ¯\u00ad½±\u009bå\u009f´°Æ{\u00077¶`´BË¶C9~\u0088N\bÎ1?\u0010Ú\u009c\u00000ÄÿÖSRV\u0002ó\tÔG<\u0010É|\u0012 \u001aHD\b\u0001>Î\u008daþs¼ \u0092õÜ xB\u0001\u0019] Ñ\u00ad\u0004C\u0010µÓ\u0013õ½\u008fgá\u0091îô\u009a\u0018>\u007f+Ö\u0010üµ,+Ù(ðH³8\u0001\u008f+µ¶\u0007(´:%O\u009aÔ\u001541NWâú¦³uy{Ï'PÙI\u0001¦\u00007dð\u007f$ñ\u0007Ð¹P\u001fÕgÇ\u0010\u0096³Q\u008d®Ü\u0001\u0096Î\u0016è¨\u00admh\u0097 \u00ad«\u0006c`\u0005K<\u008cxê¿\u008aW]\u0088\u008ao§÷J:ö\u0002¿cõ\rF»¤& \u0086\"3\u0081\u0082UÏ½]$D¯2´uÊ\u009b\fc²P>jðñðì\"\u000f\u0085Ô\u0084\u0018ÐV\bG\u0089\u0011\u0015\u0004'àpBU\u0091á×h¨ö'?¾4×";
      int var19 = "íUm\u000b\u009c\u0004#\u009c\u0002\u009fß\u000beÊ\u0010Ü\u0016#Ú\u009b\u0012@\u000bè [Ïj3ÎÝEc\u009f»\u0093\t\u0090\u0003üÐP¤r\u0011ê®¬7\u0017õ¨µçU|¯\u0018Ljà&Ïp\u0089¾B³ÓT\u0082*wf2ú\u0084\u009e\u0099¼(Y\u0018ºo\u009b°\u0082\u008dêN\u00885/Iø\r^7\u0004ëÍg2\u0088Y\u007f õ}èÜ\u0015á{\u0084£v\u0010\u0086ºs\u001a¨±*ü^u[ZÅ;?G\u00803Û\u0010õ\u0018£ä*:¥Q\r\u0096²§ö¡\u001a\u0014\u009ehþò\u0094\u000f%{£a «ærÂ¯\u00ad½±\u009bå\u009f´°Æ{\u00077¶`´BË¶C9~\u0088N\bÎ1?\u0010Ú\u009c\u00000ÄÿÖSRV\u0002ó\tÔG<\u0010É|\u0012 \u001aHD\b\u0001>Î\u008daþs¼ \u0092õÜ xB\u0001\u0019] Ñ\u00ad\u0004C\u0010µÓ\u0013õ½\u008fgá\u0091îô\u009a\u0018>\u007f+Ö\u0010üµ,+Ù(ðH³8\u0001\u008f+µ¶\u0007(´:%O\u009aÔ\u001541NWâú¦³uy{Ï'PÙI\u0001¦\u00007dð\u007f$ñ\u0007Ð¹P\u001fÕgÇ\u0010\u0096³Q\u008d®Ü\u0001\u0096Î\u0016è¨\u00admh\u0097 \u00ad«\u0006c`\u0005K<\u008cxê¿\u008aW]\u0088\u008ao§÷J:ö\u0002¿cõ\rF»¤& \u0086\"3\u0081\u0082UÏ½]$D¯2´uÊ\u009b\fc²P>jðñðì\"\u000f\u0085Ô\u0084\u0018ÐV\bG\u0089\u0011\u0015\u0004'àpBU\u0091á×h¨ö'?¾4×"
         .length();
      char var16 = 24;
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
                     d = new String[18];
                     8 = a<"h">(20714, 8149754161003803174L ^ var11);
                     9 = a<"h">(2448, 8545538355865643858L ^ var11);
                     0 = a<"h">(8681, 3468744450324644653L ^ var11);
                     7 = a<"h">(25810, 4377083769287869969L ^ var11);
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[12];
                     int var3 = 0;
                     String var4 = "Ù\u001bpbt\u0090\u008d¬u\u0088Ù§ \u0001Ô\u0080+VÃX\u0004!þ\u0019\u0088e\u008a\u0094bL\u007f\u009f\u0017\u0006ZØ×¿y\u001dj\u0017dÖ¼]¯í\u009a\u008dòÈ\u0080É)b¬bå|gê\u0094oô\u001fà¤ÓCbÎ¹ú\u009fÐË`pz";
                     int var5 = "Ù\u001bpbt\u0090\u008d¬u\u0088Ù§ \u0001Ô\u0080+VÃX\u0004!þ\u0019\u0088e\u008a\u0094bL\u007f\u009f\u0017\u0006ZØ×¿y\u001dj\u0017dÖ¼]¯í\u009a\u008dòÈ\u0080É)b¬bå|gê\u0094oô\u001fà¤ÓCbÎ¹ú\u009fÐË`pz"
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
                                    j = new Integer[12];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "`ñHØÝÁv¿Ô!\u0094\u0006ÖÊ9®";
                                 var5 = "`ñHØÝÁv¿Ô!\u0094\u0006ÖÊ9®".length();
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

                  var17 = "7\u0090m\u0013£õ\u0089Î`\u008cP\u008b£`\u0092B ¸\u007f0Ï8â\u0017± ²vë\u0015êI`v\u0003÷¬ãN\u0005tû÷\u0086ö\u008c\u008dr2";
                  var19 = "7\u0090m\u0013£õ\u0089Î`\u008cP\u008b£`\u0092B ¸\u007f0Ï8â\u0017± ²vë\u0015êI`v\u0003÷¬ãN\u0005tû÷\u0086ö\u008c\u008dr2".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static PatternSyntaxException a(PatternSyntaxException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = (int)Constants.ci<"c",2983>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26959>()) ^ (int)Constants.ci<"c",2984>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",15476>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15477>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",15478>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",15479>());
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static native Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",15480>() + (String)Constants.cs<"c",15481>() + var1 + (String)Constants.cs<"c",15482>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26960>()) ^ (int)Constants.ci<"c",2985>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15483>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15484>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15485>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2986>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2987>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2988>()) << 8
            | var10[7] & (int)Constants.ci<"c",2989>();
         j[var3] = var15;
      }

      return j[var3];
   }

   private static native int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3);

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
            (String)Constants.cs<"c",15486>() + (String)Constants.cs<"c",15487>() + var1 + (String)Constants.cs<"c",15488>() + var2.toString(), var5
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
               case 0 -> 3;
               case 1 -> 61;
               case 2 -> 2;
               case 3 -> 21;
               case 4 -> 13;
               case 5 -> 17;
               case 6 -> 60;
               case 7 -> 11;
               case 8 -> 59;
               case 9 -> 25;
               case 10 -> 47;
               case 11 -> 58;
               case 12 -> 28;
               case 13 -> 1;
               case 14 -> 63;
               case 15 -> 48;
               case 16 -> 41;
               case 17 -> 42;
               case 18 -> 32;
               case 19 -> 62;
               case 20 -> 52;
               case 21 -> 4;
               case 22 -> 35;
               case 23 -> 5;
               case 24 -> 18;
               case 25 -> 0;
               case 26 -> 19;
               case 27 -> 12;
               case 28 -> 14;
               case 29 -> 53;
               case 30 -> 34;
               case 31 -> 57;
               case 32 -> 23;
               case 33 -> 33;
               case 34 -> 51;
               case 35 -> 55;
               case 36 -> 43;
               case 37 -> 9;
               case 38 -> 8;
               case 39 -> 49;
               case 40 -> 37;
               case 41 -> 27;
               case 42 -> 45;
               case 43 -> 29;
               case 44 -> 46;
               case 45 -> 10;
               case 46 -> 44;
               case 47 -> 7;
               case 48 -> 22;
               case 49 -> 54;
               case 50 -> 50;
               case 51 -> 40;
               case 52 -> 36;
               case 53 -> 39;
               case 54 -> 6;
               case 55 -> 16;
               case 56 -> 56;
               case 57 -> 15;
               case 58 -> 30;
               case 59 -> 31;
               case 60 -> 38;
               case 61 -> 20;
               case 62 -> 24;
               default -> 26;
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
      o[0] = (String)Constants.cs<"c",15489>();
      var10000[1] = int.class;
      p[1] = (String)Constants.cs<"c",15490>();
      var10000[2] = (String)Constants.cs<"c",15491>();
      var10000[3] = (String)Constants.cs<"c",15492>();
      var10000[4] = boolean.class;
      p[4] = (String)Constants.cs<"c",15493>();
      var10000[5] = (String)Constants.cs<"c",15494>();
      var10000[6] = (String)Constants.cs<"c",15495>();
      var10000[7] = (String)Constants.cs<"c",15496>();
      var10000[8] = (String)Constants.cs<"c",15497>();
      var10000[9] = (String)Constants.cs<"c",15498>();
      var10000[10] = (String)Constants.cs<"c",15499>();
      var10000[11] = (String)Constants.cs<"c",15500>();
      var10000[12] = (String)Constants.cs<"c",15501>();
      var10000[13] = (String)Constants.cs<"c",15502>();
      var10000[14] = void.class;
      p[14] = (String)Constants.cs<"c",15503>();
      var10000[15] = (String)Constants.cs<"c",15504>();
      var10000[16] = (String)Constants.cs<"c",15505>();
      var10000[17] = (String)Constants.cs<"c",15506>();
      var10000[18] = (String)Constants.cs<"c",15507>();
      var10000[19] = (String)Constants.cs<"c",15508>();
      var10000[20] = (String)Constants.cs<"c",15509>();
      var10000[21] = (String)Constants.cs<"c",15510>();
      var10000[22] = (String)Constants.cs<"c",15511>();
      var10000[23] = (String)Constants.cs<"c",15512>();
      var10000[24] = (String)Constants.cs<"c",15513>();
      var10000[25] = (String)Constants.cs<"c",15514>();
      var10000[26] = (String)Constants.cs<"c",15515>();
      var10000[27] = (String)Constants.cs<"c",15516>();
      var10000[28] = (String)Constants.cs<"c",15517>();
      var10000[29] = (String)Constants.cs<"c",15518>();
      var10000[30] = (String)Constants.cs<"c",15519>();
      var10000[31] = (String)Constants.cs<"c",15520>();
      var10000[32] = (String)Constants.cs<"c",15521>();
      var10000[33] = char.class;
      p[33] = (String)Constants.cs<"c",15522>();
      var10000[34] = (String)Constants.cs<"c",15523>();
      var10000[35] = (String)Constants.cs<"c",15524>();
      var10000[36] = (String)Constants.cs<"c",15525>();
      var10000[37] = (String)Constants.cs<"c",15526>();
      var10000[38] = (String)Constants.cs<"c",15527>();
      var10000[39] = (String)Constants.cs<"c",15528>();
      var10000[40] = (String)Constants.cs<"c",15529>();
      var10000[41] = (String)Constants.cs<"c",15530>();
      var10000[42] = (String)Constants.cs<"c",15531>();
      var10000[43] = (String)Constants.cs<"c",15532>();
      var10000[44] = (String)Constants.cs<"c",15533>();
      var10000[45] = (String)Constants.cs<"c",15534>();
      var10000[46] = (String)Constants.cs<"c",15535>();
      var10000[47] = (String)Constants.cs<"c",15536>();
      var10000[48] = (String)Constants.cs<"c",15537>();
      var10000[49] = (String)Constants.cs<"c",15538>();
      var10000[50] = (String)Constants.cs<"c",15539>();
      var10000[51] = (String)Constants.cs<"c",15540>();
      var10000[52] = (String)Constants.cs<"c",15541>();
      var10000[53] = (String)Constants.cs<"c",15542>();
      var10000[54] = (String)Constants.cs<"c",15543>();
      var10000[55] = (String)Constants.cs<"c",15544>();
      var10000[56] = (String)Constants.cs<"c",15545>();
      var10000[57] = (String)Constants.cs<"c",15546>();
      var10000[58] = (String)Constants.cs<"c",15547>();
      var10000[59] = (String)Constants.cs<"c",15548>();
      var10000[60] = (String)Constants.cs<"c",15549>();
      var10000[61] = (String)Constants.cs<"c",15550>();
      var10000[62] = (String)Constants.cs<"c",15551>();
      var10000[63] = (String)Constants.cs<"c",15552>();
      var10000[64] = (String)Constants.cs<"c",15553>();
      var10000[65] = (String)Constants.cs<"c",15554>();
      var10000[66] = (String)Constants.cs<"c",15555>();
      var10000[67] = (String)Constants.cs<"c",15556>();
      var10000[68] = (String)Constants.cs<"c",15557>();
      var10000[69] = (String)Constants.cs<"c",15558>();
      var10000[70] = (String)Constants.cs<"c",15559>();
      var10000[71] = (String)Constants.cs<"c",15560>();
      var10000[72] = (String)Constants.cs<"c",15561>();
      var10000[73] = (String)Constants.cs<"c",15562>();
      var10000[74] = (String)Constants.cs<"c",15563>();
      var10000[75] = (String)Constants.cs<"c",15564>();
      var10000[76] = (String)Constants.cs<"c",15565>();
      var10000[77] = (String)Constants.cs<"c",15566>();
      var10000[78] = (String)Constants.cs<"c",15567>();
      var10000[79] = (String)Constants.cs<"c",15568>();
      var10000[80] = (String)Constants.cs<"c",15569>();
      var10000[81] = (String)Constants.cs<"c",15570>();
      var10000[82] = (String)Constants.cs<"c",15571>();
      var10000[83] = (String)Constants.cs<"c",15572>();
      var10000[84] = (String)Constants.cs<"c",15573>();
      var10000[85] = (String)Constants.cs<"c",15574>();
      var10000[86] = (String)Constants.cs<"c",15575>();
      var10000[87] = (String)Constants.cs<"c",15576>();
      var10000[88] = (String)Constants.cs<"c",15577>();
      var10000[89] = (String)Constants.cs<"c",15578>();
      var10000[90] = (String)Constants.cs<"c",15579>();
      var10000[91] = (String)Constants.cs<"c",15580>();
      var10000[92] = (String)Constants.cs<"c",15581>();
      var10000[93] = (String)Constants.cs<"c",15582>();
      var10000[94] = (String)Constants.cs<"c",15583>();
      var10000[95] = (String)Constants.cs<"c",15584>();
      var10000[96] = (String)Constants.cs<"c",15585>();
      var10000[97] = (String)Constants.cs<"c",15586>();
      var10000[98] = (String)Constants.cs<"c",15587>();
      var10000[99] = (String)Constants.cs<"c",15588>();
      var10000[100] = (String)Constants.cs<"c",15589>();
      var10000[101] = (String)Constants.cs<"c",15590>();
      var10000[102] = (String)Constants.cs<"c",15591>();
      var10000[103] = (String)Constants.cs<"c",15592>();
      var10000[104] = (String)Constants.cs<"c",15593>();
      var10000[105] = (String)Constants.cs<"c",15594>();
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

            if (var12.getName().equals((String)Constants.cs<"c",15595>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",15596>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",26961>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15597>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26962>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",15598>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",15599>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",15600>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26963>(), 0L);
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
         if (var8 != 'I' && var8 != 'B' && var8 != 't' && var8 != 227) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 237) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",15601>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",15602>()))
            .append((String)Constants.cs<"c",15603>())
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
            (String)Constants.cs<"c",15604>() + (String)Constants.cs<"c",15605>() + var1 + (String)Constants.cs<"c",15606>() + var2.toString(), var5
         );
      }
   }
}
