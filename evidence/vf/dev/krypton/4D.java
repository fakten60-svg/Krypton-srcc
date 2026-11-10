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
import net.minecraft.class_1041;

public class 4d extends 4q {
   private final int 7;
   private final int 2;
   private int 5;
   private int 3;
   private int 1;
   private int 9;
   private int 0;
   private int 4;
   private static final long a = dev.krypton.d.a(941581203853449740L, -1037336710753043747L, MethodHandles.lookup().lookupClass()).a(123949953268848L);
   private static final long[] b;
   private static final Integer[] g;
   private static final Map h = new HashMap(13);
   private static final long i;
   private static final Object[] l = new Object[42];
   private static final String[] m = new String[42];

   public _d/* $VF was: 4d*/(int var1, int var2, short var3, int var4) {
      long var5 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long var7 = (var5 ^ (long)Constants.cl<"c",20356>()) & (long)Constants.cl<"c",20357>();
      super(var4, var7);
      this.7 = b<"n">((int)Constants.ci<"c",2245>(), (long)Constants.cl<"c",20358>() ^ var5);
      this.2 = b<"n">((int)Constants.ci<"c",2246>(), (long)Constants.cl<"c",20359>() ^ var5);
      d<"j">(this, b<"n">((int)Constants.ci<"c",2247>(), (long)Constants.cl<"c",20360>() ^ var5), (long)Constants.cl<"c",20361>(), var5);
      d<"j">(this, b<"n">((int)Constants.ci<"c",2248>(), (long)Constants.cl<"c",20362>() ^ var5), (long)Constants.cl<"c",20363>(), var5);
   }

   public int _/* $VF was: 5*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return d<"û">(this, (long)Constants.cl<"c",20364>(), var2);
   }

   public int _/* $VF was: 0*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return d<"û">(this, (long)Constants.cl<"c",20365>(), var2);
   }

   public int _/* $VF was: 3*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return d<"û">(this, (long)Constants.cl<"c",20366>(), var2);
   }

   public int _/* $VF was: 7*/(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      return d<"û">(this, (long)Constants.cl<"c",20367>(), var2);
   }

   public boolean _/* $VF was: 4*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/4d.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/1Q.5 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 38
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20368 ]
      // 20: lload 2
      // 21: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: iflt 54
      // 29: goto 30
      // 2c: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f: athrow
      // 30: aload 0
      // 31: goto 38
      // 34: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20369 ]
      // 3b: lload 2
      // 3c: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: iload 4
      // 43: ifeq 51
      // 46: iflt 54
      // 49: goto 50
      // 4c: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: bipush 1
      // 51: goto 55
      // 54: bipush 0
      // 55: ireturn
   }

   public boolean _/* $VF was: 5*/(Object[] param1) {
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
      // 0c: getstatic dev/krypton/4d.a J
      // 0f: lload 2
      // 10: lxor
      // 11: lstore 2
      // 12: invokestatic dev/krypton/1Q.5 ()I
      // 15: istore 4
      // 17: aload 0
      // 18: iload 4
      // 1a: ifeq 38
      // 1d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20370 ]
      // 20: lload 2
      // 21: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifle 54
      // 29: goto 30
      // 2c: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 2f: athrow
      // 30: aload 0
      // 31: goto 38
      // 34: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 37: athrow
      // 38: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20371 ]
      // 3b: lload 2
      // 3c: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: iload 4
      // 43: ifeq 51
      // 46: ifle 54
      // 49: goto 50
      // 4c: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 4f: athrow
      // 50: bipush 1
      // 51: goto 55
      // 54: bipush 0
      // 55: ireturn
   }

