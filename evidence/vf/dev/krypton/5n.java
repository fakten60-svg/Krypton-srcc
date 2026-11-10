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
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2596;
import net.minecraft.class_2622;
import net.minecraft.class_2672;

public class 5N extends 5u {
   private 4j 6;
   private 4j 1;
   private 4j 8;
   private final Map 2;
   private static final long b = dev.krypton.d.a(-8228286691959175123L, -4091243062199663291L, MethodHandles.lookup().lookupClass()).a(155791933611962L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long[] o;
   private static final Long[] p;
   private static final Map q;
   private static final Object[] t = new Object[134];
   private static final String[] u = new String[134];

   public _N/* $VF was: 5N*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",25879>()) & (long)Constants.cl<"c",25880>();
      super(var3);
      this.2 = new ConcurrentHashMap();
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   private static 2l _/* $VF was: 5*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 3
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/String
      // 011: astore 2
      // 012: dup
      // 013: bipush 2
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 1
      // 01c: pop
      // 01d: getstatic dev/krypton/5N.b J
      // 020: lload 3
      // 021: lxor
      // 022: lstore 3
      // 023: lload 3
      // 024: dup2
      // 025: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25881 ]
      // 028: lxor
      // 029: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25882 ]
      // 02c: land
      // 02d: lstore 5
      // 02f: pop2
      // 030: aload 2
      // 031: astore 8
      // 033: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 036: bipush -1
      // 037: istore 9
      // 039: astore 7
      // 03b: aload 8
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25883 ]
      // 040: lload 3
      // 041: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: aload 7
      // 048: ifnonnull 2e3
      // 04b: lookupswitch 662 9 -1719356277 390 -1632816003 207 -1296824813 451 -1149092108 146 -888596506 595 -314099657 85 -199249700 268 319164197 523 1374330859 329
      // 09c: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09f: athrow
      // 0a0: aload 8
      // 0a2: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2832 ]
      // 0a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25884 ]
      // 0a7: lload 3
      // 0a8: lxor
      // 0a9: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25885 ]
      // 0b1: lload 3
      // 0b2: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 7
      // 0b9: ifnonnull 2e3
      // 0bc: goto 0c3
      // 0bf: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c2: athrow
      // 0c3: ifeq 2e1
      // 0c6: goto 0cd
      // 0c9: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0cc: athrow
      // 0cd: bipush 0
      // 0ce: lload 3
      // 0cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25886 ]
      // 0d2: lcmp
      // 0d3: ifge 0f4
      // 0d6: istore 9
      // 0d8: aload 7
      // 0da: ifnull 2e1
      // 0dd: aload 8
      // 0df: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2833 ]
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25887 ]
      // 0e4: lload 3
      // 0e5: lxor
      // 0e6: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25888 ]
      // 0ee: lload 3
      // 0ef: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 7
      // 0f6: ifnonnull 2e3
      // 0f9: goto 100
      // 0fc: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ff: athrow
      // 100: ifeq 2e1
      // 103: goto 10a
      // 106: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 109: athrow
      // 10a: bipush 1
      // 10b: lload 3
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25889 ]
      // 10f: lcmp
      // 110: ifge 131
      // 113: istore 9
      // 115: aload 7
      // 117: ifnull 2e1
      // 11a: aload 8
      // 11c: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2834 ]
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25890 ]
      // 121: lload 3
      // 122: lxor
      // 123: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25891 ]
      // 12b: lload 3
      // 12c: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 7
      // 133: ifnonnull 2e3
      // 136: goto 13d
      // 139: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 13c: athrow
      // 13d: ifeq 2e1
      // 140: goto 147
      // 143: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 146: athrow
      // 147: bipush 2
      // 148: lload 3
      // 149: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25892 ]
      // 14c: lcmp
      // 14d: ifge 16e
      // 150: istore 9
      // 152: aload 7
      // 154: ifnull 2e1
      // 157: aload 8
      // 159: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2835 ]
      // 15b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25893 ]
      // 15e: lload 3
      // 15f: lxor
      // 160: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25894 ]
      // 168: lload 3
      // 169: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 7
      // 170: ifnonnull 2e3
      // 173: goto 17a
      // 176: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 179: athrow
      // 17a: ifeq 2e1
      // 17d: goto 184
      // 180: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 183: athrow
      // 184: bipush 3
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25895 ]
      // 188: lload 3
      // 189: lcmp
      // 18a: ifle 1ab
      // 18d: istore 9
      // 18f: aload 7
      // 191: ifnull 2e1
      // 194: aload 8
      // 196: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2836 ]
      // 198: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25896 ]
      // 19b: lload 3
      // 19c: lxor
      // 19d: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25897 ]
      // 1a5: lload 3
      // 1a6: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: aload 7
      // 1ad: ifnonnull 2e3
      // 1b0: goto 1b7
      // 1b3: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b6: athrow
      // 1b7: ifeq 2e1
      // 1ba: goto 1c1
      // 1bd: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c0: athrow
      // 1c1: bipush 4
      // 1c2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25898 ]
      // 1c5: lload 3
      // 1c6: lcmp
      // 1c7: ifle 1e8
      // 1ca: istore 9
      // 1cc: aload 7
      // 1ce: ifnull 2e1
      // 1d1: aload 8
      // 1d3: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2837 ]
      // 1d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25899 ]
      // 1d8: lload 3
      // 1d9: lxor
      // 1da: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25900 ]
      // 1e2: lload 3
      // 1e3: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: aload 7
      // 1ea: ifnonnull 2e3
      // 1ed: goto 1f4
      // 1f0: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f3: athrow
      // 1f4: ifeq 2e1
      // 1f7: goto 1fe
      // 1fa: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1fd: athrow
      // 1fe: bipush 5
      // 1ff: lload 3
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25901 ]
      // 203: lcmp
      // 204: ifgt 225
      // 207: istore 9
      // 209: aload 7
      // 20b: ifnull 2e1
      // 20e: aload 8
      // 210: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2838 ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25902 ]
      // 215: lload 3
      // 216: lxor
      // 217: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25903 ]
      // 21f: lload 3
      // 220: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: aload 7
      // 227: ifnonnull 2e3
      // 22a: goto 231
      // 22d: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 230: athrow
      // 231: ifeq 2e1
      // 234: goto 23b
      // 237: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 23a: athrow
      // 23b: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2839 ]
      // 23d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25904 ]
      // 240: lload 3
      // 241: lxor
      // 242: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: lload 3
      // 248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25905 ]
      // 24b: lcmp
      // 24c: ifgt 26d
      // 24f: istore 9
      // 251: aload 7
      // 253: ifnull 2e1
      // 256: aload 8
      // 258: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2840 ]
      // 25a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25906 ]
      // 25d: lload 3
      // 25e: lxor
      // 25f: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25907 ]
      // 267: lload 3
      // 268: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 7
      // 26f: ifnonnull 2e3
      // 272: goto 279
      // 275: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 278: athrow
      // 279: ifeq 2e1
      // 27c: goto 283
      // 27f: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 282: athrow
      // 283: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2841 ]
      // 285: lload 3
      // 286: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25908 ]
      // 289: lcmp
      // 28a: ifge 2b5
      // 28d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25909 ]
      // 290: lload 3
      // 291: lxor
      // 292: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 297: istore 9
      // 299: aload 7
      // 29b: ifnull 2e1
      // 29e: aload 8
      // 2a0: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2842 ]
      // 2a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25910 ]
      // 2a5: lload 3
      // 2a6: lxor
      // 2a7: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25911 ]
      // 2af: lload 3
      // 2b0: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: lload 3
      // 2b6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25912 ]
      // 2b9: lcmp
      // 2ba: ifge 2e3
      // 2bd: aload 7
      // 2bf: ifnonnull 2e3
      // 2c2: goto 2c9
      // 2c5: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c8: athrow
      // 2c9: ifeq 2e1
      // 2cc: goto 2d3
      // 2cf: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2d2: athrow
      // 2d3: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2843 ]
      // 2d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25913 ]
      // 2d8: lload 3
      // 2d9: lxor
      // 2da: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: istore 9
      // 2e1: iload 9
      // 2e3: tableswitch 451 0 8 49 91 129 167 216 255 307 359 411
      // 314: new dev/krypton/2l
      // 317: dup
      // 318: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2844 ]
      // 31a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25914 ]
      // 31d: lload 3
      // 31e: lxor
      // 31f: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2845 ]
      // 326: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25915 ]
      // 329: lload 3
      // 32a: lxor
      // 32b: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: bipush 0
      // 331: iload 1
      // 332: lload 5
      // 334: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 337: goto 4d7
      // 33a: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 33d: athrow
      // 33e: new dev/krypton/2l
      // 341: dup
      // 342: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2846 ]
      // 344: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25916 ]
      // 347: lload 3
      // 348: lxor
      // 349: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2847 ]
      // 350: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25917 ]
      // 353: lload 3
      // 354: lxor
      // 355: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: bipush 0
      // 35b: iload 1
      // 35c: lload 5
      // 35e: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 361: goto 4d7
      // 364: new dev/krypton/2l
      // 367: dup
      // 368: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2848 ]
      // 36a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25918 ]
      // 36d: lload 3
      // 36e: lxor
      // 36f: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: bipush 0
      // 375: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2849 ]
      // 377: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25919 ]
      // 37a: lload 3
      // 37b: lxor
      // 37c: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: iload 1
      // 382: lload 5
      // 384: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 387: goto 4d7
      // 38a: new dev/krypton/2l
      // 38d: dup
      // 38e: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2850 ]
      // 390: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25920 ]
      // 393: lload 3
      // 394: lxor
      // 395: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2851 ]
      // 39c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25921 ]
      // 39f: lload 3
      // 3a0: lxor
      // 3a1: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2852 ]
      // 3a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25922 ]
      // 3ab: lload 3
      // 3ac: lxor
      // 3ad: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: iload 1
      // 3b3: lload 5
      // 3b5: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 3b8: goto 4d7
      // 3bb: new dev/krypton/2l
      // 3be: dup
      // 3bf: ldc c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2853 ]
      // 3c1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25923 ]
      // 3c4: lload 3
      // 3c5: lxor
      // 3c6: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cb: bipush 0
      // 3cc: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2854 ]
      // 3cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25924 ]
      // 3d2: lload 3
      // 3d3: lxor
      // 3d4: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: iload 1
      // 3da: lload 5
      // 3dc: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 3df: goto 4d7
      // 3e2: new dev/krypton/2l
      // 3e5: dup
      // 3e6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2855 ]
      // 3e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25925 ]
      // 3ec: lload 3
      // 3ed: lxor
      // 3ee: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2856 ]
      // 3f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25926 ]
      // 3f9: lload 3
      // 3fa: lxor
      // 3fb: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2857 ]
      // 403: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25927 ]
      // 406: lload 3
      // 407: lxor
      // 408: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: iload 1
      // 40e: lload 5
      // 410: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 413: goto 4d7
      // 416: new dev/krypton/2l
      // 419: dup
      // 41a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2858 ]
      // 41d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25928 ]
      // 420: lload 3
      // 421: lxor
      // 422: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2859 ]
      // 42a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25929 ]
      // 42d: lload 3
      // 42e: lxor
      // 42f: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2860 ]
      // 437: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25930 ]
      // 43a: lload 3
      // 43b: lxor
      // 43c: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 441: iload 1
      // 442: lload 5
      // 444: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 447: goto 4d7
      // 44a: new dev/krypton/2l
      // 44d: dup
      // 44e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2861 ]
      // 451: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25931 ]
      // 454: lload 3
      // 455: lxor
      // 456: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2862 ]
      // 45e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25932 ]
      // 461: lload 3
      // 462: lxor
      // 463: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2863 ]
      // 46b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25933 ]
      // 46e: lload 3
      // 46f: lxor
      // 470: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: iload 1
      // 476: lload 5
      // 478: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 47b: goto 4d7
      // 47e: new dev/krypton/2l
      // 481: dup
      // 482: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2864 ]
      // 485: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25934 ]
      // 488: lload 3
      // 489: lxor
      // 48a: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2865 ]
      // 492: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25935 ]
      // 495: lload 3
      // 496: lxor
      // 497: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: bipush 0
      // 49d: iload 1
      // 49e: lload 5
      // 4a0: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 4a3: goto 4d7
      // 4a6: new dev/krypton/2l
      // 4a9: dup
      // 4aa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2866 ]
      // 4ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25936 ]
      // 4b0: lload 3
      // 4b1: lxor
      // 4b2: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2867 ]
      // 4ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25937 ]
      // 4bd: lload 3
      // 4be: lxor
      // 4bf: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2868 ]
      // 4c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25938 ]
      // 4ca: lload 3
      // 4cb: lxor
      // 4cc: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: iload 1
      // 4d2: lload 5
      // 4d4: invokespecial dev/krypton/2l.<init> (IIIIJ)V
      // 4d7: areturn
   }

   private static List _/* $VF was: 1*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 1
      // 003: aaload
      // 004: checkcast java/lang/Long
      // 007: invokevirtual java/lang/Long.longValue ()J
      // 00a: lstore 2
      // 00b: dup
      // 00c: bipush 0
      // 00d: aaload
      // 00e: checkcast java/lang/Class
      // 011: astore 1
      // 012: pop
      // 013: getstatic dev/krypton/5N.b J
      // 016: lload 2
      // 017: lxor
      // 018: lstore 2
      // 019: new java/util/ArrayList
      // 01c: dup
      // 01d: invokespecial java/util/ArrayList.<init> ()V
      // 020: astore 5
      // 022: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 025: aload 1
      // 026: astore 6
      // 028: astore 4
      // 02a: aload 6
      // 02c: ifnull 105
      // 02f: aload 6
      // 031: aload 4
      // 033: ifnonnull 04c
      // 036: ldc_w java/lang/Object
      // 039: if_acmpeq 105
      // 03c: goto 043
      // 03f: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 042: athrow
      // 043: aload 6
      // 045: goto 04c
      // 048: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04b: athrow
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25939 ]
      // 04f: lload 2
      // 050: invokedynamic Ð (Ljava/lang/Object;JJ)[Ljava/lang/reflect/Field; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 7
      // 057: aload 7
      // 059: arraylength
      // 05a: istore 8
      // 05c: bipush 0
      // 05d: istore 9
      // 05f: iload 9
      // 061: iload 8
      // 063: if_icmpge 0eb
      // 066: aload 7
      // 068: iload 9
      // 06a: aaload
      // 06b: astore 10
      // 06d: aload 4
      // 06f: lload 2
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25940 ]
      // 073: lcmp
      // 074: ifge 0e8
      // 077: ifnonnull 0e6
      // 07a: aload 10
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25941 ]
      // 07f: lload 2
      // 080: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: aload 4
      // 087: ifnonnull 05d
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25942 ]
      // 08d: lload 2
      // 08e: lcmp
      // 08f: ifle 061
      // 092: goto 099
      // 095: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 098: athrow
      // 099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25943 ]
      // 09c: lload 2
      // 09d: invokedynamic ô (IJJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25944 ]
      // 0a5: lload 2
      // 0a6: lcmp
      // 0a7: iflt 0b8
      // 0aa: ifne 0e3
      // 0ad: aload 10
      // 0af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25945 ]
      // 0b2: lload 2
      // 0b3: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: aload 4
      // 0ba: ifnonnull 0e2
      // 0bd: goto 0c4
      // 0c0: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c3: athrow
      // 0c4: ifne 0e3
      // 0c7: goto 0ce
      // 0ca: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0cd: athrow
      // 0ce: aload 5
      // 0d0: aload 10
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25946 ]
      // 0d5: lload 2
      // 0d6: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: goto 0e2
      // 0de: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e1: athrow
      // 0e2: pop
      // 0e3: iinc 9 1
      // 0e6: aload 4
      // 0e8: ifnull 05f
      // 0eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25947 ]
      // 0ee: lload 2
      // 0ef: lcmp
      // 0f0: iflt 05f
      // 0f3: aload 6
      // 0f5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25948 ]
      // 0f8: lload 2
      // 0f9: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: astore 6
      // 100: aload 4
      // 102: ifnull 02a
      // 105: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25949 ]
      // 108: lload 2
      // 109: lcmp
      // 10a: ifle 03c
      // 10d: aload 5
      // 10f: areturn
   }

   @Override
   public native void _/* $VF was: 3*/();

   @3T
   public void _/* $VF was: 6*/(71 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic dev/krypton/5N.b J
      // 003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25950 ]
      // 006: lxor
      // 007: lstore 2
      // 008: lload 2
      // 009: dup2
      // 00a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25951 ]
      // 00d: lxor
      // 00e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25952 ]
      // 011: land
      // 012: lstore 4
      // 014: dup2
      // 015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25953 ]
      // 018: lxor
      // 019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25954 ]
      // 01c: land
      // 01d: lstore 6
      // 01f: dup2
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25955 ]
      // 023: lxor
      // 024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25956 ]
      // 027: land
      // 028: lstore 8
      // 02a: dup2
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25957 ]
      // 02e: lxor
      // 02f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25958 ]
      // 032: land
      // 033: lstore 10
      // 035: pop2
      // 036: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 039: astore 12
      // 03b: aload 0
      // 03c: aload 12
      // 03e: ifnonnull 065
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25959 ]
      // 044: lload 2
      // 045: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25960 ]
      // 04d: lload 2
      // 04e: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ifnull 086
      // 056: goto 05d
      // 059: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 05c: athrow
      // 05d: aload 0
      // 05e: goto 065
      // 061: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 064: athrow
      // 065: aload 12
      // 067: ifnonnull 08c
      // 06a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25961 ]
      // 06d: lload 2
      // 06e: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25962 ]
      // 076: lload 2
      // 077: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ifeq 08b
      // 07f: goto 086
      // 082: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 085: athrow
      // 086: return
      // 087: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08a: athrow
      // 08b: aload 0
      // 08c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25963 ]
      // 08f: lload 2
      // 090: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25964 ]
      // 098: lload 2
      // 099: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25965 ]
      // 0a1: lload 2
      // 0a2: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: istore 13
      // 0a9: aload 0
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25966 ]
      // 0ad: lload 2
      // 0ae: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25967 ]
      // 0b6: lload 2
      // 0b7: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25968 ]
      // 0bf: lload 2
      // 0c0: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: bipush 4
      // 0c6: ishr
      // 0c7: istore 14
      // 0c9: aload 0
      // 0ca: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25969 ]
      // 0cd: lload 2
      // 0ce: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25970 ]
      // 0d6: lload 2
      // 0d7: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25971 ]
      // 0df: lload 2
      // 0e0: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: bipush 4
      // 0e6: ishr
      // 0e7: istore 15
      // 0e9: aload 0
      // 0ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25972 ]
      // 0ed: lload 2
      // 0ee: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25973 ]
      // 0f6: lload 2
      // 0f7: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25974 ]
      // 0ff: lload 2
      // 100: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: astore 16
      // 107: aload 16
      // 109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25975 ]
      // 10c: lload 2
      // 10d: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ifeq 3e2
      // 115: aload 16
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25976 ]
      // 11a: lload 2
      // 11b: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: checkcast java/util/Map$Entry
      // 123: astore 17
      // 125: aload 17
      // 127: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25977 ]
      // 12a: lload 2
      // 12b: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: checkcast net/minecraft/class_2338
      // 133: astore 18
      // 135: aload 18
      // 137: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25978 ]
      // 13a: lload 2
      // 13b: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: bipush 4
      // 141: ishr
      // 142: istore 19
      // 144: aload 18
      // 146: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25979 ]
      // 149: lload 2
      // 14a: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: bipush 4
      // 150: ishr
      // 151: istore 20
      // 153: iload 19
      // 155: iload 14
      // 157: isub
      // 158: aload 12
      // 15a: ifnonnull 180
      // 15d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25980 ]
      // 160: lload 2
      // 161: invokedynamic ô (IJJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: iload 13
      // 168: if_icmpgt 107
      // 16b: goto 172
      // 16e: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 171: athrow
      // 172: iload 20
      // 174: iload 15
      // 176: isub
      // 177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25981 ]
      // 17a: lload 2
      // 17b: invokedynamic ô (IJJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: iload 13
      // 182: if_icmple 18c
      // 185: goto 107
      // 188: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 18b: athrow
      // 18c: aload 17
      // 18e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25982 ]
      // 191: lload 2
      // 192: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: checkcast java/lang/String
      // 19a: lload 4
      // 19c: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2869 ]
      // 19f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25983 ]
      // 1a2: lload 2
      // 1a3: lxor
      // 1a4: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: bipush 3
      // 1aa: anewarray 325
      // 1ad: dup_x1
      // 1ae: swap
      // 1af: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1b2: bipush 2
      // 1b3: swap
      // 1b4: aastore
      // 1b5: dup_x2
      // 1b6: dup_x2
      // 1b7: pop
      // 1b8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1bb: bipush 1
      // 1bc: swap
      // 1bd: aastore
      // 1be: dup_x1
      // 1bf: swap
      // 1c0: bipush 0
      // 1c1: swap
      // 1c2: aastore
      // 1c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25984 ]
      // 1c6: lload 2
      // 1c7: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: astore 21
      // 1ce: aload 17
      // 1d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25985 ]
      // 1d3: lload 2
      // 1d4: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: checkcast java/lang/String
      // 1dc: lload 4
      // 1de: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2870 ]
      // 1e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25986 ]
      // 1e4: lload 2
      // 1e5: lxor
      // 1e6: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: bipush 3
      // 1ec: anewarray 325
      // 1ef: dup_x1
      // 1f0: swap
      // 1f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1f4: bipush 2
      // 1f5: swap
      // 1f6: aastore
      // 1f7: dup_x2
      // 1f8: dup_x2
      // 1f9: pop
      // 1fa: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fd: bipush 1
      // 1fe: swap
      // 1ff: aastore
      // 200: dup_x1
      // 201: swap
      // 202: bipush 0
      // 203: swap
      // 204: aastore
      // 205: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25987 ]
      // 208: lload 2
      // 209: invokedynamic ô (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: astore 22
      // 210: aload 1
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25988 ]
      // 214: lload 2
      // 215: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: aload 18
      // 21c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25989 ]
      // 21f: lload 2
      // 220: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: i2d
      // 226: aload 18
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25990 ]
      // 22b: lload 2
      // 22c: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: i2d
      // 232: aload 18
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25991 ]
      // 237: lload 2
      // 238: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: i2d
      // 23e: aload 18
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25992 ]
      // 243: lload 2
      // 244: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: bipush 1
      // 24a: iadd
      // 24b: i2d
      // 24c: aload 18
      // 24e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25993 ]
      // 251: lload 2
      // 252: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: bipush 1
      // 258: iadd
      // 259: i2d
      // 25a: aload 18
      // 25c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25994 ]
      // 25f: lload 2
      // 260: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: bipush 1
      // 266: iadd
      // 267: i2d
      // 268: aload 21
      // 26a: aload 21
      // 26c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25995 ]
      // 26f: lload 2
      // 270: invokedynamic Í (JJ)Ldev/krypton/1H; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: bipush 0
      // 276: lload 10
      // 278: bipush 11
      // 27a: anewarray 325
      // 27d: dup_x2
      // 27e: dup_x2
      // 27f: pop
      // 280: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 283: bipush 10
      // 285: swap
      // 286: aastore
      // 287: dup_x1
      // 288: swap
      // 289: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 28c: bipush 9
      // 28e: swap
      // 28f: aastore
      // 290: dup_x1
      // 291: swap
      // 292: bipush 8
      // 294: swap
      // 295: aastore
      // 296: dup_x1
      // 297: swap
      // 298: bipush 7
      // 29a: swap
      // 29b: aastore
      // 29c: dup_x1
      // 29d: swap
      // 29e: bipush 6
      // 2a0: swap
      // 2a1: aastore
      // 2a2: dup_x2
      // 2a3: dup_x2
      // 2a4: pop
      // 2a5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2a8: bipush 5
      // 2a9: swap
      // 2aa: aastore
      // 2ab: dup_x2
      // 2ac: dup_x2
      // 2ad: pop
      // 2ae: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2b1: bipush 4
      // 2b2: swap
      // 2b3: aastore
      // 2b4: dup_x2
      // 2b5: dup_x2
      // 2b6: pop
      // 2b7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ba: bipush 3
      // 2bb: swap
      // 2bc: aastore
      // 2bd: dup_x2
      // 2be: dup_x2
      // 2bf: pop
      // 2c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2c3: bipush 2
      // 2c4: swap
      // 2c5: aastore
      // 2c6: dup_x2
      // 2c7: dup_x2
      // 2c8: pop
      // 2c9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2cc: bipush 1
      // 2cd: swap
      // 2ce: aastore
      // 2cf: dup_x2
      // 2d0: dup_x2
      // 2d1: pop
      // 2d2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2d5: bipush 0
      // 2d6: swap
      // 2d7: aastore
      // 2d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25996 ]
      // 2db: lload 2
      // 2dc: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: aload 0
      // 2e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25997 ]
      // 2e5: lload 2
      // 2e6: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: lload 8
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25998 ]
      // 2f0: lload 2
      // 2f1: invokedynamic Ð (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ifeq 3dd
      // 2f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 25999 ]
      // 2fc: lload 2
      // 2fd: invokedynamic Í (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: ifnull 3dd
      // 305: goto 30c
      // 308: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 30b: athrow
      // 30c: aload 1
      // 30d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26000 ]
      // 310: lload 2
      // 311: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/9x; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26001 ]
      // 319: lload 2
      // 31a: invokedynamic Í (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26002 ]
      // 322: lload 2
      // 323: invokedynamic C (Ljava/lang/Object;JJ)D bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26003 ]
      // 32b: lload 2
      // 32c: invokedynamic Í (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26004 ]
      // 334: lload 2
      // 335: invokedynamic C (Ljava/lang/Object;JJ)D bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: lload 6
      // 33c: dup2_x2
      // 33d: pop2
      // 33e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26005 ]
      // 341: lload 2
      // 342: invokedynamic Í (JJ)Lnet/minecraft/class_243; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 347: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26006 ]
      // 34a: lload 2
      // 34b: invokedynamic C (Ljava/lang/Object;JJ)D bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: aload 18
      // 352: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26007 ]
      // 355: lload 2
      // 356: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: i2d
      // 35c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1980 ]
      // 35f: dadd
      // 360: aload 18
      // 362: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26008 ]
      // 365: lload 2
      // 366: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: i2d
      // 36c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1981 ]
      // 36f: dadd
      // 370: aload 18
      // 372: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26009 ]
      // 375: lload 2
      // 376: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: i2d
      // 37c: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1982 ]
      // 37f: dadd
      // 380: aload 22
      // 382: bipush 8
      // 384: anewarray 325
      // 387: dup_x1
      // 388: swap
      // 389: bipush 7
      // 38b: swap
      // 38c: aastore
      // 38d: dup_x2
      // 38e: dup_x2
      // 38f: pop
      // 390: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 393: bipush 6
      // 395: swap
      // 396: aastore
      // 397: dup_x2
      // 398: dup_x2
      // 399: pop
      // 39a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 39d: bipush 5
      // 39e: swap
      // 39f: aastore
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
      // 3bb: dup_x2
      // 3bc: dup_x2
      // 3bd: pop
      // 3be: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3c1: bipush 1
      // 3c2: swap
      // 3c3: aastore
      // 3c4: dup_x2
      // 3c5: dup_x2
      // 3c6: pop
      // 3c7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 3ca: bipush 0
      // 3cb: swap
      // 3cc: aastore
      // 3cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26010 ]
      // 3d0: lload 2
      // 3d1: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: goto 3dd
      // 3d9: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3dc: athrow
      // 3dd: aload 12
      // 3df: ifnull 107
      // 3e2: return
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @3T
   public void _/* $VF was: 4*/(2f var1) {
      long var2 = b ^ (long)Constants.cl<"c",26011>();
      long var4 = (var2 ^ (long)Constants.cl<"c",26012>()) & (long)Constants.cl<"c",26013>();
      long var6 = (var2 ^ (long)Constants.cl<"c",26014>()) & (long)Constants.cl<"c",26015>();
      String[] var8 = 7e.3();
      class_2596 var11 = g<"C">(var1, (long)Constants.cl<"c",26016>(), var2);

      class_2596 var10000;
      label45: {
         label50: {
            label51: {
               try {
                  if (var8 != null) {
                     break label50;
                  }

                  if (!(var11 instanceof class_2622)) {
                     break label51;
                  }
               } catch (2Q var15) {
                  throw a(var15);
               }

               class_2622 var9 = (class_2622)var11;

               try {
                  g<"Ð">(this, new Object[]{var9, var6}, (long)Constants.cl<"c",26017>(), var2);
                  if (var8 == null) {
                     return;
                  }
               } catch (2Q var13) {
                  throw a(var13);
               }
            }

            try {
               var10000 = g<"C">(var1, (long)Constants.cl<"c",26018>(), var2);
               if (var8 != null) {
                  break label45;
               }
            } catch (2Q var14) {
               throw a(var14);
            }

            var11 = var10000;
         }

         try {
            if (!(var11 instanceof class_2672)) {
               return;
            }

            var10000 = var11;
         } catch (2Q var12) {
            throw a(var12);
         }
      }

      class_2672 var10 = (class_2672)var10000;
      int var10002 = g<"Ð">(var10, (long)Constants.cl<"c",26019>(), var2);
      Object[] var10006 = new Object[]{null, null, null, g<"Ð">(var10, (long)Constants.cl<"c",26020>(), var2)};
      var10006[2] = var4;
      var10006[1] = var10002;
      var10006[0] = var10;
      g<"Ð">(this, var10006, (long)Constants.cl<"c",26021>(), var2);
   }

   private void _r/* $VF was: 8r*/(Object[] param1) {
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
      // 004: checkcast net/minecraft/class_2622
      // 007: astore 4
      // 009: dup
      // 00a: bipush 1
      // 00b: aaload
      // 00c: checkcast java/lang/Long
      // 00f: invokevirtual java/lang/Long.longValue ()J
      // 012: lstore 2
      // 013: pop
      // 014: getstatic dev/krypton/5N.b J
      // 017: lload 2
      // 018: lxor
      // 019: lstore 2
      // 01a: lload 2
      // 01b: dup2
      // 01c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26022 ]
      // 01f: lxor
      // 020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26023 ]
      // 023: land
      // 024: lstore 5
      // 026: dup2
      // 027: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26024 ]
      // 02a: lxor
      // 02b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26025 ]
      // 02e: land
      // 02f: lstore 7
      // 031: dup2
      // 032: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26026 ]
      // 035: lxor
      // 036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26027 ]
      // 039: land
      // 03a: lstore 9
      // 03c: pop2
      // 03d: aload 0
      // 03e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2871 ]
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26028 ]
      // 044: lload 2
      // 045: lxor
      // 046: invokedynamic b (IJ)J bsm=dev/krypton/5N.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: lload 5
      // 04d: bipush 2
      // 04e: anewarray 325
      // 051: dup_x2
      // 052: dup_x2
      // 053: pop
      // 054: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 057: bipush 1
      // 058: swap
      // 059: aastore
      // 05a: dup_x2
      // 05b: dup_x2
      // 05c: pop
      // 05d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 060: bipush 0
      // 061: swap
      // 062: aastore
      // 063: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26029 ]
      // 066: lload 2
      // 067: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: l2i
      // 06d: istore 12
      // 06f: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 072: aload 4
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26030 ]
      // 077: lload 2
      // 078: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: astore 13
      // 07f: astore 11
      // 081: aload 13
      // 083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26031 ]
      // 086: lload 2
      // 087: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: iload 12
      // 08e: if_icmplt 096
      // 091: return
      // 092: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 095: athrow
      // 096: aload 4
      // 098: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26032 ]
      // 09b: lload 2
      // 09c: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2591; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: astore 14
      // 0a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26033 ]
      // 0a6: lload 2
      // 0a7: invokedynamic Í (JJ)Lnet/minecraft/class_2378; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: aload 14
      // 0ae: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26034 ]
      // 0b1: lload 2
      // 0b2: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: astore 15
      // 0b9: aload 15
      // 0bb: aload 11
      // 0bd: ifnonnull 0cc
      // 0c0: ifnull 0d8
      // 0c3: goto 0ca
      // 0c6: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c9: athrow
      // 0ca: aload 15
      // 0cc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26035 ]
      // 0cf: lload 2
      // 0d0: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0e5
      // 0d8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2872 ]
      // 0db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26036 ]
      // 0de: lload 2
      // 0df: lxor
      // 0e0: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: astore 16
      // 0e7: aload 0
      // 0e8: aload 11
      // 0ea: ifnonnull 162
      // 0ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26037 ]
      // 0f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26038 ]
      // 0f3: lload 2
      // 0f4: lcmp
      // 0f5: ifle 14f
      // 0f8: lload 2
      // 0f9: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: lload 7
      // 100: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26039 ]
      // 103: lload 2
      // 104: invokedynamic Ð (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ifeq 14b
      // 10c: goto 113
      // 10f: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 112: athrow
      // 113: aload 0
      // 114: aload 11
      // 116: ifnonnull 162
      // 119: goto 120
      // 11c: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 11f: athrow
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26040 ]
      // 123: lload 2
      // 124: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26041 ]
      // 127: lcmp
      // 128: ifge 14f
      // 12b: lload 2
      // 12c: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 13
      // 133: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26042 ]
      // 136: lload 2
      // 137: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ifeq 14b
      // 13f: goto 146
      // 142: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 145: athrow
      // 146: return
      // 147: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 14a: athrow
      // 14b: aload 0
      // 14c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26043 ]
      // 14f: lload 2
      // 150: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 13
      // 157: aload 16
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26044 ]
      // 15c: lload 2
      // 15d: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: pop
      // 163: new java/lang/StringBuilder
      // 166: dup
      // 167: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2873 ]
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26045 ]
      // 16d: lload 2
      // 16e: lxor
      // 16f: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 177: aload 16
      // 179: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26046 ]
      // 17c: lload 2
      // 17d: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2874 ]
      // 185: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26047 ]
      // 188: lload 2
      // 189: lxor
      // 18a: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26048 ]
      // 192: lload 2
      // 193: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: aload 13
      // 19a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26049 ]
      // 19d: lload 2
      // 19e: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26050 ]
      // 1a6: lload 2
      // 1a7: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2875 ]
      // 1af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26051 ]
      // 1b2: lload 2
      // 1b3: lxor
      // 1b4: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26052 ]
      // 1bc: lload 2
      // 1bd: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: aload 13
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26053 ]
      // 1c7: lload 2
      // 1c8: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26054 ]
      // 1d0: lload 2
      // 1d1: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2876 ]
      // 1d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26055 ]
      // 1dc: lload 2
      // 1dd: lxor
      // 1de: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26056 ]
      // 1e6: lload 2
      // 1e7: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: aload 13
      // 1ee: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26057 ]
      // 1f1: lload 2
      // 1f2: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26058 ]
      // 1fa: lload 2
      // 1fb: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14996 ]
      // 203: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26059 ]
      // 206: lload 2
      // 207: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: astore 17
      // 20e: aload 0
      // 20f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26060 ]
      // 212: lload 2
      // 213: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: lload 7
      // 21a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26061 ]
      // 21d: lload 2
      // 21e: invokedynamic Ð (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ifeq 26f
      // 226: aload 4
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26062 ]
      // 22b: lload 2
      // 22c: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2487; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ifnull 26f
      // 234: goto 23b
      // 237: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 23a: athrow
      // 23b: aload 17
      // 23d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2877 ]
      // 240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26063 ]
      // 243: lload 2
      // 244: lxor
      // 245: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26064 ]
      // 24d: lload 2
      // 24e: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aload 4
      // 255: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26065 ]
      // 258: lload 2
      // 259: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_2487; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26066 ]
      // 261: lload 2
      // 262: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: pop
      // 268: goto 26f
      // 26b: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 26e: athrow
      // 26f: aload 17
      // 271: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26067 ]
      // 274: lload 2
      // 275: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: astore 18
      // 27c: aload 0
      // 27d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26068 ]
      // 280: lload 2
      // 281: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: aload 0
      // 287: lload 9
      // 289: aload 18
      // 28b: invokedynamic run (Ldev/krypton/5N;JLjava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/5N.9 (JLjava/lang/String;)V, ()V ]
      // 290: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26069 ]
      // 293: lload 2
      // 294: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: return
   }

   private void _h/* $VF was: 2h*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: dup
      // 002: bipush 0
      // 003: aaload
      // 004: checkcast net/minecraft/class_2672
      // 007: astore 2
      // 008: dup
      // 009: bipush 2
      // 00a: aaload
      // 00b: checkcast java/lang/Long
      // 00e: invokevirtual java/lang/Long.longValue ()J
      // 011: lstore 3
      // 012: dup
      // 013: bipush 3
      // 014: aaload
      // 015: checkcast java/lang/Integer
      // 018: invokevirtual java/lang/Integer.intValue ()I
      // 01b: istore 5
      // 01d: dup
      // 01e: bipush 1
      // 01f: aaload
      // 020: checkcast java/lang/Integer
      // 023: invokevirtual java/lang/Integer.intValue ()I
      // 026: istore 6
      // 028: pop
      // 029: getstatic dev/krypton/5N.b J
      // 02c: lload 3
      // 02d: lxor
      // 02e: lstore 3
      // 02f: lload 3
      // 030: dup2
      // 031: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26070 ]
      // 034: lxor
      // 035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26071 ]
      // 038: land
      // 039: lstore 7
      // 03b: dup2
      // 03c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26072 ]
      // 03f: lxor
      // 040: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26073 ]
      // 043: land
      // 044: lstore 9
      // 046: dup2
      // 047: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26074 ]
      // 04a: lxor
      // 04b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26075 ]
      // 04e: land
      // 04f: lstore 11
      // 051: pop2
      // 052: aconst_null
      // 053: astore 14
      // 055: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 058: aload 2
      // 059: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 05c: lload 7
      // 05e: bipush 2
      // 05f: anewarray 325
      // 062: dup_x2
      // 063: dup_x2
      // 064: pop
      // 065: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 068: bipush 1
      // 069: swap
      // 06a: aastore
      // 06b: dup_x1
      // 06c: swap
      // 06d: bipush 0
      // 06e: swap
      // 06f: aastore
      // 070: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26076 ]
      // 073: lload 3
      // 074: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26077 ]
      // 07c: lload 3
      // 07d: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: astore 15
      // 084: astore 13
      // 086: aload 15
      // 088: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26078 ]
      // 08b: lload 3
      // 08c: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ifeq 1dc
      // 094: aload 15
      // 096: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26079 ]
      // 099: lload 3
      // 09a: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: checkcast java/lang/reflect/Field
      // 0a2: astore 16
      // 0a4: aload 13
      // 0a6: lload 3
      // 0a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26080 ]
      // 0aa: lcmp
      // 0ab: ifge 0ea
      // 0ae: ifnonnull 0de
      // 0b1: aload 16
      // 0b3: goto 0ba
      // 0b6: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b9: athrow
      // 0ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26081 ]
      // 0bd: lload 3
      // 0be: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26082 ]
      // 0c6: lload 3
      // 0c7: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ifeq 0d2
      // 0cf: goto 086
      // 0d2: aload 16
      // 0d4: bipush 1
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26083 ]
      // 0d8: lload 3
      // 0d9: invokedynamic Ð (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 16
      // 0e0: aload 2
      // 0e1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26084 ]
      // 0e4: lload 3
      // 0e5: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: astore 17
      // 0ec: goto 0f4
      // 0ef: astore 18
      // 0f1: goto 086
      // 0f4: aload 17
      // 0f6: ifnonnull 100
      // 0f9: goto 086
      // 0fc: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ff: athrow
      // 100: bipush 0
      // 101: istore 18
      // 103: bipush 0
      // 104: istore 19
      // 106: aload 17
      // 108: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 10b: lload 7
      // 10d: bipush 2
      // 10e: anewarray 325
      // 111: dup_x2
      // 112: dup_x2
      // 113: pop
      // 114: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 117: bipush 1
      // 118: swap
      // 119: aastore
      // 11a: dup_x1
      // 11b: swap
      // 11c: bipush 0
      // 11d: swap
      // 11e: aastore
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26085 ]
      // 122: lload 3
      // 123: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26086 ]
      // 12b: lload 3
      // 12c: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: astore 20
      // 133: aload 20
      // 135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26087 ]
      // 138: lload 3
      // 139: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ifeq 1b4
      // 141: aload 20
      // 143: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26088 ]
      // 146: lload 3
      // 147: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: checkcast java/lang/reflect/Field
      // 14f: aload 13
      // 151: ifnonnull 0ba
      // 154: astore 21
      // 156: aload 21
      // 158: lload 3
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26089 ]
      // 15c: lcmp
      // 15d: ifgt 0a2
      // 160: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26090 ]
      // 163: lload 3
      // 164: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: lload 3
      // 16a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26091 ]
      // 16d: lcmp
      // 16e: ifge 189
      // 171: aload 13
      // 173: ifnonnull 189
      // 176: ldc_w [B
      // 179: if_acmpne 186
      // 17c: goto 183
      // 17f: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 182: athrow
      // 183: bipush 1
      // 184: istore 18
      // 186: ldc_w java/util/List
      // 189: aload 21
      // 18b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26092 ]
      // 18e: lload 3
      // 18f: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26093 ]
      // 197: lload 3
      // 198: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 13
      // 19f: ifnonnull 1ad
      // 1a2: ifeq 1af
      // 1a5: goto 1ac
      // 1a8: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1ab: athrow
      // 1ac: bipush 1
      // 1ad: istore 19
      // 1af: aload 13
      // 1b1: ifnull 133
      // 1b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26094 ]
      // 1b7: lload 3
      // 1b8: lcmp
      // 1b9: ifle 0d2
      // 1bc: iload 18
      // 1be: aload 13
      // 1c0: ifnonnull 1cf
      // 1c3: ifeq 1d9
      // 1c6: goto 1cd
      // 1c9: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1cc: athrow
      // 1cd: iload 19
      // 1cf: ifeq 1d9
      // 1d2: aload 17
      // 1d4: astore 14
      // 1d6: goto 1dc
      // 1d9: goto 086
      // 1dc: aload 14
      // 1de: ifnonnull 1e6
      // 1e1: return
      // 1e2: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1e5: athrow
      // 1e6: aconst_null
      // 1e7: astore 15
      // 1e9: aload 14
      // 1eb: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 1ee: lload 7
      // 1f0: bipush 2
      // 1f1: anewarray 325
      // 1f4: dup_x2
      // 1f5: dup_x2
      // 1f6: pop
      // 1f7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1fa: bipush 1
      // 1fb: swap
      // 1fc: aastore
      // 1fd: dup_x1
      // 1fe: swap
      // 1ff: bipush 0
      // 200: swap
      // 201: aastore
      // 202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26095 ]
      // 205: lload 3
      // 206: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26096 ]
      // 20e: lload 3
      // 20f: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: astore 16
      // 216: aload 16
      // 218: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26097 ]
      // 21b: lload 3
      // 21c: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ifeq 2b5
      // 224: aload 16
      // 226: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26098 ]
      // 229: lload 3
      // 22a: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: checkcast java/lang/reflect/Field
      // 232: astore 17
      // 234: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26099 ]
      // 237: lload 3
      // 238: lcmp
      // 239: ifle 2b5
      // 23c: aload 13
      // 23e: lload 3
      // 23f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26100 ]
      // 242: lcmp
      // 243: ifgt 24b
      // 246: ifnonnull 2e8
      // 249: aload 13
      // 24b: ifnonnull 2a3
      // 24e: goto 255
      // 251: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 254: athrow
      // 255: ldc_w java/util/List
      // 258: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26101 ]
      // 25b: lload 3
      // 25c: lcmp
      // 25d: ifle 29e
      // 260: aload 17
      // 262: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26102 ]
      // 265: lload 3
      // 266: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26103 ]
      // 26e: lload 3
      // 26f: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: ifne 285
      // 277: goto 27e
      // 27a: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 27d: athrow
      // 27e: goto 216
      // 281: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 284: athrow
      // 285: aload 17
      // 287: bipush 1
      // 288: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26104 ]
      // 28b: lload 3
      // 28c: invokedynamic Ð (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: aload 17
      // 293: aload 14
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26105 ]
      // 298: lload 3
      // 299: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: checkcast java/util/List
      // 2a1: astore 15
      // 2a3: goto 2b5
      // 2a6: astore 18
      // 2a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26106 ]
      // 2ab: lload 3
      // 2ac: lcmp
      // 2ad: iflt 2b5
      // 2b0: aload 13
      // 2b2: ifnull 216
      // 2b5: aload 15
      // 2b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26107 ]
      // 2ba: lload 3
      // 2bb: lcmp
      // 2bc: iflt 2d0
      // 2bf: aload 13
      // 2c1: ifnonnull 2d0
      // 2c4: ifnull 2e8
      // 2c7: goto 2ce
      // 2ca: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2cd: athrow
      // 2ce: aload 15
      // 2d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26108 ]
      // 2d3: lload 3
      // 2d4: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: aload 13
      // 2db: ifnonnull 319
      // 2de: ifeq 2e9
      // 2e1: goto 2e8
      // 2e4: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2e7: athrow
      // 2e8: return
      // 2e9: aload 0
      // 2ea: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2878 ]
      // 2ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26109 ]
      // 2f0: lload 3
      // 2f1: lxor
      // 2f2: invokedynamic b (IJ)J bsm=dev/krypton/5N.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: lload 9
      // 2f9: bipush 2
      // 2fa: anewarray 325
      // 2fd: dup_x2
      // 2fe: dup_x2
      // 2ff: pop
      // 300: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 303: bipush 1
      // 304: swap
      // 305: aastore
      // 306: dup_x2
      // 307: dup_x2
      // 308: pop
      // 309: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 30c: bipush 0
      // 30d: swap
      // 30e: aastore
      // 30f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26110 ]
      // 312: lload 3
      // 313: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)J bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: l2i
      // 319: istore 16
      // 31b: aload 15
      // 31d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26111 ]
      // 320: lload 3
      // 321: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: astore 17
      // 328: aload 17
      // 32a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26112 ]
      // 32d: lload 3
      // 32e: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 333: ifeq 386
      // 336: aload 17
      // 338: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26113 ]
      // 33b: lload 3
      // 33c: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: astore 18
      // 343: aload 13
      // 345: aload 0
      // 346: aload 18
      // 348: iload 6
      // 34a: iload 5
      // 34c: lload 11
      // 34e: iload 16
      // 350: bipush 5
      // 351: anewarray 325
      // 354: dup_x1
      // 355: swap
      // 356: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 359: bipush 4
      // 35a: swap
      // 35b: aastore
      // 35c: dup_x2
      // 35d: dup_x2
      // 35e: pop
      // 35f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 362: bipush 3
      // 363: swap
      // 364: aastore
      // 365: dup_x1
      // 366: swap
      // 367: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 36a: bipush 2
      // 36b: swap
      // 36c: aastore
      // 36d: dup_x1
      // 36e: swap
      // 36f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 372: bipush 1
      // 373: swap
      // 374: aastore
      // 375: dup_x1
      // 376: swap
      // 377: bipush 0
      // 378: swap
      // 379: aastore
      // 37a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26114 ]
      // 37d: lload 3
      // 37e: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: ifnull 328
      // 386: return
   }

   private void _O/* $VF was: 1O*/(Object[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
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
      // 00d: bipush 2
      // 00e: aaload
      // 00f: checkcast java/lang/Integer
      // 012: invokevirtual java/lang/Integer.intValue ()I
      // 015: istore 5
      // 017: dup
      // 018: bipush 0
      // 019: aaload
      // 01a: astore 6
      // 01c: dup
      // 01d: bipush 4
      // 01e: aaload
      // 01f: checkcast java/lang/Integer
      // 022: invokevirtual java/lang/Integer.intValue ()I
      // 025: istore 7
      // 027: dup
      // 028: bipush 3
      // 029: aaload
      // 02a: checkcast java/lang/Long
      // 02d: invokevirtual java/lang/Long.longValue ()J
      // 030: lstore 2
      // 031: pop
      // 032: getstatic dev/krypton/5N.b J
      // 035: lload 2
      // 036: lxor
      // 037: lstore 2
      // 038: lload 2
      // 039: dup2
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26115 ]
      // 03d: lxor
      // 03e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26116 ]
      // 041: land
      // 042: lstore 8
      // 044: dup2
      // 045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26117 ]
      // 048: lxor
      // 049: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26118 ]
      // 04c: land
      // 04d: lstore 10
      // 04f: dup2
      // 050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26119 ]
      // 053: lxor
      // 054: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26120 ]
      // 057: land
      // 058: lstore 12
      // 05a: pop2
      // 05b: new java/util/ArrayList
      // 05e: dup
      // 05f: bipush 2
      // 060: invokespecial java/util/ArrayList.<init> (I)V
      // 063: astore 15
      // 065: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 068: aconst_null
      // 069: astore 16
      // 06b: astore 14
      // 06d: aconst_null
      // 06e: astore 17
      // 070: aload 6
      // 072: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 075: lload 8
      // 077: bipush 2
      // 078: anewarray 325
      // 07b: dup_x2
      // 07c: dup_x2
      // 07d: pop
      // 07e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 081: bipush 1
      // 082: swap
      // 083: aastore
      // 084: dup_x1
      // 085: swap
      // 086: bipush 0
      // 087: swap
      // 088: aastore
      // 089: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26121 ]
      // 08c: lload 2
      // 08d: invokedynamic ô (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26122 ]
      // 095: lload 2
      // 096: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: astore 18
      // 09d: aload 18
      // 09f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26123 ]
      // 0a2: lload 2
      // 0a3: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ifeq 1d1
      // 0ab: aload 18
      // 0ad: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26124 ]
      // 0b0: lload 2
      // 0b1: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: checkcast java/lang/reflect/Field
      // 0b9: astore 19
      // 0bb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26125 ]
      // 0be: lload 2
      // 0bf: lcmp
      // 0c0: ifle 0d4
      // 0c3: aload 19
      // 0c5: aload 14
      // 0c7: ifnonnull 205
      // 0ca: bipush 1
      // 0cb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26126 ]
      // 0ce: lload 2
      // 0cf: invokedynamic Ð (Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: goto 0e6
      // 0d7: astore 20
      // 0d9: lload 2
      // 0da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26127 ]
      // 0dd: lcmp
      // 0de: ifgt 0e6
      // 0e1: aload 14
      // 0e3: ifnull 09d
      // 0e6: aload 19
      // 0e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26128 ]
      // 0eb: lload 2
      // 0ec: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26129 ]
      // 0f4: lload 2
      // 0f5: lcmp
      // 0f6: ifle 149
      // 0f9: aload 14
      // 0fb: ifnonnull 149
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26130 ]
      // 101: lload 2
      // 102: invokedynamic Í (JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: if_acmpne 13f
      // 10a: goto 111
      // 10d: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 110: athrow
      // 111: aload 15
      // 113: aload 19
      // 115: aload 6
      // 117: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26131 ]
      // 11a: lload 2
      // 11b: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26132 ]
      // 123: lload 2
      // 124: invokedynamic ô (IJJ)Ljava/lang/Integer; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26133 ]
      // 12c: lload 2
      // 12d: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: pop
      // 133: aload 14
      // 135: ifnull 1c7
      // 138: goto 13f
      // 13b: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 13e: athrow
      // 13f: ldc_w net/minecraft/class_2591
      // 142: goto 149
      // 145: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 148: athrow
      // 149: aload 14
      // 14b: ifnonnull 19f
      // 14e: aload 19
      // 150: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26134 ]
      // 153: lload 2
      // 154: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26135 ]
      // 15c: lload 2
      // 15d: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ifeq 18b
      // 165: goto 16c
      // 168: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 16b: athrow
      // 16c: aload 19
      // 16e: aload 6
      // 170: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26136 ]
      // 173: lload 2
      // 174: lcmp
      // 175: ifle 18f
      // 178: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26137 ]
      // 17b: lload 2
      // 17c: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: checkcast net/minecraft/class_2591
      // 184: astore 16
      // 186: aload 14
      // 188: ifnull 1c7
      // 18b: aload 19
      // 18d: aload 6
      // 18f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26138 ]
      // 192: lload 2
      // 193: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: goto 19f
      // 19b: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 19e: athrow
      // 19f: astore 21
      // 1a1: aload 21
      // 1a3: aload 14
      // 1a5: ifnonnull 1be
      // 1a8: instanceof net/minecraft/class_2487
      // 1ab: ifeq 1c7
      // 1ae: goto 1b5
      // 1b1: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b4: athrow
      // 1b5: aload 21
      // 1b7: goto 1be
      // 1ba: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1bd: athrow
      // 1be: checkcast net/minecraft/class_2487
      // 1c1: astore 20
      // 1c3: aload 20
      // 1c5: astore 17
      // 1c7: goto 1cc
      // 1ca: astore 20
      // 1cc: aload 14
      // 1ce: ifnull 09d
      // 1d1: aload 15
      // 1d3: lload 2
      // 1d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26139 ]
      // 1d7: lcmp
      // 1d8: ifge 0b6
      // 1db: aload 14
      // 1dd: ifnonnull 205
      // 1e0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26140 ]
      // 1e3: lload 2
      // 1e4: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: bipush 2
      // 1ea: if_icmpge 1f9
      // 1ed: goto 1f4
      // 1f0: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f3: athrow
      // 1f4: return
      // 1f5: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1f8: athrow
      // 1f9: aload 15
      // 1fb: bipush 0
      // 1fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26141 ]
      // 1ff: lload 2
      // 200: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: checkcast java/lang/Integer
      // 208: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26142 ]
      // 20b: lload 2
      // 20c: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: istore 18
      // 213: aload 15
      // 215: bipush 1
      // 216: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26143 ]
      // 219: lload 2
      // 21a: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: checkcast java/lang/Integer
      // 222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26144 ]
      // 225: lload 2
      // 226: invokedynamic Ð (Ljava/lang/Object;JJ)I bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: istore 19
      // 22d: iload 19
      // 22f: aload 14
      // 231: ifnonnull 270
      // 234: iload 7
      // 236: lload 2
      // 237: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26145 ]
      // 23a: lcmp
      // 23b: ifgt 26f
      // 23e: if_icmplt 24d
      // 241: goto 248
      // 244: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 247: athrow
      // 248: return
      // 249: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 24c: athrow
      // 24d: iload 4
      // 24f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2879 ]
      // 252: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26146 ]
      // 255: lload 2
      // 256: lxor
      // 257: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: imul
      // 25d: iload 18
      // 25f: bipush 4
      // 260: ishr
      // 261: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2880 ]
      // 264: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26147 ]
      // 267: lload 2
      // 268: lxor
      // 269: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: iand
      // 26f: iadd
      // 270: istore 20
      // 272: iload 5
      // 274: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2881 ]
      // 277: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26148 ]
      // 27a: lload 2
      // 27b: lxor
      // 27c: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: imul
      // 282: iload 18
      // 284: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2882 ]
      // 287: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26149 ]
      // 28a: lload 2
      // 28b: lxor
      // 28c: invokedynamic n (IJ)I bsm=dev/krypton/5N.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: iand
      // 292: iadd
      // 293: istore 21
      // 295: new net/minecraft/class_2338
      // 298: dup
      // 299: iload 20
      // 29b: iload 19
      // 29d: iload 21
      // 29f: invokespecial net/minecraft/class_2338.<init> (III)V
      // 2a2: astore 22
      // 2a4: aload 16
      // 2a6: ifnull 2c4
      // 2a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26150 ]
      // 2ac: lload 2
      // 2ad: invokedynamic Í (JJ)Lnet/minecraft/class_2378; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b2: aload 16
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26151 ]
      // 2b7: lload 2
      // 2b8: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: goto 2c5
      // 2c0: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c3: athrow
      // 2c4: aconst_null
      // 2c5: astore 23
      // 2c7: aload 23
      // 2c9: aload 14
      // 2cb: ifnonnull 2da
      // 2ce: ifnull 2e6
      // 2d1: goto 2d8
      // 2d4: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2d7: athrow
      // 2d8: aload 23
      // 2da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26152 ]
      // 2dd: lload 2
      // 2de: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: goto 2f3
      // 2e6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2883 ]
      // 2e9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26153 ]
      // 2ec: lload 2
      // 2ed: lxor
      // 2ee: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: astore 24
      // 2f5: aload 14
      // 2f7: ifnonnull 371
      // 2fa: aload 0
      // 2fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26154 ]
      // 2fe: lload 2
      // 2ff: lcmp
      // 300: ifle 35a
      // 303: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26155 ]
      // 306: lload 2
      // 307: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30c: lload 10
      // 30e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26156 ]
      // 311: lload 2
      // 312: invokedynamic Ð (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: ifeq 359
      // 31a: goto 321
      // 31d: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 320: athrow
      // 321: aload 0
      // 322: aload 14
      // 324: ifnonnull 370
      // 327: goto 32e
      // 32a: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 32d: athrow
      // 32e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26157 ]
      // 331: lload 2
      // 332: lload 2
      // 333: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26158 ]
      // 336: lcmp
      // 337: ifgt 35e
      // 33a: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: aload 22
      // 341: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26159 ]
      // 344: lload 2
      // 345: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: ifeq 359
      // 34d: goto 354
      // 350: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 353: athrow
      // 354: return
      // 355: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 358: athrow
      // 359: aload 0
      // 35a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26160 ]
      // 35d: lload 2
      // 35e: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: aload 22
      // 365: aload 24
      // 367: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26161 ]
      // 36a: lload 2
      // 36b: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: pop
      // 371: new java/lang/StringBuilder
      // 374: dup
      // 375: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2884 ]
      // 378: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26162 ]
      // 37b: lload 2
      // 37c: lxor
      // 37d: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 385: aload 24
      // 387: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26163 ]
      // 38a: lload 2
      // 38b: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2885 ]
      // 393: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26164 ]
      // 396: lload 2
      // 397: lxor
      // 398: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26165 ]
      // 3a0: lload 2
      // 3a1: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: iload 20
      // 3a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26166 ]
      // 3ab: lload 2
      // 3ac: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2886 ]
      // 3b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26167 ]
      // 3b7: lload 2
      // 3b8: lxor
      // 3b9: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26168 ]
      // 3c1: lload 2
      // 3c2: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: iload 19
      // 3c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26169 ]
      // 3cc: lload 2
      // 3cd: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2887 ]
      // 3d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26170 ]
      // 3d8: lload 2
      // 3d9: lxor
      // 3da: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26171 ]
      // 3e2: lload 2
      // 3e3: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e8: iload 21
      // 3ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26172 ]
      // 3ed: lload 2
      // 3ee: invokedynamic Ð (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 14997 ]
      // 3f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26173 ]
      // 3f9: lload 2
      // 3fa: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: astore 25
      // 401: aload 0
      // 402: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26174 ]
      // 405: lload 2
      // 406: invokedynamic C (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: lload 10
      // 40d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26175 ]
      // 410: lload 2
      // 411: invokedynamic Ð (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: ifeq 450
      // 419: aload 17
      // 41b: ifnull 450
      // 41e: goto 425
      // 421: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 424: athrow
      // 425: aload 25
      // 427: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 2888 ]
      // 42a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26176 ]
      // 42d: lload 2
      // 42e: lxor
      // 42f: invokedynamic x (IJ)Ljava/lang/String; bsm=dev/krypton/5N.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26177 ]
      // 437: lload 2
      // 438: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: aload 17
      // 43f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26178 ]
      // 442: lload 2
      // 443: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: pop
      // 449: goto 450
      // 44c: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 44f: athrow
      // 450: aload 25
      // 452: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26179 ]
      // 455: lload 2
      // 456: invokedynamic Ð (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: astore 26
      // 45d: aload 0
      // 45e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26180 ]
      // 461: lload 2
      // 462: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: aload 0
      // 468: aload 26
      // 46a: lload 12
      // 46c: invokedynamic run (Ldev/krypton/5N;Ljava/lang/String;J)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, dev/krypton/5N.8 (Ljava/lang/String;J)V, ()V ]
      // 471: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26181 ]
      // 474: lload 2
      // 475: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: return
   }

   private void _/* $VF was: 8*/(String param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5N.b J
      // 03: lload 2
      // 04: lxor
      // 05: lstore 2
      // 06: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09: astore 4
      // 0b: aload 0
      // 0c: aload 4
      // 0e: ifnonnull 35
      // 11: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26182 ]
      // 14: lload 2
      // 15: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26183 ]
      // 1d: lload 2
      // 1e: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifnull 5b
      // 26: goto 2d
      // 29: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c: athrow
      // 2d: aload 0
      // 2e: goto 35
      // 31: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 34: athrow
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26184 ]
      // 38: lload 2
      // 39: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26185 ]
      // 41: lload 2
      // 42: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 1
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26186 ]
      // 4b: lload 2
      // 4c: invokedynamic ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: bipush 0
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26187 ]
      // 55: lload 2
      // 56: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: return
   }

   private void _/* $VF was: 9*/(long param1, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/5N.b J
      // 03: lload 1
      // 04: lxor
      // 05: lstore 1
      // 06: invokestatic dev/krypton/7e.3 ()[Ljava/lang/String;
      // 09: astore 4
      // 0b: aload 0
      // 0c: aload 4
      // 0e: ifnonnull 35
      // 11: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26188 ]
      // 14: lload 1
      // 15: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26189 ]
      // 1d: lload 1
      // 1e: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ifnull 5b
      // 26: goto 2d
      // 29: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c: athrow
      // 2d: aload 0
      // 2e: goto 35
      // 31: invokestatic dev/krypton/5N.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 34: athrow
      // 35: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26190 ]
      // 38: lload 1
      // 39: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26191 ]
      // 41: lload 1
      // 42: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 3
      // 48: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26192 ]
      // 4b: lload 1
      // 4c: invokedynamic ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: bipush 0
      // 52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 26193 ]
      // 55: lload 1
      // 56: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=dev/krypton/5N.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: return
   }

   static {
      a.b804821ee8d998c32.a.init(5N.class, 209);
      b();
      long var22 = b ^ 124073562945360L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)(var22 << var25 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[19];
      int var29 = 0;
      String var28 = "\u0013\u0085æ^IÞÝÎaë«öõd3a\neßXô.,#\u0087MQÇZÈ·û\u0088s¥½ ÓÁ;\u0010PÁ\u0004\u0013Ï\u0002-î\u001e¾#2l=ó¶\u0010ÑÆ\u0096@CTLn\u0010ZÆ7o \u0015ý\u0010ÿ~Â!zÃ&\u009f\u000fÏ;\u0081\f\u001cùË\u0010\u000b/\rÃ\u0091\u0004>\u008cn`Mß\u00ad\u0091]j(!Xæ´9èd\u0099?ÙNÑÿ\u00ad\u0001\u0085 Ä\n\u0019]\u008c×E\u0087T6eú\u0095\u008eGÛbH\u000exì9e(v¸µÍ9$)ÔºI\u009c\u009f¢\"ÏD\u0017R\u000fªWñódzDc¢!\u009cê[\u009d+ÝWÐ\t\u008c\u0088\u0010¶\u0088ÂË\u0016\u009d\u001e/-Ì\u009b\u0089\r\\«\u00918*Ù7¡?\u0088|\u0080\u0002\u008d\u0082ë\u0005Å@¢ö,)oM\u0011`ùÿ1\u008c».\u0096èj(Þn!\u000fPo\tp\rQ\u0014\u0014p\u0013ÇE\u0017\u0012ÉÄSéã\u0010\u0080\u007f@\u0007\u0006ô\f\u0093\u0092Æù¤O®\u0005Þ Ä«\u0089\u0003Ë¼&\u0081-\u008e\u0087ëùÛW\u0002Ú\u0098Tóµ\u0091Ö\"#'\u008c\u0083û8ú\u001c(\u0086½ù-*ú}*w\u009b:?¾\u0014C1È\u0093R<#e\u009c§r\u0016ïºccb\u0091\u0012÷7¸êÔÁ¹\u0010\b\u0096\u0000ªB¹xBÛÀ\u0003\u0095)ß.y\u0010N7¼\u009bsÃ*9-³\u0098ôÊ÷xJ(\u001d\u000fÔ\rG¹º\u0016gì$Z1x£\u008bá\u0083\u0089ØØ£\u0097ò\u008a7÷¥ñªÌ,¹-ë³á#ò( A\u0002ÚfUh\u0090À\n¼\u009e\u009bç\u0018\tFÕ& rm¯Ðá#\u007fz[\u009c\u009cÞ\u0091 Þ\u001aÐÁ\u009f4AêÞqÞ\u0083E*\u009aH\u0010Õ\u0094ñ÷¥\u009a¡Èwæ×±§p<";
      int var30 = "\u0013\u0085æ^IÞÝÎaë«öõd3a\neßXô.,#\u0087MQÇZÈ·û\u0088s¥½ ÓÁ;\u0010PÁ\u0004\u0013Ï\u0002-î\u001e¾#2l=ó¶\u0010ÑÆ\u0096@CTLn\u0010ZÆ7o \u0015ý\u0010ÿ~Â!zÃ&\u009f\u000fÏ;\u0081\f\u001cùË\u0010\u000b/\rÃ\u0091\u0004>\u008cn`Mß\u00ad\u0091]j(!Xæ´9èd\u0099?ÙNÑÿ\u00ad\u0001\u0085 Ä\n\u0019]\u008c×E\u0087T6eú\u0095\u008eGÛbH\u000exì9e(v¸µÍ9$)ÔºI\u009c\u009f¢\"ÏD\u0017R\u000fªWñódzDc¢!\u009cê[\u009d+ÝWÐ\t\u008c\u0088\u0010¶\u0088ÂË\u0016\u009d\u001e/-Ì\u009b\u0089\r\\«\u00918*Ù7¡?\u0088|\u0080\u0002\u008d\u0082ë\u0005Å@¢ö,)oM\u0011`ùÿ1\u008c».\u0096èj(Þn!\u000fPo\tp\rQ\u0014\u0014p\u0013ÇE\u0017\u0012ÉÄSéã\u0010\u0080\u007f@\u0007\u0006ô\f\u0093\u0092Æù¤O®\u0005Þ Ä«\u0089\u0003Ë¼&\u0081-\u008e\u0087ëùÛW\u0002Ú\u0098Tóµ\u0091Ö\"#'\u008c\u0083û8ú\u001c(\u0086½ù-*ú}*w\u009b:?¾\u0014C1È\u0093R<#e\u009c§r\u0016ïºccb\u0091\u0012÷7¸êÔÁ¹\u0010\b\u0096\u0000ªB¹xBÛÀ\u0003\u0095)ß.y\u0010N7¼\u009bsÃ*9-³\u0098ôÊ÷xJ(\u001d\u000fÔ\rG¹º\u0016gì$Z1x£\u008bá\u0083\u0089ØØ£\u0097ò\u008a7÷¥ñªÌ,¹-ë³á#ò( A\u0002ÚfUh\u0090À\n¼\u009e\u009bç\u0018\tFÕ& rm¯Ðá#\u007fz[\u009c\u009cÞ\u0091 Þ\u001aÐÁ\u009f4AêÞqÞ\u0083E*\u009aH\u0010Õ\u0094ñ÷¥\u009a¡Èwæ×±§p<"
         .length();
      char var27 = '(';
      int var35 = -1;

      label72:
      while (true) {
         String var36 = var28.substring(++var35, var35 + var27);
         int var10001 = -1;

         while (true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = a(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     c = var31;
                     d = new String[19];
                     k = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var22 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[30];
                     int var14 = 0;
                     String var15 = "@\u0099\u009b+\u009e6\u0099ÕºÅ\u0091\u0013\u0099m\"¿'0\f4¹I\u0094\u008b\rc°;iY\u008dÙÎ\u0012à[Zëj\u0010\"N¸0oA\u009c\u0081®ì\u009a\u000e;!qhÔ¸ª\u008c\u0093Ò\u008aT\u001fv\u0098Hý¼9«ñüs\u009e2\u0086¯E9à\u0095<C»\u008er\u00924ÁARB,¬\\éññ\u0082zðE0\u0086u¦\u000b\u00adrï\u0006\u0005/\u008dís¿$\u0016\u008b\r7ö¾\u0081\u0007Áì£\u008bü$Þñß\u009f\u0012ú°.ë1gÀ§ÀNµNÆä\u0001P\u0015à?\u0089»î*\t\\1Ø25AøKß&{¡F<î¯\u008e\u0001éÍ¸´×\u008fb&*±\u0003\u0001j\u0082\u0090H\u0000ÓÉ,wåtß\u0013ÿ\u000fà\u008cpq\u0091Ñ¾ÿÌ\u0010^RÊ\u0083\u0095g";
                     int var16 = "@\u0099\u009b+\u009e6\u0099ÕºÅ\u0091\u0013\u0099m\"¿'0\f4¹I\u0094\u008b\rc°;iY\u008dÙÎ\u0012à[Zëj\u0010\"N¸0oA\u009c\u0081®ì\u009a\u000e;!qhÔ¸ª\u008c\u0093Ò\u008aT\u001fv\u0098Hý¼9«ñüs\u009e2\u0086¯E9à\u0095<C»\u008er\u00924ÁARB,¬\\éññ\u0082zðE0\u0086u¦\u000b\u00adrï\u0006\u0005/\u008dís¿$\u0016\u008b\r7ö¾\u0081\u0007Áì£\u008bü$Þñß\u009f\u0012ú°.ë1gÀ§ÀNµNÆä\u0001P\u0015à?\u0089»î*\t\\1Ø25AøKß&{¡F<î¯\u008e\u0001éÍ¸´×\u008fb&*±\u0003\u0001j\u0082\u0090H\u0000ÓÉ,wåtß\u0013ÿ\u000fà\u008cpq\u0091Ñ¾ÿÌ\u0010^RÊ\u0083\u0095g"
                        .length();
                     byte var13 = 0;

                     label54:
                     while (true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var54 = (var18[0] & 255L) << 56
                           | (var18[1] & 255L) << 48
                           | (var18[2] & 255L) << 40
                           | (var18[3] & 255L) << 32
                           | (var18[4] & 255L) << 24
                           | (var18[5] & 255L) << 16
                           | (var18[6] & 255L) << 8
                           | var18[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var19 = var54;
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
                           long var62 = (var21[0] & 255L) << 56
                              | (var21[1] & 255L) << 48
                              | (var21[2] & 255L) << 40
                              | (var21[3] & 255L) << 32
                              | (var21[4] & 255L) << 24
                              | (var21[5] & 255L) << 16
                              | (var21[6] & 255L) << 8
                              | var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    i = var17;
                                    j = new Integer[30];
                                    q = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var22 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var22 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "h\u0003æ<6\u0089`\u00985uNýi\u0005\u009du";
                                    int var5 = "h\u0003æ<6\u0089`\u00985uNýi\u0005\u009du".length();
                                    byte var2 = 0;

                                    do {
                                       int var47 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var47, var2).getBytes("ISO-8859-1");
                                       var47 = var3++;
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
                                       var62 = (var10[0] & 255L) << 56
                                          | (var10[1] & 255L) << 48
                                          | (var10[2] & 255L) << 40
                                          | (var10[3] & 255L) << 32
                                          | (var10[4] & 255L) << 24
                                          | (var10[5] & 255L) << 16
                                          | (var10[6] & 255L) << 8
                                          | var10[7] & 255L;
                                       byte var61 = -1;
                                       var6[var47] = var62;
                                    } while (var2 < var5);

                                    o = var6;
                                    p = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "(d.áÇ\u001b.Fhz×1)å#X";
                                 var16 = "(d.áÇ\u001b.Fhz×1)å#X".length();
                                 var13 = 0;
                           }

                           byte var46 = var13;
                           var13 += 8;
                           var18 = var15.substring(var46, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var54 = (var18[0] & 255L) << 56
                              | (var18[1] & 255L) << 48
                              | (var18[2] & 255L) << 40
                              | (var18[3] & 255L) << 32
                              | (var18[4] & 255L) << 24
                              | (var18[5] & 255L) << 16
                              | (var18[6] & 255L) << 8
                              | var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "?\u0012\u008f:û Ç5\u000e©8îÃ\u0090Ê\u0095\u0018ë\u0006\u0088`Ñm\u0001(í5sh~hµ\u0080\n#¿úÁ\u0006¦ºÛ\u0086¾õì©\r^8ÕU\u0097P\u0014+ÿ\u001eF}8\u001f\u0007Hr";
                  var30 = "?\u0012\u008f:û Ç5\u000e©8îÃ\u0090Ê\u0095\u0018ë\u0006\u0088`Ñm\u0001(í5sh~hµ\u0080\n#¿úÁ\u0006¦ºÛ\u0086¾õì©\r^8ÕU\u0097P\u0014+ÿ\u001eF}8\u001f\u0007Hr"
                     .length();
                  var27 = 24;
                  var35 = -1;
            }

            var36 = var28.substring(++var35, var35 + var27);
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
         if ((var5 = (int)Constants.ci<"c",2889>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26194>()) ^ (int)Constants.ci<"c",2890>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",14998>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",14999>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",15000>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",15001>());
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
            (String)Constants.cs<"c",15002>() + (String)Constants.cs<"c",15003>() + var1 + (String)Constants.cs<"c",15004>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26195>()) ^ (int)Constants.ci<"c",2891>();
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
                  Cipher.getInstance((String)Constants.cs<"c",15005>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15006>()),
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
            throw new RuntimeException((String)Constants.cs<"c",15007>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2892>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2893>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2894>()) << 8
            | var10[7] & (int)Constants.ci<"c",2895>();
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
            (String)Constants.cs<"c",15008>() + (String)Constants.cs<"c",15009>() + var1 + (String)Constants.cs<"c",15010>() + var2.toString(), var5
         );
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",26196>()) ^ (int)Constants.ci<"c",2896>();
      if (p[var3] == null) {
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
         long var5 = o[var3];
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
         Object[] var9 = (Object[])q.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",15011>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",15012>()),
                  new IvParameterSpec(new byte[8])
               };
               q.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",15013>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",26197>()) << 56
            | (var10[1] & (long)Constants.cl<"c",26198>()) << 48
            | (var10[2] & (long)Constants.cl<"c",26199>()) << 40
            | (var10[3] & (long)Constants.cl<"c",26200>()) << 32
            | (var10[4] & (long)Constants.cl<"c",26201>()) << 24
            | (var10[5] & (long)Constants.cl<"c",26202>()) << 16
            | (var10[6] & (long)Constants.cl<"c",26203>()) << 8
            | var10[7] & (long)Constants.cl<"c",26204>();
         p[var3] = var15;
      }

      return p[var3];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = e(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException(
            (String)Constants.cs<"c",15014>() + (String)Constants.cs<"c",15015>() + var1 + (String)Constants.cs<"c",15016>() + var2.toString(), var5
         );
      }
   }

   private static native int e(long var0, long var2);

   private static void b() {
      Object[] var10000 = t;
      t[0] = (String)Constants.cs<"c",15017>();
      var10000[1] = (String)Constants.cs<"c",15018>();
      var10000[2] = (String)Constants.cs<"c",15019>();
      var10000[3] = (String)Constants.cs<"c",15020>();
      var10000[4] = (String)Constants.cs<"c",15021>();
      var10000[5] = (String)Constants.cs<"c",15022>();
      var10000[6] = boolean.class;
      u[6] = (String)Constants.cs<"c",15023>();
      var10000[7] = void.class;
      u[7] = (String)Constants.cs<"c",15024>();
      var10000[8] = int.class;
      u[8] = (String)Constants.cs<"c",15025>();
      var10000[9] = (String)Constants.cs<"c",15026>();
      var10000[10] = (String)Constants.cs<"c",15027>();
      var10000[11] = (String)Constants.cs<"c",15028>();
      var10000[12] = (String)Constants.cs<"c",15029>();
      var10000[13] = double.class;
      u[13] = (String)Constants.cs<"c",15030>();
      var10000[14] = (String)Constants.cs<"c",15031>();
      var10000[15] = (String)Constants.cs<"c",15032>();
      var10000[16] = (String)Constants.cs<"c",15033>();
      var10000[17] = (String)Constants.cs<"c",15034>();
      var10000[18] = (String)Constants.cs<"c",15035>();
      var10000[19] = (String)Constants.cs<"c",15036>();
      var10000[20] = (String)Constants.cs<"c",15037>();
      var10000[21] = (String)Constants.cs<"c",15038>();
      var10000[22] = (String)Constants.cs<"c",15039>();
      var10000[23] = (String)Constants.cs<"c",15040>();
      var10000[24] = (String)Constants.cs<"c",15041>();
      var10000[25] = long.class;
      u[25] = (String)Constants.cs<"c",15042>();
      var10000[26] = (String)Constants.cs<"c",15043>();
      var10000[27] = (String)Constants.cs<"c",15044>();
      var10000[28] = (String)Constants.cs<"c",15045>();
      var10000[29] = (String)Constants.cs<"c",15046>();
      var10000[30] = (String)Constants.cs<"c",15047>();
      var10000[31] = (String)Constants.cs<"c",15048>();
      var10000[32] = (String)Constants.cs<"c",15049>();
      var10000[33] = (String)Constants.cs<"c",15050>();
      var10000[34] = (String)Constants.cs<"c",15051>();
      var10000[35] = (String)Constants.cs<"c",15052>();
      var10000[36] = (String)Constants.cs<"c",15053>();
      var10000[37] = (String)Constants.cs<"c",15054>();
      var10000[38] = (String)Constants.cs<"c",15055>();
      var10000[39] = (String)Constants.cs<"c",15056>();
      var10000[40] = (String)Constants.cs<"c",15057>();
      var10000[41] = (String)Constants.cs<"c",15058>();
      var10000[42] = (String)Constants.cs<"c",15059>();
      var10000[43] = (String)Constants.cs<"c",15060>();
      var10000[44] = (String)Constants.cs<"c",15061>();
      var10000[45] = (String)Constants.cs<"c",15062>();
      var10000[46] = (String)Constants.cs<"c",15063>();
      var10000[47] = (String)Constants.cs<"c",15064>();
      var10000[48] = (String)Constants.cs<"c",15065>();
      var10000[49] = (String)Constants.cs<"c",15066>();
      var10000[50] = (String)Constants.cs<"c",15067>();
      var10000[51] = (String)Constants.cs<"c",15068>();
      var10000[52] = (String)Constants.cs<"c",15069>();
      var10000[53] = (String)Constants.cs<"c",15070>();
      var10000[54] = (String)Constants.cs<"c",15071>();
      var10000[55] = (String)Constants.cs<"c",15072>();
      var10000[56] = (String)Constants.cs<"c",15073>();
      var10000[57] = (String)Constants.cs<"c",15074>();
      var10000[58] = (String)Constants.cs<"c",15075>();
      var10000[59] = (String)Constants.cs<"c",15076>();
      var10000[60] = (String)Constants.cs<"c",15077>();
      var10000[61] = (String)Constants.cs<"c",15078>();
      var10000[62] = (String)Constants.cs<"c",15079>();
      var10000[63] = (String)Constants.cs<"c",15080>();
      var10000[64] = (String)Constants.cs<"c",15081>();
      var10000[65] = (String)Constants.cs<"c",15082>();
      var10000[66] = (String)Constants.cs<"c",15083>();
      var10000[67] = (String)Constants.cs<"c",15084>();
      var10000[68] = (String)Constants.cs<"c",15085>();
      var10000[69] = (String)Constants.cs<"c",15086>();
      var10000[70] = (String)Constants.cs<"c",15087>();
      var10000[71] = (String)Constants.cs<"c",15088>();
      var10000[72] = (String)Constants.cs<"c",15089>();
      var10000[73] = (String)Constants.cs<"c",15090>();
      var10000[74] = (String)Constants.cs<"c",15091>();
      var10000[75] = (String)Constants.cs<"c",15092>();
      var10000[76] = (String)Constants.cs<"c",15093>();
      var10000[77] = (String)Constants.cs<"c",15094>();
      var10000[78] = (String)Constants.cs<"c",15095>();
      var10000[79] = (String)Constants.cs<"c",15096>();
      var10000[80] = (String)Constants.cs<"c",15097>();
      var10000[81] = (String)Constants.cs<"c",15098>();
      var10000[82] = (String)Constants.cs<"c",15099>();
      var10000[83] = (String)Constants.cs<"c",15100>();
      var10000[84] = (String)Constants.cs<"c",15101>();
      var10000[85] = (String)Constants.cs<"c",15102>();
      var10000[86] = (String)Constants.cs<"c",15103>();
      var10000[87] = (String)Constants.cs<"c",15104>();
      var10000[88] = (String)Constants.cs<"c",15105>();
      var10000[89] = (String)Constants.cs<"c",15106>();
      var10000[90] = (String)Constants.cs<"c",15107>();
      var10000[91] = (String)Constants.cs<"c",15108>();
      var10000[92] = (String)Constants.cs<"c",15109>();
      var10000[93] = (String)Constants.cs<"c",15110>();
      var10000[94] = (String)Constants.cs<"c",15111>();
      var10000[95] = (String)Constants.cs<"c",15112>();
      var10000[96] = (String)Constants.cs<"c",15113>();
      var10000[97] = (String)Constants.cs<"c",15114>();
      var10000[98] = (String)Constants.cs<"c",15115>();
      var10000[99] = (String)Constants.cs<"c",15116>();
      var10000[100] = (String)Constants.cs<"c",15117>();
      var10000[101] = (String)Constants.cs<"c",15118>();
      var10000[102] = (String)Constants.cs<"c",15119>();
      var10000[103] = (String)Constants.cs<"c",15120>();
      var10000[104] = (String)Constants.cs<"c",15121>();
      var10000[105] = (String)Constants.cs<"c",15122>();
      var10000[106] = (String)Constants.cs<"c",15123>();
      var10000[107] = (String)Constants.cs<"c",15124>();
      var10000[108] = (String)Constants.cs<"c",15125>();
      var10000[109] = (String)Constants.cs<"c",15126>();
      var10000[110] = (String)Constants.cs<"c",15127>();
      var10000[111] = (String)Constants.cs<"c",15128>();
      var10000[112] = (String)Constants.cs<"c",15129>();
      var10000[113] = (String)Constants.cs<"c",15130>();
      var10000[114] = (String)Constants.cs<"c",15131>();
      var10000[115] = (String)Constants.cs<"c",15132>();
      var10000[116] = (String)Constants.cs<"c",15133>();
      var10000[117] = (String)Constants.cs<"c",15134>();
      var10000[118] = (String)Constants.cs<"c",15135>();
      var10000[119] = (String)Constants.cs<"c",15136>();
      var10000[120] = (String)Constants.cs<"c",15137>();
      var10000[121] = (String)Constants.cs<"c",15138>();
      var10000[122] = (String)Constants.cs<"c",15139>();
      var10000[123] = (String)Constants.cs<"c",15140>();
      var10000[124] = (String)Constants.cs<"c",15141>();
      var10000[125] = (String)Constants.cs<"c",15142>();
      var10000[126] = (String)Constants.cs<"c",15143>();
      var10000[127] = (String)Constants.cs<"c",15144>();
      var10000[128] = (String)Constants.cs<"c",15145>();
      var10000[129] = (String)Constants.cs<"c",15146>();
      var10000[130] = (String)Constants.cs<"c",15147>();
      var10000[131] = (String)Constants.cs<"c",15148>();
      var10000[132] = (String)Constants.cs<"c",15149>();
      var10000[133] = (String)Constants.cs<"c",15150>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            t[var4] = var5;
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

   private static native Field d(Class var0, String var1, Class var2);

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     t[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",15151>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",15152>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",26205>(), 0L);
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",15153>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26206>(), 0L);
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
                     t[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",15154>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",15155>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",15156>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",26207>(), 0L);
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
         if (var8 != 'C' && var8 != 'I' && var8 != 205 && var8 != 252) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 244) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
            .append((String)Constants.cs<"c",15157>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",15158>()))
            .append((String)Constants.cs<"c",15159>())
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",15160>() + (String)Constants.cs<"c",15161>() + var1 + (String)Constants.cs<"c",15162>() + var2.toString(), var5
         );
      }
   }
}
