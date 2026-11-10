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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5321;

public class 6h extends 5u {
   private static final 2l 8E;
   private static final 2l 88;
   private static final 2l 8Z;
   private static final 2l 8H;
   private 4T 5;
   private 4T 8v;
   private static final long 6;
   private 4j 8J;
   private 4j 8M;
   private 4j 8D;
   private 4d 8m;
   private class_1657 8j;
   private long 1;
   private double 2;
   private final List 4;
   private class_1657 8u;
   private long 8L;
   private double 8I;
   private double 8O;
   private String 0;
   private int 8B;
   private String 8_;
   private int 9;
   private String 8C;
   private int 85;
   private String 8q;
   private int 8X;
   private final 4O 8d;
   private final 4O 8;
   private final 4O 3;
   private static final long b = dev.krypton.d.a(-8441401854806293857L, 8606616057698021793L, MethodHandles.lookup().lookupClass()).a(79801633114848L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final long[] o;
   private static final Long[] p;
   private static final Map q;
   private static final Object[] t = new Object[229];
   private static final String[] u = new String[229];

   public _h/* $VF was: 6h*/(long var1) {
      var1 = b ^ var1;
      long var3 = (var1 ^ (long)Constants.cl<"c",38956>()) & (long)Constants.cl<"c",38957>();
      long var10001 = (var1 ^ (long)Constants.cl<"c",38958>()) & (long)Constants.cl<"c",38959>();
      int var5 = (int)(var10001 >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      super(var3);
      this.4 = new ArrayList();
      g<"ß">(this, e<"j">((int)Constants.ci<"c",4724>(), (long)Constants.cl<"c",38960>() ^ var1), (long)Constants.cl<"c",38961>(), var1);
      g<"ß">(this, (double)Constants.cd<"c",2284>(), (long)Constants.cl<"c",38962>(), var1);
      g<"ß">(this, (double)Constants.cd<"c",2285>(), (long)Constants.cl<"c",38963>(), var1);
      g<"ß">(this, (String)Constants.cs<"c",23171>(), (long)Constants.cl<"c",38964>(), var1);
      g<"ß">(this, c<"g">((int)Constants.ci<"c",4725>(), (long)Constants.cl<"c",38965>() ^ var1), (long)Constants.cl<"c",38966>(), var1);
      g<"ß">(this, (String)Constants.cs<"c",23172>(), (long)Constants.cl<"c",38967>(), var1);
      g<"ß">(this, c<"g">((int)Constants.ci<"c",4726>(), (long)Constants.cl<"c",38968>() ^ var1), (long)Constants.cl<"c",38969>(), var1);
      g<"ß">(this, (String)Constants.cs<"c",23173>(), (long)Constants.cl<"c",38970>(), var1);
      g<"ß">(this, c<"g">((int)Constants.ci<"c",4727>(), (long)Constants.cl<"c",38971>() ^ var1), (long)Constants.cl<"c",38972>(), var1);
      g<"ß">(this, (String)Constants.cs<"c",23174>(), (long)Constants.cl<"c",38973>(), var1);
      g<"ß">(this, c<"g">((int)Constants.ci<"c",4728>(), (long)Constants.cl<"c",38974>() ^ var1), (long)Constants.cl<"c",38975>(), var1);
      this.8d = new 4O((short)var5, (char)var6, var7);
      this.8 = new 4O((short)var5, (char)var6, var7);
      this.3 = new 4O((short)var5, (char)var6, var7);
   }

   @Override
   public native void _/* $VF was: 0*/(Object[] var1);

   @Override
   public native void _/* $VF was: 3*/();

   private void _t/* $VF was: 6t*/(Object[] param1) {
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
      // 0e: checkcast net/minecraft/class_1657
      // 11: astore 2
      // 12: pop
      // 13: getstatic dev/krypton/6h.b J
      // 16: lload 3
      // 17: lxor
      // 18: lstore 3
      // 19: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 1c: astore 5
      // 1e: aload 0
      // 1f: aload 5
      // 21: ifnonnull 60
      // 24: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38976 ]
      // 27: lload 3
      // 28: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: aload 2
      // 2e: if_acmpeq 5f
      // 31: goto 38
      // 34: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: aload 0
      // 39: aload 2
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38977 ]
      // 3d: lload 3
      // 3e: invokedynamic ß (Ljava/lang/Object;Lnet/minecraft/class_1657;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: aload 0
      // 44: aload 2
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38978 ]
      // 48: lload 3
      // 49: invokedynamic ÿ (Ljava/lang/Object;JJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: f2d
      // 4f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38979 ]
      // 52: lload 3
      // 53: invokedynamic ß (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: goto 5f
      // 5b: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 5e: athrow
      // 5f: aload 0
      // 60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38980 ]
      // 63: lload 3
      // 64: invokedynamic Á (JJ)J bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38981 ]
      // 6c: lload 3
      // 6d: invokedynamic ß (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: return
   }