   public int _/* $VF was: 9*/(Object[] var1) {
      int var2 = (Integer)var1[2];
      long var4 = (Long)var1[0];
      int var3 = (Integer)var1[1];
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",20372>()) & (long)Constants.cl<"c",20373>();
      double var10002 = var3;
      Object[] var10005 = new Object[]{null, null, (double)var2};
      var10005[1] = var10002;
      var10005[0] = var6;
      return (int)d<"¤">(d<"£">(this, var10005, (long)Constants.cl<"c",20374>(), var4), (long)Constants.cl<"c",20375>(), var4);
   }

   public int _/* $VF was: 8*/(Object[] var1) {
      int var4 = (Integer)var1[2];
      int var5 = (Integer)var1[1];
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var6 = (var2 ^ (long)Constants.cl<"c",20376>()) & (long)Constants.cl<"c",20377>();
      double var10001 = var5;
      Object[] var10005 = new Object[]{null, null, (double)var4};
      var10005[1] = var6;
      var10005[0] = var10001;
      return (int)d<"¤">(d<"£">(this, var10005, (long)Constants.cl<"c",20378>(), var2), (long)Constants.cl<"c",20379>(), var2);
   }

   public double _/* $VF was: 2*/(Object[] var1) {
      double var6 = (Double)var1[2];
      long var2 = (Long)var1[0];
      double var4 = (Double)var1[1];
      var2 = a ^ var2;
      long var8 = (var2 ^ (long)Constants.cl<"c",20380>()) & (long)Constants.cl<"c",20381>();
      int var10000 = d<"û">(this, (long)Constants.cl<"c",20382>(), var2);
      int var10001 = d<"û">(this, (long)Constants.cl<"c",20383>(), var2);
      int var10002 = d<"û">(this, (long)Constants.cl<"c",20384>(), var2);
      Object[] var10007 = new Object[]{null, null, null, null, null, var6};
      var10007[4] = var4;
      var10007[3] = var8;
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var10000;
      return d<"¤">(var10007, (long)Constants.cl<"c",20385>(), var2);
   }

   public double _/* $VF was: 0*/(Object[] var1) {
      double var2 = (Double)var1[0];
      double var6 = (Double)var1[2];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      long var8 = (var4 ^ (long)Constants.cl<"c",20386>()) & (long)Constants.cl<"c",20387>();
      int var10000 = d<"û">(this, (long)Constants.cl<"c",20388>(), var4);
      int var10001 = d<"û">(this, (long)Constants.cl<"c",20389>(), var4);
      int var10002 = d<"û">(this, (long)Constants.cl<"c",20390>(), var4);
      Object[] var10007 = new Object[]{null, null, null, null, null, var6};
      var10007[4] = var2;
      var10007[3] = var8;
      var10007[2] = var10002;
      var10007[1] = var10001;
      var10007[0] = var10000;
      return d<"¤">(var10007, (long)Constants.cl<"c",20391>(), var4);
   }

