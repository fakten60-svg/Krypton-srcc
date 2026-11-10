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
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2661;
import net.minecraft.class_5250;

public class 5_ extends 5u {
   private static final float 1K = 1.6F;
   private static final float 1 = 1.2F;
   private final 4z 1N;
   private 4X 14;
   private 4j 19;
   private 4j 1w;
   private 4X 1_;
   private 4j 1q;
   private 4X 1I;
   private 4j 13;
   private 49 1j;
   private 4j 1z;
   private 4j 1T;
   private 4X 1U;
   private final int 1k;
   private final int 1d;
   private final Map 1R;
   private final Random 1D;
   private 7e 8;
   private 4W 5;
   private int 12;
   private int 1v;
   private Set 1i;
   private 3Z 1O;
   private ArrayList 1M;
   private int 6;
   private class_2338 17;
   private boolean 1n;
   private boolean 1L;
   private boolean 1A;
   private int 1S;
   private int 1h;
   private int 1C;
   private int 1E;
   private float 1P;
   private float 1g;
   private int 0;
   private int 1Z;
   private boolean 1o;
   private int 85;
   private int 9;
   private float 4;
   private float 3;
   private 5r 2;
   private 5T 1e;
   private static final long b = dev.krypton.d.a(-1484033177072806372L, -3480698144350507160L, MethodHandles.lookup().lookupClass()).a(27566579074348L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long o;
   private static final Object[] p = new Object[413];
   private static final String[] q = new String[413];

   public __/* $VF was: 5_*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",28302>()) & (long)Constants.cl<"c",28303>();
      long var5 = (var1 ^ (long)Constants.cl<"c",28304>()) & (long)Constants.cl<"c",28305>();
      long var7 = (var1 ^ (long)Constants.cl<"c",28306>()) & (long)Constants.cl<"c",28307>();
      super(var5);
      this.1N = new 4z(c<"r">((int)Constants.ci<"c",3080>(), (long)Constants.cl<"c",28308>() ^ var1), var7, new 1c(this, var3));
      this.1k = c<"r">((int)Constants.ci<"c",3081>(), (long)Constants.cl<"c",28309>() ^ var1);
      this.1d = c<"r">(46, (long)Constants.cl<"c",28310>() ^ var1);
      this.1R = new 9o(this, c<"r">((int)Constants.ci<"c",3082>(), (long)Constants.cl<"c",28311>() ^ var1), (float)Constants.cf<"c",352>(), true);
      this.1D = new Random();
      e<"ñ">(this, e<"Õ">((long)Constants.cl<"c",28312>(), var1), (long)Constants.cl<"c",28313>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3083>(), (long)Constants.cl<"c",28314>() ^ var1), (long)Constants.cl<"c",28315>(), var1);
      e<"ñ">(this, (boolean)c<"r">((int)Constants.ci<"c",3084>(), (long)Constants.cl<"c",28316>() ^ var1), (long)Constants.cl<"c",28317>(), var1);
      e<"ñ">(this, (boolean)c<"r">((int)Constants.ci<"c",3085>(), (long)Constants.cl<"c",28318>() ^ var1), (long)Constants.cl<"c",28319>(), var1);
      e<"ñ">(this, (boolean)c<"r">((int)Constants.ci<"c",3086>(), (long)Constants.cl<"c",28320>() ^ var1), (long)Constants.cl<"c",28321>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3087>(), (long)Constants.cl<"c",28322>() ^ var1), (long)Constants.cl<"c",28323>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3088>(), (long)Constants.cl<"c",28324>() ^ var1), (long)Constants.cl<"c",28325>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3089>(), (long)Constants.cl<"c",28326>() ^ var1), (long)Constants.cl<"c",28327>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3090>(), (long)Constants.cl<"c",28328>() ^ var1), (long)Constants.cl<"c",28329>(), var1);
      e<"ñ">(this, (float)Constants.cf<"c",353>(), (long)Constants.cl<"c",28330>(), var1);
      e<"ñ">(this, (float)Constants.cf<"c",354>(), (long)Constants.cl<"c",28331>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3091>(), (long)Constants.cl<"c",28332>() ^ var1), (long)Constants.cl<"c",28333>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3092>(), (long)Constants.cl<"c",28334>() ^ var1), (long)Constants.cl<"c",28335>(), var1);
      e<"ñ">(this, (boolean)c<"r">((int)Constants.ci<"c",3093>(), (long)Constants.cl<"c",28336>() ^ var1), (long)Constants.cl<"c",28337>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3094>(), (long)Constants.cl<"c",28338>() ^ var1), (long)Constants.cl<"c",28339>(), var1);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3095>(), (long)Constants.cl<"c",28340>() ^ var1), (long)Constants.cl<"c",28341>(), var1);
      e<"ñ">(this, (float)Constants.cf<"c",355>(), (long)Constants.cl<"c",28342>(), var1);
      e<"ñ">(this, (float)Constants.cf<"c",356>(), (long)Constants.cl<"c",28343>(), var1);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 4*/();

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 4*/(4a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 0000: getstatic dev/krypton/5_.b J
      // 0003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28344 ]
      // 0006: lxor
      // 0007: lstore 2
      // 0008: lload 2
      // 0009: dup2
      // 000a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28345 ]
      // 000d: lxor
      // 000e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28346 ]
      // 0011: land
      // 0012: lstore 4
      // 0014: dup2
      // 0015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28347 ]
      // 0018: lxor
      // 0019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28348 ]
      // 001c: land
      // 001d: lstore 6
      // 001f: dup2
      // 0020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28349 ]
      // 0023: lxor
      // 0024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28350 ]
      // 0027: land
      // 0028: lstore 8
      // 002a: dup2
      // 002b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28351 ]
      // 002e: lxor
      // 002f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28352 ]
      // 0032: land
      // 0033: lstore 10
      // 0035: dup2
      // 0036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28353 ]
      // 0039: lxor
      // 003a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28354 ]
      // 003d: land
      // 003e: lstore 12
      // 0040: dup2
      // 0041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28355 ]
      // 0044: lxor
      // 0045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28356 ]
      // 0048: land
      // 0049: lstore 14
      // 004b: dup2
      // 004c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28357 ]
      // 004f: lxor
      // 0050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28358 ]
      // 0053: land
      // 0054: lstore 16
      // 0056: dup2
      // 0057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28359 ]
      // 005a: lxor
      // 005b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28360 ]
      // 005e: land
      // 005f: lstore 18
      // 0061: dup2
      // 0062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28361 ]
      // 0065: lxor
      // 0066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28362 ]
      // 0069: land
      // 006a: lstore 20
      // 006c: dup2
      // 006d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28363 ]
      // 0070: lxor
      // 0071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28364 ]
      // 0074: land
      // 0075: lstore 22
      // 0077: dup2
      // 0078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28365 ]
      // 007b: lxor
      // 007c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28366 ]
      // 007f: land
      // 0080: dup2
      // 0081: bipush 48
      // 0083: lushr
      // 0084: l2i
      // 0085: istore 24
      // 0087: dup2
      // 0088: bipush 16
      // 008a: lshl
      // 008b: bipush 48
      // 008d: lushr
      // 008e: l2i
      // 008f: istore 25
      // 0091: dup2
      // 0092: bipush 32
      // 0094: lshl
      // 0095: bipush 32
      // 0097: lushr
      // 0098: l2i
      // 0099: istore 26
      // 009b: pop2
      // 009c: dup2
      // 009d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28367 ]
      // 00a0: lxor
      // 00a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28368 ]
      // 00a4: land
      // 00a5: lstore 27
      // 00a7: dup2
      // 00a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28369 ]
      // 00ab: lxor
      // 00ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28370 ]
      // 00af: land
      // 00b0: lstore 29
      // 00b2: dup2
      // 00b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28371 ]
      // 00b6: lxor
      // 00b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28372 ]
      // 00ba: land
      // 00bb: lstore 31
      // 00bd: dup2
      // 00be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28373 ]
      // 00c1: lxor
      // 00c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28374 ]
      // 00c5: land
      // 00c6: lstore 33
      // 00c8: dup2
      // 00c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28375 ]
      // 00cc: lxor
      // 00cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28376 ]
      // 00d0: land
      // 00d1: lstore 35
      // 00d3: dup2
      // 00d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28377 ]
      // 00d7: lxor
      // 00d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28378 ]
      // 00db: land
      // 00dc: lstore 37
      // 00de: pop2
      // 00df: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 00e2: astore 39
      // 00e4: aload 0
      // 00e5: aload 39
      // 00e7: ifnonnull 010e
      // 00ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28379 ]
      // 00ed: lload 2
      // 00ee: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28380 ]
      // 00f6: lload 2
      // 00f7: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00fc: ifnull 012f
      // 00ff: goto 0106
      // 0102: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0105: athrow
      // 0106: aload 0
      // 0107: goto 010e
      // 010a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 010d: athrow
      // 010e: aload 39
      // 0110: ifnonnull 0135
      // 0113: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28381 ]
      // 0116: lload 2
      // 0117: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28382 ]
      // 011f: lload 2
      // 0120: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0125: ifnonnull 0134
      // 0128: goto 012f
      // 012b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 012e: athrow
      // 012f: return
      // 0130: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0133: athrow
      // 0134: aload 0
      // 0135: aload 39
      // 0137: ifnonnull 01c5
      // 013a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28383 ]
      // 013d: lload 2
      // 013e: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0143: ifgt 01ae
      // 0146: goto 014d
      // 0149: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 014c: athrow
      // 014d: aload 0
      // 014e: lload 20
      // 0150: bipush 1
      // 0151: anewarray 411
      // 0154: dup_x2
      // 0155: dup_x2
      // 0156: pop
      // 0157: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 015a: bipush 0
      // 015b: swap
      // 015c: aastore
      // 015d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28384 ]
      // 0160: lload 2
      // 0161: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0166: aload 0
      // 0167: aload 0
      // 0168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28385 ]
      // 016b: lload 2
      // 016c: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0171: lload 22
      // 0173: dup2_x1
      // 0174: pop2
      // 0175: bipush 2
      // 0176: anewarray 411
      // 0179: dup_x1
      // 017a: swap
      // 017b: bipush 1
      // 017c: swap
      // 017d: aastore
      // 017e: dup_x2
      // 017f: dup_x2
      // 0180: pop
      // 0181: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0184: bipush 0
      // 0185: swap
      // 0186: aastore
      // 0187: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28386 ]
      // 018a: lload 2
      // 018b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0190: aload 0
      // 0191: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3096 ]
      // 0194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28387 ]
      // 0197: lload 2
      // 0198: lxor
      // 0199: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28388 ]
      // 01a1: lload 2
      // 01a2: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a7: goto 01ae
      // 01aa: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 01ad: athrow
      // 01ae: aload 0
      // 01af: dup
      // 01b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28389 ]
      // 01b3: lload 2
      // 01b4: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b9: bipush 1
      // 01ba: isub
      // 01bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28390 ]
      // 01be: lload 2
      // 01bf: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c4: aload 0
      // 01c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28391 ]
      // 01c8: lload 2
      // 01c9: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28392 ]
      // 01d1: lload 2
      // 01d2: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d7: bipush 3
      // 01d8: imul
      // 01d9: bipush 1
      // 01da: iadd
      // 01db: istore 40
      // 01dd: aload 0
      // 01de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28393 ]
      // 01e1: lload 2
      // 01e2: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28394 ]
      // 01ea: lload 2
      // 01eb: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f0: bipush 3
      // 01f1: imul
      // 01f2: bipush 1
      // 01f3: iadd
      // 01f4: istore 41
      // 01f6: aload 0
      // 01f7: aload 39
      // 01f9: ifnonnull 0243
      // 01fc: new net/minecraft/class_2338
      // 01ff: dup
      // 0200: iload 40
      // 0202: aload 0
      // 0203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28395 ]
      // 0206: lload 2
      // 0207: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28396 ]
      // 020f: lload 2
      // 0210: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28397 ]
      // 0218: lload 2
      // 0219: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021e: d2i
      // 021f: iload 41
      // 0221: invokespecial net/minecraft/class_2338.<init> (III)V
      // 0224: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28398 ]
      // 0227: lload 2
      // 0228: invokedynamic ñ (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022d: aload 0
      // 022e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28399 ]
      // 0231: lload 2
      // 0232: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0237: ifnonnull 0242
      // 023a: goto 0241
      // 023d: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0240: athrow
      // 0241: return
      // 0242: aload 0
      // 0243: aload 39
      // 0245: ifnonnull 02e8
      // 0248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28400 ]
      // 024b: lload 2
      // 024c: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/5r; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0251: lload 27
      // 0253: bipush 1
      // 0254: anewarray 411
      // 0257: dup_x2
      // 0258: dup_x2
      // 0259: pop
      // 025a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 025d: bipush 0
      // 025e: swap
      // 025f: aastore
      // 0260: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28401 ]
      // 0263: lload 2
      // 0264: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0269: ifeq 02e7
      // 026c: goto 0273
      // 026f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0272: athrow
      // 0273: aload 0
      // 0274: aload 39
      // 0276: ifnonnull 02e8
      // 0279: goto 0280
      // 027c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 027f: athrow
      // 0280: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28402 ]
      // 0283: lload 2
      // 0284: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/5r; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0289: lload 4
      // 028b: bipush 1
      // 028c: anewarray 411
      // 028f: dup_x2
      // 0290: dup_x2
      // 0291: pop
      // 0292: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0295: bipush 0
      // 0296: swap
      // 0297: aastore
      // 0298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28403 ]
      // 029b: lload 2
      // 029c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a1: ifeq 02e7
      // 02a4: goto 02ab
      // 02a7: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02aa: athrow
      // 02ab: aload 0
      // 02ac: iload 24
      // 02ae: i2s
      // 02af: iload 25
      // 02b1: i2c
      // 02b2: iload 26
      // 02b4: bipush 1
      // 02b5: bipush 4
      // 02b6: anewarray 411
      // 02b9: dup_x1
      // 02ba: swap
      // 02bb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 02be: bipush 3
      // 02bf: swap
      // 02c0: aastore
      // 02c1: dup_x1
      // 02c2: swap
      // 02c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 02c6: bipush 2
      // 02c7: swap
      // 02c8: aastore
      // 02c9: dup_x1
      // 02ca: swap
      // 02cb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 02ce: bipush 1
      // 02cf: swap
      // 02d0: aastore
      // 02d1: dup_x1
      // 02d2: swap
      // 02d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 02d6: bipush 0
      // 02d7: swap
      // 02d8: aastore
      // 02d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28404 ]
      // 02dc: lload 2
      // 02dd: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e2: return
      // 02e3: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02e6: athrow
      // 02e7: aload 0
      // 02e8: aload 39
      // 02ea: ifnonnull 036c
      // 02ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28405 ]
      // 02f0: lload 2
      // 02f1: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f6: ifle 0352
      // 02f9: goto 0300
      // 02fc: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02ff: athrow
      // 0300: aload 0
      // 0301: iload 24
      // 0303: i2s
      // 0304: iload 25
      // 0306: i2c
      // 0307: iload 26
      // 0309: bipush 1
      // 030a: bipush 4
      // 030b: anewarray 411
      // 030e: dup_x1
      // 030f: swap
      // 0310: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0313: bipush 3
      // 0314: swap
      // 0315: aastore
      // 0316: dup_x1
      // 0317: swap
      // 0318: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 031b: bipush 2
      // 031c: swap
      // 031d: aastore
      // 031e: dup_x1
      // 031f: swap
      // 0320: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0323: bipush 1
      // 0324: swap
      // 0325: aastore
      // 0326: dup_x1
      // 0327: swap
      // 0328: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 032b: bipush 0
      // 032c: swap
      // 032d: aastore
      // 032e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28406 ]
      // 0331: lload 2
      // 0332: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0337: aload 0
      // 0338: dup
      // 0339: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28407 ]
      // 033c: lload 2
      // 033d: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0342: bipush 1
      // 0343: isub
      // 0344: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28408 ]
      // 0347: lload 2
      // 0348: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034d: return
      // 034e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0351: athrow
      // 0352: aload 0
      // 0353: lload 12
      // 0355: bipush 1
      // 0356: anewarray 411
      // 0359: dup_x2
      // 035a: dup_x2
      // 035b: pop
      // 035c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 035f: bipush 0
      // 0360: swap
      // 0361: aastore
      // 0362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28409 ]
      // 0365: lload 2
      // 0366: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036b: aload 0
      // 036c: aload 39
      // 036e: ifnonnull 091c
      // 0371: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28410 ]
      // 0374: lload 2
      // 0375: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037a: lload 10
      // 037c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28411 ]
      // 037f: lload 2
      // 0380: invokedynamic e (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0385: ifeq 091b
      // 0388: goto 038f
      // 038b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 038e: athrow
      // 038f: aload 0
      // 0390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28412 ]
      // 0393: lload 2
      // 0394: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0399: lload 33
      // 039b: bipush 1
      // 039c: anewarray 411
      // 039f: dup_x2
      // 03a0: dup_x2
      // 03a1: pop
      // 03a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03a5: bipush 0
      // 03a6: swap
      // 03a7: aastore
      // 03a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28413 ]
      // 03ab: lload 2
      // 03ac: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b1: bipush 1
      // 03b2: isub
      // 03b3: istore 42
      // 03b5: aload 0
      // 03b6: aload 39
      // 03b8: ifnonnull 0872
      // 03bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28414 ]
      // 03be: lload 2
      // 03bf: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28415 ]
      // 03c7: lload 2
      // 03c8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28416 ]
      // 03d0: lload 2
      // 03d1: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d6: iload 42
      // 03d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28417 ]
      // 03db: lload 2
      // 03dc: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28418 ]
      // 03e4: lload 2
      // 03e5: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28419 ]
      // 03ed: lload 2
      // 03ee: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f3: ifne 0871
      // 03f6: goto 03fd
      // 03f9: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03fc: athrow
      // 03fd: aload 0
      // 03fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28420 ]
      // 0401: lload 2
      // 0402: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0407: aload 39
      // 0409: ifnonnull 04c4
      // 040c: goto 0413
      // 040f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0412: athrow
      // 0413: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3097 ]
      // 0416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28421 ]
      // 0419: lload 2
      // 041a: lxor
      // 041b: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0420: if_icmpge 0465
      // 0423: goto 042a
      // 0426: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0429: athrow
      // 042a: aload 0
      // 042b: aload 39
      // 042d: ifnonnull 04a0
      // 0430: goto 0437
      // 0433: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0436: athrow
      // 0437: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28422 ]
      // 043a: lload 2
      // 043b: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0440: ifne 0465
      // 0443: goto 044a
      // 0446: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0449: athrow
      // 044a: aload 0
      // 044b: dup
      // 044c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28423 ]
      // 044f: lload 2
      // 0450: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0455: bipush 1
      // 0456: iadd
      // 0457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28424 ]
      // 045a: lload 2
      // 045b: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0460: return
      // 0461: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0464: athrow
      // 0465: aload 0
      // 0466: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3098 ]
      // 0469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28425 ]
      // 046c: lload 2
      // 046d: lxor
      // 046e: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0473: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28426 ]
      // 0476: lload 2
      // 0477: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047c: aload 0
      // 047d: aload 39
      // 047f: ifnonnull 04f3
      // 0482: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3099 ]
      // 0485: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28427 ]
      // 0488: lload 2
      // 0489: lxor
      // 048a: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28428 ]
      // 0492: lload 2
      // 0493: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0498: aload 0
      // 0499: goto 04a0
      // 049c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 049f: athrow
      // 04a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28429 ]
      // 04a3: lload 2
      // 04a4: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28430 ]
      // 04ac: lload 2
      // 04ad: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28431 ]
      // 04b5: lload 2
      // 04b6: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28432 ]
      // 04be: lload 2
      // 04bf: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c4: iload 42
      // 04c6: if_icmpeq 04f2
      // 04c9: lload 29
      // 04cb: iload 42
      // 04cd: bipush 2
      // 04ce: anewarray 411
      // 04d1: dup_x1
      // 04d2: swap
      // 04d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04d6: bipush 1
      // 04d7: swap
      // 04d8: aastore
      // 04d9: dup_x2
      // 04da: dup_x2
      // 04db: pop
      // 04dc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04df: bipush 0
      // 04e0: swap
      // 04e1: aastore
      // 04e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28433 ]
      // 04e5: lload 2
      // 04e6: invokedynamic L (Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04eb: goto 04f2
      // 04ee: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04f1: athrow
      // 04f2: aload 0
      // 04f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28434 ]
      // 04f6: lload 2
      // 04f7: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28435 ]
      // 04ff: lload 2
      // 0500: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0505: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28436 ]
      // 0508: lload 2
      // 0509: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050e: astore 44
      // 0510: aload 39
      // 0512: ifnonnull 058d
      // 0515: aload 44
      // 0517: instanceof net/minecraft/class_1707
      // 051a: ifeq 0546
      // 051d: goto 0524
      // 0520: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0523: athrow
      // 0524: aload 44
      // 0526: checkcast net/minecraft/class_1707
      // 0529: astore 43
      // 052b: aload 43
      // 052d: aload 39
      // 052f: ifnonnull 0590
      // 0532: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28437 ]
      // 0535: lload 2
      // 0536: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053b: bipush 3
      // 053c: if_icmpeq 058e
      // 053f: goto 0546
      // 0542: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0545: athrow
      // 0546: aload 0
      // 0547: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28438 ]
      // 054a: lload 2
      // 054b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0550: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28439 ]
      // 0553: lload 2
      // 0554: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0559: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3100 ]
      // 055c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28440 ]
      // 055f: lload 2
      // 0560: lxor
      // 0561: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0566: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28441 ]
      // 0569: lload 2
      // 056a: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056f: aload 0
      // 0570: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3101 ]
      // 0573: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28442 ]
      // 0576: lload 2
      // 0577: lxor
      // 0578: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28443 ]
      // 0580: lload 2
      // 0581: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0586: goto 058d
      // 0589: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 058c: athrow
      // 058d: return
      // 058e: aload 43
      // 0590: aload 39
      // 0592: ifnonnull 0659
      // 0595: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3102 ]
      // 0598: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28444 ]
      // 059b: lload 2
      // 059c: lxor
      // 059d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28445 ]
      // 05a5: lload 2
      // 05a6: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28446 ]
      // 05ae: lload 2
      // 05af: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28447 ]
      // 05b7: lload 2
      // 05b8: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28448 ]
      // 05c0: lload 2
      // 05c1: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c6: ifeq 0657
      // 05c9: goto 05d0
      // 05cc: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05cf: athrow
      // 05d0: aload 0
      // 05d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28449 ]
      // 05d4: lload 2
      // 05d5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28450 ]
      // 05dd: lload 2
      // 05de: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e3: aload 0
      // 05e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28451 ]
      // 05e7: lload 2
      // 05e8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28452 ]
      // 05f0: lload 2
      // 05f1: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28453 ]
      // 05f9: lload 2
      // 05fa: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28454 ]
      // 0602: lload 2
      // 0603: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0608: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3103 ]
      // 060b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28455 ]
      // 060e: lload 2
      // 060f: lxor
      // 0610: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0615: bipush 0
      // 0616: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28456 ]
      // 0619: lload 2
      // 061a: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061f: aload 0
      // 0620: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28457 ]
      // 0623: lload 2
      // 0624: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0629: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28458 ]
      // 062c: lload 2
      // 062d: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0632: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28459 ]
      // 0635: lload 2
      // 0636: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063b: aload 0
      // 063c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3104 ]
      // 063f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28460 ]
      // 0642: lload 2
      // 0643: lxor
      // 0644: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0649: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28461 ]
      // 064c: lload 2
      // 064d: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0652: return
      // 0653: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0656: athrow
      // 0657: aload 43
      // 0659: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3105 ]
      // 065c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28462 ]
      // 065f: lload 2
      // 0660: lxor
      // 0661: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0666: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28463 ]
      // 0669: lload 2
      // 066a: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28464 ]
      // 0672: lload 2
      // 0673: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0678: aload 39
      // 067a: ifnonnull 0794
      // 067d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28465 ]
      // 0680: lload 2
      // 0681: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0686: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28466 ]
      // 0689: lload 2
      // 068a: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068f: ifeq 0720
      // 0692: goto 0699
      // 0695: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0698: athrow
      // 0699: aload 0
      // 069a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28467 ]
      // 069d: lload 2
      // 069e: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28468 ]
      // 06a6: lload 2
      // 06a7: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ac: aload 0
      // 06ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28469 ]
      // 06b0: lload 2
      // 06b1: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28470 ]
      // 06b9: lload 2
      // 06ba: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28471 ]
      // 06c2: lload 2
      // 06c3: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28472 ]
      // 06cb: lload 2
      // 06cc: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3106 ]
      // 06d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28473 ]
      // 06d7: lload 2
      // 06d8: lxor
      // 06d9: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06de: bipush 0
      // 06df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28474 ]
      // 06e2: lload 2
      // 06e3: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e8: aload 0
      // 06e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28475 ]
      // 06ec: lload 2
      // 06ed: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28476 ]
      // 06f5: lload 2
      // 06f6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28477 ]
      // 06fe: lload 2
      // 06ff: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0704: aload 0
      // 0705: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3107 ]
      // 0708: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28478 ]
      // 070b: lload 2
      // 070c: lxor
      // 070d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0712: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28479 ]
      // 0715: lload 2
      // 0716: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071b: return
      // 071c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 071f: athrow
      // 0720: aload 0
      // 0721: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28480 ]
      // 0724: lload 2
      // 0725: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072a: aload 39
      // 072c: ifnonnull 083a
      // 072f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28481 ]
      // 0732: lload 2
      // 0733: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0738: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28482 ]
      // 073b: lload 2
      // 073c: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0741: new net/minecraft/class_2846
      // 0744: dup
      // 0745: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28483 ]
      // 0748: lload 2
      // 0749: invokedynamic Õ (JJ)Lnet/minecraft/class_2846$class_2847; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28484 ]
      // 0751: lload 2
      // 0752: invokedynamic Õ (JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0757: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28485 ]
      // 075a: lload 2
      // 075b: invokedynamic Õ (JJ)Lnet/minecraft/class_2350; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0760: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 0763: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28486 ]
      // 0766: lload 2
      // 0767: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076c: aload 43
      // 076e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3108 ]
      // 0771: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28487 ]
      // 0774: lload 2
      // 0775: lxor
      // 0776: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28488 ]
      // 077e: lload 2
      // 077f: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0784: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28489 ]
      // 0787: lload 2
      // 0788: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078d: goto 0794
      // 0790: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0793: athrow
      // 0794: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28490 ]
      // 0797: lload 2
      // 0798: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28491 ]
      // 07a0: lload 2
      // 07a1: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a6: ifeq 0830
      // 07a9: aload 0
      // 07aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28492 ]
      // 07ad: lload 2
      // 07ae: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28493 ]
      // 07b6: lload 2
      // 07b7: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07bc: aload 0
      // 07bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28494 ]
      // 07c0: lload 2
      // 07c1: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28495 ]
      // 07c9: lload 2
      // 07ca: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28496 ]
      // 07d2: lload 2
      // 07d3: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28497 ]
      // 07db: lload 2
      // 07dc: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3109 ]
      // 07e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28498 ]
      // 07e7: lload 2
      // 07e8: lxor
      // 07e9: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07ee: bipush 0
      // 07ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28499 ]
      // 07f2: lload 2
      // 07f3: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f8: aload 0
      // 07f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28500 ]
      // 07fc: lload 2
      // 07fd: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0802: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28501 ]
      // 0805: lload 2
      // 0806: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28502 ]
      // 080e: lload 2
      // 080f: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0814: aload 0
      // 0815: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3110 ]
      // 0818: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28503 ]
      // 081b: lload 2
      // 081c: lxor
      // 081d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0822: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28504 ]
      // 0825: lload 2
      // 0826: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082b: return
      // 082c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 082f: athrow
      // 0830: aload 0
      // 0831: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28505 ]
      // 0834: lload 2
      // 0835: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28506 ]
      // 083d: lload 2
      // 083e: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0843: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3111 ]
      // 0846: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28507 ]
      // 0849: lload 2
      // 084a: lxor
      // 084b: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0850: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28508 ]
      // 0853: lload 2
      // 0854: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0859: aload 0
      // 085a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3112 ]
      // 085d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28509 ]
      // 0860: lload 2
      // 0861: lxor
      // 0862: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0867: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28510 ]
      // 086a: lload 2
      // 086b: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0870: return
      // 0871: aload 0
      // 0872: aload 39
      // 0874: ifnonnull 091c
      // 0877: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28511 ]
      // 087a: lload 2
      // 087b: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0880: ifeq 091b
      // 0883: goto 088a
      // 0886: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0889: athrow
      // 088a: aload 0
      // 088b: aload 39
      // 088d: ifnonnull 0905
      // 0890: goto 0897
      // 0893: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0896: athrow
      // 0897: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28512 ]
      // 089a: lload 2
      // 089b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28513 ]
      // 08a3: lload 2
      // 08a4: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a9: ifnull 08ed
      // 08ac: goto 08b3
      // 08af: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08b2: athrow
      // 08b3: aload 0
      // 08b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28514 ]
      // 08b7: lload 2
      // 08b8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28515 ]
      // 08c0: lload 2
      // 08c1: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28516 ]
      // 08c9: lload 2
      // 08ca: invokedynamic e (Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08cf: aload 0
      // 08d0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3113 ]
      // 08d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28517 ]
      // 08d6: lload 2
      // 08d7: lxor
      // 08d8: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28518 ]
      // 08e0: lload 2
      // 08e1: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e6: goto 08ed
      // 08e9: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08ec: athrow
      // 08ed: aload 0
      // 08ee: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3114 ]
      // 08f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28519 ]
      // 08f4: lload 2
      // 08f5: lxor
      // 08f6: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28520 ]
      // 08fe: lload 2
      // 08ff: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0904: aload 0
      // 0905: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3115 ]
      // 0908: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28521 ]
      // 090b: lload 2
      // 090c: lxor
      // 090d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0912: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28522 ]
      // 0915: lload 2
      // 0916: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091b: aload 0
      // 091c: aload 39
      // 091e: ifnonnull 110b
      // 0921: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28523 ]
      // 0924: lload 2
      // 0925: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092a: ifeq 110a
      // 092d: goto 0934
      // 0930: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0933: athrow
      // 0934: aload 0
      // 0935: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28524 ]
      // 0938: lload 2
      // 0939: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093e: lload 33
      // 0940: bipush 1
      // 0941: anewarray 411
      // 0944: dup_x2
      // 0945: dup_x2
      // 0946: pop
      // 0947: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 094a: bipush 0
      // 094b: swap
      // 094c: aastore
      // 094d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28525 ]
      // 0950: lload 2
      // 0951: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0956: bipush 1
      // 0957: isub
      // 0958: istore 42
      // 095a: aload 0
      // 095b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28526 ]
      // 095e: lload 2
      // 095f: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0964: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28527 ]
      // 0967: lload 2
      // 0968: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28528 ]
      // 0970: lload 2
      // 0971: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0976: iload 42
      // 0978: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28529 ]
      // 097b: lload 2
      // 097c: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0981: astore 43
      // 0983: aload 0
      // 0984: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28530 ]
      // 0987: lload 2
      // 0988: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28531 ]
      // 0990: lload 2
      // 0991: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0996: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28532 ]
      // 0999: lload 2
      // 099a: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28533 ]
      // 09a2: lload 2
      // 09a3: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a8: aload 39
      // 09aa: ifnonnull 09f6
      // 09ad: iload 42
      // 09af: if_icmpeq 09e2
      // 09b2: goto 09b9
      // 09b5: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09b8: athrow
      // 09b9: lload 29
      // 09bb: iload 42
      // 09bd: bipush 2
      // 09be: anewarray 411
      // 09c1: dup_x1
      // 09c2: swap
      // 09c3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09c6: bipush 1
      // 09c7: swap
      // 09c8: aastore
      // 09c9: dup_x2
      // 09ca: dup_x2
      // 09cb: pop
      // 09cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09cf: bipush 0
      // 09d0: swap
      // 09d1: aastore
      // 09d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28534 ]
      // 09d5: lload 2
      // 09d6: invokedynamic L (Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09db: goto 09e2
      // 09de: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09e1: athrow
      // 09e2: aload 43
      // 09e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28535 ]
      // 09e7: lload 2
      // 09e8: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28536 ]
      // 09f0: lload 2
      // 09f1: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f6: ifne 0e41
      // 09f9: aload 0
      // 09fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28537 ]
      // 09fd: lload 2
      // 09fe: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28538 ]
      // 0a06: lload 2
      // 0a07: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28539 ]
      // 0a0f: lload 2
      // 0a10: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a15: astore 45
      // 0a17: aload 39
      // 0a19: ifnonnull 0a94
      // 0a1c: aload 45
      // 0a1e: instanceof net/minecraft/class_1707
      // 0a21: ifeq 0a4d
      // 0a24: goto 0a2b
      // 0a27: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a2a: athrow
      // 0a2b: aload 45
      // 0a2d: checkcast net/minecraft/class_1707
      // 0a30: astore 44
      // 0a32: aload 44
      // 0a34: aload 39
      // 0a36: ifnonnull 0a97
      // 0a39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28540 ]
      // 0a3c: lload 2
      // 0a3d: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a42: bipush 3
      // 0a43: if_icmpeq 0a95
      // 0a46: goto 0a4d
      // 0a49: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a4c: athrow
      // 0a4d: aload 0
      // 0a4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28541 ]
      // 0a51: lload 2
      // 0a52: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a57: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28542 ]
      // 0a5a: lload 2
      // 0a5b: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a60: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3116 ]
      // 0a63: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28543 ]
      // 0a66: lload 2
      // 0a67: lxor
      // 0a68: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28544 ]
      // 0a70: lload 2
      // 0a71: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a76: aload 0
      // 0a77: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3117 ]
      // 0a7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28545 ]
      // 0a7d: lload 2
      // 0a7e: lxor
      // 0a7f: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28546 ]
      // 0a87: lload 2
      // 0a88: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8d: goto 0a94
      // 0a90: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a93: athrow
      // 0a94: return
      // 0a95: aload 44
      // 0a97: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3118 ]
      // 0a9a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28547 ]
      // 0a9d: lload 2
      // 0a9e: lxor
      // 0a9f: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28548 ]
      // 0aa7: lload 2
      // 0aa8: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aad: aload 39
      // 0aaf: ifnonnull 0b82
      // 0ab2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28549 ]
      // 0ab5: lload 2
      // 0ab6: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0abb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28550 ]
      // 0abe: lload 2
      // 0abf: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28551 ]
      // 0ac7: lload 2
      // 0ac8: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0acd: ifeq 0b5e
      // 0ad0: goto 0ad7
      // 0ad3: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ad6: athrow
      // 0ad7: aload 0
      // 0ad8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28552 ]
      // 0adb: lload 2
      // 0adc: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28553 ]
      // 0ae4: lload 2
      // 0ae5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aea: aload 0
      // 0aeb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28554 ]
      // 0aee: lload 2
      // 0aef: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28555 ]
      // 0af7: lload 2
      // 0af8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0afd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28556 ]
      // 0b00: lload 2
      // 0b01: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b06: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28557 ]
      // 0b09: lload 2
      // 0b0a: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3119 ]
      // 0b12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28558 ]
      // 0b15: lload 2
      // 0b16: lxor
      // 0b17: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1c: bipush 0
      // 0b1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28559 ]
      // 0b20: lload 2
      // 0b21: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b26: aload 0
      // 0b27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28560 ]
      // 0b2a: lload 2
      // 0b2b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b30: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28561 ]
      // 0b33: lload 2
      // 0b34: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28562 ]
      // 0b3c: lload 2
      // 0b3d: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b42: aload 0
      // 0b43: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3120 ]
      // 0b46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28563 ]
      // 0b49: lload 2
      // 0b4a: lxor
      // 0b4b: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28564 ]
      // 0b53: lload 2
      // 0b54: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b59: return
      // 0b5a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b5d: athrow
      // 0b5e: aload 44
      // 0b60: aload 39
      // 0b62: ifnonnull 0c29
      // 0b65: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3121 ]
      // 0b68: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28565 ]
      // 0b6b: lload 2
      // 0b6c: lxor
      // 0b6d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b72: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28566 ]
      // 0b75: lload 2
      // 0b76: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7b: goto 0b82
      // 0b7e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b81: athrow
      // 0b82: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28567 ]
      // 0b85: lload 2
      // 0b86: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28568 ]
      // 0b8e: lload 2
      // 0b8f: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b94: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28569 ]
      // 0b97: lload 2
      // 0b98: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9d: ifeq 0c27
      // 0ba0: aload 0
      // 0ba1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28570 ]
      // 0ba4: lload 2
      // 0ba5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0baa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28571 ]
      // 0bad: lload 2
      // 0bae: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb3: aload 0
      // 0bb4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28572 ]
      // 0bb7: lload 2
      // 0bb8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bbd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28573 ]
      // 0bc0: lload 2
      // 0bc1: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28574 ]
      // 0bc9: lload 2
      // 0bca: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bcf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28575 ]
      // 0bd2: lload 2
      // 0bd3: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3122 ]
      // 0bdb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28576 ]
      // 0bde: lload 2
      // 0bdf: lxor
      // 0be0: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be5: bipush 0
      // 0be6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28577 ]
      // 0be9: lload 2
      // 0bea: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bef: aload 0
      // 0bf0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28578 ]
      // 0bf3: lload 2
      // 0bf4: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28579 ]
      // 0bfc: lload 2
      // 0bfd: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c02: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28580 ]
      // 0c05: lload 2
      // 0c06: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0b: aload 0
      // 0c0c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3123 ]
      // 0c0f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28581 ]
      // 0c12: lload 2
      // 0c13: lxor
      // 0c14: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c19: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28582 ]
      // 0c1c: lload 2
      // 0c1d: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c22: return
      // 0c23: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c26: athrow
      // 0c27: aload 44
      // 0c29: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3124 ]
      // 0c2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28583 ]
      // 0c2f: lload 2
      // 0c30: lxor
      // 0c31: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c36: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28584 ]
      // 0c39: lload 2
      // 0c3a: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3f: aload 39
      // 0c41: ifnonnull 0d5b
      // 0c44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28585 ]
      // 0c47: lload 2
      // 0c48: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28586 ]
      // 0c50: lload 2
      // 0c51: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c56: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28587 ]
      // 0c59: lload 2
      // 0c5a: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5f: ifeq 0cf0
      // 0c62: goto 0c69
      // 0c65: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c68: athrow
      // 0c69: aload 0
      // 0c6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28588 ]
      // 0c6d: lload 2
      // 0c6e: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28589 ]
      // 0c76: lload 2
      // 0c77: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7c: aload 0
      // 0c7d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28590 ]
      // 0c80: lload 2
      // 0c81: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c86: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28591 ]
      // 0c89: lload 2
      // 0c8a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28592 ]
      // 0c92: lload 2
      // 0c93: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c98: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28593 ]
      // 0c9b: lload 2
      // 0c9c: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3125 ]
      // 0ca4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28594 ]
      // 0ca7: lload 2
      // 0ca8: lxor
      // 0ca9: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cae: bipush 0
      // 0caf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28595 ]
      // 0cb2: lload 2
      // 0cb3: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb8: aload 0
      // 0cb9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28596 ]
      // 0cbc: lload 2
      // 0cbd: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28597 ]
      // 0cc5: lload 2
      // 0cc6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ccb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28598 ]
      // 0cce: lload 2
      // 0ccf: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd4: aload 0
      // 0cd5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3126 ]
      // 0cd8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28599 ]
      // 0cdb: lload 2
      // 0cdc: lxor
      // 0cdd: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28600 ]
      // 0ce5: lload 2
      // 0ce6: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ceb: return
      // 0cec: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0cef: athrow
      // 0cf0: aload 0
      // 0cf1: aload 39
      // 0cf3: ifnonnull 0e2a
      // 0cf6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28601 ]
      // 0cf9: lload 2
      // 0cfa: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28602 ]
      // 0d02: lload 2
      // 0d03: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28603 ]
      // 0d0b: lload 2
      // 0d0c: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d11: new net/minecraft/class_2846
      // 0d14: dup
      // 0d15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28604 ]
      // 0d18: lload 2
      // 0d19: invokedynamic Õ (JJ)Lnet/minecraft/class_2846$class_2847; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28605 ]
      // 0d21: lload 2
      // 0d22: invokedynamic Õ (JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d27: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28606 ]
      // 0d2a: lload 2
      // 0d2b: invokedynamic Õ (JJ)Lnet/minecraft/class_2350; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d30: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 0d33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28607 ]
      // 0d36: lload 2
      // 0d37: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3c: aload 44
      // 0d3e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3127 ]
      // 0d41: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28608 ]
      // 0d44: lload 2
      // 0d45: lxor
      // 0d46: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28609 ]
      // 0d4e: lload 2
      // 0d4f: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d54: goto 0d5b
      // 0d57: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d5a: athrow
      // 0d5b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28610 ]
      // 0d5e: lload 2
      // 0d5f: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28611 ]
      // 0d67: lload 2
      // 0d68: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28612 ]
      // 0d70: lload 2
      // 0d71: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d76: ifeq 0e00
      // 0d79: aload 0
      // 0d7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28613 ]
      // 0d7d: lload 2
      // 0d7e: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28614 ]
      // 0d86: lload 2
      // 0d87: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8c: aload 0
      // 0d8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28615 ]
      // 0d90: lload 2
      // 0d91: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28616 ]
      // 0d99: lload 2
      // 0d9a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28617 ]
      // 0da2: lload 2
      // 0da3: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28618 ]
      // 0dab: lload 2
      // 0dac: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3128 ]
      // 0db4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28619 ]
      // 0db7: lload 2
      // 0db8: lxor
      // 0db9: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dbe: bipush 0
      // 0dbf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28620 ]
      // 0dc2: lload 2
      // 0dc3: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc8: aload 0
      // 0dc9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28621 ]
      // 0dcc: lload 2
      // 0dcd: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28622 ]
      // 0dd5: lload 2
      // 0dd6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ddb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28623 ]
      // 0dde: lload 2
      // 0ddf: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de4: aload 0
      // 0de5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3129 ]
      // 0de8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28624 ]
      // 0deb: lload 2
      // 0dec: lxor
      // 0ded: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28625 ]
      // 0df5: lload 2
      // 0df6: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dfb: return
      // 0dfc: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0dff: athrow
      // 0e00: aload 0
      // 0e01: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28626 ]
      // 0e04: lload 2
      // 0e05: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28627 ]
      // 0e0d: lload 2
      // 0e0e: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e13: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3130 ]
      // 0e16: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28628 ]
      // 0e19: lload 2
      // 0e1a: lxor
      // 0e1b: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28629 ]
      // 0e23: lload 2
      // 0e24: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e29: aload 0
      // 0e2a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3131 ]
      // 0e2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28630 ]
      // 0e30: lload 2
      // 0e31: lxor
      // 0e32: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28631 ]
      // 0e3a: lload 2
      // 0e3b: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e40: return
      // 0e41: aload 0
      // 0e42: aload 39
      // 0e44: ifnonnull 0e9c
      // 0e47: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28632 ]
      // 0e4a: lload 2
      // 0e4b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e50: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28633 ]
      // 0e53: lload 2
      // 0e54: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e59: ifnull 0e9b
      // 0e5c: goto 0e63
      // 0e5f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e62: athrow
      // 0e63: aload 0
      // 0e64: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28634 ]
      // 0e67: lload 2
      // 0e68: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28635 ]
      // 0e70: lload 2
      // 0e71: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28636 ]
      // 0e79: lload 2
      // 0e7a: invokedynamic e (Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7f: aload 0
      // 0e80: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3132 ]
      // 0e83: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28637 ]
      // 0e86: lload 2
      // 0e87: lxor
      // 0e88: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28638 ]
      // 0e90: lload 2
      // 0e91: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e96: return
      // 0e97: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e9a: athrow
      // 0e9b: aload 0
      // 0e9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28639 ]
      // 0e9f: lload 2
      // 0ea0: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea5: aload 39
      // 0ea7: ifnonnull 0fa5
      // 0eaa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28640 ]
      // 0ead: lload 2
      // 0eae: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28641 ]
      // 0eb6: lload 2
      // 0eb7: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ebc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28642 ]
      // 0ebf: lload 2
      // 0ec0: invokedynamic Õ (JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec5: lload 18
      // 0ec7: bipush 3
      // 0ec8: anewarray 411
      // 0ecb: dup_x2
      // 0ecc: dup_x2
      // 0ecd: pop
      // 0ece: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ed1: bipush 2
      // 0ed2: swap
      // 0ed3: aastore
      // 0ed4: dup_x1
      // 0ed5: swap
      // 0ed6: bipush 1
      // 0ed7: swap
      // 0ed8: aastore
      // 0ed9: dup_x1
      // 0eda: swap
      // 0edb: bipush 0
      // 0edc: swap
      // 0edd: aastore
      // 0ede: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28643 ]
      // 0ee1: lload 2
      // 0ee2: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee7: ifne 0f8f
      // 0eea: goto 0ef1
      // 0eed: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ef0: athrow
      // 0ef1: aload 0
      // 0ef2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28644 ]
      // 0ef5: lload 2
      // 0ef6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0efb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28645 ]
      // 0efe: lload 2
      // 0eff: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f04: aload 0
      // 0f05: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28646 ]
      // 0f08: lload 2
      // 0f09: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28647 ]
      // 0f11: lload 2
      // 0f12: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f17: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28648 ]
      // 0f1a: lload 2
      // 0f1b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28649 ]
      // 0f23: lload 2
      // 0f24: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f29: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3133 ]
      // 0f2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28650 ]
      // 0f2f: lload 2
      // 0f30: lxor
      // 0f31: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f36: aload 0
      // 0f37: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28651 ]
      // 0f3a: lload 2
      // 0f3b: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f40: iadd
      // 0f41: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3134 ]
      // 0f44: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28652 ]
      // 0f47: lload 2
      // 0f48: lxor
      // 0f49: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28653 ]
      // 0f51: lload 2
      // 0f52: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f57: aload 0
      // 0f58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28654 ]
      // 0f5b: lload 2
      // 0f5c: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f61: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28655 ]
      // 0f64: lload 2
      // 0f65: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28656 ]
      // 0f6d: lload 2
      // 0f6e: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f73: aload 0
      // 0f74: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3135 ]
      // 0f77: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28657 ]
      // 0f7a: lload 2
      // 0f7b: lxor
      // 0f7c: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f81: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28658 ]
      // 0f84: lload 2
      // 0f85: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8a: return
      // 0f8b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f8e: athrow
      // 0f8f: aload 0
      // 0f90: aload 39
      // 0f92: ifnonnull 10f3
      // 0f95: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28659 ]
      // 0f98: lload 2
      // 0f99: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9e: goto 0fa5
      // 0fa1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fa4: athrow
      // 0fa5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28660 ]
      // 0fa8: lload 2
      // 0fa9: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28661 ]
      // 0fb1: lload 2
      // 0fb2: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28662 ]
      // 0fba: lload 2
      // 0fbb: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc0: ifle 1070
      // 0fc3: aload 0
      // 0fc4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28663 ]
      // 0fc7: lload 2
      // 0fc8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fcd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28664 ]
      // 0fd0: lload 2
      // 0fd1: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd6: aload 0
      // 0fd7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28665 ]
      // 0fda: lload 2
      // 0fdb: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28666 ]
      // 0fe3: lload 2
      // 0fe4: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28667 ]
      // 0fec: lload 2
      // 0fed: invokedynamic Õ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28668 ]
      // 0ff5: lload 2
      // 0ff6: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ffb: astore 44
      // 0ffd: aload 39
      // 0fff: ifnonnull 106f
      // 1002: aload 44
      // 1004: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28669 ]
      // 1007: lload 2
      // 1008: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100d: ifeq 1058
      // 1010: goto 1017
      // 1013: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1016: athrow
      // 1017: aload 44
      // 1019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28670 ]
      // 101c: lload 2
      // 101d: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1022: ifeq 1058
      // 1025: goto 102c
      // 1028: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 102b: athrow
      // 102c: aload 0
      // 102d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28671 ]
      // 1030: lload 2
      // 1031: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28672 ]
      // 1039: lload 2
      // 103a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28673 ]
      // 1042: lload 2
      // 1043: invokedynamic Õ (JJ)Lnet/minecraft/class_1268; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28674 ]
      // 104b: lload 2
      // 104c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1051: goto 1058
      // 1054: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1057: athrow
      // 1058: aload 0
      // 1059: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3136 ]
      // 105c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28675 ]
      // 105f: lload 2
      // 1060: lxor
      // 1061: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28676 ]
      // 1069: lload 2
      // 106a: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106f: return
      // 1070: aload 0
      // 1071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28677 ]
      // 1074: lload 2
      // 1075: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28678 ]
      // 107d: lload 2
      // 107e: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1083: aload 0
      // 1084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28679 ]
      // 1087: lload 2
      // 1088: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28680 ]
      // 1090: lload 2
      // 1091: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28681 ]
      // 1099: lload 2
      // 109a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28682 ]
      // 10a2: lload 2
      // 10a3: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3137 ]
      // 10ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28683 ]
      // 10ae: lload 2
      // 10af: lxor
      // 10b0: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b5: aload 0
      // 10b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28684 ]
      // 10b9: lload 2
      // 10ba: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10bf: iadd
      // 10c0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3138 ]
      // 10c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28685 ]
      // 10c6: lload 2
      // 10c7: lxor
      // 10c8: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28686 ]
      // 10d0: lload 2
      // 10d1: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d6: aload 0
      // 10d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28687 ]
      // 10da: lload 2
      // 10db: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28688 ]
      // 10e3: lload 2
      // 10e4: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28689 ]
      // 10ec: lload 2
      // 10ed: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f2: aload 0
      // 10f3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3139 ]
      // 10f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28690 ]
      // 10f9: lload 2
      // 10fa: lxor
      // 10fb: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28691 ]
      // 1103: lload 2
      // 1104: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1109: return
      // 110a: aload 0
      // 110b: aload 39
      // 110d: ifnonnull 1210
      // 1110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28692 ]
      // 1113: lload 2
      // 1114: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1119: lload 10
      // 111b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28693 ]
      // 111e: lload 2
      // 111f: invokedynamic e (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1124: ifeq 120f
      // 1127: goto 112e
      // 112a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 112d: athrow
      // 112e: aload 0
      // 112f: aload 39
      // 1131: ifnonnull 1210
      // 1134: goto 113b
      // 1137: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 113a: athrow
      // 113b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28694 ]
      // 113e: lload 2
      // 113f: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1144: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28695 ]
      // 1147: lload 2
      // 1148: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28696 ]
      // 1150: lload 2
      // 1151: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1156: astore 42
      // 1158: aload 42
      // 115a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28697 ]
      // 115d: lload 2
      // 115e: invokedynamic Õ (JJ)Lnet/minecraft/class_5321; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1163: lload 18
      // 1165: bipush 3
      // 1166: anewarray 411
      // 1169: dup_x2
      // 116a: dup_x2
      // 116b: pop
      // 116c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 116f: bipush 2
      // 1170: swap
      // 1171: aastore
      // 1172: dup_x1
      // 1173: swap
      // 1174: bipush 1
      // 1175: swap
      // 1176: aastore
      // 1177: dup_x1
      // 1178: swap
      // 1179: bipush 0
      // 117a: swap
      // 117b: aastore
      // 117c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28698 ]
      // 117f: lload 2
      // 1180: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1185: ifeq 120f
      // 1188: aload 42
      // 118a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28699 ]
      // 118d: lload 2
      // 118e: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1193: aload 39
      // 1195: ifnonnull 1230
      // 1198: goto 119f
      // 119b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 119e: athrow
      // 119f: aload 42
      // 11a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28700 ]
      // 11a4: lload 2
      // 11a5: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11aa: isub
      // 11ab: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3140 ]
      // 11ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28701 ]
      // 11b1: lload 2
      // 11b2: lxor
      // 11b3: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b8: if_icmpge 120f
      // 11bb: goto 11c2
      // 11be: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11c1: athrow
      // 11c2: aload 0
      // 11c3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3141 ]
      // 11c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28702 ]
      // 11c9: lload 2
      // 11ca: lxor
      // 11cb: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28703 ]
      // 11d3: lload 2
      // 11d4: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d9: aload 0
      // 11da: aload 0
      // 11db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28704 ]
      // 11de: lload 2
      // 11df: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28705 ]
      // 11e7: lload 2
      // 11e8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28706 ]
      // 11f0: lload 2
      // 11f1: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28707 ]
      // 11f9: lload 2
      // 11fa: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28708 ]
      // 1202: lload 2
      // 1203: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1208: goto 120f
      // 120b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 120e: athrow
      // 120f: aload 0
      // 1210: aload 39
      // 1212: ifnonnull 143e
      // 1215: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28709 ]
      // 1218: lload 2
      // 1219: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121e: lload 10
      // 1220: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28710 ]
      // 1223: lload 2
      // 1224: invokedynamic e (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1229: goto 1230
      // 122c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 122f: athrow
      // 1230: ifeq 143d
      // 1233: aload 0
      // 1234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28711 ]
      // 1237: lload 2
      // 1238: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28712 ]
      // 1240: lload 2
      // 1241: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1246: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28713 ]
      // 1249: lload 2
      // 124a: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28714 ]
      // 1252: lload 2
      // 1253: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28715 ]
      // 125b: lload 2
      // 125c: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1261: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28716 ]
      // 1264: lload 2
      // 1265: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126a: istore 42
      // 126c: iload 42
      // 126e: aload 39
      // 1270: ifnonnull 12d5
      // 1273: ifeq 12a0
      // 1276: goto 127d
      // 1279: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 127c: athrow
      // 127d: aload 0
      // 127e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3142 ]
      // 1281: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28717 ]
      // 1284: lload 2
      // 1285: lxor
      // 1286: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28718 ]
      // 128e: lload 2
      // 128f: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1294: aload 39
      // 1296: ifnull 135f
      // 1299: goto 12a0
      // 129c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 129f: athrow
      // 12a0: aload 0
      // 12a1: aload 39
      // 12a3: ifnonnull 134a
      // 12a6: goto 12ad
      // 12a9: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12ac: athrow
      // 12ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28719 ]
      // 12b0: lload 2
      // 12b1: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/5T; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b6: lload 27
      // 12b8: bipush 1
      // 12b9: anewarray 411
      // 12bc: dup_x2
      // 12bd: dup_x2
      // 12be: pop
      // 12bf: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 12c2: bipush 0
      // 12c3: swap
      // 12c4: aastore
      // 12c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28720 ]
      // 12c8: lload 2
      // 12c9: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12ce: goto 12d5
      // 12d1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12d4: athrow
      // 12d5: ifeq 1342
      // 12d8: aload 0
      // 12d9: aload 39
      // 12db: ifnonnull 134a
      // 12de: goto 12e5
      // 12e1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12e4: athrow
      // 12e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28721 ]
      // 12e8: lload 2
      // 12e9: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/5T; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28722 ]
      // 12f1: lload 2
      // 12f2: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f7: lload 37
      // 12f9: bipush 2
      // 12fa: anewarray 411
      // 12fd: dup_x2
      // 12fe: dup_x2
      // 12ff: pop
      // 1300: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1303: bipush 1
      // 1304: swap
      // 1305: aastore
      // 1306: dup_x1
      // 1307: swap
      // 1308: bipush 0
      // 1309: swap
      // 130a: aastore
      // 130b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28723 ]
      // 130e: lload 2
      // 130f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1314: bipush -1
      // 1315: if_icmpeq 1342
      // 1318: goto 131f
      // 131b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 131e: athrow
      // 131f: aload 0
      // 1320: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3143 ]
      // 1323: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28724 ]
      // 1326: lload 2
      // 1327: lxor
      // 1328: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28725 ]
      // 1330: lload 2
      // 1331: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1336: aload 39
      // 1338: ifnull 135f
      // 133b: goto 1342
      // 133e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1341: athrow
      // 1342: aload 0
      // 1343: goto 134a
      // 1346: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1349: athrow
      // 134a: dup
      // 134b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28726 ]
      // 134e: lload 2
      // 134f: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1354: bipush 1
      // 1355: iadd
      // 1356: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28727 ]
      // 1359: lload 2
      // 135a: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135f: aload 0
      // 1360: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28728 ]
      // 1363: lload 2
      // 1364: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1369: aload 39
      // 136b: ifnonnull 1453
      // 136e: i2d
      // 136f: aload 0
      // 1370: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28729 ]
      // 1373: lload 2
      // 1374: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1379: lload 8
      // 137b: bipush 1
      // 137c: anewarray 411
      // 137f: dup_x2
      // 1380: dup_x2
      // 1381: pop
      // 1382: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1385: bipush 0
      // 1386: swap
      // 1387: aastore
      // 1388: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28730 ]
      // 138b: lload 2
      // 138c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1391: dcmpl
      // 1392: ifle 143d
      // 1395: goto 139c
      // 1398: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 139b: athrow
      // 139c: aload 0
      // 139d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3144 ]
      // 13a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28731 ]
      // 13a3: lload 2
      // 13a4: lxor
      // 13a5: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13aa: aload 0
      // 13ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28732 ]
      // 13ae: lload 2
      // 13af: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28733 ]
      // 13b7: lload 2
      // 13b8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28734 ]
      // 13c0: lload 2
      // 13c1: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c6: d2i
      // 13c7: aload 0
      // 13c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28735 ]
      // 13cb: lload 2
      // 13cc: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28736 ]
      // 13d4: lload 2
      // 13d5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28737 ]
      // 13dd: lload 2
      // 13de: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e3: d2i
      // 13e4: lload 16
      // 13e6: dup2_x1
      // 13e7: pop2
      // 13e8: aload 0
      // 13e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28738 ]
      // 13ec: lload 2
      // 13ed: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28739 ]
      // 13f5: lload 2
      // 13f6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28740 ]
      // 13fe: lload 2
      // 13ff: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1404: d2i
      // 1405: bipush 5
      // 1406: anewarray 411
      // 1409: dup_x1
      // 140a: swap
      // 140b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 140e: bipush 4
      // 140f: swap
      // 1410: aastore
      // 1411: dup_x1
      // 1412: swap
      // 1413: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1416: bipush 3
      // 1417: swap
      // 1418: aastore
      // 1419: dup_x2
      // 141a: dup_x2
      // 141b: pop
      // 141c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 141f: bipush 2
      // 1420: swap
      // 1421: aastore
      // 1422: dup_x1
      // 1423: swap
      // 1424: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1427: bipush 1
      // 1428: swap
      // 1429: aastore
      // 142a: dup_x1
      // 142b: swap
      // 142c: bipush 0
      // 142d: swap
      // 142e: aastore
      // 142f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28741 ]
      // 1432: lload 2
      // 1433: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1438: return
      // 1439: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 143c: athrow
      // 143d: aload 0
      // 143e: aload 39
      // 1440: ifnonnull 167e
      // 1443: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28742 ]
      // 1446: lload 2
      // 1447: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144c: goto 1453
      // 144f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1452: athrow
      // 1453: ifeq 167d
      // 1456: aload 0
      // 1457: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28743 ]
      // 145a: lload 2
      // 145b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1460: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28744 ]
      // 1463: lload 2
      // 1464: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28745 ]
      // 146c: lload 2
      // 146d: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1472: astore 43
      // 1474: aload 39
      // 1476: ifnonnull 14f1
      // 1479: aload 43
      // 147b: instanceof net/minecraft/class_1707
      // 147e: ifeq 14aa
      // 1481: goto 1488
      // 1484: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1487: athrow
      // 1488: aload 43
      // 148a: checkcast net/minecraft/class_1707
      // 148d: astore 42
      // 148f: aload 42
      // 1491: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28746 ]
      // 1494: lload 2
      // 1495: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149a: aload 39
      // 149c: ifnonnull 1542
      // 149f: bipush 4
      // 14a0: if_icmpeq 14f2
      // 14a3: goto 14aa
      // 14a6: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14a9: athrow
      // 14aa: aload 0
      // 14ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28747 ]
      // 14ae: lload 2
      // 14af: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28748 ]
      // 14b7: lload 2
      // 14b8: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14bd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3145 ]
      // 14c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28749 ]
      // 14c3: lload 2
      // 14c4: lxor
      // 14c5: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28750 ]
      // 14cd: lload 2
      // 14ce: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d3: aload 0
      // 14d4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3146 ]
      // 14d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28751 ]
      // 14da: lload 2
      // 14db: lxor
      // 14dc: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28752 ]
      // 14e4: lload 2
      // 14e5: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14ea: goto 14f1
      // 14ed: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14f0: athrow
      // 14f1: return
      // 14f2: aload 0
      // 14f3: aload 39
      // 14f5: ifnonnull 1666
      // 14f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28753 ]
      // 14fb: lload 2
      // 14fc: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1501: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28754 ]
      // 1504: lload 2
      // 1505: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28755 ]
      // 150d: lload 2
      // 150e: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1513: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3147 ]
      // 1516: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28756 ]
      // 1519: lload 2
      // 151a: lxor
      // 151b: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1520: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28757 ]
      // 1523: lload 2
      // 1524: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1529: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28758 ]
      // 152c: lload 2
      // 152d: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1532: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28759 ]
      // 1535: lload 2
      // 1536: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153b: goto 1542
      // 153e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1541: athrow
      // 1542: ifne 1649
      // 1545: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3148 ]
      // 1548: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28760 ]
      // 154b: lload 2
      // 154c: lxor
      // 154d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1552: istore 43
      // 1554: iload 43
      // 1556: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3149 ]
      // 1559: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28761 ]
      // 155c: lload 2
      // 155d: lxor
      // 155e: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1563: if_icmpgt 1631
      // 1566: aload 42
      // 1568: iload 43
      // 156a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28762 ]
      // 156d: lload 2
      // 156e: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1573: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28763 ]
      // 1576: lload 2
      // 1577: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28764 ]
      // 157f: lload 2
      // 1580: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1585: astore 44
      // 1587: aload 39
      // 1589: ifnonnull 1648
      // 158c: aload 39
      // 158e: ifnonnull 162c
      // 1591: goto 1598
      // 1594: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1597: athrow
      // 1598: aload 44
      // 159a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28765 ]
      // 159d: lload 2
      // 159e: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a3: if_acmpeq 1629
      // 15a6: goto 15ad
      // 15a9: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15ac: athrow
      // 15ad: aload 0
      // 15ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28766 ]
      // 15b1: lload 2
      // 15b2: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28767 ]
      // 15ba: lload 2
      // 15bb: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_636; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c0: aload 0
      // 15c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28768 ]
      // 15c4: lload 2
      // 15c5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28769 ]
      // 15cd: lload 2
      // 15ce: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28770 ]
      // 15d6: lload 2
      // 15d7: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28771 ]
      // 15df: lload 2
      // 15e0: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e5: iload 43
      // 15e7: bipush 1
      // 15e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28772 ]
      // 15eb: lload 2
      // 15ec: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f1: aload 0
      // 15f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28773 ]
      // 15f5: lload 2
      // 15f6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28774 ]
      // 15fe: lload 2
      // 15ff: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1604: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28775 ]
      // 1607: lload 2
      // 1608: invokedynamic e (Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160d: aload 0
      // 160e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3150 ]
      // 1611: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28776 ]
      // 1614: lload 2
      // 1615: lxor
      // 1616: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28777 ]
      // 161e: lload 2
      // 161f: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1624: return
      // 1625: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1628: athrow
      // 1629: iinc 43 1
      // 162c: aload 39
      // 162e: ifnull 1554
      // 1631: aload 0
      // 1632: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3151 ]
      // 1635: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28778 ]
      // 1638: lload 2
      // 1639: lxor
      // 163a: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28779 ]
      // 1642: lload 2
      // 1643: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1648: return
      // 1649: aload 0
      // 164a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28780 ]
      // 164d: lload 2
      // 164e: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1653: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28781 ]
      // 1656: lload 2
      // 1657: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28782 ]
      // 165f: lload 2
      // 1660: invokedynamic e (Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1665: aload 0
      // 1666: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3152 ]
      // 1669: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28783 ]
      // 166c: lload 2
      // 166d: lxor
      // 166e: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1673: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28784 ]
      // 1676: lload 2
      // 1677: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167c: return
      // 167d: aload 0
      // 167e: aload 39
      // 1680: ifnonnull 1759
      // 1683: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28785 ]
      // 1686: lload 2
      // 1687: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168c: lload 10
      // 168e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28786 ]
      // 1691: lload 2
      // 1692: invokedynamic e (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1697: ifeq 1758
      // 169a: goto 16a1
      // 169d: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 16a0: athrow
      // 16a1: aload 0
      // 16a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28787 ]
      // 16a5: lload 2
      // 16a6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28788 ]
      // 16ae: lload 2
      // 16af: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28789 ]
      // 16b7: lload 2
      // 16b8: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1661; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16bd: astore 42
      // 16bf: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3153 ]
      // 16c2: bipush 0
      // 16c3: istore 43
      // 16c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28790 ]
      // 16c8: lload 2
      // 16c9: lxor
      // 16ca: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16cf: istore 44
      // 16d1: iload 44
      // 16d3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3154 ]
      // 16d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28791 ]
      // 16d9: lload 2
      // 16da: lxor
      // 16db: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e0: if_icmpge 1737
      // 16e3: aload 42
      // 16e5: iload 44
      // 16e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28792 ]
      // 16ea: lload 2
      // 16eb: invokedynamic e (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1799; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28793 ]
      // 16f3: lload 2
      // 16f4: invokedynamic Õ (JJ)Lnet/minecraft/class_1792; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28794 ]
      // 16fc: lload 2
      // 16fd: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1702: aload 39
      // 1704: ifnonnull 1739
      // 1707: aload 39
      // 1709: ifnonnull 1721
      // 170c: goto 1713
      // 170f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1712: athrow
      // 1713: ifne 1720
      // 1716: goto 171d
      // 1719: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 171c: athrow
      // 171d: goto 1728
      // 1720: bipush 1
      // 1721: istore 43
      // 1723: aload 39
      // 1725: ifnull 1737
      // 1728: iinc 44 1
      // 172b: aload 39
      // 172d: ifnull 16d1
      // 1730: goto 1737
      // 1733: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1736: athrow
      // 1737: iload 43
      // 1739: ifne 1758
      // 173c: aload 0
      // 173d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3155 ]
      // 1740: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28795 ]
      // 1743: lload 2
      // 1744: lxor
      // 1745: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28796 ]
      // 174d: lload 2
      // 174e: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1753: return
      // 1754: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1757: athrow
      // 1758: aload 0
      // 1759: lload 35
      // 175b: bipush 1
      // 175c: anewarray 411
      // 175f: dup_x2
      // 1760: dup_x2
      // 1761: pop
      // 1762: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1765: bipush 0
      // 1766: swap
      // 1767: aastore
      // 1768: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28797 ]
      // 176b: lload 2
      // 176c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1771: astore 42
      // 1773: aload 39
      // 1775: ifnonnull 17d9
      // 1778: aload 42
      // 177a: ifnonnull 17c0
      // 177d: goto 1784
      // 1780: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1783: athrow
      // 1784: aload 0
      // 1785: iload 24
      // 1787: i2s
      // 1788: iload 25
      // 178a: i2c
      // 178b: iload 26
      // 178d: bipush 1
      // 178e: bipush 4
      // 178f: anewarray 411
      // 1792: dup_x1
      // 1793: swap
      // 1794: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1797: bipush 3
      // 1798: swap
      // 1799: aastore
      // 179a: dup_x1
      // 179b: swap
      // 179c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 179f: bipush 2
      // 17a0: swap
      // 17a1: aastore
      // 17a2: dup_x1
      // 17a3: swap
      // 17a4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17a7: bipush 1
      // 17a8: swap
      // 17a9: aastore
      // 17aa: dup_x1
      // 17ab: swap
      // 17ac: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17af: bipush 0
      // 17b0: swap
      // 17b1: aastore
      // 17b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28798 ]
      // 17b5: lload 2
      // 17b6: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17bb: return
      // 17bc: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17bf: athrow
      // 17c0: aload 0
      // 17c1: lload 31
      // 17c3: bipush 1
      // 17c4: anewarray 411
      // 17c7: dup_x2
      // 17c8: dup_x2
      // 17c9: pop
      // 17ca: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17cd: bipush 0
      // 17ce: swap
      // 17cf: aastore
      // 17d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28799 ]
      // 17d3: lload 2
      // 17d4: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d9: aload 0
      // 17da: lload 6
      // 17dc: aload 42
      // 17de: bipush 2
      // 17df: anewarray 411
      // 17e2: dup_x1
      // 17e3: swap
      // 17e4: bipush 1
      // 17e5: swap
      // 17e6: aastore
      // 17e7: dup_x2
      // 17e8: dup_x2
      // 17e9: pop
      // 17ea: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 17ed: bipush 0
      // 17ee: swap
      // 17ef: aastore
      // 17f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28800 ]
      // 17f3: lload 2
      // 17f4: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f9: fstore 43
      // 17fb: fload 43
      // 17fd: aload 0
      // 17fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28801 ]
      // 1801: lload 2
      // 1802: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1807: fadd
      // 1808: fstore 44
      // 180a: aload 0
      // 180b: aload 0
      // 180c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28802 ]
      // 180f: lload 2
      // 1810: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1815: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28803 ]
      // 1818: lload 2
      // 1819: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28804 ]
      // 1821: lload 2
      // 1822: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1827: lload 14
      // 1829: fload 44
      // 182b: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 357 ]
      // 182e: bipush 4
      // 182f: anewarray 411
      // 1832: dup_x1
      // 1833: swap
      // 1834: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1837: bipush 3
      // 1838: swap
      // 1839: aastore
      // 183a: dup_x1
      // 183b: swap
      // 183c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 183f: bipush 2
      // 1840: swap
      // 1841: aastore
      // 1842: dup_x2
      // 1843: dup_x2
      // 1844: pop
      // 1845: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1848: bipush 1
      // 1849: swap
      // 184a: aastore
      // 184b: dup_x1
      // 184c: swap
      // 184d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1850: bipush 0
      // 1851: swap
      // 1852: aastore
      // 1853: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28805 ]
      // 1856: lload 2
      // 1857: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185c: fstore 45
      // 185e: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 358 ]
      // 1861: fstore 46
      // 1863: fload 46
      // 1865: aload 0
      // 1866: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28806 ]
      // 1869: lload 2
      // 186a: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186f: fadd
      // 1870: fstore 47
      // 1872: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 359 ]
      // 1875: aload 0
      // 1876: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28807 ]
      // 1879: lload 2
      // 187a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28808 ]
      // 1882: lload 2
      // 1883: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1888: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28809 ]
      // 188b: lload 2
      // 188c: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1891: fload 47
      // 1893: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28810 ]
      // 1896: lload 2
      // 1897: invokedynamic L (FFFJJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189c: fstore 48
      // 189e: aload 0
      // 189f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28811 ]
      // 18a2: lload 2
      // 18a3: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28812 ]
      // 18ab: lload 2
      // 18ac: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b1: fload 45
      // 18b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28813 ]
      // 18b6: lload 2
      // 18b7: invokedynamic e (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18bc: aload 0
      // 18bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28814 ]
      // 18c0: lload 2
      // 18c1: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28815 ]
      // 18c9: lload 2
      // 18ca: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18cf: fload 48
      // 18d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28816 ]
      // 18d4: lload 2
      // 18d5: invokedynamic e (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18da: aload 0
      // 18db: iload 24
      // 18dd: i2s
      // 18de: iload 25
      // 18e0: i2c
      // 18e1: iload 26
      // 18e3: bipush 0
      // 18e4: bipush 4
      // 18e5: anewarray 411
      // 18e8: dup_x1
      // 18e9: swap
      // 18ea: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 18ed: bipush 3
      // 18ee: swap
      // 18ef: aastore
      // 18f0: dup_x1
      // 18f1: swap
      // 18f2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18f5: bipush 2
      // 18f6: swap
      // 18f7: aastore
      // 18f8: dup_x1
      // 18f9: swap
      // 18fa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18fd: bipush 1
      // 18fe: swap
      // 18ff: aastore
      // 1900: dup_x1
      // 1901: swap
      // 1902: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1905: bipush 0
      // 1906: swap
      // 1907: aastore
      // 1908: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28817 ]
      // 190b: lload 2
      // 190c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1911: return
   }

   @3T
   public void _/* $VF was: 6*/(71 var1) {
      long var2 = b ^ (long)Constants.cl<"c",28818>();
      long var4 = (var2 ^ (long)Constants.cl<"c",28819>()) & (long)Constants.cl<"c",28820>();
      long var6 = (var2 ^ (long)Constants.cl<"c",28821>()) & (long)Constants.cl<"c",28822>();
      e<"e">(this, new Object[]{e<"í">(this, (long)Constants.cl<"c",28823>(), var2), var4, var1}, (long)Constants.cl<"c",28824>(), var2);
      e<"e">(this, new Object[]{var6, var1}, (long)Constants.cl<"c",28825>(), var2);
   }

   private void _f/* $VF was: 9f*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28826 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28827 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28828 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28829 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 02d: astore 8
      // 02f: aload 0
      // 030: aload 8
      // 032: ifnonnull 059
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28830 ]
      // 038: lload 2
      // 039: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28831 ]
      // 041: lload 2
      // 042: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ifnull 07a
      // 04a: goto 051
      // 04d: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 050: athrow
      // 051: aload 0
      // 052: goto 059
      // 055: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 058: athrow
      // 059: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28832 ]
      // 05c: lload 2
      // 05d: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: aload 8
      // 064: ifnonnull 089
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28833 ]
      // 06a: lload 2
      // 06b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ifnonnull 07f
      // 073: goto 07a
      // 076: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 079: athrow
      // 07a: return
      // 07b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07e: athrow
      // 07f: aload 0
      // 080: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28834 ]
      // 083: lload 2
      // 084: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28835 ]
      // 08c: lload 2
      // 08d: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: astore 9
      // 094: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3156 ]
      // 097: aload 0
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28836 ]
      // 09b: lload 2
      // 09c: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28837 ]
      // 0a4: lload 2
      // 0a5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28838 ]
      // 0ad: lload 2
      // 0ae: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 10
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28839 ]
      // 0b8: lload 2
      // 0b9: lxor
      // 0ba: aload 10
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28840 ]
      // 0bf: lload 2
      // 0c0: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: bipush 3
      // 0c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28841 ]
      // 0c9: lload 2
      // 0ca: invokedynamic L (IIJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: istore 11
      // 0d1: aload 10
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28842 ]
      // 0d6: lload 2
      // 0d7: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: bipush 3
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28843 ]
      // 0e0: lload 2
      // 0e1: invokedynamic L (IIJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: istore 12
      // 0e8: aload 0
      // 0e9: new dev/krypton/3Z
      // 0ec: dup
      // 0ed: iload 11
      // 0ef: lload 6
      // 0f1: iload 12
      // 0f3: invokespecial dev/krypton/3Z.<init> (IJI)V
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28844 ]
      // 0f9: lload 2
      // 0fa: invokedynamic ñ (Ljava/lang/Object;Ldev/krypton/3Z;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: iload 11
      // 101: bipush 3
      // 102: imul
      // 103: bipush 1
      // 104: iadd
      // 105: istore 13
      // 107: iload 12
      // 109: bipush 3
      // 10a: imul
      // 10b: bipush 1
      // 10c: iadd
      // 10d: istore 14
      // 10f: aload 10
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28845 ]
      // 114: lload 2
      // 115: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: istore 15
      // 11c: aload 0
      // 11d: new net/minecraft/class_2338
      // 120: dup
      // 121: iload 13
      // 123: iload 15
      // 125: iload 14
      // 127: invokespecial net/minecraft/class_2338.<init> (III)V
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28846 ]
      // 12d: lload 2
      // 12e: invokedynamic ñ (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: istore 16
      // 13a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3157 ]
      // 13d: iload 13
      // 13f: iload 16
      // 141: isub
      // 142: bipush 1
      // 143: isub
      // 144: istore 17
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28847 ]
      // 149: lload 2
      // 14a: lxor
      // 14b: iload 14
      // 14d: iload 16
      // 14f: isub
      // 150: bipush 1
      // 151: isub
      // 152: istore 18
      // 154: iload 15
      // 156: istore 19
      // 158: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3158 ]
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28848 ]
      // 163: lload 2
      // 164: lxor
      // 165: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: multianewarray 1678 2
      // 16e: astore 20
      // 170: bipush 0
      // 171: istore 21
      // 173: iload 21
      // 175: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3159 ]
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28849 ]
      // 17b: lload 2
      // 17c: lxor
      // 17d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: if_icmpge 59d
      // 185: bipush 0
      // 186: aload 8
      // 188: ifnonnull 5a6
      // 18b: istore 22
      // 18d: iload 22
      // 18f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3160 ]
      // 192: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28850 ]
      // 195: lload 2
      // 196: lxor
      // 197: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: if_icmpge 58d
      // 19f: bipush 0
      // 1a0: istore 23
      // 1a2: iload 17
      // 1a4: iload 21
      // 1a6: bipush 3
      // 1a7: imul
      // 1a8: iadd
      // 1a9: aload 8
      // 1ab: ifnonnull 175
      // 1ae: istore 24
      // 1b0: lload 2
      // 1b1: iload 18
      // 1b3: iload 22
      // 1b5: bipush 3
      // 1b6: imul
      // 1b7: iadd
      // 1b8: istore 25
      // 1ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28851 ]
      // 1bd: aload 9
      // 1bf: new net/minecraft/class_2338
      // 1c2: dup
      // 1c3: iload 24
      // 1c5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3161 ]
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28852 ]
      // 1cb: lload 2
      // 1cc: lxor
      // 1cd: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: iload 25
      // 1d4: invokespecial net/minecraft/class_2338.<init> (III)V
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28853 ]
      // 1da: lload 2
      // 1db: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: astore 26
      // 1e2: lcmp
      // 1e3: ifge 5a8
      // 1e6: aload 26
      // 1e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28854 ]
      // 1eb: lload 2
      // 1ec: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28855 ]
      // 1f4: lload 2
      // 1f5: invokedynamic Õ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: if_acmpeq 204
      // 1fd: goto 585
      // 200: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 203: athrow
      // 204: bipush 0
      // 205: istore 27
      // 207: iload 27
      // 209: bipush 3
      // 20a: if_icmpge 573
      // 20d: iload 17
      // 20f: iload 21
      // 211: bipush 3
      // 212: imul
      // 213: iadd
      // 214: aload 8
      // 216: ifnonnull 18f
      // 219: iload 27
      // 21b: lload 2
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28856 ]
      // 21f: lcmp
      // 220: ifgt 1a8
      // 223: iadd
      // 224: istore 28
      // 226: bipush 0
      // 227: istore 29
      // 229: iload 29
      // 22b: bipush 3
      // 22c: if_icmpge 563
      // 22f: iload 18
      // 231: iload 22
      // 233: lload 2
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28857 ]
      // 237: lcmp
      // 238: ifgt 61d
      // 23b: bipush 3
      // 23c: aload 8
      // 23e: ifnonnull 61c
      // 241: imul
      // 242: iadd
      // 243: iload 29
      // 245: iadd
      // 246: istore 30
      // 248: aload 9
      // 24a: new net/minecraft/class_2338
      // 24d: dup
      // 24e: iload 28
      // 250: iload 19
      // 252: bipush 1
      // 253: isub
      // 254: iload 30
      // 256: invokespecial net/minecraft/class_2338.<init> (III)V
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28858 ]
      // 25c: lload 2
      // 25d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: astore 31
      // 264: aload 31
      // 266: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28859 ]
      // 269: lload 2
      // 26a: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: instanceof net/minecraft/class_2189
      // 272: lload 2
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28860 ]
      // 276: lcmp
      // 277: ifgt 2c9
      // 27a: aload 8
      // 27c: ifnonnull 2c9
      // 27f: ifeq 299
      // 282: goto 289
      // 285: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 288: athrow
      // 289: bipush 1
      // 28a: lload 2
      // 28b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28861 ]
      // 28e: lcmp
      // 28f: ifge 2c2
      // 292: istore 23
      // 294: aload 8
      // 296: ifnull 573
      // 299: aload 0
      // 29a: aload 31
      // 29c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28862 ]
      // 29f: lload 2
      // 2a0: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: lload 4
      // 2a7: bipush 2
      // 2a8: anewarray 411
      // 2ab: dup_x2
      // 2ac: dup_x2
      // 2ad: pop
      // 2ae: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2b1: bipush 1
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x1
      // 2b5: swap
      // 2b6: bipush 0
      // 2b7: swap
      // 2b8: aastore
      // 2b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28863 ]
      // 2bc: lload 2
      // 2bd: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: goto 2c9
      // 2c5: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c8: athrow
      // 2c9: aload 8
      // 2cb: ifnonnull 2d9
      // 2ce: ifeq 2e0
      // 2d1: goto 2d8
      // 2d4: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2d7: athrow
      // 2d8: bipush 2
      // 2d9: istore 23
      // 2db: aload 8
      // 2dd: ifnull 573
      // 2e0: aload 9
      // 2e2: new net/minecraft/class_2338
      // 2e5: dup
      // 2e6: iload 28
      // 2e8: iload 19
      // 2ea: bipush 3
      // 2eb: iadd
      // 2ec: iload 30
      // 2ee: invokespecial net/minecraft/class_2338.<init> (III)V
      // 2f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28864 ]
      // 2f4: lload 2
      // 2f5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: astore 32
      // 2fc: lload 2
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28865 ]
      // 300: lcmp
      // 301: ifge 33f
      // 304: aload 8
      // 306: ifnonnull 33f
      // 309: aload 0
      // 30a: aload 32
      // 30c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28866 ]
      // 30f: lload 2
      // 310: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: lload 4
      // 317: bipush 2
      // 318: anewarray 411
      // 31b: dup_x2
      // 31c: dup_x2
      // 31d: pop
      // 31e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 321: bipush 1
      // 322: swap
      // 323: aastore
      // 324: dup_x1
      // 325: swap
      // 326: bipush 0
      // 327: swap
      // 328: aastore
      // 329: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28867 ]
      // 32c: lload 2
      // 32d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: ifeq 344
      // 335: goto 33c
      // 338: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 33b: athrow
      // 33c: bipush 2
      // 33d: istore 23
      // 33f: aload 8
      // 341: ifnull 573
      // 344: aload 32
      // 346: aload 8
      // 348: ifnonnull 397
      // 34b: goto 352
      // 34e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 351: athrow
      // 352: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28868 ]
      // 355: lload 2
      // 356: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28869 ]
      // 35e: lload 2
      // 35f: invokedynamic Õ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: if_acmpne 376
      // 367: goto 36e
      // 36a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 36d: athrow
      // 36e: bipush 1
      // 36f: istore 23
      // 371: aload 8
      // 373: ifnull 573
      // 376: aload 9
      // 378: new net/minecraft/class_2338
      // 37b: dup
      // 37c: iload 28
      // 37e: iload 19
      // 380: bipush 1
      // 381: iadd
      // 382: iload 30
      // 384: invokespecial net/minecraft/class_2338.<init> (III)V
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28870 ]
      // 38a: lload 2
      // 38b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: goto 397
      // 393: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 396: athrow
      // 397: astore 33
      // 399: aload 9
      // 39b: new net/minecraft/class_2338
      // 39e: dup
      // 39f: iload 28
      // 3a1: iload 19
      // 3a3: iload 30
      // 3a5: invokespecial net/minecraft/class_2338.<init> (III)V
      // 3a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28871 ]
      // 3ab: lload 2
      // 3ac: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: astore 34
      // 3b3: aload 33
      // 3b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28872 ]
      // 3b8: lload 2
      // 3b9: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: instanceof net/minecraft/class_2189
      // 3c1: aload 8
      // 3c3: ifnonnull 43f
      // 3c6: ifeq 437
      // 3c9: goto 3d0
      // 3cc: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3cf: athrow
      // 3d0: aload 0
      // 3d1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28873 ]
      // 3d4: lload 2
      // 3d5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28874 ]
      // 3dd: lload 2
      // 3de: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28875 ]
      // 3e6: lload 2
      // 3e7: invokedynamic Õ (JJ)Lnet/minecraft/class_4050; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28876 ]
      // 3ef: lload 2
      // 3f0: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: aload 8
      // 3f7: ifnonnull 430
      // 3fa: goto 401
      // 3fd: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 400: athrow
      // 401: ifne 42f
      // 404: goto 40b
      // 407: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 40a: athrow
      // 40b: aload 34
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28877 ]
      // 410: lload 2
      // 411: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: instanceof net/minecraft/class_2189
      // 419: aload 8
      // 41b: ifnonnull 43f
      // 41e: goto 425
      // 421: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 424: athrow
      // 425: ifne 437
      // 428: goto 42f
      // 42b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 42e: athrow
      // 42f: bipush 1
      // 430: istore 23
      // 432: aload 8
      // 434: ifnull 573
      // 437: bipush 0
      // 438: goto 43f
      // 43b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 43e: athrow
      // 43f: istore 35
      // 441: iload 35
      // 443: bipush 3
      // 444: if_icmpge 55b
      // 447: iload 19
      // 449: iload 35
      // 44b: iadd
      // 44c: istore 36
      // 44e: lload 2
      // 44f: new net/minecraft/class_2338
      // 452: dup
      // 453: iload 28
      // 455: iload 36
      // 457: iload 30
      // 459: invokespecial net/minecraft/class_2338.<init> (III)V
      // 45c: astore 37
      // 45e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28878 ]
      // 461: lcmp
      // 462: ifge 673
      // 465: aload 9
      // 467: aload 37
      // 469: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28879 ]
      // 46c: lload 2
      // 46d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: astore 38
      // 474: aload 38
      // 476: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28880 ]
      // 479: lload 2
      // 47a: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: aload 8
      // 481: ifnonnull 672
      // 484: astore 39
      // 486: lload 2
      // 487: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28881 ]
      // 48a: lcmp
      // 48b: ifge 4eb
      // 48e: aload 8
      // 490: ifnonnull 4eb
      // 493: aload 0
      // 494: aload 39
      // 496: lload 4
      // 498: bipush 2
      // 499: anewarray 411
      // 49c: dup_x2
      // 49d: dup_x2
      // 49e: pop
      // 49f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 4a2: bipush 1
      // 4a3: swap
      // 4a4: aastore
      // 4a5: dup_x1
      // 4a6: swap
      // 4a7: bipush 0
      // 4a8: swap
      // 4a9: aastore
      // 4aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28882 ]
      // 4ad: lload 2
      // 4ae: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28883 ]
      // 4b6: lload 2
      // 4b7: lcmp
      // 4b8: iflt 4e9
      // 4bb: ifne 4e8
      // 4be: goto 4c5
      // 4c1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4c4: athrow
      // 4c5: aload 39
      // 4c7: instanceof net/minecraft/class_2384
      // 4ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28884 ]
      // 4cd: lload 2
      // 4ce: lcmp
      // 4cf: iflt 51c
      // 4d2: aload 8
      // 4d4: ifnonnull 51c
      // 4d7: goto 4de
      // 4da: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4dd: athrow
      // 4de: ifeq 4f0
      // 4e1: goto 4e8
      // 4e4: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 4e7: athrow
      // 4e8: bipush 2
      // 4e9: istore 23
      // 4eb: aload 8
      // 4ed: ifnull 573
      // 4f0: aload 0
      // 4f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28885 ]
      // 4f4: lload 2
      // 4f5: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28886 ]
      // 4fd: lload 2
      // 4fe: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28887 ]
      // 506: lload 2
      // 507: invokedynamic Õ (JJ)Lnet/minecraft/class_4050; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28888 ]
      // 50f: lload 2
      // 510: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 515: goto 51c
      // 518: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 51b: athrow
      // 51c: ifeq 544
      // 51f: aload 39
      // 521: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28889 ]
      // 524: lload 2
      // 525: invokedynamic Õ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52a: if_acmpne 544
      // 52d: goto 534
      // 530: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 533: athrow
      // 534: bipush 1
      // 535: istore 23
      // 537: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28890 ]
      // 53a: lload 2
      // 53b: lcmp
      // 53c: ifle 547
      // 53f: aload 8
      // 541: ifnull 573
      // 544: iinc 35 1
      // 547: aload 8
      // 549: ifnull 441
      // 54c: lload 2
      // 54d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28891 ]
      // 550: lcmp
      // 551: ifgt 474
      // 554: goto 55b
      // 557: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 55a: athrow
      // 55b: iinc 29 1
      // 55e: aload 8
      // 560: ifnull 229
      // 563: iinc 27 1
      // 566: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28892 ]
      // 569: lload 2
      // 56a: lcmp
      // 56b: ifle 68b
      // 56e: aload 8
      // 570: ifnull 207
      // 573: aload 20
      // 575: iload 21
      // 577: aaload
      // 578: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28893 ]
      // 57b: lload 2
      // 57c: lcmp
      // 57d: ifle 6c2
      // 580: iload 22
      // 582: iload 23
      // 584: bastore
      // 585: iinc 22 1
      // 588: aload 8
      // 58a: ifnull 18d
      // 58d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28894 ]
      // 590: lload 2
      // 591: lcmp
      // 592: ifle 5a5
      // 595: iinc 21 1
      // 598: aload 8
      // 59a: ifnull 173
      // 59d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28895 ]
      // 5a0: lload 2
      // 5a1: lcmp
      // 5a2: iflt 5a8
      // 5a5: bipush 0
      // 5a6: istore 21
      // 5a8: iload 21
      // 5aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3162 ]
      // 5ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28896 ]
      // 5b0: lload 2
      // 5b1: lxor
      // 5b2: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b7: if_icmpge 68b
      // 5ba: bipush 0
      // 5bb: aload 8
      // 5bd: ifnonnull 694
      // 5c0: istore 22
      // 5c2: iload 22
      // 5c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3163 ]
      // 5c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28897 ]
      // 5ca: lload 2
      // 5cb: lxor
      // 5cc: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d1: if_icmpge 67b
      // 5d4: aload 0
      // 5d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28898 ]
      // 5d8: lload 2
      // 5d9: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28899 ]
      // 5e1: lload 2
      // 5e2: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e7: iload 21
      // 5e9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3164 ]
      // 5ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28900 ]
      // 5ef: lload 2
      // 5f0: lxor
      // 5f1: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f6: isub
      // 5f7: iadd
      // 5f8: istore 23
      // 5fa: aload 0
      // 5fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28901 ]
      // 5fe: lload 2
      // 5ff: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 604: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28902 ]
      // 607: lload 2
      // 608: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60d: iload 22
      // 60f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3165 ]
      // 612: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28903 ]
      // 615: lload 2
      // 616: lxor
      // 617: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61c: isub
      // 61d: aload 8
      // 61f: ifnonnull 5b7
      // 622: iadd
      // 623: istore 24
      // 625: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28904 ]
      // 628: lload 2
      // 629: lcmp
      // 62a: ifle 696
      // 62d: aload 0
      // 62e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28905 ]
      // 631: lload 2
      // 632: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 637: new dev/krypton/3Z
      // 63a: dup
      // 63b: iload 23
      // 63d: lload 6
      // 63f: iload 24
      // 641: invokespecial dev/krypton/3Z.<init> (IJI)V
      // 644: aload 20
      // 646: iload 21
      // 648: aaload
      // 649: iload 22
      // 64b: baload
      // 64c: aload 8
      // 64e: ifnonnull 65c
      // 651: ifne 65f
      // 654: goto 65b
      // 657: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 65a: athrow
      // 65b: bipush 1
      // 65c: goto 660
      // 65f: bipush 0
      // 660: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28906 ]
      // 663: lload 2
      // 664: invokedynamic L (ZJJ)Ljava/lang/Boolean; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 669: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28907 ]
      // 66c: lload 2
      // 66d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 672: pop
      // 673: aload 8
      // 675: iinc 22 1
      // 678: ifnull 5c2
      // 67b: lload 2
      // 67c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28908 ]
      // 67f: lcmp
      // 680: ifgt 693
      // 683: iinc 21 1
      // 686: aload 8
      // 688: ifnull 5a8
      // 68b: lload 2
      // 68c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28909 ]
      // 68f: lcmp
      // 690: ifgt 696
      // 693: bipush 0
      // 694: istore 21
      // 696: iload 21
      // 698: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3166 ]
      // 69b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28910 ]
      // 69e: lload 2
      // 69f: lxor
      // 6a0: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a5: if_icmpge 894
      // 6a8: bipush 0
      // 6a9: istore 22
      // 6ab: iload 22
      // 6ad: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3167 ]
      // 6b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28911 ]
      // 6b3: lload 2
      // 6b4: lxor
      // 6b5: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ba: if_icmpge 884
      // 6bd: aload 20
      // 6bf: iload 21
      // 6c1: aaload
      // 6c2: iload 22
      // 6c4: baload
      // 6c5: aload 8
      // 6c7: ifnonnull 698
      // 6ca: lload 2
      // 6cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28912 ]
      // 6ce: lcmp
      // 6cf: ifge 6a9
      // 6d2: aload 8
      // 6d4: ifnonnull 6ea
      // 6d7: bipush 2
      // 6d8: if_icmpne 874
      // 6db: goto 6e2
      // 6de: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6e1: athrow
      // 6e2: bipush -1
      // 6e3: goto 6ea
      // 6e6: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 6e9: athrow
      // 6ea: istore 23
      // 6ec: iload 23
      // 6ee: bipush 1
      // 6ef: if_icmpgt 874
      // 6f2: bipush -1
      // 6f3: aload 8
      // 6f5: ifnonnull 6ad
      // 6f8: istore 24
      // 6fa: iload 24
      // 6fc: bipush 1
      // 6fd: if_icmpgt 864
      // 700: iload 23
      // 702: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28913 ]
      // 705: lload 2
      // 706: lcmp
      // 707: iflt 718
      // 70a: aload 8
      // 70c: ifnonnull 750
      // 70f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28914 ]
      // 712: lload 2
      // 713: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 718: iload 24
      // 71a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28915 ]
      // 71d: lload 2
      // 71e: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 723: aload 8
      // 725: ifnonnull 6ef
      // 728: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28916 ]
      // 72b: lload 2
      // 72c: lcmp
      // 72d: iflt 6ba
      // 730: goto 737
      // 733: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 736: athrow
      // 737: iadd
      // 738: lload 2
      // 739: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28917 ]
      // 73c: lcmp
      // 73d: ifge 74d
      // 740: bipush 1
      // 741: if_icmple 74b
      // 744: goto 85c
      // 747: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 74a: athrow
      // 74b: iload 21
      // 74d: iload 23
      // 74f: iadd
      // 750: istore 25
      // 752: aload 8
      // 754: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28918 ]
      // 757: lload 2
      // 758: lcmp
      // 759: iflt 861
      // 75c: ifnonnull 85f
      // 75f: iload 22
      // 761: iload 24
      // 763: iadd
      // 764: istore 26
      // 766: iload 25
      // 768: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28919 ]
      // 76b: lload 2
      // 76c: lcmp
      // 76d: ifle 775
      // 770: iflt 85c
      // 773: iload 25
      // 775: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28920 ]
      // 778: lload 2
      // 779: lcmp
      // 77a: iflt 7a9
      // 77d: aload 8
      // 77f: ifnonnull 7a9
      // 782: goto 789
      // 785: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 788: athrow
      // 789: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3168 ]
      // 78c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28921 ]
      // 78f: lload 2
      // 790: lxor
      // 791: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 796: if_icmpge 85c
      // 799: goto 7a0
      // 79c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 79f: athrow
      // 7a0: iload 26
      // 7a2: goto 7a9
      // 7a5: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7a8: athrow
      // 7a9: aload 8
      // 7ab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28922 ]
      // 7ae: lload 2
      // 7af: lcmp
      // 7b0: ifle 7c4
      // 7b3: ifnonnull 7c2
      // 7b6: iflt 85c
      // 7b9: goto 7c0
      // 7bc: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7bf: athrow
      // 7c0: iload 26
      // 7c2: aload 8
      // 7c4: ifnonnull 809
      // 7c7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3169 ]
      // 7ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28923 ]
      // 7cd: lload 2
      // 7ce: lxor
      // 7cf: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d4: if_icmpge 85c
      // 7d7: goto 7de
      // 7da: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7dd: athrow
      // 7de: aload 0
      // 7df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28924 ]
      // 7e2: lload 2
      // 7e3: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28925 ]
      // 7eb: lload 2
      // 7ec: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f1: iload 25
      // 7f3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3170 ]
      // 7f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28926 ]
      // 7f9: lload 2
      // 7fa: lxor
      // 7fb: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 800: isub
      // 801: iadd
      // 802: goto 809
      // 805: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 808: athrow
      // 809: istore 27
      // 80b: aload 0
      // 80c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28927 ]
      // 80f: lload 2
      // 810: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 815: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28928 ]
      // 818: lload 2
      // 819: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81e: iload 26
      // 820: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3171 ]
      // 823: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28929 ]
      // 826: lload 2
      // 827: lxor
      // 828: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82d: isub
      // 82e: iadd
      // 82f: istore 28
      // 831: aload 0
      // 832: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28930 ]
      // 835: lload 2
      // 836: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83b: new dev/krypton/3Z
      // 83e: dup
      // 83f: iload 27
      // 841: lload 6
      // 843: iload 28
      // 845: invokespecial dev/krypton/3Z.<init> (IJI)V
      // 848: bipush 0
      // 849: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28931 ]
      // 84c: lload 2
      // 84d: invokedynamic L (ZJJ)Ljava/lang/Boolean; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 852: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28932 ]
      // 855: lload 2
      // 856: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85b: pop
      // 85c: iinc 24 1
      // 85f: aload 8
      // 861: ifnull 6fa
      // 864: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28933 ]
      // 867: lload 2
      // 868: lcmp
      // 869: iflt 85f
      // 86c: iinc 23 1
      // 86f: aload 8
      // 871: ifnull 6ec
      // 874: lload 2
      // 875: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28934 ]
      // 878: lcmp
      // 879: ifgt 88f
      // 87c: iinc 22 1
      // 87f: aload 8
      // 881: ifnull 6ab
      // 884: lload 2
      // 885: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28935 ]
      // 888: lcmp
      // 889: ifgt 894
      // 88c: iinc 21 1
      // 88f: aload 8
      // 891: ifnull 696
      // 894: return
   }

   private void _d/* $VF was: 0d*/(Object[] param1) {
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
      // 0e: checkcast dev/krypton/7e
      // 11: astore 4
      // 13: pop
      // 14: getstatic dev/krypton/5_.b J
      // 17: lload 2
      // 18: lxor
      // 19: lstore 2
      // 1a: lload 2
      // 1b: dup2
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28936 ]
      // 1f: lxor
      // 20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28937 ]
      // 23: land
      // 24: lstore 5
      // 26: pop2
      // 27: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 2a: astore 7
      // 2c: aload 0
      // 2d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28938 ]
      // 30: lload 2
      // 31: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: astore 8
      // 38: aload 7
      // 3a: aload 0
      // 3b: aload 8
      // 3d: lload 5
      // 3f: aload 4
      // 41: bipush 3
      // 42: anewarray 411
      // 45: dup_x1
      // 46: swap
      // 47: bipush 2
      // 48: swap
      // 49: aastore
      // 4a: dup_x2
      // 4b: dup_x2
      // 4c: pop
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: bipush 1
      // 51: swap
      // 52: aastore
      // 53: dup_x1
      // 54: swap
      // 55: bipush 0
      // 56: swap
      // 57: aastore
      // 58: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28939 ]
      // 5b: lload 2
      // 5c: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: astore 9
      // 63: ifnonnull 85
      // 66: aload 9
      // 68: ifnull 9c
      // 6b: goto 72
      // 6e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 71: athrow
      // 72: aload 0
      // 73: aload 9
      // 75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28940 ]
      // 78: lload 2
      // 79: invokedynamic ñ (Ljava/lang/Object;Ljava/util/ArrayList;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: goto 85
      // 81: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 84: athrow
      // 85: aload 0
      // 86: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3172 ]
      // 89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28941 ]
      // 8c: lload 2
      // 8d: lxor
      // 8e: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28942 ]
      // 96: lload 2
      // 97: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: return
   }