   @3T
   public void _/* $VF was: 6*/(0a param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: getstatic dev/krypton/6h.b J
      // 0003: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38982 ]
      // 0006: lxor
      // 0007: lstore 2
      // 0008: lload 2
      // 0009: dup2
      // 000a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38983 ]
      // 000d: lxor
      // 000e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38984 ]
      // 0011: land
      // 0012: lstore 4
      // 0014: dup2
      // 0015: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38985 ]
      // 0018: lxor
      // 0019: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38986 ]
      // 001c: land
      // 001d: lstore 6
      // 001f: dup2
      // 0020: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38987 ]
      // 0023: lxor
      // 0024: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38988 ]
      // 0027: land
      // 0028: lstore 8
      // 002a: dup2
      // 002b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38989 ]
      // 002e: lxor
      // 002f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38990 ]
      // 0032: land
      // 0033: lstore 10
      // 0035: dup2
      // 0036: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38991 ]
      // 0039: lxor
      // 003a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38992 ]
      // 003d: land
      // 003e: lstore 12
      // 0040: dup2
      // 0041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38993 ]
      // 0044: lxor
      // 0045: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38994 ]
      // 0048: land
      // 0049: lstore 14
      // 004b: dup2
      // 004c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38995 ]
      // 004f: lxor
      // 0050: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38996 ]
      // 0053: land
      // 0054: lstore 16
      // 0056: dup2
      // 0057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38997 ]
      // 005a: lxor
      // 005b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38998 ]
      // 005e: land
      // 005f: lstore 18
      // 0061: dup2
      // 0062: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 38999 ]
      // 0065: lxor
      // 0066: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39000 ]
      // 0069: land
      // 006a: lstore 20
      // 006c: dup2
      // 006d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39001 ]
      // 0070: lxor
      // 0071: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39002 ]
      // 0074: land
      // 0075: lstore 22
      // 0077: dup2
      // 0078: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39003 ]
      // 007b: lxor
      // 007c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39004 ]
      // 007f: land
      // 0080: lstore 24
      // 0082: dup2
      // 0083: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39005 ]
      // 0086: lxor
      // 0087: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39006 ]
      // 008a: land
      // 008b: lstore 26
      // 008d: dup2
      // 008e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39007 ]
      // 0091: lxor
      // 0092: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39008 ]
      // 0095: land
      // 0096: lstore 28
      // 0098: dup2
      // 0099: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39009 ]
      // 009c: lxor
      // 009d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39010 ]
      // 00a0: land
      // 00a1: lstore 30
      // 00a3: dup2
      // 00a4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39011 ]
      // 00a7: lxor
      // 00a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39012 ]
      // 00ab: land
      // 00ac: lstore 32
      // 00ae: dup2
      // 00af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39013 ]
      // 00b2: lxor
      // 00b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39014 ]
      // 00b6: land
      // 00b7: lstore 34
      // 00b9: dup2
      // 00ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39015 ]
      // 00bd: lxor
      // 00be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39016 ]
      // 00c1: land
      // 00c2: lstore 36
      // 00c4: dup2
      // 00c5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39017 ]
      // 00c8: lxor
      // 00c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39018 ]
      // 00cc: land
      // 00cd: lstore 38
      // 00cf: dup2
      // 00d0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39019 ]
      // 00d3: lxor
      // 00d4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39020 ]
      // 00d7: land
      // 00d8: lstore 40
      // 00da: dup2
      // 00db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39021 ]
      // 00de: lxor
      // 00df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39022 ]
      // 00e2: land
      // 00e3: lstore 42
      // 00e5: dup2
      // 00e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39023 ]
      // 00e9: lxor
      // 00ea: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39024 ]
      // 00ed: land
      // 00ee: lstore 44
      // 00f0: pop2
      // 00f1: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 00f4: astore 46
      // 00f6: aload 0
      // 00f7: aload 46
      // 00f9: ifnonnull 0216
      // 00fc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39025 ]
      // 00ff: lload 2
      // 0100: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0105: ifnull 0215
      // 0108: goto 010f
      // 010b: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 010e: athrow
      // 010f: aload 0
      // 0110: aload 46
      // 0112: ifnonnull 0216
      // 0115: goto 011c
      // 0118: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 011b: athrow
      // 011c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39026 ]
      // 011f: lload 2
      // 0120: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0125: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39027 ]
      // 0128: lload 2
      // 0129: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 012e: ifnull 0215
      // 0131: goto 0138
      // 0134: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0137: athrow
      // 0138: aload 0
      // 0139: aload 46
      // 013b: ifnonnull 0216
      // 013e: goto 0145
      // 0141: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0144: athrow
      // 0145: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39028 ]
      // 0148: lload 2
      // 0149: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39029 ]
      // 0151: lload 2
      // 0152: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0157: ifeq 0215
      // 015a: goto 0161
      // 015d: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0160: athrow
      // 0161: aload 0
      // 0162: aload 46
      // 0164: ifnonnull 0216
      // 0167: goto 016e
      // 016a: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 016d: athrow
      // 016e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39030 ]
      // 0171: lload 2
      // 0172: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0177: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39031 ]
      // 017a: lload 2
      // 017b: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0180: aload 0
      // 0181: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39032 ]
      // 0184: lload 2
      // 0185: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39033 ]
      // 018d: lload 2
      // 018e: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0193: if_acmpne 0215
      // 0196: goto 019d
      // 0199: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 019c: athrow
      // 019d: aload 0
      // 019e: aload 46
      // 01a0: ifnonnull 0216
      // 01a3: goto 01aa
      // 01a6: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 01a9: athrow
      // 01aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39034 ]
      // 01ad: lload 2
      // 01ae: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39035 ]
      // 01b6: lload 2
      // 01b7: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01bc: aload 0
      // 01bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39036 ]
      // 01c0: lload 2
      // 01c1: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39037 ]
      // 01c9: lload 2
      // 01ca: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01cf: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 619 ]
      // 01d2: fcmpl
      // 01d3: ifge 0215
      // 01d6: goto 01dd
      // 01d9: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 01dc: athrow
      // 01dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39038 ]
      // 01e0: lload 2
      // 01e1: invokedynamic Á (JJ)J bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e6: aload 0
      // 01e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39039 ]
      // 01ea: lload 2
      // 01eb: invokedynamic ï (Ljava/lang/Object;JJ)J bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f0: lsub
      // 01f1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4729 ]
      // 01f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39040 ]
      // 01f7: lload 2
      // 01f8: lxor
      // 01f9: invokedynamic j (IJ)J bsm=dev/krypton/6h.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01fe: lcmp
      // 01ff: aload 46
      // 0201: ifnonnull 0236
      // 0204: goto 020b
      // 0207: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 020a: athrow
      // 020b: ifle 0221
      // 020e: goto 0215
      // 0211: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0214: athrow
      // 0215: aload 0
      // 0216: aconst_null
      // 0217: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39041 ]
      // 021a: lload 2
      // 021b: invokedynamic ß (Ljava/lang/Object;Lnet/minecraft/class_1657;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0220: return
      // 0221: aload 0
      // 0222: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39042 ]
      // 0225: lload 2
      // 0226: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022b: lload 4
      // 022d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39043 ]
      // 0230: lload 2
      // 0231: invokedynamic ÿ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0236: aload 46
      // 0238: ifnonnull 027e
      // 023b: ifeq 0281
      // 023e: goto 0245
      // 0241: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0244: athrow
      // 0245: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4730 ]
      // 0248: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39044 ]
      // 024b: lload 2
      // 024c: lxor
      // 024d: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0252: aload 0
      // 0253: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39045 ]
      // 0256: lload 2
      // 0257: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39046 ]
      // 025f: lload 2
      // 0260: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39047 ]
      // 0268: lload 2
      // 0269: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39048 ]
      // 0271: lload 2
      // 0272: invokedynamic Á (IIJJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0277: goto 027e
      // 027a: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 027d: athrow
      // 027e: goto 0282
      // 0281: bipush 0
      // 0282: istore 47
      // 0284: iload 47
      // 0286: aload 46
      // 0288: ifnonnull 02a2
      // 028b: ifle 02a5
      // 028e: goto 0295
      // 0291: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0294: athrow
      // 0295: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4731 ]
      // 0298: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39049 ]
      // 029b: lload 2
      // 029c: lxor
      // 029d: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a2: goto 02b2
      // 02a5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4732 ]
      // 02a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39050 ]
      // 02ab: lload 2
      // 02ac: lxor
      // 02ad: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b2: istore 48
      // 02b4: aload 0
      // 02b5: aload 46
      // 02b7: ifnonnull 02ed
      // 02ba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39051 ]
      // 02bd: lload 2
      // 02be: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c3: lload 6
      // 02c5: bipush 1
      // 02c6: anewarray 463
      // 02c9: dup_x2
      // 02ca: dup_x2
      // 02cb: pop
      // 02cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 02cf: bipush 0
      // 02d0: swap
      // 02d1: aastore
      // 02d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39052 ]
      // 02d5: lload 2
      // 02d6: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02db: ifeq 034a
      // 02de: goto 02e5
      // 02e1: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 02e4: athrow
      // 02e5: aload 0
      // 02e6: goto 02ed
      // 02e9: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 02ec: athrow
      // 02ed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39053 ]
      // 02f0: lload 2
      // 02f1: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f6: lload 36
      // 02f8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4733 ]
      // 02fb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39054 ]
      // 02fe: lload 2
      // 02ff: lxor
      // 0300: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0305: aload 0
      // 0306: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39055 ]
      // 0309: lload 2
      // 030a: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39056 ]
      // 0312: lload 2
      // 0313: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0318: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39057 ]
      // 031b: lload 2
      // 031c: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0321: bipush 3
      // 0322: anewarray 463
      // 0325: dup_x1
      // 0326: swap
      // 0327: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 032a: bipush 2
      // 032b: swap
      // 032c: aastore
      // 032d: dup_x1
      // 032e: swap
      // 032f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0332: bipush 1
      // 0333: swap
      // 0334: aastore
      // 0335: dup_x2
      // 0336: dup_x2
      // 0337: pop
      // 0338: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 033b: bipush 0
      // 033c: swap
      // 033d: aastore
      // 033e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39058 ]
      // 0341: lload 2
      // 0342: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0347: goto 0357
      // 034a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4734 ]
      // 034d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39059 ]
      // 0350: lload 2
      // 0351: lxor
      // 0352: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0357: istore 49
      // 0359: aload 0
      // 035a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39060 ]
      // 035d: lload 2
      // 035e: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0363: aload 46
      // 0365: ifnonnull 039b
      // 0368: lload 6
      // 036a: bipush 1
      // 036b: anewarray 463
      // 036e: dup_x2
      // 036f: dup_x2
      // 0370: pop
      // 0371: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0374: bipush 0
      // 0375: swap
      // 0376: aastore
      // 0377: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39061 ]
      // 037a: lload 2
      // 037b: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0380: ifeq 03e4
      // 0383: goto 038a
      // 0386: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0389: athrow
      // 038a: aload 0
      // 038b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39062 ]
      // 038e: lload 2
      // 038f: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4d; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0394: goto 039b
      // 0397: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 039a: athrow
      // 039b: lload 26
      // 039d: iload 48
      // 039f: aload 0
      // 03a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39063 ]
      // 03a3: lload 2
      // 03a4: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39064 ]
      // 03ac: lload 2
      // 03ad: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39065 ]
      // 03b5: lload 2
      // 03b6: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03bb: bipush 3
      // 03bc: anewarray 463
      // 03bf: dup_x1
      // 03c0: swap
      // 03c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03c4: bipush 2
      // 03c5: swap
      // 03c6: aastore
      // 03c7: dup_x1
      // 03c8: swap
      // 03c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 03cc: bipush 1
      // 03cd: swap
      // 03ce: aastore
      // 03cf: dup_x2
      // 03d0: dup_x2
      // 03d1: pop
      // 03d2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03d5: bipush 0
      // 03d6: swap
      // 03d7: aastore
      // 03d8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39066 ]
      // 03db: lload 2
      // 03dc: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e1: goto 03f1
      // 03e4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4735 ]
      // 03e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39067 ]
      // 03ea: lload 2
      // 03eb: lxor
      // 03ec: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f1: istore 50
      // 03f3: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4736 ]
      // 03f6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39068 ]
      // 03f9: lload 2
      // 03fa: lxor
      // 03fb: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6h.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0400: iload 49
      // 0402: lload 16
      // 0404: iload 50
      // 0406: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4737 ]
      // 0409: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39069 ]
      // 040c: lload 2
      // 040d: lxor
      // 040e: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0413: iload 48
      // 0415: bipush 6
      // 0417: anewarray 463
      // 041a: dup_x1
      // 041b: swap
      // 041c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 041f: bipush 5
      // 0420: swap
      // 0421: aastore
      // 0422: dup_x1
      // 0423: swap
      // 0424: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0427: bipush 4
      // 0428: swap
      // 0429: aastore
      // 042a: dup_x1
      // 042b: swap
      // 042c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 042f: bipush 3
      // 0430: swap
      // 0431: aastore
      // 0432: dup_x2
      // 0433: dup_x2
      // 0434: pop
      // 0435: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0438: bipush 2
      // 0439: swap
      // 043a: aastore
      // 043b: dup_x1
      // 043c: swap
      // 043d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0440: bipush 1
      // 0441: swap
      // 0442: aastore
      // 0443: dup_x1
      // 0444: swap
      // 0445: bipush 0
      // 0446: swap
      // 0447: aastore
      // 0448: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39070 ]
      // 044b: lload 2
      // 044c: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0451: aload 0
      // 0452: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39071 ]
      // 0455: lload 2
      // 0456: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39072 ]
      // 045e: lload 2
      // 045f: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0464: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39073 ]
      // 0467: lload 2
      // 0468: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046d: i2d
      // 046e: dstore 51
      // 0470: dload 51
      // 0472: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2286 ]
      // 0475: ddiv
      // 0476: dstore 53
      // 0478: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 620 ]
      // 047b: aload 0
      // 047c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39074 ]
      // 047f: lload 2
      // 0480: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0485: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39075 ]
      // 0488: lload 2
      // 0489: invokedynamic ÿ (Ljava/lang/Object;JJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39076 ]
      // 0491: lload 2
      // 0492: invokedynamic Á (FFJJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0497: f2d
      // 0498: dstore 55
      // 049a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2287 ]
      // 049d: dload 55
      // 049f: aload 0
      // 04a0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39077 ]
      // 04a3: lload 2
      // 04a4: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39078 ]
      // 04ac: lload 2
      // 04ad: invokedynamic ÿ (Ljava/lang/Object;JJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b2: f2d
      // 04b3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39079 ]
      // 04b6: lload 2
      // 04b7: invokedynamic Á (DDJJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39080 ]
      // 04bf: lload 2
      // 04c0: invokedynamic Á (DDJJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c5: dstore 57
      // 04c7: aload 0
      // 04c8: aload 0
      // 04c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39081 ]
      // 04cc: lload 2
      // 04cd: invokedynamic ï (Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d2: dload 57
      // 04d4: lload 32
      // 04d6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2288 ]
      // 04d9: bipush 4
      // 04da: anewarray 463
      // 04dd: dup_x2
      // 04de: dup_x2
      // 04df: pop
      // 04e0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 04e3: bipush 3
      // 04e4: swap
      // 04e5: aastore
      // 04e6: dup_x2
      // 04e7: dup_x2
      // 04e8: pop
      // 04e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 04ec: bipush 2
      // 04ed: swap
      // 04ee: aastore
      // 04ef: dup_x2
      // 04f0: dup_x2
      // 04f1: pop
      // 04f2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 04f5: bipush 1
      // 04f6: swap
      // 04f7: aastore
      // 04f8: dup_x2
      // 04f9: dup_x2
      // 04fa: pop
      // 04fb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 04fe: bipush 0
      // 04ff: swap
      // 0500: aastore
      // 0501: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39082 ]
      // 0504: lload 2
      // 0505: invokedynamic Á (Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39083 ]
      // 050d: lload 2
      // 050e: invokedynamic ß (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0513: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 621 ]
      // 0516: aload 0
      // 0517: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39084 ]
      // 051a: lload 2
      // 051b: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0520: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39085 ]
      // 0523: lload 2
      // 0524: invokedynamic ÿ (Ljava/lang/Object;JJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0529: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39086 ]
      // 052c: lload 2
      // 052d: invokedynamic Á (FFJJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0532: f2d
      // 0533: dstore 59
      // 0535: aload 0
      // 0536: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39087 ]
      // 0539: lload 2
      // 053a: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053f: aload 46
      // 0541: ifnonnull 0569
      // 0544: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39088 ]
      // 0547: lload 2
      // 0548: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054d: ifnonnull 055f
      // 0550: goto 0557
      // 0553: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0556: athrow
      // 0557: aconst_null
      // 0558: goto 058e
      // 055b: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 055e: athrow
      // 055f: aload 0
      // 0560: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39089 ]
      // 0563: lload 2
      // 0564: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0569: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39090 ]
      // 056c: lload 2
      // 056d: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0572: aload 0
      // 0573: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39091 ]
      // 0576: lload 2
      // 0577: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39092 ]
      // 057f: lload 2
      // 0580: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0585: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39093 ]
      // 0588: lload 2
      // 0589: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_640; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058e: astore 61
      // 0590: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39094 ]
      // 0593: lload 2
      // 0594: invokedynamic í (JJ)Ldev/krypton/3h; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0599: astore 62
      // 059b: aload 62
      // 059d: aload 1
      // 059e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39095 ]
      // 05a1: lload 2
      // 05a2: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a7: lload 18
      // 05a9: dup2_x1
      // 05aa: pop2
      // 05ab: bipush 2
      // 05ac: anewarray 463
      // 05af: dup_x1
      // 05b0: swap
      // 05b1: bipush 1
      // 05b2: swap
      // 05b3: aastore
      // 05b4: dup_x2
      // 05b5: dup_x2
      // 05b6: pop
      // 05b7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05ba: bipush 0
      // 05bb: swap
      // 05bc: aastore
      // 05bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39096 ]
      // 05c0: lload 2
      // 05c1: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c6: iload 49
      // 05c8: i2d
      // 05c9: dload 51
      // 05cb: dmul
      // 05cc: lload 8
      // 05ce: dup2_x2
      // 05cf: pop2
      // 05d0: iload 50
      // 05d2: i2d
      // 05d3: dload 51
      // 05d5: dmul
      // 05d6: iload 49
      // 05d8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4738 ]
      // 05db: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39097 ]
      // 05de: lload 2
      // 05df: lxor
      // 05e0: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e5: iadd
      // 05e6: i2d
      // 05e7: dload 51
      // 05e9: dmul
      // 05ea: iload 50
      // 05ec: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4739 ]
      // 05ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39098 ]
      // 05f2: lload 2
      // 05f3: lxor
      // 05f4: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f9: iadd
      // 05fa: i2d
      // 05fb: dload 51
      // 05fd: dmul
      // 05fe: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2289 ]
      // 0601: dload 51
      // 0603: dmul
      // 0604: lload 28
      // 0606: bipush 1
      // 0607: anewarray 463
      // 060a: dup_x2
      // 060b: dup_x2
      // 060c: pop
      // 060d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0610: bipush 0
      // 0611: swap
      // 0612: aastore
      // 0613: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39099 ]
      // 0616: lload 2
      // 0617: invokedynamic Á (Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061c: bipush 7
      // 061e: anewarray 463
      // 0621: dup_x1
      // 0622: swap
      // 0623: bipush 6
      // 0625: swap
      // 0626: aastore
      // 0627: dup_x2
      // 0628: dup_x2
      // 0629: pop
      // 062a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 062d: bipush 5
      // 062e: swap
      // 062f: aastore
      // 0630: dup_x2
      // 0631: dup_x2
      // 0632: pop
      // 0633: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0636: bipush 4
      // 0637: swap
      // 0638: aastore
      // 0639: dup_x2
      // 063a: dup_x2
      // 063b: pop
      // 063c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 063f: bipush 3
      // 0640: swap
      // 0641: aastore
      // 0642: dup_x2
      // 0643: dup_x2
      // 0644: pop
      // 0645: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0648: bipush 2
      // 0649: swap
      // 064a: aastore
      // 064b: dup_x2
      // 064c: dup_x2
      // 064d: pop
      // 064e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0651: bipush 1
      // 0652: swap
      // 0653: aastore
      // 0654: dup_x2
      // 0655: dup_x2
      // 0656: pop
      // 0657: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 065a: bipush 0
      // 065b: swap
      // 065c: aastore
      // 065d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39100 ]
      // 0660: lload 2
      // 0661: invokedynamic Á (Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0666: aload 62
      // 0668: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39101 ]
      // 066b: lload 2
      // 066c: invokedynamic í (JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0671: iload 49
      // 0673: bipush 3
      // 0674: iadd
      // 0675: i2d
      // 0676: dload 51
      // 0678: dmul
      // 0679: iload 50
      // 067b: bipush 3
      // 067c: iadd
      // 067d: i2d
      // 067e: dload 51
      // 0680: dmul
      // 0681: lload 24
      // 0683: dup2_x2
      // 0684: pop2
      // 0685: iload 49
      // 0687: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4740 ]
      // 068a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39102 ]
      // 068d: lload 2
      // 068e: lxor
      // 068f: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0694: iadd
      // 0695: i2d
      // 0696: dload 51
      // 0698: dmul
      // 0699: iload 50
      // 069b: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4741 ]
      // 069e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39103 ]
      // 06a1: lload 2
      // 06a2: lxor
      // 06a3: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a8: iadd
      // 06a9: i2d
      // 06aa: dload 51
      // 06ac: dmul
      // 06ad: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2290 ]
      // 06b0: dload 51
      // 06b2: dmul
      // 06b3: bipush 7
      // 06b5: anewarray 463
      // 06b8: dup_x2
      // 06b9: dup_x2
      // 06ba: pop
      // 06bb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06be: bipush 6
      // 06c0: swap
      // 06c1: aastore
      // 06c2: dup_x2
      // 06c3: dup_x2
      // 06c4: pop
      // 06c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06c8: bipush 5
      // 06c9: swap
      // 06ca: aastore
      // 06cb: dup_x2
      // 06cc: dup_x2
      // 06cd: pop
      // 06ce: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06d1: bipush 4
      // 06d2: swap
      // 06d3: aastore
      // 06d4: dup_x2
      // 06d5: dup_x2
      // 06d6: pop
      // 06d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06da: bipush 3
      // 06db: swap
      // 06dc: aastore
      // 06dd: dup_x2
      // 06de: dup_x2
      // 06df: pop
      // 06e0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 06e3: bipush 2
      // 06e4: swap
      // 06e5: aastore
      // 06e6: dup_x2
      // 06e7: dup_x2
      // 06e8: pop
      // 06e9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 06ec: bipush 1
      // 06ed: swap
      // 06ee: aastore
      // 06ef: dup_x1
      // 06f0: swap
      // 06f1: bipush 0
      // 06f2: swap
      // 06f3: aastore
      // 06f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39104 ]
      // 06f7: lload 2
      // 06f8: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06fd: aload 0
      // 06fe: aload 46
      // 0700: ifnonnull 0729
      // 0703: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39105 ]
      // 0706: lload 2
      // 0707: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070c: lload 4
      // 070e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39106 ]
      // 0711: lload 2
      // 0712: invokedynamic ÿ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0717: ifeq 0774
      // 071a: goto 0721
      // 071d: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0720: athrow
      // 0721: aload 0
      // 0722: goto 0729
      // 0725: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0728: athrow
      // 0729: aload 0
      // 072a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39107 ]
      // 072d: lload 2
      // 072e: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0733: aload 0
      // 0734: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39108 ]
      // 0737: lload 2
      // 0738: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39109 ]
      // 0740: lload 2
      // 0741: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0746: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39110 ]
      // 0749: lload 2
      // 074a: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074f: f2d
      // 0750: lload 22
      // 0752: bipush 2
      // 0753: anewarray 463
      // 0756: dup_x2
      // 0757: dup_x2
      // 0758: pop
      // 0759: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 075c: bipush 1
      // 075d: swap
      // 075e: aastore
      // 075f: dup_x2
      // 0760: dup_x2
      // 0761: pop
      // 0762: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0765: bipush 0
      // 0766: swap
      // 0767: aastore
      // 0768: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39111 ]
      // 076b: lload 2
      // 076c: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0771: goto 0777
      // 0774: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 23175 ]
      // 0777: astore 63
      // 0779: aload 0
      // 077a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39112 ]
      // 077d: lload 2
      // 077e: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4O; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0783: aload 62
      // 0785: aload 63
      // 0787: dload 53
      // 0789: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2291 ]
      // 078c: dmul
      // 078d: lload 30
      // 078f: bipush 4
      // 0790: anewarray 463
      // 0793: dup_x2
      // 0794: dup_x2
      // 0795: pop
      // 0796: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0799: bipush 3
      // 079a: swap
      // 079b: aastore
      // 079c: dup_x2
      // 079d: dup_x2
      // 079e: pop
      // 079f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 07a2: bipush 2
      // 07a3: swap
      // 07a4: aastore
      // 07a5: dup_x1
      // 07a6: swap
      // 07a7: bipush 1
      // 07a8: swap
      // 07a9: aastore
      // 07aa: dup_x1
      // 07ab: swap
      // 07ac: bipush 0
      // 07ad: swap
      // 07ae: aastore
      // 07af: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39113 ]
      // 07b2: lload 2
      // 07b3: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b8: dstore 64
      // 07ba: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2292 ]
      // 07bd: dload 51
      // 07bf: aload 46
      // 07c1: ifnonnull 07e6
      // 07c4: dmul
      // 07c5: aload 63
      // 07c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39114 ]
      // 07ca: lload 2
      // 07cb: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d0: ifeq 07e4
      // 07d3: goto 07da
      // 07d6: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07d9: athrow
      // 07da: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2293 ]
      // 07dd: goto 07ed
      // 07e0: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 07e3: athrow
      // 07e4: dload 64
      // 07e6: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2294 ]
      // 07e9: dload 51
      // 07eb: dmul
      // 07ec: dadd
      // 07ed: dsub
      // 07ee: dstore 66
      // 07f0: aload 0
      // 07f1: aload 62
      // 07f3: aload 0
      // 07f4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39115 ]
      // 07f7: lload 2
      // 07f8: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07fd: lload 34
      // 07ff: dup2_x1
      // 0800: pop2
      // 0801: dload 53
      // 0803: dload 66
      // 0805: bipush 5
      // 0806: anewarray 463
      // 0809: dup_x2
      // 080a: dup_x2
      // 080b: pop
      // 080c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 080f: bipush 4
      // 0810: swap
      // 0811: aastore
      // 0812: dup_x2
      // 0813: dup_x2
      // 0814: pop
      // 0815: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0818: bipush 3
      // 0819: swap
      // 081a: aastore
      // 081b: dup_x1
      // 081c: swap
      // 081d: bipush 2
      // 081e: swap
      // 081f: aastore
      // 0820: dup_x2
      // 0821: dup_x2
      // 0822: pop
      // 0823: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0826: bipush 1
      // 0827: swap
      // 0828: aastore
      // 0829: dup_x1
      // 082a: swap
      // 082b: bipush 0
      // 082c: swap
      // 082d: aastore
      // 082e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39116 ]
      // 0831: lload 2
      // 0832: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0837: astore 68
      // 0839: aload 62
      // 083b: aload 68
      // 083d: iload 49
      // 083f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4742 ]
      // 0842: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39117 ]
      // 0845: lload 2
      // 0846: lxor
      // 0847: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084c: iadd
      // 084d: i2d
      // 084e: dload 51
      // 0850: dmul
      // 0851: iload 50
      // 0853: bipush 5
      // 0854: iadd
      // 0855: i2d
      // 0856: dload 51
      // 0858: dmul
      // 0859: lload 44
      // 085b: dup2_x2
      // 085c: pop2
      // 085d: aload 0
      // 085e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39118 ]
      // 0861: lload 2
      // 0862: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0867: lload 12
      // 0869: bipush 1
      // 086a: anewarray 463
      // 086d: dup_x2
      // 086e: dup_x2
      // 086f: pop
      // 0870: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0873: bipush 0
      // 0874: swap
      // 0875: aastore
      // 0876: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39119 ]
      // 0879: lload 2
      // 087a: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087f: dload 53
      // 0881: bipush 6
      // 0883: anewarray 463
      // 0886: dup_x2
      // 0887: dup_x2
      // 0888: pop
      // 0889: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 088c: bipush 5
      // 088d: swap
      // 088e: aastore
      // 088f: dup_x1
      // 0890: swap
      // 0891: bipush 4
      // 0892: swap
      // 0893: aastore
      // 0894: dup_x2
      // 0895: dup_x2
      // 0896: pop
      // 0897: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 089a: bipush 3
      // 089b: swap
      // 089c: aastore
      // 089d: dup_x2
      // 089e: dup_x2
      // 089f: pop
      // 08a0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 08a3: bipush 2
      // 08a4: swap
      // 08a5: aastore
      // 08a6: dup_x2
      // 08a7: dup_x2
      // 08a8: pop
      // 08a9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08ac: bipush 1
      // 08ad: swap
      // 08ae: aastore
      // 08af: dup_x1
      // 08b0: swap
      // 08b1: bipush 0
      // 08b2: swap
      // 08b3: aastore
      // 08b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39120 ]
      // 08b7: lload 2
      // 08b8: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08bd: pop2
      // 08be: aload 62
      // 08c0: aload 63
      // 08c2: iload 49
      // 08c4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4743 ]
      // 08c7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39121 ]
      // 08ca: lload 2
      // 08cb: lxor
      // 08cc: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d1: iadd
      // 08d2: i2d
      // 08d3: dload 51
      // 08d5: dmul
      // 08d6: dload 64
      // 08d8: dsub
      // 08d9: iload 50
      // 08db: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4744 ]
      // 08de: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39122 ]
      // 08e1: lload 2
      // 08e2: lxor
      // 08e3: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e8: iadd
      // 08e9: i2d
      // 08ea: dload 51
      // 08ec: dmul
      // 08ed: lload 44
      // 08ef: dup2_x2
      // 08f0: pop2
      // 08f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39123 ]
      // 08f4: lload 2
      // 08f5: invokedynamic í (JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08fa: dload 53
      // 08fc: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2295 ]
      // 08ff: dmul
      // 0900: bipush 6
      // 0902: anewarray 463
      // 0905: dup_x2
      // 0906: dup_x2
      // 0907: pop
      // 0908: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 090b: bipush 5
      // 090c: swap
      // 090d: aastore
      // 090e: dup_x1
      // 090f: swap
      // 0910: bipush 4
      // 0911: swap
      // 0912: aastore
      // 0913: dup_x2
      // 0914: dup_x2
      // 0915: pop
      // 0916: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0919: bipush 3
      // 091a: swap
      // 091b: aastore
      // 091c: dup_x2
      // 091d: dup_x2
      // 091e: pop
      // 091f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0922: bipush 2
      // 0923: swap
      // 0924: aastore
      // 0925: dup_x2
      // 0926: dup_x2
      // 0927: pop
      // 0928: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 092b: bipush 1
      // 092c: swap
      // 092d: aastore
      // 092e: dup_x1
      // 092f: swap
      // 0930: bipush 0
      // 0931: swap
      // 0932: aastore
      // 0933: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39124 ]
      // 0936: lload 2
      // 0937: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093c: pop2
      // 093d: aload 0
      // 093e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39125 ]
      // 0941: lload 2
      // 0942: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0947: aload 46
      // 0949: ifnonnull 0a89
      // 094c: lload 4
      // 094e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39126 ]
      // 0951: lload 2
      // 0952: invokedynamic ÿ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0957: ifeq 0a7f
      // 095a: goto 0961
      // 095d: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0960: athrow
      // 0961: aload 0
      // 0962: aload 61
      // 0964: aload 46
      // 0966: ifnonnull 0990
      // 0969: goto 0970
      // 096c: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 096f: athrow
      // 0970: ifnonnull 098e
      // 0973: goto 097a
      // 0976: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0979: athrow
      // 097a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4745 ]
      // 097d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39127 ]
      // 0980: lload 2
      // 0981: lxor
      // 0982: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0987: goto 0999
      // 098a: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 098d: athrow
      // 098e: aload 61
      // 0990: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39128 ]
      // 0993: lload 2
      // 0994: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0999: lload 10
      // 099b: bipush 2
      // 099c: anewarray 463
      // 099f: dup_x2
      // 09a0: dup_x2
      // 09a1: pop
      // 09a2: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09a5: bipush 1
      // 09a6: swap
      // 09a7: aastore
      // 09a8: dup_x1
      // 09a9: swap
      // 09aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 09ad: bipush 0
      // 09ae: swap
      // 09af: aastore
      // 09b0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39129 ]
      // 09b3: lload 2
      // 09b4: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b9: astore 69
      // 09bb: aload 0
      // 09bc: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39130 ]
      // 09bf: lload 2
      // 09c0: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4O; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c5: aload 62
      // 09c7: aload 69
      // 09c9: dload 53
      // 09cb: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2296 ]
      // 09ce: dmul
      // 09cf: lload 30
      // 09d1: bipush 4
      // 09d2: anewarray 463
      // 09d5: dup_x2
      // 09d6: dup_x2
      // 09d7: pop
      // 09d8: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 09db: bipush 3
      // 09dc: swap
      // 09dd: aastore
      // 09de: dup_x2
      // 09df: dup_x2
      // 09e0: pop
      // 09e1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 09e4: bipush 2
      // 09e5: swap
      // 09e6: aastore
      // 09e7: dup_x1
      // 09e8: swap
      // 09e9: bipush 1
      // 09ea: swap
      // 09eb: aastore
      // 09ec: dup_x1
      // 09ed: swap
      // 09ee: bipush 0
      // 09ef: swap
      // 09f0: aastore
      // 09f1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39131 ]
      // 09f4: lload 2
      // 09f5: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09fa: dstore 70
      // 09fc: aload 62
      // 09fe: aload 69
      // 0a00: iload 49
      // 0a02: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4746 ]
      // 0a05: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39132 ]
      // 0a08: lload 2
      // 0a09: lxor
      // 0a0a: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0f: iadd
      // 0a10: i2d
      // 0a11: dload 51
      // 0a13: dmul
      // 0a14: dload 70
      // 0a16: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2297 ]
      // 0a19: ddiv
      // 0a1a: dsub
      // 0a1b: iload 50
      // 0a1d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4747 ]
      // 0a20: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39133 ]
      // 0a23: lload 2
      // 0a24: lxor
      // 0a25: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2a: iadd
      // 0a2b: i2d
      // 0a2c: dload 51
      // 0a2e: dmul
      // 0a2f: lload 44
      // 0a31: dup2_x2
      // 0a32: pop2
      // 0a33: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39134 ]
      // 0a36: lload 2
      // 0a37: invokedynamic í (JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3c: dload 53
      // 0a3e: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2298 ]
      // 0a41: dmul
      // 0a42: bipush 6
      // 0a44: anewarray 463
      // 0a47: dup_x2
      // 0a48: dup_x2
      // 0a49: pop
      // 0a4a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a4d: bipush 5
      // 0a4e: swap
      // 0a4f: aastore
      // 0a50: dup_x1
      // 0a51: swap
      // 0a52: bipush 4
      // 0a53: swap
      // 0a54: aastore
      // 0a55: dup_x2
      // 0a56: dup_x2
      // 0a57: pop
      // 0a58: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a5b: bipush 3
      // 0a5c: swap
      // 0a5d: aastore
      // 0a5e: dup_x2
      // 0a5f: dup_x2
      // 0a60: pop
      // 0a61: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0a64: bipush 2
      // 0a65: swap
      // 0a66: aastore
      // 0a67: dup_x2
      // 0a68: dup_x2
      // 0a69: pop
      // 0a6a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0a6d: bipush 1
      // 0a6e: swap
      // 0a6f: aastore
      // 0a70: dup_x1
      // 0a71: swap
      // 0a72: bipush 0
      // 0a73: swap
      // 0a74: aastore
      // 0a75: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39135 ]
      // 0a78: lload 2
      // 0a79: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7e: pop2
      // 0a7f: aload 0
      // 0a80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39136 ]
      // 0a83: lload 2
      // 0a84: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a89: lload 4
      // 0a8b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39137 ]
      // 0a8e: lload 2
      // 0a8f: invokedynamic ÿ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a94: aload 46
      // 0a96: ifnonnull 0ba1
      // 0a99: ifeq 0b91
      // 0a9c: goto 0aa3
      // 0a9f: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0aa2: athrow
      // 0aa3: bipush 0
      // 0aa4: istore 69
      // 0aa6: iload 69
      // 0aa8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4748 ]
      // 0aab: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39138 ]
      // 0aae: lload 2
      // 0aaf: lxor
      // 0ab0: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab5: if_icmpge 0b91
      // 0ab8: aload 62
      // 0aba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39139 ]
      // 0abd: lload 2
      // 0abe: invokedynamic í (JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac3: iload 49
      // 0ac5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4749 ]
      // 0ac8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39140 ]
      // 0acb: lload 2
      // 0acc: lxor
      // 0acd: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad2: iadd
      // 0ad3: iload 69
      // 0ad5: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4750 ]
      // 0ad8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39141 ]
      // 0adb: lload 2
      // 0adc: lxor
      // 0add: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae2: imul
      // 0ae3: iadd
      // 0ae4: i2d
      // 0ae5: dload 51
      // 0ae7: dmul
      // 0ae8: iload 50
      // 0aea: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4751 ]
      // 0aed: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39142 ]
      // 0af0: lload 2
      // 0af1: lxor
      // 0af2: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af7: iadd
      // 0af8: i2d
      // 0af9: dload 51
      // 0afb: dmul
      // 0afc: lload 24
      // 0afe: dup2_x2
      // 0aff: pop2
      // 0b00: iload 49
      // 0b02: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4752 ]
      // 0b05: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39143 ]
      // 0b08: lload 2
      // 0b09: lxor
      // 0b0a: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0f: iadd
      // 0b10: iload 69
      // 0b12: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4753 ]
      // 0b15: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39144 ]
      // 0b18: lload 2
      // 0b19: lxor
      // 0b1a: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1f: imul
      // 0b20: iadd
      // 0b21: i2d
      // 0b22: dload 51
      // 0b24: dmul
      // 0b25: iload 50
      // 0b27: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4754 ]
      // 0b2a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39145 ]
      // 0b2d: lload 2
      // 0b2e: lxor
      // 0b2f: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b34: iadd
      // 0b35: i2d
      // 0b36: dload 51
      // 0b38: dmul
      // 0b39: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2299 ]
      // 0b3c: dload 51
      // 0b3e: dmul
      // 0b3f: bipush 7
      // 0b41: anewarray 463
      // 0b44: dup_x2
      // 0b45: dup_x2
      // 0b46: pop
      // 0b47: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b4a: bipush 6
      // 0b4c: swap
      // 0b4d: aastore
      // 0b4e: dup_x2
      // 0b4f: dup_x2
      // 0b50: pop
      // 0b51: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b54: bipush 5
      // 0b55: swap
      // 0b56: aastore
      // 0b57: dup_x2
      // 0b58: dup_x2
      // 0b59: pop
      // 0b5a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b5d: bipush 4
      // 0b5e: swap
      // 0b5f: aastore
      // 0b60: dup_x2
      // 0b61: dup_x2
      // 0b62: pop
      // 0b63: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b66: bipush 3
      // 0b67: swap
      // 0b68: aastore
      // 0b69: dup_x2
      // 0b6a: dup_x2
      // 0b6b: pop
      // 0b6c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b6f: bipush 2
      // 0b70: swap
      // 0b71: aastore
      // 0b72: dup_x2
      // 0b73: dup_x2
      // 0b74: pop
      // 0b75: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b78: bipush 1
      // 0b79: swap
      // 0b7a: aastore
      // 0b7b: dup_x1
      // 0b7c: swap
      // 0b7d: bipush 0
      // 0b7e: swap
      // 0b7f: aastore
      // 0b80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39146 ]
      // 0b83: lload 2
      // 0b84: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b89: aload 46
      // 0b8b: iinc 69 1
      // 0b8e: ifnull 0aa6
      // 0b91: iload 49
      // 0b93: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4755 ]
      // 0b96: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39147 ]
      // 0b99: lload 2
      // 0b9a: lxor
      // 0b9b: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba0: iadd
      // 0ba1: i2d
      // 0ba2: dload 51
      // 0ba4: dmul
      // 0ba5: dstore 69
      // 0ba7: iload 50
      // 0ba9: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4756 ]
      // 0bac: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39148 ]
      // 0baf: lload 2
      // 0bb0: lxor
      // 0bb1: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb6: iadd
      // 0bb7: i2d
      // 0bb8: dload 51
      // 0bba: dmul
      // 0bbb: dstore 71
      // 0bbd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2300 ]
      // 0bc0: dload 51
      // 0bc2: dmul
      // 0bc3: dstore 73
      // 0bc5: aload 62
      // 0bc7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39149 ]
      // 0bca: lload 2
      // 0bcb: invokedynamic í (JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd0: dload 69
      // 0bd2: lload 24
      // 0bd4: dload 71
      // 0bd6: dload 69
      // 0bd8: dload 73
      // 0bda: dadd
      // 0bdb: dload 71
      // 0bdd: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2301 ]
      // 0be0: dload 51
      // 0be2: dmul
      // 0be3: dadd
      // 0be4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2302 ]
      // 0be7: dload 51
      // 0be9: dmul
      // 0bea: bipush 7
      // 0bec: anewarray 463
      // 0bef: dup_x2
      // 0bf0: dup_x2
      // 0bf1: pop
      // 0bf2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0bf5: bipush 6
      // 0bf7: swap
      // 0bf8: aastore
      // 0bf9: dup_x2
      // 0bfa: dup_x2
      // 0bfb: pop
      // 0bfc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0bff: bipush 5
      // 0c00: swap
      // 0c01: aastore
      // 0c02: dup_x2
      // 0c03: dup_x2
      // 0c04: pop
      // 0c05: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c08: bipush 4
      // 0c09: swap
      // 0c0a: aastore
      // 0c0b: dup_x2
      // 0c0c: dup_x2
      // 0c0d: pop
      // 0c0e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c11: bipush 3
      // 0c12: swap
      // 0c13: aastore
      // 0c14: dup_x2
      // 0c15: dup_x2
      // 0c16: pop
      // 0c17: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c1a: bipush 2
      // 0c1b: swap
      // 0c1c: aastore
      // 0c1d: dup_x2
      // 0c1e: dup_x2
      // 0c1f: pop
      // 0c20: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0c23: bipush 1
      // 0c24: swap
      // 0c25: aastore
      // 0c26: dup_x1
      // 0c27: swap
      // 0c28: bipush 0
      // 0c29: swap
      // 0c2a: aastore
      // 0c2b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39150 ]
      // 0c2e: lload 2
      // 0c2f: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c34: dload 73
      // 0c36: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2303 ]
      // 0c39: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2304 ]
      // 0c3c: aload 0
      // 0c3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39151 ]
      // 0c40: lload 2
      // 0c41: invokedynamic ï (Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c46: dload 55
      // 0c48: ddiv
      // 0c49: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39152 ]
      // 0c4c: lload 2
      // 0c4d: invokedynamic Á (DDJJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c52: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39153 ]
      // 0c55: lload 2
      // 0c56: invokedynamic Á (DDJJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5b: dmul
      // 0c5c: dstore 75
      // 0c5e: dload 75
      // 0c60: aload 46
      // 0c62: ifnonnull 0d24
      // 0c65: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2305 ]
      // 0c68: dcmpl
      // 0c69: ifle 0d11
      // 0c6c: goto 0c73
      // 0c6f: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c72: athrow
      // 0c73: aload 62
      // 0c75: aload 0
      // 0c76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39154 ]
      // 0c79: lload 2
      // 0c7a: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4T; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7f: lload 12
      // 0c81: bipush 1
      // 0c82: anewarray 463
      // 0c85: dup_x2
      // 0c86: dup_x2
      // 0c87: pop
      // 0c88: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0c8b: bipush 0
      // 0c8c: swap
      // 0c8d: aastore
      // 0c8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39155 ]
      // 0c91: lload 2
      // 0c92: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c97: dload 69
      // 0c99: lload 24
      // 0c9b: dload 71
      // 0c9d: dload 69
      // 0c9f: dload 75
      // 0ca1: dadd
      // 0ca2: dload 71
      // 0ca4: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2306 ]
      // 0ca7: dload 51
      // 0ca9: dmul
      // 0caa: dadd
      // 0cab: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2307 ]
      // 0cae: dload 51
      // 0cb0: dmul
      // 0cb1: dload 75
      // 0cb3: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2308 ]
      // 0cb6: ddiv
      // 0cb7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39156 ]
      // 0cba: lload 2
      // 0cbb: invokedynamic Á (DDJJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc0: bipush 7
      // 0cc2: anewarray 463
      // 0cc5: dup_x2
      // 0cc6: dup_x2
      // 0cc7: pop
      // 0cc8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ccb: bipush 6
      // 0ccd: swap
      // 0cce: aastore
      // 0ccf: dup_x2
      // 0cd0: dup_x2
      // 0cd1: pop
      // 0cd2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cd5: bipush 5
      // 0cd6: swap
      // 0cd7: aastore
      // 0cd8: dup_x2
      // 0cd9: dup_x2
      // 0cda: pop
      // 0cdb: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cde: bipush 4
      // 0cdf: swap
      // 0ce0: aastore
      // 0ce1: dup_x2
      // 0ce2: dup_x2
      // 0ce3: pop
      // 0ce4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0ce7: bipush 3
      // 0ce8: swap
      // 0ce9: aastore
      // 0cea: dup_x2
      // 0ceb: dup_x2
      // 0cec: pop
      // 0ced: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0cf0: bipush 2
      // 0cf1: swap
      // 0cf2: aastore
      // 0cf3: dup_x2
      // 0cf4: dup_x2
      // 0cf5: pop
      // 0cf6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0cf9: bipush 1
      // 0cfa: swap
      // 0cfb: aastore
      // 0cfc: dup_x1
      // 0cfd: swap
      // 0cfe: bipush 0
      // 0cff: swap
      // 0d00: aastore
      // 0d01: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39157 ]
      // 0d04: lload 2
      // 0d05: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0a: goto 0d11
      // 0d0d: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d10: athrow
      // 0d11: dload 73
      // 0d13: dload 73
      // 0d15: dload 59
      // 0d17: dmul
      // 0d18: dload 55
      // 0d1a: ddiv
      // 0d1b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39158 ]
      // 0d1e: lload 2
      // 0d1f: invokedynamic Á (DDJJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d24: dstore 77
      // 0d26: dload 77
      // 0d28: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2309 ]
      // 0d2b: dcmpl
      // 0d2c: ifle 0db4
      // 0d2f: aload 62
      // 0d31: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39159 ]
      // 0d34: lload 2
      // 0d35: invokedynamic í (JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3a: dload 69
      // 0d3c: dload 73
      // 0d3e: dadd
      // 0d3f: dload 77
      // 0d41: dsub
      // 0d42: dload 71
      // 0d44: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2310 ]
      // 0d47: dload 51
      // 0d49: dmul
      // 0d4a: dadd
      // 0d4b: lload 24
      // 0d4d: dup2_x2
      // 0d4e: pop2
      // 0d4f: dload 69
      // 0d51: dload 73
      // 0d53: dadd
      // 0d54: dload 71
      // 0d56: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2311 ]
      // 0d59: dload 51
      // 0d5b: dmul
      // 0d5c: dadd
      // 0d5d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2312 ]
      // 0d60: dload 51
      // 0d62: dmul
      // 0d63: bipush 7
      // 0d65: anewarray 463
      // 0d68: dup_x2
      // 0d69: dup_x2
      // 0d6a: pop
      // 0d6b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d6e: bipush 6
      // 0d70: swap
      // 0d71: aastore
      // 0d72: dup_x2
      // 0d73: dup_x2
      // 0d74: pop
      // 0d75: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d78: bipush 5
      // 0d79: swap
      // 0d7a: aastore
      // 0d7b: dup_x2
      // 0d7c: dup_x2
      // 0d7d: pop
      // 0d7e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d81: bipush 4
      // 0d82: swap
      // 0d83: aastore
      // 0d84: dup_x2
      // 0d85: dup_x2
      // 0d86: pop
      // 0d87: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d8a: bipush 3
      // 0d8b: swap
      // 0d8c: aastore
      // 0d8d: dup_x2
      // 0d8e: dup_x2
      // 0d8f: pop
      // 0d90: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0d93: bipush 2
      // 0d94: swap
      // 0d95: aastore
      // 0d96: dup_x2
      // 0d97: dup_x2
      // 0d98: pop
      // 0d99: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0d9c: bipush 1
      // 0d9d: swap
      // 0d9e: aastore
      // 0d9f: dup_x1
      // 0da0: swap
      // 0da1: bipush 0
      // 0da2: swap
      // 0da3: aastore
      // 0da4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39160 ]
      // 0da7: lload 2
      // 0da8: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dad: goto 0db4
      // 0db0: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0db3: athrow
      // 0db4: aload 0
      // 0db5: dload 57
      // 0db7: dload 59
      // 0db9: dadd
      // 0dba: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39161 ]
      // 0dbd: lload 2
      // 0dbe: invokedynamic Á (DJJ)J bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc3: l2i
      // 0dc4: lload 42
      // 0dc6: dup2_x1
      // 0dc7: pop2
      // 0dc8: bipush 2
      // 0dc9: anewarray 463
      // 0dcc: dup_x1
      // 0dcd: swap
      // 0dce: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dd1: bipush 1
      // 0dd2: swap
      // 0dd3: aastore
      // 0dd4: dup_x2
      // 0dd5: dup_x2
      // 0dd6: pop
      // 0dd7: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0dda: bipush 0
      // 0ddb: swap
      // 0ddc: aastore
      // 0ddd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39162 ]
      // 0de0: lload 2
      // 0de1: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de6: astore 79
      // 0de8: aload 62
      // 0dea: aload 79
      // 0dec: dload 69
      // 0dee: dload 73
      // 0df0: aload 0
      // 0df1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39163 ]
      // 0df4: lload 2
      // 0df5: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4O; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dfa: aload 62
      // 0dfc: aload 79
      // 0dfe: dload 53
      // 0e00: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2313 ]
      // 0e03: dmul
      // 0e04: lload 30
      // 0e06: bipush 4
      // 0e07: anewarray 463
      // 0e0a: dup_x2
      // 0e0b: dup_x2
      // 0e0c: pop
      // 0e0d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e10: bipush 3
      // 0e11: swap
      // 0e12: aastore
      // 0e13: dup_x2
      // 0e14: dup_x2
      // 0e15: pop
      // 0e16: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e19: bipush 2
      // 0e1a: swap
      // 0e1b: aastore
      // 0e1c: dup_x1
      // 0e1d: swap
      // 0e1e: bipush 1
      // 0e1f: swap
      // 0e20: aastore
      // 0e21: dup_x1
      // 0e22: swap
      // 0e23: bipush 0
      // 0e24: swap
      // 0e25: aastore
      // 0e26: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39164 ]
      // 0e29: lload 2
      // 0e2a: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2f: dsub
      // 0e30: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2314 ]
      // 0e33: ddiv
      // 0e34: dadd
      // 0e35: dload 71
      // 0e37: dload 51
      // 0e39: dadd
      // 0e3a: lload 40
      // 0e3c: dup2_x2
      // 0e3d: pop2
      // 0e3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39165 ]
      // 0e41: lload 2
      // 0e42: invokedynamic í (JJ)Ldev/krypton/2l; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e47: bipush 1
      // 0e48: dload 53
      // 0e4a: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2315 ]
      // 0e4d: dmul
      // 0e4e: bipush 7
      // 0e50: anewarray 463
      // 0e53: dup_x2
      // 0e54: dup_x2
      // 0e55: pop
      // 0e56: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e59: bipush 6
      // 0e5b: swap
      // 0e5c: aastore
      // 0e5d: dup_x1
      // 0e5e: swap
      // 0e5f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e62: bipush 5
      // 0e63: swap
      // 0e64: aastore
      // 0e65: dup_x1
      // 0e66: swap
      // 0e67: bipush 4
      // 0e68: swap
      // 0e69: aastore
      // 0e6a: dup_x2
      // 0e6b: dup_x2
      // 0e6c: pop
      // 0e6d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e70: bipush 3
      // 0e71: swap
      // 0e72: aastore
      // 0e73: dup_x2
      // 0e74: dup_x2
      // 0e75: pop
      // 0e76: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e79: bipush 2
      // 0e7a: swap
      // 0e7b: aastore
      // 0e7c: dup_x2
      // 0e7d: dup_x2
      // 0e7e: pop
      // 0e7f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e82: bipush 1
      // 0e83: swap
      // 0e84: aastore
      // 0e85: dup_x1
      // 0e86: swap
      // 0e87: bipush 0
      // 0e88: swap
      // 0e89: aastore
      // 0e8a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39166 ]
      // 0e8d: lload 2
      // 0e8e: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e93: pop2
      // 0e94: aload 62
      // 0e96: lload 14
      // 0e98: bipush 1
      // 0e99: anewarray 463
      // 0e9c: dup_x2
      // 0e9d: dup_x2
      // 0e9e: pop
      // 0e9f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0ea2: bipush 0
      // 0ea3: swap
      // 0ea4: aastore
      // 0ea5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39167 ]
      // 0ea8: lload 2
      // 0ea9: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eae: aload 61
      // 0eb0: aload 46
      // 0eb2: ifnonnull 0ef6
      // 0eb5: ifnonnull 0ef4
      // 0eb8: goto 0ebf
      // 0ebb: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ebe: athrow
      // 0ebf: aload 0
      // 0ec0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39168 ]
      // 0ec3: lload 2
      // 0ec4: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39169 ]
      // 0ecc: lload 2
      // 0ecd: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/UUID; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39170 ]
      // 0ed5: lload 2
      // 0ed6: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0edb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39171 ]
      // 0ede: lload 2
      // 0edf: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39172 ]
      // 0ee7: lload 2
      // 0ee8: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eed: goto 0f11
      // 0ef0: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ef3: athrow
      // 0ef4: aload 61
      // 0ef6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39173 ]
      // 0ef9: lload 2
      // 0efa: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_8685; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eff: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39174 ]
      // 0f02: lload 2
      // 0f03: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_12079$class_12081; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f08: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39175 ]
      // 0f0b: lload 2
      // 0f0c: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f11: astore 80
      // 0f13: aload 1
      // 0f14: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39176 ]
      // 0f17: lload 2
      // 0f18: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39177 ]
      // 0f20: lload 2
      // 0f21: invokedynamic í (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f26: aload 80
      // 0f28: iload 49
      // 0f2a: bipush 5
      // 0f2b: iadd
      // 0f2c: iload 50
      // 0f2e: bipush 5
      // 0f2f: iadd
      // 0f30: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 622 ]
      // 0f33: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 623 ]
      // 0f36: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4757 ]
      // 0f39: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39178 ]
      // 0f3c: lload 2
      // 0f3d: lxor
      // 0f3e: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f43: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4758 ]
      // 0f46: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39179 ]
      // 0f49: lload 2
      // 0f4a: lxor
      // 0f4b: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f50: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4759 ]
      // 0f53: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39180 ]
      // 0f56: lload 2
      // 0f57: lxor
      // 0f58: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4760 ]
      // 0f60: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39181 ]
      // 0f63: lload 2
      // 0f64: lxor
      // 0f65: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6a: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4761 ]
      // 0f6d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39182 ]
      // 0f70: lload 2
      // 0f71: lxor
      // 0f72: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f77: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4762 ]
      // 0f7a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39183 ]
      // 0f7d: lload 2
      // 0f7e: lxor
      // 0f7f: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f84: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39184 ]
      // 0f87: lload 2
      // 0f88: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8d: aload 1
      // 0f8e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39185 ]
      // 0f91: lload 2
      // 0f92: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f97: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39186 ]
      // 0f9a: lload 2
      // 0f9b: invokedynamic í (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa0: aload 80
      // 0fa2: iload 49
      // 0fa4: bipush 5
      // 0fa5: iadd
      // 0fa6: iload 50
      // 0fa8: bipush 5
      // 0fa9: iadd
      // 0faa: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 624 ]
      // 0fad: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 625 ]
      // 0fb0: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4763 ]
      // 0fb3: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39187 ]
      // 0fb6: lload 2
      // 0fb7: lxor
      // 0fb8: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fbd: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4764 ]
      // 0fc0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39188 ]
      // 0fc3: lload 2
      // 0fc4: lxor
      // 0fc5: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fca: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4765 ]
      // 0fcd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39189 ]
      // 0fd0: lload 2
      // 0fd1: lxor
      // 0fd2: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd7: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4766 ]
      // 0fda: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39190 ]
      // 0fdd: lload 2
      // 0fde: lxor
      // 0fdf: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe4: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4767 ]
      // 0fe7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39191 ]
      // 0fea: lload 2
      // 0feb: lxor
      // 0fec: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff1: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4768 ]
      // 0ff4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39192 ]
      // 0ff7: lload 2
      // 0ff8: lxor
      // 0ff9: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ffe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39193 ]
      // 1001: lload 2
      // 1002: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIFFIIIIIIJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1007: aload 0
      // 1008: aload 46
      // 100a: ifnonnull 117d
      // 100d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39194 ]
      // 1010: lload 2
      // 1011: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1016: lload 4
      // 1018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39195 ]
      // 101b: lload 2
      // 101c: invokedynamic ÿ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1021: ifeq 117c
      // 1024: goto 102b
      // 1027: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 102a: athrow
      // 102b: aload 1
      // 102c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39196 ]
      // 102f: lload 2
      // 1030: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1035: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39197 ]
      // 1038: lload 2
      // 1039: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103e: astore 81
      // 1040: bipush 0
      // 1041: istore 82
      // 1043: iload 82
      // 1045: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4769 ]
      // 1048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39198 ]
      // 104b: lload 2
      // 104c: lxor
      // 104d: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1052: if_icmpge 117c
      // 1055: aload 0
      // 1056: aload 0
      // 1057: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39199 ]
      // 105a: lload 2
      // 105b: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1060: lload 20
      // 1062: iload 82
      // 1064: bipush 3
      // 1065: anewarray 463
      // 1068: dup_x1
      // 1069: swap
      // 106a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 106d: bipush 2
      // 106e: swap
      // 106f: aastore
      // 1070: dup_x2
      // 1071: dup_x2
      // 1072: pop
      // 1073: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1076: bipush 1
      // 1077: swap
      // 1078: aastore
      // 1079: dup_x1
      // 107a: swap
      // 107b: bipush 0
      // 107c: swap
      // 107d: aastore
      // 107e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39200 ]
      // 1081: lload 2
      // 1082: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1087: astore 83
      // 1089: aload 46
      // 108b: ifnonnull 1259
      // 108e: aload 46
      // 1090: ifnonnull 1160
      // 1093: goto 109a
      // 1096: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1099: athrow
      // 109a: aload 83
      // 109c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39201 ]
      // 109f: lload 2
      // 10a0: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a5: ifeq 10b6
      // 10a8: goto 10af
      // 10ab: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10ae: athrow
      // 10af: goto 1174
      // 10b2: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10b5: athrow
      // 10b6: aload 81
      // 10b8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39202 ]
      // 10bb: lload 2
      // 10bc: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c1: pop
      // 10c2: aload 81
      // 10c4: iload 49
      // 10c6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4770 ]
      // 10c9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39203 ]
      // 10cc: lload 2
      // 10cd: lxor
      // 10ce: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d3: iadd
      // 10d4: iload 82
      // 10d6: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4771 ]
      // 10d9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39204 ]
      // 10dc: lload 2
      // 10dd: lxor
      // 10de: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e3: imul
      // 10e4: iadd
      // 10e5: i2f
      // 10e6: iload 50
      // 10e8: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4772 ]
      // 10eb: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39205 ]
      // 10ee: lload 2
      // 10ef: lxor
      // 10f0: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f5: iadd
      // 10f6: i2f
      // 10f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39206 ]
      // 10fa: lload 2
      // 10fb: invokedynamic ÿ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1100: pop
      // 1101: aload 81
      // 1103: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 626 ]
      // 1106: ldc_w c F bsm=dev/krypton/Constants.cf (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)F args=[ 627 ]
      // 1109: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39207 ]
      // 110c: lload 2
      // 110d: invokedynamic ÿ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1112: pop
      // 1113: aload 1
      // 1114: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39208 ]
      // 1117: lload 2
      // 1118: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111d: aload 83
      // 111f: bipush 0
      // 1120: bipush 0
      // 1121: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39209 ]
      // 1124: lload 2
      // 1125: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112a: aload 1
      // 112b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39210 ]
      // 112e: lload 2
      // 112f: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1134: aload 0
      // 1135: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39211 ]
      // 1138: lload 2
      // 1139: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_310; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39212 ]
      // 1141: lload 2
      // 1142: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1147: aload 83
      // 1149: bipush 0
      // 114a: bipush 0
      // 114b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39213 ]
      // 114e: lload 2
      // 114f: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1154: aload 81
      // 1156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39214 ]
      // 1159: lload 2
      // 115a: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115f: pop
      // 1160: goto 1174
      // 1163: astore 84
      // 1165: aload 81
      // 1167: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39215 ]
      // 116a: lload 2
      // 116b: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1170: pop
      // 1171: aload 84
      // 1173: athrow
      // 1174: iinc 82 1
      // 1177: aload 46
      // 1179: ifnull 1043
      // 117c: aload 0
      // 117d: aload 46
      // 117f: ifnonnull 11a8
      // 1182: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39216 ]
      // 1185: lload 2
      // 1186: invokedynamic ï (Ljava/lang/Object;JJ)Ldev/krypton/4j; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118b: lload 4
      // 118d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39217 ]
      // 1190: lload 2
      // 1191: invokedynamic ÿ (Ljava/lang/Object;JJJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1196: ifeq 1259
      // 1199: goto 11a0
      // 119c: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 119f: athrow
      // 11a0: aload 0
      // 11a1: goto 11a8
      // 11a4: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11a7: athrow
      // 11a8: lload 38
      // 11aa: bipush 1
      // 11ab: anewarray 463
      // 11ae: dup_x2
      // 11af: dup_x2
      // 11b0: pop
      // 11b1: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 11b4: bipush 0
      // 11b5: swap
      // 11b6: aastore
      // 11b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39218 ]
      // 11ba: lload 2
      // 11bb: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c0: bipush 0
      // 11c1: istore 81
      // 11c3: aload 0
      // 11c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39219 ]
      // 11c7: lload 2
      // 11c8: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11cd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39220 ]
      // 11d0: lload 2
      // 11d1: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d6: astore 82
      // 11d8: aload 82
      // 11da: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39221 ]
      // 11dd: lload 2
      // 11de: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e3: ifeq 1259
      // 11e6: aload 82
      // 11e8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39222 ]
      // 11eb: lload 2
      // 11ec: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f1: checkcast net/minecraft/class_2960
      // 11f4: astore 83
      // 11f6: aload 46
      // 11f8: aload 1
      // 11f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39223 ]
      // 11fc: lload 2
      // 11fd: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1202: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39224 ]
      // 1205: lload 2
      // 1206: invokedynamic í (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120b: aload 83
      // 120d: iload 49
      // 120f: iload 81
      // 1211: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4773 ]
      // 1214: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39225 ]
      // 1217: lload 2
      // 1218: lxor
      // 1219: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121e: imul
      // 121f: iadd
      // 1220: iload 50
      // 1222: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4774 ]
      // 1225: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39226 ]
      // 1228: lload 2
      // 1229: lxor
      // 122a: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122f: iadd
      // 1230: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4775 ]
      // 1233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39227 ]
      // 1236: lload 2
      // 1237: lxor
      // 1238: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123d: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4776 ]
      // 1240: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39228 ]
      // 1243: lload 2
      // 1244: lxor
      // 1245: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39229 ]
      // 124d: lload 2
      // 124e: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIIJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1253: iinc 81 1
      // 1256: ifnull 11d8
      // 1259: return
   }