   private static double _/* $VF was: 5*/(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: dup
      // 002: bipush 4
      // 003: aaload
      // 004: checkcast java/lang/Double
      // 007: invokevirtual java/lang/Double.doubleValue ()D
      // 00a: dstore 3
      // 00b: dup
      // 00c: bipush 5
      // 00d: aaload
      // 00e: checkcast java/lang/Double
      // 011: invokevirtual java/lang/Double.doubleValue ()D
      // 014: dstore 5
      // 016: dup
      // 017: bipush 3
      // 018: aaload
      // 019: checkcast java/lang/Long
      // 01c: invokevirtual java/lang/Long.longValue ()J
      // 01f: lstore 1
      // 020: dup
      // 021: bipush 1
      // 022: aaload
      // 023: checkcast java/lang/Integer
      // 026: invokevirtual java/lang/Integer.intValue ()I
      // 029: istore 7
      // 02b: dup
      // 02c: bipush 0
      // 02d: aaload
      // 02e: checkcast java/lang/Integer
      // 031: invokevirtual java/lang/Integer.intValue ()I
      // 034: istore 9
      // 036: dup
      // 037: bipush 2
      // 038: aaload
      // 039: checkcast java/lang/Integer
      // 03c: invokevirtual java/lang/Integer.intValue ()I
      // 03f: istore 8
      // 041: pop
      // 042: getstatic dev/krypton/4d.a J
      // 045: lload 1
      // 046: lxor
      // 047: lstore 1
      // 048: invokestatic dev/krypton/1Q.3 ()I
      // 04b: istore 10
      // 04d: iload 7
      // 04f: iload 10
      // 051: ifne 06b
      // 054: ifgt 066
      // 057: goto 05e
      // 05a: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 05d: athrow
      // 05e: iload 9
      // 060: i2d
      // 061: dreturn
      // 062: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 065: athrow
      // 066: iload 7
      // 068: iload 8
      // 06a: isub
      // 06b: istore 11
      // 06d: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1888 ]
      // 070: dload 5
      // 072: dload 3
      // 073: dsub
      // 074: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20392 ]
      // 077: lload 1
      // 078: invokedynamic ¤ (DDJJ)D bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: dstore 12
      // 07f: iload 11
      // 081: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20393 ]
      // 084: lload 1
      // 085: lcmp
      // 086: iflt 09a
      // 089: iload 10
      // 08b: ifne 09a
      // 08e: ifle 0b1
      // 091: goto 098
      // 094: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 097: athrow
      // 098: iload 9
      // 09a: iload 10
      // 09c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20394 ]
      // 09f: lload 1
      // 0a0: lcmp
      // 0a1: iflt 0bd
      // 0a4: ifne 0bb
      // 0a7: ifgt 0b9
      // 0aa: goto 0b1
      // 0ad: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b0: athrow
      // 0b1: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1889 ]
      // 0b4: dreturn
      // 0b5: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0b8: athrow
      // 0b9: iload 9
      // 0bb: iload 10
      // 0bd: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20395 ]
      // 0c0: lload 1
      // 0c1: lcmp
      // 0c2: iflt 0f3
      // 0c5: ifne 0f1
      // 0c8: iload 11
      // 0ca: if_icmplt 0db
      // 0cd: goto 0d4
      // 0d0: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0d3: athrow
      // 0d4: dload 12
      // 0d6: dreturn
      // 0d7: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0da: athrow
      // 0db: getstatic dev/krypton/4d.i J
      // 0de: iload 9
      // 0e0: i2l
      // 0e1: lmul
      // 0e2: iload 11
      // 0e4: i2l
      // 0e5: lsub
      // 0e6: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20396 ]
      // 0e9: lload 1
      // 0ea: invokedynamic ¤ (JJJ)J bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: lconst_1
      // 0f0: lcmp
      // 0f1: iload 10
      // 0f3: ifne 125
      // 0f6: ifgt 10b
      // 0f9: goto 100
      // 0fc: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 0ff: athrow
      // 100: dload 12
      // 102: ldc2_w c D bsm=dev/krypton/Constants.cd (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)D args=[ 1890 ]
      // 105: ddiv
      // 106: dreturn
      // 107: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 10a: athrow
      // 10b: dload 5
      // 10d: iload 10
      // 10f: lload 1
      // 110: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20397 ]
      // 113: lcmp
      // 114: ifgt 11c
      // 117: ifne 13a
      // 11a: iload 7
      // 11c: i2d
      // 11d: dcmpl
      // 11e: goto 125
      // 121: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 124: athrow
      // 125: ifne 130
      // 128: iload 9
      // 12a: i2d
      // 12b: dreturn
      // 12c: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 12f: athrow
      // 130: iload 9
      // 132: i2d
      // 133: iload 11
      // 135: i2d
      // 136: ddiv
      // 137: dload 12
      // 139: dmul
      // 13a: dreturn
   }