   public ArrayList _/* $VF was: 8*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/7e
      // 007: astore 5
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast dev/krypton/3Z
      // 019: astore 4
      // 01b: pop
      // 01c: getstatic dev/krypton/5_.b J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: lload 2
      // 023: dup2
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28943 ]
      // 027: lxor
      // 028: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28944 ]
      // 02b: land
      // 02c: lstore 6
      // 02e: dup2
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28945 ]
      // 032: lxor
      // 033: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28946 ]
      // 036: land
      // 037: lstore 8
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28947 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28948 ]
      // 041: land
      // 042: lstore 10
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28949 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28950 ]
      // 04c: land
      // 04d: lstore 12
      // 04f: pop2
      // 050: new java/util/ArrayList
      // 053: dup
      // 054: invokespecial java/util/ArrayList.<init> ()V
      // 057: astore 15
      // 059: aload 15
      // 05b: aload 5
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28951 ]
      // 060: lload 2
      // 061: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: pop
      // 067: aload 15
      // 069: aload 5
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28952 ]
      // 06e: lload 2
      // 06f: invokedynamic e (Ljava/lang/Object;JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28953 ]
      // 077: lload 2
      // 078: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: pop
      // 07e: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 081: aload 15
      // 083: aload 5
      // 085: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28954 ]
      // 088: lload 2
      // 089: invokedynamic e (Ljava/lang/Object;JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28955 ]
      // 091: lload 2
      // 092: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: pop
      // 098: astore 14
      // 09a: aload 0
      // 09b: aload 4
      // 09d: lload 6
      // 09f: bipush 2
      // 0a0: anewarray 411
      // 0a3: dup_x2
      // 0a4: dup_x2
      // 0a5: pop
      // 0a6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a9: bipush 1
      // 0aa: swap
      // 0ab: aastore
      // 0ac: dup_x1
      // 0ad: swap
      // 0ae: bipush 0
      // 0af: swap
      // 0b0: aastore
      // 0b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28956 ]
      // 0b4: lload 2
      // 0b5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: aload 0
      // 0bb: getstatic dev/krypton/5_.o J
      // 0be: lload 10
      // 0c0: bipush 2
      // 0c1: anewarray 411
      // 0c4: dup_x2
      // 0c5: dup_x2
      // 0c6: pop
      // 0c7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ca: bipush 1
      // 0cb: swap
      // 0cc: aastore
      // 0cd: dup_x2
      // 0ce: dup_x2
      // 0cf: pop
      // 0d0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d3: bipush 0
      // 0d4: swap
      // 0d5: aastore
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28957 ]
      // 0d9: lload 2
      // 0da: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: lstore 16
      // 0e1: aload 15
      // 0e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28958 ]
      // 0e6: lload 2
      // 0e7: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: astore 18
      // 0ee: aload 18
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28959 ]
      // 0f3: lload 2
      // 0f4: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ifeq 1bd
      // 0fc: aload 18
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28960 ]
      // 101: lload 2
      // 102: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: checkcast dev/krypton/7e
      // 10a: astore 19
      // 10c: aload 0
      // 10d: aload 4
      // 10f: aload 19
      // 111: lload 12
      // 113: bipush 3
      // 114: anewarray 411
      // 117: dup_x2
      // 118: dup_x2
      // 119: pop
      // 11a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11d: bipush 2
      // 11e: swap
      // 11f: aastore
      // 120: dup_x1
      // 121: swap
      // 122: bipush 1
      // 123: swap
      // 124: aastore
      // 125: dup_x1
      // 126: swap
      // 127: bipush 0
      // 128: swap
      // 129: aastore
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28961 ]
      // 12d: lload 2
      // 12e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: astore 20
      // 135: aload 20
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28962 ]
      // 13a: lload 2
      // 13b: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: lload 2
      // 141: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28963 ]
      // 144: lcmp
      // 145: ifge 179
      // 148: aload 14
      // 14a: ifnonnull 179
      // 14d: i2l
      // 14e: lload 16
      // 150: lcmp
      // 151: ifle 162
      // 154: goto 15b
      // 157: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15a: athrow
      // 15b: aload 20
      // 15d: areturn
      // 15e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 161: athrow
      // 162: aload 20
      // 164: aload 14
      // 166: ifnonnull 18e
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28964 ]
      // 16c: lload 2
      // 16d: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: goto 179
      // 175: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 178: athrow
      // 179: ifne 194
      // 17c: aload 20
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28965 ]
      // 181: lload 2
      // 182: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: goto 18e
      // 18a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 18d: athrow
      // 18e: checkcast dev/krypton/3Z
      // 191: goto 196
      // 194: aload 4
      // 196: astore 21
      // 198: aload 14
      // 19a: aload 0
      // 19b: lload 8
      // 19d: aload 21
      // 19f: bipush 2
      // 1a0: anewarray 411
      // 1a3: dup_x1
      // 1a4: swap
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
      // 1b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28966 ]
      // 1b4: lload 2
      // 1b5: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ifnull 0ee
      // 1bd: aconst_null
      // 1be: areturn
   }

   private void _r/* $VF was: 3r*/(Object[] var1) {
      3Z var4 = (3Z)var1[1];
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",28967>()) & (long)Constants.cl<"c",28968>();
      String[] var7 = 7e.3();
      int var8 = c<"r">((int)Constants.ci<"c",3173>(), (long)Constants.cl<"c",28969>() ^ var2);

      label36:
      while (true) {
         int var10000 = var8;

         label34:
         while (var10000 <= 3) {
            int var9 = c<"r">((int)Constants.ci<"c",3174>(), (long)Constants.cl<"c",28970>() ^ var2);

            while (true) {
               if (var9 <= 3) {
                  var10000 = e<"e">(
                     e<"í">(this, (long)Constants.cl<"c",28971>(), var2),
                     new 3Z(e<"í">(var4, (long)Constants.cl<"c",28972>(), var2) + var8, var5, e<"í">(var4, (long)Constants.cl<"c",28973>(), var2) + var9),
                     (long)Constants.cl<"c",28974>(),
                     var2
                  );
                  if (var7 != null) {
                     continue label34;
                  }

                  var11 = var7;
                  if (var2 > (long)Constants.cl<"c",28975>()) {
                     break;
                  }

                  var9++;
                  if (var7 == null) {
                     continue;
                  }
               }

               var8++;
               if (var2 >= (long)Constants.cl<"c",28976>()) {
                  return;
               }

               var11 = var7;
               break;
            }

            if (var11 != null) {
               return;
            }
            continue label36;
         }

         return;
      }
   }