   private String _/* $VF was: 4*/(Object[] param1) {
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
      // 04: checkcast java/lang/Double
      // 07: invokevirtual java/lang/Double.doubleValue ()D
      // 0a: dstore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 4
      // 16: pop
      // 17: getstatic dev/krypton/6h.b J
      // 1a: lload 4
      // 1c: lxor
      // 1d: lstore 4
      // 1f: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 22: astore 6
      // 24: dload 2
      // 25: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 2316 ]
      // 28: dmul
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39230 ]
      // 2c: lload 4
      // 2e: invokedynamic Á (DJJ)J bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33: l2i
      // 34: istore 7
      // 36: aload 6
      // 38: ifnonnull 66
      // 3b: iload 7
      // 3d: aload 0
      // 3e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39231 ]
      // 41: lload 4
      // 43: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: if_icmpeq dc
      // 4b: goto 52
      // 4e: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 51: athrow
      // 52: aload 0
      // 53: iload 7
      // 55: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39232 ]
      // 58: lload 4
      // 5a: invokedynamic ß (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: goto 66
      // 62: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 65: athrow
      // 66: aload 0
      // 67: new java/lang/StringBuilder
      // 6a: dup
      // 6b: invokespecial java/lang/StringBuilder.<init> ()V
      // 6e: iload 7
      // 70: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4777 ]
      // 73: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39233 ]
      // 76: lload 4
      // 78: lxor
      // 79: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: idiv
      // 7f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39234 ]
      // 82: lload 4
      // 84: invokedynamic ÿ (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 23176 ]
      // 8c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39235 ]
      // 8f: lload 4
      // 91: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: iload 7
      // 98: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4778 ]
      // 9b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39236 ]
      // 9e: lload 4
      // a0: lxor
      // a1: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: irem
      // a7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39237 ]
      // aa: lload 4
      // ac: invokedynamic Á (IJJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39238 ]
      // b4: lload 4
      // b6: invokedynamic ÿ (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ldc_w c Ljava/lang/String; bsm=dev/krypton/Constants.cs (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/String; args=[ 23177 ]
      // be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39239 ]
      // c1: lload 4
      // c3: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39240 ]
      // cb: lload 4
      // cd: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39241 ]
      // d5: lload 4
      // d7: invokedynamic ß (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: aload 0
      // dd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39242 ]
      // e0: lload 4
      // e2: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7: areturn
   }

   private String _/* $VF was: 2*/(Object[] param1) {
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
      // 04: checkcast java/lang/Integer
      // 07: invokevirtual java/lang/Integer.intValue ()I
      // 0a: istore 2
      // 0b: dup
      // 0c: bipush 1
      // 0d: aaload
      // 0e: checkcast java/lang/Long
      // 11: invokevirtual java/lang/Long.longValue ()J
      // 14: lstore 3
      // 15: pop
      // 16: getstatic dev/krypton/6h.b J
      // 19: lload 3
      // 1a: lxor
      // 1b: lstore 3
      // 1c: iload 2
      // 1d: aload 0
      // 1e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39243 ]
      // 21: lload 3
      // 22: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: if_icmpeq 9b
      // 2a: aload 0
      // 2b: iload 2
      // 2c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39244 ]
      // 2f: lload 3
      // 30: invokedynamic ß (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: aload 0
      // 36: iload 2
      // 37: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4779 ]
      // 3a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39245 ]
      // 3d: lload 3
      // 3e: lxor
      // 3f: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: if_icmpne 62
      // 47: goto 4e
      // 4a: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4d: athrow
      // 4e: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4780 ]
      // 51: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39246 ]
      // 54: lload 3
      // 55: lxor
      // 56: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6h.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: goto 92
      // 5e: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 61: athrow
      // 62: new java/lang/StringBuilder
      // 65: dup
      // 66: invokespecial java/lang/StringBuilder.<init> ()V
      // 69: iload 2
      // 6a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39247 ]
      // 6d: lload 3
      // 6e: invokedynamic ÿ (Ljava/lang/Object;IJJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4781 ]
      // 76: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39248 ]
      // 79: lload 3
      // 7a: lxor
      // 7b: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6h.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39249 ]
      // 83: lload 3
      // 84: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39250 ]
      // 8c: lload 3
      // 8d: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39251 ]
      // 95: lload 3
      // 96: invokedynamic ß (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: aload 0
      // 9c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39252 ]
      // 9f: lload 3
      // a0: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: areturn
   }

   private String _/* $VF was: 7*/(Object[] var1) {
      int var4 = (Integer)var1[1];
      long var2 = (Long)var1[0];
      var2 = b ^ var2;

      try {
         if (var4 != g<"ï">(this, (long)Constants.cl<"c",39253>(), var2)) {
            g<"ß">(this, var4, (long)Constants.cl<"c",39254>(), var2);
            g<"ß">(
               this,
               g<"ÿ">(
                  g<"ÿ">(
                     g<"ÿ">(new StringBuilder(), var4, (long)Constants.cl<"c",39255>(), var2),
                     a<"q">((int)Constants.ci<"c",4782>(), (long)Constants.cl<"c",39256>() ^ var2),
                     (long)Constants.cl<"c",39257>(),
                     var2
                  ),
                  (long)Constants.cl<"c",39258>(),
                  var2
               ),
               (long)Constants.cl<"c",39259>(),
               var2
            );
         }
      } catch (2Q var5) {
         throw a(var5);
      }

      return g<"ï">(this, (long)Constants.cl<"c",39260>(), var2);
   }

   private String _/* $VF was: 0*/(Object[] param1) {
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
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 4
      // 00c: dup
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast dev/krypton/3h
      // 012: astore 9
      // 014: dup
      // 015: bipush 2
      // 016: aaload
      // 017: checkcast net/minecraft/class_1657
      // 01a: astore 6
      // 01c: dup
      // 01d: bipush 1
      // 01e: aaload
      // 01f: checkcast java/lang/Long
      // 022: invokevirtual java/lang/Long.longValue ()J
      // 025: lstore 7
      // 027: dup
      // 028: bipush 3
      // 029: aaload
      // 02a: checkcast java/lang/Double
      // 02d: invokevirtual java/lang/Double.doubleValue ()D
      // 030: dstore 2
      // 031: pop
      // 032: getstatic dev/krypton/6h.b J
      // 035: lload 7
      // 037: lxor
      // 038: lstore 7
      // 03a: lload 7
      // 03c: dup2
      // 03d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39261 ]
      // 040: lxor
      // 041: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39262 ]
      // 044: land
      // 045: lstore 10
      // 047: dup2
      // 048: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39263 ]
      // 04b: lxor
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39264 ]
      // 04f: land
      // 050: lstore 12
      // 052: pop2
      // 053: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 056: astore 14
      // 058: lload 12
      // 05a: bipush 1
      // 05b: anewarray 463
      // 05e: dup_x2
      // 05f: dup_x2
      // 060: pop
      // 061: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 064: bipush 0
      // 065: swap
      // 066: aastore
      // 067: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39265 ]
      // 06a: lload 7
      // 06c: invokedynamic Á (Ljava/lang/Object;JJ)J bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: lstore 15
      // 073: aload 14
      // 075: ifnonnull 161
      // 078: aload 0
      // 079: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39266 ]
      // 07c: lload 7
      // 07e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39267 ]
      // 081: lcmp
      // 082: ifge 13e
      // 085: lload 7
      // 087: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: aload 6
      // 08e: if_acmpne 12e
      // 091: goto 098
      // 094: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 097: athrow
      // 098: aload 0
      // 099: aload 14
      // 09b: ifnonnull 155
      // 09e: goto 0a5
      // 0a1: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0a4: athrow
      // 0a5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39268 ]
      // 0a8: lload 7
      // 0aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39269 ]
      // 0ad: lcmp
      // 0ae: ifge 13e
      // 0b1: lload 7
      // 0b3: invokedynamic ï (Ljava/lang/Object;JJ)J bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: lload 15
      // 0ba: lcmp
      // 0bb: ifne 12e
      // 0be: goto 0c5
      // 0c1: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: aload 14
      // 0c8: ifnonnull 155
      // 0cb: goto 0d2
      // 0ce: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d1: athrow
      // 0d2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39270 ]
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39271 ]
      // 0d8: lload 7
      // 0da: lcmp
      // 0db: iflt 13e
      // 0de: lload 7
      // 0e0: invokedynamic ï (Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: dload 2
      // 0e6: dcmpl
      // 0e7: ifne 12e
      // 0ea: goto 0f1
      // 0ed: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: aload 14
      // 0f4: ifnonnull 155
      // 0f7: goto 0fe
      // 0fa: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0fd: athrow
      // 0fe: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39272 ]
      // 101: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39273 ]
      // 104: lload 7
      // 106: lcmp
      // 107: iflt 13e
      // 10a: lload 7
      // 10c: invokedynamic ï (Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: dload 4
      // 113: dcmpl
      // 114: ifne 12e
      // 117: goto 11e
      // 11a: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 11d: athrow
      // 11e: aload 0
      // 11f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39274 ]
      // 122: lload 7
      // 124: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: areturn
      // 12a: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12d: athrow
      // 12e: aload 0
      // 12f: aload 6
      // 131: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39275 ]
      // 134: lload 7
      // 136: invokedynamic ß (Ljava/lang/Object;Lnet/minecraft/class_1657;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 0
      // 13c: lload 15
      // 13e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39276 ]
      // 141: lload 7
      // 143: invokedynamic ß (Ljava/lang/Object;JJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 0
      // 149: dload 2
      // 14a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39277 ]
      // 14d: lload 7
      // 14f: invokedynamic ß (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 0
      // 155: dload 4
      // 157: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39278 ]
      // 15a: lload 7
      // 15c: invokedynamic ß (Ljava/lang/Object;DJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: aload 6
      // 163: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39279 ]
      // 166: lload 7
      // 168: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39280 ]
      // 170: lload 7
      // 172: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: astore 17
      // 179: aload 0
      // 17a: lload 7
      // 17c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39281 ]
      // 17f: lcmp
      // 180: ifgt 1e7
      // 183: aload 14
      // 185: ifnonnull 1e7
      // 188: aload 17
      // 18a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39282 ]
      // 18d: lload 7
      // 18f: invokedynamic ß (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 9
      // 196: aload 0
      // 197: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39283 ]
      // 19a: lload 7
      // 19c: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: lload 10
      // 1a3: dload 2
      // 1a4: bipush 3
      // 1a5: anewarray 463
      // 1a8: dup_x2
      // 1a9: dup_x2
      // 1aa: pop
      // 1ab: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1ae: bipush 2
      // 1af: swap
      // 1b0: aastore
      // 1b1: dup_x2
      // 1b2: dup_x2
      // 1b3: pop
      // 1b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1b7: bipush 1
      // 1b8: swap
      // 1b9: aastore
      // 1ba: dup_x1
      // 1bb: swap
      // 1bc: bipush 0
      // 1bd: swap
      // 1be: aastore
      // 1bf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39284 ]
      // 1c2: lload 7
      // 1c4: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: dload 4
      // 1cb: dcmpg
      // 1cc: ifgt 1e6
      // 1cf: goto 1d6
      // 1d2: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1d5: athrow
      // 1d6: aload 0
      // 1d7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39285 ]
      // 1da: lload 7
      // 1dc: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: areturn
      // 1e2: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 1e5: athrow
      // 1e6: aload 0
      // 1e7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39286 ]
      // 1ea: lload 7
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39287 ]
      // 1ef: lcmp
      // 1f0: ifgt 32a
      // 1f3: lload 7
      // 1f5: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39288 ]
      // 1fd: lload 7
      // 1ff: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ifne 2dd
      // 207: aload 9
      // 209: new java/lang/StringBuilder
      // 20c: dup
      // 20d: invokespecial java/lang/StringBuilder.<init> ()V
      // 210: aload 0
      // 211: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39289 ]
      // 214: lload 7
      // 216: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39290 ]
      // 21e: lload 7
      // 220: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4783 ]
      // 228: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39291 ]
      // 22b: lload 7
      // 22d: lxor
      // 22e: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6h.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39292 ]
      // 236: lload 7
      // 238: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39293 ]
      // 240: lload 7
      // 242: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: lload 10
      // 249: dload 2
      // 24a: bipush 3
      // 24b: anewarray 463
      // 24e: dup_x2
      // 24f: dup_x2
      // 250: pop
      // 251: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 254: bipush 2
      // 255: swap
      // 256: aastore
      // 257: dup_x2
      // 258: dup_x2
      // 259: pop
      // 25a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 25d: bipush 1
      // 25e: swap
      // 25f: aastore
      // 260: dup_x1
      // 261: swap
      // 262: bipush 0
      // 263: swap
      // 264: aastore
      // 265: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39294 ]
      // 268: lload 7
      // 26a: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: dload 4
      // 271: dcmpl
      // 272: ifle 2dd
      // 275: goto 27c
      // 278: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 27b: athrow
      // 27c: aload 0
      // 27d: aload 0
      // 27e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39295 ]
      // 281: lload 7
      // 283: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: bipush 0
      // 289: aload 0
      // 28a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39296 ]
      // 28d: lload 7
      // 28f: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: aload 0
      // 295: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39297 ]
      // 298: lload 7
      // 29a: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39298 ]
      // 2a2: lload 7
      // 2a4: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: bipush -1
      // 2aa: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39299 ]
      // 2ad: lload 7
      // 2af: invokedynamic ÿ (Ljava/lang/Object;IIJJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39300 ]
      // 2b7: lload 7
      // 2b9: invokedynamic ÿ (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39301 ]
      // 2c1: lload 7
      // 2c3: invokedynamic ß (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: aload 14
      // 2ca: ifnull 1e6
      // 2cd: lload 7
      // 2cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39302 ]
      // 2d2: lcmp
      // 2d3: ifge 326
      // 2d6: goto 2dd
      // 2d9: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2dc: athrow
      // 2dd: new java/lang/StringBuilder
      // 2e0: dup
      // 2e1: invokespecial java/lang/StringBuilder.<init> ()V
      // 2e4: aload 0
      // 2e5: dup_x1
      // 2e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39303 ]
      // 2e9: lload 7
      // 2eb: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39304 ]
      // 2f3: lload 7
      // 2f5: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4784 ]
      // 2fd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39305 ]
      // 300: lload 7
      // 302: lxor
      // 303: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6h.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39306 ]
      // 30b: lload 7
      // 30d: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39307 ]
      // 315: lload 7
      // 317: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39308 ]
      // 31f: lload 7
      // 321: invokedynamic ß (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: aload 0
      // 327: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39309 ]
      // 32a: lload 7
      // 32c: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: areturn
   }

   private class_1799 _/* $VF was: 1*/(Object[] var1) {
      int var3 = (Integer)var1[2];
      class_1657 var2 = (class_1657)var1[0];
      long var4 = (Long)var1[1];
      var4 = b ^ var4;

      try {
         switch (var3) {
            case 0:
               return g<"ÿ">(var2, (long)Constants.cl<"c",39310>(), var4);
            case 1:
               return g<"ÿ">(var2, g<"í">((long)Constants.cl<"c",39311>(), var4), (long)Constants.cl<"c",39312>(), var4);
            case 2:
               return g<"ÿ">(var2, g<"í">((long)Constants.cl<"c",39313>(), var4), (long)Constants.cl<"c",39314>(), var4);
            case 3:
               return g<"ÿ">(var2, g<"í">((long)Constants.cl<"c",39315>(), var4), (long)Constants.cl<"c",39316>(), var4);
            case 4:
               return g<"ÿ">(var2, g<"í">((long)Constants.cl<"c",39317>(), var4), (long)Constants.cl<"c",39318>(), var4);
         }
      } catch (2Q var6) {
         throw a(var6);
      }

      return g<"ÿ">(var2, (long)Constants.cl<"c",39319>(), var4);
   }

   private void _X/* $VF was: 3X*/(Object[] param1) {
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
      // 00c: getstatic dev/krypton/6h.b J
      // 00f: lload 2
      // 010: lxor
      // 011: lstore 2
      // 012: lload 2
      // 013: dup2
      // 014: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39320 ]
      // 017: lxor
      // 018: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39321 ]
      // 01b: land
      // 01c: dup2
      // 01d: bipush 48
      // 01f: lushr
      // 020: l2i
      // 021: istore 4
      // 023: dup2
      // 024: bipush 16
      // 026: lshl
      // 027: bipush 32
      // 029: lushr
      // 02a: l2i
      // 02b: istore 5
      // 02d: dup2
      // 02e: bipush 48
      // 030: lshl
      // 031: bipush 48
      // 033: lushr
      // 034: l2i
      // 035: istore 6
      // 037: pop2
      // 038: pop2
      // 039: aload 0
      // 03a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39322 ]
      // 03d: lload 2
      // 03e: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39323 ]
      // 046: lload 2
      // 047: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39324 ]
      // 04f: lload 2
      // 050: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: istore 8
      // 057: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 05a: aload 0
      // 05b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39325 ]
      // 05e: lload 2
      // 05f: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39326 ]
      // 067: lload 2
      // 068: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39327 ]
      // 070: lload 2
      // 071: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: astore 9
      // 078: astore 7
      // 07a: aload 9
      // 07c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39328 ]
      // 07f: lload 2
      // 080: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: ifeq 0d4
      // 088: aload 9
      // 08a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39329 ]
      // 08d: lload 2
      // 08e: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: checkcast net/minecraft/class_1293
      // 096: astore 10
      // 098: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4785 ]
      // 09b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39330 ]
      // 09e: lload 2
      // 09f: lxor
      // 0a0: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: lload 2
      // 0a6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39331 ]
      // 0a9: lcmp
      // 0aa: ifgt 0cd
      // 0ad: iload 8
      // 0af: aload 7
      // 0b1: ifnonnull 0e8
      // 0b4: imul
      // 0b5: aload 10
      // 0b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39332 ]
      // 0ba: lload 2
      // 0bb: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39333 ]
      // 0c3: lload 2
      // 0c4: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
      // 0cc: iadd
      // 0cd: istore 8
      // 0cf: aload 7
      // 0d1: ifnull 07a
      // 0d4: lload 2
      // 0d5: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39334 ]
      // 0d8: lcmp
      // 0d9: ifge 10b
      // 0dc: iload 8
      // 0de: aload 0
      // 0df: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39335 ]
      // 0e2: lload 2
      // 0e3: invokedynamic ï (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: if_icmpne 0ec
      // 0eb: return
      // 0ec: aload 0
      // 0ed: iload 8
      // 0ef: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39336 ]
      // 0f2: lload 2
      // 0f3: invokedynamic ß (Ljava/lang/Object;IJJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: aload 0
      // 0f9: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39337 ]
      // 0fc: lload 2
      // 0fd: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39338 ]
      // 105: lload 2
      // 106: invokedynamic ÿ (Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: aload 0
      // 10c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39339 ]
      // 10f: lload 2
      // 110: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_1657; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39340 ]
      // 118: lload 2
      // 119: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Collection; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39341 ]
      // 121: lload 2
      // 122: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: astore 9
      // 129: aload 9
      // 12b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39342 ]
      // 12e: lload 2
      // 12f: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ifeq 231
      // 137: aload 9
      // 139: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39343 ]
      // 13c: lload 2
      // 13d: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: checkcast net/minecraft/class_1293
      // 145: astore 10
      // 147: aload 0
      // 148: aload 7
      // 14a: ifnonnull 1b1
      // 14d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39344 ]
      // 150: lload 2
      // 151: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39345 ]
      // 159: lload 2
      // 15a: invokedynamic ÿ (Ljava/lang/Object;JJ)I bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4786 ]
      // 162: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39346 ]
      // 165: lload 2
      // 166: lxor
      // 167: invokedynamic g (IJ)I bsm=dev/krypton/6h.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: if_icmplt 17d
      // 16f: goto 176
      // 172: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 175: athrow
      // 176: goto 231
      // 179: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 17c: athrow
      // 17d: aload 10
      // 17f: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39347 ]
      // 182: lload 2
      // 183: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39348 ]
      // 18b: lload 2
      // 18c: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: iload 4
      // 193: i2c
      // 194: iload 5
      // 196: iload 6
      // 198: i2s
      // 199: invokedynamic apply (CIS)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, dev/krypton/6h.3 (CISLnet/minecraft/class_5321;)Lnet/minecraft/class_2960;, (Lnet/minecraft/class_5321;)Lnet/minecraft/class_2960; ]
      // 19e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39349 ]
      // 1a1: lload 2
      // 1a2: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aconst_null
      // 1a8: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39350 ]
      // 1ab: lload 2
      // 1ac: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: checkcast net/minecraft/class_2960
      // 1b4: astore 11
      // 1b6: lload 2
      // 1b7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39351 ]
      // 1ba: lcmp
      // 1bb: ifgt 225
      // 1be: aload 11
      // 1c0: ifnull 22c
      // 1c3: aload 0
      // 1c4: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39352 ]
      // 1c7: lload 2
      // 1c8: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: aload 11
      // 1cf: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39353 ]
      // 1d2: lload 2
      // 1d3: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: new java/lang/StringBuilder
      // 1db: dup
      // 1dc: invokespecial java/lang/StringBuilder.<init> ()V
      // 1df: ldc_w c I bsm=dev/krypton/Constants.ci (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)I args=[ 4787 ]
      // 1e2: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39354 ]
      // 1e5: lload 2
      // 1e6: lxor
      // 1e7: invokedynamic q (IJ)Ljava/lang/String; bsm=dev/krypton/6h.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39355 ]
      // 1ef: lload 2
      // 1f0: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: aload 11
      // 1f7: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39356 ]
      // 1fa: lload 2
      // 1fb: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39357 ]
      // 203: lload 2
      // 204: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39358 ]
      // 20c: lload 2
      // 20d: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39359 ]
      // 215: lload 2
      // 216: invokedynamic Á (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39360 ]
      // 21e: lload 2
      // 21f: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: pop
      // 225: goto 22c
      // 228: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 22b: athrow
      // 22c: aload 7
      // 22e: ifnull 129
      // 231: return
   }

   @3T
   public void _/* $VF was: 8*/(2i param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic dev/krypton/6h.b J
      // 03: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39361 ]
      // 06: lxor
      // 07: lstore 2
      // 08: invokestatic dev/krypton/7G.1 ()[Ldev/krypton/0Z;
      // 0b: astore 4
      // 0d: aload 1
      // 0e: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39362 ]
      // 11: lload 2
      // 12: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: astore 6
      // 19: aload 6
      // 1b: aload 4
      // 1d: ifnonnull 36
      // 20: instanceof net/minecraft/class_2824
      // 23: ifeq 4e
      // 26: goto 2d
      // 29: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2c: athrow
      // 2d: aload 6
      // 2f: goto 36
      // 32: invokestatic dev/krypton/6h.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 35: athrow
      // 36: checkcast net/minecraft/class_2824
      // 39: astore 5
      // 3b: aload 5
      // 3d: new dev/krypton/9H
      // 40: dup
      // 41: aload 0
      // 42: invokespecial dev/krypton/9H.<init> (Ldev/krypton/6h;)V
      // 45: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 39363 ]
      // 48: lload 2
      // 49: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=dev/krypton/6h.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: return
   }

   private static class_2960 _/* $VF was: 3*/(char var0, int var1, short var2, class_5321 var3) {
      long var4 = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ b;
      return g<"ÿ">(var3, (long)Constants.cl<"c",39364>(), var4);
   }

   static class_310 _/* $VF was: 3*/(Object[] var0) {
      int var2 = (Integer)var0[2];
      int var3 = (Integer)var0[3];
      6h var4 = (6h)var0[1];
      int var1 = (Integer)var0[0];
      long var5 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ b;
      return g<"ï">(var4, (long)Constants.cl<"c",39365>(), var5);
   }

   static class_310 _/* $VF was: 4*/(Object[] var0) {
      6h var1 = (6h)var0[1];
      long var2 = (Long)var0[0];
      var2 = b ^ var2;
      return g<"ï">(var1, (long)Constants.cl<"c",39366>(), var2);
   }

   static class_310 _/* $VF was: 9*/(Object[] var0) {
      long var2 = (Long)var0[1];
      6h var1 = (6h)var0[0];
      var2 = b ^ var2;
      return g<"ï">(var1, (long)Constants.cl<"c",39367>(), var2);
   }

   static class_310 _/* $VF was: 0*/(Object[] var0) {
      6h var3 = (6h)var0[0];
      long var1 = (Long)var0[1];
      var1 = b ^ var1;
      return g<"ï">(var3, (long)Constants.cl<"c",39368>(), var1);
   }

   static {
      a.b804821ee8d998c32.a.init(6h.class, 173);
      long var31 = b ^ 77669254255349L;
      long var33 = (var31 ^ 144399000680617447L) & 9068180282178624474L;
      long var35 = (var31 ^ 2810928747082112881L) & -3432310814361125521L;
      b();
      Cipher var22;
      Cipher var10000 = var22 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var23 = 1; var23 < 8; var23++) {
         var10003[var23] = (byte)(var31 << var23 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var29 = new String[8];
      int var27 = 0;
      String var26 = "ðÂ.kêxÄÄû/W¬2½3¶\u0010þ\u0094È¦ò&êIw\tUÆ¨|üñ\u0010\u0012\u0094©\u0094ßß½x\u0002Í\u0090Õäì\u0094É\u0010\u008dy\u0003ýíD{\u0011À\u000féb´v_\u0014\u0010M¢¸9@)\\ùfT!z\u0094C¾Ö \u0014\u0098Ï¾ÃhbéÔ1!\u00008z\u0001Yý¥\to<4ë\u0017Þ¦QPD\u009b\u0095\u001f";
      int var28 = "ðÂ.kêxÄÄû/W¬2½3¶\u0010þ\u0094È¦ò&êIw\tUÆ¨|üñ\u0010\u0012\u0094©\u0094ßß½x\u0002Í\u0090Õäì\u0094É\u0010\u008dy\u0003ýíD{\u0011À\u000féb´v_\u0014\u0010M¢¸9@)\\ùfT!z\u0094C¾Ö \u0014\u0098Ï¾ÃhbéÔ1!\u00008z\u0001Yý¥\to<4ë\u0017Þ¦QPD\u009b\u0095\u001f"
         .length();
      char var25 = 16;
      int var39 = -1;

      label72:
      while (true) {
         String var40 = var26.substring(++var39, var39 + var25);
         int var10001 = -1;

         while (true) {
            byte[] var30 = var22.doFinal(var40.getBytes("ISO-8859-1"));
            String var54 = a(var30).intern();
            switch (var10001) {
               case 0:
                  var29[var27++] = var54;
                  if ((var39 += var25) >= var28) {
                     c = var29;
                     d = new String[8];
                     k = new HashMap(13);
                     Cipher var11;
                     var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var12 = 1; var12 < 8; var12++) {
                        var10003[var12] = (byte)(var31 << var12 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[56];
                     int var14 = 0;
                     String var15 = "µ\u0004ÎÇü¯rz´ç\u0090¾\f\u0099\u009fæiçAUYsK\\_\u0016ª\\\u0012³\u00812Ã\u009e}Ä*\u001c¤uñýrÙ«^ôªYÛxtºkf\u009c\u009fc+\u0081\u009a³{¡í¤î\u009chs¯ï\u000bå¨\u0091¿\u001d\u0094¤@5\u0094_]Xg!=\u0003áÔº\u001f\bÆ}\u009b\u0088ñ\u0097Ë\u008e\u0001H¥§³P\u009f\u0085\u0005-3Ý¼ñ\u0004\bÛß¶ümÙ\u0089«Dê°åQç\u0099f\u0093yÇ\u0000âp¸ó\u0089\u0082IV\u0010_þ/\u0097fx\u008e\u0086\u0094¤á¸LWL^\u0086¸\u00909ºöë]Qö×\u0016\u008b\u0092½qxÍIp~ÒQÕÅâ´\u0095Å\u001fgB5ÂÕ:¤I\u009b1v\u009aü\u001eËWD¢,«º\u001e,\u0090s\u00036ÛÌö\u0092^x¡\u0007_\u0084÷\u001fsðâé!¦þy5Ï]nPÿQo$\u0084ç/:¾cÝ\u0019úu&S¾íâ\u0085!Á-\u008bÂ©\u009c4\u0000m£\u0083JXÐÖßDêñÐ1qÁmZ*ä\u0088åÅÆð>åØ/ßâ÷\u00941©ÿ=\u0095<§ÂtÜ©\u0015+\u0006\u009câ\u0005?¤\u001b\u009e\u008a\u0007ß¢î\u001bÓC5¦F\u008e¼/D\u0099\u0084\r\u0095\u0011=ÿ\u0092×ÉÚð\u0014¤\u001cF\u0099Ýà³~òß»P=Sð\u0014_xqh£ñ\u0011\u0095\u008bÐ\u0013\u0004\u00849\u0082¶\u0018Ã\"\u0019¿iâ/gJ\u0086Ñ\u0087Î´\u0017bÄÉ±\u0004qüáziDætºÁÝËPe¥|Xù»K\u0014H#";
                     int var16 = "µ\u0004ÎÇü¯rz´ç\u0090¾\f\u0099\u009fæiçAUYsK\\_\u0016ª\\\u0012³\u00812Ã\u009e}Ä*\u001c¤uñýrÙ«^ôªYÛxtºkf\u009c\u009fc+\u0081\u009a³{¡í¤î\u009chs¯ï\u000bå¨\u0091¿\u001d\u0094¤@5\u0094_]Xg!=\u0003áÔº\u001f\bÆ}\u009b\u0088ñ\u0097Ë\u008e\u0001H¥§³P\u009f\u0085\u0005-3Ý¼ñ\u0004\bÛß¶ümÙ\u0089«Dê°åQç\u0099f\u0093yÇ\u0000âp¸ó\u0089\u0082IV\u0010_þ/\u0097fx\u008e\u0086\u0094¤á¸LWL^\u0086¸\u00909ºöë]Qö×\u0016\u008b\u0092½qxÍIp~ÒQÕÅâ´\u0095Å\u001fgB5ÂÕ:¤I\u009b1v\u009aü\u001eËWD¢,«º\u001e,\u0090s\u00036ÛÌö\u0092^x¡\u0007_\u0084÷\u001fsðâé!¦þy5Ï]nPÿQo$\u0084ç/:¾cÝ\u0019úu&S¾íâ\u0085!Á-\u008bÂ©\u009c4\u0000m£\u0083JXÐÖßDêñÐ1qÁmZ*ä\u0088åÅÆð>åØ/ßâ÷\u00941©ÿ=\u0095<§ÂtÜ©\u0015+\u0006\u009câ\u0005?¤\u001b\u009e\u008a\u0007ß¢î\u001bÓC5¦F\u008e¼/D\u0099\u0084\r\u0095\u0011=ÿ\u0092×ÉÚð\u0014¤\u001cF\u0099Ýà³~òß»P=Sð\u0014_xqh£ñ\u0011\u0095\u008bÐ\u0013\u0004\u00849\u0082¶\u0018Ã\"\u0019¿iâ/gJ\u0086Ñ\u0087Î´\u0017bÄÉ±\u0004qüáziDætºÁÝËPe¥|Xù»K\u0014H#"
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
                                    i = var17;
                                    j = new Integer[56];
                                    q = new HashMap(13);
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[3];
                                    int var3 = 0;
                                    String var4 = " ë%¥¨øÒ\tkf\u00ad¦à±¼\u008fÔU\u0018\u0014Õ7\u0093e";
                                    int var5 = " ë%¥¨øÒ\tkf\u00ad¦à±¼\u008fÔU\u0018\u0014Õ7\u0093e".length();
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

                                    o = var6;
                                    p = new Long[3];
                                    6 = e<"j">(25947, var31 ^ 2350043276136267810L);
                                    8E = new 2l(
                                       c<"g">(30265, 4150129350309853246L ^ var31),
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(9033, 2909275155867954532L ^ var31),
                                       var35
                                    );
                                    88 = new 2l(
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(7457, 4808033870216155956L ^ var31),
                                       var35
                                    );
                                    8Z = new 2l(
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(5465, 1972190838940097392L ^ var31),
                                       c<"g">(8451, 7359746849979854647L ^ var31),
                                       var35
                                    );
                                    8H = new 2l(
                                       c<"g">(9771, 5744642955198490625L ^ var31),
                                       c<"g">(11276, 4480669454021321231L ^ var31),
                                       var33,
                                       c<"g">(21011, 3276482186316323880L ^ var31)
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var43[var10001] = var66;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "\u0082ðé\u0080}Z4·¨\u008e\u008aÅ\fb·y";
                                 var16 = "\u0082ðé\u0080}Z4·¨\u008e\u008aÅ\fb·y".length();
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

                  var26 = "\u008fõ\f\u0094Ë\u0018\u0001v;G\u0087:F\u0016\u0002·~=\u0016¡îÈ'\\9\u009ff\u009f?1æÎ ·\u001adójã/I2¬\u008bäè*øg\u0090ÐÜv\u001cv\u008b*ü\u0097/á\u0085#Ñ<";
                  var28 = "\u008fõ\f\u0094Ë\u0018\u0001v;G\u0087:F\u0016\u0002·~=\u0016¡îÈ'\\9\u009ff\u009f?1æÎ ·\u001adójã/I2¬\u008bäè*øg\u0090ÐÜv\u001cv\u008b*ü\u0097/á\u0085#Ñ<"
                     .length();
                  var25 = ' ';
                  var39 = -1;
            }

            var40 = var26.substring(++var39, var39 + var25);
            var10001 = 0;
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
         if ((var5 = (int)Constants.ci<"c",4788>() & var0[var4]) < 192) {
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
      int var5 = var0 ^ (int)(var1 & (long)Constants.cl<"c",39369>()) ^ (int)Constants.ci<"c",4789>();
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",23178>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23179>()),
                  new IvParameterSpec(new byte[8])
               };
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException((String)Constants.cs<"c",23180>(), var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes((String)Constants.cs<"c",23181>());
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
            (String)Constants.cs<"c",23182>() + (String)Constants.cs<"c",23183>() + var1 + (String)Constants.cs<"c",23184>() + var2.toString(), var5
         );
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",39370>()) ^ (int)Constants.ci<"c",4790>();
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
                  Cipher.getInstance((String)Constants.cs<"c",23185>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23186>()),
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
            throw new RuntimeException((String)Constants.cs<"c",23187>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",4791>()) << 24
            | (var10[5] & (int)Constants.ci<"c",4792>()) << 16
            | (var10[6] & (int)Constants.ci<"c",4793>()) << 8
            | var10[7] & (int)Constants.ci<"c",4794>();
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
            (String)Constants.cs<"c",23188>() + (String)Constants.cs<"c",23189>() + var1 + (String)Constants.cs<"c",23190>() + var2.toString(), var5
         );
      }
   }

   private static long e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",39371>()) ^ (int)Constants.ci<"c",4795>();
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
                  Cipher.getInstance((String)Constants.cs<"c",23191>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",23192>()),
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
            throw new RuntimeException((String)Constants.cs<"c",23193>(), var14);
         }

         long var15 = (var10[0] & (long)Constants.cl<"c",39372>()) << 56
            | (var10[1] & (long)Constants.cl<"c",39373>()) << 48
            | (var10[2] & (long)Constants.cl<"c",39374>()) << 40
            | (var10[3] & (long)Constants.cl<"c",39375>()) << 32
            | (var10[4] & (long)Constants.cl<"c",39376>()) << 24
            | (var10[5] & (long)Constants.cl<"c",39377>()) << 16
            | (var10[6] & (long)Constants.cl<"c",39378>()) << 8
            | var10[7] & (long)Constants.cl<"c",39379>();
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
            (String)Constants.cs<"c",23194>() + (String)Constants.cs<"c",23195>() + var1 + (String)Constants.cs<"c",23196>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = t[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 34;
               case 1 -> 49;
               case 2 -> 50;
               case 3 -> 57;
               case 4 -> 31;
               case 5 -> 19;
               case 6 -> 47;
               case 7 -> 3;
               case 8 -> 48;
               case 9 -> 9;
               case 10 -> 11;
               case 11 -> 58;
               case 12 -> 32;
               case 13 -> 40;
               case 14 -> 7;
               case 15 -> 61;
               case 16 -> 4;
               case 17 -> 35;
               case 18 -> 8;
               case 19 -> 41;
               case 20 -> 46;
               case 21 -> 23;
               case 22 -> 18;
               case 23 -> 37;
               case 24 -> 14;
               case 25 -> 16;
               case 26 -> 55;
               case 27 -> 17;
               case 28 -> 5;
               case 29 -> 20;
               case 30 -> 53;
               case 31 -> 42;
               case 32 -> 43;
               case 33 -> 44;
               case 34 -> 56;
               case 35 -> 12;
               case 36 -> 24;
               case 37 -> 59;
               case 38 -> 60;
               case 39 -> 36;
               case 40 -> 26;
               case 41 -> 13;
               case 42 -> 62;
               case 43 -> 25;
               case 44 -> 28;
               case 45 -> 2;
               case 46 -> 33;
               case 47 -> 15;
               case 48 -> 29;
               case 49 -> 21;
               case 50 -> 22;
               case 51 -> 52;
               case 52 -> 27;
               case 53 -> 6;
               case 54 -> 45;
               case 55 -> 0;
               case 56 -> 39;
               case 57 -> 30;
               case 58 -> 63;
               case 59 -> 1;
               case 60 -> 54;
               case 61 -> 10;
               case 62 -> 51;
               default -> 38;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = t;
      t[0] = (String)Constants.cs<"c",23197>();
      var10000[1] = (String)Constants.cs<"c",23198>();
      var10000[2] = (String)Constants.cs<"c",23199>();
      var10000[3] = (String)Constants.cs<"c",23200>();
      var10000[4] = void.class;
      u[4] = (String)Constants.cs<"c",23201>();
      var10000[5] = (String)Constants.cs<"c",23202>();
      var10000[6] = (String)Constants.cs<"c",23203>();
      var10000[7] = (String)Constants.cs<"c",23204>();
      var10000[8] = (String)Constants.cs<"c",23205>();
      var10000[9] = (String)Constants.cs<"c",23206>();
      var10000[10] = (String)Constants.cs<"c",23207>();
      var10000[11] = (String)Constants.cs<"c",23208>();
      var10000[12] = int.class;
      u[12] = (String)Constants.cs<"c",23209>();
      var10000[13] = double.class;
      u[13] = (String)Constants.cs<"c",23210>();
      var10000[14] = long.class;
      u[14] = (String)Constants.cs<"c",23211>();
      var10000[15] = (String)Constants.cs<"c",23212>();
      var10000[16] = (String)Constants.cs<"c",23213>();
      var10000[17] = (String)Constants.cs<"c",23214>();
      var10000[18] = (String)Constants.cs<"c",23215>();
      var10000[19] = (String)Constants.cs<"c",23216>();
      var10000[20] = (String)Constants.cs<"c",23217>();
      var10000[21] = (String)Constants.cs<"c",23218>();
      var10000[22] = (String)Constants.cs<"c",23219>();
      var10000[23] = (String)Constants.cs<"c",23220>();
      var10000[24] = boolean.class;
      u[24] = (String)Constants.cs<"c",23221>();
      var10000[25] = (String)Constants.cs<"c",23222>();
      var10000[26] = (String)Constants.cs<"c",23223>();
      var10000[27] = (String)Constants.cs<"c",23224>();
      var10000[28] = (String)Constants.cs<"c",23225>();
      var10000[29] = (String)Constants.cs<"c",23226>();
      var10000[30] = (String)Constants.cs<"c",23227>();
      var10000[31] = (String)Constants.cs<"c",23228>();
      var10000[32] = (String)Constants.cs<"c",23229>();
      var10000[33] = (String)Constants.cs<"c",23230>();
      var10000[34] = (String)Constants.cs<"c",23231>();
      var10000[35] = (String)Constants.cs<"c",23232>();
      var10000[36] = float.class;
      u[36] = (String)Constants.cs<"c",23233>();
      var10000[37] = (String)Constants.cs<"c",23234>();
      var10000[38] = (String)Constants.cs<"c",23235>();
      var10000[39] = (String)Constants.cs<"c",23236>();
      var10000[40] = (String)Constants.cs<"c",23237>();
      var10000[41] = (String)Constants.cs<"c",23238>();
      var10000[42] = (String)Constants.cs<"c",23239>();
      var10000[43] = (String)Constants.cs<"c",23240>();
      var10000[44] = (String)Constants.cs<"c",23241>();
      var10000[45] = (String)Constants.cs<"c",23242>();
      var10000[46] = (String)Constants.cs<"c",23243>();
      var10000[47] = (String)Constants.cs<"c",23244>();
      var10000[48] = (String)Constants.cs<"c",23245>();
      var10000[49] = (String)Constants.cs<"c",23246>();
      var10000[50] = (String)Constants.cs<"c",23247>();
      var10000[51] = (String)Constants.cs<"c",23248>();
      var10000[52] = (String)Constants.cs<"c",23249>();
      var10000[53] = (String)Constants.cs<"c",23250>();
      var10000[54] = (String)Constants.cs<"c",23251>();
      var10000[55] = (String)Constants.cs<"c",23252>();
      var10000[56] = (String)Constants.cs<"c",23253>();
      var10000[57] = (String)Constants.cs<"c",23254>();
      var10000[58] = (String)Constants.cs<"c",23255>();
      var10000[59] = (String)Constants.cs<"c",23256>();
      var10000[60] = (String)Constants.cs<"c",23257>();
      var10000[61] = (String)Constants.cs<"c",23258>();
      var10000[62] = (String)Constants.cs<"c",23259>();
      var10000[63] = (String)Constants.cs<"c",23260>();
      var10000[64] = (String)Constants.cs<"c",23261>();
      var10000[65] = (String)Constants.cs<"c",23262>();
      var10000[66] = (String)Constants.cs<"c",23263>();
      var10000[67] = (String)Constants.cs<"c",23264>();
      var10000[68] = (String)Constants.cs<"c",23265>();
      var10000[69] = (String)Constants.cs<"c",23266>();
      var10000[70] = (String)Constants.cs<"c",23267>();
      var10000[71] = (String)Constants.cs<"c",23268>();
      var10000[72] = (String)Constants.cs<"c",23269>();
      var10000[73] = (String)Constants.cs<"c",23270>();
      var10000[74] = (String)Constants.cs<"c",23271>();
      var10000[75] = (String)Constants.cs<"c",23272>();
      var10000[76] = (String)Constants.cs<"c",23273>();
      var10000[77] = (String)Constants.cs<"c",23274>();
      var10000[78] = (String)Constants.cs<"c",23275>();
      var10000[79] = (String)Constants.cs<"c",23276>();
      var10000[80] = (String)Constants.cs<"c",23277>();
      var10000[81] = (String)Constants.cs<"c",23278>();
      var10000[82] = (String)Constants.cs<"c",23279>();
      var10000[83] = (String)Constants.cs<"c",23280>();
      var10000[84] = (String)Constants.cs<"c",23281>();
      var10000[85] = (String)Constants.cs<"c",23282>();
      var10000[86] = (String)Constants.cs<"c",23283>();
      var10000[87] = (String)Constants.cs<"c",23284>();
      var10000[88] = (String)Constants.cs<"c",23285>();
      var10000[89] = (String)Constants.cs<"c",23286>();
      var10000[90] = (String)Constants.cs<"c",23287>();
      var10000[91] = (String)Constants.cs<"c",23288>();
      var10000[92] = (String)Constants.cs<"c",23289>();
      var10000[93] = (String)Constants.cs<"c",23290>();
      var10000[94] = (String)Constants.cs<"c",23291>();
      var10000[95] = (String)Constants.cs<"c",23292>();
      var10000[96] = (String)Constants.cs<"c",23293>();
      var10000[97] = (String)Constants.cs<"c",23294>();
      var10000[98] = (String)Constants.cs<"c",23295>();
      var10000[99] = (String)Constants.cs<"c",23296>();
      var10000[100] = (String)Constants.cs<"c",23297>();
      var10000[101] = (String)Constants.cs<"c",23298>();
      var10000[102] = (String)Constants.cs<"c",23299>();
      var10000[103] = (String)Constants.cs<"c",23300>();
      var10000[104] = (String)Constants.cs<"c",23301>();
      var10000[105] = (String)Constants.cs<"c",23302>();
      var10000[106] = (String)Constants.cs<"c",23303>();
      var10000[107] = (String)Constants.cs<"c",23304>();
      var10000[108] = (String)Constants.cs<"c",23305>();
      var10000[109] = (String)Constants.cs<"c",23306>();
      var10000[110] = (String)Constants.cs<"c",23307>();
      var10000[111] = (String)Constants.cs<"c",23308>();
      var10000[112] = (String)Constants.cs<"c",23309>();
      var10000[113] = (String)Constants.cs<"c",23310>();
      var10000[114] = (String)Constants.cs<"c",23311>();
      var10000[115] = (String)Constants.cs<"c",23312>();
      var10000[116] = (String)Constants.cs<"c",23313>();
      var10000[117] = (String)Constants.cs<"c",23314>();
      var10000[118] = (String)Constants.cs<"c",23315>();
      var10000[119] = (String)Constants.cs<"c",23316>();
      var10000[120] = (String)Constants.cs<"c",23317>();
      var10000[121] = (String)Constants.cs<"c",23318>();
      var10000[122] = (String)Constants.cs<"c",23319>();
      var10000[123] = (String)Constants.cs<"c",23320>();
      var10000[124] = (String)Constants.cs<"c",23321>();
      var10000[125] = (String)Constants.cs<"c",23322>();
      var10000[126] = (String)Constants.cs<"c",23323>();
      var10000[127] = (String)Constants.cs<"c",23324>();
      var10000[128] = (String)Constants.cs<"c",23325>();
      var10000[129] = (String)Constants.cs<"c",23326>();
      var10000[130] = (String)Constants.cs<"c",23327>();
      var10000[131] = (String)Constants.cs<"c",23328>();
      var10000[132] = (String)Constants.cs<"c",23329>();
      var10000[133] = (String)Constants.cs<"c",23330>();
      var10000[134] = (String)Constants.cs<"c",23331>();
      var10000[135] = (String)Constants.cs<"c",23332>();
      var10000[136] = (String)Constants.cs<"c",23333>();
      var10000[137] = (String)Constants.cs<"c",23334>();
      var10000[138] = (String)Constants.cs<"c",23335>();
      var10000[139] = (String)Constants.cs<"c",23336>();
      var10000[140] = (String)Constants.cs<"c",23337>();
      var10000[141] = (String)Constants.cs<"c",23338>();
      var10000[142] = (String)Constants.cs<"c",23339>();
      var10000[143] = (String)Constants.cs<"c",23340>();
      var10000[144] = (String)Constants.cs<"c",23341>();
      var10000[145] = (String)Constants.cs<"c",23342>();
      var10000[146] = (String)Constants.cs<"c",23343>();
      var10000[147] = (String)Constants.cs<"c",23344>();
      var10000[148] = (String)Constants.cs<"c",23345>();
      var10000[149] = (String)Constants.cs<"c",23346>();
      var10000[150] = (String)Constants.cs<"c",23347>();
      var10000[151] = (String)Constants.cs<"c",23348>();
      var10000[152] = (String)Constants.cs<"c",23349>();
      var10000[153] = (String)Constants.cs<"c",23350>();
      var10000[154] = (String)Constants.cs<"c",23351>();
      var10000[155] = (String)Constants.cs<"c",23352>();
      var10000[156] = (String)Constants.cs<"c",23353>();
      var10000[157] = (String)Constants.cs<"c",23354>();
      var10000[158] = (String)Constants.cs<"c",23355>();
      var10000[159] = (String)Constants.cs<"c",23356>();
      var10000[160] = (String)Constants.cs<"c",23357>();
      var10000[161] = (String)Constants.cs<"c",23358>();
      var10000[162] = (String)Constants.cs<"c",23359>();
      var10000[163] = (String)Constants.cs<"c",23360>();
      var10000[164] = (String)Constants.cs<"c",23361>();
      var10000[165] = (String)Constants.cs<"c",23362>();
      var10000[166] = (String)Constants.cs<"c",23363>();
      var10000[167] = (String)Constants.cs<"c",23364>();
      var10000[168] = (String)Constants.cs<"c",23365>();
      var10000[169] = (String)Constants.cs<"c",23366>();
      var10000[170] = (String)Constants.cs<"c",23367>();
      var10000[171] = (String)Constants.cs<"c",23368>();
      var10000[172] = (String)Constants.cs<"c",23369>();
      var10000[173] = (String)Constants.cs<"c",23370>();
      var10000[174] = (String)Constants.cs<"c",23371>();
      var10000[175] = (String)Constants.cs<"c",23372>();
      var10000[176] = (String)Constants.cs<"c",23373>();
      var10000[177] = (String)Constants.cs<"c",23374>();
      var10000[178] = (String)Constants.cs<"c",23375>();
      var10000[179] = (String)Constants.cs<"c",23376>();
      var10000[180] = (String)Constants.cs<"c",23377>();
      var10000[181] = (String)Constants.cs<"c",23378>();
      var10000[182] = (String)Constants.cs<"c",23379>();
      var10000[183] = (String)Constants.cs<"c",23380>();
      var10000[184] = (String)Constants.cs<"c",23381>();
      var10000[185] = (String)Constants.cs<"c",23382>();
      var10000[186] = (String)Constants.cs<"c",23383>();
      var10000[187] = (String)Constants.cs<"c",23384>();
      var10000[188] = (String)Constants.cs<"c",23385>();
      var10000[189] = (String)Constants.cs<"c",23386>();
      var10000[190] = (String)Constants.cs<"c",23387>();
      var10000[191] = (String)Constants.cs<"c",23388>();
      var10000[192] = (String)Constants.cs<"c",23389>();
      var10000[193] = (String)Constants.cs<"c",23390>();
      var10000[194] = (String)Constants.cs<"c",23391>();
      var10000[195] = (String)Constants.cs<"c",23392>();
      var10000[196] = (String)Constants.cs<"c",23393>();
      var10000[197] = (String)Constants.cs<"c",23394>();
      var10000[198] = (String)Constants.cs<"c",23395>();
      var10000[199] = (String)Constants.cs<"c",23396>();
      var10000[200] = (String)Constants.cs<"c",23397>();
      var10000[201] = (String)Constants.cs<"c",23398>();
      var10000[202] = (String)Constants.cs<"c",23399>();
      var10000[203] = (String)Constants.cs<"c",23400>();
      var10000[204] = (String)Constants.cs<"c",23401>();
      var10000[205] = (String)Constants.cs<"c",23402>();
      var10000[206] = (String)Constants.cs<"c",23403>();
      var10000[207] = (String)Constants.cs<"c",23404>();
      var10000[208] = (String)Constants.cs<"c",23405>();
      var10000[209] = (String)Constants.cs<"c",23406>();
      var10000[210] = (String)Constants.cs<"c",23407>();
      var10000[211] = (String)Constants.cs<"c",23408>();
      var10000[212] = (String)Constants.cs<"c",23409>();
      var10000[213] = (String)Constants.cs<"c",23410>();
      var10000[214] = (String)Constants.cs<"c",23411>();
      var10000[215] = (String)Constants.cs<"c",23412>();
      var10000[216] = (String)Constants.cs<"c",23413>();
      var10000[217] = (String)Constants.cs<"c",23414>();
      var10000[218] = (String)Constants.cs<"c",23415>();
      var10000[219] = (String)Constants.cs<"c",23416>();
      var10000[220] = (String)Constants.cs<"c",23417>();
      var10000[221] = (String)Constants.cs<"c",23418>();
      var10000[222] = (String)Constants.cs<"c",23419>();
      var10000[223] = (String)Constants.cs<"c",23420>();
      var10000[224] = (String)Constants.cs<"c",23421>();
      var10000[225] = (String)Constants.cs<"c",23422>();
      var10000[226] = (String)Constants.cs<"c",23423>();
      var10000[227] = (String)Constants.cs<"c",23424>();
      var10000[228] = (String)Constants.cs<"c",23425>();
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

            if (var12.getName().equals((String)Constants.cs<"c",23426>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",23427>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",39380>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23428>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",39381>(), 0L);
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

            if (var23.getName().equals((String)Constants.cs<"c",23429>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",23430>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",23431>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",39382>(), 0L);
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
         if (var8 != 239 && var8 != 223 && var8 != 237 && var8 != 'M') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == (int)Constants.ci<"c",4796>()) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 193) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",23432>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",23433>()))
            .append((String)Constants.cs<"c",23434>())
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
            (String)Constants.cs<"c",23435>() + (String)Constants.cs<"c",23436>() + var1 + (String)Constants.cs<"c",23437>() + var2.toString(), var5
         );
      }
   }
}