   public void _/* $VF was: 8*/(long var1, int var3, int var4, int var5, int var6) {
      var1 = a ^ var1;
      long var7 = (var1 ^ (long)Constants.cl<"c",20398>()) & (long)Constants.cl<"c",20399>();
      int var15 = 1Q.5();

      class_1041 var21;
      label64: {
         label63: {
            label62: {
               try {
                  var10000 = d<"¤">((long)Constants.cl<"c",20400>(), var1);
                  if (var15 == 0) {
                     break label63;
                  }

                  if (var10000 == null) {
                     break label62;
                  }
               } catch (2Q var19) {
                  throw a(var19);
               }

               var10000 = d<"¤">((long)Constants.cl<"c",20401>(), var1);
               break label63;
            }

            var21 = null;
            break label64;
         }

         var21 = d<"£">(var10000, (long)Constants.cl<"c",20402>(), var1);
      }

      class_1041 var16 = var21;

      int var23;
      int var10001;
      int var10002;
      label52: {
         label51: {
            label50: {
               try {
                  var22 = this;
                  var10001 = var3;
                  var10002 = var4;
                  var10003 = var16;
                  if (var15 == 0) {
                     break label51;
                  }

                  if (var16 == null) {
                     break label50;
                  }
               } catch (2Q var18) {
                  throw a(var18);
               }

               var10003 = var16;
               break label51;
            }

            var23 = 0;
            break label52;
         }

         var23 = d<"£">(var10003, (long)Constants.cl<"c",20403>(), var1);
      }

      int var24;
      label41: {
         label40: {
            label39: {
               try {
                  var10004 = var16;
                  if (var15 == 0) {
                     break label40;
                  }

                  if (var16 == null) {
                     break label39;
                  }
               } catch (2Q var17) {
                  throw a(var17);
               }

               var10004 = var16;
               break label40;
            }

            var24 = 0;
            break label41;
         }

         var24 = d<"£">(var10004, (long)Constants.cl<"c",20404>(), var1);
      }

      int var11 = var24;
      int var12 = var23;
      int var13 = var10002;
      int var14 = var10001;
      Object[] var10009 = new Object[]{null, null, null, null, null, null, var6};
      var10009[5] = var5;
      var10009[4] = var11;
      var10009[3] = var12;
      var10009[2] = var13;
      var10009[1] = var14;
      var10009[0] = var7;
      d<"£">(var22, var10009, (long)Constants.cl<"c",20405>(), var1);
   }