   private void _u/* $VF was: 3u*/(Object[] var1) {
      long var2 = (Long)var1[1];
      3Z var4 = (3Z)var1[0];
      var2 = b ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",28977>()) & (long)Constants.cl<"c",28978>();
      e<"e">(e<"í">(this, (long)Constants.cl<"c",28979>(), var2), this::9, (long)Constants.cl<"c",28980>(), var2);
   }

   private boolean _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3Z
      // 007: astore 5
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 3
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast dev/krypton/3Z
      // 019: astore 2
      // 01a: pop
      // 01b: getstatic dev/krypton/5_.b J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 024: astore 6
      // 026: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3175 ]
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28981 ]
      // 02c: lload 3
      // 02d: lxor
      // 02e: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: istore 7
      // 035: aload 0
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28982 ]
      // 039: lload 3
      // 03a: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28983 ]
      // 042: lload 3
      // 043: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: aload 6
      // 04a: ifnonnull 131
      // 04d: tableswitch 51 0 7 65 116 167 218 65 65 116 116
      // 07c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07f: athrow
      // 080: new java/lang/MatchException
      // 083: dup
      // 084: aconst_null
      // 085: aconst_null
      // 086: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 089: athrow
      // 08a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08d: athrow
      // 08e: aload 2
      // 08f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28984 ]
      // 092: lload 3
      // 093: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: aload 6
      // 09a: ifnonnull 0be
      // 09d: aload 5
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28985 ]
      // 0a2: lload 3
      // 0a3: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: iload 7
      // 0aa: isub
      // 0ab: if_icmpge 0bd
      // 0ae: goto 0b5
      // 0b1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b4: athrow
      // 0b5: bipush 1
      // 0b6: goto 15a
      // 0b9: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0bc: athrow
      // 0bd: bipush 0
      // 0be: goto 15a
      // 0c1: aload 2
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28986 ]
      // 0c5: lload 3
      // 0c6: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: aload 6
      // 0cd: ifnonnull 0f1
      // 0d0: aload 5
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28987 ]
      // 0d5: lload 3
      // 0d6: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: iload 7
      // 0dd: iadd
      // 0de: if_icmple 0f0
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e7: athrow
      // 0e8: bipush 1
      // 0e9: goto 15a
      // 0ec: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ef: athrow
      // 0f0: bipush 0
      // 0f1: goto 15a
      // 0f4: aload 2
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28988 ]
      // 0f8: lload 3
      // 0f9: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 6
      // 100: ifnonnull 124
      // 103: aload 5
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28989 ]
      // 108: lload 3
      // 109: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: iload 7
      // 110: iadd
      // 111: if_icmple 123
      // 114: goto 11b
      // 117: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11a: athrow
      // 11b: bipush 1
      // 11c: goto 15a
      // 11f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 122: athrow
      // 123: bipush 0
      // 124: goto 15a
      // 127: aload 2
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28990 ]
      // 12b: lload 3
      // 12c: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 6
      // 133: ifnonnull 156
      // 136: aload 5
      // 138: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28991 ]
      // 13b: lload 3
      // 13c: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: iload 7
      // 143: isub
      // 144: if_icmpge 159
      // 147: goto 14e
      // 14a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14d: athrow
      // 14e: bipush 1
      // 14f: goto 156
      // 152: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 155: athrow
      // 156: goto 15a
      // 159: bipush 0
      // 15a: ireturn
   }

   private boolean _/* $VF was: 8*/(Object[] var1) {
      long var3 = (Long)var1[0];
      var3 = b ^ var3;
      return e<"e">(e<"í">(this, (long)Constants.cl<"c",28992>(), var3), var1[1], (long)Constants.cl<"c",28993>(), var3);
   }

   private ArrayList _/* $VF was: 3*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/7e
      // 007: astore 2
      // 008: dup
      // 009: bipush 0
      // 00a: aaload
      // 00b: checkcast dev/krypton/3Z
      // 00e: astore 5
      // 010: dup
      // 011: bipush 2
      // 012: aaload
      // 013: checkcast java/lang/Long
      // 016: invokevirtual java/lang/Long.longValue ()J
      // 019: lstore 3
      // 01a: pop
      // 01b: getstatic dev/krypton/5_.b J
      // 01e: lload 3
      // 01f: lxor
      // 020: lstore 3
      // 021: lload 3
      // 022: dup2
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28994 ]
      // 026: lxor
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28995 ]
      // 02a: land
      // 02b: lstore 6
      // 02d: dup2
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28996 ]
      // 031: lxor
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28997 ]
      // 035: land
      // 036: lstore 8
      // 038: dup2
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28998 ]
      // 03c: lxor
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 28999 ]
      // 040: land
      // 041: lstore 10
      // 043: dup2
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29000 ]
      // 047: lxor
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29001 ]
      // 04b: land
      // 04c: lstore 12
      // 04e: dup2
      // 04f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29002 ]
      // 052: lxor
      // 053: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29003 ]
      // 056: land
      // 057: lstore 14
      // 059: dup2
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29004 ]
      // 05d: lxor
      // 05e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29005 ]
      // 061: land
      // 062: lstore 16
      // 064: dup2
      // 065: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29006 ]
      // 068: lxor
      // 069: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29007 ]
      // 06c: land
      // 06d: dup2
      // 06e: bipush 16
      // 070: lushr
      // 071: lstore 18
      // 073: dup2
      // 074: bipush 48
      // 076: lshl
      // 077: bipush 48
      // 079: lushr
      // 07a: l2i
      // 07b: istore 20
      // 07d: pop2
      // 07e: pop2
      // 07f: new java/util/PriorityQueue
      // 082: dup
      // 083: lload 16
      // 085: invokedynamic applyAsInt (J)Ljava/util/function/ToIntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)I, dev/krypton/5_.2 (JLdev/krypton/0x;)I, (Ldev/krypton/0x;)I ]
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29008 ]
      // 08d: lload 3
      // 08e: invokedynamic L (Ljava/lang/Object;JJ)Ljava/util/Comparator; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: invokespecial java/util/PriorityQueue.<init> (Ljava/util/Comparator;)V
      // 096: astore 22
      // 098: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09b: new java/util/HashSet
      // 09e: dup
      // 09f: invokespecial java/util/HashSet.<init> ()V
      // 0a2: astore 23
      // 0a4: astore 21
      // 0a6: new dev/krypton/0x
      // 0a9: dup
      // 0aa: aload 5
      // 0ac: lload 12
      // 0ae: aconst_null
      // 0af: bipush 0
      // 0b0: bipush 0
      // 0b1: invokespecial dev/krypton/0x.<init> (Ldev/krypton/3Z;JLdev/krypton/0x;II)V
      // 0b4: astore 24
      // 0b6: aload 22
      // 0b8: aload 24
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29009 ]
      // 0bd: lload 3
      // 0be: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: pop
      // 0c4: aload 24
      // 0c6: astore 25
      // 0c8: bipush 0
      // 0c9: istore 26
      // 0cb: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3176 ]
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29010 ]
      // 0d1: lload 3
      // 0d2: lxor
      // 0d3: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: newarray 10
      // 0da: dup
      // 0db: bipush 0
      // 0dc: bipush 0
      // 0dd: iastore
      // 0de: dup
      // 0df: bipush 1
      // 0e0: bipush -1
      // 0e1: iastore
      // 0e2: dup
      // 0e3: bipush 2
      // 0e4: bipush 1
      // 0e5: iastore
      // 0e6: dup
      // 0e7: bipush 3
      // 0e8: bipush 0
      // 0e9: iastore
      // 0ea: dup
      // 0eb: bipush 4
      // 0ec: bipush -1
      // 0ed: iastore
      // 0ee: dup
      // 0ef: bipush 5
      // 0f0: bipush 1
      // 0f1: iastore
      // 0f2: dup
      // 0f3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3177 ]
      // 0f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29011 ]
      // 0f9: lload 3
      // 0fa: lxor
      // 0fb: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: bipush -1
      // 101: iastore
      // 102: dup
      // 103: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3178 ]
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29012 ]
      // 109: lload 3
      // 10a: lxor
      // 10b: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: bipush 1
      // 111: iastore
      // 112: astore 27
      // 114: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3179 ]
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29013 ]
      // 11a: lload 3
      // 11b: lxor
      // 11c: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: newarray 10
      // 123: dup
      // 124: bipush 0
      // 125: bipush -1
      // 126: iastore
      // 127: dup
      // 128: bipush 1
      // 129: bipush 0
      // 12a: iastore
      // 12b: dup
      // 12c: bipush 2
      // 12d: bipush 0
      // 12e: iastore
      // 12f: dup
      // 130: bipush 3
      // 131: bipush 1
      // 132: iastore
      // 133: dup
      // 134: bipush 4
      // 135: bipush -1
      // 136: iastore
      // 137: dup
      // 138: bipush 5
      // 139: bipush -1
      // 13a: iastore
      // 13b: dup
      // 13c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3180 ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29014 ]
      // 142: lload 3
      // 143: lxor
      // 144: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: bipush 1
      // 14a: iastore
      // 14b: dup
      // 14c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3181 ]
      // 14f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29015 ]
      // 152: lload 3
      // 153: lxor
      // 154: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: bipush 1
      // 15a: iastore
      // 15b: astore 28
      // 15d: aload 22
      // 15f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29016 ]
      // 162: lload 3
      // 163: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ifne 39d
      // 16b: aload 22
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29017 ]
      // 170: lload 3
      // 171: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: checkcast dev/krypton/0x
      // 179: astore 29
      // 17b: lload 3
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29018 ]
      // 17f: lcmp
      // 180: ifgt 1c6
      // 183: aload 23
      // 185: aload 21
      // 187: ifnonnull 1b1
      // 18a: aload 29
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29019 ]
      // 18f: lload 3
      // 190: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29020 ]
      // 198: lload 3
      // 199: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ifeq 1af
      // 1a1: goto 1a8
      // 1a4: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a7: athrow
      // 1a8: goto 15d
      // 1ab: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ae: athrow
      // 1af: aload 23
      // 1b1: aload 29
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29021 ]
      // 1b6: lload 3
      // 1b7: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29022 ]
      // 1bf: lload 3
      // 1c0: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: pop
      // 1c6: aload 0
      // 1c7: lload 18
      // 1c9: aload 5
      // 1cb: aload 29
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29023 ]
      // 1d0: lload 3
      // 1d1: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: iload 20
      // 1d8: i2s
      // 1d9: swap
      // 1da: aload 2
      // 1db: bipush 5
      // 1dc: anewarray 411
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: bipush 4
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x1
      // 1e5: swap
      // 1e6: bipush 3
      // 1e7: swap
      // 1e8: aastore
      // 1e9: dup_x1
      // 1ea: swap
      // 1eb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1ee: bipush 2
      // 1ef: swap
      // 1f0: aastore
      // 1f1: dup_x1
      // 1f2: swap
      // 1f3: bipush 1
      // 1f4: swap
      // 1f5: aastore
      // 1f6: dup_x2
      // 1f7: dup_x2
      // 1f8: pop
      // 1f9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fc: bipush 0
      // 1fd: swap
      // 1fe: aastore
      // 1ff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29024 ]
      // 202: lload 3
      // 203: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: istore 30
      // 20a: iload 30
      // 20c: aload 21
      // 20e: ifnonnull 226
      // 211: iload 26
      // 213: if_icmple 225
      // 216: goto 21d
      // 219: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 21c: athrow
      // 21d: iload 30
      // 21f: istore 26
      // 221: aload 29
      // 223: astore 25
      // 225: bipush 0
      // 226: istore 31
      // 228: iload 31
      // 22a: aload 27
      // 22c: arraylength
      // 22d: if_icmpge 398
      // 230: aload 29
      // 232: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29025 ]
      // 235: lload 3
      // 236: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29026 ]
      // 23e: lload 3
      // 23f: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 27
      // 246: aload 21
      // 248: ifnonnull 22c
      // 24b: iload 31
      // 24d: iaload
      // 24e: iadd
      // 24f: istore 32
      // 251: aload 29
      // 253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29027 ]
      // 256: lload 3
      // 257: lload 3
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29028 ]
      // 25b: lcmp
      // 25c: ifge 236
      // 25f: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29029 ]
      // 267: lload 3
      // 268: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 28
      // 26f: iload 31
      // 271: iaload
      // 272: iadd
      // 273: istore 33
      // 275: new dev/krypton/3Z
      // 278: dup
      // 279: iload 32
      // 27b: lload 8
      // 27d: iload 33
      // 27f: invokespecial dev/krypton/3Z.<init> (IJI)V
      // 282: astore 34
      // 284: aload 0
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29030 ]
      // 288: lload 3
      // 289: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: aload 34
      // 290: bipush 0
      // 291: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29031 ]
      // 294: lload 3
      // 295: invokedynamic L (ZJJ)Ljava/lang/Boolean; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29032 ]
      // 29d: lload 3
      // 29e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: checkcast java/lang/Boolean
      // 2a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29033 ]
      // 2a9: lload 3
      // 2aa: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29034 ]
      // 2b2: lload 3
      // 2b3: lcmp
      // 2b4: ifle 2db
      // 2b7: aload 21
      // 2b9: ifnonnull 2db
      // 2bc: ifne 2ce
      // 2bf: goto 2c6
      // 2c2: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c5: athrow
      // 2c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29035 ]
      // 2c9: lload 3
      // 2ca: lcmp
      // 2cb: ifge 390
      // 2ce: aload 23
      // 2d0: aload 34
      // 2d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29036 ]
      // 2d5: lload 3
      // 2d6: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: aload 21
      // 2dd: lload 3
      // 2de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29037 ]
      // 2e1: lcmp
      // 2e2: ifge 31c
      // 2e5: ifnonnull 31a
      // 2e8: ifeq 2fa
      // 2eb: goto 2f2
      // 2ee: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2f1: athrow
      // 2f2: lload 3
      // 2f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29038 ]
      // 2f6: lcmp
      // 2f7: iflt 390
      // 2fa: aload 0
      // 2fb: lload 10
      // 2fd: aload 34
      // 2ff: bipush 2
      // 300: anewarray 411
      // 303: dup_x1
      // 304: swap
      // 305: bipush 1
      // 306: swap
      // 307: aastore
      // 308: dup_x2
      // 309: dup_x2
      // 30a: pop
      // 30b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30e: bipush 0
      // 30f: swap
      // 310: aastore
      // 311: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29039 ]
      // 314: lload 3
      // 315: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: aload 21
      // 31c: ifnonnull 33e
      // 31f: ifeq 331
      // 322: goto 329
      // 325: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 328: athrow
      // 329: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29040 ]
      // 32c: lload 3
      // 32d: lcmp
      // 32e: ifgt 390
      // 331: aload 29
      // 333: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29041 ]
      // 336: lload 3
      // 337: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: bipush 1
      // 33d: iadd
      // 33e: istore 35
      // 340: aload 0
      // 341: aload 34
      // 343: lload 14
      // 345: aload 5
      // 347: aload 2
      // 348: bipush 4
      // 349: anewarray 411
      // 34c: dup_x1
      // 34d: swap
      // 34e: bipush 3
      // 34f: swap
      // 350: aastore
      // 351: dup_x1
      // 352: swap
      // 353: bipush 2
      // 354: swap
      // 355: aastore
      // 356: dup_x2
      // 357: dup_x2
      // 358: pop
      // 359: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 35c: bipush 1
      // 35d: swap
      // 35e: aastore
      // 35f: dup_x1
      // 360: swap
      // 361: bipush 0
      // 362: swap
      // 363: aastore
      // 364: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29042 ]
      // 367: lload 3
      // 368: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: istore 36
      // 36f: new dev/krypton/0x
      // 372: dup
      // 373: aload 34
      // 375: lload 12
      // 377: aload 29
      // 379: iload 35
      // 37b: iload 36
      // 37d: invokespecial dev/krypton/0x.<init> (Ldev/krypton/3Z;JLdev/krypton/0x;II)V
      // 380: astore 37
      // 382: aload 22
      // 384: aload 37
      // 386: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29043 ]
      // 389: lload 3
      // 38a: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: pop
      // 390: iinc 31 1
      // 393: aload 21
      // 395: ifnull 228
      // 398: aload 21
      // 39a: ifnull 15d
      // 39d: aload 0
      // 39e: aload 25
      // 3a0: lload 6
      // 3a2: bipush 2
      // 3a3: anewarray 411
      // 3a6: dup_x2
      // 3a7: dup_x2
      // 3a8: pop
      // 3a9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3ac: bipush 1
      // 3ad: swap
      // 3ae: aastore
      // 3af: dup_x1
      // 3b0: swap
      // 3b1: bipush 0
      // 3b2: swap
      // 3b3: aastore
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29044 ]
      // 3b7: lload 3
      // 3b8: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: astore 29
      // 3bf: aload 29
      // 3c1: areturn
   }

   private int _/* $VF was: 3*/(Object[] param1) {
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
      // 00c: bipush 2
      // 00d: aaload
      // 00e: checkcast java/lang/Integer
      // 011: invokevirtual java/lang/Integer.intValue ()I
      // 014: istore 5
      // 016: dup
      // 017: bipush 1
      // 018: aaload
      // 019: checkcast dev/krypton/3Z
      // 01c: astore 7
      // 01e: dup
      // 01f: bipush 3
      // 020: aaload
      // 021: checkcast dev/krypton/3Z
      // 024: astore 6
      // 026: pop
      // 027: lload 3
      // 028: bipush 16
      // 02a: lshl
      // 02b: iload 5
      // 02d: i2l
      // 02e: bipush 48
      // 030: lshl
      // 031: bipush 48
      // 033: lushr
      // 034: lor
      // 035: getstatic dev/krypton/5_.b J
      // 038: lxor
      // 039: lstore 8
      // 03b: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 03e: astore 10
      // 040: aload 1
      // 041: bipush 4
      // 042: aaload
      // 043: checkcast dev/krypton/7e
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29045 ]
      // 049: lload 8
      // 04b: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 10
      // 052: ifnonnull 1c1
      // 055: tableswitch 51 0 7 65 93 149 121 177 231 285 339
      // 084: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 087: athrow
      // 088: new java/lang/MatchException
      // 08b: dup
      // 08c: aconst_null
      // 08d: aconst_null
      // 08e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 091: athrow
      // 092: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 095: athrow
      // 096: aload 7
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29046 ]
      // 09b: lload 8
      // 09d: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: aload 6
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29047 ]
      // 0a7: lload 8
      // 0a9: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: isub
      // 0af: goto 1db
      // 0b2: aload 6
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29048 ]
      // 0b7: lload 8
      // 0b9: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: aload 7
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29049 ]
      // 0c3: lload 8
      // 0c5: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: isub
      // 0cb: goto 1db
      // 0ce: aload 7
      // 0d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29050 ]
      // 0d3: lload 8
      // 0d5: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 6
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29051 ]
      // 0df: lload 8
      // 0e1: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: isub
      // 0e7: goto 1db
      // 0ea: aload 6
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29052 ]
      // 0ef: lload 8
      // 0f1: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: aload 7
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29053 ]
      // 0fb: lload 8
      // 0fd: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: isub
      // 103: goto 1db
      // 106: aload 7
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29054 ]
      // 10b: lload 8
      // 10d: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: aload 6
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29055 ]
      // 117: lload 8
      // 119: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: isub
      // 11f: aload 6
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29056 ]
      // 124: lload 8
      // 126: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aload 7
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29057 ]
      // 130: lload 8
      // 132: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: isub
      // 138: iadd
      // 139: goto 1db
      // 13c: aload 7
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29058 ]
      // 141: lload 8
      // 143: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 6
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29059 ]
      // 14d: lload 8
      // 14f: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: isub
      // 155: aload 7
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29060 ]
      // 15a: lload 8
      // 15c: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: aload 6
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29061 ]
      // 166: lload 8
      // 168: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: isub
      // 16e: iadd
      // 16f: goto 1db
      // 172: aload 6
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29062 ]
      // 177: lload 8
      // 179: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: aload 7
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29063 ]
      // 183: lload 8
      // 185: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: isub
      // 18b: aload 6
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29064 ]
      // 190: lload 8
      // 192: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: aload 7
      // 199: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29065 ]
      // 19c: lload 8
      // 19e: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: isub
      // 1a4: iadd
      // 1a5: goto 1db
      // 1a8: aload 6
      // 1aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29066 ]
      // 1ad: lload 8
      // 1af: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: aload 7
      // 1b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29067 ]
      // 1b9: lload 8
      // 1bb: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: isub
      // 1c1: aload 7
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29068 ]
      // 1c6: lload 8
      // 1c8: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: aload 6
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29069 ]
      // 1d2: lload 8
      // 1d4: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: isub
      // 1da: iadd
      // 1db: ireturn
   }

   private 7e _/* $VF was: 7*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/3Z
      // 007: astore 5
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: dup
      // 014: bipush 1
      // 015: aaload
      // 016: checkcast dev/krypton/3Z
      // 019: astore 4
      // 01b: pop
      // 01c: getstatic dev/krypton/5_.b J
      // 01f: lload 2
      // 020: lxor
      // 021: lstore 2
      // 022: aload 5
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29070 ]
      // 027: lload 2
      // 028: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: aload 4
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29071 ]
      // 032: lload 2
      // 033: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: isub
      // 039: istore 7
      // 03b: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 03e: aload 5
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29072 ]
      // 043: lload 2
      // 044: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 4
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29073 ]
      // 04e: lload 2
      // 04f: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: isub
      // 055: istore 8
      // 057: astore 6
      // 059: iload 7
      // 05b: aload 6
      // 05d: ifnonnull 09a
      // 060: ifne 098
      // 063: goto 06a
      // 066: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 069: athrow
      // 06a: iload 8
      // 06c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29074 ]
      // 06f: lload 2
      // 070: lcmp
      // 071: iflt 09a
      // 074: aload 6
      // 076: ifnonnull 09a
      // 079: goto 080
      // 07c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07f: athrow
      // 080: ifge 098
      // 083: goto 08a
      // 086: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 089: athrow
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29075 ]
      // 08d: lload 2
      // 08e: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: areturn
      // 094: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 097: athrow
      // 098: iload 7
      // 09a: aload 6
      // 09c: ifnonnull 0d9
      // 09f: ifne 0d7
      // 0a2: goto 0a9
      // 0a5: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a8: athrow
      // 0a9: iload 8
      // 0ab: lload 2
      // 0ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29076 ]
      // 0af: lcmp
      // 0b0: ifgt 0d9
      // 0b3: aload 6
      // 0b5: ifnonnull 0d9
      // 0b8: goto 0bf
      // 0bb: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0be: athrow
      // 0bf: ifle 0d7
      // 0c2: goto 0c9
      // 0c5: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c8: athrow
      // 0c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29077 ]
      // 0cc: lload 2
      // 0cd: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: areturn
      // 0d3: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d6: athrow
      // 0d7: iload 7
      // 0d9: aload 6
      // 0db: ifnonnull 118
      // 0de: ifge 116
      // 0e1: goto 0e8
      // 0e4: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e7: athrow
      // 0e8: iload 8
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29078 ]
      // 0ed: lload 2
      // 0ee: lcmp
      // 0ef: ifle 118
      // 0f2: aload 6
      // 0f4: ifnonnull 118
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fd: athrow
      // 0fe: ifne 116
      // 101: goto 108
      // 104: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 107: athrow
      // 108: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29079 ]
      // 10b: lload 2
      // 10c: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: areturn
      // 112: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 115: athrow
      // 116: iload 7
      // 118: aload 6
      // 11a: ifnonnull 157
      // 11d: ifle 155
      // 120: goto 127
      // 123: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 126: athrow
      // 127: iload 8
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29080 ]
      // 12c: lload 2
      // 12d: lcmp
      // 12e: iflt 157
      // 131: aload 6
      // 133: ifnonnull 157
      // 136: goto 13d
      // 139: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 13c: athrow
      // 13d: ifne 155
      // 140: goto 147
      // 143: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 146: athrow
      // 147: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29081 ]
      // 14a: lload 2
      // 14b: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: areturn
      // 151: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 154: athrow
      // 155: iload 7
      // 157: aload 6
      // 159: ifnonnull 196
      // 15c: ifle 194
      // 15f: goto 166
      // 162: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 165: athrow
      // 166: iload 8
      // 168: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29082 ]
      // 16b: lload 2
      // 16c: lcmp
      // 16d: ifle 196
      // 170: aload 6
      // 172: ifnonnull 196
      // 175: goto 17c
      // 178: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17b: athrow
      // 17c: ifge 194
      // 17f: goto 186
      // 182: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 185: athrow
      // 186: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29083 ]
      // 189: lload 2
      // 18a: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: areturn
      // 190: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 193: athrow
      // 194: iload 7
      // 196: aload 6
      // 198: ifnonnull 1d5
      // 19b: ifge 1d3
      // 19e: goto 1a5
      // 1a1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a4: athrow
      // 1a5: iload 8
      // 1a7: lload 2
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29084 ]
      // 1ab: lcmp
      // 1ac: ifgt 1d5
      // 1af: aload 6
      // 1b1: ifnonnull 1d5
      // 1b4: goto 1bb
      // 1b7: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ba: athrow
      // 1bb: ifge 1d3
      // 1be: goto 1c5
      // 1c1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c4: athrow
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29085 ]
      // 1c8: lload 2
      // 1c9: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: areturn
      // 1cf: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d2: athrow
      // 1d3: iload 7
      // 1d5: aload 6
      // 1d7: ifnonnull 214
      // 1da: ifle 212
      // 1dd: goto 1e4
      // 1e0: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e3: athrow
      // 1e4: iload 8
      // 1e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29086 ]
      // 1e9: lload 2
      // 1ea: lcmp
      // 1eb: ifle 214
      // 1ee: aload 6
      // 1f0: ifnonnull 214
      // 1f3: goto 1fa
      // 1f6: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f9: athrow
      // 1fa: ifle 212
      // 1fd: goto 204
      // 200: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 203: athrow
      // 204: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29087 ]
      // 207: lload 2
      // 208: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: areturn
      // 20e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 211: athrow
      // 212: iload 7
      // 214: aload 6
      // 216: ifnonnull 225
      // 219: ifge 236
      // 21c: goto 223
      // 21f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 222: athrow
      // 223: iload 8
      // 225: ifle 236
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29088 ]
      // 22b: lload 2
      // 22c: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: areturn
      // 232: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 235: athrow
      // 236: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29089 ]
      // 239: lload 2
      // 23a: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: areturn
   }

   private int _/* $VF was: 2*/(Object[] param1) {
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
      // 00a: lstore 5
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast dev/krypton/3Z
      // 012: astore 4
      // 014: dup
      // 015: bipush 0
      // 016: aaload
      // 017: checkcast dev/krypton/3Z
      // 01a: astore 3
      // 01b: pop
      // 01c: getstatic dev/krypton/5_.b J
      // 01f: lload 5
      // 021: lxor
      // 022: lstore 5
      // 024: aload 3
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29090 ]
      // 028: lload 5
      // 02a: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: aload 4
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29091 ]
      // 034: lload 5
      // 036: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: isub
      // 03c: istore 8
      // 03e: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 041: aload 3
      // 042: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29092 ]
      // 045: lload 5
      // 047: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: aload 4
      // 04e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29093 ]
      // 051: lload 5
      // 053: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: isub
      // 059: istore 9
      // 05b: astore 7
      // 05d: aload 1
      // 05e: bipush 3
      // 05f: aaload
      // 060: checkcast dev/krypton/7e
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29094 ]
      // 066: lload 5
      // 068: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 7
      // 06f: ifnonnull 154
      // 072: tableswitch 50 0 7 64 84 125 105 146 170 194 220
      // 0a0: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a3: athrow
      // 0a4: new java/lang/MatchException
      // 0a7: dup
      // 0a8: aconst_null
      // 0a9: aconst_null
      // 0aa: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0ad: athrow
      // 0ae: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b1: athrow
      // 0b2: iload 9
      // 0b4: iload 8
      // 0b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29095 ]
      // 0b9: lload 5
      // 0bb: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: bipush 2
      // 0c1: imul
      // 0c2: iadd
      // 0c3: goto 165
      // 0c6: iload 9
      // 0c8: ineg
      // 0c9: iload 8
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29096 ]
      // 0ce: lload 5
      // 0d0: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: bipush 2
      // 0d6: imul
      // 0d7: iadd
      // 0d8: goto 165
      // 0db: iload 8
      // 0dd: iload 9
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29097 ]
      // 0e2: lload 5
      // 0e4: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: bipush 2
      // 0ea: imul
      // 0eb: iadd
      // 0ec: goto 165
      // 0ef: iload 8
      // 0f1: ineg
      // 0f2: iload 9
      // 0f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29098 ]
      // 0f7: lload 5
      // 0f9: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: bipush 2
      // 0ff: imul
      // 100: iadd
      // 101: goto 165
      // 104: iload 9
      // 106: iload 8
      // 108: isub
      // 109: iload 9
      // 10b: iload 8
      // 10d: iadd
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29099 ]
      // 111: lload 5
      // 113: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: iadd
      // 119: goto 165
      // 11c: iload 9
      // 11e: iload 8
      // 120: iadd
      // 121: iload 9
      // 123: iload 8
      // 125: isub
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29100 ]
      // 129: lload 5
      // 12b: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: iadd
      // 131: goto 165
      // 134: iload 9
      // 136: ineg
      // 137: iload 8
      // 139: isub
      // 13a: iload 9
      // 13c: ineg
      // 13d: iload 8
      // 13f: iadd
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29101 ]
      // 143: lload 5
      // 145: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: iadd
      // 14b: goto 165
      // 14e: iload 9
      // 150: ineg
      // 151: iload 8
      // 153: iadd
      // 154: iload 9
      // 156: ineg
      // 157: iload 8
      // 159: isub
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29102 ]
      // 15d: lload 5
      // 15f: invokedynamic L (IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: iadd
      // 165: ireturn
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private ArrayList _/* $VF was: 0*/(Object[] var1) {
      long var3 = (Long)var1[1];
      0x var2 = (0x)var1[0];
      var3 = b ^ var3;
      ArrayList var6 = new ArrayList();
      String[] var10000 = 7e.3();
      0x var7 = var2;
      String[] var5 = var10000;

      label24:
      while (true) {
         if (var7 != null) {
            var9 = var6;
            if (var5 != null) {
               break;
            }

            e<"e">(var6, e<"í">(var7, (long)Constants.cl<"c",29103>(), var3), (long)Constants.cl<"c",29104>(), var3);
         } else if ((long)Constants.cl<"c",29106>() >= var3) {
            var9 = var6;
            break;
         }

         do {
            var7 = e<"í">(var7, (long)Constants.cl<"c",29105>(), var3);
            if (var5 == null) {
               continue label24;
            }
         } while ((long)Constants.cl<"c",29106>() < var3);

         var9 = var6;
         break;
      }

      return var9;
   }

   private void _q/* $VF was: 6q*/(Object[] param1) {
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
      // 00e: checkcast dev/krypton/71
      // 011: astore 2
      // 012: pop
      // 013: getstatic dev/krypton/5_.b J
      // 016: lload 3
      // 017: lxor
      // 018: lstore 3
      // 019: lload 3
      // 01a: dup2
      // 01b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29107 ]
      // 01e: lxor
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29108 ]
      // 022: land
      // 023: lstore 5
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29109 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29110 ]
      // 02d: land
      // 02e: lstore 7
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29111 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29112 ]
      // 038: land
      // 039: lstore 9
      // 03b: pop2
      // 03c: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 03f: astore 11
      // 041: aload 0
      // 042: aload 11
      // 044: ifnonnull 06b
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29113 ]
      // 04a: lload 3
      // 04b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29114 ]
      // 053: lload 3
      // 054: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ifnull 0a0
      // 05c: goto 063
      // 05f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 062: athrow
      // 063: aload 0
      // 064: goto 06b
      // 067: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06a: athrow
      // 06b: aload 11
      // 06d: ifnonnull 094
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29115 ]
      // 073: lload 3
      // 074: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29116 ]
      // 07c: lload 3
      // 07d: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ifnull 0a0
      // 085: goto 08c
      // 088: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08b: athrow
      // 08c: aload 0
      // 08d: goto 094
      // 090: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 093: athrow
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29117 ]
      // 097: lload 3
      // 098: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ifnonnull 0a5
      // 0a0: return
      // 0a1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a4: athrow
      // 0a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3182 ]
      // 0a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29118 ]
      // 0ab: lload 3
      // 0ac: lxor
      // 0ad: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: istore 12
      // 0b4: aload 0
      // 0b5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29119 ]
      // 0b8: lload 3
      // 0b9: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29120 ]
      // 0c1: lload 3
      // 0c2: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29121 ]
      // 0ca: lload 3
      // 0cb: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2028 ]
      // 0d3: dadd
      // 0d4: dstore 13
      // 0d6: new dev/krypton/2l
      // 0d9: dup
      // 0da: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3183 ]
      // 0dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29122 ]
      // 0e0: lload 3
      // 0e1: lxor
      // 0e2: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: bipush 0
      // 0e8: bipush 0
      // 0e9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3184 ]
      // 0ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29123 ]
      // 0ef: lload 3
      // 0f0: lxor
      // 0f1: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: lload 7
      // 0f8: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 0fb: astore 15
      // 0fd: aload 0
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29124 ]
      // 101: lload 3
      // 102: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29125 ]
      // 10a: lload 3
      // 10b: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: iload 12
      // 112: isub
      // 113: istore 16
      // 115: iload 16
      // 117: aload 0
      // 118: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29126 ]
      // 11b: lload 3
      // 11c: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29127 ]
      // 124: lload 3
      // 125: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: iload 12
      // 12c: iadd
      // 12d: if_icmpgt 22c
      // 130: aload 0
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29128 ]
      // 134: lload 3
      // 135: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29129 ]
      // 13d: lload 3
      // 13e: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: iload 12
      // 145: isub
      // 146: istore 17
      // 148: iload 17
      // 14a: aload 0
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29130 ]
      // 14e: lload 3
      // 14f: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/3Z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29131 ]
      // 157: lload 3
      // 158: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: iload 12
      // 15f: iadd
      // 160: if_icmpgt 21c
      // 163: new dev/krypton/3Z
      // 166: dup
      // 167: iload 16
      // 169: lload 5
      // 16b: iload 17
      // 16d: invokespecial dev/krypton/3Z.<init> (IJI)V
      // 170: astore 18
      // 172: aload 0
      // 173: aload 11
      // 175: ifnonnull 131
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29132 ]
      // 17b: lload 3
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29133 ]
      // 17f: lload 3
      // 180: lcmp
      // 181: iflt 135
      // 184: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aload 18
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29134 ]
      // 18e: lload 3
      // 18f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: checkcast java/lang/Boolean
      // 197: astore 19
      // 199: aload 11
      // 19b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29135 ]
      // 19e: lload 3
      // 19f: lcmp
      // 1a0: iflt 219
      // 1a3: ifnonnull 217
      // 1a6: aload 19
      // 1a8: ifnull 214
      // 1ab: goto 1b2
      // 1ae: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b1: athrow
      // 1b2: aload 19
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29136 ]
      // 1b7: lload 3
      // 1b8: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ifeq 1ce
      // 1c0: goto 1c7
      // 1c3: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c6: athrow
      // 1c7: goto 214
      // 1ca: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1cd: athrow
      // 1ce: aload 0
      // 1cf: lload 9
      // 1d1: aload 2
      // 1d2: iload 16
      // 1d4: iload 17
      // 1d6: dload 13
      // 1d8: aload 15
      // 1da: bipush 6
      // 1dc: anewarray 411
      // 1df: dup_x1
      // 1e0: swap
      // 1e1: bipush 5
      // 1e2: swap
      // 1e3: aastore
      // 1e4: dup_x2
      // 1e5: dup_x2
      // 1e6: pop
      // 1e7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ea: bipush 4
      // 1eb: swap
      // 1ec: aastore
      // 1ed: dup_x1
      // 1ee: swap
      // 1ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f2: bipush 3
      // 1f3: swap
      // 1f4: aastore
      // 1f5: dup_x1
      // 1f6: swap
      // 1f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: bipush 1
      // 200: swap
      // 201: aastore
      // 202: dup_x2
      // 203: dup_x2
      // 204: pop
      // 205: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 208: bipush 0
      // 209: swap
      // 20a: aastore
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29137 ]
      // 20e: lload 3
      // 20f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: iinc 17 1
      // 217: aload 11
      // 219: ifnull 148
      // 21c: lload 3
      // 21d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29138 ]
      // 220: lcmp
      // 221: ifgt 148
      // 224: iinc 16 1
      // 227: aload 11
      // 229: ifnull 115
      // 22c: return
   }

   private void _v/* $VF was: 7v*/(Object[] var1) {
      int var8 = (Integer)var1[3];
      double var6 = (Double)var1[4];
      71 var5 = (71)var1[1];
      int var9 = (Integer)var1[2];
      2l var2 = (2l)var1[5];
      long var3 = (Long)var1[0];
      var3 = b ^ var3;
      long var10 = (var3 ^ (long)Constants.cl<"c",29139>()) & (long)Constants.cl<"c",29140>();
      double var12 = var9 * 3;
      double var14 = var8 * 3;
      double var16 = var12 + (double)Constants.cd<"c",2029>();
      double var18 = var14 + (double)Constants.cd<"c",2030>();
      9x var10000 = e<"í">(var5, (long)Constants.cl<"c",29141>(), var3);
      Object[] var10010 = new Object[]{null, null, null, null, null, null, var14, var2};
      var10010[5] = var6;
      var10010[4] = var16;
      var10010[3] = var14;
      var10010[2] = var6;
      var10010[1] = var10;
      var10010[0] = var12;
      e<"e">(var10000, var10010, (long)Constants.cl<"c",29142>(), var3);
      var10000 = e<"í">(var5, (long)Constants.cl<"c",29143>(), var3);
      var10010 = new Object[]{null, null, null, null, null, null, var18, var2};
      var10010[5] = var6;
      var10010[4] = var16;
      var10010[3] = var14;
      var10010[2] = var6;
      var10010[1] = var10;
      var10010[0] = var16;
      e<"e">(var10000, var10010, (long)Constants.cl<"c",29144>(), var3);
      var10000 = e<"í">(var5, (long)Constants.cl<"c",29145>(), var3);
      var10010 = new Object[]{null, null, null, null, null, null, var18, var2};
      var10010[5] = var6;
      var10010[4] = var12;
      var10010[3] = var18;
      var10010[2] = var6;
      var10010[1] = var10;
      var10010[0] = var16;
      e<"e">(var10000, var10010, (long)Constants.cl<"c",29146>(), var3);
      var10000 = e<"í">(var5, (long)Constants.cl<"c",29147>(), var3);
      var10010 = new Object[]{null, null, null, null, null, null, var14, var2};
      var10010[5] = var6;
      var10010[4] = var12;
      var10010[3] = var18;
      var10010[2] = var6;
      var10010[1] = var10;
      var10010[0] = var12;
      e<"e">(var10000, var10010, (long)Constants.cl<"c",29148>(), var3);
   }

   private void _m/* $VF was: 0m*/(Object[] param1) {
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
      // 00a: lstore 4
      // 00c: dup
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast dev/krypton/71
      // 012: astore 2
      // 013: dup
      // 014: bipush 0
      // 015: aaload
      // 016: checkcast java/util/ArrayList
      // 019: astore 3
      // 01a: pop
      // 01b: getstatic dev/krypton/5_.b J
      // 01e: lload 4
      // 020: lxor
      // 021: lstore 4
      // 023: lload 4
      // 025: dup2
      // 026: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29149 ]
      // 029: lxor
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29150 ]
      // 02d: land
      // 02e: lstore 6
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29151 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29152 ]
      // 038: land
      // 039: lstore 8
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29153 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29154 ]
      // 043: land
      // 044: lstore 10
      // 046: pop2
      // 047: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 04a: astore 12
      // 04c: aload 0
      // 04d: aload 12
      // 04f: ifnonnull 078
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29155 ]
      // 055: lload 4
      // 057: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29156 ]
      // 05f: lload 4
      // 061: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ifnull 0d3
      // 069: goto 070
      // 06c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06f: athrow
      // 070: aload 0
      // 071: goto 078
      // 074: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 077: athrow
      // 078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29157 ]
      // 07b: lload 4
      // 07d: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29158 ]
      // 085: lload 4
      // 087: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ifnull 0d3
      // 08f: aload 3
      // 090: lload 4
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29159 ]
      // 095: lcmp
      // 096: ifge 0b0
      // 099: aload 12
      // 09b: ifnonnull 0b0
      // 09e: goto 0a5
      // 0a1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a4: athrow
      // 0a5: ifnull 0d3
      // 0a8: goto 0af
      // 0ab: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ae: athrow
      // 0af: aload 3
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29160 ]
      // 0b3: lload 4
      // 0b5: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: bipush 2
      // 0bb: if_icmplt 0d3
      // 0be: aload 0
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29161 ]
      // 0c2: lload 4
      // 0c4: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ifnonnull 0d8
      // 0cc: goto 0d3
      // 0cf: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d2: athrow
      // 0d3: return
      // 0d4: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d7: athrow
      // 0d8: bipush 0
      // 0d9: istore 13
      // 0db: iload 13
      // 0dd: aload 3
      // 0de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29162 ]
      // 0e1: lload 4
      // 0e3: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: bipush 1
      // 0e9: isub
      // 0ea: if_icmpge 2bc
      // 0ed: aload 3
      // 0ee: iload 13
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29163 ]
      // 0f3: lload 4
      // 0f5: invokedynamic e (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: checkcast dev/krypton/3Z
      // 0fd: astore 14
      // 0ff: aload 12
      // 101: aload 3
      // 102: iload 13
      // 104: bipush 1
      // 105: iadd
      // 106: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29164 ]
      // 109: lload 4
      // 10b: invokedynamic e (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: checkcast dev/krypton/3Z
      // 113: astore 15
      // 115: aload 14
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29165 ]
      // 11a: lload 4
      // 11c: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: bipush 3
      // 122: imul
      // 123: i2d
      // 124: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2031 ]
      // 127: dadd
      // 128: dstore 16
      // 12a: aload 0
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29166 ]
      // 12e: lload 4
      // 130: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29167 ]
      // 138: lload 4
      // 13a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29168 ]
      // 142: lload 4
      // 144: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: dstore 18
      // 14b: aload 14
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29169 ]
      // 150: lload 4
      // 152: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: bipush 3
      // 158: imul
      // 159: i2d
      // 15a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2032 ]
      // 15d: dadd
      // 15e: dstore 20
      // 160: aload 15
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29170 ]
      // 165: lload 4
      // 167: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: bipush 3
      // 16d: imul
      // 16e: i2d
      // 16f: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2033 ]
      // 172: dadd
      // 173: dstore 22
      // 175: aload 0
      // 176: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29171 ]
      // 179: lload 4
      // 17b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29172 ]
      // 183: lload 4
      // 185: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29173 ]
      // 18d: lload 4
      // 18f: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: dstore 24
      // 196: aload 15
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29174 ]
      // 19b: lload 4
      // 19d: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: bipush 3
      // 1a3: imul
      // 1a4: i2d
      // 1a5: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2034 ]
      // 1a8: dadd
      // 1a9: dstore 26
      // 1ab: new net/minecraft/class_243
      // 1ae: dup
      // 1af: dload 16
      // 1b1: dload 18
      // 1b3: dload 20
      // 1b5: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1b8: astore 28
      // 1ba: new net/minecraft/class_243
      // 1bd: dup
      // 1be: dload 22
      // 1c0: dload 24
      // 1c2: dload 26
      // 1c4: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1c7: astore 29
      // 1c9: aload 2
      // 1ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29175 ]
      // 1cd: lload 4
      // 1cf: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 28
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29176 ]
      // 1d9: lload 4
      // 1db: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: aload 28
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29177 ]
      // 1e5: lload 4
      // 1e7: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: lload 8
      // 1ee: dup2_x2
      // 1ef: pop2
      // 1f0: aload 28
      // 1f2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29178 ]
      // 1f5: lload 4
      // 1f7: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: aload 29
      // 1fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29179 ]
      // 201: lload 4
      // 203: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: aload 29
      // 20a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29180 ]
      // 20d: lload 4
      // 20f: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: aload 29
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29181 ]
      // 219: lload 4
      // 21b: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: new dev/krypton/2l
      // 223: dup
      // 224: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3185 ]
      // 227: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29182 ]
      // 22a: lload 4
      // 22c: lxor
      // 22d: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: lload 6
      // 234: bipush 1
      // 235: bipush 3
      // 236: anewarray 411
      // 239: dup_x1
      // 23a: swap
      // 23b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 23e: bipush 2
      // 23f: swap
      // 240: aastore
      // 241: dup_x2
      // 242: dup_x2
      // 243: pop
      // 244: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 247: bipush 1
      // 248: swap
      // 249: aastore
      // 24a: dup_x1
      // 24b: swap
      // 24c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 24f: bipush 0
      // 250: swap
      // 251: aastore
      // 252: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29183 ]
      // 255: lload 4
      // 257: invokedynamic L (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: lload 10
      // 25e: invokespecial dev/krypton/2l.<init> (Ldev/krypton/2l;J)V
      // 261: bipush 8
      // 263: anewarray 411
      // 266: dup_x1
      // 267: swap
      // 268: bipush 7
      // 26a: swap
      // 26b: aastore
      // 26c: dup_x2
      // 26d: dup_x2
      // 26e: pop
      // 26f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 272: bipush 6
      // 274: swap
      // 275: aastore
      // 276: dup_x2
      // 277: dup_x2
      // 278: pop
      // 279: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 27c: bipush 5
      // 27d: swap
      // 27e: aastore
      // 27f: dup_x2
      // 280: dup_x2
      // 281: pop
      // 282: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 285: bipush 4
      // 286: swap
      // 287: aastore
      // 288: dup_x2
      // 289: dup_x2
      // 28a: pop
      // 28b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28e: bipush 3
      // 28f: swap
      // 290: aastore
      // 291: dup_x2
      // 292: dup_x2
      // 293: pop
      // 294: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 297: bipush 2
      // 298: swap
      // 299: aastore
      // 29a: dup_x2
      // 29b: dup_x2
      // 29c: pop
      // 29d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 2a0: bipush 1
      // 2a1: swap
      // 2a2: aastore
      // 2a3: dup_x2
      // 2a4: dup_x2
      // 2a5: pop
      // 2a6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a9: bipush 0
      // 2aa: swap
      // 2ab: aastore
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29184 ]
      // 2af: lload 4
      // 2b1: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: iinc 13 1
      // 2b9: ifnull 0db
      // 2bc: return
   }

   public 7e _/* $VF was: 5*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29185 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29186 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29187 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29188 ]
      // 026: land
      // 027: lstore 6
      // 029: pop2
      // 02a: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 02d: astore 8
      // 02f: aload 0
      // 030: aload 8
      // 032: ifnonnull 050
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29189 ]
      // 038: lload 2
      // 039: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ifnull 0d5
      // 041: goto 048
      // 044: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 047: athrow
      // 048: aload 0
      // 049: goto 050
      // 04c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04f: athrow
      // 050: aload 8
      // 052: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29190 ]
      // 055: lload 2
      // 056: lcmp
      // 057: ifle 083
      // 05a: ifnonnull 081
      // 05d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29191 ]
      // 060: lload 2
      // 061: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29192 ]
      // 069: lload 2
      // 06a: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ifne 0d5
      // 072: goto 079
      // 075: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 078: athrow
      // 079: aload 0
      // 07a: goto 081
      // 07d: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 080: athrow
      // 081: aload 8
      // 083: ifnonnull 0b4
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29193 ]
      // 089: lload 2
      // 08a: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 0
      // 090: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29194 ]
      // 093: lload 2
      // 094: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29195 ]
      // 09c: lload 2
      // 09d: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: if_icmpge 0d5
      // 0a5: goto 0ac
      // 0a8: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ab: athrow
      // 0ac: aload 0
      // 0ad: goto 0b4
      // 0b0: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b3: athrow
      // 0b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29196 ]
      // 0b7: lload 2
      // 0b8: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: aload 8
      // 0bf: ifnonnull 0e5
      // 0c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29197 ]
      // 0c5: lload 2
      // 0c6: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ifnonnull 0db
      // 0ce: goto 0d5
      // 0d1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d4: athrow
      // 0d5: aconst_null
      // 0d6: areturn
      // 0d7: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29198 ]
      // 0df: lload 2
      // 0e0: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29199 ]
      // 0e8: lload 2
      // 0e9: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29200 ]
      // 0f1: lload 2
      // 0f2: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: astore 9
      // 0f9: aload 8
      // 0fb: aload 9
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29201 ]
      // 100: lload 2
      // 101: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: bipush 3
      // 107: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29202 ]
      // 10a: lload 2
      // 10b: invokedynamic L (IIJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: istore 10
      // 112: aload 9
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29203 ]
      // 117: lload 2
      // 118: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: bipush 3
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29204 ]
      // 121: lload 2
      // 122: invokedynamic L (IIJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: istore 11
      // 129: new dev/krypton/3Z
      // 12c: dup
      // 12d: iload 10
      // 12f: lload 4
      // 131: iload 11
      // 133: invokespecial dev/krypton/3Z.<init> (IJI)V
      // 136: astore 12
      // 138: aload 0
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29205 ]
      // 13c: lload 2
      // 13d: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 0
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29206 ]
      // 146: lload 2
      // 147: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29207 ]
      // 14f: lload 2
      // 150: invokedynamic e (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: checkcast dev/krypton/3Z
      // 158: astore 13
      // 15a: ifnonnull 19d
      // 15d: aload 12
      // 15f: aload 13
      // 161: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29208 ]
      // 164: lload 2
      // 165: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ifeq 1ed
      // 16d: goto 174
      // 170: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 173: athrow
      // 174: aload 0
      // 175: aload 8
      // 177: ifnonnull 1e8
      // 17a: goto 181
      // 17d: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 180: athrow
      // 181: dup
      // 182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29209 ]
      // 185: lload 2
      // 186: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: bipush 1
      // 18c: iadd
      // 18d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29210 ]
      // 190: lload 2
      // 191: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: goto 19d
      // 199: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 19c: athrow
      // 19d: aload 0
      // 19e: lload 2
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29211 ]
      // 1a2: lcmp
      // 1a3: ifgt 1cc
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29212 ]
      // 1a9: lload 2
      // 1aa: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: aload 0
      // 1b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29213 ]
      // 1b3: lload 2
      // 1b4: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29214 ]
      // 1bc: lload 2
      // 1bd: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: if_icmplt 1cb
      // 1c5: aconst_null
      // 1c6: areturn
      // 1c7: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ca: athrow
      // 1cb: aload 0
      // 1cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29215 ]
      // 1cf: lload 2
      // 1d0: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: aload 0
      // 1d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29216 ]
      // 1d9: lload 2
      // 1da: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29217 ]
      // 1e2: lload 2
      // 1e3: invokedynamic e (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: checkcast dev/krypton/3Z
      // 1eb: astore 13
      // 1ed: aload 0
      // 1ee: lload 6
      // 1f0: aload 12
      // 1f2: aload 13
      // 1f4: bipush 3
      // 1f5: anewarray 411
      // 1f8: dup_x1
      // 1f9: swap
      // 1fa: bipush 2
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: bipush 1
      // 200: swap
      // 201: aastore
      // 202: dup_x2
      // 203: dup_x2
      // 204: pop
      // 205: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 208: bipush 0
      // 209: swap
      // 20a: aastore
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29218 ]
      // 20e: lload 2
      // 20f: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: areturn
   }

   private float _/* $VF was: 9*/(Object[] param1) {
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
      // 004: checkcast dev/krypton/7e
      // 007: astore 4
      // 009: dup
      // 00a: bipush 0
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/5_.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29219 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29220 ]
      // 023: land
      // 024: lstore 5
      // 026: pop2
      // 027: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 02a: astore 7
      // 02c: aload 0
      // 02d: aload 7
      // 02f: ifnonnull 0b9
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29221 ]
      // 035: lload 2
      // 036: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifnull 0b1
      // 03e: goto 045
      // 041: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 044: athrow
      // 045: aload 0
      // 046: aload 7
      // 048: lload 2
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29222 ]
      // 04c: lcmp
      // 04d: ifge 0cf
      // 050: ifnonnull 0b9
      // 053: goto 05a
      // 056: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 059: athrow
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29223 ]
      // 05d: lload 2
      // 05e: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 0
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29224 ]
      // 067: lload 2
      // 068: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29225 ]
      // 070: lload 2
      // 071: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: if_icmpge 0b1
      // 079: goto 080
      // 07c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07f: athrow
      // 080: aload 0
      // 081: aload 7
      // 083: ifnonnull 0f6
      // 086: goto 08d
      // 089: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08c: athrow
      // 08d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29226 ]
      // 090: lload 2
      // 091: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29227 ]
      // 094: lcmp
      // 095: ifge 0dd
      // 098: lload 2
      // 099: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29228 ]
      // 0a1: lload 2
      // 0a2: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ifnonnull 0d9
      // 0aa: goto 0b1
      // 0ad: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b8: athrow
      // 0b9: lload 5
      // 0bb: aload 4
      // 0bd: bipush 2
      // 0be: anewarray 411
      // 0c1: dup_x1
      // 0c2: swap
      // 0c3: bipush 1
      // 0c4: swap
      // 0c5: aastore
      // 0c6: dup_x2
      // 0c7: dup_x2
      // 0c8: pop
      // 0c9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cc: bipush 0
      // 0cd: swap
      // 0ce: aastore
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29229 ]
      // 0d2: lload 2
      // 0d3: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: freturn
      // 0d9: aload 0
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29230 ]
      // 0dd: lload 2
      // 0de: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/ArrayList; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: aload 0
      // 0e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29231 ]
      // 0e7: lload 2
      // 0e8: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29232 ]
      // 0f0: lload 2
      // 0f1: invokedynamic e (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: checkcast dev/krypton/3Z
      // 0f9: astore 8
      // 0fb: aload 8
      // 0fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29233 ]
      // 100: lload 2
      // 101: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: bipush 3
      // 107: imul
      // 108: i2d
      // 109: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2035 ]
      // 10c: dadd
      // 10d: dstore 9
      // 10f: aload 8
      // 111: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29234 ]
      // 114: lload 2
      // 115: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: bipush 3
      // 11b: imul
      // 11c: i2d
      // 11d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2036 ]
      // 120: dadd
      // 121: dstore 11
      // 123: aload 0
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29235 ]
      // 127: lload 2
      // 128: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29236 ]
      // 130: lload 2
      // 131: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29237 ]
      // 139: lload 2
      // 13a: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: dstore 13
      // 141: aload 0
      // 142: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29238 ]
      // 145: lload 2
      // 146: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29239 ]
      // 14e: lload 2
      // 14f: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29240 ]
      // 157: lload 2
      // 158: invokedynamic e (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: dstore 15
      // 15f: dload 9
      // 161: dload 13
      // 163: dsub
      // 164: dstore 17
      // 166: dload 11
      // 168: dload 15
      // 16a: dsub
      // 16b: dstore 19
      // 16d: dload 17
      // 16f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29241 ]
      // 172: lload 2
      // 173: invokedynamic L (DJJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: aload 7
      // 17a: ifnonnull 1fc
      // 17d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2037 ]
      // 180: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29242 ]
      // 183: lload 2
      // 184: lcmp
      // 185: ifle 1ea
      // 188: dcmpg
      // 189: ifge 1e5
      // 18c: goto 193
      // 18f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 192: athrow
      // 193: dload 19
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29243 ]
      // 198: lload 2
      // 199: invokedynamic L (DJJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: aload 7
      // 1a0: ifnonnull 1fc
      // 1a3: goto 1aa
      // 1a6: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a9: athrow
      // 1aa: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2038 ]
      // 1ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29244 ]
      // 1b0: lload 2
      // 1b1: lcmp
      // 1b2: ifle 1ea
      // 1b5: dcmpg
      // 1b6: ifge 1e5
      // 1b9: goto 1c0
      // 1bc: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1bf: athrow
      // 1c0: aload 0
      // 1c1: lload 5
      // 1c3: aload 4
      // 1c5: bipush 2
      // 1c6: anewarray 411
      // 1c9: dup_x1
      // 1ca: swap
      // 1cb: bipush 1
      // 1cc: swap
      // 1cd: aastore
      // 1ce: dup_x2
      // 1cf: dup_x2
      // 1d0: pop
      // 1d1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1d4: bipush 0
      // 1d5: swap
      // 1d6: aastore
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29245 ]
      // 1da: lload 2
      // 1db: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: freturn
      // 1e1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e4: athrow
      // 1e5: dload 17
      // 1e7: dneg
      // 1e8: dload 19
      // 1ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29246 ]
      // 1ed: lload 2
      // 1ee: invokedynamic L (DDJJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29247 ]
      // 1f6: lload 2
      // 1f7: invokedynamic L (DJJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: d2f
      // 1fd: fstore 21
      // 1ff: fload 21
      // 201: freturn
   }

   private float _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;

      try {
         switch (e<"e">((7e)var1[1], (long)Constants.cl<"c",29248>(), var2)) {
            case 0:
               return (float)Constants.cf<"c",360>();
            case 1:
               return (float)Constants.cf<"c",361>();
            case 2:
               return (float)Constants.cf<"c",362>();
            case 3:
               return (float)Constants.cf<"c",363>();
            case 4:
               return (float)Constants.cf<"c",364>();
            case 5:
               return (float)Constants.cf<"c",365>();
            case 6:
               return (float)Constants.cf<"c",366>();
            case 7:
               return (float)Constants.cf<"c",367>();
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var4) {
         throw a(var4);
      }
   }

   private float _/* $VF was: 4*/(Object[] var1) {
      float var2 = (Float)var1[0];
      long var5 = (Long)var1[1];
      float var3 = (Float)var1[3];
      float var4 = (Float)var1[2];
      var5 = b ^ var5;
      long var7 = (var5 ^ (long)Constants.cl<"c",29249>()) & (long)Constants.cl<"c",29250>();
      float var10001 = var4 - var2;
      Object[] var10004 = new Object[]{null, var7};
      var10004[0] = var10001;
      float var9 = e<"e">(this, var10004, (long)Constants.cl<"c",29251>(), var5);
      var9 = e<"L">(var9, -var3, var3, (long)Constants.cl<"c",29252>(), var5);
      return var2 + var9;
   }

   private float _/* $VF was: 3*/(Object[] var1) {
      long var3 = (Long)var1[1];
      float var2 = (Float)var1[0];
      var3 = b ^ var3;
      String[] var5 = 7e.3();
      float var10000 = var2;
      if (var5 == null) {
         label32: {
            float var10001 = (float)Constants.cf<"c",368>();
            if ((long)Constants.cl<"c",29253>() > var3) {
               var2 %= var10001;
               if (!(var2 >= (float)Constants.cf<"c",369>())) {
                  break label32;
               }

               var10000 = var2;
               var10001 = (float)Constants.cf<"c",370>();
            }

            var2 = var10000 - var10001;
         }

         var10000 = var2;
      }

      try {
         if (var5 != null) {
            return var10000;
         }

         if (!(var10000 < (float)Constants.cf<"c",371>())) {
            return var2;
         }
      } catch (MatchException var6) {
         throw a(var6);
      }

      var2 += (float)Constants.cf<"c",372>();
      return var2;
   }

   private void _E/* $VF was: 9E*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnonnull 0fb
      // 01d: dup
      // 01e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29254 ]
      // 021: lload 2
      // 022: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: dup_x1
      // 028: bipush 1
      // 029: isub
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29255 ]
      // 02d: lload 2
      // 02e: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ifgt 0fa
      // 036: goto 03d
      // 039: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 03c: athrow
      // 03d: aload 0
      // 03e: bipush 3
      // 03f: aload 0
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29256 ]
      // 043: lload 2
      // 044: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3186 ]
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29257 ]
      // 04f: lload 2
      // 050: lxor
      // 051: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29258 ]
      // 059: lload 2
      // 05a: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: iadd
      // 060: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29259 ]
      // 063: lload 2
      // 064: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: aload 0
      // 06a: aload 0
      // 06b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29260 ]
      // 06e: lload 2
      // 06f: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29261 ]
      // 077: lload 2
      // 078: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 373 ]
      // 080: fmul
      // 081: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 374 ]
      // 084: fsub
      // 085: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 375 ]
      // 088: fmul
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29262 ]
      // 08c: lload 2
      // 08d: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: aload 0
      // 093: aload 0
      // 094: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29263 ]
      // 097: lload 2
      // 098: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29264 ]
      // 0a0: lload 2
      // 0a1: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 376 ]
      // 0a9: fmul
      // 0aa: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 377 ]
      // 0ad: fsub
      // 0ae: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 378 ]
      // 0b1: fmul
      // 0b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29265 ]
      // 0b5: lload 2
      // 0b6: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 0
      // 0bc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3187 ]
      // 0bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29266 ]
      // 0c2: lload 2
      // 0c3: lxor
      // 0c4: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: aload 0
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29267 ]
      // 0cd: lload 2
      // 0ce: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3188 ]
      // 0d6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29268 ]
      // 0d9: lload 2
      // 0da: lxor
      // 0db: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29269 ]
      // 0e3: lload 2
      // 0e4: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: iadd
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29270 ]
      // 0ed: lload 2
      // 0ee: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: goto 0fa
      // 0f6: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f9: athrow
      // 0fa: aload 0
      // 0fb: aload 4
      // 0fd: ifnonnull 25f
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29271 ]
      // 103: lload 2
      // 104: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ifle 1f7
      // 10c: goto 113
      // 10f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 112: athrow
      // 113: aload 0
      // 114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29272 ]
      // 117: lload 2
      // 118: lcmp
      // 119: ifle 2b2
      // 11c: dup
      // 11d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29273 ]
      // 120: lload 2
      // 121: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: bipush 1
      // 127: isub
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29274 ]
      // 12b: lload 2
      // 12c: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 4
      // 133: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 379 ]
      // 136: aload 0
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29275 ]
      // 13a: lload 2
      // 13b: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29276 ]
      // 143: lload 2
      // 144: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 380 ]
      // 14c: fmul
      // 14d: fadd
      // 14e: fstore 5
      // 150: aload 0
      // 151: dup
      // 152: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29277 ]
      // 155: lload 2
      // 156: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aload 0
      // 15c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29278 ]
      // 15f: lload 2
      // 160: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: fload 5
      // 167: fmul
      // 168: fadd
      // 169: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29279 ]
      // 16c: lload 2
      // 16d: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: aload 0
      // 173: dup
      // 174: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29280 ]
      // 177: lload 2
      // 178: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: aload 0
      // 17e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29281 ]
      // 181: lload 2
      // 182: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: fload 5
      // 189: fmul
      // 18a: fadd
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29282 ]
      // 18e: lload 2
      // 18f: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 0
      // 195: dup
      // 196: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29283 ]
      // 199: lload 2
      // 19a: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 381 ]
      // 1a2: aload 0
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29284 ]
      // 1a6: lload 2
      // 1a7: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29285 ]
      // 1af: lload 2
      // 1b0: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 382 ]
      // 1b8: fmul
      // 1b9: fadd
      // 1ba: fmul
      // 1bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29286 ]
      // 1be: lload 2
      // 1bf: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: aload 0
      // 1c5: dup
      // 1c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29287 ]
      // 1c9: lload 2
      // 1ca: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 383 ]
      // 1d2: aload 0
      // 1d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29288 ]
      // 1d6: lload 2
      // 1d7: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29289 ]
      // 1df: lload 2
      // 1e0: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 384 ]
      // 1e8: fmul
      // 1e9: fadd
      // 1ea: fmul
      // 1eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29290 ]
      // 1ee: lload 2
      // 1ef: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ifnull 28e
      // 1f7: aload 0
      // 1f8: dup
      // 1f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29291 ]
      // 1fc: lload 2
      // 1fd: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 385 ]
      // 205: fmul
      // 206: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29292 ]
      // 209: lload 2
      // 20a: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: aload 0
      // 210: dup
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29293 ]
      // 214: lload 2
      // 215: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 386 ]
      // 21d: fmul
      // 21e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29294 ]
      // 221: lload 2
      // 222: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: aload 0
      // 228: dup
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29295 ]
      // 22c: lload 2
      // 22d: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aload 0
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29296 ]
      // 236: lload 2
      // 237: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29297 ]
      // 23f: lload 2
      // 240: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 387 ]
      // 248: fsub
      // 249: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 388 ]
      // 24c: fmul
      // 24d: fadd
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29298 ]
      // 251: lload 2
      // 252: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: aload 0
      // 258: goto 25f
      // 25b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 25e: athrow
      // 25f: dup
      // 260: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29299 ]
      // 263: lload 2
      // 264: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: aload 0
      // 26a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29300 ]
      // 26d: lload 2
      // 26e: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29301 ]
      // 276: lload 2
      // 277: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 389 ]
      // 27f: fsub
      // 280: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 390 ]
      // 283: fmul
      // 284: fadd
      // 285: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29302 ]
      // 288: lload 2
      // 289: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: aload 0
      // 28f: aload 0
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29303 ]
      // 293: lload 2
      // 294: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 391 ]
      // 29c: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 392 ]
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29304 ]
      // 2a2: lload 2
      // 2a3: invokedynamic L (FFFJJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29305 ]
      // 2ab: lload 2
      // 2ac: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: aload 0
      // 2b2: aload 0
      // 2b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29306 ]
      // 2b6: lload 2
      // 2b7: invokedynamic í (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 393 ]
      // 2bf: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 394 ]
      // 2c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29307 ]
      // 2c5: lload 2
      // 2c6: invokedynamic L (FFFJJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29308 ]
      // 2ce: lload 2
      // 2cf: invokedynamic ñ (Ljava/lang/Object;FJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: return
   }

   private void _C/* $VF was: 9C*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnonnull 121
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29309 ]
      // 020: lload 2
      // 021: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifgt 119
      // 029: goto 030
      // 02c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02f: athrow
      // 030: aload 0
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29310 ]
      // 034: lload 2
      // 035: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: bipush 3
      // 03b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29311 ]
      // 03e: lload 2
      // 03f: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: istore 5
      // 046: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29312 ]
      // 049: lload 2
      // 04a: lcmp
      // 04b: ifle 114
      // 04e: aload 4
      // 050: ifnonnull 114
      // 053: iload 5
      // 055: tableswitch 135 0 2 31 70 109
      // 070: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 073: athrow
      // 074: aload 0
      // 075: lload 2
      // 076: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29313 ]
      // 079: lcmp
      // 07a: ifgt 0dd
      // 07d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29314 ]
      // 080: lload 2
      // 081: invokedynamic Õ (JJ)Ldev/krypton/4W; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29315 ]
      // 089: lload 2
      // 08a: invokedynamic ñ (Ljava/lang/Object;Ldev/krypton/4W;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: aload 4
      // 091: ifnull 0dc
      // 094: goto 09b
      // 097: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09a: athrow
      // 09b: aload 0
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29316 ]
      // 09f: lload 2
      // 0a0: lcmp
      // 0a1: iflt 0dd
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29317 ]
      // 0a7: lload 2
      // 0a8: invokedynamic Õ (JJ)Ldev/krypton/4W; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29318 ]
      // 0b0: lload 2
      // 0b1: invokedynamic ñ (Ljava/lang/Object;Ldev/krypton/4W;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 4
      // 0b8: ifnull 0dc
      // 0bb: goto 0c2
      // 0be: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29319 ]
      // 0c6: lload 2
      // 0c7: invokedynamic Õ (JJ)Ldev/krypton/4W; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29320 ]
      // 0cf: lload 2
      // 0d0: invokedynamic ñ (Ljava/lang/Object;Ldev/krypton/4W;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0dc
      // 0d8: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3189 ]
      // 0e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29321 ]
      // 0e3: lload 2
      // 0e4: lxor
      // 0e5: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: aload 0
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29322 ]
      // 0ee: lload 2
      // 0ef: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3190 ]
      // 0f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29323 ]
      // 0fa: lload 2
      // 0fb: lxor
      // 0fc: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29324 ]
      // 104: lload 2
      // 105: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: iadd
      // 10b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29325 ]
      // 10e: lload 2
      // 10f: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 4
      // 116: ifnull 136
      // 119: aload 0
      // 11a: goto 121
      // 11d: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 120: athrow
      // 121: dup
      // 122: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29326 ]
      // 125: lload 2
      // 126: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: bipush 1
      // 12c: isub
      // 12d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29327 ]
      // 130: lload 2
      // 131: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: return
   }

   private void _8/* $VF was: 98*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnonnull 04c
      // 01d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29328 ]
      // 020: lload 2
      // 021: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifle 04b
      // 029: goto 030
      // 02c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02f: athrow
      // 030: aload 0
      // 031: dup
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29329 ]
      // 035: lload 2
      // 036: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: bipush 1
      // 03c: isub
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29330 ]
      // 040: lload 2
      // 041: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: return
      // 047: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04a: athrow
      // 04b: aload 0
      // 04c: aload 4
      // 04e: ifnonnull 09f
      // 051: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29331 ]
      // 054: lload 2
      // 055: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4W; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29332 ]
      // 05d: lload 2
      // 05e: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: tableswitch 558 0 2 29 128 371
      // 07c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07f: athrow
      // 080: aload 0
      // 081: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3191 ]
      // 084: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29333 ]
      // 087: lload 2
      // 088: lxor
      // 089: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29334 ]
      // 091: lload 2
      // 092: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: aload 0
      // 098: goto 09f
      // 09b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09e: athrow
      // 09f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3192 ]
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29335 ]
      // 0a5: lload 2
      // 0a6: lxor
      // 0a7: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: aload 0
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29336 ]
      // 0b0: lload 2
      // 0b1: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3193 ]
      // 0b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29337 ]
      // 0bc: lload 2
      // 0bd: lxor
      // 0be: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29338 ]
      // 0c6: lload 2
      // 0c7: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: iadd
      // 0cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29339 ]
      // 0d0: lload 2
      // 0d1: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: lload 2
      // 0d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29340 ]
      // 0da: lcmp
      // 0db: ifge 0e3
      // 0de: aload 4
      // 0e0: ifnull 291
      // 0e3: aload 0
      // 0e4: lload 2
      // 0e5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29341 ]
      // 0e8: lcmp
      // 0e9: ifgt 192
      // 0ec: aload 4
      // 0ee: ifnonnull 192
      // 0f1: goto 0f8
      // 0f4: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f7: athrow
      // 0f8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29342 ]
      // 0fb: lload 2
      // 0fc: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29343 ]
      // 104: lload 2
      // 105: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 395 ]
      // 10d: fcmpg
      // 10e: ifge 173
      // 111: goto 118
      // 114: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 117: athrow
      // 118: aload 0
      // 119: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3194 ]
      // 11c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29344 ]
      // 11f: lload 2
      // 120: lxor
      // 121: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29345 ]
      // 129: lload 2
      // 12a: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: aload 4
      // 131: aload 0
      // 132: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3195 ]
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29346 ]
      // 138: lload 2
      // 139: lxor
      // 13a: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 0
      // 140: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29347 ]
      // 143: lload 2
      // 144: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3196 ]
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29348 ]
      // 14f: lload 2
      // 150: lxor
      // 151: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29349 ]
      // 159: lload 2
      // 15a: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: iadd
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29350 ]
      // 163: lload 2
      // 164: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ifnull 291
      // 16c: goto 173
      // 16f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 172: athrow
      // 173: aload 0
      // 174: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3197 ]
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29351 ]
      // 17a: lload 2
      // 17b: lxor
      // 17c: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29352 ]
      // 184: lload 2
      // 185: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: aload 0
      // 18b: goto 192
      // 18e: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 191: athrow
      // 192: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3198 ]
      // 195: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29353 ]
      // 198: lload 2
      // 199: lxor
      // 19a: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29354 ]
      // 1a2: lload 2
      // 1a3: lcmp
      // 1a4: iflt 1e1
      // 1a7: aload 0
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29355 ]
      // 1ab: lload 2
      // 1ac: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3199 ]
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29356 ]
      // 1b7: lload 2
      // 1b8: lxor
      // 1b9: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29357 ]
      // 1c1: lload 2
      // 1c2: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: iadd
      // 1c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29358 ]
      // 1cb: lload 2
      // 1cc: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aload 4
      // 1d3: ifnull 291
      // 1d6: aload 0
      // 1d7: aload 0
      // 1d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29359 ]
      // 1db: lload 2
      // 1dc: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: aload 4
      // 1e3: ifnonnull 1f8
      // 1e6: goto 1ed
      // 1e9: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ec: athrow
      // 1ed: ifne 1fb
      // 1f0: goto 1f7
      // 1f3: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f6: athrow
      // 1f7: bipush 1
      // 1f8: goto 1fc
      // 1fb: bipush 0
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29360 ]
      // 1ff: lload 2
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29361 ]
      // 203: lcmp
      // 204: ifge 28b
      // 207: lload 2
      // 208: invokedynamic ñ (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: aload 0
      // 20e: aload 4
      // 210: ifnonnull 266
      // 213: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29362 ]
      // 216: lload 2
      // 217: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ifeq 25e
      // 21f: goto 226
      // 222: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 225: athrow
      // 226: aload 0
      // 227: bipush 5
      // 228: aload 0
      // 229: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29363 ]
      // 22c: lload 2
      // 22d: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3200 ]
      // 235: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29364 ]
      // 238: lload 2
      // 239: lxor
      // 23a: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29365 ]
      // 242: lload 2
      // 243: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: iadd
      // 249: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29366 ]
      // 24c: lload 2
      // 24d: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: aload 4
      // 254: ifnull 291
      // 257: goto 25e
      // 25a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 25d: athrow
      // 25e: aload 0
      // 25f: goto 266
      // 262: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 265: athrow
      // 266: bipush 5
      // 267: aload 0
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29367 ]
      // 26b: lload 2
      // 26c: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Random; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3201 ]
      // 274: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29368 ]
      // 277: lload 2
      // 278: lxor
      // 279: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29369 ]
      // 281: lload 2
      // 282: invokedynamic e (Ljava/lang/Object;IJJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: iadd
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29370 ]
      // 28b: lload 2
      // 28c: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: return
   }

   public void _U/* $VF was: 3U*/(Object[] var1) {
      int var5 = (Integer)var1[0];
      int var3 = (Integer)var1[1];
      boolean var2 = (Boolean)var1[3];
      int var4 = (Integer)var1[2];
      long var6 = ((long)var5 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ b;
      long var8 = (var6 ^ (long)Constants.cl<"c",29371>()) & (long)Constants.cl<"c",29372>();
      long var10 = (var6 ^ (long)Constants.cl<"c",29373>()) & (long)Constants.cl<"c",29374>();

      try {
         if (var2) {
            e<"e">(
               e<"í">(e<"í">(e<"í">(this, (long)Constants.cl<"c",29375>(), var6), (long)Constants.cl<"c",29376>(), var6), (long)Constants.cl<"c",29377>(), var6),
               false,
               (long)Constants.cl<"c",29378>(),
               var6
            );
            return;
         }
      } catch (MatchException var12) {
         throw a(var12);
      }

      e<"e">(this, new Object[]{var10}, (long)Constants.cl<"c",29379>(), var6);
      e<"e">(this, new Object[]{var8}, (long)Constants.cl<"c",29380>(), var6);
      e<"e">(
         e<"í">(e<"í">(e<"í">(this, (long)Constants.cl<"c",29381>(), var6), (long)Constants.cl<"c",29382>(), var6), (long)Constants.cl<"c",29383>(), var6),
         e<"í">(this, (long)Constants.cl<"c",29384>(), var6),
         (long)Constants.cl<"c",29385>(),
         var6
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
      // 02: bipush 1
      // 03: aaload
      // 04: checkcast java/lang/Long
      // 07: invokevirtual java/lang/Long.longValue ()J
      // 0a: lstore 3
      // 0b: dup
      // 0c: bipush 0
      // 0d: aaload
      // 0e: checkcast net/minecraft/class_2248
      // 11: astore 2
      // 12: pop
      // 13: getstatic dev/krypton/5_.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 1c: astore 5
      // 1e: aload 2
      // 1f: aload 5
      // 21: ifnonnull 3f
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29386 ]
      // 27: lload 3
      // 28: invokedynamic Õ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: if_acmpeq 4b
      // 30: goto 37
      // 33: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 36: athrow
      // 37: aload 2
      // 38: goto 3f
      // 3b: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3e: athrow
      // 3f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29387 ]
      // 42: lload 3
      // 43: invokedynamic Õ (JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: if_acmpne 53
      // 4b: bipush 1
      // 4c: goto 54
      // 4f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 52: athrow
      // 53: bipush 0
      // 54: ireturn
   }

   private 7e _/* $VF was: 4*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 015: astore 4
      // 017: aload 0
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29388 ]
      // 01b: lload 2
      // 01c: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29389 ]
      // 024: lload 2
      // 025: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29390 ]
      // 02d: lload 2
      // 02e: invokedynamic e (Ljava/lang/Object;JJ)F bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 396 ]
      // 036: frem
      // 037: fstore 5
      // 039: fload 5
      // 03b: aload 4
      // 03d: ifnonnull 058
      // 040: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 397 ]
      // 043: fcmpg
      // 044: ifge 056
      // 047: goto 04e
      // 04a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04d: athrow
      // 04e: fload 5
      // 050: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 398 ]
      // 053: fadd
      // 054: fstore 5
      // 056: fload 5
      // 058: f2d
      // 059: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2039 ]
      // 05c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29391 ]
      // 05f: lload 2
      // 060: lcmp
      // 061: iflt 0b9
      // 064: aload 4
      // 066: ifnonnull 0b9
      // 069: dcmpl
      // 06a: iflt 0a7
      // 06d: goto 074
      // 070: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 073: athrow
      // 074: fload 5
      // 076: f2d
      // 077: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29392 ]
      // 07a: lload 2
      // 07b: lcmp
      // 07c: ifle 0aa
      // 07f: aload 4
      // 081: ifnonnull 0aa
      // 084: goto 08b
      // 087: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08a: athrow
      // 08b: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2040 ]
      // 08e: dcmpg
      // 08f: ifge 0a7
      // 092: goto 099
      // 095: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 098: athrow
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29393 ]
      // 09c: lload 2
      // 09d: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: areturn
      // 0a3: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a6: athrow
      // 0a7: fload 5
      // 0a9: f2d
      // 0aa: aload 4
      // 0ac: ifnonnull 0ff
      // 0af: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2041 ]
      // 0b2: goto 0b9
      // 0b5: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b8: athrow
      // 0b9: dcmpl
      // 0ba: iflt 0f0
      // 0bd: fload 5
      // 0bf: f2d
      // 0c0: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2042 ]
      // 0c3: lload 2
      // 0c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29394 ]
      // 0c7: lcmp
      // 0c8: ifge 102
      // 0cb: aload 4
      // 0cd: ifnonnull 102
      // 0d0: goto 0d7
      // 0d3: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d6: athrow
      // 0d7: dcmpg
      // 0d8: ifge 0f0
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e1: athrow
      // 0e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29395 ]
      // 0e5: lload 2
      // 0e6: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: areturn
      // 0ec: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ef: athrow
      // 0f0: fload 5
      // 0f2: aload 4
      // 0f4: ifnonnull 13b
      // 0f7: f2d
      // 0f8: goto 0ff
      // 0fb: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fe: athrow
      // 0ff: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2043 ]
      // 102: dcmpl
      // 103: iflt 139
      // 106: fload 5
      // 108: lload 2
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29396 ]
      // 10c: lcmp
      // 10d: ifge 13b
      // 110: aload 4
      // 112: ifnonnull 13b
      // 115: goto 11c
      // 118: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11b: athrow
      // 11c: f2d
      // 11d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2044 ]
      // 120: dcmpg
      // 121: ifge 139
      // 124: goto 12b
      // 127: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12a: athrow
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29397 ]
      // 12e: lload 2
      // 12f: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: areturn
      // 135: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 138: athrow
      // 139: fload 5
      // 13b: aload 4
      // 13d: lload 2
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29398 ]
      // 141: lcmp
      // 142: ifge 18e
      // 145: ifnonnull 18c
      // 148: f2d
      // 149: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2045 ]
      // 14c: dcmpl
      // 14d: iflt 18a
      // 150: goto 157
      // 153: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 156: athrow
      // 157: fload 5
      // 159: f2d
      // 15a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29399 ]
      // 15d: lload 2
      // 15e: lcmp
      // 15f: ifle 199
      // 162: aload 4
      // 164: ifnonnull 199
      // 167: goto 16e
      // 16a: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 16d: athrow
      // 16e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2046 ]
      // 171: dcmpg
      // 172: ifge 18a
      // 175: goto 17c
      // 178: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 17b: athrow
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29400 ]
      // 17f: lload 2
      // 180: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: areturn
      // 186: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 189: athrow
      // 18a: fload 5
      // 18c: aload 4
      // 18e: ifnonnull 1d5
      // 191: f2d
      // 192: goto 199
      // 195: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 198: athrow
      // 199: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2047 ]
      // 19c: dcmpl
      // 19d: iflt 1d3
      // 1a0: fload 5
      // 1a2: lload 2
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29401 ]
      // 1a6: lcmp
      // 1a7: ifgt 1d5
      // 1aa: aload 4
      // 1ac: ifnonnull 1d5
      // 1af: goto 1b6
      // 1b2: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b5: athrow
      // 1b6: f2d
      // 1b7: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2048 ]
      // 1ba: dcmpg
      // 1bb: ifge 1d3
      // 1be: goto 1c5
      // 1c1: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c4: athrow
      // 1c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29402 ]
      // 1c8: lload 2
      // 1c9: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: areturn
      // 1cf: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d2: athrow
      // 1d3: fload 5
      // 1d5: f2d
      // 1d6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2049 ]
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29403 ]
      // 1dc: lload 2
      // 1dd: lcmp
      // 1de: ifle 236
      // 1e1: aload 4
      // 1e3: ifnonnull 236
      // 1e6: dcmpl
      // 1e7: iflt 224
      // 1ea: goto 1f1
      // 1ed: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f0: athrow
      // 1f1: fload 5
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29404 ]
      // 1f6: lload 2
      // 1f7: lcmp
      // 1f8: iflt 226
      // 1fb: aload 4
      // 1fd: ifnonnull 226
      // 200: goto 207
      // 203: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 206: athrow
      // 207: f2d
      // 208: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2050 ]
      // 20b: dcmpg
      // 20c: ifge 224
      // 20f: goto 216
      // 212: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 215: athrow
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29405 ]
      // 219: lload 2
      // 21a: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: areturn
      // 220: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 223: athrow
      // 224: fload 5
      // 226: aload 4
      // 228: ifnonnull 243
      // 22b: f2d
      // 22c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2051 ]
      // 22f: goto 236
      // 232: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 235: athrow
      // 236: dcmpl
      // 237: iflt 259
      // 23a: fload 5
      // 23c: goto 243
      // 23f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 242: athrow
      // 243: f2d
      // 244: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2052 ]
      // 247: dcmpg
      // 248: ifge 259
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29406 ]
      // 24e: lload 2
      // 24f: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: areturn
      // 255: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 258: athrow
      // 259: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29407 ]
      // 25c: lload 2
      // 25d: invokedynamic Õ (JJ)Ldev/krypton/7e; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: areturn
   }

   private void _g/* $VF was: 9g*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/5_.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29408 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29409 ]
      // 01b: land
      // 01c: lstore 4
      // 01e: dup2
      // 01f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29410 ]
      // 022: lxor
      // 023: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29411 ]
      // 026: land
      // 027: lstore 6
      // 029: dup2
      // 02a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29412 ]
      // 02d: lxor
      // 02e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29413 ]
      // 031: land
      // 032: lstore 8
      // 034: dup2
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29414 ]
      // 038: lxor
      // 039: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29415 ]
      // 03c: land
      // 03d: lstore 10
      // 03f: dup2
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29416 ]
      // 043: lxor
      // 044: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29417 ]
      // 047: land
      // 048: lstore 12
      // 04a: pop2
      // 04b: bipush 0
      // 04c: istore 15
      // 04e: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 051: bipush 0
      // 052: istore 16
      // 054: aconst_null
      // 055: astore 17
      // 057: aload 0
      // 058: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29418 ]
      // 05b: lload 2
      // 05c: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4z; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: lload 8
      // 063: bipush 1
      // 064: anewarray 411
      // 067: dup_x2
      // 068: dup_x2
      // 069: pop
      // 06a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06d: bipush 0
      // 06e: swap
      // 06f: aastore
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29419 ]
      // 073: lload 2
      // 074: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: astore 18
      // 07b: astore 14
      // 07d: lload 4
      // 07f: bipush 1
      // 080: anewarray 411
      // 083: dup_x2
      // 084: dup_x2
      // 085: pop
      // 086: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 089: bipush 0
      // 08a: swap
      // 08b: aastore
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29420 ]
      // 08f: lload 2
      // 090: invokedynamic L (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29421 ]
      // 098: lload 2
      // 099: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: astore 19
      // 0a0: aload 19
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29422 ]
      // 0a5: lload 2
      // 0a6: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ifeq 2a7
      // 0ae: aload 19
      // 0b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29423 ]
      // 0b3: lload 2
      // 0b4: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: checkcast net/minecraft/class_2818
      // 0bc: astore 20
      // 0be: aload 14
      // 0c0: ifnonnull 2de
      // 0c3: aload 20
      // 0c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29424 ]
      // 0c8: lload 2
      // 0c9: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29425 ]
      // 0d1: lload 2
      // 0d2: invokedynamic e (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: astore 21
      // 0d9: aload 21
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29426 ]
      // 0de: lload 2
      // 0df: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ifeq 2a2
      // 0e7: aload 21
      // 0e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29427 ]
      // 0ec: lload 2
      // 0ed: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: checkcast net/minecraft/class_2338
      // 0f5: astore 22
      // 0f7: aload 0
      // 0f8: lload 2
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29428 ]
      // 0fc: lcmp
      // 0fd: ifgt 2df
      // 100: aload 14
      // 102: ifnonnull 2df
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29429 ]
      // 108: lload 2
      // 109: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29430 ]
      // 111: lload 2
      // 112: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 22
      // 119: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29431 ]
      // 11c: lload 2
      // 11d: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: astore 23
      // 124: aload 0
      // 125: aload 14
      // 127: ifnonnull 24b
      // 12a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29432 ]
      // 12d: lload 2
      // 12e: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: lload 10
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29433 ]
      // 138: lload 2
      // 139: invokedynamic e (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ifeq 24a
      // 141: goto 148
      // 144: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 147: athrow
      // 148: aload 23
      // 14a: aload 14
      // 14c: ifnonnull 16c
      // 14f: goto 156
      // 152: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 155: athrow
      // 156: instanceof net/minecraft/class_2636
      // 159: ifeq 24a
      // 15c: goto 163
      // 15f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 162: athrow
      // 163: aload 23
      // 165: goto 16c
      // 168: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 16b: athrow
      // 16c: checkcast net/minecraft/class_2636
      // 16f: astore 24
      // 171: aload 24
      // 173: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29434 ]
      // 176: lload 2
      // 177: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_1917; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: astore 25
      // 17e: aload 25
      // 180: checkcast dev/krypton/6D
      // 183: invokeinterface dev/krypton/6D.getSpawnEntry ()Lnet/minecraft/class_1952; 1
      // 188: astore 26
      // 18a: aload 26
      // 18c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29435 ]
      // 18f: lload 2
      // 190: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2487; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: astore 27
      // 197: aload 27
      // 199: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3202 ]
      // 19c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29436 ]
      // 19f: lload 2
      // 1a0: lxor
      // 1a1: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29437 ]
      // 1a9: lload 2
      // 1aa: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: astore 28
      // 1b1: aload 28
      // 1b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29438 ]
      // 1b6: lload 2
      // 1b7: lcmp
      // 1b8: ifle 1ed
      // 1bb: aload 14
      // 1bd: ifnonnull 1ed
      // 1c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29439 ]
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29440 ]
      // 1c6: lload 2
      // 1c7: lcmp
      // 1c8: iflt 1e7
      // 1cb: lload 2
      // 1cc: invokedynamic e (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ifeq 1e2
      // 1d4: goto 1db
      // 1d7: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1da: athrow
      // 1db: goto 0d9
      // 1de: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e1: athrow
      // 1e2: aload 28
      // 1e4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29441 ]
      // 1e7: lload 2
      // 1e8: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: checkcast java/lang/String
      // 1f0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3203 ]
      // 1f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29442 ]
      // 1f6: lload 2
      // 1f7: lxor
      // 1f8: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: aload 14
      // 1ff: ifnonnull 237
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29443 ]
      // 205: lload 2
      // 206: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ifne 24a
      // 20e: goto 215
      // 211: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 214: athrow
      // 215: aload 28
      // 217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29444 ]
      // 21a: lload 2
      // 21b: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: checkcast java/lang/String
      // 223: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3204 ]
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29445 ]
      // 229: lload 2
      // 22a: lxor
      // 22b: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: goto 237
      // 233: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 236: athrow
      // 237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29446 ]
      // 23a: lload 2
      // 23b: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: ifne 24a
      // 243: iinc 16 1
      // 246: aload 22
      // 248: astore 17
      // 24a: aload 0
      // 24b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29447 ]
      // 24e: lload 2
      // 24f: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29448 ]
      // 257: lload 2
      // 258: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 22
      // 25f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29449 ]
      // 262: lload 2
      // 263: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29450 ]
      // 26b: lload 2
      // 26c: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: astore 24
      // 273: lload 2
      // 274: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29451 ]
      // 277: lcmp
      // 278: ifge 28e
      // 27b: aload 18
      // 27d: aload 24
      // 27f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29452 ]
      // 282: lload 2
      // 283: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: ifeq 295
      // 28b: iinc 15 1
      // 28e: goto 295
      // 291: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 294: athrow
      // 295: aload 14
      // 297: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29453 ]
      // 29a: lload 2
      // 29b: lcmp
      // 29c: iflt 2a4
      // 29f: ifnull 0d9
      // 2a2: aload 14
      // 2a4: ifnull 0a0
      // 2a7: lload 2
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29454 ]
      // 2ab: lcmp
      // 2ac: ifgt 2de
      // 2af: iload 16
      // 2b1: ifle 2de
      // 2b4: aload 0
      // 2b5: lload 2
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29455 ]
      // 2b9: lcmp
      // 2ba: ifge 2f6
      // 2bd: dup
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29456 ]
      // 2c1: lload 2
      // 2c2: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: bipush 1
      // 2c8: iadd
      // 2c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29457 ]
      // 2cc: lload 2
      // 2cd: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: aload 14
      // 2d4: ifnull 2f5
      // 2d7: goto 2de
      // 2da: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2dd: athrow
      // 2de: aload 0
      // 2df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3205 ]
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29458 ]
      // 2e5: lload 2
      // 2e6: lxor
      // 2e7: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29459 ]
      // 2ef: lload 2
      // 2f0: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: aload 0
      // 2f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29460 ]
      // 2f9: lload 2
      // 2fa: invokedynamic í (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: lload 2
      // 300: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29461 ]
      // 303: lcmp
      // 304: ifge 3b3
      // 307: aload 14
      // 309: ifnonnull 3b3
      // 30c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3206 ]
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29462 ]
      // 312: lload 2
      // 313: lxor
      // 314: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: if_icmple 3b1
      // 31c: goto 323
      // 31f: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 322: athrow
      // 323: aload 0
      // 324: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3207 ]
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29463 ]
      // 32a: lload 2
      // 32b: lxor
      // 32c: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: aload 17
      // 333: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29464 ]
      // 336: lload 2
      // 337: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: aload 17
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29465 ]
      // 341: lload 2
      // 342: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: aload 17
      // 349: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29466 ]
      // 34c: lload 2
      // 34d: invokedynamic e (Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: lload 6
      // 354: dup2_x1
      // 355: pop2
      // 356: bipush 0
      // 357: bipush 6
      // 359: anewarray 411
      // 35c: dup_x1
      // 35d: swap
      // 35e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 361: bipush 5
      // 362: swap
      // 363: aastore
      // 364: dup_x1
      // 365: swap
      // 366: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 369: bipush 4
      // 36a: swap
      // 36b: aastore
      // 36c: dup_x2
      // 36d: dup_x2
      // 36e: pop
      // 36f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 372: bipush 3
      // 373: swap
      // 374: aastore
      // 375: dup_x1
      // 376: swap
      // 377: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 37a: bipush 2
      // 37b: swap
      // 37c: aastore
      // 37d: dup_x1
      // 37e: swap
      // 37f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 382: bipush 1
      // 383: swap
      // 384: aastore
      // 385: dup_x1
      // 386: swap
      // 387: bipush 0
      // 388: swap
      // 389: aastore
      // 38a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29467 ]
      // 38d: lload 2
      // 38e: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: aload 0
      // 394: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3208 ]
      // 397: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29468 ]
      // 39a: lload 2
      // 39b: lxor
      // 39c: invokedynamic r (IJ)I bsm=dev/krypton/5_.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29469 ]
      // 3a4: lload 2
      // 3a5: invokedynamic ñ (Ljava/lang/Object;IJJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: goto 3b1
      // 3ad: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3b0: athrow
      // 3b1: iload 15
      // 3b3: aload 0
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29470 ]
      // 3b7: lload 2
      // 3b8: invokedynamic í (Ljava/lang/Object;JJ)Ldev/krypton/4X; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: lload 12
      // 3bf: bipush 1
      // 3c0: anewarray 411
      // 3c3: dup_x2
      // 3c4: dup_x2
      // 3c5: pop
      // 3c6: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c9: bipush 0
      // 3ca: swap
      // 3cb: aastore
      // 3cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29471 ]
      // 3cf: lload 2
      // 3d0: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d5: if_icmple 4a0
      // 3d8: aload 0
      // 3d9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 3209 ]
      // 3dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29472 ]
      // 3df: lload 2
      // 3e0: lxor
      // 3e1: invokedynamic a (IJ)Ljava/lang/String; bsm=dev/krypton/5_.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: aload 0
      // 3e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29473 ]
      // 3ea: lload 2
      // 3eb: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29474 ]
      // 3f3: lload 2
      // 3f4: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29475 ]
      // 3fc: lload 2
      // 3fd: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29476 ]
      // 405: lload 2
      // 406: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: d2i
      // 40c: aload 0
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29477 ]
      // 410: lload 2
      // 411: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29478 ]
      // 419: lload 2
      // 41a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29479 ]
      // 422: lload 2
      // 423: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29480 ]
      // 42b: lload 2
      // 42c: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: d2i
      // 432: aload 0
      // 433: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29481 ]
      // 436: lload 2
      // 437: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29482 ]
      // 43f: lload 2
      // 440: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29483 ]
      // 448: lload 2
      // 449: invokedynamic e (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29484 ]
      // 451: lload 2
      // 452: invokedynamic í (Ljava/lang/Object;JJ)D bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 457: d2i
      // 458: lload 6
      // 45a: dup2_x1
      // 45b: pop2
      // 45c: bipush 1
      // 45d: bipush 6
      // 45f: anewarray 411
      // 462: dup_x1
      // 463: swap
      // 464: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 467: bipush 5
      // 468: swap
      // 469: aastore
      // 46a: dup_x1
      // 46b: swap
      // 46c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 46f: bipush 4
      // 470: swap
      // 471: aastore
      // 472: dup_x2
      // 473: dup_x2
      // 474: pop
      // 475: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 478: bipush 3
      // 479: swap
      // 47a: aastore
      // 47b: dup_x1
      // 47c: swap
      // 47d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 480: bipush 2
      // 481: swap
      // 482: aastore
      // 483: dup_x1
      // 484: swap
      // 485: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 488: bipush 1
      // 489: swap
      // 48a: aastore
      // 48b: dup_x1
      // 48c: swap
      // 48d: bipush 0
      // 48e: swap
      // 48f: aastore
      // 490: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 29485 ]
      // 493: lload 2
      // 494: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5_.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: goto 4a0
      // 49c: invokestatic dev/krypton/5_.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 49f: athrow
      // 4a0: return
   }

   private void _X/* $VF was: 1X*/(Object[] var1) {
      long var4 = (Long)var1[2];
      var4 = b ^ var4;
      long var8 = (var4 ^ (long)Constants.cl<"c",29486>()) & (long)Constants.cl<"c",29487>();
      long var10 = (var4 ^ (long)Constants.cl<"c",29488>()) & (long)Constants.cl<"c",29489>();
      long var12 = (var4 ^ (long)Constants.cl<"c",29490>()) & (long)Constants.cl<"c",29491>();
      long var14 = (var4 ^ (long)Constants.cl<"c",29492>()) & (long)Constants.cl<"c",29493>();
      long var16 = (var4 ^ (long)Constants.cl<"c",29494>()) & (long)Constants.cl<"c",29495>();
      long var18 = (var4 ^ (long)Constants.cl<"c",29496>()) & (long)Constants.cl<"c",29497>();
      long var20 = (var4 ^ (long)Constants.cl<"c",29498>()) & (long)Constants.cl<"c",29499>();
      long var22 = (var4 ^ (long)Constants.cl<"c",29500>()) & (long)Constants.cl<"c",29501>();
      long var24 = (var4 ^ (long)Constants.cl<"c",29502>()) & (long)Constants.cl<"c",29503>();
      long var26 = (var4 ^ (long)Constants.cl<"c",29504>()) & (long)Constants.cl<"c",29505>();
      String[] var28 = 7e.3();

      5_ var10000;
      label27: {
         label31: {
            try {
               var10000 = this;
               if (var28 != null) {
                  break label27;
               }

               if (!e<"e">(e<"í">(this, (long)Constants.cl<"c",29506>(), var4), var14, (long)Constants.cl<"c",29507>(), var4)) {
                  break label31;
               }
            } catch (Exception var33) {
               throw a(var33);
            }

            4Q var29 = new 4Q(e<"í">(e<"í">(this, (long)Constants.cl<"c",29508>(), var4), (long)Constants.cl<"c",29509>(), var4));
            7f var30 = new 7f();
            e<"e">(
               var30, new Object[]{var12, a<"a">((int)Constants.ci<"c",3210>(), (long)Constants.cl<"c",29510>() ^ var4)}, (long)Constants.cl<"c",29511>(), var4
            );
            e<"e">(
               var30,
               new Object[]{
                  e<"e">(
                     e<"e">(
                        e<"e">(
                           e<"e">(
                              new StringBuilder(),
                              a<"a">((int)Constants.ci<"c",3211>(), (long)Constants.cl<"c",29512>() ^ var4),
                              (long)Constants.cl<"c",29513>(),
                              var4
                           ),
                           e<"e">(
                              e<"e">(e<"L">((long)Constants.cl<"c",29514>(), var4), (long)Constants.cl<"c",29515>(), var4),
                              (long)Constants.cl<"c",29516>(),
                              var4
                           ),
                           (long)Constants.cl<"c",29517>(),
                           var4
                        ),
                        a<"a">((int)Constants.ci<"c",3212>(), (long)Constants.cl<"c",29518>() ^ var4),
                        (long)Constants.cl<"c",29519>(),
                        var4
                     ),
                     (long)Constants.cl<"c",29520>(),
                     var4
                  ),
                  var16
               },
               (long)Constants.cl<"c",29521>(),
               var4
            );
            e<"e">(
               var30,
               new Object[]{
                  var22,
                  e<"e">(
                     e<"e">(
                        e<"e">(
                           new StringBuilder(),
                           a<"a">((int)Constants.ci<"c",3213>(), (long)Constants.cl<"c",29522>() ^ var4),
                           (long)Constants.cl<"c",29523>(),
                           var4
                        ),
                        e<"e">(
                           e<"e">(e<"L">((long)Constants.cl<"c",29524>(), var4), (long)Constants.cl<"c",29525>(), var4), (long)Constants.cl<"c",29526>(), var4
                        ),
                        (long)Constants.cl<"c",29527>(),
                        var4
                     ),
                     (long)Constants.cl<"c",29528>(),
                     var4
                  )
               },
               (long)Constants.cl<"c",29529>(),
               var4
            );
            e<"e">(var30, new Object[]{var24, e<"Õ">((long)Constants.cl<"c",29530>(), var4)}, (long)Constants.cl<"c",29531>(), var4);
            e<"e">(
               var30,
               new Object[]{
                  e<"e">(
                     e<"L">((long)Constants.cl<"c",29532>(), var4),
                     e<"L">(a<"a">((int)Constants.ci<"c",3214>(), (long)Constants.cl<"c",29533>() ^ var4), (long)Constants.cl<"c",29534>(), var4),
                     (long)Constants.cl<"c",29535>(),
                     var4
                  ),
                  var18,
                  null
               },
               (long)Constants.cl<"c",29536>(),
               var4
            );
            String var10001 = a<"a">((int)Constants.ci<"c",3215>(), (long)Constants.cl<"c",29537>() ^ var4);
            String var10002 = e<"e">(
               e<"e">(
                  e<"e">(
                     e<"e">(
                        e<"e">(
                           e<"e">(
                              e<"e">(
                                 new StringBuilder(),
                                 a<"a">((int)Constants.ci<"c",3216>(), (long)Constants.cl<"c",29538>() ^ var4),
                                 (long)Constants.cl<"c",29539>(),
                                 var4
                              ),
                              (Integer)var1[1],
                              (long)Constants.cl<"c",29540>(),
                              var4
                           ),
                           a<"a">((int)Constants.ci<"c",3217>(), (long)Constants.cl<"c",29541>() ^ var4),
                           (long)Constants.cl<"c",29542>(),
                           var4
                        ),
                        (Integer)var1[3],
                        (long)Constants.cl<"c",29543>(),
                        var4
                     ),
                     a<"a">((int)Constants.ci<"c",3218>(), (long)Constants.cl<"c",29544>() ^ var4),
                     (long)Constants.cl<"c",29545>(),
                     var4
                  ),
                  (Integer)var1[4],
                  (long)Constants.cl<"c",29546>(),
                  var4
               ),
               (long)Constants.cl<"c",29547>(),
               var4
            );
            Object[] var10006 = new Object[]{null, null, null, var8};
            var10006[2] = true;
            var10006[1] = var10002;
            var10006[0] = var10001;
            e<"e">(var30, var10006, (long)Constants.cl<"c",29548>(), var4);
            e<"e">(var29, new Object[]{var10, var30}, (long)Constants.cl<"c",29549>(), var4);

            try {
               e<"e">(var29, new Object[]{var26}, (long)Constants.cl<"c",29550>(), var4);
            } catch (Exception var32) {
               e<"e">(var32, (long)Constants.cl<"c",29551>(), var4);
            }
         }

         var10000 = this;
      }

      e<"e">(var10000, new Object[]{var20, e<"L">((String)var1[0], (long)Constants.cl<"c",29552>(), var4)}, (long)Constants.cl<"c",29553>(), var4);
   }

   private void _n/* $VF was: 3n*/(Object[] var1) {
      boolean var2 = (Boolean)var1[5];
      long var3 = (Long)var1[3];
      var3 = b ^ var3;
      long var9 = (var3 ^ (long)Constants.cl<"c",29554>()) & (long)Constants.cl<"c",29555>();
      long var11 = (var3 ^ (long)Constants.cl<"c",29556>()) & (long)Constants.cl<"c",29557>();
      long var13 = (var3 ^ (long)Constants.cl<"c",29558>()) & (long)Constants.cl<"c",29559>();
      long var15 = (var3 ^ (long)Constants.cl<"c",29560>()) & (long)Constants.cl<"c",29561>();
      long var17 = (var3 ^ (long)Constants.cl<"c",29562>()) & (long)Constants.cl<"c",29563>();
      long var19 = (var3 ^ (long)Constants.cl<"c",29564>()) & (long)Constants.cl<"c",29565>();
      long var21 = (var3 ^ (long)Constants.cl<"c",29566>()) & (long)Constants.cl<"c",29567>();
      long var23 = (var3 ^ (long)Constants.cl<"c",29568>()) & (long)Constants.cl<"c",29569>();
      long var25 = (var3 ^ (long)Constants.cl<"c",29570>()) & (long)Constants.cl<"c",29571>();
      long var27 = (var3 ^ (long)Constants.cl<"c",29572>()) & (long)Constants.cl<"c",29573>();
      String[] var29 = 7e.3();

      String var10000;
      label47: {
         try {
            if (var2) {
               var10000 = a<"a">((int)Constants.ci<"c",3219>(), (long)Constants.cl<"c",29574>() ^ var3);
               break label47;
            }
         } catch (Exception var36) {
            throw a(var36);
         }

         var10000 = a<"a">((int)Constants.ci<"c",3220>(), (long)Constants.cl<"c",29575>() ^ var3);
      }

      String var30 = var10000;

      label38: {
         label51: {
            try {
               if (var29 != null) {
                  return;
               }

               var38 = this;
               if ((long)Constants.cl<"c",29576>() <= var3) {
                  break label38;
               }

               if (!e<"e">(e<"í">(this, (long)Constants.cl<"c",29577>(), var3), var15, (long)Constants.cl<"c",29578>(), var3)) {
                  break label51;
               }
            } catch (Exception var35) {
               throw a(var35);
            }

            4Q var31 = new 4Q(e<"í">(e<"í">(this, (long)Constants.cl<"c",29579>(), var3), (long)Constants.cl<"c",29580>(), var3));
            7f var32 = new 7f();
            e<"e">(var32, new Object[]{var13, var30}, (long)Constants.cl<"c",29581>(), var3);
            e<"e">(
               var32,
               new Object[]{
                  e<"e">(
                     e<"e">(
                        e<"e">(
                           e<"e">(
                              new StringBuilder(),
                              a<"a">((int)Constants.ci<"c",3221>(), (long)Constants.cl<"c",29582>() ^ var3),
                              (long)Constants.cl<"c",29583>(),
                              var3
                           ),
                           e<"e">(
                              e<"e">(e<"L">((long)Constants.cl<"c",29584>(), var3), (long)Constants.cl<"c",29585>(), var3),
                              (long)Constants.cl<"c",29586>(),
                              var3
                           ),
                           (long)Constants.cl<"c",29587>(),
                           var3
                        ),
                        a<"a">((int)Constants.ci<"c",3222>(), (long)Constants.cl<"c",29588>() ^ var3),
                        (long)Constants.cl<"c",29589>(),
                        var3
                     ),
                     (long)Constants.cl<"c",29590>(),
                     var3
                  ),
                  var17
               },
               (long)Constants.cl<"c",29591>(),
               var3
            );
            e<"e">(
               var32,
               new Object[]{
                  var23,
                  e<"e">(
                     e<"e">(
                        e<"e">(
                           e<"e">(new StringBuilder(), var30, (long)Constants.cl<"c",29592>(), var3),
                           a<"a">((int)Constants.ci<"c",3223>(), (long)Constants.cl<"c",29593>() ^ var3),
                           (long)Constants.cl<"c",29594>(),
                           var3
                        ),
                        e<"e">(
                           e<"e">(e<"L">((long)Constants.cl<"c",29595>(), var3), (long)Constants.cl<"c",29596>(), var3), (long)Constants.cl<"c",29597>(), var3
                        ),
                        (long)Constants.cl<"c",29598>(),
                        var3
                     ),
                     (long)Constants.cl<"c",29599>(),
                     var3
                  )
               },
               (long)Constants.cl<"c",29600>(),
               var3
            );
            e<"e">(var32, new Object[]{var25, e<"Õ">((long)Constants.cl<"c",29601>(), var3)}, (long)Constants.cl<"c",29602>(), var3);
            e<"e">(
               var32,
               new Object[]{
                  e<"e">(
                     e<"L">((long)Constants.cl<"c",29603>(), var3),
                     e<"L">(a<"a">((int)Constants.ci<"c",3224>(), (long)Constants.cl<"c",29604>() ^ var3), (long)Constants.cl<"c",29605>(), var3),
                     (long)Constants.cl<"c",29606>(),
                     var3
                  ),
                  var19,
                  null
               },
               (long)Constants.cl<"c",29607>(),
               var3
            );
            String var10001 = e<"e">(
               e<"e">(
                  e<"e">(new StringBuilder(), var30, (long)Constants.cl<"c",29608>(), var3),
                  a<"a">((int)Constants.ci<"c",3225>(), (long)Constants.cl<"c",29609>() ^ var3),
                  (long)Constants.cl<"c",29610>(),
                  var3
               ),
               (long)Constants.cl<"c",29611>(),
               var3
            );
            String var10002 = e<"e">(
               e<"e">(
                  e<"e">(
                     e<"e">(
                        e<"e">(
                           e<"e">(
                              e<"e">(
                                 new StringBuilder(),
                                 a<"a">((int)Constants.ci<"c",3226>(), (long)Constants.cl<"c",29612>() ^ var3),
                                 (long)Constants.cl<"c",29613>(),
                                 var3
                              ),
                              (Integer)var1[1],
                              (long)Constants.cl<"c",29614>(),
                              var3
                           ),
                           a<"a">((int)Constants.ci<"c",3227>(), (long)Constants.cl<"c",29615>() ^ var3),
                           (long)Constants.cl<"c",29616>(),
                           var3
                        ),
                        (Integer)var1[2],
                        (long)Constants.cl<"c",29617>(),
                        var3
                     ),
                     a<"a">((int)Constants.ci<"c",3228>(), (long)Constants.cl<"c",29618>() ^ var3),
                     (long)Constants.cl<"c",29619>(),
                     var3
                  ),
                  (Integer)var1[4],
                  (long)Constants.cl<"c",29620>(),
                  var3
               ),
               (long)Constants.cl<"c",29621>(),
               var3
            );
            Object[] var10006 = new Object[]{null, null, null, var9};
            var10006[2] = true;
            var10006[1] = var10002;
            var10006[0] = var10001;
            e<"e">(var32, var10006, (long)Constants.cl<"c",29622>(), var3);
            e<"e">(var31, new Object[]{var11, var32}, (long)Constants.cl<"c",29623>(), var3);

            try {
               e<"e">(var31, new Object[]{var27}, (long)Constants.cl<"c",29624>(), var3);
            } catch (Exception var34) {
               e<"e">(var34, (long)Constants.cl<"c",29625>(), var3);
            }
         }

         var38 = this;
      }

      e<"e">(var38, new Object[]{var21, e<"L">((String)var1[0], (long)Constants.cl<"c",29626>(), var3)}, (long)Constants.cl<"c",29627>(), var3);
   }

   private void _O/* $VF was: 8O*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",29628>()) & (long)Constants.cl<"c",29629>();
      class_5250 var7 = e<"L">(a<"a">((int)Constants.ci<"c",3229>(), (long)Constants.cl<"c",29630>() ^ var2), (long)Constants.cl<"c",29631>(), var2);
      e<"e">(var7, (class_2561)var1[1], (long)Constants.cl<"c",29632>(), var2);
      Object[] var10004 = new Object[]{null, false};
      var10004[0] = var5;
      e<"e">(this, var10004, (long)Constants.cl<"c",29633>(), var2);
      e<"e">(
         e<"í">(e<"í">(e<"í">(this, (long)Constants.cl<"c",29634>(), var2), (long)Constants.cl<"c",29635>(), var2), (long)Constants.cl<"c",29636>(), var2),
         new class_2661(var7),
         (long)Constants.cl<"c",29637>(),
         var2
      );
   }

   private void _j/* $VF was: 9j*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3230>(), (long)Constants.cl<"c",29638>() ^ var2), (long)Constants.cl<"c",29639>(), var2);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3231>(), (long)Constants.cl<"c",29640>() ^ var2), (long)Constants.cl<"c",29641>(), var2);
      e<"ñ">(this, (boolean)c<"r">((int)Constants.ci<"c",3232>(), (long)Constants.cl<"c",29642>() ^ var2), (long)Constants.cl<"c",29643>(), var2);
      e<"ñ">(this, (boolean)c<"r">((int)Constants.ci<"c",3233>(), (long)Constants.cl<"c",29644>() ^ var2), (long)Constants.cl<"c",29645>(), var2);
      e<"ñ">(this, (boolean)c<"r">((int)Constants.ci<"c",3234>(), (long)Constants.cl<"c",29646>() ^ var2), (long)Constants.cl<"c",29647>(), var2);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3235>(), (long)Constants.cl<"c",29648>() ^ var2), (long)Constants.cl<"c",29649>(), var2);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3236>(), (long)Constants.cl<"c",29650>() ^ var2), (long)Constants.cl<"c",29651>(), var2);
      e<"ñ">(this, c<"r">((int)Constants.ci<"c",3237>(), (long)Constants.cl<"c",29652>() ^ var2), (long)Constants.cl<"c",29653>(), var2);
      e<"ñ">(this, null, (long)Constants.cl<"c",29654>(), var2);
      e<"ñ">(this, new HashSet(), (long)Constants.cl<"c",29655>(), var2);
   }

   public boolean _/* $VF was: 9*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return e<"í">(this, (long)Constants.cl<"c",29656>(), var2);
   }

   private static int _/* $VF was: 2*/(long var0, 0x var2) {
      var0 = b ^ var0;
      return e<"í">(var2, (long)Constants.cl<"c",29657>(), var0);
   }

   private boolean _/* $VF was: 9*/(3Z var1, long var2, 3Z var4) {
      var2 = b ^ var2;
      long var5 = (var2 ^ (long)Constants.cl<"c",29658>()) & (long)Constants.cl<"c",29659>();
      return e<"e">(this, new Object[]{var5, var1, var4}, (long)Constants.cl<"c",29660>(), var2);
   }

   static {
      a.b804821ee8d998c32.a.init(5_.class, 4);
      b();
      long var16 = b ^ 44265320211694L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)(var16 << var19 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[30];
      int var23 = 0;
      String var22 = "\u0012gî\\úC¤ÍÀ\u001fÙ4_õpëÈ\u0012?Rz£«\\8Ò<Á\u0088\u0088ÝªÏ\u008aÏ\u0092\u009fl<\u0094\u0092åßh&Øn<×$ºHÓ×J\u0004\u009dª^c\u009bLXL\n\u0093Ô\r\u0003\u001fá\u009b½¤\u008e¦\u0097\u0016Ë\u00017\u0018o\u0019=U)¡X\u0083CJ ¾\u0087¥\u0085÷×\u00159Âxó\u000f¸(ÌÎ\n;\u008fgOÁx\\È\u000f\n ¬\u0099B®\u001cëÓÙ\u0006Mõ\u0012©\u009a[D'\u0019Úw±\u008cã\u0013fO \u0001!¡Q\u001a»\u0011â\u0087¸\u0095¼í°\u00055ô×\u000e5ªü9\u008cá\u009eë\u008e\u0015ÂR\u0087\u0010<tµ¿°\u0010E]èÆ¾7\u008eikå\u0018w\u0000\u000eºkT]Q\fP2'3Iá\u0087\u0016\u009e#·ËUFÉ(° \fÌa\u009ci°f\u0004fw£ú\u000f\u000b¼9z¥j\u008c;1Mõ<Ào!\u001a¼\u0097@ZúÀõHå\u0010ÙF|\n\u009aÓþ÷\fHV\u0006{©w\f\u0010ÑªTÕtQ\u008bÆð\u0016\u000e¥à\u008bXý(ÆáIEÕñ`ÐÀ\f\u0080\f\u0082~;t¨Öøël)ë§îA\u0000\u0012^@ZFíâ®Õdnì#\u0010î÷å3Ü'g\u0019wHNn\u001dÐã\u0018(HÈ/ð©ùx`¨ \tV&È@Á¶\"Ý\u009eFl¨1`ØÚ\u0092\u0090©\u00805%¬\u0080ã\u0084²Ñ\u0001\u0010\u0011ï¸\u0014 ¶àÕ}\u0007\níõ2\u0012»\u0018x¶9Md7\u008fp½U\u0004ïÙ\u0003ÀäyÝ¹\u009aÒÍ\u001e\u0089\u0010Ô\u0016\\Óhº\u001f\u00adFZC^Ó\u009e\u0019\u0084\u0010V¶\u0007Ý4·À]¸ª\u008e(V`Ø\u0084HM\u001dKJx6æÚV\u001beÊúâXEâ\u0006Fõ\u0090Õ©ó2Ý\u0010®\u0097|l\u0017ê·v\u0085\u009eÒ¦\u001fHK\r\u009d\u0094K\u0018Ó\u0014b\u0014è6á§\u001fâ\u009dà\u0011ì\u0098råæ\\i\tÍÖõf\u0010æB\u0002Ò\u0005EåU]UY*ÂY\u009eQ\u0010Z\u00901eÑt[x´òcÎ²5i¹\u0010Û×n\u0095}T\b³%¢À8'\u008fîc(\u0084\u0002ògÖl\u0003ß\u0006\u0015\u0089ö'ã3\u0093D\u009cvi\u000f\u008e>\u0003Ý¨N\u00adÐ\u0086VË\u001b¢®º_¥Pc@ñ\u007f\u0005r\u0015éÐÊFêù\u0000rËçõU®é\fIDB¯¸I|âÃx¨Yø¨A\u0086\u0002\u00166Ë,8\u0002\u0089\u008d\u0082B\u0082öè³\u0001JEðú\u0098\u0080\u0099\u0090Ò\u000bxf\u0010\u0004A¡êÑ\u0084Ø¬ÿ\u008d1ó¿\f\u0082ó\u0010\u008esÆ\u0010Ì=\u009b5¹dHðZÖt\u0006\u0010bá¯ï¸'_\u001c\u0098\u0012\u009cï\u0087ð¥þ(DM'4\bÍ£é3TèøÕ\u0004\u000bá\u001b}á\"ÞC¶Lu\u009b\u008cM¹úp²È¥Ï\\\u0001û\u0018ø\u0010©\u00897ú\u0018èD\nÆ\u0097\u0085\u0010J¯n\u001e";
      int var24 = "\u0012gî\\úC¤ÍÀ\u001fÙ4_õpëÈ\u0012?Rz£«\\8Ò<Á\u0088\u0088ÝªÏ\u008aÏ\u0092\u009fl<\u0094\u0092åßh&Øn<×$ºHÓ×J\u0004\u009dª^c\u009bLXL\n\u0093Ô\r\u0003\u001fá\u009b½¤\u008e¦\u0097\u0016Ë\u00017\u0018o\u0019=U)¡X\u0083CJ ¾\u0087¥\u0085÷×\u00159Âxó\u000f¸(ÌÎ\n;\u008fgOÁx\\È\u000f\n ¬\u0099B®\u001cëÓÙ\u0006Mõ\u0012©\u009a[D'\u0019Úw±\u008cã\u0013fO \u0001!¡Q\u001a»\u0011â\u0087¸\u0095¼í°\u00055ô×\u000e5ªü9\u008cá\u009eë\u008e\u0015ÂR\u0087\u0010<tµ¿°\u0010E]èÆ¾7\u008eikå\u0018w\u0000\u000eºkT]Q\fP2'3Iá\u0087\u0016\u009e#·ËUFÉ(° \fÌa\u009ci°f\u0004fw£ú\u000f\u000b¼9z¥j\u008c;1Mõ<Ào!\u001a¼\u0097@ZúÀõHå\u0010ÙF|\n\u009aÓþ÷\fHV\u0006{©w\f\u0010ÑªTÕtQ\u008bÆð\u0016\u000e¥à\u008bXý(ÆáIEÕñ`ÐÀ\f\u0080\f\u0082~;t¨Öøël)ë§îA\u0000\u0012^@ZFíâ®Õdnì#\u0010î÷å3Ü'g\u0019wHNn\u001dÐã\u0018(HÈ/ð©ùx`¨ \tV&È@Á¶\"Ý\u009eFl¨1`ØÚ\u0092\u0090©\u00805%¬\u0080ã\u0084²Ñ\u0001\u0010\u0011ï¸\u0014 ¶àÕ}\u0007\níõ2\u0012»\u0018x¶9Md7\u008fp½U\u0004ïÙ\u0003ÀäyÝ¹\u009aÒÍ\u001e\u0089\u0010Ô\u0016\\Óhº\u001f\u00adFZC^Ó\u009e\u0019\u0084\u0010V¶\u0007Ý4·À]¸ª\u008e(V`Ø\u0084HM\u001dKJx6æÚV\u001beÊúâXEâ\u0006Fõ\u0090Õ©ó2Ý\u0010®\u0097|l\u0017ê·v\u0085\u009eÒ¦\u001fHK\r\u009d\u0094K\u0018Ó\u0014b\u0014è6á§\u001fâ\u009dà\u0011ì\u0098råæ\\i\tÍÖõf\u0010æB\u0002Ò\u0005EåU]UY*ÂY\u009eQ\u0010Z\u00901eÑt[x´òcÎ²5i¹\u0010Û×n\u0095}T\b³%¢À8'\u008fîc(\u0084\u0002ògÖl\u0003ß\u0006\u0015\u0089ö'ã3\u0093D\u009cvi\u000f\u008e>\u0003Ý¨N\u00adÐ\u0086VË\u001b¢®º_¥Pc@ñ\u007f\u0005r\u0015éÐÊFêù\u0000rËçõU®é\fIDB¯¸I|âÃx¨Yø¨A\u0086\u0002\u00166Ë,8\u0002\u0089\u008d\u0082B\u0082öè³\u0001JEðú\u0098\u0080\u0099\u0090Ò\u000bxf\u0010\u0004A¡êÑ\u0084Ø¬ÿ\u008d1ó¿\f\u0082ó\u0010\u008esÆ\u0010Ì=\u009b5¹dHðZÖt\u0006\u0010bá¯ï¸'_\u001c\u0098\u0012\u009cï\u0087ð¥þ(DM'4\bÍ£é3TèøÕ\u0004\u000bá\u001b}á\"ÞC¶Lu\u009b\u008cM¹úp²È¥Ï\\\u0001û\u0018ø\u0010©\u00897ú\u0018èD\nÆ\u0097\u0085\u0010J¯n\u001e"
         .length();
      char var21 = 24;
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     c = var25;
                     d = new String[30];
                     k = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)(var16 << var6 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[66];
                     int var8 = 0;
                     String var9 = "7×\u0087(à@ë\u00adwøC+-·Ó\u0001~\u008dîRbÅÈs¤\u0001K+7Wóº\u008eaáQ*%c\u000b\u0003CwÄÑÛw¿W\u009e·`µw\u0002\u007f\u00ad¦\u0013@è°v9!\u0002@¤g\u009flhí³ÇCTý\u001d=\u009e\u001aÓ\u0087\u009e\u0081\u000b0Â\u0087\u0006¾d\u001aI/\u001d=½\u0088\u009f¹\u0097¿²<D£GRqÅ(NåÏ\u0002\u0099\r[Ü}\u008a¼\u0012Óe\u0018ö\u000184ÅÏ\u0018\u000bc\u0013~\u0081\u0097\u009f(¯·Ö$*È\u009c^\u009e¬8Ñ¬\u0005&\u0099òr¼Q½QªÔbW¿\u0004¯\u009aÂ@b\bh;\u0006]x¿Fæ\u0002Ëò¹\u007f-f\u0090²BÕí¾5qùO5g-kÅù\u0010\u0013'a\tª>²ÄKQl½\u000b\u0082ñòA^ú\u0085/|\u009cc¹uú\u001eoû®µ\u0017ÿÛqh\u0098ö\u000bèÙ¢VÊ\u008dSY\u0005knèñDóJð\u001f\u001fQpÚÚr,áS\u000báBW\u0081ñ¾¡8ÕÛ\u0093à:)\u008f\n'\u0013á½9¶«\u0081 ôliu6=\u0088´Q\u0081ÆàG6\u0003\u0014\u0082\u0097ª\rFðÃwÞë[®¦\u0003\u0096=rÎK\u0095S2\u0092$&\u0085ª\u0091ïñ~\u0018\u0017±X[sÞ\u001cð\u0099\u009d\u008f\u008f\u0011Ð·^\u0012µ\u000e\u0080P\u008b9F¯\u0086\u0014Ö,þ>\"XÐ%òt.ì#÷!\n\u009brXHØÒq\u001dÑ\u0080 Ú\u0087\u001fë´R:º\u001a\u0017\u008dû\u001dÚ\u001bZ^ó{QKôø\u000b_Ø\u007fb\u0085±¦\u0084T[Ôü\u009d\f\u0080\u0015\u0019Ú\u009e5\u008a\u000fµ=©|õK¢þ\u001a\u0090*Ë\u000f\u0082Mòê\u0089(å\u008b>U©¼\u00810pÃ \u0099\u0080\u00ad¾FÆ¸úOf2¬\u0002ãñí\u0085\u001bío@ÊäDñwx¯ðßó\u008b";
                     int var10 = "7×\u0087(à@ë\u00adwøC+-·Ó\u0001~\u008dîRbÅÈs¤\u0001K+7Wóº\u008eaáQ*%c\u000b\u0003CwÄÑÛw¿W\u009e·`µw\u0002\u007f\u00ad¦\u0013@è°v9!\u0002@¤g\u009flhí³ÇCTý\u001d=\u009e\u001aÓ\u0087\u009e\u0081\u000b0Â\u0087\u0006¾d\u001aI/\u001d=½\u0088\u009f¹\u0097¿²<D£GRqÅ(NåÏ\u0002\u0099\r[Ü}\u008a¼\u0012Óe\u0018ö\u000184ÅÏ\u0018\u000bc\u0013~\u0081\u0097\u009f(¯·Ö$*È\u009c^\u009e¬8Ñ¬\u0005&\u0099òr¼Q½QªÔbW¿\u0004¯\u009aÂ@b\bh;\u0006]x¿Fæ\u0002Ëò¹\u007f-f\u0090²BÕí¾5qùO5g-kÅù\u0010\u0013'a\tª>²ÄKQl½\u000b\u0082ñòA^ú\u0085/|\u009cc¹uú\u001eoû®µ\u0017ÿÛqh\u0098ö\u000bèÙ¢VÊ\u008dSY\u0005knèñDóJð\u001f\u001fQpÚÚr,áS\u000báBW\u0081ñ¾¡8ÕÛ\u0093à:)\u008f\n'\u0013á½9¶«\u0081 ôliu6=\u0088´Q\u0081ÆàG6\u0003\u0014\u0082\u0097ª\rFðÃwÞë[®¦\u0003\u0096=rÎK\u0095S2\u0092$&\u0085ª\u0091ïñ~\u0018\u0017±X[sÞ\u001cð\u0099\u009d\u008f\u008f\u0011Ð·^\u0012µ\u000e\u0080P\u008b9F¯\u0086\u0014Ö,þ>\"XÐ%òt.ì#÷!\n\u009brXHØÒq\u001dÑ\u0080 Ú\u0087\u001fë´R:º\u001a\u0017\u008dû\u001dÚ\u001bZ^ó{QKôø\u000b_Ø\u007fb\u0085±¦\u0084T[Ôü\u009d\f\u0080\u0015\u0019Ú\u009e5\u008a\u000fµ=©|õK¢þ\u001a\u0090*Ë\u000f\u0082Mòê\u0089(å\u008b>U©¼\u00810pÃ \u0099\u0080\u00ad¾FÆ¸úOf2¬\u0002ãñí\u0085\u001bío@ÊäDñwx¯ðßó\u008b"
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = (var12[0] & 255L) << 56
                           | (var12[1] & 255L) << 48
                           | (var12[2] & 255L) << 40
                           | (var12[3] & 255L) << 32
                           | (var12[4] & 255L) << 24
                           | (var12[5] & 255L) << 16
                           | (var12[6] & 255L) << 8
                           | var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)(var13 >>> 56),
                                 (byte)(var13 >>> 48),
                                 (byte)(var13 >>> 40),
                                 (byte)(var13 >>> 32),
                                 (byte)(var13 >>> 24),
                                 (byte)(var13 >>> 16),
                                 (byte)(var13 >>> 8),
                                 (byte)var13
                              }
                           );
                           long var55 = (var15[0] & 255L) << 56
                              | (var15[1] & 255L) << 48
                              | (var15[2] & 255L) << 40
                              | (var15[3] & 255L) << 32
                              | (var15[4] & 255L) << 24
                              | (var15[5] & 255L) << 16
                              | (var15[6] & 255L) << 8
                              | var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    i = var11;
                                    j = new Integer[66];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = -2786458783308681412L;
                                    byte[] var4 = var0.doFinal(
                                       new byte[]{
                                          (byte)(var2 >>> 56),
                                          (byte)(var2 >>> 48),
                                          (byte)(var2 >>> 40),
                                          (byte)(var2 >>> 32),
                                          (byte)(var2 >>> 24),
                                          (byte)(var2 >>> 16),
                                          (byte)(var2 >>> 8),
                                          (byte)var2
                                       }
                                    );
                                    long var50 = (var4[0] & 255L) << 56
                                       | (var4[1] & 255L) << 48
                                       | (var4[2] & 255L) << 40
                                       | (var4[3] & 255L) << 32
                                       | (var4[4] & 255L) << 24
                                       | (var4[5] & 255L) << 16
                                       | (var4[6] & 255L) << 8
                                       | var4[7] & 255L;
                                    byte var41 = -1;
                                    o = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "i÷}{L?«\u0000\u0087\u008dÏ\u0013ü\u0016Ó>";
                                 var10 = "i÷}{L?«\u0000\u0087\u008dÏ\u0013ü\u0016Ó>".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = (var12[0] & 255L) << 56
                              | (var12[1] & 255L) << 48
                              | (var12[2] & 255L) << 40
                              | (var12[3] & 255L) << 32
                              | (var12[4] & 255L) << 24
                              | (var12[5] & 255L) << 16
                              | (var12[6] & 255L) << 8
                              | var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "wÕ\u0005Êi<\u001en\u001d½\u009bR·ÄÄá¿\u0089*I)^\u0014± óú!·\u0004W.?,ñ\u0099Mº\tjk\u0014\u001bÖ\"\u008býi\u0015\u0088ò\nÑßÄÜw";
                  var24 = "wÕ\u0005Êi<\u001en\u001d½\u009bR·ÄÄá¿\u0089*I)^\u0014± óú!·\u0004W.?,ñ\u0099Mº\tjk\u0014\u001bÖ\"\u008býi\u0015\u0088ò\nÑßÄÜw"
                     .length();
                  var21 = 24;
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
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
         if ((var5 = (int)Constants.ci<"c",3238>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",29661>()) ^ (int)Constants.ci<"c",3239>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",16453>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",16454>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",16455>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",16456>());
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
            (String)Constants.cs<"c",16457>() + (String)Constants.cs<"c",16458>() + var1 + (String)Constants.cs<"c",16459>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",29662>()) ^ (int)Constants.ci<"c",3240>();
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
                  Cipher.getInstance((String)Constants.cs<"c",16460>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",16461>()),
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
            throw new RuntimeException((String)Constants.cs<"c",16462>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",3241>()) << 24
            | (var10[5] & (int)Constants.ci<"c",3242>()) << 16
            | (var10[6] & (int)Constants.ci<"c",3243>()) << 8
            | var10[7] & (int)Constants.ci<"c",3244>();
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
            (String)Constants.cs<"c",16463>() + (String)Constants.cs<"c",16464>() + var1 + (String)Constants.cs<"c",16465>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 6;
               case 2 -> 22;
               case 3 -> 34;
               case 4 -> 47;
               case 5 -> 55;
               case 6 -> 52;
               case 7 -> 50;
               case 8 -> 26;
               case 9 -> 3;
               case 10 -> 18;
               case 11 -> 53;
               case 12 -> 10;
               case 13 -> 1;
               case 14 -> 30;
               case 15 -> 2;
               case 16 -> 51;
               case 17 -> 32;
               case 18 -> 0;
               case 19 -> 44;
               case 20 -> 5;
               case 21 -> 29;
               case 22 -> 62;
               case 23 -> 27;
               case 24 -> 14;
               case 25 -> 19;
               case 26 -> 59;
               case 27 -> 40;
               case 28 -> 56;
               case 29 -> 24;
               case 30 -> 33;
               case 31 -> 23;
               case 32 -> 8;
               case 33 -> 9;
               case 34 -> 17;
               case 35 -> 45;
               case 36 -> 61;
               case 37 -> 28;
               case 38 -> 31;
               case 39 -> 63;
               case 40 -> 60;
               case 41 -> 21;
               case 42 -> 49;
               case 43 -> 13;
               case 44 -> 48;
               case 45 -> 37;
               case 46 -> 15;
               case 47 -> 46;
               case 48 -> 38;
               case 49 -> 16;
               case 50 -> 39;
               case 51 -> 35;
               case 52 -> 7;
               case 53 -> 4;
               case 54 -> 11;
               case 55 -> 58;
               case 56 -> 54;
               case 57 -> 36;
               case 58 -> 12;
               case 59 -> 25;
               case 60 -> 41;
               case 61 -> 43;
               case 62 -> 57;
               default -> 20;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = p;
      p[0] = (String)Constants.cs<"c",16466>();
      var10000[1] = int.class;
      q[1] = (String)Constants.cs<"c",16467>();
      var10000[2] = (String)Constants.cs<"c",16468>();
      var10000[3] = (String)Constants.cs<"c",16469>();
      var10000[4] = (String)Constants.cs<"c",16470>();
      var10000[5] = (String)Constants.cs<"c",16471>();
      var10000[6] = (String)Constants.cs<"c",16472>();
      var10000[7] = boolean.class;
      q[7] = (String)Constants.cs<"c",16473>();
      var10000[8] = (String)Constants.cs<"c",16474>();
      var10000[9] = void.class;
      q[9] = (String)Constants.cs<"c",16475>();
      var10000[10] = (String)Constants.cs<"c",16476>();
      var10000[11] = (String)Constants.cs<"c",16477>();
      var10000[12] = (String)Constants.cs<"c",16478>();
      var10000[13] = (String)Constants.cs<"c",16479>();
      var10000[14] = (String)Constants.cs<"c",16480>();
      var10000[15] = double.class;
      q[15] = (String)Constants.cs<"c",16481>();
      var10000[16] = (String)Constants.cs<"c",16482>();
      var10000[17] = (String)Constants.cs<"c",16483>();
      var10000[18] = (String)Constants.cs<"c",16484>();
      var10000[19] = (String)Constants.cs<"c",16485>();
      var10000[20] = (String)Constants.cs<"c",16486>();
      var10000[21] = (String)Constants.cs<"c",16487>();
      var10000[22] = (String)Constants.cs<"c",16488>();
      var10000[23] = (String)Constants.cs<"c",16489>();
      var10000[24] = (String)Constants.cs<"c",16490>();
      var10000[25] = (String)Constants.cs<"c",16491>();
      var10000[26] = (String)Constants.cs<"c",16492>();
      var10000[27] = (String)Constants.cs<"c",16493>();
      var10000[28] = (String)Constants.cs<"c",16494>();
      var10000[29] = long.class;
      q[29] = (String)Constants.cs<"c",16495>();
      var10000[30] = (String)Constants.cs<"c",16496>();
      var10000[31] = (String)Constants.cs<"c",16497>();
      var10000[32] = (String)Constants.cs<"c",16498>();
      var10000[33] = (String)Constants.cs<"c",16499>();
      var10000[34] = (String)Constants.cs<"c",16500>();
      var10000[35] = (String)Constants.cs<"c",16501>();
      var10000[36] = (String)Constants.cs<"c",16502>();
      var10000[37] = (String)Constants.cs<"c",16503>();
      var10000[38] = (String)Constants.cs<"c",16504>();
      var10000[39] = (String)Constants.cs<"c",16505>();
      var10000[40] = (String)Constants.cs<"c",16506>();
      var10000[41] = (String)Constants.cs<"c",16507>();
      var10000[42] = (String)Constants.cs<"c",16508>();
      var10000[43] = (String)Constants.cs<"c",16509>();
      var10000[44] = (String)Constants.cs<"c",16510>();
      var10000[45] = (String)Constants.cs<"c",16511>();
      var10000[46] = (String)Constants.cs<"c",16512>();
      var10000[47] = (String)Constants.cs<"c",16513>();
      var10000[48] = (String)Constants.cs<"c",16514>();
      var10000[49] = (String)Constants.cs<"c",16515>();
      var10000[50] = (String)Constants.cs<"c",16516>();
      var10000[51] = (String)Constants.cs<"c",16517>();
      var10000[52] = (String)Constants.cs<"c",16518>();
      var10000[53] = (String)Constants.cs<"c",16519>();
      var10000[54] = (String)Constants.cs<"c",16520>();
      var10000[55] = (String)Constants.cs<"c",16521>();
      var10000[56] = (String)Constants.cs<"c",16522>();
      var10000[57] = (String)Constants.cs<"c",16523>();
      var10000[58] = (String)Constants.cs<"c",16524>();
      var10000[59] = (String)Constants.cs<"c",16525>();
      var10000[60] = (String)Constants.cs<"c",16526>();
      var10000[61] = (String)Constants.cs<"c",16527>();
      var10000[62] = (String)Constants.cs<"c",16528>();
      var10000[63] = (String)Constants.cs<"c",16529>();
      var10000[64] = (String)Constants.cs<"c",16530>();
      var10000[65] = float.class;
      q[65] = (String)Constants.cs<"c",16531>();
      var10000[66] = (String)Constants.cs<"c",16532>();
      var10000[67] = (String)Constants.cs<"c",16533>();
      var10000[68] = (String)Constants.cs<"c",16534>();
      var10000[69] = (String)Constants.cs<"c",16535>();
      var10000[70] = (String)Constants.cs<"c",16536>();
      var10000[71] = (String)Constants.cs<"c",16537>();
      var10000[72] = (String)Constants.cs<"c",16538>();
      var10000[73] = (String)Constants.cs<"c",16539>();
      var10000[74] = (String)Constants.cs<"c",16540>();
      var10000[75] = (String)Constants.cs<"c",16541>();
      var10000[76] = (String)Constants.cs<"c",16542>();
      var10000[77] = (String)Constants.cs<"c",16543>();
      var10000[78] = (String)Constants.cs<"c",16544>();
      var10000[79] = (String)Constants.cs<"c",16545>();
      var10000[80] = (String)Constants.cs<"c",16546>();
      var10000[81] = (String)Constants.cs<"c",16547>();
      var10000[82] = (String)Constants.cs<"c",16548>();
      var10000[83] = (String)Constants.cs<"c",16549>();
      var10000[84] = (String)Constants.cs<"c",16550>();
      var10000[85] = (String)Constants.cs<"c",16551>();
      var10000[86] = (String)Constants.cs<"c",16552>();
      var10000[87] = (String)Constants.cs<"c",16553>();
      var10000[88] = (String)Constants.cs<"c",16554>();
      var10000[89] = (String)Constants.cs<"c",16555>();
      var10000[90] = (String)Constants.cs<"c",16556>();
      var10000[91] = (String)Constants.cs<"c",16557>();
      var10000[92] = (String)Constants.cs<"c",16558>();
      var10000[93] = (String)Constants.cs<"c",16559>();
      var10000[94] = (String)Constants.cs<"c",16560>();
      var10000[95] = (String)Constants.cs<"c",16561>();
      var10000[96] = (String)Constants.cs<"c",16562>();
      var10000[97] = (String)Constants.cs<"c",16563>();
      var10000[98] = (String)Constants.cs<"c",16564>();
      var10000[99] = (String)Constants.cs<"c",16565>();
      var10000[100] = (String)Constants.cs<"c",16566>();
      var10000[101] = (String)Constants.cs<"c",16567>();
      var10000[102] = (String)Constants.cs<"c",16568>();
      var10000[103] = (String)Constants.cs<"c",16569>();
      var10000[104] = (String)Constants.cs<"c",16570>();
      var10000[105] = (String)Constants.cs<"c",16571>();
      var10000[106] = (String)Constants.cs<"c",16572>();
      var10000[107] = (String)Constants.cs<"c",16573>();
      var10000[108] = (String)Constants.cs<"c",16574>();
      var10000[109] = (String)Constants.cs<"c",16575>();
      var10000[110] = (String)Constants.cs<"c",16576>();
      var10000[111] = (String)Constants.cs<"c",16577>();
      var10000[112] = (String)Constants.cs<"c",16578>();
      var10000[113] = (String)Constants.cs<"c",16579>();
      var10000[114] = (String)Constants.cs<"c",16580>();
      var10000[115] = (String)Constants.cs<"c",16581>();
      var10000[116] = (String)Constants.cs<"c",16582>();
      var10000[117] = (String)Constants.cs<"c",16583>();
      var10000[118] = (String)Constants.cs<"c",16584>();
      var10000[119] = (String)Constants.cs<"c",16585>();
      var10000[120] = (String)Constants.cs<"c",16586>();
      var10000[121] = (String)Constants.cs<"c",16587>();
      var10000[122] = (String)Constants.cs<"c",16588>();
      var10000[123] = (String)Constants.cs<"c",16589>();
      var10000[124] = (String)Constants.cs<"c",16590>();
      var10000[125] = (String)Constants.cs<"c",16591>();
      var10000[126] = (String)Constants.cs<"c",16592>();
      var10000[127] = (String)Constants.cs<"c",16593>();
      var10000[128] = (String)Constants.cs<"c",16594>();
      var10000[129] = (String)Constants.cs<"c",16595>();
      var10000[130] = (String)Constants.cs<"c",16596>();
      var10000[131] = (String)Constants.cs<"c",16597>();
      var10000[132] = (String)Constants.cs<"c",16598>();
      var10000[133] = (String)Constants.cs<"c",16599>();
      var10000[134] = (String)Constants.cs<"c",16600>();
      var10000[135] = (String)Constants.cs<"c",16601>();
      var10000[136] = (String)Constants.cs<"c",16602>();
      var10000[137] = (String)Constants.cs<"c",16603>();
      var10000[138] = (String)Constants.cs<"c",16604>();
      var10000[139] = (String)Constants.cs<"c",16605>();
      var10000[140] = (String)Constants.cs<"c",16606>();
      var10000[141] = (String)Constants.cs<"c",16607>();
      var10000[142] = (String)Constants.cs<"c",16608>();
      var10000[143] = (String)Constants.cs<"c",16609>();
      var10000[144] = (String)Constants.cs<"c",16610>();
      var10000[145] = (String)Constants.cs<"c",16611>();
      var10000[146] = (String)Constants.cs<"c",16612>();
      var10000[147] = (String)Constants.cs<"c",16613>();
      var10000[148] = (String)Constants.cs<"c",16614>();
      var10000[149] = (String)Constants.cs<"c",16615>();
      var10000[150] = (String)Constants.cs<"c",16616>();
      var10000[151] = (String)Constants.cs<"c",16617>();
      var10000[152] = (String)Constants.cs<"c",16618>();
      var10000[153] = (String)Constants.cs<"c",16619>();
      var10000[154] = (String)Constants.cs<"c",16620>();
      var10000[155] = (String)Constants.cs<"c",16621>();
      var10000[156] = (String)Constants.cs<"c",16622>();
      var10000[157] = (String)Constants.cs<"c",16623>();
      var10000[158] = (String)Constants.cs<"c",16624>();
      var10000[159] = (String)Constants.cs<"c",16625>();
      var10000[160] = (String)Constants.cs<"c",16626>();
      var10000[161] = (String)Constants.cs<"c",16627>();
      var10000[162] = (String)Constants.cs<"c",16628>();
      var10000[163] = (String)Constants.cs<"c",16629>();
      var10000[164] = (String)Constants.cs<"c",16630>();
      var10000[165] = (String)Constants.cs<"c",16631>();
      var10000[166] = (String)Constants.cs<"c",16632>();
      var10000[167] = (String)Constants.cs<"c",16633>();
      var10000[168] = (String)Constants.cs<"c",16634>();
      var10000[169] = (String)Constants.cs<"c",16635>();
      var10000[170] = (String)Constants.cs<"c",16636>();
      var10000[171] = (String)Constants.cs<"c",16637>();
      var10000[172] = (String)Constants.cs<"c",16638>();
      var10000[173] = (String)Constants.cs<"c",16639>();
      var10000[174] = (String)Constants.cs<"c",16640>();
      var10000[175] = (String)Constants.cs<"c",16641>();
      var10000[176] = (String)Constants.cs<"c",16642>();
      var10000[177] = (String)Constants.cs<"c",16643>();
      var10000[178] = (String)Constants.cs<"c",16644>();
      var10000[179] = (String)Constants.cs<"c",16645>();
      var10000[180] = (String)Constants.cs<"c",16646>();
      var10000[181] = (String)Constants.cs<"c",16647>();
      var10000[182] = (String)Constants.cs<"c",16648>();
      var10000[183] = (String)Constants.cs<"c",16649>();
      var10000[184] = (String)Constants.cs<"c",16650>();
      var10000[185] = (String)Constants.cs<"c",16651>();
      var10000[186] = (String)Constants.cs<"c",16652>();
      var10000[187] = (String)Constants.cs<"c",16653>();
      var10000[188] = (String)Constants.cs<"c",16654>();
      var10000[189] = (String)Constants.cs<"c",16655>();
      var10000[190] = (String)Constants.cs<"c",16656>();
      var10000[191] = (String)Constants.cs<"c",16657>();
      var10000[192] = (String)Constants.cs<"c",16658>();
      var10000[193] = (String)Constants.cs<"c",16659>();
      var10000[194] = (String)Constants.cs<"c",16660>();
      var10000[195] = (String)Constants.cs<"c",16661>();
      var10000[196] = (String)Constants.cs<"c",16662>();
      var10000[197] = (String)Constants.cs<"c",16663>();
      var10000[198] = (String)Constants.cs<"c",16664>();
      var10000[199] = (String)Constants.cs<"c",16665>();
      var10000[200] = (String)Constants.cs<"c",16666>();
      var10000[201] = (String)Constants.cs<"c",16667>();
      var10000[202] = (String)Constants.cs<"c",16668>();
      var10000[203] = (String)Constants.cs<"c",16669>();
      var10000[204] = (String)Constants.cs<"c",16670>();
      var10000[205] = (String)Constants.cs<"c",16671>();
      var10000[206] = (String)Constants.cs<"c",16672>();
      var10000[207] = (String)Constants.cs<"c",16673>();
      var10000[208] = (String)Constants.cs<"c",16674>();
      var10000[209] = (String)Constants.cs<"c",16675>();
      var10000[210] = (String)Constants.cs<"c",16676>();
      var10000[211] = (String)Constants.cs<"c",16677>();
      var10000[212] = (String)Constants.cs<"c",16678>();
      var10000[213] = (String)Constants.cs<"c",16679>();
      var10000[214] = (String)Constants.cs<"c",16680>();
      var10000[215] = (String)Constants.cs<"c",16681>();
      var10000[216] = (String)Constants.cs<"c",16682>();
      var10000[217] = (String)Constants.cs<"c",16683>();
      var10000[218] = (String)Constants.cs<"c",16684>();
      var10000[219] = (String)Constants.cs<"c",16685>();
      var10000[220] = (String)Constants.cs<"c",16686>();
      var10000[221] = (String)Constants.cs<"c",16687>();
      var10000[222] = (String)Constants.cs<"c",16688>();
      var10000[223] = (String)Constants.cs<"c",16689>();
      var10000[224] = (String)Constants.cs<"c",16690>();
      var10000[225] = (String)Constants.cs<"c",16691>();
      var10000[226] = (String)Constants.cs<"c",16692>();
      var10000[227] = (String)Constants.cs<"c",16693>();
      var10000[228] = (String)Constants.cs<"c",16694>();
      var10000[229] = (String)Constants.cs<"c",16695>();
      var10000[230] = (String)Constants.cs<"c",16696>();
      var10000[231] = (String)Constants.cs<"c",16697>();
      var10000[232] = (String)Constants.cs<"c",16698>();
      var10000[233] = (String)Constants.cs<"c",16699>();
      var10000[234] = (String)Constants.cs<"c",16700>();
      var10000[235] = (String)Constants.cs<"c",16701>();
      var10000[236] = (String)Constants.cs<"c",16702>();
      var10000[237] = (String)Constants.cs<"c",16703>();
      var10000[238] = (String)Constants.cs<"c",16704>();
      var10000[239] = (String)Constants.cs<"c",16705>();
      var10000[240] = (String)Constants.cs<"c",16706>();
      var10000[241] = (String)Constants.cs<"c",16707>();
      var10000[242] = (String)Constants.cs<"c",16708>();
      var10000[243] = (String)Constants.cs<"c",16709>();
      var10000[244] = (String)Constants.cs<"c",16710>();
      var10000[245] = (String)Constants.cs<"c",16711>();
      var10000[246] = (String)Constants.cs<"c",16712>();
      var10000[247] = (String)Constants.cs<"c",16713>();
      var10000[248] = (String)Constants.cs<"c",16714>();
      var10000[249] = (String)Constants.cs<"c",16715>();
      var10000[250] = (String)Constants.cs<"c",16716>();
      var10000[251] = (String)Constants.cs<"c",16717>();
      var10000[252] = (String)Constants.cs<"c",16718>();
      var10000[253] = (String)Constants.cs<"c",16719>();
      var10000[254] = (String)Constants.cs<"c",16720>();
      var10000[(int)Constants.ci<"c",3245>()] = (String)Constants.cs<"c",16721>();
      var10000[(int)Constants.ci<"c",3246>()] = (String)Constants.cs<"c",16722>();
      var10000[(int)Constants.ci<"c",3247>()] = (String)Constants.cs<"c",16723>();
      var10000[(int)Constants.ci<"c",3248>()] = (String)Constants.cs<"c",16724>();
      var10000[(int)Constants.ci<"c",3249>()] = (String)Constants.cs<"c",16725>();
      var10000[(int)Constants.ci<"c",3250>()] = (String)Constants.cs<"c",16726>();
      var10000[(int)Constants.ci<"c",3251>()] = (String)Constants.cs<"c",16727>();
      var10000[(int)Constants.ci<"c",3252>()] = (String)Constants.cs<"c",16728>();
      var10000[(int)Constants.ci<"c",3253>()] = (String)Constants.cs<"c",16729>();
      var10000[(int)Constants.ci<"c",3254>()] = (String)Constants.cs<"c",16730>();
      var10000[(int)Constants.ci<"c",3255>()] = (String)Constants.cs<"c",16731>();
      var10000[(int)Constants.ci<"c",3256>()] = (String)Constants.cs<"c",16732>();
      var10000[(int)Constants.ci<"c",3257>()] = (String)Constants.cs<"c",16733>();
      var10000[(int)Constants.ci<"c",3258>()] = (String)Constants.cs<"c",16734>();
      var10000[(int)Constants.ci<"c",3259>()] = (String)Constants.cs<"c",16735>();
      var10000[(int)Constants.ci<"c",3260>()] = (String)Constants.cs<"c",16736>();
      var10000[(int)Constants.ci<"c",3261>()] = (String)Constants.cs<"c",16737>();
      var10000[(int)Constants.ci<"c",3262>()] = (String)Constants.cs<"c",16738>();
      var10000[(int)Constants.ci<"c",3263>()] = (String)Constants.cs<"c",16739>();
      var10000[(int)Constants.ci<"c",3264>()] = (String)Constants.cs<"c",16740>();
      var10000[(int)Constants.ci<"c",3265>()] = (String)Constants.cs<"c",16741>();
      var10000[(int)Constants.ci<"c",3266>()] = (String)Constants.cs<"c",16742>();
      var10000[(int)Constants.ci<"c",3267>()] = (String)Constants.cs<"c",16743>();
      var10000[(int)Constants.ci<"c",3268>()] = (String)Constants.cs<"c",16744>();
      var10000[(int)Constants.ci<"c",3269>()] = (String)Constants.cs<"c",16745>();
      var10000[(int)Constants.ci<"c",3270>()] = (String)Constants.cs<"c",16746>();
      var10000[(int)Constants.ci<"c",3271>()] = (String)Constants.cs<"c",16747>();
      var10000[(int)Constants.ci<"c",3272>()] = (String)Constants.cs<"c",16748>();
      var10000[(int)Constants.ci<"c",3273>()] = (String)Constants.cs<"c",16749>();
      var10000[(int)Constants.ci<"c",3274>()] = (String)Constants.cs<"c",16750>();
      var10000[(int)Constants.ci<"c",3275>()] = (String)Constants.cs<"c",16751>();
      var10000[(int)Constants.ci<"c",3276>()] = (String)Constants.cs<"c",16752>();
      var10000[(int)Constants.ci<"c",3277>()] = (String)Constants.cs<"c",16753>();
      var10000[(int)Constants.ci<"c",3278>()] = (String)Constants.cs<"c",16754>();
      var10000[(int)Constants.ci<"c",3279>()] = (String)Constants.cs<"c",16755>();
      var10000[(int)Constants.ci<"c",3280>()] = (String)Constants.cs<"c",16756>();
      var10000[(int)Constants.ci<"c",3281>()] = (String)Constants.cs<"c",16757>();
      var10000[(int)Constants.ci<"c",3282>()] = (String)Constants.cs<"c",16758>();
      var10000[(int)Constants.ci<"c",3283>()] = (String)Constants.cs<"c",16759>();
      var10000[(int)Constants.ci<"c",3284>()] = (String)Constants.cs<"c",16760>();
      var10000[(int)Constants.ci<"c",3285>()] = (String)Constants.cs<"c",16761>();
      var10000[(int)Constants.ci<"c",3286>()] = (String)Constants.cs<"c",16762>();
      var10000[(int)Constants.ci<"c",3287>()] = (String)Constants.cs<"c",16763>();
      var10000[(int)Constants.ci<"c",3288>()] = (String)Constants.cs<"c",16764>();
      var10000[(int)Constants.ci<"c",3289>()] = (String)Constants.cs<"c",16765>();
      var10000[(int)Constants.ci<"c",3290>()] = (String)Constants.cs<"c",16766>();
      var10000[(int)Constants.ci<"c",3291>()] = (String)Constants.cs<"c",16767>();
      var10000[(int)Constants.ci<"c",3292>()] = (String)Constants.cs<"c",16768>();
      var10000[(int)Constants.ci<"c",3293>()] = (String)Constants.cs<"c",16769>();
      var10000[(int)Constants.ci<"c",3294>()] = (String)Constants.cs<"c",16770>();
      var10000[(int)Constants.ci<"c",3295>()] = (String)Constants.cs<"c",16771>();
      var10000[(int)Constants.ci<"c",3296>()] = (String)Constants.cs<"c",16772>();
      var10000[(int)Constants.ci<"c",3297>()] = (String)Constants.cs<"c",16773>();
      var10000[(int)Constants.ci<"c",3298>()] = (String)Constants.cs<"c",16774>();
      var10000[(int)Constants.ci<"c",3299>()] = (String)Constants.cs<"c",16775>();
      var10000[(int)Constants.ci<"c",3300>()] = (String)Constants.cs<"c",16776>();
      var10000[(int)Constants.ci<"c",3301>()] = (String)Constants.cs<"c",16777>();
      var10000[(int)Constants.ci<"c",3302>()] = (String)Constants.cs<"c",16778>();
      var10000[(int)Constants.ci<"c",3303>()] = (String)Constants.cs<"c",16779>();
      var10000[(int)Constants.ci<"c",3304>()] = (String)Constants.cs<"c",16780>();
      var10000[(int)Constants.ci<"c",3305>()] = (String)Constants.cs<"c",16781>();
      var10000[(int)Constants.ci<"c",3306>()] = (String)Constants.cs<"c",16782>();
      var10000[(int)Constants.ci<"c",3307>()] = (String)Constants.cs<"c",16783>();
      var10000[(int)Constants.ci<"c",3308>()] = (String)Constants.cs<"c",16784>();
      var10000[(int)Constants.ci<"c",3309>()] = (String)Constants.cs<"c",16785>();
      var10000[(int)Constants.ci<"c",3310>()] = (String)Constants.cs<"c",16786>();
      var10000[(int)Constants.ci<"c",3311>()] = (String)Constants.cs<"c",16787>();
      var10000[(int)Constants.ci<"c",3312>()] = (String)Constants.cs<"c",16788>();
      var10000[(int)Constants.ci<"c",3313>()] = (String)Constants.cs<"c",16789>();
      var10000[(int)Constants.ci<"c",3314>()] = (String)Constants.cs<"c",16790>();
      var10000[(int)Constants.ci<"c",3315>()] = (String)Constants.cs<"c",16791>();
      var10000[(int)Constants.ci<"c",3316>()] = (String)Constants.cs<"c",16792>();
      var10000[(int)Constants.ci<"c",3317>()] = (String)Constants.cs<"c",16793>();
      var10000[(int)Constants.ci<"c",3318>()] = (String)Constants.cs<"c",16794>();
      var10000[(int)Constants.ci<"c",3319>()] = (String)Constants.cs<"c",16795>();
      var10000[(int)Constants.ci<"c",3320>()] = (String)Constants.cs<"c",16796>();
      var10000[(int)Constants.ci<"c",3321>()] = (String)Constants.cs<"c",16797>();
      var10000[(int)Constants.ci<"c",3322>()] = (String)Constants.cs<"c",16798>();
      var10000[(int)Constants.ci<"c",3323>()] = (String)Constants.cs<"c",16799>();
      var10000[(int)Constants.ci<"c",3324>()] = (String)Constants.cs<"c",16800>();
      var10000[(int)Constants.ci<"c",3325>()] = (String)Constants.cs<"c",16801>();
      var10000[(int)Constants.ci<"c",3326>()] = (String)Constants.cs<"c",16802>();
      var10000[(int)Constants.ci<"c",3327>()] = (String)Constants.cs<"c",16803>();
      var10000[(int)Constants.ci<"c",3328>()] = (String)Constants.cs<"c",16804>();
      var10000[(int)Constants.ci<"c",3329>()] = (String)Constants.cs<"c",16805>();
      var10000[(int)Constants.ci<"c",3330>()] = (String)Constants.cs<"c",16806>();
      var10000[(int)Constants.ci<"c",3331>()] = (String)Constants.cs<"c",16807>();
      var10000[(int)Constants.ci<"c",3332>()] = (String)Constants.cs<"c",16808>();
      var10000[(int)Constants.ci<"c",3333>()] = (String)Constants.cs<"c",16809>();
      var10000[(int)Constants.ci<"c",3334>()] = (String)Constants.cs<"c",16810>();
      var10000[(int)Constants.ci<"c",3335>()] = (String)Constants.cs<"c",16811>();
      var10000[(int)Constants.ci<"c",3336>()] = (String)Constants.cs<"c",16812>();
      var10000[(int)Constants.ci<"c",3337>()] = (String)Constants.cs<"c",16813>();
      var10000[(int)Constants.ci<"c",3338>()] = (String)Constants.cs<"c",16814>();
      var10000[(int)Constants.ci<"c",3339>()] = (String)Constants.cs<"c",16815>();
      var10000[(int)Constants.ci<"c",3340>()] = (String)Constants.cs<"c",16816>();
      var10000[(int)Constants.ci<"c",3341>()] = (String)Constants.cs<"c",16817>();
      var10000[(int)Constants.ci<"c",3342>()] = (String)Constants.cs<"c",16818>();
      var10000[(int)Constants.ci<"c",3343>()] = (String)Constants.cs<"c",16819>();
      var10000[(int)Constants.ci<"c",3344>()] = (String)Constants.cs<"c",16820>();
      var10000[(int)Constants.ci<"c",3345>()] = (String)Constants.cs<"c",16821>();
      var10000[(int)Constants.ci<"c",3346>()] = (String)Constants.cs<"c",16822>();
      var10000[(int)Constants.ci<"c",3347>()] = (String)Constants.cs<"c",16823>();
      var10000[(int)Constants.ci<"c",3348>()] = (String)Constants.cs<"c",16824>();
      var10000[(int)Constants.ci<"c",3349>()] = (String)Constants.cs<"c",16825>();
      var10000[(int)Constants.ci<"c",3350>()] = (String)Constants.cs<"c",16826>();
      var10000[(int)Constants.ci<"c",3351>()] = (String)Constants.cs<"c",16827>();
      var10000[(int)Constants.ci<"c",3352>()] = (String)Constants.cs<"c",16828>();
      var10000[(int)Constants.ci<"c",3353>()] = (String)Constants.cs<"c",16829>();
      var10000[(int)Constants.ci<"c",3354>()] = (String)Constants.cs<"c",16830>();
      var10000[(int)Constants.ci<"c",3355>()] = (String)Constants.cs<"c",16831>();
      var10000[(int)Constants.ci<"c",3356>()] = (String)Constants.cs<"c",16832>();
      var10000[(int)Constants.ci<"c",3357>()] = (String)Constants.cs<"c",16833>();
      var10000[(int)Constants.ci<"c",3358>()] = (String)Constants.cs<"c",16834>();
      var10000[(int)Constants.ci<"c",3359>()] = (String)Constants.cs<"c",16835>();
      var10000[(int)Constants.ci<"c",3360>()] = (String)Constants.cs<"c",16836>();
      var10000[(int)Constants.ci<"c",3361>()] = (String)Constants.cs<"c",16837>();
      var10000[(int)Constants.ci<"c",3362>()] = (String)Constants.cs<"c",16838>();
      var10000[(int)Constants.ci<"c",3363>()] = (String)Constants.cs<"c",16839>();
      var10000[(int)Constants.ci<"c",3364>()] = (String)Constants.cs<"c",16840>();
      var10000[(int)Constants.ci<"c",3365>()] = (String)Constants.cs<"c",16841>();
      var10000[(int)Constants.ci<"c",3366>()] = (String)Constants.cs<"c",16842>();
      var10000[(int)Constants.ci<"c",3367>()] = (String)Constants.cs<"c",16843>();
      var10000[(int)Constants.ci<"c",3368>()] = (String)Constants.cs<"c",16844>();
      var10000[(int)Constants.ci<"c",3369>()] = (String)Constants.cs<"c",16845>();
      var10000[(int)Constants.ci<"c",3370>()] = (String)Constants.cs<"c",16846>();
      var10000[(int)Constants.ci<"c",3371>()] = (String)Constants.cs<"c",16847>();
      var10000[(int)Constants.ci<"c",3372>()] = (String)Constants.cs<"c",16848>();
      var10000[(int)Constants.ci<"c",3373>()] = (String)Constants.cs<"c",16849>();
      var10000[(int)Constants.ci<"c",3374>()] = (String)Constants.cs<"c",16850>();
      var10000[(int)Constants.ci<"c",3375>()] = (String)Constants.cs<"c",16851>();
      var10000[(int)Constants.ci<"c",3376>()] = (String)Constants.cs<"c",16852>();
      var10000[(int)Constants.ci<"c",3377>()] = (String)Constants.cs<"c",16853>();
      var10000[(int)Constants.ci<"c",3378>()] = (String)Constants.cs<"c",16854>();
      var10000[(int)Constants.ci<"c",3379>()] = (String)Constants.cs<"c",16855>();
      var10000[(int)Constants.ci<"c",3380>()] = (String)Constants.cs<"c",16856>();
      var10000[(int)Constants.ci<"c",3381>()] = (String)Constants.cs<"c",16857>();
      var10000[(int)Constants.ci<"c",3382>()] = (String)Constants.cs<"c",16858>();
      var10000[(int)Constants.ci<"c",3383>()] = (String)Constants.cs<"c",16859>();
      var10000[(int)Constants.ci<"c",3384>()] = (String)Constants.cs<"c",16860>();
      var10000[(int)Constants.ci<"c",3385>()] = (String)Constants.cs<"c",16861>();
      var10000[(int)Constants.ci<"c",3386>()] = (String)Constants.cs<"c",16862>();
      var10000[(int)Constants.ci<"c",3387>()] = (String)Constants.cs<"c",16863>();
      var10000[(int)Constants.ci<"c",3388>()] = (String)Constants.cs<"c",16864>();
      var10000[(int)Constants.ci<"c",3389>()] = (String)Constants.cs<"c",16865>();
      var10000[(int)Constants.ci<"c",3390>()] = (String)Constants.cs<"c",16866>();
      var10000[(int)Constants.ci<"c",3391>()] = (String)Constants.cs<"c",16867>();
      var10000[(int)Constants.ci<"c",3392>()] = (String)Constants.cs<"c",16868>();
      var10000[(int)Constants.ci<"c",3393>()] = (String)Constants.cs<"c",16869>();
      var10000[(int)Constants.ci<"c",3394>()] = (String)Constants.cs<"c",16870>();
      var10000[(int)Constants.ci<"c",3395>()] = (String)Constants.cs<"c",16871>();
      var10000[(int)Constants.ci<"c",3396>()] = (String)Constants.cs<"c",16872>();
      var10000[(int)Constants.ci<"c",3397>()] = (String)Constants.cs<"c",16873>();
      var10000[(int)Constants.ci<"c",3398>()] = (String)Constants.cs<"c",16874>();
      var10000[(int)Constants.ci<"c",3399>()] = (String)Constants.cs<"c",16875>();
      var10000[(int)Constants.ci<"c",3400>()] = (String)Constants.cs<"c",16876>();
      var10000[(int)Constants.ci<"c",3401>()] = (String)Constants.cs<"c",16877>();
      var10000[(int)Constants.ci<"c",3402>()] = (String)Constants.cs<"c",16878>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",16879>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",16880>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",29663>(), 0L);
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

   private static native Method d(Class var0, String var1, Class var2, int var3, Class[] var4);

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",16881>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",29664>(), 0L);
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
                     p[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",16882>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",16883>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",16884>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",29665>(), 0L);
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
         if (var8 != 237 && var8 != 241 && var8 != 213 && var8 != 'F') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",16885>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",16886>()))
            .append((String)Constants.cs<"c",16887>())
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static native Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4);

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
            (String)Constants.cs<"c",16888>() + (String)Constants.cs<"c",16889>() + var1 + (String)Constants.cs<"c",16890>() + var2.toString(), var5
         );
      }
   }
}