   public void _/* $VF was: 2*/(Object[] var1) {
      int var3 = (Integer)var1[2];
      int var2 = (Integer)var1[1];
      long var4 = (Long)var1[0];
      var4 = a ^ var4;
      long var6 = (var4 ^ (long)Constants.cl<"c",20406>()) & (long)Constants.cl<"c",20407>();
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 0};
      var10009[5] = 0;
      var10009[4] = 0;
      var10009[3] = 0;
      var10009[2] = var3;
      var10009[1] = var2;
      var10009[0] = var6;
      d<"£">(this, var10009, (long)Constants.cl<"c",20408>(), var4);
   }

   private void _/* $VF was: 5*/(Object[] var1) {
      long var7 = (Long)var1[0];
      var7 = a ^ var7;
      long var10 = (var7 ^ (long)Constants.cl<"c",20409>()) & (long)Constants.cl<"c",20410>();
      d<"j">(this, (Integer)var1[1], (long)Constants.cl<"c",20411>(), var7);
      d<"j">(this, (Integer)var1[2], (long)Constants.cl<"c",20412>(), var7);
      d<"j">(this, (Integer)var1[3], (long)Constants.cl<"c",20413>(), var7);
      d<"j">(this, (Integer)var1[4], (long)Constants.cl<"c",20414>(), var7);
      d<"j">(this, (Integer)var1[5], (long)Constants.cl<"c",20415>(), var7);
      d<"j">(this, (Integer)var1[6], (long)Constants.cl<"c",20416>(), var7);
      d<"£">(this, new Object[]{var10}, (long)Constants.cl<"c",20417>(), var7);
   }

   @Override
   public void _/* $VF was: 0*/(Object[] var1) {
      int var4 = (Integer)var1[1];
      long var2 = (Long)var1[0];
      long var5 = var2 << 16 | (long)var4 << 48 >>> 48;
      long var7 = (var5 ^ (long)Constants.cl<"c",20418>()) & (long)Constants.cl<"c",20419>();
      int var10002 = d<"û">(this, (long)Constants.cl<"c",20420>(), var5);
      int var10003 = d<"û">(this, (long)Constants.cl<"c",20421>(), var5);
      Object[] var10009 = new Object[]{null, null, null, null, null, null, 0};
      var10009[5] = 0;
      var10009[4] = 0;
      var10009[3] = 0;
      var10009[2] = var10003;
      var10009[1] = var10002;
      var10009[0] = var7;
      d<"£">(this, var10009, (long)Constants.cl<"c",20422>(), var5);
   }

   @Override
   public boolean _/* $VF was: 1*/(Object[] param1) {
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
      // 0c: invokestatic dev/krypton/1Q.5 ()I
      // 0f: istore 4
      // 11: aload 0
      // 12: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20423 ]
      // 15: lload 2
      // 16: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 0
      // 1c: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20424 ]
      // 1f: lload 2
      // 20: lcmp
      // 21: ifle 5a
      // 24: iload 4
      // 26: ifeq 5a
      // 29: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20425 ]
      // 2c: lload 2
      // 2d: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: if_icmpne 71
      // 35: goto 3c
      // 38: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 3b: athrow
      // 3c: aload 0
      // 3d: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20426 ]
      // 40: lload 2
      // 41: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: iload 4
      // 48: ifeq 6e
      // 4b: goto 52
      // 4e: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 51: athrow
      // 52: aload 0
      // 53: goto 5a
      // 56: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 59: athrow
      // 5a: ldc2_w c J bsm=dev/krypton/Constants.cl (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;I)J args=[ 20427 ]
      // 5d: lload 2
      // 5e: invokedynamic û (Ljava/lang/Object;JJ)I bsm=dev/krypton/4d.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: if_icmpne 71
      // 66: bipush 1
      // 67: goto 6e
      // 6a: invokestatic dev/krypton/4d.a (Ldev/krypton/2Q;)Ldev/krypton/2Q;
      // 6d: athrow
      // 6e: goto 72
      // 71: bipush 0
      // 72: ireturn
   }

   @Override
   public native void _/* $VF was: 3*/(Object[] var1);

   @Override
   public native void _/* $VF was: 9*/(Object[] var1);

   static {
      a.b804821ee8d998c32.a.init(4d.class, 197);
      b();
      long var5 = a ^ 8143545605858L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var13 = new long[3];
      int var10 = 0;
      String var11 = "Ô\u0092ji\u0010¨\u001d\u0016«\u0007h\u0080E\u008d\u0001y{ø22ç»\u0081\u008f";
      int var12 = "Ô\u0092ji\u0010¨\u001d\u0016«\u0007h\u0080E\u008d\u0001y{ø22ç»\u0081\u008f".length();
      byte var9 = 0;

      do {
         int var10001 = var9;
         var9 += 8;
         byte[] var14 = var11.substring(var10001, var9).getBytes("ISO-8859-1");
         var10001 = var10++;
         long var15 = (var14[0] & 255L) << 56
            | (var14[1] & 255L) << 48
            | (var14[2] & 255L) << 40
            | (var14[3] & 255L) << 32
            | (var14[4] & 255L) << 24
            | (var14[5] & 255L) << 16
            | (var14[6] & 255L) << 8
            | var14[7] & 255L;
         byte[] var17 = var7.doFinal(
            new byte[]{
               (byte)(var15 >>> 56),
               (byte)(var15 >>> 48),
               (byte)(var15 >>> 40),
               (byte)(var15 >>> 32),
               (byte)(var15 >>> 24),
               (byte)(var15 >>> 16),
               (byte)(var15 >>> 8),
               (byte)var15
            }
         );
         long var10004 = (var17[0] & 255L) << 56
            | (var17[1] & 255L) << 48
            | (var17[2] & 255L) << 40
            | (var17[3] & 255L) << 32
            | (var17[4] & 255L) << 24
            | (var17[5] & 255L) << 16
            | (var17[6] & 255L) << 8
            | var17[7] & 255L;
         byte var23 = -1;
         var13[var10001] = var10004;
      } while (var9 < var12);

      b = var13;
      g = new Integer[3];
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -7615606458648721529L;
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
      long var22 = (var4[0] & 255L) << 56
         | (var4[1] & 255L) << 48
         | (var4[2] & 255L) << 40
         | (var4[3] & 255L) << 32
         | (var4[4] & 255L) << 24
         | (var4[5] & 255L) << 16
         | (var4[6] & 255L) << 8
         | var4[7] & 255L;
      byte var20 = -1;
      i = var22;
   }

   private static 2Q a(2Q var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & (long)Constants.cl<"c",20428>()) ^ (int)Constants.ci<"c",2249>();
      if (g[var3] == null) {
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{
                  Cipher.getInstance((String)Constants.cs<"c",11546>()),
                  SecretKeyFactory.getInstance((String)Constants.cs<"c",11547>()),
                  new IvParameterSpec(new byte[8])
               };
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException((String)Constants.cs<"c",11548>(), var14);
         }

         int var15 = (var10[4] & (int)Constants.ci<"c",2250>()) << 24
            | (var10[5] & (int)Constants.ci<"c",2251>()) << 16
            | (var10[6] & (int)Constants.ci<"c",2252>()) << 8
            | var10[7] & (int)Constants.ci<"c",2253>();
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
            (String)Constants.cs<"c",11549>() + (String)Constants.cs<"c",11550>() + var1 + (String)Constants.cs<"c",11551>() + var2.toString(), var5
         );
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 11;
               case 2 -> 1;
               case 3 -> 15;
               case 4 -> 30;
               case 5 -> 14;
               case 6 -> 12;
               case 7 -> 40;
               case 8 -> 9;
               case 9 -> 23;
               case 10 -> 54;
               case 11 -> 5;
               case 12 -> 60;
               case 13 -> 39;
               case 14 -> 0;
               case 15 -> 10;
               case 16 -> 3;
               case 17 -> 51;
               case 18 -> 26;
               case 19 -> 59;
               case 20 -> 36;
               case 21 -> 42;
               case 22 -> 17;
               case 23 -> 35;
               case 24 -> 38;
               case 25 -> 20;
               case 26 -> 22;
               case 27 -> 52;
               case 28 -> 24;
               case 29 -> 37;
               case 30 -> 16;
               case 31 -> 34;
               case 32 -> 31;
               case 33 -> 29;
               case 34 -> 47;
               case 35 -> 27;
               case 36 -> 33;
               case 37 -> 57;
               case 38 -> 13;
               case 39 -> 8;
               case 40 -> 6;
               case 41 -> 45;
               case 42 -> 56;
               case 43 -> 28;
               case 44 -> 44;
               case 45 -> 49;
               case 46 -> 25;
               case 47 -> 55;
               case 48 -> 7;
               case 49 -> 48;
               case 50 -> 58;
               case 51 -> 61;
               case 52 -> 32;
               case 53 -> 2;
               case 54 -> 53;
               case 55 -> 18;
               case 56 -> 21;
               case 57 -> 62;
               case 58 -> 41;
               case 59 -> 4;
               case 60 -> 63;
               case 61 -> 50;
               case 62 -> 19;
               default -> 43;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      Object[] var10000 = l;
      l[0] = (String)Constants.cs<"c",11552>();
      var10000[1] = (String)Constants.cs<"c",11553>();
      var10000[2] = void.class;
      m[2] = (String)Constants.cs<"c",11554>();
      var10000[3] = int.class;
      m[3] = (String)Constants.cs<"c",11555>();
      var10000[4] = (String)Constants.cs<"c",11556>();
      var10000[5] = (String)Constants.cs<"c",11557>();
      var10000[6] = (String)Constants.cs<"c",11558>();
      var10000[7] = (String)Constants.cs<"c",11559>();
      var10000[8] = (String)Constants.cs<"c",11560>();
      var10000[9] = double.class;
      m[9] = (String)Constants.cs<"c",11561>();
      var10000[10] = long.class;
      m[10] = (String)Constants.cs<"c",11562>();
      var10000[11] = (String)Constants.cs<"c",11563>();
      var10000[12] = (String)Constants.cs<"c",11564>();
      var10000[13] = (String)Constants.cs<"c",11565>();
      var10000[14] = (String)Constants.cs<"c",11566>();
      var10000[15] = (String)Constants.cs<"c",11567>();
      var10000[16] = (String)Constants.cs<"c",11568>();
      var10000[17] = (String)Constants.cs<"c",11569>();
      var10000[18] = (String)Constants.cs<"c",11570>();
      var10000[19] = (String)Constants.cs<"c",11571>();
      var10000[20] = (String)Constants.cs<"c",11572>();
      var10000[21] = (String)Constants.cs<"c",11573>();
      var10000[22] = (String)Constants.cs<"c",11574>();
      var10000[23] = (String)Constants.cs<"c",11575>();
      var10000[24] = (String)Constants.cs<"c",11576>();
      var10000[25] = (String)Constants.cs<"c",11577>();
      var10000[26] = (String)Constants.cs<"c",11578>();
      var10000[27] = (String)Constants.cs<"c",11579>();
      var10000[28] = (String)Constants.cs<"c",11580>();
      var10000[29] = (String)Constants.cs<"c",11581>();
      var10000[30] = (String)Constants.cs<"c",11582>();
      var10000[31] = (String)Constants.cs<"c",11583>();
      var10000[32] = (String)Constants.cs<"c",11584>();
      var10000[33] = (String)Constants.cs<"c",11585>();
      var10000[34] = (String)Constants.cs<"c",11586>();
      var10000[35] = (String)Constants.cs<"c",11587>();
      var10000[36] = (String)Constants.cs<"c",11588>();
      var10000[37] = (String)Constants.cs<"c",11589>();
      var10000[38] = (String)Constants.cs<"c",11590>();
      var10000[39] = (String)Constants.cs<"c",11591>();
      var10000[40] = (String)Constants.cs<"c",11592>();
      var10000[41] = (String)Constants.cs<"c",11593>();
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals((String)Constants.cs<"c",11594>())) {
               StringBuffer var19 = new StringBuffer();
               var19.append((String)Constants.cs<"c",11595>()).append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f((long)Constants.cl<"c",20429>(), 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals((String)Constants.cs<"c",11596>())) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20430>(), 0L);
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
                     l[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals((String)Constants.cs<"c",11597>())) {
               StringBuffer var28 = new StringBuffer();
               var28.append((String)Constants.cs<"c",11598>()).append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append((String)Constants.cs<"c",11599>());
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f((long)Constants.cl<"c",20431>(), 0L);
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
         if (var8 != 251 && var8 != 'j' && var8 != 207 && var8 != 220) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = var0.findVirtual(var17, var19, var20);
            } else if (var8 == 164) {
               var9 = var0.findStatic(var17, var19, var20);
            } else {
               var9 = var0.findSpecial(var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append((String)Constants.cs<"c",11600>())
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : (String)Constants.cs<"c",11601>()))
            .append((String)Constants.cs<"c",11602>())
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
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
            (String)Constants.cs<"c",11603>() + (String)Constants.cs<"c",11604>() + var1 + (String)Constants.cs<"c",11605>() + var2.toString(), var5
         );
      }
   }
}
